package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 遠隔制御設定の存在チェッククラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/7 CWK2-0093 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/3/7 藤本 薫 CWK2-0093 SI3 SQL改善
 */
public final class RemoteCtrlExistCheckDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlExistCheckDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "遠隔制御設定の存在チェック処理";

    // CWK2-0093 SI3 修正開始
    // /**
    //  * ヒント句です。
    //  */
    // private static final String HINT = DBUtil.createSelHint("",
    //                 "RemoteCtrlExistCheckDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint
        ("USE_NL(a b) INDEX(a E_REQUEST_N6) INDEX(b E_REMCONTL_P)", "RemoteCtrlExistCheckDAO");
    // CWK2-0093 SI3 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RemoteCtrlExistCheckDAO(String userId) {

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
        sql.append(" COUNT(b.A_ENKSE_ID) AS COUNT ");
        sql.append("FROM ");
        sql.append(" E_REQUEST a ");
        sql.append(",E_REMCONTL b ");
        sql.append("WHERE ");
        sql.append("     a.A_SOTI_ID = ? ");
        sql.append(" AND a.A_YOUKYU_SBT = ? ");
        sql.append(" AND b.A_ENKSE_ID = a.A_ENKSE_ID ");
        sql.append(" AND b.A_CONTL_KBN = ? ");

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

        RemoteCtrlExistCheckBO paramBO = (RemoteCtrlExistCheckBO) bo;

        int index = 0;
        ps.setString(++index, paramBO.getSotiId());
        ps.setInt(++index, YoukyuSbtConstants.REMOTE_CONTROL);
        ps.setInt(++index, ContlKbnCdConstants.INITIAL_VALUE);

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
                list.add(rs.getBigDecimal("COUNT"));
            }
        }
        return list;
    }

}

/*
 * $Log: RemoteCtrlExistCheckDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
