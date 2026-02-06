package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.battmeasinfoget;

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
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common.FunctionIdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common.OpeChgUtil;
import jp.co.ntt_f.ops.operation.common.util.misc.DailyTaskScheduler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 蓄電池計測情報取得スケジュール登録処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/11/01 v3_1-437 新規。<br>
 *            2017/06/21 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2007,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/01 野崎 啓史 初版
 * @author 2017/06/21 陳 ろ III-V1-5-1 変更
 */
final class BattMeasInfoGetScdulEntryBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BattMeasInfoGetScdulEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(BattMeasInfoGetScdulEntryBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "蓄電池計測情報取得スケジュール登録処理";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "BattMeasInfoGetScdulEntryBC";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    BattMeasInfoGetScdulEntryBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/21 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            String opc = context.get(IBusinessComponent.OPC_SBT_CD_KEY).toString();
            String ipAddress = (String) context.get(IBusinessComponent.HOST_ADDRESS_KEY);

            String battStartTime;
            String startIp;

            Iterator multIterator = MultipurpCodeManager.getMultipurpCodeIt(conn,
                    MultipurpCodeManager.BATT_MEAS_INFO_GET_SCHEDULE, opc);
            if (multIterator != null) {
                Map battSchedule = (Map)multIterator.next();
                battStartTime =  (String)battSchedule.get(MultipurpCodeManager.CODE_PROP1);
                startIp = (String)battSchedule.get(MultipurpCodeManager.CODE_PROP2);
            } else {
                // 汎用コード取得出来なかった場合
                OpeChgUtil.writeDebugLog(MHH, "蓄電池計測情報スケジュールコード取得失敗");
                return;
            }

            OpeChgUtil.writeDebugLog(MHH, "起動開始時刻 = " + battStartTime
                    + ", 起動サーバIP = " + startIp + ", 自サーバIP = " + ipAddress);

            if (ipAddress.equals(startIp)) {
                // 定期起動タイマ管理よりタスクID取得
                SelectClause select = new SelectClause();
                select.column("A_TASK_ID");
                WhereClause where = new WhereClause();
                where.stringColumn("A_KINOU_CD").equal(FunctionIdConstants.BATT_MEAS_ID);
                where.stringColumn("A_MULTCODE_ID").equal(MultipurpCodeManager.BATT_MEAS_INFO_GET_SCHEDULE);
                where.stringColumn("A_CODE_PROP").equal(opc);
                HintClause hint = new HintClause();
                hint.setComment(DBUtil.createSelHintComment(PGNAME));
                Iterator it = SimpleSQLExecuter.select(conn, "E_TEIKI_TIMER", select, where, hint).iterator();

                if (it.hasNext()) {
                    String taskId = (String)((Map)it.next()).get("A_TASK_ID");
                    // タイマ管理機能にタスク存在チェック依頼
                    TimerService timer = TimerService.getInstance();
                    if (timer.contains(taskId)) {
                        OpeChgUtil.writeDebugLog(MHH, "既存タスクキャンセル taskId = " + taskId);
                        timer.cancel(taskId, conn);
                    }
                    // 定期起動タイマ管理からタスクIDを削除
                    hint.setComment(DBUtil.createDelHintComment(PGNAME));
                    SimpleSQLExecuter.delete(conn, "E_TEIKI_TIMER", where, hint);
                }

                // リトライ前のタスクが存在する場合は削除する
                // III-V1-5-1 変更開始
                // String taskId = (String)context.get(OpeChgUtil.BATTSCDUL_TASKID);
                String taskId = null;
                if (OpsSbtCdConstants.EAST == Integer.parseInt(opc)) {
                    taskId = (String)context.get(OpeChgUtil.BATTSCDUL_EAST_TASKID);
                } else {
                    taskId = (String)context.get(OpeChgUtil.BATTSCDUL_WEST_TASKID);
                }
                // III-V1-5-1 変更終了
                if (taskId != null) {
                    OpeChgUtil.writeDebugLog(MHH, "タスクキャンセル（リトライ） taskId = " + taskId);
                    TimerService.getInstance().cancel(taskId, conn);
                }

                // タイマ登録処理へ蓄電池計測情報取得開始要求通知を永続化可能として登録
                taskId = schedulerInsert(conn, battStartTime, opc, ipAddress);
                OpeChgUtil.writeDebugLog(MHH, "タスク登録 taskId = " + taskId);

                // 登録したタスクIDを保持する（リトライ用）
                // III-V1-5-1 変更開始
                // context.put(OpeChgUtil.BATTSCDUL_TASKID, taskId);
                if (OpsSbtCdConstants.EAST == Integer.parseInt(opc)) {
                    context.put(OpeChgUtil.BATTSCDUL_EAST_TASKID, taskId);
                } else {
                    context.put(OpeChgUtil.BATTSCDUL_WEST_TASKID, taskId);
                }
                // III-V1-5-1 変更終了

                // 定期起動タイマ管理へタスクIDを登録
                InsertClause insClause = new InsertClause();
                insClause.stringColumn("A_KINOU_CD").setValue(FunctionIdConstants.BATT_MEAS_ID);
                insClause.stringColumn("A_MULTCODE_ID").setValue(MultipurpCodeManager.BATT_MEAS_INFO_GET_SCHEDULE);
                insClause.stringColumn("A_CODE_PROP").setValue(opc);
                insClause.stringColumn("A_TASK_ID").setValue(taskId);
                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                insClause.stringColumn("A_REC_UPDATE_ID").setValue(FunctionIdConstants.BATT_MEAS_ID);
                hint.setComment(DBUtil.createInsHintComment(PGNAME));
                SimpleSQLExecuter.insert(conn, "E_TEIKI_TIMER", insClause, hint);
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] タイマ管理機能へ蓄電池計測情報取得起動スケジュールを登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param startTime 起動開始時刻
     * @param opc 東西OPC識別CD
     * @param ipAddress IPアドレス
     * @return タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private final String schedulerInsert(DBConnection conn, String startTime, String opc, String ipAddress)
            throws SQLException {

        IScheduleIterator scheduler = DailyTaskScheduler.createZeroScheduleIterator(Integer.parseInt(startTime), 0);
        // 蓄電池計測情報取得開始要求
        BattMeasInfoGetStartReqBO startReqBO = new BattMeasInfoGetStartReqBO();
        startReqBO.setOpcSbtCd(Integer.parseInt(opc));
        startReqBO.setBattStartTime(startTime);
        startReqBO.setIpAddress(ipAddress);
        OpeChgUtil.writeDebugLog(MHH, "蓄電池計測情報取得開始要求: " + startReqBO);
        AbstractSchedulerTask schedulerTask =
            new BusinessComponentRunner(new BattMeasInfoGetReqAcceptBT(), startReqBO);
        // タスクを永続化
        schedulerTask.setPersistable(true);
        // タイマ管理機能へタスクを登録
        TimerService timer = TimerService.getInstance();
        return timer.schedule(startReqBO.getOpcSbtCd(), schedulerTask, scheduler, conn);
    }

    /**
     * <p>[概 要] 初期処理を行います。 </p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    protected void init(BusinessComponentContext context) {
        OpeChgUtil.writeStartLog(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 終了処理を行います。 </p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    protected void fin(BusinessComponentContext context) {
        OpeChgUtil.writeEndLog(FUNCTION_NAME, null);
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
 * $Log: BattMeasInfoGetScdulEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
