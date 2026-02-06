package jp.co.ntt_f.ops.operation.bizcomponent.test.autoremotetest.autoremotetestcollect;

import java.sql.SQLException;
import java.util.HashMap;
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
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.common.util.misc.DailyTaskScheduler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 自動遠隔試験スケジュール登録処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
public final class AutoRemoteTestScdulEntryBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestScdulEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "自動遠隔試験スケジュール登録処理";

    /**
     * 機能 ID です。
     */
    private static final String FUNCTION_ID = "E0201";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AutoRemoteTestScdulEntryBC.class);

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "AutoRemoteTestScdulEntryBC";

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
     * 汎用コードマスタ・コード値（東）です。
     */
    private static final String[] CODE_PROP_EAST = new String[] {
                    "11", "12", "13", "14", "15",
                    "16", "17", "18", "19"
                    };

    /**
     * 汎用コードマスタ・コード値（西）です。
     */
    private static final String[] CODE_PROP_WEST = new String[] {
                    "21", "22", "23", "24", "25",
                    "26", "27", "28", "29"
                    };

    /**
     * 自動遠隔試験起動開始時刻のデフォルト値です。
     */
    private static final String[] DEFAULT_TIMER_START = new String[] {
                    "0930", "1030", "1130", "1230", "1330",
                    "1430", "1530", "1630", "1730"
                    };

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AutoRemoteTestScdulEntryBC(BusinessComponentContext context) {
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
     * <p>[概 要] 自動遠隔試験スケジュール登録処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 自動遠隔試験スケジュール登録処理に失敗した場合
     * @throws EscapeBusinessComponentException 自動遠隔試験スケジュール登録処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            // DB コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 自ホストの IP アドレスを取得
            String ipAddress = (String) context.get(IBusinessComponent.HOST_ADDRESS_KEY);

            if (MHH.isDebug()) {
                MHH.debug("自ホストのIPアドレス：" + ipAddress);
            }

            for (int i = 0; i < CODE_PROP_EAST.length; i++) {
                // 起動開始時刻１回目～起動開始時刻９回目まで繰り返し

                String timerStart = null; // 自動遠隔試験起動開始時刻
                String startSvIp = null; // 起動サーバ IP アドレス

                // 東西OPC識別CD
                int opc = ((Integer) context.get(IBusinessComponent.OPC_SBT_CD_KEY))
                                .intValue();

                // 汎用コードマスタ検索
                Iterator multCodeIt = null;

                if (opc == OpsSbtCdConstants.EAST) {

                    if (MHH.isDebug()) {
                        MHH.debug("処理回数：" + (i + 1) + "回目");
                        MHH.debug("自動遠隔試験起動情報取得条件：汎用コードID = "
                                        + MultipurpCodeManager.AUTO_REMOTE_TEST_SCHEDULE
                                        + " コード値 = "
                                        + CODE_PROP_EAST[i]);
                    }

                    multCodeIt = getMultipurpCodeIt(conn,
                                    MultipurpCodeManager.AUTO_REMOTE_TEST_SCHEDULE,
                                    CODE_PROP_EAST[i]);

                } else if (opc == OpsSbtCdConstants.WEST) {

                    if (MHH.isDebug()) {
                        MHH.debug("処理回数：" + (i + 1) + "回目");
                        MHH.debug("自動遠隔試験起動情報取得条件：汎用コードID = "
                                        + MultipurpCodeManager.AUTO_REMOTE_TEST_SCHEDULE
                                        + " コード値 = "
                                        + CODE_PROP_WEST[i]);
                    }

                    multCodeIt = getMultipurpCodeIt(conn,
                                    MultipurpCodeManager.AUTO_REMOTE_TEST_SCHEDULE,
                                    CODE_PROP_WEST[i]);
                }

                if (multCodeIt.hasNext()) {
                    HashMap data = (HashMap) multCodeIt.next();
                    // 自動遠隔試験起動開始時刻を取得
                    timerStart = ((String) data.get(MultipurpCodeManager.CODE_PROP1));
                    // 起動サーバ IP アドレスを取得
                    startSvIp = ((String) data.get(MultipurpCodeManager.CODE_PROP2));
                } else {
                    // 汎用コードマスタからデータを取得できなかった場合

                    // 自動遠隔試験起動開始時刻にデフォルト値を設定
                    timerStart = DEFAULT_TIMER_START[i];
                    // 起動サーバ IP アドレスに自ホストの IP アドレスを設定
                    startSvIp = ipAddress;
                }

                if (MHH.isDebug()) {
                    MHH.debug("起動サーバの IP アドレス：" + startSvIp);
                    MHH.debug("自動遠隔試験起動開始時刻：" + timerStart);
                }

                // 起動サーバ IP アドレスが自サーバの IP アドレスと等しい場合
                if (startSvIp.equals(ipAddress)) {

                    // 定期起動タイマ管理よりタスクID取得
                    SelectClause select = new SelectClause();
                    select.column("A_TASK_ID");
                    WhereClause where = new WhereClause();
                    where.stringColumn("A_KINOU_CD").equal(FUNCTION_ID);
                    where.stringColumn("A_MULTCODE_ID").equal(MultipurpCodeManager.AUTO_REMOTE_TEST_SCHEDULE);
                    where.stringColumn("A_CODE_PROP").equal(String.valueOf(opc) + (i + 1));
                    HintClause hint = new HintClause();
                    hint.setComment(HINT_SEL);
                    Iterator it = SimpleSQLExecuter.select(conn, "E_TEIKI_TIMER", select, where, hint).iterator();

                    if (it.hasNext()) {
                        // 定期起動タイマ管理にタスクIDが存在する場合
                        String taskId = (String)((Map)it.next()).get("A_TASK_ID");
                        if (TimerService.getInstance().contains(taskId)) {
                            // スケジューラにタスクIDが存在する場合
                            // キャンセル処理
                            TimerService timer = TimerService.getInstance();
                            timer.cancel(taskId, conn);

                        }
                        // 定期起動タイマ管理からタスクIDを削除
                        hint.setComment(HINT_DEL);
                        SimpleSQLExecuter.delete(conn, "E_TEIKI_TIMER", where, hint);
                    }

                    // タイマ管理機能へ自動遠隔試験起動タスクを永続化可能として登録
                    String taskId = schedule(conn, opc, timerStart, ipAddress);

                    // タスクIDを定期起動タイマ管理に登録
                    InsertClause insClause = new InsertClause();
                    insClause.stringColumn("A_KINOU_CD").setValue(FUNCTION_ID);
                    insClause.stringColumn("A_MULTCODE_ID").setValue(MultipurpCodeManager.AUTO_REMOTE_TEST_SCHEDULE);
                    insClause.stringColumn("A_CODE_PROP").setValue(String.valueOf(opc) + (i + 1));
                    insClause.stringColumn("A_TASK_ID").setValue(taskId);
                    insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                    insClause.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
                    hint.setComment(HINT_INS);
                    SimpleSQLExecuter.insert(conn, "E_TEIKI_TIMER", insClause, hint);
                }
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 汎用コードコレクションを取得します。</p>
     * <p>[詳 細] 指定されたコードID・コード値をキーに、汎用コードマスタテーブルを検索し、
     *            汎用コードコレクションを取得します。
     *            システム日付を元に有効なデータのみを取得します。</p>
     * <p>[備 考] 特にありません</p>
     * @param conn データベースコネクション
     * @param multCodeId 汎用コードID
     * @param multCodeProp コード値
     * @return 汎用コードコレクション
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator getMultipurpCodeIt(DBConnection conn, String multCodeId, String multCodeProp)
                    throws SQLException {

        HintClause hintClauseSel = new HintClause();
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();

        // ヒント句の設定
        hintClauseSel.setComment(HINT_SEL);

        selClause.column("A_CODE_PROP1");
        selClause.column("A_CODE_PROP2");

        // 検索条件
        where.stringColumn("A_MULTCODE_ID").equal(multCodeId);
        where.stringColumn("A_CODE_PROP").equal(multCodeProp);
        where.timestampColumn("A_YUKO_FROM_DT").lessThanEqualSysdate();
        where.timestampColumn("A_YUKO_END_DT").greaterThanSysdate();

        // 処理実行
        Iterator multCodeIt = SimpleSQLExecuter.select(conn, "E_MULTIPURP_CODE",
                        selClause, where, hintClauseSel).iterator();

        return multCodeIt;
    }

    /**
     * <p>[概 要] 自動遠隔試験起動タスクをスケジュール登録します。</p>
     * <p>[詳 細] タイマ管理機能に自動遠隔試験起動タスクを永続化可能として登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param opcSbtCd 東西OPC識別CD
     * @param timerStart 自動遠隔試験起動開始時刻
     * @param ipAddress IPアドレス
     * @return タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String schedule(DBConnection conn, int opcSbtCd, String timerStart, String ipAddress) throws SQLException {

        IScheduleIterator scheduler = DailyTaskScheduler.createScheduleIterator(Integer.parseInt(timerStart));
        AutoRemoteTestStartReqBO startReqBO = new AutoRemoteTestStartReqBO();
        startReqBO.setOpcSbtCd(opcSbtCd);
        startReqBO.setStartTime(timerStart);
        startReqBO.setIpAddress(ipAddress);
        if (MHH.isDebug()) {
            MHH.debug("スケジュール情報 :" + scheduler.toString());
            MHH.debug("自動遠隔試験起動要求電文 :" + startReqBO.toString());
        }

        AbstractSchedulerTask schedulerTask = new BusinessComponentRunner
                                              (new AutoRemoteTestReqAcceptBT(), startReqBO);
        // タスクを永続化
        schedulerTask.setPersistable(true);
        // タイマ管理機能へタスクを登録
        TimerService timer = TimerService.getInstance();
        return timer.schedule(startReqBO.getOpcSbtCd(), schedulerTask, scheduler, conn);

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
 * $Log: AutoRemoteTestScdulEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
