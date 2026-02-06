package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 停電マスク中フラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 停電マスク中フラグは通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class TidenMskcFlg extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TidenMskcFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 通常を示す定数です。
     */
    private static final byte FLG_GENERAL = (byte)0;

    /**
     * マスク中を示す定数です。
     */
    private static final byte FLG_MASK = (byte)1;

    /**
     * NULLオブジェクトです。
     */
    public static final TidenMskcFlg NULL = new TidenMskcFlg();

    /**
     * 正常を示すインスタンスです。
     */
    public static final TidenMskcFlg GENERAL = new TidenMskcFlg(FLG_GENERAL);

    /**
     * マスク中を示すインスタンスです。
     */
    public static final TidenMskcFlg MASK = new TidenMskcFlg(FLG_MASK);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TidenMskcFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg 停電マスク中フラグ
     */
    public TidenMskcFlg(byte flg) {
        super(flg);
    }

    /**
     * <p>[概 要] 停電マスク中フラグが通常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通常なら true、そうでなければ false
     */
    public boolean isGeneral() {
        return (value == FLG_GENERAL);
    }

    /**
     * <p>[概 要] 停電マスク中フラグがマスク中であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マスク中なら true、そうでなければ false
     */

    public boolean isMask() {
        return (value == FLG_MASK);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new TidenMskcFlg();
    }

}

/*
 * $Log: TidenMskcFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
