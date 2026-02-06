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
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComEigyoComboBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 県域コンボリストピンポイント取得DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/04/01 CW32-0378SI 対応により追加。</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/04/01 平山 剛士 初版
 */

public final class KanniThrhldWizComboGetEigyoPinpointDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizComboGetEigyoPinpointDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "県域コンボリストピンポイント取得DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP =
        "INDEX(E_EIGYO E_EIGYO_N1) ";

    /**
     * ヒント句2です。
     */
    private static final String HINT_TMP2 =
        "INDEX(E_PIN_PNT E_PIN_PNT_N1) ";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT
    = DBUtil.createSelHint(HINT_TMP, "KanniThrhldWizComboGetEigyoPinpointDAO");
    /**
     * ヒント句2の作成です。
     */
    private static final String HINT2
    = DBUtil.createSelHint(HINT_TMP2, "KanniThrhldWizComboGetEigyoPinpointDAO");

    /**
     * 県域コンボリストピンポイント検索用のSQL文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " E_EIGYO.A_EIGYO_CD,"
        + " E_EIGYO.A_EIGYO_NM"
        + " FROM"
        + " E_EIGYO,"
        + " (SELECT"
        + " DISTINCT "
        + HINT2
        + " E_PIN_PNT.A_EIGYO_CD"
        + "  FROM"
        + "    E_PIN_PNT,"
        + "    E_SITEN "
        + "  WHERE"
        + "    E_PIN_PNT.A_TERM_ID =  ? "
        + "    AND E_SITEN.A_GENYOU_FLG = 1"
        + "    AND E_SITEN.A_OPSSBT_CD = ?"
        + "    AND E_PIN_PNT.A_SITEN_CD = E_SITEN.A_SITEN_CD"
        + "    ORDER BY E_PIN_PNT.A_EIGYO_CD) W"
        + " WHERE"
        + "   E_EIGYO.A_EIGYO_CD = W.A_EIGYO_CD"
        + "   AND E_EIGYO.A_GENYOU_FLG = 1";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public KanniThrhldWizComboGetEigyoPinpointDAO(String userId) {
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
        // 電文中の選択OPC
        ps.setInt(2, paramBO.getSelectOpcSbtCd());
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
                // 県域コンボリストBO
                OpeFstActSptComEigyoComboBO row = new OpeFstActSptComEigyoComboBO();

                // 県域支店・県域支店CD
                row.setEigyoCd(rsWrap.getInt("A_EIGYO_CD"));
                // 県域支店・県域支店名称
                row.setEigyoNm(rsWrap.getString("A_EIGYO_NM"));

                // リストにSQL取得結果を結合する
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: KanniThrhldWizComboGetEigyoPinpointDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
