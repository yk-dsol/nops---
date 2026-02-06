package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

import java.sql.SQLException;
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
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.UketukeCdConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup.AirconTemptSetupValReplyCommonBO.AirconTemptSetupValInfoReplyCommonGroup;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.MessageSendBO;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.mure.AirconTemptSetupValChgReplyMsgMACS3BO;
import jp.co.ntt_f.ops.message.eis.mure.AirconTemptSetupValChgReplyMsgMACS4BO;
import jp.co.ntt_f.ops.message.eis.node.AirconTemptSetupValChgReplyMsgBO;
import jp.co.ntt_f.ops.message.eis.node.items.SeigyoGid;
import jp.co.ntt_f.ops.message.eis.node.items.SerialChNo;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 空調温度設定値変更応答処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 空調温度設定値変更応答処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/15 CWK2-0121FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則 初版
 * @author 2006/09/15 内海 淳 CWK2-0121FC2 対応
 */
final class AirconTemptSetupValChgReplyBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupValChgReplyBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：空調温度設定値変更応答処理
     */
    private static final String FUNCTION_NAME = "空調温度設定値変更応答処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(AirconTemptSetupValChgReplyBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AirconTemptSetupValChgReplyBC";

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
    public AirconTemptSetupValChgReplyBC() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AirconTemptSetupValChgReplyBC(BusinessComponentContext componentContext) {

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
        infoLogHelper.setMessageId(AirconTemptSetupConstants.INFO_START);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 空調温度設定値変更応答電文の項目チェックを行います。</p>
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

            String userId = null;
            if (receivedMessage instanceof AirconTemptSetupValChgReplyMsgMACS3BO) {
                userId = ((AirconTemptSetupValChgReplyMsgMACS3BO)receivedMessage).getUserId();
            } else if (receivedMessage instanceof AirconTemptSetupValChgReplyMsgMACS4BO) {
                userId = ((AirconTemptSetupValChgReplyMsgMACS4BO)receivedMessage).getUserId();
            }

            // 不正電文の場合は処理異常ログを出力し処理終了
            AirconTemptSetupLogUtil.writeErrorLogMsg(FUNCTION_NAME, userId,
                AirconTemptSetupConstants.ERR_ABNORMAL_MSG_RECEIPT, null);
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] 空調温度設定値変更応答処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 空調温度設定値変更応答処理に失敗した場合
     * @throws EscapeBusinessComponentException 空調温度設定値変更応答処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 共通情報格納オブジェクト
        AirconTemptSetupValReplyCommonBO recvBO = null;

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 電文取得
            IEisMessage msg = (IEisMessage)context.get
                                        (IEisMessage.RECEIVED_MESSAGE_KEY);
            if (MHH.isDebug()) {
                MHH.debug("空調温度設定値変更応答電文：" + msg.toString());
            }

            String businessId = ((AbstractMureMessage)msg).getBusinessId().getValue();
            if (businessId.equals(AirconTemptSetupConstants.CHGREPLY_BUSINESS_ID_MACS3)) {

                // 空調温度設定値変更応答電文（ＭＡＣＳⅢ）を設定
                recvBO = new AirconTemptSetupValReplyCommonBO
                            ((AirconTemptSetupValChgReplyMsgMACS3BO)msg);

            } else if (businessId.equals(AirconTemptSetupConstants.CHGREPLY_BUSINESS_ID_MACS4)) {

                // 空調温度設定値変更応答電文（ＭＡＣＳⅣ）を設定
                recvBO = new AirconTemptSetupValReplyCommonBO
                            ((AirconTemptSetupValChgReplyMsgMACS4BO)msg);
            }
            if (MHH.isDebug()) {
                MHH.debug("共通情報格納オブジェクト：" + recvBO.toString());
            }

            // 温度情報En(E_ONDO)検索用に、温度情報グループID・監視装置ID等を取得
            List temptSetup = selectTemptSetupVal(conn, recvBO);
            TemptSetupValGetBO setupBO = (TemptSetupValGetBO)temptSetup.get(0);

            // 温度情報グループIDが存在する場合の処理
            // (温度情報グループIDが存在しない場合は処理せず、エラーとしない)
            if (setupBO.getOndgId() != NullValueConstants.LONG_NULL) {

                // MACS空調遠隔制御結果を登録／更新する
                List macsRemcontlK = null;
                MACSAirconRemoteCtrlResultExistBO resultBO = null;
                AirconTemptSetupValInfoReplyCommonGroup group = null;

                // 繰り返し数分以下の処理を行う。
                for (int i = 0; i < recvBO.getGroupList().size(); i++) {

                    group = (AirconTemptSetupValInfoReplyCommonGroup)recvBO.getGroupList().get(i);

                    // 温度設定値を変更しないユニットは結果登録しない
                    if (!"".equals(group.getOndoSet().getValue().trim())) {

                        // MACS空調遠隔制御結果の取得
                        macsRemcontlK = selectMACSAirconRemoteCtrlResult(conn, recvBO,
                                String.valueOf(i + 1));
                        resultBO = (MACSAirconRemoteCtrlResultExistBO)macsRemcontlK.get(0);

                        // MACS空調遠隔制御結果が存在する場合
                        if (resultBO.getMacsSeigyokId() != NullValueConstants.LONG_NULL) {

                            // MACS空調遠隔制御結果の更新
                            updateMacsRemcontl(conn, recvBO, group, resultBO.getMacsSeigyokId());

                        // MACS空調遠隔制御結果が存在しない場合
                        } else {

                            // MACS空調遠隔制御結果の登録
                            insertMacsRemcontl(conn, recvBO, group, resultBO.getMacsSeigyosId());
                        }
                    }
                }
            }

            long seigyoGid = setupBO.getSeigyoGid();
            // 取得情報を制御依頼情報から削除（完了）する
            AirconTemptSetupUtil.updateCtrlReqInfoComp(conn, seigyoGid, null, null);

            // 応答電文の編集
            AirconTemptSetupValChgReplyMsgBO msgBO = new AirconTemptSetupValChgReplyMsgBO();

            msgBO.setXferuaNo(new XferuaNo(recvBO.getReUaNo().getValue()));
            msgBO.setClockInfo(recvBO.getClockInfo());
            msgBO.setProcResult(ProcResult.NORMAL);
            msgBO.setErrCd(recvBO.getErrCd());
            msgBO.setSerialChNo(new SerialChNo(recvBO.getChNo().toSerialChNo()));
            msgBO.setShoriNo(recvBO.getShoriNo());
            msgBO.setZoneNo(recvBO.getZoneNo());
            msgBO.setUketuke(recvBO.getUketuke());
            msgBO.setSeigyoGid(new SeigyoGid(seigyoGid));

            // 東西 OPC 識別 CD は MURE/IMRE から受信した電文から (ヘルパーメソッド経由で)
            // 取得します。
            msgBO.setOpcSbtCd(recvBO.getOpcSbtCd());

            // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
            msgBO.setSenderFunctionId(new SenderFunctionId(AirconTemptSetupConstants.FUNCTION_ID));
            msgBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

            if (MHH.isDebug()) {
                MHH.debug("空調温度設定値変更応答電文：" + msgBO.toString());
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
     * <p>[概 要] 温度設定値情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 空調温度設定値情報応答電文の共通項目クラス
     * @return 温度設定値情報
     * @throws SQLException 温度設定値情報の取得に失敗した場合
     * @throws EscapeBusinessComponentException 温度設定値情報の取得に失敗した場合
     */
    private List selectTemptSetupVal(
            DBConnection conn,
            AirconTemptSetupValReplyCommonBO recvBO)
    throws SQLException, EscapeBusinessComponentException {

        TemptSetupValGetBO getBO = new TemptSetupValGetBO();

        String centerDivId = recvBO.getCenterDivId().getValue();    // センタ接続装置ID
        int reUaNo = recvBO.getReUaNo().getValue();                 // RE・UA 番号
        int serialChNo = recvBO.getChNo().toDBValue();              // シリアルチャネル番号
        String zoneNo  = recvBO.getZoneNo().getValue();             // ゾーン番号

        getBO.setCenterDivId(centerDivId);
        getBO.setReUaNo(reUaNo);
        getBO.setSerialChNo(serialChNo);
        getBO.setZoneNo(zoneNo);

        TemptSetupValGetDAO getDAO =
                    new TemptSetupValGetDAO(recvBO.getUserId());

        List ret = (List) getDAO.select(conn, getBO);

        // 該当データなしの場合
        if (ret.isEmpty()) {

            // エラーログ出力
            String table = "E_XFER, E_SOTI, E_SEIGYO_REQ, E_REQUEST";
            StringBuffer key = new StringBuffer();
            key.append("A_CENTER_DIV_ID = ");
            key.append(centerDivId);
            key.append(", A_XFERUA_NO = ");
            key.append(reUaNo);
            key.append(", A_RE_UA_NO = ");
            key.append(reUaNo);
            key.append(", A_SERIAL_CH_NO = ");
            key.append(serialChNo);
            key.append(", A_GENYOU_FLG = ");
            key.append(GenyouFlgConstants.FLAG_ON);
            key.append(", A_IRAI_STS_CD = ");
            key.append(IraiStsCdConstants.REQUEST);
            //CWK2-0121FC2 修正開始
            //AirconTemptSetupLogUtil.writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(),
            //            AirconTemptSetupConstants.ERR_NOTFOUND, new Object[] {table, key.toString()});
            AirconTemptSetupLogUtil.writeWarningLogMsg(FUNCTION_NAME, recvBO.getUserId(),
                        AirconTemptSetupConstants.ERR_NOTFOUND, new Object[] {table, key.toString()});
            //CWK2-0121FC2 修正終了
            throw new EscapeBusinessComponentException();
        }

        return ret;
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
        infoLogHelper.setMessageId(AirconTemptSetupConstants.INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] MACS空調遠隔制御結果の存在チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 空調温度設定値変更応答電文
     * @param unitNo ユニット番号
     * @return シリアル制御結果更新対象
     * @throws SQLException MACS空調遠隔制御結果の取得に失敗した場合
     * @throws EscapeBusinessComponentException MACS空調遠隔制御結果の取得に失敗した場合
     */
    private List selectMACSAirconRemoteCtrlResult(
            DBConnection conn,
            AirconTemptSetupValReplyCommonBO recvBO,
            String unitNo)
    throws SQLException, EscapeBusinessComponentException {

        MACSAirconRemoteCtrlResultExistBO resultBO = new MACSAirconRemoteCtrlResultExistBO();

        String centerDivId = recvBO.getCenterDivId().getValue();    // センタ接続装置ID
        int reUaNo = recvBO.getReUaNo().getValue();                 // RE・UA 番号
        int serialChNo = recvBO.getChNo().toDBValue();              // シリアルチャネル番号
        String zoneNo  = recvBO.getZoneNo().getValue();             // ゾーン番号

        resultBO.setCenterDivId(centerDivId);
        resultBO.setReUaNo(reUaNo);
        resultBO.setSerialChNo(serialChNo);
        resultBO.setZoneNo(zoneNo);
        resultBO.setUnitNo(StringUtil.leftPadding(unitNo, "0", 2));

        MACSAirconRemoteCtrlResultExistDAO resultDAO =
                    new MACSAirconRemoteCtrlResultExistDAO(recvBO.getUserId());

        List ret = (List) resultDAO.select(conn, resultBO);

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
            key.append(", A_GENYOU_FLG = ");
            key.append(GenyouFlgConstants.FLAG_ON);
            key.append(", A_IRAI_STS_CD = ");
            key.append(IraiStsCdConstants.REQUEST);
            //CWK2-0121FC2 修正開始
            //AirconTemptSetupLogUtil.writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(),
            //            AirconTemptSetupConstants.ERR_NOTFOUND, new Object[] {table, key.toString()});
            AirconTemptSetupLogUtil.writeWarningLogMsg(FUNCTION_NAME, recvBO.getUserId(),
                        AirconTemptSetupConstants.ERR_NOTFOUND, new Object[] {table, key.toString()});
            //CWK2-0121FC2 修正終了
            throw new EscapeBusinessComponentException();
        }

        return ret;
    }


    /**
     * <p>[概 要] MACS空調遠隔制御結果の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 空調温度設定値情報応答電文の共通項目クラス
     * @param group 空調温度設定値情報応答電文繰り返し部
     * @param macsSeigyokId MACS空調遠隔制御結果ID
     * @return 更新件数
     * @throws SQLException MACS空調遠隔制御結果の更新に失敗した場合
     */
    private int updateMacsRemcontl(
            DBConnection conn,
            AirconTemptSetupValReplyCommonBO recvBO,
            AirconTemptSetupValInfoReplyCommonGroup group,
            long macsSeigyokId)
    throws SQLException {

        // MACS空調遠隔制御結果を更新する
        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        update.timestampColumn("A_TIME").setValue(recvBO.getClockInfo().toDBValue());
        // エラーコードが正常かつ
        // 受付結果が"設定変更処理中"・"ゾーン通信異常"・"指定ゾーンなし"の場合は
        // コンスタントに保持するエラーコードを設定する
        if (ErrorCdConstants.NORMAL.equals(recvBO.getErrCd().toDBValue())) {
            switch (Integer.parseInt(recvBO.getUketuke().getValue())) {
                case UketukeCdConstants.CHANGE:
                    update.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.SETUP_CHANGING);
                    break;
                case UketukeCdConstants.ZONE_ERROR:
                    update.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.ZONE_CONN_ERROR);
                    break;
                case UketukeCdConstants.ZONE_NONE:
                    update.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.TARGET_ZONE_NONE);
                    break;
                default:
                    update.stringColumn("A_ERROR_CD").setValue(recvBO.getErrCd().toDBValue());
            }
        } else {
            update.stringColumn("A_ERROR_CD").setValue(recvBO.getErrCd().toDBValue());
        }
        update.stringColumn("A_ONDO_SET").setValue(group.getOndoSet().getValue());
        update.stringColumn("A_STE_HUKA_CD").setNull();
        update.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(AirconTemptSetupConstants.FUNCTION_ID);

        where.longColumn("A_MACS_SEIGYOK_ID").equal(macsSeigyokId);

        return SimpleSQLExecuter.update(conn, "E_MACS_REMCONTL_K", update, where, hint, true);
    }


    /**
     * <p>[概 要] MACS空調遠隔制御結果の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 空調温度設定値情報応答電文の共通項目クラス
     * @param group 空調温度設定値情報応答電文繰り返し部
     * @param macsSeigyosId MACS空調遠隔制御1設定ID
     * @return 登録件数
     * @throws SQLException MACS空調遠隔制御結果の登録に失敗した場合
     */
    private int insertMacsRemcontl(
            DBConnection conn,
            AirconTemptSetupValReplyCommonBO recvBO,
            AirconTemptSetupValInfoReplyCommonGroup group,
            long macsSeigyosId)
    throws SQLException {

        // MACS空調遠隔制御結果を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // MACS空調遠隔制御結果ID
        long macsSeigyokId = OracleSequenceGenerator.nextLongValue(conn, "A_MACS_SEIGYOK_ID_SEQ");

        insert.longColumn("A_MACS_SEIGYOK_ID").setValue(macsSeigyokId);
        insert.longColumn("A_MACS_SEIGYOS_ID").setValue(macsSeigyosId);
        insert.timestampColumn("A_TIME").setValue(recvBO.getClockInfo().toDBValue());
        // エラーコードが正常かつ
        // 受付結果が"設定変更処理中"・"ゾーン通信異常"・"指定ゾーンなし"の場合は
        // コンスタントに保持するエラーコードを設定する
        if (ErrorCdConstants.NORMAL.equals(recvBO.getErrCd().toDBValue())) {
            switch (Integer.parseInt(recvBO.getUketuke().getValue())) {
                case UketukeCdConstants.CHANGE:
                    insert.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.SETUP_CHANGING);
                    break;
                case UketukeCdConstants.ZONE_ERROR:
                    insert.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.ZONE_CONN_ERROR);
                    break;
                case UketukeCdConstants.ZONE_NONE:
                    insert.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.TARGET_ZONE_NONE);
                    break;
                default:
                    insert.stringColumn("A_ERROR_CD").setValue(recvBO.getErrCd().toDBValue());
            }
        } else {
            insert.stringColumn("A_ERROR_CD").setValue(recvBO.getErrCd().toDBValue());
        }
        insert.stringColumn("A_ONDO_SET").setValue(group.getOndoSet().getValue());
        insert.stringColumn("A_STE_HUKA_CD").setNull();
        insert.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(AirconTemptSetupConstants.FUNCTION_ID);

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
}

/*
 * $Log: AirconTemptSetupValChgReplyBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
