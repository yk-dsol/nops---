package jp.co.ntt_f.ops.base.message.eis.items;

import java.util.Arrays;

import jp.co.ntt_f.ops.base.message.eis.conversion.IByteArrayDecoder;
import jp.co.ntt_f.ops.base.message.eis.conversion.IStringEncoder;
import jp.co.ntt_f.ops.base.message.eis.conversion.JIS0201Decoder;
import jp.co.ntt_f.ops.base.message.eis.conversion.JIS0201Encoder;

/**
 * <p>[概 要] シングルバイト文字列の電文項目を表現するクラスの骨格実装です。</p>
 * <p>[詳 細] 電文項目の値について String による表現と、バイト配列による表現の
 *            2 つの表現を内部で保持します。</p>
 * <p>[備 考] (以下を参照)</p>
 * <ol type="1">
 * <li>このクラスでは可変長のシングルバイト文字列はサポートしません。</li>
 * <li>文字列のエンコーディングについては JIS0201 を使用します。</li>
 * </ol>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractSingleByteStringItem extends AbstractAtomicItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractSingleByteStringItem.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 文字列のデコーダです。
     */
    private static final IByteArrayDecoder DECODER = new JIS0201Decoder();

    /**
     * 文字列のエンコーダです。
     */
    private static final IStringEncoder ENCODER = new JIS0201Encoder();

    /**
     * 電文項目の値です。
     */
    protected String value;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 直列化可能なサブクラスのために用意されています。</p>
     * <p>[備 考] 通常、このコンストラクタは使用されません。</p>
     */
    protected AbstractSingleByteStringItem() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] バイト配列のサイズのみを指定してインスタンスを初期化します。
     *            この場合、電文項目の値は null となります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSize バイト配列のサイズ
     * @throws IllegalArgumentException newSize がゼロ以下の場合
     */
    protected AbstractSingleByteStringItem(int newSize) {
        this(newSize, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] バイト配列のサイズと電文項目の値を指定してインスタンスを
     *            初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSize バイト配列のサイズ
     * @param newValue 電文項目の値
     * @throws IllegalArgumentException newSize がゼロ以下の場合、または newValue から
     *         求めた文字列のサイズが newSize を超えている場合
     */
    protected AbstractSingleByteStringItem(int newSize, String newValue) {
        super(newSize);
        updateValue(newValue);
    }

    /**
     * <p>[概 要] 電文項目の値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文項目の値
     */
    public final String getValue() {
        return value;
    }

    /**
     * <p>[概 要] 電文項目の値が null かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return null なら true、そうでなければ false
     */
    public boolean isNull() {
        return (value == null);
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 電文項目の値をそのまま返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {
        return value;
    }

    /**
     * <p>[概 要] 電文項目の値を更新します。</p>
     * <p>[詳 細] String による表現とバイト配列による表現の両方を更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newValue 電文項目の値
     * @throws IllegalArgumentException value から求めた文字列のサイズが内部で
     *         保持しているバイト配列のサイズを超えている場合
     */
    protected final void updateValue(String newValue) {

        byte[] newBytes = null;

        if ((newValue != null) && (newValue.length() > 0)) {
            newBytes = ENCODER.encode(newValue);

            if (newBytes.length > bytes.length) {
                throw new IllegalArgumentException(
                    "Overflowed : size = " + bytes.length + ", value = " + newValue);
            }
        } else {
            newBytes = new byte[bytes.length];
            Arrays.fill(newBytes, NUL);
        }

        Arrays.fill(bytes, NUL);
        System.arraycopy(newBytes, 0, bytes, 0, newBytes.length);
        value = newValue;

    }

    /**
     * <p>[概 要] 電文項目の値を更新します。</p>
     * <p>[詳 細] バイト配列による表現と String による表現の両方を更新します。</p>
     * <p>[備 考] バイト配列に 0x00 が出現した場合、その文字コード以降の内容は
     *            全て切り捨てられます。</p>
     * @param newBytes バイト配列で表現された電文項目の値
     * @throws IllegalArgumentException bytes が null の場合、または bytes.length が
     *         内部で保持しているバイト配列のサイズを超えている場合
     */
    protected final void updateByteArray(byte[] newBytes) {

        if (newBytes == null) {
            throw new IllegalArgumentException("Null bytes");
        }

        int size = newBytes.length;

        if (size != bytes.length) {
            throw new IllegalArgumentException("Invalid newBytes.length : " + size);
        }

        int i = 0;

        for (; i < size; i++) {
            if (newBytes[i] == NUL) {
                break;
            }
        }

        String newValue = null;

        if (i > 0) {
            byte[] buffer = new byte[i];
            System.arraycopy(newBytes, 0, buffer, 0, i);
            newValue = DECODER.decode(buffer);
        }

        Arrays.fill(bytes, NUL);
        System.arraycopy(newBytes, 0, bytes, 0, i);
        value = newValue;

    }

}

/*
 * $Log: AbstractSingleByteStringItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
