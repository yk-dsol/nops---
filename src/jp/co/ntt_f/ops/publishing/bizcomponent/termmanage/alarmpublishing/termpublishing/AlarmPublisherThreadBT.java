package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.sql.SQLException;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmNoticeBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBT;
import jp.co.nttcom.parts.concurrent.ThreadWork;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;

/**
 * <p>[概 要] 端末配信スレッド機能です。</p>
 * <p>[詳 細] 配信の必要有無を確認し、警報を配信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2007/1/29  v2_2-18 変更
 *            2020/12/22 III-V2-2 変更。</p>
 * <p>Copyright(c) 2005,2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 戸谷 孝太郎
 * @author 2007/1/26  山田 直樹 v2_2-18変更
 * @author 2020/12/22 陳 ろ III-V2-2 変更。
 * @see AbstractPublishingBT
 */
public final class AlarmPublisherThreadBT extends AbstractPublishingBT implements ThreadWork {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末配信機能";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AlarmPublisherThreadBT.class);

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 端末情報です。
     */
    private  TerminalBO termInfo;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmPublisherThreadBT() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmPublisherThreadBT(BusinessComponentContext context) {
        super(context);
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
     * <p>[概 要] 当クラスを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void execute() {
        try {
            action();

        } catch (BusinessComponentException bcEx) {
            writeFatalLog(bcEx);

        } catch (EscapeBusinessComponentException escEx) {

        } finally {
            try {
                // 未配信警報を配信
                nextAlarmPublish(termInfo.getTermId());

            } catch (BusinessComponentException bcEx) {
                writeFatalLog(bcEx);

            } catch (EscapeBusinessComponentException escEx) {

            }
        }
    }

    /**
     * <p>[概 要] 端末配信機能を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始<<<<<<<<");
        }

        termInfo = (TerminalBO)context.get(TerminalBO.TERM_INFO);
        ICsMessage message = (ICsMessage)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;

        try {
            conn = dscProxy.getDBConnection(message.getOpcSbtCd());

            if (conn == null) {
                connectTimeOutErrorLog();
                return;
            }

            context.put(DB_CONNECTION_KEY, conn);

            //v2_2-18 変更開始
            //AlarmPublisherThreadBC threadBC = new AlarmPublisherThreadBC(context);
            //threadBC.action();
            if (MHH.isDebug()) {
                MHH.debug("電文メッセージID【" + message.getMessageId() + "】");
            }

            if (message.getMessageId().equals(AlarmBO.MONITORING_MESSAGE_ID)) {
                AlarmPublisherThreadBC threadBC = new AlarmPublisherThreadBC(context);
                threadBC.action();
            // III-V2-2 追加開始
            } else if ((ConfirmAlarmNoticeBO.MONITORING_MESSAGE_ID).equals(message.getMessageId())) {
                ConfirmAlarmPublisherThreadBC threadBC = new ConfirmAlarmPublisherThreadBC(context);
                threadBC.action();
            // III-V2-2 追加終了
            } else {
                PowerfailPublisherThreadBC threadBC = new PowerfailPublisherThreadBC(context);
                threadBC.action();
            }
            //v2_2-18 変更終了

            conn.commit();

        } catch (SQLException sqlEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);

        } catch (BusinessComponentException bcEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw bcEx;

        } catch (EscapeBusinessComponentException escEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw escEx;

        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException closeEx) {
                    writeWarningLog(closeEx);
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] 未配信警報を配信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termId 端末管理ID
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void nextAlarmPublish(String termId)
            throws BusinessComponentException, EscapeBusinessComponentException {

        AlarmPublisherBC publisher = AlarmPublisherManager.getInstance().getAlarmPublisher(termId);

        try {
            // 端末配信機能をロック
            publisher.acquire();

            BusinessComponentContext context = new BusinessComponentContext();
            context.put(AlarmPublisherBC.REQUEST_FUNCTION_ID, AlarmPublisherBC.ALARM_PUBLISHER);
            publisher.setBusinessComponentContext(context);
            publisher.action();

        } catch (InterruptedException e) {
            throw new EscapeBusinessComponentException();
        // 端末配信機能をロック解除
        } finally {
            publisher.release();
        }

    }

    /**
     * <p>[概 要] コネクション取得異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void connectTimeOutErrorLog() {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);

        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 予期できないシステム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 例外
     */
    private void writeFatalLog(Exception e) {

        FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                getFunctionName(),
                null,
                new BusinessComponentException(e.getMessage(), e)
                );

        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(Exception e) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setException(e);
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(RELEASE_ERROR);

        logHelper.writeLog();
    }
}

/*
 * $Log$
 */
