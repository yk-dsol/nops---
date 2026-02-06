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
 * <p>[概 要] 計測現用チェック処理DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 平山 剛士 初版
 */

public final class KanniThrhldWizGenyouChkKeisokuDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizGenyouChkKeisokuDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測現用チェック処理DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP = "INDEX(E_KEISOKU E_KEISOKU_N1) ";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT
    = DBUtil.createSelHint(HINT_TMP, "KanniThrhldWizGenyouChkKeisokuDAO");

    /**
     * 簡易しきい値簡易しきい値管理ID検索用のSQL文です。
     */
    private static final String SELECT_SQL =
                    "SELECT "
                    + HINT
                    + " A_KEISOKU_ID"
                    + " FROM"
                    + " E_KEISOKU"
                    + " WHERE"
                    + " E_KEISOKU.A_SOTI_ID = ?"
                    + " AND E_KEISOKU.A_KEISOKU_CD = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public KanniThrhldWizGenyouChkKeisokuDAO(String userId) {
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

                // 計測・計測ID
                row.setKeisokuId(rsWrap.getString("A_KEISOKU_ID"));

                // リストにSQL取得結果を結合する
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: KanniThrhldWizGenyouChkKeisokuDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
