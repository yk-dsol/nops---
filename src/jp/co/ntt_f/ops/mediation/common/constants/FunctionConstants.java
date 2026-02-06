package jp.co.ntt_f.ops.mediation.common.constants;

/**
 * <p>[概 要] 通信サーバで設定する送信元機能名の定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class FunctionConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FunctionConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ＭＵＲＥ／ＩＭＲＥ接続機能の機能ＩＤを表します。
     */
    public static final String MURE_CONNECT_ID = "A1901";

    /**
     * ＭＵＲＥ／ＩＭＲＥ接続機能の機能名を表します。
     */
    public static final String MURE_CONNECT_NM = "ＭＵＲＥ／ＩＭＲＥ接続機能";

    /**
     * 地気変化機能の機能ＩＤを表します。
     */
    public static final String GROUND_CHG_ID = "A1801";

    /**
     * 地気変化機能の機能名を表します。
     */
    public static final String GROUND_CHG_NM = "地気変化機能";

    /**
     * 計測しきい値逸脱情報機能の機能ＩＤを表します。
     */
    public static final String MEAS_THRHLD_ID = "A1802";

    /**
     * 計測しきい値逸脱情報機能の機能名を表します。
     */
    public static final String MEAS_THRHLD_NM = "計測しきい値逸脱情報機能";

    /**
     * 通信異常機能の機能ＩＤを表します。
     */
    public static final String COMM_TRBL_ID = "A1806";

    /**
     * 通信異常機能の機能名を表します。
     */
    public static final String COMM_TRBL_NM = "通信異常機能";

    /**
     * 業務規制の機能ＩＤを表します。
     */
    public static final String RGLT_ID = "A1807";

    /**
     * 業務規制の機能名を表します。
     */
    public static final String RGLT_NM = "業務規制機能";

    /**
     * 基板異常機能の機能ＩＤを表します。
     */
    public static final String SUBSTRT_ID = "A1803";

    /**
     * 基板異常機能の機能名を表します。
     */
    public static final String SUBSTRT_NM = "基板異常機能";

    /**
     * サーバ間通信機能の機能ＩＤを表します。
     */
    public static final String SERVER_COMM_ID = "A1601";

    /**
     * サーバ間通信機能の機能名を表します。
     */
    public static final String SERVER_COMM_NM = "サーバ間通信機能";

    /**
     * ＳＮＭＰ装置Ｔｒａｐ受信機能の機能ＩＤを表します。
     */
    public static final String SNMP_TRAP_ID = "A2101";

    /**
     * ＳＮＭＰ装置Ｔｒａｐ受信機能の機能名を表します。
     */
    public static final String SNMP_TRAP_NM = "ＳＮＭＰ装置Ｔｒａｐ受信機能";

    /**
     * ＳＮＭＰ接続情報更新機能の機能ＩＤを表します。
     */
    public static final String SNMP_COMM_ID = "A1902";

    /**
     * ＳＮＭＰ接続情報更新機能の機能名を表します。
     */
    public static final String SNMP_COMM_NM = "ＳＮＭＰ接続情報更新機能";

    /**
     * ＳＮＭＰ情報要求機能の機能ＩＤを表します。
     */
    public static final String SNMP_REQ_ID = "A1804";

    /**
     * ＳＮＭＰ情報要求機能の機能名を表します。
     */
    public static final String SNMP_REQ_NM = "ＳＮＭＰ情報要求機能";

    /**
     * ＳＮＭＰ情報収集機能の機能ＩＤを表します。
     */
    public static final String SNMP_COLLECT_ID = "A1805";

    /**
     * ＳＮＭＰ情報収集機能の機能名を表します。
     */
    public static final String SNMP_COLLECT_NM = "ＳＮＭＰ情報収集機能";

    /**
     * 簡易ＲＥ情報要求機能の機能ＩＤを表します。
     */
    public static final String BKUP_REQ_ID = "A1808";

    /**
     * 簡易ＲＥ情報要求機能の機能名を表します。
     */
    public static final String BKUP_REQ_NM = "簡易ＲＥ情報要求機能";

    /**
     * 簡易ＲＥ情報収集機能の機能ＩＤを表します。
     */
    public static final String BKUP_COLLECT_ID = "A1809";

    /**
     * 簡易ＲＥ情報収集機能の機能名を表します。
     */
    public static final String BKUP_COLLECT_NM = "簡易ＲＥ情報収集機能";

    /**
     * 通信サーバ障害対応機能の機能ＩＤを表します。
     */
    public static final String TRBL_SUPPORT_ID = "A2301";

    /**
     * 通信サーバ障害対応機能の機能名を表します。
     */
    public static final String TRBL_SUPPORT_NM = "通信サーバ障害対応機能";

    /**
     * 初期情報取得要求機能の機能ＩＤを表します。
     */
    public static final String INIT_INFO_GET_REQUEST_ID = "A1810";

    /**
     * 初期情報取得要求機能の機能名を表します。
     */
    public static final String INIT_INFO_GET_REQUEST_NM = "初期情報取得要求機能";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] インスタンス生成不可です。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private FunctionConstants() {
    }

}
/*
 * $Log: FunctionConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */