package jp.co.ntt_f.ops.mediation.bizcomponent.base.switchover;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;

/**
 * <p>[概 要] 切替対象となるセンタ接続装置を取得します。</p>
 * <p>[詳 細] センタ接続装置・通信サーバ管理テーブルを検索する SQL 文を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class CenterConnectEquipGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CenterConnectEquipGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "CenterConnectEquipGetDAO");

    /**
     * SQL 文です。
     */
    private static final String SQL
        = "SELECT "
        + "B.A_IP_ADDRESS, "
        + "A.A_CENTER_DIV_ID "
        + "FROM "
        + "E_CENT_TUSIN A, "
        + "E_CENTER_DIV B "
        + "WHERE "
        + "A.A_IP_ADDRESS = ? "
        + "AND "
        + "A.A_PATH_FLG = ? "
        + "AND "
        + "B.A_CENTER_DIV_ID = A.A_CENTER_DIV_ID "
        + "AND "
        + "B.A_GENYOU_FLG = ? ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザ ID
     */
    public CenterConnectEquipGetDAO(String functionName, String userId) {
        super(functionName, userId);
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

        CenterConnectEquipGetBO concreteBO = (CenterConnectEquipGetBO)bo;

        int index = 1;
        ps.setString(index++, concreteBO.getIpAddress());
        ps.setInt(index++, PathFlgConstants.CONNECT);
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);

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

        List rows = new ArrayList();

        while (rs.next()) {
            CenterConnectEquipGetBO row = new CenterConnectEquipGetBO();
            row.setIpAddress(rs.getString("A_IP_ADDRESS"));
            row.setCenterDivId(rs.getString("A_CENTER_DIV_ID").trim());
            rows.add(row);
        }

        return rows;

    }

}

/*
 * $Log: CenterConnectEquipGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
