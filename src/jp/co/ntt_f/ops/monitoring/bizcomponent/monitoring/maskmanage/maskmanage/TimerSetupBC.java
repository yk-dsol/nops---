package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitortimermanage.monitortimermanage.MonitorTimerSetupBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.TimerSetupInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報情報電文受信時のタイマ設定処理を行うビジネスコンポーネントです。</p>
 * <p>[詳 細] 警報情報電文受信時の処理です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class TimerSetupBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimerSetupBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "タイマ設定処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TimerSetupBC.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TimerSetupBC(BusinessComponentContext context) {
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

        MHH.debug(FUNCTION_NAME + " 開始");


        // コンテキストから東西OPC識別CDを取得します。
        Integer opcSbtCd = (Integer)context.get(MaskManageMsgKeyConstants.OPC_KEY);

        // コンテキストからタイマ設定値ワークを取り出します。
        TimerValWorkAreaBO timerWork
            = ((MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY)).getTimerVal();
        // タイマ設定値ワークからタイマ設定値ワークグループのリストを取り出します。
        ArrayList timerValList = timerWork.getTimerValList();

        // リスト中の各ビルIDについて、処理をしていきます。
        for (int bilIndex = 0; bilIndex < timerValList.size(); bilIndex++) {

            TimerValWorkGroupBO timerVal = (TimerValWorkGroupBO)timerValList.get(bilIndex);

            // タイマ設定日時が初期値(NULL)の場合は処理しません。
            if (timerVal.getTimerSetupDate() != null) {
                // タイマ設定電文を生成します。
                TimerSetupInfoBO timerSetupInfo = new TimerSetupInfoBO();

                timerSetupInfo.setFuncId(FunctionConstants.MSK_MANAGE_ID);  // 機能ID
                timerSetupInfo.setBillId(timerVal.getBilId());              // ビルID
                timerSetupInfo.setTimeoutDt(timerVal.getTimerSetupDate());  // タイマ設定日時
                timerSetupInfo.setStartBC(new MaskManageTimeoutBT());    // 起動用BT
                timerSetupInfo.setOpcSbtCd(opcSbtCd.intValue());            // 東西OPC識別CD

                // コンテキストにタイマ設定電文をセットして、監視タイマ管理機能の処理を実行します。
                context.put(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY, timerSetupInfo);
                IBusinessComponent monitorTimer = new MonitorTimerSetupBC(context);
                monitorTimer.action();
            }
        }

        MHH.debug(FUNCTION_NAME + " 終了");
    }

}

/*
 * $Log: TimerSetupBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
