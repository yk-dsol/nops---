package jp.co.ntt_f.ops.base.services.timer;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.timer.bizcomponent.DisasterServerGetBC;
import jp.co.ntt_f.ops.base.services.timer.bizcomponent.DisasterServerGetBT;
import jp.co.ntt_f.ops.base.services.timer.bizcomponent.DisasterServerInfoBO;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.IDataSourceController;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ServiceStateConstants;

/**
 * <p>[概 要] タイマ管理機能です。</p>
 * <p>[詳 細] タイマ管理機能の最上位に位置するクラスであり、以下の機能を実装します。</p>
 * <ul>
 * <li>スケジューラのライフサイクル管理</li>
 * <li>サーバ障害時のスケジューラの引き継ぎ、および切り戻し</li>
 * </ul>
 * <p>
 * タスクのスケジューリングに関する機能は単にスケジューラへ処理を委譲するだけです。
 * ただし、複数存在するスケジューラのうち、どのスケジューラへ委譲するかについては
 * このクラスで決定します。
 * </p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] CWK2-0010S後 対応。<br>
 *            2011/7/15 システム正常性監視強化 変更<br>
 *            2017/04/28 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 重井 真
 * @author 2006/11/13 重井 真 CWK2-0010S後 故障対応
 * @author 2011/7/15 東川佳弘 システム正常性監視強化 変更
 * @author 2017/04/28 陳 ろ III-V1-5-1 変更
 */
public final class TimerService {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimerService.java,v 1.5 2017/06/29 07:12:45 chin Exp $";

    /**
     * 実行機能名です。
     */
    public static final String FUNCTION_NAME = "タイマ管理機能";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final TimerService instance = new TimerService();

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
     * 現在の状態を示します。
     */
    private int state = ServiceStateConstants.UNAVAILABLE;

    /**
     * タイマ管理機能の動作パラメータです。
     */
    private TimerServiceParameters params;

    /**
     * デフォルトのプライマリスケジューラです。
     */
    private Scheduler primaryScheduler;

    /**
     * デフォルトのセカンダリスケジューラです。
     */
    private Scheduler secondaryScheduler;

    /**
     * 現在起動されているプライマリスケジューラのリストです。
     */
    private List primarySchedulers;

    /**
     * 現在起動されているセカンダリスケジューラのリストです。
     */
    private List secondarySchedulers;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TimerService() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static final TimerService getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>今回の動作パラメータを検証します。</li>
     * <li>タスク実行用のスレッドプールを開始します。</li>
     * <li>デフォルトのプライマリスケジューラを起動します。
     *     スケジューラに関連付けられるサーバは自サーバとなります。</li>
     * <li>デフォルトのセカンダリスケジューラを起動します。
     *     スケジューラに関連付けられるサーバは自サーバとなります。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param map タイマ管理機能の動作パラメータを格納したマップ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Map map) throws ComwareAppInitFinException {

        synchronized (lock) {
            // 本当に初期状態でない限り初期処理は行わない。
            // 初期状態でない場合にこのメソッドが呼び出された場合は状態遷移の管理に
            // バグがあるので例外をスローする
            if (state == ServiceStateConstants.UNAVAILABLE) {
                state = ServiceStateConstants.INITIALIZING;
            } else {
                throw new ComwareAppInitFinException(
                    "Illegal state transition. current state = " + state);
            }
        }

        // 開始ログを出力する
        writeInformationLog("LZ00106", new String[] {FUNCTION_NAME});

        TimerServiceParameters newParams = null;
        SchedulerTaskExecutor executor = SchedulerTaskExecutor.getInstance();

        try {
            // 今回の動作パラメータを検証し、結果を取得する
            newParams = TimerServiceParametersValidator.validate(map);

            IDataSourceController dsc = DataSourceControllerProxy.getInstance();

            // 自ホストのサーバ種別を動作パラメータに追加する
            newParams.setServerSbt(AdhocConfigMap.get(AdhocConfigMapKeys.SERVER_SBT));

            // プライマリ／セカンダリそれぞれの東西 OPC 識別 CD を取得し、
            // 動作パラメータに追加する
            newParams.setPrimaryOpcSbtCd(dsc.getPrimaryOpcSbtCd());
            newParams.setSecondaryOpcSbtCd(dsc.getSecondaryOpcSbtCd());

            if (MHH.isDebug()) {
                MHH.debug("New parameters are {" + newParams + "}");
            }

            // タスク実行用のスレッドプールを開始する
            executor.initialize(newParams.getThreadPoolSize());
        } catch (ComwareAppInitFinException initEx) {
            // 例外をスローする前に状態遷移をロールバックする
            synchronized (lock) {
                state = ServiceStateConstants.UNAVAILABLE;
            }
            throw initEx;
        }

        String ipAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
        String hostName = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_NAME);
        List newSchedulers = null;

        try {
            // デフォルトのプライマリスケジューラ、およびセカンダリスケジューラを
            // それぞれ起動する
            newSchedulers = startSchedulers(ipAddress, hostName, newParams);
        } catch (TimerServiceException timerEx) {
            // 例外をスローする前にスレッドプールを終了する
            executor.terminate();
            // 例外をスローする前に状態遷移をロールバックする
            synchronized (lock) {
                state = ServiceStateConstants.UNAVAILABLE;
            }
            throw new ComwareAppInitFinException(timerEx, timerEx.getMessage());
        }

        Scheduler newPrimaryScheduler = null;
        Scheduler newSecondaryScheduler = null;
        List newPrimarySchedulers = new ArrayList();
        List newSecondarySchedulers = new ArrayList();

        // デフォルトのプライマリスケジューラは自サーバのスケジューラなので
        // 必ず設定可能となる
        newPrimaryScheduler = (Scheduler)newSchedulers.get(0);
        newPrimarySchedulers.add(newPrimaryScheduler);

        // III-V1-5-1 変更開始
        // デフォルトのセカンダリスケジューラは自サーバのスケジューラなので
        // 必ず設定可能となる
        //if (newSchedulers.size() > 1) {
        newSecondaryScheduler = (Scheduler)newSchedulers.get(1);
        newSecondarySchedulers.add(newSecondaryScheduler);
        //}
        // III-V1-5-1 変更終了

        // このメソッドで取得／編集した情報を全てメインメモリに反映し、
        // 現在の状態をサービス可能な状態へと更新する
        synchronized (lock) {
            params = newParams;
            primaryScheduler = newPrimaryScheduler;
            secondaryScheduler = newSecondaryScheduler;
            primarySchedulers = newPrimarySchedulers;
            secondarySchedulers = newSecondarySchedulers;
            state = ServiceStateConstants.AVAILABLE;
        }

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>これまでに起動した全てのスケジューラを停止します。</li>
     * <li>タスク実行用のスレッドプールを終了します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate() throws ComwareAppInitFinException {

        List oldPrimarySchedulers = null;
        List oldSecondarySchedulers = null;

        synchronized (lock) {
            // 本当にサービス利用可能な状態でない限り終了処理は行わない。
            // サービス利用可能な状態でない場合にこのメソッドが呼び出された場合は
            // 状態遷移の管理にバグがあるので例外をスローする
            if (state == ServiceStateConstants.AVAILABLE) {
                state = ServiceStateConstants.TERMINATING;
            } else {
                throw new ComwareAppInitFinException(
                    "Illegal state transition. current state = " + state);
            }

            oldPrimarySchedulers = primarySchedulers;
            oldSecondarySchedulers = secondarySchedulers;

            // インスタンスフィールドの内容をクリアする
            params = null;
            primaryScheduler = null;
            secondaryScheduler = null;
            primarySchedulers = null;
            secondarySchedulers = null;
        }

        int oldPrimarySchedulerCount = oldPrimarySchedulers.size();

        // これまでに起動した全てのプライマリスケジューラを停止する
        for (int i = 0; i < oldPrimarySchedulerCount; i++) {
            Scheduler oldPrimaryScheduler = (Scheduler)oldPrimarySchedulers.get(i);
            oldPrimaryScheduler.terminate();
        }

        int oldSecondarySchedulerCount = oldSecondarySchedulers.size();

        // これまでに起動した全てのセカンダリスケジューラを停止する
        for (int i = 0; i < oldSecondarySchedulerCount; i++) {
            Scheduler oldSecondaryScheduler = (Scheduler)oldSecondarySchedulers.get(i);
            oldSecondaryScheduler.terminate();
        }

        oldPrimarySchedulers.clear();
        oldSecondarySchedulers.clear();

        // タスク実行用スレッドプールを停止する
        SchedulerTaskExecutor executor = SchedulerTaskExecutor.getInstance();
        executor.terminate();

        // 終了ログを出力する
        writeInformationLog("LZ00107", new String[] {FUNCTION_NAME});

        synchronized (lock) {
            state = ServiceStateConstants.UNAVAILABLE;
        }

    }

    /**
     * <p>[概 要] タスクをスケジュールします。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>指定されたタスクとスケジュール情報をスケジューラに登録します。</li>
     * <li>指定されたタスクを識別するためのタスク ID を採番します。</li>
     * <li>東西 OPC 識別 CD はどのスケジューラへ登録するかを決定するために
     *     使用します。</li>
     * <li>タスクが永続化可能な場合、タスクとスケジュール情報がデータベースへ
     *     保存されます。</li>
     * </ol>
     * <p>[備 考] タスクが永続化可能な場合、スケジュール情報も永続化可能でなければ
     *            なりません。このルールに違反した場合、IllegalArgumentException が
     *            スローされます。</p>
     * @param opcSbtCd 東西 OPC 識別 CD
     * @param schedulerTask タスク
     * @param scheduleIterator スケジュール情報
     * @param conn データベースコネクション
     * @return タスク ID
     * @throws IllegalStateException タイマ管理機能が利用可能な状態でない場合
     * @throws IllegalArgumentException 不正な引数が指定された場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public String schedule(
        int opcSbtCd,
        AbstractSchedulerTask schedulerTask,
        IScheduleIterator scheduleIterator,
        DBConnection conn
    )   throws SQLException {

        Scheduler scheduler = null;

        synchronized (lock) {
            // 現在の状態がサービス利用可能な状態でない場合は例外をスローする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new IllegalStateException(
                    "Illegal state transition. current state = " + state);
            }

            // まず、スケジュール先となるスケジューラはデフォルトのスケジューラで固定する。
            // これは複数存在するスケジューラのうち、どのスケジューラにスケジュールすれば
            // よいかに関する判定基準を導き出すことは不可能なためである。
            // なおプライマリ、セカンダリのどちらにスケジュールするかは引数に指定された
            // 東西 OPC 識別 CD から決定する
            if (opcSbtCd == params.getPrimaryOpcSbtCd()) {
                scheduler = primaryScheduler;
            } else if (opcSbtCd == params.getSecondaryOpcSbtCd()) {
                // セカンダリスケジューラが存在しないケースはありえないが
                // 念のためチェックする
                if (secondaryScheduler != null) {
                    scheduler = secondaryScheduler;
                } else {
                    throw new IllegalStateException(
                        "Secondary scheduler had not been initialized");
                }
            } else {
                throw new IllegalArgumentException("Unknown OPC : " + opcSbtCd);
            }
        }

        // このメソッドで決定したスケジューラに対してスケジュールを行う
        return scheduler.schedule(schedulerTask, scheduleIterator, conn);

    }

    /**
     * <p>[概 要] タスクをキャンセルします。</p>
     * <p>[詳 細] タスク ID に該当するタスクをキャンセルします。</p>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>タスク ID に該当するタスクの検索は、現在起動されている全てのスケジューラに
     *     対して順番に行います。</li>
     * <li>永続化可能なタスクをこのメソッドでキャンセルすることはできません。
     *     このルールに違反した場合、UnsupportedOperationException がスローされます。</li>
     * </ol>
     * @param taskId タスク ID
     * @return このタスクがすでにスケジュールされていた場合は true、そうでなければ false
     * @throws IllegalStateException タイマ管理機能が利用可能な状態でない場合
     * @throws IllegalArgumentException 不正な引数が指定された場合
     * @throws UnsupportedOperationException 永続化可能なタスクをこのメソッドで
     *         キャンセルしようとした場合
     */
    public boolean cancel(String taskId) {

        // 指定されたタスクがスケジュールされたスケジューラを取得する
        Scheduler scheduler = getTargetScheduler(taskId);

        // スケジューラを取得できた場合のみキャンセルを実行する
        if (scheduler != null) {
            return scheduler.cancel(taskId);
        } else {
            return false;
        }

    }

    /**
     * <p>[概 要] タスクをキャンセルします。</p>
     * <p>[詳 細] タスク ID に該当するタスクをキャンセルします。</p>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>タスク ID に該当するタスクの検索は、現在起動されている全てのスケジューラに
     *     対して順番に行います。</li>
     * <li>タスク ID に該当するタスクが永続化可能な場合、タスクをキャンセルした後、
     *     永続化されているタスクとスケジュール情報をデータベースから削除します。</li>
     * <li>タスク ID に該当するタスクが永続化可能でない場合、タスクのキャンセルのみ
     *     行います。</li>
     * </ol>
     * @param taskId タスク ID
     * @param conn データベースコネクション
     * @return このタスクがすでにスケジュールされていた場合は true、そうでなければ false
     * @throws IllegalStateException タイマ管理機能が利用可能な状態でない場合
     * @throws IllegalArgumentException 不正な引数が指定された場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public boolean cancel(String taskId, DBConnection conn)
        throws SQLException
    {

        // 指定されたタスクがスケジュールされたスケジューラを取得する
        Scheduler scheduler = getTargetScheduler(taskId);

        // スケジューラを取得できた場合のみキャンセルを実行する
        if (scheduler != null) {
            return scheduler.cancel(taskId, conn);
        } else {
            return false;
        }

    }

    /**
     * <p>[概 要] タスクが存在するかどうかを返します。</p>
     * <p>[詳 細] タスク ID に該当するタスクがスケジューラに存在するかどうかを返します。</p>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>タスク ID に該当するタスクの検索は、現在起動されている全てのスケジューラに
     *     対して順番に行います。</li>
     * <li>このメソッドはタスクの現在の状態については関知しません。
     *     単純にスケジューラに存在するかどうかのみを返します。</li>
     * </ol>
     * @param taskId タスク ID
     * @return タスクが存在する場合は true、そうでなければ false
     * @throws IllegalStateException タイマ管理機能が利用可能な状態でない場合
     */
    public boolean contains(String taskId) {
        return (getTargetScheduler(taskId) != null);
    }

    /**
     * <p>[概 要] タスクを再スケジュールします。</p>
     * <p>[詳 細] タスク ID に該当するタスクを新しいスケジュール情報に従って
     *            再スケジュールします。</p>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>タスク ID に該当するタスクの検索は、現在起動されている全てのスケジューラに
     *     対して順番に行います。</li>
     * <li>すでにキャンセルされているタスクを再スケジュールすることはできません。</li>
     * <li>タスク ID に該当するタスクが永続化可能な場合、このメソッドで再スケジュール
     *     することはできません。
     *     このルールに違反した場合、UnsupportedOperationException がスローされます。</li>
     * </ol>
     * @param taskId タスク ID
     * @param newScheduleIterator 新しいスケジュール情報
     * @return タスクが再スケジュールされた場合は true、そうでなければ false
     * @throws IllegalStateException タイマ管理機能が利用可能な状態でない場合
     * @throws IllegalArgumentException 不正な引数が指定された場合
     * @throws UnsupportedOperationException 永続化可能なタスクをこのメソッドで
     *         再スケジュールしようとした場合
     */
    public boolean reschedule(String taskId, IScheduleIterator newScheduleIterator) {

        // 指定されたタスクがスケジュールされたスケジューラを取得する
        Scheduler scheduler = getTargetScheduler(taskId);

        // スケジューラを取得できた場合のみ再スケジュールを実行する
        if (scheduler != null) {
            return scheduler.reschedule(taskId, newScheduleIterator);
        } else {
            return false;
        }

    }

    /**
     * <p>[概 要] タスクを再スケジュールします。</p>
     * <p>[詳 細] タスク ID に該当するタスクを新しいスケジュール情報に従って
     *            再スケジュールします。</p>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>タスク ID に該当するタスクの検索は、現在起動されている全てのスケジューラに
     *     対して順番に行います。</li>
     * <li>すでにキャンセルされているタスクを再スケジュールすることはできません。</li>
     * <li>タスク ID に該当するタスクが永続化可能な場合、新しいスケジュール情報も
     *     永続化可能でなければなりません。
     *     このルールに違反した場合、IllegalArgumentException がスローされます。</li>
     * <li>タスク ID に該当するタスクが永続化可能な場合、新しいタスクのコピーと
     *     新しいスケジュール情報でデータベースを更新します。</li>
     * <li>タスク ID に該当するタスクが永続化可能でない場合、タスクの再スケジュール
     *     のみ行います。</li>
     * </ol>
     * @param taskId タスク ID
     * @param newScheduleIterator 新しいスケジュール情報
     * @param conn データベースコネクション
     * @return タスクが再スケジュールされた場合は true、そうでなければ false
     * @throws IllegalStateException タイマ管理機能が利用可能な状態でない場合
     * @throws IllegalArgumentException 不正な引数が指定された場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public boolean reschedule(
        String taskId,
        IScheduleIterator newScheduleIterator,
        DBConnection conn
    )   throws SQLException {

        // 指定されたタスクがスケジュールされたスケジューラを取得する
        Scheduler scheduler = getTargetScheduler(taskId);

        // スケジューラを取得できた場合のみ再スケジュールを実行する
        if (scheduler != null) {
            return scheduler.reschedule(taskId, newScheduleIterator, conn);
        } else {
            return false;
        }

    }

    /**
     * <p>[概 要] スケジューラを追加します。</p>
     * <p>[詳 細] このメソッドは<b>サーバ引継処理</b>のために用意されたメソッドであり、
     *            以下の処理を実行します。</p>
     * <ol type="1">
     * <li>引数で指定されたプライマリサーバに関連付けられたスケジューラを起動します。</li>
     * <li>このメソッドで起動したスケジューラに対するスケジューリングが可能となるように
     *     内部状態を更新します。</li>
     * </ol>
     * <p>[備 考] 以下のいずれかに該当する場合は何もせずに false を返します。</p>
     * <ol type="1">
     * <li>現在の状態がサービス利用可能な状態ではない。</li>
     * <li>引数で指定されたプライマリサーバに関連付けられたスケジューラが
     *     すでに起動されている。</li>
     * </ol>
     * @param primaryServerAddress プライマリサーバの IP アドレス
     * @param primaryServerName プライマリサーバのホスト名
     * @return スケジューラを追加した場合は true、そうでなければ false
     * @throws IllegalArgumentException 不正な引数が指定された場合
     * @throws TimerServiceException スケジューラの追加に失敗した場合
     */
    public boolean addPrimaryScheduler(
        String primaryServerAddress,
        String primaryServerName
    )   throws TimerServiceException
    {

        if ((primaryServerAddress == null) || (primaryServerAddress.length() == 0)) {
            throw new IllegalArgumentException("IP address is null");
        }

        if ((primaryServerName == null) || (primaryServerName.length() == 0)) {
            throw new IllegalArgumentException("Host name is null");
        }

        TimerServiceParameters currentParams = null;

        synchronized (lock) {
            // 現在の状態がサービス利用可能な状態でない場合は処理を中止する
            if (state != ServiceStateConstants.AVAILABLE) {
                return false;
            }

            // デフォルトのプライマリスケジューラを追加することはできない
            if (primaryServerAddress.equals(primaryScheduler.getIpAddress())) {
                throw new IllegalArgumentException("Can not add the default scheduler");
            }

            int primarySchedulerCount = primarySchedulers.size();

            // すでに同じ IP アドレスに関連付けられているプライマリスケジューラが
            // 存在する場合は処理を中止する
            for (int i = 0; i < primarySchedulerCount; i++) {
                Scheduler scheduler = (Scheduler)primarySchedulers.get(i);

                if (primaryServerAddress.equals(scheduler.getIpAddress())) {
                    return false;
                }
            }
            
            // III-V1-5-1 追加開始
            // デフォルトのセカンダリスケジューラを追加することはできない
            if (primaryServerAddress.equals(secondaryScheduler.getIpAddress())) {
                throw new IllegalArgumentException("Can not add the default scheduler");
            }

            int secondarySchedulerCount = secondarySchedulers.size();

            // すでに同じ IP アドレスに関連付けられているセカンダリスケジューラが
            // 存在する場合は処理を中止する
            for (int i = 0; i < secondarySchedulerCount; i++) {
                Scheduler scheduler = (Scheduler)secondarySchedulers.get(i);

                if (primaryServerAddress.equals(scheduler.getIpAddress())) {
                    return false;
                }
            }
            // III-V1-5-1 追加終了

            // タイマ管理機能の動作パラメータをメインメモリから取得する
            currentParams = params;
        }

        // プライマリスケジューラ、およびセカンダリスケジューラをそれぞれ起動する。
        // なお、スケジューラの起動は同期ブロック外で行う。これはスケジューラの起動が
        // タスクのロードを伴うため、ロードするタスクの件数が多い場合には長時間ロックを
        // 保持してしまい、他のスレッドからの操作を妨害してしまうためである
        List newSchedulers = startSchedulers(
            primaryServerAddress, primaryServerName, currentParams);

        int newSchedulerCount = newSchedulers.size();

        synchronized (lock) {
            // スケジューラの起動中にサービス利用不可能な状態になっていれば
            // 処理を中止する
            if (state != ServiceStateConstants.AVAILABLE) {
                // 起動したスケジューラを全て停止する
                for (int i = 0; i < newSchedulerCount; i++) {
                    Scheduler newScheduler = (Scheduler)newSchedulers.get(i);
                    newScheduler.terminate();
                }

                return false;
            }

            // 今回起動したプライマリスケジューラをリストに追加する
            primarySchedulers.add(newSchedulers.get(0));

            if (newSchedulerCount > 1) {
                // 今回起動したセカンダリスケジューラをリストに追加する
                secondarySchedulers.add(newSchedulers.get(1));

                if (secondaryScheduler == null) {
                    // まだデフォルトのセカンダリスケジューラが起動されていなければ、
                    // 今回起動したセカンダリスケジューラをデフォルトのセカンダリ
                    // スケジューラとする
                    secondaryScheduler = (Scheduler)newSchedulers.get(1);
                }
            }
        }
        // III-V1-5-1 追加開始
        if (MHH.isDebug()) {
            MHH.debug("今回起動したプライマリスケジューラに関連付けられているサーバのIPアドレス : "
                    + ((Scheduler) newSchedulers.get(0)).getIpAddress());
            MHH.debug("今回起動したセカンダリスケジューラに関連付けられているサーバのIPアドレス : "
                    + ((Scheduler) newSchedulers.get(1)).getIpAddress());
        }
        // III-V1-5-1 追加終了

        return true;

    }

    /**
     * <p>[概 要] スケジューラを削除します。</p>
     * <p>[詳 細] このメソッドは<b>サーバ切戻処理</b>のために用意されたメソッドであり、
     *            以下の処理を実行します。</p>
     * <ol type="1">
     * <li>引数で指定されたプライマリサーバに関連付けられたスケジューラを停止します。</li>
     * <li>このメソッドで停止したスケジューラに対するスケジューリングが不可能となるように
     *     内部状態を更新します。</li>
     * </ol>
     * <p>[備 考] 以下のいずれかに該当する場合は何もせずに false を返します。</p>
     * <ol type="1">
     * <li>現在の状態がサービス利用可能な状態ではない。</li>
     * <li>引数で指定されたプライマリサーバに関連付けられたスケジューラが
     *     すでに削除されている。</li>
     * </ol>
     * @param primaryServerAddress プライマリサーバの IP アドレス
     * @return スケジューラを削除した場合は true、そうでなければ false
     * @throws IllegalArgumentException 不正な引数が指定された場合
     * @throws TimerServiceException スケジューラの削除に失敗した場合
     */
    public boolean removePrimaryScheduler(
        String primaryServerAddress
    )   throws TimerServiceException
    {

        if ((primaryServerAddress == null) || (primaryServerAddress.length() == 0)) {
            throw new IllegalArgumentException("IP address is null");
        }

        // III-V1-5-1 追加開始
        if (MHH.isDebug()) {
            for (int i = 0; i < primarySchedulers.size(); i++) {
                MHH.debug("現在起動されているプライマリスケジューラに関連付けられているサーバのIPアドレス : "
                        + ((Scheduler)primarySchedulers.get(i)).getIpAddress());
            }
            for (int i = 0; i < secondarySchedulers.size(); i++) {
                MHH.debug("現在起動されているセカンダリスケジューラに関連付けられているサーバのIPアドレス : "
                        + ((Scheduler)secondarySchedulers.get(i)).getIpAddress());
            }
        }
        // III-V1-5-1 追加終了
        TimerServiceParameters currentParams = null;

        synchronized (lock) {
            // 現在の状態がサービス利用可能な状態でない場合は処理を中止する
            if (state != ServiceStateConstants.AVAILABLE) {
                return false;
            }

            // デフォルトのプライマリスケジューラを削除することはできない
            if (primaryServerAddress.equals(primaryScheduler.getIpAddress())) {
                throw new IllegalArgumentException("Can not remove the default scheduler");
            }

            // 指定された IP アドレスと同じ IP アドレスに関連付けられている
            // プライマリスケジューラを停止する
            if (!stopAndRemoveScheduler(primarySchedulers, primaryServerAddress)) {
                // 指定された IP アドレスと同じ IP アドレスに関連付けられている
                // プライマリスケジューラが存在しなければ処理を中止する
                return false;
            }

            // タイマ管理機能の動作パラメータをメインメモリから取得する
            currentParams = params;
        }

        // III-V1-5-1 削除開始
        //// 被災サーバの情報を取得する。
        //// なお、データベースアクセスに時間がかかる（接続障害など）場合に長時間ロックを
        //// 保持し続けないように同期ブロック外で処理を行っている点に注意
        //DisasterServerInfoBO bo = getDisasterServerInfo(
            //primaryServerAddress, currentParams.getServerSbt());
        // III-V1-5-1 削除終了

        synchronized (lock) {
            // データベースアクセス後もサービス利用可能な状態であれば処理を継続する
            if (state == ServiceStateConstants.AVAILABLE) {
                // III-V1-5-1 変更開始
                //if (bo != null) {
                    //// 被災サーバの情報を取得できた場合は、被災サーバの IP アドレスと
                    //// 同じ IP アドレスに関連付けられているセカンダリスケジューラを
                    //// 停止する。
                    //// なお、プライマリスケジューラを削除すれば「スケジューラを
                    //// 削除した」という条件は成立するので、セカンダリスケジューラに
                    //// ついてはその有無を特に戻り値に反映することはしない
                    //stopAndRemoveScheduler(secondarySchedulers, bo.getIpAddress());
                //}
                // 指定された IP アドレスと同じ IP アドレスに関連付けられている
                // セカンダリスケジューラを停止する
                // なお、プライマリスケジューラを削除すれば「スケジューラを
                // 削除した」という条件は成立するので、セカンダリスケジューラに
                // ついてはその有無を特に戻り値に反映することはしない
                stopAndRemoveScheduler(secondarySchedulers, primaryServerAddress);
                // III-V1-5-1 変更終了
            }
        }
        // III-V1-5-1 追加開始
        if (MHH.isDebug()) {
            for (int i = 0; i < primarySchedulers.size(); i++) {
                MHH.debug("現在起動されているプライマリスケジューラに関連付けられているサーバのIPアドレス : "
                        + ((Scheduler)primarySchedulers.get(i)).getIpAddress());
            }
            for (int i = 0; i < secondarySchedulers.size(); i++) {
                MHH.debug("現在起動されているセカンダリスケジューラに関連付けられているサーバのIPアドレス : "
                        + ((Scheduler)secondarySchedulers.get(i)).getIpAddress());
            }
        }
        // III-V1-5-1 追加終了
        return true;

    }

    /**
     * <p>[概 要] セカンダリスケジューラを追加します。</p>
     * <p>[詳 細] このメソッドは<b>激甚切替処理</b>のために用意されたメソッドであり、
     *            以下の処理を実行します。</p>
     * <ol type="1">
     * <li>引数で指定された被災サーバに関連付けられたスケジューラを起動します。</li>
     * <li>このメソッドで起動したスケジューラに対するスケジューリングが可能となるように
     *     内部状態を更新します。</li>
     * </ol>
     * <p>[備 考] 以下のいずれかに該当する場合は何もせずに false を返します。</p>
     * <ol type="1">
     * <li>現在の状態がサービス利用可能な状態ではない。</li>
     * <li>指定された被災サーバに関連付けられたスケジューラがすでに起動されている。</li>
     * </ol>
     * <p><b>スケジューラの整合性について</b></p>
     * <p>激甚切替処理においてセカンダリスケジューラを追加する場合は、まず自サーバに
     *    対応する被災サーバに関連付けられたスケジューラから追加して下さい。</p>
     * <p>上記のルールを無視してセカンダリスケジューラを追加し、後に激甚切戻処理で
     *    removePrimaryScheduler メソッドを実行した場合、タイマ管理機能内部での
     *    スケジューラの整合性が破壊されます。タイマ管理機能ではスケジューラの整合性を
     *    自発的には管理しない点に注意して下さい。</p>
     * @param disasterServerAddress 被災サーバの IP アドレス
     * @param disasterServerName 被災サーバのホスト名
     * @return スケジューラを追加した場合は true、そうでなければ false
     * @throws IllegalArgumentException 不正な引数が指定された場合
     * @throws TimerServiceException スケジューラの追加に失敗した場合
     */
    public boolean addSecondaryScheduler(
        String disasterServerAddress,
        String disasterServerName
    )   throws TimerServiceException
    {

        if ((disasterServerAddress == null) || (disasterServerAddress.length() == 0)) {
            throw new IllegalArgumentException("IP address is null");
        }

        if ((disasterServerName == null) || (disasterServerName.length() == 0)) {
            throw new IllegalArgumentException("Host name is null");
        }

        TimerServiceParameters currentParams = null;

        synchronized (lock) {
            // 現在の状態がサービス利用可能な状態でない場合は処理を中止する
            if (state != ServiceStateConstants.AVAILABLE) {
                return false;
            }

            int secondarySchedulerCount = secondarySchedulers.size();

            // すでに同じ IP アドレスに関連付けられているスケジューラが
            // 存在する場合は処理を中止する
            for (int i = 0; i < secondarySchedulerCount; i++) {
                Scheduler scheduler = (Scheduler)secondarySchedulers.get(i);

                if (disasterServerAddress.equals(scheduler.getIpAddress())) {
                    return false;
                }
            }

            // タイマ管理機能の動作パラメータをメインメモリから取得する
            currentParams = params;
        }

        // セカンダリスケジューラを起動する。
        // なお、スケジューラの起動は同期ブロック外で行う。これはスケジューラの起動が
        // タスクのロードを伴うため、ロードするタスクの件数が多い場合には長時間ロックを
        // 保持してしまい、他のスレッドからの操作を妨害してしまうためである
        Scheduler newSecondaryScheduler = createSecondaryScheduler(
            disasterServerAddress, disasterServerName, currentParams);

        synchronized (lock) {
            // スケジューラの起動中にサービス利用不可能な状態になっていれば
            // 処理を中止する
            if (state != ServiceStateConstants.AVAILABLE) {
                // 起動したスケジューラを停止する
                newSecondaryScheduler.terminate();
                return false;
            }

            // 今回起動したセカンダリスケジューラをリストに追加する
            secondarySchedulers.add(newSecondaryScheduler);

            if (secondaryScheduler == null) {
                // まだデフォルトのセカンダリスケジューラが起動されて
                // いなければ、今回起動したセカンダリスケジューラを
                // デフォルトのセカンダリスケジューラとする
                secondaryScheduler = newSecondaryScheduler;
            }
        }

        return true;

    }

    /**
     * <p>[概 要] セカンダリスケジューラを全て削除します。</p>
     * <p>[詳 細] このメソッドは<b>激甚切戻処理</b>のために用意されたメソッドであり、
     *            以下の処理を実行します。</p>
     * <ol type="1">
     * <li>現在起動されている全てのセカンダリスケジューラを停止します。</li>
     * <li>セカンダリスケジューラへのスケジューリングが不可能となるように
     *     内部状態を更新します。</li>
     * </ol>
     * <p>[備 考] 以下のいずれかに該当する場合は何もせずに false を返します。</p>
     * <ol type="1">
     * <li>現在の状態がサービス利用可能な状態ではない。</li>
     * <li>セカンダリスケジューラが全く起動されていない。</li>
     * </ol>
     * @return スケジューラを全て削除した場合は true、そうでなければ false
     */
    public boolean removeAllSecondarySchedulers() {

        synchronized (lock) {
            // 現在の状態がサービス利用可能な状態でない場合は処理を中止する
            if (state != ServiceStateConstants.AVAILABLE) {
                return false;
            }

            int secondarySchedulerCount = secondarySchedulers.size();

            // セカンダリスケジューラが全く起動されていない場合は処理を中止する
            if (secondarySchedulerCount == 0) {
                return false;
            }

            // 全てのセカンダリスケジューラを停止する
            for (int i = 0; i < secondarySchedulerCount; i++) {
                Scheduler scheduler = (Scheduler)secondarySchedulers.get(i);
                scheduler.terminate();
            }

            // デフォルトのセカンダリスケジューラをクリアする
            secondaryScheduler = null;

            // セカンダリスケジューラのリストもクリアする
            secondarySchedulers.clear();
        }

        return true;

    }

    /**
     * <p>[概 要] タスク実行用のスレッドプールにおける「キューに登録されている仕事の数」を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ThreadChannel#getPoolSize() の委譲メソッドです。</p>
     * <p>[履 歴] 2011/7/15 システム正常性監視強化 追加</p>
     * @return キューに登録されている仕事の数
     * @see jp.co.nttcom.parts.concurrent.ThreadChannel#getPoolSize()
     */
    public int getSchedulerTaskPoolSize() {
        return SchedulerTaskExecutor.getInstance().getPoolSize();
    }

    /**
     * <p>[概 要] スケジューラを起動します。</p>
     * <p>[詳 細] 引数で指定されたプライマリサーバに関連付けられたスケジューラを起動します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param primaryServerAddress プライマリサーバの IP アドレス
     * @param primaryServerName プライマリサーバのホスト名
     * @param timerParams タイマ管理機能の動作パラメータ
     * @return 起動したスケジューラを格納したリスト
     * @throws TimerServiceException スケジューラの起動に失敗した場合
     */
    private List startSchedulers(
        String primaryServerAddress,
        String primaryServerName,
        TimerServiceParameters timerParams
    )   throws TimerServiceException
    {

        List newSchedulers = new ArrayList();

        // プライマリスケジューラの動作パラメータを生成する
        SchedulerParameters schedulerParams = new SchedulerParameters();
        schedulerParams.setOpcSbtCd(timerParams.getPrimaryOpcSbtCd());
        schedulerParams.setIpAddress(primaryServerAddress);
        schedulerParams.setHostName(primaryServerName);
        schedulerParams.setServerSbt(timerParams.getServerSbt());
        schedulerParams.setConcurrencyLevel(timerParams.getConcurrencyLevel());

        // プライマリスケジューラを起動する
        Scheduler newPrimaryScheduler = new Scheduler(schedulerParams);
        newPrimaryScheduler.initialize();

        try {
            // 東で永続化されたまま、まだ削除されていないタスクをロードする
            newPrimaryScheduler.loadTasks();

            newSchedulers.add(newPrimaryScheduler);

            // III-V1-5-1 変更開始
            //// 被災サーバ情報を取得する
            //DisasterServerInfoBO bo = getDisasterServerInfo(
                //primaryServerAddress, timerParams.getServerSbt());

            //// 被災サーバ情報を取得できなかった場合は、この時点で処理を終了する
            //if (bo == null) {
                //return newSchedulers;
            //}

            // セカンダリスケジューラを起動する
            //Scheduler newSecondaryScheduler = createSecondaryScheduler(
                //bo.getIpAddress(), bo.getHostNm(), timerParams);
            Scheduler newSecondaryScheduler = createSecondaryScheduler(
                    primaryServerAddress, primaryServerName, timerParams);
            // III-V1-5-1 変更終了

            newSchedulers.add(newSecondaryScheduler);
        } catch (TimerServiceException timerEx) {
            // 例外をスローする前にプライマリスケジューラを停止する
            newPrimaryScheduler.terminate();
            throw timerEx;
        }

        return newSchedulers;

    }

    /**
     * <p>[概 要] 被災サーバ情報を取得します。</p>
     * <p>[詳 細] 指定されたプライマリサーバに対応する被災サーバの情報を返します。</p>
     * <p>[備 考] 激甚状態が激甚運用中でない場合は null を返します。</p>
     * @param primaryServerAddress プライマリサーバの IP アドレス
     * @param serverSbt サーバ種別
     * @return 被災サーバ情報
     * @throws TimerServiceException 被災サーバ情報の取得に失敗した場合
     */
    private DisasterServerInfoBO getDisasterServerInfo(
        String primaryServerAddress,
        String serverSbt
    )   throws TimerServiceException
    {

        DisasterServerInfoBO condBO = new DisasterServerInfoBO();
        condBO.setIpAddress(primaryServerAddress);
        condBO.setServerSbt(serverSbt);

        BusinessComponentContext context = new BusinessComponentContext();
        context.put(DisasterServerInfoBO.MAPPING_KEY, condBO);

        IBusinessComponent bc = new DisasterServerGetBT(context);

        try {
            bc.action();
        } catch (EscapeBusinessComponentException escEx) {
            throw new TimerServiceException("Business logic was escaped", escEx);
        } catch (BusinessComponentException bizEx) {
            throw new TimerServiceException(bizEx.getMessage(), bizEx);
        }

        return (DisasterServerInfoBO)context.get(DisasterServerGetBC.MAPPING_KEY);

    }

    /**
     * <p>[概 要] セカンダリスケジューラを起動します。</p>
     * <p>[詳 細] 西側のスケジューラを起動します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param primaryServerAddress プライマリサーバの IP アドレス
     * @param primaryServerName プライマリサーバのホスト名
     * @param timerParams タイマ管理機能の動作パラメータ
     * @return 起動したスケジューラ
     * @throws TimerServiceException スケジューラの起動に失敗した場合
     */
    // III-V1-5-1 変更開始
    private Scheduler createSecondaryScheduler(
        //String disasterServerAddress,
        //String disasterServerName,
        String primaryServerAddress,
        String primaryServerName,
        TimerServiceParameters timerParams
    )   throws TimerServiceException
    {
    // III-V1-5-1 変更終了

        // セカンダリスケジューラの動作パラメータを生成する
        SchedulerParameters schedulerParams = new SchedulerParameters();
        schedulerParams.setOpcSbtCd(timerParams.getSecondaryOpcSbtCd());
        // III-V1-5-1 変更開始
        //schedulerParams.setIpAddress(disasterServerAddress);
        //schedulerParams.setHostName(disasterServerName);
        schedulerParams.setIpAddress(primaryServerAddress);
        schedulerParams.setHostName(primaryServerName);
        // III-V1-5-1 変更終了
        schedulerParams.setServerSbt(timerParams.getServerSbt());
        schedulerParams.setConcurrencyLevel(timerParams.getConcurrencyLevel());

        // セカンダリスケジューラを起動する
        Scheduler newScheduler = new Scheduler(schedulerParams);
        newScheduler.initialize();

        try {
            // サーバで永続化されたまま、まだ削除されていないタスクをロードする
            newScheduler.loadTasks();
        } catch (TimerServiceException timerEx) {
            // 例外をスローする前に起動したスケジューラを停止する
            newScheduler.terminate();
            throw timerEx;
        }

        return newScheduler;

    }

    /**
     * <p>[概 要] 処理対象のスケジューラを返します。</p>
     * <p>[詳 細] 現在起動されているスケジューラのうち、指定されたタスク ID が
     *            登録されているスケジューラを返します。</p>
     * <p>[備 考] スケジューラを取得できない場合は null を返します。</p>
     * @param taskId タスク ID
     * @return 処理対象のスケジューラ
     * @throws IllegalStateException タイマ管理機能が利用可能な状態でない場合
     */
    private Scheduler getTargetScheduler(String taskId) {

    	//CWK2-0010S後 追加開始
    	if ((taskId == null) || (taskId.length() == 0)) {
    		return null;
    	}
    	//CWK2-0010S後 追加終了

        synchronized (lock) {
            // 現在の状態がサービス利用可能な状態でない場合は例外をスローする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new IllegalStateException(
                    "Illegal state transition. current state = " + state);
            }

            Scheduler scheduler = null;
            int primarySchedulerCount = primarySchedulers.size();

            // まずプライマリスケジューラを検索する
            for (int i = 0; i < primarySchedulerCount; i++) {
                scheduler = (Scheduler)primarySchedulers.get(i);

                if (scheduler.contains(taskId)) {
                    return scheduler;
                }
            }

            int secondarySchedulerCount = secondarySchedulers.size();

            // 次にセカンダリスケジューラを検索する
            for (int j = 0; j < secondarySchedulerCount; j++) {
                scheduler = (Scheduler)secondarySchedulers.get(j);

                if (scheduler.contains(taskId)) {
                    return scheduler;
                }
            }
        }

        return null;

    }

    /**
     * <p>[概 要] 指定された IP アドレスに関連付けられたスケジューラを停止します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>指定されたリストを先頭から順番に検索し、指定された IP アドレスに
     *     関連付けられたスケジューラを取得します。</li>
     * <li>上記で取得したスケジューラを停止します。</li>
     * <li>上記で取得したスケジューラをリストから削除します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param schedulers スケジューラのリスト
     * @param ipAddress IP アドレス
     * @return スケジューラを停止した場合は true、そうでなければ false
     */
    private boolean stopAndRemoveScheduler(List schedulers, String ipAddress) {

        Scheduler scheduler = null;
        int schedulerCount = schedulers.size();

        // 指定された IP アドレスと同じ IP アドレスに関連付けられている
        // スケジューラを取得する
        for (int i = 0; i < schedulerCount; i++) {
            scheduler = (Scheduler)schedulers.get(i);

            if (ipAddress.equals(scheduler.getIpAddress())) {
                // スケジューラを取得できた場合はそのスケジューラを停止し、
                // スケジューラのリストからも削除する
                scheduler.terminate();
                schedulers.remove(i);
                return true;
            }
        }

        return false;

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

}

/*
 * $Log: TimerService.java,v $
 * Revision 1.5  2017/06/29 07:12:45  chin
 * III-V1-5-1 変更 CDレビュー反映（debuglog追加）
 *
 */
