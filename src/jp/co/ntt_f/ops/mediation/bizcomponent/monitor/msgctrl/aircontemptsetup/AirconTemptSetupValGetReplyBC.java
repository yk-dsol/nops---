package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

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
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
// CWK2-0079 PT2 削除開始
//import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0079 PT2 削除終了
import jp.co.ntt_f.ops.common.constants.UketukeCdConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup.AirconTemptSetupValReplyCommonBO.AirconTemptSetupValInfoReplyCommonGroup;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.MessageSendBO;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.mure.AirconTemptSetupValGetReplyMsgMACS3BO;
import jp.co.ntt_f.ops.message.eis.mure.AirconTemptSetupValGetReplyMsgMACS4BO;
import jp.co.ntt_f.ops.message.eis.node.AirconTemptSetupValGetReplyMsgBO;
import jp.co.ntt_f.ops.message.eis.node.items.SeigyoGid;
import jp.co.ntt_f.ops.message.eis.node.items.SerialChNo;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 空調温度設定値取得応答処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 空調温度設定値取得応答処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/21 CWK2-0079 PT2 対応。
 *            2006/09/15 CWK2-0121FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則 初版
 * @author 2006/06/21 梅崎 聡 CWK2-0079 PT2 故障対応
 * @author 2006/09/15 内海 淳 CWK2-0121FC2 対応
 */
final class AirconTemptSetupValGetReplyBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupValGetReplyBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：空調温度設定値取得応答処理
     */
    private static final String FUNCTION_NAME = "空調温度設定値取得応答処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(AirconTemptSetupValGetReplyBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AirconTemptSetupValGetReplyBC";

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * エラーコード(NORMAL) です。
     */
    private static final String ERROR_CD_NORMAL = "0000";

    /**
     * 状態情報(空調機なし) です。
     */
    private static final String AIRCON_NONE = "0";

    /**
     * 最大ゾーン番号です。
     */
    private static final int INT_MAX_ZONE_NO = 5;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AirconTemptSetupValGetReplyBC() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AirconTemptSetupValGetReplyBC(BusinessComponentContext componentContext) {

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
     * <p>[詳 細] 空調温度設定値取得応答電文の項目チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        IValidatable receivedMessage = (IValidatable) context
        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        AbstractMureMessage msg = (AbstractMureMessage) receivedMessage;
        ProcResult result = ProcResult.NULL;
        boolean isMacs3 = false;
        if (receivedMessage instanceof AirconTemptSetupValGetReplyMsgMACS3BO) {
            isMacs3 = true;
            result = ((AirconTemptSetupValGetReplyMsgMACS3BO)msg).getProcResult();
        } else if (receivedMessage instanceof AirconTemptSetupValGetReplyMsgMACS4BO) {
            result = ((AirconTemptSetupValGetReplyMsgMACS4BO)msg).getProcResult();
        }

        if (result.isNormal()) {
            if (!receivedMessage.isValid()) {
                if (isMacs3) {
                    // 不正電文の場合は処理異常ログを出力し処理終了
                    AirconTemptSetupLogUtil.writeErrorLogMsg(FUNCTION_NAME,
                        ((AirconTemptSetupValGetReplyMsgMACS3BO) receivedMessage).getUserId(),
                        AirconTemptSetupConstants.ERR_ABNORMAL_MSG_RECEIPT, null);
                } else {
                    // 不正電文の場合は処理異常ログを出力し処理終了
                    AirconTemptSetupLogUtil.writeErrorLogMsg(FUNCTION_NAME,
                        ((AirconTemptSetupValGetReplyMsgMACS4BO) receivedMessage).getUserId(),
                        AirconTemptSetupConstants.ERR_ABNORMAL_MSG_RECEIPT, null);
                }
                throw new EscapeBusinessComponentException();
            }
        } else {
            if (isMacs3) {
                AirconTemptSetupValGetReplyMsgMACS3BO recvBO =
                        (AirconTemptSetupValGetReplyMsgMACS3BO) receivedMessage;
                if (!recvBO.getCommonHeader().isValid()
                        || !recvBO.getReUaNo().isValid()
                        || !recvBO.getClockInfo().isValid()
                        || !recvBO.getProcResult().isValid()
                        || !recvBO.getErrCd().isValid()
                        || !recvBO.getChNo().isValid()
                        || !recvBO.getShoriNo().isValid()
                        || !recvBO.getZoneNo().isValid()) {
                    // 不正電文の場合は処理異常ログを出力し処理終了
                    AirconTemptSetupLogUtil.writeErrorLogMsg(FUNCTION_NAME,
                        ((AirconTemptSetupValGetReplyMsgMACS3BO) receivedMessage).getUserId(),
                        AirconTemptSetupConstants.ERR_ABNORMAL_MSG_RECEIPT, null);
                    throw new EscapeBusinessComponentException();
                }
            } else {
                AirconTemptSetupValGetReplyMsgMACS4BO recvBO =
                        (AirconTemptSetupValGetReplyMsgMACS4BO) receivedMessage;
                if (!recvBO.getCommonHeader().isValid()
                        || !recvBO.getReUaNo().isValid()
                        || !recvBO.getClockInfo().isValid()
                        || !recvBO.getProcResult().isValid()
                        || !recvBO.getErrCd().isValid()
                        || !recvBO.getChNo().isValid()
                        || !recvBO.getShoriNo().isValid()
                        || !recvBO.getZoneNo().isValid()) {
                    // 不正電文の場合は処理異常ログを出力し処理終了
                    AirconTemptSetupLogUtil.writeErrorLogMsg(FUNCTION_NAME,
                        ((AirconTemptSetupValGetReplyMsgMACS4BO) receivedMessage).getUserId(),
                        AirconTemptSetupConstants.ERR_ABNORMAL_MSG_RECEIPT, null);
                    throw new EscapeBusinessComponentException();
                }
            }
        }
    }


    /**
     * <p>[概 要] 空調温度設定値取得応答処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 空調温度設定値取得応答処理に失敗した場合
     * @throws EscapeBusinessComponentException 空調温度設定値取得応答処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        // 共通情報格納オブジェクト
        AirconTemptSetupValReplyCommonBO recvBO = null;

        try {
            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 電文取得
            IEisMessage msg = (IEisMessage)context.get
                                        (IEisMessage.RECEIVED_MESSAGE_KEY);

            String businessId = ((AbstractMureMessage)msg).getBusinessId().getValue();
            if (businessId.equals(AirconTemptSetupConstants.INFOREPLY_BUSINESS_ID_MACS3)) {

                // 空調温度設定値情報応答電文（ＭＡＣＳⅢ）を設定
                recvBO = new AirconTemptSetupValReplyCommonBO
                            ((AirconTemptSetupValGetReplyMsgMACS3BO)msg);

            } else if (businessId.equals(AirconTemptSetupConstants.INFOREPLY_BUSINESS_ID_MACS4)) {

                // 空調温度設定値情報応答電文（ＭＡＣＳⅣ）を設定
                recvBO = new AirconTemptSetupValReplyCommonBO
                            ((AirconTemptSetupValGetReplyMsgMACS4BO)msg);
            }

            // 温度情報En(E_ONDO)検索用に、温度情報グループID・監視装置ID等を取得
            List temptSetup = selectTemptSetupVal(conn, recvBO);
            TemptSetupValGetBO setupBO = (TemptSetupValGetBO)temptSetup.get(0);
            AirconTemptSetupValInfoReplyCommonGroup group = null;

            // CWK2-0079 PT2 修正開始
//          // 温度情報グループIDが存在する場合の処理
//          // (温度情報グループIDが存在しない場合は処理せず、エラーとしない)
//          if (setupBO.getOndgId() != NullValueConstants.LONG_NULL) {

            // 温度情報グループレコードロック
            int lockCnt = lockTemptInfoGroup(conn, recvBO.getUserId(), setupBO.getOndgId());

            if (lockCnt > 0) {
            // CWK2-0079 PT2 修正終了

                // 対象ゾーンの温度情報(E_ONDO)を削除
                deleteTemptSetupValGet(conn, recvBO, setupBO);

                // 対象ゾーンへの温度情報(E_ONDO)登録処理
                // MURE応答電文の処理結果チェック
                if (recvBO.getProcResult().isNormal()) {

                    // MURE応答電文の処理結果が正常の場合
                    if (recvBO.getGroupList().size() != 0) {
                        // MURE応答電文から取得した温度情報リストをもとにE_ONDOへの登録を行う。
                        for (int i = 0; i < recvBO.getGroupList().size(); i++) {
                            // 該当ユニットのデータをMURE応答電文から取得する
                            group = (AirconTemptSetupValInfoReplyCommonGroup) recvBO.getGroupList().get(i);

                            if (UketukeCdConstants.NORMAL != Integer.parseInt(recvBO.getUketuke().getValue())
                                    || !AIRCON_NONE.equals(group.getJyotaiCd().getValue())) {
                                // 温度情報の登録
                                insertTemptSetupValGet(conn, recvBO, group, setupBO, String.valueOf(i + 1));
                            }
                        }
                    } else {
                        // MUREからの応答電文に温度グループが存在しない場合
                        // ユニット番号"00"で温度情報を1件登録する
                        insertTemptSetupValGet(conn, recvBO, null, setupBO, AirconTemptSetupConstants.UNIT_NO);
                    }
                // 処理結果が異常の場合
                } else {
                    String zoneNo = recvBO.getZoneNo().getValue();
                    String sotiId = setupBO.getSotiId();
                    long ondgId = setupBO.getOndgId();
                    String errCd = recvBO.getErrCd().toDBValue();
                    // 温度情報へエラーの登録
                    insertTemptDefault(conn, zoneNo, ondgId, sotiId, errCd);
                }
            }

            long seigyoGid = setupBO.getSeigyoGid();
            String seigyoMdt = setupBO.getSeigyoMdt();
            String zoneNo = recvBO.getZoneNo().getValue();
            // 取得情報を制御依頼情報から削除（完了）する
            AirconTemptSetupUtil.updateCtrlReqInfoComp(conn, seigyoGid, seigyoMdt, zoneNo);

            // 応答電文の編集
            AirconTemptSetupValGetReplyMsgBO msgBO = new AirconTemptSetupValGetReplyMsgBO();
            msgBO.setXferuaNo(new XferuaNo(recvBO.getReUaNo().getValue()));
            msgBO.setClockInfo(recvBO.getClockInfo());
            msgBO.setProcResult(ProcResult.NORMAL);
            msgBO.setErrCd(recvBO.getErrCd());
            msgBO.setSerialChNo(new SerialChNo(recvBO.getChNo().toSerialChNo()));
            msgBO.setShoriNo(recvBO.getShoriNo());
            msgBO.setSeigyoGid(new SeigyoGid(seigyoGid));

            // 東西 OPC 識別 CD は MURE/IMRE から受信した電文から (ヘルパーメソッド経由で)
            // 取得します。
            msgBO.setOpcSbtCd(recvBO.getOpcSbtCd());

            // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
            msgBO.setSenderFunctionId(new SenderFunctionId(AirconTemptSetupConstants.FUNCTION_ID));
            msgBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

            if (MHH.isDebug()) {
                MHH.debug("空調温度設定値取得応答電文：" + msgBO.toString());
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
     * <p>[概 要] 温度情報の削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 空調温度設定値情報応答電文の共通項目クラス
     * @param setupBO 温度設定値取得結果
     * @return 削除件数
     * @throws SQLException 温度情報の削除に失敗した場合
     */
    private int deleteTemptSetupValGet(
            DBConnection conn,
            AirconTemptSetupValReplyCommonBO recvBO,
            TemptSetupValGetBO setupBO)
    throws SQLException {

        // 温度情報を削除する
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);

        // 温度情報グループID
        long ondgId = setupBO.getOndgId();
        // ゾーン番号
        String zoneNo = recvBO.getZoneNo().getValue();

        where.longColumn("A_ONDG_ID").equal(ondgId);
        where.stringColumn("A_ZONE_NO").equal(zoneNo);

        return SimpleSQLExecuter.delete(conn, "E_ONDO", where, hint);
    }

    /**
     * <p>[概 要] 指定ゾーン以降の温度情報の削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 空調温度設定値情報応答電文の共通項目クラス
     * @param setupBO 温度設定値取得結果
     * @return 削除件数
     * @throws SQLException 温度情報の削除に失敗した場合
     */
    private int deleteAfterTemptSetupValGet(
            DBConnection conn,
            AirconTemptSetupValReplyCommonBO recvBO,
            TemptSetupValGetBO setupBO)
    throws SQLException {

        // 温度情報を削除する
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);

        // 温度情報グループID
        long ondgId = setupBO.getOndgId();
        // ゾーン番号
        String zoneNo = recvBO.getZoneNo().getValue();

        where.longColumn("A_ONDG_ID").equal(ondgId);
        where.stringColumn("A_ZONE_NO").greaterThan(zoneNo);

        return SimpleSQLExecuter.delete(conn, "E_ONDO", where, hint);
    }

    /**
     * <p>[概 要] 温度情報の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 空調温度設定値情報応答電文の共通項目クラス
     * @param group 空調温度設定値情報応答電文繰り返し部
     * @param setupBO 温度設定値取得結果
     * @param unitNo MACS空調ユニット番号
     * @return 登録件数
     * @throws SQLException 温度情報の登録に失敗した場合
     */
    private int insertTemptSetupValGet(
            DBConnection conn,
            AirconTemptSetupValReplyCommonBO recvBO,
            AirconTemptSetupValInfoReplyCommonGroup group,
            TemptSetupValGetBO setupBO,
            String unitNo)
    throws SQLException {

        // 温度情報を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // 温度情報ID
        long ondId = OracleSequenceGenerator.nextLongValue(conn, "A_OND_ID_SEQ");
        // 温度情報グループID
        long ondgId = setupBO.getOndgId();
        // 監視装置ID
        String sotiId = setupBO.getSotiId();
        // 時計情報
        Timestamp clockInfo = recvBO.getClockInfo().toDBValue();
        // エラーCD
        String errCd = recvBO.getErrCd().toDBValue();
        // ゾーン番号
        String zoneNo = recvBO.getZoneNo().getValue();
        // 受付結果CD
        int uketukeCd = Integer.parseInt(recvBO.getUketuke().getValue());
        // 室内温度
        String ondo = recvBO.getOndo().getValue();

        // 状態情報CD(groupがnullの場合は初期値を設定)
        int jyotaiCd = AirconTemptSetupConstants.INT_INIT;
        if (group != null) {
            jyotaiCd = Integer.parseInt(group.getJyotaiCd().getValue());
        }
        // 運転モードCD
        int untnCd = AirconTemptSetupConstants.INT_INIT;
        // 温度設定値
        String ondoSetS = null;
        String ondoSetH = null;
        if (recvBO.isMacs3()) {
            // 温度設定値(groupがnullの場合は初期値を設定)
            if (group != null) {
                 ondoSetS = group.getOndoSet().getValue();
            }
        } else {
            untnCd = Integer.parseInt(recvBO.getUntnCd().getValue());
            // 温度設定値(groupがnullの場合は初期値を設定)
            if (group != null) {
                ondoSetS = group.getOndoSetS().getValue();
                ondoSetH = group.getOndoSetH().getValue();
            }
        }

        insert.longColumn("A_OND_ID").setValue(ondId);
        insert.longColumn("A_ONDG_ID").setValue(ondgId);
        insert.stringColumn("A_SOTI_ID").setValue(sotiId);
        insert.timestampColumn("A_TIME").setValue(clockInfo);
        insert.stringColumn("A_ERROR_CD").setValue(errCd);
        insert.stringColumn("A_ZONE_NO").setValue(zoneNo);
        insert.stringColumn("A_UNIT_NO").setValue(StringUtil.leftPadding(unitNo, "0", 2));
        insert.intColumn("A_UKETUKE_CD").setValue(uketukeCd);
        insert.stringColumn("A_ONDO").setValue(ondo);
        insert.intColumn("A_JYOTAI_CD").setValue(jyotaiCd);
        insert.intColumn("A_UNTN_CD").setValue(untnCd);
        insert.stringColumn("A_ONDO_SET_S").setValue(ondoSetS);
        if (recvBO.isMacs3()) {
            insert.stringColumn("A_ONDO_SET_H").setNull();
        } else {
            insert.stringColumn("A_ONDO_SET_H").setValue(ondoSetH);
        }
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(AirconTemptSetupConstants.FUNCTION_ID);


        return SimpleSQLExecuter.insert(conn, "E_ONDO", insert, hint);
    }

    /**
     * <p>[概 要] 温度情報のエラー登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param zoneNo ゾーン番号
     * @param ondgId 温度情報グループID
     * @param sotiId 監視装置ID
     * @param errCd エラーCD
     * @return 登録件数
     * @throws SQLException 温度情報の登録に失敗した場合
     */
    private int insertTemptDefault(
            DBConnection conn,
            String zoneNo,
            long ondgId,
            String sotiId,
            String errCd)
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
        insert.stringColumn("A_ERROR_CD").setValue(errCd);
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
 * $Log: AirconTemptSetupValGetReplyBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
