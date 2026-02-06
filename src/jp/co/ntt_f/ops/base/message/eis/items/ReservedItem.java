package jp.co.ntt_f.ops.base.message.eis.items;

/**
 * <p>[概 要] 予備の電文項目を表現します。</p>
 * <p>[詳 細] 業務処理では参照されない項目のため、電文項目の値について
 *            Java データ型による表現は保持せず、バイト配列による表現のみを
 *            保持します。なお、バイト配列に設定される内容についても全て
 *            0x00 とします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class ReservedItem extends AbstractAtomicItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReservedItem.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 1 バイトの予備です。
     */
    public static final ReservedItem RESERVED_ITEM_1 = new ReservedItem(1);

    /**
     * 2 バイトの予備です。
     */
    public static final ReservedItem RESERVED_ITEM_2 = new ReservedItem(2);

    /**
     * 3 バイトの予備です。
     */
    public static final ReservedItem RESERVED_ITEM_3 = new ReservedItem(3);

    /**
     * 4 バイトの予備です。
     */
    public static final ReservedItem RESERVED_ITEM_4 = new ReservedItem(4);

    /**
     * 5 バイトの予備です。
     */
    public static final ReservedItem RESERVED_ITEM_5 = new ReservedItem(5);

    /**
     * 6 バイトの予備です。
     */
    public static final ReservedItem RESERVED_ITEM_6 = new ReservedItem(6);

    /**
     * 7 バイトの予備です。
     */
    public static final ReservedItem RESERVED_ITEM_7 = new ReservedItem(7);

    /**
     * 8 バイトの予備です。
     */
    public static final ReservedItem RESERVED_ITEM_8 = new ReservedItem(8);

    /**
     * 9 バイトの予備です。
     */
    public static final ReservedItem RESERVED_ITEM_9 = new ReservedItem(9);

    /**
     * 10 バイトの予備です。
     */
    public static final ReservedItem RESERVED_ITEM_10 = new ReservedItem(10);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] バイト配列のサイズを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param size バイト配列のサイズ
     * @throws IllegalArgumentException size がゼロ以下の場合
     */
    public ReservedItem(int size) {
        super(size);
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 常に空文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {
        return "";
    }

    /**
     * <p>[概 要] 電文項目の値を更新します。</p>
     * <p>[詳 細] 予備の電文項目のため、特に何も処理はしませんが、引数が正しいものか
     *            どうかについてはチェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBytes バイト配列で表現された電文項目の値
     * @throws IllegalArgumentException bytes が null の場合、または bytes.length が
     *         内部で保持しているバイト配列のサイズと一致しない場合
     */
    protected void updateByteArray(byte[] newBytes) {

        if (newBytes == null) {
            throw new IllegalArgumentException("Null bytes");
        }

        int size = newBytes.length;

        if (size != bytes.length) {
            throw new IllegalArgumentException(
                "Invalid newBytes.length : " + String.valueOf(size));
        }

    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 新しいインスタンスが内部で保持するバイト配列のサイズは、
     *            このインスタンスが内部で保持するバイト配列と同じになります。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new ReservedItem(bytes.length);
    }

}

/*
 * $Log: ReservedItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
