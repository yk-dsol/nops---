package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] エラーＣＤの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/16 v3_1-473 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2007/11/16 野崎 啓史 v3_1-437 変更
 */
public final class ErrorCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ErrorCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 異常なしを表します。
     */
    public static final String NORMAL = "0000";

    /**
     * 要求数オーバを表します。
     */
    public static final String REQ_OVER = "0001";

    /**
     * 該当装置無しを表します。
     */
    public static final String SOTI_NONE = "0002";

    /**
     * 該当ＲＥ無しを表します。
     */
    public static final String RE_NONE = "0003";

    /**
     * 該当装置通信異常を表します。
     */
    public static final String SOTI_COMM_ERROR = "0004";

    /**
     * 該当ＲＥ通信異常を表します。
     */
    public static final String RE_COMM_ERROR = "0005";

    /**
     * 装置無応答を表します。
     */
    public static final String SOTI_RES_NONE = "0006";

    /**
     * 業務規制中を表します。
     */
    public static final String BIZ_RGLT = "0007";

    /**
     * 業務排他を表します。
     */
    public static final String BIZ_EXCLUS = "0008";

    /**
     * システム警報試験不可を表します。
     */
    public static final String ALARM_TEST_IMPOSSIBLE = "0009";

    /**
     * シリアルＲＥ規制中を表します。
     */
    public static final String SERIAL_RE_RGLT = "000A";

    /**
     * ＤＩ発生中を表します。
     */
    public static final String DI_GENERATE = "8001";

    /**
     * 運転状態情報採取中を表します。
     */
    public static final String STATE_GET = "8002";

    /**
     * 手動遠隔試験中を表します。
     */
    public static final String MANU_REMOTE_TEST = "8003";

    /**
     * 手元試験中を表します。
     */
    public static final String LOCAL_TEST = "8004";

    /**
     * 自動遠隔試験中を表します。
     */
    public static final String AUTO_REMOTE_TEST = "8005";

    /**
     * 遠隔制御中を表します。
     */
    public static final String REMOTE_CTRL = "8006";

    /**
     * ＲＥ試験中を表します。
     */
    public static final String RE_TEST = "8007";

    /**
     * 該当装置削除を表します。
     */
    public static final String SOTI_DELETE = "8008";

    /**
     * データ未取得を表します。
     */
    public static final String ERROR_CD_UNSET = "8009";

    /**
     * ＭＵＲＥ通信異常を表します。
     */
    public static final String MURE_COMM_ERROR = "9001";

    /**
     * ＭＵＲＥ無応答を表します。
     */
    public static final String MURE_RES_NONE = "9002";

    /**
     * サーバ応答異常を表します。
     */
    public static final String SERVER_RES_ERROR = "9003";

    /**
     * サーバ無応答を表します。
     */
    public static final String SERVER_RES_NONE = "9004";

    /**
     * 他端末実施中を表します。
     */
    public static final String OTHER_TERM_ACT = "9005";

    /**
     * ＭＵＲＥ業務規制中を表します。
     */
    public static final String MURE_BIZ_RGLT = "9006";

    /**
     * シリアル制御不可を表します。
     */
    public static final String SERIAL_CONTROL_IMPOSSIBLE = "9007";

    /**
     * 空調温度設定値異常を表します。
     */
    public static final String AIRCON_TEMPT_SETUP_ERROR = "9008";

    /**
     * 設定変更処理中を表します。
     */
    public static final String SETUP_CHANGING = "9009";

    /**
     * ゾーン通信異常を表します。
     */
    public static final String ZONE_CONN_ERROR = "9010";

    /**
     * 指定ゾーンなしを表します。
     */
    public static final String TARGET_ZONE_NONE = "9011";

    // v3_1-437 追加開始
    /**
     * その他異常を表します。
     */
    public static final String ABNORMAL = "9999";
    // v3_1-437 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private ErrorCdConstants() {

    }
}

/*
 * $Log: ErrorCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */