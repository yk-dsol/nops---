package jp.co.ntt_f.ops.mediation.bizcomponent.base.monitorserverget;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;

/**
 * <p>[概 要] 通常の常駐パス接続先となる監視サーバを取得します。</p>
 * <p>[詳 細] サーバ管理テーブルを検索する SQL 文を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class OrdinaryMonitorServerGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OrdinaryMonitorServerGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "接続先監視サーバ取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "OrdinaryMonitorServerGetDAO");

    /**
     * SQL 文です。
     */
    private static final String SQL
        = "SELECT "
        + HINT + " "
        + "B.A_SERVERM_ID, "
        + "B.A_IP_ADDRESS, "
        + "B.A_HOST_NM, "
        + "B.A_SVR_JOTAI_FLG "
        + "FROM "
        + "E_SERVER A, "
        + "E_SERVER B "
        + "WHERE "
        + "A.A_IP_ADDRESS = ? "
        + "AND "
        + "A.A_SERVER_SBT = ? "
        + "AND "
        + "B.A_SERVERM_ID = A.A_SETUZOKU_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OrdinaryMonitorServerGetDAO() {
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

        ServerManageInfoBO obj = (ServerManageInfoBO)bo;

        int index = 1;
        ps.setString(index++, obj.getIpAddress());
        ps.setString(index++, obj.getServerSbt());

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
            ServerManageInfoBO record = new ServerManageInfoBO();
            record.setServermId(rs.getLong("A_SERVERM_ID"));
            record.setIpAddress(rs.getString("A_IP_ADDRESS"));
            record.setHostNm(rs.getString("A_HOST_NM"));
            record.setSvrJotaiFlg(rs.getInt("A_SVR_JOTAI_FLG"));
            list.add(record);
        }

        return list;

    }

}

/*
 * $Log: OrdinaryMonitorServerGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
