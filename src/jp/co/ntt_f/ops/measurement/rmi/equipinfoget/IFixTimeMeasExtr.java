package jp.co.ntt_f.ops.measurement.rmi.equipinfoget;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * <p>[概 要] 定時計測採取機能のリモートインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public interface IFixTimeMeasExtr extends Remote {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IFixTimeMeasExtr.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] 定時計測採取スケジュール登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 定時計測採取スケジュール登録要求パラメータオブジェクト
     * @return 定時計測採取スケジュール登録応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResEntryScdul entryScdul(ReqEntryScdul req) throws RemoteException;

    /**
     * <p>[概 要] 定時計測採取基本情報変更を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 定時計測採取基本情報変更要求パラメータオブジェクト
     * @return 定時計測採取基本情報変更応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResChgBaseInfo chgBaseInfo(ReqChgBaseInfo req) throws RemoteException;

    /**
     * <p>[概 要] 定時計測採取設備変更を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 定時計測採取設備変更要求パラメータオブジェクト
     * @return 定時計測採取設備変更応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResChgEquipChg chgEquipChg(ReqChgEquipChg req) throws RemoteException;

    /**
     * <p>[概 要] 定時計測採取スケジュール停止を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 定時計測採取スケジュール停止要求パラメータオブジェクト
     * @return 定時計測採取スケジュール停止応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResStopScdul stopScdul(ReqStopScdul req) throws RemoteException;

    /**
     * <p>[概 要] 定時計測採取スケジュール削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 定時計測採取スケジュール削除要求パラメータオブジェクト
     * @return 定時計測採取スケジュール削除応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResDeleteScdul deleteScdul(ReqDeleteScdul req) throws RemoteException;

}

/*
 * $Log: IFixTimeMeasExtr.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
