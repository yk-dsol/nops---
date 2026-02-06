package jp.co.ntt_f.ops.mediation.bizcomponent.base;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.simple.ISimpleEisInboundConnection;
import jp.co.nttcom.raspberry.integration.systemconnection.outbound.simple.ISimpleEisConnection;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;
import jp.co.nttcom.raspberry.services.clientnotification.ReceiverManager;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.ReceiptClientId;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisClientId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderIpAddress;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.eis.CommonEisManager;
// CWK2-0141FC2 追加行
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0141FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.mediation.base.constants.MediationServerConstants;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureCommonInfo;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureCommonInfoHolder;

/**
 * <p>[概 要] 通信サーバに配備されるビジネスコンポーネントの骨格実装です。</p>
 * <p>[詳 細] jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent を拡張し、
 *            いくつかのヘルパーメソッドを追加しています。</p>
 * <p>[備 考] (以下を参照)</p>
 * <b>電文項目の自動設定について</b>
 * <p>このクラスが提供する send* メソッドでは電文内の以下の項目を自動設定します。</p>
 * <ol type="1">
 * <li>他のサーバへ送信する電文 (ノード間電文)</li>
 * <ul>
 * <li>総電文長</li>
 * <li>クライアント ID</li>
 * <li>送信元 IP アドレス</li>
 * <li>ログトレースキー</li>
 * </ul>
 * <li>MURE/IMRE へ送信する電文</li>
 * <ul>
 * <li>総電文長</li>
 * <li>個別部電文長</li>
 * </ul>
 * </ol>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP 対応。<br>
 *            CWK2-0141FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/03/28 重井 真 CWK2-0039SP ログ改善
 * @author 2006/09/13 山口 優 CWK2-0141FC2 ログ出力メソッド追加
 */
public abstract class AbstractMediationBusinessComponent
    extends AbstractBusinessComponent
{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMediationBusinessComponent.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヘルスチェック要求電文の業務識別子です。
     */
    private static final String HEALTH_CHECK_REQUEST = "M1020102";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractMediationBusinessComponent() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected AbstractMediationBusinessComponent(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 監視サーバへ電文を送信します。</p>
     * <p>[詳 細] MURE/IMRE の IP アドレスからどの常駐パスを使用するかを決定し、
     *            その常駐パスを使用して電文を送信します。</p>
     * <p>[備 考] このメソッドでは通信サーバ内部の常駐パスクライアントサービスへ
     *            処理を委譲するため、送信の成否判定を行うことができません。
     *            このため、このメソッドは何も返さない (例外をスローしない) 点に
     *            注意して下さい。</p>
     * @param mureIpAddress MURE/IMRE の IP アドレス
     * @param message 送信する電文
     */
    protected final void sendToMonitoringServer(
        String mureIpAddress,
        AbstractNodeMessage message
    ) {

        if (AdhocConfigMap.isNodeOffline()) {
            MessageHandlingHelper logger
                = MessageHandlerUtil.getMessageHandlingHelper(this.getClass());
            logger.debug(
                "invoked sendToMonitoringServer. message = [" + message.toString() + "]");
            return;
        }

        sendByStationedPath(mureIpAddress, message, true);

    }

    /**
     * <p>[概 要] 計測情報収集サーバへ電文を送信します。</p>
     * <p>[詳 細] MURE/IMRE の IP アドレスからどの常駐パスを使用するかを決定し、
     *            その常駐パスを使用して電文を送信します。</p>
     * <p>[備 考] このメソッドでは通信サーバ内部の常駐パスクライアントサービスへ
     *            処理を委譲するため、送信の成否判定を行うことができません。
     *            このため、このメソッドは何も返さない (例外をスローしない) 点に
     *            注意して下さい。</p>
     * @param mureIpAddress MURE/IMRE の IP アドレス
     * @param message 送信する電文
     */
    protected final void sendToMeasurementServer(
        String mureIpAddress,
        AbstractNodeMessage message
    ) {

        if (AdhocConfigMap.isNodeOffline()) {
            MessageHandlingHelper logger
                = MessageHandlerUtil.getMessageHandlingHelper(this.getClass());
            logger.debug(
                "invoked sendToMeasurementServer. message = [" + message.toString() + "]");
            return;
        }

        sendByStationedPath(mureIpAddress, message, false);

    }

    /**
     * <p>[概 要] 業務サーバへ電文を送信します。</p>
     * <p>[詳 細] 一時パスを使用して業務サーバへ電文を送信します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 送信する電文
     * @throws ComwareEisConnectionException 電文の送信に失敗した場合
     */
    protected final void sendToOperationServer(AbstractNodeMessage message)
        throws  ComwareEisConnectionException
    {

        //CWK2-0039SP 追加開始
        message.setEisClientId(new EisClientId(ReceiptClientId.MEDIATION));
        message.setSenderIpAddress(new SenderIpAddress(
            AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS)));
        message.setLogTraceKey(getLogTraceKey());
        message.refreshMessageLength();
        //CWK2-0039SP 追加終了

        if (AdhocConfigMap.isNodeOffline()) {
            MessageHandlingHelper logger
                = MessageHandlerUtil.getMessageHandlingHelper(this.getClass());
            logger.debug(
                "invoked sendToOperationServer. message = [" + message.toString() + "]");
            return;
        }

        //CWK2-0039SP 削除開始
        //message.setEisClientId(new EisClientId(ReceiptClientId.MEDIATION));
        //message.setSenderIpAddress(new SenderIpAddress(
        //    AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS)));
        //message.refreshMessageLength();
        //CWK2-0039SP 削除終了

        CommonEisManager em = CommonEisManager.getInstance();
        ISimpleEisConnection simpleConn = null;

        // 業務サーバへの接続はロードバランサ経由で行うため、接続の失敗は全ての
        // 業務サーバがダウンしていることを意味する。よってリトライは不要。
        // 電文の送信は TCP で行うため、到達保証性を考慮する必要はない。
        // よってリトライは不要。
        // 上記のため、電文の送信に失敗しても特にリトライは行わない点に注意。
        try {
            simpleConn = em.getOutboundConnection(
                MediationServerConstants.OUTBOUND_OPERATION_SERVER);

            simpleConn.send(message);
        } catch (ComwareEisConnectionException connEx) {
            throw connEx;
        } finally {
            if (simpleConn != null) {
                simpleConn.disconnect();
            }
        }

    }

    /**
     * <p>[概 要] MURE/IMRE へ電文を送信します。</p>
     * <p>[詳 細] MURE/IMRE の IP アドレスから MURE/IMRE との着呼コネクションを取得し、
     *            その着呼コネクションを使用して電文を送信します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mureIpAddress MURE/IMRE の IP アドレス
     * @param message 送信する電文
     * @throws ComwareEisConnectionException 電文の送信に失敗した場合
     */
    protected final void sendToMureDirectly(
        String mureIpAddress,
        AbstractMureMessage message
    )   throws ComwareEisConnectionException
    {

        if (AdhocConfigMap.isMureOffline()) {
            MessageHandlingHelper logger
                = MessageHandlerUtil.getMessageHandlingHelper(this.getClass());
            logger.debug(
                "invoked sendToMureDirectly. message = [" + message.toString() + "]");
            return;
        }

        MureCommonInfoHolder holder = MureCommonInfoHolder.getInstance();
        MureCommonInfo mureInfo = holder.get(mureIpAddress);

        if (mureInfo != null) {
            sendToMure(mureInfo, message);
        } else {
            throw new ComwareEisConnectionException(
                "No such MURE/IMRE (IP address = " + mureIpAddress + ")");
        }

    }

    /**
     * <p>[概 要] MURE/IMRE へ電文を送信します。</p>
     * <p>[詳 細] まず、MURE/IMRE のセンタ接続装置 ID から MURE/IMRE の IP アドレスを
     *            取得します。その後、取得した MURE/IMRE の IP アドレスから MURE/IMRE
     *            との着呼コネクションを取得し、その着呼コネクションを使用して電文を
     *            送信します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param centerDivId センタ接続装置 ID
     * @param message 送信する電文
     * @throws ComwareEisConnectionException 電文の送信に失敗した場合
     */
    protected final void sendToMureIndirectly(
        String centerDivId,
        AbstractMureMessage message
    )   throws ComwareEisConnectionException
    {

        if (AdhocConfigMap.isMureOffline()) {
            MessageHandlingHelper logger
                = MessageHandlerUtil.getMessageHandlingHelper(this.getClass());
            logger.debug(
                "invoked sendToMureIndirectly. message = [" + message.toString() + "]");
            return;
        }

        MureCommonInfoHolder holder = MureCommonInfoHolder.getInstance();
        MureCommonInfo mureInfo = holder.getByCenterDivId(centerDivId);

        if (mureInfo != null) {
            sendToMure(mureInfo, message);
        } else {
            throw new ComwareEisConnectionException(
                "No such MURE/IMRE (CenterDivId = " + centerDivId + ")");
        }

    }

    /**
     * <p>[概 要] 一時パスを用いて電文を送信します。</p>
     * <p>[詳 細] このメソッドはサポートされません。このメソッドを呼び出した場合は
     *            ただちに UnsupportedOperationException がスローされます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress 送信先ノードの IP アドレス
     * @param message 送信する電文
     * @throws ComwareEisConnectionException 電文の送信に失敗した場合
     * @throws UnsupportedOperationException このメソッドを呼び出した場合
     */
    protected final void sendMessage(
        String ipAddress,
        AbstractNodeMessage message
    )   throws ComwareEisConnectionException
    {
        throw new UnsupportedOperationException();
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     * @param t システム異常ログの出力原因となった例外
     */
    protected final void writeFatalErrorLog(
        String userId,
        String messageId,
        String[] messageValues,
        Throwable t
    ) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(t);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 処理異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0141FC2 対応により追加。</p>
     * @param userId ユーザ ID
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     * @param t 処理異常ログの出力原因となった例外
     */
    protected final void writeErrorLog(
        String userId,
        String messageId,
        String[] messageValues,
        Throwable t
    ) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(t);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0141FC2 対応により追加。</p>
     * @param userId ユーザ ID
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     * @param t 警告ログの出力原因となった例外
     */
    protected final void writeWarningLog(
        String userId,
        String messageId,
        String[] messageValues,
        Throwable t
    ) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(t);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     * @param t システム異常ログの出力原因となった例外
     */
    private void writeFatalErrorLog(
        String messageId,
        String[] messageValues,
        Throwable t
    ) {

        String userId = AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID);
        writeFatalErrorLog(userId, messageId, messageValues, t);

    }

    /**
     * <p>[概 要] 常駐パスを用いて電文を送信します。</p>
     * <p>[詳 細] 通信サーバ内部の常駐パスクライアントサービスへ ReceiverManager
     *            経由で処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mureIpAddress MURE/IMRE の IP アドレス
     * @param message 送信する電文
     * @param isMonitoringServer 監視サーバへ送信するなら true、計測情報収集サーバへ
     *        送信するなら false
     */
    private void sendByStationedPath(
        String mureIpAddress,
        AbstractNodeMessage message,
        boolean isMonitoringServer
    ) {

        MureCommonInfoHolder holder = MureCommonInfoHolder.getInstance();
        MureCommonInfo mureInfo = holder.get(mureIpAddress);

        // この条件は MURE/IMRE から電文を受信してからこのメソッドが呼び出される
        // までの間にコネクションが切断されない限り成立しない (レアケース)。
        // この場合、電文を破棄しても MURE/IMRE の再接続にともなう初期情報取得で
        // このメソッドを呼び出した業務処理が再度実行されるため特に問題がないと
        // 判断している。
        if (mureInfo == null) {
            Throwable t = new IllegalArgumentException(
                "No such MURE/IMRE (IP address = " + mureIpAddress + ")");
            writeFatalErrorLog("LZ00104", null, t);
            return;
        }

        String clientId = null;

        if (isMonitoringServer) {
            clientId = mureInfo.getMonitoringClientId();
        } else {
            clientId = mureInfo.getMeasurementClientId();
        }

        message.setEisClientId(new EisClientId(clientId));
        message.setSenderIpAddress(new SenderIpAddress(
            AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS)));
        //CWK2-0039SP 追加行
        message.setLogTraceKey(getLogTraceKey());
        message.refreshMessageLength();

        ReceiverManager rm = ReceiverManager.getInstance();

        // 常駐パスが確立しない限り、通信サーバは MURE/IMRE からの接続を許さない
        // ので、変数 clientId が null であったり、ReceiverManager にリスナが
        // 登録されていないという状況はありえない。
        // また、常駐パスクライアントサービスは例外をスローしないよう製造するので
        // この try/catch はあくまでコンパイラ向けのコードである点に注意。
        // (この例外で電文を破棄するケースは想定していないということ)
        try {
            rm.notifyReceipt(clientId, message);
        } catch (ComwareCommunicationManagerException commEx) {
            writeFatalErrorLog("LZ00104", null, commEx);
        }

    }

    /**
     * <p>[概 要] MURE/IMRE へ電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mureInfo MURE/IMRE 共通情報
     * @param message 送信する電文
     * @throws ComwareEisConnectionException 電文の送信に失敗した場合
     */
    private void sendToMure(
        MureCommonInfo mureInfo,
        AbstractMureMessage message
    )   throws  ComwareEisConnectionException
    {

        message.refreshIndividualPartLength();
        message.refreshMessageLength();

        CommonEisManager em = CommonEisManager.getInstance();

        // MURE/IMRE との着呼コネクションが取得できないということはコネクション
        // そのものが切断されているのでリトライは不要。
        ISimpleEisInboundConnection simpleConn = em.getInboundConnection(
            MediationServerConstants.INBOUND_MURE, mureInfo.getPathInfo());

        // 電文の送信に失敗してもリトライは行わない。
        // エラー処理については全て業務プログラムに委ねるものとする。
        simpleConn.send(message);

    }

}

/*
 * $Log: AbstractMediationBusinessComponent.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
