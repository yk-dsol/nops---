package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.alarmtimemanage;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmTimerManageBO;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.SupportAlarmAnalyzeLogUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラームタイマ管理機能ビジネストランザクションです。</p>
 * <p>[詳 細] 警報契機の設定に該当するアラームタイマ情報を登録する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福
 */
public class AlarmTimerManageBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmTimerManageBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラームタイマ登録機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmTimerManageBT.class);

    /**
     * 電文異常ログのメッセージID です。
     */
    private static final String BO_ERROR = "LZ00105";

    /**
     * 開始ログのメッセージID です。
     */
    private static final String START = "LZ00106";

    /**
     * 終了ログのメッセージID です。
     */
    private static final String END = "LZ00107";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * クラスの名です。
     */
    private static final String CLASSNAME = "AlarmTimerManageBT";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmTimerManageBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();
        // 開始ログを出力する
        log.writeStartLog(context, FUNCTION_NAME, START, CLASSNAME);

        SComAlarmTimerManageBO alarmTimerManage = null;

        if (context.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof AlarmTimerSetBO) {

            if (MHH.isDebug()) {
                MHH.debug(context.get(ICsMessage.REQUEST_MESSAGE_KEY).getClass().getName() + "ビオを取得します。");
                MHH.debug(context.get(ICsMessage.REQUEST_MESSAGE_KEY).getClass().getName() + "の情報は"
                        + context.get(ICsMessage.REQUEST_MESSAGE_KEY).toString());
            }

            // 取得したビジネスオブジェクトビオの変更をする。
            // アラーム管理機能から渡るのビジネスオブジェクトビオ
            AlarmTimerSetBO alarmTimerBo = (AlarmTimerSetBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            alarmTimerManage = new SComAlarmTimerManageBO(alarmTimerBo);

            alarmTimerManage.setAlmsId(alarmTimerBo.getAlmsId());
            alarmTimerManage.setTuchiMtm(alarmTimerBo.getTuchiMtm());
            alarmTimerManage.setTaiouId(alarmTimerBo.getTaiouId());
        } else if (context.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof AlarmTimerChangeBO) {

            if (MHH.isDebug()) {
                MHH.debug(context.get(ICsMessage.REQUEST_MESSAGE_KEY).getClass().getName() + "ビオを取得します。");
                MHH.debug(context.get(ICsMessage.REQUEST_MESSAGE_KEY).getClass().getName() + "の情報は"
                        + context.get(ICsMessage.REQUEST_MESSAGE_KEY).toString());
            }

            // 取得したビジネスオブジェクトビオの変更をする。
            // (業務サーバ）アラーム設定変更依頼から渡るのビジネスオブジェクトビオ
            AlarmTimerChangeBO alarmChange = (AlarmTimerChangeBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            alarmTimerManage = new SComAlarmTimerManageBO(alarmChange);

            alarmTimerManage.setAlmsId(alarmChange.getAlmsId());
            alarmTimerManage.setTuchiMtm(alarmChange.getTuchiMtm());
            alarmTimerManage.setTaskId(alarmChange.getTaskId());
            alarmTimerManage.setTaiouId(alarmChange.getTaiouId());
            alarmTimerManage.setTuchiIntval(alarmChange.getTuchiIntval());

        } else {
            // 不正電文受信ログを出力する。
            log.writeFatalLog(context, FUNCTION_NAME, BO_ERROR);
            return;
        }

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // データコネクション
        DBConnection conn = null;

        try {
            // コネクションの取得 ※4
            conn = dscProxy.getDBConnection(alarmTimerManage.getOpcSbtCd());
            if (conn == null) {     // ※5
                log.writeFatalLog(context, FUNCTION_NAME, CONNECTION_TIMEOUT_ERROR);

                throw new EscapeBusinessComponentException();
            } else if (OpcStateManager.getGekijinFlg(conn, alarmTimerManage.getOpcSbtCd())
                    == GekijinFlgConstants.CHANGE_DELIVERY) {
                // 激甚エラー

                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(alarmTimerManage.getUserId());
                logHelper.setMessageId("LZ00118");
                logHelper.writeLog();

                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, alarmTimerManage);
                throw new EscapeBusinessComponentException();

            }
            // ビジネスオブジェクトの格納
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, alarmTimerManage);
            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);
            // BC実行
            AlarmTimerSetBC bc = new AlarmTimerSetBC(context);
            bc.action();
            conn.commit();
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }

            // 終了ログを出力する。
            log.writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);
        }

    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {
        AbstractNodeMessage req =
            (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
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
}

/*
 * $Log: AlarmTimerManageBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
