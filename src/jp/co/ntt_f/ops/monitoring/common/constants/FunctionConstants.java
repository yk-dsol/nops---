package jp.co.ntt_f.ops.monitoring.common.constants;

/**
 * <p>[概 要] 監視サーバで設定する送信元機能名の定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/01/19 v2_2-18 変更</p>
 *            2008/01/15 v3_2-35 変更
 *            2020/12/22 III-V2-2 変更。</p>
 * <p>Copyright(c) 2005,2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 伴 宏瑛
 * @author 2007/01/19 大久保　彰 v2_2-18 変更
 * @author 2008/01/15 米谷 幸城 v3_2-35 追加
 * @author 2020/12/22 陳 ろ III-V2-2 変更。
 */
public final class FunctionConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 警報分析登録機能を表す機能名です。
     */
    public static final String ALARM_ANALYZE_ENTRY_NM = "警報分析登録機能";

    /**
     * 警報分析登録機能を表す機能ＩＤです。
     */
    public static final String ALARM_ANALYZE_ENTRY_ID = "A1001";

    /**
     * 警報分析通知機能を表す機能名です。
     */
    public static final String ALARM_ANALYZE_NOTICE_NM = "警報分析通知機能";

    /**
     * 警報分析通知機能を表す機能ＩＤです。
     */
    public static final String ALARM_ANALYZE_NOTICE_ID = "A1002";

    /**
     * マスク管理機能を表す機能名です。
     */
    public static final String MSK_MANAGE_NM = "マスク管理機能";

    /**
     * マスク管理機能を表す機能ＩＤです。
     */
    public static final String MSK_MANAGE_ID = "A0901";

    /**
     * 時間しきい値管理機能を表す機能名です。
     */
    public static final String TIMER_THRHLD_MANAGE_NM = "時間しきい値管理機能";

    /**
     * 時間しきい値管理機能を表す機能ＩＤです。
     */
    public static final String TIMER_THRHLD_MANAGE_ID = "A1004";

    /**
     * 通信異常管理機能を表す機能名です。
     */
    public static final String COMM_TRBL_MANAGE_NM = "通信異常管理機能";

    /**
     * 通信異常管理機能を表す機能ＩＤです。
     */
    public static final String COMM_TRBL_MANAGE_ID = "A1101";

    /**
     * 停電直前情報登録機能を表す機能名です。
     */
    public static final String POWERFAIL_LATEST_INFO_ENTRY_NM = "停電直前情報登録機能";

    /**
     * 停電直前情報登録機能を表す機能ＩＤです。
     */
    public static final String POWERFAIL_LATEST_INFO_ENTRY_ID = "A1010";

    /**
     * 監視タイマ管理機能を表す機能名です。
     */
    public static final String MONITOR_TIMER_MANAGE_NM = "監視タイマ管理機能";

    /**
     * 監視タイマ管理機能を表す機能ＩＤです。
     */
    public static final String MONITOR_TIMER_MANAGE_ID = "A2201";

    /**
     * 簡易ＲＥ警報分析機能を表す機能名です。
     */
    public static final String BKUP_RE_ALARM_ANALYZE_NM = "簡易ＲＥ警報分析機能";

    /**
     * 簡易ＲＥ警報分析機能を表す機能ＩＤです。
     */
    public static final String BKUP_RE_ALARM_ANALYZE_ID = "A1005";

    /**
     * マクロ警報生成機能を表す機能名です。
     */
    public static final String MACRO_ALARM_MAKING_NM = "マクロ警報生成機能";

    /**
     * マクロ警報生成機能を表す機能ＩＤです。
     */
    public static final String MACRO_ALARM_MAKING_ID = "A0801";

    /**
     * 設備状態管理機能を表す機能名です。
     */
    public static final String EQUIP_STAT_MANAGE_NM = "設備状態管理機能";

    /**
     * 設備状態管理機能を表す機能ＩＤです。
     */
    public static final String EQUIP_STAT_MANAGE_ID = "A1003";

    /**
     * 監視サーバ障害対応機能を表す機能名です。
     */
    public static final String MONITOR_NODE_TRBL_NM = "監視サーバ障害対応機能";

    /**
     * 監視サーバ障害対応機能を表す機能ＩＤです。
     */
    public static final String MONITOR_NODE_TRBL_ID = "A2401";

    /**
     * データ反映機能を表す機能名です。
     */
    public static final String DATA_REFLECT_NM = "データ反映機能";

    /**
     * データ反映機能を表す機能ＩＤです。
     */
    public static final String DATA_REFLECT_ID = "A2501";

    /**
     * 端末管理更新機能を表す機能名です。
     */
    public static final String TERM_MANAGE_UPDATE_NM = "端末管理更新機能";

    /**
     * 端末管理更新機能を表す機能ＩＤです。
     */
    public static final String TERM_MANAGE_UPDATE_ID = "A2601";

//  v2_2-18 変更開始
    /**
     * 停電状態管理機能の機能ＩＤを表します。
     */
    public static final String INFO_POWERFAILMANAGE_ID = "A2901";

    /**
     * 停電状態管理機能の機能名を表します。
     */
    public static final String INFO_POWERFAILMANAGE_NM = "停電状態管理機能";
//  v2_2-18 変更終了

    // v3_2-35 追加開始
    /**
     * 簡易しきい値逸脱チェックタイマ登機能の機能名を表します。
     */
    public static final String KANNI_THRHLD_TIMER_SCHEDULING_NM = "簡易しきい値逸脱チェックタイマ登機能";

    /**
     * 簡易しきい値管理機能の機能名を表します。
     */
    public static final String KANNI_THRHLD_TIMER_MANAGE_NM = "簡易しきい値管理機能";

    /**
     * 簡易しきい値管理機能を表す機能ＩＤです。
     */
    public static final String KANNI_THRHLD_TIMER_MANAGE_ID = "M0601";

    /**
     * アラーム管理機能の機能ＩＤを表します。
     */
    public static final String NOTICEINFO_MANAGE_ID = "M0301";

    /**
     * アラーム管理機能の機能名を表します。
     */
    public static final String NOTICEINFO_MANAGE_NM = "アラーム管理機能";

    /**
     * アラームタイマ管理機能の機能ＩＤを表します。
     */
    public static final String INFO_NOTICEINFOTIMER_ID = "M0302";

    /**
     * アラームタイマ管理機能の機能名を表します。
     */
    public static final String INFO_NOTICEINFOTIMER_NM = "アラームタイマ管理機能";

    //v_3-2-35 追加終了

    // III-V2-2 追加開始
    /**
     * 警報確認管理機能を表す機能名です。
     */
    public static final String CONFIRM_ALARM_MANAGE_NM = "警報確認管理機能";

    /**
     * 警報確認管理機能を表す機能ＩＤです。
     */
    public static final String CONFIRM_ALARM_MANAGE_ID = "A3101";
    // III-V2-2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] インスタンス生成不可です。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private FunctionConstants() {
    }

}

/*
 * $Log$
 */
