package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 簡易しきい値ステータスコードの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/1/18 v3_2-35 新規
 *            2008/04/22 CW32-0489 SIバグ修正。</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/1/18 宮澤 宇寛 初版
 * @author 2008/4/22 山田 直樹 CW32-0489 SIバグ修正
 */
public final class KanninStsCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanninStsCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 0:正常を表します。
     */
    public static final int NORMAL = 0;

    /**
     * 1:逸脱済みを表します。
     */
    public static final int DEVIATED = 1;

    /**
     * 2:逸脱通知済み（アラーム確認待ち）を表します。
     */
    public static final int DEVIATED_NOTICE_ALARM_CONFIRM = 2;

    /**
     * 3:終了済みを表します。
     */
    public static final int END = 3;

    /**
     * 4:終了通知済み（アラーム確認待ち）を表します。
     */
    public static final int END_NOTICE_ALARM_CONFIRM = 4;

    /**
     * 5:タイムアウト時対象装置なしを表します。
     */
    public static final int TIMEOUT_NO_TARGET_EQUIP = 5;

    // CW32-0489 SI追加開始
    /**
     * 6:終了済(対象装置なし)を表します。
     */
    public static final int END_NO_TARGET_EQUIP = 6;

    /**
     * 7:終了通知済み（対象装置なし）を表します。
     */
    public static final int END_CONFIRM_NO_TARGET_EQUIP = 7;
    // CW32-0489 SI追加終了

    /**
     * 8:定間隔計測開始時エラー（システム異常）を表します。
     */
    public static final int REGINT_MEAS_ERR_SYSTEM_TRBL = 8;

    /**
     * 9:定間隔計測開始時エラー（対象装置なし）を表します。
     */
    public static final int REGINT_MEAS_ERR_NO_TARGET_EQUIP = 9;

    /**
     * 11:定間隔計測開始時エラー（要求数制限エラー）を表します。
     */
    public static final int REGINT_MEAS_ERR_REQ_NUM_ERR = 11;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private KanninStsCdConstants() {
    }
}

/*
 * $Log: KanninStsCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */