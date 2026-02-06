package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.serialctrl;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;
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
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.MessageSendBO;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.mure.SerialCtrlReplyMsgBO;
import jp.co.ntt_f.ops.message.eis.node.SerialCtrlReplyInfoMsgBO;
import jp.co.ntt_f.ops.message.eis.node.items.SeigyoGid;
import jp.co.ntt_f.ops.message.eis.node.items.SerialChNo;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] シリアル制御応答処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] シリアル制御応答処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
final class SerialCtrlReplyBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SerialCtrlReplyBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：シリアル制御応答処理
     */
    private static final String FUNCTION_NAME = "シリアル制御応答処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(SerialCtrlReplyBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "SerialCtrlReplyBC";

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SerialCtrlReplyBC() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SerialCtrlReplyBC(BusinessComponentContext componentContext) {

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

        AbstractMureMessage req = (AbstractMureMessage) context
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
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] シリアル制御応答電文の項目チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        IValidatable receivedMessage = (IValidatable) context
        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        if (!receivedMessage.isValid()) {
            // 不正電文の場合は処理異常ログを出力し処理終了
            writeErrorLogMsg(FUNCTION_NAME, ((SerialCtrlReplyMsgBO) receivedMessage).getUserId(),
                SerialCtrlConstants.ERR_ABNORMAL_MSG_RECEIPT, null);
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] シリアル制御応答処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException シリアル制御応答処理に失敗した場合
     * @throws EscapeBusinessComponentException シリアル制御応答処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // シリアル制御応答電文取得
        SerialCtrlReplyMsgBO recvBO = (SerialCtrlReplyMsgBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("シリアル制御応答電文：" + recvBO.toString());
        }

        // シリアル制御応答情報電文作成
        SerialCtrlReplyInfoMsgBO msgBO = new SerialCtrlReplyInfoMsgBO();

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // シリアル制御結果更新対象の特定
            List targetSpecify = selectSerialCtrlResultUpdTargetSpecify(conn, recvBO);

            List resultExist = null;
            SerialCtrlResultUpdTargetSpecifyBO targetBO =
                            (SerialCtrlResultUpdTargetSpecifyBO)targetSpecify.get(0);
            int contlKbn = targetBO.getContlKbn();

            // 制御区分 = "2"（シリアル一般）の場合
            if (contlKbn == ContlKbnCdConstants.SERIAL) {

                long enkseId = targetBO.getEnkseId();

                // 一般設備遠隔制御結果の存在チェック
                long ipanRemcontlId =
                        SerialCtrlUtil.checkGeneralEquipRemoteCtrlResultExist(conn, enkseId);

                // 処理結果が存在なしの場合、一般設備遠隔制御結果を登録する
                if (ipanRemcontlId == NullValueConstants.LONG_NULL) {

                    // 一般設備遠隔制御結果を登録する
                    insertGeneralEquipRemoteCtrlResult(conn, recvBO, enkseId);

                // 処理結果が存在ありの場合
                } else {

                    // 一般設備遠隔制御結果を更新する
                    updateGeneralEquipRemoteCtrlResult(conn, recvBO, ipanRemcontlId);
                }

            // 制御区分 = "3"（シリアルMACS）の場合
            } else if (contlKbn == ContlKbnCdConstants.SERIAL_MACS) {

                // MACS空調遠隔制御結果の存在チェック
                resultExist = selectMACSAirconRemoteCtrlResultExist(conn, recvBO, targetSpecify);

                long macsSeigyokId =
                        ((MACSAirconRemoteCtrlResultExistBO)resultExist.get(0)).getMacsSeigyokId();
                long macsSeigyosId =
                    ((MACSAirconRemoteCtrlResultExistBO)resultExist.get(0)).getMacsSeigyosId();

                // 処理結果が存在なしの場合、MACS空調遠隔制御結果を登録する
                if (macsSeigyokId == NullValueConstants.LONG_NULL) {

                    insertMACSAirconRemoteCtrlResult(conn, recvBO, macsSeigyosId);

                // 処理結果が存在ありの場合、MACS空調遠隔制御結果を更新する
                } else {

                    updateMACSAirconRemoteCtrlResult(conn, recvBO, macsSeigyokId);
                }
            }

            long seigyoGid = targetBO.getSeigyoGid();
            String seigyoMdt = targetBO.getSeigyoMdt();

            // 取得情報を制御依頼情報から削除（完了）する
            SerialCtrlUtil.updateCtrlReqInfoComp(conn, seigyoMdt, seigyoGid);

            // 返却電文の編集
            msgBO.setXferuaNo(new XferuaNo(recvBO.getReUaNo().getValue()));
            msgBO.setClockInfo(recvBO.getClockInfo());
            msgBO.setProcResult(ProcResult.NORMAL);
            msgBO.setErrCd(recvBO.getErrCd());
            msgBO.setSerialChNo(new SerialChNo(recvBO.getChNo().toSerialChNo()));
            msgBO.setSeigyoRelayNo(recvBO.getSeigyoRelayNo());
            msgBO.setSeigyoGid(new SeigyoGid(seigyoGid));

            // 東西 OPC 識別 CD は MURE/IMRE から受信した電文から (ヘルパーメソッド経由で)
            // 取得します。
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
            // ※ログは基盤で出力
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

        AbstractMureMessage req = (AbstractMureMessage) context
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
     * <p>[概 要] シリアル制御結果更新対象の特定を行います。</p>
     * <p>[詳 細] センタ接続装置IDとRE・UA番号から制御依頼を検索し装置を特定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO シリアル制御応答電文
     * @return シリアル制御結果更新対象
     * @throws SQLException シリアル制御結果更新対象の取得に失敗した場合
     * @throws EscapeBusinessComponentException シリアル制御結果更新対象の取得に失敗した場合
     */
    private List selectSerialCtrlResultUpdTargetSpecify(
            DBConnection conn,
            SerialCtrlReplyMsgBO recvBO)
    throws SQLException, EscapeBusinessComponentException {

        // センタ接続装置ＩＤとRE・UA 番号から制御依頼を検索し装置を特定する。
        SerialCtrlResultUpdTargetSpecifyBO targetSpecifyBO =
                                new SerialCtrlResultUpdTargetSpecifyBO();

        String centerDivId = recvBO.getCenterDivId().getValue();    // センタ接続装置ID
        int reUaNo = recvBO.getReUaNo().getValue();                 // RE・UA 番号
        int serialChNo = recvBO.getChNo().toDBValue();              // シリアルチャネル番号
        String shoriNo = recvBO.getSeigyoRelayNo().toDBValue();     // 処理番号

        targetSpecifyBO.setCenterDivId(centerDivId);
        targetSpecifyBO.setReUaNo(reUaNo);
        targetSpecifyBO.setSerialChNo(serialChNo);
        targetSpecifyBO.setShoriNo(shoriNo);

        SerialCtrlResultUpdTargetSpecifyDAO targetSpecifyDAO =
                    new SerialCtrlResultUpdTargetSpecifyDAO(recvBO.getUserId());

        List ret = (List) targetSpecifyDAO.select(conn, targetSpecifyBO);

        // 該当データなしの場合
        if (ret.isEmpty()) {

            // エラーログ出力
            String table = "E_XFER, E_SOTI, E_SEIGYO_REQ";
            StringBuffer key = new StringBuffer();
            key.append("A_CENTER_DIV_ID = ");
            key.append(centerDivId);
            key.append(", A_XFERUA_NO = ");
            key.append(reUaNo);
            key.append(", A_RE_UA_NO = ");
            key.append(reUaNo);
            key.append(", A_SERIAL_CH_NO = ");
            key.append(serialChNo);
            key.append(", A_SHORI_NO = ");
            key.append(shoriNo);
            key.append(", A_GENYOU_FLG = ");
            key.append(GenyouFlgConstants.FLAG_ON);
            key.append(", A_CONTL_KBN = ");
            key.append(ContlKbnCdConstants.SERIAL);
            key.append(", A_CONTL_KBN = ");
            key.append(ContlKbnCdConstants.SERIAL_MACS);
            key.append(", A_IRAI_STS_CD = ");
            key.append(IraiStsCdConstants.REQUEST);
            writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(),
                            SerialCtrlConstants.ERR_NOTFOUND, new Object[] {table, key.toString()});
            throw new EscapeBusinessComponentException();
        }

        return ret;
    }


    /**
     * <p>[概 要] 一般設備遠隔制御結果の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO シリアル制御応答電文
     * @param ipanRemcontlId 一般設備遠隔制御結果ID
     * @return 更新件数
     * @throws SQLException 一般設備遠隔制御結果の更新に失敗した場合
     */
    private int updateGeneralEquipRemoteCtrlResult(
            DBConnection conn,
            SerialCtrlReplyMsgBO recvBO,
            long ipanRemcontlId)
    throws SQLException {

        // 一般設備遠隔制御結果を更新する
        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        // 時計情報
        Timestamp clockInfo = recvBO.getClockInfo().toDBValue();
        // エラーCD
        String errCd = recvBO.getErrCd().toDBValue();

        update.timestampColumn("A_TIME").setValue(clockInfo);
        update.stringColumn("A_ERROR_CD").setValue(errCd);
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
     * @param recvBO シリアル制御応答電文
     * @param enkseId 遠隔制御設定ID
     * @return 登録件数
     * @throws SQLException 一般設備遠隔制御結果の登録に失敗した場合
     */
    private int insertGeneralEquipRemoteCtrlResult(
            DBConnection conn,
            SerialCtrlReplyMsgBO recvBO,
            long enkseId)
    throws SQLException {

        // 一般設備遠隔制御結果を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // 一般設備遠隔制御結果ID
        long ipanRemcontlId = OracleSequenceGenerator.nextLongValue(conn, "A_IPAN_REMCONTL_ID_SEQ");
        // 時計情報
        Timestamp clockInfo = recvBO.getClockInfo().toDBValue();
        // エラーCD
        String errCd = recvBO.getErrCd().toDBValue();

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
     * <p>[概 要] MACS空調遠隔制御結果の存在チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO シリアル制御応答電文
     * @param targetSpecify シリアル制御結果更新対象
     * @return MACS空調遠隔制御結果
     * @throws EscapeBusinessComponentException MACS空調遠隔制御設定の取得に失敗した場合
     * @throws SQLException MACS空調遠隔制御設定の取得に失敗した場合
     */
    private List selectMACSAirconRemoteCtrlResultExist(
            DBConnection conn,
            SerialCtrlReplyMsgBO recvBO,
            List targetSpecify)
    throws EscapeBusinessComponentException,
           SQLException {

        SerialCtrlResultUpdTargetSpecifyBO targetBO =
                (SerialCtrlResultUpdTargetSpecifyBO)targetSpecify.get(0);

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
                    new MACSAirconRemoteCtrlResultExistDAO(recvBO.getUserId());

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
            writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(),
                        SerialCtrlConstants.ERR_NOTFOUND, new Object[] {table, key.toString()});
            throw new EscapeBusinessComponentException();

        }

        return resultList;
    }


    /**
     * <p>[概 要] MACS空調遠隔制御結果の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO シリアル制御応答電文
     * @param macsSeigyokId MACS空調遠隔制御結果ID
     * @return 更新件数
     * @throws SQLException MACS空調遠隔制御結果の更新に失敗した場合
     */
    private int updateMACSAirconRemoteCtrlResult(
            DBConnection conn,
            SerialCtrlReplyMsgBO recvBO,
            long macsSeigyokId)
    throws SQLException {

        // MACS空調遠隔制御結果を更新する
        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        // 時計情報
        Timestamp clockInfo = recvBO.getClockInfo().toDBValue();
        // エラーCD
        String errCd = recvBO.getErrCd().toDBValue();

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
     * <p>[概 要] MACS空調遠隔制御結果の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO シリアル制御応答電文
     * @param macsSeigyosId MACS空調遠隔制御設定ID
     * @return 登録件数
     * @throws SQLException MACS空調遠隔制御結果の登録に失敗した場合
     */
    private int insertMACSAirconRemoteCtrlResult(
            DBConnection conn,
            SerialCtrlReplyMsgBO recvBO,
            long macsSeigyosId)
    throws SQLException {

        // MACS空調遠隔制御結果を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // MACS空調遠隔制御結果ID
        long macsSeigyokId = OracleSequenceGenerator.nextLongValue(conn, "A_MACS_SEIGYOK_ID_SEQ");
        // 時計情報
        Timestamp clockInfo = recvBO.getClockInfo().toDBValue();
        // エラーCD
        String errCd = recvBO.getErrCd().toDBValue();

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
     * @param msgCode メッセージコード
     * @param msgValue メッセージ
     */
    private static void writeErrorLogMsg(
            String functionName,
            String userId,
            String msgCode,
            Object[] msgValue) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgCode);
        logHelper.setMessageValues(msgValue);
        logHelper.writeLog();
    }
}

/*
 * $Log: SerialCtrlReplyBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
