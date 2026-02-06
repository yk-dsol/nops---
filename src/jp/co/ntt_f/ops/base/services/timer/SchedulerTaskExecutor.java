package jp.co.ntt_f.ops.base.services.timer;

import jp.co.nttcom.parts.concurrent.ThreadChannel;
import jp.co.nttcom.parts.concurrent.ThreadWork;
import jp.co.nttcom.parts.exception.ComwareIllegalArgumentException;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;

/**
 * <p>[概 要] スケジュールされたタスクを実行するためのスレッドプールです。</p>
 * <p>[詳 細] スケジューラのスレッドが長時間ブロックされるのを防止するために、
 *            全てのタスクはこのスレッドプールで非同期に実行されます。</p>
 * <p>[備 考] このクラスではスレッドプールの状態遷移は特に管理しません。
 *            これは、スレッドプールの管理は全てタイマ管理機能本体で行うためです。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/01/25 CWK2-0133PT 対応。</p>
 * <p>[履 歴] 2011/7/15 システム正常性監視強化 変更</p>
 * <p>Copyright(c) 2005,2011 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2011/7/15 東川佳弘 システム正常性監視強化 変更
 */
final class SchedulerTaskExecutor {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SchedulerTaskExecutor.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = TimerService.FUNCTION_NAME;

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final SchedulerTaskExecutor instance = new SchedulerTaskExecutor();

    /**
     * スケジュールされたタスクを実行するためのスレッドプールです。
     */
    private ThreadChannel threadPool;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SchedulerTaskExecutor() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    static SchedulerTaskExecutor getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] スレッドプールを起動します。</p>
     * <p>[詳 細] 指定されたスレッド数のスレッドを保有するスレッドプールを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param threads スレッド数
     * @throws ComwareAppInitFinException スレッドプールの起動に失敗した場合
     */
    void initialize(int threads) throws ComwareAppInitFinException {

        try {
            threadPool = new ThreadChannel(threads);
        } catch (ComwareIllegalArgumentException ciaEx) {
            throw new ComwareAppInitFinException(
                ciaEx, "Could not create a thread pool");
        }

        threadPool.execute();

    }

    /**
     * <p>[概 要] スレッドプールを終了します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] スレッドプールのキューで実行待ちとなっているタスクは全て破棄されます。</p>
     */
    void terminate() {
        threadPool.shutdown();
    }

    /**
     * <p>[概 要] スケジューラに登録されたタスクを実行します。</p>
     * <p>[詳 細] タスクをスレッドプールのキューに登録します。</p>
     * <p>[備 考] タスクの実行に失敗した場合はシステム異常ログを出力します。</p>
     * @param schedulerTask スケジューラに登録されたタスク
     */
    void executeSchedulerTask(AbstractSchedulerTask schedulerTask) {

        try {
            threadPool.put(new SimpleThreadWork(schedulerTask));
        } catch (Exception ex) {
            writeFatalErrorLog(ex);
        }

    }

    /**
     * <p>[概 要] スレッドプールにおける「キューに登録されている仕事の数」を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ThreadChannel#getPoolSize() の委譲メソッドです。</p>
     * <p>[履 歴] 2011/7/15 システム正常性監視強化 追加</p>
     * @return キューに登録されている仕事の数
     * @see jp.co.nttcom.parts.concurrent.ThreadChannel#getPoolSize()
     */
    int getPoolSize() {
        return threadPool.getPoolSize();
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] タスクの実行に失敗した場合のシステム異常ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e システム異常ログの出力原因となった例外
     */
    private void writeFatalErrorLog(Exception e) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId("LZ00104");
        logHelper.setException(e);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] ThreadWork インターフェースの実装です。</p>
     * <p>[詳 細] タスクのラッパークラスです。
     *            このクラスのインスタンスをスレッドプールに登録することで、
     *            タスクをスケジューラと非同期に実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 重井 真
     */
    private final class SimpleThreadWork implements ThreadWork {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: SchedulerTaskExecutor.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

        /**
         * スケジューラに登録されたタスクです。
         */
        private AbstractSchedulerTask schedulerTask;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSchedulerTask スケジューラに登録されたタスク
         */
        private SimpleThreadWork(AbstractSchedulerTask newSchedulerTask) {
            schedulerTask = newSchedulerTask;
        }

        /**
         * <p>[概 要] スレッドプールで実行するアクションです。</p>
         * <p>[詳 細] スケジューラに登録されたタスクのアクションを実行します。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void execute() {
            schedulerTask.run();
            schedulerTask = null;
        }

    }

}

/*
 * $Log: SchedulerTaskExecutor.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
