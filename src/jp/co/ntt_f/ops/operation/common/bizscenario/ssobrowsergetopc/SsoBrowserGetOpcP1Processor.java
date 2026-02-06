package jp.co.ntt_f.ops.operation.common.bizscenario.ssobrowsergetopc;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.common.SsoBrowserGetOpcSbtCdReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.common.SsoBrowserGetOpcSbtCdReqMsgBO;
import jp.co.ntt_f.ops.operation.bizscenario.monitoring.commonitormanage.opcdivget.OpcDivGetP1Processor;
import jp.co.ntt_f.ops.operation.common.bizcomponent.ssobrowsergetopc.SsoBrowserGetOpcBT;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.business.common.AbstractProcessor;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioNodeException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;


/**
 * <p>[概 要] プロセッサクラスです。</p>
 * <p>[詳 細] 業務処理を実施します。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * 
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class SsoBrowserGetOpcP1Processor extends AbstractProcessor {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id$";

    /**
     * 東西OPC識別CD検索要求電文INFOログのメッセージＩＤです。
     */
    private static final String GET_OPC_INFO = "LZ00129";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(OpcDivGetP1Processor.class);

    /**
     * 実行機能名。
     */
    private static final String FUNCTION_NAME = "東西OPC識別CD検索処理プロセッサ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SsoBrowserGetOpcP1Processor() {
        super();
    }

    /**
     * <p>[概 要] processメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param scenarioContext シナリオコンテキスト
     * @throws ComwareScenarioNodeException シナリオノードがスローする例外
     */
    public void process(ScenarioContext scenarioContext)
            throws ComwareScenarioNodeException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 依頼電文
        ScenarioContent scenarioContent = scenarioContext.getContent();
        SsoBrowserGetOpcSbtCdReqMsgBO requestBO =
                (SsoBrowserGetOpcSbtCdReqMsgBO) scenarioContent
                        .getBusinessObject(ICsMessage.REQUEST_MESSAGE_KEY);

        // サーバ実行ログ（依頼）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(requestBO.getUserId());
        execLogHelper.setRequesterName(requestBO.getSenderFunctionName());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(requestBO.toString());
        execLogHelper.writeLog();

        // 電文IDを取得
        String messageId = requestBO.getMessageId();
        // 分岐タイプを取得
        int branchType = requestBO.getBranchType();
        // 検索条件を取得
        String searchCriteria = requestBO.getSearchCriteria();
        // 東西OPC識別CD検索要求電文ログ出力
        writeLog(requestBO, GET_OPC_INFO, new String[] {
                "branchType = " + branchType + ", searchCriteria = " + searchCriteria});

        // シナリオコンテキスト⇒コンポーネントコンテキスト(依頼電文)
        BusinessComponentContext context = new BusinessComponentContext();
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, requestBO);

        // 応答電文を生成
        SsoBrowserGetOpcSbtCdReplyMsgBO responseBO =
                new SsoBrowserGetOpcSbtCdReplyMsgBO(requestBO);
        // 初期値にエラーを設定（処理正常時は Nomal で上書きされます）
        responseBO.setProcessResult(ProcessResultConstants.ERROR);
        // 応答電文を設定
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

        // ビジネストランザクションの実行
        SsoBrowserGetOpcBT bt = new SsoBrowserGetOpcBT(context);
        try {
            bt.action();
        } catch (BusinessComponentException e) {
            // エラーログ
            FatalErrorLogHelper logHelper = LogUtil
                    .createFatalErrorLogHelper(FUNCTION_NAME, requestBO.getUserId(), e);
            logHelper.writeLog();

            // エラー電文(レスポンスにセット)
            responseBO = (SsoBrowserGetOpcSbtCdReplyMsgBO) context
                    .get(ICsMessage.RESPONSE_MESSAGE_KEY);
            responseBO.setDialogMessageId(logHelper.getDialogMessageId());
            responseBO.setDialogMessage(
                    MessageHandlerUtil.getMessage(logHelper.getDialogMessageId()));
            responseBO.setProcessResult(ProcessResultConstants.ERROR);
            responseBO.setErrorCode(SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD);

            // エラー電文セット(コンポーネントコンテキスト)
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
        } catch (EscapeBusinessComponentException e) {
            // 途中の処理で失敗
        }

        // コンポーネントコンテキスト⇒シナリオコンテキスト(応答電文)
        ICsMessage res = (ICsMessage) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        scenarioContent.putBusinessObject(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        // サーバ実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(res.toString());
        execLogHelper.writeLog();

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param req 要求電文を格納するオブジェクト
     * @param msgId ログ出力メッセージID
     * @param msgValues メッセージ編集パラメータ
     */
    public void writeLog(AbstractCsMessage req, String msgId, Object[] msgValues) {
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        logHelper.setMessageValues(msgValues);
        logHelper.writeLog();
    }
}

/*
 * $Log$
 */
