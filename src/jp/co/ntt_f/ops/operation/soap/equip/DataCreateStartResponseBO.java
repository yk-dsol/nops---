/**
 * Generated from schema type t=DataCreateStartResponseBO@java:jp.co.ntt_f.ops.operation.soap.equip
 */
package jp.co.ntt_f.ops.operation.soap.equip;

/**
 * <p>[概 要] データ作成開始要求のSOAPの応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] wscldのAntタスクで自動生成後に修正。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] CWIII-0225 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 松村 康右
 * @author 2017/10/21 土屋 裕児 CWIII-0225 対応
 */
public class DataCreateStartResponseBO extends jp.co.ntt_f.ops.base.message.soap.AbstractSoapResponseMessage {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    private jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartResponseDetailBO[] detailBO;

    public jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartResponseDetailBO[] getDetailBO() {
        return this.detailBO;
    }

    public void setDetailBO(jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartResponseDetailBO[] detailBO) {
        this.detailBO = detailBO;
    }

    private java.lang.String repeatCount;

    public java.lang.String getRepeatCount() {
        return this.repeatCount;
    }

    public void setRepeatCount(java.lang.String repeatCount) {
        this.repeatCount = repeatCount;
    }

    private java.lang.String requestId;

    public java.lang.String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(java.lang.String requestId) {
        this.requestId = requestId;
    }

    private java.lang.String returnCd;

    public java.lang.String getReturnCd() {
        return this.returnCd;
    }

    public void setReturnCd(java.lang.String returnCd) {
        this.returnCd = returnCd;
    }
  
    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", returnCd = ").append(returnCd);
        sb.append(", requestId = ").append(requestId);
        sb.append(", repeatCount = ").append(repeatCount);
        //CWIII-0225 修正開始
        //if (dbo != null) {
        //    sb.append(dbo.toString());
        if (detailBO != null) {
            sb.append(detailBO.toString());
        //CWIII-0225 修正終了
        }

        return sb.toString();
    }

}

/*
 * $Log$
 */
