package jp.co.ntt_f.ops.monitoring.bizscenario.base.publishserverconnect;

import jp.co.nttcom.raspberry.business.common.AbstractProcessor;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioNodeException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.base.publishserverconnect.PublishServerConnectReplyBO;
import jp.co.ntt_f.ops.message.cs.base.publishserverconnect.PublishServerConnectReqBO;
import jp.co.ntt_f.ops.monitoring.base.services.publisher.MessagePublisher;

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
public class PublishServerConnectP1Processor extends AbstractProcessor {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: PublishServerConnectP1Processor.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能 ID です。
     */
    private static final String FUNCTION_ID = "J0201";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "配信サーバ常駐パス接続処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] </p>
     * <p>[備 考] </p>
     */
    public PublishServerConnectP1Processor() {
        super();
    }

    /**
     * <p>[概 要] processメソッドです。</p>
     * <p>[詳 細] </p>
     * <p>[備 考] </p>
     * @param scenarioContext シナリオコンテキスト
     * @throws ComwareScenarioNodeException シナリオノードがスローする例外
     */
    public void process(ScenarioContext scenarioContext)
        throws ComwareScenarioNodeException {

        // 配信サーバ接続要求電文を取得する
        ScenarioContent scenarioContent = scenarioContext.getContent();
        PublishServerConnectReqBO reqMsg
            = (PublishServerConnectReqBO)scenarioContent.getBusinessObject(ICsMessage.REQUEST_MESSAGE_KEY);

        // サーバ実行ログ（依頼）を出力する
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(reqMsg.getUserId());
        execLogHelper.setRequesterName(reqMsg.getSenderFunctionName());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(reqMsg.toString());
        execLogHelper.writeLog();

        String clientId = reqMsg.getClientId();

        // 配信サーバ接続応答電文を生成する
        PublishServerConnectReplyBO replyMsg = new PublishServerConnectReplyBO();
        replyMsg.setClientId(reqMsg.getClientId());
        replyMsg.setSenderFunctionId(FUNCTION_ID);
        replyMsg.setSenderFunctionName(FUNCTION_NAME);
        replyMsg.setSenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));

        try {
            // 電文の送信先となる配信サーバを追加する
            MessagePublisher msgPublisher = MessagePublisher.getInstance();
            msgPublisher.addDestination(clientId);

            // 処理結果は正常となる
            replyMsg.setProcessResult(ProcessResultConstants.NORMAL);
        } catch (Exception ex) {
            // システム異常ログを出力する
            FatalErrorLogHelper fatalLogHelper = new FatalErrorLogHelper();
            fatalLogHelper.setMessageId("LZ00104");
            fatalLogHelper.setExecutorName(FUNCTION_NAME);
            fatalLogHelper.setUserId(reqMsg.getUserId());
            fatalLogHelper.setException(ex);
            fatalLogHelper.writeLog();

            // 処理結果は異常となる
            replyMsg.setProcessResult(ProcessResultConstants.ERROR);
        }

        // 配信サーバ接続応答電文を ScenarioContent に設定する
        scenarioContent.putBusinessObject(ICsMessage.RESPONSE_MESSAGE_KEY, replyMsg);

        // サーバ実行ログ（応答）を出力する
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(replyMsg.toString());
        execLogHelper.writeLog();

    }
}


/*
 * $Log: PublishServerConnectP1Processor.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
