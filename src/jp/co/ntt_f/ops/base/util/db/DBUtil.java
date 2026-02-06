package jp.co.ntt_f.ops.base.util.db;

import java.io.UnsupportedEncodingException;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;

/**
 * <p>[概 要] データベースユーティリティクラスです。</p>
 * <p>[詳 細] データベースに関するユーティリティメソッドを提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class DBUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DBUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * システム区分です。
     */
    private static final String SYS_DIV = "ks";

    /**
     * 左三角括弧(left angle bracket)です。
     */
    private static final String L_BRACKET = "<";

    /**
     * 右三角括弧(right angle bracket)です。
     */
    private static final String R_BRACKET = ">";

    /**
     * コロンです。
     */
    private static final String COLON = ":";

    /**
     * SQL種別(INSERT)です。
     */
    private static final String COMMENT_INS = "ins";

    /**
     * SQL種別(UPDATE)です。
     */
    private static final String COMMENT_UPD = "upd";

    /**
     * SQL種別(DELETE)です。
     */
    private static final String COMMENT_DEL = "del";

    /**
     * SQL種別(SELECT)です。
     */
    private static final String COMMENT_SEL = "sel";

    /**
     * changeUpdToSel メソッドで使用する検索文字列です。
     */
    private static final String UPDTOSEL_OLDSTR
        = COLON + COMMENT_UPD + R_BRACKET;

    /**
     * changeUpdToSel メソッドで使用する置換文字列です。
     */
    private static final String UPDTOSEL_NEWSTR
        = COLON + COMMENT_SEL + R_BRACKET;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス生成の抑止。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private DBUtil() {
    }

    /**
     * <p>[概 要] INSERT 文でのヒント句のコメントを返します。</p>
     * <p>[詳 細] SimpleSQL実行クラス群の HintClause での使用を推奨します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param className SQL実行クラス名（ .java を除いた文字列）
     * @return ヒント句のコメント
     */
    public static String createInsHintComment(String className) {
        return createHintComment(COMMENT_INS, className);
    }

    /**
     * <p>[概 要] UPDATE 文でのヒント句のコメントを返します。</p>
     * <p>[詳 細] SimpleSQL実行クラス群の HintClause での使用を推奨します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param className SQL実行クラス名
     * @return ヒント句のコメント
     */
    public static String createUpdHintComment(String className) {
        return createHintComment(COMMENT_UPD, className);
    }

    /**
     * <p>[概 要] DELETE 文でのヒント句のコメントを返します。</p>
     * <p>[詳 細] SimpleSQL実行クラス群の HintClause での使用を推奨します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param className SQL実行クラス名（ .java を除いた文字列）
     * @return ヒント句のコメント
     */
    public static String createDelHintComment(String className) {
        return createHintComment(COMMENT_DEL, className);
    }

    /**
     * <p>[概 要] SELECT 文でのヒント句のコメントを返します。</p>
     * <p>[詳 細] SimpleSQL実行クラス群の HintClause での使用を推奨します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param className SQL実行クラス名（ .java を除いた文字列）
     * @return ヒント句のコメント
     */
    public static String createSelHintComment(String className) {
        return createHintComment(COMMENT_SEL, className);
    }

    /**
     * <p>[概 要] INSERT 文でのヒント句を返します。</p>
     * <p>[詳 細] SimpleSQL実行クラス群の HintClause では使用できません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param accessPath アクセスパス
     * @param className SQL実行クラス名（ .java を除いた文字列）
     * @return ヒント句
     */
    public static String createInsHint(String accessPath, String className) {
        return createHint(COMMENT_INS, accessPath, className);
    }

    /**
     * <p>[概 要] UPDATE 文でのヒント句を返します。</p>
     * <p>[詳 細] SimpleSQL実行クラス群の HintClause では使用できません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param accessPath アクセスパス
     * @param className SQL実行クラス名（ .java を除いた文字列）
     * @return ヒント句
     */
    public static String createUpdHint(String accessPath, String className) {
        return createHint(COMMENT_UPD, accessPath, className);
    }
    /**
     * <p>[概 要] コメント :upd> を :sel> に変更します。</p>
     * <p>[詳 細] SimpleSQL実行クラスにて、SELECT FOR UPDATE のヒント句を :sel> にします。 </p>
     * <p>[備 考] 特にありません。</p>
     * @param before :upd> のヒント句
     * @return :sel> のヒント句
     */
    public static String changeUpdToSel(String before) {
        return StringUtil.replace(before, UPDTOSEL_OLDSTR, UPDTOSEL_NEWSTR);
    }
    /**
     * <p>[概 要] DELETE 文でのヒント句を返します。</p>
     * <p>[詳 細] SimpleSQL実行クラス群の HintClause では使用できません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param accessPath アクセスパス
     * @param className SQL実行クラス名（ .java を除いた文字列）
     * @return ヒント句
     */
    public static String createDelHint(String accessPath, String className) {
        return createHint(COMMENT_DEL, accessPath, className);
    }

    /**
     * <p>[概 要] SELECT 文でのヒント句を返します。</p>
     * <p>[詳 細] SimpleSQL実行クラス群の HintClause では使用できません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param accessPath アクセスパス
     * @param className SQL実行クラス名（ .java を除いた文字列）
     * @return ヒント句
     */
    public static String createSelHint(String accessPath, String className) {
        return createHint(COMMENT_SEL, accessPath, className);
    }

    /**
     * <p>[概 要] ヒント句のコメントを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sqlKind SQL種類
     * @param className SQL実行クラス名（ .java を除いた文字列）
     * @return ヒント句
     */
    private static String createHintComment(String sqlKind, String className) {

        StringBuffer sb = new StringBuffer();
        String pgName = "";
        if (className != null && !className.equals("")) {
            pgName = className + ".java";
        }
        sb.append(L_BRACKET);
        sb.append(SYS_DIV);
        sb.append(COLON);
        sb.append(pgName);
        sb.append(COLON);
        sb.append(sqlKind);
        sb.append(R_BRACKET);

        return sb.toString();
    }

    /**
     * <p>[概 要] ヒント句を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sqlKind SQL種類
     * @param accessPath アクセスパス
     * @param className SQL実行クラス名（ .java を除いた文字列）
     * @return ヒント句
     */
    private static String createHint(String sqlKind
                                        , String accessPath
                                        , String className) {
        String comment = createHintComment(sqlKind, className);
        if (accessPath == null || accessPath.equals("")) {
            return "/*+ " + comment + " */";
        }
        return "/*+ " + accessPath + " " + comment + " */";
    }

    /**
     * <p>[概 要] 16進文字列をMS932の文字列に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param str 16進文字列
     * @return 16進文字列をMS932の文字列に変換した結果
     * @throws SQLException MS932のエンコードがサポートされていない場合
     */
    public static String hexToMs932(String str) throws SQLException {

        if (str == null) {
            return null;
        }

        String s;
        int i;
        int slen = str.length();
        int blen = slen / 2;
        if (slen % 2 == 1) {
            s = "0" + str;
            blen++;
        } else {
            s = str;
        }

        if (blen == 0) {
            return null;
        }

        byte[] b = new byte[blen];
        for (i = 0; i < blen; i++) {
            try {
                b[i] = (byte)Integer.parseInt(
                                s.substring(i * 2, (i + 1) * 2), 16);
            } catch (Exception e) {
                b[i] = (byte) 0x3f; // '?'
            }
        }

        try {
            return new String(b, "MS932");
        } catch (UnsupportedEncodingException e) {
            throw new SQLException(e.getMessage());
        }
    }

    /**
     * <p>[概 要] MS932の文字列を16進文字列に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param str MS932の文字列
     * @return MS932の文字列を16進文字列に変換した結果
     * @throws SQLException MS932のエンコードがサポートされていない場合
     */
    public static String ms932ToHex(String str) throws SQLException {

        if (str == null) {
            return null;
        }

        byte[] bytes;
        try {
            bytes = str.getBytes("Windows-31J");
        } catch (UnsupportedEncodingException e) {
            throw new SQLException(e.getMessage());
        }

        if (bytes.length == 0) {
            return "";
        }

        // 16進数表現 編集用バッファ
        StringBuffer hexBuffer = new StringBuffer();

        // １バイトずつの処理
        for (int i = 0; i < bytes.length; i++) {
            byte byteVal = bytes[i];

            // バイトをひとまず int型に変換
            int intVal;
            if (byteVal < 0) {
                // 0x80 ～ 0xFF の場合
                intVal = 256 + byteVal;
            } else {
                // 0x00 ～ 0x7F の場合
                intVal = byteVal;
            }

            // １バイト分の16進数表現を取得
            String aHex = Integer.toHexString(intVal).toUpperCase();

            // バッファに追加
            if (aHex.length() < 2) {
                hexBuffer.append("0");
            }
            hexBuffer.append(aHex);
        }

        return hexBuffer.toString();
    }
}

/*
 * $Log: DBUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

