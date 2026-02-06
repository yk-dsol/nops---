package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.losttestinfoget;

import java.sql.SQLException;
// CWK2-0109MA 追加開始
import java.sql.Timestamp;
import java.util.GregorianCalendar;
// CWK2-0109MA 追加終了
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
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
// CWK2-0020FC2 削除開始
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
// CWK2-0020FC2 削除終了
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AbstractEquipStatManageBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdDeleteReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdDeleteReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdExpenReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdExpenReqBO;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.opestatinfochg.opestatinfochg.OpeStatInfoReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 劣化試験情報取得要求受付処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/20 CWK2-0082 SI4 対応。
 *            2006/04/27 CWK2-0011 SP 対応。
 *            2006/08/10 CWK2-0020 FC2 対応。
 *            2006/08/15 CWK2-0109 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/03/20 山中 泉 CWK2-0082 SI4 バグ修正
 * @author 2006/04/27 野崎 啓史 CWK2-0011 SP 故障対応
 * @author 2006/08/10 野崎 啓史 CWK2-0020 FC2 対応
 * @author 2006/08/15 野崎 啓史 CWK2-0109 MA 故障対応
 */
public final class LostTestInfoGetReqAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LostTestInfoGetReqAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行処理名です。
     */
    private static final String FUNCTION_NAME = "劣化試験情報取得要求受付処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0503";

    /**
     * 画面IDです。
     */
    private static final String GAMEN_ID = "C050300000000";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(LostTestInfoGetReqAcceptBC.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 劣化試験情報取得機能のエラーメッセージIDです。
     */
    private static final String ERR_LOST = "LC07001";

    /**
     * タイマ起動間隔(5分)です。
     */
    private static final ITimeSpan TIME_SPAN = new SimpleTimeSpan(0, 0, 5, 0);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public LostTestInfoGetReqAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public LostTestInfoGetReqAcceptBC(BusinessComponentContext context) {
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
        // 劣化試験情報取得開始要求電文受信
        LostTestInfoGetStartReqBO reqBo = (LostTestInfoGetStartReqBO) context
                        .get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("劣化試験情報取得開始要求電文：" + reqBo.toString());
        }
        try {
            // DBコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // 激甚状態を取得
            int gekijin = OpcStateManager.getGekijinFlg(conn, reqBo.getOpcSbtCd());
            if (MHH.isDebug()) {
                MHH.debug("激甚状態 [" + gekijin + "]");
            }
            // 激甚状態が「切り替え・引渡し中」もしくは、「切り戻し・引き取り中」の場合
            if ((gekijin == GekijinFlgConstants.CHANGE_DELIVERY)
                            || (gekijin == GekijinFlgConstants.RETURN_RECEIPT)) {
                // 劣化試験情報取得開始再要求
                scheduleInsert(conn, reqBo);
                // 処理を終了
                return;
            }

            // 劣化対象監視装置情報判定を取得する。
            LostTargetMonitorEquipInfoJudgeGetBO lostTargetBo = new LostTargetMonitorEquipInfoJudgeGetBO();
            // CWK2-0109MA 追加開始
            int lostStartTime = reqBo.getLostStartTime();
            // 現在日時を取得
            GregorianCalendar current = new GregorianCalendar();
            // 開始日時の設定
            GregorianCalendar startTime = (GregorianCalendar) current.clone();
            startTime.set(GregorianCalendar.HOUR_OF_DAY, lostStartTime / 100);
            startTime.set(GregorianCalendar.MINUTE, lostStartTime % 100);
            startTime.set(GregorianCalendar.SECOND, 0);
            if (current.get(GregorianCalendar.HOUR_OF_DAY) * 100 + current.get(GregorianCalendar.MINUTE)
                    < lostStartTime) {
                startTime.add(GregorianCalendar.DATE, -1);
            }
            lostTargetBo.setLostStartTime(new Timestamp(startTime.getTimeInMillis()));
            // CWK2-0109MA 追加終了
            LostTargetMonitorEquipInfoJudgeGetDAO lostTargetDao = new LostTargetMonitorEquipInfoJudgeGetDAO(
                            reqBo.getUserId());
            Iterator lostTargetIt = lostTargetDao.select(conn, lostTargetBo).iterator();
            // 運転状態情報要求電文の編集内容をLISTで取得
            List untngIdList = new ArrayList(); // 運転状態グループIDを格納するList
            List sotiIdList = new ArrayList(); // 監視装置IDを格納するList
            OpeStatGroupIdExpenReplyBO opeIdExpenReplyBO = null; // 運転状態グループID払出応答電文

            // CWK2-0081 SI4 修正行
            // 一件目の監視装置の場合はtrue,それ以外はfalse
            boolean firstFlg = true;

            while (lostTargetIt.hasNext()) {
                LostTargetMonitorEquipInfoJudgeGetBO lostTargetRow = (LostTargetMonitorEquipInfoJudgeGetBO) lostTargetIt
                                .next();
                // 運転状態グループID払出要求を作成
                OpeStatGroupIdExpenReqBO opeIdExpenReqBO = idExpen(reqBo, lostTargetRow,
                                reqBo.getIpAddress());
                // CWK2-0082 SI4 修正開始
                if (firstFlg) {
                    opeIdExpenReqBO.setLockFlg(true);
                    firstFlg = false;
                } else {
                    opeIdExpenReqBO.setLockFlg(false);
                }
                // CWK2-0082 SI4 修正終了

                // CWK2-0011SP 追加開始
                opeIdExpenReqBO.setLimitCheckFlg(false);
                // CWK2-0011SP 追加終了
                if (MHH.isDebug()) {
                    MHH.debug("運転状態グループID払出要求電文：" + opeIdExpenReqBO.toString());
                }
                // 設備状態管理振分処理に運転状態グループID払出要求をセット
                context.put(AbstractEquipStatManageBO.PARAM_KEY, opeIdExpenReqBO);
                EquipStatManageDistrbBC equipStatManageDistrbBC = new EquipStatManageDistrbBC(
                                context);
                equipStatManageDistrbBC.action();
                // 運転状態取得要求管理処理から運転状態グループID払出応答を受信
                opeIdExpenReplyBO = (OpeStatGroupIdExpenReplyBO) context
                                .get(OpeStatGroupIdExpenReplyBO.PARAM_KEY);
                if (MHH.isDebug()) {
                    MHH.debug("運転状態グループID払出応答電文：" + opeIdExpenReplyBO.toString());
                }
                // 運転状態グループID払出応答・処理結果が"正常"の場合
                if (opeIdExpenReplyBO.getProcResult() == OpeStatGroupIdExpenReplyBO.PROCRESULT_NORMAL) {
                    // 運転状態グループIDをListに格納
                    untngIdList.add(Long.toString(opeIdExpenReplyBO.getUntngId()));
                    sotiIdList.add(lostTargetRow.getSotiId());
                } else {
                    //処理結果が"正常"以外の場合
                    if (opeIdExpenReplyBO.getProcResult() == OpeStatGroupIdExpenReplyBO.PROCRESULT_DEMANDING) {
                        // 処理結果が"既に要求中"の場合
                        // 運転状態グループID削除要求
                        OpeStatGroupIdDeleteReqBO opeReqBO = new OpeStatGroupIdDeleteReqBO();
                        opeReqBO.setOpcSbtCd(reqBo.getOpcSbtCd());
                        opeReqBO.setMessageId(null);
                        opeReqBO.setSenderFunctionId(FUNCTION_ID);
                        opeReqBO.setSenderFunctionName(FUNCTION_NAME);
                        opeReqBO.setYoukyuSbt(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
                        opeReqBO.setProcSbt(AbstractEquipStatManageBO.PROCSBT_DELETE);
                        opeReqBO.setGamenId(GAMEN_ID);
                        opeReqBO.setUntngId(opeIdExpenReplyBO.getUntngId());
                        opeReqBO.setYoukyukId(opeIdExpenReplyBO.getYoukyukId());
                        if (MHH.isDebug()) {
                            MHH.debug("運転状態グループID削除要求：" + opeReqBO.toString());
                        }
                        context.put(AbstractEquipStatManageBO.PARAM_KEY, opeReqBO);
                        EquipStatManageDistrbBC delBC = new EquipStatManageDistrbBC(context);
                        delBC.action();
                        OpeStatGroupIdDeleteReplyBO opeReplyBO = (OpeStatGroupIdDeleteReplyBO)
                                             context.get(OpeStatGroupIdDeleteReplyBO.PARAM_KEY);
                        if (MHH.isDebug()) {
                            MHH.debug("運転状態グループID削除応答：" + opeReplyBO.toString());
                        }
                    }
                    // エラーログを出力
                    writeUnitErrorLog(opeIdExpenReqBO, opeIdExpenReplyBO.getProcResult());
                }
            }
            if (untngIdList.size() == 0) {
                // 運転状態グループIDListが未設定の場合
                MHH.debug("運転状態情報要求送信情報なし");
                return;
            }

            // 運転状態情報要求送信情報格納クラス編集
            LostOpeStatInfoReqSendBO sendBo = new LostOpeStatInfoReqSendBO(opeIdExpenReplyBO);
            sendBo.setUntngIdList(untngIdList);
            sendBo.setSotiIdList(sotiIdList);
            context.put(LostOpeStatInfoReqSendBO.PARAM_KEY, sendBo);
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
     * @param reqBO ユニット集計開始要求電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void scheduleInsert(DBConnection conn, LostTestInfoGetStartReqBO reqBO)
                    throws SQLException {
        // 現在時刻から5分後に起動するスケジューラを取得
        IScheduleIterator scheduler = new DelayScheduleIterator(TIME_SPAN);
        AbstractSchedulerTask schedulerTask = new BusinessComponentRunner(
                        new LostTestInfoGetReqAcceptBT(), reqBO);
        // タスクを永続化
        schedulerTask.setPersistable(true);
        // タイマ管理機能へタスクを登録
        TimerService timer = TimerService.getInstance();
        String taskId = null;
        taskId = timer.schedule(reqBO.getOpcSbtCd(), schedulerTask, scheduler, conn);
        if (MHH.isDebug()) {
            MHH.debug("タスクID：" + taskId);
        }
    }

    /**
     * <p>[概 要] 運転状態グループID払出要求電文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param lostStartReqBO 劣化試験情報取得開始要求電文
     * @param lostTargetRow 劣化対象監視装置情報判定
     * @param mineIP 自サーバのIPアドレス
     * @return 運転状態グループID払出要求
     */
    private OpeStatGroupIdExpenReqBO idExpen(LostTestInfoGetStartReqBO lostStartReqBO,
                    LostTargetMonitorEquipInfoJudgeGetBO lostTargetRow, String mineIP) {
        OpeStatGroupIdExpenReqBO opeIdExpenReqBO = new OpeStatGroupIdExpenReqBO();
        opeIdExpenReqBO.setOpcSbtCd(lostStartReqBO.getOpcSbtCd());
        opeIdExpenReqBO.setSenderFunctionId(FUNCTION_ID);
        opeIdExpenReqBO.setSenderFunctionName(FUNCTION_NAME);
        opeIdExpenReqBO.setSenderIpAddress(mineIP);
        opeIdExpenReqBO.setYoukyuSbt(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        opeIdExpenReqBO.setProcSbt(AbstractEquipStatManageBO.PROCSBT_ENTRY);
        opeIdExpenReqBO.setGamenId(GAMEN_ID);
        opeIdExpenReqBO.setSessionId(null);
        opeIdExpenReqBO.setHwebFlg(HWebFlgConstants.FLAG_OFF);
        opeIdExpenReqBO.setShoriNo(lostTargetRow.getShoriNo());
        opeIdExpenReqBO.setSotiId(lostTargetRow.getSotiId());
        opeIdExpenReqBO.setYokyupId(NullValueConstants.LONG_NULL);
        return opeIdExpenReqBO;
    }

    /**
     * <p>[概 要] 運転状態情報要求電文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param lostTargetRow 劣化対象監視装置情報判定
     * @param opeIdExpenReplyBO 運転状態グループID払出要求
     * @return 運転状態情報要求
     */
    private OpeStatInfoReqBO opeStatInfoReqEdit(
                    LostTargetMonitorEquipInfoJudgeGetBO lostTargetRow,
                    OpeStatGroupIdExpenReplyBO opeIdExpenReplyBO) {
        OpeStatInfoReqBO opeStatInfoReqBO = new OpeStatInfoReqBO();
        opeStatInfoReqBO.setOpcSbtCd(opeIdExpenReplyBO.getOpcSbtCd());
        opeStatInfoReqBO.setSenderFunctionId(FUNCTION_ID);
        opeStatInfoReqBO.setSenderFunctionName(FUNCTION_NAME);
        opeStatInfoReqBO.setSotiId(lostTargetRow.getSotiId());
        opeStatInfoReqBO.setUntngId(opeIdExpenReplyBO.getUntngId());
        return opeStatInfoReqBO;
    }

    /**
     * <p>[概 要] 劣化試験情報取得機能のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opeIdExpenReqBO 運転状態グループID払出要求
     * @param procResult 処理結果
     */
    private void writeUnitErrorLog(OpeStatGroupIdExpenReqBO opeIdExpenReqBO,
                    int procResult) {
        // CWK2-0020FC2 修正開始
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        InformationLogHelper logHelper = new InformationLogHelper();
        // CWK2-0020FC2 修正終了
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(opeIdExpenReqBO.getUserId());
        logHelper.setMessageId(ERR_LOST);
        logHelper.setMessageValues(new Object[]
            {opeIdExpenReqBO, new Integer(procResult)});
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
 * $Log: LostTestInfoGetReqAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */