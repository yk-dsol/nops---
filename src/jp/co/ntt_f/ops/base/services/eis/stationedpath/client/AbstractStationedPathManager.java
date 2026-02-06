package jp.co.ntt_f.ops.base.services.eis.stationedpath.client;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.text.DecimalFormat;
import java.text.NumberFormat;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
import jp.co.nttcom.raspberry.services.clientnotification.IReceipt;
import jp.co.nttcom.raspberry.services.clientnotification.ReceiverManager;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisClientId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderIpAddress;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.eis.SimpleMessageReceipt;
import jp.co.ntt_f.ops.base.services.event.SystemEventManager;
import jp.co.ntt_f.ops.base.services.event.NoSuchEventException;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.NodeConnectionLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.ServiceStateConstants;
import jp.co.ntt_f.ops.message.eis.base.items.CommMethodDiv;

/**
 * <p>[概 要] 常駐パスクライアントマネージャの骨格実装です。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>サーバとの常駐パスを管理するためのメソッドを実装します。これらのメソッドは
 *     全てプロテクトされており、サブクラスでオーバーライドすることはできません。</li>
 * <li>以下に関しては骨格実装では決定できないため、サブクラスに決定を委ねています。</li>
 * <ul>
 * <li>使用するエラーハンドラオブジェクト</li>
 * <li>接続先サーバのコネクションファクトリ名</li>
 * </ul>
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
public abstract class AbstractStationedPathManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractStationedPathManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 常駐パスへの介入が行われていないことを示します。
     */
    private static final int UNINTERRUPTED = 0;

    /**
     * 常駐パスによる電文送信が中断されていることを示します。
     */
    private static final int UPSTREAM_SUSPENDED = 1;

    /**
     * 常駐パスによる電文受信が中断されていることを示します。
     */
    private static final int DOWNSTREAM_SUSPENDED = 2;

    /**
     * 常駐パスによる電文受信のみが稼動していることを示します。
     */
    private static final int DOWNSTREAM_RESUMED = 3;

    /**
     * デバッグログ出力用の MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AbstractStationedPathManager.class);

    /**
     * プライベートロックです。
     */
    private final Object lock = new Object();

    /**
     * 現在の状態です。
     */
    private int state = ServiceStateConstants.UNAVAILABLE;

    /**
     * 常駐パスクライアントパラメータです。
     */
    private StationedPathParameters pathParams;

    /**
     * クライアント ID のリストです。
     */
    private List clientIdList;

    /**
     * 次に払い出すクライアント ID のインデックスです。
     */
    private int clientIdIndex;

    /**
     * 常駐パスクライアントのリストです。
     */
    private List clientList;

    /**
     * アプリケーション更新準備の実行状態です。
     */
    private int updatingState = UNINTERRUPTED;

    /**
     * 接続先サーバ切戻・復旧の実行状態です。
     */
    private int recoveryState = UNINTERRUPTED;

    /**
     * 常駐パス再接続スレッドで電文送信の再開が不要かどうかを示します。
     * recoveryState とペアで使用します。
     */
    private boolean ignoresUpstreamResumption;

    /**
     * 常駐パスの再接続が要求されているかどうかを示します。
     */
    private boolean votesForReconnection;

    /**
     * 常駐パス再接続スレッドです。
     */
    private Thread reconnectionThread;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractStationedPathManager() {
    }

    /**
     * <p>[概 要] クライアント ID を払い出します。</p>
     * <p>[詳 細] 現在保有しているクライアント ID を先頭から順番に払い出します。
     *            最後のクライアント ID を払い出した場合、次に返されるクライアント
     *            ID は先頭のクライアント ID になります。</p>
     * <p>[備 考] 初期処理が完了するまでは払い出しは行いません。常に null を返すので
     *            注意して下さい。</p>
     * @return クライアント ID
     */
    public final String nextClientId() {

        String clientId = null;

        synchronized (lock) {
            if (state == ServiceStateConstants.AVAILABLE) {
                // サービス可能な状態であればクライアント ID のリストは
                // 決して空にはならない点に注意
                int size = clientIdList.size();

                if (clientIdIndex >= size) {
                    clientIdIndex = 0;
                }

                clientId = (String)(clientIdList.get(clientIdIndex));
                clientIdIndex++;
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("Next client ID = [" + clientId + "]");
        }

        return clientId;

    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>常駐パスクライアントパラメータの妥当性を検証します。</li>
     * <li>常駐パスクライアント ID のリストを生成します。</li>
     * <li>常駐パスクライアントパラメータと常駐パスクライアント ID のリストから
     *     常駐パスクライアントを生成し、初期処理を実行します。</li>
     * <li>常駐パスクライアントパラメータの下り接続有無が true の場合のみ、
     *     下り接続から受信した電文を受け取るリスナをクライアント・サーバ間
     *     通知機能へ登録します。</li>
     * <li>生成した全ての常駐パスクライアントを「送信電文を受け取るリスナ」として
     *     クライアント・サーバ間通知機能へ登録します。</li>
     * <li>ノード接続ログを出力します。</li>
     * <li>常駐パス再接続スレッドを開始します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param map 常駐パスクライアントパラメータを格納したマップ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public final void initialize(Map map) throws ComwareAppInitFinException {

        synchronized (lock) {
            // 本当に初期状態でない限り初期処理は行わない。
            // 初期状態でない場合にこのメソッドが呼び出された場合は状態遷移の
            // 管理にバグがあるので例外をスローする
            if (state == ServiceStateConstants.UNAVAILABLE) {
                state = ServiceStateConstants.INITIALIZING;
            } else {
                throw new ComwareAppInitFinException(
                    "Illegal state transition. current state = " + state);
            }
        }

        try {
            // 与えられたパラメータを検証し、結果を取得する
            StationedPathParameters newParams
                = StationedPathParametersValidator.validate(map);

            if (MHH.isDebug()) {
                MHH.debug("new parameters are {" + newParams + "}");
            }

            // クライアント ID のリストを生成する
            List newClientIdList = createClientIdList(
                newParams.getConcurrencyLevel(), newParams.getClientIdPrefix());

            ReceiverManager rm = ReceiverManager.getInstance();

            // 下り接続による電文受信を行う場合のみ、下り接続から受信した電文を
            // 受け取るリスナを ReceiverManager に登録する。
            // この時点で登録するのは、あらかじめ登録しておかないと常駐パスを確立して
            // すぐに電文を受信した際に受信した電文を処理できないためである
            if (newParams.requiresDownstream()) {
                rm.putReceipt(
                    newParams.getDownstreamReceiptClientId(), new SimpleMessageReceipt());

                if (MHH.isDebug()) {
                    MHH.debug("invoked putReceipt, clientId = ["
                        + newParams.getDownstreamReceiptClientId() + "]");
                }
            }

            List newClientList = null;

            try {
                newClientList = createClientList(newParams, newClientIdList);
            } catch (ComwareAppInitFinException initEx) {
                // 常駐パスクライアントを生成できなかった場合は
                // 下り接続から受信した電文を受け取るリスナを削除する
                if (newParams.requiresDownstream()) {
                    rm.removeReceipt(newParams.getDownstreamReceiptClientId());

                    if (MHH.isDebug()) {
                        MHH.debug("invoked removeReceipt, clientId = ["
                            + newParams.getDownstreamReceiptClientId() + "]");
                    }
                }

                throw initEx;
            }

            int size = newClientList.size();

            // ReceiverManager へ常駐パスクライアントをリスナとして登録する。
            // 常駐パスクライアントがリスナとして受け取る電文は、ノード内の
            // 各業務処理から常駐パスを使用して送信する必要がある電文である
            for (int i = 0; i < size; i++) {
                String newClientId = (String)newClientIdList.get(i);
                IReceipt newClient = (IReceipt)newClientList.get(i);

                rm.putReceipt(newClientId, newClient);

                if (MHH.isDebug()) {
                    MHH.debug("invoked putReceipt, clientId = [" + newClientId + "]");
                }
            }

            // ノード接続ログを出力する
            writeConnectionLog(
                newParams.getConcurrencyLevel(),
                newParams.getOppositeServerAddress(),
                newParams.getOppositeServerName()
            );

            // このメソッドで取得／編集した情報を全てメインメモリに反映し、
            // 現在の状態をサービス可能な状態へと更新する
            synchronized (lock) {
                pathParams = newParams;
                clientIdList = newClientIdList;
                clientIdIndex = 0;
                clientList = newClientList;

                updatingState = UNINTERRUPTED;
                recoveryState = UNINTERRUPTED;
                votesForReconnection = false;

                reconnectionThread = new ReconnectionThread(
                    newParams.getClientIdPrefix(), getTriggerEventId());

                state = ServiceStateConstants.AVAILABLE;
            }

            // 常駐パス再接続スレッドを開始する
            reconnectionThread.start();
        } catch (ComwareAppInitFinException initEx) {
            // 例外をスローする前に状態遷移をロールバックする
            synchronized (lock) {
                state = ServiceStateConstants.UNAVAILABLE;
            }
            throw initEx;
        }

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>常駐パス再接続スレッドを終了します。</li>
     * <li>全ての常駐パスクライアントについて以下の処理を実行します。</li>
     * <ul>
     * <li>クライアント・サーバ間通知機能から常駐パスクライアントを削除します。</li>
     * <li>常駐パスクライアントの終了処理を実行します。</li>
     * </ul>
     * <li>常駐パスクライアントパラメータの下り接続有無が true の場合のみ、
     *     下り接続から受信した電文を受け取るリスナをクライアント・サーバ間
     *     通知機能から削除します。</li>
     * <li>ノード切断ログを出力します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public final void terminate() throws ComwareAppInitFinException {

        StationedPathParameters oldParams = null;
        List oldClientIdList = null;
        List oldClientList = null;
        Thread oldReconnectionThread = null;

        synchronized (lock) {
            // 本当にサービス可能な状態でない限り終了処理は行わない。
            // サービス可能な状態でない場合にこのメソッドが呼び出された場合は
            // 状態遷移の管理にバグがあるので例外をスローする
            if (state == ServiceStateConstants.AVAILABLE) {
                state = ServiceStateConstants.TERMINATING;
            } else {
                throw new ComwareAppInitFinException(
                    "Illegal state transition. current state = " + state);
            }

            // 同期ブロック内でインスタンスフィールドをクリアするため
            // クリア前の内容をローカル変数にコピーしておく
            oldParams = pathParams;
            oldClientIdList = new ArrayList(clientIdList);
            oldClientList = new ArrayList(clientList);
            oldReconnectionThread = reconnectionThread;

            // バグによる誤動作を防ぐためインスタンスフィールドを完全にクリアする
            pathParams = null;
            clientIdList.clear();
            clientIdList = null;
            clientIdIndex = 0;
            clientList.clear();
            clientList = null;
            updatingState = UNINTERRUPTED;
            recoveryState = UNINTERRUPTED;
            votesForReconnection = false;
            reconnectionThread = null;
        }

        // 常駐パス再接続スレッドを終了する
        oldReconnectionThread.interrupt();

        // 常駐パス再接続スレッドが終了するまで待機する
        try {
            oldReconnectionThread.join();
        } catch (InterruptedException irEx) {
            // 常駐パス再接続スレッドの終了待機中にスレッド割り込みが発生することは
            // まずあり得ない。もしあったとしても無視して処理を続行する
        }

        ReceiverManager rm = ReceiverManager.getInstance();
        int size = oldClientIdList.size();
        boolean terminated = false;

        for (int i = 0; i < size; i++) {
            String oldClientId = (String)oldClientIdList.get(i);

            if (MHH.isDebug()) {
                MHH.debug("invoke removeReceipt, clientId = [" + oldClientId + "]");
            }

            // 常駐パスクライアントのリスナ登録を解除する
            rm.removeReceipt(oldClientId);

            // 常駐パスクライアントの終了処理を実行する
            StationedPathClient oldClient = (StationedPathClient)oldClientList.get(i);
            terminated = oldClient.terminate();
        }

        if (oldParams.requiresDownstream()) {
            // 下り接続から受信した電文を受け取るリスナを削除する
            rm.removeReceipt(oldParams.getDownstreamReceiptClientId());

            if (MHH.isDebug()) {
                MHH.debug("invoke removeReceipt, clientId = ["
                    + oldParams.getDownstreamReceiptClientId() + "]");
            }
        }

        // まだ出力されていなければノード間切断ログを出力する
        if (terminated) {
            writeDisconnectionLog(
                oldParams.getConcurrencyLevel(),
                oldParams.getOppositeServerAddress(),
                oldParams.getOppositeServerName()
            );
        }

        synchronized (lock) {
            state = ServiceStateConstants.UNAVAILABLE;
        }

    }

    /**
     * <p>[概 要] アプリケーション更新準備に伴う電文送信の中断を行います。</p>
     * <p>[詳 細] 全常駐パスクライアントに対して電文送信を要求します。</p>
     * <p>[備 考] 以下のいずれかに該当する場合は何もせずに false を返します。</p>
     * <ol type="1">
     * <li>現在の状態がサービス利用可能な状態ではない。</li>
     * <li>すでにアプリケーション更新準備に伴う常駐パスへの介入が行われている。</li>
     * <li>すでに接続先サーバ切戻・復旧に伴う常駐パスへの介入が行われている。</li>
     * <li>すでに常駐パスの再接続処理が実行されている。</li>
     * </ol>
     * @return 電文送信の中断を行った場合は true、何もしなかった場合は false
     */
    public final boolean suspendUpstreamForUpdating() {

        synchronized (lock) {
            // ガード条件の検証を行い、ガードすべきなら何もせずに処理を終了する
            if ((state != ServiceStateConstants.AVAILABLE)
                || (updatingState != UNINTERRUPTED)
                || (recoveryState != UNINTERRUPTED)
                || votesForReconnection) {
                return false;
            }

            int size = clientList.size();

            // 全常駐パスクライアントに対して電文送信の中断を要求する
            for (int i = 0; i < size; i++) {
                StationedPathClient client = (StationedPathClient)clientList.get(i);
                client.suspendUpstream();
            }

            // ガード条件を成立させる
            updatingState = UPSTREAM_SUSPENDED;
        }

        return true;

    }


    /**
     * <p>[概 要] アプリケーション更新準備に伴う電文受信の中断を行います。</p>
     * <p>[詳 細] 全常駐パスクライアントに対して電文受信の中断、および
     *            発呼コネクションの切断を要求します。</p>
     * <p>[備 考] 以下のいずれかに該当する場合は何もせずに false を返します。</p>
     * <ol type="1">
     * <li>現在の状態がサービス利用可能な状態ではない。</li>
     * <li>まだアプリケーション更新準備に伴う電文送信の中断が行われていない。</li>
     * <li>すでに常駐パスの再接続処理が実行されている。</li>
     * </ol>
     * @return 電文受信の中断を行った場合は true、何もしなかった場合は false
     */
    public final boolean suspendDownstreamForUpdating() {

        synchronized (lock) {
            // ガード条件の検証を行い、ガードすべきなら何もせずに処理を終了する
            if ((state != ServiceStateConstants.AVAILABLE)
                || (updatingState != UPSTREAM_SUSPENDED)
                || votesForReconnection) {
                return false;
            }

            int size = clientList.size();

            // 全常駐パスクライアントに対して電文受信の中断を要求する
            for (int i = 0; i < size; i++) {
                StationedPathClient client = (StationedPathClient)clientList.get(i);
                client.suspendDownstream();
            }
        }

        // 全常駐パスクライアントに対して発呼コネクションの切断を要求する
        if (!disconnectAll()) {
            return false;
        }

        synchronized (lock) {
            // ガード条件を成立させる
            updatingState = DOWNSTREAM_SUSPENDED;
        }

        return true;

    }

    /**
     * <p>[概 要] アプリケーション更新準備に伴う電文送信の中断を行います。</p>
     * <p>[詳 細] 全常駐パスクライアントに対して電文送信の中断、および
     *            発呼コネクションの切断を要求します。</p>
     * <p>[備 考] 以下のいずれかに該当する場合は何もせずに false を返します。</p>
     * <ol type="1">
     * <li>現在の状態がサービス利用可能な状態ではない。</li>
     * <li>すでにアプリケーション更新準備に伴う常駐パスへの介入が行われている。</li>
     * <li>すでに接続先サーバ切戻・復旧に伴う常駐パスへの介入が行われている。</li>
     * <li>すでに常駐パスの再接続処理が実行されている。</li>
     * </ol>
     * @return 電文送受信の中断を行った場合は true、何もしなかった場合は false
     */
    public final boolean suspendForUpdating() {

        synchronized (lock) {
            // ガード条件の検証を行い、ガードすべきなら何もせずに処理を終了する
            if ((state != ServiceStateConstants.AVAILABLE)
                || (updatingState != UNINTERRUPTED)
                || (recoveryState != UNINTERRUPTED)
                || votesForReconnection) {
                return false;
            }

            int size = clientList.size();

            // 全常駐パスクライアントに対して電文送信の中断を要求する
            for (int i = 0; i < size; i++) {
                StationedPathClient client = (StationedPathClient)clientList.get(i);
                client.suspendUpstream();
            }
        }

        // 全常駐パスクライアントに対して発呼コネクションの切断を要求する
        if (!disconnectAll()) {
            return false;
        }

        synchronized (lock) {
            // ガード条件を成立させる
            updatingState = DOWNSTREAM_SUSPENDED;
        }

        return true;

    }

    /**
     * <p>[概 要] アプリケーション更新完了に伴う電文送受信の再開を行います。</p>
     * <p>[詳 細] 全常駐パスクライアントに対して発呼コネクションの取得、および
     *            電文送受信の再開を要求します。</p>
     * <p>[備 考] 以下のいずれかに該当する場合は何もせずに false を返します。</p>
     * <ol type="1">
     * <li>現在の状態がサービス利用可能な状態ではない。</li>
     * <li>まだアプリケーション更新準備に伴う電文受信の中断が行われていない。</li>
     * <li>すでに常駐パスの再接続処理が実行されている。</li>
     * </ol>
     * @return 常駐パスの再接続を行った場合は true、何もしなかった場合は false
     */
    public final boolean resumeForUpdating() {

        synchronized (lock) {
            // ガード条件の検証を行い、ガードすべきなら何もせずに処理を終了する
            if ((state != ServiceStateConstants.AVAILABLE)
                || (updatingState != DOWNSTREAM_SUSPENDED)
                || votesForReconnection) {
                return false;
            }
        }

        // 全常駐パスクライアントに対して発呼コネクションの取得を要求する
        if (!connectAll()) {
            return false;
        }

        // 全常駐パスクライアントに対して電文受信の再開を要求する
        if (!resumeAllDownstream(false)) {
            synchronized (lock) {
                // ガード条件は処理結果に関わらず解除する
                updatingState = UNINTERRUPTED;
            }
            return false;
        }

        // 全常駐パスクライアントに対して電文送信の再開を要求する
        boolean resumed = resumeAllUpstream(false);

        synchronized (lock) {
            // ガード条件は処理結果に関わらず解除する
            updatingState = UNINTERRUPTED;
        }

        return resumed;

    }

    /**
     * <p>[概 要] 接続先サーバ切戻・復旧に伴う電文送信の中断を行います。</p>
     * <p>[詳 細] 全常駐パスクライアントに対して電文送信の中断を要求します。</p>
     * <p>[備 考] 以下のいずれかに該当する場合は何もせずに false を返します。</p>
     * <ol type="1">
     * <li>現在の状態がサービス利用可能な状態ではない。</li>
     * <li>すでにアプリケーション更新準備に伴う常駐パスへの介入が行われている。</li>
     * <li>すでに接続先サーバ切戻・復旧に伴う常駐パスへの介入が行われている。</li>
     * <li>すでに常駐パスの再接続処理が実行されている。</li>
     * </ol>
     * @return 電文送信の中断を行った場合は true、何もしなかった場合は false
     */
    public final boolean suspendForRecovery() {

        synchronized (lock) {
            // ガード条件の検証を行い、ガードすべきなら何もせずに処理を終了する
            if ((state != ServiceStateConstants.AVAILABLE)
                || (updatingState != UNINTERRUPTED)
                || (recoveryState != UNINTERRUPTED)
                || votesForReconnection) {
                return false;
            }

            int size = clientList.size();

            // 全常駐パスクライアントに対して電文送信の中断を要求する
            for (int i = 0; i < size; i++) {
                StationedPathClient client = (StationedPathClient)clientList.get(i);
                client.suspendUpstream();
            }

            // ガード条件を成立させる
            recoveryState = UPSTREAM_SUSPENDED;
        }

        return true;

    }

    /**
     * <p>[概 要] 接続先サーバ切戻・復旧に伴う常駐パスの再接続を行います。</p>
     * <p>[詳 細] 全常駐パスクライアントに対して以下の要求を通知します。</p>
     * <ol type="1">
     * <li>電文受信の中断</li>
     * <li>発呼コネクションの切断</li>
     * <li>発呼コネクションの取得</li>
     * <li>電文受信の再開</li>
     * </ol>
     * <p>[備 考] 以下のいずれかに該当する場合は何もせずに false を返します。</p>
     * <ol type="1">
     * <li>現在の状態がサービス利用可能な状態ではない。</li>
     * <li>まだ接続先サーバ切戻・復旧に伴う電文送信の中断が行われていない。</li>
     * <li>すでに常駐パスの再接続処理が実行されている。</li>
     * </ol>
     * @return 常駐パスの再接続を行った場合は true、何もしなかった場合は false
     */
    public final boolean reconnectForRecovery() {

        synchronized (lock) {
            // ガード条件の検証を行い、ガードすべきなら何もせずに処理を終了する
            if ((state != ServiceStateConstants.AVAILABLE)
                || (recoveryState != UPSTREAM_SUSPENDED)
                || votesForReconnection) {
                return false;
            }

            int size = clientList.size();

            // 全常駐パスクライアントに対して電文受信の中断を要求する
            for (int i = 0; i < size; i++) {
                StationedPathClient client = (StationedPathClient)clientList.get(i);
                client.suspendDownstream();
            }

            // 電文受信の再開でエラーが発生した場合は、常駐パス再接続スレッドでの
            // 電文送信の再開をガードする必要がある
            ignoresUpstreamResumption = true;
        }

        // 全常駐パスクライアントに対して発呼コネクションの切断を要求する
        if (!disconnectAll()) {
            return false;
        }

        // 全常駐パスクライアントに対して発呼コネクションの接続を要求する
        if (!connectAll()) {
            return false;
        }

        // 全常駐パスクライアントに対して電文受信の再開を要求する
        if (!resumeAllDownstream(false)) {
            return false;
        }

        synchronized (lock) {
            // ガード条件を成立させる
            recoveryState = DOWNSTREAM_RESUMED;
        }

        return true;

    }

    /**
     * <p>[概 要] 接続先サーバ切戻・復旧に伴う電文送信の再開を行います。</p>
     * <p>[詳 細] 全常駐パスクライアントに対して電文送信の再開を要求します。</p>
     * <p>[備 考] 以下のいずれかに該当する場合は何もせずに false を返します。</p>
     * <ol type="1">
     * <li>現在の状態がサービス利用可能な状態ではない。</li>
     * <li>まだ接続先サーバ切戻・復旧に伴う常駐パスの再接続が行われていない。</li>
     * <li>すでに常駐パスの再接続処理が実行されている。</li>
     * </ol>
     * @return 電文送信の再開を行った場合は true、何もしなかった場合は false
     */
    public final boolean resumeForRecovery() {

        synchronized (lock) {
            // ガード条件の検証を行い、ガードすべきなら何もせずに処理を終了する
            if ((state != ServiceStateConstants.AVAILABLE)
                || (recoveryState != DOWNSTREAM_RESUMED)
                || votesForReconnection) {
                return false;
            }

            // 電文送信の再開でエラーが発生した場合は、常駐パス再接続スレッドでの
            // 電文送信の再開を許可する必要がある
            ignoresUpstreamResumption = false;
        }

        // 全常駐パスクライアントに対して電文送信の再開を要求する
        resumeAllUpstream(false);

        synchronized (lock) {
            // ガード条件は処理結果に関わらず解除する
            recoveryState = UNINTERRUPTED;
        }

        // 電文送信の再開に失敗しても常駐パス再接続スレッドで復旧するため、
        // 再開そのものは成功したものとみなして true を返している点に注意
        return true;

    }

    /**
     * <p>[概 要] 常駐パスの再接続を行います。</p>
     * <p>[詳 細] 常駐パス再接続スレッドに対して再接続要求を通知します。<p>
     * <p>[備 考] 以下のいずれかに該当する場合は何もせずに false を返します。</p>
     * <ol type="1">
     * <li>現在の状態がサービス利用可能な状態ではない。</li>
     * <li>すでに常駐パスの再接続処理が実行されている。</li>
     * </ol>
     * @return 再接続要求を通知した場合は true、何もしなかった場合は false
     */
    public final boolean reconnect() {

        synchronized (lock) {
            // ガード条件の検証を行い、ガードすべきなら何もせずに処理を終了する
            if ((state != ServiceStateConstants.AVAILABLE) || votesForReconnection) {
                return false;
            }

            // 常駐パス再接続スレッドに対して再接続要求を通知する
            votesForReconnection = true;
            lock.notify();
        }

        return true;

    }

    /**
     * <p>[概 要] 強制的に電文を送信します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>常駐パスクライアントに対して強制的に電文を送信するよう要求します。</li>
     * <li>複数の常駐パスクライアントが存在しても、常に同じ常駐パスクライアントに
     *     対して要求を行います。</li>
     * <li>以下の電文項目についてはこのメソッドで自動的に設定します。</li>
     * <ul>
     * <li>総電文長</li>
     * <li>クライアント ID</li>
     * <li>送信元 IP アドレス</li>
     * </ul>
     * </ol>
     * <p>[備 考] 送信エラーが発生しても常駐パスの再接続は行わない点に注意して下さい。</p>
     * @param message 送信対象の電文
     * @throws ComwareEisConnectionException 発呼コネクションが取得されていないか、
     *         電文の送信に失敗した場合
     */
    public final void sendCompulsorily(AbstractNodeMessage message)
        throws ComwareEisConnectionException
    {

        synchronized (lock) {
            // 現在の状態がサービス利用不可能な状態なら例外をスローする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new ComwareEisConnectionException("Stationed path is unavailable");
            }

            // 電文項目の自動設定を行う
            message.setEisClientId(new EisClientId((String)clientIdList.get(0)));
            message.setSenderIpAddress(new SenderIpAddress(
                AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS)));
            message.refreshMessageLength();

            // 常駐パスクライアントは常に常駐パスクライアントリストの
            // 最初のインスタンスを使用する
            StationedPathClient client = (StationedPathClient)clientList.get(0);

            // 常駐パスクライアントへ送信を要求する
            client.sendCompulsorily(message);
        }

    }

    /**
     * <p>[概 要] 常駐パスエラーハンドラを返します。</p>
     * <p>[詳 細] サブクラスはこのメソッドをオーバーライドして常駐パスエラーハンドラの
     *            新しいインスタンスを返すよう実装して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 常駐パスエラーハンドラ
     */
    protected abstract IStationedPathErrorHandler getErrorHandler();

    /**
     * <p>[概 要] 接続先サーバ情報を返します。</p>
     * <p>[詳 細] サブクラスはこのメソッドをオーバーライドして接続先サーバ情報を
     *            返すよう実装して下さい。</p>
     * <p>[備 考] 接続先サーバ情報を取得できなかった場合は null を返して下さい。</p>
     * @return 接続先サーバ情報
     */
    protected abstract ServerInfo getServerInfo();

    /**
     * <p>[概 要] コネクションファクトリ名を返します。</p>
     * <p>[詳 細] サブクラスはこのメソッドをオーバーライドして接続先サーバの
     *            コネクションファクトリ名を返すよう実装して下さい。</p>
     * <p>[備 考] あらかじめ取得した接続先サーバ情報を引数に指定するので、
     *            IP アドレスをコネクションファクトリ名に含める場合は、
     *            接続先サーバ情報から IP アドレスを取得して下さい。</p>
     * @param serverInfo 接続先サーバ情報
     * @return コネクションファクトリ名
     */
    protected abstract String getConnectionFactoryName(ServerInfo serverInfo);

    /**
     * <p>[概 要] 常駐パス再接続トリガーイベントのイベント ID を返します。</p>
     * <p>[詳 細] 常駐パス再接続スレッドで常駐パスの再接続が完了した場合に実行する
     *            システムイベントのイベント ID を返します。
     *            サブクラスはこのメソッドをオーバーライドして適切なイベント ID を
     *            返すよう実装して下さい。</p>
     * <p>[備 考] システムイベントの実行が不要な場合は null を返すように実装して下さい。</p>
     * @return イベント ID
     */
    protected abstract String getTriggerEventId();

    /**
     * <p>[概 要] クライアント ID のリストを生成します。</p>
     * <p>[詳 細] 常駐パスクライアントパラメータをもとにクライアント ID のリストを
     *            生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param concurrencyLevel 同時接続数
     * @param clientIdPrefix クライアント ID の接頭辞
     * @return クライアント ID のリスト
     */
    private List createClientIdList(int concurrencyLevel, String clientIdPrefix) {

        DecimalFormat hashCodeFormatter = new DecimalFormat("0000000000");
        hashCodeFormatter.setPositivePrefix("+");
        hashCodeFormatter.setNegativePrefix("-");

        String ipAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
        String ipAddressHashCode = hashCodeFormatter.format(ipAddress.hashCode());

        NumberFormat suffixFormatter = new DecimalFormat("00");
        List list = new ArrayList();

        for (int i = 1; i <= concurrencyLevel; i++) {
            StringBuffer sb = new StringBuffer();

            sb.append(clientIdPrefix);
            sb.append(ipAddressHashCode);
            sb.append(suffixFormatter.format(i));

            list.add(new String(sb));
        }

        return list;

    }

    /**
     * <p>[概 要] 常駐パスクライアントのリストを生成します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>サブクラスに対して発呼コネクションのコネクションファクトリ名を
     *     返すよう要求します。</li>
     * <li>返されたコネクションファクトリ名からホスト名を取得します。</li>
     * <li>常駐パスクライアントパラメータの同時接続数に指定された個数の常駐パス
     *     クライアントを生成し、初期処理を実行します。</li>
     * <li>上記の初期処理に失敗した場合は、常駐パスクライアントパラメータの
     *     再接続間隔に指定された間隔だけ待機した後、再度処理をやり直します。</li>
     * <li>全ての常駐パスクライアントについて初期処理が正常終了した場合のみ、
     *     このメソッドで取得したコネクションファクトリ名とホスト名を常駐パス
     *     クライアントパラメータに保存し、生成した常駐パスクライアントをリストに
     *     格納して返します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param params 常駐パスクライアントパラメータ
     * @param list クライアント ID のリスト
     * @return 常駐パスクライアントのリスト
     * @throws ComwareAppInitFinException コネクションファクトリ名を取得できない場合、
     *         コネクションファクトリ名からホスト名を取得できない場合、待機中に
     *         スレッド割り込みが発生した場合のいずれか
     */
    private List createClientList(StationedPathParameters params, List list)
        throws ComwareAppInitFinException
    {

        // 通信方式区分については下り接続が必要な場合は双方向通信、
        // 不要な場合は片方向通信となる
        CommMethodDiv commMethodDiv
            = params.requiresDownstream() ? CommMethodDiv.DUPLEX : CommMethodDiv.SIMPLEX;

        // エラーハンドラは全ての常駐パスクライアントで同一のオブジェクトを使用する
        IStationedPathErrorHandler errorHandler = getErrorHandler();

        boolean completed = false;
        int size = list.size();
        List newClientList = new ArrayList(size);
        ServerInfo serverInfo = null;

        while (!completed) {
            try {
                // 接続先サーバ情報を取得する
                serverInfo = getServerInfo();

                // 接続先サーバ情報を取得できなかった場合は例外をスローする
                if (serverInfo == null) {
                    throw new ComwareAppInitFinException(
                        "Could not get a server information");
                }

                // 発呼コネクションのコネクションファクトリ名を取得する
                String cfName = getConnectionFactoryName(serverInfo);

                // コネクションファクトリ名を取得できなかった場合は例外をスローする
                if (cfName == null) {
                    throw new ComwareAppInitFinException(
                        "Could not get an EIS connection factory");
                }

                // パラメータの同時接続数に指定された数だけ常駐パスクライアントを
                // 生成し、初期処理を実行する
                for (int i = 0; i < size; i++) {
                    ConnectionParameters connParams = new ConnectionParameters(params);
                    connParams.setClientId((String)list.get(i));
                    connParams.setCommMethodDiv(commMethodDiv);
                    connParams.setErrorHandler(errorHandler);

                    StationedPathClient client = new StationedPathClient(connParams);
                    client.initialize(cfName);

                    newClientList.add(client);
                }

                // 常駐パスを接続できたサーバのアドレスとホスト名を保存する
                params.setOppositeServerAddress(serverInfo.getIpAddress());
                params.setOppositeServerName(serverInfo.getHostName());

                completed = true;
            } catch (ComwareEisConnectionException connEx) {
                // 途中でエラーが発生した場合はこれまでに生成した常駐パス
                // クライアントを全て破棄する
                int createdCount = newClientList.size();

                for (int j = 0; j < createdCount; j++) {
                    StationedPathClient oldClient
                        = (StationedPathClient)newClientList.get(j);
                    oldClient.terminate();
                }

                newClientList.clear();

                // 発呼コネクションの取得に失敗したことは警告ログとして記録する
                writeConnectionFailureLog(params.getReconnectionInterval(), connEx);

                // 再接続間隔だけウェイトする
                try {
                    Thread.sleep(params.getReconnectionInterval());
                } catch (InterruptedException irEx) {
                    throw new ComwareAppInitFinException(irEx, "Reconnection was cancelled");
                }
            }
        }

        return newClientList;

    }

    /**
     * <p>[概 要] 全常駐パスクライアントに対して発呼コネクションの取得を要求します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 初期処理と同様に発呼コネクションの取得に失敗した場合は
     *            再接続間隔だけ待機し、発呼コネクションを再取得します。</p>
     * <p>[備 考] 現在の状態がサービス利用可能な状態ではない場合は何もせずに
     *            false を返します。</p>
     * @return 発呼コネクションを取得できた場合は true、終了処理が開始されたか、
     *         待機中のスレッド割り込みによって処理を完了できなかった場合は false
     */
    private boolean connectAll() {

        synchronized (lock) {
            // 現在の状態がサービス利用不可能な状態なら処理を終了する
            if (state != ServiceStateConstants.AVAILABLE) {
                if (MHH.isDebug()) {
                    MHH.debug("connectAll was escaped at #1");
                }
                return false;
            }
        }

        boolean completed = false;
        int size = 0;
        int index = 0;
        long reconnInterval = 0L;
        ServerInfo serverInfo = null;

        while (!completed) {
            try {
                index = 0;

                // 接続先サーバ情報を取得する
                serverInfo = getServerInfo();

                // 接続先サーバ情報を取得できなかった場合は例外をスローする
                if (serverInfo == null) {
                    throw new ComwareEisConnectionException(
                        "Could not get a server infomation");
                }

                // 発呼コネクションのコネクションファクトリ名を取得する
                String cfName = getConnectionFactoryName(serverInfo);

                // コネクションファクトリ名を取得できない場合は
                // 発呼コネクションの取得に失敗した場合と同じとする
                if (cfName == null) {
                    throw new ComwareEisConnectionException(
                        "Could not get an EIS connection factory");
                }

                synchronized (lock) {
                    // すでにサービス利用可能な状態でなくなった場合は処理を中止する
                    if (state != ServiceStateConstants.AVAILABLE) {
                        if (MHH.isDebug()) {
                            MHH.debug("connectAll was escaped at #2");
                        }
                        return false;
                    }

                    size = clientList.size();

                    // 全常駐パスクライアントに対して発呼コネクションの取得を要求する
                    for (; index < size; index++) {
                        StationedPathClient client
                            = (StationedPathClient)clientList.get(index);
                        client.connect(cfName);
                    }
                }

                completed = true;
            } catch (ComwareEisConnectionException connEx) {
                synchronized (lock) {
                    // すでにサービス利用可能な状態でなくなった場合は処理を中止する
                    if (state != ServiceStateConstants.AVAILABLE) {
                        if (MHH.isDebug()) {
                            MHH.debug("connectAll was escaped at #3");
                        }
                        return false;
                    }

                    // 途中でエラーが発生した場合はこれまでに取得した
                    // 発呼コネクションを全て切断する
                    for (int i = 0; i < index; i++) {
                        StationedPathClient client
                            = (StationedPathClient)clientList.get(i);
                        client.disconnect();
                    }

                    reconnInterval = pathParams.getReconnectionInterval();

                    // 発呼コネクションの取得に失敗したことは警告ログとして記録する
                    writeConnectionFailureLog(reconnInterval, connEx);
                }
            }

            if (!completed) {
                // 再接続間隔だけウェイトする
                try {
                    Thread.sleep(reconnInterval);
                } catch (InterruptedException irEx) {
                    if (MHH.isDebug()) {
                        MHH.debug("connectAll was interrupted");
                    }
                    return false;
                }
            }
        }

        String ipAddress = serverInfo.getIpAddress();
        String hostName = serverInfo.getHostName();

        // 発呼コネクションを取得したのでノード接続ログを出力する
        writeConnectionLog(size, ipAddress, hostName);

        synchronized (lock) {
            // ノード接続ログを出力している間にサービス利用可能な状態で
            // なくなった場合は処理を中止する
            if (state != ServiceStateConstants.AVAILABLE) {
                if (MHH.isDebug()) {
                    MHH.debug("connectAll was escaped at #4");
                }
                return false;
            }

            // 常駐パスを接続できたサーバのアドレスとホスト名を保存する
            pathParams.setOppositeServerAddress(ipAddress);
            pathParams.setOppositeServerName(hostName);
        }

        return true;

    }

    /**
     * <p>[概 要] 全常駐パスクライアントに対して発呼コネクションの切断を要求します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 現在の状態がサービス利用可能な状態ではない場合は何もせずに
     *            false を返します。</p>
     * @return 発呼コネクションを切断できた場合は true、何もしなかった場合は false
     */
    private boolean disconnectAll() {

        synchronized (lock) {
            // 現在の状態がサービス利用不可能な状態なら処理を終了する
            if (state != ServiceStateConstants.AVAILABLE) {
                if (MHH.isDebug()) {
                    MHH.debug("disconnectAll was escaped");
                }
                return false;
            }

            int size = clientList.size();

            // 全常駐パスクライアントに対して発呼コネクションの切断を要求する
            for (int i = 0; i < size; i++) {
                StationedPathClient client = (StationedPathClient)clientList.get(i);
                client.disconnect();
            }

            // 発呼コネクションを切断したのでノード切断ログを出力する
            writeDisconnectionLog(
                pathParams.getConcurrencyLevel(),
                pathParams.getOppositeServerAddress(),
                pathParams.getOppositeServerName()
            );
        }

        return true;

    }

    /**
     * <p>[概 要] 全常駐パスクライアントに対して電文送受信の中断を要求します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 現在の状態がサービス利用可能な状態ではない場合は何もせずに
     *            false を返します。</p>
     * @return 電文送受信の中断を要求した場合は true、何もしなかった場合は false
     */
    private boolean suspendAll() {

        synchronized (lock) {
            // 現在の状態がサービス利用不可能な状態なら処理を終了する
            if (state != ServiceStateConstants.AVAILABLE) {
                if (MHH.isDebug()) {
                    MHH.debug("suspendAll was escaped");
                }
                return false;
            }

            int size = clientList.size();

            // 全常駐パスクライアントに対して電文送受信の中断を要求する
            for (int i = 0; i < size; i++) {
                StationedPathClient client = (StationedPathClient)clientList.get(i);
                client.suspendUpstream();
                client.suspendDownstream();
            }
        }

        return true;

    }

    /**
     * <p>[概 要] 全常駐パスクライアントに対して電文受信の再開を要求します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 現在の状態がサービス利用可能な状態ではない場合は何もせずに
     *            false を返します。</p>
     * @param isEndOfReconnection このメソッドが再接続処理の最後に実行される場合は
     *        true、そうでなければ false
     * @return 電文受信の再開を要求した場合は true、何もしなかった場合は false
     */
    private boolean resumeAllDownstream(boolean isEndOfReconnection) {

        synchronized (lock) {
            // 現在の状態がサービス利用不可能な状態なら処理を終了する
            if (state != ServiceStateConstants.AVAILABLE) {
                if (MHH.isDebug()) {
                    MHH.debug("resumeAllDownstream was escaped");
                }
                return false;
            }

            int size = clientList.size();

            // 全常駐パスクライアントに対して電文受信の再開要求を通知する。
            // なお、再開に失敗した場合、エラーハンドラによるプライベートロックの
            // 獲得を再接続要求フラグの更新まで待たせるために、処理そのものを
            // 同期ブロック内で行っている点に注意
            for (int i = 0; i < size; i++) {
                StationedPathClient client = (StationedPathClient)clientList.get(i);
                client.resumeDownstream();
            }

            if (isEndOfReconnection) {
                // この時点で再接続処理が完了となるならフラグをオフに更新する
                votesForReconnection = false;
            }
        }

        return true;

    }

    /**
     * <p>[概 要] 全常駐パスクライアントに対して電文送信の再開を要求します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 現在の状態がサービス利用可能な状態ではない場合は何もせずに
     *            false を返します。</p>
     * @param isEndOfReconnection このメソッドが再接続処理の最後に実行される場合は
     *        true、そうでなければ false
     * @return 電文送信の再開を要求した場合は true、何もしなかった場合は false
     */
    private boolean resumeAllUpstream(boolean isEndOfReconnection) {

        List list = null;

        synchronized (lock) {
            // 現在の状態がサービス利用不可能な状態なら処理を終了する
            if (state != ServiceStateConstants.AVAILABLE) {
                if (MHH.isDebug()) {
                    MHH.debug("resumeAllUpstream was escaped");
                }
                return false;
            }

            // 電文送信の再開に失敗した場合に常駐パスの再接続が
            // 行われるようフラグをオフに更新する
            if (isEndOfReconnection) {
                votesForReconnection = false;
            }

            list = new ArrayList(clientList);
        }

        int size = list.size();

        // 全常駐パスクライアントに対して電文送信の再開を要求する。
        // なお、再開に失敗した場合、エラーハンドラがこのオブジェクトの
        // プライベートロックを獲得しようとした結果、ロックの再入によって
        // デッドロックが発生するため、処理そのものは同期ブロック外で
        // 行う必要がある点に注意
        try {
            for (int i = 0; i < size; i++) {
                StationedPathClient client = (StationedPathClient)list.get(i);
                client.resumeUpstream();
            }
        } catch (ComwareEisConnectionException connEx) {
            // 電文送信の再開に失敗したことを示すログはエラーハンドラで
            // 出力されるのでここでは特に何もしない
            return false;
        }

        return true;

    }

    /**
     * <p>[概 要] ノード接続ログを出力します。</p>
     * <p>[詳 細] パラメータに指定された同時接続数だけノード接続ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param concurrencyLevel 同時接続数
     * @param oppositeServerAddress 対向サーバアドレス
     * @param oppositeServerName 対向サーバホスト名
     */
    private void writeConnectionLog(
        int concurrencyLevel,
        String oppositeServerAddress,
        String oppositeServerName
    ) {

        NodeConnectionLogHelper logHelper = new NodeConnectionLogHelper();
        logHelper.setOppositeServerAddress(oppositeServerAddress);
        logHelper.setOppositeServerName(oppositeServerName);

        for (int i = 0; i < concurrencyLevel; i++) {
            logHelper.writeOutboundConnectionLog();
        }

    }

    /**
     * <p>[概 要] ノード切断ログを出力します。</p>
     * <p>[詳 細] パラメータに指定された同時接続数だけノード切断ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param concurrencyLevel 同時接続数
     * @param oppositeServerAddress 対向サーバアドレス
     * @param oppositeServerName 対向サーバホスト名
     */
    private void writeDisconnectionLog(
        int concurrencyLevel,
        String oppositeServerAddress,
        String oppositeServerName
    ) {

        NodeConnectionLogHelper logHelper = new NodeConnectionLogHelper();
        logHelper.setOppositeServerAddress(oppositeServerAddress);
        logHelper.setOppositeServerName(oppositeServerName);

        for (int i = 0; i < concurrencyLevel; i++) {
            logHelper.writeDisconnectionLog();
        }

    }

    /**
     * <p>[概 要] 発呼コネクションの取得に失敗したことを示す警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reconnectionInterval 再接続間隔
     * @param t 警告ログを出力する原因となった例外
     */
    private void writeConnectionFailureLog(long reconnectionInterval, Throwable t) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(
            AdhocConfigMap.get(AdhocConfigMapKeys.BASE_FUNCTION_NAME));
        logHelper.setUserId(
            AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId("LJ01009");
        logHelper.setMessageValues(
            new String[] {String.valueOf(reconnectionInterval / 1000L)});
        logHelper.setException(t);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 常駐パス再接続スレッドです。</p>
     * <p>[詳 細] 全ての常駐パスクライアントに対して、以下の処理を先頭から順番に
     *            要求します。</p>
     * <ol type="1">
     * <li>電文送受信の中断</li>
     * <li>発呼コネクションの切断</li>
     * <li>発呼コネクションの取得</li>
     * <li>電文送受信の再開</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
     * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
     *            全てのメソッドが複数のスレッドから並行して使用できるよう
     *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
     * <p>[履 歴] 2013/07/31 故障管理ID:0001962 対応。</p>
     * <p>Copyright(c) 2005, 2013 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 重井 真
     * @author 2013/07/31 林 範そく 故障管理ID:0001962 故障対応
     */
    private class ReconnectionThread extends Thread {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: AbstractStationedPathManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

        /**
         * 常駐パス再接続トリガーイベントのイベント ID です。
         */
        private final String triggerEventId;

        /**
         * 常駐パス再接続トリガーイベントの実行が宣言されているかどうかを示します。
         */
        private final boolean isTriggerEventDeclared;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newClientIdPrefix クライアント ID の接頭辞
         * @param newTriggerEventId 常駐パス再接続トリガーイベントのイベント ID
         */
        public ReconnectionThread(String newClientIdPrefix, String newTriggerEventId) {

            super(newClientIdPrefix + "-ReconnectionThread");

            triggerEventId = newTriggerEventId;
            isTriggerEventDeclared = (triggerEventId != null);

        }

        /**
         * <p>[概 要] 常駐パスの再接続要求を受け付けます。</p>
         * <p>[詳 細] このスレッドへの終了要求が通知されるまで、常駐パスの
         *            再接続要求を受け付けます</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void run() {

            if (MHH.isDebug()) {
                MHH.debug(getName() + " was started");
            }

            // 故障管理ID:0001962 追加開始
            boolean retryFlg = false;
            synchronized (lock) {
                // 再接続を行うかを判定するためのフラグです。
                int size = clientList.size();
                for (int i = 0; i < size; i++) {
                    StationedPathClient client = (StationedPathClient)clientList.get(i);
                    // 常駐パスの下り接続状態を判定します。
                    if (client.isDownstreamNotStoppedAndSuspended()) {
                        if (MHH.isDebug()) {
                            MHH.debug(getName() + " 常駐パスの下り接続失敗");
                        }
                        retryFlg = true;
                        break;
                    }
                }
            }
            // 故障管理ID:0001962 追加終了
            while (true) {
                synchronized (lock) {
                    try {
                        // 故障管理ID:0001962 削除開始
                        //// 常駐パスの再接続が要求されるか、サービスが利用不可能な状態に
                        //// なるまで無限に待機する
                        //while (!votesForReconnection
                        //        && (state == ServiceStateConstants.AVAILABLE)) {
                        //    if (MHH.isDebug()) {
                        //        MHH.debug(getName() + " 再接続要求が来るまで無限待機");
                        //    }
                        //    lock.wait();
                        //}
                        //
                        //// サービスが利用不可能な状態ならスレッドを終了する
                        //if (state != ServiceStateConstants.AVAILABLE) {
                        //    if (MHH.isDebug()) {
                        //        MHH.debug(getName() + " was stopped at #1");
                        //    }
                        //    return;
                        //}
                        // 故障管理ID:0001962 削除終了

                        // 故障管理ID:0001962 追加開始
                        // 接続処理にすべて成功した場合の処理です。
                        if (!retryFlg) {
                            // 常駐パスの再接続が要求されるか、サービスが利用不可能な状態に
                            // なるまで無限に待機します。
                            while (!votesForReconnection
                                && (state == ServiceStateConstants.AVAILABLE)) {
                                if (MHH.isDebug()) {
                                    MHH.debug(getName() + " 再接続要求を受け付けるまで"
                                                        +  "無限待機");
                                }
                                lock.wait();
                            }

                            // サービスが利用不可能な状態ならスレッドを終了します。
                            if (state != ServiceStateConstants.AVAILABLE) {
                                if (MHH.isDebug()) {
                                    MHH.debug(getName() + " was stopped at #1");
                                }
                                return;
                            }
                        }
                        // 故障管理ID:0001962 追加終了
                    } catch (InterruptedException irEx) {
                        // スレッド割り込みは終了要求の通知として扱う
                        if (MHH.isDebug()) {
                            MHH.debug(getName() + " was interrupted");
                        }
                        return;
                    }
                }

                if (MHH.isDebug()) {
                    MHH.debug(getName() + " 常駐パスの再接続実施");
                }

                // 故障管理ID:0001962 追加行
                retryFlg = false;

                // 全常駐パスクライアントに対して電文送受信の中断を要求する
                if (!suspendAll()) {
                    // 中断されなかった場合にスレッドを終了するかどうかの判断は
                    // 待機条件の判定に委ねる
                    continue;
                }

                // 全常駐パスクライアントに対して発呼コネクションの切断を要求する
                if (!disconnectAll()) {
                    // 切断されなかった場合にスレッドを終了するかどうかの判断は
                    // 待機条件の判定に委ねる
                    continue;
                }

                // 全常駐パスクライアントに対して発呼コネクションの取得を要求する
                if (!connectAll()) {
                    // 取得されなかった場合にスレッドを終了するかどうかの判断は
                    // 待機条件の判定に委ねる
                    continue;
                }

                boolean willResumeUpstream = true;

                // 再接続の原因が接続先サーバの切戻・復旧に伴う電文受信の
                // 再開エラーだった場合は電文送信の再開を行ってはならない
                synchronized (lock) {
                    if (recoveryState != UNINTERRUPTED) {
                        willResumeUpstream = !ignoresUpstreamResumption;
                    }
                }

                // 全常駐パスクライアントに対して電文受信の再開を要求する
                if (!resumeAllDownstream(!willResumeUpstream)) {
                    // 再開されなかった場合にスレッドを終了するかどうかの判断は
                    // 待機条件の判定に委ねる
                    continue;
                }

                if (willResumeUpstream) {
                    // 全常駐パスクライアントに対して電文送信の再開を要求する
                    if (!resumeAllUpstream(true)) {
                        // 再開されなかった場合にスレッドを終了するかどうかの判断は
                        // 待機条件の判定に委ねる
                        continue;
                    }
                }

                // 常駐パス再接続トリガーイベントの実行が宣言されていれば
                // トリガーイベントを実行する
                if (isTriggerEventDeclared) {
                    executeTriggerEvent();
                }
            }

        }

        /**
         * <p>[概 要] 常駐パス再接続トリガーイベントを実行します。</p>
         * <p>[詳 細] システムイベントマネージャに対して常駐パス再接続トリガーイベントの
         *            実行を要求します。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private void executeTriggerEvent() {

            SystemEventManager manager = SystemEventManager.getInstance();

            try {
                manager.executeEventFlow(triggerEventId);
            } catch (NoSuchEventException eventEx) {
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(
                    AdhocConfigMap.get(AdhocConfigMapKeys.BASE_FUNCTION_NAME));
                logHelper.setUserId(
                    AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
                logHelper.setMessageId("LZ00104");
                logHelper.setException(eventEx);
                logHelper.writeLog();
            }

        }

    }

}

/*
 * $Log: AbstractStationedPathManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
