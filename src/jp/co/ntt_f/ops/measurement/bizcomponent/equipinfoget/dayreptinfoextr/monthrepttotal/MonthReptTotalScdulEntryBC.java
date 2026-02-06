package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.monthrepttotal;

import java.sql.SQLException;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 月報集計スケジュール登録クラスです。</p>
 * <p>[詳 細] 月報集計スケジュール登録処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 */
public final class MonthReptTotalScdulEntryBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonthReptTotalScdulEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "月報集計スケジュール登録処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0102";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MonthReptTotalScdulEntryBC.class);

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "MonthReptTotalScdulEntryBC";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PGNAME);

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PGNAME);

    /**
     * タイマ開始時刻が取得できなかった場合のタイマ開始時刻です。
     */
    private static final int TIMER_START = 30;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonthReptTotalScdulEntryBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログ、サーバ実行ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 月報集計スケジュール登録処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 東西OPC識別CDを取得
            String opc = context.get(IBusinessComponent.OPC_SBT_CD_KEY).toString();

            // 汎用コードマスタから月報集計起動開始時刻を取得
            int monthRepStartTime = MultipurpCodeManager.getTimerProperty(conn,
                            MultipurpCodeManager.MONTHREPORT_MEAS_SCHEDULE, opc,
                            MultipurpCodeManager.CODE_PROP1, TIMER_START);

            // 汎用コードマスタから起動サーバIPアドレスを取得
            String startIP = MultipurpCodeManager.getMultipurpCode(conn,
                            MultipurpCodeManager.MONTHREPORT_MEAS_SCHEDULE, opc,
                            MultipurpCodeManager.CODE_PROP2);
            // 自ホストのIPアドレスを取得
            String mineIP = (String) context.get(IBusinessComponent.HOST_ADDRESS_KEY);

            if (MHH.isDebug()) {
                MHH.debug("起動サーバのIPアドレス：" + startIP);
                MHH.debug("自ホストのIPアドレス：" + mineIP);
                MHH.debug("月報集計起動開始時刻：" + monthRepStartTime);
            }

            /*
             *   起動サーバIPアドレスが自サーバのIPアドレスと等しい場合のみ処理続行する
             */
            if (mineIP.equals(startIP)) {

                /*
                 * 定期タイマ管理の取得
                 * ・定期起動タイマ管理Ｅｎからスケジュール情報を取得する（SimpleSQLExecuter）
                 */
                SelectClause select = new SelectClause();
                select.column("A_TASK_ID");
                WhereClause where = new WhereClause();
                where.stringColumn("A_KINOU_CD").equal(FUNCTION_ID);
                where.stringColumn("A_MULTCODE_ID").equal(MultipurpCodeManager.MONTHREPORT_MEAS_SCHEDULE);
                where.stringColumn("A_CODE_PROP").equal(opc);
                HintClause hint = new HintClause();
                hint.setComment(HINT_SEL);
                Iterator it = SimpleSQLExecuter.select(conn, "E_TEIKI_TIMER", select, where, hint).iterator();

                if (it.hasNext()) {
                    /*
                     * 定期タイマ管理が取得できた場合
                     * ・登録されているタスクが使用可能か問い合わせる
                     */
                    String taskId = (String)((Map)it.next()).get("A_TASK_ID");
                    if (TimerService.getInstance().contains(taskId)) {
                        // スケジューラにタスクIDが存在する場合
                        // 再スケジュール
                        reschedule(conn, taskId, monthRepStartTime);
                        // 処理終了
                        return;
                    }
                    // 定期起動タイマ管理からタスクIDを削除
                    hint.setComment(HINT_DEL);
                    SimpleSQLExecuter.delete(conn, "E_TEIKI_TIMER", where, hint);
                }
                /*
                 * 定期タイマ管理が取得できない場合
                 * ・タイマ管理機能へ月報集計機能起動開始時刻を永続化可能として登録する。
                 */
                String taskId = schedule(conn, Integer.parseInt(opc), monthRepStartTime, mineIP);

                // タスクIDを定期起動タイマ管理に登録
                InsertClause insClause = new InsertClause();
                insClause.stringColumn("A_KINOU_CD").setValue(FUNCTION_ID);
                insClause.stringColumn("A_MULTCODE_ID").setValue(MultipurpCodeManager.MONTHREPORT_MEAS_SCHEDULE);
                insClause.stringColumn("A_CODE_PROP").setValue(opc);
                insClause.stringColumn("A_TASK_ID").setValue(taskId);
                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                insClause.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
                hint.setComment(HINT_INS);
                SimpleSQLExecuter.insert(conn, "E_TEIKI_TIMER", insClause, hint);
            }
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 月報集計処理タスクをスケジュール登録します。</p>
     * <p>[詳 細] タイマ管理機能に月報集計処理起動タスクを永続化可能として登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param opcSbtCd 東西OPC識別CD
     * @param startTime タスク開始時刻
     * @param ipAddress IPアドレス
     * @return タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String schedule(DBConnection conn, int opcSbtCd, int startTime, String ipAddress) throws SQLException {

        IScheduleIterator scheduler = MonthReptTotalUtil.createScheduleIterator(startTime);
        MonthReptTotalStartReqBO startReqBO = new MonthReptTotalStartReqBO();
        startReqBO.setOpcSbtCd(opcSbtCd);
        startReqBO.setIpAddress(ipAddress);
        AbstractSchedulerTask schedulerTask = new BusinessComponentRunner
                                              (new MonthReptTotalBT(), startReqBO);
        // タスクを永続化
        schedulerTask.setPersistable(true);
        // タイマ管理機能へタスクを登録
        TimerService timer = TimerService.getInstance();
        return timer.schedule(startReqBO.getOpcSbtCd(), schedulerTask, scheduler, conn);
    }

    /**
     * <p>[概 要] 月報集計処理タスクを再スケジュールします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param taskId タスクID
     * @param startTime タスク開始時刻
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void reschedule(DBConnection conn, String taskId, int startTime) throws SQLException {

        IScheduleIterator scheduler = MonthReptTotalUtil.createScheduleIterator(startTime);
        TimerService timer = TimerService.getInstance();
        timer.reschedule(taskId, scheduler, conn);
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}
/*
 * $Log: MonthReptTotalScdulEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
