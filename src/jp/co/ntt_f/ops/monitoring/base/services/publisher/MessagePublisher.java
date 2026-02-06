package jp.co.ntt_f.ops.monitoring.base.services.publisher;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import jp.co.nttcom.parts.concurrent.ThreadChannel;
import jp.co.nttcom.parts.concurrent.ThreadWork;
import jp.co.nttcom.parts.exception.ComwareIllegalArgumentException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;
import jp.co.nttcom.raspberry.services.clientnotification.DisconnectEvent;
import jp.co.nttcom.raspberry.services.clientnotification.ICsDisconnectListener;
import jp.co.nttcom.raspberry.services.clientnotification.ReceiverManager;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
// CWK2-0141FC2 追加行
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;

/**
 * <p>[概 要] 配信サーバへ電文を送信するためのクラスです。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>アプリケーションからの要求に従って、指定された電文を現在監視サーバに
 *     接続されている全ての配信サーバへ送信します。</li>
 * <li>送信先となる配信サーバごとに ThreadChannel を用意し、個々の配信サーバへの
 *     電文送信は非同期に実行します。</li>
 * <li>送信先となる配信サーバは配信サーバからの要求に従って動的に追加されます。</li>
 * <li>監視サーバとのパスが切断された配信サーバは自動的に送信先から削除されます。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/01/25 CWK2-0133PT 対応。
 *            2006/09/14 CWK2-0141FC2 対応。</p>
 * <p>[履 歴] 2011/7/15 システム正常性監視強化 変更
 *            2011/8/26 システム正常性監視強化 SIバグ修正</p>
 * <p>Copyright(c) 2005,2011 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/09/14 西村 正英 CWK2-0141FC2 ログレベル変更
 * @author 2011/7/15 東川佳弘 システム正常性監視強化 変更
 * @author 2011/8/26 東川佳弘 システム正常性監視強化 SIバグ修正
 */
public final class MessagePublisher {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MessagePublisher.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 常駐パス接続処理の処理名です。
     */
    private static final String FNAME_CONNECT = "配信サーバ常駐パス接続処理";

    /**
     * 常駐パス切断処理の処理名です。
     */
    private static final String FNAME_DISCONNECT = "配信サーバ常駐パス切断処理";

    /**
     * 電文送信処理の処理名です。
     */
    private static final String FNAME_SEND = "配信サーバ電文送信処理";

    /**
     * 電文送信終了処理の処理名です。
     */
    private static final String FNAME_SEND_END = "配信サーバ電文送信終了処理";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final MessagePublisher instance = new MessagePublisher();

    /**
     * デバッグ用の Logger です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MessagePublisher.class);

    /**
     * プライベートロックです。
     */
    private final Object lock = new Object();

    /**
     * 初期化されているかどうかを示します。
     */
    private boolean initialized;

    /**
     * 配信サーバの IP アドレスと電文送信用の ThreadChannel のマップです。
     */
    private final Map threadChannelMap = new HashMap();

    /**
     * 配信サーバの IP アドレスと配信サーバ切断リスナのマップです。
     */
    private final Map listenerMap = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MessagePublisher() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static MessagePublisher getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 内部状態を初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws IllegalStateException すでにこのクラスが利用可能な場合
     */
    public void initialize() {

        synchronized (lock) {
            if (initialized) {
                throw new IllegalStateException(
                    "MessagePublisher is already initialized");
            }

            initialized = true;
        }

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 現在までに起動された ThreadChannel を全て停止して
     *            このクラスを利用不可能とします。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws IllegalStateException すでにこのクラスが利用不可能な場合
     */
    public void terminate() {

        String[] ipAddresses = null;
        ThreadChannel[] threadChannels = null;

        synchronized (lock) {
            if (!initialized) {
                throw new IllegalStateException(
                    "MessagePublisher is already terminated");
            }

            initialized = false;

            ReceiverManager rm = ReceiverManager.getInstance();
            ipAddresses = (String[])listenerMap.keySet().toArray(new String[0]);

            // 現在登録している全ての配信サーバ切断リスナを削除する
            for (int i = 0; i < ipAddresses.length; i++) {
                ICsDisconnectListener listener
                    = (ICsDisconnectListener)listenerMap.remove(ipAddresses[i]);
                rm.removeCsDisconnectNotify(ipAddresses[i], listener);
            }

            Collection c = threadChannelMap.values();
            threadChannels = (ThreadChannel[])c.toArray(new ThreadChannel[0]);

            threadChannelMap.clear();
        }

        // ThreadChannel を停止する際に発生する(かもしれない)待機状態は
        // このクラスのスレッド同期とは無関係なので ThreadChannel の停止は
        // synchronized ブロックの外で行う
        for (int i = 0; i < threadChannels.length; i++) {
            threadChannels[i].shutdown();

            // 電文の配信先が削除されたことは情報ログとして記録する
            writeInformationLog(FNAME_SEND_END, "LJ01027", new String[]{ipAddresses[i]});
        }

    }

    /**
     * <p>[概 要] 指定された配信サーバを電文の配信先に追加します。</p>
     * <p>[詳 細] 指定された配信サーバに対応する ThreadChannel を起動して
     *            電文の配信先に追加します。</p>
     * <p>[備 考] 指定された配信サーバがすでに電文の配信先に追加されている場合は
     *            何もせずに正常終了します。</p>
     * @param ipAddress 配信サーバの IP アドレス
     * @throws IllegalArgumentException IP アドレスが null、または空文字列の場合
     * @throws IllegalStateException 現在このクラスが利用不可能な場合
     */
    public void addDestination(String ipAddress) {

        if ((ipAddress == null) || (ipAddress.length() == 0)) {
            throw new IllegalArgumentException(
                "IP address is null or an empty string");
        }

        synchronized (lock) {
            if (!initialized) {
                throw new IllegalStateException(
                    "MessagePublisher is not initialized");
            }

            if (threadChannelMap.containsKey(ipAddress)) {
                if (MHH.isDebug()) {
                    MHH.debug("Destination(" + ipAddress + ") is already available");
                }
                return;
            }

            ThreadChannel threadChannel = null;

            // 電文送信用の ThreadChannel を起動する。
            // スレッド数については電文送信の順序性を保証するため１とする
            try {
                threadChannel = new ThreadChannel(1);
                threadChannel.execute();
            } catch (ComwareIllegalArgumentException argEx) {
                // キューの大きさを無制限(Integer.MAX_VALUE)とするため
                // 実際にこの例外がスローされることはない
                throw new IllegalArgumentException(argEx.getMessage());
            }

            threadChannelMap.put(ipAddress, threadChannel);

            ICsDisconnectListener listener
                = new PublishingServerDisconnectListener();
            listenerMap.put(ipAddress, listener);

            // 指定された配信サーバとの接続が切断された場合には、電文の配信先から
            // 指定された配信サーバを削除したいので配信サーバ切断リスナを登録する
            ReceiverManager rm = ReceiverManager.getInstance();
            rm.addCsDisconnectNotify(ipAddress, listener);
        }

        // 電文の配信先が追加されたことは情報ログとして記録する
        writeInformationLog(FNAME_CONNECT, "LJ01026", new String[]{ipAddress});

    }

    /**
     * <p>[概 要] 指定された配信サーバを電文の配信先から削除します。</p>
     * <p>[詳 細] 指定された配信サーバに対応する ThreadChannel を停止して
     *            電文の配信先から削除します。</p>
     * <p>[備 考] 指定された配信サーバがすでに電文の配信先から削除されている場合は
     *            何もせずに正常終了します。</p>
     * @param ipAddress 配信サーバの IP アドレス
     * @throws IllegalArgumentException IP アドレスが null、または空文字列の場合
     * @throws IllegalStateException 現在このクラスが利用不可能な場合
     */
    public void removeDestination(String ipAddress) {

        if ((ipAddress == null) || (ipAddress.length() == 0)) {
            throw new IllegalArgumentException(
                "IP address is null or an empty string");
        }

        ThreadChannel threadChannel = null;

        synchronized (lock) {
            if (!initialized) {
                throw new IllegalStateException(
                    "MessagePublisher is not initialized");
            }

            if (!threadChannelMap.containsKey(ipAddress)) {
                if (MHH.isDebug()) {
                    MHH.debug("Destination(" + ipAddress + ") is already removed");
                }
                return;
            }

            ICsDisconnectListener listener
                = (ICsDisconnectListener)listenerMap.remove(ipAddress);

            // 配信サーバ切断リスナはもう不要なので削除する
            ReceiverManager rm = ReceiverManager.getInstance();
            rm.removeCsDisconnectNotify(ipAddress, listener);

            threadChannel = (ThreadChannel)threadChannelMap.remove(ipAddress);
        }

        // ThreadChannel を停止する際に発生する(かもしれない)待機状態は
        // このクラスのスレッド同期とは無関係なので、ThreadChannel の
        // 停止は synchronized ブロックの外で行う
        threadChannel.shutdown();

        // 電文の配信先が削除されたことは情報ログとして記録する
        writeInformationLog(FNAME_DISCONNECT, "LJ01027", new String[]{ipAddress});

    }

    /**
     * <p>[概 要] 配信サーバへ電文を送信します。</p>
     * <p>[詳 細] 現在接続されている全ての配信サーバへ指定された電文を送信します。</p>
     * <p>[備 考] 配信サーバが一つも接続されていない場合、またはこのクラスが
     *            利用不可能な場合は何もせずに正常終了します(電文を破棄します)。
     *            これは、破棄された電文は配信サーバの初期ロード機能によって
     *            データベースの警報情報から復元された上で端末へ配信されるため、
     *            電文を破棄したことをログ出力によって保守者へ通知することに
     *            意味はなく、逆に不要な通知となってしまうためです。</p>
     * @param message 配信サーバへ送信する電文
     */
    public void publishMessage(AbstractCsMessage message) {

        synchronized (lock) {
            if (!initialized) {
                return;
            }

            Iterator it = threadChannelMap.keySet().iterator();

            while (it.hasNext()) {
                String ipAddress = (String)it.next();

                ThreadChannel threadChannel
                    = (ThreadChannel)threadChannelMap.get(ipAddress);

                try {
                    threadChannel.put(
                        new MessagePublishingTask(ipAddress, message));
                } catch (Exception ex) {
                    // 何らかの例外がスローされてもシステム異常ログを
                    // 出力して電文送信を継続する
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setMessageId("LZ00104");
                    logHelper.setExecutorName(FNAME_SEND);
                    logHelper.setException(ex);
                    logHelper.writeLog();
                }
            }
        }

    }

    /**
     * <p>[概 要] 各電文送信スレッドプールにおける「キューに登録されている仕事の数」の一覧を文字列で返します。</p>
     * <p>[詳 細] フォーマットは、以下の通りです。
     * <pre>|0.0.0.0:1|1.1.1.1:2|</pre>
     * スレッドプールごとに"|"で囲みます。
     * その中に「電文配信先の配信サーバIP:仕事の数」が入ります。
     * </p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2011/7/15 システム正常性監視強化 追加
     *            2011/8/26 システム正常性監視強化 SIバグ修正</p>
     * @return 「キューに登録されている仕事の数」の一覧
     * @see jp.co.nttcom.parts.concurrent.ThreadChannel#getPoolSize()
     */
   public String getPoolSizes() {

        synchronized (lock) {
            if (!initialized) {
                return "|";
            }
            Iterator it = threadChannelMap.entrySet().iterator();
            StringBuffer sb = new StringBuffer();
            sb.append('|');
            while (it.hasNext()) {
                Map.Entry entrySet = (Map.Entry)it.next();
                String key = (String)entrySet.getKey();
                ThreadChannel tc = (ThreadChannel)entrySet.getValue();
                // システム正常性監視強化 SI追加行
                sb.append(key).append(':');
                sb.append(tc.getPoolSize()).append('|');
            }
            return sb.toString();
        }

    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param messageId メッセージ ID
     * @param messageValues プレースホルダに設定する文字列の配列
     */
    private void writeInformationLog(
        String functionName,
        String messageId,
        String[] messageValues
    ) {

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 配信サーバ切断リスナです。</p>
     * <p>[詳 細] 切断された配信サーバを電文の送信先から削除します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 重井 真
     */
    private final class PublishingServerDisconnectListener
        implements ICsDisconnectListener
    {

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private PublishingServerDisconnectListener() {
        }

        /**
         * <p>[概 要] 配信サーバとの接続が切断された場合に実行されます。</p>
         * <p>[詳 細] 切断された配信サーバを電文の送信先から削除します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param event 切断通知イベント
         */
        public void csDisconnected(DisconnectEvent event) {
            removeDestination(event.getClientId());
        }

    }

    /**
     * <p>[概 要] 配信サーバへ電文を送信するタスクです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 重井 真
     */
    private final class MessagePublishingTask implements ThreadWork {

        /**
         * 配信サーバの IP アドレスです。
         */
        private final String ipAddress;

        /**
         * 配信サーバへ送信する電文です。
         */
        private final AbstractCsMessage message;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newIpAddress 配信サーバの IP アドレス
         * @param newMessage 配信サーバへ送信する電文
         */
        private MessagePublishingTask(
            String newIpAddress,
            AbstractCsMessage newMessage
        ) {
            ipAddress = newIpAddress;
            message = newMessage;
        }

        /**
         * <p>[概 要] 配信サーバへ電文を送信します。</p>
         * <p>[詳 細] クライアント・サーバ間通知機能を使用して配信サーバへ
         *            電文を送信します。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void execute() {

            ReceiverManager rm = ReceiverManager.getInstance();

            try {
                rm.notifyReceipt(ipAddress, message);
            } catch (ComwareCommunicationManagerException commEx) {
                // CWK2-0141FC2 修正開始
//                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                ErrorLogHelper logHelper = new ErrorLogHelper();
                // CWK2-0141FC2 修正終了
                logHelper.setMessageId("LZ00102");
                logHelper.setMessageValues(new String[] {"監視サーバ～配信サーバ"});
                logHelper.setExecutorName(FNAME_SEND);
                logHelper.setException(commEx);
                logHelper.writeLog();
            }

        }

    }

}

/*
 * $Log: MessagePublisher.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
