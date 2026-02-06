package jp.co.ntt_f.ops.common.util.db;

import java.sql.SQLException;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;

/**
 * <p>[概 要] リソース・ビジー判定用のユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2010/02/15 故障管理ID:0001086 対応により追加。</p>
 * <p>Copyright(c) 2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2010/02/15 原口 雅則 初版
 */
public class DBLockCheckUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DBLockCheckUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private DBLockCheckUtil() {
    }

    /**
     * <p>[概 要] 例外の原因がデータベース障害（リソース・ビジー）かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 調査する例外
     * @return 例外の原因がデータベース障害（リソース・ビジー）なら true、そうでなければ false
     */
    public static boolean isCauseDbLock(Exception e) {

        Throwable cause = e;
        SQLException se = null;

        while (cause != null) {
            if (cause instanceof SQLException) {
                se = (SQLException)cause;

                if (isDbLockSQLException(se)) {
                    return true;
                }

                se = se.getNextException();

                while (se != null) {
                    if (isDbLockSQLException(se)) {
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
     * <p>[概 要] SQLException がデータベース障害(リソース・ビジー)発生を示しているかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 調査する SQLException
     * @return SQLException がデータベース障害（リソース・ビジー）なら true、そうでなければ false
     */
    private static boolean isDbLockSQLException(SQLException e) {

        return e.getErrorCode() == OracleErrCdConstants.ORA_00054;

    }
}

/*
 * $Log: DBLockCheckUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
