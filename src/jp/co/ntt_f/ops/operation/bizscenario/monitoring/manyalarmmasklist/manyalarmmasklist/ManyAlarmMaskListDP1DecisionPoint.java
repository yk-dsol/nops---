package jp.co.ntt_f.ops.operation.bizscenario.monitoring.manyalarmmasklist.manyalarmmasklist;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.AbstractManyAlarmMaskListReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.business.common.AbstractDecisionPoint;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioNodeException;
import jp.co.nttcom.raspberry.business.common.DecisionResult;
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
public class ManyAlarmMaskListDP1DecisionPoint extends AbstractDecisionPoint {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskListDP1DecisionPoint.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ManyAlarmMaskListDP1DecisionPoint.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "多発警報マスクデシジョンポイント";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ManyAlarmMaskListDP1DecisionPoint() {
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
        String userId = "";
        try {
            if (MHH.isDebug()) {
                MHH.debug("多発警報マスク デシジョンポイント開始です。");
            }
            // 処理ID
            AbstractManyAlarmMaskListReqMsgBO requestBO =
                    (AbstractManyAlarmMaskListReqMsgBO) scenarioContext
                            .getContent().getBusinessObject(ICsMessage.REQUEST_MESSAGE_KEY);

            if (MHH.isDebug()) {
                if (requestBO != null) {
                    userId = requestBO.getUserId();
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
            if (AbstractManyAlarmMaskListReqMsgBO.DESISION_TYPE_P_1
                            .equals(desisionKey)) {
                // 多発警報マスク一覧要求
                // プロセッサ１へ分岐
                desisionType = 0;
            } else if (AbstractManyAlarmMaskListReqMsgBO.DESISION_TYPE_P_2
                            .equals(desisionKey)) {
                // 多発警報マスク解除
                // プロセッサ２へ分岐
                desisionType = 1;
            }

            // 分岐結果へ分岐タイプを設定
            decisionResult.setResult(desisionType);

            if (MHH.isDebug()) {
                MHH.debug("多発警報マスク デシジョンポイント終了です。");
            }
            return decisionResult;
        } catch (Exception e) {

            //エラーログ
            BusinessComponentException bex = new BusinessComponentException(FUNCTION_NAME, e);
            FatalErrorLogHelper logHelper =
                LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, userId, bex);
            logHelper.writeLog();
            throw new ComwareScenarioNodeException(e, FUNCTION_NAME);
        }
    }
}


/*
 * $Log: ManyAlarmMaskListDP1DecisionPoint.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
