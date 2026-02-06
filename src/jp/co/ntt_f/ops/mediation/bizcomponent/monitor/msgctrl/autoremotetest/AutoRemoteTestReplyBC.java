package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.autoremotetest;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.retry.RetryConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.retry.RetryReqBC;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.retry.RetryTimeoutNoticeBO;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.mure.AutoRemoteTestReplyBO;
import jp.co.ntt_f.ops.message.eis.node.AutoRemoteTestCollectReplyBO;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.SerialChNo;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
// CWK2-0122FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;


/**
 * <p>[概 要] 自動遠隔試験応答処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 自動遠隔試験応答処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/17 CWK2-0042 FC 対応。
 *            2006/09/15 CWK2-0099 FC2, CWK2-0122 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/05/17 野崎 啓史 CWK2-0042 FC 故障対応
 * @author 2006/09/15 野崎 啓史 CWK2-0099 FC2, CWK2-0122 FC2 故障対応
 */
final class AutoRemoteTestReplyBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestReplyBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1858";

    /**
     * 実行機能名（処理名）：自動遠隔試験応答処理
     */
    private static final String FUNCTION_NAME = "自動遠隔試験応答処理";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 不正電文受信のメッセージIDです。
     */
    private static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * 通信異常（接続異常）のメッセージＩＤです。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * 該当データなしのメッセージIDです。
     */
    private static final String ERR_NOTFOUND = "LZ00108";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(AutoRemoteTestReplyBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AutoRemoteTestReplyBC";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoRemoteTestReplyBC() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AutoRemoteTestReplyBC(BusinessComponentContext componentContext) {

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
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 自動遠隔試験応答電文の項目チェックを行います。</p>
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
            writeErrorLogMsg(FUNCTION_NAME, ((AutoRemoteTestReplyBO) receivedMessage).getUserId(),
                ERR_ABNORMAL_MSG_RECEIPT, null);
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] 自動遠隔試験応答処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 自動遠隔試験応答処理に失敗した場合
     * @throws EscapeBusinessComponentException 自動遠隔試験応答処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 自動遠隔試験応答電文取得
        AutoRemoteTestReplyBO recvBO = (AutoRemoteTestReplyBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("自動遠隔試験応答電文：" + recvBO.toString());
        }

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 情報転送装置を取得
            List infoTransEquip = selectInfoTransEquipTableGet(conn, recvBO);

            // 該当データなしの場合
            if (infoTransEquip.isEmpty()) {

                String centerDivId = recvBO.getCenterDivId().getValue();    // センタ接続装置ID
                int reUANo = recvBO.getReUaNo().getValue();                 // RE・UA 番号
                int chNo = recvBO.getChNo().toDBValue();                    // チャネル番号

                // エラーログ出力
                String table = "E_XFER, E_SOTI, E_REQUEST, E_AUTO_REMSIKEN";
                StringBuffer key = new StringBuffer();
                key.append("A_CENTER_DIV_ID = ");
                key.append(centerDivId);
                key.append(", A_XFERUA_NO = ");
                key.append(reUANo);
                key.append(", A_GENYOU_FLG = 1");
                key.append(", A_SERIAL_CH_NO = ");
                key.append(chNo);
                key.append(", A_YOUKYU_SBT = ");
                key.append(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);
                // CWK2-0122FC2 修正行
                //writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(),
                writeWarningLogMsg(FUNCTION_NAME, recvBO.getUserId(),
                                    ERR_NOTFOUND, new Object[] {table, key.toString()});
                throw new EscapeBusinessComponentException();
            }

            InfoTransEquipTableGetBO equipBO = (InfoTransEquipTableGetBO)infoTransEquip.get(0);

            ErrCd errCd = recvBO.getErrCd();
            if ((errCd.isTooManyRequests() || errCd.isOperationWasRegulated() || errCd.isCerealReRegulated())
                && ErrorCdConstants.NORMAL.equals(equipBO.getErrorCd())) {
                // 自動遠隔試験応答・エラーコードが「要求数オーバー」「業務規制中」「シリアルRE規制中」
                // かつ、自動遠隔試験スケジュール・エラーコードが「正常」の場合

                // 汎用コードマスタから自動遠隔試験要求リトライタイマ値を取得
                Iterator it = MultipurpCodeManager.getMultipurpCodeIt
                     (conn, MultipurpCodeManager.REPLY_RECV_TIMER_VALUE, RetryConstants.OPRT_CD_AUTO_REMOTE_REQ);

                int timeoutSec = 300;       // タイムアウト時間
                int retryCnt = 3;           // リトライ回数
                if (it != null) {
                    // 汎用コードマスタからデータを取得できた場合
                    Map result = (HashMap)it.next();
                    timeoutSec = Integer.parseInt((String)result.get(MultipurpCodeManager.CODE_PROP1));
                    retryCnt = Integer.parseInt((String)result.get(MultipurpCodeManager.CODE_PROP2));
                }

                if (MHH.isDebug()) {
                    MHH.debug("タイムアウト時間：" + timeoutSec);
                    MHH.debug("リトライ回数：" + retryCnt);
                }

                // 自動遠隔試験スケジュール更新
                updateAutoRemoteTestScdul(conn, equipBO.getAutoRemId(), recvBO.getErrCd().toDBValue());

                Timestamp clockInfo = recvBO.getClockInfo().toDBValue();
                Timestamp retryTime = new Timestamp(equipBO.getKidoMdt().getTime() + timeoutSec * 1000);
                if (clockInfo.before(retryTime) || clockInfo.equals(retryTime)) {
                    // 未リトライの場合
                    // リトライタイムアウト依頼電文作成
                    RetryTimeoutNoticeBO timeoutBO = new RetryTimeoutNoticeBO();
                    timeoutBO.setUserId(recvBO.getUserId());
                    timeoutBO.setOpcSbtCd(recvBO.getOpcSbtCd().getValue());
                    timeoutBO.setOprtCd(RetryConstants.OPRT_CD_AUTO_REMOTE_REQ);
                    timeoutBO.setCenterDivId(recvBO.getCenterDivId().getValue());
                    timeoutBO.setXferId(equipBO.getXferId());
                    timeoutBO.setReUaNo(recvBO.getReUaNo().getValue());
                    timeoutBO.setChNo(recvBO.getChNo().toDBValue());
                    timeoutBO.setShoriNo(recvBO.getShoriNo().toDBValue());
                    timeoutBO.setTextNo(Integer.parseInt(recvBO.getTextNo().getValue()));
                    timeoutBO.setTimeoutBC(new AutoRemoteTestReplyRetryTimeoutBC());
                    context.put(RetryTimeoutNoticeBO.PARAM_KEY, timeoutBO);

                    // リトライ要求処理
                    IBusinessComponent bc = new RetryReqBC(context);
                    bc.action();

                } else {
                    if (retryCnt == 0) {
                        // リトライ回数が"0"(無制限)の場合
                        // 処理終了
                        return;
                    }

                    Timestamp lastRetryTime = new Timestamp
                               (equipBO.getKidoMdt().getTime() + timeoutSec * 1000 * retryCnt);
                    if (clockInfo.after(lastRetryTime) || clockInfo.equals(lastRetryTime)) {
                        // 最終リトライの場合
                        // 自動遠隔試験収集応答電文送信
                        sendAutoRemoteTestCollectReplyBO(recvBO, equipBO.getBillId(), equipBO.getXferId());
                    }
                }

            } else {
                if (!(errCd.isTooManyRequests() || errCd.isOperationWasRegulated() || errCd.isCerealReRegulated())) {
                    // 自動遠隔試験応答・エラーコードが「要求数オーバー」「業務規制中」「シリアルRE規制中」以外の場合
                    // 自動遠隔試験収集応答電文送信
                    sendAutoRemoteTestCollectReplyBO(recvBO, equipBO.getBillId(), equipBO.getXferId());
                }
            }

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (ComwareEisConnectionException e) {
            // CWK2-0099FC2 修正行
            //writeFatalErrorLog(recvBO.getUserId(),
            writeErrorLog(recvBO.getUserId(),
                    ERR_COMMUNICATION,
                    new String[] {"通信サーバ～業務サーバ"},
                    e);
            throw new BusinessComponentException(e.getMessage(), e);

        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }

    /**
     * <p>[概 要] 自動遠隔試験収集応答電文を業務サーバへ送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param recvBO 自動遠隔試験応答電文
     * @param billId ビルID
     * @param xferId 情報転送装置ID
     * @throws ComwareEisConnectionException 電文の送信に失敗した場合
     */
    private void sendAutoRemoteTestCollectReplyBO(AutoRemoteTestReplyBO recvBO, String billId, String xferId)
                                                    throws ComwareEisConnectionException {

        // 自動遠隔試験収集応答電文
        AutoRemoteTestCollectReplyBO sendBO = new AutoRemoteTestCollectReplyBO();

        sendBO.setBillId(new BillId(billId));
        sendBO.setXferId(new XferId(xferId));
        sendBO.setClockInfo(recvBO.getClockInfo());
        sendBO.setErrCd(recvBO.getErrCd());
        sendBO.setSerialChNo(new SerialChNo(recvBO.getChNo().toSerialChNo()));
        sendBO.setShoriNo(recvBO.getShoriNo());
        sendBO.setOpcSbtCd(recvBO.getOpcSbtCd());
        sendBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
        sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

        if (MHH.isDebug()) {
            MHH.debug("自動遠隔試験収集応答電文：" + sendBO.toString());
        }

        // 業務サーバへ電文を送信
        sendToOperationServer(sendBO);

    }


    /**
     * <p>[概 要] 自動遠隔試験スケジュールを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param autoRemId 自動遠隔試験スケジュールID
     * @param errorCd エラーコード
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateAutoRemoteTestScdul(DBConnection conn, String autoRemId, String errorCd) throws SQLException {

        UpdateClause update = new UpdateClause();
        update.stringColumn("A_ERROR_CD").setValue(errorCd);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        WhereClause where = new WhereClause();
        where.stringColumn("A_AUTO_REM_ID").equal(autoRemId);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        // CWK2-0042FC 修正開始
        // SimpleSQLExecuter.update(conn, "E_AUTO_REMSIKEN", update, where, hint, true);
        SimpleSQLExecuter.updateWait(conn, "E_AUTO_REMSIKEN", update, where, hint);
        // CWK2-0042FC 修正終了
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
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 情報転送装置の検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 自動遠隔試験応答電文
     * @return 情報転送装置
     * @throws SQLException 情報転送装置の検索に失敗した場合
     */
    private List selectInfoTransEquipTableGet(
            DBConnection conn,
            AutoRemoteTestReplyBO recvBO)
    throws SQLException {

        // センタ接続装置 ID と RE・UA 番号から情報転送装置を検索し情報転送装置IDを取得する。
        InfoTransEquipTableGetBO infoTransEquipBO = new InfoTransEquipTableGetBO();

        String centerDivId = recvBO.getCenterDivId().getValue();    // センタ接続装置ID
        int reUANo = recvBO.getReUaNo().getValue();                 // RE・UA 番号
        int chNo = recvBO.getChNo().toDBValue();                    // チャネル番号

        infoTransEquipBO.setCenterDivId(centerDivId);
        infoTransEquipBO.setXferuaNo(reUANo);
        infoTransEquipBO.setSerialChNo(chNo);
        infoTransEquipBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        infoTransEquipBO.setYoukyuSbt(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);

        InfoTransEquipTableGetDAO intoTransEquipDAO =
                    new InfoTransEquipTableGetDAO(recvBO.getUserId());

        return (List) intoTransEquipDAO.select(conn, infoTransEquipBO);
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
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0122 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgCode メッセージコード
     * @param msgValue メッセージ
     */
    private static void writeWarningLogMsg(String functionName, String userId, String msgCode, Object[] msgValue) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgCode);
        logHelper.setMessageValues(msgValue);
        logHelper.writeLog();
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
    private static void writeErrorLogMsg(String functionName, String userId, String msgCode, Object[] msgValue) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgCode);
        logHelper.setMessageValues(msgValue);
        logHelper.writeLog();
    }
}

/*
 * $Log: AutoRemoteTestReplyBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
