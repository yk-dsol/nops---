package jp.co.ntt_f.ops.operation.rmi.remotoctrl;

import java.rmi.Remote;
import java.rmi.RemoteException;


/**
 * <p>[概 要] 一般設備遠隔制御機能のリモートインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public interface IGeneralEquipProc extends Remote {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IGeneralEquipProc.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";


    /**
     * <p>[概 要] 遠隔制御開始の受付／依頼を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 遠隔制御開始要求パラメータオブジェクト
     * @return 遠隔制御開始応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    ResStartRemoteCtrl startRemoteCtrl(ReqStartRemoteCtrl req) throws RemoteException;


    /**
     * <p>[概 要] 一般設備遠隔制御の受付／依頼を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 一般設備遠隔制御要求パラメータオブジェクト
     * @return 一般設備遠隔制御応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    ResDoGeneralEquipRemoteCtrl doGeneralEquipRemoteCtrl(ReqDoGeneralEquipRemoteCtrl req)
                    throws RemoteException;


    /**
     * <p>[概 要] 遠隔制御終了の受付／依頼を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 遠隔制御終了要求パラメータオブジェクト
     * @return 遠隔制御終了応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    ResEndRemoteCtrl endRemoteCtrl(ReqEndRemoteCtrl req) throws RemoteException;
}

/*
 * $Log: IGeneralEquipProc.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */