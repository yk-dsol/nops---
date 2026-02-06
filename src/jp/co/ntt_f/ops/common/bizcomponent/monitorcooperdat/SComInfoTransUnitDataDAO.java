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
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置ユニット情報取得のためのデータベースアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学
 */
public class SComInfoTransUnitDataDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComInfoTransUnitDataDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置ユニット情報取得";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SComInfoTransUnitDataDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT " + HINT
            + "X.A_XFERUNIT_ID, " // 監視装置ＩＤ
            + "X.A_XFERUNIT_CNM, " //情報転送装置ユニット名称（共有）
            + "X.A_XFERUNIT_KNM, " //情報転送装置ユニット名称（個別）
            + "X.A_GOKI " //号器
            + "FROM E_XFERUNIT X "
            + "WHERE "
            + "X.A_BILL_ID = ? "
            + "AND X.A_FLOOR_CD = ? "
            + "AND X.A_GENYOU_FLG = 1 "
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
            SComEquipDataBO req = (SComEquipDataBO) bo;

            // 監視装置ＩＤが指定されている場合は単一レコードを取得する
            String sql = SELECT_SQL;
            if (req.getSoutiId() != null) {
                sql = sql + "AND A_XFERUNIT_ID = '" + req.getSoutiId() + "' ";
            }

            // 表示順
            sql = sql + "ORDER BY X.A_XFERUNIT_ID";

            pstmt = conn.prepareStatement(sql);

            // ビルＩＤ
            String buildingId = req.getBillId();
            // 設置フロアＣＤ
            int paramFloorCd = req.getFloorCd();

            pstmt.setString(1, buildingId);
            pstmt.setInt(2, paramFloorCd);

            rs = pstmt.executeQuery();
            result = new ArrayList();

            String soutiId = null;
            int taiouSoutiShubetuCd;
            String soutiName1 = null;
            String soutiName2 = null;
            Integer goki = null;

            while (rs.next()) {

                // １レコード分の検索結果をHashMapにセットします
                HashMap row = new HashMap();

                soutiId =  rs.getString("A_XFERUNIT_ID");
                taiouSoutiShubetuCd = SComEquipDataBO.TAIOU_SOUTI_SHUBETU_INFO_TRANS_UNIT;
                soutiName1 = rs.getString("A_XFERUNIT_CNM");
                soutiName2 = rs.getString("A_XFERUNIT_KNM");
                goki = new Integer(rs.getString("A_GOKI"));

                row.put(SComEquipDataBO.SOUTI_ID, soutiId);
                row.put(SComEquipDataBO.TAIOU_SOTI_SHUBETU_CODE, new Integer(taiouSoutiShubetuCd));
                row.put(SComEquipDataBO.SOTI_NAME1, soutiName1);
                row.put(SComEquipDataBO.SOTI_NAME2, soutiName2);
                row.put(SComEquipDataBO.GOKI, goki);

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
     * <p>[概 要] 検索結果をSComEquipDataBOにセットして返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public SComEquipDataBO getResult(DBConnection conn,
            SComEquipDataBO req) throws SQLException {
        SComEquipDataBO res = new SComEquipDataBO(req);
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
 * $Log: SComInfoTransUnitDataDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
