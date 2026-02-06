package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
//III-V2-2 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailCL;


/**
 * <p>[概 要] ワーカースレッドで画面にイベントを通知する処理を実行させる為のクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry1.4.1</p>
 * <p>[履 歴] 2020/12/25 III-V2-2 変更</p>
 * <p>Copyright(c) 2005,2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 大畑 康一
 * @author 2020/12/25 鈴木 蒼也 III-V2-2 変更
 */
public final class FireEventTask implements IEventTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 監視画面イベントオブジェクトです。
     */
    private MonitoringEvent event;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEvent 画面に通知するイベントオブジェクト
     */
    public FireEventTask(MonitoringEvent newEvent) {
        this.event = newEvent;
    }

    /**
     * <p>[概 要] イベント通知処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void execute() {
        switch (event.getId()) {
            case MonitoringEvent.ASYNC_ALARM:
                // 非同期警報受信イベント
            case MonitoringEvent.STATE_CHANGE_ALARM:
                // 状態変化受信通知イベント
            case MonitoringEvent.KEIHO_MSK_CHANGE:
                // 警報マスク設定フラグ変更通知イベント
            case MonitoringEvent.MASK_ON:
                // 多発マスク設定イベント
            case MonitoringEvent.MASK_OFF:
                // 多発マスク解除イベント
            case MonitoringEvent.COMMON_ALARM:
                // 共有警報受信通知イベント

                // ビルIDで対象画面にイベント通知
                MonitoringScreenManager.getInstance().fireBillAlarmEvent(event);
                break;
                
            // III-V2-2 追加開始
            case MonitoringEvent.ALARM_ERASED:
                // 警報消込通知イベント
                
                // 警報確認詳細画面にイベント通知
                MonitoringScreenManager.getInstance().fireFunctionEvent(event,ConfirmAlarmDetailCL.FUNCTION_ID);
                break;
            // III-V2-2 追加終了
            case MonitoringEvent.INITIAL_LOAD_DISP:
                // 初期表示イベント
            case MonitoringEvent.ALARM_CONFIRMED:
                // 警報確認イベント
            case MonitoringEvent.TOKUTEI_FLG_UPDATE:
                // 特定作業中更新イベント
            case MonitoringEvent.REGULAR_INTERVALS:
                // 一定間隔経過イベント
            default:
                // 全画面にイベント通知
                MonitoringScreenManager.getInstance().fireAlarmEvent(event);
                break;
        }
    }
}

/*
 * $Log$
 */