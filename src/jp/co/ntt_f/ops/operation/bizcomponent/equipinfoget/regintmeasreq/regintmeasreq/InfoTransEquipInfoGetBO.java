package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq;

import java.util.List;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class InfoTransEquipInfoGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InfoTransEquipInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 「ビル跨りなし」を表すビル跨り有無フラグです。
     */
    public static final int UMFLG_OFF = 0;

    /**
     * 「ビル跨りあり」を表すビル跨り有無フラグです。
     */
    public static final int UMFLG_ON = 1;

    /**
     * センタ接続装置IDです。
     */
    private String centerDivId;

    /**
     * 情報転送装置IDです。
     */
    private String xferId;

    /**
     * 情報転送装置UAです。
     */
    private int xferuaNo = NullValueConstants.INT_NULL;

    /**
     * ビル跨り有無フラグです。
     */
    private int umFlg = NullValueConstants.INT_NULL;

    /**
     * 現用フラグです。
     */
    private int genyouFlg = NullValueConstants.INT_NULL;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * 情報転送装置IDのリストです。
     */
    private List xferList;

    /**
     * <p>[概 要] センタ接続装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ID
     */
    public String getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] センタ接続装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ID
     */
    public void setCenterDivId(String newCenterDivId) {
        centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ID
     */
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ID
     */
     public void setXferId(String newXferId) {
        xferId = newXferId;
    }

    /**
     * <p>[概 要] 情報転送装置UAを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置UA
     */
    public int getXferuaNo() {
        return xferuaNo;
    }

    /**
     * <p>[概 要] 情報転送装置UAを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferuaNo 情報転送装置UA
     */
    public void setXferuaNo(int newXferuaNo) {
        xferuaNo = newXferuaNo;
    }

    /**
     * <p>[概 要] ビル跨り有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル跨り有無フラグ
     */
    public int getUmFlg() {
        return umFlg;
    }

    /**
     * <p>[概 要] ビル跨り有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUmFlg ビル跨り有無フラグ
     */
    public void setUmFlg(int newUmFlg) {
        umFlg = newUmFlg;
    }

    /**
     * <p>[概 要] 現用フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現用フラグ
     */
    public int getGenyouFlg() {
        return genyouFlg;
    }

    /**
     * <p>[概 要] 現用フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenyouFlg 現用フラグ
     */
    public void setGenyouFlg(int newGenyouFlg) {
        genyouFlg = newGenyouFlg;
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] 情報転送装置IDのリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置IDのリスト
     */
    public List getXferList() {
        return xferList;
    }

    /**
     * <p>[概 要] 情報転送装置IDのリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferList 情報転送装置IDのリスト
     */
    public void setXferList(List newXferList) {
        xferList = newXferList;
    }

    /**
     * <p>[概 要] 文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("centerDivId = ");
        sb.append(centerDivId);
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", xferuaNo = ");
        sb.append(xferuaNo);
        sb.append(", umFlg = ");
        sb.append(umFlg);
        sb.append(", genyouFlg = ");
        sb.append(genyouFlg);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", xferList = ");
        if (xferList != null) {
            sb.append("{");
            for (int i = 0; i < xferList.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(xferList.get(i));
            }
            sb.append("}");
        } else {
            sb.append(xferList);
        }

        return sb.toString();
    }
}

/*
 * $Log: InfoTransEquipInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
