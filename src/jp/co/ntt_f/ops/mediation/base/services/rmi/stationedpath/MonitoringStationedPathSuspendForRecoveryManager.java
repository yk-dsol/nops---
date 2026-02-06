package jp.co.ntt_f.ops.mediation.base.services.rmi.stationedpath;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.mediation.base.services.eis.monitoring.MonitoringStationedPathManager;
/**
 * <p>[概 要] 通信・監視間常駐パス送信中断(ノード切り戻しに伴う)要求を受けた際に実行する処理の実装を提供します。</p>
 * <p>[詳 細] 処理の詳細については以下のとおりとします。</p>
 * <ol type="1">
 * <li>機能実行ログ（依頼）を出力します。</li>
 * <li>常駐パスマネージャーのノード切り戻しに伴う
 *     電文送受信の中断処理を実行します。</li>
 * <li>機能実行ログ（応答）を出力します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic Server 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public class MonitoringStationedPathSuspendForRecoveryManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringStationedPathSuspendForRecoveryManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = "通信・監視間常駐パス送信中断機能（サーバ）";

    /**
     * 依頼元機能名(処理名)です。
     */
    private static final String REQUESTER_NAME = "通信・監視間常駐パス送信中断機能（クライアント）";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitoringStationedPathSuspendForRecoveryManager() {
    }

    /**
     * <p>[概 要] 通信・監視間常駐パス送信中断(ノード切り戻しに伴う)の要求を受けた際に実行する処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 要求電文
     * @param resMsg 応答電文
     */
    public void doMain(
            ReqStationedPathSuspendForRecoveryBO reqMsg,
            ResStationedPathSuspendForRecoveryBO resMsg
    ) {

        // 機能実行ログ（依頼）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        execLogHelper.setRequesterName(REQUESTER_NAME);
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(reqMsg.toString());
        execLogHelper.writeLog();

        MonitoringStationedPathManager stationedPathManager = MonitoringStationedPathManager.getInstance();

        boolean result = stationedPathManager.suspendForRecovery();

        // 結果を応答に設定
        if (result) {
            resMsg.setStatus(ProcessResultConstants.NORMAL);
        } else {
            resMsg.setStatus(ProcessResultConstants.REFUSE);
        }
        // 機能実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(resMsg.toString());
        execLogHelper.writeLog();

    }

}

/*
 * $Log: MonitoringStationedPathSuspendForRecoveryManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
