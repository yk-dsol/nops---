package jp.co.ntt_f.ops.base.services.timer;

import java.util.Date;
import java.text.SimpleDateFormat;

/**
 * <p>[概 要] ドメイン共通として提供する IScheduleIterator の骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] (以下を参照)</p>
 * <b>タスク実行時間の補正について</b>
 * <ol type="1">
 * <li>このクラスは next メソッド、および current メソッドでタスク実行時間の
 *     補正をサポートするよう実装されています。</li>
 * <li>ただし、デフォルトでは current メソッドでのタスク実行時間の補正のみを
 *     サポートします。next メソッドでタスク実行時間の補正をサポートするかどうかは
 *     サブクラスで決定する必要がある点に注意して下さい。</li>
 * <li>タスク実行時間の補正そのものについては next メソッド、または current メソッドで
 *     求めたタスク実行時間が過去の時間である場合、以下の計算式で求めた時間を新しい
 *     タスク実行時間とします。ただし、タスク実行間隔がゼロの場合は補正は行いません。</li>
 * <li>タスク実行時間の補正をサポートする場合、タスクの初回実行時間を現在の時間とし、
 *     かつタスク実行間隔も指定した場合、タスクの初回実行時間は不定となる点に注意して
 *     下さい。タイミングによっては 2 回目のタスク実行時間として想定している時間が
 *     タスクの初回実行時間となる可能性があります。</li>
 * </ol>
 * <p><b>補正したタスク実行時間を求めるための計算式（単位は全てミリ秒）</b>
 * <ul>
 * <li>タスク実行時間を A</li>
 * <li>タスク実行間隔を B</li>
 * <li>現在の時間を C</li>
 * <li>補正後のタスク実行時間を X とすると</li>
 * <li>X = A + (B * (((C - A) / B) + 1))</li>
 * </ul>
 * </p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0032MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/08/10 重井 真 CWK2-0032MA 故障対応
 */
public abstract class AbstractScheduleIterator implements IScheduleIterator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractScheduleIterator.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * タスク実行時間の最小値です。
     */
    private static final long MIN_TIME = 1088607600000L;

    /**
     * このクラスのインスタンスが正しく初期化されているかどうかを示すフラグです。
     */
    private transient boolean initialized;

    /**
     * この反復子に関連付けられたタスクの実行時間です。
     */
    private long time;

    /**
     * この反復子に関連付けられたタスクの実行間隔です。
     */
    private long period;

    /**
     * この反復子に関連付けられたタスクの実行回数です。
     */
    private long count;

    /**
     * 現在のタスク実行回数です。
     */
    private long currentCount;

    //CWK2-0032MA 追加開始
    /**
     * next メソッドにおいてタスク実行時間の補正を行うかどうかを示します。
     */
    private boolean adjustableNextTime = false;

    /**
     * current メソッドにおいてタスク実行時間の補正を行うかどうかを示します。
     */
    private boolean adjustableCurrentTime = true;
    //CWK2-0032MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 直列化可能なサブクラスのために用意されています。</p>
     * <p>[備 考] このコンストラクタは何も処理しません。サブクラスがこのクラスの状態を
     *            初期化したい場合は明示的に initialize メソッドを実行して下さい。</p>
     */
    protected AbstractScheduleIterator() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTime   この反復子に関連付けられたタスクの実行時間
     * @param newPeriod この反復子に関連付けられたタスクの実行間隔
     * @param newCount  この反復子に関連付けられたタスクの実行回数
     * @throws IllegalArgumentException 引数の内容が不正な場合
     */
    protected AbstractScheduleIterator(long newTime, long newPeriod, long newCount) {
        //CWK2-0032MA 修正行
        //initialize(newTime, newPeriod, newCount, 0L);
        initialize(newTime, newPeriod, newCount, 0L, false, true);
    }

    /**
     * <p>[概 要] この反復子に関連付けられたタスクが次に実行されるべき時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] タスクをこれ以上実行するべきでない場合は null を返します。</p>
     * @return この反復子に関連付けられたタスクが次に実行されるべき時間
     * @throws IllegalStateException この反復子が初期化されていない場合
     */
    public Date next() {

        checkInit();

        if ((count > 0L) && (currentCount >= count)) {
            return null;
        }

        if (currentCount > 0L) {
            time += period;
        }

        currentCount++;

        //CWK2-0032MA 修正開始
        //if (requiresForwarding()) {
        //    forwardTime();
        //}
        if (adjustableNextTime) {
            adjustExecutionTime();
        }
        //CWK2-0032MA 修正終了

        return new Date(time);

    }

    /**
     * <p>[概 要] この反復子に関連付けられたタスクの現在予定されている実行時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この反復子に関連付けられたタスクの現在予定されている実行時間
     * @throws IllegalStateException この反復子が初期化されていない場合
     */
    public Date current() {

        checkInit();

        //CWK2-0032MA 修正開始
        //forwardTime();
        if (adjustableCurrentTime) {
            adjustExecutionTime();
        }
        //CWK2-0032MA 修正終了

        return new Date(time);

    }

    /**
     * <p>[概 要] next メソッドにおいてタスク実行時間を補正するかどうかを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0032MA 対応により追加。</p>
     * @param b タスク実行時間を補正する場合は true、そうでなければ false
     * @throws IllegalStateException この反復子が初期化されていない場合
     */
    public final void setAdjustabilityOfNextTime(boolean b) {

        checkInit();

        adjustableNextTime = b;

    }

    /**
     * <p>[概 要] current メソッドにおいてタスク実行時間を補正するかどうかを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0032MA 対応により追加。</p>
     * @param b タスク実行時間を補正する場合は true、そうでなければ false
     * @throws IllegalStateException この反復子が初期化されていない場合
     */
    public final void setAdjustabilityOfCurrentTime(boolean b) {

        checkInit();

        adjustableCurrentTime = b;

    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS");
        StringBuffer sb = new StringBuffer();

        sb.append("time = ");
        sb.append(formatter.format(new Date(time)));
        sb.append(", period = ");
        sb.append(String.valueOf(period));
        sb.append(", count = ");
        sb.append(String.valueOf(count));
        sb.append(", currentCount = ");
        sb.append(String.valueOf(currentCount));
        sb.append(", initialized = ");
        sb.append(String.valueOf(initialized));
        //CWK2-0032MA 追加開始
        sb.append(", adjustableNextTime = ");
        sb.append(adjustableNextTime);
        sb.append(", adjustableCurrentTime = ");
        sb.append(adjustableCurrentTime);
        //CWK2-0032MA 追加終了

        return new String(sb);

    }

    /**
     * <p>[概 要] next メソッドでタスク実行時間の補正を行うかどうかを示します。</p>
     * <p>[詳 細] next メソッドで得られたタスク実行時間が過去の時間である場合に、
     *            タスク実行時間が未来の時間となるよう補正するかどうかを示します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0032MA 対応により削除。</p>
     * @return タスク実行時間の補正を行うなら true、そうでなければ false
     */
    //protected abstract boolean requiresForwarding();

    /**
     * <p>[概 要] この反復子を初期化します。</p>
     * <p>[詳 細] このメソッドが動作するのは最初の呼び出し時のみです。
     *            二回目以降の呼び出しは全て無視されます。</p>
     * <p>[備 考] このクラスはこのメソッドを呼び出さない限り初期化されません。</p>
     * @param newTime   この反復子に関連付けられたタスクの実行時間
     * @param newPeriod この反復子に関連付けられたタスクの実行間隔
     * @param newCount  この反復子に関連付けられたタスクの実行回数
     * @param newCurrentCount 現在のタスク実行回数
     * @param newAdjustabilityOfNextTime next メソッドにおいてタスク実行時間の
     *        補正を行う場合は true、そうでなければ false
     * @param newAdjustabilityOfCurrentTime current メソッドにおいてタスク実行時間の
     *        補正を行う場合は true、そうでなければ false
     * @throws IllegalArgumentException 引数の内容が不正な場合
     */
    protected final void initialize(
        long newTime,
        long newPeriod,
        long newCount,
        //CWK2-0032MA 修正開始
        //long newCurrentCount
        long newCurrentCount,
        boolean newAdjustabilityOfNextTime,
        boolean newAdjustabilityOfCurrentTime
        //CWK2-0032MA 修正終了
    ) {

        if (initialized) {
            return;
        }

        // 不正な状態を保持しないよう引数の内容を検査する
        validate(newTime, newPeriod, newCount, newCurrentCount);

        time = newTime;
        period = newPeriod;
        count = newCount;
        currentCount = newCurrentCount;
        //CWK2-0032MA 追加開始
        adjustableNextTime = newAdjustabilityOfNextTime;
        adjustableCurrentTime = newAdjustabilityOfCurrentTime;
        //CWK2-0032MA 追加終了

        initialized = true;

    }

    /**
     * <p>[概 要] タスク実行時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 直列化可能なサブクラスが独自の直列化を行う場合に、このメソッドを
     *            呼び出してタスク実行時間を取得します。</p>
     * @return タスク実行時間
     */
    protected final long getTime() {
        return time;
    }

    /**
     * <p>[概 要] タスク実行間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 直列化可能なサブクラスが独自の直列化を行う場合に、このメソッドを
     *            呼び出してタスク実行間隔を取得します。</p>
     * @return タスク実行間隔
     */
    protected final long getPeriod() {
        return period;
    }

    /**
     * <p>[概 要] タスク実行回数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 直列化可能なサブクラスが独自の直列化を行う場合に、このメソッドを
     *            呼び出してタスク実行回数を取得します。</p>
     * @return タスク実行回数
     */
    protected final long getCount() {
        return count;
    }

    /**
     * <p>[概 要] 現在のタスク実行回数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 直列化可能なサブクラスが独自の直列化を行う場合に、このメソッドを
     *            呼び出して現在のタスク実行回数を取得します。</p>
     * @return 現在のタスク実行回数
     */
    protected final long getCurrentCount() {
        return currentCount;
    }

    /**
     * <p>[概 要] next メソッドにおいてタスク実行時間を補正するかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 直列化可能なサブクラスが独自の直列化を行う場合に、このメソッドを
     *            呼び出して現在の状態を取得します。</p>
     * <p>[履 歴] CWK2-0032MA 対応により追加。</p>
     * @return タスク実行時間を補正する場合は true、そうでなければ false
     */
    protected final boolean getAdjustabilityOfNextTime() {
        return adjustableNextTime;
    }

    /**
     * <p>[概 要] current メソッドにおいてタスク実行時間を補正するかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 直列化可能なサブクラスが独自の直列化を行う場合に、このメソッドを
     *            呼び出して現在の状態を取得します。</p>
     * <p>[履 歴] CWK2-0032MA 対応により追加。</p>
     * @return タスク実行時間を補正する場合は true、そうでなければ false
     */
    protected final boolean getAdjustabilityOfCurrentTime() {
        return adjustableCurrentTime;
    }

    /**
     * <p>[概 要] initialize メソッドで指定された引数の内容を検査します。</p>
     * <p>[詳 細] 以下のいずれかに該当する場合、引数の内容が不正であるとみなします。</p>
     * <ul>
     * <li>newTime &lt; MIN_TIME</li>
     * <li>newPeriod &lt; 0</li>
     * <li>newCount &lt; 0</li>
     * <li>newCurrentCount &lt; 0</li>
     * <li>newPeriod = 0 かつ newCount != 1</li>
     * <li>newCount &lt; newCurrentCount</li>
     * </ul>
     * <p>[備 考] 特にありません。</p>
     * @param newTime   この反復子に関連付けられたタスクの実行時間
     * @param newPeriod この反復子に関連付けられたタスクの実行間隔
     * @param newCount  この反復子に関連付けられたタスクの実行回数
     * @param newCurrentCount 現在のタスク実行回数
     * @throws IllegalArgumentException 引数の内容が不正な場合
     */
    private void validate(long newTime, long newPeriod, long newCount, long newCurrentCount) {

        if (newTime < MIN_TIME) {
            throw new IllegalArgumentException(
                "Invalid time : " + String.valueOf(newTime));
        }

        if (newPeriod < 0L) {
            throw new IllegalArgumentException(
                "Negative period : " + String.valueOf(newPeriod));
        }

        if (newCount < 0L) {
            throw new IllegalArgumentException(
                "Negative count : " + String.valueOf(newCount));
        }

        if (newCurrentCount < 0L) {
            throw new IllegalArgumentException(
                "Negative current count : " + String.valueOf(newCurrentCount));
        }

        if ((newPeriod == 0L) && (newCount != 1L)) {
            throw new IllegalArgumentException("Mismatched period and count : "
                + String.valueOf(newPeriod) + ", " + String.valueOf(newCount));
        }

        if ((newCount > 0) && (newCount < newCurrentCount)) {
            throw new IllegalArgumentException("Mismatched count and current count : "
                + String.valueOf(newCount) + ", " + String.valueOf(newCurrentCount));
        }

    }

    /**
     * <p>[概 要] この反復子が初期化されているかどうかを確認します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws IllegalStateException この反復子が初期化されていない場合
     */
    private void checkInit() {

        if (!initialized) {
            throw new IllegalStateException("This object is not initialized");
        }

    }

    /**
     * <p>[概 要] タスク実行時間を補正します。</p>
     * <p>[詳 細] タスク実行時間が過去の時間、かつタスク実行間隔 &gt; 0 の場合に
     *            タスク実行時間が未来の時間になるよう補正を行います。</p>
     * <p>[備 考] 補正そのものの計算式についてはクラス説明を参照して下さい。</p>
     */
    //CWK2-0032MA 修正行
    //private void forwardTime() {
    private void adjustExecutionTime() {

        long currentTime = System.currentTimeMillis();

        if (time >= currentTime) {
            return;
        }

        if (period == 0L) {
            return;
        }

        time = time + (period * (((currentTime - time) / period) + 1));

    }

}

/*
 * $Log: AbstractScheduleIterator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
