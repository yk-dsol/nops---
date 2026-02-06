package jp.co.ntt_f.ops.snmp.bizcomponent.base;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;
import jp.co.nttcom.raspberry.services.clientnotification.ReceiverManager;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisClientId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderIpAddress;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.snmp.base.AbstractClientIdHolder;
import jp.co.ntt_f.ops.snmp.base.MeasurementClientIdHolder;
import jp.co.ntt_f.ops.snmp.base.MonitoringClientIdHolder;

/**
 * <p>[概 要] 通信サーバに配備される SNMP 機能のビジネスコンポーネントの骨格実装です。</p>
 * <p>[詳 細] jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent を拡張し、
 *            いくつかのヘルパーメソッドを追加しています。</p>
 * <p>[備 考] (以下を参照)</p>
 * <b>電文項目の自動設定について</b>
 * <p>このクラスが提供する send* メソッドでは電文内の以下の項目を自動設定します。</p>
 * <ol type="1">
 * <li>総電文長</li>
 * <li>クライアント ID</li>
 * <li>送信元 IP アドレス</li>
 * <li>ログトレースキー</li>
 * </ol>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2003/03/28 重井 真 CWK2-0039SP ログ改善
 */
public abstract class AbstractSnmpBusinessComponent extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractSnmpBusinessComponent.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractSnmpBusinessComponent() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected AbstractSnmpBusinessComponent(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 監視サーバへ電文を送信します。</p>
     * <p>[詳 細] SNMP 装置の IP アドレスからどの常駐パスを使用するかを決定し、
     *            その常駐パスを使用して電文を送信します。</p>
     * <p>[備 考] このメソッドでは通信サーバ内部の常駐パスクライアントサービスへ
     *            処理を委譲するため、送信の成否判定を行うことができません。
     *            このため、このメソッドは何も返さない (例外をスローしない) 点に
     *            注意して下さい。</p>
     * @param snmpIpAddress SNMP 装置の IP アドレス
     * @param message 送信する電文
     */
    protected final void sendToMonitoringServer(
        String snmpIpAddress,
        AbstractNodeMessage message
    ) {

        if (AdhocConfigMap.isNodeOffline()) {
            MessageHandlingHelper logger
                = MessageHandlerUtil.getMessageHandlingHelper(this.getClass());
            logger.debug("invoked sendToMonitoringServer"
                + ". SNMP IP Address = [" + snmpIpAddress + "]"
                + ", message = [" + message.toString() + "]");
            return;
        }

        AbstractClientIdHolder holder = MonitoringClientIdHolder.getInstance();
        sendByStationedPath(snmpIpAddress, message, holder);

    }

    /**
     * <p>[概 要] 計測情報収集サーバへ電文を送信します。</p>
     * <p>[詳 細] SNMP 装置の IP アドレスからどの常駐パスを使用するかを決定し、
     *            その常駐パスを使用して電文を送信します。</p>
     * <p>[備 考] このメソッドでは通信サーバ内部の常駐パスクライアントサービスへ
     *            処理を委譲するため、送信の成否判定を行うことができません。
     *            このため、このメソッドは何も返さない (例外をスローしない) 点に
     *            注意して下さい。</p>
     * @param snmpIpAddress SNMP 装置の IP アドレス
     * @param message 送信する電文
     */
    protected final void sendToMeasurementServer(
        String snmpIpAddress,
        AbstractNodeMessage message
    ) {

        if (AdhocConfigMap.isNodeOffline()) {
            MessageHandlingHelper logger
                = MessageHandlerUtil.getMessageHandlingHelper(this.getClass());
            logger.debug(
                "invoked sendToMeasurementServer. message = [" + message.toString() + "]");
            return;
        }

        AbstractClientIdHolder holder = MeasurementClientIdHolder.getInstance();
        sendByStationedPath(snmpIpAddress, message, holder);

    }

    /**
     * <p>[概 要] 一時パスを用いて電文を送信します。</p>
     * <p>[詳 細] このメソッドはサポートされません。このメソッドを呼び出した場合は
     *            ただちに UnsupportedOperationException がスローされます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress 送信先ノードの IP アドレス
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
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     * @param t システム異常ログの出力原因となった例外
     */
    private void writeFatalErrorLog(
        String messageId,
        String[] messageValues,
        Throwable t
    ) {

        String userId = AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID);
        writeFatalErrorLog(userId, messageId, messageValues, t);

    }

    /**
     * <p>[概 要] 常駐パスを用いて電文を送信します。</p>
     * <p>[詳 細] 通信サーバ内部の常駐パスクライアントサービスへ ReceiverManager
     *            経由で処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param snmpIpAddress SNMP 装置の IP アドレス
     * @param message 送信する電文
     * @param holder クライアント ID 管理クラスのインスタンス
     */
    private void sendByStationedPath(
        String snmpIpAddress,
        AbstractNodeMessage message,
        AbstractClientIdHolder holder
    ) {

        String clientId = holder.get(snmpIpAddress);

        message.setEisClientId(new EisClientId(clientId));
        message.setSenderIpAddress(new SenderIpAddress(
            AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS)));
        //CWK2-0039SP 追加行
        message.setLogTraceKey(getLogTraceKey());
        message.refreshMessageLength();

        ReceiverManager rm = ReceiverManager.getInstance();

        // 常駐パスが確立しない限り、通信サーバは SNMP 装置からの接続を許さない
        // ので、変数 clientId が null であったり、ReceiverManager にリスナが
        // 登録されていないという状況はありえない。
        // また、常駐パスクライアントサービスは例外をスローしないよう製造するので
        // この try/catch はあくまでコンパイラ向けのコードである点に注意。
        // (この例外で電文を破棄するケースは想定していないということ)
        try {
            rm.notifyReceipt(clientId, message);
        } catch (ComwareCommunicationManagerException commEx) {
            writeFatalErrorLog("LZ00104", null, commEx);
        }

    }

}

/*
 * $Log: AbstractSnmpBusinessComponent.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
