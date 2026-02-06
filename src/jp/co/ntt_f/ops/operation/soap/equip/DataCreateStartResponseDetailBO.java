/**
 * Generated from schema type t=DataCreateStartResponseDetailBO@java:jp.co.ntt_f.ops.operation.soap.equip
 */
package jp.co.ntt_f.ops.operation.soap.equip;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成開始要求のSOAPの応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 各フィールドの setter 及び getter は必ず必要です。<br>
 *           wscldのAntタスクで自動生成後に修正。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] CWIII-0225 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 原口 雅則
 * @author 2017/10/21 土屋 裕児 CWIII-0225 対応
 */
public class DataCreateStartResponseDetailBO implements java.io.Serializable, IBusinessObject {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    private java.lang.String dataDistingCd;

    public java.lang.String getDataDistingCd() {
        return this.dataDistingCd;
    }

    public void setDataDistingCd(java.lang.String dataDistingCd) {
        this.dataDistingCd = dataDistingCd;
    }

    private java.lang.String dataTargetId;

    public java.lang.String getDataTargetId() {
        return this.dataTargetId;
    }

    public void setDataTargetId(java.lang.String dataTargetId) {
        this.dataTargetId = dataTargetId;
    }

    private java.lang.String targetIdState;

    public java.lang.String getTargetIdState() {
        return this.targetIdState;
    }

    public void setTargetIdState(java.lang.String targetIdState) {
        this.targetIdState = targetIdState;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("dataDistingCd = ").append(dataDistingCd);
        sb.append(", dataTargetId = ").append(dataTargetId);
        sb.append(", targetIdState = ").append(targetIdState);
        return sb.toString();
    }

}

/*
 * $Log$
 */

