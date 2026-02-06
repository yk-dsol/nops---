package jp.co.ntt_f.ops.publishing.bizscenario.termmanage.setuptarget.dispmonitorareamesrinfocustterm;

import javax.ejb.EJBHome;
import java.rmi.RemoteException;
import javax.ejb.CreateException;


/**
 * <p>[概 要] DispMonitorAreaMesrInfoCustTermのホームインタフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public interface DispMonitorAreaMesrInfoCustTermHome extends EJBHome {

    /**
     * 履歴情報格納変数。
     */
    public static final String rcsid = "$Id: DispMonitorAreaMesrInfoCustTermHome.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] createメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リモートインターフェース
     * @throws CreateException EJBオブジェクトの生成に失敗したことによる例外
     * @throws RemoteException リモートメソッド呼び出しの実行中に発生する例外
     */
    DispMonitorAreaMesrInfoCustTerm create() throws CreateException, RemoteException;
}


/*
 * $Log: DispMonitorAreaMesrInfoCustTermHome.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
