package jp.co.ntt_f.ops.operation.rmi.equipinfoget;

import java.rmi.RemoteException;
import jp.co.ntt_f.ops.base.services.rmi.AbstractMaintenanceSupportWebProcessor;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatGetEndCtrlBT;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatGetStartCtrlBT;


/**
 * <p>[概 要] 運転状態情報表示機能のリモートオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public final class OpeStatGet extends AbstractMaintenanceSupportWebProcessor implements IOpeStatGet {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatGet.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatGet() {
    }

    /**
     * <p>[概 要] 運転状態情報表示の開始要求を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 運転状態取得開始要求パラメータオブジェクト
     * @return 運転状態取得開始応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResStartOpeStatGet startOperationStatusGet(ReqStartOpeStatGet req)
                    throws RemoteException {
        ResStartOpeStatGet res = new ResStartOpeStatGet();
        OpeStatGetStartCtrlBT bt = new OpeStatGetStartCtrlBT();
        doMain(req, res, bt);
        return res;
    }

    /**
     * <p>[概 要] 運転状態情報表示の終了要求を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 運転状態取得終了要求パラメータオブジェクト
     * @return 運転状態取得終了応答パラメータオブジェクト
     * @throws RemoteException 通信関連の例外が発生した場合
     */
    public ResEndOpeStatGet endOperationStatusGet(ReqEndOpeStatGet req)
                    throws RemoteException {
        ResEndOpeStatGet res = new ResEndOpeStatGet();
        OpeStatGetEndCtrlBT bt = new OpeStatGetEndCtrlBT();
        doMain(req, res, bt);
        return res;
    }
}
/*
 * $Log: OpeStatGet.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
