package jp.co.ntt_f.ops.base.services.rmi.thread;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * <p>[概 要] スレッド監視機能のRMIインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2011/7/15 システム正常性監視強化 新規</p>
 * <p>Copyright(c) 2011 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2011/7/15 東川佳弘 初版
 */
public interface IThreadRMI extends Remote {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IThreadRMI.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] スレッド監視処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg スレッド監視要求電文
     * @throws RemoteException 通信関連の例外
     * @return スレッド監視応答電文
     */
    ResThreadBO thread(ReqThreadBO reqMsg) throws RemoteException;

}

/*
 * $Log: IThreadRMI.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

