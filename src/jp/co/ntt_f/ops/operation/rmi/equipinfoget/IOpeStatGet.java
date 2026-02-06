package jp.co.ntt_f.ops.operation.rmi.equipinfoget;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * <p>[概 要] 運転状態情報表示機能のリモートインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public interface IOpeStatGet extends Remote {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IOpeStatGet.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * <p>[概 要] 運転状態取得の開始要求を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 運転状態取得開始要求パラメータオブジェクト
     * @return 運転状態取得開始応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResStartOpeStatGet startOperationStatusGet(ReqStartOpeStatGet req)
                                                        throws RemoteException;

    /**
     * <p>[概 要] 運転状態取得の終了要求を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 運転状態取得終了要求パラメータオブジェクト
     * @return 運転状態取得終了応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResEndOpeStatGet endOperationStatusGet(ReqEndOpeStatGet req)
                                                        throws RemoteException;

}

/*
 * $Log: IOpeStatGet.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
