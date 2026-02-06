package jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareamonitorterm;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareamonitorterm.SetupMonitorAreaMonitorTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorareamonitorterm.SetupMonitorAreaMonitorTermTkeBT;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.business.common.AbstractProcessor;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioNodeException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;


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
public class SetupMonitorAreaMonitorTermP2Processor extends AbstractProcessor {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaMonitorTermP2Processor.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorAreaMonitorTermP2Processor.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_MONITOR_AREA_MONITOR_TERM_P2_PROCESSOR";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupMonitorAreaMonitorTermP2Processor() {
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
        AbstractCsMessage req = (AbstractCsMessage) scenarioContent.getBusinessObject(ICsMessage.REQUEST_MESSAGE_KEY);
        // サーバ実行ログ（依頼）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(req.getPersonalUserId());
        execLogHelper.setRequesterName(req.getSenderFunctionName());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(req.toString());
        execLogHelper.writeLog();
        //シナリオコンテキスト⇒コンポーネントコンテキスト(依頼電文)
        BusinessComponentContext componentContext = new BusinessComponentContext();
        componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, req);

        //応答電文 ※作成箇所は任意 (BT, BCでもいい）
        SetupMonitorAreaMonitorTermBO resMessage = new SetupMonitorAreaMonitorTermBO();
        resMessage = (SetupMonitorAreaMonitorTermBO)req;
        resMessage.setProcessResult(ProcessResultConstants.NORMAL);
        componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

        //ビジネストランザクションの実行
        SetupMonitorAreaMonitorTermTkeBT bt = new SetupMonitorAreaMonitorTermTkeBT(componentContext);
        try {
            bt.action();

        } catch (EscapeBusinessComponentException e) {
            //エラー電文
            SetupMonitorAreaMonitorTermBO errorMessage = new SetupMonitorAreaMonitorTermBO();
            errorMessage = (SetupMonitorAreaMonitorTermBO)req;
            errorMessage.setDialogMessageId("CZ00106");
            errorMessage.setDialogMessage("");
            errorMessage.setProcessResult(ProcessResultConstants.ERROR);
            //エラー電文セット(コンポーネントコンテキスト)
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, errorMessage);
        } catch (BusinessComponentException e) {
            //エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                    FUNCTION_NAME, req.getPersonalUserId(), e);
            logHelper.writeLog();
            //エラー電文
            SetupMonitorAreaMonitorTermBO errorMessage = new SetupMonitorAreaMonitorTermBO();
            errorMessage = (SetupMonitorAreaMonitorTermBO)req;
            errorMessage.setDialogMessageId(logHelper.getDialogMessageId());
            errorMessage.setDialogMessage(logHelper.getDialogMessage());
            errorMessage.setProcessResult(ProcessResultConstants.ERROR);
            //エラー電文セット(コンポーネントコンテキスト)
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, errorMessage);
        }

        //コンポーネントコンテキスト⇒シナリオコンテキスト(応答電文)
        ICsMessage res = (ICsMessage) componentContext.get(ICsMessage.RESPONSE_MESSAGE_KEY);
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
 * $Log: SetupMonitorAreaMonitorTermP2Processor.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
