package jp.co.ntt_f.ops.message.eis.common.items;

import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractSingleByteStringItem;


/**
 * <p>[概 要] ゾーン番号を表現するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public final class ZoneNo extends AbstractSingleByteStringItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ZoneNo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * バイト配列のサイズです。
     */
    private static final int SIZE = 1;

    /**
     * Null オブジェクトです。
     */
    public static final ZoneNo NULL = new ZoneNo();

    /**
     * ゾーン番号の最大値です。
     */
    private static final int MIN = 1;

    /**
     * ゾーン番号の最小値です。
     */
    private static final int MAX = 5;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ZoneNo() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param zoneNo ゾーン番号
     */
    public ZoneNo(String zoneNo) {
        super(SIZE, zoneNo);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new ZoneNo();
    }

    /**
     * <p>[概 要] ゾーン番号が範囲内(1～5)であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 範囲内なら true、範囲外なら false
     * @see jp.co.ntt_f.ops.base.message.eis.IValidatable#isValid()
     */
    public boolean isValid() {
        return (Integer.parseInt(value) >= MIN && Integer.parseInt(value) <= MAX);
    }
}

/*
 * $Log: ZoneNo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
