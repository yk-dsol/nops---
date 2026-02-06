package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

/**
 * <p>[概 要] 定時計測採取機能の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class FixtimeMeasExtrConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "C0301";

    /**
     * 定時計測採取スケジュール登録要求処理の実行機能名（処理名）です。
     */
    public static final String FUNCTION_NAME_ENTRY = "定時計測採取スケジュール登録要求処理";

    /**
     * 定時計測採取基本情報変更要求処理の実行機能名（処理名）です。
     */
    public static final String FUNCTION_NAME_INFO_CHG = "定時計測採取基本情報変更要求処理";

    /**
     * 定時計測採取設備変更要求処理の実行機能名（処理名）です。
     */
    public static final String FUNCTION_NAME_EQUIP_CHG = "定時計測採取設備変更要求処理";

    /**
     * 定時計測採取スケジュール停止要求処理の実行機能名（処理名）です。
     */
    public static final String FUNCTION_NAME_STOP = "定時計測採取スケジュール停止要求処理";

    /**
     * 定時計測採取スケジュール削除要求処理の実行機能名（処理名）です。
     */
    public static final String FUNCTION_NAME_DELETE = "定時計測採取スケジュール削除要求処理";

    /**
     * 定時計測採取応答受付処理の実行機能名（処理名）です。
     */
    public static final String FUNCTION_NAME_REPLY = "定時計測採取応答受付処理";

    /**
     * 定時計測採取開始再要求処理の実行機能名（処理名）です。
     */
    public static final String FUNCTION_NAME_AGAIN = "定時計測採取開始再要求処理";

    /**
     * 定時計測採取タイムアウト処理の実行機能名（処理名）です。
     */
    public static final String FUNCTION_NAME_TIMEOUT = "定時計測採取タイムアウト処理";

    /**
     * 定時計測採取応答受信処理の実行機能名（処理名）です。
     */
    public static final String FUNCTION_NAME_RECV = "定時計測採取応答受信処理";

    /**
     * 定時計測スケジュールの上限規定値です。
     */
    public static final int MAX_FIXTIME_SCDUL = 30000;

    /**
     * デフォルトの定時計測起動調整時間です。
     */
    public static final int DEFAULT_START_CONTROL_TIME = 30;

    /**
     * デフォルトの定時計測タイマ設定値です。
     */
    public static final int DEFAULT_TIMER_SET_VAL = 300;

    /**
     * 再スケジュール時に起動開始時間に加算する秒数です。
     */
    public static final int RETRY_INTERVAL = 300;

    /**
     * 汎用コードマスタ「定時計測起動調整時間コード」のコード値です。
     */
    public static final String CODE_VALUE_CTRL = "0";

    /**
     * 汎用コードマスタ「定時計測タイマ設定値」のコード値です。
     */
    public static final String CODE_VALUE_TIMER = "1";

    /**
     * イベント履歴で使用される電文IDです。
     */
    public static final String EVENT_MESSAGE_ID = "C03010";

    /**
     * イベント履歴で使用される定時計測スケジュール登録の項番IDです。
     */
    public static final String EVENT_ITEM_ID_ENTRY = "1";

    /**
     * イベント履歴で使用される定時計測基本情報変更の項番IDです。
     */
    public static final String EVENT_ITEM_ID_BASE_CHG = "2";

    /**
     * イベント履歴で使用される定時計測設備変更の項番IDです。
     */
    public static final String EVENT_ITEM_ID_EQUIP_CHG = "3";

    /**
     * イベント履歴で使用される定時計測スケジュール停止の項番IDです。
     */
    public static final String EVENT_ITEM_ID_STOP = "4";

    /**
     * イベント履歴で使用される定時計測スケジュール削除の項番IDです。
     */
    public static final String EVENT_ITEM_ID_DELETE = "5";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private FixtimeMeasExtrConstants() {
    }

}

/*
 * $Log: FixtimeMeasExtrConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */