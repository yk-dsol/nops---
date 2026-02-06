package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 要求種別CDの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class YoukyuSbtConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: YoukyuSbtConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 定間隔計測を表します。
     */
    public static final int REG_INT_MEASUREMENT = 1;

    /**
     * 日報情報収集を表します。
     */
    public static final int DAY_REPT_INFO_COLLECT = 2;

    /**
     * システム試験要求を表します。
     */
    public static final int SYSTEM_TEST_REQUEST = 3;

    /**
     * リレー制御を表します。
     */
    public static final int RELAY_CONTROL = 4;

    /**
     * 遠隔制御を表します。
     */
    public static final int REMOTE_CONTROL = 5;

    /**
     * 遠隔試験を表します。
     */
    public static final int REMOTE_TEST = 6;

    /**
     * 自動遠隔試験を表します。
     */
    public static final int AUTOMATIC_REMOTE_TEST = 7;

    /**
     * 電力計を表します。
     */
    public static final int WATTMETER = 8;

    /**
     * 診断情報収集を表します。
     */
    public static final int CHECKUP_INFO_COLLECT = 9;

    /**
     * 空調温度設定を表します。
     */
    public static final int AIRCON_TEMPT_SETUP = 10;

    /**
     * 運転状態情報収集を表します。
     */
    public static final int OPE_STATE_INFO_COLLECT = 11;

    /**
     * 定時計測スケジュールを表します。
     */
    public static final int FIXED_TIME_MEAS_SCHEDULE = 12;

    /**
     * 更新データ取得を表します。
     */
    public static final int UPDATE_DATA_GET = 19;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private YoukyuSbtConstants() {
    }

}

/*
 * $Log: YoukyuSbtConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */