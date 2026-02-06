package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IUpdateDataAccessObject;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiOnFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.EquipLogUtil;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル（特定作業中フラグ）の更新クラスです。</p>
 * <p>[詳 細] ビル（特定作業中フラグ）を設備監視へ反映します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/04/19 CWK2-0143 SI4 対応。
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/19 鈴木 加奈 初版
 */

public final class EKikibillUpdateTokuteiFlgToOffDAO implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EKikibillUpdateTokuteiFlgToOffDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル特定作業中フラグ更新機能";

    /**
     * ヒント句です。
     */
    private static final String HINT_LOCK =
        DBUtil.createSelHint("", "EKikibillUpdateTokuteiFlgToOffDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createUpdHint("", "EKikibillUpdateTokuteiFlgToOffDAO");

    /**
     * LOCK用SQL文です。
     */
    private static final String LOCK_SQL =
        "SELECT "
            + HINT_LOCK + " "
            +     "A_TOKUTEI_ON_FLG, "
            +     "A_BILL_RID "
            + "FROM "
            +     "E_KIKIBILL "
            + "WHERE "
            +     "A_BILL_ID NOT IN ("
            +         "SELECT "
            +             "RAWTOHEX(C_SGUBILL_ID) "
            +         "FROM "
            +             "TW_SGUYOTEI) "
            +     "AND "
            +     "A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
            +     "AND "
            +     "A_EIGYO_CD = ? "
            +     "AND "
            +     "A_TOKUTEI_ON_FLG = " + TokuteiOnFlgConstants.FLAG_ON + " "
            + "FOR UPDATE NOWAIT ";

    /**
     * 更新用SQL文です。
     */
    private static final String SQL =
        "UPDATE "
            + HINT + " "
            +     "E_KIKIBILL "
            + "SET "
            +     "A_TOKUTEI_ON_FLG = " + TokuteiOnFlgConstants.FLAG_OFF + ", "
            +     "A_REC_TIMESTAMP = SYSDATE "
            + "WHERE "
            +     "A_BILL_ID NOT IN ("
            +         "SELECT "
            +             "RAWTOHEX(C_SGUBILL_ID) "
            +         "FROM "
            +             "TW_SGUYOTEI) "
            +     "AND "
            +     "A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
            +     "AND "
            +     "A_EIGYO_CD = ? "
            +     "AND "
            +     "A_TOKUTEI_ON_FLG = " + TokuteiOnFlgConstants.FLAG_ON;

    /**
     * <p>[概 要] LOCK処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 抽出結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList list = new ArrayList();

        GetDataReflectMdbMessageBO dataBo = (GetDataReflectMdbMessageBO)bo;
        int index = 0;
        try {
            pstmt = conn.prepareStatement(LOCK_SQL);
            // 県域支店ＣＤ
            pstmt.setInt(++index, dataBo.getEigyoCd());

            rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(rs.getString("A_BILL_RID"));
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    EquipLogUtil.writeReleaseWarningLog(FUNCTION_NAME, dataBo.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    EquipLogUtil.writeReleaseWarningLog(FUNCTION_NAME, dataBo.getUserId(), e);
                }
            }
        }
        return list;
    }

    /**
     * <p>[概 要] 更新処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int update(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        int count = 0;
        GetDataReflectMdbMessageBO dataBo = (GetDataReflectMdbMessageBO)bo;
        int index = 0;
        try {
            pstmt = conn.prepareStatement(SQL);
            // 県域支店ＣＤ
            pstmt.setInt(++index, dataBo.getEigyoCd());

            count = pstmt.executeUpdate();

        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    EquipLogUtil.writeReleaseWarningLog(FUNCTION_NAME, dataBo.getUserId(), e);
                }
            }
        }
        return count;
    }
}

/*
 * $Log: EKikibillUpdateTokuteiFlgToOffDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
