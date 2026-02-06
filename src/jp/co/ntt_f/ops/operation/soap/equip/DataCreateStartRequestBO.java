/**
 * Generated from schema type t=DataCreateStartRequestBO@java:jp.co.ntt_f.ops.operation.soap.equip
 */
package jp.co.ntt_f.ops.operation.soap.equip;

/**
 * <p>[概 要] データ作成開始要求のSOAPの依頼電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] wscldのAntタスクで自動生成後に修正。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] CWIII-0225 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 松村 康右
 * @author 2017/10/21 土屋 裕児 CWIII-0225 対応
 */
public class DataCreateStartRequestBO extends jp.co.ntt_f.ops.base.message.soap.AbstractSoapRequestMessage {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    private java.lang.String compulsionMode;

    public java.lang.String getCompulsionMode() {
        return this.compulsionMode;
    }

    public void setCompulsionMode(java.lang.String compulsionMode) {
        this.compulsionMode = compulsionMode;
    }

    private jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartRequestDetailBO[] detailBO;

    public jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartRequestDetailBO[] getDetailBO() {
        return this.detailBO;
    }

    public void setDetailBO(jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartRequestDetailBO[] detailBO) {
        this.detailBO = detailBO;
    }

    private java.lang.String repeatCount;

    public java.lang.String getRepeatCount() {
        return this.repeatCount;
    }

    public void setRepeatCount(java.lang.String repeatCount) {
        this.repeatCount = repeatCount;
    }

    private java.lang.String schema;

    public java.lang.String getSchema() {
        return this.schema;
    }

    public void setSchema(java.lang.String schema) {
        this.schema = schema;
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
        sb.append(", repeatCount = ").append(repeatCount);
        sb.append(", schema = ").append(schema);
        sb.append(", compulsionMode = ").append(compulsionMode);
        //CWIII-0225 修正開始
        //if (dbo != null) {
        //    sb.append(dbo.toString());
        if (detailBO != null) {
        //CWIII-0225 修正終了
            sb.append(detailBO.toString());
        }
        return sb.toString();
    }

}

/*
 * $Log$
 */
