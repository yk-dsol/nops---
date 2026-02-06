package jp.co.ntt_f.ops.measurement.bizcomponent.base;

import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisClientId;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.jms.JMSUtil;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;

/**
 * <p>[概 要] 計測情報収集サーバに配備されるビジネスコンポーネントの骨格実装です。</p>
 * <p>[詳 細] jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent を拡張し、
 *            いくつかのヘルパーメソッドを追加しています。</p>
 * <p>[備 考] (以下を参照)</p>
 * <b>電文項目の自動設定について</b>
 * <p>このクラスが提供する sendMessage メソッドでは電文内の以下の項目を
 *    自動設定します。</p>
 * <ol type="1">
 * <li>総電文長</li>
 * <li>クライアント ID</li>
 * <li>送信元 IP アドレス</li>
 * </ol>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractMeasurementBusinessComponent
    extends AbstractBusinessComponent
{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMeasurementBusinessComponent.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストファクトリーです.
     */
    public static final String JNDI_FACTORY = "weblogic.jndi.WLInitialContextFactory";

    /**
     * このコンポーネントの実行契機となった電文に設定されているユーザ ID です。
     */
    private String userId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractMeasurementBusinessComponent() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected AbstractMeasurementBusinessComponent(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 初期処理の時点で、このビジネスコンポーネントを実行する契機となった
     *            電文からユーザ ID を取得し、内部の処理で使用します。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 初期処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理の実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        IEisMessage eisMsg
            = (IEisMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        ITimeoutMessage timeOutMsg
            = (ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
        AbstractRmiRequestMessage rmiMsg
            = (AbstractRmiRequestMessage)context.get(IRmiMessage.REQUEST_MESSAGE_KEY);

        if (eisMsg != null) {
            this.userId = eisMsg.getUserId();
        } else if (timeOutMsg != null) {
            this.userId = timeOutMsg.getUserId();
        } else if (rmiMsg != null) {
            this.userId = rmiMsg.getUserId();
        } else {
            this.userId = null;
        }

        String functionName = getFunctionName();

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(this.userId);
        logHelper.setMessageId("LZ00106");
        logHelper.setMessageValues(new String[] {functionName});
        logHelper.writeLog();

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
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        String functionName = getFunctionName();

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(this.userId);
        logHelper.setMessageId("LZ00107");
        logHelper.setMessageValues(new String[] {functionName});
        logHelper.writeLog();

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
     * <p>[概 要] 非同期処理を実行します。</p>
     * <p>[詳 細] リモート JMS キューにメッセージを送信して、Message-Driven Bean に
     *            実装された非同期処理を実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param connectionFactoryName コネクションファクトリ名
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
     * <p>[概 要] 一時パスを用いて電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 自動設定する電文項目についてはクラス説明を参照して下さい。</p>
     * @param ipAddress 送信先ノードの IP アドレス
     * @param message 送信する電文
     * @throws ComwareEisConnectionException 電文の送信に失敗した場合
     */
    protected final void sendMessage(String ipAddress, AbstractNodeMessage message)
        throws ComwareEisConnectionException
    {

        // 自動設定する電文項目のうち、クライアント ID のみスーパークラスでは
        // 設定できない項目なのでこのクラスで設定する。
        message.setEisClientId(EisClientId.MEASUREMENT);

        super.sendMessage(ipAddress, message);

    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ユーザ ID には初期処理で取得したユーザ ID を設定します。</p>
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     * @param t システム異常ログの出力原因となった例外
     */
    protected final void writeFatalErrorLog(
        String messageId,
        String[] messageValues,
        Throwable t
    ) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setUserId(this.userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(t);
        logHelper.writeLog();

    }

}

/*
 * $Log: AbstractMeasurementBusinessComponent.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
