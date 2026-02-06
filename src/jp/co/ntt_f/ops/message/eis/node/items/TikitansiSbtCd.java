package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;

/**
 * <p>[概 要] 地気端子種別ＣＤを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 地気端子種別ＣＤは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class TikitansiSbtCd extends AbstractShortItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TikitansiSbtCd.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 一般を示す値です。
     */
    private static final short FLG_GENERAL = (short)0;

    /**
     * 蓄電池放電を示す値です。
     */
    private static final short FLG_DISCHARGE = (short)1;

    /**
     * 蓄電池充電を示す値です。
     */
    private static final short FLG_CHARGE = (short)2;

    /**
     * エンジン運転を示す値です。
     */
    private static final short FLG_ENG_WORK = (short)4;

    /**
     * エンジン故障を示す値です。
     */
    private static final short FLG_ENG_TRBL = (short)5;

    /**
     * 劣化判定中を示す値です。
     */
    private static final short FLG_LOST_JUDGE = (short)6;

    /**
     * ＲＥ・Ｕ異常を示す値です。
     */
    private static final short FLG_REU_TRBL = (short)7;

    /**
     * Null オブジェクトです。
     */
    public static final TikitansiSbtCd NULL = new TikitansiSbtCd();

    /**
     * 一般を示すインスタンスです。
     */
    public static final TikitansiSbtCd GENERAL = new TikitansiSbtCd(FLG_GENERAL);

    /**
     * 蓄電池放電を示すインスタンスです。
     */
    public static final TikitansiSbtCd DISCHARGE = new TikitansiSbtCd(FLG_DISCHARGE);

    /**
     * 蓄電池充電を示すインスタンスです。
     */
    public static final TikitansiSbtCd CHARGE = new TikitansiSbtCd(FLG_CHARGE);

    /**
     * エンジン運転を示すインスタンスです。
     */
    public static final TikitansiSbtCd ENG_WORK = new TikitansiSbtCd(FLG_ENG_WORK);

    /**
     * エンジン故障を示すインスタンスです。
     */
    public static final TikitansiSbtCd ENG_TRBL = new TikitansiSbtCd(FLG_ENG_TRBL);

    /**
     * 劣化判定中を示すインスタンスです。
     */
    public static final TikitansiSbtCd LOST_JUDGE = new TikitansiSbtCd(FLG_LOST_JUDGE);

    /**
     * ＲＥ・Ｕ異常を示すインスタンスです。
     */
    public static final TikitansiSbtCd REU_TRBL = new TikitansiSbtCd(FLG_REU_TRBL);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TikitansiSbtCd() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cd 地気端子種別ＣＤ
     */
    public TikitansiSbtCd(short cd) {
        super(cd);
    }

    /**
     * <p>[概 要] 地気端子種別ＣＤが一般であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 一般なら true、そうでなければ false
     */
    public boolean isGeneral() {
        return (value == FLG_GENERAL);
    }

    /**
     * <p>[概 要] 地気端子種別ＣＤが蓄電池放電であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池放電なら true、そうでなければ false
     */
    public boolean isDischarge() {
        return (value == FLG_DISCHARGE);
    }

    /**
     * <p>[概 要] 地気端子種別ＣＤが蓄電池充電であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池充電なら true、そうでなければ false
     */
    public boolean isCharge() {
        return (value == FLG_CHARGE);
    }

    /**
     * <p>[概 要] 地気端子種別ＣＤがエンジン運転であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン運転なら true、そうでなければ false
     */
    public boolean isEngWork() {
        return (value == FLG_ENG_WORK);
    }

    /**
     * <p>[概 要] 地気端子種別ＣＤがエンジン故障であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン故障なら true、そうでなければ false
     */
    public boolean isEngTrbl() {
        return (value == FLG_ENG_TRBL);
    }

    /**
     * <p>[概 要] 地気端子種別ＣＤが劣化判定中であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 劣化判定中なら true、そうでなければ false
     */
    public boolean isLostJudge() {
        return (value == FLG_LOST_JUDGE);
    }

    /**
     * <p>[概 要] 地気端子種別ＣＤがＲＥ・Ｕ異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ・Ｕ異常なら true、そうでなければ false
     */
    public boolean isREUTrbl() {
        return (value == FLG_REU_TRBL);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new TikitansiSbtCd();
    }

}

/*
 * $Log: TikitansiSbtCd.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
