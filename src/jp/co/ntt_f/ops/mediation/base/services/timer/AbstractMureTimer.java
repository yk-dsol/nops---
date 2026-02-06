package jp.co.ntt_f.ops.mediation.base.services.timer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.ConfigFileMonitor;
import jp.co.nttcom.parts.io.ConfigInformation;
import jp.co.nttcom.parts.io.ConfigManager;
import jp.co.nttcom.parts.io.IUpdateListener;
import jp.co.nttcom.parts.io.UpdateEvent;
import jp.co.nttcom.parts.string.ComwarePrimitiveCheckException;
import jp.co.nttcom.parts.string.PrimitiveChecker;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

/**
 * <p>[概 要] MURE/IMRE 管理タイマの骨格実装です。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>MURE/IMRE ヘルスチェック、および MURE/IMRE 非同期遅延解除で使用するタイマの
 *     骨格実装です。</li>
 * <li>タスクをスケジュールするために内部で java.util.Timer を使用します。</li>
 * <li>使用する java.util.Timer の個数については設定ファイルで指定可能です。
 *     複数の java.util.Timer が起動された場合、ラウンドロビン方式でタスクを
 *     java.util.Timer へスケジュールします。</li>
 * <li>設定ファイルの更新検知をサポートします。
 *     設定ファイルのタイムスタンプが更新された場合は設定ファイルを再ロードして、
 *     設定ファイルに記述された新しい設定値を使用します。</li>
 * </ol>
 * <p>[備 考] Parts のコンフィグレーションアクセス機能、およびタイマ制御機能を
 *            使用します。また、タイマ制御機能は具象クラスを初期化する時点で
 *            すでに初期化されていなければなりません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractMureTimer implements IUpdateListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMureTimer.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 起動タイマ数をコレクションから取得するためのキーです。
     */
    private static final String TIMER_COUNT = "MureTimer.TimerCount";

    /**
     * 遅延時間をコレクションから取得するためのキーです。
     */
    private static final String DELAY_TIME = "MureTimer.DelayTime";

    /**
     * 起動タイマ数の最小値です。
     */
    private static final int MIN_TIMER_COUNT = 1;

    /**
     * 起動タイマ数の最大値です。
     */
    private static final int MAX_TIMER_COUNT = Integer.MAX_VALUE;

    /**
     * 遅延時間の最小値です。
     */
    private static final int MIN_DELAY_TIME = 1;

    /**
     * 遅延時間の最大値です。
     */
    private static final int MAX_DELAY_TIME = Integer.MAX_VALUE;

    /**
     * プライベートロックです。
     */
    private final Object lock = new Object();

    /**
     * 初期化されているかどうかを示します。
     */
    private boolean initialized;

    /**
     * 起動タイマ数です。
     */
    private int timerCount;

    /**
     * 遅延時間です。
     */
    private long delayTime;

    /**
     * 具象クラス固有の設定値を格納したバリューオブジェクトです。
     */
    private IParticularParameters particularParams;

    /**
     * タスクをスケジュールするためのタイマです。
     */
    private List timers;

    /**
     * 次にタスクをスケジュールすべきタイマのインデックスです。
     */
    private int timerIndex;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractMureTimer() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>設定ファイルをロードします。</li>
     * <li>設定ファイルに記述された設定値の妥当性を検証します。</li>
     * <li>設定ファイルのタイムスタンプ更新監視を開始します。</li>
     * <li>設定値に記述された起動タイマ数だけのタイマを起動します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param fileName 設定ファイル名
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public final void initialize(String fileName) throws ComwareAppInitFinException {

        synchronized (lock) {
            // すでに初期化されている場合はエラーとする
            if (initialized) {
                throw new ComwareAppInitFinException("already initialized");
            }

            Map configMap = null;

            try {
                // 設定ファイルをロードする
                configMap = loadConfig(fileName);

                // このクラスで使用する設定値の妥当性を検証する
                validateCommonParameters(configMap, MIN_TIMER_COUNT);

                // 具象クラス固有の設定値の妥当性を検証する
                validateParticularParameters(configMap);

                // 設定ファイルのタイムスタンプ更新監視を開始する
                ConfigFileMonitor.subscribe(this, fileName);
            } catch (ComwareConfigAccessException accessEx) {
                throw new ComwareAppInitFinException(accessEx, accessEx.getMessage());
            } catch (ComwarePrimitiveCheckException checkEx) {
                throw new ComwareAppInitFinException(checkEx, checkEx.getMessage());
            }

            // 起動タイマ数を数値に変換する
            timerCount = Integer.parseInt((String)configMap.get(TIMER_COUNT));

            // 遅延時間を数値に変換すると同時に秒→ミリ秒の単位も変換する
            delayTime = Long.parseLong((String)configMap.get(DELAY_TIME)) * 1000L;

            // 具象クラス固有の設定値を格納したバリューオブジェクトを生成する
            particularParams = createParticularParameters(configMap);

            timers = new ArrayList();

            // 起動タイマ数で指定された個数のタイマを起動する
            for (int i = 0; i < timerCount; i++) {
                timers.add(new Timer());
            }

            timerIndex = 0;
            initialized = true;
        }

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>設定ファイルのタイムスタンプ更新監視を終了します。</li>
     * <li>現在起動しているタイマを全て終了します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public final void terminate() throws ComwareAppInitFinException {

        Timer[] oldTimers = null;

        synchronized (lock) {
            // すでに終了処理が実行されている場合はエラーとする
            if (!initialized) {
                throw new ComwareAppInitFinException("already terminated");
            }

            oldTimers = (Timer[])timers.toArray(new Timer[0]);

            // インスタンスフィールドの内容をクリアする
            initialized = false;
            timerCount = 0;
            delayTime = 0L;
            particularParams = null;
            timers.clear();
            timers = null;
            timerIndex = 0;
        }

        try {
            // 設定ファイルのタイムスタンプ更新監視を終了する
            ConfigFileMonitor.unsubscribe(this);
        } catch (ComwareConfigAccessException accessEx) {
            throw new ComwareAppInitFinException(accessEx, accessEx.getMessage());
        } finally {
            // 現在起動している全てのタイマを終了する
            for (int i = 0; i < oldTimers.length; i++) {
                oldTimers[i].cancel();
            }
        }

    }

    /**
     * <p>[概 要] 具象クラス固有の設定値を格納したバリューオブジェクトを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 具象クラス固有の設定値を格納したバリューオブジェクト
     * @throws IllegalStateException まだ初期処理が実行されていない場合
     */
    public final IParticularParameters getParticularParameters() {

        synchronized (lock) {
            if (!initialized) {
                throw new IllegalStateException("already terminated");
            }

            return particularParams;
        }

    }

    /**
     * <p>[概 要] 設定ファイルの更新通知を受け取ります。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>設定ファイルのタイムスタンプが更新されたことをコンフィグレーションアクセス機能が
     *     検知した場合に実行されるメソッドです。</li>
     * <li>設定ファイルを再ロードし、現在の設定値を全て新しい設定値に置き換えます。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param event イベント
     */
    public void configUpdated(UpdateEvent event) {

        String fileName = event.getFilename();

        synchronized (lock) {
            Map configMap = null;

            try {
                // 設定ファイルをロードする
                configMap = loadConfig(fileName);

                // このクラスで使用する設定値の妥当性を検証する
                validateCommonParameters(configMap, timerCount);

                // 具象クラス固有の設定値の妥当性を検証する
                validateParticularParameters(configMap);
            } catch (ComwareConfigAccessException accessEx) {
                // 設定ファイルをロードできない場合は警告ログを出力して処理を終了する
                writeWarningLog(fileName, accessEx);
                return;
            } catch (ComwarePrimitiveCheckException checkEx) {
                // 不正な設定値を検出した場合は警告ログを出力して処理を終了する
                writeWarningLog(fileName, checkEx);
                return;
            }

            // 起動タイマ数を数値に変換する
            int newTimerCount = Integer.parseInt((String)configMap.get(TIMER_COUNT));

            // 遅延時間を数値に変換すると同時に秒→ミリ秒の単位も変換する
            delayTime = Long.parseLong((String)configMap.get(DELAY_TIME)) * 1000L;

            // 具象クラス固有の設定値を格納したバリューオブジェクトを生成する
            particularParams = createParticularParameters(configMap);

            int addCount = newTimerCount - timerCount;

            // 起動タイマ数が増加した場合はその差分だけ新しいタイマを起動する
            for (int i = 0; i < addCount; i++) {
                timers.add(new Timer());
            }

            timerCount = newTimerCount;
        }

    }

    /**
     * <p>[概 要] 指定したタスクが実行されるようスケジュールします。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>現在起動しているタイマにタスクをスケジュールします。</li>
     * <li>起動しているタイマが複数存在する場合はラウンドロビン方式で
     *     スケジュール先のタイマを決定します。</li>
     * <li>遅延時間については設定ファイルに記述された遅延時間とします。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param task スケジュールされるタスク
     * @throws IllegalStateException まだ初期処理が実行されていない場合
     */
    protected final void scheduleTask(TimerTask task) {
        scheduleTask(task, Long.MIN_VALUE);
    }

    /**
     * <p>[概 要] 指定した遅延のあとに、指定したタスクが実行されるようスケジュールします。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>現在起動しているタイマにタスクをスケジュールします。</li>
     * <li>起動しているタイマが複数存在する場合はラウンドロビン方式で
     *     スケジュール先のタイマを決定します。</li>
     * <li>遅延時間については Long.MIN_VALUE が指定された場合には設定ファイルに
     *     記述された遅延時間を使用します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param task スケジュールされるタスク
     * @param delay タスクが実行される前のミリ秒単位の遅延
     * @throws IllegalStateException まだ初期処理が実行されていない場合
     */
    protected final void scheduleTask(TimerTask task, long delay) {

        Timer timer = null;
        long realDelay = 0L;

        synchronized (lock) {
            if (!initialized) {
                throw new IllegalStateException("already terminated");
            }

            // ラウンドロビン方式でスケジュール先のタイマを決定する
            timer = (Timer)timers.get(timerIndex);
            timerIndex++;

            if (timerIndex >= timerCount) {
                timerIndex = 0;
            }

            // 遅延時間に Long.MIN_VALUE が指定された場合はインスタンスフィールドに
            // 設定されている遅延時間を使用する
            realDelay = (delay == Long.MIN_VALUE) ? delayTime : delay;
        }

        // スケジュール先となるタイマへタスクをスケジュールする
        timer.schedule(task, realDelay);

    }

    /**
     * <p>[概 要] 具象クラス固有の設定値の妥当性を検証します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 引数に指定されたマップの内容を変更することはできません。</p>
     * @param configMap 設定値を格納したマップ
     * @throws ComwarePrimitiveCheckException 不正な設定値を検出した場合
     */
    protected abstract void validateParticularParameters(Map configMap)
        throws ComwarePrimitiveCheckException;

    /**
     * <p>[概 要] 具象クラス固有の設定値を格納したバリューオブジェクトを生成します。</p>
     * <p>[詳 細] 引数に指定されたマップの内容から具象クラス固有の設定値を
     *            格納したバリューオブジェクトを生成します。</p>
     * <p>[備 考] 引数に指定されたマップの内容を変更することはできません。</p>
     * @param configMap 設定値を格納したマップ
     * @return 具象クラス固有の設定値を格納したバリューオブジェクト
     */
    protected abstract IParticularParameters createParticularParameters(
        Map configMap
    );

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 具象クラスに付与された実行機能名を返すよう実装して下さい。</p>
     * @return 実行機能名
     */
    protected abstract String getFunctionName();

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
     * <li>起動タイマ数</li>
     * <ul>
     * <li>数値であること</li>
     * <li>値が最小値 ～ 2^31 - 1であること。</li>
     * </ul>
     * <li>遅延時間</li>
     * <ul>
     * <li>数値であること</li>
     * <li>値が 1 ～ 2^31 - 1 であること。</li>
     * </ul>
     * </ol>
     * <p>[備 考] 最小値については設定ファイルの初回ロード時は 1 となり、
     *            二回目以降のロード時は現在起動している java.util.Timer の
     *            個数となります。</p>
     * @param configMap 設定値を格納したマップ
     * @param minTimerCount 起動タイマ数の最小値
     * @throws ComwarePrimitiveCheckException 不正な設定値を検出した場合
     */
    private void validateCommonParameters(Map configMap, int minTimerCount)
        throws ComwarePrimitiveCheckException
    {

        // 起動タイマ数の妥当性を検証する
        PrimitiveChecker.checkInteger(
            (String)configMap.get(TIMER_COUNT), minTimerCount, MAX_TIMER_COUNT);

        // 遅延時間の妥当性を検証する
        PrimitiveChecker.checkInteger(
            (String)configMap.get(DELAY_TIME), MIN_DELAY_TIME, MAX_DELAY_TIME);

    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fileName 設定ファイル名
     * @param t 警告ログを出力する原因となった例外
     */
    private void writeWarningLog(String fileName, Throwable t) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId("LJ01029");
        logHelper.setMessageValues(new String[] {fileName});
        logHelper.setException(t);
        logHelper.writeLog();

    }

}

/*
 * $Log: AbstractMureTimer.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
