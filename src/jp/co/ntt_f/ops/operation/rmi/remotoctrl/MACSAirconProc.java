package jp.co.ntt_f.ops.operation.rmi.remotoctrl;

import java.rmi.RemoteException;

import jp.co.ntt_f.ops.base.services.rmi.AbstractMaintenanceSupportWebProcessor;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl.MainteAcceptMACS4AirconEquipRemoteCtrlReqProcBT;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl.MainteAcceptMACSAirconEquipRemoteCtrlReqProcBT;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl.MainteAcceptRemoteCtrlEndReqProcBT;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl.MainteAcceptRemoteCtrlStartReqProcBT;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl.MainteAcceptTemptSetupValGetEndReqProcBT;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl.MainteAcceptTemptSetupValGetStartReqBT;


/**
 * <p>[概 要] MACS空調遠隔制御機能のリモートオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public final class MACSAirconProc extends AbstractMaintenanceSupportWebProcessor
                implements IMACSAirconProc {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconProc.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MACSAirconProc() {
    }

    /**
     * <p>[概 要] 遠隔制御開始を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 遠隔制御開始要求パラメータオブジェクト
     * @return 遠隔制御開始（保守支援Webシステム）制御パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResStartRemoteCtrl startRemoteCtrl(ReqStartRemoteCtrl req)
                    throws RemoteException {
        ResStartRemoteCtrl res = new ResStartRemoteCtrl();
        MainteAcceptRemoteCtrlStartReqProcBT bt = new MainteAcceptRemoteCtrlStartReqProcBT();
        doMain(req, res, bt);
        return res;
    }

    /**
     * <p>[概 要] 温度設定値取得開始を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 温度設定取得開始要求パラメータオブジェクト
     * @return 温度設定取得開始応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResStartTemptSetupValGet startTemptSetupValGet(ReqStartTemptSetupValGet req)
                    throws RemoteException {
        ResStartTemptSetupValGet res = new ResStartTemptSetupValGet();
        MainteAcceptTemptSetupValGetStartReqBT bt = new MainteAcceptTemptSetupValGetStartReqBT();
        doMain(req, res, bt);
        return res;
    }

    /**
     * <p>[概 要] MACS空調設備用温度設定値変更を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req ＭＡＣＳ空調設備用温度設定値変更要求パラメータオブジェクト
     * @return ＭＡＣＳ空調設備用温度設定値変更応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResDoAirconEquipTemptSetupValChg doAirconEquipTemptSetupValChg(
                    ReqDoAirconEquipTemptSetupValChg req) throws RemoteException {
        ResDoAirconEquipTemptSetupValChg res = new ResDoAirconEquipTemptSetupValChg();
        MainteAcceptMACSAirconEquipRemoteCtrlReqProcBT bt = new MainteAcceptMACSAirconEquipRemoteCtrlReqProcBT();
        doMain(req, res, bt);
        return res;
    }

    /**
     * <p>[概 要] MACSⅣ空調設備用遠隔制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req ＭＡＣＳIV空調設備用遠隔制御要求パラメータオブジェクト
     * @return ＭＡＣＳIV空調設備用遠隔制御応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResDoAirconEquipRemoteCtrl doAirconEquipRemoteCtrl(
                    ReqDoAirconEquipRemoteCtrl req) throws RemoteException {
        ResDoAirconEquipRemoteCtrl res = new ResDoAirconEquipRemoteCtrl();
        MainteAcceptMACS4AirconEquipRemoteCtrlReqProcBT bt = new MainteAcceptMACS4AirconEquipRemoteCtrlReqProcBT();
        doMain(req, res, bt);
        return res;
    }

    /**
     * <p>[概 要] 温度設定値取得終了を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 温度設定値取得終了要求パラメータオブジェクト
     * @return 温度設定値取得終了応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResEndTemptSetupValGet endTemptSetupValGet(ReqEndTemptSetupValGet req)
                    throws RemoteException {
        ResEndTemptSetupValGet res = new ResEndTemptSetupValGet();
        MainteAcceptTemptSetupValGetEndReqProcBT bt = new MainteAcceptTemptSetupValGetEndReqProcBT();
        doMain(req, res, bt);
        // ステータス（正常）
        res.setStat(ResEndTemptSetupValGet.STAT_SUCCESS);
        return res;
    }

    /**
     * <p>[概 要] 遠隔制御終了を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 遠隔制御終了要求パラメータオブジェクト
     * @return 遠隔制御終了応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResEndRemoteCtrl endRemoteCtrl(ReqEndRemoteCtrl req) throws RemoteException {
        ResEndRemoteCtrl res = new ResEndRemoteCtrl();
        MainteAcceptRemoteCtrlEndReqProcBT bt = new MainteAcceptRemoteCtrlEndReqProcBT();
        doMain(req, res, bt);
        // ステータス（正常）
        res.setStat(ResEndTemptSetupValGet.STAT_SUCCESS);
        return res;
    }
}
/*
 * $Log: MACSAirconProc.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
