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
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataReqBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] サービスセンタ情報取得のためのデータベースアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学
 */
public class SComServcntDataDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComServcntDataDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "サービスセンタ情報取得";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
            "SComServcntDataDAO");

    /**
     * 検索用の SQL 文1です。
     */
    private static final String SELECT_SQL = "SELECT " + HINT
            + " A_EIGYO_CD, "
            + " A_SC_CD, "
            + " A_SC_NM "
            + "FROM "
            + " E_SC "
            + "WHERE "
            + " A_SITEN_CD = ? "
            + " AND A_GENYOU_FLG = ? ";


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

            if (req.getEigyoKeyCd() != NullValueConstants.INT_NULL) {
                sql = sql + "AND A_EIGYO_CD = ? ";
            }
            if (req.getGykknsFlg() == BilDataReqBO.GYOKAKU_MODE_ON) {
                sql = sql + "AND A_GYKKNS_FLG <> ? ";
            }
            sql = sql + "ORDER BY ";
            sql = sql + " A_EIGYO_CD, ";
            sql = sql + " A_SC_CD ";

            pstmt = conn.prepareStatement(sql);

            // パラメータの設定をします。
            int index = 0;
            pstmt.setInt(++index, req.getSitenKeyCd());
            pstmt.setInt(++index, GenyouFlgConstants.FLAG_ON);
            if (req.getEigyoKeyCd() != NullValueConstants.INT_NULL) {
                pstmt.setInt(++index, req.getEigyoKeyCd());
            }
            if (req.getGykknsFlg() == BilDataReqBO.GYOKAKU_MODE_ON) {
                pstmt.setInt(++index, req.getGykknsFlg());
            }

            // SQLを実行します。
            rs = pstmt.executeQuery();

            // 結果を取得します。
            result = new ArrayList();
            while (rs.next()) {
                // １レコード分の検索結果をHashMapにセットします。
                HashMap row = new HashMap();
                row.put(SComServcntDataBO.EIGYO_CD, new Integer(rs.getInt("A_EIGYO_CD")));
                row.put(SComServcntDataBO.SC_CODE, new Integer(rs.getInt("A_SC_CD")));
                row.put(SComServcntDataBO.SC_NAME, rs.getString("A_SC_NM"));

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
     * <p>[概 要] 検索結果をSComServcntDataBOにセットして返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public SComServcntDataBO getResult(DBConnection conn,
            SComMonitorCooperDataBO req) throws SQLException {

        SComServcntDataBO res = new SComServcntDataBO(req);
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
 * $Log: SComServcntDataDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
