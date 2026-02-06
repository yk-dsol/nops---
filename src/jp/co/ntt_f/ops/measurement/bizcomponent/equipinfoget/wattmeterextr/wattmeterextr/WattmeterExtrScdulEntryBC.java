package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.wattmeterextr.wattmeterextr;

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
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 電力量採取スケジュール登録処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 電力量採取スケジュール登録処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西野 淳子
 */
public final class WattmeterExtrScdulEntryBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WattmeterExtrScdulEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(WattmeterExtrScdulEntryBC.class);

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "WattmeterExtrScdulEntryBC";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public WattmeterExtrScdulEntryBC(BusinessComponentContext context) {

        super(context);
    }


    /**
     * <p>[概 要] 電力量採取スケジュール登録処理を行います。</p>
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

            // 東西OPC識別CD
            String opc = context.get(IBusinessComponent.OPC_SBT_CD_KEY).toString();

            // 汎用コードマスタから電力量採取起動開始時刻を取得
            int lostStartTime = MultipurpCodeManager.getTimerProperty(conn,
                            MultipurpCodeManager.WATTMETER_MEAS_SCHEDULE, opc,
                            MultipurpCodeManager.CODE_PROP1, WattmeterExtrConstants.TIMER_START);
            // 汎用コードマスタから起動サーバIPアドレスを取得
            String startIP = MultipurpCodeManager.getMultipurpCode(conn,
                            MultipurpCodeManager.WATTMETER_MEAS_SCHEDULE, opc,
                            MultipurpCodeManager.CODE_PROP2);

            if (MHH.isDebug()) {
                MHH.debug("電力量採取起動開始時刻 = " + lostStartTime);
                MHH.debug("起動サーバIPアドレス = " + startIP);
            }
            // 自ホストのIPアドレスを取得
            String mineIP = (String) context.get(IBusinessComponent.HOST_ADDRESS_KEY);

            if (MHH.isDebug()) {
                MHH.debug("自ホスト：" + mineIP);
            }

            // 起動サーバIPアドレスが自サーバのIPアドレスと等しい場合
            if (mineIP.equals(startIP)) {
                // 定期起動タイマ管理よりタスクID取得
                SelectClause select = new SelectClause();
                select.column("A_TASK_ID");
                WhereClause where = new WhereClause();
                where.stringColumn("A_KINOU_CD").equal(WattmeterExtrConstants.FUNCTION_ID);
                where.stringColumn("A_MULTCODE_ID").equal(MultipurpCodeManager.WATTMETER_MEAS_SCHEDULE);
                where.stringColumn("A_CODE_PROP").equal(opc);
                HintClause hint = new HintClause();
                hint.setComment(DBUtil.createSelHintComment(PGNAME));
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
                    hint.setComment(DBUtil.createDelHintComment(PGNAME));
                    SimpleSQLExecuter.delete(conn, "E_TEIKI_TIMER", where, hint);
                }

                // タイマ管理機能へ電力量採取スケジュールを登録
                String taskId = schedulerInsert(conn, context, lostStartTime);

                // タスクIDを定期起動タイマ管理に登録
                InsertClause insClause = new InsertClause();
                insClause.stringColumn("A_KINOU_CD").setValue(WattmeterExtrConstants.FUNCTION_ID);
                insClause.stringColumn("A_MULTCODE_ID").setValue(MultipurpCodeManager.WATTMETER_MEAS_SCHEDULE);
                insClause.stringColumn("A_CODE_PROP").setValue(opc);
                insClause.stringColumn("A_TASK_ID").setValue(taskId);
                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                insClause.stringColumn("A_REC_UPDATE_ID").setValue(WattmeterExtrConstants.FUNCTION_ID);
                hint.setComment(DBUtil.createDelHintComment(PGNAME));
                SimpleSQLExecuter.insert(conn, "E_TEIKI_TIMER", insClause, hint);
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] タイマ管理機能へ電力量採取スケジュールを登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param context 共有オブジェクト格納オブジェクト
     * @param startTime 起動開始時刻
     * @return タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private final String schedulerInsert(DBConnection conn, BusinessComponentContext context, int startTime)
                                                                throws SQLException {

        // タイマ登録処理へ電力量計測起動開始時刻を永続化可能として登録
        IScheduleIterator scheduler = TimeSetUtil.createScheduleIterator(startTime);

        WattmeterMeasStartReqBO wattmeterMeasStartReqBO = new WattmeterMeasStartReqBO();
        wattmeterMeasStartReqBO.setOpcSbtCd(((Integer) context
                        .get(IBusinessComponent.OPC_SBT_CD_KEY)).intValue());

        // 起動開始時刻を電力量計測起動要求に設定
        wattmeterMeasStartReqBO.setStartTime(TimeSetUtil.editTimeIntToString(startTime));

        if (MHH.isDebug()) {
            MHH.debug("スケジュール情報 [" + scheduler.toString() + "]");
            MHH.debug("電力量計測起動要求 [ " + wattmeterMeasStartReqBO.toString() + "]");
        }
        AbstractSchedulerTask schedulerTask = new BusinessComponentRunner(
                        new WattmeterExtrReqAcceptBT(), wattmeterMeasStartReqBO);

        // タスクを永続化
        schedulerTask.setPersistable(true);
        // タイマ管理機能へタスクを登録
        TimerService timer = TimerService.getInstance();
        return timer.schedule(wattmeterMeasStartReqBO.getOpcSbtCd(), schedulerTask, scheduler, conn);

    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {

        return WattmeterExtrConstants.FUNCTION_NAME_INSERT;
    }
}
/*
 * $Log: WattmeterExtrScdulEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
