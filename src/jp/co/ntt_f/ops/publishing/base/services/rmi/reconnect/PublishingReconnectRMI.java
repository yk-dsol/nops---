package jp.co.ntt_f.ops.publishing.base.services.rmi.reconnect;

import java.rmi.RemoteException;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 配信サーバ再接続機能です。</p>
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
public class PublishingReconnectRMI implements IPublishingReconnectRMI {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: PublishingReconnectRMI.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 配信サーバ再接続要求のシステムイベントを実行するコンポーネントです。
     */
    private PublishingReconnectManager sdChangeManager = new PublishingReconnectManager("HAI");

    /**
     * メッセージ出力。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(PublishingReconnectRMI.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws RemoteException 通信関連の例外
     */
    public PublishingReconnectRMI() throws RemoteException {
    }

    /**
     * <p>[概 要] 配信サーバ再接続処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 配信サーバ再接続要求電文
     * @throws RemoteException 通信関連の例外
     * @return 配信サーバ再接続応答電文
     */
    public ResPublishingReconnectBO reconnect(ReqPublishingReconnectBO reqMsg) throws RemoteException {
        ResPublishingReconnectBO resMsg = new ResPublishingReconnectBO();
        sdChangeManager.doMain(reqMsg, resMsg);
        return resMsg;
    }

}

/*
 * $Log: PublishingReconnectRMI.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

