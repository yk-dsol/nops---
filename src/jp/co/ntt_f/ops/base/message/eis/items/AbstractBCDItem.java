package jp.co.ntt_f.ops.base.message.eis.items;

import java.util.Arrays;

import jp.co.ntt_f.ops.base.message.eis.util.DecodeUtil;
import jp.co.ntt_f.ops.base.message.eis.util.EncodeUtil;

/**
 * <p>[概 要] BCD (Binary Coded Decimal) の電文項目を表現するクラスの骨格実装です。</p>
 * <p>[詳 細] 電文項目の値について String による表現と、バイト配列による表現の
 *            2 つの表現を内部で保持します。</p>
 * <p>[備 考] (下記を参照)</p>
 * <ol type="1">
 * <li>String による表現の変更によって、内部で保持するバイト配列のサイズが
 *     変更されることはありません。String による表現を null や 空文字列に
 *     変更しても、内部で保持するバイト配列が NUL 文字 でクリアされるだけです。
 *     この場合、String による表現とバイト配列による表現が一致しなくなりますが、
 *     このクラスではこの不一致を解消するための措置は一切行いません。</li>
 * <li>文字列のエンコーディングについては JIS0201 を使用します。</li>
 * </ol>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractBCDItem extends AbstractAtomicItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractBCDItem.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 電文項目の値です。
     */
    protected String value;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 直列化可能なサブクラスのために用意されています。</p>
     * <p>[備 考] 通常、このコンストラクタは使用されません。</p>
     */
    protected AbstractBCDItem() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] バイト配列のサイズのみを指定してインスタンスを初期化します。
     *            この場合、電文項目の値は null になります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSize バイト配列のサイズ
     * @throws IllegalArgumentException newSize がゼロ以下の場合
     */
    protected AbstractBCDItem(int newSize) {
        this(newSize, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] バイト配列のサイズと電文項目の値を指定してインスタンスを
     *            初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSize バイト配列のサイズ
     * @param newValue 電文項目の値
     * @throws IllegalArgumentException newSize がゼロ以下の場合、newValue に
     *         '0' ～ '9' 以外の文字が含まれている場合、newValue から求めた
     *         文字列のサイズが newSize を超えている場合のいずれか
     */
    protected AbstractBCDItem(int newSize, String newValue) {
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
     * <p>[詳 細] String による表現とバイト配列による表現の両方を更新します。
     *            電文項目の値を BCD に変換した結果はバイト配列の右端から
     *            設定されます。文字列のサイズがバイト配列のサイズに満たない
     *            場合、バイト配列の左端には全てゼロが埋められることになります。</p>
     * <p>[備 考] 電文項目の値に null や空文字列を指定した場合、バイト配列は
     *            0x00 でクリアされます。</p>
     * @param newValue 電文項目の値
     * @throws IllegalArgumentException value に '0' ～ '9' 以外の文字が
     *         含まれている場合、または value から求めた文字列のサイズが
     *         内部で保持しているバイト配列のサイズを超えている場合
     */
    protected final void updateValue(String newValue) {

        byte[] newBytes = EncodeUtil.stringToBCD(newValue);

        if (newBytes == null) {
            Arrays.fill(bytes, NUL);
            value = newValue;
            return;
        }

        if (newBytes.length > bytes.length) {
            throw new IllegalArgumentException(
                "Overflowed : size = " + bytes.length + ", value = " + newValue);
        }

        Arrays.fill(bytes, NUL);
        System.arraycopy(
            newBytes, 0, bytes, bytes.length - newBytes.length, newBytes.length);
        value = newValue;

    }

    /**
     * <p>[概 要] 電文項目の値を更新します。</p>
     * <p>[詳 細] バイト配列による表現と String による表現の両方を更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBytes バイト配列で表現された電文項目の値
     * @throws IllegalArgumentException bytes が null の場合、bytes.length が内部で
     *         保持しているバイト配列のサイズと一致しない場合、bytes に BCD 以外の
     *         表現が含まれている場合のいずれか
     */
    protected final void updateByteArray(byte[] newBytes) {

        if (newBytes == null) {
            throw new IllegalArgumentException("Null bytes");
        }

        if (newBytes.length != bytes.length) {
            throw new IllegalArgumentException(
                "Invalid newBytes.length : " + newBytes.length);
        }

        String newValue = DecodeUtil.bcdToString(newBytes);

        Arrays.fill(bytes, NUL);
        System.arraycopy(newBytes, 0, bytes, 0, newBytes.length);
        value = newValue;

    }

}

/*
 * $Log: AbstractBCDItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
