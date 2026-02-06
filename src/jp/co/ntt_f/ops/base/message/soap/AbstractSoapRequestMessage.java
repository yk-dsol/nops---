/**
 * Generated from schema type t=AbstractSoapRequestMessage@java:jp.co.ntt_f.ops.base.message.soap
 */
package jp.co.ntt_f.ops.base.message.soap;

//CWK2-0039SP 追加行
import jp.co.ntt_f.ops.base.util.log.ILogTraceKeyGetter;

/**
* <p>[概 要] Soapの依頼電文抽象クラスです。</p>
* <p>[詳 細] Soapの各依頼電文の親クラスとなります。</p>
* <p>[備 考] wscldのAntタスクで自動生成後に修正。</p>
* <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
*            使用するためには外部での同期が必要になります。</p>
* <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
* <p>[履 歴] CWK2-0039SP 対応。<br>
*           CWIII-0225 対応。</p>
* <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
* <p>$Revision$</p>
* @author 上田 友彦
* @author 2006/03/28 重井 真 CWK2-0039SP ログ改善
* @author 2017/10/21 土屋 裕児 CWIII-0225 対応
*/
//CWK2-0039SP 修正行
//public abstract class AbstractSoapRequestMessage implements ISoapMessage {
public class AbstractSoapRequestMessage implements java.io.Serializable, ISoapMessage, ILogTraceKeyGetter  {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";
    
    /**
     * セッション ID の長さです。
     */
    private static final int LENGTH_SESSION_ID = 12;
    
    /**
     * 画面 ID の長さです。
     */
    private static final int LENGTH_FRAME_ID = 13;

    private java.lang.String busyoNm;

    public java.lang.String getBusyoNm() {
        return this.busyoNm;
    }

    public void setBusyoNm(java.lang.String busyoNm) {
        this.busyoNm = busyoNm;
    }

    private java.lang.String companyNm;

    public java.lang.String getCompanyNm() {
        return this.companyNm;
    }

    public void setCompanyNm(java.lang.String companyNm) {
        this.companyNm = companyNm;
    }

    private java.lang.String ipAddress;

    public java.lang.String getIpAddress() {
        return this.ipAddress;
    }
    
    //CWK2-0039SP 追加開始
    /**
     * ログトレースキーです。
     */
    private String logTraceKey = null;
    //CWK2-0039SP 追加終了

    /**
     * <p>[概 要] IPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress IPアドレス
     */
    public void setIpAddress(java.lang.String ipAddress) {
        //CWIII-0225 修正行
        this.ipAddress = ipAddress;
        //CWK2-0039SP 追加開始
        StringBuffer sb = new StringBuffer();
        sb.append("ES-");
        //CWIII-0225 修正行
        sb.append(ipAddress);
        sb.append('-');
        sb.append(System.currentTimeMillis());
        logTraceKey = new String(sb);
        //CWK2-0039SP 追加終了
    }

    private java.lang.String opcSbtCd;

    public java.lang.String getOpcSbtCd() {
        return this.opcSbtCd;
    }

    public void setOpcSbtCd(java.lang.String opcSbtCd) {
        this.opcSbtCd = opcSbtCd;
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

    private java.lang.String userName;

    public java.lang.String getUserName() {
        return this.userName;
    }

    public void setUserName(java.lang.String userName) {
        this.userName = userName;
    }

    /**
     * <p>[概 要] セッション ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] セッション ID を取得できない場合は null を返します。</p>
     * @return セッション ID
     */
    public String getSessionId() {

        if (sessIdFrameId == null) {
            return null;
        }

        int length = sessIdFrameId.length();

        if (length == 0) {
            return null;
        } else if (length > LENGTH_SESSION_ID) {
            length = LENGTH_SESSION_ID;
        }

        return sessIdFrameId.substring(0, length);

    }

    /**
     * <p>[概 要] 画面 ID を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面 ID を取得できない場合は null を返します。</p>
     * @return 画面 ID
     */
    public String getFrameId() {

        if (sessIdFrameId == null) {
            return null;
        }

        int offset = sessIdFrameId.length() - LENGTH_FRAME_ID;

        if (offset < 0) {
            return null;
        }

        return sessIdFrameId.substring(offset);

    }

    /**
     * <p>[概 要] ログトレースキーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @return ログトレースキー
     */
    public String getLogTraceKey() {
        return logTraceKey;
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
        //CWK2-0039SP 修正開始
        //sb.append("ipAddress = ");
        sb.append("logTraceKey = ");
        sb.append(logTraceKey);
        sb.append(", ipAddress = ");
        //CWK2-0039SP 修正終了
        sb.append(ipAddress);
        sb.append(", sessIdFrameId = ");
        sb.append(sessIdFrameId);
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", userName = ");
        sb.append(userName);
        sb.append(", companyNm = ");
        sb.append(companyNm);
        sb.append(", busyoNm = ");
        sb.append(busyoNm);

        return sb.toString();
    }

}


/*
 * $Log$
 */