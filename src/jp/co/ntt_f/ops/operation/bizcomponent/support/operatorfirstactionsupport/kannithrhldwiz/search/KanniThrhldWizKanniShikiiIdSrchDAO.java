package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.search;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizResBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 簡易しきい値簡易しきい値管理ID検索DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/11 CW32-0465SI 修正</p>
 * <p>[履 歴] 2008/04/26 CW32-0494SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 平山 剛士 初版
 * @author 2008/04/11 平山 剛士 CW32-0465SI修正
 * @author 2008/04/26 富永 賢士 CW32-0494SI修正
 */

public final class KanniThrhldWizKanniShikiiIdSrchDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizKanniShikiiIdSrchDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易しきい値簡易しきい値管理ID検索DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP =
        "LEADING(E_KANNI_THRHLD) "
        + "INDEX(E_KANNI_THRHLD E_KANNI_THRHLD_P) "
        + "INDEX(E_SOTI E_SOTI_N1) "
        + "INDEX(E_EIGYO E_EIGYO_N1) "
        + "INDEX(E_SC E_SC_N1) "
        + "INDEX(E_KIKIBILL E_KIKIBILL_N1) "
        + "INDEX(E_KEISOKUNAIYO E_KEISOKUNAIYO_P) "
        + "INDEX(E_STFOOR E_STFOOR_P) "
        // CW32-0494 SI修正開始
        //+ "USE_NL(E_SOTI E_EIGYO E_SC E_KIKIBILL E_KEISOKUNAIYO E_STFOOR) ";
        + "USE_NL(E_SOTI E_EIGYO E_SC E_KIKIBILL E_KEISOKUNAIYO E_STFOOR M) ";
        // CW32-0494 SI修正終了

    /**
     * ヒント句の作成です。
     */
    private static final String HINT
    = DBUtil.createSelHint(HINT_TMP, "KanniThrhldWizKanniShikiiIdSrchDAO");

    // CW32-0494 SI追加開始
    /**
     * ヒント句2です。
     */
    private static final String HINT_TMP2 = "INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_N1) ";
    /**
     * ヒント句2の作成です。
     */
    private static final String HINT2
    = DBUtil.createSelHint(HINT_TMP2, "KanniThrhldWizKanniShikiiIdSrchDAO");
    // CW32-0494 SI追加終了

    /**
     * 簡易しきい値簡易しきい値管理ID検索用のSQL文です。
     */
    private static final String SELECT_SQL =
                    "SELECT "
                    + HINT
                    + "  E_KANNI_THRHLD.A_KANNI_SHIKII_ID,"
                    + "  E_KANNI_THRHLD.A_KANNI_SHIKII_NM,"
                    + "  E_KANNI_THRHLD.A_RENRAKU_NM,"
                    + "  E_KANNI_THRHLD.A_TUCHI_NM,"
                    + "  E_KANNI_THRHLD.A_END_YTI_TIME,"
                    + "  E_KANNI_THRHLD.A_TERM_TUCHI,"
                    + "  E_KANNI_THRHLD.A_BILL_ID,"
                    + "  E_KANNI_THRHLD.A_SOTI_ID,"
                    + "  E_KANNI_THRHLD.A_KEISOKU_CD,"
                    + "  E_KANNI_THRHLD.A_KANNI_KUBUN,"
                    + "  E_KANNI_THRHLD.A_KANNI_UP_VALUE,"
                    + "  E_KANNI_THRHLD.A_KANNI_DOWN_VALUE,"
                    + "  E_KANNI_THRHLD.A_KANNIN_UP_KEIZOKU,"
                    + "  E_KANNI_THRHLD.A_KANNIN_DOWN_KEIZOKU,"
                    + "  E_SOTI.A_SOT_NM1,"
                    + "  E_SOTI.A_SOT_NM2,"
                    + "  E_SOTI.A_GOKI,"
                    + "  E_EIGYO.A_EIGYO_NM,"
                    + "  E_SC.A_SC_NM,"
                    + "  E_KIKIBILL.A_BILL_NM,"
                    // CW32-0494 SI追加開始
                    + "  M.BLRANK_CD AS BLRANK_CD,"
                    + "  M.BLRANK_NM AS BLRANK_NM,"
                    // CW32-0494 SI追加終了
                    + "  E_STFOOR.A_FLOOR_NM,"
                    + "  E_KEISOKUNAIYO.A_KEISOKU_NM"
                    + " FROM"
                    + "  E_KANNI_THRHLD,"
                    + "  E_SOTI,"
                    + "  E_EIGYO,"
                    + "  E_SC,"
                    + "  E_KIKIBILL,"
                    + "  E_KEISOKUNAIYO,"
                    // CW32-0494 SI修正開始
                    //+ "  E_STFOOR"
                    + "  E_STFOOR,"
                    + "  (SELECT"
                    +      HINT2
                    + "    TO_NUMBER(A_CODE_PROP) AS BLRANK_CD,"
                    + "    A_CODE_PROP_NM AS BLRANK_NM"
                    + "   FROM"
                    + "    E_MULTIPURP_CODE"
                    + "   WHERE"
                    + "    A_MULTCODE_ID = '002013'"
                    + "    AND A_YUKO_FROM_DT <= SYSDATE"
                    + "    AND A_YUKO_END_DT > SYSDATE) M"
                    // CW32-0494 SI修正終了
                    + " WHERE"
                    + "  E_KANNI_THRHLD.A_KANNI_SHIKII_ID = ?"
                    + "  AND E_KANNI_THRHLD.A_BILL_ID = E_KIKIBILL.A_BILL_ID(+)"
                    + "  AND E_KIKIBILL.A_GENYOU_FLG(+) = 1"
                    // CW32-0494 SI追加開始
                    + "  AND E_KIKIBILL.A_BLRANK_CD = M.BLRANK_CD(+)"
                    // CW32-0494 SI追加終了
                    + "  AND E_KANNI_THRHLD.A_SOTI_ID = E_SOTI.A_SOTI_ID(+)"
                    + "  AND E_SOTI.A_GENYOU_FLG(+) = 1"
                    + "  AND E_SOTI.A_EIGYO_CD = E_EIGYO.A_EIGYO_CD(+)"
                    + "  AND E_EIGYO.A_GENYOU_FLG(+) = 1"
                    + "  AND E_SOTI.A_SC_CD = E_SC.A_SC_CD(+)"
                    + "  AND E_SC.A_GENYOU_FLG(+) = 1"
                    + "  AND E_SOTI.A_FLOOR_CD = E_STFOOR.A_FLOOR_CD(+)"
                    + "  AND E_KANNI_THRHLD.A_KEISOKU_CD = E_KEISOKUNAIYO.A_KEISOKU_CD(+)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public KanniThrhldWizKanniShikiiIdSrchDAO(String userId) {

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

        // 電文中の簡易しきい値管理IDをバインド
         ps.setLong(1, paramBO.getKeyEnData().getKanniShikiiId());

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

                // 簡易しきい値・簡易しきい値管理ID
                row.getResultEnData().setKanniShikiiId(rsWrap.getLong("A_KANNI_SHIKII_ID"));
                // 簡易しきい値・簡易しきい値名称
                row.getResultEnData().setKanniShikiiNm(rsWrap.getString("A_KANNI_SHIKII_NM"));
                // 簡易しきい値・連絡先
                row.getResultEnData().setRenrakuNm(rsWrap.getString("A_RENRAKU_NM"));
                // 簡易しきい値・通知内容
                row.getResultEnData().setTuchiNm(rsWrap.getString("A_TUCHI_NM"));
                // 簡易しきい値・終了予定日時
                row.getResultEnData().setEndYtiTime(rsWrap.getTimestamp("A_END_YTI_TIME"));
                // 簡易しきい値・通知端末種別CD
                row.getResultEnData().setTermTuchi(rsWrap.getInt("A_TERM_TUCHI"));
                // 簡易しきい値・ビルID
                row.getResultEnData().setBillId(rsWrap.getString("A_BILL_ID"));
                // 簡易しきい値・監視装置ID
                row.getResultEnData().setSotiId(rsWrap.getString("A_SOTI_ID"));
                // 簡易しきい値・計測内容CD
                row.getResultEnData().setKeisokuCd(rsWrap.getInt("A_KEISOKU_CD"));
                // 簡易しきい値・簡易しきい値指定区分
                row.getResultEnData().setKanniKubun(rsWrap.getInt("A_KANNI_KUBUN"));
                // 簡易しきい値・簡易しきい値上限値
                row.getResultEnData().setKanniUpValue(rsWrap.getBigDecimal("A_KANNI_UP_VALUE"));
                // 簡易しきい値・簡易しきい値下限値
                row.getResultEnData().setKanniDownValue(rsWrap.getBigDecimal("A_KANNI_DOWN_VALUE"));
                // 簡易しきい値・上限逸脱継続時間
                row.getResultEnData().setKanniUpKeizoku(rsWrap.getInt("A_KANNIN_UP_KEIZOKU"));
                // 簡易しきい値・下限逸脱継続時間
                row.getResultEnData().setKanninDownKeizoku(rsWrap.getInt("A_KANNIN_DOWN_KEIZOKU"));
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
                // CW32-0494 SI追加開始
                // ビルランク
                // 汎用コードマスタ・ビルランクCD（副問い合わせ結果）
                int blrankCd = rsWrap.getIntNull("BLRANK_CD");
                // 汎用コードマスタ・ビルランク名称（副問い合わせ結果）
                // ビルランクCDがNULLの場合、全角スペースを設定
                if (blrankCd == NullValueConstants.INT_NULL) {
                    row.setBlrankNm(PaddingCharConstants.DOUBLE_PADDING_CHAR);
                } else {
                    row.setBlrankNm(rsWrap.getString("BLRANK_NM"));
                }
                // CW32-0494 SI追加終了
                // 設置フロア・設置フロア名称
                row.setFloorNm(rsWrap.getString("A_FLOOR_NM"));
                // 計測内容・計測内容名称
                row.setKeisokuNm(rsWrap.getString("A_KEISOKU_NM"));

                // リストにSQL取得結果を結合する
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: KanniThrhldWizKanniShikiiIdSrchDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
