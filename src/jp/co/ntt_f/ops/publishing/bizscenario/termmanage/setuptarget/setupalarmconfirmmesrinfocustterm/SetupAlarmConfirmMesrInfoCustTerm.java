package jp.co.ntt_f.ops.publishing.bizscenario.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm;

import javax.ejb.EJBObject;
import java.rmi.RemoteException;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioExecutionException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;


/**
 * <p>[概 要] SetupAlarmConfirmMesrInfoCustTermのリモートインタフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public interface SetupAlarmConfirmMesrInfoCustTerm extends EJBObject {

    /**
     * 履歴情報格納変数。
     */
    public static final String rcsid = "$Id: SetupAlarmConfirmMesrInfoCustTerm.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] executeメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param scenarioContext シナリオコンテキスト
     * @return シナリオコンテント
     * @throws ComwareScenarioExecutionException ビジネスシナリオ実行中に問題が発生した場合にスローされる例外
     * @throws RemoteException リモートメソッド呼び出しの実行中に発生する例外
     */
    ScenarioContent execute(ScenarioContext scenarioContext)
        throws ComwareScenarioExecutionException, RemoteException;
}


/*
 * $Log: SetupAlarmConfirmMesrInfoCustTerm.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
