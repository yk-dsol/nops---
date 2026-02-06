package jp.co.ntt_f.ops.publishing.mdb.termmanage.alarmpublishing.severedestruction;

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
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction.SevereDestructionSevereOperationBT;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 激甚切替処理（激甚運用中）のMessage-Driven Beanです。</p>
 * <p>[詳 細] 激甚切替処理（激甚運用中）のビジネストランザクションを実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0230PT 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/4/13 大藪 有理 初版
 */
public class SevereDestructionSevereOperationMDB implements MessageDrivenBean, MessageListener {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: SevereDestructionSevereOperationMDB.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名。
     */
    private static final String FUNCTION_NAME = "激甚切替処理（激甚運用中）MDB機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SevereDestructionSevereOperationMDB.class);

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

        SevereDestructionSevereOperationBO severeOperationBO = null;

        try {
            severeOperationBO = (SevereDestructionSevereOperationBO)((ObjectMessage)msg).getObject();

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
        execLogHelper.setUserId(severeOperationBO.getUserId());
        execLogHelper.setRequesterName(severeOperationBO.getSenderFunctionName());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(severeOperationBO.toString());
        execLogHelper.writeLog();

        // コンポーネントコンテキストに依頼電文セット
        BusinessComponentContext context = new BusinessComponentContext();
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, severeOperationBO);

        try {
            // 激甚切替処理（激甚運用中）
            SevereDestructionSevereOperationBT severeOperationBT = new SevereDestructionSevereOperationBT(context);
            severeOperationBT.action();

        } catch (EscapeBusinessComponentException e) {
            // 例外処理はなし

        } catch (BusinessComponentException e) {
            FatalErrorLogHelper logHelper
                = LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, severeOperationBO.getUserId(), e);
            logHelper.writeLog();
        }
    }
}

/*
 * $Log: SevereDestructionSevereOperationMDB.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
