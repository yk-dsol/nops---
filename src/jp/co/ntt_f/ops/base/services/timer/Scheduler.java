package jp.co.ntt_f.ops.base.services.timer;

import java.io.Serializable;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

import EDU.oswego.cs.dl.util.concurrent.ConcurrentHashMap;

import jp.co.nttcom.parts.io.MessageHandlingHelper;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.timer.persistence.TaskManageBO;
import jp.co.ntt_f.ops.base.services.timer.persistence.TaskPersistenceUtil;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// III-V1-5-1 追加開始
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
// III-V1-5-1 追加終了

/**
 * <p>[概 要] タイマ管理機能が内部で使用するスケジューラです。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>スケジューラには将来実行されるタスクと、そのタスクを実行するための
 *     スケジュール情報のセットを登録します。</li>
 * <li>スケジューラは登録されたスケジュール情報をもとに、タスクのスケジュールを
 *     行います。スケジュールの回数についてはスケジュール情報から取得します。</li>
 * <li>スケジュールされたタスクが永続化可能な場合、タスクの状態が変化した時点で
 *     現在のタスクとスケジュール情報をデータベースへ保存します。</li>
 * </ol>
 * <p>[備 考] (以下を参照)</p>
 * <ol type="1">
 * <li>このクラスでは、タスクをスケジュールするために内部で java.util.Timer
 *     (これ以降タイマ) を使用します。</li>
 * <li>1 つのタイマで全てのタスクをスケジュールすると、同じタスク実行時間となる
 *     タスクが集中した場合にタスク実行時間の遅延が大きくなるため、複数のタイマを
 *     用いたスケジューリングの分散をサポートします。なお、あらかじめ用意する
 *     タイマの個数に関しては動作パラメータで指定可能とします。</li>
 * <li>タイマが複数存在する場合、ラウンドロビン方式で個々のタイマへタスクを
 *     スケジュールします。</li>
 * </ol>
 * <p>[同 期] 条件付きスレッドセーフ - (以下を参照)</p>
 * <p>タイマ管理機能によってスケジューラのライフサイクルが適切に管理されている
 *    場合のみ、以下の処理がスレッドセーフに実行されます。</p>
 * <ol type="1">
 * <li>スケジュールされたタスクの状態変化</li>
 * <li>スケジューリングの分散</li>
 * </ol>
 * <p>スケジューラを初期化してタスクのスケジュールを開始した後に、再度同じ
 *    スケジューラを初期化するといったようなスケジューラのライフサイクルが
 *    適切に管理されていない場合には、スケジューラの内部状態は保証されない点に
 *    注意して下さい。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] CWK2-0031MA 対応。<br>
 *            2017/04/28 III-V1-5-1 変更。<br>
 *            2017/09/06 CWIII-0055 SIバグ修正。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 重井 真
 * @author 2006/08/10 重井 真 CWK2-0031MA 故障対応
 * @author 2017/04/28 陳 ろ III-V1-5-1 変更
 * @author 2017/09/06 陳 ろ CWIII-0055 SIバグ修正
 */
final class Scheduler {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * タスク ID を採番するための順序疑似列名です。
     */
    private static final String SEQ_NAME = "A_TASK_ID_SEQ";

    /**
     * タスク ID の桁数です。
     */
    private static final int PRECISION = 16;

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TimerService.class);

    /**
     * プライベートロックです。
     */
    private final Object lock = new Object();

    /**
     * スケジューラの動作パラメータです。
     */
    private final SchedulerParameters params;

    /**
     * タスクをスケジュールするためのタイマです。
     */
    private final List timers = new ArrayList();

    /**
     * 次にタスクをスケジュールすべきタイマのインデックスです。
     */
    private int timerIndex = 0;

    /**
     * タスク ID とタスクのマッピングを保持します。
     */
    private final Map taskMap = new ConcurrentHashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からのインスタンス生成を禁止します。</p>
     * @param newParams このスケジューラの動作パラメータ
     */
    Scheduler(SchedulerParameters newParams) {
        params = newParams;
    }

    /**
     * <p>[概 要] このスケジューラを開始します。</p>
     * <p>[詳 細] タスクをスケジュールするためのタイマを起動します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void initialize() {

        synchronized (lock) {
            int concurrencyLevel = params.getConcurrencyLevel();

            // 動作パラメータに指定された個数のタイマを起動する
            for (int i = 0; i < concurrencyLevel; i++) {
                Timer newTimer = new Timer();
                timers.add(newTimer);

                if (MHH.isDebug()) {
                    MHH.debug("Timer(" + params.getHostName()
                        + "#" + String.valueOf(i + 1) + ") was started");
                }
            }

            timerIndex = 0;
        }

        // スケジューラを起動したことを示すログを出力する
        writeInformationLog("LJ04001", new String[] {params.getHostName()});

    }

    /**
     * <p>[概 要] このスケジューラを終了します。</p>
     * <p>[詳 細] 現在起動している全てのタイマを停止し、内部状態をクリーンアップします。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void terminate() {

        synchronized (lock) {
            int concurrencyLevel = params.getConcurrencyLevel();

            // 現在起動している全てのタイマを停止する
            for (int i = 0; i < concurrencyLevel; i++) {
                Timer timer = (Timer)timers.get(i);
                timer.cancel();

                if (MHH.isDebug()) {
                    MHH.debug("Timer(" + params.getHostName()
                        + "#" + String.valueOf(i + 1) + ") was stopped");
                }
            }

            timers.clear();
            timerIndex = 0;
        }

        // タスク ID とタスクのマッピングをクリアする
        taskMap.clear();

        // スケジューラを停止したことを示すログを出力する
        writeInformationLog("LJ04002", new String[] {params.getHostName()});

    }

    /**
     * <p>[概 要] 永続化されたタスクをロードし、再スケジュールします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws TimerServiceException 永続化されたタスクのロードに失敗した場合
     */
    void loadTasks() throws TimerServiceException {

        // タスク管理に登録されているタスクとスケジュール情報をロードする
        List list = TaskPersistenceUtil.loadTaskManage(
            params.getOpcSbtCd(), params.getIpAddress(), params.getServerSbt());

        int size = list.size();

        // ロードしたタスクをタイマにスケジュールする
        for (int i = 0; i < size; i++) {
            TaskManageBO bo = (TaskManageBO)list.get(i);

            AbstractSchedulerTask schedulerTask = bo.getSchedulerTask();
            IScheduleIterator scheduleIterator = bo.getScheduleIterator();

            // 永続化されたままであるということは、内部の Timer で次回タスク実行
            // 時間の到来待ちであったことになる。このため、ロードしたタスクの
            // 初回実行時間については、次回ではなく今回のタスク実行時間とする
            Date time = scheduleIterator.current();

            // 内部の Timer に登録する TimerTask を生成する
            TimerTask newTimerTask
                = new SchedulerTimerTask(schedulerTask, scheduleIterator);

            // タスクのフィールドを更新する
            synchronized (schedulerTask.lock) {
                schedulerTask.timerTask = newTimerTask;
            }

            // 内部の Timer へ TimerTask をスケジュールする
            scheduleTimerTask(newTimerTask, time);

            // キャンセルや再スケジュールに備えてタスク ID とタスクの
            // マッピングを内部に保存する
            taskMap.put(schedulerTask.getTaskId(), schedulerTask);
        }

        NumberFormat formatter = new DecimalFormat("#,##0");
        String loadCount = formatter.format(size);

        // タスクのロードが完了したことを示すログを出力する
        writeInformationLog("LJ04003", new String[] {params.getHostName(), loadCount});

    }

    /**
     * <p>[概 要] このスケジューラに関連付けられているサーバの IP アドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このスケジューラに関連付けられているサーバの IP アドレス
     */
    String getIpAddress() {
        return params.getIpAddress();
    }

    /**
     * <p>[概 要] タスクをスケジュールします。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>指定されたタスクとスケジュール情報をスケジューラに登録します。</li>
     * <li>指定されたタスクを識別するためのタスク ID を採番します。</li>
     * <li>タスクが永続化可能な場合、指定されたタスクとスケジュール情報を
     *     データベースへ保存します。</li>
     * </ol>
     * <p>[備 考] タスクが永続化可能な場合、スケジュール情報も永続化可能でなければ
     *            なりません。このルールに違反した場合、IllegalArgumentException が
     *            スローされます。</p>
     * @param schedulerTask タスク
     * @param scheduleIterator スケジュール情報
     * @param conn データベースコネクション
     * @return タスク ID
     * @throws IllegalArgumentException 不正な引数が指定された場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    String schedule(
        AbstractSchedulerTask schedulerTask,
        IScheduleIterator scheduleIterator,
        DBConnection conn
    )   throws SQLException
    {

        if (schedulerTask == null) {
            throw new IllegalArgumentException("Null scheduler task");
        }

        if (scheduleIterator == null) {
            throw new IllegalArgumentException("Null schedule iterator");
        }

        if (conn == null) {
            throw new IllegalArgumentException("Null DB connection");
        }

        Date time = scheduleIterator.next();

        if (time == null) {
            throw new IllegalArgumentException("Could not get the 1st execution time");
        }

        String newTaskId = null;
        TimerTask newTimerTask = null;

        synchronized (schedulerTask.lock) {
            // タスクが永続化可能であると設定されている場合は、タスクと
            // スケジュール情報について本当に永続化可能かどうか確認する
            if (schedulerTask.persistable) {
                if (!(schedulerTask instanceof Serializable)) {
                    throw new IllegalArgumentException(
                        "Scheduler task must be serializable");
                }

                if (!(scheduleIterator instanceof Serializable)) {
                    throw new IllegalArgumentException(
                        "Schedule iterator must be serializable");
                }
            }

            // スケジュール済み、またはキャンセル済みのタスクかどうかチェックする
            if (schedulerTask.state != AbstractSchedulerTask.VIRGIN) {
                throw new IllegalStateException(
                    "Scheduler task already scheduled or cancelled");
            }

            // タスク ID を採番する
            newTaskId = OracleSequenceGenerator.nextStringValue(conn, SEQ_NAME, PRECISION);

            String ipAddress = params.getIpAddress();
            String serverSbt = params.getServerSbt();

            // 永続化する前に永続化対象フィールドの内容を更新する
            schedulerTask.state = AbstractSchedulerTask.SCHEDULED;
            schedulerTask.taskId = newTaskId;

            // タスクが永続化可能である場合は、タスクとスケジュール情報を
            // タスク管理へ登録する
            if (schedulerTask.persistable) {
                TaskPersistenceUtil.insertTaskManage(conn, newTaskId,
                    ipAddress, serverSbt, schedulerTask, scheduleIterator);
            }

            // 内部の Timer に登録するための TimerTask を生成する
            newTimerTask = new SchedulerTimerTask(schedulerTask, scheduleIterator);

            schedulerTask.timerTask = newTimerTask;
        }

        // 内部の Timer へ TimerTask をスケジュールする
        scheduleTimerTask(newTimerTask, time);

        // キャンセルや再スケジュールに備えてタスク ID とタスクの
        // マッピングを内部に保存する
        taskMap.put(newTaskId, schedulerTask);

        return newTaskId;

    }

    /**
     * <p>[概 要] タスクがスケジュールされているかどうかを返します。</p>
     * <p>[詳 細] 指定されたタスク ID に該当するタスクがこのスケジューラに
     *            スケジュールされているかどうかを返します。</p>
     * <p>[備 考] このメソッドはタスクの現在の状態については関知しません。
     *            あくまでスケジュールされているかどうかだけを返します。</p>
     * @param taskId タスク ID
     * @return タスクがスケジュールされていれば true、そうでなければ false
     */
    boolean contains(String taskId) {
        return taskMap.containsKey(taskId);
    }

    /**
     * <p>[概 要] タスクをキャンセルします。</p>
     * <p>[詳 細] タスク ID に該当するタスクをキャンセルします。</p>
     * <p>[備 考] 永続化可能なタスクをこのメソッドでキャンセルすることはできません。
     *            このルールに違反した場合、UnsupportedOperationException が
     *            スローされます。</p>
     * @param taskId タスク ID
     * @return このタスクがすでにスケジュールされていた場合は true、そうでなければ false
     * @throws UnsupportedOperationException 永続化可能なタスクをこのメソッドで
     *         キャンセルしようとした場合
     */
    boolean cancel(
        String taskId
    ) {

        try {
            return cancelTask(taskId, true, null);
        } catch (SQLException sqlEx) {
            // 永続化は絶対に行われないので実際にはこの例外をキャッチする
            // ことはない点に注意(コンパイラ向けのコードである)
            throw new Error("Catched unknown SQLException", sqlEx);
        }

    }

    /**
     * <p>[概 要] タスクをキャンセルします。</p>
     * <p>[詳 細] タスク ID に該当するタスクをキャンセルします。</p>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>タスク ID に該当するタスクが永続化可能な場合、タスクをキャンセルした後、
     *     永続化されているタスクとスケジュール情報をデータベースから削除します。</li>
     * <li>タスク ID に該当するタスクが永続化可能でない場合、タスクのキャンセルのみ
     *     行います。</li>
     * </ol>
     * @param taskId タスク ID
     * @param conn データベースコネクション
     * @return このタスクがすでにスケジュールされていた場合は true、そうでなければ false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    boolean cancel(
        String taskId,
        DBConnection conn
    ) throws SQLException {

        if (conn == null) {
            throw new IllegalArgumentException("Null DB connection");
        }

        return cancelTask(taskId, false, conn);

    }

    /**
     * <p>[概 要] タスクを再スケジュールします。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>タスク ID に該当するタスクをいったんキャンセルします。
     *     これはスケジューラが java.util.Timer に依存しているためです。</li>
     * <li>キャンセルしたタスクのコピーを作成します。新しいタスクのコピーは
     *     タスクの状態が初期化されるため、スケジュール可能な状態となります。</li>
     * <li>新しいタスクのコピーと新しいスケジュール情報を java.util.Timer へ
     *     スケジュールします。</li>
     * </ol>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>すでにキャンセルされているタスクを再スケジュールすることはできません。</li>
     * <li>タスク ID に該当するタスクが永続化可能な場合、このメソッドで再スケジュール
     *     することはできません。
     *     このルールに違反した場合、UnsupportedOperationException がスローされます。</li>
     * </ol>
     * @param taskId タスク ID
     * @param scheduleIterator 新しいスケジュール情報
     * @return タスクが再スケジュールされた場合は true、そうでなければ false
     * @throws UnsupportedOperationException 永続化可能なタスクをこのメソッドで
     *         再スケジュールしようとした場合
     */
    boolean reschedule(
        String taskId,
        IScheduleIterator scheduleIterator
    ) {

        try {
            return rescheduleTask(taskId, scheduleIterator, true, null);
        } catch (SQLException sqlEx) {
            // 永続化は絶対に行われないので実際にはこの例外をキャッチする
            // ことはない点に注意(コンパイラ向けのコードである)
            throw new Error("Catched unknown SQLException", sqlEx);
        }

    }

    /**
     * <p>[概 要] タスクを再スケジュールします。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>タスク ID に該当するタスクをいったんキャンセルします。
     *     これはスケジューラが java.util.Timer に依存しているためです。</li>
     * <li>キャンセルしたタスクのコピーを作成します。新しいタスクのコピーは
     *     タスクの状態が初期化されるため、スケジュール可能な状態となります。</li>
     * <li>新しいタスクのコピーと新しいスケジュール情報を java.util.Timer へ
     *     スケジュールします。</li>
     * <li>タスク ID に該当するタスクが永続化可能な場合、新しいタスクのコピーと
     *     新しいスケジュール情報でデータベースを更新します。</li>
     * </ol>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>すでにキャンセルされているタスクを再スケジュールすることはできません。</li>
     * <li>タスク ID に該当するタスクが永続化可能な場合、新しいスケジュール情報も
     *     永続化可能でなければなりません。
     *     このルールに違反した場合、IllegalArgumentException がスローされます。</li>
     * <li>タスク ID に該当するタスクが永続化可能でない場合は、タスクの再スケジュール
     *     のみ行います。</li>
     * </ol>
     * @param taskId タスク ID
     * @param scheduleIterator 新しいスケジュール情報
     * @param conn データベースコネクション
     * @return タスクが再スケジュールされた場合は true、そうでなければ false
     * @throws IllegalArgumentException 不正な引数が指定された場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    boolean reschedule(
        String taskId,
        IScheduleIterator scheduleIterator,
        DBConnection conn
    )   throws SQLException
    {

        if (conn == null) {
            throw new IllegalArgumentException("Null DB connection");
        }

        return rescheduleTask(taskId, scheduleIterator, false, conn);

    }

    /**
     * <p>[概 要] タスクをタイマへ登録します。</p>
     * <p>[詳 細] 指定されたタスクをあらかじめこのクラスで起動したタイマへ登録します。
     *            複数のタイマが起動されている場合はラウンドロビン形式でタスクを
     *            登録するタイマを決定します。</p>
     * <p>[備 考] スケジューラがまだ初期化されていないか、またはすでに終了しているために
     *            タイマが起動されていない場合は例外をスローします。</p>
     * @param timerTask タイマへ登録するタスク
     * @param time タスク実行時間
     * @throws IllegalStateException タイマが起動されていない場合
     */
    private void scheduleTimerTask(TimerTask timerTask, Date time) {

        Timer timer = null;

        synchronized (lock) {
            int size = timers.size();

            // タイマが起動されていない場合は例外をスローする
            if (size == 0) {
                throw new IllegalStateException(
                    "Internal timers had not been started");
            }

            // 今回タスクをスケジュールするタイマを取得する
            timer = (Timer)timers.get(timerIndex);

            // 次回タスクをスケジュールするタイマを決定する
            if (timerIndex >= (size - 1)) {
                // 今回タスクをスケジュールするタイマが最後のタイマなら、
                // 次回タスクをスケジュールするタイマは先頭のタイマとなる
                timerIndex = 0;
            } else {
                // 今回タスクをスケジュールするタイマが最後のタイマでないなら、
                // 次回タスクをスケジュールするタイマは次のタイマとなる
                timerIndex++;
            }
        }

        timer.schedule(timerTask, time);

    }

    /**
     * <p>[概 要] タスクをキャンセルします。</p>
     * <p>[詳 細] cancel メソッドの実装です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param taskId タスク ID
     * @param omitsPersistence 永続化を省略する場合は true、そうでなければ false
     * @param conn データベースコネクション
     * @return このタスクがすでにスケジュールされていた場合は true、そうでなければ false
     * @throws IllegalArgumentException 不正な引数を指定した場合
     * @throws UnsupportedOperationException キャンセルに伴う永続化を省略しようとしたが、
     *         タスクが永続化可能であった場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean cancelTask(
        String taskId,
        boolean omitsPersistence,
        DBConnection conn
    )   throws SQLException
    {

        if ((taskId == null) || (taskId.length() == 0)) {
            throw new IllegalArgumentException("Task ID is null or empty");
        }

        // マップからタスク ID にマッピングされたタスクを取得する。
        // なお、この時点で他のスレッドからのキャンセルや再スケジュールを
        // 無効にするためにタスク ID とタスクのマッピングも削除する
        AbstractSchedulerTask schedulerTask
            = (AbstractSchedulerTask)taskMap.remove(taskId);

        // 以下に該当する場合はタスクを取得できないので処理を中止する
        // 1. タスクがスケジュールされていない
        // 2. スケジュールされたタスクがすでにキャンセルされている
        // 3. スケジュールされたタスクを別のスレッドでキャンセルしている
        // 4. スケジュールされたタスクを別のスレッドで再スケジュールしている
        if (schedulerTask == null) {
            return false;
        }

        // データベースコネクションを引数に持たない cancel メソッドで
        // 永続化可能なタスクをキャンセルしようとした場合はルール違反とする
        if (omitsPersistence && schedulerTask.isPersistable()) {
            // 例外をスローする前にタスク ID とタスクのマッピングを復元する
            taskMap.put(taskId, schedulerTask);

            throw new UnsupportedOperationException(
                "Persistable task can not be cancelled by this method");
        }

        // タスクをキャンセルする
        schedulerTask.cancel();

        // タスクが永続化可能である場合は、タスク管理に登録したタスクと
        // スケジュール情報を削除する
        if (schedulerTask.isPersistable()) {
            TaskPersistenceUtil.deleteTaskManage(conn, taskId);
        }

        return true;

    }

    /**
     * <p>[概 要] タスクを再スケジュールします。</p>
     * <p>[詳 細] reschedule メソッドの実装です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param taskId タスク ID
     * @param scheduleIterator 新しいスケジュール情報
     * @param omitsPersistence 永続化を省略する場合は true、そうでなければ false
     * @param conn データベースコネクション
     * @return タスクが再スケジュールされた場合は true、そうでなければ false
     * @throws IllegalArgumentException 不正な引数を指定した場合
     * @throws UnsupportedOperationException 再スケジュールに伴う永続化を省略しようと
     *         したが、タスクが永続化可能であった場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean rescheduleTask(
        String taskId,
        IScheduleIterator scheduleIterator,
        boolean omitsPersistence,
        DBConnection conn
    )   throws SQLException
    {

        if ((taskId == null) || (taskId.length() == 0)) {
            throw new IllegalArgumentException("Task ID is null or empty");
        }

        if (scheduleIterator == null) {
            throw new IllegalArgumentException("Null schedule iterator");
        }

        Date time = scheduleIterator.next();

        if (time == null) {
            throw new IllegalArgumentException("Could not get the 1st execution time");
        }

        // マップからタスク ID にマッピングされたタスクを取得する。
        // なお、この時点で他のスレッドからのキャンセルや再スケジュールを
        // 無効にするためにタスク ID とタスクのマッピングも削除する
        AbstractSchedulerTask schedulerTask
            = (AbstractSchedulerTask)taskMap.remove(taskId);

        // 以下に該当する場合はタスクを取得できないので処理を中止する
        // 1. タスクがスケジュールされていない
        // 2. スケジュールされたタスクがすでにキャンセルされている
        // 3. スケジュールされたタスクを別のスレッドでキャンセルしている
        // 4. スケジュールされたタスクを別のスレッドで再スケジュールしている
        if (schedulerTask == null) {
            return false;
        }

        if (schedulerTask.isPersistable()) {
            if (omitsPersistence) {
                // 例外をスローする前にタスク ID とタスクのマッピングを復元する
                taskMap.put(taskId, schedulerTask);

                // データベースコネクションを引数に持たない reschedule メソッドで
                // 永続化可能なタスクを再スケジュールしようとした場合はルール違反となる
                throw new UnsupportedOperationException(
                    "Persistable task can not be rescheduled by this method");
            } else {
                // タスクが永続化可能な場合に、スケジュール情報が永続化可能で
                // ない場合はルール違反とする
                if (!(scheduleIterator instanceof Serializable)) {
                    // 例外をスローする前にタスク ID とタスクのマッピングを復元する
                    taskMap.put(taskId, schedulerTask);

                    throw new IllegalArgumentException(
                        "Schedule iterator must be serializable");
                }
            }
        }

        // 現在、スケジュールされているタスクをキャンセルする
        schedulerTask.cancel();

        // タスクのコピーを生成する
        AbstractSchedulerTask newSchedulerTask
            = (AbstractSchedulerTask)schedulerTask.clone();

        // タスクが永続化可能である場合は、タスク管理に登録されているタスクと
        // スケジュール情報を更新する
        if (newSchedulerTask.isPersistable()) {
            TaskPersistenceUtil.updateTaskManage(
                conn, taskId, newSchedulerTask, scheduleIterator);
        }

        // 内部の Timer に登録する TimerTask を生成する
        newSchedulerTask.timerTask
            = new SchedulerTimerTask(newSchedulerTask, scheduleIterator);

        // 内部の Timer へ TimerTask をスケジュールする
        scheduleTimerTask(newSchedulerTask.timerTask, time);

        // タスク ID とタスクのマッピングについても更新する
        taskMap.put(taskId, newSchedulerTask);

        return true;

    }

    /**
     * <p>[概 要] タスクを再スケジュールします。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>このメソッドは内部で生成する TimerTask からのみ呼び出されます。</li>
     * <li>スケジュール情報から次のタスク実行時間を取得します。</li>
     * <li>次のタスク実行時間を取得できた場合は、そのタスク実行時間にタスクが
     *     実行されるよう Timer へタスクを再登録します。</li>
     * <li>次のタスク実行時間を取得できなかった場合は、タスクをキャンセルして
     *     そのタスクが二度とスケジュールされないようにします。</li>
     * <li>タスクを再登録した場合は、データベースに保存されているタスクと
     *     スケジュール情報を現在の内容で更新します。</li>
     * <li>タスクをキャンセルした場合は、データベースに保存されているタスクと
     *     スケジュール情報を削除します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param schedulerTask タスク
     * @param scheduleIterator スケジュール情報
     */
    private void rescheduleByTimerTask(
        AbstractSchedulerTask schedulerTask,
        IScheduleIterator scheduleIterator
    ) {

        Date time = scheduleIterator.next();

        if (time == null) {
            String taskId = schedulerTask.getTaskId();

            // キャンセルするのでタスク ID とタスクのマッピングを削除する
            taskMap.remove(taskId);

            // これ以上タスクを実行できないようにタスクをキャンセルする
            schedulerTask.cancel();

            if (schedulerTask.isPersistable()) {
                // タスクが永続化可能である場合は、タスク管理に登録されている
                // タスクとスケジュール情報を削除する
                TaskPersistenceUtil.deleteTaskManage(params.getOpcSbtCd(), taskId);
            }
        } else {
            if (schedulerTask.isPersistable()) {
                // タスクが永続化可能である場合は、タスク管理に登録されている
                // タスクとスケジュール情報を更新する
                TaskPersistenceUtil.updateTaskManage(params.getOpcSbtCd(),
                    schedulerTask.getTaskId(), schedulerTask, scheduleIterator);
            }

            // 内部の Timer に登録する TimerTask を生成する
            TimerTask newTimerTask
                = new SchedulerTimerTask(schedulerTask, scheduleIterator);

            // タスクのフィールドを更新する
            synchronized (schedulerTask.lock) {
                schedulerTask.timerTask = newTimerTask;
            }

            // 内部の Timer へ TimerTask をスケジュールする
            scheduleTimerTask(newTimerTask, time);
        }

    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する値の配列
     */
    private void writeInformationLog(String messageId, String[] messageValues) {

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(TimerService.FUNCTION_NAME);
        logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] java.util.Timer に登録するタスクです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
     *            全てのメソッドが複数のスレッドから並行して使用できるよう
     *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
     * <p>[環 境] JavaSE8</p>
     * <p>[履 歴] 2017/04/28 III-V1-5-1 変更。<br>
     *            2017/09/06 CWIII-0055 SIバグ修正。</p>
     * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 重井 真
     * @author 2017/04/28 陳 ろ III-V1-5-1 変更
     * @author 2017/09/06 陳 ろ CWIII-0055 SIバグ修正
     */
    private final class SchedulerTimerTask extends TimerTask {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id$";
        
        // III-V1-5-1 追加行
        /**
         * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
         */
        private static final String RELEASE_ERROR = "LZ00110";

        /**
         * スケジューラに登録されたタスクです。
         */
        private AbstractSchedulerTask schedulerTask;

        /**
         * スケジューラに登録されたスケジュール情報です。
         */
        private IScheduleIterator scheduleIterator;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSchedulerTask スケジューラに登録されたタスク
         * @param newScheduleIterator スケジューラに登録されたスケジュール情報
         */
        private SchedulerTimerTask(
            AbstractSchedulerTask newSchedulerTask,
            IScheduleIterator newScheduleIterator
        ) {
            schedulerTask = newSchedulerTask;
            scheduleIterator = newScheduleIterator;
        }

        /**
         * <p>[概 要] このタスクによって実行されるアクションです。</p>
         * <p>[詳 細] スケジューラに登録されたタスクのアクションの実行をスレッド
         *            プールに委譲し、再スケジュールを行います。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void run() {
            // III-V1-5-1 追加開始
            DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
            // スケジューラの動作パラメータから東西ＯＰＣ識別ＣＤを取得
            int opcSbtCd = params.getOpcSbtCd();
            DBConnection conn = null;

            // CWIII-0055 SI 削除開始
            //try {
                //// 東西ＯＰＣ識別ＣＤでＤＢコネクションを取得
                //conn = dscProxy.getDBConnection(opcSbtCd);
                //// 自サーバは運用中サイトのサーバではない場合処理を終了する
                //if(!OperatingSiteStateManager.isOperatingSite(conn)) {
                    //if (MHH.isDebug()) {
                        //MHH.debug("自サーバは運用中サイトのサーバではないため、処理を終了する。");
                    //}
                    //return;
                //}
            //} catch (SQLException e) {
                //if (conn != null) {
                    //try {
                        //conn.close();
                    //} catch (SQLException es) {
                        //writeWarningLog(e);
                    //}
                //}
            //} finally {
                //if (conn != null) {
                    //try {
                        //conn.close();
                    //} catch (SQLException e) {
                        //writeWarningLog(e);
                    //}
                //}
            //}
            // CWIII-0055 SI 削除終了
            // III-V1-5-1 追加終了
            
            // すでにキャンセルされている場合は何もせずに処理を終了する
            synchronized (schedulerTask.lock) {
                if (schedulerTask.state == AbstractSchedulerTask.CANCELLED) {
                    return;
                }
            }
            //CWK2-0031MA 追加行
            rescheduleByTimerTask(schedulerTask, scheduleIterator);

            // CWIII-0055 SI 追加開始
            try {
                // 東西ＯＰＣ識別ＣＤでＤＢコネクションを取得
                conn = dscProxy.getDBConnection(opcSbtCd);
                // 自サーバは運用中サイトのサーバではない場合処理を終了する
                if(!OperatingSiteStateManager.isOperatingSite(conn)) {
                    if (MHH.isDebug()) {
                        MHH.debug("自サーバは運用中サイトのサーバではないため、処理を終了する。");
                    }
                    return;
                }
            } catch (SQLException e) {
                if (conn != null) {
                    try {
                        conn.close();
                    } catch (SQLException es) {
                        writeWarningLog(e);
                    }
                }
            } finally {
                if (conn != null) {
                    try {
                        conn.close();
                    } catch (SQLException e) {
                        writeWarningLog(e);
                    }
                }
            }
            // CWIII-0055 SI 追加終了

            // タスクの実行はスレッドプールで非同期に行う
            SchedulerTaskExecutor executor = SchedulerTaskExecutor.getInstance();
            executor.executeSchedulerTask(schedulerTask);

            //CWK2-0031MA 削除行
            //rescheduleByTimerTask(schedulerTask, scheduleIterator);

            schedulerTask = null;
            scheduleIterator = null;

        }
        
        // III-V1-5-1 追加開始
        /**
         * <p>[概 要] 警告ログを出力します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2017/04/28 III-V1-5-1 新規</p>
         * @param e 警告ログの出力原因となった例外
         */
        private void writeWarningLog(Exception e) {
            WarningLogHelper logHelper = new WarningLogHelper();
            logHelper.setExecutorName(TimerService.FUNCTION_NAME);
            logHelper.setUserId(null);
            logHelper.setMessageId(RELEASE_ERROR);
            logHelper.setException(e);
            logHelper.writeLog();
        }
        // III-V1-5-1 追加終了
    }
}

/*
 * $Log$
 */
