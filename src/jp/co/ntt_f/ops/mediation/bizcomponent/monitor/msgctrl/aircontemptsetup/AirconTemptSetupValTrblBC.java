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
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.mure.AirconTemptSetupValTrblMsgMACS3BO;
import jp.co.ntt_f.ops.message.eis.mure.AirconTemptSetupValTrblMsgMACS4BO;
import jp.co.ntt_f.ops.message.eis.node.MacsAirconTemptSetupValTrblBO;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 空調温度設定値異常処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 空調温度設定値異常処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09.15 CWK2-0121FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則 初版
 * @author 2006/09/15 内海 淳 CWK2-0121FC2 対応
 */
final class AirconTemptSetupValTrblBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupValTrblBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：空調温度設定値異常処理
     */
    private static final String FUNCTION_NAME = "空調温度設定値異常処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(AirconTemptSetupValTrblBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AirconTemptSetupValTrblBC";

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AirconTemptSetupValTrblBC() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AirconTemptSetupValTrblBC(BusinessComponentContext componentContext) {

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
     * <p>[詳 細] 空調温度設定値異常電文の項目チェックを行います。</p>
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
            if (receivedMessage instanceof AirconTemptSetupValTrblMsgMACS3BO) {
                userId = ((AirconTemptSetupValTrblMsgMACS3BO)receivedMessage).getUserId();
            } else if (receivedMessage instanceof AirconTemptSetupValTrblMsgMACS4BO) {
                userId = ((AirconTemptSetupValTrblMsgMACS4BO)receivedMessage).getUserId();
            }

            // 不正電文の場合は処理異常ログを出力し処理終了
            AirconTemptSetupLogUtil.writeErrorLogMsg(FUNCTION_NAME, userId,
                AirconTemptSetupConstants.ERR_ABNORMAL_MSG_RECEIPT, null);
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] 空調温度設定値異常処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 空調温度設定値異常処理に失敗した場合
     * @throws EscapeBusinessComponentException 空調温度設定値異常処理に失敗した場合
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
                MHH.debug("空調温度設定値異常電文：" + msg.toString());
            }

            String businessId = ((AbstractMureMessage)msg).getBusinessId().getValue();
            if (businessId.equals(AirconTemptSetupConstants.TRBL_BUSINESS_ID_MACS3)) {

                // 空調温度設定値情報応答電文（ＭＡＣＳⅢ）を設定
                recvBO = new AirconTemptSetupValReplyCommonBO
                            ((AirconTemptSetupValTrblMsgMACS3BO)msg);

            } else if (businessId.equals(AirconTemptSetupConstants.TRBL_BUSINESS_ID_MACS4)) {

                // 空調温度設定値情報応答電文（ＭＡＣＳⅣ）を設定
                recvBO = new AirconTemptSetupValReplyCommonBO
                            ((AirconTemptSetupValTrblMsgMACS4BO)msg);
            }
            if (MHH.isDebug()) {
                MHH.debug("共通情報格納オブジェクト：" + recvBO.toString());
            }

            // 遠隔制御設定情報を取得する
            List remcontl = selectSetupBadEntryTargetRemoteCtrl(conn, recvBO);

            SetupBadEntryTargetRemoteCtrlSetupGetBO getBO =
                (SetupBadEntryTargetRemoteCtrlSetupGetBO)remcontl.get(0);

            // MACS空調遠隔制御設定を登録する
            insertMacsRemcontlS(conn, recvBO, getBO);

            // MACS空調遠隔制御結果を登録する
            insertMacsRemcontlK(conn, recvBO, getBO);

            // MACS空調温度設定値異常電文の編集
            MacsAirconTemptSetupValTrblBO sendBO = new MacsAirconTemptSetupValTrblBO();

            sendBO.setSotiId(new SotiId(getBO.getSotiId()));
            sendBO.setZoneNo(recvBO.getZoneNo());

            // 東西 OPC 識別 CD は MURE/IMRE から受信した電文から (ヘルパーメソッド経由で)
            // 取得します。
            sendBO.setOpcSbtCd(recvBO.getOpcSbtCd());

            // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
            sendBO.setSenderFunctionId(new SenderFunctionId(AirconTemptSetupConstants.FUNCTION_ID));
            sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

            if (MHH.isDebug()) {
                MHH.debug("空調温度設定値異常電文：" + sendBO.toString());
            }
            // 監視サーバへ電文を送信
            sendToMonitoringServer(recvBO.getIpAddress(), sendBO);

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
        infoLogHelper.setMessageId(AirconTemptSetupConstants.INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 設定不可登録対象遠隔制御設定を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 空調温度設定値異常電文の共通項目クラス
     * @return 設定不可登録対象遠隔制御設定
     * @throws SQLException 設定不可登録対象遠隔制御設定の取得に失敗した場合
     * @throws EscapeBusinessComponentException 設定不可登録対象遠隔制御設定の取得に失敗した場合
     */
    private List selectSetupBadEntryTargetRemoteCtrl(
            DBConnection conn,
            AirconTemptSetupValReplyCommonBO recvBO)
    throws SQLException, EscapeBusinessComponentException {

        SetupBadEntryTargetRemoteCtrlSetupGetBO getBO =
                            new SetupBadEntryTargetRemoteCtrlSetupGetBO();

        String centerDivId = recvBO.getCenterDivId().getValue();    // センタ接続装置ID
        int xferuaNo = recvBO.getReUaNo().getValue();               // 情報転送装置UA
        int serialChNo = recvBO.getChNo().toDBValue();              // シリアルチャネル番号

        getBO.setCenterDivId(centerDivId);
        getBO.setXferuaNo(xferuaNo);
        getBO.setSerialChNo(serialChNo);

        SetupBadEntryTargetRemoteCtrlSetupGetDAO getDAO =
                    new SetupBadEntryTargetRemoteCtrlSetupGetDAO(recvBO.getUserId());

        List ret = (List) getDAO.select(conn, getBO);

        // 該当データなしの場合
        if (ret.isEmpty()) {

            // エラーログ出力
            String table = "E_XFER, E_SOTI, E_REMCONTL, E_MACS_REMCONTL_S";
            StringBuffer key = new StringBuffer();
            key.append("A_CENTER_DIV_ID = ");
            key.append(centerDivId);
            key.append(", A_XFERUA_NO = ");
            key.append(xferuaNo);
            key.append(", A_SERIAL_CH_NO = ");
            key.append(serialChNo);
            key.append(", A_GENYOU_FLG = ");
            key.append(GenyouFlgConstants.FLAG_ON);
            key.append(", A_CONTL_KBN = ");
            key.append(ContlKbnCdConstants.TEMPT_CHANGE);
            key.append(", A_JIKKOU_DT <= SYSDATE");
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
     * <p>[概 要] MACS空調遠隔制御設定の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 空調温度設定値異常電文の共通項目クラス
     * @param getBO 設定不可登録対象遠隔制御設定
     * @return 更新件数
     * @throws SQLException MACS空調遠隔制御設定の登録に失敗した場合
     */
    private int insertMacsRemcontlS(
            DBConnection conn,
            AirconTemptSetupValReplyCommonBO recvBO,
            SetupBadEntryTargetRemoteCtrlSetupGetBO getBO)
    throws SQLException {

        // MACS空調遠隔制御設定を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // MACS空調遠隔制御設定ID
        long macsSeigyosId = OracleSequenceGenerator.nextLongValue(conn, "A_MACS_SEIGYOS_ID_SEQ");
        getBO.setMacsSeigyosId(macsSeigyosId);

        insert.longColumn("A_MACS_SEIGYOS_ID").setValue(macsSeigyosId);
        insert.longColumn("A_ENKSE_ID").setValue(getBO.getEnkseId());
        insert.stringColumn("A_ZONE_NO").setValue(recvBO.getZoneNo().getValue());
        insert.stringColumn("A_UNIT_NO").setValue(AirconTemptSetupConstants.UNIT_NO);
        insert.stringColumn("A_SEIGYOKOMOKU").setValue(getBO.getSeigyokomoku());
        insert.intColumn("A_SEIGYO_NO").setValue(AirconTemptSetupConstants.INT_INIT);
        insert.stringColumn("A_ONDO_SET").setNull();
        insert.intColumn("A_UNTN_CD").setNull();
        insert.stringColumn("A_SITU_ONDO_MAE").setValue(getBO.getSituOndoMae());
        insert.stringColumn("A_ONDO_MAE_S").setValue(getBO.getOndoMaeS());
        insert.stringColumn("A_ONDO_MAE_H").setValue(getBO.getOndoMaeH());
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(AirconTemptSetupConstants.FUNCTION_ID);

        return SimpleSQLExecuter.insert(conn, "E_MACS_REMCONTL_S", insert, hint);
    }


    /**
     * <p>[概 要] MACS空調遠隔制御結果の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 空調温度設定値異常電文の共通項目クラス
     * @param getBO 設定不可登録対象遠隔制御設定
     * @return 登録件数
     * @throws SQLException MACS空調遠隔制御結果の登録に失敗した場合
     */
    private int insertMacsRemcontlK(
            DBConnection conn,
            AirconTemptSetupValReplyCommonBO recvBO,
            SetupBadEntryTargetRemoteCtrlSetupGetBO getBO)
    throws SQLException {

        // MACS空調遠隔制御結果を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // MACS空調遠隔制御結果ID
        long macsSeigyokId = OracleSequenceGenerator.nextLongValue(conn, "A_MACS_SEIGYOK_ID_SEQ");

        insert.longColumn("A_MACS_SEIGYOK_ID").setValue(macsSeigyokId);
        insert.longColumn("A_MACS_SEIGYOS_ID").setValue(getBO.getMacsSeigyosId());
        insert.timestampColumn("A_TIME").setValue(recvBO.getClockInfo().toDBValue());
        insert.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.AIRCON_TEMPT_SETUP_ERROR);
        insert.stringColumn("A_ONDO_SET").setNull();
        insert.stringColumn("A_STE_HUKA_CD").setValue(recvBO.getSteHukaCd().getValue());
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
 * $Log: AirconTemptSetupValTrblBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
