package jp.co.ntt_f.ops.operation.bizscenario.monitoring.manyalarmmasklist.manyalarmmasklist;

import jp.co.nttcom.raspberry.business.common.AbstractProcessor;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioNodeException;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmCancelBT;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListCancelRsltMsgBO;

/**
 * <p>[概 要] プロセッサクラスです。</p>
 * <p>[詳 細] 業務処理を実施します。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class ManyAlarmMaskListP2Processor extends AbstractProcessor {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskListP2Processor.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ManyAlarmMaskListP2Processor.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "多発警報マスク解除処理プロセッサ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ManyAlarmMaskListP2Processor() {
        super();
    }


    /**
     * <p>[概 要] processメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param scenarioContext シナリオコンテキスト
     * @throws ComwareScenarioNodeException シナリオノードがスローする例外
     */
    public void process(ScenarioContext scenarioContext)
        throws ComwareScenarioNodeException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        //依頼電文
        ScenarioContent scenarioContent = scenarioContext.getContent();
        AbstractCsMessage req = (AbstractCsMessage)
                   scenarioContent.getBusinessObject(ICsMessage.REQUEST_MESSAGE_KEY);
        // サーバ実行ログ（依頼）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(req.getUserId());
        execLogHelper.setRequesterName(req.getSenderFunctionName());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(req.toString());
        execLogHelper.writeLog();
        //シナリオコンテキスト⇒コンポーネントコンテキスト(依頼電文)
        BusinessComponentContext context = new BusinessComponentContext();
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);

        //応答電文 ※作成箇所は任意 (BT, BCでもいい）
        ManyAlarmMaskListCancelRsltMsgBO mAlarmCancelRsltMsgBO = new ManyAlarmMaskListCancelRsltMsgBO(req);
        mAlarmCancelRsltMsgBO.setProcessResult(ProcessResultConstants.NORMAL);
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, mAlarmCancelRsltMsgBO);

        //ビジネストランザクションの実行
        ManyAlarmCancelBT bt = new ManyAlarmCancelBT(context);
        try {
            bt.action();

        } catch (EscapeBusinessComponentException e) {
            // do nothing
        } catch (BusinessComponentException e) {
            //エラーログ
            FatalErrorLogHelper logHelper =
                LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, req.getUserId(), e);
            logHelper.writeLog();
            //エラー電文
            ManyAlarmMaskListCancelRsltMsgBO mAlarmCancelErrorRsltMsgBO = new ManyAlarmMaskListCancelRsltMsgBO(req);
            mAlarmCancelErrorRsltMsgBO.setDialogMessageId(logHelper.getDialogMessageId());
            mAlarmCancelErrorRsltMsgBO.setDialogMessage(logHelper.getDialogMessage());
            mAlarmCancelErrorRsltMsgBO.setProcessResult(ProcessResultConstants.ERROR);
            //エラー電文セット(コンポーネントコンテキスト)
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, mAlarmCancelErrorRsltMsgBO);
        }

        //コンポーネントコンテキスト⇒シナリオコンテキスト(応答電文)
        ICsMessage res = (ICsMessage)
                        context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        scenarioContent.putBusinessObject(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        // サーバ実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(res.toString());
        execLogHelper.writeLog();

        if (MHH.isDebug()) {
            MHH.debug("End   " + this.getClass().getName());
        }

    }
}


/*
 * $Log: ManyAlarmMaskListP2Processor.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
