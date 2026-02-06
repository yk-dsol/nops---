package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.mure.BusinessId;
import jp.co.ntt_f.ops.base.message.eis.items.mure.ReId;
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
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimerReqBC;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.MessageSendBO;
import jp.co.ntt_f.ops.message.eis.common.items.ChNo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.mure.AirconTemptSetupValGetMsgBO;
import jp.co.ntt_f.ops.message.eis.node.AirconTemptSetupValChgReplyMsgBO;
import jp.co.ntt_f.ops.message.eis.node.AirconTemptSetupValGetReplyMsgBO;
import jp.co.ntt_f.ops.message.eis.node.AirconTemptSetupValGetReqMsgBO;
import jp.co.ntt_f.ops.message.eis.node.items.SeigyoGid;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;


/**
 * <p>[概 要] 空調温度設定値取得依頼処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 空調温度設定値取得依頼処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/21 CWK2-0079 PT2 対応。
 *            2006/09/15 CWK2-0098FC2,CWK2-0121FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則 初版
 * @author 2006/06/21 梅崎 聡 CWK2-0079 PT2 故障対応
 * @author 2006/09/15 内海 淳 CWK2-0098FC2,CWK2-0121FC2 対応
 */
final class AirconTemptSetupValGetReqBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupValGetReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：空調温度設定値取得依頼処理
     */
    private static final String FUNCTION_NAME = "空調温度設定値取得依頼処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(AirconTemptSetupValGetReqBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AirconTemptSetupValGetReqBC";

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AirconTemptSetupValGetReqBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AirconTemptSetupValGetReqBC(BusinessComponentContext componentContext) {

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
        infoLogHelper.setMessageId(AirconTemptSetupConstants.INFO_START);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();

    }


    /**
     * <p>[概 要] 空調温度設定値取得依頼処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 空調温度設定値取得依頼処理に失敗した場合
     * @throws EscapeBusinessComponentException 空調温度設定値取得依頼処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 空調温度設定値取得要求電文
        AirconTemptSetupValGetReqMsgBO recvBO = (AirconTemptSetupValGetReqMsgBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("空調温度設定値取得要求電文：" + recvBO.toString());
        }

        DBConnection conn = null;

        TemptSetupValGetBO getBO = null;

        try {

            // ＤＢコネクションの取得
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 空調温度設定値取得依頼電文作成
            AirconTemptSetupValGetMsgBO sendMureBO = new AirconTemptSetupValGetMsgBO();

            // 制御依頼情報の取得
            List ctrlReqInfo = selectCtrlReqInfo(conn, recvBO);

            getBO = (TemptSetupValGetBO)ctrlReqInfo.get(0);
            if (getBO.getOndgId() == NullValueConstants.LONG_NULL) {
                if (MHH.isDebug()) {
                    MHH.debug("温度情報グループなし場合(温度設定値取得終了要求処理による温度情報グループ削除)");
                }

                long seigyoGid = getBO.getSeigyoGid();

                // 取得情報を制御依頼情報から削除（完了）する
                AirconTemptSetupUtil.updateCtrlReqInfoComp(conn, seigyoGid, null, null);

                // 応答電文を編集する
                AirconTemptSetupValChgReplyMsgBO msgBO = new AirconTemptSetupValChgReplyMsgBO();

                msgBO.setProcResult(ProcResult.NORMAL);
                msgBO.setErrCd(ErrCd.NORMAL);
                msgBO.setSeigyoGid(new SeigyoGid(seigyoGid));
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
                return;
            }

            // 空調温度設定値取得依頼電文の編集
            editSendMsg(conn, recvBO, sendMureBO);

            if (MHH.isDebug()) {
                MHH.debug("空調温度設定値取得依頼電文：" + sendMureBO.toString());
            }

            // MURE/IMREへ電文送信
            sendToMureIndirectly(recvBO.getCenterDivId().getValue(), sendMureBO);

            // 送信正常
            // 応答受信タイムアウト通知電文作成
            ReplyRecvTimeoutNoticeBO timeoutBO = new ReplyRecvTimeoutNoticeBO();
            timeoutBO.setUserId(recvBO.getUserId());
            timeoutBO.setOpcSbtCd(recvBO.getOpcSbtCd().getValue());
            timeoutBO.setOprtCd(ReplyRecvConstants.OPRT_CD_AIRCON_TEMPT_GET);
            timeoutBO.setCenterDivId(recvBO.getCenterDivId().getValue());
            timeoutBO.setXferuaNo(recvBO.getXferuaNo().getValue());
            timeoutBO.setSerialChNo(recvBO.getSerialChNo().getValue());
            timeoutBO.setSeigyoGid(getBO.getSeigyoGid());
            timeoutBO.setSeigyoMdt(getBO.getSeigyoMdt());
            timeoutBO.setTimerReqTime(new Timestamp(System.currentTimeMillis()));
            timeoutBO.setTimeoutBC(new AirconTemptSetupReplyRetryTimeoutBC());
            context.put(ReplyRecvTimeoutNoticeBO.PARAM_KEY, timeoutBO);

            // 応答受信タイマ依頼処理
            IBusinessComponent bc = new ReplyRecvTimerReqBC(context);
            bc.action();

        } catch (ComwareEisConnectionException connEx) {
            //CWK2-0098FC2 修正開始
            //writeFatalErrorLog(recvBO.getUserId(),
            //                AirconTemptSetupConstants.ERR_COMMUNICATION,
            //                new String[] {"通信サーバ～ＭＵＲＥ"},
            //                connEx);
            writeWarningLog(recvBO.getUserId(),
                            AirconTemptSetupConstants.ERR_COMMUNICATION,
                            new String[] {"通信サーバ～ＭＵＲＥ"},
                            connEx);
            //CWK2-0098FC2 修正終了

            try {

                String zoneNo = recvBO.getZoneNo().getValue();
                String sotiId = getBO.getSotiId();
                long ondgId = getBO.getOndgId();

                // CWK2-0079 PT2 追加開始
                String userId = recvBO.getUserId();

                // 温度情報グループレコードロック
                int lockCnt = lockTemptInfoGroup(conn, userId, ondgId);

                if (lockCnt > 0) {
                // CWK2-0079 PT2 追加終了

                // 温度情報へエラーの削除
                deleteTemptInfoErr(conn, zoneNo, ondgId);

                // 温度情報へエラーの登録
                insertTemptInfoErr(conn, zoneNo, ondgId, sotiId);

                // CWK2-0079 PT2 追加開始
                }
                // CWK2-0079 PT2 追加終了

                long seigyoGid = getBO.getSeigyoGid();
                String seigyoMdt = getBO.getSeigyoMdt();

                // 取得情報を制御依頼情報から削除（完了）する
                AirconTemptSetupUtil.updateCtrlReqInfoComp(conn, seigyoGid, seigyoMdt, zoneNo);

                // 応答電文を編集する
                AirconTemptSetupValGetReplyMsgBO msgBO = new AirconTemptSetupValGetReplyMsgBO();

                msgBO.setProcResult(ProcResult.NORMAL);
                msgBO.setErrCd(ErrCd.NORMAL);
                msgBO.setSeigyoGid(new SeigyoGid(seigyoGid));

                if (MHH.isDebug()) {
                    MHH.debug("空調温度設定値取得応答電文：" + msgBO.toString());
                }

                // 業務サーバ返信処理用電文の編集
                MessageSendBO sendBO = new MessageSendBO();
                sendBO.setUserId(recvBO.getUserId());
                sendBO.setMessage(msgBO);
                msgBO.setOpcSbtCd(recvBO.getOpcSbtCd());

                // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
                msgBO.setSenderFunctionId(new SenderFunctionId(AirconTemptSetupConstants.FUNCTION_ID));
                msgBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                // 業務サーバ返信処理用電文をコンテキストに設定する。
                context.put(MessageSendBO.PARAM_KEY, sendBO);

            } catch (SQLException e) {

                // データベース異常
                throw new BusinessComponentException(e.getMessage(), e);
            }

            // Exception は throw しない。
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
        infoLogHelper.setMessageId(AirconTemptSetupConstants.INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 空調温度設定値取得依頼電文の編集を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 空調温度設定値取得要求電文
     * @param sendBO 空調温度設定値取得依頼電文
     * @throws SQLException 汎用コードマスタの取得に失敗した場合
     * @throws EscapeBusinessComponentException 汎用コードマスタの取得に失敗した場合
     */
    private void editSendMsg(
            DBConnection conn,
            AirconTemptSetupValGetReqMsgBO recvBO,
            AirconTemptSetupValGetMsgBO sendBO)
    throws SQLException, EscapeBusinessComponentException {

        BusinessId businessId = null;
        ReId reId = null;

        // 汎用コードマスタより装置区分の判定情報を取得する
        String codeProp1 = MultipurpCodeManager.getMultipurpCode(conn,
                                MultipurpCodeManager.MACS_EQUIPMENT_JUDGE_KBN,
                                String.valueOf(recvBO.getSotiKbnCd().getValue()),
                                MultipurpCodeManager.CODE_PROP1);

        // コード属性１が「ＭＡＣＳⅢ」の場合
        if (AirconTemptSetupConstants.MACS3.equals(codeProp1)) {

            businessId = new BusinessId(AirconTemptSetupConstants.INFOREQ_BUSINESS_ID_MACS3);
            reId = new ReId(AirconTemptSetupConstants.INFOREQ_RE_ID_MACS3);

        // コード属性１が「ＭＡＣＳⅣ」の場合
        } else if (AirconTemptSetupConstants.MACS4.equals(codeProp1)) {

            businessId = new BusinessId(AirconTemptSetupConstants.INFOREQ_BUSINESS_ID_MACS4);
            reId = new ReId(AirconTemptSetupConstants.INFOREQ_RE_ID_MACS4);

        // 上記以外
        } else {

            // エラーログ出力
            String table = "E_MULTIPURP_CODE";
            StringBuffer key = new StringBuffer();
            key.append("A_MULTCODE_ID = ");
            key.append(MultipurpCodeManager.MACS_EQUIPMENT_JUDGE_KBN);
            key.append(", A_CODE_PROP =");
            key.append(recvBO.getSotiKbnCd().getValue());
            AirconTemptSetupLogUtil.writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(),
                        AirconTemptSetupConstants.ERR_NOTFOUND, new Object[] {table, key.toString()});
            throw new EscapeBusinessComponentException();
        }

        sendBO.setBusinessId(businessId);
        sendBO.setReId(reId);

        // RE・UA 番号
        sendBO.setReUaNo(new REUANo(recvBO.getXferuaNo().getValue()));

        // チャネル番号
        sendBO.setChNo(new ChNo((recvBO.getSerialChNo().getValue())));

        // 処理番号
        sendBO.setShoriNo(recvBO.getShoriNo());

        // ゾーン番号
        sendBO.setZoneNo(recvBO.getZoneNo());
    }


    /**
     * <p>[概 要] 制御依頼情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 空調温度設定値取得要求電文
     * @return 制御依頼情報
     * @throws EscapeBusinessComponentException 制御依頼情報の取得に失敗した場合
     * @throws SQLException 制御依頼情報の取得に失敗した場合
     */
    private List selectCtrlReqInfo(
            DBConnection conn,
            AirconTemptSetupValGetReqMsgBO recvBO)
    throws EscapeBusinessComponentException,
           SQLException {

        TemptSetupValGetBO getBO = new TemptSetupValGetBO();

        String centerDivId = recvBO.getCenterDivId().getValue();    // センタ接続装置ID
        int reUaNo = recvBO.getXferuaNo().getValue();               // RE・UA 番号
        int serialChNo = recvBO.getSerialChNo().getValue();         // シリアルチャネル番号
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
        insert.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_COMM_ERROR);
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
 * $Log: AirconTemptSetupValGetReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
