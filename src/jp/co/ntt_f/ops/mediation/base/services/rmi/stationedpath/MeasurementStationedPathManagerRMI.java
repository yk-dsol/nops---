package jp.co.ntt_f.ops.mediation.base.services.rmi.stationedpath;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 通信・計測間常駐パス中断・再開機能です。</p>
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
public class MeasurementStationedPathManagerRMI extends UnicastRemoteObject implements IStationedPathManagerRMI {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: MeasurementStationedPathManagerRMI.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 通信・計測間常駐パス中断機能を実行するコンポーネントです。
     */
    private MeasurementStationedPathSuspendManager sdSuspendManager = new MeasurementStationedPathSuspendManager();

    /**
     * 通信・計測間常駐パス再開機能を実行するコンポーネントです。
     */
    private MeasurementStationedPathResumeManager sdResumeManager = new MeasurementStationedPathResumeManager();

    /**
     * メッセージ出力。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MeasurementStationedPathManagerRMI.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws RemoteException 通信関連の例外
     */
    public MeasurementStationedPathManagerRMI() throws RemoteException {
    }

    /**
     * <p>[概 要] 通信・計測間常駐パス中断処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 常駐パス中断要求電文
     * @throws RemoteException 通信関連の例外
     * @return 常駐パス中断応答電文
     */
    public ResStationedPathSuspendBO suspend(ReqStationedPathSuspendBO reqMsg) throws RemoteException {
        ResStationedPathSuspendBO resMsg = new ResStationedPathSuspendBO();
        sdSuspendManager.doMain(reqMsg, resMsg);
        return resMsg;
    }

    /**
     * <p>[概 要] 通信・計測間常駐パスの電文送信の中断処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 使用しません。</p>
     * @param reqMsg 常駐パスの電文送信の中断要求電文
     * @throws RemoteException 通信関連の例外
     * @return 常駐パスの電文送信の中断応答電文
     */
    public ResStationedPathSuspendUpstreamBO suspendUpstream(ReqStationedPathSuspendUpstreamBO reqMsg) throws RemoteException {
        throw new UnsupportedOperationException();
    }

    /**
     * <p>[概 要] 通信・計測間常駐パスの電文受信の中断処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 使用しません。</p>
     * @param reqMsg 常駐パスの電文受信の中断要求電文
     * @throws RemoteException 通信関連の例外
     * @return 常駐パスの電文受信の中断応答電文
     */
    public ResStationedPathSuspendDownstreamBO suspendDownstream(ReqStationedPathSuspendDownstreamBO reqMsg) throws RemoteException {
        throw new UnsupportedOperationException();
    }

    /**
     * <p>[概 要] 通信・計測間常駐パス再開処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 常駐パス再開要求電文
     * @throws RemoteException 通信関連の例外
     * @return 常駐パス再開応答電文
     */
    public ResStationedPathResumeBO resume(ReqStationedPathResumeBO reqMsg) throws RemoteException {
        ResStationedPathResumeBO resMsg = new ResStationedPathResumeBO();
        sdResumeManager.doMain(reqMsg, resMsg);
        return resMsg;
    }

    /**
     * <p>[概 要] 通信・計測間常駐パス送信中断(ノード切り戻しに伴う)処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 使用しません。</p>
     * @param reqMsg 常駐パス中断要求電文
     * @throws RemoteException 通信関連の例外
     * @return 常駐パス中断応答電文
     */
    public ResStationedPathSuspendForRecoveryBO suspendForRecovery(ReqStationedPathSuspendForRecoveryBO reqMsg) throws RemoteException {
        throw new UnsupportedOperationException();
    }

    /**
     * <p>[概 要] 通信・計測間常駐パス送信再開(ノード切り戻しに伴う)処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 使用しません。</p>
     * @param reqMsg 常駐パス再開要求電文
     * @throws RemoteException 通信関連の例外
     * @return 常駐パス再開応答電文
     */
    public ResStationedPathResumeForRecoveryBO resumeForRecovery(ReqStationedPathResumeForRecoveryBO reqMsg) throws RemoteException {
        throw new UnsupportedOperationException();
    }
}

/*
 * $Log: MeasurementStationedPathManagerRMI.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

