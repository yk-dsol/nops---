package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractSingleByteStringItem;

/**
 * <p>[概 要] 監視装置ＩＤ（計測値）を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 監視装置ＩＤ（計測値）は通信サーバ, 監視サーバによって参照、設定される項目のため、
 *  　　　　　明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽　秀樹
 */
public final class SotiIdKeisoku extends AbstractSingleByteStringItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SotiIdKeisoku.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * バイト配列のサイズです。
     */
    private static final int SIZE = 32;

    /**
     * Null オブジェクトです。
     */
    public static final SotiIdKeisoku NULL = new SotiIdKeisoku();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SotiIdKeisoku() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiIdKeisoku 監視装置ＩＤ（計測値）
     */
    public SotiIdKeisoku(String sotiIdKeisoku) {
        super(SIZE, sotiIdKeisoku);
    }


    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new SotiIdKeisoku();
    }

}

/*
 * $Log: SotiIdKeisoku.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */