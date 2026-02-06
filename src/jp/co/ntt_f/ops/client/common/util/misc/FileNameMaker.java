package jp.co.ntt_f.ops.client.common.util.misc;

import java.text.SimpleDateFormat;
import java.util.Calendar;

/**
 * <p>[概 要] 出力ファイル名を生成します。</p>
 * <p>[詳 細] 画面にて印刷(htmlファイル出力)、ファイル出力(csvファイル出力)を行う際のファイル名の生成を行うクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class FileNameMaker {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FileNameMaker.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ファイル名の区切り文字です。
     */
    private static final String FILE_SEPARATOR = "-";

    /**
     * ファイル名に使われる日時のフォーマットです。
     */
    private static final String DATE_FORMAT = "yyyyMMddHHmmss";

    /**
     * htmlファイルの拡張子です。
     */
    private static final String EXTENSION_HTML = ".html";

    /**
     * csvファイルの拡張子です。
     */
    private static final String EXTENSION_CSV = ".csv";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private FileNameMaker() {
    }


    /**
     * <p>[概 要] htmlファイルの名称を生成し返します。</p>
     * <p>[詳 細] 引数のfunctionNameがnullの場合空文字として扱い、ファイル名を生成します。
     *            例外としては扱いません。
     *            返されるファイル名形式は"functionName-yyyyMMddHHmmss.html"です。
     *            (yyyyMMddHHmmssは現在日時 例:20050425)</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 機能名称
     * @return htmlファイル名
     */
    public static String makeHtmlFileName(String functionName) {

        // 引数チェック処理
        if (functionName == null) {
            // 引数がnullなら空文字とする
            functionName = "";
        }

        // 現在日時の文字列生成
        String dateString
            = new SimpleDateFormat(DATE_FORMAT).format(Calendar.getInstance().getTime());

        // "機能名称" + "-" + "現在日時" + ".html"の文字列を戻す
        return functionName + FILE_SEPARATOR + dateString + EXTENSION_HTML;

    }

    /**
     * <p>[概 要] csvファイルの名称を生成し返します。</p>
     * <p>[詳 細] 引数のfunctionNameがnullの場合空文字として扱い、ファイル名を生成します。
     *            例外としては扱いません。</p>
     *            返されるファイル名形式は"functionName-yyyyMMddHHmmss.csv"です。
     *            (yyyyMMddHHmmssは現在日時 例:20050425)</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 機能名称
     * @return csvファイル名
     */
    public static String makeCsvFileName(String functionName) {

        // 引数チェック処理
        if (functionName == null) {
            // 引数がnullなら空文字とする
            functionName = "";
        }

        // 現在日時の文字列生成
        String dateString
            = new SimpleDateFormat(DATE_FORMAT).format(Calendar.getInstance().getTime());

        // "機能名称" + "-" + "現在日時" + ".csv"の文字列を戻す
        return functionName + FILE_SEPARATOR + dateString + EXTENSION_CSV;

    }

}

/*
 * $Log: FileNameMaker.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */