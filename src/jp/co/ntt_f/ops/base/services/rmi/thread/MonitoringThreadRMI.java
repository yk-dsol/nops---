package jp.co.ntt_f.ops.base.services.rmi.thread;

import java.rmi.RemoteException;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視サーバスレッド監視機能です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic Server 8.1J</p>
 * <p>[履 歴] 2011/7/15 システム正常性監視強化 新規</p>
 * <p>Copyright(c) 2011 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2011/7/15 東川佳弘 初版
 */
public class MonitoringThreadRMI implements IThreadRMI {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: MonitoringThreadRMI.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視サーバスレッド監視を実行するコンポーネントです。
     */
    private MonitoringThreadManager manager = new MonitoringThreadManager();

    /**
     * メッセージ出力。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MonitoringThreadRMI.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws RemoteException 通信関連の例外
     */
    public MonitoringThreadRMI() throws RemoteException {
    }

    /**
     * <p>[概 要] 監視サーバスレッド監視処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 監視サーバスレッド監視要求電文
     * @throws RemoteException 通信関連の例外
     * @return 監視サーバスレッド監視応答電文
     */
    public ResThreadBO thread(ReqThreadBO reqMsg) throws RemoteException {
        ResThreadBO resMsg = new ResThreadBO();
        manager.doMain(reqMsg, resMsg);
        return resMsg;
    }

}

/*
 * $Log: MonitoringThreadRMI.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

