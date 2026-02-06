package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] Ｂ系マスク中フラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] Ｂ系マスク中フラグは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class BkeiFlg extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkeiFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 通常（警報確認画面に表示する。または表示した。）を示す変数です。
     */
    private static final byte FLG_GENERAL = (byte)0;

    /**
     * マスク中（警報確認画面に表示しない。または表示しなかった。）を示す変数です。
     */
    private static final byte FLG_MASK = (byte)1;

    /**
     * 通常を示すインスタンスです。
     */
    public static final BkeiFlg GENERAL = new BkeiFlg(FLG_GENERAL);

    /**
     * マスク中を示すインスタンスです。
     */
    public static final BkeiFlg MASK = new BkeiFlg(FLG_MASK);

    /**
     * Null オブジェクトです。
     */
    public static final BkeiFlg NULL = new BkeiFlg();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BkeiFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg Ｂ系マスク中フラグ
     */
    public BkeiFlg(byte flg) {
        super(flg);
    }

    /**
     * <p>[概 要] 通常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示対象外なら true、そうでなければ false
     */
    public boolean isNonTarget() {
        return (value == FLG_GENERAL);
    }

    /**
     * <p>[概 要] マスク中であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示対象なら true、そうでなければ false
     */
    public boolean isTarget() {
        return (value == FLG_MASK);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new BkeiFlg();
    }

}

/*
 * $Log: BkeiFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */