package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.opestatinfoget;

//CWK2-0229SI4 削除開始
//import java.math.BigDecimal;
//CWK2-0229SI4 削除終了
import java.sql.SQLException;
import java.sql.Timestamp;
//CWK2-0229SI4 削除開始
//import java.util.List;
//CWK2-0229SI4 削除終了
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KekkaConstants;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.node.OpeStatEndInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.UntnId;
import jp.co.ntt_f.ops.message.eis.node.items.UntngId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 運転状態情報応答タイムアウト処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2005/12/06 CWK2-0097 PT 対応。
 *            2006/05/24 CWK2-0229 SI4 対応。
 *            2006/09/13 CWK2-0102 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/05/24 伊藤 正顕 CWK2-0229 SI4 故障対応
 * @author 2006/09/13 山口 優 CWK2-0102 FC2 ログ改善
 */
public final class OpeStatInfoReplyTimeoutBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoReplyTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "運転状態情報応答タイムアウト処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "OpeStatInfoReplyTimeoutBC";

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
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(OpeStatInfoReplyTimeoutBC.class);

    /**
     * ユニット集計の画面IDです。
     */
    private static final String GAMEN_ID_UNIT = "C050200000000";

    /**
     * 劣化試験情報取得の画面IDです。
     */
    private static final String GAMEN_ID_LOST = "C050300000000";

    /**
     * 通信異常（接続異常）のメッセージＩＤです。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatInfoReplyTimeoutBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public OpeStatInfoReplyTimeoutBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        ITimeoutMessage message = (ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(message.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        ITimeoutMessage message = (ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(message.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 応答タイムアウト処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        ReplyRecvTimeoutNoticeBO timeoutBO = (ReplyRecvTimeoutNoticeBO)
                                              context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        try {

            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            //CWK2-0229SI4 修正開始
//            // 運転状態応答チェック
//            if (!checkOpeStatReply(conn, timeoutBO)) {
//            // 応答がない場合

            // 運転状態グループIDチェック
            if (checkUntengroupId(conn, timeoutBO.getTaskId())) {
                // 運転状態グループIDが存在する場合
            //CWK2-0229SI4 修正終了

                // 要求管理の存在チェックを行う
                if (!requestCheck(conn, timeoutBO.getUntngId())) {
                    // 要求管理が存在しない場合
                    // 処理終了
                    return;
                }

                // 運転状態削除
                deleteOpeStat(conn, timeoutBO.getUntngId());

                // 運転状態異常時登録
                OpeStatTrblEntryBO entryBO = new OpeStatTrblEntryBO();
                // 運転状態IDの払出し
                long untnId = OracleSequenceGenerator.nextLongValue(conn, "A_UNTN_ID_SEQ");
                entryBO.setUntnId(untnId);
                entryBO.setSotiId(timeoutBO.getSotiId());
                entryBO.setReUaNo(timeoutBO.getXferuaNo());
                entryBO.setKekka(KekkaConstants.ERROR);
                entryBO.setErrorCd(ErrorCdConstants.MURE_RES_NONE);     // MURE無応答
                entryBO.setShoriNo(timeoutBO.getShoriNo());
                entryBO.setTextNo(0);
                entryBO.setKizokuFlg(KizokuFlgConstants.FLAG_OFF);
                entryBO.setUntngId(timeoutBO.getUntngId());
                entryBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
                if (timeoutBO.getPersonalUserId() == null) {
                    entryBO.setRecUpdateId(FUNCTION_ID);
                } else {
                    entryBO.setRecUpdateId(timeoutBO.getPersonalUserId());
                }
                new OpeStatTrblEntryDAO(timeoutBO.getUserId()).insert(conn, entryBO);

                // 運転状態終了情報編集
                OpeStatEndInfoBO sendBo = new OpeStatEndInfoBO();
                sendBo.setOpcSbtCd(new OpcSbtCd(timeoutBO.getOpcSbtCd()));
                sendBo.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                sendBo.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
                sendBo.setUntngId(new UntngId(timeoutBO.getUntngId()));
                sendBo.setSotiId(new SotiId(timeoutBO.getSotiId()));
                Timestamp sysdate = new Timestamp(System.currentTimeMillis());
                sendBo.setClockInfo(new ClockInfo(sysdate));
                sendBo.setUntnId(new UntnId(untnId));

                // 運転状態情報変換機能に運転状態終了情報を送信する
                sendToOperationServer(sendBo);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (ComwareEisConnectionException connEx) {
            // EIS通信異常
            // CWK2-0102 FC 修正行
//            writeFatalErrorLog(null, ERR_COMMUNICATION, new String[]{"通信サーバ～配信・業務サーバ"}, connEx);
            writeErrorLog(null, ERR_COMMUNICATION, new String[]{"通信サーバ～配信・業務サーバ"}, connEx);
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] 運転状態グループIDがあるかどうかをチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0229SI4 故障対応により追加。</p>
     * @param conn DBコネクション
     * @param taskId タスクID
     * @return 運転状態グループIDが存在している場合はtrue、存在しない場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean checkUntengroupId(DBConnection conn, String taskId) throws SQLException {

        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        // 検索条件
        where.stringColumn("A_SCHE_TASK_ID").equal(taskId);
        // 処理実行
        int count = SimpleSQLExecuter.selectCount(conn, "E_UNTENGROUP", where, hint);

        return count > 0;

    }

    /**
     * <p>[概 要] 運転状態応答があるかどうかをチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0229SI4 故障対応により削除。</p>
     * @param conn DBコネクション
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @return 運転状態テーブルにレコードが存在している場合はtrue、存在しない場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
//    private boolean checkOpeStatReply(DBConnection conn, ReplyRecvTimeoutNoticeBO timeoutBO) throws SQLException {
//
//        OpeStatReplyCountBO condBO = new OpeStatReplyCountBO();
//        // タイマ依頼時間の1秒未満を切り捨て
//        Timestamp timerReqTime = new Timestamp(timeoutBO.getTimerReqTime().getTime());
//        timerReqTime.setNanos(0);
//        condBO.setTime(timerReqTime);
//        condBO.setYoukyuSbt(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
//        condBO.setUntngId(timeoutBO.getUntngId());
//        int count = ((BigDecimal)((List)new OpeStatReplyCountDAO
//                      (timeoutBO.getUserId()).select(conn, condBO)).get(0)).intValue();
//
//        return count > 0;
//
//    }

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
     * <p>[概 要] 運転状態を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param untngId 運転状態グループID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteOpeStat(DBConnection conn, long untngId) throws SQLException {

        WhereClause where = new WhereClause();
        where.longColumn("A_UNTNG_ID").equal(untngId);
        where.timestampColumn("A_TIME").lessThanSysdate();
        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);
        SimpleSQLExecuter.delete(conn, "E_OPE", where, hint);

    }

    /**
     * <p>[概 要] 運転状態を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param untngId 運転状態グループID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void opeStatDelete(DBConnection conn, long untngId) throws SQLException {

        WhereClause where = new WhereClause();
        where.longColumn("A_UNTNG_ID").equal(untngId);
        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);
        SimpleSQLExecuter.delete(conn, "E_OPE", where, hint);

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
     * <p>[概 要] 要求管理の存在チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param untngId 運転状態グループID
     * @return 要求管理が存在する場合：true，存在しない場合：false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean requestCheck(DBConnection conn, long untngId) throws SQLException  {

        WhereClause where = new WhereClause();
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        where.longColumn("A_UNTNG_ID").equal(untngId);
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        int count = 0;
        count = SimpleSQLExecuter.selectCount(conn, "E_REQUEST", where, hint);

        if (count == 0) {
            // 要求管理が存在しなかった場合はfalseを返す
            return false;
        }
        // 要求管理が存在した場合はtrueを返す
        return true;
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
 * $Log: OpeStatInfoReplyTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
