package jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm;

import jp.co.nttcom.raspberry.business.common.AbstractScenario;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioExecutionException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;
import javax.transaction.UserTransaction;


/**
 * <p>[概 要] SetupMonitorAreaCustTermのシナリオクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class SetupMonitorAreaCustTermScenario extends AbstractScenario {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaCustTermScenario.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param transaction トランザクション
     */
    public SetupMonitorAreaCustTermScenario(UserTransaction transaction) {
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
        setInvokeScenarioFault("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermScenarioFaultHandler");
        addInvokeInitalizer("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermInitializer",
                            "",
                            "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermDP1DecisionPoint",
                            "");
        addInvokeFinalizer("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermFinalizer",
                           "",
                           "",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermP1Processor",
                           "",
                           "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermP5Processor",
                           "",
                           "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermP4Processor",
                           "",
                           "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermP3Processor",
                           "",
                           "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermP2Processor",
                           "",
                           "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermFinalizer",
                           "");
        addInvokeDecisionPoint("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermDP1DecisionPoint",
                               "",
                               "",
                               "");
        addInvokeDecision("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermDP1DecisionPoint",
                          "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermP5Processor",
                            4);
        addInvokeDecision("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermDP1DecisionPoint",
                          "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermP4Processor",
                            3);
        addInvokeDecision("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermDP1DecisionPoint",
                          "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermP3Processor",
                            2);
        addInvokeDecision("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermDP1DecisionPoint",
                          "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermP2Processor",
                            1);
        addInvokeDecision("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermDP1DecisionPoint",
                          "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermP1Processor",
                            0);

        return super.execute(scenarioContext);
    }
}


/*
 * $Log: SetupMonitorAreaCustTermScenario.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
