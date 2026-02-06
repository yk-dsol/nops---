package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備資産管理事務所取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class EquipAsstManageOfficeGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipAsstManageOfficeGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備資産管理事務所取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EquipAsstManageOfficeGetDAO");


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EquipAsstManageOfficeGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }


    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" A.A_SISNJGSH_CD AS COLUMN1 ");
        sql.append(",A.A_SISNJGSH_NM AS COLUMN2 ");
        sql.append("FROM ");
        sql.append(" E_SISNJGSH A ");
        sql.append(",E_SOTI B ");
        sql.append("WHERE ");
        sql.append("    B.A_SOTI_ID = ? ");
        sql.append("AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append("AND A.A_SISNKAI_CD = B.A_SISNKAI_CD ");
        sql.append("AND A.A_SISNJGSH_CD = B.A_SISNJGSH_CD ");
        sql.append("AND A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append("ORDER BY ");
        sql.append(" COLUMN1 ");
        return sql.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                                                            throws SQLException {

        EquipAsstManageOfficeGetBO paramBO = (EquipAsstManageOfficeGetBO) bo;

        int index = 0;
        ps.setString(++index, paramBO.getSotiId());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();
        if (rs != null) {
            while (rs.next()) {
                list.add(rs.getBigDecimal("COLUMN1"));
                list.add(rs.getString("COLUMN2"));
            }
        }
        return list;
    }

}

/*
 * $Log: EquipAsstManageOfficeGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
