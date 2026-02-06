package jp.co.ntt_f.ops.base.util.log;

import java.sql.SQLException;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;

//CWK2-0032FC2 追加行
import jp.co.nttcom.parts.io.MessageHandler;

/**
 * <p>[概 要] ログ出力のためのユーティリティメソッドコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0032FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/08/07 重井 真 CWK2-0032FC2 メッセージ種別変更
 */
public final class LogUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LogUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * データベースアクセスエラーを示すメッセージのメッセージ ID です。
     */
    private static final String MSG_ID_DB_ERROR = "LZ00101";

    /**
     * システム異常発生を示すメッセージのメッセージ ID です。
     */
    private static final String MSG_ID_SYSTEM_ERROR = "LZ00104";

    /**
     * SQLException の詳細メッセージが Oracle RDBMS のエラーメッセージがどうかを
     * 判別するためのパターンです。
     */
    private static final Pattern PATTERN_ORACLE_MSG
        = Pattern.compile("^[a-zA-Z]{3}-\\d{5}.+", Pattern.DOTALL);

    /**
     * Oracle RDBMS エラーメッセージに含まれるエラーコードの長さです。
     */
    private static final int ERROR_CODE_LENGTH = 9;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private LogUtil() {
    }

    /**
     * <p>[概 要] システム異常ログ出力クラスのインスタンスを生成します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>指定された BusinessComponentException の原因となる例外を取得し、その例外が
     *     SQLException かどうかを判別します。</li>
     * <li>SQLException ならデータベースエラーを示すエラーメッセージ、そうでないなら
     *     システム異常発生を示すエラーメッセージをログに出力するメッセージとします。</li>
     * <li>上記で決定したエラーメッセージと引数の内容から新しいシステム異常ログ
     *     出力クラスのインスタンスを生成して返します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param executorName 実行機能名
     * @param userId ユーザ ID
     * @param e 処理対象となる BusinessComponentException
     * @return システム異常ログ出力クラスの新しいインスタンス
     * @throws IllegalArgumentException e が null の場合
     */
    public static FatalErrorLogHelper createFatalErrorLogHelper(
        String executorName,
        String userId,
        BusinessComponentException e
    ) {

        if (e == null) {
            throw new IllegalArgumentException("Null exception");
        }

        boolean containsSQLException = false;
        Throwable t = e.getCause();

        while (t != null) {
            if (t instanceof SQLException) {
                containsSQLException = true;
                break;
            } else {
                t = t.getCause();
            }
        }

        String messageId = null;
        String[] messageValues = null;
        //CWK2-0032FC2 追加行
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();

        if (containsSQLException) {
            //CWK2-0032FC2 追加開始
            logHelper.setLogLevel(MessageHandler.WARNING);
            logHelper.setLogType(LogType.WARNING);
            //CWK2-0032FC2 追加終了

            messageId = MSG_ID_DB_ERROR;

            // Oracle JDBC ドライバがスローした SQLException ならエラーメッセージ内の
            // エラーコードのプレースホルダに Oracle のエラーコードを設定する。
            // Oracle JDBC ドライバがスローした SQLException かどうかは、SQLException
            // に設定されている詳細メッセージの行頭が ORA-xxxxx のようなパターンで
            // 開始しているかどうかで判定する。
            // なお、Oracle JDBC ドライバがスローした SQLException でない場合は
            // SQLException.getErrorCode で取得できるベンダ固有のエラーコードを
            // プレースホルダに設定する。
            String exceptionMessage = t.getMessage();
            Matcher m = PATTERN_ORACLE_MSG.matcher(exceptionMessage);

            if (m.matches()) {
                messageValues
                    = new String[] {exceptionMessage.substring(0, ERROR_CODE_LENGTH)};
            } else {
                messageValues
                    = new String[] {String.valueOf(((SQLException)t).getErrorCode())};
            }
        } else {
            messageId = MSG_ID_SYSTEM_ERROR;
        }

        //CWK2-0032FC2 削除行
        //FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(executorName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(e);

        return logHelper;

    }

}

/*
 * $Log: LogUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
