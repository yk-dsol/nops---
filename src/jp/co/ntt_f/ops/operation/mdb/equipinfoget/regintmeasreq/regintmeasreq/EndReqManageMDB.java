package jp.co.ntt_f.ops.operation.mdb.equipinfoget.regintmeasreq.regintmeasreq;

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
import jp.co.ntt_f.ops.message.mdb.equipinfoget.regintmeasreq.regintmeasreq.EndReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq.EndReqManageBT;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 終了要求管理機能Message-Driven Beanです。</p>
 * <p>[詳 細] 非同期で終了要求管理機能ビジネストランザクションを実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public class EndReqManageMDB implements MessageDrivenBean, MessageListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EndReqManageMDB.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "終了要求管理機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EndReqManageMDB.class);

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
     * <p>[詳 細] 終了要求管理機能ビジネストランザクションを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg JMS メッセージ
     */
    public void onMessage(Message msg) {

        EndReqBO endReqBO = null;

        try {
            endReqBO = (EndReqBO)((ObjectMessage)msg).getObject();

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
        execLogHelper.setUserId(endReqBO.getUserId());
        execLogHelper.setRequesterName(endReqBO.getSenderFunctionName());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(endReqBO.toString());
        execLogHelper.writeLog();

        // コンポーネントコンテキストに依頼電文セット
        BusinessComponentContext context = new BusinessComponentContext();
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, endReqBO);

        // 終了要求管理機能ビジネストランザクションの実行
        EndReqManageBT bt = new EndReqManageBT(context);

        try {
            bt.action();
        } catch (EscapeBusinessComponentException e) {
            // do nothing
        } catch (BusinessComponentException e) {
            //エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper
                                (FUNCTION_NAME, endReqBO.getUserId(), e);
            logHelper.writeLog();
        }
    }
}

/*
 * $Log: EndReqManageMDB.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */