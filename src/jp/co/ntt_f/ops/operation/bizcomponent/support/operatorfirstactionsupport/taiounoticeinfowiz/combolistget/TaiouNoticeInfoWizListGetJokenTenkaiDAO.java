package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.combolistget;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 条件展開一覧リスト・サービスセンタ取得DAOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/25 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/25 鄭 宰奉 初版
 */

public class TaiouNoticeInfoWizListGetJokenTenkaiDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizListGetJokenTenkaiDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "条件展開一覧リスト・サービスセンタ取得DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP =
        " LEADING(E_SITEN) USE_NL(E_EIGYO E_SC) "
        + "INDEX(E_SC E_SC_N2) "
        + "INDEX(E_EIGYO E_EIGYO_N1)"
        + "INDEX(E_SITEN E_SITEN_N1)";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT1
    = DBUtil.createSelHint(HINT_TMP, "TaiouNoticeInfoWizListGetJokenTenkaiDAO");

    /**
     * 監視装置IDを求めるSQL
     */
    private static final String SELECT_SQL =
                    "SELECT "
                    + HINT1
                    + " E_SC.A_EIGYO_CD AS EIGYO_CD,"
                    + " E_SC.A_SC_CD AS SC_CD,"
                    + " E_SC.A_SC_NM AS SC_NM,"
                    + " E_EIGYO.A_EIGYO_NM AS EIGYO_NM"
                    + " FROM"
                    + " E_SC,"
                    + " E_EIGYO,"
                    + " E_SITEN"
                    + " WHERE"
                    + " E_SC.A_GYKKNS_FLG = 0"
                    + " AND E_SC.A_GENYOU_FLG = 1"
                    + " AND E_SC.A_SITEN_CD = E_SITEN.A_SITEN_CD"
                    + " AND E_SITEN.A_GENYOU_FLG = 1"
                    + " AND E_SITEN.A_OPSSBT_CD = ?"
                    + " AND E_SC.A_EIGYO_CD = E_EIGYO.A_EIGYO_CD"
                    + " AND E_EIGYO.A_GENYOU_FLG = 1"
                    + " ORDER BY"
                    + " E_SC.A_EIGYO_CD,"
                    + " E_SC.A_SC_CD";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TaiouNoticeInfoWizListGetJokenTenkaiDAO(String userId) {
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

            ps.setInt(1, paramBO.getSelectOpcSbtCd());     // 電文中の選択ＯＰＣ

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
                // サービスセンタコンボリスト
                TaiouNoticeInfoWizJokenTenkaiScNmListBO row = new TaiouNoticeInfoWizJokenTenkaiScNmListBO();

                // 県域支店CD
                row.setEigyoCd(rsWrap.getInt("EIGYO_CD"));
                // 県域支店名称
                row.setEigyoNm(rsWrap.getString("EIGYO_NM"));
                // サービスセンタCD
                row.setScCd(rsWrap.getInt("SC_CD"));
                // サービスセンタ名称
                row.setScNm(rsWrap.getString("SC_NM"));
                // リストにSQL取得結果を結合する
                list.add(row);
            }
        }
        return list;
    }
}

