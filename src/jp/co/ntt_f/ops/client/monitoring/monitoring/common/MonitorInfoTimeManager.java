package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
// CWK2-0259 PT 追加行
import jp.co.ntt_f.ops.client.common.util.misc.MenuIndicatorUtil;
import jp.co.ntt_f.ops.client.monitoring.common.constants.DateFormatConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskUnLockEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.RegularIntervalsEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.TokuteiFlgEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.FireEventTask;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.ManyAlarmMaskInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
// IV-V1-2-3 追加行
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MonitoringProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.commonitormanage.SpecifyWorkFlgGetReqBO;
import jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.commonitormanage.SpecifyWorkFlgGetReqListBO;
import jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.commonitormanage.SpecifyWorkFlgGetRsltBO;
import jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.commonitormanage.SpecifyWorkFlgGetRsltListBO;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListCancelReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListCancelRsltMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 監視画面のスケジュールで実行されるタスクを管理します。</p>
 * <p>[詳 細] 監視画面のスケジュールで実行されるタスクはこのクラスを持って管理します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/3/13  CWK2-0259 PT 対応。
 *            2006/8/23  CWK2-0083 FC2 対応。
 *            2007/5/18  CW22-0180 バグ修正。
 *            2026/02/13 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/3/13 橋本 浩一 CWK2-0259 PT バグ修正
 * @author 2006/08/23 鈴木 加奈 CWK2-0083 FC2 メッセージ変更
 * @author 2007/05/18 山田 直樹 CW22-0180 バグ修正。
 * @author 2026/02/13 金 スヒョン IV-V1-2-3 変更
 */
public final class MonitorInfoTimeManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorInfoTimeManager.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視画面タスク管理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(MonitorInfoTimeManager.class);

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * 接続時タイムアウトの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String TIMEOUT_ERROR_LOG = "LZ00103";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * ログ用のエラーメッセージＩＤ（マスク解除は既にされている状態）です。
     */
    // CWK2-0083 FC2 修正行
    //private static final String MASK_NO_DATA_FOUND_LOG = "CA01006";
    private static final String MASK_NO_DATA_FOUND_LOG = "LA01006";

    /**
     * ログ用のエラーメッセージＩＤ（激甚状態）です。
     */
    // CWK2-0083 FC2 修正行
    //private static final String OPC_SVRE_FLAG_LOG = "CA01007";
    private static final String OPC_SVRE_FLAG_LOG = "LA01007";

    // CWK2-0259 PT 追加開始
    /**
     * ログ用のエラーメッセージＩＤ（初期ロード中）です。
     */
    // CWK2-0083 FC2 修正行
    //private static final String MASK_INITIALLOAD_LOG = "CA01012";
    private static final String MASK_INITIALLOAD_LOG = "LA01012";
    // CWK2-0259 PT 追加終了

    /**
     * ClientCommonInfoの宣言です。
     */
    private ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

    /**
     * タイマーインスタンスです。デーモンスレッドとして実行します。
     */
    private final Timer time = new Timer(true);

    /**
     * 多発警報マスク解除時間(ミリ秒)です。
     */
    private final long manyMskUnlockInterval;

    /**
     * 多発警報マスク解除タスクの開始時の遅延時間(ミリ秒)です。
     */
    private final long manyMskUnlockStartPeriod;

    /**
     * 多発警報マスク解除タスクの実行間隔(ミリ秒)です。
     */
    private final long manyMskUnlockPeriod;

    /**
     * 特定作業中更新タスクの実行間隔(ミリ秒)です。
     */
    private final long tokuteiPeriod;

    /**
     * 特定作業中更新タスクの起動開始時間(24時)です。
     */
    private final int tokuteiFirstTime;

    /**
     * 指定間隔イベント通知タスクの開始時の遅延時間(ミリ秒)です。
     */
    private final long regularIntervalsStartPeriod;

    /**
     * 指定間隔イベント通知タスクの実行間隔(ミリ秒)です。
     */
    private final long regularIntervalsPeriod;

    /**
     * 複数の多発警報マスク解除イベントパラメータを格納するリストです。
     */
    private final List manyAlarmParamList = new ArrayList();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] タスクスケジュールを設定します。</p>
     * <p>[備 考] <li>1分毎に多発警報マスク解除タイマータスクを起動します。</li>
     *            <li>毎日同時刻に特定作業中更新タイマータスクを動かします。</li>
     *            <li>1分毎に1分経過イベントを発行します。</li>
     *            </p>
     * @param newManyMskUnlockInterval 多発警報マスク解除時間(ミリ秒)
     * @param newManyMskUnlockStartPeriod 多発警報マスク解除タスクの開始遅延時間(ミリ秒)
     * @param newManyMskUnlockPeriod 多発警報マスク解除タスクの実行間隔(ミリ秒)
     * @param newTokuteiFirstTime 特定作業中更新タスクの起動開始時間(24時)
     * @param newTokuteiPeriod 特定作業中更新タスクの実行間隔(ミリ秒)
     * @param newRegularIntervalsStartPeriod 指定間隔イベント通知タスクの開始時の遅延時間(ミリ秒)
     * @param newRegularIntervalsPeriod 指定間隔イベント通知タスクの実行間隔(ミリ秒)
     */
    public MonitorInfoTimeManager(
           long newManyMskUnlockInterval,
           long newManyMskUnlockStartPeriod,
           long newManyMskUnlockPeriod,
           int newTokuteiFirstTime,
           long newTokuteiPeriod,
           long newRegularIntervalsStartPeriod,
           long newRegularIntervalsPeriod) {

        this.manyMskUnlockInterval = newManyMskUnlockInterval;
        this.manyMskUnlockStartPeriod = newManyMskUnlockStartPeriod;
        this.manyMskUnlockPeriod = newManyMskUnlockPeriod;
        this.tokuteiFirstTime = newTokuteiFirstTime;
        this.tokuteiPeriod = newTokuteiPeriod;
        this.regularIntervalsStartPeriod = newRegularIntervalsStartPeriod;
        this.regularIntervalsPeriod = newRegularIntervalsPeriod;

    }

    /**
     * <p>[概 要] タスクをスケジュールに追加し、開始します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] タスクを追加する場合はここに追加します。</p>
     */
    public void startTask() {
        // 指定間隔経過イベントタイマータスク
        this.time.scheduleAtFixedRate(new RegularIntervalsTask(),
                                        this.regularIntervalsStartPeriod,
                                        this.regularIntervalsPeriod);
        // 多発警報マスク解除タイマータスク
        this.time.schedule(new ManyAlarmMaskUnLockTask(),
                            this.manyMskUnlockStartPeriod,
                            this.manyMskUnlockPeriod);
        // 特定作業中更新タイマータスク
        this.time.scheduleAtFixedRate(new TokuteiOnUpdateTask(),
                                        this.getDateForTokuteiOnUpdateTask(this.tokuteiFirstTime),
                                        this.tokuteiPeriod);
    }

    /**
     * <p>[概 要] スケジュールされているタスクを終了します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void endTask() {
        time.cancel();
    }

    /**
     * <p>[概 要] 毎日同時刻に特定作業中更新タイマータスク用の起動時間を取得します。</p>
     * <p>[詳 細] 例）2005/06/15 14:01:53→2005/06/16 01:00:00を取得します。
     *                2005/06/18 00:45:34→2005/06/18 01:00:00を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param hour 起動時
     * @return 起動時間
     */
    private Date getDateForTokuteiOnUpdateTask(int hour) {

        // システム日付取得
        Calendar cal = Calendar.getInstance();
        try {
            // 年取得
            int y = cal.get(Calendar.YEAR);
            // 月取得
            int m = cal.get(Calendar.MONTH);
            // 日取得
            int d = cal.get(Calendar.DATE);
            if (cal.get(Calendar.HOUR_OF_DAY) > hour) {
                d = d + 1;
            }
            // 時取得
            int hh = hour;
            // 分取得
            int mm = 0;
            // 秒取得
            int ss = 0;

            cal.set(y, m, d, hh, mm, ss);
        } catch (Exception e) {
        }

        return cal.getTime();
    }

    /**
     * <p>[概 要] 指定間隔が経過したことを通知するタイマータスククラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 大畑 康一
     */
    private final class RegularIntervalsTask extends TimerTask {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: MonitorInfoTimeManager.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * 実行機能名です。
         */
        private static final String FUNCTION_NAME = "指定間隔イベント通知タイマータスク";

        /**
         * <p>[概 要] 一定の間隔で処理します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] @see java.lang.Runnable#run()</p>
         */
        public void run() {
            if (MHH.isDebug()) {
                MHH.debug("指定間隔経過イベントタイマータスク開始");
            }

            try {
                RegularIntervalsEventParameters params = new RegularIntervalsEventParameters();
                MonitoringEvent event
                    = new MonitoringEvent(this, MonitoringEvent.REGULAR_INTERVALS, params);
                // 指定時間が経過したことをリスナーに通知
                MonitoringScreenManager.getInstance().requestTask(new FireEventTask(event));
            } catch (Exception ex) {
                // システム異常ログを出力
                MonitorInfoTimeManager.writeFatalErrorLog(SYSTEM_ERROR_LOG, FUNCTION_NAME, null, ex);
            }
        }
    }

    /**
     * <p>[概 要] 一定の間隔で起動する多発警報マスク解除タイマータスククラスです。</p>
     * <p>[詳 細] 一定の間隔でタスククラスを動かし、指定の多発警報マスク情報を削除します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 梶村 健太
     */
    private final class ManyAlarmMaskUnLockTask extends TimerTask {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: MonitorInfoTimeManager.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * 実行機能名です。
         */
        private static final String FUNCTION_NAME = "多発警報マスク解除タイマータスク";

        /**
         * <p>[概 要] 一定の間隔で処理します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] @see java.lang.Runnable#run()</p>
         */
        public void run() {
            if (MHH.isDebug()) {
                MHH.debug("多発警報マスク解除タイマータスク開始");
            }

            try {

                // CWK2-0259 PT 追加開始
                // 初期ロード中判定処理呼び出し
                if (isInitialLoad()) {
                    // インフォメーションログを出力
                    setInformationMsgLog();
                    // 初期ロード中の場合は多発警報マスク解除の実行はしない
                    return;
                }
                // CWK2-0259 PT 追加終了

                // 多発警報マスク解除ライタークラス生成
                ManyAlarmMaskUnLockCacheWriter writer = new ManyAlarmMaskUnLockCacheWriter();

                // 警報キャッシュに対して多発警報マスク解除処理を実行
                AlarmCacheManager.getInstance().writeCache(writer, null);

                if (!MonitorInfoTimeManager.this.manyAlarmParamList.isEmpty()) {
                    int paramCount = manyAlarmParamList.size();
                    for (int i = 0; i < paramCount; i++) {
                        // 多発警報マスク解除パラメータリストが空では無い場合
                        MonitoringEvent event
                            = new MonitoringEvent(
                                    this,
                                    MonitoringEvent.MASK_OFF,
                                    (ManyAlrmMskUnLockEventParameters) manyAlarmParamList.get(i));

                        // イベント通知処理オブジェクト作成
                        FireEventTask task = new FireEventTask(event);
                        // リスナーへのイベント通知処理依頼
                        MonitoringScreenManager.getInstance().requestTask(task);
                    }
                }

            } catch (Exception ex) {
                // システム異常ログを出力
                MonitorInfoTimeManager.writeFatalErrorLog(SYSTEM_ERROR_LOG, FUNCTION_NAME, null, ex);
            }
        }

    }

    /**
     * <p>[概 要] 初期ロード中判定処理を行います。</p>
     * <p>[詳 細] false:初期ロード中でない場合に多発警報マスク解除を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0259 PT対応により追加。</p>
     * @return true:初期ロード中である false:初期ロード中でない
     */
    private boolean isInitialLoad() {
        return InitialLoadUtil.getInstance().isInitialLoad(
                ClientCommonInfo.getInstance(),
                MenuIndicatorUtil.getInstance());
    }

    /**
     * <p>[概 要] インフォメーションログを出します。</p>
     * <p>[詳 細] 初期ロード中の場合にインフォメーションログを出します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0259 PT対応により追加。</p>
     */
    private void setInformationMsgLog() {
        // ログ出力
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(MASK_INITIALLOAD_LOG);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 毎日同時刻に起動する特定作業中更新タイマータスククラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 梶村 健太
     */
    private final class TokuteiOnUpdateTask extends TimerTask {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: MonitorInfoTimeManager.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * 実行機能名です。
         */
        private static final String FUNCTION_NAME = "特定作業中更新タイマータスク";

        /**
         * 結果電文です。
         */
        private ICsMessage csMessage = null;

        /**
         * <p>[概 要] 毎日同時刻に処理します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] @see java.lang.Runnable#run()</p>
         */
        public void run() {
            if (MHH.isDebug()) {
                MHH.debug("特定作業中更新タイマータスク開始");
            }

            // ********************************************** //
            // ** 警報キャッシュよりすべてのビル情報を取得 ** //
            // ********************************************** //

            // 警報キャッシュから取得するビル情報リスト
            List buildInfoList = null;

            // 警報キャッシュの参照処理のオブジェクトを生成
            AllBillInfoCacheReader reader = new AllBillInfoCacheReader();
            // 警報キャッシュマネージャを取得
            AlarmCacheManager manager = AlarmCacheManager.getInstance();

            try {

                // 警報キャッシュの参照処理を実行
                buildInfoList = (List) manager.readCache(reader, null);
            } catch (AlarmCacheException e) {

                // システム異常ログを出力
                MonitorInfoTimeManager.writeFatalErrorLog(SYSTEM_ERROR_LOG, FUNCTION_NAME, null, e);
            }

            // ****************** //
            // ** Ｃ／Ｓ間通信 ** //
            // ****************** //

            try {
                // 特定作業中状態取得の電文リスト
                ArrayList specifyWorkFlgGetReqListBOList = new ArrayList();

                // 特定作業中状態取得の要求電文生成
                SpecifyWorkFlgGetReqBO reqBO = new SpecifyWorkFlgGetReqBO();
                // 送信元機能名を設定
                reqBO.setSenderFunctionName(FUNCTION_NAME);
                // 電文ＩＤを設定
                reqBO.setMessageId(SpecifyWorkFlgGetReqBO.SPECIFY_WORK_FLG_GET_MESSAGE_ID);
                // 東西ＯＰＣ識別ＣＤを設定
                reqBO.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));
                // 警報キャッシュから取得したビル情報のリスト件数文処理繰返し
                for (Iterator ite = buildInfoList.iterator(); ite.hasNext();) {
                    // ビル情報取得
                    BillInfo billInfo = (BillInfo) ite.next();

                    // 特定作業中状態取得の電文生成
                    SpecifyWorkFlgGetReqListBO reqListBO = new SpecifyWorkFlgGetReqListBO();
                    // ビルＩＤ
                    reqListBO.setBillID(billInfo.getBillId());
                    // ブロック支店ＣＤ
                    reqListBO.setSitenCD(billInfo.getSitenCd());
                    // 県域支店ＣＤ
                    reqListBO.setEigyoCD(billInfo.getEigyoCd());
                    // サービスセンタＣＤ
                    reqListBO.setScCD(billInfo.getScCd());
                    // 特定作業中フラグ
                    reqListBO.setTokuteiOnFlg(billInfo.getTokuteiOnFlg());
                    // 特定作業中状態取得の電文リスト追加
                    specifyWorkFlgGetReqListBOList.add(reqListBO);
                }
                // 特定作業中状態取得の要求電文に特定作業中状態取得の電文リスト設定
                reqBO.setSpecifyWorkFlgGetReqListBO(specifyWorkFlgGetReqListBOList);

                // 非常駐パスの同期処理
                csMessage = CommunicationClient.getInstance().sendReceiveByTempraryPath(reqBO);
                if (MHH.isDebug()) {
                    MHH.debug("TokuteiOnUpdateTask 非常駐パスの同期処理 end");
                }

                // 正常電文の場合
                if (csMessage.isProcessResultNormal()) {
                    if (MHH.isDebug()) {
                        MHH.debug("正常電文の場合");
                        MHH.debug("特定作業中更新処理開始");
                    }

                    // ********************************************** //
                    // ** 警報キャッシュよりすべての特定作業中更新 ** //
                    // ********************************************** //
                    SpecifyWorkFlgGetRsltBO resBO = (SpecifyWorkFlgGetRsltBO)csMessage;

                    // 警報キャッシュの更新処理のオブジェクトを生成
                    TokuteiOnFlgCacheWriter writer = new TokuteiOnFlgCacheWriter();
                    try {

                        // 警報キャッシュの更新処理を実行
                        manager.writeCache(writer, resBO);

                        // ビル情報のリスト取得
                        List specifyWorkFlgBOList
                            = resBO.getSpecifyWorkFlgGetRsltListBO();

                        // ビル情報のリスト件数分処理繰返し
                        int billListCount = specifyWorkFlgBOList.size();
                        String[] billIds = new String[billListCount];
                        for (int i = 0; i < billListCount; i++) {
                            // 特定作業中状態取得の結果電文取得
                            SpecifyWorkFlgGetRsltListBO rsltBO
                                = (SpecifyWorkFlgGetRsltListBO) specifyWorkFlgBOList.get(i);
                            // 更新されたビルID設定
                            billIds[i] = rsltBO.getBillID();
                        }
                        // 特定作業中イベントパラメータ生成
                        TokuteiFlgEventParameters params = new TokuteiFlgEventParameters();
                        params.setBillIdList(billIds);
                        // イベントオブジェクト生成
                        MonitoringEvent event
                            = new MonitoringEvent(this,
                                                  MonitoringEvent.TOKUTEI_FLG_UPDATE,
                                                  params);
                        // イベント処理依頼オブジェクト生成
                        FireEventTask task = new FireEventTask(event);
                        // リスナーへのイベント処理依頼
                        MonitoringScreenManager.getInstance().requestTask(task);

                    } catch (AlarmCacheException e) {

                        // システム異常ログを出力
                        MonitorInfoTimeManager.writeFatalErrorLog(
                                SYSTEM_ERROR_LOG
                                , FUNCTION_NAME
                                ,  null
                                , e);
                    }

                // エラー電文の場合
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("エラー電文の場合");
                    }
                    // システム異常ログを出力
                    MonitorInfoTimeManager.writeFatalErrorLog(
                            SYSTEM_ERROR_LOG
                            , FUNCTION_NAME
                            , null
                            , null);
                }

            } catch (ConnectException e) {
                // 接続異常
                if (MHH.isDebug()) {
                    MHH.debug("TokuteiOnUpdateTask:ConnectException");
                }
                // システム異常ログを出力
                MonitorInfoTimeManager.writeFatalErrorLog(
                        CONNECTION_ERROR_LOG
                        , FUNCTION_NAME
                        , new String[] {"端末～業務サーバ"}
                        , e);

            } catch (ClientTimeoutException e) {
                // タイムアウト
                if (MHH.isDebug()) {
                    MHH.debug("TokuteiOnUpdateTask:ClientTimeoutException");
                }
                // システム異常ログを出力
                MonitorInfoTimeManager.writeFatalErrorLog(
                        TIMEOUT_ERROR_LOG
                        , FUNCTION_NAME
                        , new String[] {"端末～業務サーバ"}
                        , e);

            } catch (Exception e) {
                // その他のエラー
                if (MHH.isDebug()) {
                    MHH.debug("TokuteiOnUpdateTask:Exception");
                }
                // システム異常ログを出力
                MonitorInfoTimeManager.writeFatalErrorLog(
                        SYSTEM_ERROR_LOG
                        , FUNCTION_NAME
                        , null
                        , e);
            }
        }

    }

    /**
     * <p>[概 要] 特定作業中フラグ更新処理のライターです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 梶村 健太
     */
    private final class TokuteiOnFlgCacheWriter extends AbstractAlarmCacheWriter {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: MonitorInfoTimeManager.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        protected TokuteiOnFlgCacheWriter() {
        }

        /**
         * <p>[概 要] 警報キャッシュのビル情報（特定作業中フラグ）に書き込みます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
         */
        public void writeCache(Object writeHelper) {
            // 特定作業中状態取得の結果電文にキャスト
            SpecifyWorkFlgGetRsltBO specifyWorkFlgGetRsltBO = (SpecifyWorkFlgGetRsltBO) writeHelper;
            // ビル情報のリスト取得
            List specifyWorkFlgGetRsltListBOList = specifyWorkFlgGetRsltBO.getSpecifyWorkFlgGetRsltListBO();

            // ビル情報のリスト件数分処理繰返し
            for (Iterator ite = specifyWorkFlgGetRsltListBOList.iterator(); ite.hasNext();) {
                // 特定作業中状態取得の結果電文取得
                SpecifyWorkFlgGetRsltListBO rsltBO = (SpecifyWorkFlgGetRsltListBO) ite.next();
                // 警報キャッシュからビルIDに該当するビル情報が存在するなら取得
                BillInfo billInfo = getBillInfo(rsltBO.getBillID());

                if (billInfo == null) {
                    // ビル情報が存在しなかった場合
                    // デバック出力
                    if (MHH.isDebug()) {
                        MHH.debug("ビルＩＤ【" + rsltBO.getBillID() + "】に該当するビル情報が存在しません。");
                    }

                    continue;
                }

                // 特定作業中フラグ設定
                billInfo.setTokuteiOnFlg(rsltBO.getTokuteiOnFlg());

                // 警報キャッシュのビル情報マップにビル情報格納
                putBillInfo(billInfo.getBillId(), billInfo);
            }
        }

    }


    /**
     * <p>[概 要] 警報キャッシュのすべてのビル情報リーダークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 梶村 健太
     */
    private class AllBillInfoCacheReader extends AbstractAlarmCacheReader {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: MonitorInfoTimeManager.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        AllBillInfoCacheReader() {
        }

        /**
         * <p>[概 要] 警報キャッシュに登録されている全てのビル情報参照処理を実行します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
         * @return 警報キャッシュから読み取った情報を格納したコレクション
         */
        public Collection readCache(Object readHelper) {

            // 警報キャッシュに登録されている全てのビル情報取得
            List billInfoList = this.getBillInfoList();

            return billInfoList;
        }
    }

    /**
     * <p>[概 要] 警報キャッシュに対して多発警報マスク解除ライタークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2026/02/13 IV-V1-2-3 変更。</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 梶村 健太
     * @author 2026/02/13 金 スヒョン IV-V1-2-3 変更
     */
    private class ManyAlarmMaskUnLockCacheWriter extends AbstractManyAlarmMaskUnLockCacheWriter {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: MonitorInfoTimeManager.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * 日付型フォーマッタです。
         */
        SimpleDateFormat dateFormat = new SimpleDateFormat(DateFormatConstants.DATE_FORMAT);

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        ManyAlarmMaskUnLockCacheWriter() {
        }

        /**
         * <p>[概 要] 警報キャッシュに対して多発警報マスク解除処理を実行します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
         */
        public void writeCache(Object writeHelper) {
            // 多発警報マスク解除パラメータ初期化
            MonitorInfoTimeManager.this.manyAlarmParamList.clear();

            // 現在日時取得
            Date toDate = Calendar.getInstance().getTime();

            // 多発警報マスク情報リスト取得、
            // 本体のリストに対し構造変更(削除処理)を行う為、クローンで操作する
            List manyAlarmMaskInfoList =
                (List) ((ArrayList) this.getManyAlarmMaskInfoList()).clone();

            // 多発警報マスク情報リスト件数分処理繰返し
            int manyAlarmListCount = manyAlarmMaskInfoList.size();
            for (int i = 0; i < manyAlarmListCount; i++) {

                // 多発警報マスク情報取得
                ManyAlarmMaskInfo manyAlarmMaskInfo = (ManyAlarmMaskInfo) manyAlarmMaskInfoList.get(i);
                
                // IV-V1-2-3 変更開始
                // 多発マスク情報の警報情報が通信異常以外の場合
                if(!(manyAlarmMaskInfo.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE)) {
                  
                  // 多発警報マスク情報．設定日時に指定時間分加算し取得
                  Date maskDate
                      = new Date(manyAlarmMaskInfo.getChattSetMdt().getTime() + manyMskUnlockInterval);
                  
                  // 多発警報マスク情報．設定日時が現在の時刻よりも指定時間以上前かどうかの判定
                  if (!maskDate.before(toDate)) {
                      // 指定時間以上前でなければ、次へ
                      continue;
                  }
                  
                  // 多発マスク情報の警報情報が通信異常の場合
                }else if(manyAlarmMaskInfo.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE) {
                  // 多発警報マスク情報．設定日時の23：59よりも前かどうかの判定
                  Date maskDate
                      = new Date(manyAlarmMaskInfo.getChattSetMdt().getTime());
                  
                  Calendar cal = Calendar.getInstance();
                  cal.setTime(maskDate);
                  cal.set(Calendar.HOUR_OF_DAY, 23);
                  cal.set(Calendar.MINUTE, 59);
                  cal.set(Calendar.SECOND, 0);
                  cal.set(Calendar.MILLISECOND, 0);
                  
                  Date maskEndDate = cal.getTime();
                  
                  if(maskDate.before(maskEndDate)) {
                    // 23：59より前の場合、次へ
                    continue;
                  }
                }
                // IV-V1-2-3 変更終了
                
                // -------------------
                // サーバ更新処理
                // -------------------
                if (!updateServerMnyAlrmMsk(manyAlarmMaskInfo)) {
                    // サーバ更新処理が失敗の場合、次へ
                    continue;
                }

                // 警報キャッシュへの多発警報マスク解除更新処理呼び出し
                writeManyAlarmMaskUnLock(manyAlarmMaskInfo);

                // 一連の処理が完了した場合、多発マスク解除イベントパラメータ生成
                ManyAlrmMskUnLockEventParameters params = new ManyAlrmMskUnLockEventParameters();
                // ビルID設定
                params.setBillId(manyAlarmMaskInfo.getBillId());
                // 発生警報ID設定
                params.setGenIdList(new long[] {manyAlarmMaskInfo.getGenSaveAlarmId()});
                // 監視装置ID設定
                params.setSotiId(manyAlarmMaskInfo.getSotiId());
                // 警報種別CD設定
                params.setKeihousbtCd(manyAlarmMaskInfo.getKeihousbtCd());
                // 警報内容CD設定
                params.setKeihouCd(manyAlarmMaskInfo.getKeihouCd());
                // 警報識別CD設定
                params.setKeihoSibtCd(manyAlarmMaskInfo.getKeihoSibtCd());
                // 警報識別詳細CD設定
                params.setKeihoSistCd(manyAlarmMaskInfo.getKeihoSistCd());
                // 多発警報マスク解除パラメータリストに格納
                MonitorInfoTimeManager.this.manyAlarmParamList.add(params);

            }
        }

        /**
         * <p>[概 要] 多発警報マスク解除のサーバ更新処理です。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param manyAlarmMaskInfo 多発警報マスク情報
         * @return サーバ更新成功の場合true、失敗の場合false
         */
        private boolean updateServerMnyAlrmMsk(ManyAlarmMaskInfo manyAlarmMaskInfo) {
            // 処理結果戻り値
            boolean result = true;

            try {
                ManyAlarmMaskListCancelReqMsgBO maMaskListCancelReqMsgBO
                                                = new ManyAlarmMaskListCancelReqMsgBO();
                // 送信元機能名を設定
                maMaskListCancelReqMsgBO.setSenderFunctionName(ManyAlarmMaskUnLockTask.FUNCTION_NAME);
                // 電文ＩＤを設定
                maMaskListCancelReqMsgBO.setMessageId(
                        ManyAlarmMaskListCancelReqMsgBO.MANYALARM_MASKLIST_MESSAGE_ID);
                // 東西ＯＰＣ識別ＣＤを設定
                maMaskListCancelReqMsgBO.setOpcSbtCd(manyAlarmMaskInfo.getOpcSbtCd());
                // 設定日時を設定
                maMaskListCancelReqMsgBO.setChattSetMdt(
                        dateFormat.format(manyAlarmMaskInfo.getChattSetMdt()));
                // 警報内容ＣＤを設定
                maMaskListCancelReqMsgBO.setKeihouCd(manyAlarmMaskInfo.getKeihouCd());
                // 警報内容名称を設定
                maMaskListCancelReqMsgBO.setKeihouNm("");
                // 警報種別ＣＤを設定
                maMaskListCancelReqMsgBO.setKeihousbtCd(manyAlarmMaskInfo.getKeihousbtCd());
                // 警報識別ＣＤを設定
                maMaskListCancelReqMsgBO.setKeihoSibtCd(manyAlarmMaskInfo.getKeihoSibtCd());
                // 警報識別詳細ＣＤを設定
                maMaskListCancelReqMsgBO.setKeihoSistCd(manyAlarmMaskInfo.getKeihoSistCd());
                // 監視装置ＩＤを設定
                maMaskListCancelReqMsgBO.setSotiId(manyAlarmMaskInfo.getSotiId());
                // 手動処理フラグ設定
                maMaskListCancelReqMsgBO.setManualProcFlag(false);
                // 発生警報ＩＤ(旧) (発生保持警報ＩＤ)
                maMaskListCancelReqMsgBO.setGenId(String.valueOf(manyAlarmMaskInfo.getGenSaveAlarmId()));
                // 発行者ブロック支店ＣＤ
                if (clientInfo.getSitenCd() == null) {
                    maMaskListCancelReqMsgBO.setSitenCd(NullValueConstants.INT_NULL);
                } else {
                    maMaskListCancelReqMsgBO.setSitenCd(clientInfo.getSitenCd()[0]);
                }

                // デシジョンポイントの分岐を設定
                maMaskListCancelReqMsgBO.setDesisionType(
                                    ManyAlarmMaskListCancelReqMsgBO.DESISION_TYPE_P_2);
                // 非常駐パスの同期処理
                ManyAlarmMaskListCancelRsltMsgBO maskCsMessage = (ManyAlarmMaskListCancelRsltMsgBO)
                                    CommunicationClient.getInstance()
                                    .sendReceiveByTempraryPath(maMaskListCancelReqMsgBO);

                if (maskCsMessage.getProcessResult().equals(MonitoringProcessResultConstants.MASK_NO_DATA_FOUND)) {
                    // 該当マスクデータが既に削除されている場合
                    // ログ出力
                    writeErrorLogMaskNoDataFound(maMaskListCancelReqMsgBO);
                    // CWK2-0259 PT 削除行
                    // result = false;
                } else if (maskCsMessage.getProcessResult().equals(MonitoringProcessResultConstants.OPC_SVRE_FLAG)) {
                    // 激甚の場合
                    // ログ出力
                    writeInformationLogOPC();
                    result = false;
                } else if (!maskCsMessage.isProcessResultNormal()) {
                    // エラー電文の場合

                    // ログ出力
                    // その他のエラー
                    MonitorInfoTimeManager.writeFatalErrorLog(SYSTEM_ERROR_LOG,
                                                              ManyAlarmMaskUnLockTask.FUNCTION_NAME,
                                                              null,
                                                              null);

                    result = false;

                }

            } catch (ClientTimeoutException ex) {
                // タイムアウト
                MonitorInfoTimeManager.writeFatalErrorLog(TIMEOUT_ERROR_LOG,
                                                          ManyAlarmMaskUnLockTask.FUNCTION_NAME,
                                                          new String[] {"端末～業務サーバ"},
                                                          ex);

                result = false;

            } catch (ConnectException ex) {
                // 接続異常の場合
                MonitorInfoTimeManager.writeFatalErrorLog(CONNECTION_ERROR_LOG,
                                                          ManyAlarmMaskUnLockTask.FUNCTION_NAME,
                                                          new String[] {"端末～業務サーバ"},
                                                          ex);

                result = false;

            } catch (Exception ex) {
                // その他のエラー
                MonitorInfoTimeManager.writeFatalErrorLog(SYSTEM_ERROR_LOG,
                                                          ManyAlarmMaskUnLockTask.FUNCTION_NAME,
                                                          null,
                                                          ex);

                result = false;

            }

            return result;
        }

    }

    /**
     * <p>[概 要] インフォメーションログ出力を実行します。</p>
     * <p>[詳 細] 激甚状態のときに呼ばれます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void writeInformationLogOPC() {
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(OPC_SVRE_FLAG_LOG);
        logHelper.writeLog();
    }
    /**
     * <p>[概 要] エラーログ出力を実行します。</p>
     * <p>[詳 細] 該当マスクデータが既に削除されている場合に呼ばれます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param maMaskListCancelReqMsgBO  多発警報マスク解除要求電文
     */
    private void writeErrorLogMaskNoDataFound(ManyAlarmMaskListCancelReqMsgBO maMaskListCancelReqMsgBO) {
        String [] strErrMessageValues = new String[7];
        strErrMessageValues[0] = maMaskListCancelReqMsgBO.getChattSetMdt();
        strErrMessageValues[1] = String.valueOf(maMaskListCancelReqMsgBO.getKeihouCd());
        strErrMessageValues[2] = String.valueOf(maMaskListCancelReqMsgBO.getKeihousbtCd());
        strErrMessageValues[3] = String.valueOf(maMaskListCancelReqMsgBO.getKeihoSibtCd());
        strErrMessageValues[4] = String.valueOf(maMaskListCancelReqMsgBO.getKeihoSistCd());
        strErrMessageValues[5] = maMaskListCancelReqMsgBO.getTermId();
        strErrMessageValues[6] = maMaskListCancelReqMsgBO.getSotiId();

        // CW22-0180 変更行
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(maMaskListCancelReqMsgBO.getUserId());
        logHelper.setMessageId(MASK_NO_DATA_FOUND_LOG);
        logHelper.setMessageValues(strErrMessageValues);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageID 表示するメッセージID
     * @param functionName 実行機能名
     * @param messageParam メッセージのプレースホルダに埋め込む文字列(なければnull)
     * @param ex 発生した例外オブジェクト
     */
    static void writeFatalErrorLog(
            String messageID, String functionName, String[] messageParam, Exception ex) {
        // エラーログ処理
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageID);
        if (messageParam != null) {
            // nullでなければ置換文字列を設定する。nullでもよいと思われるが、
            // 明示的に文書の記述がないので、nullは渡さないようにする。
            logHelper.setMessageValues(messageParam);
        }
        if (ex != null) {
            logHelper.setException(ex);
        }
        logHelper.writeLog();
    }


}

/*
 * $Log: MonitorInfoTimeManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */