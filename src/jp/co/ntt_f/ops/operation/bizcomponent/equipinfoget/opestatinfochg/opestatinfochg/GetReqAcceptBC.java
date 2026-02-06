package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.timer.AbstractTimeoutMessage;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.DelayScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.ITimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.ExClFlgConstants;
import jp.co.ntt_f.ops.common.constants.GamenIdConstants;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KekkaConstants;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MediationServerResolver;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.node.OpeStatReqInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.SerialChNo;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.UntngId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
//v3_1-437 追加行
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common.OpeChgUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 取得依頼受付処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 取得依頼受付処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/01/19 CWK2-0203 PT 対応。</p>
 * <p>[履 歴] 2006/03/10 CWK2-0030 SI3 対応。</p>
 * <p>[履 歴] 2006/05/11 CWK2-0115 FC 対応。</p>
 * <p>[履 歴] 2006/06/07 CWK2-0011 PT2 対応。</p>
 * <p>[履 歴] 2006/07/18 CWK2-0025 PT3 対応。</p>
 * <p>[履 歴] 2006/09/07 CWK2-0153 MA 対応。</p>
 * <p>[履 歴] 2006/09/19 CWK2-0111 FC2 対応。</p>
 * <p>[履 歴] 2006/10/05 CWK2-0146 FC2 対応。</p>
 * <p>[履 歴] 2007/11/16 v3_1-437 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉 初版
 * @author 2006/03/10 藤本 薫 CWK2-0030 SI3 バグ修正
 * @author 2006/05/11 野崎 啓史 CWK2-0115 FC 故障対応
 * @author 2006/06/07 野崎 啓史 CWK2-0011 PT2 故障対応
 * @author 2006/07/18 野崎 啓史 CWK2-0025 PT3 故障対応
 * @author 2006/09/07 野崎 啓史 CWK2-0153 MA 故障対応
 * @author 2006/09/19 野崎 啓史 CWK2-0111 FC2 故障対応
 * @author 2006/10/05 野崎 啓史 CWK2-0146 FC2 故障対応
 * @author 2007/11/16 野崎 啓史 v3_1-437 変更
 */
public class GetReqAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetReqAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行処理名です。
     */
    private static final String FUNCTION_NAME = "取得依頼受付処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0501";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(GetReqAcceptBC.class);

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "GetReqAcceptBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PGNAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PGNAME);

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * タイマ起動間隔(5分)です。
     */
    private static final ITimeSpan TIME_SPAN = new SimpleTimeSpan(0, 0, 5, 0);

    /**
     * DB検索結果なしのメッセージIDです。
     */
    private static final String ERR_DB = "LZ00108";

    /**
     * 通信異常発生時のメッセージ ID です。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * 通信サーバのIPアドレスが取得できなかった場合のメッセージ ID です。
     */
    private static final String NO_MEDIATIONSERVERIP = "LZ00122";

    /**
     * 運転状態スケジュール実行間隔コード：実行間隔のコード値です。
     */
    private static final String CODE_PROP_EXEC_INTERVAL = "0";

    /**
     * 運転状態スケジュール実行間隔コード：実行間隔のデフォルト値です。
     */
    private static final int DEFAULT_EXEC_INTERVAL = 60;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GetReqAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GetReqAcceptBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        AbstractTimeoutMessage req = (AbstractTimeoutMessage) context
                        .get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 取得依頼受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 取得依頼受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 取得依頼受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // タイマ開始要求電文受信
        TimerStartReqBO recvBo = (TimerStartReqBO) context
                        .get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        // タイムアウト通知受信時間を取得
        Timestamp recvDate = new Timestamp(System.currentTimeMillis());
        if (MHH.isDebug()) {
            MHH.debug("タイムアウト通知受信時間：" + recvDate);
        }

        try {
            // DBコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // 激甚状態を取得
            int gekijin = OpcStateManager.getGekijinFlg(conn, recvBo.getOpcSbtCd());
            if (MHH.isDebug()) {
                MHH.debug("激甚状態 [" + gekijin + "]");
            }
            // 激甚状態が「切り替え・引渡し中」もしくは、「切り戻し・引き取り中」の場合
            if ((gekijin == GekijinFlgConstants.CHANGE_DELIVERY)
                            || (gekijin == GekijinFlgConstants.CHANGE_RECEIPT)) {
                // タイマ開始再要求編集
                String taskId = scheduleInsert(conn, recvBo);
                // 運転状態グループ更新
                // 取得したタスクIDを運転状態グループへ設定
                untengroupUpd(conn, recvBo.getUntngId(), taskId);
                // 処理を終了
                return;
            }
            // 監視装置ID取得
            Iterator it = sotiIdGet(conn, recvBo.getCurrentTaskId());
            String sotiId;
            String shoriNo;
            long untngId;

            if (it.hasNext()) {
                untngId = recvBo.getUntngId();
                HashMap data = (HashMap) it.next();
                sotiId = data.get("A_SOTI_ID").toString();
                shoriNo = data.get("A_SHORI_NO").toString();
            } else {

                // 対象レコードが存在しない場合
                // 運転状態グループID取得
                Iterator opeIdIt = getOpeStatGroupId(conn, recvBo);
                if (!opeIdIt.hasNext()) {
                    // 処理を終了する。
                    return;
                }
                OpeStatGroupIdGetBO row = (OpeStatGroupIdGetBO) opeIdIt.next();
                untngId = row.getUntngId();
                sotiId = row.getSotiId();
                shoriNo = row.getShoriNo();

                // スケジュール管理タスクIDに設定がある場合
                if (row.getScheTaskId() != null) {

                    // タイマ管理機能へタスク存在チェック依頼を行う
                    TimerService timer = TimerService.getInstance();
                    boolean check = timer.contains(row.getScheTaskId());

                    // タスクが存在する場合
                    if (check) {
                        // 処理を終了する
                        return;
                    }
                }
            }

            // 監視装置情報取得
            MonitorEquipInfoGetBO paramBo = new MonitorEquipInfoGetBO();
            paramBo.setSotiId(sotiId);
            MonitorEquipInfoGetDAO dao = new MonitorEquipInfoGetDAO(recvBo.getUserId());
            Iterator monitorIt = dao.select(conn, paramBo).iterator();
            if (!monitorIt.hasNext()) {
                // 監視装置情報取得結果が該当データなしの場合はログ(LZ00108)
                writeDBErrorLog(recvBo, "E_SOTI, E_XFER", "A_SOTI_ID = "
                                + sotiId
                                + ", A_GENYOU_FLG = "
                                + GenyouFlgConstants.FLAG_ON);
                // 処理を終了する。
                return;
            }

            // 監視装置情報取得結果
            MonitorEquipInfoGetBO row = (MonitorEquipInfoGetBO) monitorIt.next();

            if (row.getExclFlg() == ExClFlgConstants.FLAG_ON && isDiCaused(conn, sotiId)) {

                // 汎用コードマスタより運転状態スケジュール実行間隔時間（秒）を取得
                int actInterval = MultipurpCodeManager.getTimerProperty
                        (conn, MultipurpCodeManager.OPERAION_SCHEDULE_INTERVAL,
                        CODE_PROP_EXEC_INTERVAL, MultipurpCodeManager.CODE_PROP1, DEFAULT_EXEC_INTERVAL);
                // 運転状態グループ設定
                OpeStatGroupIdGetBO groupId = new OpeStatGroupIdGetBO();
                groupId.setSotiId(sotiId);
                groupId.setUntngId(untngId);
                // タイマ開始要求編集
                String taskId = scdulTiemrStartReq(conn, recvBo.getOpcSbtCd(), groupId, actInterval);
                // 取得したタスクIDを運転状態グループへ設定
                untengroupUpd(conn, untngId, taskId);

                // 処理を終了する。
                return;
            }

            // 運転状態要求情報編集
            OpeStatReqInfoBO sendBo = sendBoEdit(row, recvBo.getOpcSbtCd(), sotiId, shoriNo, untngId);

            // 通信SVのIPアドレス
            String ipAddress = null;

            try {
                // センタ接続装置より通信サーバを特定
                ipAddress = MediationServerResolver.resolveByCenterDivId
                            (conn, row.getCenterDivId(), PathFlgConstants.CONNECT);

                if (MHH.isDebug()) {
                    MHH.debug("通信サーバのIPアドレス：" + ipAddress);
                }

                if (ipAddress == null) {
                    // IPアドレスが取得できなかった場合
                    // 送信異常処理へ
                    throw new ComwareEisConnectionException();
                }

                // 運転状態情報取得機能に運転状態要求情報電文を送信
                sendMessage(ipAddress, sendBo);

                // 要求管理更新
                reqManageUpdt(conn, untngId);

            } catch (ComwareEisConnectionException e) {
                // 送信異常の場合
                // 旧の運転状態を削除
                deleteOldOpeStat(conn, untngId);
                // 運転状態異常登録
                OpeStatTrblEntryBO entryBo = new OpeStatTrblEntryBO();
                entryBo.setSotiId(sotiId);
                entryBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
                entryBo.setReUaNo(0);
                entryBo.setKekka(KekkaConstants.ERROR);
                entryBo.setKizokuFlg(KizokuFlgConstants.FLAG_OFF);
                entryBo.setUntngId(untngId);
                entryBo.setRecUpdateId(FUNCTION_ID);
                if (ipAddress == null) {
                    // IPアドレスが取得できなかった場合
                    entryBo.setErrorCd(ErrorCdConstants.MURE_COMM_ERROR);
                } else {
                    entryBo.setErrorCd(ErrorCdConstants.SERVER_RES_NONE);
                }

                OpeStatTrblEntryDAO entryDao = new OpeStatTrblEntryDAO(recvBo.getUserId());
                entryDao.insert(conn, entryBo);

                if (ipAddress == null) {
                    writeLogNoMediationServerIp(recvBo.getUserId(), row.getCenterDivId());
                } else {
                    // 致命的エラーログ出力(LZ00102)
                    writeFatalLogComm(FUNCTION_NAME, recvBo.getUserId(), e);
                }

                // v3_1-437 追加開始
                // ユニット、劣化試験、蓄電池計測情報取得チェック
                String reqGamenId = OpeChgUtil.getReqGamenId(conn, untngId);
                if (GamenIdConstants.UNIT_GAMEN.equals(reqGamenId)
                        || GamenIdConstants.LOST_GAMEN.equals(reqGamenId)) {
                    // ユニット集計、劣化試験からの要求の場合
                    // 処理を終了する。
                    return;
                }
                if (GamenIdConstants.BATT_GAMEN.equals(reqGamenId)) {
                    // 蓄電池計測情報取得からの要求の場合
                    if (OpeChgUtil.delReqManage(context, conn, untngId, reqGamenId, MHH)) {
                        // 蓄電池計測情報記録削除
                        // 蓄電池計測情報索引削除
                        OpeChgUtil.delCollecting(conn, sotiId, FUNCTION_NAME, recvBo.getUserId(), MHH);
                    }
                    // 処理を終了する。
                    return;
                }
                // v3_1-437 追加終了

                // 汎用コードマスタより運転状態スケジュール実行間隔時間（秒）を取得
                int actInterval = MultipurpCodeManager.getTimerProperty
                        (conn, MultipurpCodeManager.OPERAION_SCHEDULE_INTERVAL,
                        CODE_PROP_EXEC_INTERVAL, MultipurpCodeManager.CODE_PROP1, DEFAULT_EXEC_INTERVAL);
                // 次回起動対象のスケジュールを取得
                // 運転状態グループID取得
                Iterator opeStatGroupIdIt = getOpeStatGroupId(conn, recvBo);
                if (!opeStatGroupIdIt.hasNext()) {
                    // 処理を終了する。
                    return;
                }
                // 運転状態グループID取得結果
                OpeStatGroupIdGetBO groupIdGetRow = (OpeStatGroupIdGetBO)opeStatGroupIdIt.next();
                // タイマ開始要求編集
                String taskId = scdulTiemrStartReq(conn, recvBo.getOpcSbtCd(), groupIdGetRow, actInterval);
                // 取得したタスクIDを運転状態グループへ設定
                untengroupUpd(conn, groupIdGetRow.getUntngId(), taskId);
                return;
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] タイマ管理機能へユニット集計開始要求を登録します。</p>
     * <p>[詳 細] 再スケジュールです。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBo タイマ開始要求電文
     * @return taskId タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String scheduleInsert(DBConnection conn, TimerStartReqBO recvBo)
                    throws SQLException {
        // 現在時刻から5分後に起動するスケジューラを取得
        IScheduleIterator scheduler = new DelayScheduleIterator(TIME_SPAN);
        AbstractSchedulerTask schedulerTask = new BusinessComponentRunner(
                        new GetReqAcceptBT(), recvBo);
        // タスクを永続化
        schedulerTask.setPersistable(true);
        // タイマ管理機能へタスクを登録
        TimerService timer = TimerService.getInstance();
        String taskId = timer.schedule(recvBo.getOpcSbtCd(), schedulerTask, scheduler,
                        conn);
        if (MHH.isDebug()) {
            MHH.debug("タスクID：" + taskId);
        }
        return taskId;
    }

    /**
     * <p>[概 要] タイマ開始要求をスケジュールします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param opcSbtCd 東西OPC識別CD
     * @param groupIdGetRow 運転状態グループID取得結果
     * @param actInterval 運転状態スケジュール実行間隔時間(秒)
     * @return タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String scdulTiemrStartReq(DBConnection conn, int opcSbtCd,
                    OpeStatGroupIdGetBO groupIdGetRow, int actInterval) throws SQLException {

        // 運転状態取得の定間隔スケジュール
        ITimeSpan span = new SimpleTimeSpan(0, 0, 0, actInterval);
        // タイマ開始要求のスケジューラ
        IScheduleIterator scheduler = new DelayScheduleIterator(span);
        TimerStartReqBO timerBo = new TimerStartReqBO();
        timerBo.setOpcSbtCd(opcSbtCd);
        timerBo.setUntngId(groupIdGetRow.getUntngId());
        timerBo.setSotiId(groupIdGetRow.getSotiId());
        AbstractSchedulerTask schedulerTask = new BusinessComponentRunner(new GetReqAcceptBT(), timerBo);
        //タスクを永続化
        schedulerTask.setPersistable(true);
        // タイマ管理機能へタスクを登録
        TimerService timer = TimerService.getInstance();
        String taskId = timer.schedule(opcSbtCd, schedulerTask, scheduler, conn);
        if (MHH.isDebug()) {
            MHH.debug("タスクID：" + taskId);
        }
        return taskId;
    }

    /**
     * <p>[概 要] 運転状態グループを更新します。</p>
     * <p>[詳 細] スケジュール管理タスクIDを更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param untngId 運転状態グループID
     * @param taskId タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void untengroupUpd(DBConnection conn, long untngId, String taskId) throws SQLException {
        // 運転状態更新
        WhereClause where = new WhereClause();
        UpdateClause updateClause = new UpdateClause();
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.setComment(HINT_UPD);
        // 更新値
        updateClause.stringColumn("A_SCHE_TASK_ID").setValue(taskId);
        updateClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updateClause.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        // 更新条件
        where.longColumn("A_UNTNG_ID").equal(untngId);
        // 処理実行
        SimpleSQLExecuter.update(conn, "E_UNTENGROUP", updateClause, where,
                        hintClauseUpd, true);
    }

    /**
     * <p>[概 要] 監視装置ID取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param taskId タスクID
     * @return 監視装置ID取得結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator sotiIdGet(DBConnection conn, String taskId)
                    throws SQLException {
        WhereClause where = new WhereClause();
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_SOTI_ID");
        selClause.column("A_SHORI_NO");
        // 検索条件
        where.stringColumn("A_SCHE_TASK_ID").equal(taskId);
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_UNTENGROUP", selClause, where,
                        hintClauseSel).iterator();
        return it;
    }

    /**
     * <p>[概 要] 運転状態要求情報電文を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 監視装置情報取得結果
     * @param opcSbtCd 東西OPC識別CD
     * @param sotiId 監視装置ID
     * @param shoriNo 処理番号
     * @param untngId 運転状態グループID
     * @return 運転状態要求情報電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private OpeStatReqInfoBO sendBoEdit(MonitorEquipInfoGetBO row,
                    int opcSbtCd, String sotiId, String shoriNo, long untngId) throws SQLException {
        OpeStatReqInfoBO sendBo = new OpeStatReqInfoBO();
        sendBo.setOpcSbtCd(new OpcSbtCd(opcSbtCd));
        sendBo.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
        sendBo.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
        sendBo.setCenterDivId(new CenterDivId(row.getCenterDivId()));
        sendBo.setXferId(new XferId(row.getXferId()));
        sendBo.setXferuaNo(new XferuaNo((short) row.getXferuaNo()));
        sendBo.setShoriNo(new ShoriNo(shoriNo));
        sendBo.setSotiId(new SotiId(sotiId));
        sendBo.setSerialChNo(new SerialChNo((short) row.getSerialChNo()));
        sendBo.setUntngId(new UntngId(untngId));
        return sendBo;
    }

    /**
     * <p>[概 要] 要求管理テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param untngId 運転状態グループID
     * @throws SQLException DBエラー
     */
    private void reqManageUpdt(DBConnection conn, long untngId) throws SQLException {

        WhereClause where = new WhereClause();
        UpdateClause updClause = new UpdateClause();
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.setComment(HINT_UPD);
        // 更新条件
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        where.longColumn("A_UNTNG_ID").equal(untngId);
        // 更新内容
        updClause.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.MID);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        // 要求管理テーブル更新
        SimpleSQLExecuter.updateWait(conn, "E_REQUEST", updClause, where, hintClauseUpd);
    }

    /**
     * <p>[概 要] 運転状態グループIDを取得して取得結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBo タイマ開始要求
     * @return 運転状態グループID取得結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator getOpeStatGroupId(DBConnection conn, TimerStartReqBO recvBo) throws SQLException {

        OpeStatGroupIdGetBO paramBo = new OpeStatGroupIdGetBO();
        paramBo.setSotiId(recvBo.getSotiId());
        OpeStatGroupIdGetDAO dao = new OpeStatGroupIdGetDAO(recvBo.getUserId());
        Collection result = null;
        result = dao.select(conn, paramBo);
        Iterator it = result.iterator();
        return it;
    }

    /**
     * <p>[概 要] 旧の運転状態を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param untngId 運転状態グループID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteOldOpeStat(DBConnection conn, long untngId) throws SQLException {

        WhereClause where = new WhereClause();
        where.longColumn("A_UNTNG_ID").equal(untngId);
        where.timestampColumn("A_TIME").lessThanSysdate();

        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);

        SimpleSQLExecuter.delete(conn, "E_OPE", where, hint);

    }

    /**
     * <p>[概 要] DI発生中か判断します。</p>
     * <p>[詳 細] 発生中警報Enを検索し、DI発生中ならtrueを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0115FC 対応により追加。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @return 発生中は真
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isDiCaused(DBConnection conn, String sotiId) throws SQLException {

        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.intColumn("A_KEIHO_SIBT_CD").equal(KeihoSibtCdConstants.CHANGE_GROUND);
        where.intColumn("A_KEIHOUSBT_CD").equal(KeihouSbtCdConstants.DI);

        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        return SimpleSQLExecuter.selectCount(conn, "E_KEIHO", where, hint) > 0;
    }

    /**
     * <p>[概 要] DB検索結果がない場合のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param recvBo 運転状態情報要求
     * @param table テーブル名
     * @param key 検索キー
     */
    private void writeDBErrorLog(TimerStartReqBO recvBo, String table, String key) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(recvBo.getUserId());
        logHelper.setMessageId(ERR_DB);
        logHelper.setMessageValues(new Object[]
            {table, key});
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 通信エラー時の致命的エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param e 致命的エラーログの出力原因となった例外
     */
    private void writeFatalLogComm(String functionName, String userId,
                    ComwareEisConnectionException e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_COMMUNICATION);
        logHelper.setMessageValues(new Object[]
            {"配信･業務サーバ～通信サーバ"});
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 通信SVのIPが取得できなかった（null）場合の警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/10/04 CWK2-0146 FC2 対応により追加。</p>
     * @param userId ユーザID
     * @param centDivId センタ接続装置ID
     */
    static void writeLogNoMediationServerIp(String userId, String centDivId) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(NO_MEDIATIONSERVERIP);
        logHelper.setMessageValues(new Object[]{centDivId});
        logHelper.writeLog();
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
        AbstractTimeoutMessage req = (AbstractTimeoutMessage) context
                        .get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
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
 * $Log: GetReqAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */