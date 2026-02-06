package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipchgnotice.equipchgnotice;

import jp.co.ntt_f.ops.operation.mdb.equipinfoget.regintmeasreq.regintmeasreq.RegIntMeasStartReqBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定間隔計測開始要求リストクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
final class RegIntMeasStartReqList implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasStartReqList.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "REGINTMEASSTARTREQLIST_PARAM_KEY";

    /**
     * 定間隔計測開始要求数です。
     */
    private int reqNum = 0;

    /**
     * 定間隔計測開始要求のリストです。
     */
    private RegIntMeasStartReqBO[] regIntMeasStartReqList;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasStartReqList() {
    }

    /**
     * <p>[概 要] 定間隔計測開始要求数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測開始要求数
     */
    public int getReqNum() {
        return reqNum;
    }

    /**
     * <p>[概 要] 定間隔計測開始要求のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  定間隔計測開始要求のリスト
     */
    public RegIntMeasStartReqBO[] getRegIntMeasStartReqList() {
        return regIntMeasStartReqList;
    }

    /**
     * <p>[概 要] 定間隔計測開始要求のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasStartReqList 定間隔計測開始要求
     */
    public void setRegIntMeasStartReqList(RegIntMeasStartReqBO[] newRegIntMeasStartReqList) {
        regIntMeasStartReqList = newRegIntMeasStartReqList;
        reqNum = newRegIntMeasStartReqList.length;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("reqNum = ");
        sb.append(reqNum);
        sb.append(", regIntMeasStartReqList = ");
        if (regIntMeasStartReqList != null) {
            sb.append("{");
            for (int i = 0; i < regIntMeasStartReqList.length; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(regIntMeasStartReqList[i]);
            }
            sb.append("}");
        } else {
            sb.append(regIntMeasStartReqList);
        }

        return sb.toString();

    }
}

/*
 * $Log: RegIntMeasStartReqList.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
