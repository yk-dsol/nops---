package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.serialctrl;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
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
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.seigyoreq.SeigyoReqGetBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.seigyoreq.SeigyoReqGetDAO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.MessageSendBO;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.common.items.SeigyoRelayNo;
import jp.co.ntt_f.ops.message.eis.node.SerialCtrlReplyInfoMsgBO;
import jp.co.ntt_f.ops.message.eis.node.items.SeigyoGid;
import jp.co.ntt_f.ops.message.eis.node.items.SerialChNo;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] シリアル制御応答リトライタイムアウト処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
public final class SerialCtrlReplyRetryTimeoutBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SerialCtrlReplyRetryTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "シリアル制御応答リトライタイムアウト処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "SerialCtrlReplyRetryTimeoutBC";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1861";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 通信異常(接続異常)のメッセージIDです。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * 該当データなしのメッセージIDです。
     */
    private static final String ERR_NOTFOUND = "LZ00108";

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SerialCtrlReplyRetryTimeoutBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SerialCtrlReplyRetryTimeoutBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SerialCtrlReplyRetryTimeoutBC(BusinessComponentContext context) {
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
     * <p>[概 要] シリアル制御応答タイムアウト処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        ReplyRecvTimeoutNoticeBO timeoutBO = (ReplyRecvTimeoutNoticeBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        try {

            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (MHH.isDebug()) {
                MHH.debug("ＭＵＲＥ無応答電文：" + timeoutBO.toString());
            }

            // 制御対象情報の取得
            List resultList = selectSeigyoReqGetInfo(conn, timeoutBO);
            if (resultList.isEmpty()) {
                // 制御対象情報が該当データなしの場合
                // ＭＵＲＥからの応答が正常に処理されているため正常終了を返す
                return;
            }

            SeigyoReqGetBO ctrlReqInfo = (SeigyoReqGetBO)resultList.get(0);
            long enkseId = ctrlReqInfo.getEnkseId();
            int contlKbn = ctrlReqInfo.getContlKbn();

            // 制御区分 = "2"（シリアル一般）の場合
            if (contlKbn == ContlKbnCdConstants.SERIAL) {

                // 一般設備遠隔制御結果の存在チェック
                long ipanRemcontlId =
                        SerialCtrlUtil.checkGeneralEquipRemoteCtrlResultExist(conn, enkseId);

                // 処理結果が存在なしの場合、一般設備遠隔制御結果を登録する
                if (ipanRemcontlId == NullValueConstants.LONG_NULL) {

                    // 一般設備遠隔制御結果を登録する
                    insertGeneralEquipRemoteCtrlResult(conn, enkseId);

                // 処理結果が存在ありの場合
                } else {

                    // 一般設備遠隔制御結果を更新する
                    updateGeneralEquipRemoteCtrlResult(conn, ipanRemcontlId);
                }

            // 制御区分 = "3"（シリアルMACS）の場合
            } else if (contlKbn == ContlKbnCdConstants.SERIAL_MACS) {

                // MACS空調遠隔制御結果の存在チェック
                List resultExist = selectMACSAirconRemoteCtrlResultExist(conn, timeoutBO, ctrlReqInfo);

                long macsSeigyokId =
                        ((MACSAirconRemoteCtrlResultExistBO)resultExist.get(0)).getMacsSeigyokId();
                long macsSeigyosId =
                    ((MACSAirconRemoteCtrlResultExistBO)resultExist.get(0)).getMacsSeigyosId();

                // 処理結果が存在なしの場合、MACS空調遠隔制御結果を登録する
                if (macsSeigyokId == NullValueConstants.LONG_NULL) {

                    insertMACSAirconRemoteCtrlResult(conn, timeoutBO, macsSeigyosId);

                // 処理結果が存在ありの場合、MACS空調遠隔制御結果を更新する
                } else {

                    updateMACSAirconRemoteCtrlResult(conn, timeoutBO, macsSeigyokId);
                }
            }

            // 取得情報を制御依頼情報から削除（完了）する
            SerialCtrlUtil.updateCtrlReqInfoComp(conn, timeoutBO.getSeigyoMdt(), timeoutBO.getSeigyoGid());

            // 応答電文を編集する
            SerialCtrlReplyInfoMsgBO msgBO = new SerialCtrlReplyInfoMsgBO();

            msgBO.setXferuaNo(new XferuaNo((short)timeoutBO.getXferuaNo()));
            msgBO.setClockInfo(ClockInfo.NULL);
            msgBO.setProcResult(ProcResult.NORMAL);
            msgBO.setErrCd(ErrCd.NORMAL);
            msgBO.setSerialChNo(new SerialChNo((short)ctrlReqInfo.getSerialChNo()));
            msgBO.setSeigyoRelayNo(new SeigyoRelayNo(Integer.parseInt(ctrlReqInfo.getShoriNo(), 16)));
            msgBO.setSeigyoGid(new SeigyoGid(timeoutBO.getSeigyoGid()));
            msgBO.setOpcSbtCd(new OpcSbtCd(timeoutBO.getOpcSbtCd()));

            // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
            msgBO.setSenderFunctionId(new SenderFunctionId(SerialCtrlConstants.FUNCTION_ID));
            msgBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

            if (MHH.isDebug()) {
                MHH.debug("シリアル制御応答情報電文：" + msgBO.toString());
            }

            // 業務サーバ返信処理用電文の編集
            MessageSendBO sendBO = new MessageSendBO();
            sendBO.setUserId(timeoutBO.getUserId());
            sendBO.setMessage(msgBO);

            // 業務サーバ返信処理用電文をコンテキストに設定する。
            context.put(MessageSendBO.PARAM_KEY, sendBO);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 制御依頼情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @return リレー制御対象情報
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private List selectSeigyoReqGetInfo(
            DBConnection conn,
            ReplyRecvTimeoutNoticeBO timeoutBO)
    throws SQLException {

        SeigyoReqGetBO paramBO = new SeigyoReqGetBO();
        paramBO.setSeigyoGid(timeoutBO.getSeigyoGid());
        paramBO.setSeigyoMdt(timeoutBO.getSeigyoMdt());

        // 制御依頼情報を取得する
        SeigyoReqGetDAO seigyoReqGetDAO = new SeigyoReqGetDAO(timeoutBO.getUserId());
        List list = (List)seigyoReqGetDAO.select(conn, paramBO);
        return list;
    }

    /**
     * <p>[概 要] 一般設備遠隔制御結果の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param enkseId 遠隔制御設定ID
     * @return 登録件数
     * @throws SQLException 一般設備遠隔制御結果の登録に失敗した場合
     */
    private int insertGeneralEquipRemoteCtrlResult(
            DBConnection conn,
            long enkseId)
    throws SQLException {

        // 一般設備遠隔制御結果を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // 一般設備遠隔制御結果ID
        long ipanRemcontlId = OracleSequenceGenerator.nextLongValue(conn, "A_IPAN_REMCONTL_ID_SEQ");
        // 時計情報
        Timestamp clockInfo = new Timestamp(System.currentTimeMillis());
        // エラーCD
        String errCd = ErrorCdConstants.MURE_RES_NONE;

        insert.longColumn("A_IPAN_REMCONTL_ID").setValue(ipanRemcontlId);
        insert.timestampColumn("A_TIME").setValue(clockInfo);
        insert.stringColumn("A_ERROR_CD").setValue(errCd);
        insert.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        insert.longColumn("A_ENKSE_ID").setValue(enkseId);
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(SerialCtrlConstants.FUNCTION_ID);

        return SimpleSQLExecuter.insert(conn, "E_IPAN_REMCONTL_K", insert, hint);
    }

    /**
     * <p>[概 要] 一般設備遠隔制御結果の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param ipanRemcontlId 一般設備遠隔制御結果ID
     * @return 更新件数
     * @throws SQLException 一般設備遠隔制御結果の更新に失敗した場合
     */
    private int updateGeneralEquipRemoteCtrlResult(
            DBConnection conn,
            long ipanRemcontlId)
    throws SQLException {

        // 一般設備遠隔制御結果を更新する
        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        // 時計情報
        Timestamp clockInfo = new Timestamp(System.currentTimeMillis());
        // エラーCD
        String errCd = ErrorCdConstants.MURE_RES_NONE;

        update.timestampColumn("A_TIME").setValue(clockInfo);
        update.stringColumn("A_ERROR_CD").setValue(errCd);
        update.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(SerialCtrlConstants.FUNCTION_ID);
        where.longColumn("A_IPAN_REMCONTL_ID").equal(ipanRemcontlId);

        return SimpleSQLExecuter.update(conn, "E_IPAN_REMCONTL_K", update, where, hint, true);
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgId メッセージＩＤ
     * @param msgValue メッセージ
     */
    private static void writeErrorLogMsg(String functionName, String userId, String msgId, Object[] msgValue) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgId);
        logHelper.setMessageValues(msgValue);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] MACS空調遠隔制御結果の存在チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @param targetBO シリアル制御結果更新対象
     * @return MACS空調遠隔制御結果
     * @throws EscapeBusinessComponentException MACS空調遠隔制御設定の取得に失敗した場合
     * @throws SQLException MACS空調遠隔制御設定の取得に失敗した場合
     */
    private List selectMACSAirconRemoteCtrlResultExist(
            DBConnection conn,
            ReplyRecvTimeoutNoticeBO timeoutBO,
            SeigyoReqGetBO targetBO)
    throws EscapeBusinessComponentException,
           SQLException {

        // MACS空調遠隔制御結果の存在チェック
        MACSAirconRemoteCtrlResultExistBO resultExistBO = new MACSAirconRemoteCtrlResultExistBO();

        // MACS空調遠隔制御設定ID
        long macsSeigyosId = targetBO.getMacsSeigyosId();
        String unitNo = targetBO.getUnitNo();
        String zoneNo = targetBO.getZoneNo();

        resultExistBO.setMacsSeigyosId(macsSeigyosId);
        resultExistBO.setZoneNo(zoneNo);
        resultExistBO.setUnitNo(unitNo);

        MACSAirconRemoteCtrlResultExistDAO resultExistDAO =
                    new MACSAirconRemoteCtrlResultExistDAO(timeoutBO.getUserId());

        List resultList = (List) resultExistDAO.select(conn, resultExistBO);
        if (resultList.isEmpty()) {
            // エラーログ出力
            String table = "E_MACS_REMCONTL_S, E_MACS_REMCONTL_K";
            StringBuffer key = new StringBuffer();
            key.append("A_MACS_SEIGYOS_ID = ");
            key.append(macsSeigyosId);
            key.append(", A_ZONE_NO =");
            key.append(zoneNo);
            key.append(", A_UNIT_NO =");
            key.append(unitNo);
            writeErrorLogMsg(FUNCTION_NAME, timeoutBO.getUserId(),
                        SerialCtrlConstants.ERR_NOTFOUND, new Object[] {table, key.toString()});
            throw new EscapeBusinessComponentException();
        }
        return resultList;
    }

    /**
     * <p>[概 要] MACS空調遠隔制御結果の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @param macsSeigyosId MACS空調遠隔制御設定ID
     * @return 登録件数
     * @throws SQLException MACS空調遠隔制御結果の登録に失敗した場合
     */
    private int insertMACSAirconRemoteCtrlResult(
            DBConnection conn,
            ReplyRecvTimeoutNoticeBO timeoutBO,
            long macsSeigyosId)
    throws SQLException {

        // MACS空調遠隔制御結果を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // MACS空調遠隔制御結果ID
        long macsSeigyokId = OracleSequenceGenerator.nextLongValue(conn, "A_MACS_SEIGYOK_ID_SEQ");
        // 時計情報
        Timestamp clockInfo = new Timestamp(System.currentTimeMillis());
        // エラーCD
        String errCd = ErrorCdConstants.MURE_RES_NONE;

        insert.longColumn("A_MACS_SEIGYOK_ID").setValue(macsSeigyokId);
        insert.timestampColumn("A_TIME").setValue(clockInfo);
        insert.stringColumn("A_ERROR_CD").setValue(errCd);
        insert.stringColumn("A_ONDO_SET").setNull();
        insert.stringColumn("A_STE_HUKA_CD").setNull();
        insert.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        insert.longColumn("A_MACS_SEIGYOS_ID").setValue(macsSeigyosId);
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(SerialCtrlConstants.FUNCTION_ID);

        return SimpleSQLExecuter.insert(conn, "E_MACS_REMCONTL_K", insert, hint);
    }

    /**
     * <p>[概 要] MACS空調遠隔制御結果の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @param macsSeigyokId MACS空調遠隔制御結果ID
     * @return 更新件数
     * @throws SQLException MACS空調遠隔制御結果の更新に失敗した場合
     */
    private int updateMACSAirconRemoteCtrlResult(
            DBConnection conn,
            ReplyRecvTimeoutNoticeBO timeoutBO,
            long macsSeigyokId)
    throws SQLException {

        // MACS空調遠隔制御結果を更新する
        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        // 時計情報
        Timestamp clockInfo = new Timestamp(System.currentTimeMillis());
        // エラーCD
        String errCd = ErrorCdConstants.MURE_RES_NONE;

        update.timestampColumn("A_TIME").setValue(clockInfo);
        update.stringColumn("A_ERROR_CD").setValue(errCd);
        update.stringColumn("A_ONDO_SET").setNull();
        update.stringColumn("A_STE_HUKA_CD").setNull();
        update.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(SerialCtrlConstants.FUNCTION_ID);
        where.longColumn("A_MACS_SEIGYOK_ID").equal(macsSeigyokId);

        return SimpleSQLExecuter.update(conn, "E_MACS_REMCONTL_K", update, where, hint, true);
    }

    /**
     * <p>[概 要] 制御依頼情報の削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @return 削除件数
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private int deleteCtrlReqInfo(
            DBConnection conn,
            ReplyRecvTimeoutNoticeBO timeoutBO)
    throws SQLException {

        // 制御依頼情報を削除する
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);

        where.longColumn("A_SEIGYO_GID").equal(timeoutBO.getSeigyoGid());

        return SimpleSQLExecuter.delete(conn, "E_SEIGYO_REQ", where, hint);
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
 * $Log: SerialCtrlReplyRetryTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
