package jp.co.ntt_f.ops.publishing.bizscenario.termmanage.setuptarget.setupalarmconfirmctrlterm;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.business.common.AbstractDecisionPoint;
import jp.co.nttcom.raspberry.business.common.DecisionResult;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioNodeException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupalarmconfirmctrlterm.SetupAlarmConfirmCtrlTermBO;


/**
 * <p>[概 要] デシジョンポイントクラスです。</p>
 * <p>[詳 細] 分岐処理を実施します。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class SetupAlarmConfirmCtrlTermDP1DecisionPoint extends AbstractDecisionPoint {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: SetupAlarmConfirmCtrlTermDP1DecisionPoint.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupAlarmConfirmCtrlTermDP1DecisionPoint.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupAlarmConfirmCtrlTermDP1DecisionPoint() {
        super();
    }


    /**
     * <p>[概 要] evaluteメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param scenarioContext シナリオコンテキスト
     * @return デシジョンリザルト
     * @throws ComwareScenarioNodeException シナリオノードがスローする例外
     */
    public DecisionResult evaluate(ScenarioContext scenarioContext)
        throws ComwareScenarioNodeException {
        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }
        //シナリオコンテントの取得
        ScenarioContent scenarioContent = scenarioContext.getContent();
        //メッセージオブジェクトの取得
        AbstractCsMessage req = (AbstractCsMessage)scenarioContent
                            .getBusinessObject(ICsMessage.REQUEST_MESSAGE_KEY);
        //BO内の処理ID指定での取得
        SetupAlarmConfirmCtrlTermBO stg = (SetupAlarmConfirmCtrlTermBO)req;
        //処理IDの取得
        String processId = stg.getProcessId();
        //メッセージIDの取得
        String messageId = req.getMessageId();
        //デシジョンリザルトの生成
        DecisionResult decisionResult = new DecisionResult();
        //分岐の設定
        if (processId.equals("init")) {
            decisionResult.setResult(0);
        } else if (processId.equals("ent")) {
            decisionResult.setResult(1);
        }
        return decisionResult;
    }
}


/*
 * $Log: SetupAlarmConfirmCtrlTermDP1DecisionPoint.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
