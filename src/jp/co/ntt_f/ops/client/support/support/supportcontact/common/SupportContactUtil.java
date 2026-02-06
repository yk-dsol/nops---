package jp.co.ntt_f.ops.client.support.support.supportcontact.common;

import java.text.SimpleDateFormat;
import java.util.Calendar;

/**
 * <p>[概 要] 対応連絡業務ユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/23 CWK2-022 FC、 CWK2-023 FC対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 森 美也子 初版
 */
public abstract class SupportContactUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportContactUtil.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SupportContactUtil() {
    }

    /**
     * <p>[概 要] htmlファイルの名称を生成し返します。</p>
     * <p>[詳 細] 引数のfunctionNameがnullの場合空文字として扱い、ファイル名を生成します。
     *            例外としては扱いません。
     *            返されるファイル名形式は"functionName-yyyyMMddHHmmss.html"です｡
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
}

/*
 * $Log: SupportContactUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
