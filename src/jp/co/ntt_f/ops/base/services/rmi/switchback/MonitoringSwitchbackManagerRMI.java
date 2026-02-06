package jp.co.ntt_f.ops.base.services.rmi.switchback;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 通信サーバにおける監視サーバ切戻機能です。</p>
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
public class MonitoringSwitchbackManagerRMI extends UnicastRemoteObject implements IMonitoringSwitchbackManagerRMI {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: MonitoringSwitchbackManagerRMI.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視サーバ切戻要求のシステムイベントを実行するコンポーネントです。
     */
    private MonitoringSwitchbackManager sdChangeManager = new MonitoringSwitchbackManager();

    /**
     * メッセージ出力。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MonitoringSwitchbackManagerRMI.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws RemoteException 通信関連の例外
     */
    public MonitoringSwitchbackManagerRMI() throws RemoteException {
    }

    /**
     * <p>[概 要] 監視サーバ切戻処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 監視サーバ切戻要求電文
     * @throws RemoteException 通信関連の例外
     * @return 監視サーバ切戻応答電文
     */
    public ResMonitoringSwitchbackBO change(ReqMonitoringSwitchbackBO reqMsg) throws RemoteException {
        ResMonitoringSwitchbackBO resMsg = new ResMonitoringSwitchbackBO();
        sdChangeManager.doMain(reqMsg, resMsg);
        return resMsg;
    }

}

/*
 * $Log: MonitoringSwitchbackManagerRMI.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

