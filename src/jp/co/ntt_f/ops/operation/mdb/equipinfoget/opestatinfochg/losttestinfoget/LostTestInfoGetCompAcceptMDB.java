package jp.co.ntt_f.ops.operation.mdb.equipinfoget.opestatinfochg.losttestinfoget;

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
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.losttestinfoget.LostTestInfoGetCompAcceptBT;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 劣化試験情報取得完了受付処理Message-Driven Beanです。</p>
 * <p>[詳 細] 非同期でユニット集計完了受付処理ビジネストランザクションを実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public class LostTestInfoGetCompAcceptMDB implements MessageDrivenBean, MessageListener {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: LostTestInfoGetCompAcceptMDB.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名。
     */
    private static final String FUNCTION_NAME = "劣化試験情報取得完了受付処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(LostTestInfoGetCompAcceptMDB.class);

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
     * @param mctx メッセージドリブンコンテキスト
     */
    public void setMessageDrivenContext(MessageDrivenContext mctx) {
    }

    /**
     * <p>[概 要] 非同期処理のメッセージを受取ります。</p>
     * <p>[詳 細] ユニット集計完了受付処理ビジネストランザクションを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg JMS メッセージ
     */
    public void onMessage(Message msg) {
        LostTestInfoGetCompBO lostTestInfoGetCompBO = null;
        try {
            lostTestInfoGetCompBO = (LostTestInfoGetCompBO) ((ObjectMessage) msg)
                            .getObject();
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
        execLogHelper.setUserId(lostTestInfoGetCompBO.getUserId());
        execLogHelper.setRequesterName(lostTestInfoGetCompBO.getSenderFunctionName());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(lostTestInfoGetCompBO.toString());
        execLogHelper.writeLog();
        // コンポーネントコンテキストに依頼電文セット
        BusinessComponentContext context = new BusinessComponentContext();
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, lostTestInfoGetCompBO);
        // ユニット集計完了受付処理の実行
        LostTestInfoGetCompAcceptBT lostTestInfoGetCompBT = new LostTestInfoGetCompAcceptBT(
                        context);
        try {
            lostTestInfoGetCompBT.action();
        } catch (EscapeBusinessComponentException e) {
            // do nothing
        } catch (BusinessComponentException e) {
            //エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                            FUNCTION_NAME, lostTestInfoGetCompBO.getUserId(), e);
            logHelper.writeLog();
        }
    }
}
/*
 * $Log: LostTestInfoGetCompAcceptMDB.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */