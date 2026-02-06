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
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComScComboBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] サービスセンタコンボリスト個別監視エリア取得処理DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規
 *           2017/07/06 III-V1-4 対応。</p>
 * <p>Copyright(c) 2007,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 2007/12/21 平山 剛士 初版
 * @author 2017/07/06 田頭 翼 III-V1-4 変更
 */

public final class KanniThrhldWizComboGetScKobetuDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizComboGetScKobetuDAO.java,v 1.3 2017/07/06 09:07:59 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "サービスセンタコンボリスト個別監視エリア取得処理DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP =
        "LEADING(E_KTERM_KOAREA) "
        + "INDEX(E_SC E_SC_N1) "
        + "INDEX(E_KTERM_KOAREA E_KTERM_KOAREA_N1) "
        + "USE_NL(E_SC) ";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT
    = DBUtil.createSelHint(HINT_TMP, "KanniThrhldWizComboGetScKobetuDAO");

    /**
     * サービスセンタコンボリスト個別監視エリア検索用のSQL文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " DISTINCT "
        + " E_SC.A_SC_CD, "
        + " E_SC.A_SC_NM "
        + "FROM "
        + " E_SC, "
        + " E_KTERM_KOAREA "
        + "WHERE "
        + " E_KTERM_KOAREA.A_TERM_ID = ? "
        + " AND E_KTERM_KOAREA.A_EIGYO_CD = ? "
        + " AND E_KTERM_KOAREA.A_SC_CD = E_SC.A_SC_CD "
        + " AND E_SC.A_GYKKNS_FLG = 0 "
        //III-V1-4 修正開始
        //+ " AND E_SC.A_GENYOU_FLG = 1 ";
        + " AND E_SC.A_GENYOU_FLG = 1 "
        + "ORDER BY "
        + " E_SC.A_SC_CD ";
        //III-V1-4 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public KanniThrhldWizComboGetScKobetuDAO(String userId) {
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

        // 電文中の電文中の端末管理ID
        ps.setString(1, paramBO.getTermId());
        // 電文中の県域支店CD
        ps.setInt(2, paramBO.getEigyoCd());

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
                // サービスセンタコンボリストBO
                OpeFstActSptComScComboBO row = new OpeFstActSptComScComboBO();

                // サービスセンタ・サービスセンタCD
                row.setScCd(rsWrap.getInt("A_SC_CD"));
                // サービスセンタ・サービスセンタ名称
                row.setScNm(rsWrap.getString("A_SC_NM"));

                // リストにSQL取得結果を結合する
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: KanniThrhldWizComboGetScKobetuDAO.java,v $
 * Revision 1.3  2017/07/06 09:07:59  t.tagashira
 * SQLの修正
 * 「ORDER BY E_SC.A_SC_CD」の追加
 *
 */
