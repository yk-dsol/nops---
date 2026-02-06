package jp.co.ntt_f.ops.client.monitoring.monitoring.base;

import java.util.EventObject;

/**
 * <p>[概 要] 監視業務で発生するイベントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry1.4.1</p>
 * <p>[履 歴] 2007/01/24 v2_2-18 変更
 *            2020/12/25 III-V2-2 変更</p>
 * <p>Copyright(c) 2005,2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 福井 紀隆
 * @author 2007/01/24 金 鍾煥 v2_2-18 変更
 * @author 2020/12/25 鈴木 蒼也 III-V2-2 変更
 */
public class MonitoringEvent extends EventObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 初期ロード情報開始通知を示します。
     */
    public static final int INITIAL_LOAD_START = 1;

    /**
     * 初期ロード情報表示通知を示します。
     */
    public static final int INITIAL_LOAD_DISP = 2;

    /**
     * 非同期警報受信通知を示します。
     */
    public static final int ASYNC_ALARM = 3;

    /**
     * 状態変化受信通知を示します。
     */
    public static final int STATE_CHANGE_ALARM = 4;

    /**
     * 警報マスク設定フラグ変更通知を示します。
     */
    public static final int KEIHO_MSK_CHANGE = 5;

    /**
     * 警報確認通知を示します。
     */
    public static final int ALARM_CONFIRMED = 6;

    /**
     * 多発マスク設定通知を示します。
     */
    public static final int MASK_ON = 7;

    /**
     * 多発マスク解除通知を示します。
     */
    public static final int MASK_OFF = 8;

    /**
     * 共有警報受信通知を示します。
     */
    public static final int COMMON_ALARM = 9;

    /**
     * 特定作業中フラグ更新通知を示します。
     */
    public static final int TOKUTEI_FLG_UPDATE = 10;

    /**
     * 一定間隔イベント通知を示します。
     */
    public static final int REGULAR_INTERVALS = 11;

    // v2_2-18 追加開始
    /**
     * 非同期ビル停電管理電文受信通知を示します。
     */
    public static final int ASYNC_POWERFAIL = 12;

    /**
     * ビル停電管理状態変化電文受信通知を示します。
     */
    public static final int STATE_CHANGE_POWERFAIL = 13;

    /**
     * 停電確認通知を示します。
     */
    public static final int POWERFAIL_CONFIRMED = 14;
    // v2_2-18 追加終了
    
    // III-V2-2 追加開始
    /**
     * 警報消込通知を示します。
     */
    public static final int ALARM_ERASED = 15;
    // III-V2-2 追加終了

    /**
     * イベントIDです。
     * <ol type="1">
     * <li>初期ロード情報開始通知：MonitoringAlarmEvent.INITIAL_LOAD_START</li>
     * <li>初期ロード情報表示通知：MonitoringAlarmEvent.INITIAL_LOAD_DISP</li>
     * <li>非同期警報受信：MonitoringAlarmEvent.ASYNC_ALARM</li>
     * <li>状態変化受信：MonitoringAlarmEvent.STATE_CHANGE_ALARM</li>
     * <li>警報マスク設定フラグ変更：MonitoringAlarmEvent.KEIHO_MSK_CHANGE</li>
     * <li>警報確認通知：MonitoringAlarmEvent.ALARM_CONFIRMED</li>
     * <li>多発マスク設定：MonitoringAlarmEvent.MASK_ON</li>
     * <li>多発マスク解除：MonitoringAlarmEvent.MASK_OFF</li>
     * <li>共有警報受信：MonitoringAlarmEvent.ALARM_COMMON</li>
     * <li>特定作業中フラグ更新：MonitoringAlarmEvent.TOKUTEI_FLG_UPDATE</li>
     * <li>一定間隔イベント通知：MonitoringAlarmEvent.REGULAR_INTERVALS</li>
     * <li>非同期ビル停電管理電文受信通知：MonitoringAlarmEvent.ASYNC_POWERFAIL</li>
     * <li>ビル停電管理状態変化電文受信通知：MonitoringAlarmEvent.STATE_CHANGE_POWERFAIL</li>
     * <li>停電確認通知：MonitoringAlarmEvent.POWERFAIL_CONFIRMED</li>
     * <li>警報消込通知：MonitoringAlarmEvent.ALARM_ERASED</li>
     * </ol>
     */
    private int id;

    /**
     * イベントのパラメータ情報です。
     */
    private IMonitoringEventParameters eventParameters;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSource イベントソース
     * @param newId イベントID
     * @param newEventParameters イベントのパラメータ情報
     */
    public MonitoringEvent(Object newSource, int newId,
        IMonitoringEventParameters newEventParameters) {

        super(newSource);
        this.id = newId;
        eventParameters = newEventParameters;
    }

    /**
     * <p>[概 要] イベントIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベントID
     */
    public int getId() {

        return id;
    }

    /**
     * <p>[概 要] イベントのパラメータ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベントのパラメータ情報
     */
    public IMonitoringEventParameters getEventParameters() {

        return eventParameters;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("source = {");
        sb.append(super.getSource());
        sb.append("}, id = {");
        switch (id) {
        case INITIAL_LOAD_START:
            sb.append("INITIAL_LOAD_START");
            break;
        case INITIAL_LOAD_DISP:
            sb.append("INITIAL_LOAD_DISP");
            break;
        case ASYNC_ALARM:
            sb.append("ASYNC_ALARM");
            break;
        case STATE_CHANGE_ALARM:
            sb.append("STATE_CHANGE_ALARM");
            break;
        case KEIHO_MSK_CHANGE:
            sb.append("KEIHO_MSK_CHANGE");
            break;
        case ALARM_CONFIRMED:
            sb.append("ALARM_CONFIRMED");
            break;
        case MASK_ON:
            sb.append("MASK_ON");
            break;
        case MASK_OFF:
            sb.append("MASK_OFF");
            break;
        case COMMON_ALARM:
            sb.append("COMMON_ALARM");
            break;
        case TOKUTEI_FLG_UPDATE:
            sb.append("TOKUTEI_FLG_UPDATE");
            break;
        case REGULAR_INTERVALS:
            sb.append("REGULAR_INTERVALS");
            break;
        // v2_2-18 追加開始
        case ASYNC_POWERFAIL:
            sb.append("ASYNC_POWERFAIL");
            break;
        case STATE_CHANGE_POWERFAIL:
            sb.append("STATE_CHANGE_POWERFAIL");
            break;
        case POWERFAIL_CONFIRMED:
            sb.append("POWERFAIL_CONFIRMED");
            break;
        // v2_2-18 追加終了
        // III-V2-2 追加開始
        case ALARM_ERASED:
            sb.append("ALARM_ERASED");
            break;
        // III-V2-2 追加終了
        default:
            sb.append("UNKNOWN");
            break;
        }
        sb.append("}, eventParameters = {");
        sb.append(eventParameters);
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log$
 */