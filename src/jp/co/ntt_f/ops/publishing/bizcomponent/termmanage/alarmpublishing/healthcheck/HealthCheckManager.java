package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.healthcheck;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Timer;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 端末と配信SV間のヘルスチェックを管理します。</p>
 * <p>[詳 細] 一定間隔で生存確認電文を端末に送信します。
 *            確認電文送信後、一定時間経過しても応答がない場合、予備端末切替を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6 1.6.0, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2005/XX/XX 初版。
 *            2010/07/14 故障管理ID：0001193 対応 </p>
 * <p>        2012/09/13 故障管理ID：0001433 対応 </p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @author 2010/07/14 方　頴慧 故障管理ID：0001193 修正
 * @author 2012/09/13 舘洞 道雄 故障管理ID:0001433 故障対応
 */
public final class HealthCheckManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HealthCheckManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(HealthCheckManager.class);

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final HealthCheckManager instance = new HealthCheckManager();

    /**
     * 端末管理IDコンテキスト格納用定義です。
     */
    private static final String CONTEXT_TERMID = "CONTEXT_TERMID";

    /**
     * 生存確認待ちタイマー格納マップです。
     */
    private Map healthCheckMap = Collections.synchronizedMap(new HashMap());

    /**
     * 端末異常監視タイマー格納マップです。
     */
    private Map troubleCheckMap = Collections.synchronizedMap(new HashMap());
    
    // 故障管理ID:0001433 追加開始
    /**
     * 個別端末異常監視時間格納マップです。
     */
    private Map individualtroubleTermTimeMap = Collections.synchronizedMap(new HashMap());
    // 故障管理ID:0001433 追加終了
    
    /**
     * 生存確認待ち時間です。
     */
    private long healthCkeckTime;

    /**
     * 端末異常監視時間です。
     */
    private long trableTermTime;

    // 故障管理ID：0001193 追加開始
    /**
     * 端末管理IDコンテキスト格納用定義です。
     */
    private static final String CURRENT_TIMER = "CURRENT_TIMER";
    // 故障管理ID：0001193 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private HealthCheckManager() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static HealthCheckManager getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 生存確認待ち時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生存確認待ち時間
     */
    public long getHealthCkeckTime() {
        return healthCkeckTime;
    }

    /**
     * <p>[概 要] 生存確認待ち時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHealthCkeckTime 生存確認待ち時間
     */
    public void setHealthCkeckTime(long newHealthCkeckTime) {
        healthCkeckTime = newHealthCkeckTime;
    }

    /**
     * <p>[概 要] 端末異常監視時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末異常監視時間
     */
    public long getTrableTermTime() {
        return trableTermTime;
    }

    /**
     * <p>[概 要] 端末異常監視時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTrableTermTime 端末異常監視時間
     */
    public void setTrableTermTime(long newTrableTermTime) {
        trableTermTime = newTrableTermTime;
    }

    /**
     * <p>[概 要] ヘルスチェック対象端末を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId  クライアントID
     */
    public void addHealthCheckClient(String clientId) {
        if (MHH.isDebug()) {
            MHH.debug(clientId + "ヘルスチェック対象端末追加処理");
        }
        healthCheckMap.put(clientId, null);
    }

    /**
     * <p>[概 要] 対象端末がヘルスチェック中かチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId  クライアントID
     * @return ヘルスチェック中の場合はtrue、そうでない場合はfalse
     */
    public boolean containsKey(String clientId) {
        return healthCheckMap.containsKey(clientId);
    }

    /**
     * <p>[概 要] ヘルスチェック対象端末を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId  クライアントID
     */
    public void removeHealthCheckClient(String clientId) {

        if (MHH.isDebug()) {
            MHH.debug(clientId + "ヘルスチェック対象端末削除処理");
        }
        Timer timer = null;
        // 生存確認待ちタイマーを終了します
        synchronized (healthCheckMap) {
            timer = (Timer)healthCheckMap.get(clientId);
            if (timer != null) {
                timer.cancel();
            }
        }
        healthCheckMap.remove(clientId);
        // 端末異常監視タイマーを終了します
        synchronized (troubleCheckMap) {
            timer = (Timer)troubleCheckMap.get(clientId);
            if (timer != null) {
                timer.cancel();
            }
        }
        troubleCheckMap.remove(clientId);
        
        // 故障管理ID:0001433 追加開始
        // 個別端末異常監視時間を削除する
        individualtroubleTermTimeMap.remove(clientId);
        // 故障管理ID:0001433 追加終了
    }

    /**
     * <p>[概 要] 生存確認待ちタイマーを開始します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId  クライアントID
     */
    public void startHealthCheck(String clientId) {

        if (MHH.isDebug()) {
            MHH.debug(clientId + "無通信時間監視開始");
        }
        // 生存確認待ちタイマーを端末単位でセットします
        BusinessComponentContext btcon = new BusinessComponentContext();
        btcon.put(CONTEXT_TERMID, clientId);
        Timer timer = null;

        // 生存確認待ちタイマーがすでに動いている場合はタイマーを終了します
        synchronized (healthCheckMap) {
            timer = (Timer)healthCheckMap.get(clientId);
            if (timer != null) {
                timer.cancel();
            }
        }

        timer = new Timer();
        TermCommConfirmTimerTask task = new TermCommConfirmTimerTask(btcon);
        timer.schedule(task, getHealthCkeckTime());
        healthCheckMap.put(clientId, timer);

    }

    /**
     * <p>[概 要] 端末異常監視を開始します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2010/07/14 故障管理ID：0001193 修正 </p>
     * @param clientId  クライアントID
     */
    public void startTroubleCheck(String clientId) {
        if (MHH.isDebug()) {
            MHH.debug(clientId + "端末異常監視開始");
        }
        // 故障管理ID：0001193 修正開始
        // 端末異常監視タイマーを端末単位でセットします
        //BusinessComponentContext btcon = new BusinessComponentContext();
        //btcon.put(CONTEXT_TERMID, clientId);

        //Timer timer = new Timer();
        //DeleteTermInfoTimerTask task = new DeleteTermInfoTimerTask(btcon);
        //timer.schedule(task, getTrableTermTime());
        //troubleCheckMap.put(clientId, timer);
        Timer timer = null;
        
        // 端末異常監視タイマーがすでに動いている場合はタイマーを終了します
        synchronized (troubleCheckMap) {
            timer = (Timer)troubleCheckMap.get(clientId);
            if (timer != null) {
                timer.cancel();
            }
            timer = new Timer();
            // 端末異常監視タイマーを端末単位でセットします
            BusinessComponentContext btcon = new BusinessComponentContext();
            btcon.put(CONTEXT_TERMID, clientId);
            btcon.put(CURRENT_TIMER, timer);

            DeleteTermInfoTimerTask task = new DeleteTermInfoTimerTask(btcon);

            // 故障管理ID:0001433 変更開始
            //timer.schedule(task, getTrableTermTime());
            timer.schedule(task, gettroubleTermTime(clientId));
            // 故障管理ID:0001433 変更終了
            
            troubleCheckMap.put(clientId, timer);
        }
        // 故障管理ID：0001193 修正終了
    }

    /**
     * <p>[概 要] 端末異常監視を終了します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId  クライアントID
     */
    public void endTroubleCheck(String clientId) {

        if (MHH.isDebug()) {
            MHH.debug(clientId + "端末異常監視終了");
        }
        // 端末異常監視タイマーを終了します
        synchronized (troubleCheckMap) {
            Timer timer = (Timer)troubleCheckMap.get(clientId);
            // 端末異常監視タイマが存在しているかチェックする（端末管理から呼ばれた場合、存在しない可能性が有るため）
            if (timer != null) {
                timer.cancel();
            }
        }
        troubleCheckMap.put(clientId, null);

    }

    /**
     * <p>[概 要] ヘルスチェックタイマー格納マップをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void allClear() {

        if (MHH.isDebug()) {
            MHH.debug("ヘルスチェック対象端末全削除");
        }
        Timer timer;
        synchronized (healthCheckMap) {
            Iterator healthCheckIterator = healthCheckMap.keySet().iterator();
            while (healthCheckIterator.hasNext()) {
                timer = (Timer)healthCheckMap.get(healthCheckIterator.next());
                timer.cancel();
            }
            healthCheckMap.clear();
        }

        synchronized (troubleCheckMap) {
            Iterator troubleCheckIterator = healthCheckMap.keySet().iterator();
            while (troubleCheckIterator.hasNext()) {
                timer = (Timer)healthCheckMap.get(troubleCheckIterator.next());
                timer.cancel();
            }
            troubleCheckMap.clear();
        }

        // 故障管理ID:0001433 追加開始
        synchronized (individualtroubleTermTimeMap) {
            individualtroubleTermTimeMap.clear();
        }
        // 故障管理ID:0001433 追加終了

    }

    /**
     * <p>[概 要] 端末異常監視タイマを再設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2010/07/14 故障管理ID：0001193 新規 </p>
     * @param clientId  クライアントID
     * @param paramTimer  実行中異常監視タイマ
     */
    public void startNoWaitTroubleCheck(String clientId, Timer paramTimer) {
        if (MHH.isDebug()) {
            MHH.debug(clientId + "端末異常監視タイマ再設定判断開始");
        }

        Timer nowTimer = null;

        synchronized (troubleCheckMap) {
            // 端末異常監視タイマが取得する
            nowTimer = (Timer)troubleCheckMap.get(clientId);
            // 実行中タイマと取得されたタイマを比較する、一致の場合、端末異常監視タイマを再設定する。
            if (paramTimer == nowTimer) {

              nowTimer = new Timer();
              // 端末異常監視タイマーを端末単位でセットします
              BusinessComponentContext btcon = new BusinessComponentContext();
              btcon.put(CONTEXT_TERMID, clientId);
              btcon.put(CURRENT_TIMER, nowTimer);

              DeleteTermInfoTimerTask task = new DeleteTermInfoTimerTask(btcon);

              // 故障管理ID:0001433 変更開始
              //nowTimer.schedule(task, getTrableTermTime());
              nowTimer.schedule(task, gettroubleTermTime(clientId));
              // 故障管理ID:0001433 変更終了
              troubleCheckMap.put(clientId, nowTimer);

            }
        }
    }

    /**
     * <p>[概 要] 個別端末異常監視時間を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/09/13 故障管理ID：0001433 追加 </p>
     * @param clientId  クライアントID
     * @param individualTermTime 個別端末異常監視時間
     */
    public void addIndividualTrableTermTime(String clientId, Long individualTermTime) {
        if (MHH.isDebug()) {
            MHH.debug(clientId + "の個別端末異常監視時間（" + individualTermTime + "）を追加します");
        }
        individualtroubleTermTimeMap.put(clientId, individualTermTime);
    }

    /**
     * <p>[概 要] 端末異常監視タイマー値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/09/13 故障管理ID：0001433 追加 </p>
     * @param clientId  クライアントID
     * @return 端末異常監視タイマー値
     */
    private long gettroubleTermTime(String clientId) {
        long trTime = 0L;
        if (individualtroubleTermTimeMap.get(clientId) != null) {
            Long tv  = (Long)individualtroubleTermTimeMap.get(clientId);
            trTime = tv.longValue();
        } else {
            trTime = getTrableTermTime();
        }
        return trTime;
    }
}

/*
 * $Log: HealthCheckManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */