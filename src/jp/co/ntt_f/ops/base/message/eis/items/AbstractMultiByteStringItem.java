package jp.co.ntt_f.ops.base.message.eis.items;

import java.util.Arrays;

import jp.co.ntt_f.ops.base.message.eis.conversion.IByteArrayDecoder;
import jp.co.ntt_f.ops.base.message.eis.conversion.IStringEncoder;
import jp.co.ntt_f.ops.base.message.eis.conversion.MS932Decoder;
import jp.co.ntt_f.ops.base.message.eis.conversion.MS932Encoder;

/**
 * <p>[概 要] マルチバイト文字列の電文項目を表現するクラスの骨格実装です。</p>
 * <p>[詳 細] 電文項目の値について String による表現と、バイト配列による表現の
 *            2 つの表現を内部で保持します。</p>
 * <p>[備 考] (以下を参照)</p>
 * <ol type="1">
 * <li>バイト配列のデコーダと文字列のエンコーダは外部から受け取ります。
 *     これは MURE/IMRE とのインターフェースで使用される電文項目と、ノード間の
 *     インターフェースで使用される電文項目ではデコード、およびエンコーダの
 *     仕様が異なるためです。</li>
 * <li>デコーダとエンコーダが異なる場合、その項目では電文項目の値についての
 *     ラウンドトリップ変換が不可能となる点に注意して下さい。</li>
 * <li>このクラスでは可変長のマルチバイト文字列はサポートしません。</li>
 * </ol>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractMultiByteStringItem extends AbstractAtomicItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMultiByteStringItem.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * バイト配列のデフォルトデコーダです。
     */
    protected static final IByteArrayDecoder DEFAULT_DECODER = new MS932Decoder();

    /**
     * 文字列のデフォルトエンコーダです。
     */
    protected static final IStringEncoder DEFAULT_ENCODER = new MS932Encoder();

    /**
     * バイト配列のデコーダです。
     */
    protected IByteArrayDecoder decoder;

    /**
     * 文字列のエンコーダです。
     */
    protected IStringEncoder encoder;

    /**
     * 電文項目の値です。
     */
    protected String value;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 直列化可能なサブクラスのために用意されています。</p>
     * <p>[備 考] 通常、このコンストラクタは使用されません。</p>
     */
    protected AbstractMultiByteStringItem() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] バイト配列のサイズのみを指定してインスタンスを初期化します。</p>
     * <p>[備 考] this(<code>newSize, null, DEFAULT_DECODER, DEFAULT_ENCODER</code>)へ
     *            処理を委譲します。</p>
     * @param newSize バイト配列のサイズ
     * @throws IllegalArgumentException newSize がゼロ以下の場合
     */
    protected AbstractMultiByteStringItem(int newSize) {
        this(newSize, null, DEFAULT_DECODER, DEFAULT_ENCODER);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] バイト配列のサイズと電文項目の値を指定してインスタンスを
     *            初期化します。</p>
     * <p>[備 考] this(<code>newSize, newValue, DEFAULT_DECODER, DEFAULT_ENCODER</code>)へ
     *            処理を委譲します。</p>
     * @param newSize バイト配列のサイズ
     * @param newValue 電文項目の値
     * @throws IllegalArgumentException newSize がゼロ以下、または newValue から求めた
     *         文字列のサイズが newSize を超えている場合
     */
    protected AbstractMultiByteStringItem(int newSize, String newValue) {
        this(newSize, newValue, DEFAULT_DECODER, DEFAULT_ENCODER);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] バイト配列のサイズ、電文項目の値、バイト配列のデコーダ、文字列の
     *            エンコーダを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSize バイト配列のサイズ
     * @param newValue 電文項目の値
     * @param newDecoder バイト配列のデコーダ
     * @param newEncoder 文字列のエンコーダ
     * @throws IllegalArgumentException newSize がゼロ以下の場合、newDecoder が null の場合、
     *         newEncoder が null の場合、newValue から求めた文字列のサイズが newSize を
     *         超えている場合のいずれか
     */
    protected AbstractMultiByteStringItem(
        int newSize,
        String newValue,
        IByteArrayDecoder newDecoder,
        IStringEncoder newEncoder
    ) {

        super(newSize);

        if (newDecoder == null) {
            throw new IllegalArgumentException("Null decoder");
        }

        if (newEncoder == null) {
            throw new IllegalArgumentException("Null encoder");
        }

        decoder = newDecoder;
        encoder = newEncoder;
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
            newBytes = encoder.encode(newValue);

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
     * <p>[詳 細] バイト配列による表現と String による表現の両方を更新します。
     *            具体的には、バイト配列の内容をデコーダを用いてデコードした後、
     *            その結果で updateValue(<code>value</code>) へ処理を委譲します。</p>
     * <p>[備 考] バイト配列に 0x00(NUL) が出現した場合、NUL 文字以降の内容は
     *            全て切り捨てられます。</p>
     * @param newBytes バイト配列で表現された電文項目の値
     * @throws IllegalArgumentException bytes が null の場合、bytes.length が内部で
     *         保持しているバイト配列のサイズと一致しない場合、value から求めた文字列の
     *         サイズが内部で保持しているバイト配列のサイズを超えている場合のいずれか
     */
    protected final void updateByteArray(byte[] newBytes) {

        if (newBytes == null) {
            throw new IllegalArgumentException("Null bytes");
        }

        if (newBytes.length > bytes.length) {
            throw new IllegalArgumentException(
                "Invalid newBytes.length : " + newBytes.length);
        }

        int i = 0;

        for (; i < newBytes.length; i++) {
            if (newBytes[i] == NUL) {
                break;
            }
        }

        String newValue = null;

        if (i > 0) {
            byte[] decodeBuffer = new byte[i];
            System.arraycopy(newBytes, 0, decodeBuffer, 0, i);
            newValue = decoder.decode(decodeBuffer);
        }

        updateValue(newValue);

    }

}

/*
 * $Log: AbstractMultiByteStringItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
