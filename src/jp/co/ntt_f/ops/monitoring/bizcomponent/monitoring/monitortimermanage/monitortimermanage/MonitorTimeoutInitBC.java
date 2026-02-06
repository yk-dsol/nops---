package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitortimermanage.monitortimermanage;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.TimerResetupFlgConstants;
import jp.co.ntt_f.ops.monitoring.common.message.TimeoutInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.TimerSetupInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視タイムアウト初期処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] (以下を参照)</p>
 * <ol type="1">
 * <li>自タスクが自監視サーバで処理可能かどうかを判定します。<br>
 * 処理可能でなければ EscapeBusinessComponentException がスローされます。</li>
 * <li>自タスクＩＤが不正タスクか判定します。</li>
 * </ol>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/08 CWK2-0042 FC2 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/08/08 鈴木 加奈 CWK2-0042 FC2 故障対応
 */
public final class MonitorTimeoutInitBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorTimeoutInitBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視タイムアウト初期処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MonitorTimeoutInitBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorTimeoutInitBC(BusinessComponentContext context) {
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
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始");
        }

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // タイムアウト電文取得
            TimeoutInfoBO timeoutInfo = (TimeoutInfoBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
            if (MHH.isDebug()) {
                MHH.debug("タイムアウト電文 timeoutInfo " + timeoutInfo.toString());
            }

            String ipAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
            String funcId = timeoutInfo.getFuncId();
            String billId = timeoutInfo.getBillId();

            // 自監視サーバ判定条件情報設定
            MonitorServerJudgeBO monitorServerJudgeBO = new MonitorServerJudgeBO();
            monitorServerJudgeBO.setIpAddress(ipAddress);
            monitorServerJudgeBO.setFuncId(funcId);
            monitorServerJudgeBO.setBillId(billId);

            if (MHH.isDebug()) {
                MHH.debug("自監視サーバ判定条件情報 monitorServerJudgeBO " + monitorServerJudgeBO.toString());
            }
            // 自監視サーバ判定情報取得処理
            MonitorServerJudgeDAO monitorServerJudgeDAO = new MonitorServerJudgeDAO(null);
            List lst = (List)monitorServerJudgeDAO.select(conn, monitorServerJudgeBO);

            if (lst.size() <= 0) {
                // 「自監視サーバは自タスクが実行するべき監視サーバではないため、当処理を終了します。」
                writeWarningLog("LA00016", null);

                TimerSetupInfoBO timerSetupInfoBO =
                    (TimerSetupInfoBO)context.get(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY);

                timerSetupInfoBO.setTimerResetupFlg(TimerResetupFlgConstants.NON_TARGET);
                throw new EscapeBusinessComponentException();
            }
            // サーバ管理ID取得
            ServermIdBO servermIdBO = (ServermIdBO)lst.get(0);

            if (MHH.isDebug()) {
                MHH.debug("サーバ管理ID servermIdBO " + servermIdBO.toString());
            }
            // 不正なタスクでないかを確認
            if (!timeoutInfo.getCurrentTaskId().equals(servermIdBO.getTaskId())) {

                // CWK2-0042 FC2 修正行
                //writeWarningLog("LA00020", new String[]{timeoutInfo.getCurrentTaskId(), servermIdBO.getTaskId()});
                writeInfoLog("LA00020", new String[]{timeoutInfo.getCurrentTaskId(), servermIdBO.getTaskId()});

                TimerSetupInfoBO timerSetupInfoBO =
                    (TimerSetupInfoBO)context.get(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY);

                timerSetupInfoBO.setTimerResetupFlg(TimerResetupFlgConstants.NON_TARGET);
                throw new EscapeBusinessComponentException();
            }

            if (MHH.isDebug()) {
                MHH.debug("[" + timeoutInfo.getCurrentTaskId() + "]は正しいタイムアウトタスクです。");
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了");
        }
    }

}

/*
 * $Log: MonitorTimeoutInitBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
