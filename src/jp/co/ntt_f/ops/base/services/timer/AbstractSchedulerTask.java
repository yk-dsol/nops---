package jp.co.ntt_f.ops.base.services.timer;

import java.util.TimerTask;

/**
 * <p>[概 要] スケジューラによって実行されるタスクです。</p>
 * <p>[詳 細] スケジューラに登録されるタスクは全てこのクラスのサブクラスとなります。
 *            サブクラスでは run メソッドをオーバーライドしてタスク実行時間に
 *            実行したい処理を記述して下さい。</p>
 * <p>[備 考] 永続化可能なタスクを定義する場合は、このクラスを継承するだけでなく
 *            java.io.Serializable を実装しなければなりません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractSchedulerTask implements Runnable, Cloneable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractSchedulerTask.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * インスタンスが生成されたばかりの状態を示します。
     */
    static final int VIRGIN = 0;

    /**
     * このタスクがスケジュール済であることを示します。
     */
    static final int SCHEDULED = 1;

    /**
     * このタスクがキャンセル済であることを示します。
     */
    static final int CANCELLED = 2;

    /**
     * プライベートロックです。
     */
    transient Object lock = new Object();

    /**
     * このタスクが永続化可能かどうかを示します。
     */
    boolean persistable;

    /**
     * このタスクの現在の状態です。
     */
    int state = VIRGIN;

    /**
     * このタスクのタスク ID です。
     */
    String taskId;

    /**
     * このタスクに関連付けられた TimerTask です。
     */
    transient TimerTask timerTask;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractSchedulerTask() {
    }

    /**
     * <p>[概 要] このタスクによって実行されるアクションです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public abstract void run();

    /**
     * <p>[概 要] このタスクを最近「実際に」実行するように「スケジュールされた」
     *            実行時間を返します。 </p>
     * <p>[詳 細] (以下を参照)
     * <ol type = "1">
     * <li>このメソッドがタスクの実行中に呼び出された場合、戻り値は進行中の
     *     タスク実行のスケジュールされた実行時間になります。</li>
     * <li>このメソッドは通常、タスクの実行メソッドから呼び出され、現在のタスクが、
     *     スケジュールどおりに作業が実行されているかを判断します。 </li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @return このタスクの実行が最近スケジュールされた時間。
     *         Date.getTime() で返される形式。タスクがまだ実行されていない場合、
     *         戻り値は未定義。
     */
    public final long scheduledExecutionTime() {

        synchronized (lock) {
            return (timerTask == null) ? 0 : timerTask.scheduledExecutionTime();
        }

    }

    /**
     * <p>[概 要] このタスクが永続化可能かどうかを示します。</p>
     * <p>[詳 細] 永続化可能なタスクについては必ず java.io.Serializable を実装する
     *            必要がありますが、これは必要条件であって十分条件ではありません。
     *            スケジューラは、タスクが java.io.Serializable を実装し、かつこの
     *            メソッドが true を返す場合のみ、タスクを永続化します。</p>
     * <p>[備 考] このメソッドは、永続化の判定条件が java.io.Serializable を実装して
     *            いるかどうかのみにすると、同じ処理をするタスクであっても永続化の
     *            有無に応じて 2 つのクラスを実装しなければならない事態を回避する
     *            ために用意されています。</p>
     * @return このタスクが永続化可能なら true、そうでなければ false
     */
    public final boolean isPersistable() {

        synchronized (lock) {
            return persistable;
        }

    }

    /**
     * <p>[概 要] このタスクが永続化可能かどうかを設定します。</p>
     * <p>[詳 細] この設定は必要条件であって十分条件ではありません。
     *            スケジューラは、タスクが java.io.Serializable を実装し、かつこの
     *            メソッドによってタスクが永続化可能であると設定されている場合のみ、
     *            タスクを永続化します。</p>
     * <p>[備 考] すでにスケジュールされたタスクに対して永続化可能かどうかの設定を
     *            変更してはなりません。
     *            このルールに違反した場合、IllegalStateException がスローされます。</p>
     * @param b このタスクを永続化可能とするなら true、そうでなければ false
     * @throws IllegalStateException すでにスケジュールされたタスクに対して
     *         このメソッドを呼び出した場合
     */
    public final void setPersistable(boolean b) {

        synchronized (lock) {
            if (state != VIRGIN) {
                throw new IllegalStateException(
                    "Scheduler task already scheduled or cancelled");
            }

            persistable = b;
        }

    }

    /**
     * <p>[概 要] このタスクのタスク ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] タスク ID はタスクをスケジューラに登録した際に、スケジューラによって
     *            自動的に設定されます。このため、タスクがスケジューラに登録されるまでは
     *            常に null を返す点に注意して下さい。</p>
     * @return このタスクのタスク ID
     */
    public final String getTaskId() {

        synchronized (lock) {
            return taskId;
        }

    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        synchronized (lock) {
            sb.append("persistable = ");
            sb.append(persistable);
            sb.append(", state = ");
            sb.append(state);
            sb.append(", taskId = ");
            sb.append(taskId);
        }

        return new String(sb);

    }

    /**
     * <p>[概 要] このオブジェクトのコピーを作成して返します。</p>
     * <p>[詳 細] この (実際にはサブクラスの) オブジェクトのコピーを作成して返します。
     *            ただし、いくつかのフィールドについては以下のように初期化されます。</p>
     * <ol type="1">
     * <li>lock = new Object()</li>
     * <li>state = VIRGIN</li>
     * <li>timerTask = null</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @return このインスタンスの複製
     */
    public Object clone() {

        AbstractSchedulerTask newSchedulerTask = null;

        try {
            newSchedulerTask = (AbstractSchedulerTask)super.clone();
        } catch (CloneNotSupportedException ex) {
            // Object#clone を呼び出しているので実際にこの例外を
            // キャッチすることはありえない点に注意
            throw new Error("Object#clone throws CloneNotSupportedException");
        }

        newSchedulerTask.lock = new Object();
        newSchedulerTask.state = VIRGIN;
        newSchedulerTask.timerTask = null;

        return newSchedulerTask;

    }

    /**
     * <p>[概 要] このタスクをキャンセルします。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type = "1">
     * <li>タスクが 1 回実行されるようにスケジュールされたがまだ実行されていないか、
     *     またはスケジュールされていない場合、タスクは実行されません。</li>
     * <li>タスクが繰り返し実行されるようスケジュールされている場合、タスクは二度と
     *     実行されません (この呼び出しが発生したときにタスクが実行中の場合、タスクは
     *     実行を完了しますが、タスクは二度と実行されません)。 </li>
     * <li>繰り返し実行されるようスケジュールされているタスクの run メソッドから
     *     このメソッドを呼び出すと、タスクは二度と実行されなくなります。</li>
     * <li>このメソッドは、繰り返し呼び出されます。2 回目以降の呼び出しには、効果は
     *     ありません。</li>
     * </ol>
     * <p>[備 考] このメソッドはスケジューラのみが実行するメソッドとなります。
     *            これはこのメソッドでは永続化に関する処理を一切行わないためです。</p>
     * @return このタスクがすでにスケジュールされていた場合は true、そうでなければ false
     */
    final boolean cancel() {

        synchronized (lock) {
            if (timerTask != null) {
                timerTask.cancel();
                timerTask = null;
            }

            boolean result = (state == SCHEDULED);
            state = CANCELLED;
            return result;
        }

    }

}

/*
 * $Log: AbstractSchedulerTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
