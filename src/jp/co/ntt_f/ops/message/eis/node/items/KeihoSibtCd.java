package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 警報識別ＣＤを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 警報識別ＣＤは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class KeihoSibtCd extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoSibtCd.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 地気を示す定数です。
     */
    private static final byte FLG_GROUND = (byte)1;

    /**
     * 計測しきい値を示す定数です。
     */
    private static final byte FLG_MEASTHRHLD = (byte)2;

    /**
     * 時間しきい値を示す定数です。
     */
    private static final byte FLG_TIMETHRHLD = (byte)3;

    /**
     * マクロを示す定数です。
     */
    private static final byte FLG_MACRO = (byte)4;

    /**
     * 通信異常を示す定数です。
     */
    private static final byte FLG_COMMTRBL = (byte)5;

    /**
     * Null オブジェクトです。
     */
    public static final KeihoSibtCd NULL = new KeihoSibtCd();

    /**
     * 地気を示すインスタンスです。
     */
    public static final KeihoSibtCd GROUND = new KeihoSibtCd(FLG_GROUND);

    /**
     * 計測しきい値を示すインスタンスです。
     */
    public static final KeihoSibtCd MEAS_THRHLD = new KeihoSibtCd(FLG_MEASTHRHLD);

    /**
     * 時間しきい値を示すインスタンスです。
     */
    public static final KeihoSibtCd TIME_THRHLD = new KeihoSibtCd(FLG_TIMETHRHLD);

    /**
     * マクロを示すインスタンスです。
     */
    public static final KeihoSibtCd MACRO = new KeihoSibtCd(FLG_MACRO);

    /**
     * 通信異常を示すインスタンスです。
     */
    public static final KeihoSibtCd COMM_TRBL = new KeihoSibtCd(FLG_COMMTRBL);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KeihoSibtCd() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cd 警報識別ＣＤ
     */
    public KeihoSibtCd(byte cd) {
        super(cd);
    }

    /**
     * <p>[概 要] 警報識別ＣＤが地気であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気なら true、そうでなければ false
     */
    public boolean isGround() {
        return (value == FLG_GROUND);
    }

    /**
     * <p>[概 要] 警報識別ＣＤが計測しきい値であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測しきい値なら true、そうでなければ false
     */
    public boolean isMeasThrhld() {
        return (value == FLG_MEASTHRHLD);
    }

    /**
     * <p>[概 要] 警報識別ＣＤが時間しきい値であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値なら true、そうでなければ false
     */
    public boolean isTimeThrhld() {
        return (value == FLG_TIMETHRHLD);
    }

    /**
     * <p>[概 要] 警報識別ＣＤがマクロであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロなら true、そうでなければ false
     */
    public boolean isMacro() {
        return (value == FLG_MACRO);
    }

    /**
     * <p>[概 要] 警報識別ＣＤが通信異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常なら true、そうでなければ false
     */
    public boolean isCommTrbl() {
        return (value == FLG_COMMTRBL);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new KeihoSibtCd();
    }

}

/*
 * $Log: KeihoSibtCd.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
