package jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern;

import jp.co.nttcom.raspberry.business.common.AbstractScenario;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioExecutionException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;
import javax.transaction.UserTransaction;


/**
 * <p>[概 要] SetupMonitorPatternのシナリオクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class SetupMonitorPatternScenario extends AbstractScenario {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: SetupMonitorPatternScenario.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param transaction トランザクション
     */
    public SetupMonitorPatternScenario(UserTransaction transaction) {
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

        setInvokeScenarioFault("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternScenarioFaultHandler");
        addInvokeInitalizer("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternInitializer",
                            "",
                            "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternDP1DecisionPoint",
                            "");
        addInvokeFinalizer("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternFinalizer",
                           "",
                           "",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternP1Processor",
                           "",
                           "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternP5Processor",
                           "",
                           "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternP4Processor",
                           "",
                           "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternP3Processor",
                           "",
                           "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternP2Processor",
                           "",
                           "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternFinalizer",
                           "");
        addInvokeDecisionPoint("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternDP1DecisionPoint",
                               "",
                               "",
                               "");
        addInvokeDecision("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternDP1DecisionPoint",
                          "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternP5Processor",
                            4);
        addInvokeDecision("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternDP1DecisionPoint",
                          "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternP4Processor",
                            3);
        addInvokeDecision("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternDP1DecisionPoint",
                          "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternP3Processor",
                            2);
        addInvokeDecision("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternDP1DecisionPoint",
                          "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternP2Processor",
                            1);
        addInvokeDecision("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternDP1DecisionPoint",
                          "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternP1Processor",
                            0);
        return super.execute(scenarioContext);
    }
}


/*
 * $Log: SetupMonitorPatternScenario.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
