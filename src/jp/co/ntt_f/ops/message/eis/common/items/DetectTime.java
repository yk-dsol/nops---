package jp.co.ntt_f.ops.message.eis.common.items;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;

import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractBCDItem;

/**
 * <p>[概 要] 検出時刻を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
public final class DetectTime extends AbstractBCDItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DetectTime.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Null オブジェクトです。
     */
    public static final DetectTime NULL = new DetectTime();

    /**
     * バイト配列のサイズです。
     */
    public static final int SIZE = 2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DetectTime() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 検出時刻の書式は HHmm とします。</p>
     * @param detectTime 検出時刻
     */
    public DetectTime(String detectTime) {
        super(SIZE, detectTime);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new DetectTime();
    }

    /**
     * <p>[概 要] 内部で保有する値の妥当性を検証します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正しい値なら true、そうでなければ false
     */
    public boolean isValid() {

        DateFormat format = new SimpleDateFormat("HHmm");
        format.setLenient(false);

        if (isNull()) {
            return false;
        } else {
            Date date = format.parse(value, new ParsePosition(0));
            return (date != null);
        }
    }

}

/*
 * $Log: DetectTime.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
