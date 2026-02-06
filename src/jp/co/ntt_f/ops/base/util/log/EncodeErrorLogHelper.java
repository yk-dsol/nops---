package jp.co.ntt_f.ops.base.util.log;

import jp.co.nttcom.parts.io.MessageHandler;

/**
 * <p>[概 要] 電文異常ログを出力するためのヘルパークラスです。</p>
 * <p>[詳 細] オブジェクトのフィールドに設定された内容から電文異常ログを
 *            出力します。このクラスの利用者は以下のフィールドに値を設定後、
 *            writeLog メソッドを実行して下さい。</p>
 * <ul>
 * <li>実行機能 ID</li>
 * <li>ユーザ ID</li>
 * <li>メッセージ ID</li>
 * <li>メッセージのプレースホルダに埋め込む値（任意）</li>
 * <li>電文異常ログの出力原因となった例外</li>
 * <li>電文異常ログの出力原因となった電文のダンプ</li>
 * </ul>
 * <p>[備 考] このヘルパークラスは、電文オブジェクトはバイト配列へエンコードする際に
 *            発生した例外をロギングするために使用されます。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public class EncodeErrorLogHelper extends AbstractLogHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EncodeErrorLogHelper.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 電文異常ログの出力原因となった例外です。
     */
    protected Exception exception;

    /**
     * 電文異常ログの出力原因となった電文のトレース内容です。
     */
    protected String messageTrace;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EncodeErrorLogHelper() {
        super();
        logLevel = MessageHandler.ERROR;
        logType = LogType.ERROR;
    }

    /**
     * <p>[概 要] 電文異常ログの出力原因となった例外を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newException 電文異常ログの出力原因となった例外
     */
    public void setException(Exception newException) {
        exception = newException;
    }

    /**
     * <p>[概 要] 電文異常ログの出力原因となった電文のトレース内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageTrace 電文異常ログの出力原因となった電文のトレース内容
     */
    public void setMessageTrace(String newMessageTrace) {
        messageTrace = newMessageTrace;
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

        boolean specifiedException = (exception != null);
        boolean specifiedMessageTrace
            = ((messageTrace != null) && (messageTrace.length() > 0));

        if (!specifiedException && !specifiedMessageTrace) {
            return message;
        }

        String lf = System.getProperty("line.separator");

        StringBuffer sb = new StringBuffer(BUFFER_SIZE);
        sb.append(message);

        if (specifiedMessageTrace) {
            sb.append(lf);
            sb.append("========== Message Trace Start ==========");
            sb.append(lf);
            sb.append(messageTrace);
            sb.append(lf);
            sb.append("========== Message Trace End   ==========");
            sb.append(lf);
        }

        if (specifiedException) {
            if (!specifiedMessageTrace) {
                sb.append(lf);
            }
            sb.append(expandException(exception));
        }

        return new String(sb);

    }

}

/*
 * $Log: EncodeErrorLogHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
