package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

// III-V2-2-1745 追加開始
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
// III-V2-2-1745 追加終了
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IMonitoringEventListener;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEventHook;
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailCL;


/**
 * <p>[概 要] 監視画面管理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE8, Raspberry1.4.1</p>
 * <p>[履 歴] 2020/12/25 III-V2-2 変更
 *            2021/02/05 III-V2-2-1745 修正</p>
 * <p>Copyright(c) 2005,2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 大畑 康一
 * @author 2020/12/25 鈴木 蒼也 III-V2-2 変更
 * @author 2021/02/05 鈴木 蒼也 III-V2-2-1745 修正
 */
public final class MonitoringScreenManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final MonitoringScreenManager instance = new MonitoringScreenManager();

    /**
     * 警報リスナのリストです。
     */
    private final Map listeners = Collections.synchronizedMap(new HashMap());

    /**
     * イベントと画面との中継役です。
     */
    private final EventChannel channel = new EventChannel();
    
    // III-V2-2-1745 追加開始
    /**
     * 画面IDを指定したイベント通知時に通知対象の画面が存在しなかった場合に出力する警告ログ
     */
    private static final String NOT_CREATED_SCREEN_WARN_LOG = "LA00047";
    // III-V2-2-1745 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private MonitoringScreenManager() {

    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static MonitoringScreenManager getInstance() {

        return instance;
    }

    /**
     * <p>[概 要] 指定された機能 ID が登録されているかどうかの検証を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionId 機能ID
     * @return 既に登録されている場合 true そうでない場合 false
     */
    public boolean isValid(String functionId) {
        synchronized (this.listeners) {
            return this.listeners.containsKey(functionId);
        }
    }

    /**
     * <p>[概 要] 監視画面管理に画面を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionId 画面ID
     * @param obj 1番目:画面インスタンス 2番目:ビルID、ない場合はnull
     */
    public void putAlarmListener(String functionId, Object[] obj) {
        synchronized (this.listeners) {
            this.listeners.put(functionId, obj);
        }
    }

    /**
     * <p>[概 要] 監視画面管理から画面を削除します。</p>
     * <p>[詳 細] 削除された画面が警報確認詳細画面の場合、表示させなければいけない警報が
     *            存在していれば再表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionId 画面ID
     */
    public void removeAlarmListener(String functionId) {
        synchronized (this.listeners) {
            this.listeners.remove(functionId);
        }

        // 警報確認詳細画面再表示処理
        if (functionId.equals(ConfirmAlarmDetailCL.FUNCTION_ID)) {
            // 削除された画面IDが警報確認詳細画面の場合
            // 警報確認詳細再表示処理
            new OpenConfrimAlarmDetailTask().execute();
        }
    }

    /**
     * <p>[概 要] フィルタ画面を持つ一覧画面のフィルタボタンを活性化または非活性化に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionId 画面ID
     */
    public void setEnabledFilterButton(String functionId) {
        synchronized (this.listeners) {
            Object obj = ((Object[]) this.listeners.get(functionId))[0];
            if (obj instanceof MonitoringEventHook) {
                // 一覧画面のインスタンスの場合
                // フィルタボタンを活性化または非活性化に設定
                ((MonitoringEventHook) obj).doEnabledFilterButton();
            }
        }
    }

    /**
     * <p>[概 要] 全てのリスナへ警報イベントを通知します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 警報イベント
     */
    public void fireAlarmEvent(MonitoringEvent event) {
        synchronized (this.listeners) {
            for (Iterator i = this.listeners.values().iterator(); i.hasNext();) {
                Object[] obj = (Object[]) i.next();
                if (obj[0] instanceof IMonitoringEventListener) {
                    // 全てのリスナーにイベントを通知
                    ((IMonitoringEventListener) obj[0]).monitoringEventDispatched(event);
                }
            }
        }
    }

    /**
     * <p>[概 要] ビルIDで制限し警報イベントを通知します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 警報イベント
     */
    public void fireBillAlarmEvent(MonitoringEvent event) {
        synchronized (this.listeners) {
            for (Iterator i = this.listeners.values().iterator(); i.hasNext();) {
                Object[] obj = (Object[]) i.next();
                if (obj[0] instanceof IMonitoringEventListener
                        && (obj[1] == null
                                || obj[1].toString().equals(
                                        event.getEventParameters().getBillId()))) {
                    // ビルIDがnull、またはビルIDがイベントのビルIDと一致した場合
                    // リスナーにイベントを通知
                    ((IMonitoringEventListener) obj[0]).monitoringEventDispatched(event);
                }
            }
        }
    }
    
    // III-V2-2 追加開始
    /**
     * <p>[概 要] ファンクションIDで制限し警報イベントを通知します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 警報イベント
     * @param functionId 画面ID
     */
    public void fireFunctionEvent(MonitoringEvent event, String functionId) {
        synchronized (this.listeners) {
            // III-V2-2-1745 追加開始
            // イベント通知先画面のインスタンスが登録されていることを確認する。
            if(!isValid(functionId)) {
                // 登録されていなかった場合処理を終了する。
                // 警告ログを出力
                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName("警報イベント通知処理");
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(NOT_CREATED_SCREEN_WARN_LOG);
                String[] param = {functionId};
                logHelper.setMessageValues(param);
                logHelper.writeLog();
                
                return;
            }
            // III-V2-2-1745 追加終了
            
            // ファンクションIDをキーに画面インスタンスを取得
            Object[] obj = (Object[]) listeners.get(functionId);
            
            // リスナーにイベントを通知
            ((IMonitoringEventListener) obj[0]).monitoringEventDispatched(event);
        }
    }
    // III-V2-2 追加終了

    /**
     * <p>[概 要] 画面へのイベント通知処理を依頼します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param task イベント処理オブジェクト
     */
    public void requestTask(IEventTask task) {
        this.channel.putTask(task);
    }

}

/*
 * $Log$
 */