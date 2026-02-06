package jp.co.ntt_f.ops.mediation.bizcomponent.base.switchback;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
//CWK2-0073FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.base.services.eis.monitoring.MonitoringStationedPathManager;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.base.StationedPathRecoverBO;
import jp.co.ntt_f.ops.message.eis.base.SwitchbackFinishBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

//CWK2-0072FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;

/**
 * <p>[概 要] 常駐パスマネージャーの切断/接続処理及び強制送信(復旧電文)処理を実行するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0072FC2 対応。<br>
 *            CWK2-0073FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 * @author 2006/08/03 重井 真 CWK2-0072FC2 メッセージ種別変更
 * @author 2006/08/03 重井 真 CWK2-0073FC2 メッセージ種別変更
 */
public final class StationedPathReconnectBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StationedPathReconnectBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視サーバ切戻機能（サーバ）";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(StationedPathReconnectBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public StationedPathReconnectBC(BusinessComponentContext context) {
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
     * <p>[概 要] 常駐パスマネージャーの切断/接続処理及び強制送信(復旧電文)処理を実行を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        MonitoringStationedPathManager stationedPathManager = MonitoringStationedPathManager.getInstance();
        boolean result = false;
        // 切断/接続
        result = stationedPathManager.reconnectForRecovery();
        if (!result) {
            //CWK2-0073FC2 修正行
            //writeFatalErrorLog("LJ03003", null);
            writeWarningLog("LJ03003", null);
            return;
        }

        SwitchbackFinishBO switchbackFinishBO = (SwitchbackFinishBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        // グループリーダのみ復旧電文送信
        if (switchbackFinishBO.getSwitchBackGroupLeaderFlag().isGroupLeader()) {
            // 強制送信(復旧電文)
            StationedPathRecoverBO stationedPathRecoverMessage = new StationedPathRecoverBO();
            stationedPathRecoverMessage.setEisMessageId(StationedPathRecoverBO.MESSAGE_ID);
            stationedPathRecoverMessage.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
            try {
                stationedPathManager.sendCompulsorily(stationedPathRecoverMessage);
            } catch (ComwareEisConnectionException e1) {
                //CWK2-0072FC2 修正行
                //writeFatalErrorLog("LJ03002", e1);
                writeWarningLog("LJ03002", e1);
                return;
            }
        }
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }

    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0073FC2 対応により削除。</p>
     * @param messageID メッセージID
     * @param t Exception
     */
    //private void writeFatalErrorLog(String messageID, Throwable t) {
    //
    //    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
    //
    //    logHelper.setExecutorName(FUNCTION_NAME);
    //    logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
    //    logHelper.setMessageId(messageID);
    //    logHelper.setException(t);
    //
    //    logHelper.writeLog();
    //}

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0072FC2 対応により追加。</p>
     * @param messageId メッセージ ID
     * @param t 警告ログを出力する原因となった例外
     */
    private void writeWarningLog(String messageId, Throwable t) {

        WarningLogHelper logHelper = new WarningLogHelper();

        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId(messageId);
        logHelper.setException(t);

        logHelper.writeLog();
    }

}

/*
 * $Log: StationedPathReconnectBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
