package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.serialctrl;

import java.sql.SQLException;
import java.sql.Timestamp;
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
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimerReqBC;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.MessageSendBO;
import jp.co.ntt_f.ops.message.eis.common.items.ChNo;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.mure.SerialCtrlReqMsgBO;
import jp.co.ntt_f.ops.message.eis.mure.items.TextNo;
import jp.co.ntt_f.ops.message.eis.node.SerialCtrlReplyInfoMsgBO;
import jp.co.ntt_f.ops.message.eis.node.SerialCtrlReqInfoMsgBO;
import jp.co.ntt_f.ops.message.eis.node.items.SeigyoGid;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;


/**
 * <p>[概 要] シリアル制御依頼処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] シリアル制御依頼処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/13 CWK2-0106 FC2 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/09/13 山口 優 CWK2-0106 FC2 ログ改善
 */
final class SerialCtrlReqBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SerialCtrlReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：シリアル制御依頼処理
     */
    private static final String FUNCTION_NAME = "シリアル制御依頼処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(SerialCtrlReqBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "SerialCtrlReqBC";

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * テキスト管理番号です。
     */
    private static final String TEXT_NO = "0";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SerialCtrlReqBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SerialCtrlReqBC(BusinessComponentContext componentContext) {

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

        AbstractNodeMessage req = (AbstractNodeMessage) context
        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(SerialCtrlConstants.INFO_START);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();

    }


    /**
     * <p>[概 要] シリアル制御依頼処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException シリアル制御依頼処理に失敗した場合
     * @throws EscapeBusinessComponentException シリアル制御依頼処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // シリアル制御要求情報電文
        SerialCtrlReqInfoMsgBO recvBO = (SerialCtrlReqInfoMsgBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("シリアル制御要求情報電文：" + recvBO.toString());
        }

        // ＤＢコネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 制御対象情報
        List ctrlReqInfo = null;
        CtrlReqInfoGetBO ctrlReqInfoBO = null;

        try {

            // シリアル制御依頼電文作成
            SerialCtrlReqMsgBO sendMureBO = new SerialCtrlReqMsgBO();

            // RE・UA 番号
            sendMureBO.setReUaNo(new REUANo(recvBO.getXferuaNo().getValue()));

            // チャネル番号
            sendMureBO.setChNo(new ChNo(recvBO.getSerialChNo().getValue()));

            // 処理番号
            sendMureBO.setSeigyoRelayNo(recvBO.getSeigyoRelayNo());

            // テキスト管理番号
            sendMureBO.setTextNo(new TextNo(TEXT_NO));
            if (MHH.isDebug()) {
                MHH.debug("シリアル制御依頼電文：" + sendMureBO.toString());
            }

            // 制御対象情報を取得する。
            ctrlReqInfo = selectCtrlReqInfo(conn, recvBO);
            ctrlReqInfoBO = (CtrlReqInfoGetBO)ctrlReqInfo.get(0);

            // MURE/IMREへ電文送信
            sendToMureIndirectly(recvBO.getCenterDivId().getValue(), sendMureBO);

            // 送信正常
            // 応答受信タイムアウト通知電文作成
            ReplyRecvTimeoutNoticeBO timeoutBO = new ReplyRecvTimeoutNoticeBO();
            timeoutBO.setUserId(recvBO.getUserId());
            timeoutBO.setOpcSbtCd(recvBO.getOpcSbtCd().getValue());
            timeoutBO.setOprtCd(ReplyRecvConstants.OPRT_CD_SERIAL_CTRL);
            timeoutBO.setCenterDivId(recvBO.getCenterDivId().getValue());
            timeoutBO.setXferuaNo(recvBO.getXferuaNo().getValue());
            timeoutBO.setSerialChNo(recvBO.getSerialChNo().getValue());
            timeoutBO.setSeigyoGid(ctrlReqInfoBO.getSeigyoGid());
            timeoutBO.setSeigyoMdt(ctrlReqInfoBO.getSeigyoMdt());
            timeoutBO.setTimerReqTime(new Timestamp(System.currentTimeMillis()));
            timeoutBO.setTimeoutBC(new SerialCtrlReplyRetryTimeoutBC());
            context.put(ReplyRecvTimeoutNoticeBO.PARAM_KEY, timeoutBO);

            // 応答受信タイマ依頼処理
            IBusinessComponent bc = new ReplyRecvTimerReqBC(context);
            bc.action();

        } catch (ComwareEisConnectionException connEx) {
            // CWK2-0106 FC2 修正開始
//            writeFatalErrorLog(recvBO.getUserId(),
//                            SerialCtrlConstants.ERR_COMMUNICATION,
//                            new String[] {"通信サーバ～ＭＵＲＥ"},
//                            connEx);
            writeWarningLog(recvBO.getUserId(),
                            SerialCtrlConstants.ERR_COMMUNICATION,
                            new String[] {"通信サーバ～ＭＵＲＥ"},
                            connEx);
            // CWK2-0106 FC2 修正終了

            try {

                List resultExist = null;

                // 制御区分 = "2"（シリアル一般）の場合
                if (ctrlReqInfoBO.getContlKbn() == ContlKbnCdConstants.SERIAL) {

                    long enkseId = ctrlReqInfoBO.getEnkseId();

                    // 一般設備遠隔制御結果の存在チェック
                    long ipanRemcontlId =
                            SerialCtrlUtil.checkGeneralEquipRemoteCtrlResultExist(conn, enkseId);

                    // 処理結果が存在なしの場合、一般設備遠隔制御結果を登録する
                    if (ipanRemcontlId == NullValueConstants.LONG_NULL) {

                        // 一般設備遠隔制御結果を登録する
                        insertGeneralEquipRemoteCtrlResult(conn, enkseId);

                    // 処理結果が存在ありの場合、一般設備遠隔制御結果を更新する
                    } else {

                        // 一般設備遠隔制御結果を更新する
                        updateGeneralEquipRemoteCtrlResult(conn, ipanRemcontlId);
                    }

                // 制御区分 = "3"（シリアルMACS）の場合
                } else if (ctrlReqInfoBO.getContlKbn() == ContlKbnCdConstants.SERIAL_MACS) {

                    // MACS空調遠隔制御結果の存在チェック
                    resultExist = selectMACSAirconRemoteCtrlResultExist(conn, recvBO, ctrlReqInfo);

                    // 該当データなしの場合は存在チェックでエラーにしているのでここでの判定は不要

                    long macsSeigyokId =
                        ((MACSAirconRemoteCtrlResultExistBO)resultExist.get(0)).getMacsSeigyokId();

                    // 処理結果が存在なしの場合、MACS空調遠隔制御結果を登録する
                    if (macsSeigyokId == NullValueConstants.LONG_NULL) {

                        insertMACSAirconRemoteCtrlResult(conn, ctrlReqInfo);

                    // 処理結果が存在ありの場合、MACS空調遠隔制御結果を更新する
                    } else {

                        updateMACSAirconRemoteCtrlResult(conn, resultExist);
                    }
                }

                CtrlReqInfoGetBO infoBO = (CtrlReqInfoGetBO)ctrlReqInfo.get(0);
                long seigyoGid = infoBO.getSeigyoGid();

                // 取得情報を制御依頼情報から削除（完了）する
                SerialCtrlUtil.updateCtrlReqInfoComp(conn, infoBO.getSeigyoMdt(), seigyoGid);

                // 応答電文を編集する
                SerialCtrlReplyInfoMsgBO msgBO = new SerialCtrlReplyInfoMsgBO();

                msgBO.setXferuaNo(recvBO.getXferuaNo());
                msgBO.setClockInfo(ClockInfo.NULL);
                msgBO.setProcResult(ProcResult.NORMAL);
                msgBO.setErrCd(ErrCd.NORMAL);
                msgBO.setSerialChNo(recvBO.getSerialChNo());
                msgBO.setSeigyoRelayNo(recvBO.getSeigyoRelayNo());
                msgBO.setSeigyoGid(new SeigyoGid(seigyoGid));
                msgBO.setOpcSbtCd(recvBO.getOpcSbtCd());

                // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
                msgBO.setSenderFunctionId(new SenderFunctionId(SerialCtrlConstants.FUNCTION_ID));
                msgBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                if (MHH.isDebug()) {
                    MHH.debug("シリアル制御応答情報電文：" + msgBO.toString());
                }

                // 業務サーバ返信処理用電文の編集
                MessageSendBO sendBO = new MessageSendBO();
                sendBO.setUserId(recvBO.getUserId());
                sendBO.setMessage(msgBO);

                // 業務サーバ返信処理用電文をコンテキストに設定する。
                context.put(MessageSendBO.PARAM_KEY, sendBO);
            } catch (SQLException e) {
                // データベース異常
                throw new BusinessComponentException(e.getMessage(), e);
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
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

        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(SerialCtrlConstants.INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 制御依頼情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO シリアル制御要求電文
     * @return 一般設備制御結果
     * @throws EscapeBusinessComponentException 制御依頼情報の取得に失敗した場合
     * @throws SQLException 制御依頼情報の取得に失敗した場合
     */
    private List selectCtrlReqInfo(
            DBConnection conn,
            SerialCtrlReqInfoMsgBO recvBO)
    throws EscapeBusinessComponentException,
           SQLException {

        // 制御依頼情報を取得する
        CtrlReqInfoGetBO infoBO = new CtrlReqInfoGetBO();

        // RE・UA 番号
        int reUaNo = recvBO.getXferuaNo().getValue();

        // シリアルチャネル番号
        int serialChNo = recvBO.getSerialChNo().getValue();

        infoBO.setReUaNo(reUaNo);
        infoBO.setSerialChNo(serialChNo);

        CtrlReqInfoGetDAO resultExistDAO =
                    new CtrlReqInfoGetDAO(recvBO.getUserId());

        List resultList = (List) resultExistDAO.select(conn, infoBO);

        if (resultList.isEmpty()) {
            // エラーログ出力
            String table = "E_SEIGYO_REQ";
            StringBuffer key = new StringBuffer();
            key.append("A_RE_UA_NO = ");
            key.append(reUaNo);
            key.append(", A_SERIAL_CH_NO =");
            key.append(serialChNo);
            key.append(", A_IRAI_STS_CD =");
            key.append(IraiStsCdConstants.REQUEST);
            writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(), SerialCtrlConstants.ERR_NOTFOUND,
                            new Object[] {table, key.toString()});
            throw new EscapeBusinessComponentException();
        }

        return resultList;
    }


    /**
     * <p>[概 要] 一般設備遠隔制御結果の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param ipanRemcontlId 一般設備遠隔制御結果ID
     * @return 更新件数
     * @throws SQLException 終了処理の実行に失敗した場合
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

        update.timestampColumn("A_TIME").setSysdate();
        update.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_COMM_ERROR);
        update.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(SerialCtrlConstants.FUNCTION_ID);

        where.longColumn("A_IPAN_REMCONTL_ID").equal(ipanRemcontlId);

        return SimpleSQLExecuter.update(conn, "E_IPAN_REMCONTL_K", update, where, hint, true);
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

        insert.longColumn("A_IPAN_REMCONTL_ID").setValue(ipanRemcontlId);
        insert.timestampColumn("A_TIME").setSysdate();
        insert.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_COMM_ERROR);
        insert.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        insert.longColumn("A_ENKSE_ID").setValue(enkseId);
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(SerialCtrlConstants.FUNCTION_ID);

        return SimpleSQLExecuter.insert(conn, "E_IPAN_REMCONTL_K", insert, hint);
    }


    /**
     * <p>[概 要] MACS空調遠隔制御結果の存在チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO シリアル制御応答電文
     * @param ctrlReqInfo 制御依頼情報
     * @return MACS空調遠隔制御結果
     * @throws EscapeBusinessComponentException MACS空調遠隔制御結果の取得に失敗した場合
     * @throws SQLException MACS空調遠隔制御結果の取得に失敗した場合
     */
    private List selectMACSAirconRemoteCtrlResultExist(
            DBConnection conn,
            SerialCtrlReqInfoMsgBO recvBO,
            List ctrlReqInfo)
    throws EscapeBusinessComponentException,
           SQLException {

        CtrlReqInfoGetBO ctrlReqInfoBO = (CtrlReqInfoGetBO)ctrlReqInfo.get(0);

        // MACS空調遠隔制御結果の存在チェック
        MACSAirconRemoteCtrlResultExistBO resultExistBO = new MACSAirconRemoteCtrlResultExistBO();

        // MACS空調遠隔制御設定ID
        long macsSeigyosId = ctrlReqInfoBO.getMacsSeigyosId();
        String unitNo = ctrlReqInfoBO.getUnitNo();
        String zoneNo = ctrlReqInfoBO.getZoneNo();

        resultExistBO.setMacsSeigyosId(macsSeigyosId);
        resultExistBO.setZoneNo(zoneNo);
        resultExistBO.setUnitNo(unitNo);

        MACSAirconRemoteCtrlResultExistDAO resultExistDAO =
                    new MACSAirconRemoteCtrlResultExistDAO(recvBO.getUserId());

        List resultList = (List) resultExistDAO.select(conn, resultExistBO);
        if (resultList.isEmpty()) {

            // エラーログ出力
            String table = "E_MACS_REMCONTL_S, E_MACS_REMCONTL_K";
            StringBuffer key = new StringBuffer();
            key.append("A_MACS_SEIGYOS_ID = ");
            key.append(ctrlReqInfoBO.getMacsSeigyosId());
            key.append(", A_ZONE_NO =");
            key.append(ctrlReqInfoBO.getZoneNo());
            key.append(", A_UNIT_NO =");
            key.append(ctrlReqInfoBO.getUnitNo());
            writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(), SerialCtrlConstants.ERR_NOTFOUND,
                            new Object[] {table, key.toString()});
            throw new EscapeBusinessComponentException();

        }

        return resultList;
    }


    /**
     * <p>[概 要] MACS空調遠隔制御結果の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param resultExist 一般設備遠隔制御結果
     * @return 更新件数
     * @throws SQLException MACS空調遠隔制御結果の更新に失敗した場合
     */
    private int updateMACSAirconRemoteCtrlResult(
            DBConnection conn,
            List resultExist)
    throws SQLException {

        // MACS空調遠隔制御結果を更新する
        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        long macsSeigyokId =                               // MACS空調遠隔制御結果ID
            ((MACSAirconRemoteCtrlResultExistBO)resultExist.get(0)).getMacsSeigyokId();

        update.timestampColumn("A_TIME").setSysdate();
        update.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_COMM_ERROR);
        update.stringColumn("A_ONDO_SET").setNull();
        update.stringColumn("A_STE_HUKA_CD").setNull();
        update.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(SerialCtrlConstants.FUNCTION_ID);

        where.longColumn("A_MACS_SEIGYOK_ID").equal(macsSeigyokId);

        return SimpleSQLExecuter.update(conn, "E_MACS_REMCONTL_K", update, where, hint, true);
    }


    /**
     * <p>[概 要] MACS空調遠隔制御結果の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param ctrlReqInfo 制御依頼情報
     * @return 登録件数
     * @throws SQLException MACS空調遠隔制御結果の登録に失敗した場合
     */
    private int insertMACSAirconRemoteCtrlResult(
            DBConnection conn,
            List ctrlReqInfo)
    throws SQLException {

        CtrlReqInfoGetBO ctrlReqInfoBO = (CtrlReqInfoGetBO)ctrlReqInfo.get(0);

        // MACS空調遠隔制御結果を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // MACS空調遠隔制御結果ID
        long macsSeigyokId = OracleSequenceGenerator.nextLongValue(conn, "A_MACS_SEIGYOK_ID_SEQ");
        // MACS空調遠隔制御設定ID
        long macsSeigyosId = ctrlReqInfoBO.getMacsSeigyosId();

        insert.longColumn("A_MACS_SEIGYOK_ID").setValue(macsSeigyokId);
        insert.timestampColumn("A_TIME").setSysdate();
        insert.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_COMM_ERROR);
        insert.stringColumn("A_ONDO_SET").setNull();
        insert.stringColumn("A_STE_HUKA_CD").setNull();
        insert.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        insert.longColumn("A_MACS_SEIGYOS_ID").setValue(macsSeigyosId);
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(SerialCtrlConstants.FUNCTION_ID);

        return SimpleSQLExecuter.insert(conn, "E_MACS_REMCONTL_K", insert, hint);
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


    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgId メッセージＩＤ
     * @param msgValue メッセージ
     */
    private static void writeErrorLogMsg(
            String functionName,
            String userId,
            String msgId,
            Object[] msgValue) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgId);
        logHelper.setMessageValues(msgValue);
        logHelper.writeLog();
    }
}

/*
 * $Log: SerialCtrlReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
