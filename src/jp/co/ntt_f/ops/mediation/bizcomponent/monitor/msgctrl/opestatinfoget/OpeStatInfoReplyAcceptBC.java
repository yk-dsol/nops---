package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.opestatinfoget;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
//CWK2-0229SI4 追加開始
import jp.co.ntt_f.ops.base.services.timer.TimerService;
//CWK2-0229SI4 追加終了
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
//CWK2-0115FC 追加開始
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
//CWK2-0115FC 追加終了
import jp.co.ntt_f.ops.common.constants.KekkaConstants;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SikibetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimerReqBC;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.mure.OpeStatInfoReplyBO;
import jp.co.ntt_f.ops.message.eis.mure.OpeStatReqBO;
import jp.co.ntt_f.ops.message.eis.mure.group.OpeStatInfoGroup;
import jp.co.ntt_f.ops.message.eis.mure.items.KizokuFlg;
import jp.co.ntt_f.ops.message.eis.mure.items.SouchiNo;
import jp.co.ntt_f.ops.message.eis.mure.items.TextNo;
import jp.co.ntt_f.ops.message.eis.node.OpeStatEndInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.UntnId;
import jp.co.ntt_f.ops.message.eis.node.items.UntngId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;


/**
 * <p>[概 要] 運転状態情報応答受付処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/01/12 CWK2-0293PT 対応。
 *            2006/05/15 CWK2-0115FC 対応。
 *            2006/05/24 CWK2-0229SI4 対応。
 *            2006/05/30 CWK2-0151FC 対応。
 *            2006/09/13 CWK2-0102FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/05/15 野崎 啓史 CWK2-0115 FC 故障対応
 * @author 2006/05/24 伊藤 正顕 CWK2-0229 SI4 故障対応
 * @author 2006/05/30 伊藤 正顕 CWK2-0151 FC 故障対応
 * @author 2006/09/13 山口 優 CWK2-0102 FC2 ログ改善
 */
public final class OpeStatInfoReplyAcceptBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoReplyAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "運転状態情報応答受付処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1855";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 不正電文受信のメッセージIDです。
     */
    private static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * 通信異常（接続異常）のメッセージＩＤです。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * DB検索結果なしのメッセージIDです。
     */
    private static final String NO_DB = "LZ00108";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatInfoReplyAcceptBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "OpeStatInfoReplyAcceptBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * 時計情報のフォーマットです。
     */
    private static final SimpleDateFormat DF = new SimpleDateFormat("yyyyMMddHHmmss");


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatInfoReplyAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public OpeStatInfoReplyAcceptBC(BusinessComponentContext context) {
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
        AbstractMureMessage mureBo = (AbstractMureMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (mureBo != null) {
            // 開始ログ(MUREからの電文)
            InformationLogHelper infoLogHelper = new InformationLogHelper();
            infoLogHelper.setExecutorName(FUNCTION_NAME);
            infoLogHelper.setUserId(mureBo.getUserId());
            infoLogHelper.setMessageId(INFO_START);
            infoLogHelper.setMessageValues(new Object[]
                {FUNCTION_NAME});
            infoLogHelper.writeLog();
        } else {
            // 開始ログ(SNMPからの電文)
            InformationLogHelper infoLogHelper = new InformationLogHelper();
            infoLogHelper.setExecutorName(FUNCTION_NAME);
            infoLogHelper.setUserId(null);
            infoLogHelper.setMessageId(INFO_START);
            infoLogHelper.setMessageValues(new Object[]
                {FUNCTION_NAME});
            infoLogHelper.writeLog();
        }
    }

    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 運転状態情報応答電文の項目チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        IValidatable recvMsg = (IValidatable) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (recvMsg != null) {
            //不正電文の場合は処理異常ログを出力し処理終了
            OpeStatInfoReplyBO recvBo = (OpeStatInfoReplyBO) recvMsg;
            // NG応答の場合の入力チェック
            if (recvBo.getProcResult().isAbnormal()) {
                if ((!recvBo.getReUaNo().isValid())
                                || (!recvBo.getClockInfo().isValid())
                                || (!recvBo.getProcResult().isValid())
                                || (!recvBo.getErrCd().isValid())
                                || (!recvBo.getChNo().isValid())
                                || (!recvBo.getShoriNo().isValid())) {
                    writeErrorLogMsg(FUNCTION_NAME, ((OpeStatInfoReplyBO) recvMsg)
                                    .getUserId());
                    throw new EscapeBusinessComponentException();
                }
            } else {
                OpeStatInfoGroup group = recvBo.getOpeStatInfoGroup();
                if (!recvMsg.isValid() || group.getOpeStatInfo() == null) {
                    writeErrorLogMsg(FUNCTION_NAME, ((OpeStatInfoReplyBO) recvMsg)
                                    .getUserId());
                    throw new EscapeBusinessComponentException();
                }
            }
        }
    }

    /**
     * <p>[概 要] 運転状態情報応答受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 運転状態情報応答受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 運転状態情報応答受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 受信日時を取得
        Timestamp recvDate = new Timestamp(System.currentTimeMillis());
        if (MHH.isDebug()) {
            MHH.debug("受信日時：" + recvDate);
        }

        // MUREの電文を受信
        AbstractMureMessage mureBo = (AbstractMureMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (mureBo != null) {
            // 運転状態応答電文受信(MURE)
            OpeStatInfoReplyBO recvBo = (OpeStatInfoReplyBO) context
                            .get(IEisMessage.RECEIVED_MESSAGE_KEY);
            try {
                // コネクション取得
                DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
                // 監視装置ID取得
                String sotiId = sotiIdGet(conn, recvBo);
                // 処理番号取得
                String shoriNo = recvBo.getShoriNo().toDBValue();
                // 継続フラグ取得
                KizokuFlg kizokuFlg = recvBo.getOpeStatInfoGroup().getKizokuFlg();
                // 運転状態グループID取得
                //CWK2-0229SI4 修正開始
                //long untngId = untngIdGet(conn, shoriNo, sotiId);
//                if (MHH.isDebug()) {
//                    MHH.debug("運転状態グループID：" + untngId);
//                }
                Iterator untngIdGetIt = untngGet(conn, shoriNo, sotiId).iterator();
                HashMap data = null;
                long untngId = NullValueConstants.LONG_NULL;
                String taskId = null;
                if (untngIdGetIt.hasNext()) {
                    data = (HashMap) untngIdGetIt.next();
                    untngId = SimpleSQLExecuterUtil.getLongNull(data.get("A_UNTNG_ID"));
                    taskId = (String)data.get("A_SCHE_TASK_ID");
                }

                if (MHH.isDebug()) {
                    MHH.debug("運転状態グループID：" + untngId);
                    MHH.debug("タスクID：" + taskId);
                }
                //CWK2-0229SI4 修正終了

                if (untngId == NullValueConstants.LONG_NULL) {
                    // 運転状態グループIDが取得できない場合
                    if (MHH.isDebug()) {
                        MHH.debug("継続フラグ：" + kizokuFlg + " 処理結果：" + recvBo.getProcResult());
                    }
                    if (kizokuFlg.isContinue() && recvBo.getProcResult().isNormal()) {
                        // 継続フラグが「継続あり」、かつ処理結果が「正常」の場合
                        // 処理終了
                        if (MHH.isDebug()) {
                            MHH.debug("処理終了");
                        }
                        return;
                    }

                    // 監視装置IDより、次回起動対象のスケジュールを取得する。
                    // 運転状態グループID取得
                    OpeStatGroupIdGetBO paramBo = new OpeStatGroupIdGetBO();
                    paramBo.setSotiId(sotiId);
                    OpeStatGroupIdGetDAO dao = new OpeStatGroupIdGetDAO(null);
                    Collection col = dao.select(conn, paramBo);
                    Iterator it = col.iterator();
                    if (it.hasNext()) {

                        // 運転状態グループID取得結果
                        OpeStatGroupIdGetBO row = (OpeStatGroupIdGetBO) it.next();

                        //CWK2-0229SI4 追加開始
                        String scheTaskId = row.getScheTaskId();

                        TimerService timer = TimerService.getInstance();
                        timer.cancel(scheTaskId);
                        //CWK2-0229SI4 追加終了

                        // CWK2-0115FC 追加開始
                        // DI警報発生中の場合は運転状態ID未設定の運転状態終了情報電文を返し処理終了
                        if (isDiCaused(conn, sotiId)) {

                            // 運転状態終了情報編集
                            OpeStatEndInfoBO editBo = new OpeStatEndInfoBO();
                            // 共通部
                            editBo.setOpcSbtCd(recvBo.getOpcSbtCd());
                            editBo.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                            editBo.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
                            editBo.setUntngId(new UntngId(row.getUntngId()));
                            editBo.setSotiId(new SotiId(sotiId));
                            Timestamp time = new Timestamp(System.currentTimeMillis());
                            editBo.setClockInfo(new ClockInfo(time));
                            // 運転状態IDはnull
                            editBo.setUntnId(UntnId.NULL);

                            if (MHH.isDebug()) {
                                MHH.debug("運転状態終了情報電文：" + editBo.toString());
                            }

                            // 取得完了受付処理（運転状態情報変換機能）に運転状態終了情報を送信する
                            sendToOperationServer(editBo);

                            return;
                        }
                        // CWK2-0115FC 追加終了

                        // 運転状態要求情報より、運転状態情報要求を作成する。
                        OpeStatReqBO reqBo = new OpeStatReqBO();
                        reqBo.setReUaNo(recvBo.getReUaNo());
                        reqBo.setChNo(recvBo.getChNo());
                        reqBo.setShoriNo(new ShoriNo(row.getShoriNo()));
                        reqBo.setTextNo(new TextNo("0"));

                        // 電文を送信するタイミングでタイマに設定する現在日時を取得
                        Timestamp date = new Timestamp(System.currentTimeMillis());

                        try {
                            // 運転状態要求情報･センタ接続装置IDのMURE/IMREへ電文を送信
                            sendToMureIndirectly(recvBo.getCenterDivId().getValue(), reqBo);

                            // 送信正常
                            // 要求管理更新
                            reqManageUpdt(conn, row.getUntngId());

                            // 応答受信タイムアウト通知電文作成
                            ReplyRecvTimeoutNoticeBO timeoutBO = replyTimeoutEdit(recvBo, sotiId, untngId, date);
                            context.put(ReplyRecvTimeoutNoticeBO.PARAM_KEY, timeoutBO);

                            // 応答受信タイマ依頼処理
                            IBusinessComponent bc = new ReplyRecvTimerReqBC(context);
                            bc.action();

                            //CWK2-0229SI4 追加開始
                            if (MHH.isDebug()) {
                                MHH.debug("タスクID：" + timeoutBO.getTaskId());
                            }

                            //運転状態グループ更新
                            updateOpeStatGroup(conn, row.getUntngId(), timeoutBO.getTaskId());
                            //CWK2-0229SI4 追加終了

                            // 処理を終了する。
                            return;

                        } catch (ComwareEisConnectionException e) {
                            // 送信異常
                            // CWK2-0102 FC2 修正開始
//                            writeFatalErrorLog(recvBo.getUserId(), ERR_COMMUNICATION,
//                                            new String[] {"通信サーバ～ＭＵＲＥ"}, e);
                            writeWarningLog(recvBo.getUserId(), ERR_COMMUNICATION,
                                            new String[] {"通信サーバ～ＭＵＲＥ"}, e);
                            // CWK2-0102 FC2 修正終了
                            // 要求管理取得
                            if (isExistRequestManage(conn, row.getUntngId())) {
                                // 対象運転状態グループIDの要求管理が存在する場合

                                // 運転状態異常時登録
                                opeStatTrblEntry(conn, recvBo, sotiId, row.getUntngId());


                                // 運転状態終了情報編集
                                OpeStatEndInfoBO editBo = new OpeStatEndInfoBO();
                                // 共通部
                                editBo.setOpcSbtCd(recvBo.getOpcSbtCd());
                                editBo.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                                editBo.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                                editBo.setUntngId(new UntngId(row.getUntngId()));
                                editBo.setSotiId(new SotiId(sotiId));
                                editBo.setClockInfo(recvBo.getClockInfo());
                                // 運転状態IDの払出し
                                long untnId = OracleSequenceGenerator.nextLongValue(conn, "A_UNTN_ID_SEQ");
                                editBo.setUntnId(new UntnId(untnId));

                                if (MHH.isDebug()) {
                                    MHH.debug("運転状態終了情報電文：" + editBo.toString());
                                }

                                // 取得完了受付処理（運転状態情報変換機能）に運転状態終了情報を送信する
                                sendToOperationServer(editBo);

                            }
                            // 処理を終了する。
                            return;
                        }

                    } else {

                        if (MHH.isDebug()) {
                            MHH.debug("次回起動対象の運転状態グループIDが取得できません。");
                        }

                        // 結果が取得出来なかった場合は処理を終了する。
                        return;
                    }
                }
                // 運転状態情報応答電文から時計情報を取得
                Timestamp clockInfo = (recvBo.getClockInfo()).toDBValue();
                // 運転状態ID取得
                long untnId = OracleSequenceGenerator
                                .nextLongValue(conn, "A_UNTN_ID_SEQ");
                if (recvBo.getProcResult().isNormal()) {

                    // 運転状態情報応答電文から装置番号を取得
                    SouchiNo souchiNo = recvBo.getOpeStatInfoGroup().getSouchiNo();
                    // 継続フラグが"A"又は"B"で且つ装置番号が"01"～"99"の場合
                    String koSotiId = null;
                    boolean koSotiFlg = false;
                    if (kizokuFlg.isFormat2()) {
                        if (souchiNo.isChild()) {
                            // 子装置の監視装置ID取得
                            koSotiId = koSotiIdGet(conn, sotiId, souchiNo);
                            koSotiFlg = true;
                            if (MHH.isDebug()) {
                                MHH.debug("子装置の監視装置ID取得結果：" + koSotiId);
                            }
                        }
                    }

                    if (MHH.isDebug()) {
                        MHH.debug("処理結果正常");
                    }

                    // 直近の運転状態を取得する
                    long lastUntnId = opeStatGet(conn, sotiId, clockInfo, untngId);

                    // 運転状態登録(処理結果が"正常"の時)
                    // 子装置で子監視装置IDが取得できなかった場合は登録を行わない
                    if (!(koSotiFlg && koSotiId == null)) {
                            opeStatEntryNormal(conn, untnId, clockInfo, recvDate, kizokuFlg,
                                            recvBo, untngId, sotiId, koSotiId, koSotiFlg);
                    }

                    // 継続フラグが"継続有"の場合
                    if (kizokuFlg.isContinue()) {
                        return;

                    // 継続フラグが"終了"又は、処理結果が"異常"の場合
                    } else if (kizokuFlg.isFinish()) {
                        //CWK2-0229SI4 追加開始
                        TimerService timer = TimerService.getInstance();
                        timer.cancel(taskId);
                        //CWK2-0229SI4 追加終了

                        // 運転状態終了情報電文編集
                        OpeStatEndInfoBO sendBo = sendBoEdit(recvBo.getOpcSbtCd().getValue(),
                            untngId, sotiId, clockInfo, untnId, lastUntnId, koSotiFlg, koSotiId);
                        if (MHH.isDebug()) {
                            MHH.debug("運転状態終了情報電文送信：" + sendBo.toString());
                        }
                        //運転状態情報変換機能に運転状態終了情報電文を送信
                        sendToOperationServer(sendBo);
                    }
                } else if (recvBo.getProcResult().isAbnormal()) {

                    if (MHH.isDebug()) {
                        MHH.debug("処理結果異常");
                        MHH.debug("運転状態のレコードを削除します。");
                    }

                    //CWK2-0151FC 追加開始
                    TimerService timer = TimerService.getInstance();
                    timer.cancel(taskId);
                    //CWK2-0151FC 追加終了

                    // 運転状態のレコードを削除
                    opeStatDelete(conn, untngId, clockInfo);

                    // 運転状態登録(処理結果が"異常"の時)
                    opeStatEntryTrbl(conn, untnId, clockInfo, recvBo, untngId, sotiId, recvDate);

                    // 運転状態終了情報電文編集
                    OpeStatEndInfoBO sendBo = sendBoEdit(recvBo.getOpcSbtCd().getValue(),
                                    untngId, sotiId, clockInfo, untnId, 0, false, null);
                    if (MHH.isDebug()) {
                        MHH.debug("運転状態終了情報電文送信：" + sendBo.toString());
                    }
                    //運転状態情報変換機能に運転状態終了情報電文を送信
                    sendToOperationServer(sendBo);
                }
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            } catch (ParseException e) {
                // 起こりえないので何もしません
            } catch (ComwareEisConnectionException connEx) {
                // EIS通信異常
                // CWK2-0102 FC2 修正開始
//                writeFatalErrorLog(recvBo.getUserId(), ERR_COMMUNICATION, new String[]
//                    {"通信サーバ～配信・業務サーバ"}, connEx);
                writeErrorLog(recvBo.getUserId(), ERR_COMMUNICATION, new String[]
                    {"通信サーバ～配信・業務サーバ"}, connEx);
                // CWK2-0102 FC2 修正終了
                throw new EscapeBusinessComponentException();
            }
        } else {
            // SNMP運転状態情報応答電文受信(SNMP)
            SNMPOpeStatInfoReplyBO recvBo = (SNMPOpeStatInfoReplyBO) context
                            .get(SNMPOpeStatInfoReplyBO.PARAM_KEY);
            try {
                // コネクション取得
                DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

                // 運転状態最新取得の際、SNMPからの時計情報はフォーマットをかけなくてはならない
                ClockInfo clockInfo = new ClockInfo(recvBo.getClockInfo());
                Timestamp snmpClockInfo = clockInfo.toDBValue();

                // 運転状態グループID取得
                long untngId = untngIdGet(conn, "00", recvBo.getSotiId());
                if (untngId == NullValueConstants.LONG_NULL) {
                    // 運転状態グループIDが取得できない場合は処理終了
                    return;
                }
                // 処理結果が"異常"の場合
                if (recvBo.getProcResult() == SNMPOpeStatInfoReplyBO.ABNORMAL_KEKKA) {

                    if (MHH.isDebug()) {
                        MHH.debug("運転状態のレコードを削除します。");
                    }

                    // 運転状態のレコードを削除
                    opeStatDelete(conn, untngId, snmpClockInfo);
                }

                // 運転状態ID取得
                long untnId = OracleSequenceGenerator
                                .nextLongValue(conn, "A_UNTN_ID_SEQ");
                if (recvBo.getProcResult() == SNMPOpeStatInfoReplyBO.NORMAL_KEKKA) {
                    if (MHH.isDebug()) {
                        MHH.debug("処理結果正常");
                    }
                    // 運転状態登録(処理結果が"正常"の時)
                    snmpOpeEntry(conn, untnId, recvBo, recvDate, untngId);
                } else if (recvBo.getProcResult() == SNMPOpeStatInfoReplyBO.ABNORMAL_KEKKA) {
                    if (MHH.isDebug()) {
                        MHH.debug("処理結果異常");
                    }
                    // 運転状態登録(処理結果が"異常"の時)
                    snmpOpeEntryTrbl(conn, untnId, recvBo, untngId, recvDate);
                }
                // 継続フラグが"継続有"の場合
                if (recvBo.getKizokuFlg() == KizokuFlgConstants.FLAG_ON) {
                    return;
                } else if (recvBo.getKizokuFlg() == KizokuFlgConstants.FLAG_OFF) {
                    // 運転状態終了情報電文編集
                    OpeStatEndInfoBO sendBo = sendBoEdit(recvBo.getOpcSbtCd(), untngId, recvBo.getSotiId(),
                                    snmpClockInfo, untnId, 0, false, null);
                    if (MHH.isDebug()) {
                        MHH.debug("運転状態終了情報電文送信：" + sendBo.toString());
                    }
                    //運転状態情報変換機能に運転状態終了情報電文を送信
                    sendToOperationServer(sendBo);
                }
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);

            } catch (ParseException e) {
                // 起こりえないので何もしません
            } catch (ComwareEisConnectionException connEx) {
                // EIS通信異常
                // CWK2-0102 FC2 修正開始
//                writeFatalErrorLog(null, ERR_COMMUNICATION, new String[]
//                    {"通信サーバ～配信・業務サーバ"}, connEx);
                writeErrorLog(null, ERR_COMMUNICATION, new String[]
                    {"通信サーバ～配信・業務サーバ"}, connEx);
                // CWK2-0102 FC2 修正終了
                throw new EscapeBusinessComponentException();
            }
        }
    }

    /**
     * <p>[概 要] 運転状態グループを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0229SI4 故障対応により追加。</p>
     * @param conn DBコネクション
     * @param untngId 運転状態グループID
     * @param taskId タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateOpeStatGroup(DBConnection conn, long untngId, String taskId) throws SQLException {

        WhereClause where = new WhereClause();
        where.longColumn("A_UNTNG_ID").equal(untngId);
        UpdateClause update = new UpdateClause();
        update.stringColumn("A_SCHE_TASK_ID").setValue(taskId);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);
        SimpleSQLExecuter.update(conn, "E_UNTENGROUP", update, where, hint, true);

    }

    /**
     * <p>[概 要] 監視装置ID取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBo 運転状態応答電文受信
     * @return 監視装置ID
     * @throws SQLException DBエラー
     */
    private String sotiIdGet(DBConnection conn, OpeStatInfoReplyBO recvBo)
                    throws SQLException {
        // 監視装置ID取得
        MonitorEquipIdGetBO paramBo = new MonitorEquipIdGetBO();
        MonitorEquipIdGetDAO dao = new MonitorEquipIdGetDAO(recvBo.getUserId());
        paramBo.setCenterDivId(recvBo.getCenterDivId().getValue());
        paramBo.setXferuaNo(recvBo.getReUaNo().getValue());
        paramBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        paramBo.setSerialChNo(recvBo.getChNo().toDBValue());
        Collection ret = dao.select(conn, paramBo);
        Iterator it = ret.iterator();
        String sotiId = null;
        if (it.hasNext()) {
            MonitorEquipIdGetBO row = (MonitorEquipIdGetBO) it.next();
            sotiId = row.getSotiId();
        }
        return sotiId;
    }

    /**
     * <p>[概 要] 運転状態グループIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param shoriNo 処理番号
     * @param sotiId 監視装置ID
     * @return 運転状態グループID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long untngIdGet(DBConnection conn, String shoriNo, String sotiId)
                    throws SQLException {
        WhereClause where = new WhereClause();
        SelectClause selClause = new SelectClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_UNTNG_ID");
        // 検索条件
        where.stringColumn("A_SHORI_NO").equal(shoriNo);
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_UNTENGROUP", selClause, where,
                        ordClause, hintClauseSel).iterator();
        HashMap data = null;
        long untngId = NullValueConstants.LONG_NULL;
        if (it.hasNext()) {
            data = (HashMap) it.next();
            untngId = SimpleSQLExecuterUtil.getLongNull(data.get("A_UNTNG_ID"));
        }
        return untngId;
    }

    /**
     * <p>[概 要] 運転状態グループ情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0229SI4 故障対応により追加。</p>
     * @param conn DBコネクション
     * @param shoriNo 処理番号
     * @param sotiId 監視装置ID
     * @return 運転状態グループID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Collection untngGet(DBConnection conn, String shoriNo, String sotiId)
                    throws SQLException {

        WhereClause where = new WhereClause();
        SelectClause selClause = new SelectClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_UNTNG_ID");
        selClause.column("A_SCHE_TASK_ID");

        // 検索条件
        where.stringColumn("A_SHORI_NO").equal(shoriNo);
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        // 処理実行
        return SimpleSQLExecuter.select(conn, "E_UNTENGROUP", selClause, where, ordClause, hintClauseSel);

    }

    /**
     * <p>[概 要] 子装置の監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @param souchiNo 装置番号
     * @return 子装置の監視装置ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String koSotiIdGet(DBConnection conn, String sotiId, SouchiNo souchiNo)
                    throws SQLException {
        WhereClause where = new WhereClause();
        SelectClause selClause = new SelectClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_KO_SOTI_ID");
        // 検索条件
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.stringColumn("A_SOUCHI_NO").equal(souchiNo.getValue());
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_SOUCI_TREE", selClause, where,
                        ordClause, hintClauseSel).iterator();
        HashMap data = null;
        String koSotiId = null;
        if (it.hasNext()) {
            data = (HashMap) it.next();
            koSotiId = data.get("A_KO_SOTI_ID").toString();
        }
        return koSotiId;
    }

    /**
     * <p>[概 要] 運転状態の削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param untngId 運転状態グループID
     * @param clockInfo 時計情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void opeStatDelete(DBConnection conn, long untngId, Timestamp clockInfo)
                    throws SQLException {

        OpeStatDeleteDAO dao = new OpeStatDeleteDAO(FUNCTION_NAME);
        OpeStatDeleteBO param = new OpeStatDeleteBO();
        param.setTime(clockInfo);
        param.setUntngId(untngId);
        dao.delete(conn, param);

    }

    /**
     * <p>[概 要] 運転状態終了情報の編集を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opc 東西OPC識別コード
     * @param untngId 運転状態グループＩＤ
     * @param sotiId 監視装置ＩＤ
     * @param clockInfo 時計情報
     * @param untnId 運転状態ＩＤ
     * @param lastUntnId 運転状態レコード最新取得で取得した運転状態ID
     * @param koSotiFlg 子装置を表すフラグ
     * @param koSotiId 子監視装置ID
     * @return 運転状態終了情報電文
     */
    private OpeStatEndInfoBO sendBoEdit(int opc, long untngId, String sotiId, Timestamp clockInfo,
                    long untnId, long lastUntnId, boolean koSotiFlg, String koSotiId) {
        OpeStatEndInfoBO sendBo = new OpeStatEndInfoBO();
        sendBo.setOpcSbtCd(new OpcSbtCd(opc));
        sendBo.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
        sendBo.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
        sendBo.setUntngId(new UntngId(untngId));
        sendBo.setSotiId(new SotiId(sotiId));
        sendBo.setClockInfo(new ClockInfo(clockInfo));
        if (koSotiFlg && koSotiId == null) {
            sendBo.setUntnId(new UntnId(lastUntnId));
        } else {
            sendBo.setUntnId(new UntnId(untnId));
        }

        return sendBo;
    }

    /**
     * <p>[概 要] 運転状態を登録します。</p>
     * <p>[詳 細] 処理結果が"正常"の場合です。</p>
     * <p>[備 考] 電文をMUREから受信した場合です。</p>
     * @param conn DBコネクション
     * @param untnId 運転状態
     * @param clockInfo 時計情報
     * @param recvDate 受信日時
     * @param kizokuFlg 継続フラグ
     * @param recvBo 運転状態情報応答電文（MURE/IMRE）
     * @param untngId 運転状態グループID
     * @param sotiId 監視装置ID
     * @param koSotiId 子装置ID
     * @param koSotiFlg 子装置フラグ（子装置ならtrue）
     * @throws SQLException DBエラー
     * @throws ParseException 時計情報の変換に失敗した場合
     */
    private void opeStatEntryNormal(DBConnection conn, long untnId, Timestamp clockInfo,
                    Timestamp recvDate, KizokuFlg kizokuFlg, OpeStatInfoReplyBO recvBo,
                    long untngId, String sotiId, String koSotiId, boolean koSotiFlg)
                    throws SQLException, ParseException {

        // 運転状態登録(処理結果が"正常"の時)
        OpeStatEntryBO paramBo = new OpeStatEntryBO();
        paramBo.setUntnId(untnId);
        paramBo.setTime(clockInfo);
        paramBo.setOpeSokuMdt(recvDate);
        paramBo.setReUaNo(recvBo.getReUaNo().getValue());
        paramBo.setKekka(recvBo.getProcResult().toString());
        paramBo.setErrorCd(recvBo.getErrCd().toDBValue());
        paramBo.setSerialChNo(recvBo.getChNo().toDBValue());
        paramBo.setShoriNo(recvBo.getShoriNo().toDBValue());
        paramBo.setTextNo(Integer.parseInt(recvBo.getTextNo().getValue()));
        paramBo.setKizokuFlg(KizokuFlgConstants.FLAG_ON);
        if (kizokuFlg.isFormat2()) {
            paramBo.setSikibetuFlg(SikibetuFlgConstants.OPERATION_STATE);
        }
        paramBo.setOpe1(recvBo.getOpeStatInfoGroup().getOpeStatInfo().getValue());
        if (kizokuFlg.isFormat2()) {
            paramBo.setSouchiNo(recvBo.getOpeStatInfoGroup().getSouchiNo().getValue());
        }
        paramBo.setUntngId(untngId);
        paramBo.setSotiId(sotiId);
        paramBo.setRecUpdateId(FUNCTION_ID);
        if (koSotiFlg) {
            paramBo.setKoSotiId(koSotiId);
        } else {
            paramBo.setKoSotiId(sotiId);
        }
        paramBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        OpeStatEntryDAO entryDao = new OpeStatEntryDAO(recvBo.getUserId());
        entryDao.insert(conn, paramBo);
    }

    /**
     * <p>[概 要] 運転状態を登録します。</p>
     * <p>[詳 細] 処理結果が"異常"の場合です。</p>
     * <p>[備 考] 電文をMUREから受信した場合です。</p>
     * @param conn DBコネクション
     * @param untnId 運転状態ID
     * @param clockInfo 時計情報
     * @param recvBo 運転状態情報応答電文（MURE/IMRE）
     * @param untngId 運転状態グループID]
     * @param sotiId 監視装置ＩＤ
     * @param recvDate 受信日時
     * @throws SQLException ＤＢエラー
     */
    private void opeStatEntryTrbl(DBConnection conn, long untnId, Timestamp clockInfo,
                    OpeStatInfoReplyBO recvBo, long untngId, String sotiId, Timestamp recvDate)
                    throws SQLException {
        // 運転状態登録(処理結果が"異常"の時)
        OpeStatEntryBO paramBo = new OpeStatEntryBO();
        paramBo.setUntnId(untnId);
        paramBo.setTime(clockInfo);
        paramBo.setOpeSokuMdt(recvDate);
        paramBo.setReUaNo(recvBo.getReUaNo().getValue());
        paramBo.setKekka(recvBo.getProcResult().toString());
        paramBo.setErrorCd(recvBo.getErrCd().toDBValue());
        paramBo.setSerialChNo(recvBo.getChNo().toDBValue());
        paramBo.setShoriNo(recvBo.getShoriNo().toDBValue());
        paramBo.setTextNo(Integer.parseInt(recvBo.getTextNo().getValue()));
        paramBo.setKizokuFlg(KizokuFlgConstants.FLAG_OFF);
        paramBo.setUntngId(untngId);
        paramBo.setSotiId(sotiId);
        paramBo.setRecUpdateId(FUNCTION_ID);
        paramBo.setKoSotiId(sotiId);
        paramBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        OpeStatEntryDAO entryDao = new OpeStatEntryDAO(recvBo.getUserId());
        entryDao.insert(conn, paramBo);
    }

    /**
     * <p>[概 要] 運転状態を登録します。</p>
     * <p>[詳 細] 処理結果が"正常"の場合です。</p>
     * <p>[備 考] 電文をSNMPから受信した場合です。</p>
     * @param conn DBコネクション
     * @param untnId 運転状態ID
     * @param recvBo SNMP運転状態情報応答電文
     * @param recvDate 受信日時
     * @param untngId 運転状態グループID
     * @throws SQLException DBエラー
     * @throws ParseException 時計情報の変換に失敗した場合
     */
    private void snmpOpeEntry(DBConnection conn, long untnId,
                    SNMPOpeStatInfoReplyBO recvBo, Timestamp recvDate, long untngId)
                    throws SQLException, ParseException {
        // 運転状態登録(処理結果が"正常"の時)
        OpeStatEntryBO paramBo = new OpeStatEntryBO();
        paramBo.setUntnId(untnId);
        paramBo.setTime(recvBo.getClockInfo());
        paramBo.setOpeSokuMdt(recvDate);
        paramBo.setReUaNo(0);
        paramBo.setKekka("0");
        paramBo.setErrorCd(recvBo.getErrorCd());
        paramBo.setTextNo(recvBo.getTextNo());
        paramBo.setKizokuFlg(KizokuFlgConstants.FLAG_ON);
        paramBo.setOpe1(recvBo.getOpeStatInfo());
        paramBo.setUntngId(untngId);
        paramBo.setSotiId(recvBo.getSotiId());
        paramBo.setRecUpdateId(FUNCTION_ID);
        paramBo.setKoSotiId(recvBo.getSotiId());
        paramBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        OpeStatEntryDAO entryDao = new OpeStatEntryDAO(null);
        entryDao.insert(conn, paramBo);
    }

    /**
     * <p>[概 要] 運転状態を登録します。</p>
     * <p>[詳 細] 処理結果が"異常"の場合です。</p>
     * <p>[備 考] 電文をSNMPから受信した場合です。</p>
     * @param conn DBコネクション
     * @param untnId 運転状態ID
     * @param recvBo SNMP運転状態情報応答電文
     * @param untngId 運転状態グループID
     * @param recvDate 受信日時
     * @throws SQLException DBエラー
     */
    private void snmpOpeEntryTrbl(DBConnection conn, long untnId,
                    SNMPOpeStatInfoReplyBO recvBo, long untngId, Timestamp recvDate) throws SQLException {
        OpeStatEntryBO paramBo = new OpeStatEntryBO();
        paramBo.setUntnId(untnId);
        paramBo.setTime(recvBo.getClockInfo());
        paramBo.setOpeSokuMdt(recvDate);
        paramBo.setReUaNo(0);
        paramBo.setKekka("1");
        paramBo.setErrorCd(recvBo.getErrorCd());
        paramBo.setTextNo(recvBo.getTextNo());
        paramBo.setKizokuFlg(KizokuFlgConstants.FLAG_OFF);
        paramBo.setUntngId(untngId);
        paramBo.setSotiId(recvBo.getSotiId());
        paramBo.setRecUpdateId(FUNCTION_ID);
        paramBo.setKoSotiId(recvBo.getSotiId());
        paramBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        OpeStatEntryDAO entryDao = new OpeStatEntryDAO(null);
        entryDao.insert(conn, paramBo);
    }

    /**
     * <p>[概 要] 運転状態レコードの最新を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @param clockInfo 時計情報
     * @param untngId 運転状態グループID
     * @return 運転状態ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long opeStatGet(DBConnection conn, String sotiId, Timestamp clockInfo, long untngId)
                    throws SQLException {

        WhereClause where = new WhereClause();
        SelectClause selClause = new SelectClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_UNTN_ID");
        selClause.column("A_REC_TIMESTAMP");
        // 検索条件
        where.longColumn("A_UNTNG_ID").equal(untngId);
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.timestampColumn("A_TIME").lessThanEqual(clockInfo);
        ordClause.column("A_REC_TIMESTAMP").desc();
        ordClause.column("A_UNTN_ID").desc();
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_OPE", selClause, where,
                        ordClause, hintClauseSel).iterator();
        HashMap data = null;
        long untnId = NullValueConstants.LONG_NULL;
        if (it.hasNext()) {
            data = (HashMap) it.next();
            untnId = SimpleSQLExecuterUtil.getLongNull(data.get("A_UNTN_ID"));
        }
        return untnId;
    }

    /**
     * <p>[概 要] 要求管理テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param untngId 運転状態グループID
     * @throws SQLException DBエラー
     */
    private void reqManageUpdt(DBConnection conn, long untngId)
                    throws SQLException {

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
        SimpleSQLExecuter.update(conn, "E_REQUEST", updClause, where, hintClauseUpd, true);
    }

    /**
     * <p>[概 要] 対象運転状態グループIDの要求管理が存在するかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param untngId 運転状態グループID
     * @return 要求管理が存在する場合はtrue、存在しない場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isExistRequestManage(DBConnection conn, long untngId) throws SQLException {

        WhereClause where = new WhereClause();
        where.longColumn("A_UNTNG_ID").equal(untngId);
        where.longColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        int count = SimpleSQLExecuter.selectCount(conn, "E_REQUEST", where, hint);
        if (MHH.isDebug()) {
            MHH.debug("対象運転状態グループIDの要求管理件数：" + count);
        }

        return (count > 0);
    }

    /**
     * <p>[概 要] 運転状態異常時登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBo 運転状態情報応答電文
     * @param sotiId 監視装置ID
     * @param untngId 運転状態グループID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void opeStatTrblEntry(DBConnection conn, OpeStatInfoReplyBO recvBo,
                                     String sotiId, long untngId) throws SQLException {

        OpeStatTrblEntryBO paramBo = new OpeStatTrblEntryBO();
        // 運転状態IDの払出し
        long untnId = OracleSequenceGenerator.nextLongValue(conn, "A_UNTN_ID_SEQ");
        paramBo.setUntnId(untnId);
        paramBo.setSotiId(sotiId);
        paramBo.setReUaNo(recvBo.getReUaNo().getValue());
        paramBo.setKekka(KekkaConstants.ERROR);
        paramBo.setErrorCd(ErrorCdConstants.MURE_COMM_ERROR);
        paramBo.setShoriNo(recvBo.getShoriNo().toDBValue());
        paramBo.setTextNo(0);
        paramBo.setKizokuFlg(KizokuFlgConstants.FLAG_OFF);
        paramBo.setUntngId(untngId);
        paramBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        paramBo.setRecUpdateId(FUNCTION_ID);

        OpeStatTrblEntryDAO entryDao = new OpeStatTrblEntryDAO(null);
        entryDao.insert(conn, paramBo);

    }

    /**
     * <p>[概 要] 応答受信タイムアウト通知編集を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param recvBo 運転状態情報応答電文
     * @param sotiId 監視装置ID
     * @param untngId 運転状態グループID
     * @param date 運転状態要求電文送信時のシステム日時
     * @return rimeoutBO 応答受信タイムアウト通知電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private ReplyRecvTimeoutNoticeBO replyTimeoutEdit(OpeStatInfoReplyBO recvBo,
                                     String sotiId, long untngId, Timestamp date) throws SQLException {

        ReplyRecvTimeoutNoticeBO timeoutBO = new ReplyRecvTimeoutNoticeBO();
        timeoutBO.setUserId(recvBo.getUserId());
        timeoutBO.setOpcSbtCd(recvBo.getOpcSbtCd().getValue());
        timeoutBO.setOprtCd(ReplyRecvConstants.OPRT_CD_OPE);
        timeoutBO.setCenterDivId(recvBo.getCenterDivId().getValue());
        timeoutBO.setXferId(null);
        timeoutBO.setXferuaNo(recvBo.getReUaNo().getValue());
        timeoutBO.setSotiId(sotiId);
        timeoutBO.setSerialChNo(recvBo.getChNo().getValue());
        timeoutBO.setUntngId(untngId);
        timeoutBO.setShoriNo(recvBo.getShoriNo().toDBValue());
        timeoutBO.setTimerReqTime(date);
        timeoutBO.setPersonalUserId(null);
        timeoutBO.setTimeoutBC(new OpeStatInfoReplyTimeoutBC());
        return timeoutBO;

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
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        AbstractMureMessage mureBo = (AbstractMureMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (mureBo != null) {
            // 終了ログ(MUREからの電文)
            InformationLogHelper infoLogHelper = new InformationLogHelper();
            infoLogHelper.setExecutorName(FUNCTION_NAME);
            infoLogHelper.setUserId(mureBo.getUserId());
            infoLogHelper.setMessageId(INFO_END);
            infoLogHelper.setMessageValues(new Object[]
                {FUNCTION_NAME});
            infoLogHelper.writeLog();
        } else {
            // 終了ログ(SNMPからの電文)
            InformationLogHelper infoLogHelper = new InformationLogHelper();
            infoLogHelper.setExecutorName(FUNCTION_NAME);
            infoLogHelper.setUserId(null);
            infoLogHelper.setMessageId(INFO_END);
            infoLogHelper.setMessageValues(new Object[]
                {FUNCTION_NAME});
            infoLogHelper.writeLog();
        }
    }

    /**
     * <p>[概 要] 不正電文受信時のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    private static void writeErrorLogMsg(String functionName, String userId) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_ABNORMAL_MSG_RECEIPT);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] DB検索結果がない場合のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param table テーブル名
     * @param key 検索キー
     */
    private static void writeDBErrorLog(String functionName, String userId, String table,
                    String key) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(NO_DB);
        logHelper.setMessageValues(new Object[]
            {table, key});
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
 * $Log: OpeStatInfoReplyAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
