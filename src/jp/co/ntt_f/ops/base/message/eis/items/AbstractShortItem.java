package jp.co.ntt_f.ops.base.message.eis.items;

import jp.co.ntt_f.ops.base.message.eis.util.DecodeUtil;
import jp.co.ntt_f.ops.base.message.eis.util.EncodeUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 整数値 (short) の電文項目を表現するクラスの骨格実装です。</p>
 * <p>[詳 細] 電文項目の値について short による表現と、バイト配列による表現の
 *            2 つの表現を内部で保持します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractShortItem extends AbstractAtomicItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractShortItem.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 電文項目のサイズです。
     */
    private static final int SIZE = 2;

    /**
     * 電文項目の値です。
     */
    protected short value;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] このコンストラクタを用いてインスタンスを生成した場合、電文項目の値は
     *            NullValueConstants.SHORT_NULL に設定されます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractShortItem() {
        this(NullValueConstants.SHORT_NULL);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 電文項目の値を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newValue 電文項目の値
     */
    protected AbstractShortItem(short newValue) {
        super(SIZE);
        updateValue(newValue);
    }

    /**
     * <p>[概 要] 電文項目の値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文項目の値
     */
    public final short getValue() {
        return value;
    }

    /**
     * <p>[概 要] 電文項目の値が null かどうかを返します。</p>
     * <p>[詳 細] 電文項目の値が NullValueConstants.SHORT_NULL と等しい場合は
     *            null とみなします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return null なら true、そうでなければ false
     */
    public boolean isNull() {
        return (value == NullValueConstants.SHORT_NULL);
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] String.valueOf(int) の結果を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {
        return String.valueOf(value);
    }

    /**
     * <p>[概 要] 電文項目の値を更新します。</p>
     * <p>[詳 細] 整数値 (short) による表現とバイト配列による表現の両方を更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newValue 電文項目の値
     */
    protected final void updateValue(short newValue) {

        byte[] newBytes = EncodeUtil.shortToByteArray(newValue);

        System.arraycopy(newBytes, 0, bytes, 0, SIZE);
        value = newValue;

    }

    /**
     * <p>[概 要] 電文項目の値を更新します。</p>
     * <p>[詳 細] バイト配列による表現と整数値 (short) による表現の両方を更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBytes バイト配列で表現された電文項目の値
     * @throws IllegalArgumentException bytes が null の場合、または bytes.length が
     *         内部で保持しているバイト配列のサイズと一致しない場合
     */
    protected final void updateByteArray(byte[] newBytes) {

        short newValue = DecodeUtil.byteArrayToShort(newBytes);

        System.arraycopy(newBytes, 0, bytes, 0, SIZE);
        value = newValue;

    }

}

/*
 * $Log: AbstractShortItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
