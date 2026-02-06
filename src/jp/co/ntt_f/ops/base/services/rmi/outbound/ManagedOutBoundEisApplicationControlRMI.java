package jp.co.ntt_f.ops.base.services.rmi.outbound;

import java.rmi.RemoteException;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 発呼EISアプリケーション再構築のWebLogicRMIです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public class ManagedOutBoundEisApplicationControlRMI implements IOutBoundEisApplicationControlRMI {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ManagedOutBoundEisApplicationControlRMI.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(ManagedOutBoundEisApplicationControlRMI.class);

    /**
     * 発呼アプリケーション再構築を実行するコンポーネントです。
     */
    private OutBoundEisApplicationController outBoundEisApplicationController = new OutBoundEisApplicationController();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws RemoteException 通信関連の例外
     */
    public ManagedOutBoundEisApplicationControlRMI() throws RemoteException {
    }

    /**
     * <p>[概 要] 発呼EISアプリケーション再構築を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 発呼EISアプリケーション再構築要求電文
     * @throws RemoteException 通信関連の例外
     * @return 発呼EISアプリケーション再構築応答電文
     */
    public ResInitializeBO initialize(ReqInitializeBO reqMsg) throws RemoteException {
        ResInitializeBO resMsg = new ResInitializeBO();
        outBoundEisApplicationController.doMain(reqMsg, resMsg);
        return resMsg;
    }


}

/*
 * $Log: ManagedOutBoundEisApplicationControlRMI.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

