package jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.message.cs.common.SComMonitorCooperDataBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル情報取得のためのデータベースアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/03/16 CWK2-0143SI3 SQL改善対応。
 *            2006/06/13 CWK2-0153FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学 初版
 * @author 2006/03/16 梅崎 聡 CWK2-0143SI3 SQL改善対応
 * @author 2006/06/13 山口 優 CWK2-0153FC コンボリスト作成時バグ対応
 */
public class SComBillDataDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComBillDataDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル情報取得";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    // CWK2-0143 SI3 修正開始
//  /**
//   * ヒント句です。
//   */
//  private static final String HINT = DBUtil.createSelHint("",
//          "SComBillDataDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
            "PUSH_SUBQ USE_NL(B C E) INDEX(C E_MULTIPURP_CODE_N1) INDEX(B E_KIKIBILL_N9)",
            "SComBillDataDAO");
    // CWK2-0143 SI3 修正終了

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT " + HINT
            + "B.A_BILL_ID, B.A_BILL_NM, B.A_BILL_KNM, B.A_BLRANK_CD, C.A_CODE_PROP_NM "
            + "FROM E_KIKIBILL B,E_MULTIPURP_CODE C "
            + "WHERE "
            + "B.A_SITEN_CD = ? "
            + "AND B.A_EIGYO_CD = ? "
            + "AND B.A_SC_CD = ? "
            + "AND C.A_MULTCODE_ID = '002013' "
            + "AND C.A_CODE_PROP = B.A_BLRANK_CD ";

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
        ArrayList result = null;

        try {
            SComMonitorCooperDataBO req = (SComMonitorCooperDataBO) bo;

            // ビルＩＤが指定されている場合は単一レコードを取得する
            String sql = SELECT_SQL;
            if (req.getBillKeyId() != null) {
                sql = sql + "AND B.A_BILL_ID = '" + req.getBillKeyId() + "' ";
            }

            // 現用でないデータも検索するか
            if (req.isInvalidDataGetFlg()) {
                sql = sql
                + "AND B.A_BILL_RID IN "
                // CWK2-0143 SI3 修正開始
//              + "(SELECT TO_NUMBER(SUBSTR(MAX(TO_CHAR(A_GENYOU_FLG) "
                + "(SELECT "
                + "/*+ FULL(E_KIKIBILL) */ "
                + "TO_NUMBER(SUBSTR(MAX(TO_CHAR(A_GENYOU_FLG) "
                // CWK2-0143 SI3 修正終了
                + "|| TO_CHAR(A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') "
                // CWK2-0153FC 修正行
//                + "|| TO_CHAR(A_BILL_RID)),16)) As A_BILL_RID "
                + "|| TO_CHAR(A_BILL_RID, '0000000000000000')),16)) As A_BILL_RID "
                + "FROM E_KIKIBILL WHERE A_GENYOU_FLG = 1 "
                // CWK2-0153FC 修正行
//                + "OR (A_YUKO_FROM_DT < A_YUKO_END_DT AND A_YUKO_FROM_DT < sysdate) "
                + "OR A_YUKO_FROM_DT < SYSDATE "
                + "GROUP BY A_BILL_ID) ";
            } else {
                sql = sql + "AND B.A_GENYOU_FLG = 1 ";
            }

            sql = sql + " ORDER BY B.A_BILL_ID";

            pstmt = conn.prepareStatement(sql);

            // ブロック支店CD
            int sitenCd = req.getSitenKeyCd();
            // 県域支店CD
            int eigyoCd = req.getEigyoKeyCd();
            // サービスセンタコード
            int servcntCd = req.getScKeyCd();

            pstmt.setInt(1, sitenCd);
            pstmt.setInt(2, eigyoCd);
            pstmt.setInt(3, servcntCd);

            rs = pstmt.executeQuery();
            result = new ArrayList();

            String buildingId = null;
            String buildingNm = null;
            String buildingKnm = null;
            Integer buildingRankCd = null;
            String buildingRank = null;

            while (rs.next()) {

                // １レコード分の検索結果をHashMapにセットします
                HashMap row = new HashMap();
                buildingId = rs.getString("A_BILL_ID");
                buildingNm = rs.getString("A_BILL_NM");
                buildingKnm = rs.getString("A_BILL_KNM");
                buildingRankCd = new Integer(rs.getString("A_BLRANK_CD"));
                buildingRank = rs.getString("A_CODE_PROP_NM");

                row.put(SComBillDataBO.BUILDING_ID, buildingId);
                row.put(SComBillDataBO.BUILDING_NAME, buildingNm);
                row.put(SComBillDataBO.BUILDING_KANA_NAME, buildingKnm);
                row.put(SComBillDataBO.BUILDING_RANK_CODE, buildingRankCd);
                row.put(SComBillDataBO.BUILDING_RANK, buildingRank);

                // セットが完了したHashMapをリストに追加します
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
     * <p>[概 要] 検索結果をSComBillDataBOにセットして返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public SComBillDataBO getResult(DBConnection conn,
            SComMonitorCooperDataBO req) throws SQLException {

        SComBillDataBO res = new SComBillDataBO(req);
        Collection list = select(conn, req);

        int index = 0;
        for (Iterator it = list.iterator(); it.hasNext();) {
            HashMap row = (HashMap) it.next();
            res.addResult(row);
            index++;
        }
        return res;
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
 * $Log: SComBillDataDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
