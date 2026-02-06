package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.opestatinfoget;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
//CWK2-0229SI4 追加開始
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
//CWK2-0229SI4 追加終了
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KekkaConstants;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimerReqBC;
import jp.co.ntt_f.ops.message.eis.common.items.ChNo;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.mure.OpeStatReqBO;
import jp.co.ntt_f.ops.message.eis.mure.items.TextNo;
import jp.co.ntt_f.ops.message.eis.node.OpeStatEndInfoBO;
import jp.co.ntt_f.ops.message.eis.node.OpeStatReqInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.UntnId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;


/**
 * <p>[概 要] 運転状態情報取得要求受付処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/24 CWK2-0229 SI4 対応。
 *            2006/09/13 CWK2-0102 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/05/24 伊藤 正顕 CWK2-0229 SI4 故障対応
 * @author 2006/09/13 山口 優 CWK2-0102 FC2 ログ改善
 */
final class OpeStatInfoGetReqAcceptBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoGetReqAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "運転状態情報取得要求受付処理";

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
     * 通信異常（接続異常）のメッセージＩＤです。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "OpeStatInfoGetReqAcceptBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    //CWK2-0229SI4 追加開始
    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);
    //CWK2-0229SI4 追加終了

    /**
     * ユニット集計の画面IDです。
     */
    private static final String GAMEN_ID_UNIT = "C050200000000";

    /**
     * 劣化試験情報取得の画面IDです。
     */
    private static final String GAMEN_ID_LOST = "C050300000000";


    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatInfoGetReqAcceptBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatInfoGetReqAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public OpeStatInfoGetReqAcceptBC(BusinessComponentContext context) {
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
        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 運転状態情報取得要求受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 運転状態情報取得要求受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 運転状態情報取得要求受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        // 運転状態要求情報電文受信
        OpeStatReqInfoBO recvBo = (OpeStatReqInfoBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            try {

                // 運転状態要求電文編集
                OpeStatReqBO sendBo = new OpeStatReqBO();
                sendBo.setReUaNo(new REUANo(recvBo.getXferuaNo().getValue()));
                sendBo.setChNo(new ChNo(recvBo.getSerialChNo().getValue()));
                sendBo.setShoriNo(new ShoriNo(recvBo.getShoriNo().getValue()));
                sendBo.setTextNo(new TextNo("0"));
                // 電文を送信するタイミングでタイマに設定する現在日時を取得
                Timestamp date = new Timestamp(System.currentTimeMillis());
                sendToMureIndirectly(recvBo.getCenterDivId().getValue(), sendBo);

                // 送信正常
                // 応答受信タイムアウト通知電文作成
                ReplyRecvTimeoutNoticeBO timeoutBO = new ReplyRecvTimeoutNoticeBO();
                timeoutBO.setUserId(recvBo.getUserId());
                timeoutBO.setOpcSbtCd(recvBo.getOpcSbtCd().getValue());
                timeoutBO.setOprtCd(ReplyRecvConstants.OPRT_CD_OPE);
                timeoutBO.setCenterDivId(recvBo.getCenterDivId().getValue());
                timeoutBO.setXferId(recvBo.getXferId().getValue());
                timeoutBO.setXferuaNo(recvBo.getXferuaNo().getValue());
                timeoutBO.setSotiId(recvBo.getSotiId().getValue());
                timeoutBO.setSerialChNo(recvBo.getSerialChNo().getValue());
                timeoutBO.setUntngId(recvBo.getUntngId().getValue());
                timeoutBO.setShoriNo(recvBo.getShoriNo().toDBValue());
                timeoutBO.setTimerReqTime(date);
                timeoutBO.setPersonalUserId(recvBo.getPersonalUserId().getValue());
                timeoutBO.setTimeoutBC(new OpeStatInfoReplyTimeoutBC());
                context.put(ReplyRecvTimeoutNoticeBO.PARAM_KEY, timeoutBO);

                // 応答受信タイマ依頼処理
                IBusinessComponent bc = new ReplyRecvTimerReqBC(context);
                bc.action();

                //CWK2-0229SI4 追加開始
                //運転状態グループ更新
                updateOpeStatGroup(conn, timeoutBO);

                if (MHH.isDebug()) {
                    MHH.debug("タスクID：" + timeoutBO.getTaskId());
                }
                //CWK2-0229SI4 追加終了

            } catch (ComwareEisConnectionException e) {
                // 送信異常
                // CWK2-0102 FC2 修正開始
//                writeFatalErrorLog(recvBo.getUserId(), ERR_COMMUNICATION,
//                                new String[] {"通信サーバ～ＭＵＲＥ"}, e);
                writeWarningLog(recvBo.getUserId(), ERR_COMMUNICATION,
                                new String[] {"通信サーバ～ＭＵＲＥ"}, e);
                // CWK2-0102 FC2 修正終了

                // 旧運転状態削除
                long untngId = recvBo.getUntngId().getValue();
                deleteOldOpeStat(conn, untngId);

                // ユニット、劣化試験チェック
                long[] youkyukId = getReqManageId(conn, untngId);
                if (youkyukId.length > 0) {
                    // ユニット集計、劣化試験情報取得からの要求である場合
                    if (youkyukId.length == 1) {
                        // 1レコードの場合
                        // 運転状態グループ削除
                        deleteOpeStatGroup(conn, untngId);
                        // 要求管理削除
                        deleteReqManage(conn, youkyukId);

                    } else {
                        // 複数レコードの場合
                        // 要求管理削除
                        deleteReqManage(conn, youkyukId);
                    }
                } else {
                    // ユニット集計又は劣化試験情報取得からの要求以外の場合
                    // 要求管理取得
                    if (isExistRequestManage(conn, untngId)) {
                        // 対象運転状態グループIDの要求管理が存在する場合

                        // 運転状態異常時登録
                        OpeStatTrblEntryBO paramBo = new OpeStatTrblEntryBO();
                        // 運転状態IDの払出し
                        long untnId = OracleSequenceGenerator.nextLongValue(conn, "A_UNTN_ID_SEQ");
                        paramBo.setUntnId(untnId);
                        paramBo.setSotiId(recvBo.getSotiId().getValue());
                        paramBo.setReUaNo(recvBo.getXferuaNo().getValue());
                        paramBo.setKekka(KekkaConstants.ERROR);
                        paramBo.setErrorCd(ErrorCdConstants.MURE_COMM_ERROR);
                        paramBo.setShoriNo(recvBo.getShoriNo().toDBValue());
                        paramBo.setTextNo(0);
                        paramBo.setKizokuFlg(KizokuFlgConstants.FLAG_OFF);
                        paramBo.setUntngId(recvBo.getUntngId().getValue());
                        paramBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
                        if (recvBo.getPersonalUserId().getValue() == null) {
                            paramBo.setRecUpdateId(FUNCTION_ID);
                        } else {
                            paramBo.setRecUpdateId(recvBo.getPersonalUserId().getValue());
                        }
                        OpeStatTrblEntryDAO entryDao = new OpeStatTrblEntryDAO(recvBo.getEisUserId().getValue());
                        entryDao.insert(conn, paramBo);

                        // 運転状態終了情報編集
                        OpeStatEndInfoBO editBo = new OpeStatEndInfoBO();
                        // 共通部
                        editBo.setOpcSbtCd(recvBo.getOpcSbtCd());
                        editBo.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                        editBo.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                        editBo.setUntngId(recvBo.getUntngId());
                        editBo.setSotiId(recvBo.getSotiId());
                        Timestamp time = new Timestamp(System.currentTimeMillis());
                        ClockInfo sysdate = new ClockInfo(time);
                        editBo.setClockInfo(sysdate);
                        editBo.setUntnId(new UntnId(untnId));

                        if (MHH.isDebug()) {
                            MHH.debug("運転状態終了情報電文：" + editBo.toString());
                        }

                        // 取得完了受付処理（運転状態情報変換機能）に運転状態終了情報を送信する
                        sendToOperationServer(editBo);
                    }

                }

            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (ComwareEisConnectionException connEx) {
            // EIS通信異常
            // CWK2-0102 FC2 修正開始
//            writeFatalErrorLog(null, ERR_COMMUNICATION, new String[]
//                {"通信サーバ～配信・業務サーバ"}, connEx);
            writeErrorLog(null, ERR_COMMUNICATION, new String[]
                {"通信サーバ～配信・業務サーバ"}, connEx);
            // CWK2-0102 FC2 修正終了
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] 運転状態グループを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0229SI4 故障対応により追加。</p>
     * @param conn DBコネクション
     * @param timeoutBO  応答受信タイムアウト通知電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateOpeStatGroup(DBConnection conn, ReplyRecvTimeoutNoticeBO timeoutBO) throws SQLException {

        WhereClause where = new WhereClause();
        where.longColumn("A_UNTNG_ID").equal(timeoutBO.getUntngId());
        UpdateClause update = new UpdateClause();
        update.stringColumn("A_SCHE_TASK_ID").setValue(timeoutBO.getTaskId());
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);
        SimpleSQLExecuter.update(conn, "E_UNTENGROUP", update, where, hint, true);

    }

    /**
     * <p>[概 要] 旧運転状態を削除します。</p>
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
     * <p>[概 要] 要求管理IDを取得して返します。</p>
     * <p>[詳 細] ユニット集計、または劣化試験情報取得からの要求を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param untngId 運転状態グループID
     * @return 要求管理ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long[] getReqManageId(DBConnection conn, long untngId) throws SQLException  {

        SelectClause selClause = new SelectClause();
        selClause.column("A_YOUKYUK_ID");
        WhereClause where = new WhereClause();
        where.longColumn("A_UNTNG_ID").equal(untngId);
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        where.stringColumn("A_GAMEN_ID").in(new String[]{GAMEN_ID_UNIT, GAMEN_ID_LOST});
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        List list = (List)SimpleSQLExecuter.select(conn, "E_REQUEST", selClause, where, hint);

        long[] youkyukId = new long[list.size()];
        int i = 0;
        for (Iterator it = list.iterator(); it.hasNext();) {
            youkyukId[i++] = ((BigDecimal)((HashMap)it.next()).get("A_YOUKYUK_ID")).longValue();
        }

        return youkyukId;
    }

    /**
     * <p>[概 要] 運転状態グループを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param untngId 運転状態グループID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteOpeStatGroup(DBConnection conn, long untngId) throws SQLException {

        WhereClause where = new WhereClause();
        where.longColumn("A_UNTNG_ID").equal(untngId);
        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);
        SimpleSQLExecuter.delete(conn, "E_UNTENGROUP", where, hint);

    }

    /**
     * <p>[概 要] 要求管理を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param youkyukId 要求管理ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteReqManage(DBConnection conn, long[] youkyukId) throws SQLException {

        WhereClause where = new WhereClause();
        where.longColumn("A_YOUKYUK_ID").in(youkyukId);
        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);
        SimpleSQLExecuter.delete(conn, "E_REQUEST", where, hint);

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
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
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
 * $Log: OpeStatInfoGetReqAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
