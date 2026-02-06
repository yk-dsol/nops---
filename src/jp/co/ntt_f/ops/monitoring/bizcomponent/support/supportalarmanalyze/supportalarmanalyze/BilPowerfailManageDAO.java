package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル停電管理DAOです。</p>
 * <p>[詳 細] ビル停電管理判定処理する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/12/27 v2_2-23 対応。
 *            2007/02/05 v2_2-18 対応。</p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 寺下 真理子 初版
 * @author 寺下 真理子 v2_2-18 対応
 */
public class BilPowerfailManageDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilPowerfailManageDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル停電管理DAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = 
        DBUtil.createSelHint("INDEX(E_BILTEIDEN_MNG E_BILTEIDEN_MNG_U1)", "BilPowerfailManegeDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT + " "
        //v2_2-18 修正開始
        //+ "COUNT(*) AS COUNT "
        //+ "WHERE A_BILL_ID = ? "
        //+ "FROM E_BILTEIDEN_MNG "
        //+ "AND A_SYO_TKEIHO_HAT_ID != ? "
        //+ "AND ROWNUM = 1";
        + "A_SYO_TKEIHO_HAT_ID AS SYO_TKEIHO_HAT_ID "        
        + "FROM E_BILTEIDEN_MNG "
        + "WHERE A_BILL_ID = ? "
        + "ORDER BY A_SYO_TKEIHO_HAT_DT, A_SOTI_ID";
        //v2_2-18 修正終了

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
        ArrayList lst = new ArrayList();
        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();

        BilPowerfailManageBO bilBo = (BilPowerfailManageBO)bo;
        try {
            pstmt = conn.prepareStatement(SELECT_SQL);
            pstmt.setString(1, bilBo.getBillId());
            //v2_2-18 削除開始
            //pstmt.setLong(2, bilBo.getKeihoId());
            //v2_2-18 削除終了
            rs = pstmt.executeQuery();

            while (rs.next()) {
                BilPowerfailManageBO row = new BilPowerfailManageBO();
                //v2_2-18 修正開始
                //row.setKensakukeka(Integer.toString(rs.getInt("COUNT")));
                row.setSyoTkeihoHatId(rs.getInt("SYO_TKEIHO_HAT_ID"));                
                //v2_2-18 修正終了
                lst.add(row);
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
        return lst;
    }
}
