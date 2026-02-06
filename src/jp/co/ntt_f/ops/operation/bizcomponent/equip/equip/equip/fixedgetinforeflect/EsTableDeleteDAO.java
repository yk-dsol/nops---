package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.EquipLogUtil;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ワークテーブルにデータを削除する永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 */
public final class EsTableDeleteDAO implements IDeleteDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsTableDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定期処理 差分テーブルデータ削除機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "EsTableDeleteDAO");

    /**
     * 削除用SQL文です。
     */
    private String deleteSQL;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableName テーブルの名前
     */
    public EsTableDeleteDAO(String tableName) {
        deleteSQL =
            "DELETE "
                + HINT + " "
                +    tableName + " "
                + "WHERE "
                +   "A_KANSI_IRAI_ID = ? "
                +   "AND "
                +   "A_DATA_SA_ID = ? ";
    }

    /**
     * <p>[概 要] 削除処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @return 削除件数
     */
    public int delete(DBConnection conn, IBusinessObject bo) throws SQLException {
        PreparedStatement pstmt = null;

        int count = 0;

        GetDataReflectMdbMessageBO reqBo = (GetDataReflectMdbMessageBO)bo;
        try {
            pstmt = conn.prepareStatement(deleteSQL);
            int index = 0;
            pstmt.setString(++index, reqBo.getSysTime());
            pstmt.setString(++index, reqBo.getSysTime());

            count = pstmt.executeUpdate();

        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    EquipLogUtil.writeReleaseWarningLog(FUNCTION_NAME, reqBo.getUserId(), e);
                }
            }
        }
        return count;
    }
}

/*
 * $Log: EsTableDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
