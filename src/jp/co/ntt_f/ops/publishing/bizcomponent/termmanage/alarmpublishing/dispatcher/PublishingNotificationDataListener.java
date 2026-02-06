package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.dispatcher;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.INotificationData;
import jp.co.nttcom.raspberry.services.clientnotification.INotificationDataListener;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;

/**
 * <p>[概 要] 監視サーバからの電文を受信するクラスです。</p>
 * <p>[詳 細] 受信した電文のメッセージIDにしたがって、ビジネスコンポーネントを起動します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 */
public final class PublishingNotificationDataListener implements INotificationDataListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PublishingNotificationDataListener.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電文受信処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(PublishingNotificationDataListener.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PublishingNotificationDataListener() {
    }

    /**
     * <p>[機 能] 監視サーバからの電文を受信するクラスです。</p>
     * <p>[説 明] 電文ＩＤに対応するビジネスコンポーネントを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param notificationData 受信データ
     */
    public final void notificationDataArrived(INotificationData notificationData) {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        //電文を解析
        AbstractCsMessage message = (AbstractCsMessage)notificationData.getMessage();
        String messageId = message.getMessageId();

        // 電文受信ログ
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setRequesterName(message.getSenderFunctionName());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(message.toString());
        execLogHelper.writeLog();

        PublishingListenerCache cache = PublishingListenerCache.getInstance();
        Class clazz = cache.get(messageId);

        if (MHH.isDebug()) {
            MHH.debug("messageId:" + messageId);
            MHH.debug("clazz:" + clazz);
        }

        //電文に対応するクラスが取得できなかった場合
        if (clazz == null) {
            writeErrorLog(message, "LZ00105", null);
            return;
        }

        IBusinessComponent bc = null;

        try {
            bc = (IBusinessComponent)clazz.newInstance();
        } catch (InstantiationException insEx) {
            writeErrorLog(message, "LB01001", insEx);
            return;

        } catch (IllegalAccessException iaEx) {
            writeErrorLog(message, "LB01001", iaEx);
            return;

        }

        BusinessComponentContext context = new BusinessComponentContext();
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, message);
        bc.setBusinessComponentContext(context);

        try {
            bc.action();
        } catch (EscapeBusinessComponentException escEx) {

        } catch (BusinessComponentException bizEx) {
            String executorName = bc.getFunctionName();
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(executorName, null, bizEx);
            logHelper.writeLog();

        } catch (Exception ex) {
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();

            String executorName = bc.getFunctionName();
            logHelper.setExecutorName(executorName);
            logHelper.setMessageId("LZ00104");
            logHelper.setException(ex);

            logHelper.writeLog();
        }

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }

    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message ＣＳ電文
     * @param errorMessageId エラーメッセージＩＤ
     * @param e 例外
     */
    private void writeErrorLog(AbstractCsMessage message, String errorMessageId, Throwable e) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setException(e);
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(errorMessageId);
        logHelper.setMessageValues(new String[]{message.getMessageId()});
        logHelper.writeLog();
    }
}

/*
 * $Log: PublishingNotificationDataListener.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */