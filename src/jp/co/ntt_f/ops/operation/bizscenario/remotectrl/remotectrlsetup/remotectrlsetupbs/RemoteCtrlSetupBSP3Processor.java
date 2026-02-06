package jp.co.ntt_f.ops.operation.bizscenario.remotectrl.remotectrlsetup.remotectrlsetupbs;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.AbstractRemoteCtrlSetupRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.AbstractRemoteCtrlSetupResponseMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetup.DropDownListSelChgCtrlProcBT;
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
public class RemoteCtrlSetupBSP3Processor extends AbstractProcessor {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: RemoteCtrlSetupBSP3Processor.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RemoteCtrlSetupBSP3Processor.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "遠隔制御設定プロセッサ３";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteCtrlSetupBSP3Processor() {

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

        //依頼電文
        ScenarioContent scenarioContent = scenarioContext.getContent();
        // コンポーネントコンテキスト生成
        BusinessComponentContext componentContext = new BusinessComponentContext();
        // 電文取得
        AbstractRemoteCtrlSetupRequestMsgBO requestBO = (AbstractRemoteCtrlSetupRequestMsgBO) scenarioContent
                        .getBusinessObject(ICsMessage.REQUEST_MESSAGE_KEY);
        // 要求電文を設定
        componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, requestBO);

        // 応答電文を生成
        AbstractRemoteCtrlSetupResponseMsgBO responseBO = requestBO.getResponseMessage();

        // 応答電文を設定
        componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

        // サーバ実行ログ（依頼）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(requestBO.getUserId());
        execLogHelper.setRequesterName(requestBO.getSenderFunctionName());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(requestBO.toString());
        execLogHelper.writeLog();

        // ドロップダウンリスト選択変更制御処理
        // ドロップダウンリスト選択変更制御処理ビジネストランザクション(DropDownListSelChgCtrlProcBT)
        DropDownListSelChgCtrlProcBT bt = new DropDownListSelChgCtrlProcBT(
                        componentContext);
        try {
            // 実行
            bt.action();

            //コンポーネントコンテキスト⇒シナリオコンテキスト(応答電文)
            responseBO = (AbstractRemoteCtrlSetupResponseMsgBO) componentContext
                            .get(ICsMessage.RESPONSE_MESSAGE_KEY);
            // 処理ステータスを結果電文へ格納
            responseBO.setProcessResult(ProcessResultConstants.NORMAL);
            // 結果電文をコンポーネントコンテキストに格納
            scenarioContent.putBusinessObject(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

        } catch (BusinessComponentException e) {

            // 例外発生

            //エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                            FUNCTION_NAME, requestBO.getUserId(), e);
            logHelper.writeLog();

            // 応答電文にエラーを設定
            responseBO = (AbstractRemoteCtrlSetupResponseMsgBO) componentContext
                            .get(ICsMessage.RESPONSE_MESSAGE_KEY);
            responseBO.setDialogMessageId(logHelper.getDialogMessageId());
            responseBO.setDialogMessage(logHelper.getDialogMessage());
            responseBO.setProcessResult(ProcessResultConstants.ERROR);

            //エラー電文セット(コンポーネントコンテキスト)
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
        } catch (EscapeBusinessComponentException e) {
            // do nothing
        }

        //コンポーネントコンテキスト⇒シナリオコンテキスト(応答電文)
        ICsMessage res = (ICsMessage) componentContext
                        .get(ICsMessage.RESPONSE_MESSAGE_KEY);
        scenarioContent.putBusinessObject(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        // サーバ実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);

        execLogHelper.setMessageTrace(String.valueOf(res));

        execLogHelper.writeLog();
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }
}

/*
 * $Log: RemoteCtrlSetupBSP3Processor.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
