package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.xferpos;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置状態更新情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
public final class XferPosUpdateInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: XferPosUpdateInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * MURE通信状態判定CDです。
     */
    private int mureTushinCd = NullValueConstants.INT_NULL;

    /**
     * RE通信状態判定CDです。
     */
    private int reTushinCd = NullValueConstants.INT_NULL;

    /**
     * センタ接続装置IDです。
     */
    private String centerDivId;

    /**
     * 情報転送装置UAです。
     */
    private int xferuaNo = NullValueConstants.INT_NULL;

    /**
     * MURE通信状態条件です。
     */
    private int mureTushinCondition = NullValueConstants.INT_NULL;

    /**
     * RE通信状態条件です。
     */
    private int reTushinCondition = NullValueConstants.INT_NULL;

    /**
     * 機能IDです。
     */
    private String functionId;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public XferPosUpdateInfoBO() {
    }


    /**
     * <p>[概 要] MURE通信状態判定CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MURE通信状態判定CD
     */
    public int getMureTushinCd() {
        return mureTushinCd;
    }

    /**
     * <p>[概 要] MURE通信状態判定CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMureTushinCd MURE通信状態判定CD
     */
    public void setMureTushinCd(int newMureTushinCd) {
        mureTushinCd = newMureTushinCd;
    }

    /**
     * <p>[概 要] RE通信状態判定CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE通信状態判定CD
     */
    public int getReTushinCd() {
        return reTushinCd;
    }

    /**
     * <p>[概 要] RE通信状態判定CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReTushinCd RE通信状態判定CD
     */
    public void setReTushinCd(int newReTushinCd) {
        reTushinCd = newReTushinCd;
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
     * <p>[概 要] MURE通信状態条件を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MURE通信状態条件
     */
    public int getMureTushinCondition() {
        return mureTushinCondition;
    }

    /**
     * <p>[概 要] MURE通信状態条件を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMureTushinCondition MURE通信状態条件
     */
    public void setMureTushinCondition(int newMureTushinCondition) {
        mureTushinCondition = newMureTushinCondition;
    }

    /**
     * <p>[概 要] 機能IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能ID
     */
    public String getFunctionId() {
        return functionId;
    }

    /**
     * <p>[概 要] 機能IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionId 機能ID
     */
    public void setFunctionId(String newFunctionId) {
        functionId = newFunctionId;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("XferPosUpdateInfoBO = [");
        sb.append("mureTushinCd = ");
        sb.append(mureTushinCd);
        sb.append(", reTushinCd = ");
        sb.append(reTushinCd);
        sb.append(", centerDivId = ");
        sb.append(centerDivId);
        sb.append(", xferuaNo = ");
        sb.append(xferuaNo);
        sb.append(", functionId = ");
        sb.append(functionId);
        sb.append("]");

        return new String(sb);
    }

}

/*
 * $Log: XferPosUpdateInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
