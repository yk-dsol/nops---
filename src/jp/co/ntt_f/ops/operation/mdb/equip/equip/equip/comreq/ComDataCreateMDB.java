package jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq;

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
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.ComDataCreateMdbBT;

/**
 * <p>[概 要] 全国共通データ変更要求のMDB機能です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松田 哲郎
 */
public class ComDataCreateMDB implements MessageDrivenBean, MessageListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComDataCreateMDB.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "全国共通データ変更要求MDB機能";

    /**
     * <p>[概 要] 特にありません。</p>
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
     * @param newArg0 このインスタンスの MessageDrivenContext インタフェース
     */
    public void setMessageDrivenContext(MessageDrivenContext newArg0) { }

    /**
     * <p>[概 要] 非同期処理のメッセージを受取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg JMS メッセージ
     */
    public void onMessage(Message msg) {

        ComDataCreateMdbMessageBO comDataCreateMdbMessage = null;

        try {
            comDataCreateMdbMessage = (ComDataCreateMdbMessageBO)((ObjectMessage)msg).getObject();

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
        execLogHelper.setUserId(comDataCreateMdbMessage.getUserId());
        execLogHelper.setRequesterName(comDataCreateMdbMessage.getSenderFunctionName());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(comDataCreateMdbMessage.toString());
        execLogHelper.writeLog();

        BusinessComponentContext context = new BusinessComponentContext();
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, comDataCreateMdbMessage);

        try {
            ComDataCreateMdbBT bt = new ComDataCreateMdbBT(context);
            bt.action();
        } catch (EscapeBusinessComponentException e) {
            // なにもしない
        } catch (BusinessComponentException e) {
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                                FUNCTION_NAME, comDataCreateMdbMessage.getUserId(), e);
            logHelper.writeLog();
        }
    }
}

/*
 * $Log: ComDataCreateMDB.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
