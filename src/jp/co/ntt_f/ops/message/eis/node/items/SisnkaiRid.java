package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractLongItem;

/**
 * <p>[概 要] 資産管理会社履歴ＩＤを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 資産管理会社履歴ＩＤは通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class SisnkaiRid extends AbstractLongItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SisnkaiRid.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * NULLオブジェクトです。
     */
    public static final SisnkaiRid NULL = new SisnkaiRid();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SisnkaiRid() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param id 資産管理会社履歴ＩＤ
     */
    public SisnkaiRid(long id) {
        super(id);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new SisnkaiRid();
    }

}

/*
 * $Log: SisnkaiRid.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
