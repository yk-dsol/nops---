package jp.co.ntt_f.ops.message.eis.common.items;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;

import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractBCDItem;

/**
 * <p>[概 要] 時計情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class ClockInfo extends AbstractBCDItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ClockInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Null オブジェクトです。
     */
    public static final ClockInfo NULL = new ClockInfo();

    /**
     * バイト配列のサイズです。
     */
    public static final int SIZE = 7;

    /**
     * 時計情報のフォーマットです。
     */
    private final SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ClockInfo() {
        super(SIZE);
        df.setLenient(false);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 時計情報の書式は YYYYMMDDhhmmss とします。</p>
     * @param clockInfo 時計情報
     */
    public ClockInfo(String clockInfo) {
        super(SIZE, clockInfo);
        df.setLenient(false);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 時計情報の書式は YYYYMMDDhhmmss とします。</p>
     * @param clockInfo 時計情報
     */
    public ClockInfo(Timestamp clockInfo) {
        super(SIZE);
        df.setLenient(false);
        updateValue(df.format(clockInfo));
    }

    /**
     * <p>[概 要] 内部で保有する値の妥当性を検証します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正しい値なら true、そうでなければ false
     */
    public boolean isValid() {

        if (isNull()) {
            return false;
        } else {
            Date date = df.parse(value, new ParsePosition(0));
            return (date != null);
        }
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new ClockInfo();
    }

    /**
     * <p>[概 要] 時計情報をTimestamp型に変換して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public Timestamp toDBValue() {
        try {
            return new Timestamp(df.parse(value).getTime());
        } catch (ParseException e) {
            // 起こりえないがロジック上記述しなくてはいけないので
            // nullを返却します。
            return null;
        }
    }

}

/*
 * $Log: ClockInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
