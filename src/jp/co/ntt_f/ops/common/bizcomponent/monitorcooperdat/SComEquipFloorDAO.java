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
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設置フロア（監視装置）情報取得のためのデータベースアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学
 */
public class SComEquipFloorDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComEquipFloorDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設置フロア（監視装置）情報取得";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SComEquipFloorDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT " + HINT
            + "DISTINCT F.A_FLOOR_CD, " // 設置フロアＣＤ
            + "F.A_FLOOR_NM " //フロア名称
            + "FROM E_STFOOR F, E_SOTI S "// 設置フロア、監視装置
            + "WHERE "
            + "";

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
            SComFloorDataBO req = (SComFloorDataBO) bo;

            String sql = SELECT_SQL + "F.A_FLOOR_CD = S.A_FLOOR_CD AND ";
            if (req.getFloorCd() != NullValueConstants.INT_NULL) {
                // 設置フロアＣＤが指定されている場合
                sql = sql + "S.A_FLOOR_CD = " + req.getFloorCd() + " ";
            } else {
                // 設置フロアＣＤが指定されていない場合
                sql = sql + "S.A_BILL_ID = '" + req.getBillId() + "' ";
                sql = sql + "AND S.A_GENYOU_FLG = 1";
            }

            // 表示順
            sql = sql + "ORDER BY F.A_FLOOR_CD";

            pstmt = conn.prepareStatement(sql);

            rs = pstmt.executeQuery();
            result = new ArrayList();

            Integer floorCd;
            String floorNm = null;

            while (rs.next()) {

                // １レコード分の検索結果をHashMapにセットします
                HashMap row = new HashMap();

                floorCd = new Integer(rs.getInt("A_FLOOR_CD"));
                floorNm = rs.getString("A_FLOOR_NM");

                row.put(SComFloorDataBO.FLOOR_CODE, floorCd);
                row.put(SComFloorDataBO.FLOOR_NAME, floorNm);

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
     * <p>[概 要] 検索結果をSComFloorDataBOにセットして返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public SComFloorDataBO getResult(DBConnection conn,
            SComFloorDataBO req) throws SQLException {
        SComFloorDataBO res = new SComFloorDataBO(req);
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
 * $Log: SComEquipFloorDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
