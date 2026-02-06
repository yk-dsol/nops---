package jp.co.ntt_f.ops.mediation.base.services.rmi.stationedpath;

import java.rmi.RemoteException;


/**
 * <p>[概 要] 常駐パス中断・再開機能のRMIインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public interface IStationedPathManagerRMI extends java.rmi.Remote {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IStationedPathManagerRMI.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] 常駐パス中断処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 常駐パス中断要求電文
     * @throws RemoteException 通信関連の例外
     * @return 常駐パス中断応答電文
     */
    ResStationedPathSuspendBO suspend(ReqStationedPathSuspendBO reqMsg) throws RemoteException;

    /**
     * <p>[概 要] 常駐パスの電文送信の中断処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 常駐パスの電文送信の中断要求電文
     * @throws RemoteException 通信関連の例外
     * @return 常駐パスの電文送信の中断応答電文
     */
    ResStationedPathSuspendUpstreamBO suspendUpstream(ReqStationedPathSuspendUpstreamBO reqMsg) throws RemoteException;

    /**
     * <p>[概 要] 常駐パスの電文受信の中断処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 常駐パスの電文受信の中断要求電文
     * @throws RemoteException 通信関連の例外
     * @return 常駐パスの電文受信の中断応答電文
     */
    ResStationedPathSuspendDownstreamBO suspendDownstream(ReqStationedPathSuspendDownstreamBO reqMsg) throws RemoteException;


    /**
     * <p>[概 要] 常駐パス再開処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 常駐パス再開要求電文
     * @throws RemoteException 通信関連の例外
     * @return 常駐パス再開応答電文
     */
    ResStationedPathResumeBO resume(ReqStationedPathResumeBO reqMsg) throws RemoteException;

    /**
     * <p>[概 要] 常駐パス送信中断(ノード切り戻しに伴う)処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 常駐パス中断要求電文
     * @throws RemoteException 通信関連の例外
     * @return 常駐パス中断応答電文
     */
    ResStationedPathSuspendForRecoveryBO suspendForRecovery(ReqStationedPathSuspendForRecoveryBO reqMsg) throws RemoteException;

    /**
     * <p>[概 要] 常駐パス送信再開(ノード切り戻しに伴う)処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 常駐パス再開要求電文
     * @throws RemoteException 通信関連の例外
     * @return 常駐パス再開応答電文
     */
    ResStationedPathResumeForRecoveryBO resumeForRecovery(ReqStationedPathResumeForRecoveryBO reqMsg) throws RemoteException;

}

/*
 * $Log: IStationedPathManagerRMI.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

