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
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetResBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 個別監視／基本監視区分取得DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/01 CW32-0378SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 平山 剛士 初版
 * @author 2008/04/01 平山 剛士 CW32-0378SI修正
 */

public final class KanniThrhldWizComboGetEigyoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizComboGetEigyoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "個別監視／基本監視区分取得DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP = //"INDEX(E_TERM E_TERM_N1) ";
        "LEADING(E_EIGYO)"
        + " INDEX(E_EIGYO E_EIGYO_N1)"
        + " INDEX(E_SITEN E_SITEN_N1)"
        + " USE_NL(E_SITEN)";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT
    = DBUtil.createSelHint(HINT_TMP, "KanniThrhldWizComboGetEigyoDAO");

    /**
     * 個別監視／基本監視区分検索用のSQL文です。
     */
    private static final String SELECT_SQL =
        // CW32-0378 SI修正開始
//      "SELECT "
//      + HINT
//      + " A_KANSI_FLG"
//      + " FROM"
//      + " E_TERM"
//      + " WHERE"
//      + " A_TERM_ID = ?"
//      + " AND A_USERKBN_CD = ?";
        "SELECT "
        + HINT
        + " A_KANSI_FLG,"
        + " A_KTERM_SBT"
        + " FROM"
        + " E_TERM"
        + " WHERE"
        + " A_TERM_ID = ?"
        + " AND A_USERKBN_CD = ?";
        // CW32-0378 SI修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public KanniThrhldWizComboGetEigyoDAO(String userId) {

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

        // 電文中の端末管理ID
        ps.setString(1, paramBO.getTermId());
        // 電文中のユーザ区分CD
        ps.setInt(2, paramBO.getUserKbnCd());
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
                // コンボ・一覧リスト取得結果BOを定義
                OpeFstActSptComComboListGetResBO row = new OpeFstActSptComComboListGetResBO();

                // CW32-0378 SI修正開始
//              // 端末管理・個別監視フラグ
//              int kansiFlg = rsWrap.getInt("A_KANSI_FLG");
//              // 取得結果の監視フラグが1（個別監視）の場合、個別監視／基本監視区分に1（個別監視）を設定
//              if (kansiFlg == OpeFstActSptComComboListGetResBO.KANSI_FLG_KOBETU) {
//                  row.setKansiFlg(OpeFstActSptComComboListGetResBO.KANSI_FLG_KOBETU);
//              }

                // 端末管理・個別監視フラグ
                row.setKansiFlg(rsWrap.getInt("A_KANSI_FLG"));
                // 端末管理・監視端末種別CD
                row.setKansiTermSbtCd(rsWrap.getInt("A_KTERM_SBT"));
                // CW32-0378 SI修正終了

                // リストにSQL取得結果を結合する
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: KanniThrhldWizComboGetEigyoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
