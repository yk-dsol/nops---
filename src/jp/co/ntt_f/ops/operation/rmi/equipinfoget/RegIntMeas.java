package jp.co.ntt_f.ops.operation.rmi.equipinfoget;

import java.rmi.RemoteException;

import jp.co.ntt_f.ops.base.services.rmi.AbstractMaintenanceSupportWebProcessor;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasEndCtrlBT;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasStartCtrlBT;

/**
 * <p>[概 要] 定間隔計測機能のリモートオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic Server 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class RegIntMeas extends AbstractMaintenanceSupportWebProcessor implements IRegIntMeas {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeas.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeas() {
    }

    /**
     * <p>[概 要] 定間隔計測の開始要求を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 定間隔計測開始要求パラメータオブジェクト
     * @return 定間隔計測開始応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResStartRegIntMeas startRegularIntervalsMeasure(ReqStartRegIntMeas req) throws RemoteException {

        ResStartRegIntMeas res = new ResStartRegIntMeas();
        RegIntMeasStartCtrlBT bt = new RegIntMeasStartCtrlBT();

        doMain(req, res, bt);

        return res;
    }

    /**
     * <p>[概 要] 定間隔計測の終了要求を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 定間隔計測終了要求パラメータオブジェクト
     * @return 定間隔計測終了応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResEndRegIntMeas endRegularIntervalsMeasure(ReqEndRegIntMeas req) throws RemoteException {

        ResEndRegIntMeas res = new ResEndRegIntMeas();
        RegIntMeasEndCtrlBT bt = new RegIntMeasEndCtrlBT();

        doMain(req, res, bt);

        return res;
    }

}

/*
 * $Log: RegIntMeas.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
