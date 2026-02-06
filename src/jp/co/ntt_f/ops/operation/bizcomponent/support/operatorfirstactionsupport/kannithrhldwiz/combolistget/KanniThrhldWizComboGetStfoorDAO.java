package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.combolistget;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComFloorComboBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] フロアコンボリスト取得DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 平山 剛士 初版
 */

public final class KanniThrhldWizComboGetStfoorDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizComboGetStfoorDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "フロアコンボリスト取得DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP =
        "LEADING(S) "
        + "USE_NL(E_STFOOR) "
        + "INDEX(E_STFOOR E_STFOOR_P) ";

    /**
     * ヒント句2です。
     */
    private static final String HINT_TMP2 =
        "LEADING(E_SOTI) "
        + "USE_NL(E_KEISOKU E_SISNKAI) "
        + "INDEX(E_SOTI E_SOTI_N2) "
        + "INDEX(E_KEISOKU E_KEISOKU_N3) "
        + "INDEX(E_SISNKAI E_SISNKAI_N2)";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT
    = DBUtil.createSelHint(HINT_TMP, "KanniThrhldWizComboGetStfoorDAO");

    /**
     * ヒント句2の作成です。
     */
    private static final String HINT2
    = DBUtil.createSelHint(HINT_TMP2, "KanniThrhldWizComboGetStfoorDAO");

    /**
     * フロアコンボリスト検索用のSQL文です。
     */
    private static final String SELECT_SQL =
                    "SELECT "
                    + HINT
                    + " E_STFOOR.A_FLOOR_CD, "
                    + " E_STFOOR.A_FLOOR_NM "
                    + "FROM "
                    + " E_STFOOR, "
                    + "  (SELECT "
                    + HINT2
                    + "  DISTINCT "
                    + "  E_SOTI.A_FLOOR_CD AS FLOOR_CD "
                    + " FROM "
                    + "  E_SOTI, "
                    + "  E_KEISOKU, "
                    + "  E_SISNKAI "
                    + " WHERE "
                    + "  E_SOTI.A_BILL_ID = ? "
                    + "  AND E_SOTI.A_GENYOU_FLG = 1 "
                    + "  AND E_SOTI.A_SOTI_ID = E_KEISOKU.A_SOTI_ID "
                    + "  AND E_SOTI.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD "
                    + "  AND E_SISNKAI.A_GYK_FLG = 0 "
                    + "  AND E_SISNKAI.A_GENYOU_FLG = 1) S "
                    + "WHERE "
                    + " E_STFOOR.A_FLOOR_CD = S.FLOOR_CD ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public KanniThrhldWizComboGetStfoorDAO(String userId) {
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
        // コンボ・一覧リスト取得要求BOを使用
        OpeFstActSptComComboListGetReqBO paramBO = (OpeFstActSptComComboListGetReqBO) bo;

        // 電文中のビルID
        ps.setString(1, paramBO.getBillId());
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
                // フロアコンボリストBOを定義
                OpeFstActSptComFloorComboBO row = new OpeFstActSptComFloorComboBO();

                // 設置フロア・設置フロアCD
                row.setFloorCd(rsWrap.getInt("A_FLOOR_CD"));
                // 設置フロア・設置フロア名称
                row.setFloorNm(rsWrap.getString("A_FLOOR_NM"));

                // リストにSQL取得結果を結合する
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: KanniThrhldWizComboGetStfoorDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
