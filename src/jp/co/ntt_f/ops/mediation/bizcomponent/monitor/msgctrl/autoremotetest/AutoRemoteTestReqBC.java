package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.autoremotetest;

import java.sql.SQLException;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimerReqBC;
import jp.co.ntt_f.ops.message.eis.common.items.ChNo;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.mure.AutoRemoteTestReqBO;
import jp.co.ntt_f.ops.message.eis.mure.items.TextNo;
import jp.co.ntt_f.ops.message.eis.node.AutoRemoteTestCollectReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;


/**
 * <p>[概 要] 自動遠隔試験要求処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 自動遠隔試験要求処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/15 CWK2-0099 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/09/15 野崎 啓史 CWK2-0099 FC2 故障対応
 */
final class AutoRemoteTestReqBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1858";

    /**
     * 実行機能名（処理名）：自動遠隔試験要求処理
     */
    private static final String FUNCTION_NAME = "自動遠隔試験要求処理";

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
    .getMessageHandlingHelper(AutoRemoteTestReqBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AutoRemoteTestReqBC";

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * テキスト管理番号です。
     */
    private static final String INIT_COLLECT = "0";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoRemoteTestReqBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AutoRemoteTestReqBC(BusinessComponentContext componentContext) {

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
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();

    }


    /**
     * <p>[概 要] 自動遠隔試験収集要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 自動遠隔試験収集要求処理に失敗した場合
     * @throws EscapeBusinessComponentException 自動遠隔試験収集要求処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 自動遠隔試験収集要求電文
        AutoRemoteTestCollectReqBO recvBO = (AutoRemoteTestCollectReqBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("自動遠隔試験収集要求電文：" + recvBO.toString());
        }

        try {

            // 自動遠隔試験要求電文作成
            AutoRemoteTestReqBO sendMureBO = new AutoRemoteTestReqBO();

            // RE・UA 番号
            sendMureBO.setReUaNo(new REUANo(recvBO.getXferuaNo().getValue()));

            // チャネル番号
            sendMureBO.setChNo(new ChNo(recvBO.getSerialChNo().getValue()));

            // 処理番号
            sendMureBO.setShoriNo(new ShoriNo((byte)0x31));

            // テキスト管理番号
            sendMureBO.setTextNo(new TextNo(INIT_COLLECT));

            if (MHH.isDebug()) {
                MHH.debug("自動遠隔試験要求電文：" + sendMureBO.toString());
            }

            // MURE/IMREへ電文送信
            sendToMureIndirectly(recvBO.getCenterDivId().getValue(), sendMureBO);

            // 送信正常
            // 応答受信タイムアウト通知電文作成
            ReplyRecvTimeoutNoticeBO timeoutBO = new ReplyRecvTimeoutNoticeBO();
            timeoutBO.setUserId(recvBO.getUserId());
            timeoutBO.setOpcSbtCd(recvBO.getOpcSbtCd().getValue());
            timeoutBO.setOprtCd(ReplyRecvConstants.OPRT_CD_AUTO_REMOTE_REPLY);
            timeoutBO.setCenterDivId(recvBO.getCenterDivId().getValue());
            timeoutBO.setXferId(recvBO.getXferId().getValue());
            timeoutBO.setXferuaNo(recvBO.getXferuaNo().getValue());
            timeoutBO.setSotiId(recvBO.getSotiId().getValue());
            timeoutBO.setSerialChNo(recvBO.getSerialChNo().getValue());
            timeoutBO.setAutoRemId(recvBO.getAutoRemId().getValue());
            timeoutBO.setTimerReqTime(new Timestamp(System.currentTimeMillis()));
            timeoutBO.setPersonalUserId(recvBO.getPersonalUserId().getValue());
            timeoutBO.setTimeoutBC(new AutoRemoteTestReplyTimeoutBC());
            context.put(ReplyRecvTimeoutNoticeBO.PARAM_KEY, timeoutBO);

            // 応答受信タイマ依頼処理
            IBusinessComponent bc = new ReplyRecvTimerReqBC(context);
            bc.action();

        } catch (ComwareEisConnectionException connEx) {
            // CWK2-0099FC2 修正行
            //writeFatalErrorLog(recvBO.getUserId(),
            writeWarningLog(recvBO.getUserId(),
                            ERR_COMMUNICATION,
                            new String[] {"通信サーバ～ＭＵＲＥ"},
                            connEx);

            try {

                // ＤＢコネクションの取得
                DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

                // 自動遠隔スケジュールの更新
                String autoRemId = recvBO.getAutoRemId().getValue();
                updateAutoRemoteTestSchdl(conn, autoRemId);

                // 要求管理削除
                deleteReqManage(conn, autoRemId);

            } catch (SQLException e) {
                // データベース異常
                throw new BusinessComponentException(e.getMessage(), e);

            }

            // Exception は throw しない。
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
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 自動遠隔試験スケジュールの更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param autoRemId 自動遠隔試験スケジュールＩＤ
     * @return 更新件数
     * @throws SQLException 自動遠隔試験スケジュールの更新に失敗した場合
     */
    private int updateAutoRemoteTestSchdl(
            DBConnection conn,
            String autoRemId)
    throws SQLException {

        // 自動遠隔試験スケジュールを更新する
        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        update.timestampColumn("A_END_MDT").setSysdate();
        update.intColumn("A_SKNJIS_CD").setValue(SknJisCdConstants.TEST_ERROR);
        update.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_COMM_ERROR);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        where.stringColumn("A_AUTO_REM_ID").equal(autoRemId);

        return SimpleSQLExecuter.update(conn, "E_AUTO_REMSIKEN", update, where, hint, true);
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
 * $Log: AutoRemoteTestReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
