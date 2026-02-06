package jp.co.ntt_f.ops.base.util.db;

import java.sql.DatabaseMetaData;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 簡単な SQL 文実行クラスです。</p>
 *            INSERT, UPDATE, DELETE, SELECT を実行することが可能です。
 *            複数テーブルには対応していません。
 *            OR 条件には対応していません。
 *            サブクエリーには対応していません。
 *            関数を使用することはできません。(但し SELECT COUNT(*) FROM ～ は実行可能です。)
 *            GROUP BY には対応していません。
 *            </p>
 * <p>[備 考] 設定ファイルによりチェックモードを切り替えることが可能です。
 *            チェックモードを true にすると、指定されたテーブル名及び項目名がない場合、データ型が不正な場合、
 *            SimpleSQLExecuterException をスローします。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0310PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/07/05 重井 真 CWK2-0310PT2 故障対応
 */
public final class SimpleSQLExecuter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SimpleSQLExecuter.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SimpleSQLExecuter.class);

    /**
     * UPDATEで行ロックしない種別コードです。
     */
    private static final String WAIT_STATE_NOLOCK = "0";

    /**
     * UPDATEでNOWAITで行ロックする種別コードです。
     */
    private static final String WAIT_STATE_NOWAIT = "1";

    /**
     * UPDATEでWAITで行ロックする種別コードです。
     */
    private static final String WAIT_STATE_WAIT = "2";

    /**
     * TABLE_OWNER 取得用SQLです。
     */
    private static final String GET_TBL_OWNER =
        "SELECT 1 AS NUM, ? AS TABLE_OWNER "
        + "FROM USER_TABLES WHERE TABLE_NAME = ? "
        + "UNION "
        + "SELECT 2 AS NUM, TABLE_OWNER "
        + "FROM ALL_SYNONYMS WHERE SYNONYM_NAME = ? "
        + "AND (OWNER = 'PUBLIC' OR OWNER = ?) ORDER BY 1";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス生成の抑止。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SimpleSQLExecuter() {
    }

    /**
     * <p>[概 要] SELECT 文を発行します。</p>
     * <p>[詳 細] WHERE 句及び ORDER BY 句は指定できません。</p>
     * <p>[備 考] １レコードは HashMap に格納しています。
     *            その為 iterator メソッドでデータを取得しようとした場合、
     *            列の順序は保障されません。
     *            get メソッドでデータを取得するようにしてください。</p>
     * @param conn DBConnection オブジェクト
     * @param tableName テーブル名
     * @param hint HintClause オブジェクト
     * @return 抽出結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public static Collection select(
            DBConnection conn, String tableName, HintClause hint) throws SQLException {
        ArrayList lst = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        // SQL の作成
        String strSql = createSelect("*", tableName, "", "", hint.getHint());
        try {
            pstmt = conn.prepareStatement(strSql);
            // SQL の実行
            rs = pstmt.executeQuery();
            // 結果の格納
            lst = getDataCollection(rs);
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (pstmt != null) {
                //CWK2-0310PT2 追加開始
                if (isDBLinkTable(tableName) && (pstmt instanceof IChangeableStmtCachePolicy)) {
                    ((IChangeableStmtCachePolicy)pstmt).disableStatementCaching();
                }
                //CWK2-0310PT2 追加終了
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return lst;
    }
    /**
     * <p>[概 要] SELECT 文を発行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] １レコードは HashMap に格納しています。
     *            その為 iterator メソッドでデータを取得しようとした場合、
     *            列の順序は保障されません。
     *            get メソッドでデータを取得するようにしてください。</p>
     * @param conn DBConnection オブジェクト
     * @param tableName テーブル名
     * @param select SelectClause オブジェクト
     * @param hint HintClause オブジェクト
     * @return 抽出結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public static Collection select(
            DBConnection conn, String tableName, SelectClause select
            , HintClause hint)
            throws SQLException {
        ArrayList lst = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String disc = "";

        if (conn.isCheckMode()) {
            HashMap meta = getColumns(conn, "", tableName);
            checkColumns(meta, select.getColumnList(), null);
        }

        if (select.getDistinct()) { disc = "DISTINCT "; }
        // SQL の作成
        String strSql = createSelect(disc + arrayListJoinMain(select.getColumnList(), ",")
                , tableName
                , ""
                , ""
                , hint.getHint());
        try {
            pstmt = conn.prepareStatement(strSql);
            // SQL の実行
            rs = pstmt.executeQuery();
            // 結果の格納
            lst = getDataCollection(rs);
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (pstmt != null) {
                //CWK2-0310PT2 追加開始
                if (isDBLinkTable(tableName) && (pstmt instanceof IChangeableStmtCachePolicy)) {
                    ((IChangeableStmtCachePolicy)pstmt).disableStatementCaching();
                }
                //CWK2-0310PT2 追加終了
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return lst;
    }
    /**
     * <p>[概 要] SELECT 文を発行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] １レコードは HashMap に格納しています。
     *            その為 iterator メソッドでデータを取得しようとした場合、
     *            列の順序は保障されません。
     *            get メソッドでデータを取得するようにしてください。</p>
     * @param conn DBConnection オブジェクト
     * @param tableName テーブル名
     * @param select SelectClause オブジェクト
     * @param order OrderByClause オブジェクト
     * @param hint HintClause オブジェクト
     * @return 抽出結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public static Collection select(
            DBConnection conn, String tableName, SelectClause select
            , OrderByClause order, HintClause hint)
            throws SQLException {
        ArrayList lst = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String disc = "";

        if (conn.isCheckMode()) {
            HashMap meta = getColumns(conn, "", tableName);
            checkColumns(meta, select.getColumnList(), null);
            checkColumns(meta, order.getColumnList(), null);
        }

        if (select.getDistinct()) { disc = "DISTINCT "; }
        // SQL の作成
        String strSql = createSelect(disc + arrayListJoinMain(select.getColumnList(), ",")
                , tableName
                , ""
                , bigDecimalArrayListJoinMain(order.getColumnList(), order.getSortList(), ",")
                , hint.getHint());
        try {
            pstmt = conn.prepareStatement(strSql);
            // SQL の実行
            rs = pstmt.executeQuery();
            // 結果の格納
            lst = getDataCollection(rs);
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (pstmt != null) {
                //CWK2-0310PT2 追加開始
                if (isDBLinkTable(tableName) && (pstmt instanceof IChangeableStmtCachePolicy)) {
                    ((IChangeableStmtCachePolicy)pstmt).disableStatementCaching();
                }
                //CWK2-0310PT2 追加終了
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return lst;
    }

    /**
     * <p>[概 要] SELECT 文を発行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] １レコードは HashMap に格納しています。
     *            その為 iterator メソッドでデータを取得しようとした場合、
     *            列の順序は保障されません。
     *            get メソッドでデータを取得するようにしてください。</p>
     * @param conn DBConnection オブジェクト
     * @param tableName テーブル名
     * @param select SelectClause オブジェクト
     * @param where WhereClause オブジェクト
     * @param hint HintClause オブジェクト
     * @return 抽出結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public static Collection select(
            DBConnection conn, String tableName, SelectClause select
            , WhereClause where, HintClause hint)
            throws SQLException {
        ArrayList lst = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String disc = "";

        if (conn.isCheckMode()) {
            HashMap meta = getColumns(conn, "", tableName);
            checkColumns(meta, select.getColumnList(), null);
            checkColumns(meta, where.getColumnList(), where.getParamList());
        }

        if (select.getDistinct()) { disc = "DISTINCT "; }
        // SQL の作成
        String strSql = createSelect(disc + arrayListJoinMain(select.getColumnList(), ",")
                , tableName
                , bigDecimalArrayListJoinMain(where.getColumnList()
                        , where.getOperatorList()
                        , " AND ")
                , ""
                , hint.getHint());
        try {
            pstmt = conn.prepareStatement(strSql);
            // SQL のパラメータ
            setParameters(pstmt, null, where.getParamList());
            // SQL の実行
            rs = pstmt.executeQuery();
            // 結果の格納
            lst = getDataCollection(rs);
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (pstmt != null) {
                //CWK2-0310PT2 追加開始
                if (isDBLinkTable(tableName) && (pstmt instanceof IChangeableStmtCachePolicy)) {
                    ((IChangeableStmtCachePolicy)pstmt).disableStatementCaching();
                }
                //CWK2-0310PT2 追加終了
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return lst;
    }

    /**
     * <p>[概 要] SELECT 文を発行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] １レコードは HashMap に格納しています。
     *            その為 iterator メソッドでデータを取得しようとした場合、
     *            列の順序は保障されません。
     *            get メソッドでデータを取得するようにしてください。</p>
     * @param conn DBConnection オブジェクト
     * @param tableName テーブル名
     * @param select SelectClause オブジェクト
     * @param where WhereClause オブジェクト
     * @param order OrderByClause オブジェクト
     * @param hint HintClause オブジェクト
     * @return 抽出結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public static Collection select(
            DBConnection conn, String tableName, SelectClause select
            , WhereClause where, OrderByClause order, HintClause hint)
            throws SQLException {
        ArrayList lst = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String disc = "";

        if (conn.isCheckMode()) {
            HashMap meta = getColumns(conn, "", tableName);
            checkColumns(meta, select.getColumnList(), null);
            checkColumns(meta, where.getColumnList(), where.getParamList());
            checkColumns(meta, order.getColumnList(), null);
        }

        if (select.getDistinct()) { disc = "DISTINCT "; }
        // SQL の作成
        String strSql = createSelect(disc + arrayListJoinMain(select.getColumnList(), ",")
                , tableName
                , bigDecimalArrayListJoinMain(where.getColumnList()
                        , where.getOperatorList()
                        , " AND ")
                , bigDecimalArrayListJoinMain(order.getColumnList(), order.getSortList(), ",")
                , hint.getHint());
        try {
            pstmt = conn.prepareStatement(strSql);
            // SQL のパラメータ
            setParameters(pstmt, null, where.getParamList());
            // SQL の実行
            rs = pstmt.executeQuery();
            // 結果の格納
            lst = getDataCollection(rs);
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (pstmt != null) {
                //CWK2-0310PT2 追加開始
                if (isDBLinkTable(tableName) && (pstmt instanceof IChangeableStmtCachePolicy)) {
                    ((IChangeableStmtCachePolicy)pstmt).disableStatementCaching();
                }
                //CWK2-0310PT2 追加終了
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return lst;
    }

    /**
     * <p>[概 要] SELECT COUNT (*) ～文を発行します。</p>
     * <p>[詳 細] WHERE 句は指定できません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param tableName テーブル名
     * @param hint HintClause オブジェクト
     * @return 抽出件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public static int selectCount(
            DBConnection conn, String tableName, HintClause hint) throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int count = 0;
        // SQL の作成
        String strSql = createSelect("count(*) AS cnt", tableName, "", "", hint.getHint());
        try {
            pstmt = conn.prepareStatement(strSql);
            // SQL の実行
            rs = pstmt.executeQuery();
            // データを取得
            rs.next();
            count = rs.getInt("cnt");
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (pstmt != null) {
                //CWK2-0310PT2 追加開始
                if (isDBLinkTable(tableName) && (pstmt instanceof IChangeableStmtCachePolicy)) {
                    ((IChangeableStmtCachePolicy)pstmt).disableStatementCaching();
                }
                //CWK2-0310PT2 追加終了
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return count;
    }

    /**
     * <p>[概 要] SELECT COUNT(*) ～文を発行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param tableName テーブル名
     * @param where WhereClause オブジェクト
     * @param hint HintClause オブジェクト
     * @return 抽出件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public static int selectCount(
            DBConnection conn, String tableName, WhereClause where, HintClause hint)
            throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int count = 0;

        if (conn.isCheckMode()) {
            HashMap map = getColumns(conn, "", tableName);
            checkColumns(map, where.getColumnList(), where.getParamList());
        }

        // SQL の作成
        String strSql = createSelect("count(*) AS cnt"
                                    , tableName
                                    , bigDecimalArrayListJoinMain(where.getColumnList()
                                                            , where.getOperatorList()
                                                            , " AND ")
                                    , ""
                                    , hint.getHint());
        try {
            pstmt = conn.prepareStatement(strSql);
            // SQL のパラメータ
            setParameters(pstmt, null, where.getParamList());
            // SQL の実行
            rs = pstmt.executeQuery();
            // データを取得
            rs.next();
            count = rs.getInt("cnt");
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }        }
            if (pstmt != null) {
                //CWK2-0310PT2 追加開始
                if (isDBLinkTable(tableName) && (pstmt instanceof IChangeableStmtCachePolicy)) {
                    ((IChangeableStmtCachePolicy)pstmt).disableStatementCaching();
                }
                //CWK2-0310PT2 追加終了
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        return count;
    }

    /**
     * <p>[概 要] INSERT 文を発行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param tableName テーブル名
     * @param insert InsertClause オブジェクト
     * @param hint HintClause オブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public static int insert(
            DBConnection conn, String tableName, InsertClause insert, HintClause hint)
            throws SQLException {
        PreparedStatement pstmt = null;
        int count = 0;

        if (conn.isCheckMode()) {
            HashMap map = getColumns(conn, "", tableName);
            checkColumns(map, insert.getColumnList(), insert.getParamList());
        }

        // SQL の作成
        String strSql = createInsert(tableName
                                    , arrayListJoinMain(insert.getColumnList(), ", ")
                                    , arrayListJoinMain(insert.getOperatorList(), ",")
                                    , hint.getHint());
        try {
            pstmt = conn.prepareStatement(strSql);
            // SQL のパラメータ
            setParameters(pstmt, insert.getParamList(), null);
            // SQL の実行
            count = pstmt.executeUpdate();
        } finally {
            if (pstmt != null) {
                //CWK2-0310PT2 追加開始
                if (isDBLinkTable(tableName) && (pstmt instanceof IChangeableStmtCachePolicy)) {
                    ((IChangeableStmtCachePolicy)pstmt).disableStatementCaching();
                }
                //CWK2-0310PT2 追加終了
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return count;
    }

    /**
     * <p>[概 要] UPDATE 文を発行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param tableName テーブル名
     * @param update UpdateClause オブジェクト
     * @param where WhereClause オブジェクト
     * @param hint HintClause オブジェクト
     * @param lockOpt SELECT ～ FOR UPDATE NOWAIT を発行するなら true、しないなら false
     * @return 更新件数を戻します。
     * @throws SQLException データベースアクセスエラーの場合にスローします。
     */
    public static int update(
            DBConnection conn, String tableName, UpdateClause update
            , WhereClause where, HintClause hint, boolean lockOpt) throws SQLException {

        if (lockOpt) {
            return update(conn, tableName, update, where, hint, WAIT_STATE_NOWAIT);
        } else {
            return update(conn, tableName, update, where, hint, WAIT_STATE_NOLOCK);
        }

    }

    /**
     * <p>[概 要] SELECT ～ FOR UPDATEを実行して、UPDATE 文を発行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param tableName テーブル名
     * @param update UpdateClause オブジェクト
     * @param where WhereClause オブジェクト
     * @param hint HintClause オブジェクト
     * @return 更新件数を戻します。
     * @throws SQLException データベースアクセスエラーの場合にスローします。
     */
    public static int updateWait(
            DBConnection conn, String tableName, UpdateClause update
            , WhereClause where, HintClause hint) throws SQLException {

        return update(conn, tableName, update, where, hint, WAIT_STATE_WAIT);

    }

    /**
     * <p>[概 要] SELECT ～ FOR UPDATEを実行して、UPDATE 文を発行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param tableName テーブル名
     * @param update UpdateClause オブジェクト
     * @param where WhereClause オブジェクト
     * @param hint HintClause オブジェクト
     * @param waitState 行ロックの種別です。
     * @return 更新件数を戻します。
     * @throws SQLException データベースアクセスエラーの場合にスローします。
     */
    private static int update(
            DBConnection conn, String tableName, UpdateClause update
            , WhereClause where, HintClause hint, String waitState) throws SQLException {
        PreparedStatement pstmt1 = null;
        PreparedStatement pstmt2 = null;
        ResultSet rs = null;
        int count = 0;

        if (conn.isCheckMode()) {
            HashMap map = getColumns(conn, "", tableName);
            checkColumns(map, update.getColumnList(), update.getParamList());
            checkColumns(map, where.getColumnList(), where.getParamList());
        }

        try {
            // ロック処理
            if (waitState == WAIT_STATE_NOWAIT) {
                // SQL の作成
                String strSql = createSelect("*"
                                        , tableName
                                        , bigDecimalArrayListJoinMain(where.getColumnList()
                                                                , where.getOperatorList()
                                                                , " AND ")
                                        , ""
                                        , DBUtil.changeUpdToSel(hint.getHint()));
                strSql += " FOR UPDATE NOWAIT";
                pstmt1 = conn.prepareStatement(strSql);
                // SQL のパラメータ
                setParameters(pstmt1, null, where.getParamList());
                // SQL の実行
                rs = pstmt1.executeQuery();
                if (!rs.next()) {
                    return 0;
                }
            } else if (waitState == WAIT_STATE_WAIT) {
                // SQL の作成
                String strSql = createSelect("*"
                                        , tableName
                                        , bigDecimalArrayListJoinMain(where.getColumnList()
                                                                , where.getOperatorList()
                                                                , " AND ")
                                        , ""
                                        , DBUtil.changeUpdToSel(hint.getHint()));
                strSql += " FOR UPDATE";
                pstmt1 = conn.prepareStatement(strSql);
                // SQL のパラメータ
                setParameters(pstmt1, null, where.getParamList());
                // SQL の実行
                rs = pstmt1.executeQuery();
                if (!rs.next()) {
                    return 0;
                }
            }

            // SQL の作成
            String strSql = createUpdate(tableName
                                        , bigDecimalArrayListJoinMain(update.getColumnList()
                                                                , update.getOperatorList()
                                                                , ", ")
                                        , bigDecimalArrayListJoinMain(where.getColumnList()
                                                                , where.getOperatorList()
                                                                , " AND ")
                                        , hint.getHint());
            pstmt2 = conn.prepareStatement(strSql);
            // SQL のパラメータ
            setParameters(pstmt2, update.getParamList(), where.getParamList());
            // SQL の実行
            count = pstmt2.executeUpdate();
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (pstmt2 != null) {
                //CWK2-0310PT2 追加開始
                if (isDBLinkTable(tableName) && (pstmt2 instanceof IChangeableStmtCachePolicy)) {
                    ((IChangeableStmtCachePolicy)pstmt2).disableStatementCaching();
                }
                //CWK2-0310PT2 追加終了
                try {
                    pstmt2.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (pstmt1 != null) {
                //CWK2-0310PT2 追加開始
                if (isDBLinkTable(tableName) && (pstmt1 instanceof IChangeableStmtCachePolicy)) {
                    ((IChangeableStmtCachePolicy)pstmt1).disableStatementCaching();
                }
                //CWK2-0310PT2 追加終了
                try {
                    pstmt1.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }

        return count;

    }

    /**
     * <p>[概 要] DELETE 文を発行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param tableName テーブル名
     * @param where WhereClause オブジェクト
     * @param hint HintClause オブジェクト
     * @return 削除件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public static int delete(
            DBConnection conn, String tableName, WhereClause where, HintClause hint)
            throws SQLException {
        PreparedStatement pstmt = null;
        int count = 0;

        if (conn.isCheckMode()) {
            HashMap map = getColumns(conn, "", tableName);
            checkColumns(map, where.getColumnList(), where.getParamList());
        }

        // SQL の作成
        String strSql = createDelete(tableName
                                    , bigDecimalArrayListJoinMain(where.getColumnList()
                                                            , where.getOperatorList()
                                                            , " AND ")
                                    , hint.getHint());
        try {
            pstmt = conn.prepareStatement(strSql);
            // SQL のパラメータ
            setParameters(pstmt, null, where.getParamList());
            // SQL の実行
            count = pstmt.executeUpdate();
        } finally {
            if (pstmt != null) {
                //CWK2-0310PT2 追加開始
                if (isDBLinkTable(tableName) && (pstmt instanceof IChangeableStmtCachePolicy)) {
                    ((IChangeableStmtCachePolicy)pstmt).disableStatementCaching();
                }
                //CWK2-0310PT2 追加終了
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return count;
    }

    /**
     * <p>[概 要] SELECT 文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param column 項目
     * @param tableName テーブル名
     * @param condtion 条件
     * @param orderby ソート順
     * @param hint ヒント
     * @return SELECT 文
     */
    private static String createSelect(
          String column, String tableName, String condtion, String orderby, String hint) {

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(hint);

        if (hint.length() > 0) {
            sb.append(" ");
        }

        sb.append(column);
        sb.append(" FROM ");
        sb.append(tableName);

        if (condtion.trim().length() > 0) {
            sb.append(" WHERE " + condtion);
        }

        if (orderby.trim().length() > 0) {
            sb.append(" ORDER BY " + orderby);
        }

        return new String(sb);

    }

    /**
     * <p>[概 要] INSERT 文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableName テーブル名
     * @param column 項目
     * @param value 値
     * @param hint ヒント
     * @return INSERT 文
     */
    private static String createInsert(
            String tableName, String column, String value, String hint) {

        StringBuffer sb = new StringBuffer();

        sb.append("INSERT ");
        sb.append(hint);

        if (hint.length() > 0) {
            sb.append(" ");
        }

        sb.append(" INTO ");
        sb.append(tableName);
        sb.append(" (");
        sb.append(column);
        sb.append(") VALUES (");
        sb.append(value);
        sb.append(")");

        return new String(sb);

    }

    /**
     * <p>[概 要] UPDATE 文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableName テーブル名
     * @param column 項目
     * @param condtion 条件
     * @param hint ヒント
     * @return UPDATE 文
     */
    private static String createUpdate(
            String tableName, String column, String condtion, String hint) {

        StringBuffer sb = new StringBuffer();

        sb.append("UPDATE ");
        sb.append(hint);

        if (hint.length() > 0) {
            sb.append(" ");
        }

        sb.append(tableName);
        sb.append(" SET ");
        sb.append(column);

        if (condtion.trim().length() > 0) {
            sb.append(" WHERE ");
            sb.append(condtion);
        }

        return new String(sb);

    }

    /**
     * <p>[概 要] DELETE 文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableName テーブル名
     * @param condtion 条件
     * @param hint ヒント
     * @return DELETE 文
     */
    private static String createDelete(String tableName, String condtion, String hint) {

        StringBuffer sb = new StringBuffer();

        sb.append("DELETE ");
        sb.append(hint);

        if (hint.length() > 0) {
            sb.append(" ");
        }

        sb.append(" FROM ");
        sb.append(tableName);

        if (condtion.trim().length() > 0) {
            sb.append(" WHERE ");
            sb.append(condtion);
        }

        return new String(sb);

    }

    /**
     * <p>[概 要] preparedStatement に各パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param preparedStatement PreparedStatement オブジェクトです。
     * @param valueParamList 値リスト
     * @param condParamList 条件リスト
     * @throws SQLException データベースアクセスエラーの場合
     */
    private static void setParameters(
              PreparedStatement preparedStatement
            , ArrayList valueParamList
            , ArrayList condParamList) throws SQLException
    {
        int index = 0;
        if (valueParamList != null) {
            int size = valueParamList.size();
            for (int i = 0; i < size; i++) {
                index++;
                ParameterInfo pinfo = (ParameterInfo)valueParamList.get(i);
                pinfo.getBindBase().setParameter(
                    preparedStatement, index, pinfo.getValue());
            }
        }
        if (condParamList != null) {
            int size = condParamList.size();
            for (int i = 0; i < size; i++) {
                index++;
                ParameterInfo pinfo = (ParameterInfo)condParamList.get(i);
                pinfo.getBindBase().setParameter(
                    preparedStatement, index, pinfo.getValue());
            }
        }
    }

    /**
     * <p>[概 要] SQL 文を組立てます。</p>
     * <p>[詳 細] ArrayList オブジェクトに格納された文字列を separator で結合します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param lst 文字列を格納した ArrayList オブジェクト
     * @param separator 文字列を連結するセパレータ
     * @return 結合した文字列
     */
    private static String arrayListJoinMain(ArrayList lst, String separator)
    {

        int size = lst.size();

        if (size == 0) {
            return "";
        }

        StringBuffer sb = new StringBuffer();
        sb.append((String)lst.get(0));

        for (int i = 1; i < size; i++) {
            sb.append(separator);
            sb.append((String)lst.get(i));
        }

        return new String(sb);

    }

    /**
     * <p>[概 要] SQL 文を組立てます。</p>
     * <p>[詳 細] ２つの ArrayList オブジェクトに格納された文字列を互いに結合した後、
     *            更に separator で結合します。</p>
     * <p>[備 考] ２つの ArrayList オブジェクトの格納件数は同じ必要があります。</p>
     * @param lst1 文字列を格納した ArrayList オブジェクト
     * @param lst2 文字列を格納した ArrayList オブジェクト
     * @param separator separator 文字列を連結するセパレータ
     * @return 結合した文字列
     */
    private static String bigDecimalArrayListJoinMain(
            ArrayList lst1, ArrayList lst2, String separator) {

        int size = lst1.size();

        if (size == 0) {
            return "";
        }

        StringBuffer sb = new StringBuffer();
        sb.append((String)lst1.get(0));
        sb.append((String)lst2.get(0));

        for (int i = 1; i < size; i++) {
            sb.append(separator);
            sb.append((String)lst1.get(i));
            sb.append((String)lst2.get(i));
        }

        return new String(sb);

    }

    /**
     * <p>[概 要] MetaData を取得し、 Map に格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param catalog カテゴリ
     * @param tableName テーブル名
     * @return MetaData を格納した Map
     * @throws SQLException データベースアクセスエラーの場合
     */
    private static HashMap getColumns(
            DBConnection conn, String catalog, String tableName) throws SQLException {
        ResultSet rs = null;
        String schema = "";
        DatabaseMetaData meta = conn.getMetaData();
        HashMap cat = new HashMap();
        int cnt = 0;
        if (meta != null) {
            try {
                schema = getSchema(conn, tableName, conn.getUser().toUpperCase());
                rs = meta.getColumns(catalog, schema, tableName.toUpperCase(), null);
                while (rs.next()) {
                    cnt++;
                    ColumnInfo cInfo = new ColumnInfo();
                    cInfo = new ColumnInfo();
                    cInfo.setDataType(rs.getInt("DATA_TYPE"));
                    cInfo.setColumnSize(rs.getInt("COLUMN_SIZE"));
                    cat.put(rs.getString("COLUMN_NAME"), cInfo);
                }
            } finally {
                if (rs != null) {
                    try {
                        rs.close();
                    } catch (SQLException e) {
                        writeWarningLog(e);
                    }
                }
            }
        }
        if (cnt == 0) {
            throw new SimpleSQLExecuterException("tableName not found. : " + tableName);
        }
        return cat;
    }

    /**
     * <p>[概 要] テーブルのスキーマを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param tableName テーブル名
     * @param owner 所有者
     * @return スキーマ名
     * @throws SQLException データベースアクセスエラーの場合
     */
    private static String getSchema(DBConnection conn, String tableName, String owner)
                        throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rst = null;
        String schema = "";
        String tblNm = tableName.toUpperCase();
        try {
            pstmt = conn.prepareStatement(GET_TBL_OWNER);
            pstmt.setString(1, owner);
            pstmt.setString(2, tblNm);
            pstmt.setString(3, tblNm);
            pstmt.setString(4, owner);

            rst = pstmt.executeQuery();
            if (rst.next()) {
                schema = rst.getString("TABLE_OWNER");
            } else {
                throw new SimpleSQLExecuterException(
                        "tableName not found. : " + tableName);
            }
        } finally {
            if (rst != null) {
                try {
                    rst.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return schema;
    }

    /**
     * <p>[概 要] 列のデータ型と値のデータの型が一致するかチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param meta MetaData を格納した Map
     * @param columns 項目リスト
     * @param paramList パラメータリスト
     */
    private static void checkColumns(Map meta, ArrayList columns, ArrayList paramList) {
        int cnt = 0;
        Iterator it;
        // 列名チェック
        if (columns != null) {
            it = columns.iterator();
            while (it.hasNext()) {
                cnt++;
                String columnName = (String)it.next();
                ColumnInfo cInfo = (ColumnInfo)meta.get(columnName.toUpperCase());
                if (cInfo == null) {
                    throw new SimpleSQLExecuterException(
                            "columnName not found. : " + columnName);
                }
            }
        }
        //型が異なる場合エラー
        if (paramList != null) {
            it = paramList.iterator();
            while (it.hasNext()) {
                ParameterInfo pInfo = (ParameterInfo)it.next();
                ColumnInfo cInfo =
                    (ColumnInfo)meta.get(pInfo.getColumnName().toUpperCase());
                if (cInfo == null) {
                    throw new SimpleSQLExecuterException(
                            "columnName not found. : "
                            + pInfo.getColumnName());
                } else {
                    if (!pInfo.getBindBase().checkDataType(cInfo.getDataType())) {
                        throw new SimpleSQLExecuterException(
                                "inconsistent datatypes. : "
                                + pInfo.getColumnName()
                                + ", "
                                + pInfo.getValue().toString());
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] SELECT 文の結果を ArrayList に格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSet オブジェクト
     * @return 抽出結果を格納した ArrayList オブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    private static ArrayList getDataCollection(ResultSet rs) throws SQLException {
        ResultSetMetaData rsMetaData = rs.getMetaData();
        int columnCount = rsMetaData.getColumnCount();
        ArrayList lst = new ArrayList();
        while (rs.next()) {
            HashMap row = new HashMap();
            for (int i = 1; i <= columnCount; i++) {
                String columnName = rsMetaData.getColumnName(i);
                Object data = rs.getObject(i);
                if (data instanceof Date) {
                    data = rs.getTimestamp(i);
                }
                row.put(columnName, data);
            }
            lst.add(row);
        }
        return lst;
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     */
    private static void writeWarningLog(Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(
            AdhocConfigMap.get(AdhocConfigMapKeys.BASE_FUNCTION_NAME));
        logHelper.setUserId(
            AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 処理対象のテーブルがデータベースリンクによって参照される
     *            テーブルかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0310PT2 対応により追加。</p>
     * @param tableName テーブル名
     * @return 処理対象のテーブルがデータベースリンクによって参照される
     *         テーブルであれば true、そうでなければ false
     */
    private static boolean isDBLinkTable(String tableName) {

        boolean b = false;

        if ((tableName != null) && (tableName.length() > 0)) {
            b = (tableName.indexOf('@') > 0);
        }

        return b;

    }

}

/*
 * $Log: SimpleSQLExecuter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
