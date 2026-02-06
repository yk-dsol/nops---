package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.dispatcher;

import java.sql.SQLException;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
// III-V1-5-1 追加開始
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// III-V1-5-1 追加終了
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmNoticeBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBT;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;

/**
 * <p>[概 要] 配信先振分機能のトランザクションクラスです。</p>
 * <p>[詳 細] 配信する端末を検索し、端末配信機能に警報の配信を依頼します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/05 III-V1-5-1 変更
 *            2020/12/22 III-V2-2 変更。</p>
 * <p>Copyright(c) 2005,2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 戸谷 孝太郎
 * @author 2017/06/05 田頭 翼 III-V1-5-1 変更
 * @author 2020/12/22 陳 ろ III-V2-2 変更。
 * @see AbstractPublishingBT
 */
public final class AlarmDispatcherBT extends AbstractPublishingBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = PublishingFunctionNameConstants.ALARM_DISPATCHER;

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AlarmDispatcherBT.class);

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmDispatcherBT() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmDispatcherBT(BusinessComponentContext context) {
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
     * <p>[概 要] 配信先振分機能を実行します。</p>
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

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

        DBConnection conn = null;

        try {
            // III-V1-5-1 修正開始
            // conn = dscProxy.getPrimaryDBConnection();
            AbstractCsMessage message = (AbstractCsMessage)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            int opcSbtCd = message.getOpcSbtCd();
            if (MHH.isDebug()) {
                MHH.debug("東西OPC識別コード【" + opcSbtCd + "】");
            }
            // コネクションを取得
            if (OpsSbtCdConstants.EAST == opcSbtCd) {
                conn = dscProxy.getPrimaryDBConnection();
            } else {
                conn = dscProxy.getSecondaryDBConnection();
            }
            // III-V1-5-1 修正終了
            if (conn == null) {
                writeFatalLog();
                return;
            }

            context.put(DB_CONNECTION_KEY, conn);

            // III-V2-2 変更開始
            // AlarmDispatcherBC alarmDispatch = new AlarmDispatcherBC(context);
            // alarmDispatch.action();
            if (!(ConfirmAlarmNoticeBO.MONITORING_MESSAGE_ID).equals(message.getMessageId())) {
                // 警報消込通知電文以外の場合、配信先振分処理を呼び出す
                AlarmDispatcherBC alarmDispatch = new AlarmDispatcherBC(context);
                alarmDispatch.action();
            } else {
                // 警報消込通知電文の場合、警報消込配信先振分処理を呼び出す
                ConfirmAlarmDispatcherBC confirmAlarmDispatch = new ConfirmAlarmDispatcherBC(context);
                confirmAlarmDispatch.action();
            }
            // III-V2-2 変更終了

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
            MHH.debug("End " + this.getClass().getName());
        }
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void writeFatalLog() {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);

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
