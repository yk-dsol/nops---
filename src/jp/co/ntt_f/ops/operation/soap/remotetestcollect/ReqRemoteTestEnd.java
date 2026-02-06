/**
 * Generated from schema type t=ReqRemoteTestEnd@java:jp.co.ntt_f.ops.operation.soap.remotetestcollect
 */
package jp.co.ntt_f.ops.operation.soap.remotetestcollect;

/**
 * <p>[概 要] 遠隔試験終了要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] wscldのAntタスクで自動生成後に修正。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] CWIII-0225 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 藤本 薫
 * @author 2017/10/21 土屋 裕児 CWIII-0225 対応
 */
public class ReqRemoteTestEnd extends jp.co.ntt_f.ops.base.message.soap.AbstractSoapRequestMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    private java.lang.String ensknId;

    public java.lang.String getEnsknId() {
        return this.ensknId;
    }

    public void setEnsknId(java.lang.String ensknId) {
        this.ensknId = ensknId;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", ensknId = ").append(ensknId);

        return sb.toString();
    }

}

/*
 * $Log$
 */
