package jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.equipstatsel;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatsel.AbstractEquipStatSelRequestMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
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
public class EquipStatSelDP1DecisionPoint extends AbstractDecisionPoint {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: EquipStatSelDP1DecisionPoint.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EquipStatSelDP1DecisionPoint.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipStatSelDP1DecisionPoint() {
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

        MHH.debug("設備状態選択 DP1 (デシジョンポイント 1 )スタート");
        // 処理ID
        // "0":初期情報取得制御処理(P1:EquipStatSelP1Processor)
        // "1":削除対象フラグ更新制御処理(P2:EquipStatSelP2Processor)
        AbstractEquipStatSelRequestMsgBO requestBO = (AbstractEquipStatSelRequestMsgBO) scenarioContext.getContent()
                        .getBusinessObject(ICsMessage.REQUEST_MESSAGE_KEY);
        if (MHH.isDebug()) {
            if (requestBO != null) {
                MHH.debug("クラス：" + requestBO.getClass());
            } else {
                MHH.debug("要求 null");
            }
        }

        // 分岐結果のインスタンスを作成
        DecisionResult decisionResult = new DecisionResult();

        // 分岐タイプを取得
        int desisionType = requestBO.getDesisionType();

        if (MHH.isDebug()) {
            MHH.debug("分岐タイプ[" + desisionType + "]");
        }

        // 分岐結果へ分岐タイプを設定
        decisionResult.setResult(desisionType);

        MHH.debug("設備状態選択 DP1 (デシジョンポイント 1 )エンド");

        return decisionResult;
    }
}


/*
 * $Log: EquipStatSelDP1DecisionPoint.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
