package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialization;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
//CWK2-0050FC2 追加開始
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0050FC2 追加終了
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.InputChecker;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.message.cs.base.publishserverconnect.PublishServerConnectReplyBO;
import jp.co.ntt_f.ops.message.cs.base.publishserverconnect.PublishServerConnectReqBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.healthcheck.DeleteConnectTermInfoDAO;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.ServerBO;
import jp.co.ntt_f.ops.publishing.common.services.db.ServerSelectIpAdressDAO;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;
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
 * <p>[概 要] 監視サーバとのC/S間通信の初期接続コンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/08/07 CWK2-0050FC2 対応。<br>
 *            2006/09/19 CWK2-0138FC2 対応。<br>
 *            2017/07/07 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 大藪 有理
 * @author 2006/08/07 上間 祐芳 CWK2-0050FC2 メッセージ種別修正
 * @author 2006/09/16 重井 真   CWK2-0138FC2 メッセージ種別修正 
 * @author 2017/07/07 陳 ろ III-V1-5-1 変更。
 * @see AbstractPublishingBC
 */
public final class NotificationInitializerBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NotificationInitializerBC.java,v 1.3 2017/07/07 08:54:02 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視サーバ接続処理";

    /**
     * ヒント句出力用クラス名です。
     */
    private static final String CLASSNAME = "NotificationInitializerBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(NotificationInitializerBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NotificationInitializerBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 親クラスのコンストラクタを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public NotificationInitializerBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 配信SVの初期処理を行います。</p>
     * <p>[詳 細] スレッドプール、サーバ・EIS間通信、C/S間通信の初期処理を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/07 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント中止例外
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "開始");
        }

        List ignoreMonitoringList = new ArrayList();
        ignoreMonitoringList.add(context.get(NotificationManager.IGNORE_MONITORING_1));
        ignoreMonitoringList.add(context.get(NotificationManager.IGNORE_MONITORING_2));
        ignoreMonitoringList.add(context.get(NotificationManager.IGNORE_MONITORING_3));
        ignoreMonitoringList.add(context.get(NotificationManager.IGNORE_MONITORING_4));
        ignoreMonitoringList.add(context.get(NotificationManager.IGNORE_MONITORING_5));
        ignoreMonitoringList.add(context.get(NotificationManager.IGNORE_MONITORING_6));
        ignoreMonitoringList.add(context.get(NotificationManager.IGNORE_MONITORING_7));
        ignoreMonitoringList.add(context.get(NotificationManager.IGNORE_MONITORING_8));
        ignoreMonitoringList.add(context.get(NotificationManager.IGNORE_MONITORING_9));
        ignoreMonitoringList.add(context.get(NotificationManager.IGNORE_MONITORING_10));

        validateInitParams(context);
        int portNo = Integer.parseInt((String)context.get(NotificationManager.MONITORING_PORT));

        if (MHH.isDebug()) {
            MHH.debug("接続先ポート番号：" + portNo);
        }


        NotificationManager manager = NotificationManager.getInstance();
        manager.setPortNo(portNo);

        // III-V1-5-1 変更開始
        //DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        DBConnection eastConn = (DBConnection)context.get(EAST_DB_CONNECTION_KEY);
        DBConnection westConn = (DBConnection)context.get(WEST_DB_CONNECTION_KEY);
        // III-V1-5-1 変更終了
        // III-V1-5-1 変更開始
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //int opcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        int opcSbtCd = NullValueConstants.INT_NULL;
        try {
            // サーバ管理検索のため、自サーバの東西OPC識別CDを取得
            opcSbtCd = OperatingSiteStateManager.getSiteSbtCd(eastConn);
        } catch (SQLException e1) {
            throw new BusinessComponentException(e1.getMessage(), e1);
        }
        // III-V1-5-1 変更終了

        ServerBO bo = new ServerBO();
        bo.setOpcSbtCd(opcSbtCd);
        bo.setServerKind(ServerSbtConstants.MONITORING);
        bo.setServerStatusFlag(SvrJotaiFlgConstants.NORMAL);

        if (MHH.isDebug()) {
            MHH.debug("サーバ管理検索パラメータ設定");
            MHH.debug("OPC識別：" + bo.getOpcSbtCd());
            MHH.debug("サーバ種別：" + bo.getServerKind());
            MHH.debug("サーバ状態：" + bo.getServerStatusFlag());
        }

        ServerSelectIpAdressDAO accesser = new ServerSelectIpAdressDAO();
        List list = null;

        try {
            // III-V1-5-1 変更行
            //list = (ArrayList)accesser.select(conn, bo);
            list = (ArrayList)accesser.select(eastConn, bo);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("起動中監視サーバ数＝" + list.size());
        }

        // 起動している監視サーバが存在しない場合
        if (list.size() == 0) {
            writeFatalErrorLog("LB02003", null, null);
            throw new EscapeBusinessComponentException();
        }

        String hostAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);

        // 配信サーバ接続要求電文を生成する
        PublishServerConnectReqBO reqMsg = new PublishServerConnectReqBO();
        reqMsg.setClientId(hostAddress);
        reqMsg.setSenderFunctionId(
            PublishingFunctionIdConstants.NOTIFICATION_INITIALIZER);
        reqMsg.setSenderFunctionName(
            PublishingFunctionNameConstants.NOTIFICATION_INITIALIZER);
        reqMsg.setSenderIpAddress(hostAddress);

        // 起動している全監視サーバに接続
        int count = 0;
        for (int i = 0; i < list.size(); i++) {

            ServerBO row = (ServerBO)list.get(i);
            String ipAddress = row.getIpAdress();

            if (!ignoreMonitoringList.contains(ipAddress)) {
                // 警報受信リスナ登録
                SocketCommunicationClient scc = new SocketCommunicationClient(ipAddress, portNo);
                scc.addNotificationDataListener(manager.getNotificationDataListener());

                // 監視サーバ切断通知リスナ登録
                PublishingDisconnectListener disconnectListener = new PublishingDisconnectListener();
                disconnectListener.setMonitoringIpAddress(ipAddress);
                scc.addCsDisconnectListener(disconnectListener);

                if (MHH.isDebug()) {
                    MHH.debug("接続先監視サーバIPアドレス：" + ipAddress);
                }

                boolean initialized = false;

                try {
                    // 監視サーバへ接続する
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
//                        writeFatalErrorLog("LB02006", new String[] {ipAddress}, null);
                        if (MHH.isDebug()) {
                            MHH.debug("監視サーバに対して配信サーバ常駐パス接続処理失敗");
                        }
                        writeErrorLog("LB02006", new String[] {ipAddress}, null);
                        //CWK2-0050FC2 修正終了
                    }
                // タイムアウトが発生した場合
                } catch (ComwareCommunicationClientTimeoutException toEx) {
                    writeFatalErrorLog("LZ00103",  new String[] {"配信サーバ～監視サーバ"}, toEx);
                // クライアント側で異常が発生した場合
                } catch (ComwareCommunicationClientException clEx) {
                    //CWK2-0138FC2 修正行
                    //writeFatalErrorLog("LZ00102",  new String[] {"配信サーバ～監視サーバ"}, clEx);
                    writeErrorLog("LZ00102",  new String[] {"配信サーバ～監視サーバ"}, clEx);
                // 既に接続されている場合
                } catch (ComwareAlreadyConnectedException arEx) {
                    //CWK2-0138FC2 修正行
                    //writeFatalErrorLog("LZ00102",  new String[] {"配信サーバ～監視サーバ"}, arEx);
                    writeErrorLog("LZ00102",  new String[] {"配信サーバ～監視サーバ"}, arEx);
                // サーバ側で異常が発生した場合
                } catch (ComwareCommunicationManagerException mgEx) {
                    //CWK2-0138FC2 修正行
                    //writeFatalErrorLog("LZ00102",  new String[] {"配信サーバ～監視サーバ"}, mgEx);
                    writeErrorLog("LZ00102",  new String[] {"配信サーバ～監視サーバ"}, mgEx);
                }

                if (initialized) {
                    manager.addScc(ipAddress, scc);
                    manager.addDisconnectListener(scc, disconnectListener);
                    count++;
                } else {
                    if (scc.isConnected()) {
                        scc.close();
                    }
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("起動中監視サーバ接続成功数＝" + count);
        }

        // 監視サーバ接続成功数が0の場合
        if (count == 0) {
            writeFatalErrorLog("LB02003", null, null);
            throw new EscapeBusinessComponentException();
        }

        // 業務サーバのVIPを検索
        SelectClause selClause = new SelectClause();
        HintClause hintClause = new HintClause();
        WhereClause where = new WhereClause();

        hintClause.setComment(CLASSNAME);

        selClause.setDistinct(true);
        selClause.column("A_VIP_ADDRESS");

        where.intColumn("A_OPSSBT_CD").equal(opcSbtCd);
        where.stringColumn("A_SERVER_SBT").equal(ServerSbtConstants.OPERATION);

        Iterator it = null;

        try {
            // III-V1-5-1 変更行
            //it = SimpleSQLExecuter.select(conn, "E_SERVER", selClause, where, hintClause).iterator();
            it = SimpleSQLExecuter.select(eastConn, "E_SERVER", selClause, where, hintClause).iterator();
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        while (it.hasNext()) {
            manager.setOperationIpAddress((String)((HashMap)it.next()).get("A_VIP_ADDRESS"));
        }

        if (MHH.isDebug()) {
            MHH.debug("業務サーバIPアドレス：" + manager.getOperationIpAddress());
        }

        // 初期ロード管理機能初期化
        InitialLoadingManager initLoadManager = InitialLoadingManager.getInstance();
        initLoadManager.init();

        // 東の配信サーバ・接続端末管理の自サーバのレコードをクリア
        ServerBO selfBO = new ServerBO();
        String selfIpAddress = (String)context.get(IBusinessComponent.HOST_ADDRESS_KEY);
        selfBO.setIpAdress(selfIpAddress);
        IDeleteDataAccessObject delDAO = new DeleteConnectTermInfoDAO(FUNCTION_NAME, null);

        try {
            // III-V1-5-1 変更行
            //delDAO.delete(conn, selfBO);
            delDAO.delete(eastConn, selfBO);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // III-V1-5-1 追加開始
        // 西の配信サーバ・接続端末管理の自サーバのレコードをクリア
        try {
            delDAO.delete(westConn, selfBO);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        // III-V1-5-1 追加終了
        
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "終了");
        }
    }

    /**
     * <p>[概 要] 初期処理に与えられたパラメータを検証します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws EscapeBusinessComponentException 不正なパラメータを検出した場合
     */
    private void validateInitParams(BusinessComponentContext context)
        throws EscapeBusinessComponentException
    {

        String param = (String)context.get(NotificationManager.MONITORING_PORT);
        if (!InputChecker.necessityCheck(param)) {
            writeFatalErrorLog("LB02001", new String[]{NotificationManager.MONITORING_PORT}, null);
            throw new EscapeBusinessComponentException();
        }
        if (!InputChecker.numericCheck(param)) {
            writeFatalErrorLog("LB02002", new String[]{NotificationManager.MONITORING_PORT}, null);
            throw new EscapeBusinessComponentException();
        }

    }

    /**
     * <p>[概 要] 処理異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0050FC2 修正により追加</p>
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
     * @param messageValues メッセージのプレースホルダに埋め込む値の配列
     * @param e 出力する例外
     */
    public void writeFatalErrorLog(String messageId, String[] messageValues, Throwable e) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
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

}

/*
 * $Log: NotificationInitializerBC.java,v $
 * Revision 1.3  2017/07/07 08:54:02  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */