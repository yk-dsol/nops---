package jp.co.ntt_f.ops.base.services.timer;

/**
 * <p>[概 要] ドメイン共通として提供する ITimeSpan の実装です。</p>
 * <p>[詳 細] 日数、時間数、分数、秒数の単位、およびこれらの組み合わせで
 *            表現される時間間隔の指定をサポートします。</p>
 * <p>[備 考] (以下を参照)</p>
 * <ol type="1">
 * <li>このクラスでは負の値で表現される時間間隔はサポートしません。
 *     日数、時間数、分数、秒数に負の値が指定された場合は IllegalArgumentException が
 *     スローされます。</li>
 * <li>このクラスでは時間間隔の指定に厳密さを求めません。
 *     これは、2 日 32 時間 70 分 130 秒といった時間間隔を指定しても、このクラスは
 *     何ら例外をスローせず正常に動作することを意味します。
 *     時間間隔の厳密さを保証するのは、このクラスの利用者の責任とします。</li>
 * </ol>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class SimpleTimeSpan implements ITimeSpan, Comparable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SimpleTimeSpan.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 1 秒をミリ秒で表した値です。
     */
    private static final long SECOND_FACTOR = 1000L;

    /**
     * 1 分をミリ秒で表した値です。
     */
    private static final long MINUTE_FACTOR = 60L * SECOND_FACTOR;

    /**
     * 1 時間をミリ秒で表した値です。
     */
    private static final long HOUR_FACTOR = MINUTE_FACTOR * 60L;

    /**
     * 1 日をミリ秒で表した値です。
     */
    private static final long DAY_FACTOR = HOUR_FACTOR * 24L;

    /**
     * 日数です。
     */
    private final int days;

    /**
     * 時間数です。
     */
    private final int hours;

    /**
     * 分数です。
     */
    private final int minutes;

    /**
     * 秒数です。
     */
    private final int seconds;

    /**
     * 時間間隔をミリ秒で表した値です。
     */
    private final long millis;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] このコンストラクタで表される時間間隔はゼロになります。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SimpleTimeSpan() {
        this(0, 0, 0, 0);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 引数で指定された時間間隔を保持します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDays    日数
     * @param newHours   時間数
     * @param newMinutes 分数
     * @param newSeconds 秒数
     * @throws IllegalArgumentException 引数の内容が不正な場合
     */
    public SimpleTimeSpan(int newDays, int newHours, int newMinutes, int newSeconds) {

        validate(newDays, newHours, newMinutes, newSeconds);

        this.days = newDays;
        this.hours = newHours;
        this.minutes = newMinutes;
        this.seconds = newSeconds;

        this.millis
            = ((days * DAY_FACTOR)
            +  (hours * HOUR_FACTOR)
            +  (minutes * MINUTE_FACTOR)
            +  (seconds * SECOND_FACTOR));

    }

    /**
     * <p>[概 要] 日数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 日数
     */
    public int getDays() {
        return days;
    }

    /**
     * <p>[概 要] 時間数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間数
     */
    public int getHours() {
        return hours;
    }

    /**
     * <p>[概 要] 分数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 分数
     */
    public int getMinutes() {
        return minutes;
    }

    /**
     * <p>[概 要] 秒数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 秒数
     */
    public int getSeconds() {
        return seconds;
    }

    /**
     * <p>[概 要] 時間間隔をミリ秒で表した値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間間隔をミリ秒で表した値
     */
    public long toMillis() {
        return millis;
    }

    /**
     * <p>[概 要] このオブジェクトと他のオブジェクトが等しいかどうかを示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param o 比較対象のオブジェクト
     * @return このオブジェクトと等しい場合は true、そうでなければ false
     */
    public boolean equals(Object o) {

        if (o == this) {
            return true;
        }

        if (!(o instanceof SimpleTimeSpan)) {
            return false;
        }

        SimpleTimeSpan timeSpan = (SimpleTimeSpan)o;

        return (millis == timeSpan.millis);

    }

    /**
     * <p>[概 要] オブジェクトのハッシュコード値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトのハッシュコード値
     */
    public int hashCode() {

        int result = 17;

        result = 37 * result + (int)(millis ^ (millis >>> 32));

        return result;

    }

    /**
     * <p>[概 要] このオブジェクトと指定されたオブジェクトの順序を比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param o 比較対象のオブジェクト
     * @return このオブジェクトが指定されたオブジェクトより小さい場合は負の整数、
     *         等しい場合はゼロ、大きい場合は正の整数
     * @throws ClassCastException 指定されたオブジェクトの型が原因で、このオブジェクトと
     *         比較できない場合
     */
    public int compareTo(Object o) {

        SimpleTimeSpan timeSpan = (SimpleTimeSpan)o;

        if (millis < timeSpan.millis) {
            return -1;
        }

        if (millis > timeSpan.millis) {
            return 1;
        }

        return 0;

    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("days=");
        sb.append(String.valueOf(days));
        sb.append(", hours=");
        sb.append(String.valueOf(hours));
        sb.append(", minutes=");
        sb.append(String.valueOf(minutes));
        sb.append(", seconds=");
        sb.append(String.valueOf(seconds));
        sb.append(", millis=");
        sb.append(String.valueOf(millis));

        return new String(sb);

    }

    /**
     * <p>[概 要] インスタンス生成時に指定された引数の内容を検査します。</p>
     * <p>[詳 細] 以下のいずれかに該当する場合、引数の内容が不正であるとみなします。</p>
     * <ul>
     * <li>days &lt; 0</li>
     * <li>hours &lt; 0</li>
     * <li>minutes &lt; 0</li>
     * <li>seconds &lt; 0</li>
     * </ul>
     * <p>[備 考] 特にありません。</p>
     * @param newDays    日数
     * @param newHours   時間数
     * @param newMinutes 分数
     * @param newSeconds 秒数
     * @throws IllegalArgumentException 引数の内容が不正な場合
     */
    private void validate(int newDays, int newHours, int newMinutes, int newSeconds) {

        if (newDays < 0) {
            throw new IllegalArgumentException(
                "Negative days : " + String.valueOf(newDays));
        }

        if (newHours < 0) {
            throw new IllegalArgumentException(
                "Negative hours : " + String.valueOf(newHours));
        }

        if (newMinutes < 0) {
            throw new IllegalArgumentException(
                "Negative minutes : " + String.valueOf(newMinutes));
        }

        if (newSeconds < 0) {
            throw new IllegalArgumentException(
                "Negative seconds : " + String.valueOf(newSeconds));
        }

    }

}

/*
 * $Log: SimpleTimeSpan.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
