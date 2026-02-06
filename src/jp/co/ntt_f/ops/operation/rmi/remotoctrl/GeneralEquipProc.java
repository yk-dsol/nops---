package jp.co.ntt_f.ops.operation.rmi.remotoctrl;

import java.rmi.RemoteException;
import jp.co.ntt_f.ops.base.services.rmi.AbstractMaintenanceSupportWebProcessor;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlMainteSupportBT;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl.RemoteCtrlEndMainteSupportBT;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl.RemoteCtrlStartMainteSupportBT;


/**
 * <p>[概 要] 一般設備遠隔制御機能のリモートオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public final class GeneralEquipProc extends AbstractMaintenanceSupportWebProcessor
                implements IGeneralEquipProc {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipProc.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GeneralEquipProc() {
    }

    /**
     * <p>[概 要] 遠隔制御開始の受付／依頼を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 遠隔制御開始要求パラメータオブジェクト
     * @return 遠隔制御開始応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResStartRemoteCtrl startRemoteCtrl(ReqStartRemoteCtrl req)
                    throws RemoteException {
        ResStartRemoteCtrl res = new ResStartRemoteCtrl();
        RemoteCtrlStartMainteSupportBT bt = new RemoteCtrlStartMainteSupportBT();
        doMain(req, res, bt);
        return res;
    }

    /**
     * <p>[概 要] 一般設備遠隔制御の受付／依頼を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 一般設備遠隔制御要求パラメータオブジェクト
     * @return 一般設備遠隔制御応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResDoGeneralEquipRemoteCtrl doGeneralEquipRemoteCtrl(
                    ReqDoGeneralEquipRemoteCtrl req) throws RemoteException {
        ResDoGeneralEquipRemoteCtrl res = new ResDoGeneralEquipRemoteCtrl();
        GeneralEquipRemoteCtrlMainteSupportBT bt = new GeneralEquipRemoteCtrlMainteSupportBT();
        doMain(req, res, bt);
        return res;
    }

    /**
     * <p>[概 要] 遠隔制御終了の受付／依頼を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 遠隔制御終了要求パラメータオブジェクト
     * @return 遠隔制御終了応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResEndRemoteCtrl endRemoteCtrl(ReqEndRemoteCtrl req) throws RemoteException {
        ResEndRemoteCtrl res = new ResEndRemoteCtrl();
        RemoteCtrlEndMainteSupportBT bt = new RemoteCtrlEndMainteSupportBT();
        doMain(req, res, bt);
        res.setStat(ResEndRemoteCtrl.STAT_SUCCESS);
        return res;
    }
}
/*
 * $Log: GeneralEquipProc.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
