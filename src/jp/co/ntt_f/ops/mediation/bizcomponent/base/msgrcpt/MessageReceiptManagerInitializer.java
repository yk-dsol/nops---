package jp.co.ntt_f.ops.mediation.bizcomponent.base.msgrcpt;

import java.io.File;
import java.sql.SQLException;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.ITimeSpan;
import jp.co.ntt_f.ops.base.services.timer.ImmediateScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.IDataSourceController;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

/**
 * <p>[概 要] 受信電文管理機能の初期処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[履 歴] 2012/02/10 II-V1-5-2 新規<br>
 *            2017/05/31 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2012,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 2012/02/10 林 範そく 初版
 * @author 2017/05/31 陳 ろ III-V1-5-1 変更。
 */
public final class MessageReceiptManagerInitializer implements IRaspberryInitializer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MessageReceiptManagerInitializer.java,v 1.3 2017/06/02 08:25:35 chin Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(
                                                MessageReceiptManagerInitializer.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "受信電文管理機能";

    /**
     * 受信電文管理機能の設定ファイル名です。
     */
    private static final String CONFIG_FILE = "MessageManager.xml";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MessageReceiptManagerInitializer() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>設定ファイルを読み込み処理を呼び出します。</li>
     * <li>設定ファイルは $RASPBERRY_HOME/(アプリケーション名)/config 以下の
     *     ディレクトリに配置されているものとします。</li>
     * <li>スレッド・キューを生成します。</li>
     * <li>受信電文管理状態監視処理をタイマに登録します。</li>
     * <li>通信サーバを起動状態に設定します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に与えられるパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        String configPath = (String)args.get(IRaspberryInitializer.CONFIG_PATH_KEY);

        StringBuffer sb = new StringBuffer();
        sb.append(configPath);
        sb.append(File.separator);
        sb.append(CONFIG_FILE);

        String fileName = sb.toString();

        MessageReceiptManagerCache msgRcptManager =
                                                MessageReceiptManagerCache.getInstance();
        try {
            // 受信電文管理機能の設定ファイルを読み込み、保持します。
            msgRcptManager.initialize(fileName);
        } catch (ComwareAppInitFinException e) {
            // 設定ファイル読込みエラー、チェック条件によりエラーとなった場合は
            // エラーログを出力し、当処理を終了します。
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setMessageId("LA02044");
            logHelper.setException(e);
            logHelper.writeLog();
            return;
        }

        // スレッド、キューを生成し、各スレッドを開始状態にします。
        MessageReceiptThreadGroupManager threadGroupManager =
                                        MessageReceiptThreadGroupManager.getInstance();
        threadGroupManager.setMaxMessageNum(msgRcptManager.getMaxMessageNum());
        Map groupTheadCntMap = msgRcptManager.getGroupThreadCntMap();
        Iterator iter = groupTheadCntMap.keySet().iterator();
        String groupName;
        int threadCount;
        while (iter.hasNext()) {
            groupName = (String) iter.next();
            threadCount = ((Integer) groupTheadCntMap.get(groupName)).intValue();
            threadGroupManager.createThreadGroup(groupName, threadCount);
        }

        // 受信電文管理状態監視処理をタイマに登録します。
        int reportInterval = msgRcptManager.getReportInterval();
        try {
            this.regTimerTask(reportInterval);
        } catch (SQLException sqlEx) {
            throw new ComwareAppInitFinException(sqlEx, "DB Access Error");
        }

        // 自サーバの閉塞フラグ(起動状態)を設定します。
        msgRcptManager.setShutdownRequestedFlg(false);
    }

    /**
     * <p>[概 要] 受信電文管理状態処理をタイマに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/31 III-V1-5-1 変更。</p>
     * @param reportInterval 受信電文管理状態監視間隔(秒)
     * @throws SQLException データベースアクセスエラー
     */
    private void regTimerTask(int reportInterval) throws SQLException {

        // 東のタイムアウト電文を作成します。
        MessageReceiptTimeoutBO timeoutBO = new MessageReceiptTimeoutBO();
        IDataSourceController dscProxy = DataSourceControllerProxy.getInstance();
        int opcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        timeoutBO.setOpcSbtCd(opcSbtCd);
        timeoutBO.setUserId("");

        // ビジネスコンポネント起動タスクを作成します。
        AbstractSchedulerTask schedulerTask =
                    new BusinessComponentRunner(new MessageReceiptTimeoutBT(), timeoutBO);
        // 非永続化として設定します。
        schedulerTask.setPersistable(false);

        // 東のスケジュール情報を作成します。
        ITimeSpan timeSpan = new SimpleTimeSpan(0, 0, 0, reportInterval);
        IScheduleIterator scheduleIter = new ImmediateScheduleIterator(timeSpan);

        DBConnection conn = dscProxy.getPrimaryDBConnection();

        // 東の受信電文管理状態監視処理をタイマに登録します。
        TimerService timer = TimerService.getInstance();
        String taskId;
        taskId = timer.schedule(
                            timeoutBO.getOpcSbtCd(), schedulerTask, scheduleIter, conn);

        if (MHH.isDebug()) {
            // III-V1-5-1 変更行
            //MHH.debug(FUNCTION_NAME + " Scheduled Task ID " + taskId);
            MHH.debug(FUNCTION_NAME + " East Scheduled Task ID " + taskId);
        }
        
        // III-V1-5-1 追加開始
        // 西のタイムアウト電文を作成します。
        MessageReceiptTimeoutBO wTimeoutBO = new MessageReceiptTimeoutBO();
        int wOpcSbtCd = dscProxy.getSecondaryOpcSbtCd();
        wTimeoutBO.setOpcSbtCd(wOpcSbtCd);
        wTimeoutBO.setUserId("");

        // ビジネスコンポネント起動タスクを作成します。
        AbstractSchedulerTask wSchedulerTask =
                    new BusinessComponentRunner(new MessageReceiptTimeoutBT(), wTimeoutBO);
        // 非永続化として設定します。
        wSchedulerTask.setPersistable(false);

        // 西のスケジュール情報を作成します。
        ITimeSpan wTimeSpan = new SimpleTimeSpan(0, 0, 0, reportInterval);
        IScheduleIterator wScheduleIter = new ImmediateScheduleIterator(wTimeSpan);

        DBConnection westConn = dscProxy.getSecondaryDBConnection();

        // 西の受信電文管理状態監視処理をタイマに登録します。
        TimerService wTimer = TimerService.getInstance();
        String wTaskId = wTimer.schedule(
                wTimeoutBO.getOpcSbtCd(), wSchedulerTask, wScheduleIter, westConn);

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " West Scheduled Task ID " + wTaskId);
        }
        // III-V1-5-1 追加終了
    }
}

/*
 * $Log: MessageReceiptManagerInitializer.java,v $
 * Revision 1.3  2017/06/02 08:25:35  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
