package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage;

import java.net.InetAddress;
import java.sql.SQLException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.ITimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SpecificTimeScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoManage.NoticeInfoManage.NoticeInfoGetBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.NoticeInfoCommonBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.message.NoticeInfoTimeoutBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラームタイマ登録機能ビジネスコンポーネントです。</p>
 * <p>[詳 細] アラーム管理機能から渡されたアラームタイマのスケジューリングと登録を行う。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/08 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/08 山田 直樹 初版
 */
public class NoticeInfoTimerEntryBC extends NoticeInfoCommonBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoTimerEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(NoticeInfoTimerEntryBC.class);

    /**
     * スケジュール情報 B のタスク実行回数です。
     */
    private static final long ITERATOR_B_COUNT = 0L;

    /**
     * タイマのスケジューリング失敗時に出力するメッセージのメッセージＩＤです。
     */
    private static final String NO_TASK_ID_ERROR = "LM05001";

    /**
     * ORA-00001 「ORA-00001 一意制約：(XXXXXXX)に反しています。」のエラーコード値を示します。
     */
    public static final int ORA_00001 = 1;

    /**
     * クラス名です。
     */
    private static final String CLASSNAME = "NoticeInfoTimerManageBC";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NoticeInfoTimerEntryBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public NoticeInfoTimerEntryBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws
                BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FunctionConstants.INFO_NOTICEINFOTIMER_NM + "：開始");
        }

        try {
            String taskId = null;
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            //サーバ管理ID取得
            long lngServermId = getServermId(conn);

            // アラーム管理機能からのタイマー登録情報を取得する。
            NoticeInfoGetBO noticeInfoBO = (NoticeInfoGetBO)context.get(NoticeInfoGetBO.MAPPING_KEY);

            if (MHH.isDebug()) {
                MHH.debug("タイマ登録情報【" + noticeInfoBO + "】");
            }

            // タイムアウト電文生成
            NoticeInfoTimeoutBO timeoutBO = new NoticeInfoTimeoutBO();
            // タイムアウト電文に項目値を設定
            timeoutBO.setNoticeInfoId(noticeInfoBO.getNoticeInfoId()); //アラームＩＤ
            timeoutBO.setOpcSbtCd(noticeInfoBO.getOpcSbtCd()); //東西ＯＰＣ

            // アラームタイマをスケジューリングする。
            taskId = noticeInfotimerSchedule(conn, timeoutBO, noticeInfoBO.getOpcSbtCd());

            // タスクＩＤが取得できなかった場合
            if (taskId == null) {
                // アラーム対象警報情報をアラーム対象警報管理Enから削除
                deleteAllNoticeInfo(conn, noticeInfoBO.getNoticeInfoId(), CLASSNAME);

                //WarningLog出力処理
                writeWarningLog(noticeInfoBO);
                return;
            }

            NoticeInfoTimerIdManageEntryBO timerInfoIdEntryBO = new NoticeInfoTimerIdManageEntryBO();
            timerInfoIdEntryBO.setNoticeInfoId(noticeInfoBO.getNoticeInfoId());
            timerInfoIdEntryBO.setServId(lngServermId);
            timerInfoIdEntryBO.setTaskId(taskId);

            // アラームタイマ情報をアラームタイマタスクＩＤ管理に登録する。
            insertNoticeInfoTimerTaskId(conn, timerInfoIdEntryBO);

        } catch (SQLException e) {
            // 一意制約のエラー以外の場合、例外をthrowする。
            if (e.getErrorCode() != ORA_00001) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
        }
        if (MHH.isDebug()) {
            MHH.debug(FunctionConstants.INFO_NOTICEINFOTIMER_NM + "：正常終了");
        }
    }

    /**
     * <p>[概 要] ホストのIPアドレスを取得し対応するサーバ管理IDの取得を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @return サーバ管理ID
     */
    private long getServermId(DBConnection conn) {

        if (MHH.isDebug()) {
            MHH.debug("サーバ管理ID取得処理");
        }
        InetAddress inetAddress = null;
        String strIpAddress = null;

        try {
            inetAddress = InetAddress.getLocalHost();
            strIpAddress = inetAddress.getHostAddress();

            return getSelectServer(conn, strIpAddress);
        } catch (Exception e) {
            // IPアドレス取得処理失敗
            return NullValueConstants.LONG_NULL;
        }
    }

   /**
    * <p>[概 要] サーバ管理エンティティーより対応するIPアドレスのサーバ管理IDの取得を行う。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param conn DBコネクション
    * @param strIpAddress IPアドレス
    * @return 検索結果
    * @throws SQLException SQL例外の場合
    */
   private long getSelectServer(DBConnection conn, String strIpAddress) throws SQLException {

       if (MHH.isDebug()) {
           MHH.debug("サーバＩＰアドレス【" + strIpAddress + "】");
       }
       long lngServerId = NullValueConstants.LONG_NULL;
       ArrayList lst = null;
       HashMap map = null;

       // ヒント句の設定
       HintClause hint = new HintClause();
       hint.clear();
       hint.setComment("INDEX(E_SISNKAI E_SISNKAI_P) <ks:" + CLASSNAME + ":sel> ");

       // where節
       WhereClause where = new WhereClause();
       where.clear();
       where.stringColumn("A_IP_ADDRESS").equal(strIpAddress);

       // select節
       SelectClause selClause = new SelectClause();
       selClause.clear();
       // SELECT文の項目です。
       selClause.column("A_SERVERM_ID");

       lst = (ArrayList)SimpleSQLExecuter.select(conn, "E_SERVER", selClause, where, hint);

       if (lst.size() != 0) {

           map = (HashMap)lst.get(0);
           lngServerId = Long.parseLong(map.get("A_SERVERM_ID").toString());

       }

       if (MHH.isDebug()) {
           MHH.debug("サーバ管理ID【" + lngServerId + "】");
       }
       return lngServerId;

   }

   /**
    * <p>[概 要] タイマのスケジューリングを行います。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param conn ＤＢコネクション
    * @param timeoutBO アラームタイマタイムアウト電文
    * @param opcSbtCd ＯＰＣ識別ＣＤ
    * @return タイマスケジューリング機能により、発行されたタスクＩＤ
    * @throws SQLException SQL例外の場合
    */
   public String noticeInfotimerSchedule(DBConnection conn , NoticeInfoTimeoutBO timeoutBO, int opcSbtCd)
   throws SQLException {

       // ビジネスコンポーネント起動タスクを作成します。
       AbstractSchedulerTask schedulerTask =
           new BusinessComponentRunner(new NoticeInfoTimerTimeoutBT(), timeoutBO);

       // 永続化設定
       schedulerTask.setPersistable(true);

       // アラームタイムアウト間隔をコードマスタより取得
       int timeoutSpan = 0;
       timeoutSpan = MultipurpCodeManager.getTimerProperty(
               conn, MultipurpCodeManager.NOTICEINFO_TIMEOUT_SEC, "0", MultipurpCodeManager.CODE_PROP1, 60);

       if (MHH.isDebug()) {
           MHH.debug("アラームタイマタイムアウト間隔【" + timeoutSpan + "秒】");
       }

       // 初回起動時間を設定
       Calendar firstTime = Calendar.getInstance();
       firstTime.add(Calendar.SECOND, timeoutSpan);
       //日付のフォーマット型を作成
       SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
       format.setLenient(false);
       // フォーマット形式を変換
       Date firstTimeDate =  format.parse(format.format(firstTime.getTime()), new ParsePosition(0));

       // アラームタイムアウト間隔をコードマスタより取得
       ITimeSpan iteratorPeriod = new SimpleTimeSpan(0, 0, 0, timeoutSpan);

       // スケジュール情報を設定
       IScheduleIterator iteratorB = new SpecificTimeScheduleIterator(
               firstTimeDate, iteratorPeriod, ITERATOR_B_COUNT);

       if (MHH.isDebug()) {
           SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
           MHH.debug("\nタスク登録ＡＰＩパラメータ\n"
                   + "実行時間 = [" + formatter.format(firstTimeDate) + "]\n"
                   + "実行間隔 = [" + iteratorPeriod + "]\n"
                   + "実行回数 = [" + ITERATOR_B_COUNT + "]\n"
                   + "タスク = " + new NoticeInfoTimerTimeoutBT().getClass().getName()
           );
       }

       TimerService timer = TimerService.getInstance();

       // タイマのスケジューリング
       return timer.schedule(opcSbtCd, schedulerTask, iteratorB, conn);
   }

    /**
     * <p>[概 要] アラームタイマタスクＩＤ管理Enにアラームタイマタスク情報の登録をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param noticeEntryBO アラームタイマタスク登録情報
     * @throws SQLException SQL例外の場合
     */
    private void insertNoticeInfoTimerTaskId(DBConnection conn, NoticeInfoTimerIdManageEntryBO noticeEntryBO)
    throws SQLException {

        HintClause hint = new HintClause();
        hint.clear();
        hint.setComment(DBUtil.createInsHintComment(CLASSNAME));

        // insert節
        InsertClause insert = new InsertClause();
        insert.clear();
        insert.longColumn("A_ALM_TIMER_TASK_ID").setValue(Long.parseLong(noticeEntryBO.getTaskId()));
        insert.longColumn("A_SERVERM_ID").setValue(noticeEntryBO.getServId());
        insert.longColumn("A_ALM_ID").setValue(noticeEntryBO.getNoticeInfoId());
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(FunctionConstants.INFO_NOTICEINFOTIMER_ID);

        int insCount = SimpleSQLExecuter.insert(conn, "E_ALM_TIMER", insert, hint);

        if (MHH.isDebug()) {
            MHH.debug("アラームタイマタスク登録数【" + insCount + "】件");
        }
    }

    /**
    * <p>[概 要] 警告ログを出力します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param noticeInfo タイマ登録情報
    */
   private void writeWarningLog(NoticeInfoGetBO noticeInfo) {

       String alarmId = String.valueOf(noticeInfo.getNoticeInfoId());
       String keihoId = String.valueOf(noticeInfo.getKeihoId());

       WarningLogHelper logHelper = new WarningLogHelper();
       logHelper.setExecutorName(FunctionConstants.INFO_NOTICEINFOTIMER_NM);
       logHelper.setMessageId(NO_TASK_ID_ERROR);
       logHelper.setMessageValues (new String[] {alarmId, keihoId});
       logHelper.writeLog();
   }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FunctionConstants.INFO_NOTICEINFOTIMER_NM;
    }
}
