package jp.co.ntt_f.ops.operation.common.bizscenario.utihonkoseisrch;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.common.utihonkoseisrch.UtiHonKoseiInfoReqMsgBO;
import jp.co.ntt_f.ops.message.cs.common.utihonkoseisrch.UtiHonKoseiInfoRsltMsgBO;
import jp.co.ntt_f.ops.operation.common.bizcomponent.utihonkoseisrch.UtiHonKoseiSrchCtrlBT;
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
public class UtiHonKoseiSrchP1Processor extends AbstractProcessor {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: UtiHonKoseiSrchP1Processor.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "内訳本体／構成品検索処理";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UtiHonKoseiSrchP1Processor() {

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

        // 要求電文
        ScenarioContent scenarioContent = scenarioContext.getContent();
        UtiHonKoseiInfoReqMsgBO req =
            (UtiHonKoseiInfoReqMsgBO) scenarioContent.getBusinessObject(ICsMessage.REQUEST_MESSAGE_KEY);

        // サーバ実行ログ（要求）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(req.getUserId());
        execLogHelper.setRequesterName(req.getSenderFunctionName());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(req.toString());
        execLogHelper.writeLog();

        // シナリオコンテキスト⇒コンポーネントコンテキスト(要求電文)
        BusinessComponentContext componentContext = new BusinessComponentContext();
        componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, req);

        // ビジネストランザクションの実行
        UtiHonKoseiSrchCtrlBT bt = new UtiHonKoseiSrchCtrlBT(componentContext);

        try {
            bt.action();
        } catch (EscapeBusinessComponentException e) {

        } catch (BusinessComponentException e) {
            // エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                            FUNCTION_NAME, req.getUserId(), e);
            logHelper.writeLog();
            // 電文にエラーメッセージをセット
            UtiHonKoseiInfoRsltMsgBO rslt = new UtiHonKoseiInfoRsltMsgBO(req);
            rslt.setDialogMessageId(logHelper.getDialogMessageId());
            rslt.setDialogMessage(logHelper.getDialogMessage());
            rslt.setProcessResult(ProcessResultConstants.ERROR);
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);
        }

        // コンポーネントコンテキスト⇒シナリオコンテキスト(結果電文)
        UtiHonKoseiInfoRsltMsgBO rslt =
            (UtiHonKoseiInfoRsltMsgBO) componentContext.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        scenarioContent.putBusinessObject(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);

        // サーバ実行ログ（結果）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(rslt.toString());
        execLogHelper.writeLog();

    }
}

/*
 * $Log: UtiHonKoseiSrchP1Processor.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
