/**
 * Generated from schema type t=DataCreateStateResponseBO@java:jp.co.ntt_f.ops.operation.soap.equip
 */
package jp.co.ntt_f.ops.operation.soap.equip;

/**
 * <p>[概 要] データ反映処理状態取得のSOAPの応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] wscldのAntタスクで自動生成後に修正。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] CWIII-0225 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 唐 智明
 * @author 2017/10/21 土屋 裕児 CWIII-0225 対応
 */
public class DataCreateStateResponseBO extends jp.co.ntt_f.ops.base.message.soap.AbstractSoapResponseMessage {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 正常を表します。
     */
    public static final String NORMAL = "0";

    /**
     * 異常を表します。
     */
    public static final String ABNORMAL = "1";

    private jp.co.ntt_f.ops.operation.soap.equip.DataCreateStateResponseDetailBO[] detailBO;

    public jp.co.ntt_f.ops.operation.soap.equip.DataCreateStateResponseDetailBO[] getDetailBO() {
        return this.detailBO;
    }

    public void setDetailBO(jp.co.ntt_f.ops.operation.soap.equip.DataCreateStateResponseDetailBO[] detailBO) {
        this.detailBO = detailBO;
    }

    private java.lang.String repeatCount;

    public java.lang.String getRepeatCount() {
        return this.repeatCount;
    }

    public void setRepeatCount(java.lang.String repeatCount) {
        this.repeatCount = repeatCount;
    }

    /**
     * ステータスフィールドです。
     */
    private java.lang.String returnCd = "0";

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
        sb.append(", repeatCount = ").append(repeatCount);

        return sb.toString();
    }

}

/*
 * $Log$
 */