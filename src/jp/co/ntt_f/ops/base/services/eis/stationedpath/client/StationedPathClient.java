package jp.co.ntt_f.ops.base.services.eis.stationedpath.client;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IMessage;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;
import jp.co.nttcom.raspberry.services.clientnotification.DisconnectEvent;
import jp.co.nttcom.raspberry.services.clientnotification.IReceipt;

import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;

/**
 * <p>[概 要] 常駐パスクライアントです。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>サーバとの常駐パスを表現し、電文の送受信を行います。</li>
 * <li>電文を送信するための上り接続と、電文を受信するための下り接続の計 2 つの
 *     発呼コネクションを内部に保有します。なお、下り接続についてはパラメータに
 *     よってその有無を切り替えることが可能です。</li>
 * <li>任意のタイミングでの電文送受信の中断／再開をサポートします。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2013/07/31 故障管理ID:0001962 対応。</p>
 * <p>Copyright(c) 2005, 2013 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2013/07/31 林 範そく 故障管理ID:0001962 故障対応
 */
final class StationedPathClient implements IReceipt {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StationedPathClient.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(StationedPathClient.class);

    /**
     * 接続パラメータです。
     */
    private final ConnectionParameters connParams;

    /**
     * 上り接続です。
     */
    private final UpstreamConnection upstreamConn;

    /**
     * 下り接続です。
     */
    private final DownstreamConnection downstreamConn;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からのインスタンス生成を禁止します。</p>
     * @param newConnParams 接続パラメータ
     */
    StationedPathClient(ConnectionParameters newConnParams) {

        upstreamConn = new UpstreamConnection(newConnParams);

        // 下り接続オブジェクトは必要な場合のみ生成する
        if (newConnParams.requiresDownstream()) {
            downstreamConn = new DownstreamConnection(newConnParams);
        } else {
            downstreamConn = null;
        }

        connParams = newConnParams;

    }

    /**
     * <p>[概 要] 電文をサーバへ送信します。</p>
     * <p>[詳 細] 上り接続となる発呼コネクションを使用して、ReceiverManager から
     *            受信した電文をそのままサーバへ送信します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId クライアント ID
     * @param message 送信対象の電文
     * @throws ComwareCommunicationManagerException 送信対象の電文がノード間電文でない場合
     */
    public void notifyReceipt(String clientId, IMessage message)
        throws ComwareCommunicationManagerException
    {

        if (message instanceof AbstractNodeMessage) {
            upstreamConn.send((AbstractNodeMessage)message);
        } else {
            throw new ComwareCommunicationManagerException(
                message.getClass().getName()
                + " must inherit "
                + AbstractNodeMessage.class.getName()
            );
        }

    }

    /**
     * <p>[概 要] サーバ・EIS間の切断通知を受けます。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] このメソッドが実行されることはありません。</p>
     * @param event 切断イベント
     */
    public void notifyEisDisconnect(DisconnectEvent event) {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>上り接続となる発呼コネクションを取得します。</li>
     * <li>接続パラメータの下り接続の有無が true の場合のみ、下り接続となる発呼
     *     コネクションを取得し、電文受信スレッドを開始します。</li>
     * </ol>
     * <p>[備 考] すでに初期処理が実行されている状態で呼び出された場合は、何もせずに
     *            false を返します。</p>
     * @param cfName コネクションファクトリ名
     * @return 初期処理を実行した場合は true、何もしなかった場合は false
     * @throws ComwareEisConnectionException 発呼コネクションの取得に失敗した場合
     */
    boolean initialize(String cfName) throws ComwareEisConnectionException {

        boolean initialized = false;

        // 上り接続となる発呼コネクションを取得する
        initialized = upstreamConn.connect(cfName);

        if (connParams.requiresDownstream()) {
            // 下り接続となる発呼コネクションを取得し、電文受信スレッドを開始する
            try {
                downstreamConn.initialize(cfName);
            } catch (ComwareEisConnectionException connEx) {
                // 直前に上り接続となる発呼コネクションを取得しているので、
                // 実際には下り接続となる発呼コネクションの取得に失敗する
                // ことはありえないが、念のため失敗した場合には上り接続と
                // なる発呼コネクションを切断するようにする
                upstreamConn.disconnect();
                throw connEx;
            }
        }

        return initialized;

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>上り接続となる発呼コネクションを切断します。</li>
     * <li>接続パラメータの下り接続の有無が true の場合のみ、電文受信スレッドを
     *     終了し、下り接続となる発呼コネクションを切断します。</li>
     * </ol>
     * <p>[備 考] すでに終了処理が実行されている状態で呼び出された場合は、何もせずに
     *            false を返します。</p>
     * @return 終了処理を実行した場合は true、何もしなかった場合は false
     */
    boolean terminate() {

        boolean terminated = false;

        // 上り接続となる発呼コネクションを切断する
        terminated = upstreamConn.disconnect();

        if (connParams.requiresDownstream()) {
            // 電文受信スレッドを終了し、下り接続となる発呼コネクションを切断する
            downstreamConn.terminate();
        }

        return terminated;

    }

    /**
     * <p>[概 要] 発呼コネクションを取得します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>上り接続となる発呼コネクションを取得します。</li>
     * <li>接続パラメータの下り接続の有無が true の場合のみ、下り接続となる発呼
     *     コネクションを取得します。</li>
     * </ol>
     * <p>[備 考] すでに発呼コネクションが取得されている状態で呼び出された場合は、
     *            何もせずに false を返します。</p>
     * @param cfName コネクションファクトリ名
     * @return 発呼コネクションを取得した場合は true、何もしなかった場合は false
     * @throws ComwareEisConnectionException 発呼コネクションの取得に失敗した場合
     */
    boolean connect(String cfName) throws ComwareEisConnectionException {

        boolean connected = false;

        // 上り接続となる発呼コネクションを取得する
        connected = upstreamConn.connect(cfName);

        if (connParams.requiresDownstream()) {
            // 下り接続となる発呼コネクションを取得する
            try {
                downstreamConn.connect(cfName);
            } catch (ComwareEisConnectionException connEx) {
                // 直前に上り接続となる発呼コネクションを取得しているので、
                // 実際には下り接続となる発呼コネクションの取得に失敗する
                // ことはありえないが、念のため失敗した場合には上り接続と
                // なる発呼コネクションを切断するようにする
                upstreamConn.disconnect();
                throw connEx;
            }
        }

        return connected;

    }

    /**
     * <p>[概 要] 発呼コネクションを切断します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>上り接続となる発呼コネクションを切断します。</li>
     * <li>接続パラメータの下り接続の有無が true の場合のみ、下り接続となる発呼
     *     コネクションを切断します。</li>
     * </ol>
     * <p>[備 考] すでに発呼コネクションが切断されている状態で呼び出された場合は、
     *            何もせずに false を返します。</p>
     * @return 発呼コネクションを切断した場合は true、何もしなかった場合は false
     */
    boolean disconnect() {

        boolean disconnected = false;

        // 上り接続となる発呼コネクションを切断する
        disconnected = upstreamConn.disconnect();

        if (connParams.requiresDownstream()) {
            // 下り接続となる発呼コネクションを切断する
            downstreamConn.disconnect();
        }

        return disconnected;

    }

    /**
     * <p>[概 要] 電文の送信を中断します。</p>
     * <p>[詳 細] 上り接続となる発呼コネクションによる電文の送信を中断します。</p>
     * <p>[備 考] すでに中断されている状態で呼び出された場合は、何もせずに
     *            false を返します。</p>
     * @return 電文の送信を中断した場合は true、何もしなかった場合は false
     */
    boolean suspendUpstream() {
        return upstreamConn.suspend();
    }

    /**
     * <p>[概 要] 電文の受信を中断します。</p>
     * <p>[詳 細] 下り接続となる発呼コネクションによる電文の受信を中断します。</p>
     * <p>[備 考] 以下のいずれかに該当する場合は、何もせずに false を返します。</p>
     * <ol type="1">
     * <li>接続パラメータの下り接続の有無が false</li>
     * <li>すでに中断されている</li>
     * </ol>
     * @return 電文の受信を中断した場合は true、何もしなかった場合は false
     */
    boolean suspendDownstream() {

        boolean suspended = false;

        if (connParams.requiresDownstream()) {
            suspended = downstreamConn.suspend();
        }

        return suspended;

    }

    /**
     * <p>[概 要] 電文の送信を再開します。</p>
     * <p>[詳 細] 上り接続となる発呼コネクションによる電文の送信を再開します。</p>
     * <p>[備 考] すでに再開されている状態で呼び出された場合は、何もせずに
     *            false を返します。</p>
     * @return 電文の送信を再開した場合は true、何もしなかった場合は false
     * @throws ComwareEisConnectionException 電文送信の再開に失敗した場合
     */
    boolean resumeUpstream() throws ComwareEisConnectionException {
        return upstreamConn.resume();
    }

    /**
     * <p>[概 要] 電文の受信を再開します。</p>
     * <p>[詳 細] 下り接続となる発呼コネクションによる電文の受信を再開します。</p>
     * <p>[備 考] 以下のいずれかに該当する場合は、何もせずに false を返します。</p>
     * <ol type="1">
     * <li>接続パラメータの下り接続の有無が false</li>
     * <li>すでに再開されている</li>
     * </ol>
     * @return 電文の受信を再開した場合は true、何もしなかった場合は false
     */
    boolean resumeDownstream() {

        boolean resumed = false;

        if (connParams.requiresDownstream()) {
            resumed = downstreamConn.resume();
        }

        return resumed;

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
        upstreamConn.sendCompulsorily(message);
    }

    // 故障管理ID:0001962 追加開始
    /**
     * <p>[概 要] 常駐パスの下り接続状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 常駐パスの下り接続状態
     *         停止されていないかつ、中断中の場合はtrue
     *         そうでない場合はfalse
     */
    protected boolean isDownstreamNotStoppedAndSuspended() {

        if (downstreamConn != null) {
            if ((!downstreamConn.isStopped()) && (downstreamConn.isSuspended())) {
                return true;
            }
        }

        return false;
    }
    // 故障管理ID:0001962 追加終了
}

/*
 * $Log: StationedPathClient.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
