package jp.co.ntt_f.ops.base.services.eis.stationedpath.client;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IMessage;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionTimeoutException;
import jp.co.nttcom.raspberry.integration.systemconnection.outbound.simple.ISimpleEisConnection;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;
import jp.co.nttcom.raspberry.services.clientnotification.ReceiverManager;

import jp.co.ntt_f.ops.base.message.eis.items.node.EisClientId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderIpAddress;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.eis.CommonEisManager;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0062FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.message.eis.base.StationPathInitReplyBO;
import jp.co.ntt_f.ops.message.eis.base.SwitchbackFinishBO;
import jp.co.ntt_f.ops.message.eis.base.items.CommDirectionDiv;
import jp.co.ntt_f.ops.message.eis.base.items.CommMethodDiv;
import jp.co.ntt_f.ops.message.eis.base.items.MsgDeliveryFlag;

//CWK2-0062FC2 追加行
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;

/**
 * <p>[概 要] 常駐パスの下り接続を表現します。</p>
 * <p>[詳 細] (以下を参照)
 * <ol type="1">
 * <li>受信の中断／再開を可能とする発呼コネクションです。</li>
 * <li>中断契機については外部からの中断要求、または受信エラーの発生となります。</li>
 * <li>中断状態は外部からの再開要求が通知されるまで継続します。</li>
 * <li>再開要求が通知された場合は中断状態を解除し、受信を再開します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0062FC2 対応。</p>
 * <p>[履 歴] 2013/07/31 故障管理ID:0001962 対応。</p>
 * <p>Copyright(c) 2005,2013 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/08/02 重井 真 CWK2-0062FC2 メッセージ種別変更
 * @author 2013/07/31 林 範そく 故障管理ID:0001962 故障対応
 */
final class DownstreamConnection {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DownstreamConnection.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * スレッド名の接尾辞です。
     */
    private static final String THREAD_NAME_SUFFIX = "-DownstreamThread";

    /**
     * 切り戻しイベント終了通知電文のメッセージ ID です。
     */
    private static final String MSG_ID_SWITCHBACK_FINISH
        = SwitchbackFinishBO.MESSAGE_ID.getValue();

    /**
     * 切り戻しイベント終了通知電文をリスナへ通知する際の遅延時間です。
     */
    private static final long NOTIFICATION_DELAY = 1000L;

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DownstreamConnection.class);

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
     * 受信タイムアウト時間です。
     */
    private final long receiptTimeout;

    /**
     * 通信方式区分です。
     */
    private final CommMethodDiv commMethodDiv;

    /**
     * エラーハンドラです。
     */
    private final IStationedPathErrorHandler errorHandler;

    /**
     * 電文受信スレッド名です。
     */
    private final String threadName;

    /**
     * 下り接続となる発呼コネクションです。
     */
    private ISimpleEisConnection downstreamConn;

    /**
     * 電文受信スレッドです。
     */
    private Thread thread;

    /**
     * すでに接続されているかどうかを示します。
     */
    private boolean connected;

    /**
     * 停止されているかどうかを示します。
     */
    private boolean stopped;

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
    DownstreamConnection(ConnectionParameters connParams) {

        clientId = connParams.getClientId();
        receiptTimeout = connParams.getDownstreamTimeout();
        initReqTimeout = connParams.getInitReqTimeout();
        commMethodDiv = connParams.getCommMethodDiv();
        errorHandler = connParams.getErrorHandler();

        // 電文受信スレッド名はクライアント ID から決定できるので先に編集する
        threadName = clientId + THREAD_NAME_SUFFIX;

    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 下り接続となる発呼コネクションを取得し、電文受信スレッドを
     *            開始します。</p>
     * <p>[備 考] すでに発呼コネクションが取得されている状態で呼び出された場合は、
     *            何もせずに false を返します。</p>
     * @param cfName コネクションファクトリ名
     * @throws ComwareEisConnectionException 発呼コネクションの取得に失敗した場合
     * @return 発呼コネクションを取得した場合は true、何もしなかった場合は false
     */
    boolean initialize(String cfName) throws ComwareEisConnectionException {

        // 発呼コネクションを取得する
        if (!connect(cfName)) {
            return false;
        }

        // 電文受信スレッドを開始する
        synchronized (lock) {
            stopped = false;
            suspended = false;
            thread = new DownstreamThread(threadName);
            thread.start();
        }

        return true;

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 電文受信スレッドを終了し、下り接続となる発呼コネクションを
     *            切断します。</p>
     * <p>[備 考] すでに発呼コネクションが切断されている状態で呼び出された場合は、
     *            何もせずに false を返します。</p>
     * @return 発呼コネクションを切断した場合は true、何もしなかった場合は false
     */
    boolean terminate() {

        Thread th = null;

        synchronized (lock) {
            if (stopped) {
                return false;
            }

            th = thread;
            thread = null;

            stopped = true;

            if (suspended) {
                // 中断している場合は電文受信スレッドの処理を再開させる。
                // あらかじめ、stopped フラグを立ててあるので、電文受信スレッドは
                // 必ず終了する点に注意
                lock.notify();
            } else {
                // 中断していない場合は受信待ちの状態なので電文受信スレッドへ
                // 割り込みをかける
                th.interrupt();
            }
        }

        try {
            // 発呼コネクションの切断は電文受信スレッドが完全に終了してから行う
            th.join();
        } catch (InterruptedException irEx) {
            //CWK2-0062FC2 修正開始
            // 予期しないスレッド割り込みのため無視する。
            // ただし、スレッド割り込みが発生したことは情報ログとして記録する
            //writeWarningLog(irEx);
            writeInterruptLog();
            //CWK2-0062FC2 修正終了
        }

        // 発呼コネクションを切断する
        disconnect();

        return true;

    }

    /**
     * <p>[概 要] 下り接続となる発呼コネクションを取得します。</p>
     * <p>[詳 細] 特にありません。</li>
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

            downstreamConn = getOutboundConnection(cfName);
            connected = true;
        }

        return true;

    }

    /**
     * <p>[概 要] 下り接続となる発呼コネクションを切断します。</p>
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

            downstreamConn.disconnect();
            downstreamConn = null;
            connected = false;
        }

        return true;

    }

    /**
     * <p>[概 要] 電文の受信を中断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] すでに電文の受信が中断されている状態で呼び出された場合は、
     *            何もせずに false を返します。</p>
     * @return 電文の受信を中断した場合は true、何もしなかった場合は false
     */
    boolean suspend() {

        synchronized (lock) {
            if (suspended) {
                return false;
            }

            // 受信待ちの状態はスレッド割り込みでのみ解除可能である
            suspended = true;
            thread.interrupt();
        }

        return true;

    }

    /**
     * <p>[概 要] 電文の受信を再開します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] すでに発呼コネクションが切断されているか、電文の受信が再開されている
     *            状態で呼び出された場合は、何もせずに false を返します。</p>
     * @return 電文の受信を再開した場合は true、何もしなかった場合は false
     */
    boolean resume() {

        synchronized (lock) {
            if (!connected || !suspended) {
                return false;
            }

            // 再開待ちの状態はモニタへの通知でのみ解除可能である
            suspended = false;
            lock.notify();
        }

        return true;

    }

    // 故障管理ID:0001962 追加開始
    /**
     * <p>[概 要] 中断されているかどうかを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 中断フラグ 中断されている場合はtrue、中断されていない場合はfalse
     */
    protected boolean isSuspended() {
        return suspended;
    }

    /**
     * <p>[概 要] 停止されているかどうかを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停止フラグ 停止されている場合はtrue、停止されていない場合はfalse
     */
    protected boolean isStopped() {
        return stopped;
    }
    // 故障管理ID:0001962 追加終了

    /**
     * <p>[概 要] 下り接続となる発呼コネクションを取得します。</p>
     * <p>[詳 細] (以下を参照)
     * <ol type="1">
     * <li>発呼コネクションを取得します。</li>
     * <li>常駐パス初期設定要求電文をサーバから受信します。</li>
     * <li>常駐パス初期設定応答電文をサーバへ送信します。</li>
     * <li>全ての処理が正常終了した場合のみ、取得した発呼コネクションを返します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param cfName コネクションファクトリ名
     * @return 下り接続となる発呼コネクション
     * @throws ComwareEisConnectionException 発呼コネクションの取得に失敗した、または
     *         常駐パス初期設定電文の送受信に失敗した場合
     */
    private ISimpleEisConnection getOutboundConnection(String cfName)
        throws  ComwareEisConnectionException
    {

        CommonEisManager em = CommonEisManager.getInstance();

        ISimpleEisConnection simpleConn = em.getOutboundConnection(cfName);

        try {
            // サーバから常駐パス初期設定要求電文を受信する
            simpleConn.receive(initReqTimeout);

            StationPathInitReplyBO replyMsg = new StationPathInitReplyBO();

            replyMsg.setEisClientId(new EisClientId(clientId));
            replyMsg.setEisMessageId(StationPathInitReplyBO.MESSAGE_ID);
            replyMsg.setSenderIpAddress(new SenderIpAddress(
                AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS)));
            replyMsg.setCommMethodDiv(commMethodDiv);
            replyMsg.setCommDirectionDiv(CommDirectionDiv.DOWNSTREAM);
            replyMsg.setMsgDeliveryFlag(MsgDeliveryFlag.DELIVERED);
            replyMsg.refreshMessageLength();

            // サーバへ常駐パス初期設定応答電文を送信する。
            // サーバ側はこの電文で通信形式と通信方向を判定する
            simpleConn.send(replyMsg);
        } catch (ComwareEisConnectionException connEx) {
            simpleConn.disconnect();
            throw connEx;
        }

        return simpleConn;

    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param t システム異常ログの出力原因となった例外
     */
    private void writeFatalErrorLog(Throwable t) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(
            AdhocConfigMap.get(AdhocConfigMapKeys.BASE_FUNCTION_NAME));
        logHelper.setUserId(
            AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId("LZ00104");
        logHelper.setException(t);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] スレッド割り込みを無視したことを通知する警告ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0062FC2 対応により削除。</p>
     * @param t 警告ログの出力原因となった例外
     */
    //private void writeWarningLog(Throwable t) {
    //
    //    WarningLogHelper logHelper = new WarningLogHelper();
    //    logHelper.setExecutorName(
    //        AdhocConfigMap.get(AdhocConfigMapKeys.BASE_FUNCTION_NAME));
    //    logHelper.setUserId(
    //        AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
    //    logHelper.setMessageId("LJ01007");
    //    logHelper.setMessageValues(new String[] {threadName});
    //    logHelper.setException(t);
    //    logHelper.writeLog();
    //
    //}

    /**
     * <p>[概 要] スレッド割り込みを無視したことを通知する情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0062FC2 対応により追加。</p>
     */
    private void writeInterruptLog() {

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(
            AdhocConfigMap.get(AdhocConfigMapKeys.BASE_FUNCTION_NAME));
        logHelper.setUserId(
            AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId("LJ01007");
        logHelper.setMessageValues(new String[] {threadName});
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 下り接続の発呼コネクションから電文を受信するためのスレッドです。</p>
     * <p>[詳 細] 発呼コネクションの接続先から送信された電文は、能動的に受信しない限り
     *            Raspberry フレームワークによって破棄されるため、このスレッドで無限に
     *            受信を繰り返します。
     *            電文を受信した場合は、あらかじめ登録されたリスナへ受信した電文を
     *            引き渡します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
     *            全てのメソッドが複数のスレッドから並行して使用できるよう
     *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 重井 真
     */
    private class DownstreamThread extends Thread {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: DownstreamConnection.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

        /**
         * 切り戻しイベント終了通知電文をリスナへ通知するためのスレッドの名前です。
         */
        private final String notifierThreadName;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param name スレッドの名前
         */
        public DownstreamThread(String name) {
            super(name);
            notifierThreadName = name + "-Notifier";
        }

        /**
         * <p>[概 要] 下り接続の発呼コネクションから電文を受信します。</p>
         * <p>[詳 細] このスレッドへの終了要求が通知されるまで、下り接続の
         *            発呼コネクションから電文を受信し続けます。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void run() {

            if (MHH.isDebug()) {
                MHH.debug(getName() + " was started");
            }

            ReceiverManager rm = ReceiverManager.getInstance();
            ISimpleEisConnection simpleConn = null;

            while (true) {
                // メインメモリから下り接続の発呼コネクションを取得する
                simpleConn = getDownstreamConnection();

                // 終了要求が通知された場合はスレッドを終了する
                if (simpleConn == null) {
                    return;
                }

                // 下り接続の発呼コネクションから電文を受信する
                IMessage message = receiveMessage(simpleConn);

                if (message != null) {
                    // 受信した電文が切り戻しイベント終了通知電文の場合は、電文に対応する
                    // 業務処理で下り接続による電文受信の中断が行われるので、その中断が
                    // 正常に動作するように別スレッドでリスナへの通知を行う。
                    // なお、それ以外の電文についてはこのスレッドで業務処理を実行しても
                    // 特に問題は発生しないのでこのスレッドでリスナへの通知を行う
                    if (MSG_ID_SWITCHBACK_FINISH.equals(message.getMessageId())) {
                        new AsynchronousNotificationThread(
                            notifierThreadName, message).start();
                    } else {
                        try {
                            // 受信した電文をリスナへ通知する
                            rm.notifyReceipt(message.getClientId(), message);
                        } catch (ComwareCommunicationManagerException commEx) {
                            // 例外が発生しても処理を継続する。
                            // ただし、例外が発生したことはシステム異常ログとして記録する
                            writeFatalErrorLog(commEx);
                        }
                    }
                }
            }

        }

        /**
         * <p>[概 要] 下り接続として取得した発呼コネクションを取得します。</p>
         * <p>[詳 細] (以下を参照)</p>
         * <ol type="1">
         * <li>すでに終了要求が通知されている場合は null を返します。</li>
         * <li>すでに中断要求が通知されている場合は再開要求が通知されるまで待機します。</li>
         * <li>再開要求待ちの状態で終了要求が通知された場合は null を返します。</li>
         * <li>終了／中断要求が通知されていない場合は、メインメモリから下り接続として
         *     取得した発呼コネクションを取得します。</li>
         * </ol>
         * <p>[備 考] 特にありません。</p>
         * @return 下り接続として取得した発呼コネクション。ただし、終了要求が通知された場合は null
         */
        private ISimpleEisConnection getDownstreamConnection() {

            ISimpleEisConnection simpleConn = null;

            synchronized (lock) {
                if (stopped) {
                    if (MHH.isDebug()) {
                        MHH.debug(getName() + " was stopped");
                    }

                    // 終了要求が通知されている場合は null を返す
                    return null;
                } else if (suspended) {
                    if (MHH.isDebug()) {
                        MHH.debug(getName() + " was suspended");
                    }

                    // 中断要求が通知された場合は終了要求が通知されるか、
                    // 再開要求が通知されるまで待機する
                    while (!stopped && suspended) {
                        try {
                            lock.wait();
                        } catch (InterruptedException irEx) {
                            //CWK2-0062FC2 修正開始
                            // 予期しないスレッド割り込みのため無視する。
                            // ただし、スレッド割り込みが発生したことは情報ログとして記録する
                            //writeWarningLog(irEx);
                            writeInterruptLog();
                            //CWK2-0062FC2 修正終了
                        }
                    }

                    if (stopped) {
                        if (MHH.isDebug()) {
                            MHH.debug(getName() + " was stopped");
                        }

                        // 終了要求が通知された場合は null を返す
                        return null;
                    }

                    if (MHH.isDebug()) {
                        MHH.debug(getName() + " was resumed");
                    }
                }

                // 下り接続の発呼コネクションは常にメインメモリの内容を参照する
                simpleConn = downstreamConn;
            }

            return simpleConn;

        }

        /**
         * <p>[概 要] 電文を受信します。</p>
         * <p>[詳 細] (以下を参照)</p>
         * <ol type="1">
         * <li>下り接続として取得した発呼コネクションを使用して電文を受信します。</li>
         * <li>受信エラーが発生した場合はエラーハンドラへの通知を行います。</li>
         * <li>エラーハンドラへの通知後は自ら中断状態へ遷移します。
         *     この中断状態はエラーハンドラによって解除されます。</li>
         * </ol>
         * <p>[備 考] 特にありません。</p>
         * @param simpleConn 下り接続として取得した発呼コネクション
         * @return 受信した電文。ただし、電文を受信しなかった場合は null
         */
        private IMessage receiveMessage(ISimpleEisConnection simpleConn) {

            IMessage message = null;

            try {
                // 下り接続として取得した発呼コネクションから電文を受信する
                message = simpleConn.receive(receiptTimeout);
            } catch (ComwareEisConnectionTimeoutException timeoutEx) {
                // タイムアウトが発生した場合は null を返す
                if (MHH.isDebug()) {
                    MHH.debug("Timeout in " + getName());
                }
            } catch (ComwareEisConnectionException connEx) {
                // 受信エラーの原因がスレッド割り込みだった場合は null を返す
                if (isCauseInterruptedException(connEx)) {
                    return null;
                }

                // エラーハンドラへの通知は同期ブロック外で行うので、中断状態への
                // 遷移はエラーハンドラへの通知前に行う必要がある。
                synchronized (lock) {
                    suspended = true;
                }

                // 受信エラーが発生したことをエラーハンドラへ通知する。
                // 同期ブロック外で通知しないと、常駐パスクライアントマネージャが
                // 常駐パスの再接続を行うためにこのオブジェクトへアクセスした際に
                // デッドロックが発生する点に注意
                errorHandler.handleError(clientId, connEx);

                synchronized (lock) {
                    // 中断状態が解除されているかチェックし、まだ中断されているなら
                    // 終了要求が通知されるか、再開要求が通知されるまで待機する。
                    // 常駐パスクライアントマネージャによる常駐パスの再接続処理が
                    // ロックを延々と保持し続けた場合、この同期ブロックに突入した
                    // 時点ですでに中断状態が解除されている可能性がある点に注意
                    if (suspended) {
                        if (MHH.isDebug()) {
                            MHH.debug(getName() + " was suspended");
                        }

                        while (!stopped && suspended) {
                            try {
                                lock.wait();
                            } catch (InterruptedException irEx) {
                                //CWK2-0062FC2 修正開始
                                // 予期しないスレッド割り込みのため無視する。
                                // ただし、スレッド割り込みが発生したことは
                                // 警告ログとして記録する
                                //writeWarningLog(irEx);
                                writeInterruptLog();
                                //CWK2-0062FC2 修正終了
                            }
                        }

                        if (MHH.isDebug()) {
                            MHH.debug(getName() + " was stopped or resumed");
                        }
                    }
                }
            }

            return message;

        }

        /**
         * <p>[概 要] 電文受信エラーの原因がスレッド割り込みかどうかを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param e 電文受信時に発生した例外
         * @return 原因がスレッド割り込みなら true、そうでなければ false
         */
        private boolean isCauseInterruptedException(ComwareEisConnectionException e) {

            Throwable cause = e.getCause();

            while (cause != null) {
                if (cause instanceof InterruptedException) {
                    return true;
                } else {
                    cause = cause.getCause();
                }
            }

            return false;

        }

    }

    /**
     * <p>[概 要] 切り戻しイベント終了通知電文をリスナへ通知するためのスレッドです。</p>
     * <p>[詳 細] 切り戻しイベント終了通知電文を受信した場合は下り接続での電文受信を
     *            中断する必要がありますが、中断そのものを電文受信スレッドで行うことは
     *            できません。(自分自身を中断することはできません)
     *            このため、切り戻しイベント終了通知電文のリスナ通知はこのスレッドで
     *            非同期に実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
     *            全てのメソッドが複数のスレッドから並行して使用できるよう
     *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 重井 真
     */
    private class AsynchronousNotificationThread extends Thread {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: DownstreamConnection.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

        /**
         * 切り戻しイベント終了通知電文です。
         */
        private final IMessage message;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param name スレッドの名前
         * @param newMessage 切り戻しイベント終了通知電文
         */
        public AsynchronousNotificationThread(String name, IMessage newMessage) {
            super(name);
            message = newMessage;
        }

        /**
         * <p>[概 要] 切り戻しイベント終了通知電文を受信したことをリスナへ通知します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void run() {

            if (MHH.isDebug()) {
                MHH.debug("run " + getName());
            }

            try {
                // 電文受信スレッドが受信待ちの状態へ遷移させるために一定時間遅延する
                Thread.sleep(NOTIFICATION_DELAY);
            } catch (InterruptedException irEx) {
                //CWK2-0062FC2 修正開始
                // 予期しないスレッド割り込みのため無視する。
                // ただし、スレッド割り込みが発生したことは警告ログとして記録する
                //writeWarningLog(irEx);
                writeInterruptLog();
                //CWK2-0062FC2 修正終了
            }

            ReceiverManager rm = ReceiverManager.getInstance();

            try {
                // 受信した電文をリスナへ通知する
                rm.notifyReceipt(message.getClientId(), message);
            } catch (ComwareCommunicationManagerException commEx) {
                // 例外が発生しても処理を継続する。
                // ただし、例外が発生したことはシステム異常ログとして記録する
                writeFatalErrorLog(commEx);
            }

        }

    }

}

/*
 * $Log: DownstreamConnection.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
