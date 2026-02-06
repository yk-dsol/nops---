package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] ＲＥ試験中フラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] ＲＥ試験中フラグは通信サーバ、配信サーバによって設定される項目であり、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class ReSikenFlg extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReSikenFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 未試験を示す定数です。
     */
    private static final byte FLG_NON = (byte)0;

    /**
     * 試験中を示す定数です。
     */
    private static final byte FLG_TEST = (byte)1;

    /**
     * 未試験を示すインスタンスです。
     */
    public static final ReSikenFlg NON_TEST = new ReSikenFlg(FLG_NON);

    /**
     * 試験中を示すインスタンスです。
     */
    public static final ReSikenFlg TEST = new ReSikenFlg(FLG_TEST);

    /**
     * Null オブジェクトです。
     */
    public static final ReSikenFlg NULL = new ReSikenFlg();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReSikenFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg RE試験中フラグ
     */
    public ReSikenFlg(byte flg) {
        super(flg);
    }

    /**
     * <p>[概 要] 未試験であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正常なら true、そうでなければ false
     */
    public boolean isNonTest() {
        return (value == FLG_NON);
    }

    /**
     * <p>[概 要] 試験中であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 異常なら true、そうでなければ false
     */
    public boolean isTest() {
        return (value == FLG_TEST);
    }


    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new ReSikenFlg();
    }
}

/*
 * $Log: ReSikenFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

