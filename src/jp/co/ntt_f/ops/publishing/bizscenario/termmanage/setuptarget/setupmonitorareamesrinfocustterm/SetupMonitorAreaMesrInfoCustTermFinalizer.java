package jp.co.ntt_f.ops.publishing.bizscenario.termmanage.setuptarget.setupmonitorareamesrinfocustterm;

// II-V1-5-2 追加開始
import jp.co.ntt_f.ops.common.constants.TermManageFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.services.station.TermRequestLimitManager;
// II-V1-5-2 追加終了
import jp.co.nttcom.raspberry.business.common.AbstractFinalizer;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioNodeException;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;


/**
 * <p>[概 要] ファイナライザクラスです。</p>
 * <p>[詳 細] ビジネスシナリオの後処理を実施します。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] JavaSE6</p>
 * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
 * <p>Copyright(c) 2005, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 * @author 2012/03/08 林 範そく II-V1-5-2 変更
 */
public class SetupMonitorAreaMesrInfoCustTermFinalizer extends AbstractFinalizer {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaMesrInfoCustTermFinalizer.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupMonitorAreaMesrInfoCustTermFinalizer() {
        super();
    }


    /**
     * <p>[概 要] terminateメソッドです。</p>
     * <p>[詳 細] 配信サーバ端末要求処理同時実行数制限機能の
     *            完了要求受付処理を実行します。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @param scenarioContext シナリオコンテキスト
     * @throws ComwareScenarioNodeException シナリオノードがスローする例外
     */
    public void terminate(ScenarioContext scenarioContext)
        throws ComwareScenarioNodeException {

        // II-V1-5-2 追加開始
        TermRequestLimitManager reqLimitManager = TermRequestLimitManager.getInstance();
        reqLimitManager.removeRequest(
                    Thread.currentThread().getName(),
                    TermManageFunctionIdConstants.SETUP_MONITOR_AREA_MESR_INFO_CUST_TERM);
        // II-V1-5-2 追加終了
    }
}


/*
 * $Log: SetupMonitorAreaMesrInfoCustTermFinalizer.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
