package jp.co.ntt_f.ops.base.services.rmi.healthcheck;

import java.rmi.RemoteException;

/**
 * <p>[概 要] サーバ間ヘルスチェック機能が外部に提供するサービスの
 *            インターフェースを定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public interface IServerHealthCheckManagerRMI extends java.rmi.Remote {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IServerHealthCheckManagerRMI.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] サーバ間ヘルスチェックを中断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg サーバ間ヘルスチェック中断要求電文
     * @return サーバ間ヘルスチェック中断応答電文
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    ResServerHealthCheckSuspendBO suspend(ReqServerHealthCheckSuspendBO reqMsg) throws RemoteException;

    /**
     * <p>[概 要] サーバ間ヘルスチェックを再開します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg サーバ間ヘルスチェック再開要求電文
     * @return サーバ間ヘルスチェック再開応答電文
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    ResServerHealthCheckResumeBO resume(ReqServerHealthCheckResumeBO reqMsg) throws RemoteException;

    /**
     * <p>[概 要] ヘルスチェック対象となるプライマリサーバを変更します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg プライマリサーバ変更要求電文
     * @return プライマリサーバ変更応答電文
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    ResServerHealthCheckChangeBO changePrimaryServer(ReqServerHealthCheckChangeBO reqMsg) throws RemoteException;

}

/*
 * $Log: IServerHealthCheckManagerRMI.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
