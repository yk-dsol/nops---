package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;

/**
 * <p>[概 要] 警報識別詳細ＣＤを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 警報識別詳細ＣＤは 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class KeihoSistCd extends AbstractByteItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoSistCd.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 未設定を示す定数です。
     */
    private static final byte FLG_NON = (byte)0;

    /**
     * 監視上限しきい値を示す定数です。
     */
    private static final byte FLG_MONITORMAX = (byte)1;

    /**
     * 監視下限しきい値を示す定数です。
     */
    private static final byte FLG_MONITORMIN = (byte)2;

    /**
     * 保全上限しきい値を示す定数です。
     */
    private static final byte FLG_PRESERVEMAX = (byte)3;

    /**
     * 保全下限しきい値を示す定数です。
     */
    private static final byte FLG_PRESERVEMIN = (byte)4;

    /**
     * 時間しきい値１を示す定数です。
     */
    private static final byte FLG_TIMETHRHLD1 = (byte)5;

    /**
     * 時間しきい値２を示す定数です。
     */
    private static final byte FLG_TIMETHRHLD2 = (byte)6;

    /**
     * 基板異常を示す定数です。
     */
    private static final byte FLG_SUBSTRT_TRBL = (byte)7;

    /**
     * ＭＵＲＥ・ＩＭＲＥ通信異常を示す定数です。
     */
    private static final byte FLG_MURE_COMM_TRBL = (byte)8;

    /**
     * ＲＥ通信異常を示す定数です。
     */
    private static final byte FLG_RE_COMM_TRBL = (byte)9;

    /**
     * Ｓ／ＬＵ通信異常を示す定数です。
     */
    private static final byte FLG_SLU_COMM_TRBL = (byte)10;

    /**
     * Ｍ／ＬＵ通信異常を示す定数です。
     */
    private static final byte FLG_MLU_COMM_TRBL = (byte)11;

    /**
     * ＦＵ通信異常を示す定数です。
     */
    private static final byte FLG_FU_COMM_TRBL = (byte)12;

    /**
     * 装置通信異常を示す定数です。
     */
    private static final byte FLG_EQUIP_COMM_TRBL = (byte)13;

    /**
     * ＳＮＭＰ通信異常を示す定数です。
     */
    private static final byte FLG_SNMP_COMM_TRBL = (byte)14;

    /**
     * 簡易ＲＥ通信異常を示す定数です。
     */
    private static final byte FLG_BKUPRE_COMM_TRBL = (byte)15;

    /**
     * 業務規制を示す定数です。
     */
    private static final byte FLG_RGLT = (byte)16;

    /**
     * Null オブジェクトです。
     */
    public static final KeihoSistCd NULL = new KeihoSistCd();

    /**
     * 未設定を示すインスタンスです。
     */
    public static final KeihoSistCd NON_SETUP = new KeihoSistCd(FLG_NON);

    /**
     * 監視上限しきい値を示すインスタンスです。
     */
    public static final KeihoSistCd MONITOR_MAX_THRHLD = new KeihoSistCd(FLG_MONITORMAX);

    /**
     * 監視下限しきい値を示すインスタンスです。
     */
    public static final KeihoSistCd MONITOR_MIN_THRHLD = new KeihoSistCd(FLG_MONITORMIN);

    /**
     * 保全上限しきい値を示すインスタンスです。
     */
    public static final KeihoSistCd PRESERVE_MAX_THRHLD = new KeihoSistCd(FLG_PRESERVEMAX);

    /**
     * 保全下限しきい値を示すインスタンスです。
     */
    public static final KeihoSistCd PRESERVE_MIN_THRHLD = new KeihoSistCd(FLG_PRESERVEMIN);

    /**
     * 時間しきい値１を示すインスタンスです。
     */
    public static final KeihoSistCd TIME_THRHLD_1 = new KeihoSistCd(FLG_TIMETHRHLD1);

    /**
     * 時間しきい値２を示すインスタンスです。
     */
    public static final KeihoSistCd TIME_THRHLD_2 = new KeihoSistCd(FLG_TIMETHRHLD2);

    /**
     * 基板異常を示すインスタンスです。
     */
    public static final KeihoSistCd SUBSTRT_TRBL = new KeihoSistCd(FLG_SUBSTRT_TRBL);

    /**
     * ＭＵＲＥ・ＩＭＲＥ通信異常を示すインスタンスです。
     */
    public static final KeihoSistCd MURE_COMM_TRBL = new KeihoSistCd(FLG_MURE_COMM_TRBL);

    /**
     * ＲＥ通信異常を示すインスタンスです。
     */
    public static final KeihoSistCd RE_COMM_TRBL = new KeihoSistCd(FLG_RE_COMM_TRBL);

    /**
     * Ｓ／ＬＵ通信異常を示すインスタンスです。
     */
    public static final KeihoSistCd SLU_COMM_TRBL = new KeihoSistCd(FLG_SLU_COMM_TRBL);

    /**
     * Ｍ／ＬＵ通信異常を示すインスタンスです。
     */
    public static final KeihoSistCd MLU_COMM_TRBL = new KeihoSistCd(FLG_MLU_COMM_TRBL);

    /**
     * ＦＵ通信異常を示すインスタンスです。
     */
    public static final KeihoSistCd FU_COMM_TRBL = new KeihoSistCd(FLG_FU_COMM_TRBL);

    /**
     * 装置通信異常を示すインスタンスです。
     */
    public static final KeihoSistCd EQUIP_COMM_TRBL = new KeihoSistCd(FLG_EQUIP_COMM_TRBL);

    /**
     * ＳＮＭＰ通信異常を示すインスタンスです。
     */
    public static final KeihoSistCd SNMP_COMM_TRBL = new KeihoSistCd(FLG_SNMP_COMM_TRBL);

    /**
     * 簡易ＲＥ通信異常を示すインスタンスです。
     */
    public static final KeihoSistCd BKUPRE_COMM_TRBL = new KeihoSistCd(FLG_BKUPRE_COMM_TRBL);

    /**
     * 業務規制を示すインスタンスです。
     */
    public static final KeihoSistCd RGLT = new KeihoSistCd(FLG_RGLT);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KeihoSistCd() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cd 警報識別詳細ＣＤ
     */
    public KeihoSistCd(byte cd) {
        super(cd);
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤが未設定であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値なら true、そうでなければ false
     */
    public boolean isNonSetup() {
        return (value == FLG_NON);
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤが監視上限しきい値であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値なら true、そうでなければ false
     */
    public boolean isMonitorMaxThrhld() {
        return (value == FLG_MONITORMAX);
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤが監視下限しきい値であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値なら true、そうでなければ false
     */
    public boolean isMonitorMinThrhld() {
        return (value == FLG_MONITORMIN);
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤが保全上限しきい値であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値なら true、そうでなければ false
     */
    public boolean isPreserveMaxThrhld() {
        return (value == FLG_PRESERVEMAX);
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤが保全下限しきい値であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値なら true、そうでなければ false
     */
    public boolean isPreserveMinThrhld() {
        return (value == FLG_PRESERVEMIN);
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤが時間しきい値１であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値１なら true、そうでなければ false
     */
    public boolean isTimeThrhld1() {
        return (value == FLG_TIMETHRHLD1);
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤが時間しきい値２であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値２なら true、そうでなければ false
     */
    public boolean isTimeThrhld2() {
        return (value == FLG_TIMETHRHLD2);
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤが基板異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 基板異常なら true、そうでなければ false
     */
    public boolean isSubstrtTrbl() {
        return (value == FLG_SUBSTRT_TRBL);
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤがＭＵＲＥ・ＩＭＲＥ通信異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＵＲＥ・ＩＭＲＥ通信異常なら true、そうでなければ false
     */
    public boolean isMureCommTrbl() {
        return (value == FLG_MURE_COMM_TRBL);
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤがＲＥ通信異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ通信異常なら true、そうでなければ false
     */
    public boolean isReCommTrbl() {
        return (value == FLG_RE_COMM_TRBL);
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤがＳ／ＬＵ通信異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｓ／ＬＵ通信異常なら true、そうでなければ false
     */
    public boolean isSluCommTrbl() {
        return (value == FLG_SLU_COMM_TRBL);
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤがＭ／ＬＵ通信異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｍ／ＬＵ通信異常なら true、そうでなければ false
     */
    public boolean isMluCommTrbl() {
        return (value == FLG_MLU_COMM_TRBL);
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤがＦＵ通信異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＦＵ通信異常なら true、そうでなければ false
     */
    public boolean isFuCommTrbl() {
        return (value == FLG_FU_COMM_TRBL);
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤが装置通信異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置通信異常なら true、そうでなければ false
     */
    public boolean isEquipCommTrbll() {
        return (value == FLG_EQUIP_COMM_TRBL);
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤがＳＮＭＰ通信異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＳＮＭＰ通信異常なら true、そうでなければ false
     */
    public boolean isSnmpCommTrbl() {
        return (value == FLG_SNMP_COMM_TRBL);
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤが簡易ＲＥ通信異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易ＲＥ通信異常なら true、そうでなければ false
     */
    public boolean isBkupreCommTrbl() {
        return (value == FLG_BKUPRE_COMM_TRBL);
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤが業務規制であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業務規制なら true、そうでなければ false
     */
    public boolean isRglt() {
        return (value == FLG_RGLT);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new KeihoSistCd();
    }

}

/*
 * $Log: KeihoSistCd.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */