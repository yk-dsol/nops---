package jp.co.ntt_f.ops.operation.mdb.test.systemalarmtest.systemalarmtestctrl;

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
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtestctrl.SystemAlarmTestCtrlReqAcceptBT;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] システム警報試験制御要求受付処理Message-Driven Beanです。</p>
 * <p>[詳 細] 非同期でシステム警報試験制御要求受付処理ビジネストランザクションを実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 */
public class SystemAlarmTestCtrlReqAcceptMDB implements MessageDrivenBean, MessageListener {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: SystemAlarmTestCtrlReqAcceptMDB.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名。
     */
    private static final String FUNCTION_NAME = "システム警報試験制御要求受付処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SystemAlarmTestCtrlReqAcceptMDB.class);

    /**
     * <p>[概 要] EJB オブジェクトの生成時に呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws CreateException EJB オブジェクトの生成に失敗した場合
     */
    public void ejbCreate() throws CreateException { }

    /**
     * <p>[概 要] 非同期処理のメッセージを受取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void ejbPassivate() { }

    /**
     * <p>[概 要] 非同期処理のメッセージを受取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void ejbActivate() { }

    /**
     * <p>[概 要] コンテナでは、メッセージ駆動オブジェクトの有効期間を終わらせる前に
     *           このメソッドを呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void ejbRemove() { }

    /**
     * <p>[概 要] 関連付けられたメッセージ駆動コンテキストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mctx このインスタンスの MessageDrivenContext インタフェース
     */
    public void setMessageDrivenContext(MessageDrivenContext mctx) { }

    /**
     * <p>[概 要] 非同期処理のメッセージを受取ります。</p>
     * <p>[詳 細] システム警報試験制御要求受付処理ビジネストランザクションを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg JMS メッセージ
     */
    public void onMessage(Message msg)
    {
        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        SystemAlarmTestReqInfoBO systemAlarmTestReqInfoBO = null;

        try {
            systemAlarmTestReqInfoBO = (SystemAlarmTestReqInfoBO)((ObjectMessage)msg).getObject();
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
        execLogHelper.setUserId(systemAlarmTestReqInfoBO.getUserId());
        execLogHelper.setRequesterName(systemAlarmTestReqInfoBO.getSenderFunctionName());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(systemAlarmTestReqInfoBO.toString());
        execLogHelper.writeLog();

        // コンポーネントコンテキストに依頼電文セット
        BusinessComponentContext context = new BusinessComponentContext();
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, systemAlarmTestReqInfoBO);
        // システム警報試験制御要求受付処理BTの実行
        SystemAlarmTestCtrlReqAcceptBT bt = new SystemAlarmTestCtrlReqAcceptBT(context);
        try {
            bt.action();
        } catch (EscapeBusinessComponentException e) {
            // do nothing
        } catch (BusinessComponentException e) {
            //エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                                FUNCTION_NAME, systemAlarmTestReqInfoBO.getUserId(), e);
            logHelper.writeLog();
        }

        if (MHH.isDebug()) {
            MHH.debug("End   " + this.getClass().getName());
        }
    }
}

/*
 * $Log: SystemAlarmTestCtrlReqAcceptMDB.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
