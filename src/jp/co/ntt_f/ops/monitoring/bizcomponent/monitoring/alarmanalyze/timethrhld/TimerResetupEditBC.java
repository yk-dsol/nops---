package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.timethrhld;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.TimerResetupFlgConstants;
import jp.co.ntt_f.ops.monitoring.common.message.TimerSetupInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] タイマ再設定処理クラスです。</p>
 * <p>[詳 細] タイマ設定電文を生成し、監視タイマ管理機能に送信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class TimerResetupEditBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimerResetupEditBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 地気情報をコンテキストにマッピングする際のキーです。
     */
    public static final String RESETUP_MSG_KEY = "RESETUP_MSG_KEY";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "タイマ再設定処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TimerResetupEditBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TimerResetupEditBC(BusinessComponentContext context) {
        super(context);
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

        try {
            // タイムアウト電文の取得します。
            TimeThrhldTimeoutBO timeoutBO = (TimeThrhldTimeoutBO)context.get(TimeThrhldTimeoutBO.MESSAGE_KEY);

            // コネクションの取得を行います。
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 次回実行設定日時検索条件を格納します。
            TimeThrhldAlarmTimerBO alarmTimerBO = new TimeThrhldAlarmTimerBO();
            alarmTimerBO.setBillId(timeoutBO.getBillId());

            NextActSetupInfoSelectDAO nextActSetupDAO = new NextActSetupInfoSelectDAO(null);
            MHH.debug("NextActSetupInfoSelectDAO 起動：");
            List nextActSetupLst = (List)nextActSetupDAO.select(conn, alarmTimerBO);

            TimerSetupInfoBO setupInfoBO =
                (TimerSetupInfoBO)context.get(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY);

            setupInfoBO.setFuncId(FunctionConstants.TIMER_THRHLD_MANAGE_ID);
            setupInfoBO.setBillId(timeoutBO.getBillId());
            setupInfoBO.setStartBC(new TimeThrhldTimeoutBT());
            setupInfoBO.setOpcSbtCd(timeoutBO.getOpcSbtCd());

            TimeThrhldAlarmTimerBO rowNextActSetup = null;
            if (nextActSetupLst.size() > 0) {
                // 取得した次回実行設定日時を格納します。
                rowNextActSetup = (TimeThrhldAlarmTimerBO)nextActSetupLst.get(0);
            }

            if (rowNextActSetup != null && rowNextActSetup.getSikiTimoutDt() != null) {
                if (MHH.isDebug()) {
                    MHH.debug("|" + FUNCTION_NAME
                              + "|NextActSetupInfoSelectDAO 取得レコード数（" + nextActSetupLst.size() + "） ＞＞＞ \n"
                              + rowNextActSetup.toString());
                }

                setupInfoBO.setTimeoutDt(rowNextActSetup.getSikiTimoutDt());
                setupInfoBO.setTimerResetupFlg(TimerResetupFlgConstants.UPDATE_NORMAL);

                if (MHH.isDebug()) {
                    MHH.debug("|" + FUNCTION_NAME
                              + "|タイマ設定電文(再設定)| >>> \n" + setupInfoBO.toString());
                }

            } else {
                setupInfoBO.setTimerResetupFlg(TimerResetupFlgConstants.DELETE_NORMAL);
            }

            // タイマの再設定処理を行います。
            context.put(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY, setupInfoBO);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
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
}

/*
 * $Log: TimerResetupEditBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
