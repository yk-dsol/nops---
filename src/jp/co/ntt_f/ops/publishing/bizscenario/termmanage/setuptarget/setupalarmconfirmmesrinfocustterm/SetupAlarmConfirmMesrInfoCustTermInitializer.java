package jp.co.ntt_f.ops.publishing.bizscenario.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm;

// II-V1-5-2 追加開始
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.TermManageFunctionIdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm.SetupAlarmConfirmMesrInfoCustTermBO;
import jp.co.ntt_f.ops.publishing.common.services.station.TermRequestLimitManager;
// II-V1-5-2 追加終了
import jp.co.nttcom.raspberry.business.common.AbstractInitializer;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioNodeException;
// II-V1-5-2 追加行
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;


/**
 * <p>[概 要] イニシャライザクラスです。</p>
 * <p>[詳 細] ビジネスシナリオの初期処理を実施します。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] JavaSE6</p>
 * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
 * <p>Copyright(c) 2005, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 * @author 2012/03/08 林 範そく II-V1-5-2 変更
 */
public class SetupAlarmConfirmMesrInfoCustTermInitializer extends AbstractInitializer {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: SetupAlarmConfirmMesrInfoCustTermInitializer.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
     public SetupAlarmConfirmMesrInfoCustTermInitializer() {
        super();
    }


    /**
     * <p>[概 要] initializeメソッドです。</p>
     * <p>[詳 細] 配信サーバ端末要求処理同時実行数制限機能の
     *            開始要求受付処理を実行します。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @param scenarioContext シナリオコンテキスト
     * @throws ComwareScenarioNodeException シナリオノードがスローする例外
     */
    public void initialize(ScenarioContext scenarioContext)
        throws ComwareScenarioNodeException {

        // II-V1-5-2 追加開始
        TermRequestLimitManager reqLimitManager = TermRequestLimitManager.getInstance();
        // 処理開始要求を実行します。
        boolean entryFlg = reqLimitManager.entryRequest(
                Thread.currentThread().getName(),
                TermManageFunctionIdConstants.SETUP_ALARM_CONFIRM_MESR_INFO_CUST_TERM);
        // 実行可否を判定します。
        if (!entryFlg) {
            ScenarioContent scenarioContent = scenarioContext.getContent();
            AbstractCsMessage req =
                (AbstractCsMessage) scenarioContent.getBusinessObject(
                                                        ICsMessage.REQUEST_MESSAGE_KEY);

            // 応答電文を作成します。
            SetupAlarmConfirmMesrInfoCustTermBO resMessage =
                                                new SetupAlarmConfirmMesrInfoCustTermBO();
            resMessage = (SetupAlarmConfirmMesrInfoCustTermBO) req;
            resMessage.setProcessResult(ProcessResultConstants.ERROR);
            resMessage.setDialogMessageId(
                                    TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID);
            resMessage.setDialogMessage(MessageHandlerUtil.getMessage(
                                    TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID));

            scenarioContent.putBusinessObject(
                                            ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

            throw new ComwareScenarioNodeException("配信サーバ同時実行数オーバー");
        }
        // II-V1-5-2 追加終了
    }
}


/*
 * $Log: SetupAlarmConfirmMesrInfoCustTermInitializer.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
