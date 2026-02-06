package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.wattmeterextr.wattmeterextr;


/**
 * <p>[概 要] 電力量採取機能機能の定数クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西野 淳子
 */
public final class WattmeterExtrConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WattmeterExtrConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "C0401";

    /**
     * 電力量採取機能の実行機能名です。
     */
    public static final String FUNCTION_NAME = "電力量採取機能";

    /**
     * 電力量採取スケジュール登録処理の実行機能名（処理名）です。
     */
    public static final String FUNCTION_NAME_INSERT = "電力量採取スケジュール登録処理";

    /**
     * 電力量採取要求受付処理の実行機能名（処理名）です。
     */
    public static final String FUNCTION_NAME_REQUEST = "電力量採取要求受付処理";

    /**
     * 電力量採取応答受付処理の実行機能名（処理名）です。
     */
    public static final String FUNCTION_NAME_REPLY = "電力量採取応答受付処理";

    /**
     * タイマ開始時刻です。
     */
    public static final int TIMER_START = 930;

    /**
     * 0秒（計測日時登録・更新用）です。
     */
    public static final String ZERO_SECOND = "00";

    /**
     * 最終時刻（23:59:59)です。
     */
    public static final String LAST_TIME = "235959";


    /**
     * 電力計測値（最大値（100000））です。
     */
    public static final long WATTMETER_MAX = 0x186A0;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private WattmeterExtrConstants() {
    }

}
/*
 * $Log: WattmeterExtrConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */