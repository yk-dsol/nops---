package jp.co.ntt_f.ops.client.monitoring.control.commonitormanage;

import java.util.Hashtable;

import jp.co.ntt_f.ops.client.monitoring.monitoring.common.MonitorInfoTimeManager;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

/**
 * <p>[概 要] 監視情報管理の時間計算を行う初期処理及び終了処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梶村 健太
 */
public final class MonitorInfoTimeManagerInitFin implements IRaspberryInitializer, IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorInfoTimeManagerInitFin.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * Hashtable から「多発警報マスク解除時間」を取得するためのキーです。
     */
    private static final String MANY_MSK_UNLOCK_INTERVAL = "MANY_MSK_UNLOCK_INTERVAL";

    /**
     * Hashtable から「多発警報マスク解除タスクの開始時の遅延時間」を取得するためのキーです。
     */
    private static final String MANY_MSK_UNLOCK_STARTPERIOD = "MANY_MSK_UNLOCK_STARTPERIOD";

    /**
     * Hashtable から「多発警報マスク解除タスクの実行間隔」を取得するためのキーです。
     */
    private static final String MANY_MSK_UNLOCK_PERIOD = "MANY_MSK_UNLOCK_PERIOD";

    /**
     * Hashtable から「特定作業中更新タスクの起動開始時間」を取得するためのキーです。
     */
    private static final String TOKUTEI_FIRST_TIME = "TOKUTEI_FIRST_TIME";

    /**
     * Hashtable から「特定作業中更新タスクの実行間隔」を取得するためのキーです。
     */
    private static final String TOKUTEI_PERIOD = "TOKUTEI_PERIOD";

    /**
     * Hashtable から「指定間隔イベント通知タスクの開始時の遅延時間」を取得するためのキーです。
     */
    private static final String REGULAR_INTERVALS_START_PERIOD = "REGULAR_INTERVALS_START_PERIOD";

    /**
     * Hashtable から「指定間隔イベント通知タスクの実行間隔」を取得するためのキーです。
     */
    private static final String REGULAR_INTERVALS_PERIOD = "REGULAR_INTERVALS_PERIOD";


    /**
     * 監視画面管理のタスク管理クラスです。
     */
    MonitorInfoTimeManager timeManager;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitorInfoTimeManagerInitFin() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 引数の Hashtable に監視情報管理の時間計算を行う初期設定値を格納しています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        long manyMskUnlockInterval = Long.parseLong(String.valueOf(args.get(MANY_MSK_UNLOCK_INTERVAL)));
        long manyMskUnlockStartPeriod = Long.parseLong(String.valueOf(args.get(MANY_MSK_UNLOCK_STARTPERIOD)));
        long manyMskUnlockPeriod = Long.parseLong(String.valueOf(args.get(MANY_MSK_UNLOCK_PERIOD)));
        int tokuteiFirstTime = Integer.parseInt(String.valueOf(args.get(TOKUTEI_FIRST_TIME)));
        long tokuteiPeriod = Long.parseLong(String.valueOf(args.get(TOKUTEI_PERIOD)));
        long regularIntervalsStartPeriod = Long.parseLong(String.valueOf(args.get(REGULAR_INTERVALS_START_PERIOD)));
        long regularIntervalsPeriod = Long.parseLong(String.valueOf(args.get(REGULAR_INTERVALS_PERIOD)));

        // スケジュールで実行するタスクを開始
        timeManager
            = new MonitorInfoTimeManager(manyMskUnlockInterval,
                                         manyMskUnlockStartPeriod,
                                         manyMskUnlockPeriod,
                                         tokuteiFirstTime,
                                         tokuteiPeriod,
                                         regularIntervalsStartPeriod,
                                         regularIntervalsPeriod);
        timeManager.startTask();

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {
    }
}

/*
 * $Log: MonitorInfoTimeManagerInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */