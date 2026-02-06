package jp.co.ntt_f.ops.base.services.healthcheck;

import java.util.Map;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
import jp.co.nttcom.raspberry.integration.systemconnection.outbound.simple.ISimpleEisConnection;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

import jp.co.ntt_f.ops.base.message.eis.items.node.EisClientId;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.eis.CommonEisManager;
import jp.co.ntt_f.ops.base.services.healthcheck.bizcomponent.HchkIntervalInfoBO;
import jp.co.ntt_f.ops.base.services.healthcheck.bizcomponent.PrimaryServerInfoBO;
import jp.co.ntt_f.ops.base.services.healthcheck.bizcomponent.SecondaryServerInfoBO;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ServiceStateConstants;
import jp.co.ntt_f.ops.message.eis.base.ServerHealthCheckBO;

/**
 * <p>[概 要] サーバ間ヘルスチェックマネージャです。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>同種サーバ間のヘルスチェックを行います。</li>
 * <li>ヘルスチェックに失敗した場合はサーバ引継処理を実行します。
 *     さらに「次のプライマリサーバ」を自動的に決定し、ヘルスチェックを継続します。</li>
 * <li>任意の時点におけるヘルスチェックの中断／再開をサポートします。</li>
 * <li>任意の時点におけるプライマリサーバの変更をサポートします。</li>
 * </ol>
 * <p>[備 考] サーバ引継処理はシステムイベント機能によって定義されます。
 *            このため、サーバ間ヘルスチェックマネージャの起動前にシステムイベント
 *            マネージャの起動が完了している必要がある点に注意して下さい。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0095PT  対応。<br>
 *            CWK2-0132PT2 対応。<br>
 *            CWK2-0005PT3 対応。<br>
 *            CWK2-0064FC2 対応。<br>
 *            CWK2-0065FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/06/14 重井 真 CWK2-0132PT2 バグ修正
 * @author 2006/07/05 重井 真 CWK2-0005PT3 バグ修正
 * @author 2006/08/04 重井 真 CWK2-0064FC2 メッセージ種別変更
 * @author 2006/08/04 重井 真 CWK2-0065FC2 メッセージ種別変更
 */
public final class ServerHealthCheckManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServerHealthCheckManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final ServerHealthCheckManager instance = new ServerHealthCheckManager();

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ServerHealthCheckManager.class);

    /**
     * プライベートロックです。
     */
    private final Object lock = new Object();

    /**
     * 現在の状態です。
     */
    private int state = ServiceStateConstants.UNAVAILABLE;

    /**
     * セカンダリサーバ情報です。
     */
    private SecondaryServerInfoBO secondaryServerInfo;

    /**
     * ヘルスチェックスレッドです。
     */
    private Thread healthCheckThread;

    /**
     * 中断要求が通知されているかどうかを示します。
     */
    private boolean suspended;

    /**
     * プライマリサーバ変更要求が通知されているかどうかを示します。
     */
    private boolean changed;

    /**
     * プライマリサーバ変更要求の通知待ちであるかどうかを示します。
     */
    private boolean waitForChangeRequest;

    //CWK2-0132PT2 追加開始
    /**
     * これから実行するヘルスチェックが (初期処理が終了した後の)
     * 初回ヘルスチェックかどうかを示します。
     */
    private boolean isFirstHealthCheck = true;
    //CWK2-0132PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private ServerHealthCheckManager() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static ServerHealthCheckManager getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>初期処理パラメータの内容を検証します。</li>
     * <li>初期処理パラメータに不正がなければ、サーバ間ヘルスチェック実行スレッドを
     *     開始します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param map パラメータを格納したマップ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Map map) throws ComwareAppInitFinException {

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

        HealthCheckParameters params = null;

        try {
            // パラメータマップの内容を検証する
            params = HealthCheckParametersValidator.validate(map);
        } catch (ComwareAppInitFinException initEx) {
            // 例外をスローする前に状態遷移をロールバックする
            synchronized (lock) {
                state = ServiceStateConstants.UNAVAILABLE;
            }
            throw initEx;
        }

        // セカンダリサーバ情報を編集する。
        // 最初のセカンダリサーバは必ず自ホストとなる点に注意
        SecondaryServerInfoBO newSecondaryServerInfo = new SecondaryServerInfoBO();
        newSecondaryServerInfo.setIpAddress(
            AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
        newSecondaryServerInfo.setHostNm(
            AdhocConfigMap.get(AdhocConfigMapKeys.HOST_NAME));
        newSecondaryServerInfo.setServerSbt(
            AdhocConfigMap.get(AdhocConfigMapKeys.SERVER_SBT));

        // サーバ間ヘルスチェック実行スレッドを生成する
        Thread newThread = new ServerHealthCheckThread(params);

        synchronized (lock) {
            // インスタンスフィールドの内容を更新する。
            // なお、メインメモリの内容と一致させるため、更新は同期ブロック内で
            // 行う必要がある点に注意
            secondaryServerInfo = newSecondaryServerInfo;
            healthCheckThread = newThread;
            suspended = false;
            changed = false;
            waitForChangeRequest = false;
            //CWK2-0132PT2 追加行
            isFirstHealthCheck = true;

            state = ServiceStateConstants.AVAILABLE;
        }

        // サーバ間ヘルスチェック実行スレッドを開始する
        newThread.start();

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] サーバ間ヘルスチェック実行スレッドを終了します。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate() throws ComwareAppInitFinException {

        Thread oldThread = null;

        synchronized (lock) {
            // 本当にサービス利用可能な状態でない限り終了処理は行わない。
            // サービス利用可能な状態でない場合にこのメソッドが呼び出された場合は
            // 状態遷移の管理にバグがあるので例外をスローする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new ComwareAppInitFinException(
                    "Illegal state transition. current state = " + state);
            }

            oldThread = healthCheckThread;

            // インスタンスフィールドの内容をクリアする。
            // なお、メインメモリの内容と一致させるため、クリアは同期ブロック内で
            // 行う必要がある点に注意
            secondaryServerInfo = null;
            healthCheckThread = null;
            suspended = false;
            changed = false;
            waitForChangeRequest = false;
            //CWK2-0132PT2 追加行
            isFirstHealthCheck = true;

            state = ServiceStateConstants.UNAVAILABLE;
        }

        // サーバ間ヘルスチェック実行スレッドを終了する
        oldThread.interrupt();

    }

    /**
     * <p>[概 要] ヘルスチェックの実行を中断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 以下のいずれかに該当する場合は何もせずに false を返します。</p>
     * <ol type="1">
     * <li>現在の状態がサービス利用可能な状態ではない。</li>
     * <li>すでにこのメソッドによってヘルスチェックの実行が中断されている。</li>
     * </ol>
     * @return ヘルスチェックの実行を中断した場合は true、何もしなかった場合は false
     */
    public boolean suspend() {

        synchronized (lock) {
            // ガード条件の検証を行い、ガードすべきなら何もせずに処理を終了する
            if ((state != ServiceStateConstants.AVAILABLE)
                || suspended
                || waitForChangeRequest) {
                return false;
            }

            // サーバ間ヘルスチェック実行スレッドへ割り込みをかける
            suspended = true;
            healthCheckThread.interrupt();
        }

        return true;

    }

    /**
     * <p>[概 要] ヘルスチェックの実行を再開します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 以下のいずれかに該当する場合は何もせずに false を返します。</p>
     * <ol type="1">
     * <li>現在の状態がサービス利用可能な状態ではない。</li>
     * <li>まだ、ヘルスチェックの実行が中断されていない。</li>
     * </ol>
     * @return ヘルスチェックの実行を再開した場合は true、何もしなかった場合は false
     */
    public boolean resume() {

        synchronized (lock) {
            // ガード条件の検証を行い、ガードすべきなら何もせずに処理を終了する
            if ((state != ServiceStateConstants.AVAILABLE) || !suspended) {
                return false;
            }

            // サーバ間ヘルスチェック実行スレッドへ割り込みをかける
            suspended = false;
            healthCheckThread.interrupt();
        }

        return true;

    }

    /**
     * <p>[概 要] ヘルスチェック対象となるプライマリサーバを変更します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>現在の状態がサービス利用可能な状態ではない場合は何もせずに false を
     *     返します。</li>
     * <li>ヘルスチェックの実行が中断されている場合でも、このメソッドの呼び出しは
     *     有効となります。プライマリサーバを変更する場合は、同時に中断状態が
     *     解除される点に注意して下さい。</li>
     * </ol>
     * @param newSecondaryServerInfo セカンダリサーバ情報
     * @return プライマリサーバを変更した場合は true、何もしなかった場合は false
     */
    public boolean changePrimaryServer(SecondaryServerInfoBO newSecondaryServerInfo) {

        synchronized (lock) {
            // ガード条件の検証を行い、ガードすべきなら何もせずに処理を終了する
            if (state != ServiceStateConstants.AVAILABLE) {
                return false;
            }

            // 新しいセカンダリサーバ情報をメインメモリへ反映する
            secondaryServerInfo = newSecondaryServerInfo;

            suspended = false;
            changed = true;

            // 外部からの要求だった場合のみスレッドへ割り込みをかける
            if (Thread.currentThread() != healthCheckThread) {
                healthCheckThread.interrupt();
            }
        }

        return true;

    }


    /**
     * <p>[概 要] サーバ間ヘルスチェック実行スレッドです。</p>
     * <p>[詳 細] サーバ間ヘルスチェックを実行するためのスレッドです。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
     *            全てのメソッドが複数のスレッドから並行して使用できるよう
     *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 重井 真
     */
    private final class ServerHealthCheckThread extends Thread {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: ServerHealthCheckManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

        /**
         * 実行機能名です。
         */
        private static final String FUNCTION_NAME = "サーバ間ヘルスチェック";

        /**
         * スレッド名です。
         */
        private static final String THREAD_NAME = "ServerHealthCheckThread";

        /**
         * サーバ間ヘルスチェック電文の送信リトライ回数です。
         */
        private static final int RETRY_COUNT = 1;

        /**
         * ヘルスチェックを継続することを示す戻り値です。
         */
        private static final int RC_CONTINUE = 0;

        /**
         * プライマリサーバ情報を取得し直す必要があることを示す戻り値です。
         */
        private static final int RC_CHANGE_PRIMARY_SERVER = 1;

        /**
         * スレッドを終了する必要があることを示す戻り値です。
         */
        private static final int RC_STOP_THIS_THREAD = 2;

        /**
         * サーバ引継処理のイベント ID です。
         */
        private final String eventId;

        /**
         * コネクションファクトリ名の接頭辞です。
         */
        private final String connectionFactoryPrefix;

        /**
         * サーバ間ヘルスチェック電文です。
         */
        private final ServerHealthCheckBO message;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param params サーバ間ヘルスチェックマネージャパラメータ
         */
        private ServerHealthCheckThread(HealthCheckParameters params) {

            super(THREAD_NAME);

            eventId = params.getEventId();
            connectionFactoryPrefix = params.getConnectionFactoryPrefix();

            // サーバ間ヘルスチェック電文を生成する
            message = new ServerHealthCheckBO();
            message.setEisClientId(new EisClientId("HCHKMANAGER"));
            message.setEisMessageId(ServerHealthCheckBO.MESSAGE_ID);
            message.refreshMessageLength();

        }

        /**
         * <p>[概 要] サーバ間ヘルスチェックを実行します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void run() {

            HealthCheckUtil.writeInformationLog("LZ00106", new String[] {FUNCTION_NAME});

            SecondaryServerInfoBO currentSecondaryServer = null;
            PrimaryServerInfoBO currentPrimaryServer = null;

            while (true) {
                synchronized (lock) {
                    // セカンダリサーバ情報は常にメインメモリの内容を参照する
                    currentSecondaryServer = secondaryServerInfo;

                    // サーバ引継処理でプライマリサーバを変更した場合は
                    // フラグのクリアタイミングがここしかないので強制的にクリアする。
                    changed = false;
                }

                // プライマリサーバ情報を取得する
                currentPrimaryServer
                    = HealthCheckUtil.getPrimaryServerInfo(currentSecondaryServer);

                // プライマリサーバ情報を検証し、本当にヘルスチェック可能か判定する
                if (validatePrimaryServerInfo(currentPrimaryServer, currentSecondaryServer)) {
                    // プライマリサーバ情報に問題がなければヘルスチェックを実行する
                    if (!executeHealthCheck(currentPrimaryServer)) {
                        // 終了要求が通知された場合はスレッドを終了する
                        MHH.debug("Main loop broke down at #1");
                        break;
                    }
                } else {
                    // プライマリサーバ情報に問題がある場合は、プライマリサーバ
                    // 変更要求が通知されるまで待機する
                    currentSecondaryServer = waitToChangePrimaryServer();

                    if (currentSecondaryServer != null) {
                        // プライマリサーバ変更要求が通知された場合は、
                        // プライマリサーバ情報の取得から処理をやり直す
                        MHH.debug("Main loop tried again at #1");
                        continue;
                    } else {
                        // 終了要求が通知された場合はスレッドを終了する
                        MHH.debug("Main loop broke down at #2");
                        break;
                    }
                }

            }

            HealthCheckUtil.writeInformationLog("LZ00107", new String[] {FUNCTION_NAME});

        }

        /**
         * <p>[概 要] プライマリサーバ情報を検証し、ヘルスチェック可能かどうかを返します。</p>
         * <p>[詳 細] (以下を参照)</p>
         * <ol type="1">
         * <li>プライマリサーバ情報が null の場合はヘルスチェック不可とします。</li>
         * <li>プライマリサーバの IP アドレスが自ホストの IP アドレスと一致する場合は
         *     ヘルスチェック不可とします。</li>
         * <li>上記のいずれにも該当しない場合はヘルスチェック可能とします。</li>
         * <li>ヘルスチェック可能な場合は情報ログを出力します。</li>
         * <li>ヘルスチェック不可となる場合は警告ログを出力します。
         *     また、引数のセカンダリサーバ情報は警告ログ出力の際に使用します。</li>
         * </ol>
         * <p>[備 考] 特にありません。</p>
         * @param currentPrimaryServer プライマリサーバ情報
         * @param currentSecondaryServer セカンダリサーバ情報
         * @return ヘルスチェック可能なら true、そうでなければ false
         */
        private boolean validatePrimaryServerInfo(
            PrimaryServerInfoBO currentPrimaryServer,
            SecondaryServerInfoBO currentSecondaryServer
        ) {

            boolean existsPrimaryServer = false;
            String messageId = null;
            String[] messageValues = null;

            if (currentPrimaryServer == null) {
                // プライマリサーバ情報が存在しない場合はヘルスチェック不可となる
                messageId = "LJ01013";
                messageValues = new String[] {
                    currentSecondaryServer.getHostNm(),
                    currentSecondaryServer.getServerSbt()
                };
                //CWK2-0064FC2 追加行
                HealthCheckUtil.writeErrorLog(messageId, messageValues, null);
            } else {
                String primaryServerAddress = currentPrimaryServer.getIpAddress();
                String hostAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);

                if (primaryServerAddress.equals(hostAddress)) {
                    // プライマリサーバの IP アドレスと自ホストの IP アドレスが
                    // 一致する場合はヘルスチェック不可とする
                    messageId = "LJ01017";
                    //CWK2-0064FC2 追加行
                    HealthCheckUtil.writeWarningLog(messageId, messageValues, null);
                } else {
                    // プライマリサーバの IP アドレスと自ホストの IP アドレスが
                    // 一致しない場合はヘルスチェック可能とする
                    messageId = "LJ01019";
                    messageValues = new String[] {currentPrimaryServer.getHostNm()};
                    existsPrimaryServer = true;
                    //CWK2-0064FC2 追加行
                    HealthCheckUtil.writeInformationLog(messageId, messageValues);
                }
            }

            //CWK2-0064FC2 削除開始
            //if (existsPrimaryServer) {
                // ヘルスチェック可能な場合は情報ログを出力する
            //    HealthCheckUtil.writeInformationLog(messageId, messageValues);
            //} else {
                // ヘルスチェック不可となる場合は警告ログを出力する
            //    HealthCheckUtil.writeWarningLog(messageId, messageValues, null);
            //}
            //CWK2-0064FC2 削除終了

            return existsPrimaryServer;

        }

        /**
         * <p>[概 要] プライマリサーバ変更要求が通知されるまで待機します。</p>
         * <p>[詳 細] プライマリサーバ変更要求、または終了要求が通知されるまで
         *            待機します。</p>
         * <p>[備 考] 特にありません。</p>
         * @return プライマリサーバ変更要求が通知された場合は新しいセカンダリ
         *         サーバ情報、終了要求が通知された場合は null
         */
        private SecondaryServerInfoBO waitToChangePrimaryServer() {

            SecondaryServerInfoBO currentSecondaryServer = null;

            synchronized (lock) {
                // プライマリサーバ変更要求が通知されるまでは中断要求、再開要求は
                // 拒否するようにする
                waitForChangeRequest = true;

                while (!changed && (state == ServiceStateConstants.AVAILABLE)) {
                    try {
                        lock.wait();
                    } catch (InterruptedException irEx) {
                        // スレッド割り込みは何らかの要求が通知された場合に
                        // 発生するので無視して構わない
                    }
                }

                // プライマリサーバ変更要求が通知された場合は、メインメモリから
                // 新しいセカンダリサーバ情報を取得する
                if (changed) {
                    currentSecondaryServer = secondaryServerInfo;
                    changed = false;
                    waitForChangeRequest = false;
                }
            }

            return currentSecondaryServer;

        }

        /**
         * <p>[概 要] サーバ間ヘルスチェックを実行します。</p>
         * <p>[詳 細] (以下を参照)</p>
         * <ol type="1">
         * <li>プライマリサーバとのサーバ間ヘルスチェック電文の送受信を行います。</li>
         * <li>サーバ間ヘルスチェック電文の送受信に成功した場合は、以下の条件の
         *     いずれかが成立するまで待機します。</li>
         * <ul>
         * <li>汎用コードマスタに登録されているヘルスチェック間隔（通常間隔）が経過する。</li>
         * <li>プライマリサーバ変更要求が通知される。</li>
         * <li>中断要求が通知される。</li>
         * <li>終了要求が通知される。</li>
         * </ul>
         * <li>時間の経過によって待機状態が解除された場合は再びサーバ間ヘルスチェック
         *     電文の送受信を行います。</li>
         * <li>プライマリサーバ変更要求が通知された場合は、このメソッドを終了します。</li>
         * <li>中断要求が通知された場合は、以下の条件のいずれかが成立するまで待機します。</li>
         * <ul>
         * <li>再開要求が通知される。</li>
         * <li>終了要求が通知される。</li>
         * </ul>
         * <li>再開要求が通知された場合は再びサーバ間ヘルスチェック電文の送受信を行います。</li>
         * <li>終了要求が通知された場合はこのメソッドを終了します。</li>
         * <li>サーバ間ヘルスチェック電文の送受信に失敗した場合でも、初回送信時なら
         *     成功した場合と同様の処理を行います。ただし待機時間は汎用コードマスタに
         *     登録されているヘルスチェック間隔（初期間隔）となります。</li>
         * <li>2 回目以降のサーバ間ヘルスチェック電文の送受信に失敗した場合は、
         *     サーバ引継処理を実行し、何らかの要求が通知されるまで無限に待機します。</li>
         * </ol>
         * <p>[備 考] 特にありません。</p>
         * @param currentPrimaryServer プライマリサーバ情報
         * @return 終了要求の通知以外の原因でこのメソッドを終了する場合は true、
         *         終了要求の通知によってこのメソッドを終了する場合は false
         */
        private boolean executeHealthCheck(
            PrimaryServerInfoBO currentPrimaryServer
        ) {

            //CWK2-0132PT2 削除行
            //long hchkCount = 1L;
            long hchkInterval = 0L;

            while (true) {
                try {
                    // プライマリサーバとのサーバ間ヘルスチェック電文の送受信を行う
                    if (sendReceiveHealthCheckMessage(currentPrimaryServer)) {
                        // サーバ間ヘルスチェック電文の送受信に成功した場合は、
                        // 次回ヘルスチェックまでの待機時間は通常間隔となる
                        hchkInterval = getHealthCheckInterval(currentPrimaryServer, true);
                        //CWK2-0005PT3 追加行
                        isFirstHealthCheck = false;
                    } else {
                        //CWK2-0132PT2 修正行
                        //if (hchkCount == 1L) {
                        if (isFirstHealthCheck) {
                            //CWK2-0132PT2 追加行
                            isFirstHealthCheck = false;

                            // 初回ヘルスチェックに失敗した場合は次回ヘルス
                            // チェックまでの待機時間は初期間隔となる
                            hchkInterval = getHealthCheckInterval(currentPrimaryServer, false);
                        } else {
                            // 2 回目以降のヘルスチェックに失敗した場合は
                            // サーバ引継処理を実行する
                            if (HealthCheckUtil.executeSwitchOverProcess(eventId, currentPrimaryServer)) {
                                // サーバ引継処理が正常終了した場合は、セカンダリ
                                // サーバ情報がすでに変更されているため、プライマリ
                                // サーバ情報の取得から処理をやり直す
                                return true;
                            } else {
                                // サーバ引継処理が正常終了しなかった場合は、
                                // 強制的に中断状態へ遷移する
                                synchronized (lock) {
                                    suspended = true;
                                }

                                hchkInterval = 0L;
                            }
                        }
                    }

                    //CWK2-0132PT2 削除行
                    //hchkCount++;
                } catch (InterruptedException irEx) {
                    // スレッド割り込みは何らかの要求が通知された場合に
                    // 発生するので、無視して後続の待機条件判定に処理を委ねる
                    hchkInterval = -1L;
                }

                // 次回ヘルスチェックまで待機する
                switch (waitForNextHealthCheck(hchkInterval)) {
                case RC_CONTINUE:
                    break;
                case RC_CHANGE_PRIMARY_SERVER:
                    return true;
                default:
                    return false;
                }
            }

        }

        /**
         * <p>[概 要] プライマリサーバとのヘルスチェック電文の送受信を行います。</p>
         * <p>[詳 細] プライマリサーバに対してヘルスチェック電文を送信し、送信した
         *            電文のエコーバックを受信します。</p>
         * <p>[備 考] ヘルスチェック電文の送受信は非常駐パスを使用して実行するため、
         *            受信タイムアウトの発生は一切考慮しません。</p>
         * @param currentPrimaryServer プライマリサーバ情報
         * @return 電文の送受信に成功した場合は true、失敗した場合は false
         * @throws InterruptedException スレッド割り込みが発生した場合
         */
        private boolean sendReceiveHealthCheckMessage(
            PrimaryServerInfoBO currentPrimaryServer
        )   throws InterruptedException
        {

            // コネクションファクトリ名は接頭辞 + IP アドレスとする
            StringBuffer sb = new StringBuffer();
            sb.append(connectionFactoryPrefix);
            sb.append(currentPrimaryServer.getIpAddress());
            String cfName = new String(sb);

            CommonEisManager em = CommonEisManager.getInstance();
            ComwareEisConnectionException ex = null;

            for (int i = 0; i <= RETRY_COUNT; i++) {
                ISimpleEisConnection simpleConn = null;

                try {
                    // 発呼コネクションを取得する
                    simpleConn = em.getOutboundConnection(cfName);

                    // サーバ間ヘルスチェック電文を送信する。
                    // 受信した電文のエコーバックは不要なので破棄する
                    simpleConn.sendReceive(message);

                    return true;
                } catch (ComwareEisConnectionException connEx) {
                    // 何らかの要求が通知された場合はスレッド割り込みが発生するので、
                    // 電文送受信エラーの原因がスレッド割り込みなら処理を中断する
                    Throwable cause = connEx.getCause();

                    while (cause != null) {
                        if (cause instanceof InterruptedException) {
                            MHH.debug("Interrupted sendReceive");
                            throw (InterruptedException)cause;
                        } else {
                            cause = cause.getCause();
                        }
                    }

                    // ここでループカウントが n 回目かどうかをチェックすると、
                    // 上限値を定数にした意味がなくなるので、発生した例外を
                    // いったんローカル変数にストックして、ループ終了後に再利用する
                    ex = connEx;
                } finally {
                    if (simpleConn != null) {
                        simpleConn.disconnect();
                    }
                }
            }

            //CWK2-0065FC2 修正開始
            // ヘルスチェック電文の送受信に失敗した場合はシステム異常ログを出力する
            //HealthCheckUtil.writeWarningLog(
            //    "LJ01018", new String[] {currentPrimaryServer.getHostNm()}, ex);
            HealthCheckUtil.writeFatalErrorLog(
                "LJ01018", new String[] {currentPrimaryServer.getHostNm()}, ex);
            //CWK2-0065FC2 修正終了

            return false;

        }

        /**
         * <p>[概 要] ヘルスチェック間隔を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param currentPrimaryServer プライマリサーバ情報
         * @param requiresOrdinaryInterval 通常間隔を取得する場合は true、
         *        初期間隔を取得する場合は false
         * @return ヘルスチェック間隔
         */
        private long getHealthCheckInterval(
            PrimaryServerInfoBO currentPrimaryServer,
            boolean requiresOrdinaryInterval
        ) {

            HchkIntervalInfoBO intervalInfo
                = HealthCheckUtil.getHealthCheckInterval(currentPrimaryServer);

            if (requiresOrdinaryInterval) {
                return intervalInfo.getOrdinaryInterval();
            } else {
                return intervalInfo.getInitialInterval();
            }

        }

        /**
         * <p>[概 要] 次回ヘルスチェック実行まで待機します。</p>
         * <p>[詳 細] (以下を参照)</p>
         * <ol type="1">
         * <li>以下の条件のいずれかが成立するまで待機します。</li>
         * <ul>
         * <li>指定されたヘルスチェック間隔が経過する。</li>
         * <li>プライマリサーバ変更要求が通知される。</li>
         * <li>中断要求が通知される。</li>
         * <li>終了要求が通知される。</li>
         * </ul>
         * <li>指定されたヘルスチェック間隔が経過した場合は RC_CONTINUE を返します。</li>
         * <li>プライマリサーバ変更要求が通知された場合は RC_CHANGE_PRIMARY_SERVER を
         *     返します。</li>
         * <li>中断要求が通知された場合は、以下の条件のいずれかが成立するまで
         *     待機します。</li>
         * <ul>
         * <li>再開要求が通知される。</li>
         * <li>終了要求が通知される。</li>
         * </ul>
         * <li>再開要求が通知された場合は RC_CONTINUE を返します。</li>
         * <li>終了要求が通知された場合は RC_STOP_THIS_THREAD を返します。</li>
         * </ol>
         * <p>[備 考] 特にありません。</p>
         * @param healthCheckInterval ヘルスチェック間隔
         * @return 上記の [詳 細] を参照
         */
        private int waitForNextHealthCheck(long healthCheckInterval) {

            long interval = healthCheckInterval;

            synchronized (lock) {
                if (healthCheckInterval > 0L) {
                    // 何らかの要求が通知されるか、指定されたヘルスチェック間隔が
                    // 経過するまで待機する。
                    while (!suspended && !changed
                            && (state == ServiceStateConstants.AVAILABLE)) {
                        try {
                            //CWK2-0132PT2 削除行
                            //if (healthCheckInterval > 0L) {
                                if (MHH.isDebug()) {
                                    MHH.debug("limited wait(" + interval + ")");
                                }

                                long startTime = System.currentTimeMillis();

                                lock.wait(interval);

                                long waitTime = System.currentTimeMillis() - startTime;

                                // 本当にヘルスチェック間隔が経過したか確認する
                                // （念のため偽りの目覚めには対応しておく）
                                if (waitTime >= interval) {
                                    break;
                                } else {
                                    interval -= waitTime;
                                }
                            //CWK2-0132PT2 削除開始
                            //} else {
                            //    MHH.debug("unlimited wait");
                            //    lock.wait();
                            //}
                            //CWK2-0132PT2 削除終了
                        } catch (InterruptedException irEx) {
                            // スレッド割り込みは何らかの要求が通知された場合に
                            // 発生するので無視して構わない
                        }
                    }
                }

                if (suspended) {
                    MHH.debug("wait for resumption");

                    // 中断要求が通知された場合は何らかの要求が通知されるまで待機する
                    while (suspended && !changed
                            && (state == ServiceStateConstants.AVAILABLE)) {
                        try {
                            lock.wait();
                        } catch (InterruptedException irEx) {
                            // スレッド割り込みは何らかの要求が通知された場合に
                            // 発生するので無視して構わない
                        }
                    }
                }

                // 終了要求が通知された場合はスレッドを終了する必要がある
                if (state != ServiceStateConstants.AVAILABLE) {
                    return RC_STOP_THIS_THREAD;
                }

                if (changed) {
                    // プライマリサーバ変更要求が通知された場合はプライマリ
                    // サーバ情報の取得から処理をやり直す必要がある
                    changed = false;
                    return RC_CHANGE_PRIMARY_SERVER;
                }
            }

            return RC_CONTINUE;

        }

    }

}

/*
 * $Log: ServerHealthCheckManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
