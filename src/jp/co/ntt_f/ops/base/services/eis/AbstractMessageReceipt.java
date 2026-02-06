package jp.co.ntt_f.ops.base.services.eis;

import jp.co.nttcom.raspberry.common.connection.IMessage;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;
import jp.co.nttcom.raspberry.services.clientnotification.IReceipt;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;

/**
 * <p>[概 要] サーバ・EIS 間通信機能で受信した電文を受け取るリスナの骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/04/03 重井 真 CWK2-0039SP ログ改善
 */
public abstract class AbstractMessageReceipt implements IReceipt {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMessageReceipt.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractMessageReceipt() {
    }

    /**
     * <p>[概 要] サーバ・EIS 間通信機能で受信した電文を受け取ります。</p>
     * <p>[詳 細] デフォルトの実装は executeBusinessComponent メソッドを実行するのみと
     *            なっています。サブクラスは必要に応じてこのメソッドをオーバーライドし、
     *            適切な処理を実装して下さい。</p>
     * <p>[備 考] デフォルトの実装では executeBusinessComponent メソッドが例外を
     *            スローした場合、受信した電文は破棄されます。</p>
     * @param clientId クライアント ID
     * @param message 受信した電文
     * @throws ComwareCommunicationManagerException メッセージ ID に関連付けられた
     *         ビジネスコンポーネントが存在しない、またはビジネスコンポーネントの
     *         生成に失敗した場合
     */
    public void notifyReceipt(String clientId, IMessage message)
        throws ComwareCommunicationManagerException
    {
        executeBusinessComponent(message);
    }

    /**
     * <p>[概 要] 受信した電文に関連付けられたビジネスコンポーネントを実行します。</p>
     * <p>[詳 細] 受信した電文からメッセージ ID を取得し、そのメッセージ ID に
     *            関連付けられたビジネスコンポーネントを実行します。</p>
     * <p>[備 考] メッセージ ID に関連付けられたビジネスコンポーネントが存在しない場合、
     *            受信した電文は破棄されます。</p>
     * @param message 受信した電文
     * @throws ComwareCommunicationManagerException メッセージ ID に関連付けられた
     *         ビジネスコンポーネントが存在しない、またはビジネスコンポーネントの
     *         生成に失敗した場合
     */
    protected final void executeBusinessComponent(IMessage message)
        throws ComwareCommunicationManagerException
    {

        IEisMessage eisMessage = (IEisMessage)message;
        String messageId = eisMessage.getMessageId();

        BusinessComponentCache cache = BusinessComponentCache.getInstance();
        Class clazz = cache.get(messageId);

        if (clazz == null) {
            throw new ComwareCommunicationManagerException(
                "No such message ID (" + messageId + ")");
        }

        IBusinessComponent bc = null;

        try {
            bc = (IBusinessComponent)clazz.newInstance();
        } catch (InstantiationException insEx) {
            throw new ComwareCommunicationManagerException(insEx);
        } catch (IllegalAccessException iaEx) {
            throw new ComwareCommunicationManagerException(iaEx);
        }

        writeServerExecutionLog(eisMessage, bc);

        BusinessComponentContext context = new BusinessComponentContext();
        setUpContext(context, message);
        context.put(IEisMessage.RECEIVED_MESSAGE_KEY, message);

        bc.setBusinessComponentContext(context);

        try {
            bc.action();
        } catch (EscapeBusinessComponentException escEx) {
            // 何もする必要がない
        } catch (BusinessComponentException bizEx) {
            String executorName = bc.getFunctionName();
            String userId = eisMessage.getUserId();
            FatalErrorLogHelper logHelper
                = LogUtil.createFatalErrorLogHelper(executorName, userId, bizEx);
            logHelper.writeLog();
        }

    }

    /**
     * <p>[概 要] コンテキストの初期設定を行います。</p>
     * <p>[詳 細] デフォルトでは何もしません。
     *            サブクラスが必要に応じてオーバーライドして下さい。</p>
     * <p>[備 考] コンテキストへの受信した電文の設定については、このクラスが
     *            このメソッドを実行した後に行います。
     *            このため、サブクラスが独自にコンテキストへ受信した電文を設定しても
     *            無意味な処理となるため、実装しないようにして下さい。</p>
     * @param context コンテキスト
     * @param message 受信した電文
     */
    protected void setUpContext(
        BusinessComponentContext context,
        IMessage message
    ) {
    }

    /**
     * <p>[概 要] 機能実行ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 受信した電文
     * @param bc ビジネスコンポーネント
     */
    private void writeServerExecutionLog(IEisMessage message, IBusinessComponent bc) {

        String requesterName = null;

        if (message instanceof AbstractNodeMessage) {
            AbstractNodeMessage nodeMessage = (AbstractNodeMessage)message;
            requesterName = nodeMessage.getSenderFunctionName().getValue();
        } else if (message instanceof AbstractMureMessage) {
            requesterName = "MURE/IMRE";
        } else {
            requesterName = "(Unknown)";
        }

        ServerExecutionLogHelper logHelper = new ServerExecutionLogHelper();
        logHelper.setRequesterName(requesterName);
        logHelper.setRequestOrResponse(true);
        logHelper.setExecutorName(bc.getFunctionName());
        logHelper.setUserId(message.getUserId());
        //CWK2-0039SP 修正行
        //logHelper.setMessageTrace(message.toString());
        logHelper.setMessageTrace(message.toSimplifiedString());
        logHelper.writeLog();

    }

}

/*
 * $Log: AbstractMessageReceipt.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
