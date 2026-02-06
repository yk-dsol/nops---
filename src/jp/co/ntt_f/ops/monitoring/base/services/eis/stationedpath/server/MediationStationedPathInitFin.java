package jp.co.ntt_f.ops.monitoring.base.services.eis.stationedpath.server;

import java.net.InetAddress;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IMessage;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
import jp.co.nttcom.raspberry.integration.systemconnection.IDisconnectCompletion;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.IEisInboundConnection;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.IInboundConnectionInitiator;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.IInboundConnectionPathInfo;
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.IMessageDiscriminator;
import jp.co.nttcom.raspberry.services.clientnotification.IReceipt;
import jp.co.nttcom.raspberry.services.clientnotification.ReceiverManager;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.eis.stationedpath.server.UpstreamMessageReceipt;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.NodeConnectionLogHelper;
import jp.co.ntt_f.ops.message.eis.base.StationPathInitReplyBO;
import jp.co.ntt_f.ops.message.eis.base.StationPathInitReqBO;
import jp.co.ntt_f.ops.message.eis.base.items.CommDirectionDiv;
import jp.co.ntt_f.ops.message.eis.base.items.CommMethodDiv;

/**
 * <p>[概 要] 通信サーバと常駐パスとして接続された着呼コネクションの初期処理、
 *            および終了処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2013/07/31 故障管理ID:0001962 新規。</p>
 * <p>Copyright(c) 2013 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2013/07/31 林 範そく 初版
 */
public class MediationStationedPathInitFin
    implements  IInboundConnectionInitiator, IDisconnectCompletion
{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MediationStationedPathInitFin.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログ出力用の MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MediationStationedPathInitFin.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MediationStationedPathInitFin() {
    }

    /**
     * <p>[概 要] 通信サーバの常駐パスの初期処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>常駐パス初期設定要求／応答電文の送受信を行います。これらの電文は常駐パスが
     *     確立した直後に送受信するため、通常では失敗することはありません。</li>
     * <li>通信方向区分が上りの場合のみ、以下の処理を行います。</li>
     * <ul>
     * <li>ノード間電文受信リスナを ReceiverManager に登録します。</li>
     * <li>常駐パス初期設定要求電文を送信します。この電文に対する応答電文はこの処理で
     *     受信するのではなく、サーバ・EIS 間通信機能を経由して、上記で登録した電文受信
     *     リスナへ通知されるようにします。これによって電文受信リスナでの切断検知が
     *     可能となります。</li>
     * </ul>
     * <li>通信方向区分が下りの場合のみ、MediationStationedPathInfoManager に
     *     この常駐パスの接続パス情報を登録します。</li>
     * <li>初期処理が正常終了し、かつ以下のいずれかに該当する場合は、ノード接続ログを
     *     出力します。</li>
     * <ul>
     * <li>通信方式区分が片方向通信、かつ通信方向区分が上り</li>
     * <li>通信方式区分が双方向通信、かつ通信方向区分が下り</li>
     * </ul>
     * </ol>
     * <p>[備 考] 内部で例外が発生した場合は着呼コネクションを切断します。</p>
     * @param connection 着呼コネクション
     */
    public void initiate(IEisInboundConnection connection) {

        IInboundConnectionPathInfo pathInfo = connection.getInboundConnectionPathInfo();

        if (MHH.isDebug()) {
            MHH.debug("invoked initiate. pathInfo = [" + pathInfo + "]");
        }

        CommMethodDiv commMethodDiv = null;
        CommDirectionDiv commDirectionDiv = null;
        String clientId = null;
        IReceipt receipt = null;

        try {
            StationPathInitReqBO reqMsg = new StationPathInitReqBO();
            reqMsg.setEisMessageId(StationPathInitReqBO.MESSAGE_ID);
            reqMsg.refreshMessageLength();

            IMessageDiscriminator discriminator = new MessageDiscriminatorImpl();

            // 常駐パス初期設定要求電文をクライアントへ送信し、その応答として
            // 常駐パス初期設定応答電文を受信します。
            StationPathInitReplyBO replyMsg
                = (StationPathInitReplyBO)connection.sendReceive(reqMsg, discriminator);

            String ipAddress = pathInfo.getIpAddress().getHostAddress();
            clientId = replyMsg.getClientId();
            commMethodDiv = replyMsg.getCommMethodDiv();
            commDirectionDiv = replyMsg.getCommDirectionDiv();

            if (commDirectionDiv.isUpstream()) {
                // 上り接続の場合は電文受信リスナを登録します。
                receipt = createUpstreamReceipt(clientId);
                ReceiverManager rm = ReceiverManager.getInstance();
                rm.putReceipt(clientId, receipt);

                // 切断検知を可能とするために、もう一度常駐パス初期設定要求電文を
                // 送信し、その応答として常駐パス初期設定応答電文を受信します。
                // ただし、受信は電文受信リスナで行うようにしている点に注意。
                connection.send(reqMsg);
            } else {
                // 下り接続の場合は接続パス情報をキャッシュします。
                // キャッシュした接続パス情報は業務処理においてサーバから
                // クライアントへ電文を送信する際に参照されます。
                MediationStationedPathInfoManager manager
                                        = MediationStationedPathInfoManager.getInstance();
                manager.addDownstreamPathInfo(ipAddress, clientId, pathInfo);
            }
        } catch (Exception ex) {
            // 電文受信リスナ登録後に例外をキャッチした場合は登録をキャンセルします。
            if (receipt != null) {
                ReceiverManager rm = ReceiverManager.getInstance();
                rm.removeReceipt(clientId);
            }
            writeFatalErrorLog(ex);
            connection.disconnect();
            return;
        }

        // ノード接続ログを出力します。
        if ((commMethodDiv.isSimplex() && commDirectionDiv.isUpstream())
            || (commMethodDiv.isDuplex() && commDirectionDiv.isDownstream())) {
            writeNodeConnectionLog(pathInfo);
        }

    }

    /**
     * <p>[概 要] 常駐パスの終了処理を実行します。</p>
     * <p>[詳 細] サーバ上でキャッシュしている常駐パスの接続パス情報を削除します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     * @param disconnectCause 切断理由
     */
    public void complete(IConnectionPathInfo pathInfo, int disconnectCause) {

        if (MHH.isDebug()) {
            MHH.debug("invoked complete. "
                + "pathInfo = [" + pathInfo + "], "
                + "disconnectCause = [" + disconnectCause + "]");
        }

        // 接続パス情報から切断された着呼コネクションの情報を取得します。
        InetAddress inetAddress = pathInfo.getIpAddress();
        String ipAddress = inetAddress.getHostAddress();
        int port = pathInfo.getPort();

        // 下り接続の接続パス情報を削除します。
        // なお、接続パス情報が上り接続の接続パス情報であれば、削除には
        // 失敗してしまうが特に問題はない点に注意。
        MediationStationedPathInfoManager manager
                                        = MediationStationedPathInfoManager.getInstance();
        manager.remove(ipAddress, port);

    }

    /**
     * <p>[概 要] 常駐パスの上り接続で受信した電文を受け取るリスナのファクトリメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドはサブクラスによるリスナクラス名の変更を可能とするために
     *            定義されています。</p>
     * @param clientId クライアント ID
     * @return 常駐パスの上り接続で受信した電文を受け取るリスナの新しいインスタンス
     */
    protected IReceipt createUpstreamReceipt(String clientId) {
        return new UpstreamMessageReceipt(clientId);
    }

    /**
     * <p>[概 要] ノード接続／切断ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    private void writeNodeConnectionLog(IInboundConnectionPathInfo pathInfo) {

        InetAddress inetAddress = pathInfo.getIpAddress();

        NodeConnectionLogHelper logHelper = new NodeConnectionLogHelper();
        logHelper.setOppositeServerAddress(inetAddress.getHostAddress());
        logHelper.setOppositeServerName(inetAddress.getHostName());
        logHelper.writeInboundConnectionLog();

    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ex システム異常ログを出力する原因となった例外
     */
    private void writeFatalErrorLog(Exception ex) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(
            AdhocConfigMap.get(AdhocConfigMapKeys.BASE_FUNCTION_NAME));
        logHelper.setUserId(
            AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId("LZ00104");
        logHelper.setException(ex);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] IMessageDiscriminator の実装です。</p>
     * <p>[詳 細] 受信要求の応答メッセージを判別するロジックを規定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 重井 真
     */
    private static class MessageDiscriminatorImpl implements IMessageDiscriminator {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: MediationStationedPathInitFin.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public MessageDiscriminatorImpl() {
        }

        /**
         * <p>[概 要] 応答メッセージに該当するかを判定します。</p>
         * <p>[詳 細] メッセージが常駐パス初期設定電文であるかどうかを判定します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param message 解析対象メッセージ
         * @return 応答メッセージなら true、そうでなければ false
         */
        public boolean discriminate(IMessage message) {
            String messageId = message.getMessageId();
            return messageId.equals(StationPathInitReplyBO.MESSAGE_ID.getValue());
        }
    }
}

/*
 * $Log: MediationStationedPathInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
