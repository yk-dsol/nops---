package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.dispatcher;

import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmNoticeBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.AlarmPublisherBC;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.InitLoadBilAlarmAccumulaterManager;

/**
 * <p>[概 要] 配信先振分機能の警報消込用コンポーネントクラスです。</p>
 * <p>[詳 細] 警報消込通知電文の配信対象端末を検索し、端末配信機能に警報の配信を依頼します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *             使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 * @see ConfirmAlarmDispatcherBC
 */
public final class ConfirmAlarmDispatcherBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報消込配信先振分処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(ConfirmAlarmDispatcherBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public ConfirmAlarmDispatcherBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 警報消込配信先振分処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        // コネクションを取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        // 警報消込通知電文を取得する
        ConfirmAlarmNoticeBO confirmAlarm =
                (ConfirmAlarmNoticeBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("警報消込通知電文【" + confirmAlarm.toString() + "】");
        }

        // 配信先端末を検索
        List resultAl = null;
        SelectConfirmAlarmTargetDAO selConfirmAlarmTarget =
                new SelectConfirmAlarmTargetDAO();

        try {
            resultAl = (ArrayList) selConfirmAlarmTarget.select(conn, confirmAlarm);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 配信対象の端末が無い場合
        if (resultAl.size() == 0) {
            if (MHH.isDebug()) {
                MHH.debug("警報消込通知の配信対象の端末はありません");
            }
            return;
        }

        // 端末配信管理機能を取得
        AlarmPublisherManager publishManager = AlarmPublisherManager.getInstance();

        // 初期ロード中ビル警報蓄積管理機能を取得
        InitLoadBilAlarmAccumulaterManager accumulaterManager =
                InitLoadBilAlarmAccumulaterManager.getInstance();

        AlarmPublisherBC publisher;
        TerminalBO termInfo;
        BusinessComponentContext passContext;
        boolean isInitLoadBilFlg = true;

        for (int i = 0; i < resultAl.size(); i++) {
            termInfo = (TerminalBO) resultAl.get(i);

            // 端末警報確認権限チェック
            if (termInfo.getKtermSbt() == KTermSbtConstants.MONITORING) {
                // 監視端末の場合
                SelectKnsKeiKbnTargetDAO knsKeiKbnTarget = new SelectKnsKeiKbnTargetDAO();
                try {
                    int count = ((Integer) (((ArrayList) knsKeiKbnTarget.select(conn,
                            termInfo)).get(0))).intValue();
                    if (count == 0) {
                        // 警報確認権限がない場合、配信しない
                        continue;
                    }
                } catch (SQLException sqlEx) {
                    throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
                }
            } else if (termInfo.getKtermSbt() == KTermSbtConstants.SPARE) {
                // 予備端末の場合
                PublisherParameterBO bo = new PublisherParameterBO();
                bo.setBillId(confirmAlarm.getBillId());
                bo.setTermId(termInfo.getTermId());
                SelectKnsKeiKbnSpareTargetDAO knsKeiKbnSpareTarget =
                        new SelectKnsKeiKbnSpareTargetDAO();
                try {
                    int count = ((Integer) (((ArrayList) knsKeiKbnSpareTarget.select(conn,
                            bo)).get(0))).intValue();
                    if (count == 0) {
                        // 警報確認権限がない場合、配信しない
                        continue;
                    }
                } catch (SQLException sqlEx) {
                    throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
                }
            } else if (termInfo.getKtermSbt() == KTermSbtConstants.PINPOINT) {
                // ピンポイント端末の場合、チェックせず配信する
            } else {
                // 上記以外の端末は配信しない
                continue;
            }

            // 配信対象端末の端末配信機能を取得
            publisher = publishManager.getAlarmPublisher(termInfo.getTermId());

            if (publisher != null) {
                // 初期ロード中のビルかどうかを取得し、
                // 初期ロード中のビルの場合、警報消込通知を蓄積する
                isInitLoadBilFlg =
                        accumulaterManager.isInitLoadBil(termInfo, confirmAlarm);

                if (!isInitLoadBilFlg) {
                    // 初期ロード中のビルで無い場合
                    try {
                        // 端末配信機能をロック
                        publisher.acquire();

                        passContext = new BusinessComponentContext();
                        passContext.put(AlarmPublisherBC.REQUEST_FUNCTION_ID,
                                AlarmPublisherBC.ALARM_DISPATCHER);

                        if (MHH.isDebug()) {
                            MHH.debug("警報消込通知電文コンテキスト設定");
                        }
                        passContext.put(ICsMessage.RESPONSE_MESSAGE_KEY,
                                confirmAlarm.clone());

                        passContext.put(TerminalBO.TERM_INFO, termInfo);

                        publisher.setBusinessComponentContext(passContext);
                        publisher.action();

                    } catch (InterruptedException e) {
                        throw new EscapeBusinessComponentException();
                    } finally {
                        // 端末配信機能をロック解除
                        publisher.release();
                    }

                    if (MHH.isDebug()) {
                        MHH.debug("端末 " + ((TerminalBO) resultAl.get(i)).getTermId()
                                + " の警報消込通知配信の依頼を完了しました。");
                    }
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("配信対象端末の端末配信機能取得失敗");
                }
                writeInformationLog("LB01002", new String[] {termInfo.getTermId()});
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param strList 置換文字列
     */
    private void writeInformationLog(String messageId, String[] strList) {
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(strList);
        logHelper.writeLog();
    }
}

/*
 * $Log$
 */
