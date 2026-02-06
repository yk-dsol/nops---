package jp.co.ntt_f.ops.operation.bizscenario.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlScrInitDispReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlScrInitDispReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlScrInitDispCtrlBT;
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
public class GeneralEquipRemoteCtrlP1Processor extends AbstractProcessor {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlP1Processor.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "一般設備遠隔制御";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GeneralEquipRemoteCtrlP1Processor() {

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

        // シナリオコンテキスト
        ScenarioContent scenarioContent = scenarioContext.getContent();
        // コンポーネントコンテキスト
        BusinessComponentContext context = new BusinessComponentContext();

        // 要求電文
        GeneralEquipRemoteCtrlScrInitDispReqMsgBO req =
           (GeneralEquipRemoteCtrlScrInitDispReqMsgBO)scenarioContent.getBusinessObject(ICsMessage.REQUEST_MESSAGE_KEY);
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);

        // 応答電文
        GeneralEquipRemoteCtrlScrInitDispReplyMsgBO reply = new GeneralEquipRemoteCtrlScrInitDispReplyMsgBO(req);
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, reply);

        // サーバ実行ログ（要求）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(req.getUserId());
        execLogHelper.setRequesterName(req.getSenderFunctionName());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(req.toString());
        execLogHelper.writeLog();

        // ビジネストランザクションの実行
        GeneralEquipRemoteCtrlScrInitDispCtrlBT bt = new GeneralEquipRemoteCtrlScrInitDispCtrlBT(
                        context);
        try {
            bt.action();

        } catch (EscapeBusinessComponentException e) {

        } catch (BusinessComponentException e) {
            // エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                            FUNCTION_NAME, req.getUserId(), e);
            logHelper.writeLog();

            // 応答電文にエラーメッセージをセット
            reply.setDialogMessageId(logHelper.getDialogMessageId());
            reply.setDialogMessage(logHelper.getDialogMessage());
            reply.setProcessResult(ProcessResultConstants.ERROR);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, reply);
        }

        // コンポーネントコンテキスト⇒シナリオコンテキスト(応答電文)
        reply = (GeneralEquipRemoteCtrlScrInitDispReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        scenarioContent.putBusinessObject(ICsMessage.RESPONSE_MESSAGE_KEY, reply);

        // サーバ実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(reply.toString());
        execLogHelper.writeLog();
    }
}

/*
 * $Log: GeneralEquipRemoteCtrlP1Processor.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
