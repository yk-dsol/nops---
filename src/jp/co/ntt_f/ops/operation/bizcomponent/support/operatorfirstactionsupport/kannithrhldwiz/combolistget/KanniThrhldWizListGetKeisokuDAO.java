package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.combolistget;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KyokuseiConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeisokuListBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 計測内容一覧リスト取得DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 平山 剛士 初版
 */

public final class KanniThrhldWizListGetKeisokuDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizListGetKeisokuDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測内容一覧リスト取得DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP =
        "LEADING(E_KEISOKU) "
        + "INDEX(E_KEISOKU E_KEISOKU_N3) "
        + "INDEX(E_KEISOKUNAIYO E_KEISOKUNAIYO_P) "
        + "INDEX(E_KEISOKU_TANI E_KEISOKU_TANI_P) "
        + "USE_NL(E_KEISOKUNAIYO E_KEISOKU_TANI)";


    /**
     * ヒント句の作成です。
     */
    private static final String HINT
    = DBUtil.createSelHint(HINT_TMP, "KanniThrhldWizListGetKeisokuDAO");

    /**
     * ビル一覧リスト個別監視エリア検索用のSQL文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " E_KEISOKU.A_KEISOKU_CD,"
        + " E_KEISOKUNAIYO.A_KEISOKU_NM,"
        + " E_KEISOKU_TANI.A_KYOKUSEI,"
        + " E_KEISOKU_TANI.A_KEISOKUTANI_NM,"
        + " E_KEISOKU.A_KEISOKUTANSISBT_CD"
        + " FROM"
        + " E_KEISOKU,"
        + " E_KEISOKUNAIYO,"
        + " E_KEISOKU_TANI"
        + " WHERE"
        + " E_KEISOKU.A_SOTI_ID = ?"
        + " AND E_KEISOKU.A_KEISOKU_CD = E_KEISOKUNAIYO.A_KEISOKU_CD"
        + " AND E_KEISOKU.A_KEISOKUTANI_CD = E_KEISOKU_TANI.A_KEISOKUTANI_CD(+)"
        + " ORDER BY E_KEISOKU.A_KEISOKU_CD";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public KanniThrhldWizListGetKeisokuDAO(String userId) {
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

        // 電文中の監視装置ID
        ps.setString(1, paramBO.getSotiId());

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
                // 計測内容一覧リストBO
                OpeFstActSptComKeisokuListBO row = new OpeFstActSptComKeisokuListBO();

                // 計測・計測内容CD
                row.setKeisokuCd(rsWrap.getInt("A_KEISOKU_CD"));
                // 計測内容・計測内容名称
                row.setKeisokuNm(rsWrap.getString("A_KEISOKU_NM"));
                // 計測単位・極性
                row.setKyokuseiNm(rsWrap.getString("A_KYOKUSEI"));
                // 返却用に値を再設定する(極性が1の場合、マイナス、それ以外は半角スペース)
                if (row.getKyokuseiNm().equals(KyokuseiConstants.MINUS)) {
                    row.setKyokuseiNm(PaddingCharConstants.SINGLE_HYPHEN);
                } else {
                    row.setKyokuseiNm(PaddingCharConstants.PADDING_CHAR);
                }
                // 計測単位・計測単位CD
                int keisokutansisbtCd = rsWrap.getInt("A_KEISOKUTANSISBT_CD");
                // 計測単位・計測単位名称
                String keisokutaniNm = rsWrap.getString("A_KEISOKUTANI_NM");
                // 返却リストの計測端子種別CDが2の場合、計測単位名称に"分"を設定
                if (keisokutansisbtCd == 2) {
                    row.setKeisokutaniNm("分");
                // 計測単位名称がNULLの場合、計測単位名称に半角スペースを設定
                } else if (keisokutaniNm.equals(null)) {
                    row.setKeisokutaniNm(PaddingCharConstants.PADDING_CHAR);
                } else {
                    row.setKeisokutaniNm(rsWrap.getString("A_KEISOKUTANI_NM"));
                }

                // リストにSQL取得結果を結合する
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: KanniThrhldWizListGetKeisokuDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
