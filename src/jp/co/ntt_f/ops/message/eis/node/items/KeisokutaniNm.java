package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractMultiByteStringItem;

/**
 * <p>[概 要] 計測単位名称を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 計測単位名称は通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class KeisokutaniNm extends AbstractMultiByteStringItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeisokutaniNm.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * バイト配列のサイズです。
     */
    private static final int SIZE = 8;

    /**
     * NULLオブジェクトです。
     */
    public static final KeisokutaniNm NULL = new KeisokutaniNm();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KeisokutaniNm() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keisokutaniNm 計測単位名称
     */
    public KeisokutaniNm(String keisokutaniNm) {
        super(SIZE, keisokutaniNm);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new KeisokutaniNm();
    }
}

/*
 * $Log: KeisokutaniNm.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
