package jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternBO;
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
public class SetupMonitorPatternDP1DecisionPoint extends AbstractDecisionPoint {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorPatternDP1DecisionPoint.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupMonitorPatternDP1DecisionPoint() {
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

        //BO内の処理ID指定での取得
        SetupMonitorPatternBO stg = (SetupMonitorPatternBO)req;
        //処理IDの取得
        String processId = stg.getProcessId();

        //デシジョンリザルトの生成
        DecisionResult decisionResult = new DecisionResult();

        //分岐の設定
        if (processId.equals("init")) {
            decisionResult.setResult(0);
        } else if (processId.equals("tke")) {
            decisionResult.setResult(1);
        } else if (processId.equals("cngPtn")) {
            decisionResult.setResult(2);
        } else if (processId.equals("updNm")) {
            decisionResult.setResult(3);
        } else if (processId.equals("del")) {
            decisionResult.setResult(4);
        }
        return decisionResult;
    }
}


/*
 * $Log: SetupMonitorPatternDP1DecisionPoint.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
