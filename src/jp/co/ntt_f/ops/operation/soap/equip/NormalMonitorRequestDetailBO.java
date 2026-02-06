/**
 * Generated from schema type t=NormalMonitorRequestDetailBO@java:jp.co.ntt_f.ops.operation.soap.equip
 */
package jp.co.ntt_f.ops.operation.soap.equip;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 通常監視依頼要求の依頼電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] wscldのAntタスクで自動生成後に修正。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] CWIII-0225 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 胡 震鈺
 * @author 2017/10/21 土屋 裕児 CWIII-0225 対応
 */
public class NormalMonitorRequestDetailBO implements java.io.Serializable, IBusinessObject {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    private java.lang.String dataCreateId;

    public java.lang.String getDataCreateId() {
        return this.dataCreateId;
    }

    public void setDataCreateId(java.lang.String dataCreateId) {
        this.dataCreateId = dataCreateId;
    }

  /**
   * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
   * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 文字列
   */
   public String toString() {
       StringBuffer sb = new StringBuffer();
       sb.append("dataCreateId = ").append(dataCreateId);
       return sb.toString();
   }

}
/*
 * $Log$
 */