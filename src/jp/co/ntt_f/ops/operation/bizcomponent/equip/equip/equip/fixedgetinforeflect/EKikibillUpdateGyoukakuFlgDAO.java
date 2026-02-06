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
import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.EquipLogUtil;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビルEnの業拡装置有無フラグを更新します。</p>
 * <p>[詳 細] 資産管理会社En（業拡用組織フラグ）⇒監視装置En⇒ビルEnの条件で更新します。</p>
 * <p>[備 考] ビルにある監視装置(E_SOTI)の営業所は複数にならないことが前提となっています。
 *            複数の営業所がある場合は、その営業所分UPDATEが発行されます。
 *            また、監視装置の抽出条件を営業所を含めている為、
 *            営業所に関する件数しかカウントされません。
 *            ゆえに、複数存在する場合は最後にUPDATEが発行された営業所の処理結果が上書きされることになります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/01 CWK2-0157 対応。
 * <p>[履 歴] 2005/12/01 CWK2-0158 対応。
 * <p>[履 歴] 2005/12/12 CWK2-0308 対応。
 * <p>[履 歴] 2006/03/08 CWK2-0157 対応。
 * <p>[履 歴] 2006/06/15 CWK2-0161PT2 対応。
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/06/15 広瀬 直之 CWK2-0161PT2
 */
public final class EKikibillUpdateGyoukakuFlgDAO implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EKikibillUpdateGyoukakuFlgDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EKikibillUpdateGyoukakuFlgDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビルの業拡装置有無フラグ更新機能";

    /**
     * ヒント句です。
     */
    private static final String HINT_LOCK =
        DBUtil.createSelHint("INDEX(KB E_KIKIBILL_N8)", "EKikibillUpdateGyoukakuFlgDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT =
        // CWK2-0157 SI3修正 開始
        DBUtil.createUpdHint("INDEX(KB E_KIKIBILL_N8)", "EKikibillUpdateGyoukakuFlgDAO");
        // CWK2-0157 SI3修正 終了

    // CWK2-0161 PT2 修正開始
    ///**
    // * LOCK用SQL文です。
    // */
    //private static final String LOCK_SQL =
    //        "SELECT "
    //        + HINT_LOCK + " "
    //        +     "A_BILL_RID "
    //        + "FROM E_KIKIBILL KB "
    //        + "WHERE KB.A_BILL_ID IN ( "
    //        +         "SELECT "
    //        +             "/*+ INDEX_SS(SO E_SOTI_N12) */ "
    //        +             "A_BILL_ID "
    //        +         "FROM E_SOTI SO "
    //        +         "WHERE A_EIGYO_CD = ? "
    //        +         "AND A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
    //        + ") "
    //        + "AND KB.A_GYOUKAKU_FLG <> ( "
    //        +         "SELECT "
    //        +             "/*+ USE_NL(SK SO KB) INDEX(SK E_SISNKAI_N2)  INDEX(SO E_SOTI_N2)  */ "
    //        +             "DECODE(COUNT(SK.A_SISNKAI_RID), 0, "
    //        +                 GyoukakuFlgConstants.FLAG_OFF + ", "
    //        +                 GyoukakuFlgConstants.FLAG_ON + ") "
    //        +         "FROM E_SOTI SO, "
    //        +              "E_SISNKAI SK "
    //        +         "WHERE SO.A_EIGYO_CD = ? "
    //        +         "AND   SO.A_BILL_ID = KB.A_BILL_ID "
    //        +         "AND   SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
    //        +         "AND   SK.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD "
    //        +         "AND   SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON + " "
    //        +         "AND   SK.A_GYK_FLG(+) = " + GenyouFlgConstants.FLAG_ON + " "
    //        + ") "
    //        + "AND KB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
    //        + "FOR UPDATE NOWAIT ";

    /**
     * LOCK用SQL文です。
     */
    private static final String LOCK_SQL =
        "SELECT "
        + HINT_LOCK + " "
        +     "A_BILL_RID "
        + "FROM "
        +     "E_KIKIBILL "
        + "WHERE "
        +     "ROWID IN ( "
        +         "SELECT "
        +             "/*+ INDEX(SK E_SISNKAI_N1) INDEX(SO E_SOTI_N2) USE_NL(SO SK KB)*/ "
        +             "KB.ROWID "
        +         "FROM "
        +             "E_SOTI SO, "
        +             "E_SISNKAI SK, "
        +             "E_KIKIBILL KB "
        +         "WHERE "
        +             "SO.A_EIGYO_CD = ? "
        +             "AND "
        +             "SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +             "AND "
        +             "SK.A_SISNKAI_CD = SO.A_SISNKAI_CD "
        +             "AND "
        +             "SK.A_GYK_FLG = " + GykFlgConstants.FLAG_ON + " "
        +             "AND "
        +             "SK.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +             "AND "
        +             "KB.A_BILL_ID = SO.A_BILL_ID "
        +             "AND "
        +             "KB.A_GYOUKAKU_FLG = " + GyoukakuFlgConstants.FLAG_OFF + " "
        +             "AND "
        +             "KB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +     ") "
        + "FOR UPDATE NOWAIT ";

    ///**
    // * 更新用SQL文です。
    // */
    //private static final String SQL =
    //    "UPDATE "
    //        + HINT + " "
    //        +     "E_KIKIBILL KB "
    //        + "SET "
    //        +     "KB.A_GYOUKAKU_FLG = ( "
    //        +         "SELECT "
    //        // CWK2-0157 SI3修正 開始
    //        +             "/*+ INDEX(SK E_SISNKAI_N1) INDEX(SO E_SOTI_N2) USE_NL(SO SK KB) */ "
    //        // CWK2-0157 SI3修正 終了
    //        +             "DECODE(COUNT(SK.A_SISNKAI_RID), 0, "
    //        +                 GyoukakuFlgConstants.FLAG_OFF + ", "
    //        +                 GyoukakuFlgConstants.FLAG_ON + ") "
    //        +         "FROM "
    //        +             "E_SOTI SO, "
    //        +             "E_SISNKAI SK "
    //        +         "WHERE SO.A_EIGYO_CD = ? "
    //        +           "AND SO.A_BILL_ID = KB.A_BILL_ID "
    //        +           "AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
    //        +           "AND SK.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD "
    //        +           "AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON + " "
    //        +           "AND SK.A_GYK_FLG(+) = " + GykFlgConstants.FLAG_ON + " "
    //        +     "), "
    //        +     "KB.A_REC_TIMESTAMP = SYSDATE "
    //        + "WHERE "
    //        +     "KB.A_BILL_ID IN ( "
    //        +         "SELECT "
    //        // CWK2-0157 SI3修正 開始
    //        +             "/*+ INDEX(SO E_SOTI_N12) */ "
    //        // CWK2-0157 SI3修正 終了
    //        +             "DISTINCT A_BILL_ID "
    //        +         "FROM "
    //        +             "E_SOTI SO "
    //        +         "WHERE "
    //        +             "A_EIGYO_CD = ? "
    //        +             "AND "
    //        +             "A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") "
    //        +     "AND "
    //        +     "KB.A_GYOUKAKU_FLG <> ( "
    //        +         "SELECT "
    //        // CWK2-0157 SI3修正 開始
    //        +             "/*+ INDEX(SK E_SISNKAI_N1) INDEX(SO E_SOTI_N2) USE_NL(SO SK KB)*/ "
    //        // CWK2-0157 SI3修正 終了
    //        +             "DECODE(COUNT(SK.A_SISNKAI_RID), 0, "
    //        +                 GyoukakuFlgConstants.FLAG_OFF + ", "
    //        +                 GyoukakuFlgConstants.FLAG_ON + ") "
    //        +         "FROM "
    //        +             "E_SOTI SO, "
    //        +             "E_SISNKAI SK "
    //        +         "WHERE SO.A_EIGYO_CD = ? "
    //        +           "AND SO.A_BILL_ID = KB.A_BILL_ID "
    //        +           "AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
    //        +           "AND SK.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD "
    //        +           "AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON + " "
    //        +           "AND SK.A_GYK_FLG(+) = " + GykFlgConstants.FLAG_ON + " "
    //        +     ") "
    //        +     "AND "
    //        +     "KB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;
    /**
     * 更新用SQL文です。
     */
    private static final String SQL =
        "UPDATE "
            + HINT + " "
            +     "E_KIKIBILL "
            + "SET "
            +     "A_GYOUKAKU_FLG = " + GyoukakuFlgConstants.FLAG_ON + ", "
            +     "A_REC_TIMESTAMP = SYSDATE "
            + "WHERE "
            +     "ROWID IN ( "
            +         "SELECT "
            +             "/*+ INDEX(SK E_SISNKAI_N1) INDEX(SO E_SOTI_N2) USE_NL(SO SK KB)*/ "
            +             "KB.ROWID "
            +         "FROM "
            +             "E_SOTI SO, "
            +             "E_SISNKAI SK, "
            +             "E_KIKIBILL KB "
            +         "WHERE "
            +             "SO.A_EIGYO_CD = ? "
            +             "AND "
            +             "SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
            +             "AND "
            +             "SK.A_SISNKAI_CD = SO.A_SISNKAI_CD "
            +             "AND "
            +             "SK.A_GYK_FLG = " + GykFlgConstants.FLAG_ON + " "
            +             "AND "
            +             "SK.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
            +             "AND "
            +             "KB.A_BILL_ID = SO.A_BILL_ID "
            +             "AND "
            +             "KB.A_GYOUKAKU_FLG = " + GyoukakuFlgConstants.FLAG_OFF + " "
            +             "AND "
            +             "KB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
            +     ") ";
    // CWK2-0161 PT2 修正終了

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
        if (MHH.isDebug()) {
            MHH.debug("START: EKikibillUpdateGyoukakuFlgDAO select");
        }

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList list = new ArrayList();

        GetDataReflectMdbMessageBO dataBo = (GetDataReflectMdbMessageBO)bo;
        try {
            pstmt = conn.prepareStatement(LOCK_SQL);
            int index = 0;
            pstmt.setInt(++index, dataBo.getEigyoCd());
            // CWK2-0161PT2 削除行
            //pstmt.setInt(++index, dataBo.getEigyoCd());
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

        if (MHH.isDebug()) {
            MHH.debug("END: EKikibillUpdateGyoukakuFlgDAO select");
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
        try {
            pstmt = conn.prepareStatement(SQL);
            int index = 0;
            pstmt.setInt(++index, dataBo.getEigyoCd());
            // CWK2-0161PT2 削除開始
            //pstmt.setInt(++index, dataBo.getEigyoCd());
            //pstmt.setInt(++index, dataBo.getEigyoCd());
            // CWK2-0161PT2 削除終了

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
 * $Log: EKikibillUpdateGyoukakuFlgDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
