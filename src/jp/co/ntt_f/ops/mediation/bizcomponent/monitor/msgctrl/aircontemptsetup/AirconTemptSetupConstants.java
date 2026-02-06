package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

/**
 * <p>[概 要] 空調温度設定機能の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
final class AirconTemptSetupConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "A1862";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    public static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    public static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    public static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    public static final String INFO_END = "LZ00107";

    /**
     * 不正電文受信のメッセージIDです。
     */
    public static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * 通信異常（接続異常）のメッセージＩＤです。
     */
    public static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * 該当データなしのメッセージIDです。
     */
    public static final String ERR_NOTFOUND = "LZ00108";

    /**
     * ＭＡＣＳⅢを示すコード値です。
     */
    public static final String MACS3 = "3";

    /**
     * ＭＡＣＳⅣを示すコード値です。
     */
    public static final String MACS4 = "4";

    /**
     * ユニット番号を示すコード値です。
     */
    public static final String UNIT_NO = "00";

    /**
     * INT型カラムの初期値を示すコード値です。
     */
    public static final int INT_INIT = 0;

    /**
     * 空調温度設定値情報要求（ＭＡＣＳⅢ）の業務識別子です。
     */
    public static final String INFOREQ_BUSINESS_ID_MACS3 = "M9020102";

    /**
     * 空調温度設定値情報要求（ＭＡＣＳⅣ）の業務識別子です。
     */
    public static final String INFOREQ_BUSINESS_ID_MACS4 = "M9020112";

    /**
     * 空調温度設定値情報要求（ＭＡＣＳⅢ）のRE・IDです。
     */
    public static final byte[] INFOREQ_RE_ID_MACS3 = {(byte) 0xA5, (byte) 0xF0};

    /**
     * 空調温度設定値情報要求（ＭＡＣＳⅣ）のRE・IDです。
     */
    public static final byte[] INFOREQ_RE_ID_MACS4 = {(byte) 0xA8, (byte) 0xF0};

    /**
     * 空調温度設定値情報応答（ＭＡＣＳⅢ）の業務識別子です。
     */
    public static final String INFOREPLY_BUSINESS_ID_MACS3 = "M9020103";

    /**
     * 空調温度設定値情報応答（ＭＡＣＳⅣ）の業務識別子です。
     */
    public static final String INFOREPLY_BUSINESS_ID_MACS4 = "M9020113";

    /**
     * 空調温度設定値変更要求（ＭＡＣＳⅢ）の業務識別子です。
     */
    public static final String CHGREQ_BUSINESS_ID_MACS3 = "M9020202";

    /**
     * 空調温度設定値変更要求（ＭＡＣＳⅣ）の業務識別子です。
     */
    public static final String CHGREQ_BUSINESS_ID_MACS4 = "M9020212";

    /**
     * 空調温度設定値変更要求（ＭＡＣＳⅢ）のRE・IDです。
     */
    public static final byte[] CHGREQ_RE_ID_MACS3 = {(byte) 0xA5, (byte) 0xF0};

    /**
     * 空調温度設定値変更要求（ＭＡＣＳⅣ）のRE・IDです。
     */
    public static final byte[] CHGREQ_RE_ID_MACS4 = {(byte) 0xA8, (byte) 0xF0};

    /**
     * 空調温度設定値変更応答（ＭＡＣＳⅢ）の業務識別子です。
     */
    public static final String CHGREPLY_BUSINESS_ID_MACS3 = "M9020203";

    /**
     * 空調温度設定値変更応答（ＭＡＣＳⅣ）の業務識別子です。
     */
    public static final String CHGREPLY_BUSINESS_ID_MACS4 = "M9020213";

    /**
     * 空調温度設定値異常（ＭＡＣＳⅢ）の業務識別子です。
     */
    public static final String TRBL_BUSINESS_ID_MACS3 = "M9020301";

    /**
     * 空調温度設定値異常（ＭＡＣＳⅣ）の業務識別子です。
     */
    public static final String TRBL_BUSINESS_ID_MACS4 = "M9020311";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private AirconTemptSetupConstants() {
    }

}

/*
 * $Log: AirconTemptSetupConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
