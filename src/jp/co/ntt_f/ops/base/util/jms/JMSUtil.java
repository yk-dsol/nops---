package jp.co.ntt_f.ops.base.util.jms;

import java.util.Hashtable;

import javax.jms.JMSException;
import javax.jms.ObjectMessage;
import javax.jms.Queue;
import javax.jms.QueueConnection;
import javax.jms.QueueConnectionFactory;
import javax.jms.QueueSender;
import javax.jms.QueueSession;
import javax.jms.Session;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.nttcom.raspberry.services.cache.CacheManager;
import jp.co.nttcom.raspberry.services.cache.ComwareObjectNotFoundException;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0039SP 追加開始
import jp.co.ntt_f.ops.base.util.log.ILogTraceKeyGetter;
import jp.co.ntt_f.ops.base.util.log.ILogTraceKeySetter;
import jp.co.ntt_f.ops.base.util.log.LogTraceKeyHolder;
//CWK2-0039SP 追加終了

/**
 * <p>[概 要] JMS のためのユーティリティメソッドコネクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 内部で Raspberry フレームワークのキャッシュ機能を使用しているため、
 *            このクラスが提供するユーティリティメソッドを実行する場合には、
 *            アプリケーションサーバ起動時にキャッシュ機能を初期化して下さい。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic Server 8.1J SP4</p>
 * <p>[履 歴] CWK2-0039SP 対応</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/04/10 重井 真 CWK2-0039SP ログ改善
 */
public final class JMSUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: JMSUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 開始コンテキストのファクトリクラス名です。
     */
    private static final String INITIAL_CONTEXT_FACTORY
        = "weblogic.jndi.WLInitialContextFactory";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private JMSUtil() {
    }

    /**
     * <p>[概 要] JMS キューへビジネスオブジェクトを送信します。</p>
     * <p>[詳 細] ビジネスオブジェクトをオブジェクトメッセージとして
     *            JMS キューへ送信します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param connectionFactoryName コネクションファクトリ名
     * @param queueName JMS キュー名
     * @param bo ビジネスオブジェクト
     * @param ipAddress リモートサーバの IP アドレス。ローカルサーバなら null
     * @throws NamingException JNDI ツリーからのオブジェクト取得に失敗した場合
     * @throws JMSException JMS キューへのメッセージ送信に失敗した場合
     */
    public static void sendJmsQueueMessage(
        String connectionFactoryName,
        String queueName,
        IBusinessObject bo,
        String ipAddress
    )   throws NamingException, JMSException
    {

        //CWK2-0039SP 追加行
        embedLogTraceKey(bo);

        if (AdhocConfigMap.isNodeOffline()) {
            MessageHandlingHelper logger
                = MessageHandlerUtil.getMessageHandlingHelper(JMSUtil.class);
            logger.debug("send message = [" + bo + "]");
            return;
        }

        boolean isFirstTry = true;
        boolean completed = false;

        while (!completed) {
            // JMS 接続ファクトリと JMS キューを取得する
            JMSResources resources = getJMSResources(
                connectionFactoryName, queueName, ipAddress, isFirstTry);

            QueueConnectionFactory connectionFactory = resources.getConnectionFactory();
            Queue queue = resources.getQueue();
            QueueConnection queueConnection = null;
            QueueSession queueSession = null;
            QueueSender queueSender = null;

            try {
                // JMS 接続ファクトリからキュー接続を取得する
                queueConnection = connectionFactory.createQueueConnection();

                // キュー接続を開始する
                queueConnection.start();

                // JMS セッションを生成する
                queueSession
                    = queueConnection.createQueueSession(false, Session.AUTO_ACKNOWLEDGE);

                // キューセンダを生成する
                queueSender = queueSession.createSender(queue);

                // ビジネスオブジェクトからオブジェクトメッセージを生成する
                ObjectMessage message = queueSession.createObjectMessage(bo);

                // オブジェクトメッセージを JMS キューへ送信する
                queueSender.send(message);

                completed = true;
            } catch (JMSException jmsEx) {
                if (isFirstTry) {
                    String exMessage = jmsEx.getMessage();

                    if ((exMessage != null) && (exMessage.equals("Destination not found"))) {
                        // リモートサーバの再起動によってキャッシュされていた
                        // オブジェクトが無効になっている場合のみ、初回送信時に
                        // 上記の詳細メッセージが格納された JMS 例外がスローされる。
                        // この場合、キャッシュを参照しないようにしてリトライする
                        isFirstTry = false;
                    } else {
                        throw jmsEx;
                    }
                } else {
                    throw jmsEx;
                }
            } finally {
                if (queueSender != null) {
                    queueSender.close();
                }

                if (queueSession != null) {
                    queueSession.close();
                }

                if (queueConnection != null) {
                    queueConnection.close();
                }
            }
        }

    }

    /**
     * <p>[概 要] JNDI ツリーから JMS リソースを取得します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>JMS キューへのメッセージ送信で必要となる JMS 接続ファクトリと
     *     JMS キューを JNDI ツリーから取得します。</li>
     * <li>キャッシュを参照する場合、かつキャッシュに JMS リソースが
     *     存在する場合はキャッシュから取得した JMS リソースを返します。</li>
     * <li>キャッシュを参照しない場合、または JMS リソースがキャッシュに
     *     存在しない場合は開始コンテキストをルックアップして取得した
     *     JMS リソースを返します。</li>
     * <li>取得した JMS リソースこのメソッドでキャッシュへ格納します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param connectionFactoryName JMS 接続ファクトリ名
     * @param queueName JMS キュー名
     * @param ipAddress リモートサーバの IP アドレス。ローカルサーバなら null
     * @param readCache キャッシュを参照する場合は true、そうでなければ false
     * @return JMS リソースを格納したオブジェクト
     * @throws NamingException JMS リソースの取得に失敗した場合
     */
    private static JMSResources getJMSResources(
        String connectionFactoryName,
        String queueName,
        String ipAddress,
        boolean readCache
    )   throws NamingException
    {

        QueueConnectionFactory connectionFactory = null;
        Queue queue = null;
        Context initialContext = null;

        CacheManager cacheManager = CacheManager.getInstance();

        // キャッシュから JMS 接続ファクトリを取得する
        try {
            connectionFactory
                = (QueueConnectionFactory)cacheManager.retrieveObject(connectionFactoryName);
        } catch (ComwareObjectNotFoundException notFoundEx) {
            // 何もしない
        }

        if (!readCache || (connectionFactory == null)) {
            // キャッシュを参照しない場合、またはキャッシュに JMS 接続ファクトリが
            // 存在しない場合は JNDI ツリーから JMS 接続ファクトリを取得する
            initialContext = getInitialContext(ipAddress, readCache);

            connectionFactory
                = (QueueConnectionFactory)initialContext.lookup(connectionFactoryName);
        }

        // JMS 接続ファクトリをキャッシュする
        cacheManager.storeObject(connectionFactoryName, connectionFactory);

        // キャッシュから JMS キューを取得する
        try {
            queue = (Queue)cacheManager.retrieveObject(queueName);
        } catch (ComwareObjectNotFoundException notFoundEx) {
            // 何もしない
        }

        if (!readCache || (queue == null)) {
            // キャッシュを参照しない場合、またはキャッシュに JMS キューが
            // 存在しない場合は JNDI ツリーから JMS キューを取得する
            if (initialContext == null) {
                // JMS 接続ファクトリ取得時点で開始コンテキストを
                // 取得していない場合はこの時点で取得する
                initialContext = getInitialContext(ipAddress, readCache);
            }

            queue = (Queue)initialContext.lookup(queueName);
        }

        // JMS キューをキャッシュする
        cacheManager.storeObject(queueName, queue);

        return new JMSResources(connectionFactory, queue);

    }

    /**
     * <p>[概 要] 開始コンテキストを取得します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>キャッシュを参照しない場合、またはキャッシュに開始コンテキストが
     *     存在しない場合は開始コンテキストを生成して返します。</li>
     * <li>キャッシュを参照する場合、かつキャッシュに開始コンテキストが
     *     存在する場合はキャッシュから取得した開始コンテキストを返します。</li>
     * <li>環境プロパティについてはリモートサーバの IP アドレスが
     *     指定されている場合のみ設定します。</li>
     * <li>取得した開始コンテキストはこのメソッドでキャッシュへ格納します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress リモートサーバの IP アドレス。ローカルサーバなら null
     * @param readCache キャッシュを参照する場合は true、そうでなければ false
     * @return 開始コンテキスト
     * @throws NamingException 開始コンテキストの生成に失敗した場合
     */
    private static Context getInitialContext(String ipAddress, boolean readCache)
        throws NamingException
    {

        boolean isRemoteServer = ((ipAddress != null) && (ipAddress.length() > 0));
        String initialContextName = null;

        if (isRemoteServer) {
            initialContextName = "RemoteJMSServer@" + ipAddress;
        } else {
            initialContextName = "LocalJMSServer";
        }

        CacheManager cacheManager = CacheManager.getInstance();
        Context initialContext = null;

        // Raspberry フレームワークのキャッシュ機能はキャッシュ内容の置換を
        // 許さないため、キャッシュ参照の有無に関係なく常にキャッシュから
        // 開始コンテキストを取得する必要がある
        try {
            initialContext
                = (Context)cacheManager.retrieveObject(initialContextName);
        } catch (ComwareObjectNotFoundException notFoundEx) {
            // 何もしない
        }

        // キャッシュを参照しない場合、またはキャッシュに開始コンテキストが
        // 存在しない場合は開始コンテキストを新たに生成する
        if (!readCache || (initialContext == null)) {
            Hashtable env = null;

            // リモートサーバの場合のみ環境プロパティを編集する
            if (isRemoteServer) {
                env = new Hashtable();
                env.put(Context.INITIAL_CONTEXT_FACTORY, INITIAL_CONTEXT_FACTORY);
                env.put(Context.PROVIDER_URL, "t3://" + ipAddress + ":7001");
            }

            initialContext = new InitialContext(env);
        }

        // 開始コンテキストをキャッシュする
        cacheManager.storeObject(initialContextName, initialContext);

        return initialContext;

    }

    /**
     * <p>[概 要] オブジェクトへログトレースキーを設定します。</p>
     * <p>[詳 細] 以下の条件を全て満たす場合に、現在キャッシュしている
     *            ログトレースキーを指定されたオブジェクトへ設定します。</p>
     * <ol type="1">
     * <li>スレッドに関連付けてキャッシュしているログトレースキーが null ではない。</li>
     * <li>オブジェクトの型が jp.co.ntt_f.ops.base.util.log.ILogTraceKeySetter である。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @param o 設定対象のオブジェクト
     */
    private static void embedLogTraceKey(Object o) {

        if (o instanceof ILogTraceKeyGetter) {
            ILogTraceKeyGetter getterImpl = (ILogTraceKeyGetter)o;

            // すでにログトレースキーがオブジェクトに設定されている場合は何もしない
            if (getterImpl.getLogTraceKey() != null) {
                return;
            }
        }

        String logTraceKey = LogTraceKeyHolder.get();

        // ログトレースキーがキャッシュされていない場合は何もしない
        if (logTraceKey == null) {
            return;
        }

        // オブジェクトがログトレースキーの設定をサポートしない場合は何もしない
        if (!(o instanceof ILogTraceKeySetter)) {
            return;
        }

        ILogTraceKeySetter setterImpl = (ILogTraceKeySetter)o;
        setterImpl.setLogTraceKey(logTraceKey);

    }

}

/*
 * $Log: JMSUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
