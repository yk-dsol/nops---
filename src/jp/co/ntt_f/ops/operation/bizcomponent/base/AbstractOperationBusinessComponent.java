package jp.co.ntt_f.ops.operation.bizcomponent.base;

import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisClientId;
import jp.co.ntt_f.ops.base.util.jms.JMSUtil;

/**
 * <p>[概 要] 業務サーバに配備されるビジネスコンポーネントの骨格実装です。</p>
 * <p>[詳 細] jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent を拡張し、
 *            いくつかのヘルパーメソッドを追加しています。</p>
 * <p>[備 考] (以下を参照)</p>
 * <b>電文項目の自動設定について</b>
 * <p>このクラスが提供する sendMessage メソッドでは電文内の以下の項目を自動設定します。</p>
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
 * @author 上田 友彦
 */
public abstract class AbstractOperationBusinessComponent
    extends AbstractBusinessComponent
{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractOperationBusinessComponent.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractOperationBusinessComponent() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected AbstractOperationBusinessComponent(BusinessComponentContext context) {
        super(context);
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
     * <p>[概 要] 一時パスを用いて電文を送信します。</p>
     * <p>[詳 細] 送信する電文にクライアント ID を自動設定するために
     *            オーバーライドしています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress 送信先サーバの IP アドレス
     * @param message 送信する電文
     * @throws ComwareEisConnectionException 電文の送信に失敗した場合
     */
    protected void sendMessage(String ipAddress, AbstractNodeMessage message)
        throws ComwareEisConnectionException
    {
 
        // 自動設定する電文項目のうち、クライアント ID のみスーパークラスでは
        // 設定できない項目なのでこのクラスで設定する。
        message.setEisClientId(EisClientId.OPERATION);

        super.sendMessage(ipAddress, message);

    }

}

/*
 * $Log: AbstractOperationBusinessComponent.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
