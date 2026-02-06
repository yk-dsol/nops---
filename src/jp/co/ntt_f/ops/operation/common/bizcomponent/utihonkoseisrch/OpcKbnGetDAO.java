package jp.co.ntt_f.ops.operation.common.bizcomponent.utihonkoseisrch;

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
 * <p>[概 要] 東西ＯＰＣ識別ＣＤ取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class OpcKbnGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpcKbnGetDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "東西ＯＰＣ識別ＣＤ取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "OpcKbnGetDAO");


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public OpcKbnGetDAO(String userId) {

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
        String strSql = "";
        // SELECT句
        strSql += "SELECT " + HINT + " B.A_OPSSBT_CD ";
        // FROM句
        strSql += "FROM E_EIGYO A ";
        strSql += ",E_SITEN B ";
        // WHERE句
        strSql += "WHERE A.A_EIGYO_CD = ? ";
        strSql += "AND A.A_GENYOU_FLG = ? ";
        strSql += "AND B.A_SITEN_CD   = A.A_SITEN_CD ";
        strSql += "AND B.A_GENYOU_FLG = ? ";

        return strSql;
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

        OpcKbnSrchBO paramBO = (OpcKbnSrchBO) bo;

        int index = 0;
        ps.setLong(++index, paramBO.getEigyoCd());
        ps.setLong(++index, GenyouFlgConstants.FLAG_ON);
        ps.setLong(++index, GenyouFlgConstants.FLAG_ON);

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
            if (rs.next()) {
                list.add(rs.getBigDecimal("A_OPSSBT_CD"));
            }
        }

        return list;
    }

}

/*
 * $Log: OpcKbnGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
