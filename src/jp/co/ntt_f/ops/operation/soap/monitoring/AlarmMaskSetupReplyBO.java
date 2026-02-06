/**
 * Generated from schema type t=AlarmMaskSetupReplyBO@java:jp.co.ntt_f.ops.operation.soap.monitoring
 */
package jp.co.ntt_f.ops.operation.soap.monitoring;

/**
 * <p>[概 要] Soapの応答電文抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] wscldのAntタスクで自動生成後に修正。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] CWIII-0225 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 鈴木 貞祥
 * @author 2017/10/21 土屋 裕児 CWIII-0225 対応
 */
public class AlarmMaskSetupReplyBO extends jp.co.ntt_f.ops.base.message.soap.AbstractSoapResponseMessage {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * コンテキストにマッピングする際のキーです
     */
    public static final String MESSAGE_KEY = "AlarmMaskSetupReplyBO";

    private java.lang.String ipAddress;

    public java.lang.String getIpAddress() {
        return this.ipAddress;
    }

    public void setIpAddress(java.lang.String ipAddress) {
        this.ipAddress = ipAddress;
    }

    private java.lang.String procResult;

    public java.lang.String getProcResult() {
        return this.procResult;
    }

    public void setProcResult(java.lang.String procResult) {
        this.procResult = procResult;
    }

    private java.lang.String sessIdFrameId;

    public java.lang.String getSessIdFrameId() {
        return this.sessIdFrameId;
    }

    public void setSessIdFrameId(java.lang.String sessIdFrameId) {
        this.sessIdFrameId = sessIdFrameId;
    }

    private java.lang.String userId;

    public java.lang.String getUserId() {
        return this.userId;
    }

    public void setUserId(java.lang.String userId) {
        this.userId = userId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(1024);

        // 共通項目系ダンプ
        sb.append("ipAddress = ");
        sb.append(ipAddress);
        sb.append(", sessIdFrameId = ");
        sb.append(sessIdFrameId);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", procResult = ");
        sb.append(procResult);

        return sb.toString();
    }

}

/*
 * $Log$
 */

