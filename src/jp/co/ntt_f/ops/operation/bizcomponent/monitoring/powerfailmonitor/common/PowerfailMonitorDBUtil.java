package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.powerfailmonitor.common;

import java.sql.SQLException;

import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;

/**
 * <p>[概 要] データベース障害（リソース・ビジー）を判定するユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/29 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/29 松宮 亜希 初版
 */
public final class PowerfailMonitorDBUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorDBUtil.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private PowerfailMonitorDBUtil() {
    }

    /**
     * <p>[概 要] 例外の原因がデータベース障害(リソース・ビジー)ならTrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param se 調査するSQL例外
     * @return 例外の原因がデータベース障害(リソース・ビジー)かどうか
     */
    public static boolean isCauseDbLock(SQLException se) {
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
        return false;

    }

    /**
     * <p>[概 要] SQLException がデータベース障害(リソース・ビジー)ならTrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 調査する SQLException
     * @return SQLException がデータベース障害(リソース・ビジー)かどうか
     */
    private static boolean isDbLockSQLException(SQLException e) {

        return e.getErrorCode() == OracleErrCdConstants.ORA_00054;

    }
}

/*
 * $Log: PowerfailMonitorDBUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
