package jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest;

import jp.co.nttcom.raspberry.business.common.AbstractScenario;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioExecutionException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;
import javax.transaction.UserTransaction;


/**
 * <p>[概 要] SystemAlarmTestのシナリオクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 * @author 2007/11/08 原口 雅則 v3_1-56 変更
 */
public class SystemAlarmTestScenario extends AbstractScenario {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: SystemAlarmTestScenario.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param transaction トランザクション
     */
    public SystemAlarmTestScenario(UserTransaction transaction) {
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
        setInvokeScenarioFault("jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestScenarioFaultHandler");
        addInvokeInitalizer("jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestInitializer",
                            "",
                            "jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestDP1DecisionPoint",
                            "");
        addInvokeFinalizer("jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestFinalizer",
                           "",
                           "",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestP1Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestP4Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestP3Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestP2Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestFinalizer",
                           "");
        // v3_1-56 追加開始
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestP5Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestFinalizer",
                           "");
        // v3_1-56 追加終了
        addInvokeDecisionPoint("jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestDP1DecisionPoint",
                               "",
                               "",
                               "");
        // v3_1-56 追加開始
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestP5Processor",
                            4);
        // v3_1-56 追加終了
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestP4Processor",
                            3);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestP3Processor",
                            2);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestP2Processor",
                            1);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.test.systemalarmtest.systemalarmtest.SystemAlarmTestP1Processor",
                            0);

        return super.execute(scenarioContext);
    }
}


/*
 * $Log: SystemAlarmTestScenario.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
