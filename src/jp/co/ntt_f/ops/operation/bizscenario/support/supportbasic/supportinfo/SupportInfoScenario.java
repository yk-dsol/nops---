package jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo;

import jp.co.nttcom.raspberry.business.common.AbstractScenario;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioExecutionException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;
import javax.transaction.UserTransaction;


/**
 * <p>[概 要] SupportInfoのシナリオクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class SupportInfoScenario extends AbstractScenario {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: SupportInfoScenario.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param transaction トランザクション
     */
    public SupportInfoScenario(UserTransaction transaction) {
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
        setInvokeScenarioFault("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoScenarioFaultHandler");
        addInvokeInitalizer("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoInitializer",
                            "",
                            "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoDP1DecisionPoint",
                            "");
        addInvokeFinalizer("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoFinalizer",
                           "",
                           "",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoP1Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoP5Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoP4Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoP3Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoP2Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoFinalizer",
                           "");
        addInvokeDecisionPoint("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoDP1DecisionPoint",
                               "",
                               "",
                               "");
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoP5Processor",
                            4);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoP4Processor",
                            3);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoP3Processor",
                            2);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoP2Processor",
                            1);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportinfo.SupportInfoP1Processor",
                            0);

        return super.execute(scenarioContext);
    }
}


/*
 * $Log: SupportInfoScenario.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
