package jp.co.ntt_f.ops.base.services.rmi.client.util;

import java.io.PrintWriter;
import java.io.StringWriter;

import org.apache.log4j.Logger;

/**
 * <p>[概 要] Log4jのアダプタクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class Log4JLogger  {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: Log4JLogger.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 文字列バッファのサイズです。
     */
    protected static final int BUFFER_SIZE = 1024;

    /**
     * Loggerです。
     */
    private Logger logger;

    /**
     * ログ出力する元のクラス名です。
     */
    private String className;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     * @param clazz ログ出力する元のクラス
     */
    public Log4JLogger(Class clazz) {
        logger = Logger.getLogger(clazz);
        className = clazz.getName();
    }

    /**
     * <p>[概 要] デバッグログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message メッセージ
     */
    public final void debug(String message) {
        if (logger.isDebugEnabled()) {
            logger.debug(message + "(" + className + ")");
        }
    }

    /**
     * <p>[概 要] インフォログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message メッセージ
     */
    public final void info(String message) {
        if (logger.isInfoEnabled()) {
            logger.info(message + "(" + className + ")");
        }
    }

    /**
     * <p>[概 要] 警告ログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message メッセージ
     */
    public final void warn(String message) {
        logger.warn(message + "(" + className + ")");
    }

    /**
     * <p>[概 要] エラーログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message メッセージ
     * @param exception 例外
     */
    public final void error(String message, Throwable exception) {
        if (exception == null) {
            logger.error(message + "(" + className + ")");
            return;
        }
        StringBuffer sb = new StringBuffer(BUFFER_SIZE);
        sb.append(message);
        sb.append(System.getProperty("line.separator"));
        sb.append(expandException(exception));
        logger.error(new String(sb) + "(" + className + ")");
    }

    /**
     * <p>[概 要] フェイタルログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message メッセージ
     * @param exception 例外
     */
    public final void fatal(String message, Throwable exception) {
        if (exception == null) {
            logger.fatal(message + "(" + className + ")");
            return;
        }
        StringBuffer sb = new StringBuffer(BUFFER_SIZE);
        sb.append(message);
        sb.append(System.getProperty("line.separator"));
        sb.append(expandException(exception));
        logger.fatal(new String(sb) + "(" + className + ")");
    }

    /**
     * <p>[概 要] 例外のスタックトレースを文字列に展開します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 処理対象となる例外
     * @return スタックトレースを文字列に展開した結果
     * @throws IllegalArgumentException e が null の場合
     */
    private final String expandException(Throwable e) {

        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);

        e.printStackTrace(pw);
        String s = sw.toString();

        pw.close();

        return s;

    }
}

/*
 * $Log: Log4JLogger.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

