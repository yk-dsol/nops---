package jp.co.ntt_f.ops.base.services.rmi.switchback;

import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
//CWK2-0071FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.mediation.base.services.eis.monitoring.MonitoringStationedPathManager;
import jp.co.ntt_f.ops.message.eis.base.SwitchbackBO;
import jp.co.ntt_f.ops.message.eis.base.items.SwitchBackGroupLeaderFlag;
import jp.co.ntt_f.ops.message.eis.base.items.SwitchBackTarget;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

//CWK2-0071FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;

/**
 * <p>[概 要] 監視サーバ切戻要求を受けた際に実行する処理の実装を提供します。</p>
 * <p>[詳 細] 処理の詳細については以下のとおりとします。</p>
 * <ol type="1">
 * <li>機能実行ログ（依頼）を出力します。</li>
 * <li>常駐パスマネージャーの強制送信(切戻電文)を実行します。</li>
 * <li>機能実行ログ（応答）を出力します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0071FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 * @author 2006/08/03 重井 真 CWK2-0071FC2 メッセージ種別変更
 */
public class MonitoringSwitchbackManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringSwitchbackManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = "監視サーバ切戻機能（サーバ）";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String REQUESTER_NAME = "監視サーバ切戻機能（クライアント）";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitoringSwitchbackManager.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitoringSwitchbackManager() {
    }

    /**
     * <p>[概 要] サーバ切戻の要求を受けた際に実行する処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 要求電文
     * @param resMsg 応答電文
     */
    public void doMain(
            ReqMonitoringSwitchbackBO reqMsg,
            ResMonitoringSwitchbackBO resMsg
    ) {

        // 機能実行ログ（依頼）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        execLogHelper.setRequesterName(REQUESTER_NAME);
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(reqMsg.toString());
        execLogHelper.writeLog();

        executeStationedPathManager(reqMsg, resMsg);

        // 機能実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(resMsg.toString());
        execLogHelper.writeLog();

    }

    /**
     * <p>[概 要] 常駐パスマネージャーの各メソッドを順次実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 要求電文
     * @param resMsg 応答電文
     */
    private void executeStationedPathManager(ReqMonitoringSwitchbackBO reqMsg
                                            , ResMonitoringSwitchbackBO resMsg) {

        MonitoringStationedPathManager stationedPathManager = MonitoringStationedPathManager.getInstance();

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "強制送信(切戻電文) 開始");
        }
        // 強制送信(切戻電文)
        SwitchbackBO switchbackMessage = new SwitchbackBO();
        switchbackMessage.setEisMessageId(SwitchbackBO.MESSAGE_ID);
        switchbackMessage.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
        switchbackMessage.setSwitchBackTarget(new SwitchBackTarget(reqMsg.getSwitchBackTarget()));
        switchbackMessage.setSwitchBackGroupLeaderFlag(new SwitchBackGroupLeaderFlag(reqMsg.isGroupLeaderFlag()));

        try {
            stationedPathManager.sendCompulsorily(switchbackMessage);
        } catch (ComwareEisConnectionException e) {
            //CWK2-0071FC2 修正行
            //writeFatalErrorLog("LJ03001", e);
            writeWarningLog("LJ03001", e);
            resMsg.setStatus(ProcessResultConstants.ERROR);
            return;
        }
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "強制送信(切戻電文) 終了");
        }

        resMsg.setStatus(ProcessResultConstants.NORMAL);
        return;
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0071FC2 対応により削除。</p>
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
     * <p>[履 歴] CWK2-0071FC2 対応により追加。</p>
     * @param messageId メッセージ ID
     * @param t 警告ログの出力原因となった例外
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
 * $Log: MonitoringSwitchbackManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
