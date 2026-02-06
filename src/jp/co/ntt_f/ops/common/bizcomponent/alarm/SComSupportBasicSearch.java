package jp.co.ntt_f.ops.common.bizcomponent.alarm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
// CW22-0317SI 削除行
//import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// CW22-0317SI 削除開始
//import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
//import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
//import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
// CW22-0317SI 削除終了

/**
 * <p>[概 要] 対応基本の存在チェックを行います。</p>
 * <p>[詳 細] 対応基本テーブルを検索して、対応基本レコードの存在チェックを行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2005/11/29 CWK2-0212PT 対応。
 *            2005/12/21 CWK2-0357PT 対応。
 *            2007/04/17 CW22-0317SI 修正。</p>
 *  * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福
 * @author 2007/04/17 田中 壮一 CW22-0317SI 修正
 */
public class SComSupportBasicSearch {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportBasicSearch.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    // CW22-0317SI 修正開始
    ///**
    // * 対応IDのインデックスを使用したヒント句です。
    // */
    //private static final String HINT1 =
    //    DBUtil.createSelHint("INDEX(E_TAIOU E_TAIOU_N5)", "SComSupportBasicSearch");
    //
    ///**
    // * 対応IDのインデックスを使用したヒント句です。
    // */
    //private static final String HINT2 =
    //    DBUtil.createSelHint("INDEX(E_TAIOU E_TAIOU_N9)", "SComSupportBasicSearch");
    /**
     * 対応IDのインデックスを使用したヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("INDEX(E_TAIOU E_TAIOU_N6)", "SComSupportBasicSearch");
    // CW22-0317SI 修正終了
    
    // CW22-0317SI 修正開始
    ///**
    // * 対応基本ＩＤ取得用の SQL 文1です。
    // */
    //private static final String SELECT_SQL1 =    // ビルＩＤによる対応情報検索
    //    "SELECT " + HINT1 + " "
    //        + "A_TAIOU_ID "
    //    + "FROM E_TAIOU "
    //    + "WHERE "
    //        + "A_BILL_ID = ? AND "
    //        + "A_HATU_DT >= TO_DATE(TO_CHAR(?, 'YYYYMMDD'), 'YYYYMMDD') AND "
    //        + "A_HATU_DT < TO_DATE(TO_CHAR(?, 'YYYYMMDD'), 'YYYYMMDD') + 1 AND "
    //        + "A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.POWER_FAILURE + " AND "
    //        + "A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + "," + TaiouJyoutaiCdConstants.EXECUTING + ") AND "
    //        + "A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + "," + JohoKbnCdConstants.EXBIZ_MONITOR_ON + ") ";
    //
    ///**
    // * 対応基本ＩＤ取得用の SQL 文2です。
    // */
    //private static final String SELECT_SQL2 =    // 監視設備ＩＤによる対応情報検索
    //    "SELECT " + HINT2 + " "
    //        + "A_TAIOU_ID "
    //    + "FROM E_TAIOU "
    //    + "WHERE "
    //        + "A_SOTI_ID = ? AND "
    //        + "A_HATU_DT >= TO_DATE(TO_CHAR(?, 'YYYYMMDD'), 'YYYYMMDD') AND "
    //        + "A_HATU_DT < TO_DATE(TO_CHAR(?, 'YYYYMMDD'), 'YYYYMMDD') + 1 AND "
    //        + "A_KEIHOUSBT_CD <> " + KeihouSbtCdConstants.POWER_FAILURE + " AND "
    //        + "A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + "," + TaiouJyoutaiCdConstants.EXECUTING + ") AND "
    //        + "A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + "," + JohoKbnCdConstants.EXBIZ_MONITOR_ON + ") ";
    /**
     * 対応基本ＩＤ取得用の SQL 文です。
     */
    private static final String SELECT_SQL =    // 発生中警報ＩＤによる対応情報検索
        "SELECT " + HINT + " "
            + "A_TAIOU_ID "
        + "FROM E_TAIOU "
        + "WHERE "
            + "A_KEIHO_ID = ? ";

    // CW22-0317SI 修正終了

    /**
     * <p>[概 要] 対応基本ＩＤ取得を行なうメソッドです。</p>
     * <p>[詳 細] 監視設備が存在する場合。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param genId 発生警報ＩＤ
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    // CW22-0317SI 修正開始
    //public static Collection selectTaiouId(
    //        DBConnection conn,
    //        String sotiId,
    //        Timestamp hatuDt,
    //        String billId,
    //        int keihouSbtCd)
    //        throws SQLException {
    public static Collection selectTaiouId(
            DBConnection conn,
            long genId)
            throws SQLException {
    // CW22-0317SI 修正終了

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();

        try {
            // CW22-0317SI 修正開始
            //if (keihouSbtCd == KeihouSbtCdConstants.POWER_FAILURE) {
            //    // 警報種別が停電の場合（ビルＩＤより対応情報の検索を行う）
            //    pstmt = conn.prepareStatement(SELECT_SQL1);
            //    pstmt.setString(1, billId);
            //} else {
            //    // 警報種別が停電以外の場合（監視装置ＩＤより対応情報の検索を行う）
            //    pstmt = conn.prepareStatement(SELECT_SQL2);
            //    pstmt.setString(1, sotiId);
            //}
            //
            //pstmt.setTimestamp(2, hatuDt);
            //pstmt.setTimestamp(3, hatuDt);
            // 復旧警報に対応する発生警報ＩＤを設定する
            pstmt = conn.prepareStatement(SELECT_SQL);
            pstmt.setLong(1, genId);
            // CW22-0317SI 修正終了
            rs = pstmt.executeQuery();

            lst = getDataCollection(rs);
        } catch (SQLException e) {
            writeWarningLog(e);
            throw e;
        } finally {
            if (rs != null) {
                try {
                    rs.close();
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

        return lst;
    }

    /**
     * <p>[概 要] 対応基本ＩＤがあるかどうか判断する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param genId 発生警報ＩＤ
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    // CW22-0317SI 修正
    //public static boolean chkTaiouId(
    //        DBConnection conn,
    //        String sotiId,
    //        Timestamp hatuDt,
    //        String billId,
    //        int keihouSbtCd)
    //        throws SQLException {
    public static boolean chkTaiouId(
            DBConnection conn,
            long genId)
            throws SQLException {
    // CW22-0317SI 修正終了

        boolean flg = true;
        // CW22-0317SI 修正開始
        //ArrayList lst = (ArrayList)selectTaiouId(conn, sotiId, hatuDt, billId, keihouSbtCd);
        ArrayList lst = (ArrayList)selectTaiouId(conn, genId);
        // CW22-0317SI 修正終了

        if (lst.isEmpty()) {
            flg = false;
        }
        return flg;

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

        ArrayList lst = new ArrayList();

        while (rs.next()) {
            HashMap row = new HashMap();
            String columnName = rs.getMetaData().getColumnName(1);
            Object data = rs.getObject(1);
            row.put(columnName, data);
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
        logHelper.setExecutorName("対応基本存在チェック");
        logHelper.setMessageId("LZ00110");
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log: SComSupportBasicSearch.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
