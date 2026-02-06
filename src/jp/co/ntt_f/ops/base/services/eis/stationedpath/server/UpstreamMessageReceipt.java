package jp.co.ntt_f.ops.base.services.eis.stationedpath.server;

import java.net.InetAddress;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IMessage;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;
import jp.co.nttcom.raspberry.services.clientnotification.DisconnectEvent;
import jp.co.nttcom.raspberry.services.clientnotification.ReceiverManager;

import jp.co.ntt_f.ops.base.services.eis.AbstractMessageReceipt;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.NodeConnectionLogHelper;
import jp.co.ntt_f.ops.message.eis.base.StationPathInitReplyBO;

/**
 * <p>[概 要] 常駐パスの上り接続で受信した電文を受け取るリスナです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/01/25 CWK2-0091PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public class UpstreamMessageReceipt extends AbstractMessageReceipt {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpstreamMessageReceipt.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログ出力用の MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(UpstreamMessageReceipt.class);

    /**
     * このリスナと関連付けられる常駐パスのクライアント ID です。
     */
    private final String receiptClientId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId クライアント ID
     */
    public UpstreamMessageReceipt(String clientId) {
        super();
        receiptClientId = clientId;
    }

    /**
     * <p>[概 要] サーバ・EIS 間通信機能で受信した電文を受け取ります。</p>
     * <p>[詳 細] 常駐パスから受信した電文を受け取ります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId クライアント ID
     * @param message 受信した電文
     * @throws ComwareCommunicationManagerException メッセージ ID に関連付けられた
     *         ビジネスコンポーネントが存在しない、またはビジネスコンポーネントの
     *         生成に失敗した場合
     */
    public void notifyReceipt(String clientId, IMessage message)
        throws ComwareCommunicationManagerException
    {

        String messageId = message.getMessageId();

        if (messageId == null) {
            MHH.debug("avoid unknown message");
            return;
        }

        // 常駐パス初期設定応答電文なら無条件に破棄する
        if (messageId.equals(StationPathInitReplyBO.MESSAGE_ID.getValue())) {
            MHH.debug("avoid StationPathInitReplyBO");
            return;
        }

        // 電文 ID にマップされたビジネスコンポーネントを実行する
        executeBusinessComponent(message);

    }

    /**
     * <p>[概 要] コネクション切断通知を受け取ります。</p>
     * <p>[詳 細] 自分自身のリスナ登録を解除し、ノード切断ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 切断通知イベント
     */
    public void notifyEisDisconnect(DisconnectEvent event) {

        if (MHH.isDebug()) {
            MHH.debug("invoked notifyEisDisconnect. "
                + "client ID = [" + event.getClientId() + "]");
        }

        if (!receiptClientId.equals(event.getClientId())) {
            if (MHH.isDebug()) {
                MHH.debug("Client ID is not in agreement. "
                    + "this = [" + receiptClientId + "], "
                    + "event = [" + event.getClientId() + "]");
            }
            return;
        }

        // 自分自身のリスナ登録を解除する
        ReceiverManager rm = ReceiverManager.getInstance();
        rm.removeReceipt(receiptClientId);

        InetAddress inetAddress = event.getInetAddress();
        String ipAddress = inetAddress.getHostAddress();
        String hostName = inetAddress.getHostName();

        // ノード切断ログを出力する
        NodeConnectionLogHelper logHelper = new NodeConnectionLogHelper();
        logHelper.setOppositeServerAddress(ipAddress);
        logHelper.setOppositeServerName(hostName);
        logHelper.writeDisconnectionLog();

    }

}

/*
 * $Log: UpstreamMessageReceipt.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
