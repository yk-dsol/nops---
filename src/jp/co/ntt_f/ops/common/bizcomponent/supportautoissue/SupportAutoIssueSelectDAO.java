package jp.co.ntt_f.ops.common.bizcomponent.supportautoissue;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応自動発行条件要否検索のDAOクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 監視サーバ、通信サーバ共通利用</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/12　v3_2-16　新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/12 李 哲換 v3_2-16 初版
 */
public final class SupportAutoIssueSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportAutoIssueSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測しきい値逸脱対応自動発行条件要否取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
            "INDEX(E_AUTOTAIOU_MNG E_AUTOTAIOU_MNG_N1)",
            "SupportAutoIssueSelectDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        " SELECT " + HINT
        + "    COUNT(E_AUTOTAIOU_MNG.A_AUTOTAIOU_ID) as COUNT_VAL "
        + "FROM "
        + "    E_AUTOTAIOU_MNG "
        + "WHERE "
        + "    E_AUTOTAIOU_MNG.A_KEIHOUSBT_CD = ?   "//--警報電文.警報種別CD
        + "AND "
        + "    (E_AUTOTAIOU_MNG.A_KEIHO_SIBT_CD = ?  "// --警報電文.警報識別CD
        + "    OR"
        + "    E_AUTOTAIOU_MNG.A_KEIHO_SIBT_CD = 0) "
        + "AND "
        + "   (E_AUTOTAIOU_MNG.A_KEIHO_SIST_CD = ?  "// --警報電文・警報識別詳細CD
        + "    OR "
        + "    E_AUTOTAIOU_MNG.A_KEIHO_SIST_CD = 0) ";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SupportAutoIssueSelectDAO(String newUserId) {

        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        SupportAutoIssueSelectInputBO supportAutoIssueSelectInputBO = (SupportAutoIssueSelectInputBO)bo;

        //警報種別CD
        ps.setInt(1, supportAutoIssueSelectInputBO.getKeihousbtCdw());
        //警報識別CD
        ps.setInt(2, supportAutoIssueSelectInputBO.getKeihoSibtCdw());
        //警報識別詳細CD
        ps.setInt(3, supportAutoIssueSelectInputBO.getKeihoSistCdw());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {
            lst.add(rsW.getIntegerClass("COUNT_VAL"));
        }

        return lst;
    }

}

/*
 * $Log: SupportAutoIssueSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
