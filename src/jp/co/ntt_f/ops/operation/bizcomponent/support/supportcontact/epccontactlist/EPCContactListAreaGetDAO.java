package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.epccontactlist;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視区域情報取得のためのデータベースアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/03/23 CWK2-0107 SI3 SQL改善対応。
 *            2006/06/13 CWK2-0153FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 * @author 2006/03/23 中村 哲也 CWK2-0107 SI3 SQL改善対応
 * @author 2006/06/13 山口 優 CWK2-0153FC コンボリスト作成時バグ対応
 */
public class EPCContactListAreaGetDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EPCContactListAreaGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視区域情報取得";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EPCContactListAreaGetDAO");

    // CWK2-0107 SI3 追加開始
    /**
     * ヒント句（拡張）です。
     */
    private static final String HINT_EX =
        DBUtil.createSelHint("ORDERED USE_NL(ST EG SC BL KA) INDEX(ST E_SITEN_N1) "
                           + "INDEX(EG E_EIGYO_N1) INDEX(BL E_KIKIBILL_N8) INDEX(SC E_SC_N1) "
                           + "INDEX(KA E_KTERM_KOAREA_N1)",
                             "EPCContactListAreaGetDAO");
    // CWK2-0107 SI3 追加終了

    /**
     * 検索用の SQL 文1です。
     */
    private static final String SELECT_SQL_1 = "SELECT " + HINT
            + " SC.A_SITEN_CD,ST.A_OPSSBT_CD,ST.A_SITEN_NM, "
            + " SC.A_EIGYO_CD,EG.A_EIGYO_NM, "
            + " SC.A_SC_CD,SC.A_SC_NM,SC.A_GYKKNS_FLG "
            + "FROM "
            + "E_SITEN ST,E_EIGYO EG, E_SC SC  "
            + "WHERE "
            + "SC.A_SITEN_CD = ST.A_SITEN_CD AND "
            + "SC.A_EIGYO_CD = EG.A_EIGYO_CD ";

    /**
     * 検索用の SQL 文2です。
     */
    private static final String SELECT_SQL_2 = "SELECT " + HINT
            + " SC.A_SITEN_CD,ST.A_OPSSBT_CD,ST.A_SITEN_NM, "
            + " SC.A_EIGYO_CD,EG.A_EIGYO_NM, "
            + " SC.A_SC_CD,SC.A_SC_NM,SC.A_GYKKNS_FLG "
            + "FROM "
            + "E_SITEN ST,E_EIGYO EG, E_SC SC  "
            + "WHERE "
            + "SC.A_SITEN_CD = ST.A_SITEN_CD AND "
            + "SC.A_EIGYO_CD = EG.A_EIGYO_CD ";

    /**
     * 検索用の SQL 文3です。
     */
    private static final String SELECT_SQL_3 = "SELECT " + HINT
            + " SC.A_SITEN_CD,ST.A_OPSSBT_CD,ST.A_SITEN_NM, "
            + " SC.A_EIGYO_CD,EG.A_EIGYO_NM, "
            + " SC.A_SC_CD,SC.A_SC_NM,SC.A_GYKKNS_FLG "
            + "FROM "
            + "E_SITEN ST,E_EIGYO EG, E_SC SC,E_USER UR  "
            + "WHERE "
            + "SC.A_SITEN_CD = ST.A_SITEN_CD AND "
            + "SC.A_EIGYO_CD = EG.A_EIGYO_CD AND "
            + "UR.A_TERM_ID = ? AND "
            + "UR.A_USERKBN_CD= ? AND "
            + "((UR.A_SITEN_CD  = SC.A_SITEN_CD AND "
            + "  UR.A_EIGYO_CD  = SC.A_EIGYO_CD AND "
            + "  UR.A_SC_CD     = SC.A_SC_CD) OR "
            + " (UR.A_SITEN_CD  = SC.A_SITEN_CD AND "
            + "  UR.A_EIGYO_CD  = SC.A_EIGYO_CD AND "
            + "  UR.A_SC_CD     = 0) OR "
            + " (UR.A_SITEN_CD  = SC.A_SITEN_CD AND "
            + "  UR.A_EIGYO_CD  = 0 AND "
            + "  UR.A_SC_CD     = 0)) ";

    /**
     * 検索用の SQL 文4です。
     */
    private static final String SELECT_SQL_4 = "SELECT " + HINT
            + " SC.A_SITEN_CD,ST.A_OPSSBT_CD,ST.A_SITEN_NM, "
            + " SC.A_EIGYO_CD,EG.A_EIGYO_NM, "
            + " SC.A_SC_CD,SC.A_SC_NM,SC.A_GYKKNS_FLG "
            + "FROM "
            + "E_SITEN ST,E_EIGYO EG, E_SC SC "
            + "WHERE "
            + "SC.A_SITEN_CD = ST.A_SITEN_CD AND "
            + "SC.A_EIGYO_CD = EG.A_EIGYO_CD ";

    // CWK2-0107 SI3 修正開始
//    /**
//     * 検索用の SQL 文5です。
//     */
//    private static final String SELECT_SQL_5 = "SELECT " + HINT
//            + " KA.A_SITEN_CD,ST.A_OPSSBT_CD,ST.A_SITEN_NM, "
//            + " KA.A_EIGYO_CD,EG.A_EIGYO_NM, "
//            + " KA.A_SC_CD,SC.A_SC_NM,SC.A_GYKKNS_FLG, "
//            + " KA.A_BILL_ID,BL.A_BILL_NM "
//            + "FROM "
//            + "E_SITEN ST,E_EIGYO EG, E_SC SC,E_KIKIBILL BL,E_KTERM_KOAREA KA "
//            + "WHERE "
//            + "KA.A_SITEN_CD = ST.A_SITEN_CD AND "
//            + "KA.A_EIGYO_CD = EG.A_EIGYO_CD AND "
//            + "KA.A_SC_CD = SC.A_SC_CD AND "
//            + "KA.A_BILL_ID = BL.A_BILL_ID AND "
//            + "KA.A_TERM_ID    = ? ";
//
//    /**
//     * 検索用の SQL 文6です。
//     */
//    private static final String SELECT_SQL_6 = "SELECT " + HINT
//            + " KA.A_SITEN_CD,ST.A_OPSSBT_CD,ST.A_SITEN_NM, "
//            + " KA.A_EIGYO_CD,EG.A_EIGYO_NM, "
//            + " KA.A_SC_CD,SC.A_SC_NM,SC.A_GYKKNS_FLG, "
//            + " KA.A_BILL_ID,BL.A_BILL_NM "
//            + "FROM "
//            + "E_SITEN ST,E_EIGYO EG, E_SC SC,E_KIKIBILL BL,E_KTERM_KOAREA KA "
//            + "WHERE "
//            + "KA.A_SITEN_CD = ST.A_SITEN_CD AND "
//            + "KA.A_EIGYO_CD = EG.A_EIGYO_CD AND "
//            + "KA.A_SC_CD = SC.A_SC_CD AND "
//            + "KA.A_BILL_ID = BL.A_BILL_ID AND "
//            + "KA.A_TERM_ID    = ? ";
//
//    /**
//     * 検索用の SQL 文7です。
//     */
//    private static final String SELECT_SQL_7 = "SELECT " + HINT
//            + " KA.A_SITEN_CD,ST.A_OPSSBT_CD,ST.A_SITEN_NM, "
//            + " KA.A_EIGYO_CD,EG.A_EIGYO_NM, "
//            + " KA.A_SC_CD,SC.A_SC_NM,SC.A_GYKKNS_FLG, "
//            + " KA.A_BILL_ID,BL.A_BILL_NM "
//            + "FROM "
//            + "E_SITEN ST,E_EIGYO EG, E_SC SC,E_KIKIBILL BL,E_TS_KOAREA KA "
//            + "WHERE "
//            + "KA.A_SITEN_CD = ST.A_SITEN_CD AND "
//            + "KA.A_EIGYO_CD = EG.A_EIGYO_CD AND "
//            + "KA.A_SC_CD = SC.A_SC_CD AND "
//            + "KA.A_BILL_ID = BL.A_BILL_ID AND "
//            + "KA.A_TERM_ID    = ? AND "
//            + "KA.A_USERKBN_CD = ? ";
//
//    /**
//     * 検索用の SQL 文8です。
//     */
//    private static final String SELECT_SQL_8 = "SELECT " + HINT
//            + " KA.A_SITEN_CD,ST.A_OPSSBT_CD,ST.A_SITEN_NM, "
//            + " KA.A_EIGYO_CD,EG.A_EIGYO_NM, "
//            + " KA.A_SC_CD,SC.A_SC_NM,SC.A_GYKKNS_FLG, "
//            + " KA.A_BILL_ID,BL.A_BILL_NM "
//            + "FROM "
//            + "E_SITEN ST,E_EIGYO EG, E_SC SC,E_KIKIBILL BL,E_OK_KOAREA KA "
//            + "WHERE "
//            + "KA.A_SITEN_CD = ST.A_SITEN_CD AND "
//            + "KA.A_EIGYO_CD = EG.A_EIGYO_CD AND "
//            + "KA.A_SC_CD = SC.A_SC_CD AND "
//            + "KA.A_BILL_ID = BL.A_BILL_ID AND "
//            + "KA.A_TERM_ID = ? ";

    /**
     * 検索用の SQL 文5です。
     */
    private static final String SELECT_SQL_5 = "SELECT " + HINT_EX
            + " KA.A_SITEN_CD,ST.A_OPSSBT_CD,ST.A_SITEN_NM, "
            + " KA.A_EIGYO_CD,EG.A_EIGYO_NM, "
            + " KA.A_SC_CD,SC.A_SC_NM,SC.A_GYKKNS_FLG, "
            + " KA.A_BILL_ID,BL.A_BILL_NM "
            + "FROM "
            + "E_KTERM_KOAREA KA, E_KIKIBILL BL, E_SITEN ST, E_EIGYO EG, E_SC SC "
            + "WHERE "
            + "BL.A_SITEN_CD = ST.A_SITEN_CD AND "
            + "BL.A_EIGYO_CD = EG.A_EIGYO_CD AND "
            + "BL.A_SC_CD = SC.A_SC_CD AND "
            + "KA.A_BILL_ID = BL.A_BILL_ID AND "
            + "KA.A_TERM_ID    = ? ";

    /**
     * 検索用の SQL 文6です。
     */
    private static final String SELECT_SQL_6 = "SELECT " + HINT_EX
            + " KA.A_SITEN_CD,ST.A_OPSSBT_CD,ST.A_SITEN_NM, "
            + " KA.A_EIGYO_CD,EG.A_EIGYO_NM, "
            + " KA.A_SC_CD,SC.A_SC_NM,SC.A_GYKKNS_FLG, "
            + " KA.A_BILL_ID,BL.A_BILL_NM "
            + "FROM "
            + "E_KTERM_KOAREA KA, E_KIKIBILL BL, E_SITEN ST, E_EIGYO EG, E_SC SC "
            + "WHERE "
            + "BL.A_SITEN_CD = ST.A_SITEN_CD AND "
            + "BL.A_EIGYO_CD = EG.A_EIGYO_CD AND "
            + "BL.A_SC_CD = SC.A_SC_CD AND "
            + "KA.A_BILL_ID = BL.A_BILL_ID AND "
            + "KA.A_TERM_ID    = ? ";

    /**
     * 検索用の SQL 文7です。
     */
    private static final String SELECT_SQL_7 = "SELECT " + HINT_EX
            + " KA.A_SITEN_CD,ST.A_OPSSBT_CD,ST.A_SITEN_NM, "
            + " KA.A_EIGYO_CD,EG.A_EIGYO_NM, "
            + " KA.A_SC_CD,SC.A_SC_NM,SC.A_GYKKNS_FLG, "
            + " KA.A_BILL_ID,BL.A_BILL_NM "
            + "FROM "
            + "E_TS_KOAREA KA, E_KIKIBILL BL, E_SITEN ST, E_EIGYO EG, E_SC SC "
            + "WHERE "
            + "BL.A_SITEN_CD = ST.A_SITEN_CD AND "
            + "BL.A_EIGYO_CD = EG.A_EIGYO_CD AND "
            + "BL.A_SC_CD = SC.A_SC_CD AND "
            + "KA.A_BILL_ID = BL.A_BILL_ID AND "
            + "KA.A_TERM_ID    = ? AND "
            + "KA.A_USERKBN_CD = ? ";

    /**
     * 検索用の SQL 文8です。
     */
    private static final String SELECT_SQL_8 = "SELECT " + HINT_EX
            + " KA.A_SITEN_CD,ST.A_OPSSBT_CD,ST.A_SITEN_NM, "
            + " KA.A_EIGYO_CD,EG.A_EIGYO_NM, "
            + " KA.A_SC_CD,SC.A_SC_NM,SC.A_GYKKNS_FLG, "
            + " KA.A_BILL_ID,BL.A_BILL_NM "
            + "FROM "
            + "E_OK_KOAREA KA, E_KIKIBILL BL, E_SITEN ST, E_EIGYO EG, E_SC SC "
            + "WHERE "
            + "BL.A_SITEN_CD = ST.A_SITEN_CD AND "
            + "BL.A_EIGYO_CD = EG.A_EIGYO_CD AND "
            + "BL.A_SC_CD = SC.A_SC_CD AND "
            + "KA.A_BILL_ID = BL.A_BILL_ID AND "
            + "KA.A_TERM_ID = ? ";
    // CWK2-0107 SI3 修正終了

    /**
     * ORDER BY1です。
     */
    private static final String ORDER_BY_1 = "ORDER BY "
        + "SC.A_SITEN_CD, SC.A_EIGYO_CD, SC.A_SC_CD ";

    /**
     * ORDER BY2です。
     */
    private static final String ORDER_BY_2 = "ORDER BY "
        + "KA.A_SITEN_CD, KA.A_EIGYO_CD, KA.A_SC_CD, KA.A_BILL_ID ";

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List result = null;

        try {
            EPCContactListAreaGetBO req = (EPCContactListAreaGetBO) bo;

            int pattern = req.getSrchPattern();
            String sql = null;
            boolean billFlg = false;

            if (pattern == 1) {
                sql = SELECT_SQL_1;
            } else if (pattern == 2) {
                sql = SELECT_SQL_2;
            } else if (pattern == 3) {
                sql = SELECT_SQL_3;
            } else if (pattern == 4) {
                sql = SELECT_SQL_4;
            } else if (pattern == 5) {
                sql = SELECT_SQL_5;
                billFlg = true;
            } else if (pattern == 6) {
                sql = SELECT_SQL_6;
                billFlg = true;
            } else if (pattern == 7) {
                sql = SELECT_SQL_7;
                billFlg = true;
            } else if (pattern == 8) {
                sql = SELECT_SQL_8;
                billFlg = true;
            } else {
                return null;
            }

            // 東西フラグがfalseの場合のみ、自OPC区分を条件に加える
            if (!req.isAllOpcFlg()) {
                sql = sql + " AND ST.A_OPSSBT_CD = " + req.getOpcSbtCd() + " ";
            }

            if (req.getGykknsFlg() != NullValueConstants.INT_NULL) {
                sql = sql + " AND SC.A_GYKKNS_FLG = " + req.getGykknsFlg() + " ";
            }

            if (req.isInvalidDataGetFlg()) {
                sql = sql
                    + "AND ST.A_SITEN_RID IN "
                    + "(SELECT TO_NUMBER(SUBSTR(MAX(TO_CHAR(A_GENYOU_FLG) "
                    + "|| TO_CHAR(A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') "
                    // CWK2-0153FC 修正行
//                    + "|| TO_CHAR(A_SITEN_RID)),16)) As A_SITEN_RID "
                    + "|| TO_CHAR(A_SITEN_RID, '0000000000000000')),16)) As A_SITEN_RID "
                    + "FROM E_SITEN WHERE A_GENYOU_FLG = 1 "
                    // CWK2-0153FC 修正行
//                    + "OR (A_YUKO_FROM_DT < A_YUKO_END_DT AND A_YUKO_FROM_DT < sysdate) "
                    + "OR A_YUKO_FROM_DT < SYSDATE "
                    + "GROUP BY A_SITEN_CD) "
                    + "AND EG.A_EIGYO_RID IN "
                    + "(SELECT TO_NUMBER(SUBSTR(MAX(TO_CHAR(A_GENYOU_FLG) "
                    + "|| TO_CHAR(A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') "
                    // CWK2-0153FC 修正行
//                    + "|| TO_CHAR(A_EIGYO_RID)),16)) As A_EIGYO_RID "
                    + "|| TO_CHAR(A_EIGYO_RID, '0000000000000000')),16)) As A_EIGYO_RID "
                    + "FROM E_EIGYO WHERE A_GENYOU_FLG = 1 "
                    // CWK2-0153FC 修正行
//                    + "OR (A_YUKO_FROM_DT < A_YUKO_END_DT AND A_YUKO_FROM_DT < sysdate) "
                    + "OR A_YUKO_FROM_DT < SYSDATE "
                    + "GROUP BY A_EIGYO_CD) "
                    + "AND SC.A_SC_RID IN "
                    + "(SELECT TO_NUMBER(SUBSTR(MAX(TO_CHAR(A_GENYOU_FLG) "
                    + "|| TO_CHAR(A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') "
                    // CWK2-0153FC 修正行
//                    + "|| TO_CHAR(A_SC_RID)),16)) As A_SC_RID "
                    + "|| TO_CHAR(A_SC_RID, '0000000000000000')),16)) As A_SC_RID "
                    + "FROM E_SC WHERE A_GENYOU_FLG = 1 "
                    // CWK2-0153FC 修正行
//                    + "OR (A_YUKO_FROM_DT < A_YUKO_END_DT AND A_YUKO_FROM_DT < sysdate) "
                    + "OR A_YUKO_FROM_DT < SYSDATE "
                    + "GROUP BY A_SC_CD) ";
            } else {
                sql = sql
                    + "AND ST.A_GENYOU_FLG = 1 "
                    + "AND EG.A_GENYOU_FLG = 1 "
                    + "AND SC.A_GENYOU_FLG = 1 ";
            }

            // order by句を設定します。
            if (pattern == 1
                    || pattern == 2
                    || pattern == 3
                    || pattern == 4) {

                sql = sql + ORDER_BY_1;

            } else if (pattern == 5
                        || pattern == 6
                        || pattern == 7
                        || pattern == 8) {

                if (req.isInvalidDataGetFlg()) {
                    sql = sql
                        + "AND BL.A_BILL_RID IN "
                        + "(SELECT TO_NUMBER(SUBSTR(MAX(TO_CHAR(A_GENYOU_FLG) "
                        + "|| TO_CHAR(A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') "
                        // CWK2-0153FC 修正行
//                        + "|| TO_CHAR(A_BILL_RID)),16)) As A_BILL_RID "
                        + "|| TO_CHAR(A_BILL_RID, '0000000000000000')),16)) As A_BILL_RID "
                        + "FROM E_KIKIBILL WHERE A_GENYOU_FLG = 1 "
                        // CWK2-0153FC 修正行
//                        + "OR (A_YUKO_FROM_DT < A_YUKO_END_DT AND A_YUKO_FROM_DT < sysdate) "
                        + "OR A_YUKO_FROM_DT < SYSDATE "
                        + "GROUP BY A_BILL_ID) ";
                } else {
                    sql = sql
                        + "AND BL.A_GENYOU_FLG = 1 ";
                }

                sql = sql + ORDER_BY_2;

            } else {

                return null;
            }

            pstmt = conn.prepareStatement(sql);

            if (pattern == 3) {
                pstmt.setString(1, req.getTermId());
                pstmt.setInt(2, req.getUserKbnCd());
            } else if (pattern == 5) {
                pstmt.setString(1, req.getTermId());
            } else if (pattern == 6) {
                pstmt.setString(1, req.getTermId());
            } else if (pattern == 7) {
                pstmt.setString(1, req.getTermId());
                pstmt.setInt(2, req.getUserKbnCd());
            } else if (pattern == 8) {
                pstmt.setString(1, req.getTermId());
            }

            rs = pstmt.executeQuery();
            result = new ArrayList();

            while (rs.next()) {

                // １レコード分の検索結果をMapにセットします
                Map row = new HashMap();

                row.put(EPCContactListAreaGetBO.SITEN_CD, new Integer(rs.getInt("A_SITEN_CD")));
                row.put(EPCContactListAreaGetBO.OPSSBT_CD, new Integer(rs.getInt("A_OPSSBT_CD")));
                row.put(EPCContactListAreaGetBO.SITEN_NM, rs.getString("A_SITEN_NM"));
                row.put(EPCContactListAreaGetBO.EIGYO_CD, new Integer(rs.getInt("A_EIGYO_CD")));
                row.put(EPCContactListAreaGetBO.EIGYO_NM, rs.getString("A_EIGYO_NM"));
                row.put(EPCContactListAreaGetBO.SC_CD, new Integer(rs.getInt("A_SC_CD")));
                row.put(EPCContactListAreaGetBO.SC_NM, rs.getString("A_SC_NM"));
                row.put(EPCContactListAreaGetBO.GYKKNS_FLG, new Integer(rs.getInt("A_GYKKNS_FLG")));
                if (billFlg) {
                    row.put(EPCContactListAreaGetBO.BILL_ID, rs.getString("A_BILL_ID"));
                    row.put(EPCContactListAreaGetBO.BILL_NM, rs.getString("A_BILL_NM"));
                }

                // セットが完了したMapをリストに追加します
                result.add(row);

            }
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

        return result;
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
 * $Log: EPCContactListAreaGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
