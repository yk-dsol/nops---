package jp.co.ntt_f.ops.base.services.rmi.healthcheck;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.healthcheck.ServerHealthCheckManager;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;

/**
 * <p>[概 要] 外部サービスとして提供するサーバ間ヘルスチェック中断処理の実装です。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>機能実行ログ（依頼）を出力します。</li>
 * <li>サーバ間ヘルスチェックマネージャに対してサーバ間ヘルスチェックの中断を要求します。</li>
 * <li>機能実行ログ（応答）を出力します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class ServerHealthCheckSuspendManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServerHealthCheckSuspendManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME
        = "サーバ間ヘルスチェック中断機能（サーバ）";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String REQUESTER_NAME
        = "サーバ間ヘルスチェック中断機能（クライアント）";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ServerHealthCheckSuspendManager() {
    }

    /**
     * <p>[概 要] 外部サービスとして提供するサーバ間ヘルスチェック中断処理の実装です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg サーバ間ヘルスチェック中断要求電文
     * @param resMsg サーバ間ヘルスチェック中断応答電文
     */
    public void doMain(
        ReqServerHealthCheckSuspendBO reqMsg,
        ResServerHealthCheckSuspendBO resMsg
    ) {

        // 機能実行ログ（依頼）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        execLogHelper.setRequesterName(REQUESTER_NAME);
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(reqMsg.toString());
        execLogHelper.writeLog();

        ServerHealthCheckManager hchkManager = ServerHealthCheckManager.getInstance();

        boolean result = hchkManager.suspend();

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
 * $Log: ServerHealthCheckSuspendManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
