package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.math.BigDecimal;
import java.sql.Blob;
//CWK2-0089 SI3 リソース改善 削除
//CWK2-0175 MA  リソース改善 追加
import java.sql.Clob;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Ref;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.IUpdateDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 汎用データベースアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/02/16 CWK2-0089 SI3 リソース改善対応。
 *            2006/06/28 CWK2-0175 PT2, CWK2-0180 PT2 対応。
 *            2006/10/16 CWK2-0175 MA  対応。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発 初版
 * @author 2006/02/16 内海 淳 CWK2-0089 SI3 リソース改善対応
 * @author 2006/06/28 山口 優 CWK2-0175 PT2, CWK2-0180 PT2 ＤＢタイムアウト値
 * @author 2006/10/16 山口 優 CWK2-0175 MA 診断情報Clob対応
 */
public class SComDBAccessDAO
        implements ISelectDataAccessObject, IInsertDataAccessObject,
        IUpdateDataAccessObject, IDeleteDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComDBAccessDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "汎用データベースアクセスクラス";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * メッセージ出力です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(SComDBAccessDAO.class);

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List list = null;

        try {
            SComDBAccessBO req = (SComDBAccessBO) bo;

            String sql = req.getSql();
            String[] col = req.getCol();
            Object[] par = req.getPar();
            int maxCount = req.getMaxCount();

            pstmt = conn.prepareStatement(sql);

            if (par != null) {
                for (int i = 0; i < par.length; i++) {
                    if (par[i] == null) {
                        pstmt.setNull(i + 1, java.sql.Types.CHAR);
                    } else if (par[i] instanceof String) {
                        pstmt.setString(i + 1, (String)par[i]);
                    } else if (par[i] instanceof Date) {
                        pstmt.setDate(i + 1, (Date)par[i]);
                    } else if (par[i] instanceof Time) {
                        pstmt.setTime(i + 1, (Time)par[i]);
                    } else if (par[i] instanceof Timestamp) {
                        pstmt.setTimestamp(i + 1, (Timestamp)par[i]);
                    } else if (par[i] instanceof Long) {
                        pstmt.setLong(i + 1, ((Long)par[i]).longValue());
                    } else if (par[i] instanceof Integer) {
                        pstmt.setInt(i + 1, ((Integer)par[i]).intValue());
                    } else if (par[i] instanceof BigDecimal) {
                        pstmt.setBigDecimal(i + 1, (BigDecimal)par[i]);
                    } else {
                        pstmt.setObject(i + 1, par[i]);
                    }

                }
            }

            rs = pstmt.executeQuery();
            list = new ArrayList();

            if (col == null) {
                ResultSetMetaData metaData = rs.getMetaData();
                col = new String[metaData.getColumnCount()];
                for (int i = 0; i < col.length; i++) {
                    col[i] = metaData.getColumnName(i + 1);
                }

            }
            int cnt = 0;
            while (rs.next()) {

                if (maxCount > 0 && cnt >= maxCount) {
                    break;
                }

                Map record = new HashMap();
                for (int i = 0; i < col.length; i++) {
                    if (col[i] != null) {
                            Object obj = rs.getObject(i + 1);
                        if (obj == null) {
                            obj = null;

                        } else if (obj instanceof Blob) {
                            Blob blob = (Blob) obj;
                            byte[] data = blob.getBytes((long) 1,
                                    (int) blob.length());
                            obj = data;

                        //CWK2-0089 SI3 リソース改善 削除開始
                        //} else if (obj instanceof Clob) {
                        //    Clob clob = (Clob) obj;
                        //    String data = clob.getSubString((long) 1,
                        //            (int) clob.length());
                        //    obj = data;
                        //CWK2-0089 SI3 リソース改善 削除終了

                        } else if (obj instanceof Ref) {
                            Ref ref = (Ref) obj;
                            obj = ref.getObject();
                        }
                        record.put(col[i], obj);
                    }
                }
                list.add(record);
                cnt++;
            }

            req.setResultCount(list.size());
            req.setResultList(list);

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
        }

        return list;
    }

    // CWK2-0180 PT2 追加開始
    /**
     * <p>[概 要] 検索処理を行なうメソッドです。(DBタイムアウト値指定)</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0180 PT2 対応により追加。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @param queryTimeOut DBタイムアウト値
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo, int queryTimeOut) throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List list = null;

        try {
            SComDBAccessBO req = (SComDBAccessBO) bo;

            String sql = req.getSql();
            String[] col = req.getCol();
            Object[] par = req.getPar();
            int maxCount = req.getMaxCount();

            pstmt = conn.prepareStatement(sql);
            pstmt.setQueryTimeout(queryTimeOut);

            if (par != null) {
                for (int i = 0; i < par.length; i++) {
                    if (par[i] == null) {
                        pstmt.setNull(i + 1, java.sql.Types.CHAR);
                    } else if (par[i] instanceof String) {
                        pstmt.setString(i + 1, (String)par[i]);
                    } else if (par[i] instanceof Date) {
                        pstmt.setDate(i + 1, (Date)par[i]);
                    } else if (par[i] instanceof Time) {
                        pstmt.setTime(i + 1, (Time)par[i]);
                    } else if (par[i] instanceof Timestamp) {
                        pstmt.setTimestamp(i + 1, (Timestamp)par[i]);
                    } else if (par[i] instanceof Long) {
                        pstmt.setLong(i + 1, ((Long)par[i]).longValue());
                    } else if (par[i] instanceof Integer) {
                        pstmt.setInt(i + 1, ((Integer)par[i]).intValue());
                    } else if (par[i] instanceof BigDecimal) {
                        pstmt.setBigDecimal(i + 1, (BigDecimal)par[i]);
                    } else {
                        pstmt.setObject(i + 1, par[i]);
                    }
                }
            }

            rs = pstmt.executeQuery();
            list = new ArrayList();
            if (col == null) {
                ResultSetMetaData metaData = rs.getMetaData();
                col = new String[metaData.getColumnCount()];
                for (int i = 0; i < col.length; i++) {
                    col[i] = metaData.getColumnName(i + 1);
                }
            }
            int cnt = 0;
            while (rs.next()) {
                if (maxCount > 0 && cnt >= maxCount) {
                    break;
                }
                Map record = new HashMap();
                for (int i = 0; i < col.length; i++) {
                    if (col[i] != null) {
                        Object obj = rs.getObject(i + 1);
                        if (obj == null) {
                            obj = null;
                        } else if (obj instanceof Blob) {
                            Blob blob = (Blob) obj;
                            byte[] data = blob.getBytes((long) 1, (int) blob.length());
                            obj = data;
                        } else if (obj instanceof Ref) {
                            Ref ref = (Ref) obj;
                            obj = ref.getObject();
                        }
                        record.put(col[i], obj);
                    }
                }
                list.add(record);
                cnt++;
            }
            req.setResultCount(list.size());
            req.setResultList(list);
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
            if (pstmt != null) {
                pstmt.setQueryTimeout(0);
                if (MHH.isDebug()) {
                    MHH.debug("ＤＢタイムアウト値クリア：" + pstmt.getQueryTimeout());
                }
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
        }
        return list;
    }
    // CWK2-0180 PT2 追加終了

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select_event(DBConnection conn, IBusinessObject bo) throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List list = null;

        try {
            SComDBAccessBO req = (SComDBAccessBO) bo;

            String sql = req.getSql();
            String[] col = req.getCol();
            Object[] par = req.getPar();
            int maxCount = req.getMaxCount();

            pstmt = conn.prepareStatement(sql);

            if (par != null) {
                for (int i = 0; i < par.length; i++) {
                    if (par[i] == null) {
                        pstmt.setNull(i + 1, java.sql.Types.CHAR);
                    } else if (par[i] instanceof String) {
                        pstmt.setString(i + 1, (String)par[i]);
                    } else if (par[i] instanceof Date) {
                        pstmt.setDate(i + 1, (Date)par[i]);
                    } else if (par[i] instanceof Time) {
                        pstmt.setTime(i + 1, (Time)par[i]);
                    } else if (par[i] instanceof Timestamp) {
                        pstmt.setTimestamp(i + 1, (Timestamp)par[i]);
                    } else if (par[i] instanceof Long) {
                        pstmt.setLong(i + 1, ((Long)par[i]).longValue());
                    } else if (par[i] instanceof Integer) {
                        pstmt.setInt(i + 1, ((Integer)par[i]).intValue());
                    } else if (par[i] instanceof BigDecimal) {
                        pstmt.setBigDecimal(i + 1, (BigDecimal)par[i]);
                    } else {
                        pstmt.setObject(i + 1, par[i]);
                    }

                }
            }

            rs = pstmt.executeQuery();
            list = new ArrayList();

            if (col == null) {
                ResultSetMetaData metaData = rs.getMetaData();
                col = new String[metaData.getColumnCount()];
                for (int i = 0; i < col.length; i++) {
                    col[i] = metaData.getColumnName(i + 1);
                }

            }
            int cnt = 0;
            while (rs.next()) {

                if (maxCount > 0 && cnt >= maxCount) {
                    break;
                }

                Map record = new HashMap();
                for (int i = 0; i < col.length; i++) {
                    if (col[i] != null) {
                            Object obj = rs.getObject(i + 1);
                        if (obj == null) {
                            obj = null;

                        //CWK2-0089 SI3 リソース改善 削除開始
                        //} else if (obj instanceof Blob) {
                        //    Blob blob = (Blob) obj;
                        //    byte[] data = blob.getBytes((long) 1,
                        //            (int) blob.length());
                        //    obj = data;
                        //
                        //} else if (obj instanceof Clob) {
                        //    Clob clob = (Clob) obj;
                        //    String data = clob.getSubString((long) 1,
                        //            (int) clob.length());
                        //    obj = data;
                        //CWK2-0089 SI3 リソース改善 削除開始

                        } else if (obj instanceof Ref) {
                            Ref ref = (Ref) obj;
                            obj = ref.getObject();

                        } else if (obj instanceof Date) {
                            obj = rs.getTimestamp(i + 1);
                        }
                        record.put(col[i], obj);
                    }
                }
                list.add(record);
                cnt++;
            }

            req.setResultCount(list.size());
            req.setResultList(list);

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
        }

        return list;
    }

    // CWK2-0175 PT2 追加開始
    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0175 PT2 対応により追加。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @param queryTimeOut
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select_event(DBConnection conn, IBusinessObject bo, int queryTimeOut) throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List list = null;
        try {
            SComDBAccessBO req = (SComDBAccessBO) bo;
            String sql = req.getSql();
            String[] col = req.getCol();
            Object[] par = req.getPar();
            int maxCount = req.getMaxCount();
            pstmt = conn.prepareStatement(sql);
            pstmt.setQueryTimeout(queryTimeOut);

            if (par != null) {
                for (int i = 0; i < par.length; i++) {
                    if (par[i] == null) {
                        pstmt.setNull(i + 1, java.sql.Types.CHAR);
                    } else if (par[i] instanceof String) {
                        pstmt.setString(i + 1, (String)par[i]);
                    } else if (par[i] instanceof Date) {
                        pstmt.setDate(i + 1, (Date)par[i]);
                    } else if (par[i] instanceof Time) {
                        pstmt.setTime(i + 1, (Time)par[i]);
                    } else if (par[i] instanceof Timestamp) {
                        pstmt.setTimestamp(i + 1, (Timestamp)par[i]);
                    } else if (par[i] instanceof Long) {
                        pstmt.setLong(i + 1, ((Long)par[i]).longValue());
                    } else if (par[i] instanceof Integer) {
                        pstmt.setInt(i + 1, ((Integer)par[i]).intValue());
                    } else if (par[i] instanceof BigDecimal) {
                        pstmt.setBigDecimal(i + 1, (BigDecimal)par[i]);
                    } else {
                        pstmt.setObject(i + 1, par[i]);
                    }

                }
            }

            rs = pstmt.executeQuery();
            list = new ArrayList();
            if (col == null) {
                ResultSetMetaData metaData = rs.getMetaData();
                col = new String[metaData.getColumnCount()];
                for (int i = 0; i < col.length; i++) {
                    col[i] = metaData.getColumnName(i + 1);
                }
            }
            int cnt = 0;
            while (rs.next()) {
                if (maxCount > 0 && cnt >= maxCount) {
                    break;
                }
                Map record = new HashMap();
                for (int i = 0; i < col.length; i++) {
                    if (col[i] != null) {
                            Object obj = rs.getObject(i + 1);
                        if (obj == null) {
                            obj = null;
                        } else if (obj instanceof Ref) {
                            Ref ref = (Ref) obj;
                            obj = ref.getObject();
                        } else if (obj instanceof Date) {
                            obj = rs.getTimestamp(i + 1);
                        }
                        record.put(col[i], obj);
                    }
                }
                list.add(record);
                cnt++;
            }
            req.setResultCount(list.size());
            req.setResultList(list);

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
            if (pstmt != null) {
                pstmt.setQueryTimeout(0);
                if (MHH.isDebug()) {
                    MHH.debug("ＤＢタイムアウト値クリア：" + pstmt.getQueryTimeout());
                }
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
        }
        return list;
    }
    // CWK2-0175 PT2 追加終了

    // CWK2-0175 MA 追加開始
    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0175 MA 対応により追加。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection selectSindan(DBConnection conn, IBusinessObject bo) throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List list = null;

        try {
            SComDBAccessBO req = (SComDBAccessBO) bo;

            String sql = req.getSql();
            String[] col = req.getCol();
            Object[] par = req.getPar();
            int maxCount = req.getMaxCount();

            pstmt = conn.prepareStatement(sql);

            if (par != null) {
                for (int i = 0; i < par.length; i++) {
                    if (par[i] == null) {
                        pstmt.setNull(i + 1, java.sql.Types.CHAR);
                    } else if (par[i] instanceof String) {
                        pstmt.setString(i + 1, (String)par[i]);
                    } else if (par[i] instanceof Date) {
                        pstmt.setDate(i + 1, (Date)par[i]);
                    } else if (par[i] instanceof Time) {
                        pstmt.setTime(i + 1, (Time)par[i]);
                    } else if (par[i] instanceof Timestamp) {
                        pstmt.setTimestamp(i + 1, (Timestamp)par[i]);
                    } else if (par[i] instanceof Long) {
                        pstmt.setLong(i + 1, ((Long)par[i]).longValue());
                    } else if (par[i] instanceof Integer) {
                        pstmt.setInt(i + 1, ((Integer)par[i]).intValue());
                    } else if (par[i] instanceof BigDecimal) {
                        pstmt.setBigDecimal(i + 1, (BigDecimal)par[i]);
                    } else {
                        pstmt.setObject(i + 1, par[i]);
                    }

                }
            }

            rs = pstmt.executeQuery();
            list = new ArrayList();

            if (col == null) {
                ResultSetMetaData metaData = rs.getMetaData();
                col = new String[metaData.getColumnCount()];
                for (int i = 0; i < col.length; i++) {
                    col[i] = metaData.getColumnName(i + 1);
                }

            }
            int cnt = 0;
            while (rs.next()) {

                if (maxCount > 0 && cnt >= maxCount) {
                    break;
                }

                Map record = new HashMap();
                for (int i = 0; i < col.length; i++) {
                    if (col[i] != null) {
                            Object obj = rs.getObject(i + 1);
                        if (obj == null) {
                            obj = null;
                        } else if (obj instanceof Clob) {
                            Clob clob = (Clob) obj;
                            String data = clob.getSubString((long) 1,
                                    (int) clob.length());
                            obj = data;
                        } else if (obj instanceof Ref) {
                            Ref ref = (Ref) obj;
                            obj = ref.getObject();

                        } else if (obj instanceof Date) {
                            obj = rs.getTimestamp(i + 1);
                        }
                        record.put(col[i], obj);
                    }
                }
                list.add(record);
                cnt++;
            }

            req.setResultCount(list.size());
            req.setResultList(list);

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
        }

        return list;
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0175 MA 対応により追加。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @param queryTimeOut
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection selectSindan(DBConnection conn, IBusinessObject bo, int queryTimeOut) throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List list = null;
        try {
            SComDBAccessBO req = (SComDBAccessBO) bo;
            String sql = req.getSql();
            String[] col = req.getCol();
            Object[] par = req.getPar();
            int maxCount = req.getMaxCount();
            pstmt = conn.prepareStatement(sql);
            pstmt.setQueryTimeout(queryTimeOut);

            if (par != null) {
                for (int i = 0; i < par.length; i++) {
                    if (par[i] == null) {
                        pstmt.setNull(i + 1, java.sql.Types.CHAR);
                    } else if (par[i] instanceof String) {
                        pstmt.setString(i + 1, (String)par[i]);
                    } else if (par[i] instanceof Date) {
                        pstmt.setDate(i + 1, (Date)par[i]);
                    } else if (par[i] instanceof Time) {
                        pstmt.setTime(i + 1, (Time)par[i]);
                    } else if (par[i] instanceof Timestamp) {
                        pstmt.setTimestamp(i + 1, (Timestamp)par[i]);
                    } else if (par[i] instanceof Long) {
                        pstmt.setLong(i + 1, ((Long)par[i]).longValue());
                    } else if (par[i] instanceof Integer) {
                        pstmt.setInt(i + 1, ((Integer)par[i]).intValue());
                    } else if (par[i] instanceof BigDecimal) {
                        pstmt.setBigDecimal(i + 1, (BigDecimal)par[i]);
                    } else {
                        pstmt.setObject(i + 1, par[i]);
                    }

                }
            }

            rs = pstmt.executeQuery();
            list = new ArrayList();
            if (col == null) {
                ResultSetMetaData metaData = rs.getMetaData();
                col = new String[metaData.getColumnCount()];
                for (int i = 0; i < col.length; i++) {
                    col[i] = metaData.getColumnName(i + 1);
                }
            }
            int cnt = 0;
            while (rs.next()) {
                if (maxCount > 0 && cnt >= maxCount) {
                    break;
                }
                Map record = new HashMap();
                for (int i = 0; i < col.length; i++) {
                    if (col[i] != null) {
                            Object obj = rs.getObject(i + 1);
                        if (obj == null) {
                            obj = null;
                        } else if (obj instanceof Clob) {
                            Clob clob = (Clob) obj;
                            String data = clob.getSubString((long) 1,
                                    (int) clob.length());
                            obj = data;
                        } else if (obj instanceof Ref) {
                            Ref ref = (Ref) obj;
                            obj = ref.getObject();
                        } else if (obj instanceof Date) {
                            obj = rs.getTimestamp(i + 1);
                        }
                        record.put(col[i], obj);
                    }
                }
                list.add(record);
                cnt++;
            }
            req.setResultCount(list.size());
            req.setResultList(list);

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
            if (pstmt != null) {
                pstmt.setQueryTimeout(0);
                if (MHH.isDebug()) {
                    MHH.debug("ＤＢタイムアウト値クリア：" + pstmt.getQueryTimeout());
                }
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
        }
        return list;
    }
    // CWK2-0175 MA 追加終了

    /**
     * <p>[概 要] 登録処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int insert(DBConnection conn, IBusinessObject bo) throws SQLException {

        PreparedStatement pstmt = null;
        int count = 0;

        try {
            SComDBAccessBO req = (SComDBAccessBO) bo;

            String sql = req.getSql();
            pstmt = conn.prepareStatement(sql);

            Object[] par = req.getPar();
            if (par != null) {
                for (int i = 0; i < par.length; i++) {
                    if (par[i] == null) {
                        pstmt.setString(i + 1, null);
                    } else if (par[i] instanceof byte[]) {
                        pstmt.setBytes(i + 1, (byte[]) par[i]);
                    } else {
                        pstmt.setObject(i + 1, par[i]);
                    }
                }
            }
            count = pstmt.executeUpdate();

            req.setResultCount(count);

        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
        }
        return count;
    }

    /**
     * <p>[概 要] 更新処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int update(DBConnection conn, IBusinessObject bo) throws SQLException {

        PreparedStatement pstmt = null;
        int count = 0;

        try {
            SComDBAccessBO req = (SComDBAccessBO) bo;

            String sql = req.getSql();
            pstmt = conn.prepareStatement(sql);

            Object[] par = req.getPar();
            if (par != null) {
                for (int i = 0; i < par.length; i++) {
                    if (par[i] == null) {
                        pstmt.setString(i + 1, null);
                    } else if (par[i] instanceof byte[]) {
                        pstmt.setBytes(i + 1, (byte[]) par[i]);
                    } else {
                        pstmt.setObject(i + 1, par[i]);
                    }
                }
            }
            count = pstmt.executeUpdate();

            req.setResultCount(count);

        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
        }
        return count;
    }

    /**
     * <p>[概 要] 削除処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 削除件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int delete(DBConnection conn, IBusinessObject bo) throws SQLException {

        PreparedStatement pstmt = null;
        int count = 0;

        try {
            SComDBAccessBO req = (SComDBAccessBO) bo;

            String sql = req.getSql();
            pstmt = conn.prepareStatement(sql);

            Object[] par = req.getPar();
            if (par != null) {
                for (int i = 0; i < par.length; i++) {
                    pstmt.setObject(i + 1, par[i]);
                }
            }
            count = pstmt.executeUpdate();

            req.setResultCount(count);

        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
        }
        return count;
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(String userId, Exception e) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log: SComDBAccessDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
