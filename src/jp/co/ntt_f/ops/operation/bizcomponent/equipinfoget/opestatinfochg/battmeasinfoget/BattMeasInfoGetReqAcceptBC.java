package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.battmeasinfoget;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
// CW31-0265 SI 追加開始
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
// CW31-0265 SI 追加終了
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.SpecificTimeScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ExClFlgConstants;
import jp.co.ntt_f.ops.common.constants.GamenIdConstants;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AbstractEquipStatManageBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdExpenReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdExpenReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common.FunctionIdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common.OpeChgUtil;
import jp.co.ntt_f.ops.operation.common.util.misc.DailyTaskScheduler;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.opestatinfochg.opestatinfochg.OpeStatInfoReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 蓄電池計測情報取得要求受付処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/01 v3_1-437 新規</p>
 * <p>[履 歴] 2008/01/29 STEP3-1(Mantis0000385) 仕様変更</p>
 * <p>[履 歴] 2008/02/29 CW31-0265 SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/01 野崎 啓史 初版
 * @author 2008/01/29 野崎 啓史 STEP3-1(Mantis0000385) 仕様変更
 * @author 2008/02/29 野崎 啓史 CW31-0265 SI 修正
 */
final class BattMeasInfoGetReqAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BattMeasInfoGetReqAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "蓄電池計測情報取得要求受付処理";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "BattMeasInfoGetReqAcceptBC";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(BattMeasInfoGetReqAcceptBC.class);

    /**
     * 次回取得間隔日数のコード値です。
     */
    private static final String CODEPROP_INTERVAL = "1";

    /**
     * 1日の取得対象設備数取得のコード値です。
     */
    private static final String CODEPROP_PROCEQUIP = "2";

    /**
     * 次回取得間隔日数のデフォルト値です。
     */
    private static final int DEFAULT_INTERVAL = 180;

    /**
     * 1日の取得対象設備数取得のデフォルト値です。
     */
    private static final int DEFAULT_PROCEQUIP = 60;

    /**
     * 蓄電池管理情報転送ユニット取得要求間隔（24ゾーン分）です。
     */
    private static final int NEXTREQ_INTERVAL = 24;

    /**
     * 運転状態スケジュール実行間隔のデフォルト値です。
     */
    private static final int DEFAULT_OPEGET_INTERVAL = 60;

    /**
     * 運転状態スケジュール実行間隔のコード値です。
     */
    private static final String OPEGET_PROP = "0";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    BattMeasInfoGetReqAcceptBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理を行います。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // タスク実行処理 > 蓄電池計測情報取得開始要求
        BattMeasInfoGetStartReqBO reqBO =
            (BattMeasInfoGetStartReqBO) context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        // DBコネクションの取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        try {
            int opc = reqBO.getOpcSbtCd();
            String ipAddress = reqBO.getIpAddress();

            // CW31-0265 SI 追加開始
            // 定期起動タイマ管理排他取得
            TeikiTimerSelectBO lockBO = new TeikiTimerSelectBO();
            lockBO.setKinouCd(FunctionIdConstants.BATT_MEAS_ID);
            lockBO.setMultcodeId(MultipurpCodeManager.BATT_MEAS_INFO_GET_SCHEDULE);
            lockBO.setCodeProp(Integer.toString(opc));
            TeikiTimerSelectDAO lockDAO = new TeikiTimerSelectDAO(FUNCTION_NAME, reqBO.getUserId());
            ArrayList teikiTaskId = (ArrayList) lockDAO.select(conn, lockBO);

            // 起動SV判定
            String serverIpAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
            if (!serverIpAddress.equals(ipAddress)) {
                // 引き継いだSVでの起動
                OpeChgUtil.writeDebugLog(MHH, "引継起動 [ " + ipAddress + " -> " + serverIpAddress + " ]");
                String taskId = reqBO.getCurrentTaskId();
                if (teikiTaskId.size() > 0 && !taskId.equals(teikiTaskId.get(0))) {
                    // 定期起動タイマ管理に格納されているタスクIDと異なる
                    OpeChgUtil.writeDebugLog(MHH, "処理終了（処理済タスク） taskId = " + taskId);
                    // タスクキャンセル
                    TimerService.getInstance().cancel(taskId, conn);
                    // 処理終了
                    return;
                }
            }
            // CW31-0265 SI 追加終了

            String taskId = (String)context.get(OpeChgUtil.BATTREQ_TASKID);
            if (taskId != null) {
                OpeChgUtil.writeDebugLog(MHH, "タスクキャンセル（リトライ） taskId = " + taskId);
                TimerService.getInstance().cancel(taskId, conn);
            }
            // リトライによりタスクが既に登録されている場合は再登録しない
            // 蓄電池計測情報取得起動スケジュール再登録
            String battStartTime = MultipurpCodeManager.getMultipurpCode(
                    conn, MultipurpCodeManager.BATT_MEAS_INFO_GET_SCHEDULE,
                    Integer.toString(opc), MultipurpCodeManager.CODE_PROP1);
            // 蓄電池計測情報取得起動開始時間が取得できない場合は再登録を行わない
            if (battStartTime != null) {
                taskId = reqBO.getCurrentTaskId();
                OpeChgUtil.writeDebugLog(MHH, "既存タスクキャンセル taskId = " + taskId);
                TimerService.getInstance().cancel(taskId, conn);

                // タイマ登録処理へ蓄電池計測情報取得開始要求通知を永続化可能として登録
                taskId = schedulerInsert(conn, battStartTime, opc, ipAddress);
                context.put(OpeChgUtil.BATTREQ_TASKID, taskId);
                OpeChgUtil.writeDebugLog(MHH, "タスク登録 taskId = " + taskId);

                // 定期起動タイマ管理を更新
                updateTeikiTimer(conn, taskId, opc);
            }

            if (OpeChgUtil.isChangedeliveryReturnreceipt(conn, opc)) {
                OpeChgUtil.writeDebugLog(MHH, "処理終了（激甚状態異常）");
                return;
            }

            // 蓄電池計測情報収集対象の監視装置情報取得
            // 汎用コードマスタから蓄電池計測情報の次回取得間隔日数、1日の取得対象設備数取得
            // 取得できない場合はデフォルト値を設定
            BatteryInfoTargetEquipGetBO targetEquipGetBO = new BatteryInfoTargetEquipGetBO();
            targetEquipGetBO.setIntervalDays(getNextEquipCode(conn, CODEPROP_INTERVAL, DEFAULT_INTERVAL));
            targetEquipGetBO.setStartTime(OpeChgUtil.getSysdateTime(reqBO.getBattStartTime()));
            int procMaxEquip = getNextEquipCode(conn, CODEPROP_PROCEQUIP, DEFAULT_PROCEQUIP);

            // 蓄電池計測情報収集対象監視装置取得
            BatteryInfoTargetEquipGetDAO targetEquipGetDAO =
                new BatteryInfoTargetEquipGetDAO(FUNCTION_NAME, reqBO.getUserId());
            Iterator equipList = targetEquipGetDAO.select(conn, targetEquipGetBO).iterator();

            // 送信電文リスト
            ArrayList sendList = new ArrayList();
            // 処理設備数
            int equipCount = 0;
            // LockFlg制御用フィールド
            boolean exClOn = true;
            boolean exClOff = true;

            // スケジューラ
            TimerService timer = TimerService.getInstance();

            // 登録タスクIDリスト
            ArrayList taskList = (ArrayList)context.get(OpeChgUtil.BATTREQ_NEXTTASK);
            if (taskList != null) {
                String nextTaskId;
                for (int i = 0; i < taskList.size(); i++) {
                    nextTaskId = (String)taskList.get(i);
                    OpeChgUtil.writeDebugLog(MHH, "タスクキャンセル（リトライ） taskId = " + nextTaskId);
                    timer.cancel(nextTaskId);
                }
            }
            taskList = new ArrayList();

            while (equipList.hasNext()) {
                BatteryInfoTargetEquipGetBO equip = (BatteryInfoTargetEquipGetBO) equipList.next();
                if (equip.getNo() == 1) {

                    // 運転状態グループID払出要求を作成
                    OpeStatGroupIdExpenReqBO opeIdReqBO = new OpeStatGroupIdExpenReqBO();
                    opeIdReqBO.setOpcSbtCd(opc);
                    opeIdReqBO.setSenderFunctionId(FunctionIdConstants.BATT_MEAS_ID);
                    opeIdReqBO.setSenderFunctionName(FUNCTION_NAME);
                    opeIdReqBO.setSenderIpAddress(ipAddress);
                    opeIdReqBO.setYoukyuSbt(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
                    opeIdReqBO.setProcSbt(OpeStatGroupIdExpenReqBO.PROCSBT_ENTRY);
                    opeIdReqBO.setGamenId(GamenIdConstants.BATT_GAMEN);
                    opeIdReqBO.setHwebFlg(HWebFlgConstants.FLAG_OFF);
                    opeIdReqBO.setShoriNo(OpeChgUtil.ZONE1);
                    opeIdReqBO.setSotiId(equip.getSotiId());
                    opeIdReqBO.setYokyupId(NullValueConstants.LONG_NULL);
                    if (exClOn && equip.getExclFlg() == ExClFlgConstants.FLAG_ON) {
                        opeIdReqBO.setLockFlg(true);
                        exClOn = false;
                    } else if (exClOff && equip.getExclFlg() == ExClFlgConstants.FLAG_OFF) {
                        opeIdReqBO.setLockFlg(true);
                        exClOff = false;
                    } else {
                        opeIdReqBO.setLockFlg(false);
                    }
                    opeIdReqBO.setLimitCheckFlg(false);
                    OpeChgUtil.writeDebugLog(MHH, "運転状態グループID払出要求電文: " + opeIdReqBO.toString());

                    // 設備状態管理機能に運転状態グループID払出要求を依頼
                    context.put(AbstractEquipStatManageBO.PARAM_KEY, opeIdReqBO);
                    EquipStatManageDistrbBC equipStatManageDistrbBC = new EquipStatManageDistrbBC(context);
                    equipStatManageDistrbBC.action();

                    // 運転状態管理機能から運転状態グループID払出応答を受信
                    OpeStatGroupIdExpenReplyBO opeIdReplyBO = null;
                    opeIdReplyBO = (OpeStatGroupIdExpenReplyBO) context.get(OpeStatGroupIdExpenReplyBO.PARAM_KEY);
                    OpeChgUtil.writeDebugLog(MHH, "運転状態グループID払出応答電文: " + opeIdReplyBO.toString());

                    if (opeIdReplyBO.getProcResult() == OpeStatGroupIdExpenReplyBO.PROCRESULT_NORMAL) {
                        // 運転状態情報作成
                        OpeStatInfoReqBO opeReqBO = new OpeStatInfoReqBO(opeIdReplyBO);
                        opeReqBO.setSenderFunctionId(FunctionIdConstants.BATT_MEAS_ID);
                        opeReqBO.setSenderFunctionName(FUNCTION_NAME);
                        opeReqBO.setUntngId(opeIdReplyBO.getUntngId());
                        opeReqBO.setSotiId(equip.getSotiId());
                        sendList.add(opeReqBO);
                        ++equipCount;
                    } else if (opeIdReplyBO.getProcResult() == OpeStatGroupIdExpenReplyBO.PROCRESULT_DEMANDING) {
                        // 既に要求中の設備も処理数としてカウント
                        ++equipCount;
                    }
                } else {
                    // タイマ登録処理へ次設備の運転状態情報要求を永続化可能として登録する
                    BattMeasInfoGetNextEquipReqBO timeoutBO = new BattMeasInfoGetNextEquipReqBO();
                    timeoutBO.setOpcSbtCd(opc);
                    timeoutBO.setIpAddress(ipAddress);
                    timeoutBO.setSotiId(equip.getSotiId());
                    AbstractSchedulerTask schedulerTask =
                        new BusinessComponentRunner(new BattMeasInfoGetNextEquipReqAcceptBT(), timeoutBO);
                    schedulerTask.setPersistable(true);
                    GregorianCalendar time = (GregorianCalendar)new GregorianCalendar().clone();
                    int interval = MultipurpCodeManager.getTimerProperty(
                            conn, MultipurpCodeManager.OPERAION_SCHEDULE_INTERVAL,
                            OPEGET_PROP, MultipurpCodeManager.CODE_PROP1, DEFAULT_OPEGET_INTERVAL);
                    time.add(GregorianCalendar.SECOND, (equip.getNo() - 1) * NEXTREQ_INTERVAL * interval);
                    IScheduleIterator scheduler = new SpecificTimeScheduleIterator(time.getTime());
                    scheduler.setAdjustabilityOfCurrentTime(false);
                    String nextTaskId = timer.schedule(reqBO.getOpcSbtCd(), schedulerTask, scheduler, conn);
                    taskList.add(nextTaskId);
                    ++equipCount;
                }
                if (equipCount >= procMaxEquip) {
                    // 最大処理数に到達
                    break;
                }
            }
            // 登録済みタスクリスト
            context.put(OpeChgUtil.BATTREQ_NEXTTASK, taskList);

            // 送信電文リストを格納
            if (!sendList.isEmpty()) {
                context.put(OpeChgUtil.BATT_SENDLIST_KEY, sendList);
                OpeChgUtil.writeDebugLog(MHH, "運転状態情報要求リスト: " + sendList.toString());
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 汎用コードマスタから次設備のコードを取得します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param codeProp コード値
     * @param defCode 取得できなかった場合の値
     * @return 取得したコード
     * @throws SQLException DBアクセスエラー
     */
    private int getNextEquipCode(DBConnection conn, String codeProp, int defCode) throws SQLException {
        String multCode = MultipurpCodeManager.getMultipurpCode(conn,
                MultipurpCodeManager.BATT_MEAS_INFO_MANAGE, codeProp, MultipurpCodeManager.CODE_PROP1);
        int code = multCode != null ? Integer.parseInt(multCode) : defCode;
        return code;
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
     * @throws SQLException DBアクセスエラーが発生した場合
     */
    private String schedulerInsert(DBConnection conn, String startTime, int opc, String ipAddress)
            throws SQLException {

        IScheduleIterator scheduler = DailyTaskScheduler.createZeroScheduleIterator(Integer.parseInt(startTime), 1);
        // 蓄電池計測情報取得開始要求
        BattMeasInfoGetStartReqBO startReqBO = new BattMeasInfoGetStartReqBO();
        startReqBO.setOpcSbtCd(opc);
        startReqBO.setBattStartTime(startTime);
        startReqBO.setIpAddress(ipAddress);
        OpeChgUtil.writeDebugLog(MHH, "蓄電池計測情報取得開始要求: " + startReqBO);
        AbstractSchedulerTask schedulerTask = new BusinessComponentRunner
                                              (new BattMeasInfoGetReqAcceptBT(), startReqBO);
        // タスクを永続化
        schedulerTask.setPersistable(true);
        // タイマ管理機能へタスクを登録
        TimerService timer = TimerService.getInstance();
        return timer.schedule(startReqBO.getOpcSbtCd(), schedulerTask, scheduler, conn);
    }

    /**
     * <p>[概 要] 定期起動タイマ管理を更新します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param taskId タスクID
     * @param opc 東西OPC識別CD
     * @throws SQLException DBアクセスエラーが発生した場合
     */
    private void updateTeikiTimer(DBConnection conn, String taskId, int opc) throws SQLException {
        WhereClause where = new WhereClause();
        where.stringColumn("A_KINOU_CD").equal(FunctionIdConstants.BATT_MEAS_ID);
        where.stringColumn("A_MULTCODE_ID").equal(MultipurpCodeManager.BATT_MEAS_INFO_GET_SCHEDULE);
        where.intColumn("A_CODE_PROP").equal(opc);

        UpdateClause upd = new UpdateClause();
        upd.stringColumn("A_TASK_ID").setValue(taskId);
        // STEP3-1仕様変更対応 追加開始(Mantis0000385)
        upd.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        upd.stringColumn("A_REC_UPDATE_ID").setValue(FunctionIdConstants.BATT_MEAS_ID);
        // STEP3-1仕様変更対応 追加終了(Mantis0000385)

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PGNAME));

        SimpleSQLExecuter.updateWait(conn, "E_TEIKI_TIMER", upd, where, hint);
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
     * <p>[概 要] 実行機能名を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

}
/*
 * $Log: BattMeasInfoGetReqAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
