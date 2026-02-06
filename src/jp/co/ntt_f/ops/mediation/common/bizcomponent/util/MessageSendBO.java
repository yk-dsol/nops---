package jp.co.ntt_f.ops.mediation.common.bizcomponent.util;

import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 電文送信処理用パラメータ格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/21 CWK2-0109 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 * @author 2006/09/21 野崎 啓史 CWK2-0109 FC2 故障対応
 */
public final class MessageSendBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MessageSendBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "MESSAGESENDBO_PARAM_KEY";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "電文送信処理";

    /**
     * 実行機能IDです。
     */
    private String functionId = null;

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * 送信電文です。
     */
    private AbstractNodeMessage message;

    /**
     * IPアドレスです。
     */
    private String ipAddress;

    /**
     * メッセージ名です。
     */
    // CWK2-0109FC2 修正行
    //private String[] messageValues = new String[] {"業務サーバ～通信サーバ"};
    private String[] messageValues = new String[] {"通信サーバ～業務サーバ"};

    /**
     * <p>[概 要] メッセージ名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージ名
     */
    public String[] getMessageValues() {
        return messageValues;
    }

    /**
     * <p>[概 要] メッセージ名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageValues メッセージ名
     */
    public void setMessageValues(String[] newMessageValues) {
        this.messageValues = newMessageValues;
    }

    /**
     * <p>[概 要] ユーザIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public void setUserId(String newUserId) {
        this.userId = newUserId;
    }

    /**
     * <p>[概 要] IPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress IPアドレス
     */
    public void setIpAddress(String newIpAddress) {
        this.ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] IPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] 送信電文を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessage 送信電文
     */
    public void setMessage(AbstractNodeMessage newMessage) {
        this.message = newMessage;
    }

    /**
     * <p>[概 要] 送信電文を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信電文
     */
    public AbstractNodeMessage getMessage() {
        return message;
    }

    /**
     * <p>[概 要] 実行機能名（処理名）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名（処理名）
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] 実行機能IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能ID
     */
    public String getFunctionId() {
        return functionId;
    }

    /**
     * <p>[概 要] 実行機能IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionId 実行機能ID
     */
    public void setFunctionId(String newFunctionId) {
        this.functionId = newFunctionId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("functionId = ");
        sb.append(functionId);
        sb.append(", FUNCTION_NAME = ");
        sb.append(FUNCTION_NAME);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", message = ");
        sb.append(message);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        return sb.toString();
    }
}

/*
 * $Log: MessageSendBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */