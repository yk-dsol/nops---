package jp.co.ntt_f.ops.base.services.rmi.severe;

import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.event.NoSuchEventException;
import jp.co.ntt_f.ops.base.services.event.SystemEventManager;
import jp.co.ntt_f.ops.base.services.event.bizcomponent.severe.DisasterServerGetBT;
import jp.co.ntt_f.ops.base.services.event.bizcomponent.severe.DisasterServerInfoBO;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;

/**
 * <p>[概 要] 激甚切替要求を受けた際に実行する処理の実装を提供します。</p>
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
public class SevereDestructionChangeManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SevereDestructionChangeManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = "激甚切替機能（サーバ）";

    /**
     * 依頼元機能名(処理名)です。
     */
    private static final String REQUESTER_NAME = "激甚切替機能（クライアント）";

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
    public SevereDestructionChangeManager(String newServerKbn) {
        this.serverKbn = newServerKbn;
    }

    /**
     * <p>[概 要] 激甚切替の要求を受けた際に実行する処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 要求電文
     * @param resMsg 応答電文
     */
    public void doMain(
        ReqChangeBO reqMsg,
        ResChangeBO resMsg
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

        // 今回実行するシステムイベントのイベント ID を取得する
        String eventId = getSevereEventId(reqMsg.getSvreFlag());

        // 被災サーバ情報を取得する
        List disasterServerInfoList = getDisasterServer(reqMsg);

        if (disasterServerInfoList == null) {
            resMsg.setStatus(ProcessResultConstants.ERROR);
        } else {
            SystemEventManager seManager = SystemEventManager.getInstance();
            int size = disasterServerInfoList.size();

            // 被災サーバの数だけシステムイベントを実行する
            for (int i = 0; i < size; i++) {
                // 被災サーバ情報を取得する
                DisasterServerInfoBO disasterServerInfoBO
                    = (DisasterServerInfoBO)disasterServerInfoList.get(i);

                // システムイベント実行用のコンテキストを生成する
                BusinessComponentContext context
                    = createBusinessComponentContext(reqMsg, disasterServerInfoBO, i);

                boolean result = false;

                // システムイベントを実行する
                try {
                    result = seManager.executeEventFlow(eventId, context);
                } catch (NoSuchEventException e) {
                    writeFatalErrorLog(FUNCTION_NAME, reqMsg.getUserId(), e);
                }

                if (!result) {
                    resMsg.setStatus(ProcessResultConstants.ERROR);
                }
            }
        }

        // 機能実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(resMsg.toString());
        execLogHelper.writeLog();

    }

    /**
     * <p>[概 要] 被災サーバ情報を取得します。</p>
     * <p>[詳 細] 被災サーバ情報取得処理を実行し、処理結果として得られた被災サーバ情報を返します。</p>
     * <p>[備 考] 被災サーバ情報を取得できない場合は null を返します。</p>
     * @param reqMsg 要求電文
     * @return 被災サーバ情報を格納したリスト
     */
    private List getDisasterServer(ReqChangeBO reqMsg) {

        BusinessComponentContext context = new BusinessComponentContext();
        context.put(SevereDestructionContextConstants.USER_ID_KEY, reqMsg.getUserId());

        IBusinessComponent bc = new DisasterServerGetBT(context);

        try {
            // 被災サーバ情報取得処理を実行する
            bc.action();
        } catch (EscapeBusinessComponentException escEx) {
            return null;
        } catch (BusinessComponentException bizEx) {
            // システム異常ログを出力する
            writeFatalErrorLog(bc.getFunctionName(), reqMsg.getUserId(), bizEx);
            return null;
        }

        return (List)context.get(DisasterServerInfoBO.MAPPING_KEY);

    }

    /**
     * <p>[概 要] ビジネスコンポーネントのコンテキストを生成します。</p>
     * <p>[詳 細] システムイベントを実行するためのコンテキストに値を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 要求電文
     * @param disasterServerInfoBO 被災サーバ情報
     * @param count イベント実行カウンタ
     * @return 生成したコンテキスト
     */
    private BusinessComponentContext createBusinessComponentContext(
        ReqChangeBO reqMsg,
        DisasterServerInfoBO disasterServerInfoBO,
        int count
    ) {

        BusinessComponentContext context = new BusinessComponentContext();

        context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(reqMsg.getDestCentCd()));
        context.put(IBusinessComponent.GEKIJIN_FLG_KEY, new Integer(reqMsg.getSvreFlag()));
        context.put(SevereDestructionContextConstants.USER_ID_KEY, reqMsg.getUserId());
        context.put(SevereDestructionContextConstants.USER_KBN_KEY, new Integer(reqMsg.getUserKbnCd()));
        context.put(SevereDestructionContextConstants.IP_ADDRESS_KEY, reqMsg.getIpAddress());
        context.put(SevereDestructionContextConstants.COMPANY_NM_KEY, reqMsg.getCompanyNm());
        context.put(SevereDestructionContextConstants.BUSYO_NM_KEY, reqMsg.getBusyoNm());
        context.put(SevereDestructionContextConstants.USER_NAME_KEY, reqMsg.getUserName());
        context.put(SevereDestructionContextConstants.LOOP_COUNT, new Integer(count));

        context.put(IBusinessComponent.HOST_ADDRESS_KEY, disasterServerInfoBO.getIpAddress());
        context.put(IBusinessComponent.HOST_NAME_KEY, disasterServerInfoBO.getHostNm());
        context.put(IBusinessComponent.SERVER_SBT_KEY, disasterServerInfoBO.getServerSbt());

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
     * <p>[概 要] 激甚状態からイベント ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param svreFlag 激甚状態
     * @return イベント ID
     */
    private String getSevereEventId(int svreFlag) {

        StringBuffer eventId = new StringBuffer();
        eventId.append("E");
        eventId.append(serverKbn);

        switch (svreFlag) {
        case 1: // 1：激甚運用中
            eventId.append("01");
            break;
        case 2: // 2：切り替え・引き取り中
            eventId.append("02");
            break;
        case 3: // 3：切り替え・引き渡し中
            eventId.append("03");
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
 * $Log: SevereDestructionChangeManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
