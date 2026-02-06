package jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supportissuemanagement;

import javax.ejb.EJBHome;
import java.rmi.RemoteException;
import javax.ejb.CreateException;


/**
 * <p>[概 要] SupportIssueManagementのホームインタフェースです。</p>
 * <p>[詳 細] </p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) NTT COMWARE 2006</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public interface SupportIssueManagementHome extends EJBHome {

    /**
     * 履歴情報格納変数。
     */
    public static final String rcsid = 
        "$Id: SupportIssueManagementHome.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";


    /**
     * <p>[概 要] createメソッドです。</p>
     * <p>[詳 細] </p>
     * <p>[備 考] </p>
     * @return リモートインターフェース
     * @throws CreateException EJBオブジェクトの生成に失敗したことによる例外
     * @throws RemoteException リモートメソッド呼び出しの実行中に発生する例外
     */
    SupportIssueManagement create() throws CreateException, RemoteException;
}


/*
 * $Log: SupportIssueManagementHome.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
