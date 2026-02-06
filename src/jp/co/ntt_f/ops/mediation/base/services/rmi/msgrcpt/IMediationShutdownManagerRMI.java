package jp.co.ntt_f.ops.mediation.base.services.rmi.msgrcpt;

import java.rmi.RemoteException;

/**
 * <p>[概 要] 通信サーバの停止処理の開始を行うRMIインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[履 歴] 2012/02/10 II-V1-5-2 新規</p>
 * <p>Copyright(c) 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2012/02/10 林 範そく 初版
 */
public interface IMediationShutdownManagerRMI extends java.rmi.Remote {

    /**
     * <p>[概 要] 通信サーバの停止処理の開始を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws RemoteException 通信関連の例外
     */
    public void terminate() throws RemoteException;

}
