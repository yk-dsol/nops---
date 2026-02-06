package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.remotetest;

import java.sql.SQLException;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.node.RemoteTestCollectEndReplyBO;
import jp.co.ntt_f.ops.message.eis.node.RemoteTestCollectStartReplyBO;
import jp.co.ntt_f.ops.message.eis.node.items.EnsknId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
//CWK2-0113MA 追加行
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;

/**
 * <p>[概 要] 遠隔試験応答タイムアウト処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2006/05/02 CWK2-0095 SI4 対応。
 *            2006/06/30 CWK2-0248 PT2 対応。
 *            2006/08/30 CWK2-0113 MA 対応。
 *            2006/09/19 CWK2-0105 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/05/02 野崎 啓史 CWK2-0095 SI4 バグ修正
 * @author 2006/06/30 野崎 啓史 CWK2-0248 PT2 故障対応
 * @author 2006/08/30 野崎 啓史 CWK2-0113 MA 故障対応
 * @author 2006/09/19 野崎 啓史 CWK2-0105 FC2 故障対応
 */
public final class RemoteTestReplyTimeoutBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestReplyTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "遠隔試験応答タイムアウト処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RemoteTestReplyTimeoutBC";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1857";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 通信異常（接続異常）のメッセージＩＤです。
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
        = MessageHandlerUtil.getMessageHandlingHelper(RemoteTestReplyTimeoutBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteTestReplyTimeoutBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public RemoteTestReplyTimeoutBC(BusinessComponentContext context) {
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
     * <p>[概 要] 遠隔試験応答タイムアウト処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        ReplyRecvTimeoutNoticeBO timeoutBO = (ReplyRecvTimeoutNoticeBO)
                                              context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        try {

            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 遠隔試験管理情報取得
            RemoteTestManageBO remoteBO = getRemoteTestManage(conn, timeoutBO);

            if (MHH.isDebug()) {
                MHH.debug("遠隔試験管理情報：" + remoteBO);
            }

            if (remoteBO != null) {
                // 遠隔試験管理IDが存在する場合

                String oprtCd = timeoutBO.getOprtCd();
                if (oprtCd.equals(ReplyRecvConstants.OPRT_CD_REMOTE_START_REPLY)) {
                    // 業務コード値が遠隔試験開始応答タイムアウトの場合
                    if (SknJisCdConstants.REQ_ON == remoteBO.getSknjisCd()
                      && ErrorCdConstants.NORMAL.equals(remoteBO.getErrorCd())
                      // CWK2-0113MA 修正開始
                      //// CWK2-0095SI4 修正開始
                      //// && remoteBO.getRecTimestamp().before(timeoutBO.getTimerReqTime())) {
                      //&& timeoutBO.getTimerReqTime().getTime() - remoteBO.getRecTimestamp().getTime() >= 1000) {
                      //// CWK2-0095SI4 修正終了
                      && JyotaiSbtFlgConstants.MID == remoteBO.getJyotaiSbt()) {
                      // CWK2-0113MA 修正終了
                        // 試験状態CDが「試験要求中」かつ、エラーCDが「正常」かつ
                        // レコード更新日時がタイマ依頼時間より前の場合
                        // 遠隔試験収集開始応答送信
                        sendRemoteTestCollectStartReplyBO(timeoutBO, remoteBO.getEnsknId());
                    }

                } else if (oprtCd.equals(ReplyRecvConstants.OPRT_CD_REMOTE_DT_GEN)) {
                    // 業務コード値が遠隔試験DT発生タイムアウトの場合
                    if (SknJisCdConstants.REQ_ON == remoteBO.getSknjisCd()
                      && ErrorCdConstants.NORMAL.equals(remoteBO.getErrorCd())) {
                        // 試験状態CDが「試験要求中」かつ、エラーCDが「正常」の場合
                        // 遠隔試験収集開始応答送信
                        sendRemoteTestCollectStartReplyBO(timeoutBO, remoteBO.getEnsknId());
                    }

                } else if (oprtCd.equals(ReplyRecvConstants.OPRT_CD_REMOTE_DT_REST)) {
                    // 業務コード値が遠隔試験DT復旧タイムアウトの場合
                    if (SknJisCdConstants.TEST_ON == remoteBO.getSknjisCd()
                      && ErrorCdConstants.NORMAL.equals(remoteBO.getErrorCd())) {
                        // 試験状態CDが「試験中」かつ、エラーCDが「正常」の場合
                        // 遠隔試験収集終了応答送信
                        sendRemoteTestCollectEndReplyBO(timeoutBO, remoteBO.getEnsknId());
                    }

                } else if (oprtCd.equals(ReplyRecvConstants.OPRT_CD_REMOTE_END_REPLY)) {
                    // 業務コード値が遠隔試験終了応答タイムアウトの場合
                    if (SknJisCdConstants.STOP_REQ_ON == remoteBO.getSknjisCd()
                      // CWK2-0248PT2 修正開始
                      // && ErrorCdConstants.NORMAL.equals(remoteBO.getErrorCd())) {
                      && ErrorCdConstants.NORMAL.equals(remoteBO.getErrorCd())
                      // CWK2-0113MA 修正行
                      //&& timeoutBO.getTimerReqTime().getTime() - remoteBO.getRecTimestamp().getTime() >= 1000) {
                      && JyotaiSbtFlgConstants.MID == remoteBO.getJyotaiSbt()) {

                      // CWK2-0248PT2 修正終了
                        // 試験状態CDが「試験中止要求中」かつ、エラーCDが「正常」の場合
                        // 遠隔試験収集終了応答送信
                        sendRemoteTestCollectEndReplyBO(timeoutBO, remoteBO.getEnsknId());
                    }
                }
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 遠隔試験管理情報を取得して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @return 遠隔試験管理情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private RemoteTestManageBO getRemoteTestManage
                (DBConnection conn, ReplyRecvTimeoutNoticeBO timeoutBO) throws SQLException {

        RemoteTestManageBO condBO = new RemoteTestManageBO();
        condBO.setEnsknId(timeoutBO.getEnsknId());
        condBO.setYoukyuSbt(YoukyuSbtConstants.REMOTE_TEST);
        RemoteTestManageBO remoteBO = null;
        Iterator it = new RemoteTestManageGetDAO(timeoutBO.getUserId()).select(conn, condBO).iterator();
        if (it.hasNext()) {
            remoteBO = (RemoteTestManageBO)it.next();
        }

        return remoteBO;

    }

    /**
     * <p>[概 要] 遠隔試験収集開始応答電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @param ensknId 遠隔試験管理ID
     * @throws EscapeBusinessComponentException 電文の送信に失敗した場合
     */
    private void sendRemoteTestCollectStartReplyBO(ReplyRecvTimeoutNoticeBO timeoutBO,
                                    long ensknId) throws EscapeBusinessComponentException {

        RemoteTestCollectStartReplyBO sendBO = new RemoteTestCollectStartReplyBO();

        sendBO.setOpcSbtCd(new OpcSbtCd(timeoutBO.getOpcSbtCd()));
        sendBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
        sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
        sendBO.setEnsknId(new EnsknId(ensknId));
        sendBO.setErrCd(new ErrCd(Short.parseShort(ErrorCdConstants.MURE_RES_NONE)));

        try {

            // 業務サーバへ電文を送信
            sendToOperationServer(sendBO);

        } catch (ComwareEisConnectionException connEx) {

            // 送信異常
            // CWK2-0105FC2 修正行
            //writeFatalErrorLog(timeoutBO.getUserId(), ERR_COMMUNICATION,
            writeErrorLog(timeoutBO.getUserId(), ERR_COMMUNICATION,
                               new String[] {"通信サーバ～業務サーバ"}, connEx);

            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] 遠隔試験収集終了応答電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @param ensknId 遠隔試験管理ID
     * @throws EscapeBusinessComponentException 電文の送信に失敗した場合
     */
    private void sendRemoteTestCollectEndReplyBO(ReplyRecvTimeoutNoticeBO timeoutBO,
                                    long ensknId) throws EscapeBusinessComponentException {

        RemoteTestCollectEndReplyBO sendBO = new RemoteTestCollectEndReplyBO();

        sendBO.setOpcSbtCd(new OpcSbtCd(timeoutBO.getOpcSbtCd()));
        sendBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
        sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
        sendBO.setEnsknId(new EnsknId(ensknId));
        sendBO.setErrCd(new ErrCd(Short.parseShort(ErrorCdConstants.MURE_RES_NONE)));

        try {

            // 業務サーバへ電文を送信
            sendToOperationServer(sendBO);

        } catch (ComwareEisConnectionException connEx) {

            // 送信異常
            // CWK2-0105FC2 修正行
            //writeFatalErrorLog(timeoutBO.getUserId(), ERR_COMMUNICATION,
            writeErrorLog(timeoutBO.getUserId(), ERR_COMMUNICATION,
                               new String[] {"通信サーバ～業務サーバ"}, connEx);

            throw new EscapeBusinessComponentException();
        }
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
 * $Log: RemoteTestReplyTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
