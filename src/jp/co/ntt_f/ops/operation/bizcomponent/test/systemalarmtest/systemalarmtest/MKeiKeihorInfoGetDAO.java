package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] Ｍ系警報履歴情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/08 原口 雅則 初版
 */
public final class MKeiKeihorInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MKeiKeihorInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "Ｍ系警報履歴情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT1 = DBUtil.createSelHint("INDEX(A E_KEIHOR_P)", "MKeiKeihorInfoGetDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT2 = DBUtil.createSelHint(
            "LEADING(C)"
            + " INDEX(C E_SOTI_N14)"
            + " INDEX(B E_KEIHOR_N4)"
            + " USE_NL(B)", "MKeiKeihorInfoGetDAO");

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT1
        + " A.A_HE_HU_FLG"
        + ", A.A_KHAFU_DT"
        + ", A.A_KEIHODT_SBT"
        + ", A.A_KEIHOUSBT_NM"
        + " FROM"
        + " E_KEIHOR A"
        + " WHERE"
        + " A.A_KEIHO_ID = ("
        + "SELECT "
        + HINT2
        + " MAX(B.A_KEIHO_ID)"
        + " FROM"
        + " E_KEIHOR B"
        + ", E_SOTI C"
        + " WHERE"
        + " C.A_XFER_ID = ?"
        + " AND"
        + " C.A_GENYOU_FLG = "
        + GenyouFlgConstants.FLAG_ON
        + " AND"
        + " B.A_SOTI_ID = C.A_SOTI_ID"
        + " AND"
        + " (B.A_KEIHOUSBT_CD IN ("
        + KeihouSbtCdConstants.SMJ
        + ", "
        + KeihouSbtCdConstants.MJ
        + ", "
        + KeihouSbtCdConstants.POWER_FAILURE
        + ", "
        + KeihouSbtCdConstants.MN
        + ", "
        + KeihouSbtCdConstants.ST
        + ", "
        + KeihouSbtCdConstants.DT
        + ", "
        + KeihouSbtCdConstants.DI
        + ", "
        + KeihouSbtCdConstants.US
        + ")"
        + " OR"
        + " (B.A_KEIHOUSBT_CD = "
        + KeihouSbtCdConstants.COMM_TROUBLE
        + " AND"
        + " B.A_KEIHO_SIST_CD = "
        + KeihoSistCdConstants.SOTI_COMM_ERROR
        + "))"
        + " AND"
        + " B.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND
        + " AND"
        + " B.A_KHAFU_DT >= TO_DATE(?, 'YYYY/MM/DD')"
        + " AND"
        + " B.A_KHAFU_DT <= SYSDATE"
        + ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public MKeiKeihorInfoGetDAO(String userId) {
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

        KeihorInfoGetBO paramBO = (KeihorInfoGetBO) bo;
        int index = 0;

        ps.setString(++index, paramBO.getXferId());
        ps.setString(++index, paramBO.getSrchRangeDate());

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
        ResultSetWrap wrap = new ResultSetWrap(rs);
        if (rs != null) {
            while (rs.next()) {

                KeihorInfoGetBO result = new KeihorInfoGetBO();
                result.setHeHuFlg(wrap.getIntNull("A_HE_HU_FLG"));
                result.setKhafuDt(wrap.getTimestamp("A_KHAFU_DT"));
                result.setKeihodtSbt(wrap.getIntNull("A_KEIHODT_SBT"));
                result.setKeihousbtNm(wrap.getString("A_KEIHOUSBT_NM"));
                lst.add(result);
            }
        }
        return lst;
    }
}

/*
 * $Log: MKeiKeihorInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
