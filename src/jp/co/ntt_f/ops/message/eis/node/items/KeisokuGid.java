package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractLongItem;

/**
 * <p>[概 要] 警報計測グループＩＤを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 警報計測グループＩＤは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class KeisokuGid extends AbstractLongItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeisokuGid.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Null オブジェクトです。
     */
    public static final KeisokuGid NULL = new KeisokuGid();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KeisokuGid() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cd 警報計測グループＩＤ
     */
    public KeisokuGid(long cd) {
        super(cd);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new KeisokuGid();
    }

}

/*
 * $Log: KeisokuGid.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

