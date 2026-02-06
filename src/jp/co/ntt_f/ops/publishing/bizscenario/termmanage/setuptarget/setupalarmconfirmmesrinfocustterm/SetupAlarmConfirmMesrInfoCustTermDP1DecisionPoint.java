package jp.co.ntt_f.ops.publishing.bizscenario.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm.SetupAlarmConfirmMesrInfoCustTermBO;
import jp.co.ntt_f.ops.publishing.bizscenario.termmanage.setuptarget.setupmonitorareamesrinfocustterm.SetupMonitorAreaMesrInfoCustTermDP1DecisionPoint;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.business.common.AbstractDecisionPoint;
import jp.co.nttcom.raspberry.business.common.DecisionResult;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioNodeException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;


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
public class SetupAlarmConfirmMesrInfoCustTermDP1DecisionPoint extends AbstractDecisionPoint {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupAlarmConfirmMesrInfoCustTermDP1DecisionPoint.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorAreaMesrInfoCustTermDP1DecisionPoint.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupAlarmConfirmMesrInfoCustTermDP1DecisionPoint() {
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
        //シナリオコンテントの取得
        ScenarioContent scenarioContent = scenarioContext.getContent();
        //メッセージオブジェクトの取得
        AbstractCsMessage req = (AbstractCsMessage)scenarioContent
                            .getBusinessObject(ICsMessage.REQUEST_MESSAGE_KEY);
        //メッセージIDの取得
        String messageId = req.getMessageId();

        //BO内の処理ID指定での取得
        SetupAlarmConfirmMesrInfoCustTermBO stg = (SetupAlarmConfirmMesrInfoCustTermBO)req;
        //処理IDの取得
        String processId = stg.getProcessId();

        //デシジョンリザルトの生成
        DecisionResult decisionResult = new DecisionResult();


        if (MHH.isDebug()) {
            MHH.debug("SetupAlarmConfirmMesrInfoCustTermDP1DecisionPoint: START");
        }
        //分岐の設定
        if (processId.equals("init")) {
            decisionResult.setResult(0);
        } else if (processId.equals("ent")) {
            decisionResult.setResult(1);
        } else if (processId.equals("tkeCmb")) {
            decisionResult.setResult(2);
        } else if (processId.equals("initLoad")) {
            decisionResult.setResult(3);
        }

        return decisionResult;
    }
}


/*
 * $Log: SetupAlarmConfirmMesrInfoCustTermDP1DecisionPoint.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
