package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] Ｍ系・簡易ＲＥ識別フラグは、通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソッドを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class MbFlg extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MbFlg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Ｍ系を示す定数です。
     */
    private static final byte FLG_MKEI = (byte)0;

    /**
     * 簡易ＲＥを示す定数です。
     */
    private static final byte FLG_BKUPRE = (byte)1;

    /**
     * Ｍ系を示すインスタンスです。
     */
    public static final MbFlg MKEI = new MbFlg(FLG_MKEI);

    /**
     * 簡易ＲＥを示すインスタンスです。
     */
    public static final MbFlg BKUPRE = new MbFlg(FLG_BKUPRE);

    /**
     * NULLオブジェクトです。
     */
    public static final MbFlg NULL = new MbFlg();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MbFlg() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg Ｍ系・簡易ＲＥ識別フラグ
     */
    public MbFlg(byte flg) {
        super(flg);
    }

    /**
     * <p>[概 要] Ｍ系であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｍ系なら true、そうでなければ false
     */
    public boolean isMkei() {
        return (value == FLG_MKEI);
    }

    /**
     * <p>[概 要] 簡易ＲＥであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易ＲＥなら true、そうでなければ false
     */
    public boolean isBkupRE() {
        return (value == FLG_BKUPRE);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new MbFlg();
    }

}

/*
 * $Log: MbFlg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */