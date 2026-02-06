package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IUpdateDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GykknsFlgConstants;
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.EquipLogUtil;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビルEnの業拡装置有無フラグを更新します。</p>
 * <p>[詳 細] ビルテーブルの業拡装置有無フラグの更新を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野藤 香織
 */
public class EKikibillUpdateGyksotiFlgSCDAO implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EKikibillUpdateGyksotiFlgSCDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EKikibillUpdateGyksotiFlgSCDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビルの業拡装置有無フラグ(SC)更新機能";

    /**
     * ヒント句です。
     */
    private static final String HINT_LOCK =
        DBUtil.createSelHint("", "EKikibillUpdateGyksotiFlgSCDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createUpdHint("", "EKikibillUpdateGyksotiFlgSCDAO");

    /**
     * LOCK用SQL文です。
     */
    private static final String LOCK_SQL =
        "SELECT "
            + HINT_LOCK + " "
            +    "A_GYOUKAKU_FLG, "
            +    "A_BILL_RID "
            + "FROM "
            +    "E_KIKIBILL "
            + "WHERE ROWID IN ( "
            +         "SELECT "
            +             "E_KIKIBILL.ROWID "
            +         "FROM "
            +             "E_SC, "
            +             "E_KIKIBILL "
            +         "WHERE "
            +             "E_SC.A_SITEN_CD = E_KIKIBILL.A_SITEN_CD AND "
            +             "E_SC.A_EIGYO_CD = E_KIKIBILL.A_EIGYO_CD AND "
            +             "E_SC.A_SC_CD    = E_KIKIBILL.A_SC_CD AND "
            +             "E_SC.A_GYKKNS_FLG = ? AND "
            +             "E_SC.A_GENYOU_FLG = ? AND "
            +             "E_KIKIBILL.A_GENYOU_FLG = ? AND "
            +             "E_KIKIBILL.A_GYOUKAKU_FLG != ? "
            +             ") "
            + "FOR UPDATE NOWAIT ";
    /**
     * 更新用SQL文です。
     */
    private static final String SQL =
    "UPDATE"
        + HINT + " "
        +     "E_KIKIBILL "
        + "SET "
        +     "A_GYOUKAKU_FLG  =" + GyoukakuFlgConstants.FLAG_ON + ", "
        +     "A_REC_TIMESTAMP = sysdate "
        + "WHERE ROWID IN ( "
        +         "SELECT "
        +             "E_KIKIBILL.ROWID "
        +         "FROM "
        +             "E_SC, "
        +             "E_KIKIBILL "
        +         "WHERE "
        +             "E_SC.A_SITEN_CD = E_KIKIBILL.A_SITEN_CD AND "
        +             "E_SC.A_EIGYO_CD = E_KIKIBILL.A_EIGYO_CD AND "
        +             "E_SC.A_SC_CD    = E_KIKIBILL.A_SC_CD AND "
        +             "E_SC.A_GYKKNS_FLG = ? AND "
        +             "E_SC.A_GENYOU_FLG = ? AND "
        +             "E_KIKIBILL.A_GENYOU_FLG = ? AND "
        +             "E_KIKIBILL.A_GYOUKAKU_FLG != ? "
        +             ")";

    /**
     * <p>[概 要] LOCK処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "ロック処理");
        }
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList list = new ArrayList();

        GetDataReflectMdbMessageBO dataBo = (GetDataReflectMdbMessageBO)bo;

        try {
            pstmt = conn.prepareStatement(LOCK_SQL);
            int index = 0;
            pstmt.setInt(++index, GykknsFlgConstants.FLAG_ON);
            pstmt.setInt(++index, GenyouFlgConstants.FLAG_ON);
            pstmt.setInt(++index, GenyouFlgConstants.FLAG_ON);
            pstmt.setInt(++index, GyoukakuFlgConstants.FLAG_ON);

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
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "更新処理");
        }

        PreparedStatement pstmt = null;
        int count = 0;
        GetDataReflectMdbMessageBO dataBo = (GetDataReflectMdbMessageBO)bo;
        try {
            pstmt = conn.prepareStatement(SQL);
            int index = 0;
            pstmt.setInt(++index, GykknsFlgConstants.FLAG_ON);
            pstmt.setInt(++index, GenyouFlgConstants.FLAG_ON);
            pstmt.setInt(++index, GenyouFlgConstants.FLAG_ON);
            pstmt.setInt(++index, GyoukakuFlgConstants.FLAG_ON);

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
 * $Log: EKikibillUpdateGyksotiFlgSCDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
