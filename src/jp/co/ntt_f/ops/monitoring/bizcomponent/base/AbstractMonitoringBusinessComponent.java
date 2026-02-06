package jp.co.ntt_f.ops.monitoring.bizcomponent.base;

import java.util.Map;

import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.IInboundConnectionPathInfo;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.simple.ISimpleEisInboundConnection;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.ReceiptClientId;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisClientId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderIpAddress;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.eis.CommonEisManager;
// 故障管理ID:0001962 削除行
//import jp.co.ntt_f.ops.base.services.eis.stationedpath.server.StationedPathInfoManager;
import jp.co.ntt_f.ops.base.util.jms.JMSUtil;
// CWK2-0141FC2 追加行
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// 故障管理ID:0001962 追加行
import jp.co.ntt_f.ops.monitoring.base.services.eis.stationedpath.server.MediationStationedPathInfoManager;
import jp.co.ntt_f.ops.monitoring.base.services.publisher.MessagePublisher;

/**
 * <p>[概 要] 監視サーバに配備されるビジネスコンポーネントの骨格実装です。</p>
 * <p>[詳 細] jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent を拡張し、
 *            いくつかのヘルパーメソッドを追加しています。</p>
 * <p>[備 考] (以下を参照)</p>
 * <b>電文項目の自動設定について</b>
 * <p>このクラスが提供する send* メソッドでは電文内の以下の項目を自動設定します。</p>
 * <ol type="1">
 * <li>サーバ・EIS間通信機能によって送信する電文</li>
 * <ul>
 * <li>総電文長</li>
 * <li>クライアント ID</li>
 * <li>送信元 IP アドレス</li>
 * <li>ログトレースキー</li>
 * </ul>
 * <li>クライアント・サーバ間通知機能によって送信する電文</li>
 * <ul>
 * <li>クライアント ID</li>
 * <li>送信元 IP アドレス</li>
 * <li>ログトレースキー</li>
 * </ul>
 * </ol>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP 対応。
 *            2006/09/14 CWK2-0141FC2 対応。
 *            2007/05/21 CWK2-0040S後 追加。
 *            2013/07/31 故障管理ID:0001962 対応。</p>
 * <p>Copyright(c) 2005,2013 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/03/28 重井 真 CWK2-0039SP ログ改善
 * @author 2006/09/14 西村 正英 CWK2-0141FC2 ログレベル変更
 * @author 2007/05/21 大久保 彰 CWK2-0040S後 追加
 * @author 2013/07/31 林 範そく 故障管理ID:0001962 故障対応
 */
public abstract class AbstractMonitoringBusinessComponent
    extends AbstractBusinessComponent
{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMonitoringBusinessComponent.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractMonitoringBusinessComponent() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected AbstractMonitoringBusinessComponent(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 配信サーバへ電文を送信します。</p>
     * <p>[詳 細] 現在、監視サーバに接続されている全ての配信サーバへ電文を送信します。</p>
     * <p>[備 考] 全ての配信サーバへ電文を送信するため、1 つの配信サーバへの送信に
     *            失敗しても、システム異常ログを出力して処理を継続します。
     *            このため、このメソッドは例外をスローしない点に注意して下さい。</p>
     * @param message 送信する電文
     */
    protected final void sendToPublishingServer(AbstractCsMessage message) {

        //CWK2-0039SP 追加開始
        message.setClientId(ReceiptClientId.MONITORING);
        message.setSenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
        message.setLogTraceKey(getLogTraceKey());
        //CWK2-0039SP 追加終了

        if (AdhocConfigMap.isNodeOffline()) {
            MessageHandlingHelper logger
                = MessageHandlerUtil.getMessageHandlingHelper(this.getClass());
            logger.debug(
                "invoked sendToPublishingServer. message = [" + message.toString() + "]");
            return;
        }

        //CWK2-0039SP 削除開始
        //message.setClientId(ReceiptClientId.MONITORING);
        //message.setSenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
        //CWK2-0039SP 削除終了

        MessagePublisher msgPublisher = MessagePublisher.getInstance();
        msgPublisher.publishMessage(message);

    }

    /**
     * <p>[概 要] 通信サーバへ電文を送信します。</p>
     * <p>[詳 細] 通信サーバの IP アドレスからどの常駐パスを使用するかを決定し、
     *            その常駐パスを使用して電文を送信します。</p>
     * <p>[備 考] 送信エラーが発生した場合は、ログを出力して電文を破棄します。
     *            これは業務プログラムで何らかの回復措置を行うことがないためです。</p>
     * @param ipAddress 通信サーバ の IP アドレス
     * @param message 送信する電文
     */
    protected final void sendToMediationServer(
        String ipAddress,
        AbstractNodeMessage message
    ) {

        //CWK2-0039SP 追加開始
        message.setEisClientId(new EisClientId(ReceiptClientId.MONITORING));
        message.setSenderIpAddress(
            new SenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS)));
        message.setLogTraceKey(getLogTraceKey());
        message.refreshMessageLength();
        //CWK2-0039SP 追加終了

        if (AdhocConfigMap.isNodeOffline()) {
            MessageHandlingHelper logger
                = MessageHandlerUtil.getMessageHandlingHelper(this.getClass());
            logger.debug(
                "invoked sendToMediationServer. message = [" + message.toString() + "]");
            return;
        }

        // システム異常ログ出力用のユーザ ID をあらかじめ取得する
        String userId = message.getUserId();

        // 故障管理ID:0001962 変更行
        //StationedPathInfoManager manager = StationedPathInfoManager.getInstance();
        MediationStationedPathInfoManager manager = MediationStationedPathInfoManager.getInstance();
        Map map = manager.nextDownstreamInfo(ipAddress);

        if (map == null) {
            Throwable t = new Exception("Could not get a downstream connection. "
                + "ipAddress = [" + ipAddress + "]");
            // CWK2-0141FC2 修正開始
//            writeFatalErrorLog(
//                userId, "LZ00102", new String[] {"監視サーバ～通信サーバ"}, t);
            writeErrorLog(
                userId, "LZ00102", new String[] {"監視サーバ～通信サーバ"}, t);
            // CWK2-0141FC2 修正終了
            return;
        }

        //CWK2-0039SP 削除開始
        //message.setEisClientId(new EisClientId(ReceiptClientId.MONITORING));
        //message.setSenderIpAddress(
        //    new SenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS)));
        //message.refreshMessageLength();
        //CWK2-0039SP 削除終了

        CommonEisManager em = CommonEisManager.getInstance();

        // 故障管理ID:0001962 変更行
        //IInboundConnectionPathInfo pathInfo
        //    = (IInboundConnectionPathInfo)map.get(StationedPathInfoManager.PATH_INFO);
        IInboundConnectionPathInfo pathInfo
            = (IInboundConnectionPathInfo)map.get(MediationStationedPathInfoManager.PATH_INFO);

        try {
            ISimpleEisInboundConnection simpleConn
                = em.getInboundConnection("InboundMediationServer", pathInfo);
            simpleConn.send(message);
        } catch (ComwareEisConnectionException connEx) {
            // CWK2-0141FC2 修正開始
//            writeFatalErrorLog(
//                userId, "LZ00102", new String[] {"監視サーバ～通信サーバ"}, connEx);
            writeErrorLog(
                userId, "LZ00102", new String[] {"監視サーバ～通信サーバ"}, connEx);
            // CWK2-0141FC2 修正終了
        }

    }

    /**
     * <p>[概 要] 通信サーバへ電文を送信します()</p>
     * <p>[詳 細] 通信サーバの IP アドレスからどの常駐パスを使用するかを決定し、
     *            その常駐パスを使用して電文を送信します。</p>
     * <p>[備 考] 送信エラーが発生した場合は、ログを出力して電文を破棄します。
     *            ログを確認し、対応してください。</p>
     * <p>[履 歴] CWK2-0040S後 追加</p>
     * @param ipAddress 通信サーバ の IP アドレス
     * @param message 送信する電文
     * @return 判断結果 通信サーバへ電文送信が出来たならtrue、
     * 　　　　　　　　　そうでなければ false
     */
    protected final boolean sendMessageToMediation(
        String ipAddress,
        AbstractNodeMessage message
    ) {

        //送信電文を作成
        message.setEisClientId(new EisClientId(ReceiptClientId.MONITORING));
        message.setSenderIpAddress(
            new SenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS)));
        message.setLogTraceKey(getLogTraceKey());
        message.refreshMessageLength();

        //ノード間通信モードがオフラインかの判定
        //trueはオフライン・falseはオンライン
        if (AdhocConfigMap.isNodeOffline()) {
            MessageHandlingHelper logger
                = MessageHandlerUtil.getMessageHandlingHelper(this.getClass());
            logger.debug(
                "invoked sendToMediationServer. message = [" + message.toString() + "]");
            return true;
        }

        //クライアントID・接続パス情報取得実行
        // 故障管理ID:0001962 変更行
        //StationedPathInfoManager manager = StationedPathInfoManager.getInstance();
        MediationStationedPathInfoManager manager = MediationStationedPathInfoManager.getInstance();
        Map map = manager.nextDownstreamInfo(ipAddress);

        //取得できなかった場合は、呼び出し元にてWarningログを出力する
        if (map == null) {
            return false;
        }

        CommonEisManager em = CommonEisManager.getInstance();

        // 故障管理ID:0001962 変更行
        //IInboundConnectionPathInfo pathInfo
        //    = (IInboundConnectionPathInfo)map.get(StationedPathInfoManager.PATH_INFO);
        IInboundConnectionPathInfo pathInfo
            = (IInboundConnectionPathInfo)map.get(MediationStationedPathInfoManager.PATH_INFO);

        //通信サーバへの電文送信処理実行
        //送信できなかった場合は、呼び出し元にてWarningログを出力する
        try {
            ISimpleEisInboundConnection simpleConn
                = em.getInboundConnection("InboundMediationServer", pathInfo);
            simpleConn.send(message);
        } catch (ComwareEisConnectionException connEx) {
            return false;
        }

        return true;

    }

    /**
     * <p>[概 要] 非同期処理を実行します。</p>
     * <p>[詳 細] ローカル JMS キューにメッセージを送信して、Message-Driven Bean に
     *            実装された非同期処理を実行します。</p>
     * <p>[備 考] 特にありません。</p>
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
     * <p>[概 要] 一時パスを用いて電文を送信します。</p>
     * <p>[詳 細] このメソッドはサポートされません。このメソッドを呼び出した場合は
     *            ただちに UnsupportedOperationException がスローされます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress 送信先サーバの IP アドレス
     * @param message 送信する電文
     * @throws ComwareEisConnectionException 電文の送信に失敗した場合
     * @throws UnsupportedOperationException このメソッドを呼び出した場合
     */
    protected final void sendMessage(
        String ipAddress,
        AbstractNodeMessage message
    )   throws ComwareEisConnectionException
    {
        throw new UnsupportedOperationException();
    }

    /**
     * <p>[概 要] 処理異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/09/14 CWK2-0141FC2 対応により追加。</p>
     * @param userId ユーザ ID
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     * @param t 処理異常ログの出力原因となった例外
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

}

/*
 * $Log: AbstractMonitoringBusinessComponent.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
