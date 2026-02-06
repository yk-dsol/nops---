package jp.co.ntt_f.ops.base.message.eis.items;

import java.text.DecimalFormat;
import java.util.Arrays;

import jp.co.ntt_f.ops.base.message.eis.conversion.IByteArrayDecoder;
import jp.co.ntt_f.ops.base.message.eis.conversion.IStringEncoder;
import jp.co.ntt_f.ops.base.message.eis.conversion.JIS0201Decoder;
import jp.co.ntt_f.ops.base.message.eis.conversion.JIS0201Encoder;

/**
 * <p>[概 要] 数値文字列の電文項目を表現するクラスの骨格実装です。</p>
 * <p>[詳 細] EIS では数値文字列、サーバでは整数として扱う項目についての骨格実装です。
 *            電文項目の値について整数値 (int) による表現と、バイト配列による表現の
 *            2 つの表現を内部で保持します。</p>
 * <p>[備 考] (下記を参照)</p>
 * <ol type="1">
 * <li>このクラスでは負の値は取り扱いません。</li>
 * <li>数値文字列のエンコーディングについては JIS0201 を使用します。</li>
 * </ol>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractNumericStringItem extends AbstractAtomicItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractNumericStringItem.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 数値文字列のデコーダです。
     */
    private static final IByteArrayDecoder DECODER = new JIS0201Decoder();

    /**
     * 数値文字列のエンコーダです。
     */
    private static final IStringEncoder ENCODER = new JIS0201Encoder();

    /**
     * 電文項目の値です。
     */
    protected int value;

    /**
     * 数値文字列のフォーマットです。
     */
    private DecimalFormat decFormat;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 直列化可能なサブクラスのために用意されています。</p>
     * <p>[備 考] 通常、このコンストラクタは使用されません。</p>
     */
    protected AbstractNumericStringItem() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] バイト配列のサイズのみを指定してインスタンスを初期化します。
     *            この場合、電文項目の値はゼロとなります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSize バイト配列のサイズ
     * @throws IllegalArgumentException newSize がゼロ以下の場合
     */
    protected AbstractNumericStringItem(int newSize) {
        this(newSize, 0);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] バイト配列のサイズと電文項目の値を指定してインスタンスを
     *            初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSize バイト配列のサイズ
     * @param newValue 電文項目の値
     * @throws IllegalArgumentException newSize がゼロ以下の場合、newValue が負の値の場合、
     *         newValue から求めた数値文字列のサイズが newSize と一致しない場合のいずれか
     */
    protected AbstractNumericStringItem(int newSize, int newValue) {

        super(newSize);

        char[] chars = new char[newSize];
        Arrays.fill(chars, '0');
        decFormat = new DecimalFormat(new String(chars));

        updateValue(newValue);

    }

    /**
     * <p>[概 要] 電文項目の値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文項目の値
     */
    public final int getValue() {
        return value;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] フォーマットされた数値文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {
        return decFormat.format(value);
    }

    /**
     * <p>[概 要] 電文項目の値を更新します。</p>
     * <p>[詳 細] 整数値 (int) による表現とバイト配列による表現の両方を更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newValue 電文項目の値
     * @throws IllegalArgumentException value が負の値の場合、または value から求めた
     *         数値文字列のサイズが内部で保持しているバイト配列のサイズと一致しない場合
     * @throws IllegalStateException value をエンコードできなかった場合
     */
    protected final void updateValue(int newValue) {

        if (newValue < 0) {
            throw new IllegalArgumentException("Negative value : " + newValue);
        }

        String s = decFormat.format(newValue);
        byte[] newBytes = ENCODER.encode(s);

        if (newBytes.length != bytes.length) {
            throw new IllegalArgumentException(
                "Overflowed : size = " + bytes.length + ", value = " + s);
        }

        System.arraycopy(newBytes, 0, bytes, 0, newBytes.length);
        value = newValue;

    }

    /**
     * <p>[概 要] 電文項目の値を更新します。</p>
     * <p>[詳 細] バイト配列による表現と整数値 (int) による表現の両方を更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBytes バイト配列で表現された電文項目の値
     * @throws IllegalArgumentException bytes が null の場合、bytes.length が内部で
     *         保持しているバイト配列のサイズと一致しない場合、bytes の内容が数値
     *         文字列でない場合、bytes の内容が負の値の場合のいずれか
     * @throws IllegalStateException bytes をデコードできなかった場合
     */
    protected final void updateByteArray(byte[] newBytes) {

        if (newBytes == null) {
            throw new IllegalArgumentException("Null bytes");
        }

        if (newBytes.length != this.bytes.length) {
            throw new IllegalArgumentException(
                "Invalid newBytes.length : " + newBytes.length);
        }

        String s = DECODER.decode(newBytes);

        int newValue = 0;

        try {
            newValue = Integer.parseInt(s);
        } catch (NumberFormatException nfEx) {
            throw new IllegalArgumentException(
                "Could not convert to an integer value : " + s);
        }

        if (newValue < 0) {
            throw new IllegalArgumentException("Negative value : " + newValue);
        }

        System.arraycopy(newBytes, 0, bytes, 0, newBytes.length);
        value = newValue;

    }

}

/*
 * $Log: AbstractNumericStringItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
