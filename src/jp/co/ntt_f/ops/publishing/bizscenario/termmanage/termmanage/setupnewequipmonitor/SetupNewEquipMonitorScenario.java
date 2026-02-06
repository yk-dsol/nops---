package jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.business.common.AbstractScenario;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioExecutionException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;
import javax.transaction.UserTransaction;


/**
 * <p>[概 要] SetupNewEquipMonitorのシナリオクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class SetupNewEquipMonitorScenario extends AbstractScenario {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: SetupNewEquipMonitorScenario.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupNewEquipMonitorScenario.class);
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param transaction トランザクション
     */
    public SetupNewEquipMonitorScenario(UserTransaction transaction) {
        super(transaction);
    }


    /**
     * <p>[概 要] executeメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param scenarioContext シナリオコンテキスト
     * @return シナリオコンテント
     * @throws ComwareScenarioExecutionException ビジネスシナリオ実行中に問題が発生した場合にスローされる例外
     */
    public ScenarioContent execute(ScenarioContext scenarioContext) throws ComwareScenarioExecutionException {
        setInvokeScenarioFault("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorScenarioFaultHandler");
        addInvokeInitalizer("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorInitializer",
                            "",
                            "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorDP1DecisionPoint",
                            "");
        addInvokeFinalizer("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorFinalizer",
                           "",
                           "",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorP1Processor",
                           "",
                           "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorP5Processor",
                           "",
                           "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorP4Processor",
                           "",
                           "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorP3Processor",
                           "",
                           "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorP2Processor",
                           "",
                           "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorFinalizer",
                           "");
        addInvokeDecisionPoint("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorDP1DecisionPoint",
                               "",
                               "",
                               "");
        addInvokeDecision("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorDP1DecisionPoint",
                          "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorP5Processor",
                            4);
        addInvokeDecision("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorDP1DecisionPoint",
                          "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorP4Processor",
                            3);
        addInvokeDecision("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorDP1DecisionPoint",
                          "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorP3Processor",
                            2);
        addInvokeDecision("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorDP1DecisionPoint",
                          "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorP2Processor",
                            1);
        addInvokeDecision("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorDP1DecisionPoint",
                          "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorP1Processor",
                            0);

if (MHH.isDebug()) {
    MHH.debug("シナリオＥｎｄ");
}


        return super.execute(scenarioContext);
    }
}


/*
 * $Log: SetupNewEquipMonitorScenario.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
