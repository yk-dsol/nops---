package jp.co.ntt_f.ops.common.bizcomponent.contact;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TaiouSotiSbtCdConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備情報検索データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/03/23 CWK2-0184 SI3 SQL改善対応対応。
 *            2012/07/20 故障管理ID:0001477 対応</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照 初版
 * @author 2006/03/23 梅崎 聡 CWK2-0184 SI3 SQL改善対応
 * @author 2012/07/20 京谷 和浩 故障管理ID:0001477 対応
 */
public class SComContactListGetNopsMakerDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComContactListGetNopsMakerDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備情報検索DAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "SComContactListGetNopsMakerDAO");

    // CWK2-0184 SI3 修正開始
    /**
     * ヒント句2です。
     */
    private static final String HINT2 =
                    DBUtil.createSelHint("USE_NL(A B) INDEX(A E_SOTI_N2) INDEX_SS(B E_KIKIBILL_N5)",
                                         "SComContactListGetNopsMakerDAO");

    /**
     * ヒント句3です。
     */
    private static final String HINT3 =
                    DBUtil.createSelHint("USE_NL(A B) INDEX(A E_XFERUNIT_N2) INDEX_SS(B E_KIKIBILL_N5)",
                                         "SComContactListGetNopsMakerDAO");
    // CWK2-0184 SI3 修正終了

    /**
     * 監視装置情報検索用の SQL 文です。
     */
    // CWK2-0184 SI3 修正開始
//  private static final String SELECT_SQL1 = "SELECT " + HINT + "DISTINCT "
    private static final String SELECT_SQL1 = "SELECT " + HINT2 + "DISTINCT "
    // CWK2-0184 SI3 修正終了
            + "A.A_SOTI_ID as A_SOTI_ID, "      // 監視装置ＩＤ
            + "A.A_EIGYO_CD as A_EIGYO_CD, "    // 県域支店ＣＤ
            + TaiouSotiSbtCdConstants.E_SOTI + " as TAIOU_SOTI_SBT_CD, "    // 対応種別ＣＤ = 監視装置
            + "'' as A_SETUBI_ID "               // 設備ＩＤ
            + "FROM E_SOTI A, E_KIKIBILL B "
            + "WHERE "
            + "A.A_BILL_ID = B.A_BILL_ID "
            + "AND A.A_GENYOU_FLG = 1 "
            + "AND B.A_GENYOU_FLG = 1 ";

    /**
     * センタ接続装置検索用の SQL 文です。
     */
    private static final String SELECT_SQL2 = "SELECT " + HINT + "DISTINCT "
            + "A.A_CENTER_DIV_ID as A_SOTI_ID, "    // センタ接続装置ＩＤ
            + "'' as A_EIGYO_CD, "                  // 県域支店ＣＤ
            + TaiouSotiSbtCdConstants.E_CENTER_DIV + " as TAIOU_SOTI_SBT_CD, "  // 対応種別ＣＤ = センタ接続装置
            + "A.A_SETUBI_ID as A_SETUBI_ID "       // 設備ＩＤ
            + "FROM E_CENTER_DIV A, E_KIKIBILL B "
            + "WHERE "
            + "A.A_BILL_ID = B.A_BILL_ID "
            + "AND A.A_GENYOU_FLG = 1 "
            + "AND B.A_GENYOU_FLG = 1 ";

    /**
     * 情報転送装置検索用の SQL 文です。
     */
    private static final String SELECT_SQL3 = "SELECT " + HINT + "DISTINCT "
            + "A.A_XFER_ID as A_SOTI_ID, "      // 情報転送装置ＩＤ
            + "'' as A_EIGYO_CD , "             // 県域支店ＣＤ
            + TaiouSotiSbtCdConstants.E_XFER + " as TAIOU_SOTI_SBT_CD, "    // 対応種別ＣＤ = 情報転送装置
            + "A.A_SETUBI_ID as A_SETUBI_ID "   // 設備ＩＤ
            + "FROM E_XFER A, E_KIKIBILL B "
            + "WHERE "
            + "A.A_BILL_ID = B.A_BILL_ID "
            + "AND A.A_GENYOU_FLG = 1 "
            + "AND B.A_GENYOU_FLG = 1 ";

    /**
     * 情報転送装置ユニット検索用の SQL 文です。
     */
    // CWK2-0184 SI3 修正開始
//  private static final String SELECT_SQL4 = "SELECT " + HINT + "DISTINCT "
    private static final String SELECT_SQL4 = "SELECT " + HINT3 + "DISTINCT "
    // CWK2-0184 SI3 修正終了
            + "A.A_XFERUNIT_ID as A_SOTI_ID, "  // 情報転送装置ユニットＩＤ
            + "'' as A_EIGYO_CD, "              // 県域支店ＣＤ
            + TaiouSotiSbtCdConstants.E_XFERUNIT + " as TAIOU_SOTI_SBT_CD, "    // 対応種別ＣＤ = 情報転送装置ユニット
            + "A.A_SETUBI_ID as A_SETUBI_ID "   // 設備ＩＤ
            + "FROM E_XFERUNIT A, E_KIKIBILL B "
            + "WHERE "
            + "A.A_BILL_ID = B.A_BILL_ID "
            + "AND A.A_GENYOU_FLG = 1 "
            + "AND B.A_GENYOU_FLG = 1 ";

    /**
     * 簡易ＲＥ検索用の SQL 文です。
     */
    private static final String SELECT_SQL5 = "SELECT " + HINT + "DISTINCT "
            + "A.A_KANNIRE_ID as A_SOTI_ID, "   // 簡易ＲＥＩＤ
            + "'' as A_EIGYO_CD, "              // 県域支店ＣＤ
            + TaiouSotiSbtCdConstants.E_KANNIRE + " as TAIOU_SOTI_SBT_CD, " // 対応種別ＣＤ = 簡易ＲＥ
            + "A.A_SETUBI_ID as A_SETUBI_ID "   // 設備ＩＤ
            + "FROM E_KANNIRE A, E_KIKIBILL B "
            + "WHERE "
            + "A.A_BILL_ID = B.A_BILL_ID "
            + "AND A.A_GENYOU_FLG = 1 "
            + "AND B.A_GENYOU_FLG = 1 ";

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
        String sql = null;
        ArrayList lst = new ArrayList();
        ArrayList allLst = new ArrayList();
        HashMap record  = null;

        // リクエストを取得
        SComContactListGetNopsMakerReqBO req = (SComContactListGetNopsMakerReqBO)bo;

        try {

            // テーブル情報です。
            String[] tabelLst =
                {SELECT_SQL1, SELECT_SQL2, SELECT_SQL3, SELECT_SQL4, SELECT_SQL5};
            // 装置カラム名称です。
            String[] columnLst =
                {"A.A_SOTI_ID", "A.A_CENTER_DIV_ID", "A.A_XFER_ID", "A.A_XFERUNIT_ID", "A.A_KANNIRE_ID"};

            for (int i = 0; i < 5; i++) {
                // SQLです。
                sql = tabelLst[i];
                // SQLを作ります。
                if (req.getSitenCd() != NullValueConstants.INT_NULL) {
                    sql = sql + "AND B.A_SITEN_CD = " + req.getSitenCd() + " ";
                }
                if (req.getEigyoCd() != NullValueConstants.INT_NULL) {
                    sql = sql + "AND B.A_EIGYO_CD = " + req.getEigyoCd() + " ";
                }
                if (req.getScCd() != NullValueConstants.INT_NULL) {
                    sql = sql + "AND B.A_SC_CD = " + req.getScCd() + " ";
                }
                if (req.getBillId() != null) {
                    sql = sql + "AND LTRIM(RTRIM(B.A_BILL_ID)) = LTRIM(RTRIM('" + req.getBillId() + "')) ";
                }
                if (req.getFloorCd() != NullValueConstants.INT_NULL) {
                    sql = sql + "AND A.A_FLOOR_CD = " + req.getFloorCd() + " ";
                }
                if (req.getSetubiId() != null) {
                    sql = sql + "AND LTRIM(RTRIM(" + columnLst[i] + ")) = LTRIM(RTRIM('" + req.getSetubiId() + "')) ";
                }

                // SQLを実行
                pstmt = conn.prepareStatement(sql);
                rs = pstmt.executeQuery();

                // リストを初期化します。
                lst.clear();

                // 検索結果をBOに格納
                while (rs.next()) {
                    record = new HashMap();
                    record.put(SComContactListGetNopsMakerReqBO.SOTI_ID, rs.getString("A_SOTI_ID"));
                    record.put(SComContactListGetNopsMakerReqBO.EIGYO_CD, rs.getString("A_EIGYO_CD"));
                    record.put(SComContactListGetNopsMakerReqBO.TAIOU_SOTI_SBT_CD, rs.getString("TAIOU_SOTI_SBT_CD"));
                    record.put(SComContactListGetNopsMakerReqBO.SETUBI_ID, rs.getString("A_SETUBI_ID"));
                    // リストに検索結果を1件追加します。
                    lst.add(record);
                }
                // 検索結果を格納します。
                allLst.addAll(lst);
                // 故障管理ID:0001477 追加開始
                if (rs != null) {
                    try {
                        rs.close();
                    } catch (SQLException e) {
                        writeWarningLog(req.getUserId(), e);
                    }
                }
                if (pstmt != null) {
                    try {
                        pstmt.close();
                    } catch (SQLException e) {
                        writeWarningLog(req.getUserId(), e);
                    }
                }
                // 故障管理ID:0001477 追加終了
            }


        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
        }
        return allLst;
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
 * $Log: SComContactListGetNopsMakerDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
