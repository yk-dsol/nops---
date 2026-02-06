package jp.co.ntt_f.ops.base.services.rmi.switchback;

//CWK2-0241PT2 追加開始
import jp.co.nttcom.parts.string.ComwarePrimitiveCheckException;
import jp.co.nttcom.parts.string.PrimitiveChecker;
//CWK2-0241PT2 追加終了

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
 * <p>[概 要] サーバ切戻要求を受けた際に実行する処理の実装を提供します。</p>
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
 * <p>[履 歴] CWK2-0241PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 * @author 2006/06/28 重井 真 CWK2-0241PT2 故障対応
 */
public class SwitchbackManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SwitchbackManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = "サーバ切戻機能（サーバ）";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String REQUESTER_NAME = "サーバ切戻機能（クライアント）";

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
    public SwitchbackManager(String newServerKbn) {
        this.serverKbn = newServerKbn;
    }

    /**
     * <p>[概 要] サーバ切戻の要求を受けた際に実行する処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 要求電文
     * @param resMsg 応答電文
     */
    public void doMain(
            ReqSwitchbackBO reqMsg,
            ResSwitchbackBO resMsg
    ) {

        //CWK2-0241PT2 追加開始
        try {
            validate(reqMsg);
        } catch (ComwarePrimitiveCheckException e) {
            writeFatalErrorLog(FUNCTION_NAME, AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID), e);
            resMsg.setStatus(ProcessResultConstants.ERROR);
            return;
        }
        //CWK2-0241PT2 追加終了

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
            result = seManager.executeEventFlow(getSwitchbackEventId(), context);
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
     * <p>[概 要] 要求電文の内容を検証します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0241PT2 対応により追加。</p>
     * @param reqMsg 要求電文
     * @throws ComwarePrimitiveCheckException 要求電文の内容が不正な場合
     */
    private void validate(ReqSwitchbackBO reqMsg) throws ComwarePrimitiveCheckException {

        if (reqMsg == null) {
            throw new ComwarePrimitiveCheckException("Request message is null");
        }

        String target = reqMsg.getSwitchBackTarget();

        PrimitiveChecker.checkString(target, 1, Integer.MAX_VALUE);

        String hostAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);

        // 切戻対象サーバに自ホストを指定することはできない
        if (target.equals(hostAddress)) {
            throw new ComwarePrimitiveCheckException("The target server must be an other server");
        }

    }

    /**
     * <p>[概 要] ビジネスコンポーネントのコンテキストを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 要求電文
     * @return 生成したコンテキスト
     */
    private BusinessComponentContext createBusinessComponentContext(ReqSwitchbackBO reqMsg) {

        BusinessComponentContext context = new BusinessComponentContext();

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        Integer opcSbtCd = new Integer(dscProxy.getPrimaryOpcSbtCd());

        String hostAddress = reqMsg.getSwitchBackTarget();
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
    private String getSwitchbackEventId() {
        return "E" + serverKbn + "11";
    }
}

/*
 * $Log: SwitchbackManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
