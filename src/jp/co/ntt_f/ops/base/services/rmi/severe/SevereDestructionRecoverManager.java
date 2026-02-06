package jp.co.ntt_f.ops.base.services.rmi.severe;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.event.NoSuchEventException;
import jp.co.ntt_f.ops.base.services.event.SystemEventManager;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.IDataSourceController;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;

/**
 * <p>[概 要] 激甚切戻要求を受けた際に実行する処理の実装を提供します。</p>
 * <p>[詳 細] 処理の詳細については以下のとおりとします。</p>
 * <ol type="1">
 * <li>機能実行ログ（依頼）を出力します。</li>
 * <li>ビジネスコンポーネントのコンテキストを生成します。</li>
 * <li>コンテキストに値をバインドします。</li>
 * <li>システムイベントを実行します。</li>
 * <li>指定したシステムイベントが存在しない場合はシステム異常ログを出力します。</li>
 * <li>機能実行ログ（応答）を出力します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public class SevereDestructionRecoverManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SevereDestructionRecoverManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = "激甚切戻機能（サーバ）";

    /**
     * 依頼元機能名(処理名)です。
     */
    private static final String REQUESTER_NAME = "激甚切戻機能（クライアント）";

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
    public SevereDestructionRecoverManager(String newServerKbn) {
        this.serverKbn = newServerKbn;
    }

    /**
     * <p>[概 要] 激甚切戻の要求を受けた際に実行する処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 要求電文
     * @param resMsg 応答電文
     */
    public void doMain(
        ReqRecoverBO reqMsg,
        ResRecoverBO resMsg
    ) {

        // 機能実行ログ（依頼）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(reqMsg.getUserId());
        execLogHelper.setRequesterName(REQUESTER_NAME);
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(reqMsg.toString());
        execLogHelper.writeLog();

        // ステータスを設定しておく
        resMsg.setStatus(ProcessResultConstants.NORMAL);

        // システムイベント実行用のコンテキストを生成する
        BusinessComponentContext context = createBusinessComponentContext(reqMsg);

        SystemEventManager seManager = SystemEventManager.getInstance();
        boolean result = false;

        // システムイベントを実行する
        try {
            result = seManager.executeEventFlow(getSevereEventId(reqMsg), context);
        } catch (NoSuchEventException e) {
            writeFatalErrorLog(FUNCTION_NAME, reqMsg.getUserId(), e);
        }

        if (!result) {
            resMsg.setStatus(ProcessResultConstants.ERROR);
        }

        // 機能実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(resMsg.toString());
        execLogHelper.writeLog();

    }

    /**
     * <p>[概 要] ビジネスコンポーネントのコンテキストを生成します。</p>
     * <p>[詳 細] システムイベントを実行するためのコンテキストに値を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 要求電文
     * @return 生成したコンテキスト
     */
    private BusinessComponentContext createBusinessComponentContext(ReqRecoverBO reqMsg) {

        BusinessComponentContext context = new BusinessComponentContext();

        context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(reqMsg.getRecvCentCd()));
        context.put(IBusinessComponent.GEKIJIN_FLG_KEY, new Integer(reqMsg.getSvreFlag()));
        context.put(SevereDestructionContextConstants.USER_ID_KEY, reqMsg.getUserId());
        context.put(SevereDestructionContextConstants.USER_KBN_KEY, new Integer(reqMsg.getUserKbnCd()));
        context.put(SevereDestructionContextConstants.IP_ADDRESS_KEY, reqMsg.getIpAddress());
        context.put(SevereDestructionContextConstants.COMPANY_NM_KEY, reqMsg.getCompanyNm());
        context.put(SevereDestructionContextConstants.BUSYO_NM_KEY, reqMsg.getBusyoNm());
        context.put(SevereDestructionContextConstants.USER_NAME_KEY, reqMsg.getUserName());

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
     * <p>[概 要] 要求電文からイベント ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 要求電文
     * @return イベント ID
     */
    private String getSevereEventId(ReqRecoverBO reqMsg) {

        StringBuffer eventId = new StringBuffer();
        eventId.append("E");
        eventId.append(serverKbn);

        switch (reqMsg.getSvreFlag()) {
        case 0: // 0：通常運用中
            IDataSourceController dsc = DataSourceControllerProxy.getInstance();
            int opcSbtCd = dsc.getPrimaryOpcSbtCd();

            if (opcSbtCd == reqMsg.getRecvCentCd()) {
                // 復旧センタ識別 CD がプライマリの東西 OPC 識別 CD と
                // 一致する場合は復旧センタでの激甚切戻処理となる
                eventId.append("90");
            } else {
                // 復旧センタ識別 CD がプライマリの東西 OPC 識別 CD と
                // 一致しない場合は激甚センタでの激甚切戻処理となる
                eventId.append("00");
            }

            break;
        case 4: // 4：切り戻し・引き渡し中
            eventId.append("04");
            break;
        case 5: // 5：切り戻し・引き取り中
            eventId.append("05");
            break;
        default:
            // ありえないパスとなる。もしこのパスを通過した場合は
            // システムイベントマネージャによって例外がスローされる
            return null;
        }

        return new String(eventId);

    }

}

/*
 * $Log: SevereDestructionRecoverManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
