package jp.co.ntt_f.ops.measurement.rmi.equipinfoget;

import java.rmi.RemoteException;

import jp.co.ntt_f.ops.base.services.rmi.AbstractMaintenanceSupportWebProcessor;
import jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr.FixtimeMeasExtrBaseInfoChgReqBT;
import jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr.FixtimeMeasExtrEquipChgReqBT;
import jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr.FixtimeMeasExtrScdulDeleteReqBT;
import jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr.FixtimeMeasExtrScdulEntryReqBT;
import jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr.FixtimeMeasExtrScdulStopReqBT;

/**
 * <p>[概 要] 定時計測採取機能のリモートオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic Server 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class FixTimeMeasExtr extends AbstractMaintenanceSupportWebProcessor implements IFixTimeMeasExtr {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixTimeMeasExtr.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixTimeMeasExtr() {
    }

    /**
     * <p>[概 要] 定時計測採取スケジュール登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 定時計測採取スケジュール登録要求パラメータオブジェクト
     * @return 定時計測採取スケジュール登録応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResEntryScdul entryScdul(ReqEntryScdul req) throws RemoteException {

        ResEntryScdul res = new ResEntryScdul();
        FixtimeMeasExtrScdulEntryReqBT bt = new FixtimeMeasExtrScdulEntryReqBT();

        doMain(req, res, bt);

        return res;

    }

    /**
     * <p>[概 要] 定時計測採取基本情報変更を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 定時計測採取基本情報変更要求パラメータオブジェクト
     * @return 定時計測採取基本情報変更応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResChgBaseInfo chgBaseInfo(ReqChgBaseInfo req) throws RemoteException {

        ResChgBaseInfo res = new ResChgBaseInfo();
        FixtimeMeasExtrBaseInfoChgReqBT bt = new FixtimeMeasExtrBaseInfoChgReqBT();

        doMain(req, res, bt);

        return res;

    }

    /**
     * <p>[概 要] 定時計測採取設備変更を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 定時計測採取設備変更要求パラメータオブジェクト
     * @return 定時計測採取設備変更応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResChgEquipChg chgEquipChg(ReqChgEquipChg req) throws RemoteException {

        ResChgEquipChg res = new ResChgEquipChg();
        FixtimeMeasExtrEquipChgReqBT bt = new FixtimeMeasExtrEquipChgReqBT();

        doMain(req, res, bt);

        return res;

    }

    /**
     * <p>[概 要] 定時計測採取スケジュール停止を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 定時計測採取スケジュール停止要求パラメータオブジェクト
     * @return 定時計測採取スケジュール停止応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResStopScdul stopScdul(ReqStopScdul req) throws RemoteException {

        ResStopScdul res = new ResStopScdul();
        FixtimeMeasExtrScdulStopReqBT bt = new FixtimeMeasExtrScdulStopReqBT();

        doMain(req, res, bt);

        return res;

    }

    /**
     * <p>[概 要] 定時計測採取スケジュール削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 定時計測採取スケジュール削除要求パラメータオブジェクト
     * @return 定時計測採取スケジュール削除応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResDeleteScdul deleteScdul(ReqDeleteScdul req) throws RemoteException {

        ResDeleteScdul res = new ResDeleteScdul();
        FixtimeMeasExtrScdulDeleteReqBT bt = new FixtimeMeasExtrScdulDeleteReqBT();

        doMain(req, res, bt);

        return res;

    }

}

/*
 * $Log: FixTimeMeasExtr.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
