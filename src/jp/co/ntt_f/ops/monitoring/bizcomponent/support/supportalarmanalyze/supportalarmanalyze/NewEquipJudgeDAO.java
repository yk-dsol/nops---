package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
//CWK2-0287PT2 追加開始
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
//CWK2-0287PT2 追加終了
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
//CWK2-0287PT2 追加
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 新設中設備判定DAOです。</p>
 * <p>[詳 細] 新設中設備判定処理する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/28 CWK2-0161SP 対応。
 *            2006/07/11 CWK2-0287PT2 対応。
 *            2006/12/27 v2_2-20 対応。
 *            2007/02/27 v2_2-20 2007/02/13お客様調整結果反映。
 *            2007/03/23 CW22-0235SI 修正。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福 初版
 * @author 2006/06/28 藤本 勇人 CWK2-0161SP 対応
 * @author 2006/07/11 内海 淳 CWK2-0287PT2 対応
 * @author 2006/12/27 寺下 真理子 v2_2-20 対応
 * @author 2007/02/27 寺下 真理子 v2_2-20 2007/02/13お客様調整結果反映
 * @author 2007/03/23 寺下 真理子 CW22-0235SI 修正
 */
public class NewEquipJudgeDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NewEquipJudgeDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "新設中設備判定DAO";

    //CWK2-0287PT2 追加開始
    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(NewEquipJudgeDAO.class);
    //CWK2-0287PT2 追加終了

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    //  CWK2-0161SP 修正開始
    //private static final String RELEASE_ERROR = "LZ00102";
    private static final String RELEASE_ERROR = "LZ00110";
    //  CWK2-0161SP 修正終了

    /**
     * ヒント句です。
     */
    //v2_2-20 修正開始
    //private static final String HINT = DBUtil.createSelHint("", "NewEquipJudgeDAO");
    private static final String HINT = DBUtil.createSelHint(
            // CW22-0235SI 修正開始
            //"INDEX(A E_TS_KOAREA_N1) INDEX(B E_TS_KAN_SET_SISN_N1) INDEX(C E_TS_SIN_KAN_SNAPS22_N1)",
            "INDEX(A E_TS_KOAREA_N1) INDEX(B E_TS_KAN_SET_SISN_N1) INDEX(C E_TS_SIN_SET_KANS22_N1)",
            // CW22-0235SI 修正終了
            "NewEquipJudgeDAO");
    //v2_2-20 修正終了

    //CWK2-0287PT2 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT_SINSETU_KANSI
            //v2_2-20 修正開始
            //= DBUtil.createSelHint("INDEX(E_SINSETU_KANSI E_SINSETU_KANSI_N2)", "NewEquipJudgeDAO");
            // CW22-0235SI 修正開始
            //= DBUtil.createSelHint("INDEX(E_SINSETU_KANSI_SNAPS22 E_SINSETU_KANSI_SNAPS22_N2)", "NewEquipJudgeDAO");
            = DBUtil.createSelHint("INDEX(E_SINSETU_KANSIS22 E_SINSETU_KANSIS22_N1)", "NewEquipJudgeDAO");
            // CW22-0235SI 修正終了
            //v2_2-20 修正終了
    //CWK2-0287PT2 追加終了

    //CWK2-0287PT2 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT_SC
            = DBUtil.createSelHint("INDEX(E_SC E_SC_P)", "NewEquipJudgeDAO");
    //CWK2-0287PT2 追加終了

    //CWK2-0287PT2 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT_SISNKAI
            = DBUtil.createSelHint("INDEX(E_SISNKAI E_SISNKAI_P)", "NewEquipJudgeDAO");
    //CWK2-0287PT2 追加終了

    //CWK2-0287PT2 削除開始
    ///**
    // * 検索用の SQL 文です。
    // */
    //private static final String SELECT_SQL =
    //    "SELECT " + HINT + " "
    //        + "(SELECT "
    //            + "COUNT(*) AS SINSETU_CNT "
    //        + "FROM "
    //            + "E_TS_SIN_SET_KAN "
    //        + "WHERE "
    //            + "A_SOTI_ID = ? AND "
    //            + "A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER + ") "
    //        + "+ "
    //        + "(SELECT "
    //            + "COUNT(*) AS SINSETU_CNT "
    //        + "FROM "
    //            + "E_SINSETU_KANSI "
    //        + "WHERE "
    //            + "A_SOTI_ID = ?) AS SINSETU_CNT "
    //    + "FROM "
    //        + "DUAL";
    //CWK2-0287PT2 削除終了

    //CWK2-0287PT2 追加開始
    /**
     * 検索用(新設中設備監視設定)の SQL 文です。
     */
    private static final String SELECT_SQL_SINSETU_KANSI =
        //v2_2-20 修正開始
        //"SELECT " + HINT_SINSETU_KANSI + " "
        //    + "COUNT(*) AS SINSETU_CNT "
        //+ "FROM "
        //    + "E_SINSETU_KANSI "
        //+ "WHERE "
        //    + "(A_SOTI_ID = ? "
        //    + "OR A_SETTEI_CD = " + SetteiCdConstants.ALL + ")";

        "SELECT " + HINT_SINSETU_KANSI + " "
        + "COUNT(A_SOTI_ID) AS SINSETU_CNT "
        + "FROM "
        // CW22-0235SI 修正開始
        //+ "E_SINSETU_KANSI_SNAPS22 "
        + "E_SINSETU_KANSIS22 "
        // CW22-0235SI 修正開始
        + "WHERE "
        //v2_2-20 2007/02/13お客様調整結果反映 修正開始
        //+ "(A_SOTI_ID = ? "
        //+ "AND A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + ")";
        + "A_SOTI_ID = ?";
        //v2_2-20 2007/02/13お客様調整結果反映 修正終了
        //  v2_2-20 修正終了
    //CWK2-0287PT2 追加終了

    //CWK2-0287PT2 追加開始
    /**
     * 検索用(対象設定用新設中設備監視設定)の SQL 文です。
     */
    private static final String SELECT_SQL_TS_SIN_SET_KAN =
        //v2_2-20 修正開始
        //"SELECT " + HINT + " "
        //+ "COUNT(*) AS SINSETU_CNT "
        //+ "FROM "
        //    + "E_TS_KOAREA A , E_TS_KAN_SET_SISN B, E_TS_SIN_SET_KAN C "
        //+ "WHERE A.A_BILL_ID = ? "
        //+ "AND A.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER + " "
        //+ "AND B.A_TERM_ID = A.A_TERM_ID "
        //+ "AND B.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER + " "
        //+ "AND (B.A_SISNKAI_CD = ? OR B.A_SETTEI_CD = " + SetteiCdConstants.ALL + ") "
        //+ "AND C.A_TERM_ID = A.A_TERM_ID "
        //+ "AND C.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER + " "
        //+ "AND (C.A_SOTI_ID = ? OR C.A_SETTEI_CD = " + SetteiCdConstants.ALL + ")";
        "SELECT " + HINT + " "
            + "COUNT(A.A_BILL_ID) AS SINSETU_CNT "
        + "FROM "
            // CW22-0235SI 修正開始
            //+ "E_TS_KOAREA A , E_TS_KAN_SET_SISN B, E_TS_SIN_SET_KAN_SNAPS22 C "
            + "E_TS_KOAREA A , E_TS_KAN_SET_SISN B, E_TS_SIN_SET_KANS22 C "
            // CW22-0235SI 修正終了
        + "WHERE A.A_BILL_ID = ? "
        + "AND A.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER + " "
        + "AND B.A_TERM_ID = A.A_TERM_ID "
        + "AND B.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER + " "
        //+ "AND (B.A_SISNKAI_CD = ? OR B.A_SETTEI_CD = " + SetteiCdConstants.ALL + ") "
        //+ "AND C.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER + " "
        //+ "AND (C.A_SOTI_ID = ? OR C.A_SETTEI_CD = " + SetteiCdConstants.ALL + ")";
        //v2_2-20 2007/02/13お客様調整結果反映 修正開始
        //+ "AND (B.A_SISNKAI_CD = ? AND B.A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + ") "
        //+ "AND C.A_TERM_ID = A.A_TERM_ID "
        //+ "AND (C.A_SOTI_ID = ? AND C.A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + ")";
        + "AND (B.A_SISNKAI_CD = ? OR B.A_SETTEI_CD = " + SetteiCdConstants.ALL + ") "
        + "AND C.A_TERM_ID = A.A_TERM_ID "
        + "AND C.A_SOTI_ID = ?"
        + "AND C.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER + " ";
        // v2_2-20 2007/02/13お客様調整結果反映 修正終了
        //v2_2-20 修正終了
    //CWK2-0287PT2 追加終了

    //CWK2-0287PT2 追加開始
    /**
     * 検索用(サービスセンタ業拡判定)の SQL 文です。
     */
    private static final String SELECT_SQL_SC_GYK =
        "SELECT " + HINT_SC + " "
            + "A_SC_RID "
        + "FROM "
            + "E_SC "
        + "WHERE "
            + "A_SC_RID = ? AND "
            + "A_GYKKNS_FLG = " + GykFlgConstants.FLAG_OFF;
    //CWK2-0287PT2 追加終了

    //CWK2-0287PT2 追加開始
    /**
     * 検索用(資産管理会社業拡判定)の SQL 文です。
     */
    private static final String SELECT_SQL_SISNKAI_GYK =
        "SELECT " + HINT_SISNKAI + " "
            + "A_SISNKAI_RID "
        + "FROM "
            + "E_SISNKAI "
        + "WHERE "
            + "A_SISNKAI_RID = ? AND "
            + "A_GYK_FLG = " + GykFlgConstants.FLAG_OFF;
    //CWK2-0287PT2 追加終了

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

        if (MHH.isDebug()) {
            MHH.debug("■start NewEquipJudgeDAO■");
        }

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();
        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();

        NewEquipAnalyzeBO newBo = (NewEquipAnalyzeBO)bo;
        try {
            //CWK2-0287PT2 修正開始
            //pstmt = conn.prepareStatement(SELECT_SQL);
            //pstmt.setString(1, newBo.getSotiId());
            //pstmt.setString(2, newBo.getSotiId());
            //rs = pstmt.executeQuery();
            //while (rs.next()) {
            //    NewEquipAnalyzeBO row = new NewEquipAnalyzeBO();
            //    row.setKensakukeka(Integer.toString(rs.getInt("SINSETU_CNT")));
            //    lst.add(row);
            //}
            NewEquipAnalyzeBO row = new NewEquipAnalyzeBO();
            int ikekka = 0;

            // 新設中設備監視設定 検索
            pstmt = conn.prepareStatement(SELECT_SQL_SINSETU_KANSI);
            pstmt.setString(1, newBo.getSotiId());
            rs = pstmt.executeQuery();
            if (rs.next()) {
                if (MHH.isDebug()) {
                    MHH.debug("□SINSETU_KANSI:" + rs.getInt("SINSETU_CNT") + "□");
                }
                ikekka += rs.getInt("SINSETU_CNT");
            }
            // サービスセンタ、資産管理会社の業拡判定。
            //v2_2-20 修正開始
            //if (ikekka > 0
            //        && (!scCheck(conn, newBo.getScRid())
            //        || !sisnkaiCheck(conn, newBo.getSisnkaiRid()))) {
            //    ikekka = 0;
            //}

            //v2_2-20 2007/02/13お客様調整結果反映 修正開始
            //if (ikekka == 0
            //        && (!scCheck(conn, newBo.getScRid())
            //                || !sisnkaiCheck(conn, newBo.getSisnkaiRid()))) {
            //    //対象外にする。
            //    ikekka++;
            //}

            if (ikekka > 0
                    && (!scCheck(conn, newBo.getScRid())
                            || !sisnkaiCheck(conn, newBo.getSisnkaiRid()))) {
                //対象にする。
                ikekka = 0;
            }
            //v2_2-20 2007/02/13お客様調整結果反映 修正終了
            //v2_2-20 修正終了

            if (MHH.isDebug()) {
                MHH.debug("□□ikekka:" + ikekka + "□□");
            }

            //v2_2-20 追加開始
            //対象外の場合、
            //if (ikekka == 0) {
            //v2_2-20 2007/02/13お客様調整結果反映 修正開始
            //if (ikekka != 0) {
            if (ikekka == 0) {
            //v2_2-20 2007/02/13お客様調整結果反映 修正終了
            //v2_2-20 追加終了
                // 対象設定用新設中設備監視設定 検索
                pstmt = conn.prepareStatement(SELECT_SQL_TS_SIN_SET_KAN);
                pstmt.setString(1, newBo.getBillId());
                pstmt.setInt(2, newBo.getSisnkaiCd());
                pstmt.setString(3, newBo.getSotiId());
                rs = pstmt.executeQuery();
                if (rs.next()) {
                    if (MHH.isDebug()) {
                        MHH.debug("□TS_SIN_SET_KAN:" + rs.getInt("SINSETU_CNT") + "□");
                    }
                    //v2_2-20 修正開始
                    //ikekka += rs.getInt("SINSETU_CNT");
                    ikekka = rs.getInt("SINSETU_CNT");
                    //v2_2-20 修正終了
                }

                if (MHH.isDebug()) {
                    MHH.debug("□□ikekka:" + ikekka + "□□");
                }
            }

            row.setKensakukeka(Integer.toString(ikekka));
            lst.add(row);
            //CWK2-0287PT2 修正終了
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    log.writeWarningLog(e, FUNCTION_NAME, RELEASE_ERROR);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    log.writeWarningLog(e, FUNCTION_NAME, RELEASE_ERROR);
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("■end NewEquipJudgeDAO■");
        }

        return lst;
    }

    //CWK2-0287PT2 追加開始
    /**
     * <p>[概 要] サービスセンタ業拡判定なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param scRid サービスセンタ履歴ＩＤ
     * @return 業拡判定結果 true:業拡設備無し false:業拡設備有り
     * @throws SQLException データベースアクセスエラーの場合
     */
    private boolean scCheck(DBConnection conn, long scRid)
            throws SQLException {

        boolean gykCheck = false;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();

        try {
            pstmt = conn.prepareStatement(SELECT_SQL_SC_GYK);
            pstmt.setLong(1, scRid);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                gykCheck = true;
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    log.writeWarningLog(e, FUNCTION_NAME, RELEASE_ERROR);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    log.writeWarningLog(e, FUNCTION_NAME, RELEASE_ERROR);
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("□scCheck:" + gykCheck + "□");
        }

        return gykCheck;
    }
    //CWK2-0287PT2 追加終了

    //CWK2-0287PT2 追加開始
    /**
     * <p>[概 要] 資産管理会社業拡判定なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param sisnkaiRid 資産管理会社履歴ＩＤ
     * @return 業拡判定結果 true:業拡設備無し false:業拡設備有り
     * @throws SQLException データベースアクセスエラーの場合
     */
    private boolean sisnkaiCheck(DBConnection conn, long sisnkaiRid)
            throws SQLException {

        boolean gykCheck = false;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();

        try {
            pstmt = conn.prepareStatement(SELECT_SQL_SISNKAI_GYK);
            pstmt.setLong(1, sisnkaiRid);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                gykCheck = true;
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    log.writeWarningLog(e, FUNCTION_NAME, RELEASE_ERROR);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    log.writeWarningLog(e, FUNCTION_NAME, RELEASE_ERROR);
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("□sisnkaiCheck:" + gykCheck + "□");
        }

        return gykCheck;
    }
    //CWK2-0287PT2 追加終了

}

/*
 * $Log: NewEquipJudgeDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
