package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.dispatcher;

import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
//CWK2-0047FC2 修正開始
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
//CWK2-0047FC2 修正終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.PowerfailBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.AlarmPublisherBC;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.InitLoadBilAlarmAccumulaterManager;

/**
 * <p>[概 要] 配信先振分機能のコンポーネントクラスです。</p>
 * <p>[詳 細] 配信する端末を検索し、端末配信機能に警報の配信を依頼します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/8/7 CWK2-0047FC2 対応。
 *            2007/1/29 v2_2-18 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.7 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/8/7  上間 祐芳 CWK2-0047FC2 メッセージ種別修正
 * @author 2007/1/29 山田 直樹 v2_2-18 変更
 * @see AbstractPublishingBC
 */
public final class AlarmDispatcherBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmDispatcherBC.java,v 1.7 2017/06/19 02:30:50 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "配信先振分処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmDispatcherBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AlarmDispatcherBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 配信先振分処理を実行します。</p>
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
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 警報電文を取得
        //v2_2-18 変更開始
        //AlarmBO alarm = (AlarmBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        AlarmBO alarm = new AlarmBO();
        PowerfailBO powerfailAlarm = new PowerfailBO();
        AbstractCsMessage message = (AbstractCsMessage)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("電文メッセージID【" + message.getMessageId() + "】");
        }

        // メッセージIDから電文の型を設定
        if (message.getMessageId().equals(AlarmBO.MONITORING_MESSAGE_ID)) {
            if (MHH.isDebug()) {
                MHH.debug("非同期警報電文【" + alarm.toString() + "】");
            }
            alarm = (AlarmBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        } else {
            powerfailAlarm = (PowerfailBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            if (MHH.isDebug()) {
                MHH.debug("停電警報電文【" + powerfailAlarm.toString() + "】");
            }
            // 検索、判定用パラメータを設定
            alarm.setScCd(powerfailAlarm.getScCd());
            alarm.setEigyoCd(powerfailAlarm.getEigyoCd());
            alarm.setSitenCd(powerfailAlarm.getSitenCd());
            alarm.setBillId(powerfailAlarm.getBillId());
        }

        //v2_2-18 変更終了


        // 配信先端末を検索
        List resultAl = null;
        ISelectDataAccessObject selPublishTerm = new SelectChargeTerminalDAO();

        try {
            resultAl = (ArrayList)selPublishTerm.select(conn, alarm);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 配信対象の端末が無い場合
        if (resultAl.size() == 0) {
            if (MHH.isDebug()) {
                MHH.debug("配信対象の端末はありません");
            }
            return;
        }


        // 端末配信管理機能を取得
        AlarmPublisherManager publishManager = AlarmPublisherManager.getInstance();

        // 初期ロード中ビル警報蓄積管理機能を取得
        InitLoadBilAlarmAccumulaterManager accumulaterManager = InitLoadBilAlarmAccumulaterManager.getInstance();

        AlarmPublisherBC publisher;
        TerminalBO termInfo;
        BusinessComponentContext passContext;
        // v2_2-18追加行
        boolean isInitLoadBilFlg = true;

        for (int i = 0; i < resultAl.size(); i++) {
            termInfo = (TerminalBO)resultAl.get(i);

            // 配信対象端末の端末配信機能を取得
            publisher = publishManager.getAlarmPublisher(termInfo.getTermId());

            if (publisher != null) {
                // 初期ロード中のビルで無い場合
                // v2_2-18変更開始
                //if (!accumulaterManager.isInitLoadBil(termInfo, alarm)) {
                if (message.getMessageId().equals(AlarmBO.MONITORING_MESSAGE_ID)) {
                    isInitLoadBilFlg = accumulaterManager.isInitLoadBil(termInfo, alarm);
                } else {
                    isInitLoadBilFlg = accumulaterManager.isInitLoadBil(termInfo, powerfailAlarm);
                }

                if (!isInitLoadBilFlg) {
                // v2_2-18変更終了
                    try {
                        // 端末配信機能をロック
                        publisher.acquire();

                        passContext = new BusinessComponentContext();
                        passContext.put(AlarmPublisherBC.REQUEST_FUNCTION_ID, AlarmPublisherBC.ALARM_DISPATCHER);
                        //v2_2-18 変更開始
                        //passContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, alarm.clone());
                        if (message.getMessageId().equals(AlarmBO.MONITORING_MESSAGE_ID)) {
                            if (MHH.isDebug()) {
                                MHH.debug("非同期警報電文コンテキスト設定");
                            }
                            passContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, alarm.clone());
                        } else {
                            if (MHH.isDebug()) {
                                MHH.debug("停電警報電文コンテキスト設定");
                            }
                            passContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, powerfailAlarm.clone());
                        }
                        //v2_2-18 変更終了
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
                        MHH.debug("端末 " + ((TerminalBO)resultAl.get(i)).getTermId() + " の警報配信の依頼を完了しました。");
                    }
                }

            } else {
                //CWK2-0047FC2 修正開始
//                writeErrorLog(context, "LB01002", null, new String[]{termInfo.getTermId()});
                if (MHH.isDebug()) {
                    MHH.debug("配信対象端末の端末配信機能取得失敗");
                }
                writeInformationLog("LB01002", new String[]{termInfo.getTermId()});
                //CWK2-0047FC2 修正終了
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
     //CWK2-0047FC2 修正開始
//     private void writeErrorLog(BusinessComponentContext context, String messageId, Throwable e, String[] strList) {
     private void writeInformationLog(String messageId, String[] strList) {
     //CWK2-0047FC2 修正終了

        //CWK2-0047FC2 修正開始
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setException(e);
        InformationLogHelper logHelper = new InformationLogHelper();
        //CWK2-0047FC2 修正終了
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(strList);

        logHelper.writeLog();
    }
}

/*
 * $Log: AlarmDispatcherBC.java,v $
 * Revision 1.7  2017/06/19 02:30:50  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - 初期ロード関連.xlsのNo.10の反映
 *
 */
