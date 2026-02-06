package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.search;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizResBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 監視装置監視装置ID検索DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/11 CW32-0465SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 平山 剛士 初版
 * @author 2008/04/11 平山 剛士 CW32-0465SI修正
 */

public final class KanniThrhldWizSotiIdSrchDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizSotiIdSrchDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視装置監視装置ID検索DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP =
        "LEADING(E_SOTI) "
        + "INDEX(E_SOTI E_SOTI_N1) "
        + "INDEX(E_EIGYO E_EIGYO_N1) "
        + "INDEX(E_SC E_SC_N1) "
        + "INDEX(E_KIKIBILL E_KIKIBILL_N1) "
        + "INDEX(E_STFOOR E_STFOOR_P) "
        + "INDEX(E_SISNKAI E_SISNKAI_N2) "
        + "USE_NL(E_EIGYO E_SC E_KIKIBILL E_STFOOR E_SISNKAI) ";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT
    = DBUtil.createSelHint(HINT_TMP, "KanniThrhldWizSotiIdSrchDAO");

    /**
     * 簡易しきい値簡易しきい値管理ID検索用のSQL文です。
     */
    private static final String SELECT_SQL =
                    "SELECT "
                    + HINT
                    + "  E_SOTI.A_SOTI_ID,"
                    + "  E_SOTI.A_BILL_ID,"
                    + "  E_SOTI.A_SOT_NM1,"
                    + "  E_SOTI.A_SOT_NM2,"
                    + "  E_SOTI.A_GOKI,"
                    + "  E_EIGYO.A_EIGYO_NM,"
                    + "  E_SC.A_SC_NM,"
                    + "  E_KIKIBILL.A_BILL_NM,"
                    + "  E_STFOOR.A_FLOOR_NM,"
                    + "  E_SISNKAI.A_GYK_FLG"
                    + " FROM"
                    + "  E_SOTI,"
                    + "  E_EIGYO,"
                    + "  E_SC,"
                    + "  E_KIKIBILL,"
                    + "  E_STFOOR,"
                    + "  E_SISNKAI"
                    + " WHERE"
                    + "  E_SOTI.A_SOTI_ID  = ?"
                    + "  AND E_SOTI.A_GENYOU_FLG = 1"
                    + "  AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
                    + "  AND E_KIKIBILL.A_GENYOU_FLG = 1"
                    + "  AND E_SOTI.A_EIGYO_CD = E_EIGYO.A_EIGYO_CD"
                    + "  AND E_EIGYO.A_GENYOU_FLG = 1"
                    + "  AND E_SOTI.A_SC_CD = E_SC.A_SC_CD"
                    + "  AND E_SC.A_GENYOU_FLG = 1"
                    + "  AND E_SOTI.A_FLOOR_CD = E_STFOOR.A_FLOOR_CD"
                    + "  AND E_SOTI.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD"
                    + "  AND E_SISNKAI.A_GENYOU_FLG = 1";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public KanniThrhldWizSotiIdSrchDAO(String userId) {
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

                // 監視装置・監視装置ID
                row.getResultEnData().setSotiId(rsWrap.getString("A_SOTI_ID"));
                // 監視装置・ビルID
                row.getResultEnData().setBillId(rsWrap.getString("A_BILL_ID"));
                // 監視装置・監視装置名称（共通）+ 半角スペース +監視装置名称（個別）
                // CW32-0465 SI修正開始
                // row.setSotNm(rsWrap.getString("A_SOT_NM1")
                //         + PaddingCharConstants.PADDING_CHAR + rsWrap.getString("A_SOT_NM2"));
                // 装置名称（個別）の編集→NULLの場合、空文字に変換する
                String sotiKobetu = rsWrap.getString("A_SOT_NM2");
                if (sotiKobetu == null || sotiKobetu.length() == 0) {
                    row.setSotNm(rsWrap.getString("A_SOT_NM1"));
                } else {
                    row.setSotNm(rsWrap.getString("A_SOT_NM1")
                            + PaddingCharConstants.PADDING_CHAR + sotiKobetu);
                }
                // CW32-0465 SI修正終了

                // 監視装置・号器
                row.setGoki(rsWrap.getInt("A_GOKI"));
                // 県域支店・県域支店名称
                row.setEigyoNm(rsWrap.getString("A_EIGYO_NM"));
                // サービスセンタ・サービスセンタ名称
                row.setScNm(rsWrap.getString("A_SC_NM"));
                // ビル・ビル名称
                row.setBillNm(rsWrap.getString("A_BILL_NM"));
                // 設置フロア・設置フロア名称
                row.setFloorNm(rsWrap.getString("A_FLOOR_NM"));
                // 資産管理会社・業拡監視フラグ
                row.setGykFlg(rsWrap.getInt("A_GYK_FLG"));

                // リストにSQL取得結果を結合する
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: KanniThrhldWizSotiIdSrchDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
