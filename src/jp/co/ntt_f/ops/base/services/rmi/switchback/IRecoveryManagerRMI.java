package jp.co.ntt_f.ops.base.services.rmi.switchback;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * <p>[概 要] サーバ復旧機能の RMI インターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0241PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/23 重井 真 初版
 */
public interface IRecoveryManagerRMI extends Remote {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IRecoveryManagerRMI.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] サーバ復旧処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg サーバ復旧要求電文
     * @return サーバ復旧応答電文
     * @throws RemoteException 通信関連の例外
     */
    ResRecoveryBO recover(ReqRecoveryBO reqMsg) throws RemoteException;

}

/*
 * $Log: IRecoveryManagerRMI.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
