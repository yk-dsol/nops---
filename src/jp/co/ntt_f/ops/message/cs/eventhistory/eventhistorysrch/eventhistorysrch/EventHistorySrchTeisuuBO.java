package jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch;

/**
 * <P>[概 要] イベント区分の定数を管理します。</P>
 * <P>[詳 細] 特にありません。</P>
 * <P>[備 考] 特にありません。</P>
 * <P>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。 外部での同期は必要ありません。</P>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 */
public class EventHistorySrchTeisuuBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistorySrchTeisuuBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /* ***************大区分用定数******************** */
    /**
     * 操作を表します。
     */
    public static final String OPERA = "1";

    /**
     * 警報を表します。
     */
    public static final String ALARM = "2";

    /**
     * 対応を表します。
     */
    public static final String SUPPORT = "3";

    /**
     * 連絡配信を表します。
     */
    public static final String CONTACT = "4";

    /**
     * 遠隔制御を表します。
     */
    public static final String REMOTE = "5";

    /**
     * システム警報試験を表します。
     */
    public static final String TEST = "6";

    /* ****************中区分用定数******************* */
    /**
     * 機能起動を表します。
     */
    public static final String FUNC_START = "1";

    /**
     * データ操作を表します。
     */
    public static final String DATA_OPERA = "2";

    /**
     * 警報確認を表します。
     */
    public static final String ALARM_CONFIRM_M = "3";

    /**
     * 故障を表します。
     */
    public static final String TROUBLE = "4";

    /**
     * 停電を表します。
     */
    public static final String POWER_FAILURE = "5";

    /**
     * Ｂ系を表します。
     */
    public static final String B_KEI = "6";

    /**
     * しきい値を表します。
     */
    public static final String THRESHOLD = "7";

    /**
     * 通信異常を表します。
     */
    public static final String COMM_ERROR = "8";

    /**
     * 業務規制を表します。
     */
    public static final String BIZ_RGLT = "9";

    /**
     * 診断情報を表します。
     */
    public static final String EXAMIN_INFO = "10";

    /**
     * 試験情報を表します。
     */
    public static final String TEST_INFO = "11";

    /**
     * 対応基本情報を表します。
     */
    public static final String SUPPORT_BASIC = "12";

    /**
     * 対応基本+対応履歴を表します。
     */
    public static final String BASIC_AND_HIST = "13";

    /**
     * 対応履歴情報を表します。
     */
    public static final String SUPPORT_HIST = "14";

    /**
     * アラーム通知を表します。
     */
    public static final String ALARM_NOTICE = "15";

    /**
     * 電話・ＦＡＸ・メールを表します。
     */
    public static final String TEL_FAX_MAIL = "16";

    /**
     * 一般設備制御を表します。
     */
    public static final String GENERAL_CONTROL = "17";

    /**
     * ＭＡＣＳ設備制御を表します。
     */
    public static final String MACS_CONTROL = "18";

    /* ***************小区分用定数******************** */
    /**
     * ＳＭＪを表します。
     */
    public static final String IMPORTANT = "1";

    /**
     * ＭＪを表します。
     */
    public static final String MJ = "2";

    /**
     * ＭＮを表します。
     */
    public static final String MN = "3";

    /**
     * ＳＴを表します。
     */
    public static final String ST = "4";

    /**
     * ＵＳを表します。
     */
    public static final String US = "5";

    /**
     * ＭＪ以上を表します。
     */
    public static final String MJ_UP = "6";

    /**
     * ＭＮ以上を表します。
     */
    public static final String MN_UP = "7";

    /**
     * ＳＴ以上を表します。
     */
    public static final String ST_UP = "8";

    /**
     * ＵＳ以上を表します。
     */
    public static final String US_UP = "9";

    /**
     * MURE/IMRE通信異常を表します。
     */
    public static final String MURE_COMM_ERROR = "10";

    /**
     * RE通信異常を表します。
     */
    public static final String RE_COMM_ERROR = "11";

    /**
     * S/L通信異常を表します。
     */
    public static final String SLU_COMM_ERROR = "12";

    /**
     * M/L通信異常を表します。
     */
    public static final String MLU_COMM_ERROR = "13";

    /**
     * FU通信異常を表します。
     */
    public static final String FU_COMM_ERROR = "14";

    /**
     * 装置通信異常を表します。
     */
    public static final String SOTI_COMM_ERROR = "15";

    /**
     * SNMP通信異常を表します。
     */
    public static final String SNMP_COMM_ERROR = "16";

    /**
     * 簡易RE通信異常を表します。
     */
    public static final String BKUPRE_COMM_ERROR = "17";

    /**
     * 基盤異常を表します。
     */
    public static final String BASE_ERROR = "18";

    /**
     * 警報(BL)を表します。
     */
    public static final String ALARM_BL = "19";

    /**
     * 問合わせ(BL)を表します。
     */
    public static final String REQ_BL = "20";

    /**
     * 申告(BL)を表します。
     */
    public static final String DECLARATION_BL = "21";

    /**
     * 作業発見(BL)を表します。
     */
    public static final String WORK_DISCOVERY_BL = "22";

    /**
     * 警報(業拡)を表します。
     */
    public static final String ALARM_GYOKA = "23";

    /**
     * 問合わせ(業拡)を表します。
     */
    public static final String REQ_GYOKA = "24";

    /**
     * 申告(業拡)を表します。
     */
    public static final String DECLARATION_GYOKA = "25";

    /**
     * 作業発見(業拡)を表します。
     */
    public static final String WORK_DISCOVERY_GYOKA = "26";

    /**
     * 問合せを表します。
     */
    public static final String REQ = "27";

    /**
     * 申告を表します。
     */
    public static final String DECLARATION = "28";

    /**
     * 作業発見を表します。
     */
    public static final String WORK_DISCOVERY = "29";

    /**
     * 警報発生を表します。
     */
    public static final String ALARM_GEN = "30";

    /**
     * 警報復旧を表します。
     */
    public static final String ALARM_REST = "31";

    /**
     * 警報確認を表します。
     */
    public static final String ALARM_CONFIRM_S = "32";

    /**
     * ０報連絡を表します。
     */
    public static final String ZEROHOU_CONTACT = "33";

    /**
     * 駆付け要請を表します。
     */
    public static final String KAKETUKE_RE = "34";

    /**
     * 駆付けを表します。
     */
    public static final String KAKETUKE = "35";

    /**
     * お客様連絡を表します。
     */
    public static final String CUSTOMER_SRCH = "36";

    /**
     * 電力会社連絡を表します。
     */
    public static final String REN_DEN = "37";

    /**
     * メーカ連絡を表します。
     */
    public static final String MAKERREN = "38";

    /**
     * 終報連絡を表します。
     */
    public static final String REN_END_CONTACT = "39";

    /**
     * 仮復旧を表します。
     */
    public static final String TEMP_RECOVERY = "40";

    /**
     * 本復旧を表します。
     */
    public static final String RECOVERY = "41";

    /**
     * 最終検査を表します。
     */
    public static final String EKNSA = "42";

    /**
     * 情報連絡を表します。
     */
    public static final String INFO_CONTACT = "43";

    /**
     * 情報配信を表します。
     */
    public static final String INFO_PUBLISH = "44";

    /**
     * 入局を表します。
     */
    public static final String ENTER = "45";

    /**
     * 退局を表します。
     */
    public static final String EXIT = "46";

    /**
     * 修理・措置を表します。
     */
    public static final String SYUURI = "47";

    /**
     * その他を表します。
     */
    public static final String ELSE = "48";

    /**
     * NTT-F/FE連絡を表します。
     */
    public static final String NTTFFE_CONTACT = "49";

    /**
     * ビル連絡を表します。
     */
    public static final String BIL_CONTACT = "50";

    /**
     * 調達先連絡を表します。
     */
    public static final String SUPPLY_ADDRESS_CONTACT = "51";

}

/*
 * $Log: EventHistorySrchTeisuuBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */