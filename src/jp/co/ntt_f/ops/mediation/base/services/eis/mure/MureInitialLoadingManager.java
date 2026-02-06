package jp.co.ntt_f.ops.mediation.base.services.eis.mure;

import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.ConfigFileMonitor;
import jp.co.nttcom.parts.io.ConfigInformation;
import jp.co.nttcom.parts.io.ConfigManager;
import jp.co.nttcom.parts.io.IUpdateListener;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.parts.io.UpdateEvent;
import jp.co.nttcom.parts.string.ComwarePrimitiveCheckException;
import jp.co.nttcom.parts.string.PrimitiveChecker;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.IInboundConnectionPathInfo;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.simple.ISimpleEisInboundConnection;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

import jp.co.ntt_f.ops.base.services.eis.CommonEisManager;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.mediation.base.constants.MediationServerConstants;
import jp.co.ntt_f.ops.message.eis.mure.UnitInitInfoReqBO;

//CWK2-0069FC2 追加行
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;

/**
 * <p>[概 要] MURE/IMRE への初期情報取得要求を管理します。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>MURE/IMRE との初期情報取得シーケンスの同時実行数を管理します。</li>
 * <li>設定ファイルで指定された最大同時実行数を超える初期情報取得シーケンスの
 *     実行は全て保留されます（待ち行列へ追加されます）。</li>
 * <li>保留された初期情報取得シーケンスは現在実行中の初期情報取得シーケンスが
 *     終了した後に実行されます。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0004SP  対応により追加。<br>
 *            CWK2-0069FC2 対応。<br>
 *            CWK2-0070FC2 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/03/06 重井 真 初版
 * @author 2006/08/03 重井 真 CWK2-0069FC2 メッセージ種別変更
 * @author 2006/08/03 重井 真 CWK2-0070FC2 メッセージ種別変更
 */
public final class MureInitialLoadingManager implements IUpdateListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MureInitialLoadingManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 最大同時実行数をコレクションから取得するためのキーです。
     */
    private static final String CONCURRENCY_LEVEL = "MureInitialLoadingManager.ConcurrencyLevel";

    /**
     * 最大終了待ち時間をコレクションから取得するためのキーです。
     */
    private static final String MAX_WAIT_TIME = "MureInitialLoadingManager.MaxWaitTime";

    /**
     * クリア処理実行間隔をコレクションから取得するためのキーです。
     */
    private static final String CLEAR_INTERVAL = "MureInitialLoadingManager.ClearInterval";

    /**
     * 最大同時実行数の最小値です。
     */
    private static final int MIN_CONCURRENCY_LEVEL = 1;

    /**
     * 最大同時実行数の最大値です。
     */
    private static final int MAX_CONCURRENCY_LEVEL = Integer.MAX_VALUE;

    /**
     * 最大終了待ち時間の最小値です。
     */
    private static final int MIN_MAX_WAIT_TIME = 1;

    /**
     * 最大終了待ち時間の最大値です。
     */
    private static final int MAX_MAX_WAIT_TIME = Integer.MAX_VALUE;

    /**
     * クリア処理実行間隔の最小値です。
     */
    private static final int MIN_CLEAR_INTERVAL = 1;

    /**
     * クリア処理実行間隔の最大値です。
     */
    private static final int MAX_CLEAR_INTERVAL = Integer.MAX_VALUE;

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "MURE/IMRE初期情報取得要求管理機能";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final MureInitialLoadingManager instance = new MureInitialLoadingManager();

    /**
     * デバッグログ出力用の Logger です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MureInitialLoadingManager.class);

    /**
     * プライベートロックです。
     */
    private final Object lock = new Object();

    /**
     * 初期処理が実行されているかどうかを示します。
     */
    private boolean initialized = false;

    /**
     * 最大同時実行数です。
     */
    private int concurrencyLevel = 0;

    /**
     * 最大終了待ち時間です。
     */
    private long maxWaitTime = 0L;

    /**
     * クリア処理実行間隔です。
     */
    private long clearInterval = 0L;

    /**
     * 要求中マップです。
     * このマップで初期情報取得シーケンス実行中の MURE/IMRE の
     * IP アドレスと開始時間をマッピングします。
     */
    private Map executingMap = null;

    /**
     * 要求待ちキューです。
     * このリストで初期情報取得シーケンス実行待ちの MURE/IMRE の
     * IP アドレスを管理します。
     */
    private LinkedList waitingQueue = null;

    /**
     * クリア処理実行タイマです。
     */
    private Timer timer = null;

    /**
     * クリア処理実行タスクです。
     */
    private TimerTask timerTask = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MureInitialLoadingManager() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static MureInitialLoadingManager getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>設定ファイルをロードします。</li>
     * <li>設定ファイルに記述された設定値の妥当性を検証します。</li>
     * <li>設定ファイルの更新監視を開始します。</li>
     * <li>クリア処理実行タイマを開始します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param fileName 設定ファイル名
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(String fileName) throws ComwareAppInitFinException {

        synchronized (lock) {
            // すでに初期処理が実行されている場合はエラーとする
            if (initialized) {
                throw new ComwareAppInitFinException("already initialized");
            }

            Map configMap = null;

            try {
                // 設定ファイルをロードする
                configMap = loadConfig(fileName);

                // 設定値の妥当性を検証する
                validateParameters(configMap);

                // 設定ファイルの更新監視を開始する
                ConfigFileMonitor.subscribe(this, fileName);
            } catch (ComwarePrimitiveCheckException checkEx) {
                throw new ComwareAppInitFinException(checkEx, checkEx.getMessage());
            } catch (ComwareConfigAccessException accessEx) {
                throw new ComwareAppInitFinException(accessEx, accessEx.getMessage());
            }

            // 設定値をプリミティブに変換する
            concurrencyLevel
                = Integer.parseInt((String)configMap.get(CONCURRENCY_LEVEL));
            maxWaitTime
                = Long.parseLong((String)configMap.get(MAX_WAIT_TIME)) * 1000L;
            clearInterval
                = Long.parseLong((String)configMap.get(CLEAR_INTERVAL)) * 1000L;

            executingMap = new HashMap();
            waitingQueue = new LinkedList();

            timer = new Timer();
            timerTask = new ClearTask();

            // クリア処理実行タスクをスケジュールする
            timer.scheduleAtFixedRate(timerTask, clearInterval, clearInterval);

            initialized = true;
        }

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 内部状態をクリアし、業務処理からの要求を実行不可能にします。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate() throws ComwareAppInitFinException {

        Timer oldTimer = null;

        synchronized (lock) {
            // すでに終了処理が実行されている場合はエラーとする
            if (!initialized) {
                throw new ComwareAppInitFinException("already terminated");
            }

            oldTimer = timer;

            // インスタンスフィールドの内容をクリアする
            concurrencyLevel = 0;
            maxWaitTime = 0L;
            clearInterval = 0L;
            executingMap.clear();
            executingMap = null;
            waitingQueue.clear();
            waitingQueue = null;
            oldTimer = timer;
            timer = null;
            timerTask = null;
            initialized = false;
        }

        try {
            // 設定ファイルの更新監視を終了する
            ConfigFileMonitor.unsubscribe(this);
        } catch (ComwareConfigAccessException accessEx) {
            throw new ComwareAppInitFinException(accessEx, accessEx.getMessage());
        } finally {
            // クリア処理実行タイマを停止する
            oldTimer.cancel();
        }

    }

    /**
     * <p>[概 要] 初期情報取得シーケンスを開始します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>業務処理が MURE/IMRE との初期情報取得シーケンスを開始する際には
     *     このメソッドが呼び出されます。</li>
     * <li>初期情報取得シーケンス実行中の MURE/IMRE の数が設定ファイルで
     *     指定された最大同時実行数未満の場合は、指定された MURE/IMRE へ
     *     ユニット初期情報要求電文を送信します。</li>
     * <li>初期情報取得シーケンス実行中の MURE/IMRE の数が設定ファイルで
     *     指定された最大同時実行数以上の場合は、指定された MURE/IMRE の
     *     IP アドレスを待ち行列へ追加します。</li>
     * </ol>
     * <p>[備 考] ユニット初期情報要求電文の送信に失敗した場合は、すでに待ち行列へ
     *            追加されている MURE/IMRE が存在すればその MURE/IMRE に対して
     *            ユニット初期情報要求電文を送信します。そしてその後に最初の
     *            ユニット初期情報要求電文送信で発生した例外をスローします。</p>
     * @param ipAddress MURE/IMRE の IP アドレス
     * @throws ComwareEisConnectionException ipAddress で指定した MURE/IMRE への
     *         ユニット初期情報要求電文の送信に失敗した場合
     */
    public void startInitialLoading(String ipAddress)
        throws ComwareEisConnectionException
    {

        ComwareEisConnectionException connEx
            = startInitialLoadingRepeatedly(ipAddress, 1, true);

        if (connEx != null) {
            throw connEx;
        }

    }

    /**
     * <p>[概 要] 初期情報取得シーケンスを終了します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>業務処理が MURE/IMRE との初期情報取得シーケンスを終了する際には
     *     このメソッドが呼び出されます。</li>
     * <li>初期情報取得シーケンス実行中の MURE/IMRE から指定された
     *     MURE/IMRE を削除します。</li>
     * <li>初期情報取得シーケンス実行中の MURE/IMRE の数が設定ファイルで
     *     指定された最大同時実行数未満の場合は、待ち行列に登録されている
     *     MURE/IMRE を取得し、その MURE/IMRE へユニット初期情報要求電文を
     *     送信します。</li>
     * </ol>
     * <p>[備 考] ユニット初期情報要求電文の送信に失敗した場合は
     *            システム異常ログを出力して処理を終了します。</p>
     * @param ipAddress MURE/IMRE の IP アドレス
     */
    public void endInitialLoading(String ipAddress) {

        boolean isDebug = MHH.isDebug();
        String eventName = "(EndInitialLoading) ";
        String nextIpAddress = null;

        synchronized (lock) {
            // このクラスがすでに利用不可能となっている場合は何もせずに処理を終了する
            if (!initialized) {
                return;
            }

            // 指定された MURE/IMRE の IP アドレスが要求待ちキューに
            // 登録されている場合は要求待ちキューから MURE/IMRE の
            // IP アドレスを削除して処理を終了する
            if (waitingQueue.contains(ipAddress)) {
                waitingQueue.remove(ipAddress);

                if (isDebug) {
                    MHH.debug(eventName
                        + ipAddress + "を要求待ちキューから削除しました。"
                        + "要求待ちキューのエントリ数：" + waitingQueue.size()
                    );
                }

                return;
            }

            // 開始要求されていない MURE/IMRE に対する終了要求であれば処理を終了する
            if (!executingMap.containsKey(ipAddress)) {
                return;
            }

            // 要求中マップから MURE/IMRE の IP アドレスに対応するエントリを削除する
            executingMap.remove(ipAddress);

            if (isDebug) {
                MHH.debug(eventName
                    + ipAddress + "を要求中マップから削除しました。"
                    + "要求中マップのエントリ数：" + executingMap.size()
                );
            }

            if ((executingMap.size() >= concurrencyLevel)
                || (waitingQueue.size() <= 0)) {
                // エントリ削除後の要求中マップのエントリ数が最大同時実行数以上、
                // または要求待ちキューが空の場合は、この時点での要求待ちキューからの
                // 取り出しはできないので処理を終了する
                return;
            }

            nextIpAddress = (String)waitingQueue.removeFirst();

            if (isDebug) {
                MHH.debug(eventName
                    + nextIpAddress + "を要求待ちキューから取得しました。"
                    + "要求待ちキューのエントリ数：" + waitingQueue.size()
                );
            }
        }

        // 要求待ちとなっている MURE/IMRE へユニット初期情報要求電文を送信する。
        // なお、要求中マップからの削除件数は常に 1 件のため、新規要求可能件数も
        // 常に 1 件とする
        startInitialLoadingRepeatedly(nextIpAddress, 1, false);

    }

    /**
     * <p>[概 要] 設定ファイルの更新通知を受け取ります。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>設定ファイルのタイムスタンプが更新されたことをコンフィグレーション
     *     アクセス機能が検知した場合に実行されるメソッドです。</li>
     * <li>設定ファイルを再ロードし、現在の設定値を全て新しい設定値に置き換えます。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param event イベント
     */
    public void configUpdated(UpdateEvent event) {

        boolean isDebug = MHH.isDebug();
        String eventName = "(InitialLoadingConfigUpdated) ";

        String fileName = event.getFilename();
        int newRequestableCount = 0;
        String nextIpAddress = null;

        synchronized (lock) {
            Map configMap = null;

            try {
                // 設定ファイルをロードする
                configMap = loadConfig(fileName);

                // 設定値の妥当性を検証する
                validateParameters(configMap);
            } catch (ComwareConfigAccessException accessEx) {
                // 設定ファイルをロードできない場合は警告ログを出力して処理を終了する
                writeWarningLog("LJ01029", new String[] {fileName}, accessEx);
                return;
            } catch (ComwarePrimitiveCheckException checkEx) {
                // 不正な設定値を検出した場合は警告ログを出力して処理を終了する
                writeWarningLog("LJ01029", new String[] {fileName}, checkEx);
                return;
            }

            long oldClearInterval = clearInterval;

            // 設定値をプリミティブに変換する
            concurrencyLevel
                = Integer.parseInt((String)configMap.get(CONCURRENCY_LEVEL));
            maxWaitTime
                = Long.parseLong((String)configMap.get(MAX_WAIT_TIME)) * 1000L;
            clearInterval
                = Long.parseLong((String)configMap.get(CLEAR_INTERVAL)) * 1000L;

            // クリア処理実行間隔が変更された場合はクリア処理実行タスクを
            // 再スケジュールする
            if (oldClearInterval != clearInterval) {
                timerTask.cancel();
                timerTask = new ClearTask();
                timer.scheduleAtFixedRate(timerTask, clearInterval, clearInterval);
            }

            // 最大同時実行数から要求中マップのエントリ数を減算して新規要求可能件数を求める
            newRequestableCount = concurrencyLevel - executingMap.size();

            // 現在の要求待ちキューのエントリ数を取得する
            int waitingCount = waitingQueue.size();

            // 新規要求可能件数の上限は要求待ちキューのエントリ数とする
            if (newRequestableCount > waitingCount) {
                newRequestableCount = waitingCount;
            }

            // 新規要求可能件数がゼロ以下なら要求待ちキューからの
            // 取り出しは不要なので処理を終了する
            if (newRequestableCount <= 0) {
                return;
            }

            nextIpAddress = (String)waitingQueue.removeFirst();

            if (isDebug) {
                MHH.debug(eventName
                    + nextIpAddress + "を要求待ちキューから取得しました。"
                    + "要求待ちキューのエントリ数：" + waitingQueue.size()
                );
            }
        }

        if (isDebug) {
            MHH.debug(eventName
                + "最大" + newRequestableCount + "件の要求待ち解除を実行します"
            );
        }

        // 要求待ちとなっている MURE/IMRE へユニット初期情報要求電文を送信する
        startInitialLoadingRepeatedly(nextIpAddress, newRequestableCount, false);

    }

    /**
     * <p>[概 要] 設定ファイルをロードします。</p>
     * <p>[詳 細] 設定ファイルをロードし、設定ファイルに記述された設定値を
     *            マップに格納して返します。</p>
     * <p>[備 考] 返されるマップは不変なマップとなります。</p>
     * @param fileName 設定ファイル名
     * @return 設定値を格納したマップ
     * @throws ComwareConfigAccessException 設定ファイルのロードに失敗した場合
     */
    private Map loadConfig(String fileName) throws ComwareConfigAccessException {

        ConfigInformation newConfigInfo = ConfigManager.loadConfig(fileName);
        Enumeration e = newConfigInfo.keys();
        Map configMap = new HashMap();

        while (e.hasMoreElements()) {
            String key = (String)e.nextElement();
            configMap.put(key, newConfigInfo.getParameter(key));
        }

        return Collections.unmodifiableMap(configMap);

    }

    /**
     * <p>[概 要] このクラスで使用する設定値の妥当性を検証します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>最大同時実行数</li>
     * <ul>
     * <li>数値であること</li>
     * <li>値が 1 ～ 2^31 - 1 であること。</li>
     * </ul>
     * <li>最大終了待ち時間</li>
     * <ul>
     * <li>数値であること</li>
     * <li>値が 1 ～ 2^31 - 1 であること。</li>
     * </ul>
     * <li>クリア処理実行間隔</li>
     * <ul>
     * <li>数値であること</li>
     * <li>値が 1 ～ 2^31 - 1 であること。</li>
     * </ul>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param configMap 設定値を格納したマップ
     * @throws ComwarePrimitiveCheckException 不正な設定値を検出した場合
     */
    private void validateParameters(Map configMap) throws ComwarePrimitiveCheckException {

        // 最大同時実行数の妥当性を検証する
        PrimitiveChecker.checkInteger(
            (String)configMap.get(CONCURRENCY_LEVEL), MIN_CONCURRENCY_LEVEL, MAX_CONCURRENCY_LEVEL);

        // 最大終了待ち時間の妥当性を検証する
        PrimitiveChecker.checkInteger(
            (String)configMap.get(MAX_WAIT_TIME), MIN_MAX_WAIT_TIME, MAX_MAX_WAIT_TIME);

        // クリア処理実行間隔の妥当性を検証する
        PrimitiveChecker.checkInteger(
            (String)configMap.get(CLEAR_INTERVAL), MIN_CLEAR_INTERVAL, MAX_CLEAR_INTERVAL);

    }

    /**
     * <p>[概 要] 指定された新規要求可能件数だけ要求待ちキューから MURE/IMRE の
     *            IP アドレスを取得して、ユニット初期情報要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param firstIpAddress 最初にユニット初期情報要求電文を送信する MURE/IMRE の IP アドレス
     * @param newRequestableCount 新規要求可能件数
     * @param callerIsStartInitialLoading このメソッドの呼び出し元が startInitialLoading
     *        メソッドなら true、それ以外のメソッドなら false
     * @return このメソッドの呼び出し元が startInitialLoading メソッド、かつ
     *         firstIpAddress で指定した MURE/IMRE へのユニット初期情報要求電文の
     *         送信に失敗した場合は電文送信時に発生した例外、それ以外は常に null
     */
    private ComwareEisConnectionException startInitialLoadingRepeatedly(
        String firstIpAddress,
        int newRequestableCount,
        boolean callerIsStartInitialLoading
    ) {

        boolean isDebug = MHH.isDebug();
        String methodName = "(startInitialLoading) ";

        ComwareEisConnectionException firstConnEx = null;
        String nextIpAddress = firstIpAddress;
        int requestCount = 0;
        boolean isFirstRequest = true;

        while (true) {
            synchronized (lock) {
                // すでにこのクラスが利用不可能となっている場合は何もせずに処理を終了する
                if (!initialized) {
                    break;
                }

                if (executingMap.size() < concurrencyLevel) {
                    // 初期情報取得シーケンス実行中の MURE/IMRE の数が最大同時実行数未満なら
                    // 指定された MURE/IMRE に対する初期情報取得要求が可能となる
                    Date startTime = Calendar.getInstance().getTime();
                    executingMap.put(nextIpAddress, startTime);

                    if (isDebug) {
                        MHH.debug(methodName
                            + nextIpAddress + "を要求中マップへ追加しました。"
                            + "要求中マップのエントリ数：" + executingMap.size()
                        );
                    }
                } else {
                    // 初期情報取得シーケンス実行中の MURE/IMRE の数が最大同時実行数以上なら
                    // 指定された MURE/IMRE に対する初期情報取得要求は不可能となる。
                    // この場合は指定された MURE/IMRE の IP アドレスを要求待ちキューに
                    // 追加して処理を終了する
                    waitingQueue.addLast(nextIpAddress);

                    if (isDebug) {
                        MHH.debug(methodName
                            + "同時実行数が上限に達しているため" + nextIpAddress
                            + "を要求待ちキューへ追加しました。"
                            + "要求待ちキューのエントリ数：" + waitingQueue.size()
                        );
                    }

                    break;
                }
            }

            boolean successfullySend = false;

            try {
                // MURE/IMRE へユニット初期情報要求電文を送信する
                successfullySend = sendUnitInitInfoRequest(nextIpAddress);

                if (successfullySend) {
                    if (isDebug) {
                        MHH.debug(methodName
                            + nextIpAddress + "へのユニット初期情報要求電文送信が正常終了しました。"
                        );
                    }

                    requestCount++;

                    // ユニット初期情報要求電文の送信件数が新規要求可能件数と
                    // 一致する場合は処理を終了する
                    if (requestCount == newRequestableCount) {
                        break;
                    }
                } else {
                    //CWK2-0069FC2 修正開始
                    // パスがすでに切断されているために MURE/IMRE へ電文を
                    // 送信しなかった場合は情報ログを出力する
                    //writeWarningLog("LJ01030", new String[] {nextIpAddress}, null);
                    writeInformationLog("LJ01030", new String[] {nextIpAddress});
                    //CWK2-0069FC2 修正終了
                }
            } catch (ComwareEisConnectionException connEx) {
                if (callerIsStartInitialLoading && isFirstRequest) {
                    // 呼び出し元が startInitialLoading メソッド、かつ
                    // 初回送信時に通信異常が発生した場合は startInitialLoading
                    // メソッドの呼び出し元に例外をスローする必要があるので
                    // ローカル変数に例外をキャッシュして処理を継続する
                    firstConnEx = connEx;
                } else {
                    // 呼び出し元が startInitialLoading メソッド以外、または
                    // 二回目以降送信時の通信異常であれば、システム異常ログを
                    // 出力して処理を継続する
                    writeFatalErrorLog("LZ00102", new String[] {"通信サーバ～ＭＵＲＥ"}, connEx);
                }
            } finally {
                isFirstRequest = false;
            }

            synchronized (lock) {
                // すでにこのクラスが利用不可能となっている場合は何もせずに処理を終了する
                if (!initialized) {
                    break;
                }

                // MURE/IMRE へユニット初期情報要求電文を送信しなかった場合は
                // 要求中マップへの登録をロールバックする
                if (!successfullySend) {
                    executingMap.remove(nextIpAddress);

                    if (isDebug) {
                        MHH.debug(methodName
                            + nextIpAddress + "へユニット初期情報要求電文を"
                            + "送信できませんでした。要求中マップへの追加を取り消します。"
                            + "要求中マップのエントリ数：" + executingMap.size()
                        );
                    }
                }

                // 要求待ちとなっている MURE/IMRE がなければこの時点で処理を終了する
                if (waitingQueue.isEmpty()) {
                    break;
                }

                // 要求待ちキューから次の処理対象となる MURE/IMRE の IP アドレスを
                // 取得して処理を継続する
                nextIpAddress = (String)waitingQueue.removeFirst();

                if (isDebug) {
                    MHH.debug(methodName
                        + nextIpAddress + "を要求待ちキューから取得しました。"
                        + "要求待ちキューのエントリ数：" + waitingQueue.size()
                    );
                }
            }
        }

        return firstConnEx;

    }

    /**
     * <p>[概 要] MURE/IMRE に対してユニット初期情報要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress MURE/IMRE の IP アドレス
     * @return 電文を送信した場合は true、そうでない場合は false
     * @throws ComwareEisConnectionException 電文の送信に失敗した場合
     */
    private boolean sendUnitInitInfoRequest(String ipAddress)
        throws ComwareEisConnectionException
    {

        // MURE/IMRE 共通情報を取得する
        MureCommonInfoHolder holder = MureCommonInfoHolder.getInstance();
        MureCommonInfo mureInfo = holder.get(ipAddress);

        // MURE/IMRE 共通情報が存在しない場合は何もせずに処理を終了する
        if (mureInfo == null) {
            return false;
        }

        // 接続パス情報を取得する
        IInboundConnectionPathInfo pathInfo = mureInfo.getPathInfo();

        // 接続パス情報が存在しない場合は着呼コネクションが切断されているので
        // 何もせずに処理を終了する
        if (pathInfo == null) {
            return false;
        }

        // MURE/IMRE との着呼コネクションを取得する
        CommonEisManager em = CommonEisManager.getInstance();
        ISimpleEisInboundConnection simpleConn
            = em.getInboundConnection(MediationServerConstants.INBOUND_MURE, pathInfo);

        // ユニット初期情報要求電文を作成する
        UnitInitInfoReqBO msg = new UnitInitInfoReqBO();
        msg.refreshMessageLength();
        msg.refreshIndividualPartLength();

        // ユニット初期情報要求電文を送信する
        simpleConn.send(msg);

        return true;

    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param messageValues プレースホルダに設定する文字列の配列
     * @param cause 警告ログを出力する原因となった例外
     */
    private void writeWarningLog(
        String messageId,
        String[] messageValues,
        Throwable cause
    ) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(cause);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param messageValues プレースホルダに設定する文字列の配列
     * @param cause システム異常ログを出力する原因となった例外
     */
    private void writeFatalErrorLog(
        String messageId,
        String[] messageValues,
        Throwable cause
    ) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(cause);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0069FC2 対応により追加。</p>
     * @param messageId メッセージ ID
     * @param messageValues プレースホルダに設定する文字列の配列
     */
    private void writeInformationLog(String messageId, String[] messageValues) {

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 初期情報取得開始要求をクリアするためのタスクです。</p>
     * <p>[詳 細] 最大終了待ち時間を過ぎてもまだ要求中マップから削除されない
     *            MURE/IMRE の IP アドレスに対応するエントリを全て削除します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
     *            全てのメソッドが複数のスレッドから並行して使用できるよう
     *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] CWK2-0004 SP 対応により追加。</p>
     * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2006/03/06 重井 真 初版
     */
    private final class ClearTask extends TimerTask {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: MureInitialLoadingManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private ClearTask() {
        }

        /**
         * <p>[概 要] 初期情報取得開始要求をクリアします。</p>
         * <p>[詳 細] 最大終了待ち時間を過ぎてもまだ要求中マップから
         *            削除されない MURE/IMRE の IP アドレスに対応する
         *            エントリを全て削除します。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void run() {

            boolean isDebug = MHH.isDebug();
            String eventName = "(ClearInitialLoading) ";

            if (isDebug) {
                MHH.debug(eventName + "初期情報取得要求クリア処理開始");
            }

            long now = System.currentTimeMillis();
            int newRequestableCount = 0;
            String nextIpAddress = null;

            //CWK2-0070FC2 修正行
            //WarningLogHelper logHelper = new WarningLogHelper();
            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setMessageId("LJ01031");
            String[] messageValues = new String[1];

            synchronized (lock) {
                if (!initialized) {
                    // タスク実行時点ですでに終了処理が実行されている場合は
                    // 何もせずに処理を終了する
                    return;
                }

                if (isDebug) {
                    MHH.debug(eventName
                        + "現在の要求中マップのエントリ数：" + executingMap.size()
                        + ", 現在の要求待ちキューのエントリ数：" + waitingQueue.size()
                    );
                }

                Iterator it = executingMap.keySet().iterator();

                // 要求中マップに現在登録されている全てのエントリについて
                // 削除対象かどうかチェックする
                while (it.hasNext()) {
                    String ipAddress = (String)it.next();
                    Date startTime = (Date)executingMap.get(ipAddress);
                    long passageTime = now - startTime.getTime();

                    // システム時間 - 開始時間で求めた時間が最大終了待ち時間以上なら
                    // 要求中マップからエントリを削除する
                    if (passageTime >= maxWaitTime) {
                        // 削除前に情報ログを出力する
                        messageValues[0] = ipAddress;
                        logHelper.setMessageValues(messageValues);
                        logHelper.writeLog();

                        it.remove();

                        if (isDebug) {
                            MHH.debug(eventName
                                + ipAddress + "を要求中マップから削除しました。"
                                + "要求中マップのエントリ数：" + executingMap.size()
                            );
                        }
                    }
                }

                // 最大同時実行数から要求中マップのエントリ数を減算して新規要求可能件数を求める
                newRequestableCount = concurrencyLevel - executingMap.size();

                // 現在の要求待ちキューのエントリ数を取得する
                int waitingCount = waitingQueue.size();

                // 新規要求可能件数の上限は要求待ちキューのエントリ数とする
                if (newRequestableCount > waitingCount) {
                    newRequestableCount = waitingCount;
                }

                // 新規要求可能件数がゼロ以下なら要求待ちキューからの
                // 取り出しは不要なので処理を終了する
                if (newRequestableCount <= 0) {
                    if (isDebug) {
                        MHH.debug("初期情報取得要求クリア処理終了(要求待ち解除無し)");
                    }
                    return;
                }

                nextIpAddress = (String)waitingQueue.removeFirst();

                if (isDebug) {
                    MHH.debug(eventName
                        + nextIpAddress + "を要求待ちキューから取得しました。"
                        + "要求待ちキューのエントリ数：" + waitingQueue.size()
                    );
                }
            }

            if (isDebug) {
                MHH.debug(eventName
                    + "最大" + newRequestableCount + "件の要求待ち解除を実行します"
                );
            }

            // 要求待ちとなっている MURE/IMRE へユニット初期情報要求電文を送信する
            startInitialLoadingRepeatedly(nextIpAddress, newRequestableCount, false);

            if (isDebug) {
                MHH.debug(eventName + "初期情報取得要求クリア処理終了(要求待ち解除有り)");
            }

        }

    }

}

/*
 * $Log: MureInitialLoadingManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
