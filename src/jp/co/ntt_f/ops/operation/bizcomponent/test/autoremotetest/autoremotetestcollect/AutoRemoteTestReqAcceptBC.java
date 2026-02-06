package jp.co.ntt_f.ops.operation.bizcomponent.test.autoremotetest.autoremotetestcollect;

import java.math.BigDecimal;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderIpAddress;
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
// CWK2-0110FC2 修正開始
//// CWK2-0027,0028FC2 削除行
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
// CWK2-0110FC2 修正終了
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.message.eis.node.AutoRemoteTestCollectReqBO;
import jp.co.ntt_f.ops.message.eis.node.items.AutoRemId;
import jp.co.ntt_f.ops.message.eis.node.items.SerialChNo;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AbstractEquipStatManageBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AutoRemoteTestScdulIdDeleteReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AutoRemoteTestScdulIdDeleteReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AutoRemoteTestScdulIdExpenReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AutoRemoteTestScdulIdExpenReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.sophia.operation.rmi.test.ISophiaAutoRemoteTestScdulRMI;
import jp.co.ntt_f.ops.sophia.operation.rmi.test.SophiaAutoRemoteTestScdulGetReplyBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.test.SophiaAutoRemoteTestScdulGetReplyGroupBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.test.SophiaAutoRemoteTestScdulGetReplyGroupListBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.test.SophiaAutoRemoteTestScdulGetReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 自動遠隔試験要求受付処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 自動遠隔試験要求受付処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/21 CWK2-0391 PT 対応。
 *            2006/03/17 CWK2-0080 SI4 対応。
 *            2006/08/07 CWK2-0088 MA 対応。
 *            2006/08/16 CWK2-0027 FC2, CWK2-0028 FC2 対応。
 *            2006/09/20 CWK2-0110 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/03/17 藤本 薫 CWK2-0080 SI4 バグ修正
 * @author 2006/08/07 野崎 啓史 CWK2-0088 MA 故障対応
 * @author 2006/08/16 野崎 啓史 CWK2-0027 FC2, CWK2-0028 FC2 故障対応
 * @author 2006/09/20 野崎 啓史 CWK2-0110 FC2 故障対応
 */
public class AutoRemoteTestReqAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestReqAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "自動遠隔試験要求受付処理";

    /**
     * 機能 ID です。
     */
    private static final String FUNCTION_ID = "E0201";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AutoRemoteTestReqAcceptBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AutoRemoteTestReqAcceptBC";

    /**
     * 自動遠隔試験開始際要求の遅延時間(300秒)です。
     */
    private static final ITimeSpan RETRY_DELAY = new SimpleTimeSpan(0, 0, 0, 300);

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 通信異常（接続異常）のメッセージ ID です。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * 自動遠隔試験収集機能のエラーメッセージ ID です。
     */
    private static final String ERR_AUTOREMOTETEST = "LE02001";

    /**
     * 設備管理システム・データベース異常のメッセージ ID です。
     */
    private static final String ERR_SOPHIA_DB = "LE02002";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoRemoteTestReqAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AutoRemoteTestReqAcceptBC(BusinessComponentContext context) {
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
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 自動遠隔試験要求受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 自動遠隔試験要求受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 自動遠隔試験要求受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 自動遠隔試験起動要求電文受信
        AutoRemoteTestStartReqBO startReqBO = (AutoRemoteTestStartReqBO) context
                        .get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("自動遠隔試験起動要求電文：" + startReqBO.toString());
        }
        try {
            // DB コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 激甚状態を取得
            int gekijinFlg = OpcStateManager.getGekijinFlg(conn, startReqBO.getOpcSbtCd());
            if (MHH.isDebug()) {
                MHH.debug("激甚状態：" + gekijinFlg);
            }
            if (gekijinFlg == GekijinFlgConstants.CHANGE_DELIVERY
                            || gekijinFlg == GekijinFlgConstants.RETURN_RECEIPT) {

                // 切り替え・引き渡し中、または切り戻し・引き取り中の場合

                // タイマ管理機能へタスクを登録
                scdulEntry(conn, new AutoRemoteTestReqAcceptBT(), startReqBO);

                if (MHH.isDebug()) {
                    MHH.debug("激甚状態：切り替え・引き渡し中、または切り戻し・引き取り中");
                }
                // 処理終了
                return;
            }

            // SOPHIA接続のリモートオブジェクト取得
            ISophiaAutoRemoteTestScdulRMI obj = (ISophiaAutoRemoteTestScdulRMI)
                    getRemoteObject(ISophiaAutoRemoteTestScdulRMI.SOPHIA_AUTOREMOTETEST_SCDUL_RMI);

            // ブロック支店CD取得
            SelectClause select = new SelectClause();
            select.column("A_SITEN_CD");
            WhereClause where = new WhereClause();
            where.intColumn("A_OPSSBT_CD").equal(startReqBO.getOpcSbtCd());
            where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
            HintClause hint = new HintClause();
            hint.setComment(DBUtil.createSelHintComment(PG_NAME));
            List list = (List)SimpleSQLExecuter.select(conn, "E_SITEN", select, where, hint);
            int[] sitenCd = new int[list.size()];
            for (int i = 0; i < list.size(); i++) {
                sitenCd[i]  = ((BigDecimal)((Map)list.get(i)).get("A_SITEN_CD")).intValue();
            }

            // SOPHIA接続の依頼電文(BO)
            SophiaAutoRemoteTestScdulGetReqBO sophiaReqBO = new SophiaAutoRemoteTestScdulGetReqBO();
            sophiaReqBO.setOpcSbtCd(startReqBO.getOpcSbtCd());
            sophiaReqBO.setKidoMdt(startReqBO.getStartTime());
            sophiaReqBO.setSitenCd(sitenCd);

            // SOPHIA接続の応答電文(BO)
            SophiaAutoRemoteTestScdulGetReplyBO sophiaReplyBO = null;
            try {
                if (MHH.isDebug()) {
                    MHH.debug("SOPHIA接続の依頼電文(BO)：" + sophiaReqBO.toString());
                }
                // リモートオブジェクトのメソッドの実行
                // 自動遠隔試験スケジュール取得
                sophiaReplyBO = (SophiaAutoRemoteTestScdulGetReplyBO) obj.getData(sophiaReqBO);
                if (MHH.isDebug()) {
                    MHH.debug("SOPHIA接続の応答電文(BO)：" + sophiaReplyBO.toString());
                }

            } catch (RemoteException e2) {
                // 致命的エラーログ出力
                // SOPHIAサーバとの接続異常
                writeFatalLogComm(FUNCTION_NAME,
                                startReqBO.getUserId(),
                                new String[] {"配信・業務サーバ～設備管理システム"},
                                e2);
                throw new EscapeBusinessComponentException();
            }
            //リモート側でエラーの場合
            if (sophiaReplyBO.isProcessResultError()) {
                // 致命的エラーログ出力
                // SOPHIAサーバ・DB異常
                writeSophiaDBErrorLog(FUNCTION_NAME, startReqBO.getUserId());

                throw new EscapeBusinessComponentException();
            }

            SophiaAutoRemoteTestScdulGetReplyGroupListBO groupList = sophiaReplyBO.getGroupList();

            // CWK2-0088MA 削除開始
            //if (sophiaReplyBO.getGroupList().size() > 0) {
            //    hint.clear();
            //    hint.setAccessPath("INDEX(E_REQUEST E_REQUEST_N6)");
            //    hint.setComment(DBUtil.createDelHintComment(PG_NAME));
            //}
            // CWK2-0088MA 削除終了

            // 送信電文のリスト
            List sendList = new ArrayList();

            for (int i = 0; i < sophiaReplyBO.getGroupList().size(); i++) {

                SophiaAutoRemoteTestScdulGetReplyGroupBO group
                                 = (SophiaAutoRemoteTestScdulGetReplyGroupBO)groupList.get(i);

                // CWK2-0088MA 削除開始
                //// 前回試験の要求管理を削除
                //where.clear();
                //where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);
                //where.stringColumn("A_SOTI_ID").equal(group.getSotiId());
                //SimpleSQLExecuter.delete(conn, "E_REQUEST", where, hint);
                // CWK2-0088MA 削除終了

                // 自動遠隔試験スケジュールＩＤ払い出し要求を編集する
                AutoRemoteTestScdulIdExpenReqBO scdulIdExpenReqBO
                                    = new AutoRemoteTestScdulIdExpenReqBO();
                scdulIdExpenReqBO.setOpcSbtCd(startReqBO.getOpcSbtCd());
                scdulIdExpenReqBO.setSenderFunctionId(FUNCTION_ID);
                scdulIdExpenReqBO.setSenderFunctionName(FUNCTION_NAME);
                scdulIdExpenReqBO.setSenderIpAddress(startReqBO.getIpAddress());
                scdulIdExpenReqBO.setYoukyuSbt(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);
                scdulIdExpenReqBO.setProcSbt(AbstractEquipStatManageBO.PROCSBT_ENTRY);
                scdulIdExpenReqBO.setSotiId(group.getSotiId());
                scdulIdExpenReqBO.setKidoMdt(group.getKidoMdt());
                scdulIdExpenReqBO.setAutoRemId(group.getAutoRemId());
                // CWK2-0080 SI4 追加行
                scdulIdExpenReqBO.setLock((i == 0) ? true : false);

                if (MHH.isDebug()) {
                    MHH.debug("処理回数：" + (i + 1) + "回目");
                    MHH.debug("自動遠隔試験スケジュールＩＤ払い出し要求："
                                    + scdulIdExpenReqBO.toString());
                }
                // コンテキストにセット
                context.put(AbstractEquipStatManageBO.PARAM_KEY, scdulIdExpenReqBO);

                // 設備状態管理・自動遠隔試験要求管理処理
                EquipStatManageDistrbBC equipStatManageDistrbBC = new EquipStatManageDistrbBC(
                                context);
                equipStatManageDistrbBC.action();

                // 設備状態管理機能から自動遠隔試験スケジュールＩＤ払い出し応答を受信
                AutoRemoteTestScdulIdExpenReplyBO scdulIdExpenReplyBO
                                = (AutoRemoteTestScdulIdExpenReplyBO) context
                                    .get(AutoRemoteTestScdulIdExpenReplyBO.PARAM_KEY);

                if (MHH.isDebug()) {
                    MHH.debug("自動遠隔試験スケジュールＩＤ払い出し応答："
                                    + scdulIdExpenReplyBO.toString());
                }
                // 自動遠隔試験スケジュールＩＤ払出応答・処理結果が"正常"の場合
                if (scdulIdExpenReplyBO.getProcResult()
                                == AutoRemoteTestScdulIdExpenReplyBO.PROCRESULT_NORMAL) {

                    // センタ接続装置ＩＤ取得
                    CenterConnectEquipIdGetBO equipIdGetBO = new CenterConnectEquipIdGetBO();
                    equipIdGetBO.setSotiId(group.getSotiId());
                    equipIdGetBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);

                    CenterConnectEquipIdGetDAO equipIdGetDAO
                                  = new CenterConnectEquipIdGetDAO(startReqBO.getUserId());
                    if (MHH.isDebug()) {
                        MHH.debug("センタ接続装置ＩＤ取得条件：" + equipIdGetBO.toString());
                    }

                    // 検索結果は1レコードのみ
                    List equipIdGetList = (List) equipIdGetDAO.select(conn, equipIdGetBO);
                    if (!equipIdGetList.isEmpty()) {
                        CenterConnectEquipIdGetBO rsltBO
                                     = (CenterConnectEquipIdGetBO) equipIdGetList.get(0);
                        if (MHH.isDebug()) {
                            MHH.debug("テーブル取得内容：" + rsltBO.toString());
                        }

                        // 自動遠隔試験収集要求編集
                        AutoRemoteTestCollectReqBO sendBO = new AutoRemoteTestCollectReqBO();

                        // ヘッダ部
                        // ※クライアントID、送信元IPアドレス、総電文長は、基盤側で設定
                        sendBO.setOpcSbtCd(new OpcSbtCd(scdulIdExpenReplyBO.getOpcSbtCd()));
                        sendBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                        sendBO.setSenderFunctionName(new SenderFunctionName(
                                        FUNCTION_NAME));
                        sendBO.setSenderIpAddress(new SenderIpAddress(startReqBO
                                        .getIpAddress()));

                        sendBO.setCenterDivId(new CenterDivId(rsltBO.getCenterDivId()));
                        sendBO.setXferId(new XferId(rsltBO.getXferId()));
                        sendBO.setXferuaNo(new XferuaNo((short) rsltBO.getXferuaNo()));
                        sendBO.setSotiId(new SotiId(group.getSotiId()));
                        sendBO.setSerialChNo(new SerialChNo((short) rsltBO.getSerialChNo()));
                        sendBO.setAutoRemId(new AutoRemId(group.getAutoRemId()));

                        if (MHH.isDebug()) {
                            MHH.debug("自動遠隔試験収集要求電文：" + sendBO.toString());
                        }

                        sendList.add(sendBO);
                    }
                } else {
                    //処理結果が"正常"以外の場合

                    // 自動遠隔試験スケジュール異常更新
                    autoRemoteTestScdulTrblUpd(conn, group.getAutoRemId(),
                                    SknJisCdConstants.TEST_ERROR, FUNCTION_ID);

                    // CWK2-0088MA 削除開始
                    //// 自動遠隔試験スケジュールID削除要求
                    //deleteReqAutoRemoteTestScdulId(context, startReqBO.getOpcSbtCd(), group.getAutoRemId());
                    // CWK2-0088MA 削除終了

                    // エラーログを出力
                    writeAutoRemoteTestErrorLog(scdulIdExpenReqBO, scdulIdExpenReplyBO.getProcResult());

                    // 更新結果をコミットさせるため、EscapeBusinessComponentException
                    // は、スローしません。処理を終了します。
                }
            }

            if (!sendList.isEmpty()) {
                // 自動遠隔試験要求送信処理のパラメータに送信電文のリストを設定
                context.put(AutoRemoteTestReqSendBC.PARAM_KEY,
                            sendList.toArray(new AutoRemoteTestCollectReqBO[sendList.size()]));
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] タイマ管理機能へ自動遠隔試験起動スケジュールを登録します。</p>
     * <p>[詳 細] 自動遠隔試験起動スケジュールを再度登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param bc 起動するビジネスコンポーネント(ビジネストランザクション)
     * @param startReqBO 自動遠隔試験起動要求電文
     * @return タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private final String scdulEntry(DBConnection conn, IBusinessComponent bc,
                    AutoRemoteTestStartReqBO startReqBO) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("自動遠隔試験起動スケジュール再登録");
        }
        // タイマ登録処理へ自動遠隔試験起動タスクと開始時刻を永続化可能として登録
        IScheduleIterator scheduler
                = new DelayScheduleIterator(RETRY_DELAY);

        // 自動遠隔試験起動再要求電文編集
        AutoRemoteTestStartReqBO retryBO = new AutoRemoteTestStartReqBO();
        retryBO.setOpcSbtCd(startReqBO.getOpcSbtCd());
        retryBO.setStartTime(startReqBO.getStartTime());
        retryBO.setIpAddress(startReqBO.getIpAddress());

        if (MHH.isDebug()) {
            MHH.debug("スケジュール情報 :" + scheduler.toString());
            MHH.debug("自動遠隔試験起動要求電文 :" + retryBO.toString());
        }
        // タスク生成
        AbstractSchedulerTask schedulerTask
                = new BusinessComponentRunner(bc, retryBO);

        // 永続化可能として設定
        schedulerTask.setPersistable(true);

        // タイマ管理機能にタスクを登録
        TimerService timer = TimerService.getInstance();
        String taskId = timer.schedule(startReqBO.getOpcSbtCd(), schedulerTask,
                        scheduler, conn);

        if (MHH.isDebug()) {
            MHH.debug("taskId :" + taskId);
        }

        // タスク ID を返す
        return taskId;

    }

    /**
     * <p>[概 要] 自動遠隔試験スケジュールテーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param autoRemId 自動遠隔試験スケジュールID
     * @param sknJisCd 試験状態CD
     * @param personalUserId 個人ユーザID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void autoRemoteTestScdulTrblUpd(DBConnection conn, String autoRemId, int sknJisCd,
                                              String personalUserId) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("自動遠隔試験スケジュールテーブル更新");
        }
        UpdateClause updClause = new UpdateClause();

        updClause.timestampColumn("A_END_MDT").setSysdate();
        updClause.intColumn("A_SKNJIS_CD").setValue(sknJisCd);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(personalUserId);
        // 更新条件
        WhereClause where = new WhereClause();
        where.stringColumn("A_AUTO_REM_ID").equal(autoRemId);
        // ヒント句
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        // SQL発行
        SimpleSQLExecuter.update(conn, "E_AUTO_REMSIKEN", updClause, where, hint, true);

    }

    /**
     * <p>[概 要] 自動遠隔試験スケジュールID削除を要求します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param opcSbtCd 東西OPC識別コード
     * @param autoRemId 自動遠隔試験スケジュールID
     * @throws BusinessComponentException 業務処理に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理を中途終了する場合
     */
    private void deleteReqAutoRemoteTestScdulId(BusinessComponentContext context, int opcSbtCd,
                     String autoRemId) throws BusinessComponentException, EscapeBusinessComponentException {

        // 自動遠隔試験スケジュールID削除要求
        AutoRemoteTestScdulIdDeleteReqBO scdulIdDelReqBO = new AutoRemoteTestScdulIdDeleteReqBO();
        scdulIdDelReqBO.setOpcSbtCd(opcSbtCd);
        scdulIdDelReqBO.setSenderFunctionId(FUNCTION_ID);
        scdulIdDelReqBO.setSenderFunctionName(FUNCTION_NAME);
        scdulIdDelReqBO.setYoukyuSbt(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);
        scdulIdDelReqBO.setProcSbt(AbstractEquipStatManageBO.PROCSBT_DELETE);
        scdulIdDelReqBO.setAutoRemId(autoRemId);
        if (MHH.isDebug()) {
            MHH.debug("自動遠隔試験スケジュールID削除要求：" + scdulIdDelReqBO.toString());
        }
        // コンテキストにセット
        context.put(AbstractEquipStatManageBO.PARAM_KEY, scdulIdDelReqBO);
        EquipStatManageDistrbBC equipStatManageDistrbBC = new EquipStatManageDistrbBC(context);
        equipStatManageDistrbBC.action();

        // 設備状態管理機能から自動遠隔試験スケジュールID削除応答を受信
        context.get(AutoRemoteTestScdulIdDeleteReplyBO.PARAM_KEY);
        if (MHH.isDebug()) {
            MHH.debug("自動遠隔試験スケジュールID削除応答：" + context.toString());
        }
    }

    /**
     * <p>[概 要] 自動遠隔試験収集機能のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param scdulIdExpenReqBO 自動遠隔試験スケジュールＩＤ払い出し要求
     * @param procResult 処理結果
     */
    private static void writeAutoRemoteTestErrorLog(
                    AutoRemoteTestScdulIdExpenReqBO scdulIdExpenReqBO, int procResult) {
        // CWK2-0027FC2 修正行
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(scdulIdExpenReqBO.getUserId());
        logHelper.setMessageId(ERR_AUTOREMOTETEST);
        logHelper.setMessageValues(new Object[] {scdulIdExpenReqBO,
                                        new Integer(procResult)});
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 設備管理システム・データベース異常のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    private static void writeSophiaDBErrorLog(String functionName, String userId) {
        // CWK2-0028FC2 修正行
        //FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_SOPHIA_DB);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 通信エラー時の致命的エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     * @param e 致命的エラーログの出力原因となった例外
     */
    private static void writeFatalLogComm(String functionName, String userId,
                    String[] messageValues, Throwable e) {

        // CWK2-0110FC2 修正行
        //FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_COMMUNICATION);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(e);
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
 * $Log: AutoRemoteTestReqAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */