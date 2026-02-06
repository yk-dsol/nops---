package jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry;

import jp.co.nttcom.raspberry.business.common.AbstractScenario;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioExecutionException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;
import javax.transaction.UserTransaction;


/**
 * <p>[概 要] SupportHistoryEntryのシナリオクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 石神 慎也
 */
public class SupportHistoryEntryScenario extends AbstractScenario {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: SupportHistoryEntryScenario.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param transaction トランザクション
     */
    public SupportHistoryEntryScenario(UserTransaction transaction) {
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
        setInvokeScenarioFault("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry.SupportHistoryEntryScenarioFaultHandler");
        addInvokeInitalizer("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry.SupportHistoryEntryInitializer",
                            "",
                            "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry.SupportHistoryEntryDP1DecisionPoint",
                            "");
        addInvokeFinalizer("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry.SupportHistoryEntryFinalizer",
                           "",
                           "",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry.SupportHistoryEntryP1Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry.SupportHistoryEntryFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry.SupportHistoryEntryP3Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry.SupportHistoryEntryFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry.SupportHistoryEntryP2Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry.SupportHistoryEntryFinalizer",
                           "");
        addInvokeDecisionPoint("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry.SupportHistoryEntryDP1DecisionPoint",
                               "",
                               "",
                               "");
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry.SupportHistoryEntryDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry.SupportHistoryEntryP3Processor",
                            2);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry.SupportHistoryEntryDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry.SupportHistoryEntryP2Processor",
                            1);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry.SupportHistoryEntryDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry.SupportHistoryEntryP1Processor",
                            0);

        return super.execute(scenarioContext);
    }
}


/*
 * $Log: SupportHistoryEntryScenario.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
