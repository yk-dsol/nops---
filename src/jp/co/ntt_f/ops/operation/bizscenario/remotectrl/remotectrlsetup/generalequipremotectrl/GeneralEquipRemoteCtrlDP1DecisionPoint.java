package jp.co.ntt_f.ops.operation.bizscenario.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.AbstractGeneralEquipRemoteCtrlReqMsgBO;
import jp.co.nttcom.raspberry.business.common.AbstractDecisionPoint;
import jp.co.nttcom.raspberry.business.common.DecisionResult;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioNodeException;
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
public class GeneralEquipRemoteCtrlDP1DecisionPoint extends AbstractDecisionPoint {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlDP1DecisionPoint.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GeneralEquipRemoteCtrlDP1DecisionPoint() {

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

        // 処理ID
        // "0":画面初期表示制御処理(P1:GeneralEquipRemoteCtrlP1Processor)
        // "1":一般設備実行ボタン押下制御処理(P2:GeneralEquipRemoteCtrlP2Processor)
        // "2":定間隔計測取得常駐制御処理(P3:GeneralEquipRemoteCtrlP3Processor)
        // "3":警報履歴取得常駐制御処理(P4:GeneralEquipRemoteCtrlP4Processor)
        // "4":一般設備遠隔制御画面終了制御処理(P5:GeneralEquipRemoteCtrlP5Processor)
        AbstractGeneralEquipRemoteCtrlReqMsgBO req = (AbstractGeneralEquipRemoteCtrlReqMsgBO) scenarioContext
        .getContent().getBusinessObject(ICsMessage.REQUEST_MESSAGE_KEY);

        // 分岐結果のインスタンスを作成
        DecisionResult decisionResult = new DecisionResult();

        // 分岐タイプを取得
        int desisionType = req.getDesisionType();

        // 分岐結果へ分岐タイプを設定
        decisionResult.setResult(desisionType);

        return decisionResult;
    }
}

/*
 * $Log: GeneralEquipRemoteCtrlDP1DecisionPoint.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
