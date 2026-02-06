package jp.co.ntt_f.ops.base.util.log;

import jp.co.nttcom.parts.io.MessageHandler;

import jp.co.ntt_f.ops.base.message.eis.util.DecodeUtil;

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
 * <li>電文異常ログの出力原因となった電文</li>
 * </ul>
 * <p>[備 考] このヘルパークラスは、電文の内容を格納したバイト配列をデコードする際に
 *            発生した例外をロギングするために使用されます。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public class DecodeErrorLogHelper extends AbstractLogHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DecodeErrorLogHelper.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 電文異常ログの出力原因となった例外です。
     */
    protected Exception exception;

    /**
     * 電文異常ログの出力原因となった電文です。
     */
    protected byte[] byteMessage;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DecodeErrorLogHelper() {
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
     * <p>[概 要] 電文異常ログの出力原因となった電文を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 配列の防御的コピーは行いません。</p>
     * @param newByteMessage 電文異常ログの出力原因となった電文
     */
    public void setByteMessage(byte[] newByteMessage) {
        byteMessage = newByteMessage;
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
        boolean specifiedByteMessage
            = ((byteMessage != null) && (byteMessage.length > 0));

        if (!specifiedException && !specifiedByteMessage) {
            return message;
        }

        String lf = System.getProperty("line.separator");

        StringBuffer sb = new StringBuffer(BUFFER_SIZE);
        sb.append(message);

        if (specifiedByteMessage) {
            sb.append(lf);
            sb.append("========== Message Hex Dump Start ==========");
            sb.append(lf);
            sb.append(DecodeUtil.byteArrayToHexDump(byteMessage));
            sb.append(lf);
            sb.append("========== Message Hex Dump End   ==========");
            sb.append(lf);
        }

        if (specifiedException) {
            if (!specifiedByteMessage) {
                sb.append(lf);
            }
            sb.append(expandException(exception));
        }

        return new String(sb);

    }

}

/*
 * $Log: DecodeErrorLogHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
