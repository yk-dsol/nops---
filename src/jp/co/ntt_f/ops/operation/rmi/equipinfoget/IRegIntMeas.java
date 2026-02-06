package jp.co.ntt_f.ops.operation.rmi.equipinfoget;

import java.rmi.Remote;
import java.rmi.RemoteException;


/**
 * <p>[概 要] 定間隔計測表示機能のリモートインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public interface IRegIntMeas extends Remote {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IRegIntMeas.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";


    /**
     * <p>[概 要] 定間隔計測の開始要求を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 定間隔計測開始要求パラメータオブジェクト
     * @return 定間隔計測開始応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    ResStartRegIntMeas startRegularIntervalsMeasure(ReqStartRegIntMeas req) throws RemoteException;


    /**
     * <p>[概 要] 定間隔計測の終了要求を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 定間隔計測終了要求パラメータオブジェクト
     * @return 定間隔計測終了応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    ResEndRegIntMeas endRegularIntervalsMeasure(ReqEndRegIntMeas req) throws RemoteException;
}


/*
 * $Log: IRegIntMeas.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */