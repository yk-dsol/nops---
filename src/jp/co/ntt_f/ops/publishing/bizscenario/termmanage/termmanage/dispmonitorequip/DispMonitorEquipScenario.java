package jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.dispmonitorequip;

import jp.co.nttcom.raspberry.business.common.AbstractScenario;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioExecutionException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;
import javax.transaction.UserTransaction;


/**
 * <p>[概 要] DispMonitorEquipのシナリオクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class DispMonitorEquipScenario extends AbstractScenario {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: DispMonitorEquipScenario.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param transaction トランザクション
     */
    public DispMonitorEquipScenario(UserTransaction transaction) {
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
        setInvokeScenarioFault("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.dispmonitorequip.DispMonitorEquipScenarioFaultHandler");
        addInvokeInitalizer("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.dispmonitorequip.DispMonitorEquipInitializer",
                            "",
                            "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.dispmonitorequip.DispMonitorEquipP1Processor",
                            "");
        addInvokeFinalizer("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.dispmonitorequip.DispMonitorEquipFinalizer",
                           "",
                           "",
                           "");
        addInvokeProcessor("jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.dispmonitorequip.DispMonitorEquipP1Processor",
                           "",
                           "jp.co.ntt_f.ops.publishing.bizscenario.termmanage.termmanage.dispmonitorequip.DispMonitorEquipFinalizer",
                           "");

        return super.execute(scenarioContext);
    }
}


/*
 * $Log: DispMonitorEquipScenario.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
