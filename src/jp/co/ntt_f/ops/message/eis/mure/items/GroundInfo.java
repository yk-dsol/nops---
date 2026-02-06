package jp.co.ntt_f.ops.message.eis.mure.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.util.DecodeUtil;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;

/**
 * <p>[概 要] 地気情報を表現します。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>バイト配列による表現は 1 ～ 12 ビット目が地気端子番号、16 ビット目が
 *     発生／復旧を示すフラグとなります。</li>
 * <li>Java のデータ型による表現は地気端子番号が short、発生／復旧を示すフラグが
 *     boolean となります。</li>
 * </ol>
 * <p>[備 考] 地気情報は MURE/IMRE によって設定される項目であり、通信サーバ上の
 *            業務プログラムは常に値を参照するのみとなります。
 *            このため、このクラスでは明示的な初期値を与えることが可能となる
 *            コンストラクタは提供しません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class GroundInfo extends AbstractAtomicItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GroundInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 地気端子番号の最大値です。
     */
    private static final int MAX = 1152;

    /**
     * 地気端子番号の最小値です。
     */
    private static final int MIN = 1;

    /**
     * Null オブジェクトです。
     */
    public static final GroundInfo NULL = new GroundInfo();

    /**
     * バイト配列のサイズです。
     */
    public static final int SIZE = 2;

    /**
     * 地気端子番号です。
     */
    private short groundTerminalNo;

    /**
     * 発生か復旧かを示すフラグです。
     */
    private boolean occured;

    /**
     * 発生か復旧かを示すビット位置の特定をする定数です。
     */
    private static final byte HE_HU_POS = (byte)0x80;


    /**
     * 発生か復旧かを示すのビット位置以外をマスクする定数です。
     */
    private static final byte MASK = (byte)0x7F;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GroundInfo() {
        super(SIZE);
    }

    /**
     * <p>[概 要] 地気端子番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気端子番号
     */
    public short getGroundTerminalNo() {
        return groundTerminalNo;
    }

    /**
     * <p>[概 要] 地気発生かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気発生なら true、地気復旧なら false
     */
    public boolean isOccurrence() {
        return occured;
    }

    /**
     * <p>[概 要] 地気復旧かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気復旧なら true、地気発生なら false
     */
    public boolean isRestoration() {
        return !occured;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("[");
        sb.append(String.valueOf(groundTerminalNo));
        sb.append(", ");
        sb.append(String.valueOf(occured));
        sb.append("]");

        return new String(sb);

    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new GroundInfo();
    }

    /**
     * <p>[概 要] 電文項目の値を更新します。</p>
     * <p>[詳 細] バイト配列による表現と Java データ型による表現の両方を更新します。</p>
     * <p>[備 考] Java データ型による表現についてはクラス説明を参照して下さい。</p>
     * @param bytes バイト配列で表現された電文項目の値
     * @throws IllegalArgumentException bytes が null の場合、または bytes.length が
     *         内部で保持しているバイト配列のサイズと一致しない場合
     */
    protected void updateByteArray(byte[] bytes) {

        if (bytes == null) {
            throw new IllegalArgumentException("Null bytes");
        }

        if (bytes.length != SIZE) {
            throw new IllegalArgumentException(
                "Invalid bytes.length : " + String.valueOf(bytes.length));
        }

        byte[] buffer = new byte[SIZE];
        buffer[0] = (byte)(bytes[0] & MASK);
        buffer[1] = bytes[1];

        short newGroundTerminalNo = DecodeUtil.byteArrayToShort(buffer);

        boolean newOccured = ((bytes[0] & HE_HU_POS) == 0) ? false : true;

        System.arraycopy(bytes, 0, this.bytes, 0, SIZE);
        this.groundTerminalNo = newGroundTerminalNo;
        this.occured = newOccured;

    }

    /**
     * <p>[概 要] 地気端子番号が範囲内であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 範囲内なら true、範囲外なら false
     * @see jp.co.ntt_f.ops.base.message.eis.IValidatable#isValid()
     */
    public boolean isValid() {
        return (this.groundTerminalNo >= MIN && this.groundTerminalNo <= MAX);
    }

}

/*
 * $Log: GroundInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
