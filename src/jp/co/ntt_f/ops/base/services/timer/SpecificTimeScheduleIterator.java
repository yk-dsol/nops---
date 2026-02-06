package jp.co.ntt_f.ops.base.services.timer;

import java.io.InvalidObjectException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Date;

/**
 * <p>[概 要] 特定の時間を基点とするタスク実行時間の反復子です。</p>
 * <p>[詳 細] スケジューラに登録されるタスクが特定の時間から開始されるタスクの場合、
 *            そのタスクはこの反復子と関連付けられます。</p>
 * <p>[備 考] この反復子はデフォルトで next メソッドにおけるタスク実行時間の補正を
 *            サポートします。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0032MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/08/10 重井 真 CWK2-0032MA 故障対応
 */
public final class SpecificTimeScheduleIterator
    extends AbstractScheduleIterator
    implements Serializable
{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SpecificTimeScheduleIterator.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このオブジェクトのストリーム一意識別子です。
     */
    //CWK2-0032MA 削除行
    //private static final long serialVersionUID = 5697002937887283304L;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] この反復子に関連付けられるタスクが、特定の時間に一度だけ実行される
     *            タスクであれば、このコンストラクタでインスタンスを生成して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @param time この反復子に関連付けられるタスクの実行時間
     * @throws IllegalArgumentException 引数の内容が不正な場合
     */
    public SpecificTimeScheduleIterator(Date time) {
        this(time, new SimpleTimeSpan(), 1L);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] この反復子に関連付けられるタスクが、特定の時間から一定の間隔で無限に
     *            繰り返し実行されるタスクであれば、このコンストラクタでインスタンスを
     *            生成して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @param firstTime この反復子に関連付けられるタスクの初回実行時間
     * @param period この反復子に関連付けられるタスクの実行間隔
     * @throws IllegalArgumentException 引数の内容が不正な場合
     */
    public SpecificTimeScheduleIterator(Date firstTime, ITimeSpan period) {
        this(firstTime, period, 0L);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] この反復子に関連付けられるタスクが、特定の時間から一定の間隔、かつ
     *            任意の回数だけ繰り返し実行されるタスクであれば、このコンストラクタで
     *            インスタンスを生成して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @param firstTime この反復子に関連付けられるタスクの初回実行時間
     * @param period この反復子に関連付けられるタスクの実行間隔
     * @param count  この反復子に関連付けられるタスクの実行回数
     * @throws IllegalArgumentException 引数の内容が不正な場合
     */
    public SpecificTimeScheduleIterator(Date firstTime, ITimeSpan period, long count) {
        super(firstTime.getTime(), period.toMillis(), count);
        //CWK2-0032MA 追加行
        setAdjustabilityOfNextTime(true);
    }

    /**
     * <p>[概 要] next メソッドでタスク実行時間を補正するかどうかを返します。</p>
     * <p>[詳 細] タスク実行時間の補正をサポートするため常に true を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0032MA 対応により削除。</p>
     * @return 常に true
     */
    //protected boolean requiresForwarding() {
    //    return true;
    //}

    /**
     * <p>[概 要] 直列化されたオブジェクトの内容を復元します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param in 入力ストリーム
     * @throws IOException 入力に関連する例外が発生した場合
     * @throws ClassNotFoundException 直列化されたオブジェクトのクラスが見つからなかった場合
     */
    private void readObject(ObjectInputStream in)
        throws IOException, ClassNotFoundException
    {

        in.defaultReadObject();

        long time = in.readLong();
        long period = in.readLong();
        long count = in.readLong();
        long currentCount = in.readLong();
        //CWK2-0032MA 追加開始
        boolean adjustableNextTime = in.readBoolean();
        boolean adjustableCurrentTime = in.readBoolean();
        //CWK2-0032MA 追加終了

        try {
            //CWK2-0032MA 修正開始
            //initialize(time, period, count, currentCount);
            initialize(
                time,
                period,
                count,
                currentCount,
                adjustableNextTime,
                adjustableCurrentTime
            );
            //CWK2-0032MA 修正終了
        } catch (IllegalArgumentException iaEx) {
            throw new InvalidObjectException(iaEx.getMessage());
        }

    }

    /**
     * <p>[概 要] オブジェクトの内容を直列化します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param out 出力ストリーム
     * @serialData スーパークラスで定義されている以下のフィールド
     * <ol type="1">
     * <li>タスク実行時間</li>
     * <li>タスク実行間隔</li>
     * <li>タスク実行回数</li>
     * <li>現在のタスク実行回数</li>
     * <li>next メソッドにおいてタスク実行時間を補正するかどうかを示す boolean 値</li>
     * <li>current メソッドにおいてタスク実行時間を補正するかどうかを示す boolean 値</li>
     * </ol>
     * @throws IOException 出力に関連する例外が発生した場合
     */
    private void writeObject(ObjectOutputStream out) throws IOException {

        out.defaultWriteObject();

        out.writeLong(getTime());
        out.writeLong(getPeriod());
        out.writeLong(getCount());
        out.writeLong(getCurrentCount());
        //CWK2-0032MA 追加開始
        out.writeBoolean(getAdjustabilityOfNextTime());
        out.writeBoolean(getAdjustabilityOfCurrentTime());
        //CWK2-0032MA 追加終了

    }

}

/*
 * $Log: SpecificTimeScheduleIterator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
