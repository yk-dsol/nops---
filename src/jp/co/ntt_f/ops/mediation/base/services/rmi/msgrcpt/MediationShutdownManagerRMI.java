package jp.co.ntt_f.ops.mediation.base.services.rmi.msgrcpt;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.msgrcpt.MessageReceiptManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

/**
 * <p>[概 要] 通信サーバの停止処理の開始を行います。</p>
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
public class MediationShutdownManagerRMI
    extends UnicastRemoteObject implements IMediationShutdownManagerRMI {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MediationShutdownManagerRMI.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MediationShutdownManagerRMI.class);

    /**
     * 受信電文管理機能の終了処理を実行するコンポーネントです。
     */
    private MessageReceiptManager msgRcptManager = new MessageReceiptManager();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws RemoteException 通信関連の例外
     */
    public MediationShutdownManagerRMI() throws RemoteException {
    }

    /**
     * <p>[概 要] 通信サーバの停止処理の開始を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws RemoteException 通信関連の例外
     */
    public void terminate() throws RemoteException {

        try {
            // 受信電文管理機能の終了処理を実行します。
            msgRcptManager.terminate();
        } catch (ComwareAppInitFinException e) {
            // 何もする必要ありません。
        }
    }

}

/*
 * $Log: MediationShutdownManagerRMI.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
