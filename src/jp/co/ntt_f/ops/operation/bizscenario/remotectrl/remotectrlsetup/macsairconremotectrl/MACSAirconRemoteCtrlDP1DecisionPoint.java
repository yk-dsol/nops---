package jp.co.ntt_f.ops.operation.bizscenario.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.AbstractMACSAirconRemoteCtrlRequestMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.business.common.AbstractDecisionPoint;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioNodeException;
import jp.co.nttcom.raspberry.business.common.DecisionResult;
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
public class MACSAirconRemoteCtrlDP1DecisionPoint
        extends AbstractDecisionPoint {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlDP1DecisionPoint.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";


    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconRemoteCtrlDP1DecisionPoint.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MACSAirconRemoteCtrlDP1DecisionPoint() {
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
            MHH.debug("「ＭＡＣＳ空調遠隔制御」分岐処理開始");
        }

        //分岐先情報を格納するためのオブジェクト。
        DecisionResult decisionResult = new DecisionResult();

        // シナリオコンテント取得。
        ScenarioContent scenarioContent = scenarioContext.getContent();

        // 要求電文
        AbstractMACSAirconRemoteCtrlRequestMsgBO requestMsgBO = (AbstractMACSAirconRemoteCtrlRequestMsgBO)
                scenarioContent.getBusinessObject(ICsMessage.REQUEST_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug(requestMsgBO.toString());
        }

        // 分岐結果へ分岐タイプを設定
        decisionResult.setResult(requestMsgBO.getDesisionType());

        if (MHH.isDebug()) {
            MHH.debug("「ＭＡＣＳ空調遠隔制御」分岐処理終了");
        }

        return decisionResult;
    }
}
/*
 * $Log: MACSAirconRemoteCtrlDP1DecisionPoint.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
