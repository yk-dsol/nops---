package jp.co.ntt_f.ops.base.services.healthcheck.bizcomponent;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;

/**
 * <p>[概 要] ヘルスチェック対象となるプライマリサーバを取得します。</p>
 * <p>[詳 細] サーバ管理テーブルを検索する SQL 文を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class PrimaryServerGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PrimaryServerGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "プライマリサーバ取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "PrimaryServerGetDAO");

    /**
     * SQL 文です。
     */
    private static final String SQL
        = "SELECT "
        + HINT + " "
        + "B.A_IP_ADDRESS, "
        + "B.A_HOST_NM, "
        + "B.A_SERVER_SBT "
        + "FROM "
        + "E_SERVER A, "
        + "E_SERVER B "
        + "WHERE "
        + "A.A_IP_ADDRESS = ? "
        + "AND "
        + "A.A_SERVER_SBT = ? "
        + "AND "
        + "A.A_SERVERM_ID = B.A_SUB_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PrimaryServerGetDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] サーバ管理テーブルを検索する SQL を作成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 文
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatement オブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatement オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(
        PreparedStatement ps,
        IBusinessObject bo
    )   throws SQLException
    {

        SecondaryServerInfoBO info = (SecondaryServerInfoBO)bo;

        int index = 1;
        ps.setString(index++, info.getIpAddress());
        ps.setString(index++, info.getServerSbt());

        return ps;

    }

    /**
     * <p>[概 要] SQL 実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSet オブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();

        if (rs.next()) {
            PrimaryServerInfoBO row = new PrimaryServerInfoBO();
            row.setIpAddress(rs.getString("A_IP_ADDRESS"));
            row.setHostNm(rs.getString("A_HOST_NM"));
            row.setServerSbt(rs.getString("A_SERVER_SBT"));
            list.add(row);
        }

        return list;

    }

}

/*
 * $Log: PrimaryServerGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
