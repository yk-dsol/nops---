package jp.co.ntt_f.ops.base.util.log;

import java.io.PrintWriter;
import java.io.StringWriter;

import jp.co.nttcom.parts.io.MessageHandler;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;

/**
 * <p>[概 要] 商用環境でのログ出力をサポートするヘルパークラスの骨格実装です。</p>
 * <p>[詳 細] ログメッセージを構成する個々のフィールドと、ログ出力処理の
 *            骨格実装を提供します。
 * <p>[備 考] このクラスの実装は AdhocConfigMap と MessageHandler に
 *            依存しています。このため、このクラスが最初に参照される
 *            時点で上記クラスの初期処理が正常終了している必要がある
 *            点に注意して下さい。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0032FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/08/07 重井 真 CWK2-0032FC2 メッセージ種別変更対応
 */
public abstract class AbstractLogHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractLogHelper.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログメッセージを構成する個々のフィールドの区切り文字です。
     */
    protected static final String COLUMN_SEPARATOR = "|";

    /**
     * MessageHandler のインスタンスです。
     */
    protected static final MessageHandler MH = MessageHandler.getInstance(
        AdhocConfigMap.get(AdhocConfigMapKeys.MESSAGE_TEMPLATE));

    /**
     * ホスト名です。
     */
    protected static final String LOCAL_HOST_NAME
        = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_NAME);

    /**
     * ホストアドレスです。
     */
    protected static final String LOCAL_HOST_ADDRESS
        = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);

    /**
     * 文字列バッファのサイズです。
     */
    protected static final int BUFFER_SIZE = 1024;

    /**
     * ログレベルです。MessageHandler に定義されているログレベルを設定します。
     */
    protected int logLevel;

    /**
     * メッセージ ID です。
     */
    protected String messageId;

    /**
     * メッセージのプレースホルダに埋め込む値の配列です。
     */
    protected Object[] messageValues;

    /**
     * ログ種類です。
     */
    protected String logType;

    /**
     * 実行機能名です。
     */
    protected String executorName;

    /**
     * ユーザ ID です。
     */
    protected String userId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractLogHelper() {
    }

    /**
     * <p>[概 要] 実行機能名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 実行機能とはログ出力を行う機能のことです。</p>
     * @param newExecutorName 実行機能名
     */
    public void setExecutorName(String newExecutorName) {
        executorName = newExecutorName;
    }

    /**
     * <p>[概 要] ユーザ ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザ ID
     */
    public void setUserId(String newUserId) {
        userId = newUserId;
    }

    /**
     * <p>[概 要] メッセージ ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageId メッセージ ID
     */
    public void setMessageId(String newMessageId) {
        messageId = newMessageId;
    }

    /**
     * <p>[概 要] メッセージのプレースホルダに埋め込む値の配列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 配列の防御的コピーは行いません。</p>
     * @param newMessageValues メッセージのプレースホルダに埋め込む値の配列
     */
    public void setMessageValues(Object[] newMessageValues) {
        messageValues = newMessageValues;
    }

    /**
     * <p>[概 要] ログメッセージを出力します。</p>
     * <p>[詳 細] オブジェクトのフィールドに設定されている内容から
     *            ログメッセージを編集し、編集した結果を出力します。</p>
     * <p>[備 考] ログの出力先は MessageHandler.FILE とします。
     *            このため、MessageHandler を設定する際には MessageHandler.FILE に
     *            ついての設定漏れがないよう注意して下さい。</p>
     */
    public void writeLog() {

        if (MH == null) {
            System.out.println(
                "[FATAL] MessageHandler had not been initialized correctly ("
                + this.getClass().getName() + ")"
            );
            return;
        }

        if (!MH.isLoggable(logLevel, MessageHandler.FILE)) {
            return;
        }

        MH.handleMessage(
            this.getClass(), logLevel, MessageHandler.FILE, toLogMessage());

    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] オブジェクトの文字列表現はログメッセージと同様とします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {
        return toLogMessage();
    }

    /**
     * <p>[概 要] ログメッセージを返します。</p>
     * <p>[詳 細] オブジェクトのフィールドに設定されている内容から
     *            ログメッセージを編集し、編集した結果を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ログメッセージ
     */
    protected String toLogMessage() {

        String message = formatMessage();

        StringBuffer sb = new StringBuffer(BUFFER_SIZE);

        sb.append(LOCAL_HOST_NAME);
        sb.append(COLUMN_SEPARATOR);
        sb.append(LOCAL_HOST_ADDRESS);
        sb.append(COLUMN_SEPARATOR);
        sb.append(message);
        sb.append(COLUMN_SEPARATOR);
        sb.append(messageId);
        sb.append(COLUMN_SEPARATOR);
        sb.append(logType);
        sb.append(COLUMN_SEPARATOR);
        sb.append(executorName);
        sb.append(COLUMN_SEPARATOR);
        sb.append(userId);
        sb.append(COLUMN_SEPARATOR);

        return new String(sb);

    }

    /**
     * <p>[概 要] メッセージ ID に対応するメッセージを返します。</p>
     * <p>[詳 細] メッセージ ID とプレースホルダに埋め込む値から
     *            メッセージを編集し、編集した結果を返します。</p>
     * <p>[備 考] 編集そのものは MessageHandler で行います。</p>
     * @return メッセージ ID に対応するメッセージ
     */
    protected final String formatMessage() {

        String message = null;

        if (messageId != null) {
            message = MH.format(messageId, messageValues);
        }

        if (message == null) {
            message = "<No such message-id>";
        }

        return message;

    }

    /**
     * <p>[概 要] 例外のスタックトレースを文字列に展開します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 処理対象となる例外
     * @return スタックトレースを文字列に展開した結果
     * @throws IllegalArgumentException e が null の場合
     */
    protected final String expandException(Throwable e) {

        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);

        e.printStackTrace(pw);
        String s = sw.toString();

        pw.close();

        return s;

    }

    /**
     * <p>[概 要] ログレベルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0032FC2 対応により追加。</p>
     * @param newLogLevel ログレベル
     */
    final void setLogLevel(int newLogLevel) {
        logLevel = newLogLevel;
    }

    /**
     * <p>[概 要] ログ種類を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0032FC2 対応により追加。</p>
     * @param newLogType ログ種類
     */
    final void setLogType(String newLogType) {
        logType = newLogType;
    }

}

/*
 * $Log: AbstractLogHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
