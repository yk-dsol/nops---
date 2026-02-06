package jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.coresssharesrch;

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
// CWK2-0297 SI4 追加開始
import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.CoressShareSrchKeyGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.CoressShareSrchKeyGetResBO;
// CWK2-0297 SI4 追加終了
// CWK2-0297 SI4 削除開始
//import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.SupaheadSearchInitBO;
//import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.SupaheadSearchListGetReqBO;
//import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.SupaheadSearchListGetResBO;
// CWK2-0297 SI4 削除終了
// CWK2-0297 SI4 追加開始
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.coresssharesrch.CoressShareSrchKeyGetBT;
// CWK2-0297 SI4 追加終了
// CWK2-0297 SI4 削除開始
//import jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.coresssharesrch.SupaheadSearchBT;
// CWK2-0297 SI4 削除終了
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
 * <p>[履 歴] 2006/06/01 CWK2-0297 SI4 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 * @author 2006/06/01 森 美也子 CWK2-0297 SI4 対応
 */
public class CoressShareSrchP1Processor extends AbstractProcessor {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: CoressShareSrchP1Processor.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応先検索初期処理プロセッサ";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CoressShareSrchP1Processor.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CoressShareSrchP1Processor() {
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


        //依頼電文を取得します。
        ScenarioContent scenarioContent = scenarioContext.getContent();
        // CWK2-0297 SI4 修正開始
//        SupaheadSearchListGetReqBO req = (SupaheadSearchListGetReqBO)
//            scenarioContent.getBusinessObject(ICsMessage.REQUEST_MESSAGE_KEY);
        CoressShareSrchKeyGetReqBO req = (CoressShareSrchKeyGetReqBO)
            scenarioContent.getBusinessObject(ICsMessage.REQUEST_MESSAGE_KEY);
        // CWK2-0297 SI4 修正終了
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

        //ビジネストランザクションの実行します。
        // CWK2-0297 SI4 修正開始
//        SupaheadSearchBT tbt = new SupaheadSearchBT(context);
        CoressShareSrchKeyGetBT tbt = new CoressShareSrchKeyGetBT(context);
        // CWK2-0297 SI4 修正終了
        try {
            tbt.action();

        } catch (EscapeBusinessComponentException e) {
            // do nothing
        } catch (BusinessComponentException e) {
            //エラーログです。
            FatalErrorLogHelper logHelper =
                LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, req.getUserId(), e);
            logHelper.writeLog();
            //エラー電文のインスタンスを生成します。
            // CWK2-0297 SI4 修正開始
//            AbstractCsMessage resBO = null;
//            if (req.getInitFlg() == 0) {
//                resBO = new SupaheadSearchInitBO(
//                        (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));
//            } else {
//                resBO = new SupaheadSearchListGetResBO(
//                        (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));
//            }
            AbstractCsMessage resBO =
                new CoressShareSrchKeyGetResBO(
                    (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));
            // CWK2-0297 SI4 修正終了

            resBO.setDialogMessageId(logHelper.getDialogMessageId());
            resBO.setDialogMessage(logHelper.getDialogMessage());
            resBO.setProcessResult(ProcessResultConstants.ERROR);
            //エラー電文セット(コンポーネントコンテキスト)します。
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
        }

        //コンポーネントコンテキスト⇒シナリオコンテキスト(応答電文)です。
        ICsMessage res = (ICsMessage)
                context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        scenarioContent.putBusinessObject(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        // サーバ実行ログ（応答）です。
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(res.toString());
        execLogHelper.writeLog();

        if (MHH.isDebug()) {
             MHH.debug("End   " + this.getClass().getName());
        }
    }

}


/*
 * $Log: CoressShareSrchP1Processor.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
