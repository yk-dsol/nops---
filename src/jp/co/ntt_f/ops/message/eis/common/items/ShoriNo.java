package jp.co.ntt_f.ops.message.eis.common.items;

import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;


/**
 * <p>[概 要] 処理番号を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 */
public final class ShoriNo extends AbstractByteItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ShoriNo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Null オブジェクトです。
     */
    public static final ShoriNo NULL = new ShoriNo();

    /**
     * バイト配列のサイズです。
     */
    public static final int SIZE = 1;

    /**
     * 処理番号の最大値①です。
     */
    private static final byte MAX1 = 0x39;

    /**
     * 処理番号の最小値①です。
     */
    private static final byte MIN1 = 0x30;

    /**
     * 処理番号の最大値②です。
     */
    private static final byte MAX2 = 0x6F;

    /**
     * 処理番号の最小値②です。
     */
    private static final byte MIN2 = 0x3A;

    /**
     * 処理番号の最大値③です。
     */
    private static final byte MAX3 = (byte) 0xB8;

    /**
     * 処理番号の最小値③です。
     */
    private static final byte MIN3 = (byte) 0xB1;

    /**
     * 処理番号の最大値④です。
     */
    private static final byte MAX4 = (byte) 0xEF;

    /**
     * 処理番号の最小値④です。
     */
    private static final byte MIN4 = (byte) 0xBA;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ShoriNo() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNoMure 処理番号
     */
    public ShoriNo(byte newShoriNoMure) {
        super(newShoriNoMure);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNoMure 処理番号
     */
    public ShoriNo(String newShoriNoMure) {
        super((byte) Integer.parseInt(newShoriNoMure, 16));
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new ShoriNo();
    }

    /**
     * <p>[概 要] 処理番号が範囲内であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 範囲内なら true、範囲外なら false
     * @see jp.co.ntt_f.ops.base.message.eis.IValidatable#isValid()
     */
    public boolean isValid() {
        return ((value >= MIN1 && value <= MAX1)
                        || (value >= MIN2 && value <= MAX2)
                        || (value >= MIN3 && value <= MAX3) || (value >= MIN4 && value <= MAX4));
    }

    /**
     * <p>[概 要] この電文項目の値をDBの型に変換して返します。</p>
     * <p>[詳 細] HEXを10進数に変えるわけではなく、HEXの形のままStringに変換します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public String toDBValue() {
        int n = value;
        if (n < 0) {
            n += 256;
        }
        if (n < 16) {
            return "0" + Integer.toHexString(n).toUpperCase();
        } else {
            return Integer.toHexString(n).toUpperCase();
        }
    }
}
/*
 * $Log: ShoriNo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
