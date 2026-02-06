package jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportopcchange;

import jp.co.nttcom.raspberry.business.common.AbstractScenario;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioExecutionException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;
import javax.transaction.UserTransaction;


/**
 * <p>[概 要] SupportOpcChangeのシナリオクラスです。</p>
 * <p>[詳 細] </p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) NTT COMWARE 2006</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class SupportOpcChangeScenario extends AbstractScenario {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = 
        "$Id: SupportOpcChangeScenario.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] </p>
     * <p>[備 考] </p>
     * @param transaction トランザクション
     */
    public SupportOpcChangeScenario(UserTransaction transaction) {
        super(transaction);
    }


    /**
     * <p>[概 要] executeメソッドです。</p>
     * <p>[詳 細] </p>
     * <p>[備 考] </p>
     * @param scenarioContext シナリオコンテキスト
     * @return シナリオコンテント
     * @throws ComwareScenarioExecutionException 
     * ビジネスシナリオ実行中に問題が発生した場合にスローされる例外
     */
    public ScenarioContent execute(ScenarioContext scenarioContext) 
        throws ComwareScenarioExecutionException {
        setInvokeScenarioFault("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportopcchange.SupportOpcChangeScenarioFaultHandler");
        addInvokeInitalizer("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportopcchange.SupportOpcChangeInitializer",
                            "",
                            "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportopcchange.SupportOpcChangeP1Processor",
                            "");
        addInvokeFinalizer("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportopcchange.SupportOpcChangeFinalizer",
                           "",
                           "",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportopcchange.SupportOpcChangeP1Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportopcchange.SupportOpcChangeFinalizer",
                           "");

        return super.execute(scenarioContext);
    }
}


/*
 * $Log: SupportOpcChangeScenario.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
