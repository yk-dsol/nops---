package jp.co.ntt_f.ops.operation.bizscenario.support.operatorfirstactionsupport.kannithrhldwiz;

import jp.co.nttcom.raspberry.business.common.AbstractScenario;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioExecutionException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;
import javax.transaction.UserTransaction;


/**
 * <p>[概 要] KanniThrhldWizのシナリオクラスです。</p>
 * <p>[詳 細] </p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) NTT COMWARE 2006</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class KanniThrhldWizScenario extends AbstractScenario {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = 
        "$Id: KanniThrhldWizScenario.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param transaction トランザクション
     */
    public KanniThrhldWizScenario(UserTransaction transaction) {
        super(transaction);
    }


    /**
     * <p>[概 要] executeメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param scenarioContext シナリオコンテキスト
     * @return シナリオコンテント
     * @throws ComwareScenarioExecutionException 
     * ビジネスシナリオ実行中に問題が発生した場合にスローされる例外
     */
    public ScenarioContent execute(ScenarioContext scenarioContext) 
        throws ComwareScenarioExecutionException {
        setInvokeScenarioFault("jp.co.ntt_f.ops.operation.bizscenario.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizScenarioFaultHandler");
        addInvokeInitalizer("jp.co.ntt_f.ops.operation.bizscenario.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizInitializer",
                            "",
                            "jp.co.ntt_f.ops.operation.bizscenario.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizDP1DecisionPoint",
                            "");
        addInvokeFinalizer("jp.co.ntt_f.ops.operation.bizscenario.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizFinalizer",
                           "",
                           "",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizP1Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizP3Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizP2Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizFinalizer",
                           "");
        addInvokeDecisionPoint("jp.co.ntt_f.ops.operation.bizscenario.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizDP1DecisionPoint",
                               "",
                               "",
                               "");
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizP3Processor",
                            2);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizP2Processor",
                            1);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizP1Processor",
                            0);

        return super.execute(scenarioContext);
    }
}


/*
 * $Log: KanniThrhldWizScenario.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
