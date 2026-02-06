package jp.co.ntt_f.ops.operation.rmi.remotoctrl;

import java.rmi.Remote;
import java.rmi.RemoteException;


/**
 * <p>[概 要] ＭＡＣＳ空調遠隔制御機能のリモートインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public interface IMACSAirconProc extends Remote {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IMACSAirconProc.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";


    /**
     * <p>[概 要] 遠隔制御開始を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 遠隔制御開始要求パラメータオブジェクト
     * @return 遠隔制御開始応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    ResStartRemoteCtrl startRemoteCtrl(ReqStartRemoteCtrl req) throws RemoteException;


    /**
     * <p>[概 要] 温度設定値取得開始を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 温度設定値取得開始要求パラメータオブジェクト
     * @return 温度設定値取得開始応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    ResStartTemptSetupValGet startTemptSetupValGet(ReqStartTemptSetupValGet req)
                    throws RemoteException;


    /**
     * <p>[概 要] ＭＡＣＳ空調設備用温度設定値変更を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req ＭＡＣＳ空調設備用温度設定値変更要求パラメータオブジェクト
     * @return ＭＡＣＳ空調設備用温度設定値変更応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    ResDoAirconEquipTemptSetupValChg doAirconEquipTemptSetupValChg(
                    ReqDoAirconEquipTemptSetupValChg req) throws RemoteException;


    /**
     * <p>[概 要] ＭＡＣＳIV空調設備用遠隔制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req ＭＡＣＳIV空調設備用遠隔制御要求パラメータオブジェクト
     * @return ＭＡＣＳIV空調設備用遠隔制御応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    ResDoAirconEquipRemoteCtrl doAirconEquipRemoteCtrl(ReqDoAirconEquipRemoteCtrl req)
                    throws RemoteException;


    /**
     * <p>[概 要] 温度設定値取得終了を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 温度設定値取得終了要求パラメータオブジェクト
     * @return 温度設定値取得終了応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    ResEndTemptSetupValGet endTemptSetupValGet(ReqEndTemptSetupValGet req)
                    throws RemoteException;


    /**
     * <p>[概 要] 遠隔制御終了を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 遠隔制御終了要求パラメータオブジェクト
     * @return 遠隔制御終了応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    ResEndRemoteCtrl endRemoteCtrl(ReqEndRemoteCtrl req) throws RemoteException;
}

/*
 * $Log: IMACSAirconProc.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */