package jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.nttcom.raspberry.business.common.AbstractScenario;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioExecutionException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;
import javax.transaction.UserTransaction;


/**
 * <p>[概 要] RegIntMeasDispのシナリオクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2007/11/20 v3_2-35 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 * @author 2007/11/20 原口 雅則 v3_2-35 変更
 */
public class RegIntMeasDispScenario extends AbstractScenario {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: RegIntMeasDispScenario.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param transaction トランザクション
     */
    public RegIntMeasDispScenario(UserTransaction transaction) {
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
        setInvokeScenarioFault("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispScenarioFaultHandler");
        addInvokeInitalizer("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispInitializer",
                            "",
                            "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispDP1DecisionPoint",
                            "");
        addInvokeFinalizer("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispFinalizer",
                           "",
                           "",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP1Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP10Processor",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP10Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispFinalizer",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP9Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP10Processor",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP8Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP10Processor",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP7Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP10Processor",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP6Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP10Processor",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP5Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP10Processor",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP3Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP10Processor",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP2Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP10Processor",
                           "");
        // v3_2-35 追加開始
        addInvokeProcessor("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP11Processor",
                           "",
                           "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP10Processor",
                           "");
        // v3_2-35 追加終了
        addInvokeDecisionPoint("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispDP1DecisionPoint",
                               "",
                               "",
                               "");
        // v3_2-35 追加開始
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP11Processor",
                            11);
        // v3_2-35 追加終了
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP9Processor",
                            9);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP8Processor",
                            8);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP7Processor",
                            7);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP6Processor",
                            6);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP5Processor",
                            5);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP3Processor",
                            3);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP2Processor",
                            2);
        addInvokeDecision("jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispDP1DecisionPoint",
                          "jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispP1Processor",
                            1);

        return super.execute(scenarioContext);
    }
}


/*
 * $Log: RegIntMeasDispScenario.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
