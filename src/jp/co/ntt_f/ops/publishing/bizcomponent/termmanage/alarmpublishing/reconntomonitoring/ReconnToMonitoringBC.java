package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.reconntomonitoring;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
//CWK2-0055FC2 追加開始
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
//CWK2-0055FC2 追加終了
//CWK2-0189FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.message.cs.base.publishserverconnect.PublishServerConnectReplyBO;
import jp.co.ntt_f.ops.message.cs.base.publishserverconnect.PublishServerConnectReqBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialization.PublishingDisconnectListener;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
import jp.co.ntt_f.ops.publishing.common.services.station.NotificationManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.INotificationData;
import jp.co.nttcom.raspberry.common.connection.IResponse;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareAlreadyConnectedException;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationClientException;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationClientTimeoutException;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;
import jp.co.nttcom.raspberry.services.clientnotification.socket.SocketCommunicationClient;

/**
 * <p>[概 要] 監視SV再接続処理のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/08/07 CWK2-0050FC2 対応。<br>
 *            2006/08/07 CWK2-0055FC2 対応。<br>
 *            2006/09/20 CWK2-0139FC2 対応。<br>
 *            2017/07/10 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/08/07 上間 祐芳 CWK2-0050FC2 メッセージ種別修正
 * @author 2006/08/07 上間 祐芳 CWK2-0055FC2 メッセージ種別修正
 * @author 2006/09/20 重井 真   CWK2-0139FC2 メッセージ種別修正
 * @author 2017/07/10 陳 ろ III-V1-5-1 変更。
 * @see AbstractPublishingBC
 */
public final class ReconnToMonitoringBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReconnToMonitoringBC.java,v 1.3 2017/07/14 02:42:45 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視SV再接続処理";

    /**
     * コネクションです。
     */
    private DBConnection conn;

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL
            = DBUtil.createSelHintComment("ReconnToMonitoringBC");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(ReconnToMonitoringBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ReconnToMonitoringBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 監視SV再接続処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/10 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "開始");
        }

        // コネクションの取得
        conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 再接続監視SV情報を取得
        // III-V1-5-1 変更開始
        //int opcSbtCd = ((Integer)context.get(IBusinessComponent.OPC_SBT_CD_KEY)).intValue();
        int opcSbtCd = NullValueConstants.INT_NULL;
        try {
            // サーバ管理検索のため、自サーバの東西OPC識別CDを取得
            opcSbtCd = OperatingSiteStateManager.getSiteSbtCd(conn);
        } catch (SQLException e1) {
            throw new BusinessComponentException(e1.getMessage(), e1);
        }
        // III-V1-5-1 変更終了
        String reconnectTarget = (String)context.get(IBusinessComponent.HOST_ADDRESS_KEY);

        NotificationManager manager = NotificationManager.getInstance();

        // 接続状況をチェック
        if (manager.containsKey(reconnectTarget)) {
            writeErrorLog("LB05001", new String[]{reconnectTarget}, null);
            throw new EscapeBusinessComponentException();
        }

        // 再接続先監視SVをチェック
        if (!checkReconnectServer(opcSbtCd, reconnectTarget)) {
            //CWK2-0055FC2 修正開始
//            writeErrorLog("LB05002", new String[]{reconnectTarget}, null);
            if (MHH.isDebug()) {
                MHH.debug("監視SV再接続処理を実行時、再接続先監視SV接続不可");
            }
            writeInformationLog("LB05002", new String[]{reconnectTarget});
            //CWK2-0055FC2 修正終了
            throw new EscapeBusinessComponentException();
        }

        String hostAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);

        // 配信サーバ接続要求電文を生成する
        PublishServerConnectReqBO reqMsg = new PublishServerConnectReqBO();
        reqMsg.setClientId(hostAddress);
        reqMsg.setSenderFunctionId(
            PublishingFunctionIdConstants.MONITORING_RECONNECT);
        reqMsg.setSenderFunctionName(
            PublishingFunctionNameConstants.MONITORING_RECONNECT);
        reqMsg.setSenderIpAddress(hostAddress);

        // 再接続先監視SVに接続
        SocketCommunicationClient scc = new SocketCommunicationClient(reconnectTarget, manager.getPortNo());

        scc.addNotificationDataListener(manager.getNotificationDataListener());

        PublishingDisconnectListener disconnectListener = new PublishingDisconnectListener();
        disconnectListener.setMonitoringIpAddress(reconnectTarget);
        scc.addCsDisconnectListener(disconnectListener);

        boolean initialized = false;

        try {
            scc.connect(hostAddress);

            // 監視サーバに対して配信サーバ常駐パス接続処理の実行を要求する
            INotificationData notificationData = scc.sendMessage(reqMsg);
            IResponse response = notificationData.getResponse();
            PublishServerConnectReplyBO replyMsg
                = (PublishServerConnectReplyBO)response.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            if (replyMsg.isProcessResultNormal()) {
                // 配信サーバ常駐パス接続処理の正常終了をもって接続完了とする
                initialized = true;
            } else {
                //CWK2-0050FC2 修正開始
//                writeFatalErrorLog("LB02006", new String[] {reconnectTarget}, null);
                if (MHH.isDebug()) {
                    MHH.debug("監視SV再接続処理を実行時、常駐パス接続処理失敗");
                }
                writeErrorLog("LB02006", new String[] {reconnectTarget}, null);
                //CWK2-0050FC2 修正終了
                throw new EscapeBusinessComponentException();
            }

        // タイムアウトが発生した場合
        } catch (ComwareCommunicationClientTimeoutException toEx) {
            writeFatalErrorLog("LZ00103",  new String[] {"配信サーバ～監視サーバ"}, toEx);
            throw new EscapeBusinessComponentException();

        // クライアント側で異常が発生した場合
        } catch (ComwareCommunicationClientException clEx) {
            //CWK2-0139FC2 修正行
            //writeFatalErrorLog("LZ00102",  new String[] {"配信サーバ～監視サーバ"}, clEx);
            writeWarningLog("LZ00102",  new String[] {"配信サーバ～監視サーバ"}, clEx);
            throw new EscapeBusinessComponentException();

        // 既に接続されている場合
        } catch (ComwareAlreadyConnectedException arEx) {
            //CWK2-0139FC2 修正行
            //writeFatalErrorLog("LZ00102",  new String[] {"配信サーバ～監視サーバ"}, arEx);
            writeWarningLog("LZ00102",  new String[] {"配信サーバ～監視サーバ"}, arEx);
            throw new EscapeBusinessComponentException();

        // サーバ側で異常が発生した場合
        } catch (ComwareCommunicationManagerException mgEx) {
            //CWK2-0139FC2 修正行
            //writeFatalErrorLog("LZ00102",  new String[] {"配信サーバ～監視サーバ"}, mgEx);
            writeWarningLog("LZ00102",  new String[] {"配信サーバ～監視サーバ"}, mgEx);
            throw new EscapeBusinessComponentException();
        } finally {
            if (initialized) {
                manager.addScc(reconnectTarget, scc);
                manager.addDisconnectListener(scc, disconnectListener);
            } else {
                if (scc.isConnected()) {
                    scc.close();
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "終了");
        }
    }

    /**
     * <p>[概 要] 再接続先監視SVが接続可能であるかどうかを判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西OPC識別CD
     * @param reconnectTarget 再接続先監視SVIPアドレス
     * @return 再接続先監視SVが接続可能であるならばtrue、そうでなければ false
     * @throws BusinessComponentException コンポーネント実行例外
     */
    private boolean checkReconnectServer(int opcSbtCd, String reconnectTarget) throws BusinessComponentException {

        HintClause hintClause = new HintClause();
        hintClause.setComment(HINT_SEL);

        WhereClause where = new WhereClause();
        where.stringColumn("A_IP_ADDRESS").equal(reconnectTarget);
        where.stringColumn("A_SERVER_SBT").equal(ServerSbtConstants.MONITORING);
        where.intColumn("A_OPSSBT_CD").equal(opcSbtCd);
        where.intColumn("A_SVR_JOTAI_FLG").equal(SvrJotaiFlgConstants.NORMAL);

        int count = 0;
        try {
            count = SimpleSQLExecuter.selectCount(conn, "E_SERVER", where, hintClause);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count == 0) {
            return false;
        }

        return true;
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0055FC2 修正により追加</p>
     * @param messageId メッセージID
     * @param strList 置換文字列
     */
     private void writeInformationLog(String messageId, String[] strList) {

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(strList);

        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 処理異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param messageValues メッセージ置換文字列
     * @param e 例外
     */
    public void writeErrorLog(String messageId, String[] messageValues, Throwable e) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param messageValues メッセージ置換文字列
     * @param e 例外
     */
    public void writeFatalErrorLog(String messageId, String[] messageValues, Throwable e) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(e);
        logHelper.writeLog();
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
     * <p>[履 歴] CWK2-0139FC2 対応により追加。</p>
     * @param messageId メッセージID
     * @param messageValues メッセージ置換文字列
     * @param e 例外
     */
    private void writeWarningLog(String messageId, String[] messageValues, Throwable e) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(e);
        logHelper.writeLog();

    }

}

/*
 * $Log: ReconnToMonitoringBC.java,v $
 * Revision 1.3  2017/07/14 02:42:45  chin
 * III-V1-5-1 変更 CDレビュー反映（コメント修正）
 *
 */