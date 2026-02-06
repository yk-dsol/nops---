package jp.co.ntt_f.ops.measurement.mdb.equipinfoget.fixtimemeasextr.fixtimemeasextr;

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
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr.FixtimeMeasExtrConstants;
import jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr.FixtimeMeasExtrReplyAcceptBT;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定時計測採取応答受付処理のMessage-Driven Beanです。</p>
 * <p>[詳 細] 非同期で定時計測採取応答受付処理ビジネストランザクションを実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public class FixtimeMeasExtrReplyAcceptMDB implements MessageDrivenBean, MessageListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrReplyAcceptMDB.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 定時計測採取応答受付処理のJMS QUEUE の JNDI名です。
     */
    public static final String QUEUE = "jms/FixtimeMeasExtrReplyAcceptMDBQueue";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = FixtimeMeasExtrConstants.FUNCTION_NAME_REPLY;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasExtrReplyAcceptMDB.class);

    /**
     * <p>[概 要] コールバックメソッドです。</p>
     * <p>[詳 細] 必ず実装されます。</p>
     * <p>[備 考] 何もしません。</p>
     * @throws CreateException EJB オブジェクトの生成に失敗した場合
     */
    public void ejbCreate() throws CreateException {
    }

    /**
     * <p>[概 要] コールバックメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 何もしません。</p>
     */
    public void ejbPassivate() {
    }

    /**
     * <p>[概 要] コールバックメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 何もしません。</p>
     */
    public void ejbActivate() {
    }

    /**
     * <p>[概 要] コールバックメソッドです。</p>
     * <p>[詳 細] 必ず実装されます。</p>
     * <p>[備 考] 何もしません。</p>
     */
    public void ejbRemove() {
    }

    /**
     * <p>[概 要] 関連付けられたメッセージ駆動コンテキストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 何もしません。</p>
     * @param mctx このインスタンスの MessageDrivenContext インタフェース
     */
    public void setMessageDrivenContext(MessageDrivenContext mctx) {
    }

    /**
     * <p>[概 要] 非同期処理のメッセージを受取ります。</p>
     * <p>[詳 細] ビジネストランザクションを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg JMS メッセージ
     */
    public void onMessage(Message msg) {

        AbstractNodeMessage message = null;

        try {
            message = (AbstractNodeMessage)((ObjectMessage)msg).getObject();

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
        execLogHelper.setUserId(message.getUserId());
        execLogHelper.setRequesterName(message.getSenderFunctionName().getValue());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(message.toString());
        execLogHelper.writeLog();

        // コンポーネントコンテキストに依頼電文セット
        BusinessComponentContext context = new BusinessComponentContext();
        context.put(IEisMessage.RECEIVED_MESSAGE_KEY, message);

        // ビジネストランザクションの実行
        FixtimeMeasExtrReplyAcceptBT bt = new FixtimeMeasExtrReplyAcceptBT(context);

        try {
            bt.action();
        } catch (EscapeBusinessComponentException e) {
            // do nothing
        } catch (BusinessComponentException e) {
            //エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper
                                    (FUNCTION_NAME, message.getUserId(), e);
            logHelper.writeLog();
        }

    }
}

/*
 * $Log: FixtimeMeasExtrReplyAcceptMDB.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */