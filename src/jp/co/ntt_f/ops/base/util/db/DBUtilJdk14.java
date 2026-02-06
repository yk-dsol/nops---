package jp.co.ntt_f.ops.base.util.db;

import java.sql.SQLException;

/**
 * <p>[概 要] データベースユーティリティクラスです。</p>
 * <p>[詳 細] データベースに関するユーティリティメソッドを提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] CWK2-0102PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/09/06 重井 真 CWK2-0102PT2 故障対応
 */
public final class DBUtilJdk14 {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DBUtilJdk14.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * DB 障害オラクルエラーコードです。
     */
    private static final int[] DB_PROBLEM_ORACLE_ERROR_CODES = {28, 17002, 17008, 17410, 2068, 3113};

    /**
     * DB 障害オラクルエラーメッセージです。
     */
    private static final String[] DB_PROBLEM_ORACLE_ERROR_MESSAGES = {"OALL8 is in an inconsistent state"};

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス生成の抑止。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private DBUtilJdk14() {
    }

    /**
     * <p>[概 要] 例外の原因がデータベース障害かどうかを返します。</p>
     * <p>[詳 細] 例外の原因がデータベースサーバのフェールオーバーに
     *            起因しているかどうかを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0102PT2 対応により追加。</p>
     * @param e 調査する例外
     * @return 例外の原因がデータベース障害なら true、そうでなければ false
     */
    public static boolean isCauseDbProblem(Exception e) {

        Throwable cause = e;
        SQLException se = null;

        while (cause != null) {
            if (cause instanceof SQLException) {
                se = (SQLException)cause;

                if (isDbProblemSQLException(se)) {
                    return true;
                }

                se = se.getNextException();

                while (se != null) {
                    if (isDbProblemSQLException(se)) {
                        return true;
                    }

                    se = se.getNextException();
                }
            }

            cause = cause.getCause();
        }

        return false;

    }

    /**
     * <p>[概 要] SQLException がデータベース障害発生を示しているかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0102PT2 対応により追加。</p>
     * @param e 調査する SQLException
     * @return SQLException がデータベース障害発生を示していれば true、そうでなければ false
     */
    private static boolean isDbProblemSQLException(SQLException e) {

        int errCode = e.getErrorCode();
        String errMessage = e.getMessage();

        for (int i = 0; i < DB_PROBLEM_ORACLE_ERROR_CODES.length; i++) {
            if (errCode == DB_PROBLEM_ORACLE_ERROR_CODES[i]) {
                return true;
            }
        }

        for (int i = 0; i < DB_PROBLEM_ORACLE_ERROR_MESSAGES.length; i++) {
            if (errMessage.indexOf(DB_PROBLEM_ORACLE_ERROR_MESSAGES[i]) != -1) {
                return true;
            }
        }

        return false;

    }

}

/*
 * $Log: DBUtilJdk14.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
