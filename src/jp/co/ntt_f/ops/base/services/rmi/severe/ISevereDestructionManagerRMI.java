package jp.co.ntt_f.ops.base.services.rmi.severe;

import java.rmi.RemoteException;


/**
 * <p>[概 要] 激甚切替切戻機能のRMIインターフェースです。</p>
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
public interface ISevereDestructionManagerRMI extends java.rmi.Remote {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ISevereDestructionManagerRMI.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] 激甚切替処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 激甚切替要求電文
     * @throws RemoteException 通信関連の例外
     * @return 激甚切替応答電文
     */
    ResChangeBO change(ReqChangeBO reqMsg) throws RemoteException;

    /**
     * <p>[概 要] 激甚切戻処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 激甚切戻要求電文
     * @throws RemoteException 通信関連の例外
     * @return 激甚切戻応答電文
     */
    ResRecoverBO recover(ReqRecoverBO reqMsg) throws RemoteException;

}

/*
 * $Log: ISevereDestructionManagerRMI.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

