package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.autoremotetest;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimerReqBC;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.retry.RetryConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.retry.RetryTimeoutNoticeBO;
import jp.co.ntt_f.ops.message.eis.common.items.ChNo;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.mure.AutoRemoteTestCheckInfoExtrReqBO;
import jp.co.ntt_f.ops.message.eis.mure.AutoRemoteTestReqBO;
import jp.co.ntt_f.ops.message.eis.mure.items.TextNo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 自動遠隔試験応答リトライタイムアウト処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2006/09/15 CWK2-0099 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/09/15 野崎 啓史 CWK2-0099 FC2 故障対応
 */
public final class AutoRemoteTestReplyRetryTimeoutBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestReplyRetryTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "自動遠隔試験応答リトライタイムアウト処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AutoRemoteTestReplyRetryTimeoutBC";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1858";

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
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AutoRemoteTestReplyRetryTimeoutBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoRemoteTestReplyRetryTimeoutBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public AutoRemoteTestReplyRetryTimeoutBC(BusinessComponentContext context) {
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
     * <p>[概 要] 自動遠隔試験応答リトライタイムアウト処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        RetryTimeoutNoticeBO timeoutBO = (RetryTimeoutNoticeBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        try {

            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 自動遠隔試験スケジュール取得
            AutoRemoteTestScdulBO scdulBO = getAutoRemoteTestScdul(conn, timeoutBO);

            if (MHH.isDebug()) {
                MHH.debug("自動遠隔試験スケジュール：" + scdulBO);
            }

            if (scdulBO == null) {
                // 自動遠隔試験スケジュールが存在しない場合
                // リトライタイマのキャンセル依頼
                timerCancel(timeoutBO.getCurrentTaskId());
                // 処理終了
                return;
            }

            String errorCd = scdulBO.getErrorCd();

            if (timeoutBO.getOprtCd().equals(RetryConstants.OPRT_CD_AUTO_REMOTE_REQ)) {
                // 業務コード値が「自動遠隔試験要求リトライタイマ値」の場合

                if (ErrorCdConstants.REQ_OVER.equals(errorCd)
                 || ErrorCdConstants.BIZ_RGLT.equals(errorCd)
                 || ErrorCdConstants.SERIAL_RE_RGLT.equals(errorCd)) {
                    // エラーCDが「要求数オーバー」「業務規制中」「シリアルRE制御中」の場合

                    try {

                        // 自動遠隔試験要求電文送信
                        sendAutoRemoteTestReqBO(timeoutBO);

                        // 送信正常の場合
                        // 自動遠隔試験スケジュール更新
                        updateAutoRemoteTestScdul(conn, scdulBO.getAutoRemId());
                        // 応答受信タイムアウト通知依頼
                        reqReplyRecvTimeoutNotice(context, timeoutBO, scdulBO,
                                                  ReplyRecvConstants.OPRT_CD_AUTO_REMOTE_REPLY);

                        if (!TimerService.getInstance().contains(timeoutBO.getCurrentTaskId())) {
                            // タスクIDが存在しない場合
                            // 要求管理更新
                            updateReqManage(conn, scdulBO.getAutoRemId());
                        }

                    } catch (ComwareEisConnectionException e) {
                        // 送信異常の場合
                        // CWK2-0099FC2 修正行
                        //writeFatalErrorLog(timeoutBO.getUserId(), ERR_COMMUNICATION,
                        writeWarningLog(timeoutBO.getUserId(), ERR_COMMUNICATION,
                                            new String[] {"通信サーバ～ＭＵＲＥ"}, e);

                        // 自動遠隔試験スケジュール異常更新
                        updateAutoRemoteTestScdulTrbl(conn, scdulBO.getAutoRemId());
                        // 要求管理削除
                        deleteReqManage(conn, scdulBO.getAutoRemId());
                        // リトライタイマのキャンセル依頼
                        timerCancel(timeoutBO.getCurrentTaskId());
                    }

                } else {
                    // エラーCDが上記以外の場合
                    // リトライタイマのキャンセル依頼
                    timerCancel(timeoutBO.getCurrentTaskId());
                }

                // 処理終了
                return;
            }

            if (timeoutBO.getOprtCd().equals(RetryConstants.OPRT_CD_AUTO_REMOTE_CHECK)) {
                // 業務コード値が「自動遠隔試験診断採取リトライタイマ値」の場合

                if (scdulBO.getSknjisCd() == SknJisCdConstants.CHECK_ON) {
                    // 試験状態CDが「診断中」の場合

                    try {

                        // 自動遠隔試験診断採取要求電文送信
                        sendAutoRemoteTestCheckInfoExtrReqBO(timeoutBO);

                        // 送信正常の場合
                        // 応答受信タイムアウト通知依頼
                        reqReplyRecvTimeoutNotice(context, timeoutBO, scdulBO,
                                                  ReplyRecvConstants.OPRT_CD_AUTO_REMOTE_CHECK);

                        if (!TimerService.getInstance().contains(timeoutBO.getCurrentTaskId())) {
                            // タスクIDが存在しない場合
                            // 要求管理更新
                            updateReqManage(conn, scdulBO.getAutoRemId());
                        }

                    } catch (ComwareEisConnectionException e) {
                        // 送信異常の場合
                        // CWK2-0099FC2 修正行
                        //writeFatalErrorLog(timeoutBO.getUserId(), ERR_COMMUNICATION,
                        writeWarningLog(timeoutBO.getUserId(), ERR_COMMUNICATION,
                                            new String[] {"通信サーバ～ＭＵＲＥ"}, e);

                        // 自動遠隔試験スケジュール異常更新
                        updateAutoRemoteTestScdulTrbl(conn, timeoutBO);
                        // 要求管理削除
                        deleteReqManage(conn, scdulBO.getAutoRemId());
                        // リトライタイマのキャンセル依頼
                        timerCancel(timeoutBO.getCurrentTaskId());
                    }

                } else {
                    // 試験状態CDが上記以外の場合
                    // リトライタイマのキャンセル依頼
                    timerCancel(timeoutBO.getCurrentTaskId());
                }

                // 処理終了
                return;
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 応答受信タイムアウト通知を依頼します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param timeoutBO リトライタイムアウト通知電文
     * @param scdulBO 自動遠隔試験スケジュール情報
     * @param replyOprtCd 業務コード値
     * @throws BusinessComponentException 応答受信タイマ依頼処理に失敗した場合
     * @throws EscapeBusinessComponentException 応答受信タイマ依頼処理に失敗した場合
     */
    private void reqReplyRecvTimeoutNotice(BusinessComponentContext context, RetryTimeoutNoticeBO timeoutBO,
                                             AutoRemoteTestScdulBO scdulBO, String replyOprtCd)
                                   throws BusinessComponentException, EscapeBusinessComponentException {

        // 応答受信タイムアウト通知電文作成
        ReplyRecvTimeoutNoticeBO replyTimeoutBO = new ReplyRecvTimeoutNoticeBO();
        replyTimeoutBO.setUserId(timeoutBO.getUserId());
        replyTimeoutBO.setOpcSbtCd(timeoutBO.getOpcSbtCd());
        replyTimeoutBO.setOprtCd(replyOprtCd);
        replyTimeoutBO.setCenterDivId(timeoutBO.getCenterDivId());
        replyTimeoutBO.setXferId(timeoutBO.getXferId());
        replyTimeoutBO.setXferuaNo(timeoutBO.getReUaNo());
        replyTimeoutBO.setSerialChNo(timeoutBO.getChNo());
        replyTimeoutBO.setAutoRemId(scdulBO.getAutoRemId());
        replyTimeoutBO.setShoriNo(timeoutBO.getShoriNo());
        replyTimeoutBO.setTimerReqTime(new Timestamp(System.currentTimeMillis()));
        replyTimeoutBO.setTimeoutBC(new AutoRemoteTestReplyTimeoutBC());
        context.put(ReplyRecvTimeoutNoticeBO.PARAM_KEY, replyTimeoutBO);

        // 応答受信タイマ依頼処理
        IBusinessComponent bc = new ReplyRecvTimerReqBC(context);
        bc.action();

    }

    /**
     * <p>[概 要] リトライタイマのキャンセルを依頼します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param taskId タスクID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void timerCancel(String taskId) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("タイマキャンセル タスクID：" + taskId);
        }
        TimerService.getInstance().cancel(taskId);
    }

    /**
     * <p>[概 要] 自動遠隔試験要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param timeoutBO リトライタイムアウト通知電文
     * @throws ComwareEisConnectionException 電文の送信に失敗した場合
     */
    private void sendAutoRemoteTestReqBO(RetryTimeoutNoticeBO timeoutBO)
                                                    throws ComwareEisConnectionException {

        AutoRemoteTestReqBO sendBO = new AutoRemoteTestReqBO();

        sendBO.setReUaNo(new REUANo((short)timeoutBO.getReUaNo()));
        sendBO.setChNo(new ChNo(timeoutBO.getChNo()));
        sendBO.setShoriNo(new ShoriNo(timeoutBO.getShoriNo()));
        sendBO.setTextNo(new TextNo(String.valueOf(timeoutBO.getTextNo())));

        if (MHH.isDebug()) {
            MHH.debug("自動遠隔試験要求電文：" + sendBO);
        }

        // MURE/IMREへ電文送信
        sendToMureIndirectly(timeoutBO.getCenterDivId(), sendBO);

    }

    /**
     * <p>[概 要] 自動遠隔試験診断情報採取要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param timeoutBO リトライタイムアウト通知電文
     * @throws ComwareEisConnectionException 電文の送信に失敗した場合
     */
    private void sendAutoRemoteTestCheckInfoExtrReqBO(RetryTimeoutNoticeBO timeoutBO)
                                                    throws ComwareEisConnectionException {

        AutoRemoteTestCheckInfoExtrReqBO sendBO = new AutoRemoteTestCheckInfoExtrReqBO();

        sendBO.setReUaNo(new REUANo((short)timeoutBO.getReUaNo()));
        sendBO.setChNo(new ChNo(timeoutBO.getChNo()));
        sendBO.setShoriNo(new ShoriNo(timeoutBO.getShoriNo()));
        sendBO.setTextNo(new TextNo(String.valueOf(timeoutBO.getTextNo())));

        if (MHH.isDebug()) {
            MHH.debug("自動遠隔試験診断情報採取要求電文：" + sendBO);
        }

        // MURE/IMREへ電文送信
        sendToMureIndirectly(timeoutBO.getCenterDivId(), sendBO);

    }

    /**
     * <p>[概 要] 自動遠隔試験スケジュールを取得して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param timeoutBO リトライタイムアウト通知電文
     * @return 自動遠隔試験スケジュール
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private AutoRemoteTestScdulBO getAutoRemoteTestScdul
                (DBConnection conn, RetryTimeoutNoticeBO timeoutBO) throws SQLException {

        AutoRemoteTestScdulBO condBO = new AutoRemoteTestScdulBO();
        condBO.setXferId(timeoutBO.getXferId());
        condBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        condBO.setSerialChNo(timeoutBO.getChNo());
        condBO.setYoukyuSbt(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);

        AutoRemoteTestScdulBO scdulBO = null;
        Iterator it = new AutoRemoteTestScdulRetryGetDAO(timeoutBO.getUserId()).select(conn, condBO).iterator();
        if (it.hasNext()) {
            scdulBO = (AutoRemoteTestScdulBO)it.next();
        }

        return scdulBO;

    }

    /**
     * <p>[概 要] 自動遠隔試験スケジュールを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param autoRemId 自動遠隔試験スケジュールID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateAutoRemoteTestScdul(DBConnection conn, String autoRemId) throws SQLException {

        UpdateClause update = new UpdateClause();
        update.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.NORMAL);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        WhereClause where = new WhereClause();
        where.stringColumn("A_AUTO_REM_ID").equal(autoRemId);

        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        SimpleSQLExecuter.update(conn, "E_AUTO_REMSIKEN", update, where, hint, true);
    }

    /**
     * <p>[概 要] 自動遠隔試験スケジュールの異常更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param autoRemId 自動遠隔試験スケジュールID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateAutoRemoteTestScdulTrbl(DBConnection conn, String autoRemId) throws SQLException {

        UpdateClause update = new UpdateClause();
        update.timestampColumn("A_END_MDT").setSysdate();
        update.intColumn("A_SKNJIS_CD").setValue(SknJisCdConstants.TEST_ERROR);
        update.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_COMM_ERROR);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        WhereClause where = new WhereClause();
        where.stringColumn("A_AUTO_REM_ID").equal(autoRemId);

        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        SimpleSQLExecuter.update(conn, "E_AUTO_REMSIKEN", update, where, hint, true);
    }

    /**
     * <p>[概 要] 自動遠隔試験スケジュールの異常更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param timeoutBO リトライタイムアウト通知電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateAutoRemoteTestScdulTrbl(DBConnection conn, RetryTimeoutNoticeBO timeoutBO) throws SQLException {

        AutoRemoteTestScdulTrblUpdBO condBO = new AutoRemoteTestScdulTrblUpdBO();
        condBO.setCenterDivId(timeoutBO.getCenterDivId());
        condBO.setXferuaNo(timeoutBO.getReUaNo());
        condBO.setSerialChNo(timeoutBO.getChNo());
        condBO.setRecUpdateId(FUNCTION_ID);

        new AutoRemoteTestScdulTrblUpdDAO(timeoutBO.getUserId()).update(conn, condBO, true);
    }

    /**
     * <p>[概 要] 要求管理を更新します。</p>
     * <p>[詳 細] 状態種別フラグを「完了」に更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param autoRemId 自動遠隔試験スケジュールID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateReqManage(DBConnection conn, String autoRemId) throws SQLException {

        UpdateClause update = new UpdateClause();
        update.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.FIN);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        WhereClause where = new WhereClause();
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);
        where.stringColumn("A_AUTO_REM_ID").equal(autoRemId);

        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);

        SimpleSQLExecuter.update(conn, "E_REQUEST", update, where, hint, true);

    }

    /**
     * <p>[概 要] 要求管理を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param autoRemId 自動遠隔試験スケジュールID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteReqManage(DBConnection conn, String autoRemId) throws SQLException {

        WhereClause where = new WhereClause();
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);
        where.stringColumn("A_AUTO_REM_ID").equal(autoRemId);
        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);
        SimpleSQLExecuter.delete(conn, "E_REQUEST", where, hint);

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
 * $Log: AutoRemoteTestReplyRetryTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
