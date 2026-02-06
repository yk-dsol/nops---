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
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置情報取得のためのデータベースアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学
 */
public class SComEquipDataDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComEquipDataDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視装置情報取得";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SComEquipDataDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT " + HINT
            + "S.A_SOTI_ID, " // 監視装置ＩＤ
            + "S.A_SOT_NM1, " // 監視装置名称（共有）
            + "S.A_SOT_NM2, " // 監視装置名称（個別）
            + "S.A_GOKI " // 号器
            + "FROM E_SOTI S "
            + "WHERE "
            + "S.A_BILL_ID = ? "
            + "AND S.A_FLOOR_CD = ? "
            + "AND S.A_GENYOU_FLG = 1 "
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
                sql = sql + "AND A_SOTI_ID = '" + req.getSoutiId() + "' ";
            }

            // 表示順
            sql = sql + "ORDER BY S.A_SOTI_ID";

            pstmt = conn.prepareStatement(sql);

            // ビルＩＤ
            String buildingId = req.getBillId();
            // 設置フロアＣＤ
            int paramFloorCd = req.getFloorCd();

            pstmt.setString(1, buildingId);
            pstmt.setInt(2, paramFloorCd);

            rs = pstmt.executeQuery();
            ResultSetWrap wrap = new ResultSetWrap(rs);
            result = new ArrayList();

            String soutiId = null;
            int taiouSoutiShubetuCd;
            String soutiName1 = null;
            String soutiName2 = null;
            Integer goki = null;
            int dbGoki = NullValueConstants.INT_NULL;

            while (rs.next()) {

                // １レコード分の検索結果をHashMapにセットします
                HashMap row = new HashMap();

                soutiId = rs.getString("A_SOTI_ID");
                taiouSoutiShubetuCd = SComEquipDataBO.TAIOU_SOUTI_SHUBETU_EQUIP;
                soutiName1 = rs.getString("A_SOT_NM1");
                soutiName2 = rs.getString("A_SOT_NM2");
                dbGoki = wrap.getIntNull("A_GOKI");
                if (dbGoki == NullValueConstants.INT_NULL) {
                    goki = null;
                } else {
                    goki = new Integer(rs.getInt("A_GOKI"));
                }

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
 * $Log: SComEquipDataDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
