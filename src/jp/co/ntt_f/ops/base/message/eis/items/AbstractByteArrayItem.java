package jp.co.ntt_f.ops.base.message.eis.items;

/**
 * <p>[概 要] バイト配列の電文項目を表現するクラスの骨格実装です。</p>
 * <p>[詳 細] このクラスは他の電文項目を表現するクラスとは違い、バイト配列による
 *            表現のみを保持します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractByteArrayItem extends AbstractAtomicItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractByteArrayItem.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 直列化可能なサブクラスのために用意されています。</p>
     * <p>[備 考] 通常、このコンストラクタは使用されません。</p>
     */
    protected AbstractByteArrayItem() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] バイト配列のサイズのみを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSize バイト配列のサイズ
     * @throws IllegalArgumentException newSize がゼロ以下の場合
     */
    protected AbstractByteArrayItem(int newSize) {
        super(newSize);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] バイト配列のサイズと電文項目の値を指定してインスタンスを
     *            初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSize バイト配列のサイズ
     * @param newValue 電文項目の値
     * @throws IllegalArgumentException newSize がゼロ以下の場合、または newValue.length が
     *         newSize と一致しない場合
     */
    protected AbstractByteArrayItem(int newSize, byte[] newValue) {
        super(newSize);
        updateByteArray(newValue);
    }

    /**
     * <p>[概 要] 電文項目の値を返します。</p>
     * <p>[詳 細] 内部で保持しているバイト配列への参照ではなく、内部で保持している
     *            バイト配列をコピーした新しいバイト配列を返します。</p>
     * <p>[備 考] 内部で保持しているバイト配列が null の場合は、null を返します。
     *            ただし、このメソッドが null を返すのは、このクラスのサブクラスの
     *            実装が誤っている場合のみであることに注意して下さい。</p>
     * @return 電文項目の値
     */
    public final byte[] getValue() {

        byte[] value = null;

        if (bytes != null) {
            value = new byte[bytes.length];
            System.arraycopy(bytes, 0, value, 0, bytes.length);
        }

        return value;

    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] バイト配列による表現を 16 進数の文字列表現に変換した結果を
     *            返します。ただし、結果の内容は一般的なダンプではありません。
     *            返されるのはあくまで 0x1A0103DF のような単純な 16 進数の
     *            文字列表現です。</p>
     * <p>[備 考] 内部で保持しているバイト配列が null の場合は、null を返します。
     *            ただし、このメソッドが null を返すのは、このクラスのサブクラスの
     *            実装が誤っている場合のみであることに注意して下さい。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        if (bytes == null) {
            return null;
        }

        StringBuffer sb = new StringBuffer();
        sb.append("0x");

        for (int i = 0; i < bytes.length; i++) {
            String s = Integer.toHexString(bytes[i] & BYTE_MASK).toUpperCase();

            if (s.length() == 1) {
                sb.append("0");
            }

            sb.append(s);
        }

        return new String(sb);

    }

    /**
     * <p>[概 要] 電文項目の値を更新します。</p>
     * <p>[詳 細] 指定されたバイト配列の内容を内部で保持しているバイト配列へ
     *            コピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBytes バイト配列で表現された電文項目の値
     * @throws IllegalArgumentException bytes が null の場合、または bytes.length が
     *         内部で保持しているバイト配列のサイズと一致しない場合
     */
    protected final void updateByteArray(byte[] newBytes) {

        if (newBytes == null) {
            throw new IllegalArgumentException("Null bytes");
        }

        if (newBytes.length != bytes.length) {
            throw new IllegalArgumentException(
                "Invalid newBytes.length : " + newBytes.length);
        }

        System.arraycopy(newBytes, 0, bytes, 0, newBytes.length);

    }

}

/*
 * $Log: AbstractByteArrayItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
