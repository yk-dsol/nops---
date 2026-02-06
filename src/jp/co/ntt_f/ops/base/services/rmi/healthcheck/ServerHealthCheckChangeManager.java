package jp.co.ntt_f.ops.base.services.rmi.healthcheck;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.healthcheck.ServerHealthCheckManager;
import jp.co.ntt_f.ops.base.services.healthcheck.bizcomponent.SecondaryServerInfoBO;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;

/**
 * <p>[概 要] 外部サービスとして提供するプライマリサーバ変更処理の実装です。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>機能実行ログ（依頼）を出力します。</li>
 * <li>サーバ間ヘルスチェックマネージャに対してプライマリサーバの変更を要求します。</li>
 * <li>機能実行ログ（応答）を出力します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class ServerHealthCheckChangeManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServerHealthCheckChangeManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = "プライマリサーバ変更機能（サーバ）";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String REQUESTER_NAME = "プライマリサーバ変更機能（クライアント）";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ServerHealthCheckChangeManager() {
    }

    /**
     * <p>[概 要] 外部サービスとして提供するプライマリサーバ変更処理の実装です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg プライマリサーバ変更要求電文
     * @param resMsg プライマリサーバ変更応答電文
     */
    public void doMain(
        ReqServerHealthCheckChangeBO reqMsg,
        ResServerHealthCheckChangeBO resMsg
    ) {

        // 機能実行ログ（依頼）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        execLogHelper.setRequesterName(REQUESTER_NAME);
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(reqMsg.toString());
        execLogHelper.writeLog();

        // 外部からのプライマリサーバ変更要求の場合はセカンダリサーバは
        // 常に自ホストとなる
        SecondaryServerInfoBO bo = new SecondaryServerInfoBO();
        bo.setIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
        bo.setHostNm(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_NAME));
        bo.setServerSbt(AdhocConfigMap.get(AdhocConfigMapKeys.SERVER_SBT));

        ServerHealthCheckManager hchkManager = ServerHealthCheckManager.getInstance();

        boolean result = hchkManager.changePrimaryServer(bo);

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
 * $Log: ServerHealthCheckChangeManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
