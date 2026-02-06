package jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust;

import jp.co.nttcom.raspberry.business.common.AbstractScenario;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioExecutionException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;
import javax.transaction.UserTransaction;


/**
 * <p>[概 要] TelContactCustのシナリオクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class TelContactCustScenario extends AbstractScenario {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: TelContactCustScenario.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param transaction トランザクション
     */
    public TelContactCustScenario(UserTransaction transaction) {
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
        setInvokeScenarioFault("jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustScenarioFaultHandler");
        addInvokeInitalizer("jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustInitializer",
                            "",
                            "jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustDP1DecisionPoint",
                            "");
        addInvokeFinalizer("jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustFinalizer",
                           "",
                           "",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustP1Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustP4Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustP3Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustP2Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustFinalizer",
                           "");
        addInvokeDecisionPoint("jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustDP1DecisionPoint",
                               "",
                               "",
                               "");
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustP4Processor",
                            3);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustP3Processor",
                            2);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustP2Processor",
                            1);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.support.supportcontact.telcontactcust.TelContactCustP1Processor",
                            0);

        return super.execute(scenarioContext);
    }
}


/*
 * $Log: TelContactCustScenario.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
