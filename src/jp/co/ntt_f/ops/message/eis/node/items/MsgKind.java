package jp.co.ntt_f.ops.message.eis.node.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;

/**
 * <p>[概 要] 電文種別を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 電文種別は 通信サーバ, 監視サーバによって参照、設定される項目のため、
 *            明示的に初期値を与えるコンストラクタ、setメソットを提供します。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2020/12/22 III-V2-2 変更。</p>
 * <p>Copyright(c) 2005,2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 榎本 只広
 * @author 2020/12/22 陳 ろ III-V2-2 変更。
 */
public final class MsgKind extends AbstractShortItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * Null オブジェクトです。
     */
    public static final MsgKind NULL = new MsgKind();

    /**
     * 地気初期電文を示す値です。
     */
    private static final short GROUND_INIT = (short)101;

    /**
     * 地気変化電文を示す値です。
     */
    private static final short GROUND_CHG = (short)102;

    /**
     * 計測しきい値逸脱初期電文を示す値です。
     */
    private static final short MEAS_INIT = (short)103;

    /**
     * 計測しきい値逸脱変化電文を示す値です。
     */
    private static final short MEAS_CHG = (short)104;

    /**
     * 基板異常電文を示す値です。
     */
    private static final short SUBSTRT_TRBL = (short)105;

    /**
     * ＭＵＲＥ通信異常電文を示す値です。
     */
    private static final short MURE_COMM = (short)107;

    /**
     * ＲＥ通信異常電文を示す値です。
     */
    private static final short RE_COMM = (short)108;

    /**
     * ＵＮＩＴ通信異常電文を示す値です。
     */
    private static final short UNIT_COMM = (short)109;

    /**
     * 簡易ＲＥ地気変化電文を示す値です。
     */
    private static final short BKUPRE_GROUND_CHG = (short)110;

    /**
     * 時間しきい値警報電文を示す値です。
     */
    private static final short TIME_THRHLD = (short)111;

    /**
     * マクロ警報電文を示す値です。
     */
    private static final short MACRO_KEIHO = (short)112;

    /**
     * SNMP地気変化電文を示す値です。
     */
    private static final short SNMP_GROUND_CHG = (short)114;

    /**
     * SNMP計測しきい値逸脱変化電文を示す値です。
     */
    private static final short SNMP_MEAS_CHG = (short)115;

    /**
     * SNMPTrap警報電文を示す値です。
     */
    private static final short SNMP_TRAP = (short)116;

    /**
     * 業務規制電文を示す値です。
     */
    private static final short REGULATION = (short)118;

    /**
     * 警報マスク変更通知電文を示す値です。
     */
    private static final short ALARM_MASK_CHG_NOTICE = (short)901;

    /**
     * 装置通信異常マスク終了通知電文を示す値です。
     */
    private static final short EQUIP_COMM_END_NOTICE = (short)902;

    /**
     * RE通信異常マスク終了通知電文を示す値です。
     */
    private static final short RE_COMM_END_NOTICE = (short)903;

    /**
     * UNIT通信異常マスク終了通知電文を示す値です。
     */
    private static final short UNIT_COMM_END_NOTICE = (short)904;

    // III-V2-2 追加開始
    /**
     * 監視SV送信用警報消込通知電文を示す値です。
     */
    private static final short CONFIRM_ALARM_NOTICE = (short)905;
    // III-V2-2 追加終了


    /**
     * 地気初期電文を示すインスタンスです。
     */
    public static final MsgKind GROUND_INIT_KIND = new MsgKind(GROUND_INIT);

    /**
     * 地気変化電文を示すインスタンスです。
     */
    public static final MsgKind GROUND_CHG_KIND = new MsgKind(GROUND_CHG);

    /**
     * 計測しきい値逸脱初期電文を示すインスタンスです。
     */
    public static final MsgKind MEAS_INIT_KIND = new MsgKind(MEAS_INIT);

    /**
     * 計測しきい値逸脱変化電文を示すインスタンスです。
     */
    public static final MsgKind MEAS_CHG_KIND = new MsgKind(MEAS_CHG);

    /**
     * 基板異常電文を示すインスタンスです。
     */
    public static final MsgKind SUBSTRT_TRBL_KIND = new MsgKind(SUBSTRT_TRBL);

    /**
     * ＭＵＲＥ通信異常電文を示すインスタンスです。
     */
    public static final MsgKind MURE_COMM_KIND = new MsgKind(MURE_COMM);

    /**
     * ＲＥ通信異常電文を示すインスタンスです。
     */
    public static final MsgKind RE_COMM_KIND = new MsgKind(RE_COMM);

    /**
     * ＵＮＩＴ通信異常電文を示すインスタンスです。
     */
    public static final MsgKind UNIT_COMM_KIND = new MsgKind(UNIT_COMM);

    /**
     * 簡易ＲＥ地気変化電文を示すインスタンスです。
     */
    public static final MsgKind BKUPRE_GROUND_CHG_KIND = new MsgKind(BKUPRE_GROUND_CHG);

    /**
     * 時間しきい値警報電文を示すインスタンスです。
     */
    public static final MsgKind TIME_THRHLD_KIND = new MsgKind(TIME_THRHLD);

    /**
     * マクロ警報電文を示すインスタンスです。
     */
    public static final MsgKind MACRO_KEIHO_KIND = new MsgKind(MACRO_KEIHO);

    /**
     * SNMP地気変化電文を示すインスタンスです。
     */
    public static final MsgKind SNMP_GROUND_CHG_KIND = new MsgKind(SNMP_GROUND_CHG);

    /**
     * SNMP計測しきい値逸脱変化電文を示すインスタンスです。
     */
    public static final MsgKind SNMP_MEAS_CHG_KIND = new MsgKind(SNMP_MEAS_CHG);

    /**
     * SNMPTrap警報電文を示すインスタンスです。
     */
    public static final MsgKind SNMP_TRAP_KIND = new MsgKind(SNMP_TRAP);

    /**
     * 業務規制電文を示すインスタンスです。
     */
    public static final MsgKind REGULATION_KIND = new MsgKind(REGULATION);

    /**
     * 警報マスク変更通知電文を示すインスタンスです。
     */
    public static final MsgKind ALARM_MASK_CHG_NOTICE_KIND = new MsgKind(ALARM_MASK_CHG_NOTICE);

    /**
     * 装置通信異常マスク終了通知電文を示すインスタンスです。
     */
    public static final MsgKind EQUIP_COMM_END_NOTICE_KIND = new MsgKind(EQUIP_COMM_END_NOTICE);

    /**
     * RE通信異常マスク終了通知電文を示すインスタンスです。
     */
    public static final MsgKind RE_COMM_END_NOTICE_KIND = new MsgKind(RE_COMM_END_NOTICE);

    /**
     * UNIT通信異常マスク終了通知電文を示すインスタンスです。
     */
    public static final MsgKind UNIT_COMM_END_NOTICE_KIND = new MsgKind(UNIT_COMM_END_NOTICE);

    // III-V2-2 追加開始
    /**
     * 監視SV送信用警報消込通知電文を示すインスタンスです。
     */
    public static final MsgKind CONFIRM_ALARM_NOTICE_KIND = new MsgKind(CONFIRM_ALARM_NOTICE);
    // III-V2-2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MsgKind() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kind 電文種別
     */
    public MsgKind(short kind) {
        super(kind);
    }

    /**
     * <p>[概 要] 地気初期電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気初期電文なら true、そうでなければ false
     */
    public boolean isGroundInit() {
        return (value == GROUND_INIT);
    }

    /**
     * <p>[概 要] 地気変化電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気変化電文なら true、そうでなければ false
     */
    public boolean isGroundChg() {
        return (value == GROUND_CHG);
    }

    /**
     * <p>[概 要] 計測しきい値逸脱初期電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測しきい値逸脱初期電文なら true、そうでなければ false
     */
    public boolean isMeasInit() {
        return (value == MEAS_INIT);
    }

    /**
     * <p>[概 要] 計測しきい値逸脱変化電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測しきい値逸脱変化電文なら true、そうでなければ false
     */
    public boolean isMeasChg() {
        return (value == MEAS_CHG);
    }


    /**
     * <p>[概 要] 基板異常電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 基板異常電文なら true、そうでなければ false
     */
    public boolean isSubstrtTrbl() {
        return (value == SUBSTRT_TRBL);
    }

    /**
     * <p>[概 要] ＭＵＲＥ通信異常電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＵＲＥ通信異常電文なら true、そうでなければ false
     */
    public boolean isMureComm() {
        return (value == MURE_COMM);
    }

    /**
     * <p>[概 要] ＲＥ通信異常電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ通信異常電文なら true、そうでなければ false
     */
    public boolean isREComm() {
        return (value == RE_COMM);
    }
    /**
     * <p>[概 要] ＵＮＩＴ通信異常電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＵＮＩＴ通信異常電文なら true、そうでなければ false
     */
    public boolean isUnitComm() {
        return (value == UNIT_COMM);
    }

    /**
     * <p>[概 要] 簡易ＲＥ地気変化電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易ＲＥ地気変化電文なら true、そうでなければ false
     */
    public boolean isBkupREGroundChg() {
        return (value == BKUPRE_GROUND_CHG);
    }
    /**
     * <p>[概 要] 時間しきい値警報電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値警報電文なら true、そうでなければ false
     */
    public boolean isTimeThrhld() {
        return (value == TIME_THRHLD);
    }

    /**
     * <p>[概 要] マクロ警報電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロ警報電文なら true、そうでなければ false
     */
    public boolean isMacroKeiho() {
        return (value == MACRO_KEIHO);
    }

    /**
     * <p>[概 要] SNMP地気変化電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SNMP地気変化電文なら true、そうでなければ false
     */
    public boolean isSnmpGroundChg() {
        return (value == SNMP_GROUND_CHG);
    }

    /**
    /**
     * <p>[概 要] SNMP計測しきい値逸脱変化電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SNMP計測しきい値逸脱変化電文なら true、そうでなければ false
     */
    public boolean isSnmpMeasChg() {
        return (value == SNMP_MEAS_CHG);
    }

    /**
     * <p>[概 要] SNMPTrap警報電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SNMPTrap警報電文なら true、そうでなければ false
     */
    public boolean isSnmpTrap() {
        return (value == SNMP_TRAP);
    }

    /**
     * <p>[概 要] 業務規制電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業務規制電文なら true、そうでなければ false
     */
    public boolean isRegulation() {
        return (value == REGULATION);
    }

    /**
     * <p>[概 要] 警報マスク変更通知電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク変更通知電文なら true、そうでなければ false
     */
    public boolean isAlarmMaskChgNotice() {
        return (value == ALARM_MASK_CHG_NOTICE);
    }

    /**
     * <p>[概 要]装置通信異常マスク終了通知電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置通信異常マスク終了通知電文なら true、そうでなければ false
     */
    public boolean isEquipCommEndNotice() {
        return (value == EQUIP_COMM_END_NOTICE);
    }

    /**
     * <p>[概 要] RE通信異常マスク終了通知電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE通信異常マスク終了通知電文なら true、そうでなければ false
     */
    public boolean isRECommEndNotice() {
        return (value == RE_COMM_END_NOTICE);
    }

    /**
     * <p>[概 要] UNIT通信異常マスク終了通知電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return UNIT通信異常マスク終了通知電文なら true、そうでなければ false
     */
    public boolean isUnitCommEndNotice() {
        return (value == UNIT_COMM_END_NOTICE);
    }

    /**
     * <p>[概 要] 監視SV送信用警報消込通知電文であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2020/12/22 III-V2-2 追加。</p>
     * @return 監視SV送信用警報確認（消込）通知電文なら true、そうでなければ false
     */
    public boolean isConfirmAlarmNotice() {
        return (value == CONFIRM_ALARM_NOTICE);
    }


    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {
        return new MsgKind();
    }

}

/*
 * $Log$
 */
