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
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.common.SComMonitorCooperDataBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ブロック支店情報取得のためのデータベースアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学
 */
public class SComBlockDataDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComBlockDataDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ブロック支店情報取得";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SComBlockDataDAO");

    /**
     * 検索用の SQL 文1です。
     */
    private static final String SELECT_SQL = "SELECT " + HINT
            + " A_SITEN_CD, "
            + " A_SITEN_NM, "
            + " A_OPSSBT_CD, "
            + " A_GENYOU_FLG "
            + "FROM "
            + " E_SITEN "
            + "WHERE "
            + " A_GENYOU_FLG = ? ";

//    /**
//     * 検索用の SQL 文2です。
//     */
//    private static final String SELECT_SQL_EXT = "SELECT " + HINT
//            + "A_SITEN_CD,A_SITEN_NM,A_OPSSBT_CD,A_GENYOU_FLG FROM E_SITEN "
//            + "WHERE (A_SITEN_CD,A_YUKO_FROM_DT) IN "
//            + " (SELECT A_SITEN_CD,MAX(A_YUKO_FROM_DT) AS A_YUKO_FROM_DT "
//            + "FROM E_SITEN "
//            + "WHERE A_YUKO_FROM_DT <= sysdate "
//            + "GROUP BY A_SITEN_CD) ";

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

            String sql = SELECT_SQL;

            if (req.getSitenKeyCd() != NullValueConstants.INT_NULL) {
                sql = sql + " AND A_SITEN_CD = ? ";
            }
            if (req.getOpssbtCd() != NullValueConstants.INT_NULL) {
                sql = sql + " AND A_OPSSBT_CD = ? ";
            }

            sql = sql + "ORDER BY A_SITEN_CD ";

            pstmt = conn.prepareStatement(sql);

            // パラメータの設定をします。
            int index = 0;
            pstmt.setInt(++index, GenyouFlgConstants.FLAG_ON);
            if (req.getSitenKeyCd() != NullValueConstants.INT_NULL) {
                pstmt.setInt(++index, req.getSitenKeyCd());
            }
            if (req.getOpssbtCd() != NullValueConstants.INT_NULL) {
                pstmt.setInt(++index, req.getOpssbtCd());
            }

            // SQLを実行します。
            rs = pstmt.executeQuery();

            // 結果を取得します。
            result = new ArrayList();
            while (rs.next()) {
                // １レコード分の検索結果をHashMapにセットします。
                HashMap row = new HashMap();
                row.put(SComBlockDataBO.SHITEN_CODE, new Integer(rs.getInt("A_SITEN_CD")));
                row.put(SComBlockDataBO.SHITEN_NAME, rs.getString("A_SITEN_NM"));
                row.put(SComBlockDataBO.OPSSBT_CD, new Integer(rs.getInt("A_OPSSBT_CD")));
                row.put(SComBlockDataBO.GENYOU_FLG, new Integer(rs.getInt("A_GENYOU_FLG")));

                // セットが完了したHashMapをリストに追加します。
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
     * <p>[概 要] 検索結果をSComBlockDataBOにセットして返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public SComBlockDataBO getResult(DBConnection conn,
            SComMonitorCooperDataBO req) throws SQLException {

        SComBlockDataBO res = new SComBlockDataBO(req);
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
 * $Log: SComBlockDataDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
