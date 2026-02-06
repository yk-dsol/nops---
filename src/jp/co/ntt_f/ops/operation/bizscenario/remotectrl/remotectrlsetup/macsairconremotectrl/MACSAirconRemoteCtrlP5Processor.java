package jp.co.ntt_f.ops.operation.bizscenario.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconRemoteCtrlScrEndReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconRemoteCtrlScrEndReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconRemoteCtrlScrEndCtrlBT;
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
public class MACSAirconRemoteCtrlP5Processor extends AbstractProcessor {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlP5Processor.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "「ＭＡＣＳ空調遠隔制御」プロセッサ５";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconRemoteCtrlP5Processor.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MACSAirconRemoteCtrlP5Processor() {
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
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // シナリオコンテント
        ScenarioContent scenarioContent = scenarioContext.getContent();
        // コンポーネントコンテキスト
        BusinessComponentContext componentContext = new BusinessComponentContext();

        // 要求電文
        MACSAirconRemoteCtrlScrEndReqMsgBO requestBO
                = (MACSAirconRemoteCtrlScrEndReqMsgBO) scenarioContent.getBusinessObject(
                        ICsMessage.REQUEST_MESSAGE_KEY);
        componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, requestBO);

        // 応答電文
        MACSAirconRemoteCtrlScrEndReplyMsgBO responseBO
                = new MACSAirconRemoteCtrlScrEndReplyMsgBO(requestBO);
        componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);


        // サーバ実行ログ（要求）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(requestBO.getUserId());
        execLogHelper.setRequesterName(requestBO.getSenderFunctionName());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(requestBO.toString());
        execLogHelper.writeLog();

        // ビジネストランザクション
        MACSAirconRemoteCtrlScrEndCtrlBT bt
                = new MACSAirconRemoteCtrlScrEndCtrlBT(componentContext);
        try {
            bt.action();
        } catch (EscapeBusinessComponentException e) {
            // コンポーネント実行例外

            // 処理ステータス「異常」
            responseBO.setProcessResult(ProcessResultConstants.ERROR);
        } catch (BusinessComponentException e) {
            // コンポーネント実行例外
            // システム異常ログ
            FatalErrorLogHelper logHelper
                    = LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, requestBO.getUserId(), e);
            logHelper.writeLog();

            // 応答電文
            responseBO.setDialogMessageId(logHelper.getDialogMessageId());
            responseBO.setDialogMessage(logHelper.getDialogMessage());
            // 処理ステータス「異常」
            responseBO.setProcessResult(ProcessResultConstants.ERROR);
        } finally {
            // 応答電文
            scenarioContent.putBusinessObject(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

            // サーバ実行ログ（応答）
            execLogHelper.setRequestOrResponse(false);
            execLogHelper.setMessageTrace(String.valueOf(responseBO));
            execLogHelper.writeLog();
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }
}


/*
 * $Log: MACSAirconRemoteCtrlP5Processor.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

