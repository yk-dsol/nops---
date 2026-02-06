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
 * <p>[概 要] 接続可能な監視サーバを取得します。</p>
 * <p>[詳 細] サーバ管理テーブルを検索する SQL 文を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class AvailableMonitorServerGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AvailableMonitorServerGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "接続先監視サーバ取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "AvailableMonitorServerGetDAO");

    /**
     * SQL 文です。
     */
    private static final String SQL
        = "SELECT "
        + HINT + " "
        + "A_IP_ADDRESS, "
        + "A_HOST_NM "
        + "FROM "
        + "E_SERVER "
        + "WHERE "
        + "A_SVR_JOTAI_FLG = ? "
        + "START WITH "
        + "A_SERVERM_ID = ? "
        + "CONNECT BY "
        + "PRIOR A_SUB_ID != ? "
        + "AND "
        + "PRIOR A_SUB_ID = A_SERVERM_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AvailableMonitorServerGetDAO() {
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
        ps.setInt(index++, obj.getSvrJotaiFlg());
        ps.setLong(index++, obj.getServermId());
        ps.setLong(index++, obj.getSubId());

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

        // この DAO の呼び出し元では検索結果が 1 件あればいいので、
        // 検索結果の先頭レコードのみを返す。
        if (rs.next()) {
            ServerManageInfoBO record = new ServerManageInfoBO();
            record.setIpAddress(rs.getString("A_IP_ADDRESS"));
            record.setHostNm(rs.getString("A_HOST_NM"));
            list.add(record);
        }

        return list;

    }

}

/*
 * $Log: AvailableMonitorServerGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
