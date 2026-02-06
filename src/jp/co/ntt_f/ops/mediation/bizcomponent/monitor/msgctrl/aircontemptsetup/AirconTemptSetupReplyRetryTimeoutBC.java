package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

import java.sql.SQLException;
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
//CWK2-0121FC2 削除開始
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0121FC2 削除終了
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
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.node.AirconTemptSetupValChgReplyMsgBO;
import jp.co.ntt_f.ops.message.eis.node.AirconTemptSetupValGetReplyMsgBO;
import jp.co.ntt_f.ops.message.eis.node.items.SeigyoGid;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 空調温度設定応答リトライタイムアウト処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 空調温度設定応答リトライタイムアウト処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/21 CWK2-0079 PT2 対応。
 *            2006/09/15 CWK2-0121FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士 初版
 * @author 2006/06/21 梅崎 聡 CWK2-0079 PT2 故障対応
 * @author 2006/09/15 内海 淳 CWK2-0121FC2 対応
 */
public final class AirconTemptSetupReplyRetryTimeoutBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupReplyRetryTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：ＭＵＲＥ応答なし
     */
    private static final String FUNCTION_NAME = "空調温度設定応答リトライタイムアウト処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(AirconTemptSetupReplyRetryTimeoutBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AirconTemptSetupReplyRetryTimeoutBC";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1862";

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
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AirconTemptSetupReplyRetryTimeoutBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AirconTemptSetupReplyRetryTimeoutBC(BusinessComponentContext componentContext) {

        super(componentContext);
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
     * <p>[概 要] 空調温度設定応答リトライタイムアウト処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 空調温度設定応答リトライタイムアウト処理に失敗した場合
     * @throws EscapeBusinessComponentException 空調温度設定応答リトライタイムアウト処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        ReplyRecvTimeoutNoticeBO timeoutBO = (ReplyRecvTimeoutNoticeBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        try {

            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (MHH.isDebug()) {
                MHH.debug("ＭＵＲＥ無応答電文：" + timeoutBO.toString());
            }

            // 処理対象制御情報の取得(複数取得)
            List ctrlReqInfo = selectSeigyoReqGetInfo(conn, timeoutBO, null);

            // 制御情報の存在チェック(代表分の制御依頼日時を条件として取得)
            List checkInfo = selectSeigyoReqGetInfo(conn, timeoutBO, timeoutBO.getSeigyoMdt());
            if (checkInfo.size() <= 0 || ctrlReqInfo.size() <= 0) {
                // 制御情報が該当データなしの場合
                // ＭＵＲＥからの応答が正常に処理されているため正常終了を返します
                return;
            }

            int contlKbn = NullValueConstants.INT_NULL;  // 制御区分(4:温度取得、5:温度変更)
            long ondgId = NullValueConstants.LONG_NULL;

            for (int i = 0; i < ctrlReqInfo.size(); i++) {

                SeigyoReqGetBO seigyoReqData = (SeigyoReqGetBO)ctrlReqInfo.get(i);
                contlKbn = seigyoReqData.getContlKbn();
                ondgId = seigyoReqData.getOndgId();

                // 制御区分 = "4"（温度取得）の場合
                if (contlKbn == ContlKbnCdConstants.TEMPT_GET && ondgId != NullValueConstants.LONG_NULL) {

                    // CWK2-0079 PT2 追加開始
                    // 温度情報グループレコードロック
                    int lockCnt = lockTemptInfoGroup(conn, timeoutBO.getUserId(), seigyoReqData.getOndgId());

                    if (lockCnt > 0) {
                    // CWK2-0079 PT2 追加終了

                    // 温度情報の該当情報を削除する
                    deleteTemptInfoErr(conn, seigyoReqData.getZoneNo(), seigyoReqData.getOndgId());

                    // 温度情報へエラーを登録する
                    insertTemptInfoErr(conn, seigyoReqData.getZoneNo(),
                            seigyoReqData.getOndgId(), seigyoReqData.getSotiId());

                    // CWK2-0079 PT2 追加開始
                    }
                    // CWK2-0079 PT2 追加終了

                // 制御区分 = "5"（温度変更）の場合
                } else if (contlKbn == ContlKbnCdConstants.TEMPT_CHANGE && ondgId != NullValueConstants.LONG_NULL) {

                    // MACS空調遠隔制御結果の存在チェック
                    List resultExist = selectMACSAirconRemoteCtrlResultExist(conn, timeoutBO, seigyoReqData);

                    MACSAirconRemoteCtrlInfoGetBO infoData = (MACSAirconRemoteCtrlInfoGetBO)resultExist.get(0);

                    // 処理結果が存在なしの場合、MACS空調遠隔制御結果を登録する
                    if (infoData.getMacsSeigyokId() == NullValueConstants.LONG_NULL) {

                        insertMACSAirconRemoteCtrlResult(conn, timeoutBO, infoData);

                    // 処理結果が存在ありの場合、MACS空調遠隔制御結果を更新する
                    } else {

                        updateMACSAirconRemoteCtrlResult(conn, timeoutBO, infoData);
                    }
                }
                // 取得情報を制御依頼情報から削除（完了）する
                AirconTemptSetupUtil.updateCtrlReqInfoComp(
                        conn, timeoutBO.getSeigyoGid(), null, null);
            }

            /*
             * 業務ＳＶへの応答電文編集
             */
            if (contlKbn == ContlKbnCdConstants.TEMPT_GET && ondgId != NullValueConstants.LONG_NULL) {
                // 温度取得処理の場合

                AirconTemptSetupValGetReplyMsgBO msgBO = new AirconTemptSetupValGetReplyMsgBO();

                msgBO.setProcResult(ProcResult.NORMAL);
                msgBO.setErrCd(ErrCd.NORMAL);
                msgBO.setSeigyoGid(new SeigyoGid(timeoutBO.getSeigyoGid()));

                if (MHH.isDebug()) {
                    MHH.debug("空調温度設定値取得応答電文：" + msgBO.toString());
                }

                // 業務サーバ返信処理用電文の編集
                MessageSendBO sendBO = new MessageSendBO();
                sendBO.setUserId(timeoutBO.getUserId());
                sendBO.setMessage(msgBO);
                msgBO.setOpcSbtCd(new OpcSbtCd(timeoutBO.getOpcSbtCd()));

                // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
                msgBO.setSenderFunctionId(new SenderFunctionId(AirconTemptSetupConstants.FUNCTION_ID));
                msgBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                // 業務サーバ返信処理用電文をコンテキストに設定する。
                context.put(MessageSendBO.PARAM_KEY, sendBO);

            } else if (contlKbn == ContlKbnCdConstants.TEMPT_CHANGE && ondgId != NullValueConstants.LONG_NULL) {
                // 温度変更処理の場合

                AirconTemptSetupValChgReplyMsgBO msgBO = new AirconTemptSetupValChgReplyMsgBO();

                msgBO.setProcResult(ProcResult.NORMAL);
                msgBO.setErrCd(ErrCd.NORMAL);
                msgBO.setSeigyoGid(new SeigyoGid(timeoutBO.getSeigyoGid()));
                msgBO.setOpcSbtCd(new OpcSbtCd(timeoutBO.getOpcSbtCd()));

                // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
                msgBO.setSenderFunctionId(new SenderFunctionId(AirconTemptSetupConstants.FUNCTION_ID));
                msgBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                if (MHH.isDebug()) {
                    MHH.debug("空調温度設定値変更応答電文：" + msgBO.toString());
                }

                // 業務サーバ返信処理用電文の編集
                MessageSendBO sendBO = new MessageSendBO();
                sendBO.setUserId(timeoutBO.getUserId());
                sendBO.setMessage(msgBO);

                // 業務サーバ返信処理用電文をコンテキストに設定する。
                context.put(MessageSendBO.PARAM_KEY, sendBO);
            }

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
     * @param seigyoMdt 制御日時
     * @return リレー制御対象情報
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private List selectSeigyoReqGetInfo(
            DBConnection conn,
            ReplyRecvTimeoutNoticeBO timeoutBO, String seigyoMdt)
    throws SQLException {

        SeigyoReqGetBO paramBO = new SeigyoReqGetBO();
        paramBO.setSeigyoGid(timeoutBO.getSeigyoGid());
        paramBO.setSeigyoMdt(seigyoMdt);

        // 制御依頼情報を取得する
        SeigyoReqGetDAO seigyoReqGetDAO = new SeigyoReqGetDAO(timeoutBO.getUserId());
        List list = (List)seigyoReqGetDAO.select(conn, paramBO);
        return list;
    }

    /**
     * <p>[概 要] 温度情報の削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param zoneNo ゾーン番号
     * @param ondgId 温度情報グループID
     * @return 削除件数
     * @throws SQLException 温度情報の削除に失敗した場合
     */
    private int deleteTemptInfoErr(
            DBConnection conn,
            String zoneNo,
            long ondgId)
    throws SQLException {

        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);

        where.longColumn("A_ONDG_ID").equal(ondgId);
        where.stringColumn("A_ZONE_NO").equal(zoneNo);
        return SimpleSQLExecuter.delete(conn, "E_ONDO", where, hint);
    }

    /**
     * <p>[概 要] 温度情報のエラー登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param zoneNo ゾーン番号
     * @param ondgId 温度情報グループID
     * @param sotiId 監視装置ID
     * @return 登録件数
     * @throws SQLException 温度情報の登録に失敗した場合
     */
    private int insertTemptInfoErr(
            DBConnection conn,
            String zoneNo,
            long ondgId,
            String sotiId)
    throws SQLException {

        // 温度情報を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // 温度情報ID
        long ondId = OracleSequenceGenerator.nextLongValue(conn, "A_OND_ID_SEQ");

        insert.longColumn("A_OND_ID").setValue(ondId);
        insert.longColumn("A_ONDG_ID").setValue(ondgId);
        insert.stringColumn("A_SOTI_ID").setValue(sotiId);
        insert.timestampColumn("A_TIME").setSysdate();
        insert.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_RES_NONE);
        insert.stringColumn("A_ZONE_NO").setValue(zoneNo);
        insert.stringColumn("A_UNIT_NO").setValue(AirconTemptSetupConstants.UNIT_NO);
        insert.intColumn("A_UKETUKE_CD").setValue(AirconTemptSetupConstants.INT_INIT);
        insert.stringColumn("A_ONDO").setNull();
        insert.intColumn("A_UNTN_CD").setValue(AirconTemptSetupConstants.INT_INIT);
        insert.intColumn("A_JYOTAI_CD").setValue(AirconTemptSetupConstants.INT_INIT);
        insert.stringColumn("A_ONDO_SET_S").setNull();
        insert.stringColumn("A_ONDO_SET_H").setNull();
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(AirconTemptSetupConstants.FUNCTION_ID);

        return SimpleSQLExecuter.insert(conn, "E_ONDO", insert, hint);
    }

    /**
     * <p>[概 要] MACS空調遠隔制御結果の存在チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @param targetBO 温度変更制御結果更新対象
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
        MACSAirconRemoteCtrlInfoGetBO resultExistBO = new MACSAirconRemoteCtrlInfoGetBO();

        // MACS空調遠隔制御設定ID
        long macsSeigyosId = targetBO.getMacsSeigyosId();
        String unitNo = targetBO.getUnitNo();
        String zoneNo = targetBO.getZoneNo();

        resultExistBO.setMacsSeigyosId(macsSeigyosId);
        resultExistBO.setZoneNo(zoneNo);
        resultExistBO.setUnitNo(unitNo);

        MACSAirconRemoteCtrlInfoGetDAO resultExistDAO =
                    new MACSAirconRemoteCtrlInfoGetDAO(timeoutBO.getUserId());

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
            //CWK2-0121FC2 修正開始
            //writeErrorLogMsg(FUNCTION_NAME, timeoutBO.getUserId(),
            //            ERR_NOTFOUND, new Object[] {table, key.toString()});
            AirconTemptSetupLogUtil.writeWarningLogMsg(FUNCTION_NAME, timeoutBO.getUserId(),
                        ERR_NOTFOUND, new Object[] {table, key.toString()});
            //CWK2-0121FC2 修正終了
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
     * @param infoData MACS空調遠隔制御情報
     * @return 登録件数
     * @throws SQLException MACS空調遠隔制御結果の登録に失敗した場合
     */
    private int insertMACSAirconRemoteCtrlResult(
            DBConnection conn,
            ReplyRecvTimeoutNoticeBO timeoutBO,
            MACSAirconRemoteCtrlInfoGetBO infoData)
    throws SQLException {

        // MACS空調遠隔制御結果を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // MACS空調遠隔制御結果ID
        long macsSeigyokId = OracleSequenceGenerator.nextLongValue(conn, "A_MACS_SEIGYOK_ID_SEQ");
        // エラーCD
        String errCd = ErrorCdConstants.MURE_RES_NONE;

        insert.longColumn("A_MACS_SEIGYOK_ID").setValue(macsSeigyokId);
        insert.timestampColumn("A_TIME").setSysdate();
        insert.stringColumn("A_ERROR_CD").setValue(errCd);
        insert.stringColumn("A_ONDO_SET").setValue(infoData.getOndoSet());
        insert.stringColumn("A_STE_HUKA_CD").setNull();
        insert.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        insert.longColumn("A_MACS_SEIGYOS_ID").setValue(infoData.getMacsSeigyosId());
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        return SimpleSQLExecuter.insert(conn, "E_MACS_REMCONTL_K", insert, hint);
    }

    /**
     * <p>[概 要] MACS空調遠隔制御結果の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @param infoData MACS空調遠隔制御情報
     * @return 更新件数
     * @throws SQLException MACS空調遠隔制御結果の更新に失敗した場合
     */
    private int updateMACSAirconRemoteCtrlResult(
            DBConnection conn,
            ReplyRecvTimeoutNoticeBO timeoutBO,
            MACSAirconRemoteCtrlInfoGetBO infoData)
    throws SQLException {

        // MACS空調遠隔制御結果を更新する
        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        // エラーCD
        String errCd = ErrorCdConstants.MURE_RES_NONE;

        update.timestampColumn("A_TIME").setSysdate();
        update.stringColumn("A_ERROR_CD").setValue(errCd);
        update.stringColumn("A_ONDO_SET").setValue(infoData.getOndoSet());
        update.stringColumn("A_STE_HUKA_CD").setNull();
        update.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        where.longColumn("A_MACS_SEIGYOK_ID").equal(infoData.getMacsSeigyokId());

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
     * <p>[概 要] 温度情報グループのロックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0079 PT2 対応により追加。</p>
     * @param conn ＤＢコネクション
     * @param userId ユーザID
     * @param ondgId 温度情報グループID
     * @return ロック件数
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private int lockTemptInfoGroup(
            DBConnection conn,
            String userId,
            long ondgId)
    throws SQLException {

        // 温度情報グループレコードロック
        TemptInfoGroupLockBO temptInfoGroupLockBO = new TemptInfoGroupLockBO();
        temptInfoGroupLockBO.setOndgId(ondgId);

        TemptInfoGroupLockDAO temptInfoGroupLockDAO = new TemptInfoGroupLockDAO(userId);
        List lockList = (List)temptInfoGroupLockDAO.select(conn, temptInfoGroupLockBO);

        return lockList.size();
    }

    //CWK2-0121FC2 削除開始
    ///**
    // * <p>[概 要] エラーログを出力します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param functionName 実行機能名
    // * @param userId ユーザID
    // * @param msgId メッセージＩＤ
    // * @param msgValue メッセージ
    // */
    //private static void writeErrorLogMsg(String functionName, String userId, String msgId, Object[] msgValue) {
    //
    //    ErrorLogHelper logHelper = new ErrorLogHelper();
    //    logHelper.setExecutorName(functionName);
    //    logHelper.setUserId(userId);
    //    logHelper.setMessageId(msgId);
    //    logHelper.setMessageValues(msgValue);
    //    logHelper.writeLog();
    //}
    //CWK2-0121FC2 削除終了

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
 * $Log: AirconTemptSetupReplyRetryTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
