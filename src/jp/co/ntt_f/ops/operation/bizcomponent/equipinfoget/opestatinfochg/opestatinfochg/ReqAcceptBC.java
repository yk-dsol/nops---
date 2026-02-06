package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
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
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GamenIdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KekkaConstants;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MediationServerResolver;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.node.OpeStatReqInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.SerialChNo;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.UntngId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common.FunctionIdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common.OpeChgUtil;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.opestatinfochg.opestatinfochg.OpeStatInfoReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;


/**
 * <p>[概 要] 要求受付処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/08 CWK2-0097 PT 対応。</p>
 * <p>[履 歴] 2005/12/19 CWK2-0346 PT 対応。</p>
 * <p>[履 歴] 2006/05/11 CWK2-0115 FC 対応。</p>
 * <p>[履 歴] 2006/06/07 CWK2-0011 PT2 対応。</p>
 * <p>[履 歴] 2006/07/10 CWK2-0001 PT3 対応。</p>
 * <p>[履 歴] 2006/09/07 CWK2-0153 MA 対応。</p>
 * <p>[履 歴] 2006/09/15 CWK2-0067 MA 対応。</p>
 * <p>[履 歴] 2006/09/19 CWK2-0111 FC2 対応。</p>
 * <p>[履 歴] 2006/10/05 CWK2-0146 FC2 対応。</p>
 * <p>[履 歴] 2007/11/16 v3_1-437 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/05/11 野崎 啓史 CWK2-0115 FC 故障対応
 * @author 2006/06/07 野崎 啓史 CWK2-0011 PT2 故障対応
 * @author 2006/07/10 野崎 啓史 CWK2-0001 PT3 故障対応
 * @author 2006/09/07 野崎 啓史 CWK2-0153 MA 故障対応
 * @author 2006/09/15 野崎 啓史 CWK2-0067 MA 故障対応
 * @author 2006/09/19 野崎 啓史 CWK2-0111 FC2 故障対応
 * @author 2006/10/05 野崎 啓史 CWK2-0146 FC2 故障対応
 * @author 2007/11/16 野崎 啓史 v3_1-437 変更
 */
public class ReqAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行処理名です。
     */
    private static final String FUNCTION_NAME = "要求受付処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0501";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ReqAcceptBC.class);

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "ReqAcceptBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PGNAME);

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * DB検索結果なしのメッセージIDです。
     */
    private static final String ERR_DB = "LZ00108";

    /**
     * 通信異常のメッセージIDです。
     */
    private static final String ERR_COMM = "LZ00102";

    /**
     * 通信サーバのIPアドレスが取得できなかった場合のメッセージ ID です。
     */
    private static final String NO_MEDIATIONSERVERIP = "LZ00122";

    // v3_1-437 削除開始
    ///**
    // * ユニット集計の機能IDです。
    // */
    //private static final String FUNCTION_ID_UNIT = "C0502";

    ///**
    // * 劣化試験情報取得の機能IDです。
    // */
    //private static final String FUNCTION_ID_LOST = "C0503";

    ///**
    // * ユニット集計の画面IDです。
    // */
    //private static final String GAMEN_ID_UNIT = "C050200000000";

    ///**
    // * 劣化試験情報取得の画面IDです。
    // */
    //private static final String GAMEN_ID_LOST = "C050300000000";
    // v3_1-437 削除終了

    /**
     * コード値(運転状態スケジュール実行間隔コード)です。
     */
    private static final String CODE_PROP = "0";

    // v3_1-437 削除開始
    ///**
    // * <p>[概 要] コンストラクタです。 </p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // */
    //public ReqAcceptBC() {
    //    this(null);
    //}
    // v3_1-437 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンテキスト
     */
    public ReqAcceptBC(BusinessComponentContext componentContext) {
        super(componentContext);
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
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 要求受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 要求受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 要求受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 運転状態情報要求電文取得
        OpeStatInfoReqBO recvBo = (OpeStatInfoReqBO) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        try {
            // DBコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // 取得要求中チェック(件数取得)
            int count = getReqCheck(conn, recvBo);
            if (MHH.isDebug()) {
                MHH.debug("取得要求中チェック件数：" + count);
            }
            if (count == 0) {
                // 処理を終了する。
                return;
            }
            // 運転状態グループID取得
            OpeStatGroupIdGetBO paramBo = new OpeStatGroupIdGetBO();
            paramBo.setSotiId(recvBo.getSotiId());
            paramBo.setJyotaisbtFlg(JyotaiSbtFlgConstants.FIN); // "1"(取得完了)
            OpeStatGroupIdGetDAO dao = new OpeStatGroupIdGetDAO(recvBo.getUserId());
            Collection result = null;
            result = dao.select(conn, paramBo);
            Iterator it = result.iterator();
            if (it.hasNext()) {
                OpeStatGroupIdGetBO row = (OpeStatGroupIdGetBO) it.next();
                // 電文の運転状態グループと取得した運転状態グループIDが等しい場合
                if (recvBo.getUntngId() == row.getUntngId()) {

                    // 同一監視装置で別の処理番号の取得要求中もしくは取得完了があるかをチェック
                    boolean procCheck = otherProcCheck(conn, recvBo);
                    // 別の処理番号が存在した場合は処理を終了
                    if (procCheck) {
                        if (MHH.isDebug()) {
                            MHH.debug("同一監視装置で別の処理番号が取得要求中もしくは取得完了");
                        }
                        return;
                    }

                    // 監視装置情報取得
                    MonitorEquipInfoGetBO monitorBo = new MonitorEquipInfoGetBO();
                    monitorBo.setSotiId(recvBo.getSotiId());
                    MonitorEquipInfoGetDAO monitorDao = new MonitorEquipInfoGetDAO(recvBo
                                    .getUserId());
                    Iterator monitorIt = monitorDao.select(conn, monitorBo).iterator();
                    if (monitorIt.hasNext()) {
                        MonitorEquipInfoGetBO monitorRow = (MonitorEquipInfoGetBO) monitorIt
                                        .next();
                        // 設備I/F種別がSNMP装置以外の場合
                        if (monitorRow.getSotiIfCd() != SotiIfCdConstants.SNMP) {
                            // 運転状態要求情報編集
                            OpeStatReqInfoBO sendBo = new OpeStatReqInfoBO();
                            sendBo.setOpcSbtCd(new OpcSbtCd(recvBo.getOpcSbtCd()));
                            sendBo.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                            sendBo.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
                            sendBo.setCenterDivId(new CenterDivId(monitorRow
                                            .getCenterDivId()));
                            sendBo.setXferId(new XferId(monitorRow.getXferId()));
                            sendBo.setXferuaNo(new XferuaNo((short) monitorRow
                                            .getXferuaNo()));
                            sendBo.setShoriNo(new ShoriNo(row.getShoriNo()));
                            sendBo.setSotiId(new SotiId(row.getSotiId()));
                            sendBo.setSerialChNo(new SerialChNo((short) monitorRow
                                            .getSerialChNo()));
                            sendBo.setUntngId(new UntngId(row.getUntngId()));

                            // 通信SVのIPアドレス
                            String ipAddress = null;

                            try {
                                if (MHH.isDebug()) {
                                    MHH.debug("運転状態要求情報電文：" + sendBo);
                                }

                                // センタ接続装置IDとパス状態フラグより
                                // 通信SVIPアドレスを取得
                                ipAddress = MediationServerResolver.resolveByCenterDivId(
                                    conn, monitorRow.getCenterDivId(), PathFlgConstants.CONNECT);

                                // IPアドレスが取得できた場合
                                if (ipAddress != null) {
                                    // 通信サーバに運転状態要求情報電文を送信
                                    sendMessage(ipAddress, sendBo);

                                // IPアドレスが取得できなかった場合
                                } else {
                                    // 送信異常処理へ
                                    throw new ComwareEisConnectionException();
                                }

                            } catch (ComwareEisConnectionException e) {
                                // 送信異常の場合
                                // 運転状態異常登録
                                OpeStatTrblEntryBO entryBo = new OpeStatTrblEntryBO();
                                entryBo.setSotiId(recvBo.getSotiId());
                                entryBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
                                entryBo.setReUaNo(0);
                                entryBo.setKekka(KekkaConstants.ERROR);

                                // 通信SVのIPアドレスがNULLならばMURE通信異常を設定
                                if (ipAddress == null) {
                                    entryBo.setErrorCd(ErrorCdConstants.MURE_COMM_ERROR);

                                // その他の場合はサーバ無応答を設定
                                } else {
                                    entryBo.setErrorCd(ErrorCdConstants.SERVER_RES_NONE);
                                }

                                entryBo.setKizokuFlg(KizokuFlgConstants.FLAG_OFF);
                                entryBo.setUntngId(recvBo.getUntngId());
                                if (recvBo.getPersonalUserId() == null) {
                                    entryBo.setRecUpdateId(FUNCTION_ID);
                                } else {
                                    entryBo.setRecUpdateId(recvBo.getPersonalUserId());
                                }
                                OpeStatTrblEntryDAO entryDao = new OpeStatTrblEntryDAO(
                                                recvBo.getUserId());
                                entryDao.insert(conn, entryBo);

                                if (ipAddress == null) {
                                    writeLogNoMediationServerIp(recvBo.getUserId(), monitorRow.getCenterDivId());
                                } else {
                                    // 致命的エラーログ出力
                                    writeFatalLogComm(recvBo, e);
                                }

                                // v3_1-437 変更開始
                                //if (FUNCTION_ID_UNIT.equals(recvBo.getSenderFunctionId())
                                //    || FUNCTION_ID_LOST.equals(recvBo.getSenderFunctionId())) {
                                //    // 送信元機能IDがユニット集計、劣化試験情報取得、蓄電池計測情報取得の場合
                                //    // 運転状態グループID削除要求
                                //    reqDeleteOpeStatGroupId(context, conn, recvBo);
                                if (FunctionIdConstants.UNIT_TOTAL_ID.equals(recvBo.getSenderFunctionId())) {
                                    OpeChgUtil.delReqManage(context, conn, recvBo.getUntngId(),
                                            GamenIdConstants.UNIT_GAMEN, MHH);
                                } else if (FunctionIdConstants.LOST_TEST_ID.equals(recvBo.getSenderFunctionId())) {
                                    OpeChgUtil.delReqManage(context, conn, recvBo.getUntngId(),
                                            GamenIdConstants.LOST_GAMEN, MHH);
                                } else if (FunctionIdConstants.BATT_MEAS_ID.equals(recvBo.getSenderFunctionId())) {
                                    OpeChgUtil.delReqManage(context, conn, recvBo.getUntngId(),
                                            GamenIdConstants.BATT_GAMEN, MHH);
                                // v3_1-437 変更終了
                                } else {

                                    // 送信元機能IDがユニット集計または劣化試験情報取得以外の場合
                                    // 汎用コードマスタより運転状態スケジュール実行間隔時間（秒）を取得
                                    int actInterval = MultipurpCodeManager.getTimerProperty(conn,
                                                    MultipurpCodeManager.OPERAION_SCHEDULE_INTERVAL,
                                                    CODE_PROP, MultipurpCodeManager.CODE_PROP1, 60);
                                    // 次回起動対象のスケジュールを取得
                                    // 運転状態グループID取得
                                    Iterator opeStatGroupIdIt = opeStatGroupIdGet(conn, recvBo);
                                    if (!opeStatGroupIdIt.hasNext()) {
                                        // 処理を終了する。
                                        return;
                                    }
                                    // 運転状態グループID取得結果
                                    OpeStatGroupIdGetBO groupIdGetRow = (OpeStatGroupIdGetBO) opeStatGroupIdIt
                                                    .next();
                                    // タイマ開始要求編集
                                    String taskId = tiemrStartReq(conn, recvBo, groupIdGetRow, actInterval);
                                    // 取得したタスクIDを運転状態グループへ設定
                                    untengroupUpd(conn, groupIdGetRow, taskId);
                                }
                                // 処理終了
                                return;
                            }
                        }
                        // 送信正常の場合は要求管理更新
                        reqManageUpdt(conn, recvBo);

                    } else {
                        // 監視装置情報取得結果が該当データなしの場合はログ(LZ00108)
                        writeDBErrorLog(recvBo, "E_SOTI, E_XFER", "A_SOTI_ID = "
                                        + recvBo.getSotiId()
                                        + ", A_GENYOU_FLG = "
                                        + GenyouFlgConstants.FLAG_ON);
                        // 処理を終了する。
                        return;
                    }
                }
            } else {
                // 処理を終了する。
                return;
            }
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    // v3_1-437 削除開始
    ///**
    // * <p>[概 要] 設備状態管理機能に運転状態グループID削除を要求します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param context コンテキスト
    // * @param conn DBコネクション
    // * @param recvBo 運転状態情報要求電文
    // * @throws SQLException データベースアクセスエラーが発生した場合
    // * @throws EscapeBusinessComponentException 設備状態管理機能でエラーが発生した場合
    // * @throws BusinessComponentException 設備状態管理機能でエラーが発生した場合
    // */
    //private void reqDeleteOpeStatGroupId(BusinessComponentContext context, DBConnection conn, OpeStatInfoReqBO recvBo)
    //                            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

    //    // 要求管理ID取得
    //    long[] youkyukId = getReqManageId(conn, recvBo.getUntngId());

    //    for (int i = 0; i < youkyukId.length; i++) {
    //        // 運転状態グループID削除要求編集
    //        OpeStatGroupIdDeleteReqBO deleteReqBO = new OpeStatGroupIdDeleteReqBO(recvBo);
    //        deleteReqBO.setMessageId(null);
    //        deleteReqBO.setSenderFunctionId(FUNCTION_ID);
    //        deleteReqBO.setSenderFunctionName(FUNCTION_NAME);
    //        deleteReqBO.setYoukyuSbt(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
    //        deleteReqBO.setProcSbt(AbstractEquipStatManageBO.PROCSBT_DELETE);
    //        deleteReqBO.setGamenId(recvBo.getSenderFunctionId().equals(FUNCTION_ID_UNIT)
    //                               ? GAMEN_ID_UNIT : GAMEN_ID_LOST);
    //        deleteReqBO.setUntngId(recvBo.getUntngId());
    //        deleteReqBO.setYoukyukId(youkyukId[i]);
    //        context.put(AbstractEquipStatManageBO.PARAM_KEY, deleteReqBO);
    //        if (MHH.isDebug()) {
    //            MHH.debug("運転状態グループID削除要求電文：" + deleteReqBO);
    //        }
    //        // 設備状態管理機能へ運転状態グループID削除要求を行う
    //        EquipStatManageDistrbBC distrbBC = new EquipStatManageDistrbBC(context);
    //        distrbBC.action();

    //        OpeStatGroupIdDeleteReplyBO deleteReplyBO
    //                = (OpeStatGroupIdDeleteReplyBO)context.get(OpeStatGroupIdDeleteReplyBO.PARAM_KEY);
    //        if (MHH.isDebug()) {
    //            MHH.debug("運転状態グループID削除応答電文：" + deleteReplyBO);
    //        }
    //    }
    //}

    ///**
    // * <p>[概 要] 要求管理IDを取得して返します。</p>
    // * <p>[詳 細] ユニット集計、または劣化試験情報取得からの要求を取得します。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param conn DBコネクション
    // * @param untngId 運転状態グループID
    // * @return 要求管理ID
    // * @throws SQLException データベースアクセスエラーが発生した場合
    // */
    //private long[] getReqManageId(DBConnection conn, long untngId) throws SQLException  {

    //    SelectClause selClause = new SelectClause();
    //    selClause.column("A_YOUKYUK_ID");
    //    WhereClause where = new WhereClause();
    //    where.longColumn("A_UNTNG_ID").equal(untngId);
    //    where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
    //    where.stringColumn("A_GAMEN_ID").in(new String[]{GAMEN_ID_UNIT, GAMEN_ID_LOST});
    //    HintClause hint = new HintClause();
    //    hint.setComment(HINT_SEL);
    //    List list = (List)SimpleSQLExecuter.select(conn, "E_REQUEST", selClause, where, hint);

    //    long[] youkyukId = new long[list.size()];
    //    int i = 0;
    //    for (Iterator it = list.iterator(); it.hasNext();) {
    //        youkyukId[i++] = ((BigDecimal)((HashMap)it.next()).get("A_YOUKYUK_ID")).longValue();
    //    }

    //    return youkyukId;
    //}
    // v3_1-437 削除終了

    /**
     * <p>[概 要] 取得要求チェックを行います。</p>
     * <p>[詳 細] 要求管理テーブルから運転状態情報取得要求中のレコード件数を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBo 運転状態情報要求電文
     * @return 運転状態情報取得要求中のレコード件数
     * @throws SQLException DBエラー
     */
    private int getReqCheck(DBConnection conn, OpeStatInfoReqBO recvBo)
                    throws SQLException {

        RequestManageCountBO paramBO = new RequestManageCountBO();
        paramBO.setYoukyuSbt(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        paramBO.setSotiId(recvBo.getSotiId());
        paramBO.setJyotaisbtFlg(JyotaiSbtFlgConstants.FIN);
        paramBO.setUntngId(recvBo.getUntngId());
        Iterator it = new RequestManageCountDAO(recvBo.getUserId()).select(conn, paramBO).iterator();
        int count = 0;
        if (it.hasNext()) {
            count = 1;
            if (MHH.isDebug()) {
                MHH.debug("排他取得要求管理ID：" + ((Long)it.next()).toString());
            }
        }
        return count;
    }

    /**
     * <p>[概 要] 別処理番号の取得要求中チェックを行います。</p>
     * <p>[詳 細] 同一監視装置で別の処理番号の取得要求中があるかをチェックします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBo 運転状態情報要求電文
     * @return チェック結果（別の処理番号が存在した場合：true,しない場合：false）
     * @throws SQLException DBエラー
     */
    private boolean otherProcCheck(DBConnection conn, OpeStatInfoReqBO recvBo)
                    throws SQLException {

        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setAccessPath("INDEX(E_REQUEST E_REQUEST_N6)");
        hintClauseSel.setComment(HINT_SEL);
        int count = 0;
        // 検索条件
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        where.stringColumn("A_SOTI_ID").equal(recvBo.getSotiId());
        where.longColumn("A_UNTNG_ID").notEqual(recvBo.getUntngId());
        where.intColumn("A_JYOTAISBT_FLG").in(new int[]{JyotaiSbtFlgConstants.MID, JyotaiSbtFlgConstants.FIN});
        // 件数取得
        count = SimpleSQLExecuter.selectCount(conn, "E_REQUEST", where, hintClauseSel);

        if (count == 0) {
            return false;
        }

        return true;
    }

    /**
     * <p>[概 要] 要求管理テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBo 運転状態情報要求電文
     * @throws SQLException DBエラー
     */
    private void reqManageUpdt(DBConnection conn, OpeStatInfoReqBO recvBo)
                    throws SQLException {
        WhereClause where = new WhereClause();
        UpdateClause updClause = new UpdateClause();
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.setComment(HINT_UPD);
        // 更新条件
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        where.longColumn("A_UNTNG_ID").equal(recvBo.getUntngId());
        // 更新内容
        updClause.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.MID);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        if (recvBo.getPersonalUserId() != null) {
            updClause.stringColumn("A_REC_UPDATE_ID")
                            .setValue(recvBo.getPersonalUserId());
        } else {
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        }
        // 要求管理テーブル更新
        SimpleSQLExecuter.updateWait(conn, "E_REQUEST", updClause, where, hintClauseUpd);
    }

    /**
     * <p>[概 要] 運転状態グループIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBo 運転状態終了情報電文
     * @return 運転状態グループID取得結果
     * @throws SQLException DBエラー
     */
    private static Iterator opeStatGroupIdGet(DBConnection conn, OpeStatInfoReqBO recvBo)
                    throws SQLException {
        // 試験･診断グループ情報取得
        OpeStatGroupIdGetBO paramBo = new OpeStatGroupIdGetBO();
        paramBo.setSotiId(recvBo.getSotiId());
        OpeStatGroupIdGetDAO dao = new OpeStatGroupIdGetDAO(recvBo.getUserId());
        Collection result = null;
        result = dao.select(conn, paramBo);
        Iterator it = result.iterator();
        return it;
    }

    /**
     * <p>[概 要] タイマ開始要求を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBo 運転状態終了情報電文
     * @param groupIdGetRow 運転状態グループID取得結果
     * @param actInterval 運転状態スケジュール実行間隔時間(秒)
     * @return タスクID
     * @throws SQLException DBエラー
     */
    private String tiemrStartReq(DBConnection conn, OpeStatInfoReqBO recvBo,
                    OpeStatGroupIdGetBO groupIdGetRow, int actInterval)
                    throws SQLException {
        // 運転状態取得の定間隔スケジュール
        ITimeSpan span = new SimpleTimeSpan(0, 0, 0, actInterval);
        // タイマ開始要求のスケジューラ
        IScheduleIterator scheduler = new DelayScheduleIterator(span);
        TimerStartReqBO timerBo = new TimerStartReqBO();
        timerBo.setOpcSbtCd(recvBo.getOpcSbtCd());
        timerBo.setUntngId(groupIdGetRow.getUntngId());
        timerBo.setSotiId(groupIdGetRow.getSotiId());
        AbstractSchedulerTask schedulerTask = new BusinessComponentRunner(
                        new GetReqAcceptBT(), timerBo);
        //タスクを永続化
        schedulerTask.setPersistable(true);
        // タイマ管理機能へタスクを登録
        TimerService timer = TimerService.getInstance();
        String taskId = null;
        taskId = timer.schedule(recvBo.getOpcSbtCd(), schedulerTask,
                        scheduler, conn);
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
     * @param groupIdGetRow 運転状態グループID取得結果
     * @param taskId タスクID
     * @throws SQLException DBエラー
     */
    private static void untengroupUpd(DBConnection conn,
                    OpeStatGroupIdGetBO groupIdGetRow, String taskId) throws SQLException {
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
        where.longColumn("A_UNTNG_ID").equal(groupIdGetRow.getUntngId());
        // 処理実行
        SimpleSQLExecuter.update(conn, "E_UNTENGROUP", updateClause, where,
                        hintClauseUpd, true);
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
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] DB検索結果がない場合のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param recvBo 運転状態情報要求
     * @param table テーブル名
     * @param key 検索キー
     */
    private static void writeDBErrorLog(OpeStatInfoReqBO recvBo, String table, String key) {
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
     * @param recvBo 運転状態情報要求
     * @param e 致命的エラーログの出力原因となった例外
     */
    private static void writeFatalLogComm(OpeStatInfoReqBO recvBo,
                    ComwareEisConnectionException e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(recvBo.getUserId());
        logHelper.setMessageId(ERR_COMM);
        logHelper.setMessageValues(new Object[]
            {"配信・業務サーバ～通信サーバ"});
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
 * $Log: ReqAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */