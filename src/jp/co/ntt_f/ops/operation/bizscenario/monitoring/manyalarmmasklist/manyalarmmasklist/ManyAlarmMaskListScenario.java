package jp.co.ntt_f.ops.operation.bizscenario.monitoring.manyalarmmasklist.manyalarmmasklist;

import jp.co.nttcom.raspberry.business.common.AbstractScenario;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioExecutionException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;
import javax.transaction.UserTransaction;


/**
 * <p>[概 要] ManyAlarmMaskListのシナリオクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class ManyAlarmMaskListScenario extends AbstractScenario {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskListScenario.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param transaction トランザクション
     */
    public ManyAlarmMaskListScenario(UserTransaction transaction) {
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
        setInvokeScenarioFault("jp.co.ntt_f.ops.operation.bizscenario.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListScenarioFaultHandler");
        addInvokeInitalizer("jp.co.ntt_f.ops.operation.bizscenario.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListInitializer",
                            "",
                            "jp.co.ntt_f.ops.operation.bizscenario.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListDP1DecisionPoint",
                            "");
        addInvokeFinalizer("jp.co.ntt_f.ops.operation.bizscenario.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListFinalizer",
                           "",
                           "",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListP1Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListP2Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListFinalizer",
                           "");
        addInvokeDecisionPoint("jp.co.ntt_f.ops.operation.bizscenario.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListDP1DecisionPoint",
                               "",
                               "",
                               "");
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListP2Processor",
                            1);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListP1Processor",
                            0);

        return super.execute(scenarioContext);
    }
}


/*
 * $Log: ManyAlarmMaskListScenario.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
