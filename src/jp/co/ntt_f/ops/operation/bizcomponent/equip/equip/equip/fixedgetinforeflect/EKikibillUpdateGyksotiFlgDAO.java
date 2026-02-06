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
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.EquipLogUtil;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル（特定作業中フラグ）クラスです。</p>
 * <p>[詳 細] ビル（特定作業中フラグ）を設備監視テーブルへ反映です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/01 CWK2-0159 対応。
 *                  2012/09/18 CWII-1593 SIバグ修正</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 * @author 2006/03/13 中村 哲也 CWK2-0178 SI3 SQL改善対応
 * @author 2012/09/18 尹 喜眞 CWII-1593 SIバグ修正
 */
public final class EKikibillUpdateGyksotiFlgDAO implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EKikibillUpdateGyksotiFlgDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EKikibillUpdateGyksotiFlgDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビルの業拡設備フラグ更新機能";

    /**
     * ヒント句です。
     */
    private static final String HINT_LOCK =
        DBUtil.createSelHint("RULE", "EKikibillUpdateGyksotiFlgDAO");

//  CWK2-0089 SI3 削除開始
//    /**
//     * ヒント句です。
//     */
//    private static final String HINT =
//        DBUtil.createUpdHint("", "EKikibillUpdateGyksotiFlgDAO");
//  CWK2-0089 SI3 削除終了

//  CWK2-0089 SI3 追加開始
    /**
     * 更新用ヒント句です。
     */
    private static final String HINT_UPDATE =
        // CWII-1593 SI 削除行
        // "/*+ PUSH_SUBQ INDEX(E_KIKIBILL E_KIKIBILL_N8) "
            DBUtil.createUpdHint("", "EKikibillUpdateGyksotiFlgDAO");

    /**
     * 入れ子検索用ヒント句です。
     */
    // CWII-1593 SI 削除開始
    // private static final String HINT_IN_SELECT =
    //    "/*+ USE_NL(A B) INDEX(B E_KIKIBILL_N8) INDEX(A TW_GYKSOTI_R1) */";
    // CWII-1593 SI 削除終了
//  CWK2-0089 SI3 追加終了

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
            + "WHERE "
            +    "A_BILL_ID IN ( "
            +       "SELECT "
            +          "B.A_BILL_ID "
            +       "FROM "
            +          "TW_GYKSOTI A, "
            +          "E_KIKIBILL B "
            +       "WHERE "
            +          "B.A_BILL_ID = RAWTOHEX(A.C_SBILL_ID) "
            +          "AND "
            +          "B.A_GENYOU_FLG = ?) "
            +    "AND "
            +    "A_GENYOU_FLG = ? "
            + "FOR UPDATE NOWAIT ";

//  CWK2-0089 SI3 削除開始
//    /**
//     * 更新用SQL文です。
//     */
//    private static final String SQL =
//        "UPDATE "
//            + HINT + " "
//            +    "E_KIKIBILL "
//            + "SET "
//            +    "A_GYOUKAKU_FLG = ?, "
//            +    "A_REC_TIMESTAMP = SYSDATE "
//            + "WHERE "
//            +    "A_BILL_ID IN ( "
//            +       "SELECT "
//            +          "B.A_BILL_ID "
//            +       "FROM "
//            +          "TW_GYKSOTI A, "
//            +          "E_KIKIBILL B "
//            +       "WHERE "
//            +          "B.A_BILL_ID = RAWTOHEX(A.C_SBILL_ID) "
//            +          "AND "
//            +          "B.A_GENYOU_FLG = ?) "
//            +    "AND "
//            +    "A_GENYOU_FLG = ? ";
//  CWK2-0089 SI3 削除終了

//  CWK2-0089 SI3 追加開始
    /**
     * 更新用SQL文です。
     */
    private static final String SQL =
        "UPDATE "
            + HINT_UPDATE + " "
            +    "E_KIKIBILL "
            + "SET "
            +    "A_GYOUKAKU_FLG = ?, "
            +    "A_REC_TIMESTAMP = SYSDATE "
            + "WHERE "
            +    "A_BILL_ID IN ( "
            +       "SELECT "
            // CWII-1593 SI 削除行
            // +          HINT_IN_SELECT + " "
            +          "B.A_BILL_ID "
            +       "FROM "
            +          "TW_GYKSOTI A, "
            +          "E_KIKIBILL B "
            +       "WHERE "
            +          "HEXTORAW(B.A_BILL_ID) = A.C_SBILL_ID "
            +          "AND "
            +          "B.A_GENYOU_FLG = ?) "
            +    "AND "
            +    "A_GENYOU_FLG = ? ";
//  CWK2-0089 SI3 追加終了

    /**
     * <p>[概 要] LOCK処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        if (MHH.isDebug()) {
            MHH.debug("START: EKikibillUpdateGyksotiFlgDAO select");
        }
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList list = new ArrayList();

        GetDataReflectMdbMessageBO dataBo = (GetDataReflectMdbMessageBO)bo;
        try {
            pstmt = conn.prepareStatement(LOCK_SQL);
            int index = 0;
            pstmt.setInt(++index, GenyouFlgConstants.FLAG_ON);
            pstmt.setInt(++index, GenyouFlgConstants.FLAG_ON);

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
            MHH.debug("END: EKikibillUpdateGyksotiFlgDAO select");
        }

        return list;
    }

    /**
     * <p>[概 要] 登録処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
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
            pstmt.setInt(++index, GyoukakuFlgConstants.FLAG_ON);
            pstmt.setInt(++index, GenyouFlgConstants.FLAG_ON);
            pstmt.setInt(++index, GenyouFlgConstants.FLAG_ON);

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
 * $Log: EKikibillUpdateGyksotiFlgDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
