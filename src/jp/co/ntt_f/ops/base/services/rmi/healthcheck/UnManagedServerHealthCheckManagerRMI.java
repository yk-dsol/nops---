package jp.co.ntt_f.ops.base.services.rmi.healthcheck;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * <p>[概 要] 通常の Java プロセスに配備されたサーバ間ヘルスチェックマネージャが
 *            外部からの要求を受け付けるためのリモートオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class UnManagedServerHealthCheckManagerRMI
    extends UnicastRemoteObject
    implements IServerHealthCheckManagerRMI
{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UnManagedServerHealthCheckManagerRMI.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * サーバ間ヘルスチェック中断処理を実行するコンポーネントです。
     */
    private final ServerHealthCheckSuspendManager suspendManager
        = new ServerHealthCheckSuspendManager();

    /**
     * サーバ間ヘルスチェック再開処理を実行するコンポーネントです。
     */
    private final ServerHealthCheckResumeManager resumeManager
        = new ServerHealthCheckResumeManager();

    /**
     * プライマリサーバ変更処理を実行するコンポーネントです。
     */
    private final ServerHealthCheckChangeManager changeManager
        = new ServerHealthCheckChangeManager();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public UnManagedServerHealthCheckManagerRMI() throws RemoteException {
    }

    /**
     * <p>[概 要] サーバ間ヘルスチェックを中断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg サーバ間ヘルスチェック中断要求電文
     * @return サーバ間ヘルスチェック中断応答電文
     */
    public ResServerHealthCheckSuspendBO suspend(ReqServerHealthCheckSuspendBO reqMsg) {

        ResServerHealthCheckSuspendBO resMsg = new ResServerHealthCheckSuspendBO();
        suspendManager.doMain(reqMsg, resMsg);
        return resMsg;

    }

    /**
     * <p>[概 要] サーバ間ヘルスチェックを再開します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg サーバ間ヘルスチェック再開要求電文
     * @return サーバ間ヘルスチェック再開応答電文
     */
    public ResServerHealthCheckResumeBO resume(ReqServerHealthCheckResumeBO reqMsg) {

        ResServerHealthCheckResumeBO resMsg = new ResServerHealthCheckResumeBO();
        resumeManager.doMain(reqMsg, resMsg);
        return resMsg;

    }

    /**
     * <p>[概 要] ヘルスチェック対象となるプライマリサーバを変更します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg プライマリサーバ変更要求電文
     * @return プライマリサーバ変更応答電文
     */
    public ResServerHealthCheckChangeBO changePrimaryServer(ReqServerHealthCheckChangeBO reqMsg) {

        ResServerHealthCheckChangeBO resMsg = new ResServerHealthCheckChangeBO();
        changeManager.doMain(reqMsg, resMsg);
        return resMsg;

    }

}

/*
 * $Log: UnManagedServerHealthCheckManagerRMI.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
