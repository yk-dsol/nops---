package jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.opestatinfodisp.opestatinfodisp;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.AbstractOpeStatInfoDispRequestMsgBO;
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
public class OpeStatInfoDispDP1DecisionPoint extends AbstractDecisionPoint {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: OpeStatInfoDispDP1DecisionPoint.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatInfoDispDP1DecisionPoint.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatInfoDispDP1DecisionPoint() {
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

        MHH.debug("運転状態情報表示デシジョンポイント１開始");
        // 処理ID
        AbstractOpeStatInfoDispRequestMsgBO requestBO
                    = (AbstractOpeStatInfoDispRequestMsgBO) scenarioContext.getContent()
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
        String desisionKey = requestBO.getDesisionType();

        if (MHH.isDebug()) {
            MHH.debug("電文KEY（分岐タイプ）[" + desisionKey + "]");
        }

        int desisionType = -1;

        if (AbstractOpeStatInfoDispRequestMsgBO.DESISION_TYPE_P_1
                .equals(desisionKey)) {
            // 画面初期表示の場合

            // プロセッサ１へ分岐
            desisionType = 0;

        } else if (AbstractOpeStatInfoDispRequestMsgBO.DESISION_TYPE_P_2
                .equals(desisionKey)) {
            // 運転状態情報項目変更の場合

            // プロセッサ２へ分岐
            desisionType = 1;

        } else if (AbstractOpeStatInfoDispRequestMsgBO.DESISION_TYPE_P_3
                .equals(desisionKey)) {
            // 運転状態情報再表示の場合

            // プロセッサ３へ分岐
            desisionType = 2;

        } else if (AbstractOpeStatInfoDispRequestMsgBO.DESISION_TYPE_P_4
                .equals(desisionKey)) {
            // 画面終了の場合

            // プロセッサ４へ分岐
            desisionType = 3;
        }

        // 分岐結果へ分岐タイプを設定
        decisionResult.setResult(desisionType);

        MHH.debug("運転状態情報表示デシジョンポイント１終了");

        return decisionResult;
    }
}


/*
 * $Log: OpeStatInfoDispDP1DecisionPoint.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
