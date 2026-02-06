package jp.co.ntt_f.ops.operation.common.bizcomponent.util;

import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 電文送信処理用パラメータ格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class MessageSendBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MessageSendBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "MESSAGESENDBO_PARAM_KEY";

    /**
     * 実行機能IDです。
     */
    private String functionId = null;

    /**
     * 実行機能名（処理名）です。
     */
    private String functionName = null;

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * IPアドレスです。
     */
    private String ipAddress;

    /**
     * 送信電文です。
     */
    private AbstractNodeMessage message;

    /**
     * メッセージのプレースホルダに埋め込む値の配列です。(デフォルト：業務⇒通信)
     */
    private Object[] messageValues = new Object[] {"業務サーバ～通信サーバ"};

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
     * <p>[概 要] 実行機能名（処理名）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名（処理名）
     */
    public String getFunctionName() {
        return functionName;
    }

    /**
     * <p>[概 要] 実行機能名（処理名）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名（処理名）
     */
    public void setFunctionName(String functionName) {
        this.functionName = functionName;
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
     * <p>[概 要] メッセージのプレースホルダに埋め込む値の配列を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージのプレースホルダに埋め込む値の配列
     */
    public Object[] getMessageValues() {
        return messageValues;
    }
    /**
     * <p>[概 要] メッセージのプレースホルダに埋め込む値の配列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageValues メッセージのプレースホルダに埋め込む値の配列
     */
    public void setMessageValues(Object[] messageValues) {
        this.messageValues = messageValues;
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
        sb.append(", functionName = ");
        sb.append(functionName);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", message = ");
        sb.append(message.toString());
        sb.append(", messageValues = ");
        if (messageValues != null) {
            sb.append("{");
            for (int i = 0; i < messageValues.length; i++) {
                if (i == 0) {
                    sb.append(messageValues[i]);
                } else {
                    sb.append("," + messageValues[i]);
                }
            }
            sb.append("}");
        } else {
            sb.append("null");
        }

        return sb.toString();

    }
}

/*
 * $Log: MessageSendBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
