package jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.opestatinfodisp.opestatinfodisp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.AbstractOpeStatInfoDispRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.AbstractOpeStatInfoDispResponseMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoItemChgCtrlBT;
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
public class OpeStatInfoDispP2Processor extends AbstractProcessor {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: OpeStatInfoDispP2Processor.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatInfoDispP2Processor.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態情報表示プロセッサ２";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatInfoDispP2Processor() {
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

        MHH.debug("運転状態情報表示プロセッサ２スタート");

        //依頼電文
        ScenarioContent scenarioContent = scenarioContext.getContent();

        // コンポーネントコンテキスト生成
        BusinessComponentContext componentContext = new BusinessComponentContext();

        // 電文取得
        AbstractOpeStatInfoDispRequestMsgBO requestBO = (AbstractOpeStatInfoDispRequestMsgBO) scenarioContent
                        .getBusinessObject(ICsMessage.REQUEST_MESSAGE_KEY);

        // 要求電文を設定
        componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, requestBO);

        // 応答電文を生成
        AbstractOpeStatInfoDispResponseMsgBO responseBO = requestBO.getResponseMessage();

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

        // 運転状態情報項目変更処理 作成
        OpeStatInfoItemChgCtrlBT bt = new OpeStatInfoItemChgCtrlBT(componentContext);
        try {
            // 運転状態情報項目変更処理ビジネストランザクション実行
            bt.action();

            //コンポーネントコンテキスト⇒シナリオコンテキスト(応答電文)
            responseBO = (AbstractOpeStatInfoDispResponseMsgBO) componentContext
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

            responseBO = (AbstractOpeStatInfoDispResponseMsgBO) componentContext
                            .get(ICsMessage.RESPONSE_MESSAGE_KEY);
            responseBO.setDialogMessageId(logHelper.getDialogMessageId());
            responseBO.setDialogMessage(logHelper.getDialogMessage());
            responseBO.setProcessResult(ProcessResultConstants.ERROR);

            //エラー電文セット(コンポーネントコンテキスト)
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

        } catch (EscapeBusinessComponentException e) {
            // 途中の処理で失敗
        }

        //コンポーネントコンテキスト⇒シナリオコンテキスト(応答電文)
        ICsMessage res = (ICsMessage) componentContext
                        .get(ICsMessage.RESPONSE_MESSAGE_KEY);

        scenarioContent.putBusinessObject(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        // サーバ実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(res.toString());
        execLogHelper.writeLog();

        MHH.debug("運転状態情報表示プロセッサ２エンド");

    }
}


/*
 * $Log: OpeStatInfoDispP2Processor.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
