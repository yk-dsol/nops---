package jp.co.ntt_f.ops.operation.mdb.monitoring.powerfailmonitor.powerfailconfirm;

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
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailconfirm.PowerfailConfirmReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.monitoring.powerfailmonitor.powerfailconfirm.PowerfailConfirmBT;

/**
 * <p>[概 要] 停電確認機能Message-Driven Beanです。</p>
 * <p>[詳 細] 非同期で停電確認機能ビジネストランザクションを実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 */
public class PowerfailConfirmEntryOrUpdMDB implements MessageDrivenBean, MessageListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailConfirmEntryOrUpdMDB.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電確認登録更新非同期処理";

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
     *            このメソッドを呼び出します。</p>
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

        PowerfailConfirmReqMsgBO reqMdbMessage = null;

        try {
            reqMdbMessage = (PowerfailConfirmReqMsgBO)((ObjectMessage)msg).getObject();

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

        // 停電確認機能ビジネストランザクションの実行
        PowerfailConfirmBT bt = new PowerfailConfirmBT(context);

        try {
            bt.action();
        } catch (EscapeBusinessComponentException e) {
            // do nothing
        } catch (BusinessComponentException e) {
            //エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper
                                (FUNCTION_NAME, reqMdbMessage.getUserId(), e);
            logHelper.writeLog();
        }
    }
}

/*
 * $Log: PowerfailConfirmEntryOrUpdMDB.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
