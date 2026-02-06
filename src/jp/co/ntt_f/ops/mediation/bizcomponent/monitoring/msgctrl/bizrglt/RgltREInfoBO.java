package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.bizrglt;

import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 業務規制の対象となる情報転送装置の情報を、センタ接続装置単位に保持します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
public final class RgltREInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RgltREInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このBOをコンテキストにマッピングするためのキーです。
     */
    public static final String RGLT_RE_KEY = "REGULATION_RE_INFO_BO_KEY";

    /**
     * センタ接続装置IDです。
     */
    private String centerDivId = null;

    /**
     * 発生・復旧フラグです。
     */
    private int hehuFlg = NullValueConstants.INT_NULL;

    /**
     * 警報日時識別です。
     */
    private int keihodtSbt = KeihoDtSbtFlgConstants.CHG_INFO;

    /**
     * 情報転送装置UAのリストです。
     */
    private short[] xferuaNoArray = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RgltREInfoBO() {
    }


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
     * <p>[概 要] 発生・復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧フラグ
     */
    public int getHehuFlg() {
        return hehuFlg;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHehuFlg 発生・復旧フラグ
     */
    public void setHehuFlg(int newHehuFlg) {
        hehuFlg = newHehuFlg;
    }

    /**
     * <p>[概 要] 警報日時識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別
     */
    public int getKeihodtSbt() {
        return keihodtSbt;
    }

    /**
     * <p>[概 要] 警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihodtSbt 警報日時識別
     */
    public void setKeihodtSbt(int newKeihodtSbt) {
        keihodtSbt = newKeihodtSbt;
    }

    /**
     * <p>[概 要] 情報転送装置UAのリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置UAのリスト
     */
    public short[] getXferuaNoArray() {
        return xferuaNoArray;
    }

    /**
     * <p>[概 要] 情報転送装置UAのリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferuaNoArray 情報転送装置UAのリスト
     */
    public void setXferuaNoArray(short[] newXferuaNoArray) {
        xferuaNoArray = newXferuaNoArray;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("RgltREInfoBO = [");
        sb.append("centerDivId = ");
        sb.append(centerDivId);
        sb.append(", hehuFlg = ");
        sb.append(hehuFlg);
        sb.append(", keihodtSbt = ");
        sb.append(keihodtSbt);
        sb.append(", xferuaNoArray = {");
        if (xferuaNoArray == null) {
            sb.append("null");
        } else {
            for (int i = 0; i < xferuaNoArray.length; i++) {
                if (i == 0) {
                    sb.append(xferuaNoArray[i]);
                } else {
                    sb.append(", ").append(xferuaNoArray[i]);
                }
            }
        }
        sb.append("}]");

        return sb.toString();
    }

}

/*
 * $Log: RgltREInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
