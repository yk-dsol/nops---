package jp.co.ntt_f.ops.operation.common.bizscenario.endreqaccept;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.operation.common.bizcomponent.endreqaccept.EndReqSendCommBC;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.common.endreqaccept.EndResBO;
import jp.co.ntt_f.ops.message.mdb.equipinfoget.regintmeasreq.regintmeasreq.EndReqBO;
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
public class EndReqAcceptP1Processor extends AbstractProcessor {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: EndReqAcceptP1Processor.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "終了要求受付機能";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EndReqAcceptP1Processor() {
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

        // シナリオコンテント
        ScenarioContent scenarioContent = scenarioContext.getContent();
        // コンポーネントコンテキスト
        BusinessComponentContext componentContext = new BusinessComponentContext();

        // CS間要求電文の取得
        AbstractCsMessage requestBO =
            (AbstractCsMessage) scenarioContent.getBusinessObject(ICsMessage.REQUEST_MESSAGE_KEY);

        // サーバ実行ログ（要求）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(requestBO.getUserId());
        execLogHelper.setRequesterName(requestBO.getSenderFunctionName());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(requestBO.toString());
        execLogHelper.writeLog();

        // CS間応答電文の生成
        EndResBO responseBO = new EndResBO(requestBO);

        // 終了要求電文の生成
        EndReqBO endReqBO = new EndReqBO(requestBO);
        componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, endReqBO);
        // 終了要求送信処理
        EndReqSendCommBC bc = new EndReqSendCommBC(componentContext);

        try {
            // 処理実行
            bc.action();

            // 処理ステータス「正常」
            responseBO.setProcessResult(ProcessResultConstants.NORMAL);
        } catch (EscapeBusinessComponentException e) {
            // 何も実行しません。
        } catch (BusinessComponentException e) {
            // システム異常ログ
            FatalErrorLogHelper logHelper
                    = LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, requestBO.getUserId(), e);
            logHelper.writeLog();

            // 処理ステータス「異常」
            responseBO.setProcessResult(ProcessResultConstants.ERROR);
            responseBO.setDialogMessage(logHelper.getDialogMessage());
        }

        // CS間応答電文の設定
        scenarioContent.putBusinessObject(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

        // サーバ実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(responseBO.toString());
        execLogHelper.writeLog();
    }
}


/*
 * $Log: EndReqAcceptP1Processor.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
