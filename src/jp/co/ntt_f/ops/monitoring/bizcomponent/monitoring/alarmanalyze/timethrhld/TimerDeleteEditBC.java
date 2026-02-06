package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.timethrhld;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitortimermanage.monitortimermanage.MonitorTimerSetupBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.TimerSetupInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] タイマ削除処理クラスです。</p>
 * <p>[詳 細] タイマ設定電文を生成し、監視タイマ管理機能に送信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
public class TimerDeleteEditBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimerDeleteEditBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 地気情報をコンテキストにマッピングする際のキーです。
     */
    public static final String RESETUP_MSG_KEY = "RESETUP_MSG_KEY";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "GenRestConfirmBC";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TimerDeleteEditBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TimerDeleteEditBC(BusinessComponentContext context) {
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

        // タイムアウト電文の取得します。
        TimeThrhldTimeoutBO timeoutBO = (TimeThrhldTimeoutBO)context.get(TimeThrhldTimeoutBO.MESSAGE_KEY);

        TimeThrhldTimeoutBO timeoutInfoBO = new TimeThrhldTimeoutBO();
        timeoutInfoBO.setOpcSbtCd(timeoutBO.getOpcSbtCd());
        timeoutInfoBO.setBillId(timeoutBO.getBillId());

        TimerSetupInfoBO setupInfoBO = new TimerSetupInfoBO();

        setupInfoBO.setFuncId(FunctionConstants.TIMER_THRHLD_MANAGE_ID);
        setupInfoBO.setBillId(timeoutBO.getBillId());
        setupInfoBO.setTimeoutDt(null);
        setupInfoBO.setStartBC(new TimeThrhldTimeoutBT());
        setupInfoBO.setOpcSbtCd(timeoutBO.getOpcSbtCd());

        if (MHH.isDebug()) {
            MHH.debug("|" + FUNCTION_NAME
                      + "|タイマ設定電文(削除)| >>> \n" + setupInfoBO.toString());
        }
        // タイマの削除処理を行います。
        context.put(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY, setupInfoBO);
        MonitorTimerSetupBC monitorTimerSetupBC = new MonitorTimerSetupBC(null);
        monitorTimerSetupBC.action();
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
 * $Log: TimerDeleteEditBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
