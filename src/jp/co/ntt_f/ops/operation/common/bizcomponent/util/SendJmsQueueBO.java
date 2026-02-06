package jp.co.ntt_f.ops.operation.common.bizcomponent.util;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 共通JMSQueueメッセージ送信処理用パラメータ格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
public final class SendJmsQueueBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SendJmsQueueBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "SENDJMSQUEUEBO_PARAM_KEY";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "共通ＪＭＳメッセージ送信処理";

    /**
     * 実行機能IDです。
     */
    private String functionId = null;

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * Jmsメッセージです。
     */
    private AbstractCsMessage message;

    /**
     * コネクションファクトリ名です。
     */
    private String connectionFactory;

    /**
     * JMS キュー名です。
     */
    private String queueName;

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
     * <p>[概 要] Jmsメッセージを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessage Jmsメッセージ
     */
    public void setMessage(AbstractCsMessage newMessage) {
        this.message = newMessage;
    }

    /**
     * <p>[概 要] Jmsメッセージを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Jmsメッセージ
     */
    public AbstractCsMessage getMessage() {
        return message;
    }

    /**
     * <p>[概 要] コネクションファクトリ名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConnectionFactory コネクションファクトリ名
     */
    public void setConnectionFactory(String newConnectionFactory) {
        this.connectionFactory = newConnectionFactory;
    }

    /**
     * <p>[概 要] コネクションファクトリ名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コネクションファクトリ名
     */
    public String getConnectionFactory() {
        return connectionFactory;
    }

    /**
     * <p>[概 要] JMS キュー名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newQueueName コネクションファクトリ名
     */
    public void setQueueName(String newQueueName) {
        this.queueName = newQueueName;
    }

    /**
     * <p>[概 要] JMS キュー名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return JMS キュー名
     */
    public String getQueueName() {
        return queueName;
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
        sb.append(", connectionFactory = ");
        sb.append(connectionFactory);
        sb.append(", queueName = ");
        sb.append(queueName);
        return sb.toString();
    }
}

/*
 * $Log: SendJmsQueueBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */