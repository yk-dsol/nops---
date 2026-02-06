package jp.co.ntt_f.ops.publishing.base.services.rmi.reconnect;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.event.NoSuchEventException;
import jp.co.ntt_f.ops.base.services.event.SystemEventManager;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
/**
 * <p>[概 要] 配信サーバ再接続要求を受けた際に実行する処理の実装を提供します。</p>
 * <p>[詳 細] 処理の詳細については以下のとおりとします。</p>
 * <ol type="1">
 * <li>機能実行ログ（依頼）を出力します。</li>
 * <li>ビジネスコンポーネントのコンテキストを生成します。</li>
 * <li>コンテキストに値をバインドします。</li>
 * <li>システムイベントを実行します。</li>
 * <li>指定したシステムイベントが存在しない場合はシステム異常ログを
 *     出力します。</li>
 * <li>機能実行ログ（応答）を出力します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic Server 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public class PublishingReconnectManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PublishingReconnectManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = "配信サーバ再接続機能（サーバ）";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String REQUESTER_NAME = "配信サーバ再接続機能（クライアント）";

    /**
     * サーバ区分です。
     */
    private String serverKbn;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServerKbn サーバ区分
     */
    public PublishingReconnectManager(String newServerKbn) {
        this.serverKbn = newServerKbn;
    }

    /**
     * <p>[概 要] 配信サーバ再接続の要求を受けた際に実行する処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 要求電文
     * @param resMsg 応答電文
     */
    public void doMain(
            ReqPublishingReconnectBO reqMsg,
            ResPublishingReconnectBO resMsg
    ) {

        // 機能実行ログ（依頼）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        execLogHelper.setRequesterName(REQUESTER_NAME);
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(reqMsg.toString());
        execLogHelper.writeLog();

        // コンテキスト生成
        BusinessComponentContext context = createBusinessComponentContext(reqMsg);

        // システムイベント実行
        SystemEventManager seManager = SystemEventManager.getInstance();
        boolean result = false;
        try {
            result = seManager.executeEventFlow(getReconnectEventId(), context);
        } catch (NoSuchEventException e) {
            writeFatalErrorLog(FUNCTION_NAME, AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID), e);
            result = false;
        }
        // 結果を応答に設定
        if (result) {
            resMsg.setStatus(ProcessResultConstants.NORMAL);
        } else {
            resMsg.setStatus(ProcessResultConstants.ERROR);
        }
        // 機能実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(resMsg.toString());
        execLogHelper.writeLog();

    }

    /**
     * <p>[概 要] ビジネスコンポーネントのコンテキストを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 要求電文
     * @return 生成したコンテキスト
     */
    private BusinessComponentContext createBusinessComponentContext(ReqPublishingReconnectBO reqMsg) {

        BusinessComponentContext context = new BusinessComponentContext();

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        Integer opcSbtCd = new Integer(dscProxy.getPrimaryOpcSbtCd());

        String hostAddress = reqMsg.getReconnectTarget();
        String serverSbt = AdhocConfigMap.get(AdhocConfigMapKeys.SERVER_SBT);

        context.put(IBusinessComponent.OPC_SBT_CD_KEY, opcSbtCd);
        context.put(IBusinessComponent.HOST_ADDRESS_KEY, hostAddress);
        context.put(IBusinessComponent.SERVER_SBT_KEY, serverSbt);

        return context;
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param t システム異常ログの出力原因となった例外
     */
    private void writeFatalErrorLog(String functionName, String userId, Throwable t) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();

        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);

        logHelper.setMessageId("LZ00104");
        logHelper.setException(t);

        logHelper.writeLog();

    }

    /**
     * <p>[概 要] イベントIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベントID
     */
    private String getReconnectEventId() {
        return "E" + serverKbn + "13";
    }
}

/*
 * $Log: PublishingReconnectManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
