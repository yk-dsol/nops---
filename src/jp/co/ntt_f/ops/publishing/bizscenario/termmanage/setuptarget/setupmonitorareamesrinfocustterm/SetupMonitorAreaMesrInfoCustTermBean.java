package jp.co.ntt_f.ops.publishing.bizscenario.termmanage.setuptarget.setupmonitorareamesrinfocustterm;

import java.rmi.RemoteException;
import javax.ejb.SessionBean;
import javax.ejb.SessionContext;
import javax.ejb.CreateException;
import javax.transaction.UserTransaction;
import jp.co.nttcom.parts.io.MessageHandler;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioExecutionException;
import jp.co.nttcom.raspberry.business.common.ScenarioContent;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;


/**
 * <p>[概 要] SetupMonitorAreaMesrInfoCustTermのEJBクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class SetupMonitorAreaMesrInfoCustTermBean implements SessionBean {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaMesrInfoCustTermBean.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * セッションコンテキスト。
     */
    private SessionContext ctx = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupMonitorAreaMesrInfoCustTermBean() {
    }


    /**
     * <p>[概 要] setSessionContextメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context セッションコンテキスト
     * @throws RemoteException リモートメソッド呼び出しの実行中に発生する例外
     */
    public void setSessionContext(SessionContext context)
        throws RemoteException {
        ctx = context;
    }


    /**
     * <p>[概 要] ejbActivateメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void ejbActivate() {
    }


    /**
     * <p>[概 要] ejbPassivateメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void ejbPassivate() {
    }


    /**
     * <p>[概 要] ejbRemoveメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void ejbRemove() {
    }


    /**
     * <p>[概 要] ejbCreateメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws CreateException EJBオブジェクトの生成に失敗したことによる例外
     */
    public void ejbCreate() throws CreateException {
    }


    /**
     * <p>[概 要] executeメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param scenarioContext シナリオコンテキスト
     * @return シナリオコンテント
     * @throws ComwareScenarioExecutionException ビジネスシナリオ実行中に問題が発生した場合にスローされる例外
     */
    public ScenarioContent execute(ScenarioContext scenarioContext)
        throws ComwareScenarioExecutionException {
        UserTransaction ut = null;
        try {
            ut = ctx.getUserTransaction();
        } catch (Exception ise) {
            MessageHandler.getInstance().handleException(
                    this.getClass(), MessageHandler.ERROR, MessageHandler.FILE, ise);
        }
        SetupMonitorAreaMesrInfoCustTermScenario scenario = new SetupMonitorAreaMesrInfoCustTermScenario(ut);
        return scenario.execute(scenarioContext);
    }
}


/*
 * $Log: SetupMonitorAreaMesrInfoCustTermBean.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
