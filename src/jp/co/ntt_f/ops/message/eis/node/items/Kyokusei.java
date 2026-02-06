package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractSingleByteStringItem;

/**
 * <p>[概 要] 極性を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 極性は 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class Kyokusei extends AbstractSingleByteStringItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: Kyokusei.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * バイト配列のサイズです。
     */
    private static final int SIZE = 1;

    /**
     * 正(半角スペース)を示す定数です。
     */
    private static final String FLG_PLUS = " ";

    /**
     * 負(-)を示す定数です。
     */
    private static final String FLG_MINUS = "-";

    /**
     * Null オブジェクトです。
     */
    public static final Kyokusei NULL = new Kyokusei();

    /**
     * 正(+)を示すインスタンスです。
     */
    public static final Kyokusei PLUS = new Kyokusei(FLG_PLUS);

    /**
     * 負(-)を示すインスタンスです。
     */
    public static final Kyokusei MINUS = new Kyokusei(FLG_MINUS);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public Kyokusei() {
        this(null);
    }

    /**
     * <p>[概 要] 極性が正(+)であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 極性が正(+)なら true、そうでなければ false
     */
    public boolean isPlus() {
        return (value == FLG_PLUS);
    }

    /**
     * <p>[概 要] 極性が負(-)であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 極性が負(-)なら true、そうでなければ false
     */
    public boolean isMinus() {
        return (value == FLG_MINUS);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kyokusei 極性
     */
    public Kyokusei(String kyokusei) {
        super(SIZE, kyokusei);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new Kyokusei();
    }

}

/*
 * $Log: Kyokusei.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
