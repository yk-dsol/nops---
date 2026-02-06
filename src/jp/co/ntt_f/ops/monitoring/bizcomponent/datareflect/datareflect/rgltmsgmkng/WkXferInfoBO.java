package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.rgltmsgmkng;

import java.util.List;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/28 CWK2-0048 MA 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

public class WkXferInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WkXferInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "WKXFERINFOBO_PARAM_KEY";

    /**
     * 情報転送装置情報リストです。
     */
    private List wkXferInfoList;

    /**
     * <p>[概 要] 情報転送装置情報リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置情報リスト
     */
    public List getWkXferInfoList() {
        return wkXferInfoList;
    }

    /**
     * <p>[概 要] 情報転送装置情報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newWkXferInfoList 情報転送装置情報リスト
     */
    public void setWkXferInfoList(List newWkXferInfoList) {
        wkXferInfoList = newWkXferInfoList;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        if (wkXferInfoList == null) {
            return "null";
        }

        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < wkXferInfoList.size(); i++) {

            if (i != 0) {
                sb.append(", ");
            }
            sb.append("[").append(i).append("] = {");
            String[] wkXferInfo = (String[])wkXferInfoList.get(i);
            sb.append("centerDivIdArr = ").append(wkXferInfo[0]);
            sb.append(", xferIdArr = ").append(wkXferInfo[1]);
            sb.append("}");
        }

        return sb.toString();
    }
}

/*
 * $Log: WkXferInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
