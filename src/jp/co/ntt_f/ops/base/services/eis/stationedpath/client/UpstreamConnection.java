package jp.co.ntt_f.ops.base.services.eis.stationedpath.client;

import java.util.Iterator;
import java.util.LinkedList;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
import jp.co.nttcom.raspberry.integration.systemconnection.outbound.simple.ISimpleEisConnection;

import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisClientId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderIpAddress;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.eis.CommonEisManager;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.eis.base.StationPathInitReplyBO;
import jp.co.ntt_f.ops.message.eis.base.items.CommDirectionDiv;
import jp.co.ntt_f.ops.message.eis.base.items.CommMethodDiv;
import jp.co.ntt_f.ops.message.eis.base.items.MsgDeliveryFlag;

/**
 * <p>[概 要] 常駐パスの上り接続を表現します。</p>
 * <p>[詳 細] (以下を参照)
 * <ol type="1">
 * <li>送信の中断／再開を可能とする発呼コネクションです。</li>
 * <li>中断契機については中断要求の通知、または送信エラーの発生となります。</li>
 * <li>中断されている間に送信要求があった場合は、送信対象の電文を内部の保留キューに
 *     登録して実際には送信しないようにします。</li>
 * <li>中断状態は外部からの再開要求が通知されるまで継続します。</li>
 * <li>再開要求が通知された場合、まず保留キューに登録されていた全ての電文を送信します。
 *     その後、電文の送信完了時点で中断状態を解除します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
final class UpstreamConnection {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpstreamConnection.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(UpstreamConnection.class);

    /**
     * プライベートロックです。
     */
    private final Object lock = new Object();

    /**
     * クライアント ID です。
     */
    private final String clientId;

    /**
     * 常駐パス初期設定要求電文の受信タイムアウト時間です。
     */
    private final long initReqTimeout;

    /**
     * 通信方式区分です。
     */
    private final CommMethodDiv commMethodDiv;

    /**
     * エラーハンドラです。
     */
    private final IStationedPathErrorHandler errorHandler;

    /**
     * 保留キューです。
     */
    private LinkedList queue = new LinkedList();

    /**
     * 上り接続となる発呼コネクションです。
     */
    private ISimpleEisConnection upstreamConn;

    /**
     * すでに接続されているかどうかを示します。
     */
    private boolean connected;

    /**
     * 中断されているかどうかを示します。
     */
    private boolean suspended;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からのインスタンス生成を禁止します。</p>
     * @param connParams パラメータオブジェクト
     */
    UpstreamConnection(ConnectionParameters connParams) {

        clientId = connParams.getClientId();
        initReqTimeout = connParams.getInitReqTimeout();
        commMethodDiv = connParams.getCommMethodDiv();
        errorHandler = connParams.getErrorHandler();

    }

    /**
     * <p>[概 要] 上り接続となる発呼コネクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] すでに発呼コネクションが取得されている状態で呼び出された場合は、
     *            何もせずに false を返します。</p>
     * @param cfName コネクションファクトリ名
     * @throws ComwareEisConnectionException 発呼コネクションの取得に失敗した場合
     * @return 発呼コネクションを取得した場合は true、何もしなかった場合は false
     */
    boolean connect(String cfName) throws ComwareEisConnectionException {

        synchronized (lock) {
            if (connected) {
                return false;
            }
        }

        // 同期ブロック内で発呼コネクションの取得を行うと、発呼コネクションの
        // 取得エラーが発生するまでに時間がかかった場合に、電文送信もブロック
        // されてしまうので、それを避けるために発呼コネクションの取得は同期
        // ブロック外で行っている点に注意
        ISimpleEisConnection simpleConn = getOutboundConnection(cfName);

        synchronized (lock) {
            upstreamConn = simpleConn;
            connected = true;
        }

        return true;

    }

    /**
     * <p>[概 要] 上り接続となる発呼コネクションを切断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] すでに発呼コネクションが切断されている状態で呼び出された場合は、
     *            何もせずに false を返します。</p>
     * @return 発呼コネクションを切断した場合は true、何もしなかった場合は false
     */
    boolean disconnect() {

        synchronized (lock) {
            if (!connected) {
                return false;
            }

            upstreamConn.disconnect();
            upstreamConn = null;
            connected = false;
        }

        return true;

    }

    /**
     * <p>[概 要] 電文を送信します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <p><b>正常時</b></p>
     * <p>上り接続の発呼コネクションがすでに取得されていて、電文の送信も中断されて
     *    いない場合は、即座に電文を送信します。</p>
     * <p><b>コネクション切断時</b></p>
     * <p>電文の送信は行わず、内部の保留キューへ電文を登録して処理を終了します。</p>
     * <p><b>中断時</b></p>
     * <p>電文の送信は行わず、内部の保留キューへ電文を登録して処理を終了します。</p>
     * <p><b>送信エラー時</b></p>
     * <ol type="1">
     * <li>送信対象の電文を内部の保留キューへ登録します。</li>
     * <li>エラーハンドラへの通知を行います。</li>
     * <li>自分自身の状態を中断状態へ遷移します。
     *     この中断状態はエラーハンドラによって解除されます。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param message 送信対象の電文
     * @return 電文を送信した場合は true、電文を送信しなかった場合は false
     */
    boolean send(AbstractNodeMessage message) {

        Exception ex = null;

        synchronized (lock) {
            if (!connected || suspended) {
                queue.add(message);
                return false;
            }

            try {
                upstreamConn.send(message);
            } catch (ComwareEisConnectionException connEx) {
                // 送信に失敗したのでいったん保留キューに登録する
                queue.add(message);

                // 中断状態に遷移する
                suspended = true;

                ex = connEx;
            }
        }

        if (ex != null) {
            // 送信エラーが発生したことをエラーハンドラへ通知する。
            // 同期ブロック外で通知しないと、常駐パスクライアントマネージャが
            // 常駐パスの再接続を行うためにこのオブジェクトへアクセスした際に
            // デッドロックが発生する点に注意
            errorHandler.handleError(clientId, ex);
        }

        return (ex == null);

    }

    /**
     * <p>[概 要] 強制的に電文を送信します。</p>
     * <p>[詳 細] 上り接続の発呼コネクションがすでに取得されていれば必ず電文を
     *            送信します。</p>
     * <p>[備 考] 送信エラーが発生しても中断状態へは遷移しない点に注意して下さい。</p>
     * @param message 送信対象の電文
     * @throws ComwareEisConnectionException 発呼コネクションが取得されていないか、
     *         電文の送信に失敗した場合
     */
    void sendCompulsorily(AbstractNodeMessage message)
        throws ComwareEisConnectionException
    {

        synchronized (lock) {
            if (!connected) {
                throw new ComwareEisConnectionException(
                    "EIS connection was already disconnected");
            }

            upstreamConn.send(message);
        }

    }

    /**
     * <p>[概 要] 電文の送信を中断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] すでに電文の送信が中断されている状態で呼び出された場合は、
     *            何もせずに false を返します。</p>
     * @return 電文の送信を中断した場合は true、何もしなかった場合は false
     */
    boolean suspend() {

        synchronized (lock) {
            if (suspended) {
                return false;
            }

            suspended = true;
        }

        return true;

    }

    /**
     * <p>[概 要] 電文の送信を再開します。</p>
     * <p>[詳 細] 保留キューに登録されている全ての電文を送信した後に、中断状態を
     *            解除します。</p>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>すでに発呼コネクションが切断されているか、電文の送信が再開されている状態で
     *     呼び出された場合は、何もせずに false を返します。</li>
     * <li>保留キューに登録されている電文を送信している間は、業務処理からの電文送信は
     *     全てブロックされます。これは、電文の送信順序を保証するためです。</li>
     * <li>保留キューに登録されている電文の送信に失敗した場合は、中断状態は
     *     解除されません。</li>
     * </ol>
     * @return 電文の送信を再開した場合は true、何もしなかった場合は false
     * @throws ComwareEisConnectionException 保留キューに登録されている電文の送信に失敗した場合
     */
    boolean resume() throws ComwareEisConnectionException {

        ComwareEisConnectionException ex = null;

        synchronized (lock) {
            if (!connected || !suspended) {
                return false;
            }

            // 保留キューに登録されている全ての電文を送信する
            if (queue.size() > 0) {
                LinkedList oldQueue = queue;
                queue = new LinkedList();
                Iterator it = oldQueue.iterator();

                while (it.hasNext()) {
                    AbstractNodeMessage message = (AbstractNodeMessage)it.next();

                    if (ex == null) {
                        try {
                            upstreamConn.send(message);
                        } catch (ComwareEisConnectionException connEx) {
                            // 送信に失敗した場合は保留キューへ再登録する
                            queue.add(message);
                            ex = connEx;
                        }
                    } else {
                        // 送信エラー発生以降は電文を保留キューへ再登録する
                        queue.add(message);
                    }
                }

                oldQueue.clear();
            }

            // 送信しなかったか、送信エラーが発生しなかった場合は中断状態を解除する。
            if (ex == null) {
                suspended = false;
            }
        }

        if (ex != null) {
            // 送信エラーが発生したことをエラーハンドラへ通知する。
            // 同期ブロック外で通知しないと、常駐パスクライアントマネージャが
            // 常駐パスの再接続を行うためにこのオブジェクトへアクセスした際に
            // デッドロックが発生する点に注意
            errorHandler.handleError(clientId, ex);
            throw ex;
        }

        return true;

    }

    /**
     * <p>[概 要] 上り接続となる発呼コネクションを取得します。</p>
     * <p>[詳 細] (以下を参照)
     * <ol type="1">
     * <li>発呼コネクションを取得します。</li>
     * <li>常駐パス初期設定要求電文をサーバから受信します。</li>
     * <li>常駐パス初期設定応答電文をサーバへ送信します。</li>
     * <li>上記の電文送受信をもう一度行います。
     *     これは、サーバ側の電文受信リスナで切断検知を可能とするためです。</li>
     * <li>全ての処理が正常終了した場合のみ、取得した発呼コネクションを返します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param cfName コネクションファクトリ名
     * @return 上り接続となる発呼コネクション
     * @throws ComwareEisConnectionException 発呼コネクションの取得に失敗した、または
     *         常駐パス初期設定電文の送受信に失敗した場合
     */
    private ISimpleEisConnection getOutboundConnection(String cfName)
        throws  ComwareEisConnectionException
    {

        CommonEisManager em = CommonEisManager.getInstance();

        ISimpleEisConnection simpleConn = em.getOutboundConnection(cfName);

        try {
            StationPathInitReplyBO replyMsg = new StationPathInitReplyBO();

            replyMsg.setEisClientId(new EisClientId(clientId));
            replyMsg.setEisMessageId(StationPathInitReplyBO.MESSAGE_ID);
            replyMsg.setSenderIpAddress(new SenderIpAddress(
                AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS)));
            replyMsg.setCommMethodDiv(commMethodDiv);
            replyMsg.setCommDirectionDiv(CommDirectionDiv.UPSTREAM);

            for (int i = 0; i < 2; i++) {
                // サーバから常駐パス初期設定要求電文を受信する
                simpleConn.receive(initReqTimeout);

                if (i == 0) {
                    // 初回の常駐パス初期設定応答電文はサーバ側の受信待ち
                    // 着呼コネクションに返すようにする
                    replyMsg.setMsgDeliveryFlag(MsgDeliveryFlag.DELIVERED);
                } else {
                    // 2 回目の常駐パス初期設定応答電文はサーバ側の電文受信リスナに
                    // 通知されるようにする
                    replyMsg.setMsgDeliveryFlag(MsgDeliveryFlag.NOT_DELIVERED);
                }

                replyMsg.refreshMessageLength();

                // サーバへ常駐パス初期設定応答電文を送信する。
                // サーバ側はこの電文で通信形式と通信方向を判定する
                simpleConn.send(replyMsg);
            }
        } catch (ComwareEisConnectionException connEx) {
            simpleConn.disconnect();
            throw connEx;
        }

        return simpleConn;

    }

}

/*
 * $Log: UpstreamConnection.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
