package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.search;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizResBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 簡易しきい値簡易しきい値計測単位取得DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/08 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/08 平山 剛士 初版
 */

public final class KanniThrhldWizGetKeisokuTaniDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizGetKeisokuTaniDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易しきい値簡易しきい値計測単位取得DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP =
        "LEADING(E_KEISOKU) "
        + "INDEX(E_KEISOKU E_KEISOKU_N1) "
        + "INDEX(E_KEISOKU_TANI E_KEISOKU_TANI_P) "
        + "USE_NL(E_KEISOKU_TANNI) ";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT
    = DBUtil.createSelHint(HINT_TMP, "KanniThrhldWizGetKeisokuTaniDAO");

    /**
     * 簡易しきい値簡易しきい値管理ID検索用のSQL文です。
     */
    private static final String SELECT_SQL =
                    "SELECT "
                    + HINT
                    + "  E_KEISOKU.A_KEISOKUTANSISBT_CD,"
                    + "  E_KEISOKU_TANI.A_KEISOKUTANI_NM,"
                    + "  E_KEISOKU_TANI.A_KYOKUSEI"
                    + " FROM"
                    + "  E_KEISOKU,"
                    + "  E_KEISOKU_TANI"
                    + " WHERE"
                    + "  E_KEISOKU.A_SOTI_ID  = ?"
                    + "  AND E_KEISOKU.A_KEISOKU_CD  = ?"
                    + "  AND E_KEISOKU.A_KEISOKUTANI_CD = E_KEISOKU_TANI.A_KEISOKUTANI_CD(+)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public KanniThrhldWizGetKeisokuTaniDAO(String userId) {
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

        return SELECT_SQL;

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

        // 簡易しきい値ウィザードの起動情報BOを使用
        KanniThrhldWizReqBO paramBO = (KanniThrhldWizReqBO) bo;

        // 電文中の監視装置ID
         ps.setString(1, paramBO.getKeyEnData().getSotiId());
        // 電文中の計測内容CD
         ps.setInt(2, paramBO.getKeyEnData().getKeisokuCd());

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

        // 返却用リストを定義
        List list = new ArrayList();

        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);
            while (rsWrap.next()) {
                // 簡易しきい値作成ウィザード結果BOを定義
                KanniThrhldWizResBO row = new KanniThrhldWizResBO();

                // 計測端子種別CDを設定する
                row.setKeisokutansisbtCd(rsWrap.getInt("A_KEISOKUTANSISBT_CD"));
                // 計測単位名称を設定する
                row.setKeisokutaniNm(rsWrap.getString("A_KEISOKUTANI_NM"));
                // 極性を設定する
                row.setKyokuseiNm(rsWrap.getString("A_KYOKUSEI"));

                // 返却電文にSQL取得結果を結合する
                 list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: KanniThrhldWizGetKeisokuTaniDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
