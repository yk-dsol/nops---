package jp.co.ntt_f.ops.operation.mdb.monitoring.confirmalarm.confirmalarmdetail;

import javax.ejb.CreateException;
import javax.ejb.MessageDrivenBean;
import javax.ejb.MessageDrivenContext;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.ObjectMessage;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmBO;
import jp.co.ntt_f.ops.operation.bizcomponent.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmBT;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 非同期処理(Message-Driven Bean)です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class ConfirmAlarmEntryOrUpdMDB implements MessageDrivenBean, MessageListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmEntryOrUpdMDB.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報確認登録更新非同期処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ConfirmAlarmEntryOrUpdMDB.class);

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * <p>[概 要] EJB オブジェクトの生成時に呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws CreateException EJB オブジェクトの生成に失敗した場合
     */
    public void ejbCreate() throws CreateException {
    }

    /**
     * <p>[概 要] 非同期処理のメッセージを受取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void ejbPassivate() {
    }

    /**
     * <p>[概 要] 非同期処理のメッセージを受取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void ejbActivate() {
    }

    /**
     * <p>[概 要] コンテナでは、メッセージ駆動オブジェクトの有効期間を終わらせる前に
     *           このメソッドを呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void ejbRemove() {
    }

    /**
     * <p>[概 要] 関連付けられたメッセージ駆動コンテキストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newArg0 このインスタンスの MessageDrivenContext インタフェース
     */
    public void setMessageDrivenContext(MessageDrivenContext newArg0) {
    }

    /**
     * <p>[概 要] 非同期処理のメッセージを受取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg JMS メッセージ
     */
    public void onMessage(Message msg) {

        ConfirmAlarmBO reqMdbMessage = null;

        try {
            reqMdbMessage = (ConfirmAlarmBO)((ObjectMessage)msg).getObject();
        } catch (JMSException e) {
            FatalErrorLogHelper fatalLogHelper = new FatalErrorLogHelper();
            fatalLogHelper.setExecutorName(FUNCTION_NAME);
            fatalLogHelper.setException(e);
            fatalLogHelper.writeLog();
            return;
        }

        // サーバ実行ログ（依頼）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(reqMdbMessage.getUserId());
        execLogHelper.setRequesterName(FUNCTION_NAME);
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(reqMdbMessage.toString());
        execLogHelper.writeLog();

        // コンポーネントコンテキストに依頼電文セット
        BusinessComponentContext context = new BusinessComponentContext();
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqMdbMessage);
        // Business Transaction の実行
        ConfirmAlarmBT bt = new ConfirmAlarmBT(context);
        try {
            bt.action();
        } catch (EscapeBusinessComponentException e) {
            // BTでログ出力を行なっているのでなにもしない
        } catch (BusinessComponentException e) {
            // BTでログ出力を行なっているのでなにもしない
        } catch (Exception e) {
            // エラーログ
            writeErrorLog(reqMdbMessage, e);
        }
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMdbMessage 警報確認の要求電文
     * @param ex 異常ログの出力原因となった例外
     */
    private void writeErrorLog(ConfirmAlarmBO reqMdbMessage,
            Exception ex) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(SYSTEM_ERROR_LOG);
        logHelper.setUserId(reqMdbMessage.getUserId());
        logHelper.setException(ex);
        logHelper.writeLog();
    }

}

/*
 * $Log: ConfirmAlarmEntryOrUpdMDB.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
