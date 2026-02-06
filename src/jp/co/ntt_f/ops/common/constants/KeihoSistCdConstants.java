package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 警報識別詳細ＣＤの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class KeihoSistCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoSistCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 未設定を表します。
     */
    public static final int NON_SETUP = 0;

    /**
     * 監視上限を表します。
     */
    public static final int MONITOR_MAX = 1;

    /**
     * 監視下限を表します。
     */
    public static final int MONITOR_MIN = 2;

    /**
     * 保全上限を表します。
     */
    public static final int MAINTENANCE_MAX = 3;

    /**
     * 保全下限を表します。
     */
    public static final int MAINTENANCE_MIN = 4;

    /**
     * 時間しきい値１を表します。
     */
    public static final int TIME_THRHID1 = 5;

    /**
     * 時間しきい値２を表します。
     */
    public static final int TIME_THRHID2 = 6;

    /**
     * 基板異常を表します。
     */
    public static final int BASE_ERROR = 7;

    /**
     * ＭＵＲＥ／ＩＭＲＥ通信異常を表します。
     */
    public static final int MURE_COMM_ERROR = 8;

    /**
     * ＲＥ通信異常を表します。
     */
    public static final int RE_COMM_ERROR = 9;

    /**
     * Ｓ／Ｌ‐Ｕ通信異常を表します。
     */
    public static final int SLU_COMM_ERROR = 10;

    /**
     * Ｍ／Ｌ‐Ｕ通信異常を表します。
     */
    public static final int MLU_COMM_ERROR = 11;

    /**
     * ＦＵ通信異常を表します。
     */
    public static final int FU_COMM_ERROR = 12;

    /**
     * 装置通信異常を表します。
     */
    public static final int SOTI_COMM_ERROR = 13;

    /**
     * ＳＮＭＰ装置通信異常を表します。
     */
    public static final int SNMP_COMM_ERROR = 14;

    /**
     * 簡易ＲＥ通信異常を表します。
     */
    public static final int BKUPRE_COMM_ERROR = 15;

    /**
     * 業務規制を表します。
     */
    public static final int BIZ_RGLT = 16;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private KeihoSistCdConstants() {

    }
}

/*
 * $Log: KeihoSistCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */