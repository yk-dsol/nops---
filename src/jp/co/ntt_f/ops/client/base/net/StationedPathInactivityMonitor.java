package jp.co.ntt_f.ops.client.base.net;

//CWK2-0037S後 追加開始
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
//CWK2-0037S後 追加終了
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

import jp.co.nttcom.parts.string.ComwarePrimitiveCheckException;
import jp.co.nttcom.parts.string.PrimitiveChecker;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;

/**
 * <p>[概 要] 常駐パスの無通信間隔を監視します。</p>
 * <p>[詳 細] 常駐パスの無通信間隔を監視し、一定時間以上無通信の状態が
 *            継続した場合には強制的に常駐パスを再接続します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE6 1.6.0, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/27 CWK2-0162SI4 対応により追加。</p>
 * <p>[履 歴] 2006/12/12 CWK2-0037S後 対応。</p>
 * <p>[履 歴] 2012/09/13 故障管理ID:0001433 対応。</p>
 * <p>Copyright(c) 2006,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/27 重井 真 初版
 * @author 2006/12/12 重井 真 CWK2-0037S後 故障対応
 * @author 2012/09/13 中沢 悠人 故障管理ID:0001433 故障対応
 */
// 故障管理ID:001433 故障対応 修正行
//final class StationedPathInactivityMonitor {
public final class StationedPathInactivityMonitor {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StationedPathInactivityMonitor.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 初期処理パラメータを格納したマップから最大無通信間隔を取得するためのキーです。
     */
    private static final String INACTIVITY_TIMEOUT = "INACTIVITY_TIMEOUT";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final StationedPathInactivityMonitor instance = new StationedPathInactivityMonitor();

    //CWK2-0037S後 追加開始
    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "常駐パス無通信間隔タイムアウト処理";

    /**
     * 日付の書式です。
     */
    private static final String DATE_FORMAT = "yyyy/MM/dd HH:mm:ss.SSS";
    //CWK2-0037S後 追加終了

    /**
     * プライベートロックです。
     */
    private final Object lock = new Object();

    /**
     * 初期化されているかどうかを示します。
     */
    private boolean initialized = false;

    /**
     * 最大無通信間隔（秒）です。
     */
    private String textInactivityTimeout = null;

    /**
     * 最大無通信間隔（ミリ秒）です。
     */
    private long inactivityTimeout = 0L;

    // 故障管理ID:0001433 故障対応 追加開始
    /**
     * 個別最大無通信監視間隔（秒）です。
     */
    private String textIndividualInactivityTimeout = null;
    // 故障管理ID:0001433 故障対応 追加終了

    /**
     * 無通信間隔監視タイマです。
     */
    private Timer timer = null;

    /**
     * 東 OPC 用の無通信間隔タイムアウト処理です。
     */
    private TimerTask eastTimeoutTask = null;

    /**
     * 西 OPC 用の無通信間隔タイムアウト処理です。
     */
    private TimerTask westTimeoutTask = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private StationedPathInactivityMonitor() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    //  故障管理ID:00143 故障対応 修正行
    //static StationedPathInactivityMonitor getInstance() {
    public static StationedPathInactivityMonitor getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>初期処理パラメータを検証します。</li>
     * <li>無通信間隔監視タイマを起動します。</li>
     * <li>東 OPC 常駐パスが接続されていれば東 OPC 常駐パスの無通信間隔監視を開始します。</li>
     * <li>西 OPC 常駐パスが接続されていれば西 OPC 常駐パスの無通信間隔監視を開始します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理パラメータを格納したマップ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    void initialize(Map args) throws ComwareAppInitFinException {

        synchronized (lock) {
            // すでに初期処理が実行されている場合はエラーとする
            if (initialized) {
                throw new ComwareAppInitFinException("already initialized");
            }
        }

        // 初期処理パラメータを検証する
        validateInitParams(args);

        // 初期処理パラメータを取得する
        String newTextInactivityTimeout = (String)args.get(INACTIVITY_TIMEOUT);

        // 故障管理ID:0001433 故障対応 追加開始
        if (isTextIndividualInactivityTimeoutJudgmentResult()) {
            // 個別最大無通信監視間隔が設定されている場合
            // 個別最大無通信監視間隔をタイムアウト値に設定する(上書き設定)
            newTextInactivityTimeout = textIndividualInactivityTimeout;
        }
        // 故障管理ID:0001433 故障対応 追加終了

        long newInactivityTimeout = Long.parseLong(newTextInactivityTimeout) * 1000L;

        // 無通信間隔監視タイマを起動する
        Timer newTimer = new Timer();

        CommunicationClient cc = CommunicationClient.getInstance();
        TimerTask newEastTimeoutTask = null;
        TimerTask newWestTimeoutTask = null;
        //CWK2-0037S後 追加行
        long now = System.currentTimeMillis();

        // 東 OPC 常駐パスが接続されていれば東 OPC 常駐パスの無通信間隔監視を開始する
        if (cc.isConnected(OpsSbtCdConstants.EAST)) {
            //CWK2-0037S後 修正行
            //newEastTimeoutTask = new EastOpcPathTimeoutTask();
            newEastTimeoutTask = new EastOpcPathTimeoutTask(now);
            newTimer.schedule(newEastTimeoutTask, newInactivityTimeout);
        }

        // 西 OPC 常駐パスが接続されていれば西 OPC 常駐パスの無通信間隔監視を開始する
        if (cc.isConnected(OpsSbtCdConstants.WEST)) {
            //CWK2-0037S後 修正行
            //newWestTimeoutTask = new WestOpcPathTimeoutTask();
            newWestTimeoutTask = new WestOpcPathTimeoutTask(now);
            newTimer.schedule(newWestTimeoutTask, newInactivityTimeout);
        }

        synchronized (lock) {
            // 処理結果をメインメモリへ反映する
            textInactivityTimeout = newTextInactivityTimeout;
            inactivityTimeout = newInactivityTimeout;
            timer = newTimer;
            eastTimeoutTask = newEastTimeoutTask;
            westTimeoutTask = newWestTimeoutTask;
            initialized = true;
        }

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 無通信間隔監視タイマを停止します。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    void terminate() throws ComwareAppInitFinException {

        synchronized (lock) {
            // まだ初期処理が実行されていない場合はエラーとする
            if (!initialized) {
                throw new ComwareAppInitFinException("already terminated");
            }

            // 無通信間隔監視タイマを停止する
            timer.cancel();

            // 内部状態をクリアする
            textInactivityTimeout = null;
            inactivityTimeout = 0L;
            timer = null;
            eastTimeoutTask = null;
            westTimeoutTask = null;
            initialized = false;
        }

    }

    /**
     * <p>[概 要] 東 OPC 常駐パスの無通信間隔監視を停止します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void stopEastOpcPathMonitoring() {

        synchronized (lock) {
            // まだ初期処理が実行されていない場合は何もせずに処理を終了する
            if (!initialized) {
                return;
            }

            if (eastTimeoutTask != null) {
                eastTimeoutTask.cancel();
                eastTimeoutTask = null;
            }
        }

    }

    /**
     * <p>[概 要] 西 OPC 常駐パスの無通信間隔監視を停止します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void stopWestOpcPathMonitoring() {

        synchronized (lock) {
            // まだ初期処理が実行されていない場合は何もせずに処理を終了する
            if (!initialized) {
                return;
            }

            if (westTimeoutTask != null) {
                westTimeoutTask.cancel();
                westTimeoutTask = null;
            }
        }

    }

    /**
     * <p>[概 要] 東 OPC 常駐パスの無通信間隔監視をリセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param lastMsgArrivalTime 直近の電文受信時間
     */
    //CWK2-0037S後 修正行
    //void resetEastOpcPathMonitoring() {
    void resetEastOpcPathMonitoring(long lastMsgArrivalTime) {

        synchronized (lock) {
            // まだ初期処理が実行されていない場合は何もせずに終了する
            if (!initialized) {
                return;
            }

            if (eastTimeoutTask != null) {
                eastTimeoutTask.cancel();
            }

            //CWK2-0037S後 修正行
            //eastTimeoutTask = new EastOpcPathTimeoutTask();
            eastTimeoutTask = new EastOpcPathTimeoutTask(lastMsgArrivalTime);
            timer.schedule(eastTimeoutTask, inactivityTimeout);
        }

    }

    /**
     * <p>[概 要] 西 OPC 常駐パスの無通信間隔監視をリセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param lastMsgArrivalTime 直近の電文受信時間
     */
    //CWK2-0037S後 修正行
    //void resetWestOpcPathMonitoring() {
    void resetWestOpcPathMonitoring(long lastMsgArrivalTime) {

        synchronized (lock) {
            // まだ初期処理が実行されていない場合は何もせずに終了する
            if (!initialized) {
                return;
            }

            if (westTimeoutTask != null) {
                westTimeoutTask.cancel();
            }

            //CWK2-0037S後 修正行
            //westTimeoutTask = new WestOpcPathTimeoutTask();
            westTimeoutTask = new WestOpcPathTimeoutTask(lastMsgArrivalTime);
            timer.schedule(westTimeoutTask, inactivityTimeout);
        }

    }

    /**
     * <p>[概 要] 初期処理パラメータを検証します。</p>
     * <p>[詳 細] 検証内容については以下のとおりです。</p>
     * <ul>
     * <li>最大無通信間隔</li>
     * <ol type="1">
     * <li>数値であること</li>
     * <li>数値の範囲が1 ～ 2^31 であること</li>
     * </ol>
     * </ul>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理パラメータを格納したマップ
     * @throws ComwareAppInitFinException 不正な初期処理パラメータを検出した場合
     */
    private void validateInitParams(Map args) throws ComwareAppInitFinException {

        try {
            PrimitiveChecker.checkInteger(
                (String)args.get(INACTIVITY_TIMEOUT), 1, Integer.MAX_VALUE);
        } catch (ComwarePrimitiveCheckException checkEx) {
            throw new ComwareAppInitFinException(checkEx, checkEx.getMessage());
        }

    }

    /**
     * <p>[概 要] 無通信間隔タイムアウト時の警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/12/12 CWK2-0037S後 対応により削除</p>
     * @param eastOrWest &quot;東&quot; または &quot;西;&quot;
     */
    //private void writeTimeoutLog(String eastOrWest) {
    //
    //    WarningLogHelper logHelper = new WarningLogHelper();
    //    logHelper.setExecutorName("常駐パス無通信間隔タイムアウト処理");
    //    logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
    //    logHelper.setMessageId("CJ01014");
    //    logHelper.setMessageValues(new Object[] {eastOrWest, textInactivityTimeout});
    //    logHelper.writeLog();
    //
    //}

    // 故障管理ID:0001433 故障対応 追加開始
    /**
     * <p>[概 要] 個別無通信監視間隔を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個別無通信監視間隔
     */
    public final String getTextIndividualInactivityTimeout() {
        return this.textIndividualInactivityTimeout;
    }

    /**
     * <p>[概 要] 個別無通信監視間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param individualInactivityTimeout 個別無通信監視間隔
     */
    public final void setTextIndividualInactivityTimeout(String individualInactivityTimeout) {
        this.textIndividualInactivityTimeout = individualInactivityTimeout;
    }

    /**
     * <p>[概 要] 個別無通信監視間隔の値を判定して値の有無を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:有 false:無
     */
    public final boolean isTextIndividualInactivityTimeoutJudgmentResult() {

        if ((this.textIndividualInactivityTimeout != null) && !("".equals(textIndividualInactivityTimeout))) {
            return true;
        }

        return false;
    }
    // 故障管理ID:0001433 故障対応 追加終了

    /**
     * <p>[概 要] 常駐パス無通信間隔タイムアウト処理を定義したタスクです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] 2006/12/12 CWK2-0037S後 対応により追加。</p>
     * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2006/12/12 重井 真 初版
     */
    private abstract class AbstractOpcPathTimeoutTask extends TimerTask {

        /**
         * 東西いずれかを示す文字列です。
         */
        private final String opcSbtText;

        /**
         * このタスクの登録契機となった電文の受信時間です。
         */
        private final long msgArrivalTime;

        /**
         * このタスクがキャンセルされた時間です。
         */
        private long taskCancelTime = 0L;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newOpcSbtText &quot;東&quot; または &quot;西&quot;
         * @param newMsgArrivalTime このタスクの登録契機となった電文の受信時間
         */
        protected AbstractOpcPathTimeoutTask(String newOpcSbtText, long newMsgArrivalTime) {
            opcSbtText = newOpcSbtText;
            msgArrivalTime = newMsgArrivalTime;
        }

        /**
         * <p>[概 要] このタスクのアクションを実行します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public final void run() {

            long now = System.currentTimeMillis();
            long lastMsgArrivalTime = getLastMsgArrivalTime();
            long cancelTime = 0L;

            synchronized (lock) {
                cancelTime = taskCancelTime;
            }

            if (cancelTime != 0L) {
                // タスクがすでにキャンセルされているにも関わらず
                // タスクが実行された場合は予期しない例外の発生とする。
                // この場合、警告ログを出力して処理を終了する
                writeExceptionLog(lastMsgArrivalTime, cancelTime);
                return;
            }

            long elapsedTime = now - lastMsgArrivalTime;

            if (elapsedTime >= inactivityTimeout) {
                // 常駐パスを切断することを警告ログとして記録する
                writeTimeoutLog(lastMsgArrivalTime);
                // 常駐パスを切断し、常駐パス再接続処理を起動する
                closeInactivePath();
            } else {
                // 無通信監視タイムアウト時間が経過していないにも関わらず
                // タスクが実行された場合は予期しない例外の発生とする。
                // この場合、警告ログを出力して処理を終了する
                writeExceptionLog(lastMsgArrivalTime, 0L);
            }

        }

        /**
         * <p>[概 要] このタスクをキャンセルします。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 詳細は TimerTask#cancel() の JavaDoc を参照して下さい。</p>
         * @return TimerTask#cancel() と同様
         */
        public final boolean cancel() {

            // run メソッドでキャンセル有無を確認するために
            // キャンセルされた時間を記録する。
            // なお、同期については呼び出し元で適切に行われているので不要
            taskCancelTime = System.currentTimeMillis();

            return super.cancel();

        }

        /**
         * <p>[概 要] 常駐パスにおける直近の電文受信時間を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 常駐パスにおける直近の電文受信時間
         */
        protected abstract long getLastMsgArrivalTime();

        /**
         * <p>[概 要] 常駐パスをクローズします。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 常駐パスを切断した場合は true、そうでなければ false
         */
        protected abstract boolean closeInactivePath();

        /**
         * <p>[概 要] 無通信間隔タイムアウト時の警告ログを出力します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param lastMsgArrivalTime 直近の電文受信時間
         */
        private void writeTimeoutLog(long lastMsgArrivalTime) {

            DateFormat df = new SimpleDateFormat(DATE_FORMAT);

            String[] messageValues = new String[3];
            messageValues[0] = opcSbtText;
            messageValues[1] = textInactivityTimeout;
            messageValues[2] = df.format(new Date(lastMsgArrivalTime));

            writeWarningLog("CJ01014", messageValues);

        }

        /**
         * <p>[概 要] 例外発生時の警告ログを出力します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param lastMsgArrivalTime 直近の電文受信時間
         * @param cancelTime このタスクがキャンセルされた時間。キャンセルされていなければゼロ
         */
        private void writeExceptionLog(long lastMsgArrivalTime, long cancelTime) {

            DateFormat df = new SimpleDateFormat(DATE_FORMAT);

            String[] messageValues = new String[4];
            messageValues[0] = opcSbtText;
            messageValues[1] = df.format(new Date(lastMsgArrivalTime));
            messageValues[2] = df.format(new Date(msgArrivalTime));

            if (cancelTime > 0L) {
                messageValues[3] = df.format(new Date(cancelTime));
            } else {
                messageValues[3] = "(N/A)";
            }

            writeWarningLog("CJ01015", messageValues);

        }

        /**
         * <p>[概 要] 警告ログを出力します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param messageId メッセージ ID
         * @param messageValues プレースホルダ埋込文字列の配列
         */
        private void writeWarningLog(String messageId, String[] messageValues) {

            WarningLogHelper logHelper = new WarningLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
            logHelper.setMessageId(messageId);
            logHelper.setMessageValues(messageValues);
            logHelper.writeLog();

        }

    }

    /**
     * <p>[概 要] 東 OPC 常駐パス無通信間隔タイムアウト処理を定義したタスクです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] 2006/04/27 CWK2-0162SI4 対応により追加。<br>
     * <p>[履 歴] 2006/12/12 CWK2-0037S後 対応。</p>
     * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2006/04/27 重井 真 初版
     * @author 2006/12/12 重井 真 CWK2-0037S後 故障対応
     */
    //CWK2-0037S後 修正行
    //private final class EastOpcPathTimeoutTask extends TimerTask {
    private final class EastOpcPathTimeoutTask extends AbstractOpcPathTimeoutTask {

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMsgArrivalTime このタスクの登録契機となった電文の受信時間
         */
        //CWK2-0037S後 修正開始
        //private EastOpcPathTimeoutTask() {
        //}
        private EastOpcPathTimeoutTask(long newMsgArrivalTime) {
            super("東", newMsgArrivalTime);
        }
        //CWK2-0037S後 修正終了

        /**
         * <p>[概 要] 東 OPC 常駐パス無通信間隔タイムアウト処理を実行します。</p>
         * <p>[詳 細] 東 OPC 常駐パスをクローズし、常駐パス切断リスナ経由で
         *            常駐パス再接続処理を実行します。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2006/12/12 CWK2-0037S後 対応により削除。</p>
         */
        //public void run() {
        //
        //    // 東 OPC 常駐パスをクローズし、常駐パス切断リスナ経由で
        //    // 常駐パス再接続処理を実行する
        //    CommunicationClient cc = CommunicationClient.getInstance();
        //
        //    if (cc.closeInactiveEastOpcPath()) {
        //        // 実際に東 OPC 常駐パスを切断できた場合のみタイムアウトしたことを
        //        // 警告ログとして記録する
        //        writeTimeoutLog("東");
        //    }
        //
        //    synchronized (lock) {
        //        eastTimeoutTask = null;
        //    }
        //
        //}

        /**
         * <p>[概 要] 東 OPC 常駐パスにおける直近の電文受信時間を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2006/12/12 CWK2-0037S後 対応により追加。</p>
         * @return 東 OPC 常駐パスにおける直近の電文受信時間
         */
        protected long getLastMsgArrivalTime() {
            return CommunicationClient.getInstance().getEastLastMsgArrivalTime();
        }

        /**
         * <p>[概 要] 東 OPC 常駐パスをクローズします。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2006/12/12 CWK2-0037S後 対応により追加。</p>
         * @return 東 OPC 常駐パスを切断した場合は true、そうでなければ false
         */
        protected boolean closeInactivePath() {
            return CommunicationClient.getInstance().closeInactiveEastOpcPath();
        }

    }

    /**
     * <p>[概 要] 西 OPC 常駐パス無通信間隔タイムアウト処理を定義したタスクです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] 2006/04/27 CWK2-0162SI4 対応により追加。</p>
     * <p>[履 歴] 2006/12/12 CWK2-0037S後 対応。</p>
     * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2006/04/27 重井 真 初版
     * @author 2006/12/12 重井 真 CWK2-0037S後 故障対応
     */
    //CWK2-0037S後 修正行
    //private final class WestOpcPathTimeoutTask extends TimerTask {
    private final class WestOpcPathTimeoutTask extends AbstractOpcPathTimeoutTask {

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        //CWK2-0037S後 修正開始
        //private WestOpcPathTimeoutTask() {
        //}
        private WestOpcPathTimeoutTask(long newMsgArrivalTime) {
            super("西", newMsgArrivalTime);
        }
        //CWK2-0037S後 修正終了

        /**
         * <p>[概 要] 西 OPC 常駐パス無通信間隔タイムアウト処理を実行します。</p>
         * <p>[詳 細] 西 OPC 常駐パスをクローズし、常駐パス切断リスナ経由で
         *            常駐パス再接続処理を実行します。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2006/12/12 CWK2-0037S後 対応により削除。</p>
         */
        //public void run() {
        //
        //    // 西 OPC 常駐パスをクローズし、常駐パス切断リスナ経由で
        //    // 常駐パス再接続処理を実行する
        //    CommunicationClient cc = CommunicationClient.getInstance();
        //
        //    if (cc.closeInactiveWestOpcPath()) {
        //        // 実際に西 OPC 常駐パスを切断できた場合のみタイムアウトしたことを
        //        // 警告ログとして記録する
        //        writeTimeoutLog("西");
        //    }
        //
        //    synchronized (lock) {
        //        westTimeoutTask = null;
        //    }
        //
        //}

        /**
         * <p>[概 要] 西 OPC 常駐パスにおける直近の電文受信時間を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2006/12/12 CWK2-0037S後 対応により追加。</p>
         * @return 西 OPC 常駐パスにおける直近の電文受信時間
         */
        protected long getLastMsgArrivalTime() {
            return CommunicationClient.getInstance().getWestLastMsgArrivalTime();
        }

        /**
         * <p>[概 要] 西 OPC 常駐パスをクローズします。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2006/12/12 CWK2-0037S後 対応により追加。</p>
         * @return 西 OPC 常駐パスを切断した場合は true、そうでなければ false
         */
        protected boolean closeInactivePath() {
            return CommunicationClient.getInstance().closeInactiveWestOpcPath();
        }

    }

}

/*
 * $Log: StationedPathInactivityMonitor.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */