package jp.co.ntt_f.ops.base.message.eis.items;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;

/**
 * <p>[概 要] 単一の電文項目を表現するクラスの骨格実装です。</p>
 * <p>[詳 細] 単一の電文項目を表現するクラスでは、自身の値についてバイト配列に
 *            よる表現と Java の型による表現の 2 つを保持する必要がありますが、
 *            このクラスではバイト配列による表現のみを保持し、Java の型による
 *            表現に依存しない部分についての骨格実装を提供します。</p>
 * <p>[備 考] Java の型による表現はこのクラスのサブクラスで保持します。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractAtomicItem implements IEisMessageItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractAtomicItem.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * NUL 文字です。
     */
    protected static final byte NUL = (byte)0x00;

    /**
     * byte を int に変換する際に使用するマスクビットです。
     */
    protected static final int BYTE_MASK = 0xFF;

    /**
     * 電文項目の値をバイト配列で表現した内容です。
     */
    protected byte[] bytes;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] サブクラスを直列化可能にするためにのみ用意されています。</p>
     * <p>[備 考] 通常、このコンストラクタは使用されません。</p>
     */
    protected AbstractAtomicItem() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] バイト配列のサイズを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 通常はこのコンストラクタのみを使用して下さい。</p>
     * @param size バイト配列のサイズ
     * @throws IllegalArgumentException size がゼロ以下の場合
     */
    protected AbstractAtomicItem(int size) {

        if (size <= 0) {
            throw new IllegalArgumentException(
                "Invalid size : " + String.valueOf(size));
        }

        bytes = new byte[size];
        Arrays.fill(bytes, NUL);

    }

    /**
     * <p>[概 要] 入力ストリームの内容からサブクラスのインスタンスを生成します。</p>
     * <p>[詳 細] (下記を参照)</p>
     * <ol type="1">
     * <li>サブクラスのインスタンスを生成します</li>
     * <li>入力ストリームから電文項目の値をバイト配列で表現した内容を読み込みます。</li>
     * <li>読み込んだ内容でインスタンスを初期化します。</li>
     * </ol>
     * <p>[備 考] サブクラスでは newInstance メソッドをオーバーライドして
     *            適切なサブクラスのインスタンスを生成しなければなりません。</p>
     * @param in 入力ストリーム
     * @return サブクラスの新しいインスタンス
     * @throws IllegalStateException 内部で保持しているバイト配列が初期化されていない場合
     */
    public IEisMessageItem createItem(ByteArrayInputStream in) {

        if (bytes == null) {
            throw new IllegalStateException("This instance is not initialized");
        }

        byte[] buffer = new byte[bytes.length];
        Arrays.fill(buffer, NUL);

        int count = in.read(buffer, 0, buffer.length);

        if (count == -1) {
            count = 0;
        }

        // updateValue メソッドには実際に読み込んだ内容のみを渡すようにする
        // この措置はサブクラスで可変長項目を表現したい場合に必要となる
        byte[] value = new byte[count];

        if (count > 0) {
            System.arraycopy(buffer, 0, value, 0, count);
        }

        AbstractAtomicItem item = newInstance();
        item.updateByteArray(value);

        return item;

    }

    /**
     * <p>[概 要] 出力ストリームへ電文項目の値を出力します。</p>
     * <p>[詳 細] このクラスで保持しているバイト配列の内容をそのまま出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param out 出力ストリーム
     * @throws IllegalStateException 内部で保持しているバイト配列が初期化されていない場合
     */
    public void writeItem(ByteArrayOutputStream out) {

        if (bytes == null) {
            throw new IllegalStateException("This instance is not initialized");
        }

        out.write(bytes, 0, bytes.length);

    }

    /**
     * <p>[概 要] 電文項目の値が null かどうかを返します。</p>
     * <p>[詳 細] このメソッドの実装は Java の型による表現に依存します。
     *            String なら単純に null かどうかを返すよう実装されますし、
     *            int なら論理的な null 値 (null とみなす値) と等しいか
     *            どうかを返すよう実装されます。</p>
     * <p>[備 考] デフォルトの実装は UnsupportedOperationException をスローします。</p>
     * @return null なら true、そうでなければ false
     * @throws UnsupportedOperationException このメソッドを呼び出した場合
     */
    public boolean isNull() {
        throw new UnsupportedOperationException();
    }

    /**
     * <p>[概 要] サブクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 入力ストリームの内容からインスタンスを生成する際に実行されます。
     *            サブクラスはこのメソッドをオーバーライドして自分自身の新しい
     *            インスタンスを返さなければなりません。</p>
     * <p>[備 考] サブクラスは特に意味がない限り this 参照を返さないよう
     *            実装して下さい。</p>
     * @return サブクラスのインスタンス
     */
    protected abstract AbstractAtomicItem newInstance();

    /**
     * <p>[概 要] 電文項目の値を更新します。</p>
     * <p>[詳 細] サブクラスではバイト配列による表現と Java の型による表現の両方を
     *            更新するよう実装しなければなりません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBytes バイト配列で表現された電文項目の値
     */
    protected abstract void updateByteArray(byte[] newBytes);

}

/*
 * $Log: AbstractAtomicItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
