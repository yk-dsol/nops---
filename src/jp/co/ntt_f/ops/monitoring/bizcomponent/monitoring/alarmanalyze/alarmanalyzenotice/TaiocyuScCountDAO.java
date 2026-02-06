package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzenotice;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GykknsFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] サービスセンタの該当レコード数を求めるクラスです。</p>
 * <p>[詳 細] 検索条件が一致するレコードの件数を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/02/19 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/02/19 方 頴慧 初版
 */
public final class TaiocyuScCountDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiocyuScCountDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "サービスセンタカウント処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("INDEX(E_SC E_SC_P)",
                                      "TaiocyuScCountDAO");

    /**
     * 検索用SQL文です。
     */
    private static final String SQL =
        "SELECT "
        + HINT + " "
        +     "COUNT(A_SC_CD) CNT "
        + "FROM "
        +     "E_SC "
        + "WHERE "
        +     "A_SC_RID = ? "
        + "AND "
        +     "A_GYKKNS_FLG = " + GykknsFlgConstants.FLAG_OFF;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TaiocyuScCountDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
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

        ArrayList list = new ArrayList();

        if (rs.next()) {

            list.add(rs.getBigDecimal("CNT"));

        }

        return list;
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

        TaiocyuSelectBO paramBo = (TaiocyuSelectBO) bo;
        int index = 0;
        ps.setLong(++index, paramBo.getScRid()); //サービスセンタ履歴ID

        return ps;
    }
}

/*
 * $Log: TaiocyuScCountDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.3  2007/03/06 06:02:21  k-hou
 * SI修正(SI061)
 *
 * Revision 1.2  2007/02/24 11:11:32  y-nakajima
 * UT Complete(停電) 中嶋確認
 *
 */
