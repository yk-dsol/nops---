package jp.co.ntt_f.ops.base.util.log;

import jp.co.nttcom.parts.io.MessageHandler;

/**
 * <p>[概 要] 処理異常ログを出力するためのヘルパークラスです。</p>
 * <p>[詳 細] オブジェクトのフィールドに設定された内容から処理異常ログを
 *            出力します。このクラスの利用者は以下のフィールドに値を設定後、
 *            writeLog メソッドを実行して下さい。</p>
 * <ul>
 * <li>実行機能名</li>
 * <li>ユーザ ID</li>
 * <li>メッセージ ID</li>
 * <li>メッセージのプレースホルダに埋め込む値（任意）</li>
 * <li>処理異常ログの出力原因となった例外（任意）</li>
 * </ul>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public class ErrorLogHelper extends AbstractLogHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ErrorLogHelper.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理異常ログの出力原因となった例外です。
     */
    protected Throwable exception;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ErrorLogHelper() {
        super();
        logLevel = MessageHandler.ERROR;
        logType = LogType.ERROR;
    }

    /**
     * <p>[概 要] 処理異常ログの出力原因となった例外を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newException 処理異常ログの出力原因となった例外
     */
    public void setException(Throwable newException) {
        exception = newException;
    }

    /**
     * <p>[概 要] ログメッセージを返します。</p>
     * <p>[詳 細] オブジェクトのフィールドに設定されている内容から
     *            ログメッセージを編集し、編集した結果を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ログメッセージ
     */
    protected String toLogMessage() {

        String message = super.toLogMessage();

        if (exception == null) {
            return message;
        }

        StringBuffer sb = new StringBuffer(BUFFER_SIZE);
        sb.append(message);
        sb.append(System.getProperty("line.separator"));
        sb.append(expandException(exception));

        return new String(sb);

    }

}

/*
 * $Log: ErrorLogHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
