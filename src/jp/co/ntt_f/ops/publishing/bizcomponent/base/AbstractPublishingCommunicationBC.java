package jp.co.ntt_f.ops.publishing.bizcomponent.base;

import java.sql.SQLException;
import java.util.ArrayList;
//CWIII-0524SI 削除行
//import java.util.Iterator;
import java.util.List;
//CWIII-0524SI 削除行
//import java.util.Set;

import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
import jp.co.nttcom.raspberry.integration.systemconnection.outbound.simple.ISimpleEisConnection;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;
import jp.co.nttcom.raspberry.services.clientnotification.ReceiverManager;
// CWK2-0203 SI4 追加行
import jp.co.nttcom.raspberry.services.clientnotification.socket.SocketCommunicationManagerController;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.ReceiptClientId;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisClientId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderIpAddress;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.eis.CommonEisManager;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.jms.JMSUtil;
// CWK2-0141FC2 追加行
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.ServerBO;
import jp.co.ntt_f.ops.publishing.common.services.db.ServerSelectIpAdressDAO;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;

/**
 * <p>[概 要] コンポーネントの配信サーバ通信用ラッパクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] CWK2-0039SP 対応。<br>
 *            CWK2-0230PT 対応。<br>
 *            2006/05/03 CWK2-0203SI4 対応。<br>
 *            2006/08/07 CWK2-0047FC2 対応。<br>
 *            2006/09/22 CWK2-0141FC2 対応。<br>
 *            2017/06/12 III-V1-5-1 変更。<br>
 *            2017/12/13 CWIII-0524SI 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 大藪 有理
 * @author 2006/03/28 重井 真 CWK2-0039SP ログ改善
 * @author 2006/04/13 大藪 有理 CWK2-0230PT バグ修正
 * @author 2006/05/03 西田 淳 CWK2-0203SI4 バグ修正
 * @author 2006/08/07 上間 祐芳 CWK2-0047FC2 メッセージ種別修正
 * @author 2006/09/22 鈴木 加奈 CWK2-0141FC2 メッセージ種別修正
 * @author 2017/06/12 田頭 翼 III-V1-5-1 変更
 * @author 2017/12/13 飯島 健一 CWIII-0524SI 対応
 * @see AbstractPublishingBC
 */
public abstract class AbstractPublishingCommunicationBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

// CWK2-0203 SI4 追加開始
    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AbstractPublishingCommunicationBC.class);
// CWK2-0203 SI4 追加終了

    /**
     * コンテキストファクトリーです.
     */
    public static final String JNDI_FACTORY = "weblogic.jndi.WLInitialContextFactory";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractPublishingCommunicationBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected AbstractPublishingCommunicationBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] CS同期通信電文に共通ヘッダ情報を設定します。</p>
     * <p>[詳 細] IPアドレスを設定します。</p>
     * <p>[備 考] 電文ID、送信元機能ID、送信元機能名、処理結果、メッセージID、メッセージ
     *            は各サブクラスで設定してください。</p>
     * @param message  CS通信用メッセージ
     * @return 共通ヘッダ情報を設定したCS非同期通信用メッセージ
     */
    protected final ICsMessage createSynchroMessage(ICsMessage message) {

        AbstractCsMessage cs = (AbstractCsMessage)message;

        String ipAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
        cs.setSenderIpAddress(ipAddress);

        return cs;
    }

    /**
     * <p>[概 要] CS非同期通信電文に共通ヘッダ情報を設定します。</p>
     * <p>[詳 細] クライアントID、IPアドレスを設定します。</p>
     * <p>[備 考] 電文ID、送信元機能ID、送信元機能名は各サブクラスで設定してください。</p>
     * @param clientId クライアントID
     * @param message  CS通信用メッセージ
     * @return 共通ヘッダ情報を設定したCS非同期通信用メッセージ
     */
    protected final ICsMessage createAsynchroMessage(String clientId, ICsMessage message) {

        AbstractCsMessage cs = (AbstractCsMessage)message;

        String ipAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
        cs.setSenderIpAddress(ipAddress);
        cs.setClientId(clientId);

        return cs;
    }

    /**
     * <p>[概 要] EIS通信電文に共通ヘッダ情報を設定します。</p>
     * <p>[詳 細] クライアントID、東西OPC識別フラグ、IPアドレス、総電文長を設定します。</p>
     * <p>[備 考] 電文ID、送信元機能ID、送信元機能名は各サブクラスで設定しておいてください。</p>
     * @param message EIS通信用メッセージ
     * @return 共通ヘッダ情報を設定したEIS通信用メッセージ
     */
    protected final IEisMessage createPublishingEisMessage(IEisMessage message) {

        AbstractNodeMessage eis = (AbstractNodeMessage)message;

        // III-V1-5-1 削除開始
        // DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // int opcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        // III-V1-5-1 削除終了

        eis.setEisClientId(new EisClientId(ReceiptClientId.PUBLISHING));
        // III-V1-5-1 削除行
        // eis.setOpcSbtCd(new OpcSbtCd(opcSbtCd));
        eis.setSenderIpAddress(new SenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS)));

        return eis;
    }

    /**
     * <p>[概 要] 指定された端末管理IDの端末にメッセージを送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId  端末管理ID
     * @param message   送信メッセージ
     * @throws EscapeBusinessComponentException コンポーネントの実行に失敗した場合
     */
    protected final void sendSpecificTerminal(String clientId, AbstractCsMessage message)
        throws EscapeBusinessComponentException {

        //CWK2-0039SP 追加行
        message.setLogTraceKey(getLogTraceKey());

        if (AdhocConfigMap.isNodeOffline()) {
            MessageHandlingHelper logger
                = MessageHandlerUtil.getMessageHandlingHelper(this.getClass());
            logger.debug("invoked sendSpecificTerminal. message = [" + message.toString() + "]");
            return;
        }

        AlarmPublisherManager manager = AlarmPublisherManager.getInstance();
        String ipAddress = manager.getIpAddress(clientId);
        // CWK2-0047FC2 追加開始
        if (ipAddress == null) {
            if (MHH.isDebug()) {
                MHH.debug("端末へメッセージ送信時、IPアドレス取得失敗");
            }
            throw new EscapeBusinessComponentException();
        }
        // CWK2-0047FC2 追加終了

        //CWK2-0203SI4 追加開始
        if (manager.getMsgSendTrblFlg(clientId)) {
            if (MHH.isDebug()) {
                MHH.debug(clientId + "は既に電文送信異常のため、電文送信は行いません。");
            }
            return;
        }
        //CWK2-0203SI4 追加終了

        ReceiverManager rm = ReceiverManager.getInstance();
        String userId = message.getUserId();

        // 送信電文ログ
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setRequesterName(message.getSenderFunctionName());
        execLogHelper.setExecutorName(getFunctionName());
        execLogHelper.setMessageTrace(message.toString());
        execLogHelper.writeLog();

// CWK2-0203 SI4 修正開始
//        try {
//            rm.notifyReceipt(ipAddress, message);
//        } catch (ComwareCommunicationManagerException commEx) {
//            writeFatalErrorLog(
//                    userId, "LZ00102", new String[] {"配信サーバ～端末" + ipAddress}, commEx);
//            throw new EscapeBusinessComponentException();
//        }
        try {
            rm.notifyReceipt(ipAddress, message);
        } catch (ComwareCommunicationManagerException commEx) {
            // CWK2-0141FC2 修正行
            //writeFatalErrorLog(
            writeErrorLog(
                    userId, "LZ00102", new String[] {"配信サーバ～端末" + ipAddress}, commEx);
            manager.putMsgSendTrblFlg(clientId, true);
            // パス切断処理
            new SocketCommunicationManagerController().disconnect(ipAddress);
            if (MHH.isDebug()) {
                MHH.debug("端末" + ipAddress + "の切断を行いました。");
            }
            throw new EscapeBusinessComponentException();
        }
// CWK2-0203 SI4 修正終了

    }

    /**
     * <p>[概 要] 全端末にブロードキャストします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/12/13 CWIII-0524SI 対応。</p>
     * @param message 送信メッセージ
     */
    // CWIII-0524SI 削除開始
    //protected final void csBroadcast(AbstractCsMessage message) {
    //
    //    //CWK2-0039SP 追加行
    //    message.setLogTraceKey(getLogTraceKey());
    //
    //    if (AdhocConfigMap.isNodeOffline()) {
    //        MessageHandlingHelper logger
    //            = MessageHandlerUtil.getMessageHandlingHelper(this.getClass());
    //        logger.debug("invoked csBroadcast. message = [" + message.toString() + "]");
    //        return;
    //    }
    //
    //    AlarmPublisherManager manager = AlarmPublisherManager.getInstance();
    //    Set set = manager.keySet();
    //    Iterator it = set.iterator();
    //    String clientId = null;
    //
    //    while (it.hasNext()) {
    //        clientId = (String)it.next();
    //        try {
    //            sendSpecificTerminal(clientId, message);
    //        } catch (EscapeBusinessComponentException e) {
    //            // 全端末に送信するため何もしない
    //        }
    //    }
    //
    //}
    // CWIII-0524SI 削除終了

    /**
     * <p>[概 要] 指定されたIPアドレスの配信サーバにメッセージを送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAdress  IPアドレス
     * @param message   送信メッセージ
     * @throws BusinessComponentException コンポーネントの実行に失敗した場合
     * @throws EscapeBusinessComponentException コンポーネントの実行に失敗した場合
     */
    protected final void sendSpecificPublishing(String ipAdress, IEisMessage message)
        throws BusinessComponentException, EscapeBusinessComponentException  {

        //CWK2-0039SP 追加行
        message.setLogTraceKey(getLogTraceKey());

        if (AdhocConfigMap.isNodeOffline()) {
            MessageHandlingHelper logger
                = MessageHandlerUtil.getMessageHandlingHelper(this.getClass());
            logger.debug("invoked sendSpecificPublishing. message = [" + message.toString() + "]");
            return;
        }

        CommonEisManager eisManager = CommonEisManager.getInstance();
        ISimpleEisConnection simpleConn = null;
        message.refreshMessageLength();

        try {
            simpleConn = eisManager.getOutboundConnection(ipAdress);
            simpleConn.send(message);
        } catch (ComwareEisConnectionException connEx) {
            String myAdress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
            // CWK2-0141FC2 修正行
            //writeFatalErrorLog(
            writeErrorLog(
                    null, "LZ00102", new String[] {"配信サーバ" + myAdress + "～配信サーバ" + ipAdress}, connEx);
            throw new EscapeBusinessComponentException();
        } finally {
            if (simpleConn != null) {
                simpleConn.disconnect();
            }
        }

    }

    /**
     * <p>[概 要] 全配信サーバにブロードキャストします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/10 III-V1-5-1 変更。</p>
     * @param context コンテキスト
     * @param message 送信メッセージ
     * @throws BusinessComponentException コンポーネントの実行に失敗した場合
     * @throws EscapeBusinessComponentException コンポーネントの実行に失敗した場合
     */
    protected final void eisBroadcast(BusinessComponentContext context, AbstractNodeMessage message)
        throws EscapeBusinessComponentException, BusinessComponentException {

        //CWK2-0039SP 追加行
        message.setLogTraceKey(getLogTraceKey());

        if (AdhocConfigMap.isNodeOffline()) {
            MessageHandlingHelper logger
                = MessageHandlerUtil.getMessageHandlingHelper(this.getClass());
            logger.debug("invoked eisBroadcast. message = [" + message.toString() + "]");
            return;
        }

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        // III-V1-5-1 変更開始
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //int opcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        int opcSbtCd = NullValueConstants.INT_NULL;
        try {
            // サーバ管理検索のため、自サーバの東西OPC識別CDを取得
            opcSbtCd = OperatingSiteStateManager.getSiteSbtCd(conn);
        } catch (SQLException e1) {
            throw new BusinessComponentException(e1.getMessage(), e1);
        }
        // III-V1-5-1 変更終了

        ServerBO bo = new ServerBO();
        bo.setServerKind(ServerSbtConstants.PUBLISHING);
        bo.setServerStatusFlag(SvrJotaiFlgConstants.NORMAL);
        bo.setOpcSbtCd(opcSbtCd);

        ServerSelectIpAdressDAO accesser = new ServerSelectIpAdressDAO();
        List list = null;

        try {
            list = (ArrayList)accesser.select(conn, bo);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        CommonEisManager eisManager = CommonEisManager.getInstance();
        ISimpleEisConnection simpleConn = null;
        message.refreshMessageLength();
        EscapeBusinessComponentException exception = null;

        for (int i = 0; i < list.size(); i++) {

            ServerBO row = new ServerBO();
            row = (ServerBO)list.get(i);

            try {
                simpleConn = eisManager.getOutboundConnection(row.getIpAdress());
                simpleConn.send(message);
            } catch (ComwareEisConnectionException connEx) {
                String myAdress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
                // CWK2-0141FC2 修正行
                //writeFatalErrorLog(
                writeErrorLog(
                        null, "LZ00102", new String[] {"配信サーバ" + myAdress + "～配信サーバ" + row.getIpAdress()}, connEx);
                exception = new EscapeBusinessComponentException();
            } finally {
                if (simpleConn != null) {
                    simpleConn.disconnect();
                }
            }
        }

        if (exception != null) {
            throw exception;
        }
    }

    /**
     * <p>[概 要] 非同期処理を実行します。</p>
     * <p>[詳 細] ローカル JMS キューにメッセージを送信して、Message-Driven Bean に
     *            実装された非同期処理を実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0230PT 対応により追加。</p>
     * @param connectionFactoryName JMS 接続ファクトリ名
     * @param queueName JMS キュー名
     * @param bo JMS メッセージとなるビジネスオブジェクト
     * @throws NamingException JMS リソースのルックアップに失敗した場合
     * @throws JMSException JMS で何らかの例外が発生した場合
     */
    protected void sendJmsQueueMessage(
        String connectionFactoryName,
        String queueName,
        IBusinessObject bo
    )   throws NamingException, JMSException
    {
        JMSUtil.sendJmsQueueMessage(connectionFactoryName, queueName, bo, null);
    }

    /**
     * <p>[概 要] 非同期処理を実行します。</p>
     * <p>[詳 細] リモート JMS キューにメッセージを送信して、Message-Driven Bean に
     *            実装された非同期処理を実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param connectionFactoryName JMS 接続ファクトリ名
     * @param queueName JMS キュー名
     * @param bo JMS メッセージとなるビジネスオブジェクト
     * @param ipAddress リモートサーバの IP アドレス
     * @throws NamingException JMS リソースのルックアップに失敗した場合
     * @throws JMSException JMS で何らかの例外が発生した場合
     */
    protected void sendJmsQueueMessage(
        String connectionFactoryName,
        String queueName,
        IBusinessObject bo,
        String ipAddress
    )   throws NamingException, JMSException
    {
        JMSUtil.sendJmsQueueMessage(connectionFactoryName, queueName, bo, ipAddress);
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     * @param t システム異常ログの出力原因となった例外
     */
    protected final void writeFatalErrorLog(
        String userId,
        String messageId,
        String[] messageValues,
        Throwable t
    ) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(t);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 処理異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0141FC2により追加。</p>
     * @param userId ユーザ ID
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     * @param t システム異常ログの出力原因となった例外
     */
    protected final void writeErrorLog(
        String userId,
        String messageId,
        String[] messageValues,
        Throwable t
    ) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(t);
        logHelper.writeLog();

    }

}

/*
 * $Log$
 */
