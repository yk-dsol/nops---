package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.common;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.LinkFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 特異情報有無（ビル）取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/10 v3_2-365 新規</p>
 * <p>[履 歴] 2008/02/15 CW31-0187 SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/10 原口 雅則 初版
 * @author 2008/02/15 原口 雅則 CW31-0187 SI 修正
 */
final class BillSingularInfoUmGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BillSingularInfoUmGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "特異情報有無（ビル）取得";

    /**
     * ヒント句１です。
     */
    // CW31-0187 SI 修正開始
    //private static final String HINT1 = DBUtil.createSelHint(
    //        "INDEX(E_TOKUI E_TOKUI_N6)", "BillSingularInfoUmGetDAO");
    private static final String HINT1 = DBUtil.createSelHint(
            "INDEX(E_TOKUI E_TOKUI_N3)", "BillSingularInfoUmGetDAO");
    // CW31-0187 SI 修正終了

    /**
     * ヒント句２です。
     */
    private static final String HINT2 = DBUtil.createSelHint(
            "INDEX(E_TOKUI E_TOKUI_N2)", "BillSingularInfoUmGetDAO");

    /**
     * ヒント句３です。
     */
    private static final String HINT3 = DBUtil.createSelHint(
            "INDEX(E_TOKUI E_TOKUI_N1)", "BillSingularInfoUmGetDAO");

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT"
        + " COUNT(A_TOKUI_ID) AS CNT"
        + " FROM ("
        + "SELECT "
        + HINT1
        + " A_TOKUI_ID"
        + " FROM"
        + " E_TOKUI"
        + " WHERE"
        + " (A_LINK_FLG = "
        + LinkFlgConstants.LINK_EIGYO
        + " AND"
        + " A_EIGYO_CD = ?)"
        + " UNION ALL"
        + " SELECT "
        + HINT2
        + " A_TOKUI_ID"
        + " FROM"
        + " E_TOKUI"
        + " WHERE"
        + " (A_LINK_FLG = "
        + LinkFlgConstants.LINK_SC
        + " AND"
        + " A_EIGYO_CD = ?"
        + " AND"
        + " A_SC_CD = ?)"
        + " UNION ALL"
        + " SELECT "
        + HINT3
        + " A_TOKUI_ID"
        + " FROM"
        + " E_TOKUI"
        + " WHERE"
        + " (A_LINK_FLG = "
        + LinkFlgConstants.LINK_BILL
        + " AND"
        + " A_EIGYO_CD = ?"
        + " AND"
        + " A_SC_CD = ?"
        + " AND"
        + " A_BILL_ID = ?))";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public BillSingularInfoUmGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {

        SingularInfoUmGetBO paramBO = (SingularInfoUmGetBO) bo;
        int index = 0;

        ps.setInt(++index, paramBO.getEigyoCd());

        ps.setInt(++index, paramBO.getEigyoCd());
        ps.setInt(++index, paramBO.getScCd());

        ps.setInt(++index, paramBO.getEigyoCd());
        ps.setInt(++index, paramBO.getScCd());
        ps.setString(++index, paramBO.getBillId());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList lst = new ArrayList();
        if (rs != null) {
            while (rs.next()) {

                SingularInfoUmGetBO result = new SingularInfoUmGetBO();
                result.setCount(rs.getInt("CNT"));
                lst.add(result);
            }
        }
        return lst;
    }
}

/*
 * $Log: BillSingularInfoUmGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
