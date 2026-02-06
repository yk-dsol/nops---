package jp.co.ntt_f.ops.operation.common.bizscenario.ssobrowsergetopc;

import jp.co.nttcom.raspberry.business.common.AbstractScenario;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioExecutionException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;
import javax.transaction.UserTransaction;


/**
 * <p>[概 要] SsoBrowserGetOpcのシナリオクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * 
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class SsoBrowserGetOpcScenario extends AbstractScenario {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id$";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] </p>
     * <p>[備 考] </p>
     * 
     * @param transaction トランザクション
     */
    public SsoBrowserGetOpcScenario(UserTransaction transaction) {
        super(transaction);
    }

    /**
     * <p>[概 要] executeメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param scenarioContext シナリオコンテキスト
     * @return シナリオコンテント
     * @throws ComwareScenarioExecutionException
     *         ビジネスシナリオ実行中に問題が発生した場合にスローされる例外
     */
    public ScenarioContent execute(ScenarioContext scenarioContext)
            throws ComwareScenarioExecutionException {
        setInvokeScenarioFault(
                "jp.co.ntt_f.ops.operation.common.bizscenario.ssobrowsergetopc.SsoBrowserGetOpcScenarioFaultHandler");
        addInvokeInitalizer(
                "jp.co.ntt_f.ops.operation.common.bizscenario.ssobrowsergetopc.SsoBrowserGetOpcInitializer",
                "",
                "jp.co.ntt_f.ops.operation.common.bizscenario.ssobrowsergetopc.SsoBrowserGetOpcP1Processor",
                "");
        addInvokeFinalizer(
                "jp.co.ntt_f.ops.operation.common.bizscenario.ssobrowsergetopc.SsoBrowserGetOpcFinalizer",
                "", "", "");
        addInvokeProcessor(
                "jp.co.ntt_f.ops.operation.common.bizscenario.ssobrowsergetopc.SsoBrowserGetOpcP1Processor",
                "",
                "jp.co.ntt_f.ops.operation.common.bizscenario.ssobrowsergetopc.SsoBrowserGetOpcFinalizer",
                "");

        return super.execute(scenarioContext);
    }
}

/*
 * $Log$
 */
