package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitortimermanage.monitortimermanage;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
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
 * <p>[概 要] 監視タイマ再設定処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] タイマ再設定フラグを判定し、監視タイマ管理テーブルの削除、または、
 *            監視タイマ設定処理クラスを実行します。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/08 CWK2-0043 FC2 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/08/08 鈴木 加奈 CWK2-0043 FC2 故障対応
 */
public final class MonitorTimerResetupBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorTimerResetupBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視タイマ再設定処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MonitorTimerResetupBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorTimerResetupBC(BusinessComponentContext context) {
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

        // タイマ設定電文取得
        TimerSetupInfoBO timerSetupInfo =
            (TimerSetupInfoBO)context.get(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY);

        // タイマ再設定フラグ
        int timerResetupFlg = timerSetupInfo.getTimerResetupFlg();

        // 更新の場合
        if (timerResetupFlg == TimerResetupFlgConstants.UPDATE_NORMAL) {

            // 監視サーバ設定処理
            IBusinessComponent bc = new MonitorTimerSetupBC(context);
            bc.action();

        // 削除の場合
        } else if (timerResetupFlg == TimerResetupFlgConstants.DELETE_NORMAL
                    || timerResetupFlg == TimerResetupFlgConstants.DELETE_TRBL) {

            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // タイムアウト電文取得
            TimeoutInfoBO timeoutInfoBO =
                (TimeoutInfoBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

            String funcId = timeoutInfoBO.getFuncId();
            String billId = timeoutInfoBO.getBillId();

            // 削除（異常）
            if (timerResetupFlg == TimerResetupFlgConstants.DELETE_TRBL) {

                // ログ出力 「次回タイムアウト日時の取得ができなかったため、タイマ管理機能へ登録できませんでした。」
                // CWK2-0043 FC2 修正行
                //writeErrorLog("LA00022", new String[]{funcId, billId, timeoutInfoBO.getCurrentTaskId()});
                writeWarningLog("LA00022", new String[]{funcId, billId, timeoutInfoBO.getCurrentTaskId()});
            }

            // IPアドレス取得
            IpAddressBO ipAddress = new IpAddressBO();
            ipAddress.setIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));

            if (MHH.isDebug()) {
                MHH.debug("IPアドレス ipAddress " + ipAddress.toString());
            }

            // 監視サーバ情報取得処理
            MonitorServerInfoGetDAO monitorServerInfoGetDAO = new MonitorServerInfoGetDAO(null);
            List lstMonitorSV;
            try {
                lstMonitorSV = (List)monitorServerInfoGetDAO.select(conn, ipAddress);
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

            if (lstMonitorSV.isEmpty()) {
                writeNoDataLog(new String[]{"サーバ管理テーブル", "IPアドレス = " + ipAddress.getIpAddress()});
                throw new EscapeBusinessComponentException();
            }

            // サーバ管理ID取得
            ServermIdBO servermIdBO = (ServermIdBO)lstMonitorSV.get(0);
            if (MHH.isDebug()) {
                MHH.debug("サーバ管理ID servermId " + servermIdBO.toString());
            }

            KansiTimerInfoBO kansiTimerInfoBO = new KansiTimerInfoBO();

            kansiTimerInfoBO.setFuncId(funcId);                             // 機能ID
            kansiTimerInfoBO.setBillId(billId);                             // ビルID
            kansiTimerInfoBO.setServermId(servermIdBO.getServermId());      // サーバ管理ID

            if (MHH.isDebug()) {
                MHH.debug("監視タイマ管理削除情報 kansiTimerInfoBO " + kansiTimerInfoBO.toString());
            }

            // 監視タイマ管理削除処理
            try {

                KansiTimerDeleteDAO kansiTimerDeleteDAO = new KansiTimerDeleteDAO(null);
                kansiTimerDeleteDAO.delete(conn, kansiTimerInfoBO);

            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了");
        }
    }

}

/*
 * $Log: MonitorTimerResetupBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
