package jp.co.ntt_f.ops.monitoring.mdb.support.supportalarmanalyze.supportalarmanalyze;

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
//CWK2-0001SP 修正
//import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.EditInfoAlarmBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.EditInfoAlarmListBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.SupportAlarmAnalyzeBT;

/**
 * <p>[概 要] 非同期処理(Message-Driven Bean)です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/03/20 CWK2-0001SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福 初版
 * @author 2006/03/20 内海 淳 CWK2-0001SP 対応
 */
public class SupportJudgeMDB implements MessageDrivenBean, MessageListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportJudgeMDB.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応警報分析MDB";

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

        //CWK2-0001SP 修正
        //EditInfoAlarmBO editMdbMessage = null;
        EditInfoAlarmListBO editMdbMessage = null;

        try {
            //CWK2-0001SP 修正
            //editMdbMessage = (EditInfoAlarmBO)((ObjectMessage)msg).getObject();
            editMdbMessage = (EditInfoAlarmListBO)((ObjectMessage)msg).getObject();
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
        execLogHelper.setUserId(editMdbMessage.getUserId());
        execLogHelper.setRequesterName(editMdbMessage.getSenderFunctionName());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(editMdbMessage.toString());
        execLogHelper.writeLog();

        // コンポーネントコンテキストに依頼電文セット
        BusinessComponentContext context = new BusinessComponentContext();
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, editMdbMessage);
        // Business Transaction の実行
        SupportAlarmAnalyzeBT bt = new SupportAlarmAnalyzeBT(context);
        try {
            bt.action();
        } catch (EscapeBusinessComponentException e) {
            // do nothing
        } catch (BusinessComponentException e) {
            // エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                                FUNCTION_NAME, editMdbMessage.getUserId(), e);
            logHelper.writeLog();
        }
    }
}

/*
 * $Log: SupportJudgeMDB.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
