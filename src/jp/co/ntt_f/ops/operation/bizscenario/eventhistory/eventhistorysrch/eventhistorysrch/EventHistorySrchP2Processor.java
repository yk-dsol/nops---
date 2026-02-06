package jp.co.ntt_f.ops.operation.bizscenario.eventhistory.eventhistorysrch.eventhistorysrch;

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
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchInfoBT;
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
public class EventHistorySrchP2Processor extends AbstractProcessor {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: EventHistorySrchP2Processor.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "プロセッサクラス（イベント履歴検索設定画面表示）";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EventHistorySrchP2Processor.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EventHistorySrchP2Processor() {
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

//↓↓共通処理です。
        //依頼電文を取得します。
        ScenarioContent scenarioContent = scenarioContext.getContent();
        AbstractCsMessage req = (AbstractCsMessage)
            scenarioContent.getBusinessObject(ICsMessage.REQUEST_MESSAGE_KEY);
        // サーバ実行ログ（依頼）のインスタンスを生成します。
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(req.getUserId());
        execLogHelper.setRequesterName(req.getSenderFunctionName());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(req.toString());
        execLogHelper.writeLog();
        //シナリオコンテキスト⇒コンポーネントコンテキスト(依頼電文)のインスタンスを生成します。
        BusinessComponentContext context = new BusinessComponentContext();
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
//↑↑共通処理です。
        //ビジネストランザクションの実行します。
        EventHistorySrchInfoBT tbt = new EventHistorySrchInfoBT(context);
        try {
            tbt.action();
//↓↓共通処理です。 ※エラー電文クラスは任意です。
        } catch (EscapeBusinessComponentException e) {
            // do nothing
        } catch (BusinessComponentException e) {
            //エラーログです。
            FatalErrorLogHelper logHelper =
                LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, req.getUserId(), e);
            logHelper.writeLog();
            //エラー電文のインスタンスを生成します。
            EventHistorySrchResBO resBO =
            new EventHistorySrchResBO((AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY));
            resBO.setDialogMessageId(logHelper.getDialogMessageId());
            resBO.setDialogMessage(logHelper.getDialogMessage());
            resBO.setProcessResult(ProcessResultConstants.ERROR);
            //エラー電文セット(コンポーネントコンテキスト)します。
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
        }
//↑↑共通処理です。

//↓↓共通処理です。
        //コンポーネントコンテキスト⇒シナリオコンテキスト(応答電文)です。
        ICsMessage res = (ICsMessage)
                context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        scenarioContent.putBusinessObject(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        // サーバ実行ログ（応答）です。
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(res.toString());
        execLogHelper.writeLog();
//↑↑共通処理です。
        if (MHH.isDebug()) {
             MHH.debug("End   " + this.getClass().getName());
        }
    }
}

/*
 * $Log: EventHistorySrchP2Processor.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
