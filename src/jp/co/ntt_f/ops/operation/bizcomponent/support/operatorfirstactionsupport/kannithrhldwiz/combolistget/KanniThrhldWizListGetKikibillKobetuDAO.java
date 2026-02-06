package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.combolistget;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComBillListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ビル一覧リスト個別監視エリア取得DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/14 CW32-0465SIバグ修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 平山 剛士 初版
 * @author 2008/04/14 富永　賢士 CW32-0465SI修正
 */

public final class KanniThrhldWizListGetKikibillKobetuDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizListGetKikibillKobetuDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル一覧リスト個別監視エリア取得DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP =
        "LEADING(E_KTERM_KOAREA)"
        + "INDEX(E_KTERM_KOAREA E_KTERM_KOAREA_N1) "
        + "INDEX(E_SC E_SC_N1) "
        + "INDEX(E_KIKIBILL E_KIKIBILL_N1) "
        + "USE_NL(E_KIKIBILL M E_SC) ";

    /**
     * ヒント句2です。
     */
    private static final String HINT_TMP2 = "INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_N1) ";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT
    = DBUtil.createSelHint(HINT_TMP, "KanniThrhldWizListGetKikibillKobetuDAO");

    /**
     * ヒント句2の作成です。
     */
    private static final String HINT2
    = DBUtil.createSelHint(HINT_TMP2, "KanniThrhldWizListGetKikibillKobetuDAO");

    /**
     * ビル一覧リスト個別監視エリア検索用のSQL文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + "E_KIKIBILL.A_SC_CD AS SC_CD, "
        + "E_SC.A_SC_NM AS SC_NM, "
        + "E_KIKIBILL.A_BILL_ID AS BILL_ID, "
        + "E_KIKIBILL.A_BILL_NM AS BILL_NM, "
        + "E_KIKIBILL.A_BILL_KNM AS BILL_KNM, "
        + "M.BLRANK_CD AS BLRANK_CD, "
        + "M.BLRANK_NM AS BLRANK_NM "
        + "FROM "
        + "E_KTERM_KOAREA, "
        + "E_SC, "
        + "E_KIKIBILL, "
        + "(SELECT "
        + HINT2
        + "TO_NUMBER(A_CODE_PROP) As BLRANK_CD, "
        + "A_CODE_PROP_NM As BLRANK_NM "
        + "FROM "
        + "E_MULTIPURP_CODE "
        + "WHERE "
        + "A_MULTCODE_ID = '002013' "
        + "AND A_YUKO_FROM_DT <= SYSDATE "
        + "AND A_YUKO_END_DT > SYSDATE) M "
        + "WHERE "
        + "E_KTERM_KOAREA.A_TERM_ID = ? "
        + "AND E_KTERM_KOAREA.A_EIGYO_CD = ? "
        + "AND E_KTERM_KOAREA.A_SC_CD = E_SC.A_SC_CD "
        + "AND E_SC.A_GYKKNS_FLG = 0 "
        + "AND E_SC.A_GENYOU_FLG = 1 "
        + "AND E_KTERM_KOAREA.A_BILL_ID = E_KIKIBILL.A_BILL_ID "
        + "AND E_KIKIBILL.A_GENYOU_FLG = 1 "
        + "AND E_KIKIBILL.A_BLRANK_CD = M.BLRANK_CD(+) "
        + "ORDER BY BILL_KNM ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public KanniThrhldWizListGetKikibillKobetuDAO(String userId) {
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
                // ビル一覧リストBO
                OpeFstActSptComBillListBO row = new OpeFstActSptComBillListBO();

                // ビル・サービスセンタCD
                row.setScCd(rsWrap.getInt("SC_CD"));
                // サービスセンタ・サービスセンタ名称
                row.setScNm(rsWrap.getString("SC_NM"));
                // ビル・ビルID
                row.setBillId(rsWrap.getString("BILL_ID"));
                // ビル・ビル名称
                row.setBillNm(rsWrap.getString("BILL_NM"));
                // ビル・ビル読み仮名称
                // CW32-0465 SI修正開始
                //row.setBillKNm(rsWrap.getString("BILL_KNM"));
                String billKNm = rsWrap.getString("BILL_KNM");
                if (billKNm == null || billKNm.length() == 0) {
                    billKNm = "";
                }
                row.setBillKNm(billKNm);
                // 汎用コードマスタ・ビルランクCD（副問い合わせ結果）
                row.setBlrankCd(rsWrap.getInt("BLRANK_CD"));
                // 汎用コードマスタ・ビルランク名称（副問い合わせ結果）
                // ビルランクCDがNULLの場合、全角スペースを設定
                if (row.getBlrankCd() == NullValueConstants.INT_NULL) {
                    row.setBlrankNm(rsWrap.getString(PaddingCharConstants.DOUBLE_PADDING_CHAR));
                } else {
                    row.setBlrankNm(rsWrap.getString("BLRANK_NM"));
                }
                /**
                 * ビル名称（絞込み用）の編集
                 */
                // ビル名称・ビル読み仮名称から、半角・全角スペースを削除する
                String bill    = null;
                String billnm  = null;
                String billknm = null;
                billnm  = StringUtil.toEmptyString(row.getBillNm());
                billknm = StringUtil.toEmptyString(row.getBillKnm());
                // 半角スペースを削除
                billnm  = billnm.replaceAll(PaddingCharConstants.PADDING_CHAR, "");
                billknm = billknm.replaceAll(PaddingCharConstants.PADDING_CHAR, "");
                // 全角スペースを削除
                billnm  = billnm.replaceAll(PaddingCharConstants.DOUBLE_PADDING_CHAR, "");
                billknm = billknm.replaceAll(PaddingCharConstants.DOUBLE_PADDING_CHAR, "");
                //アルファベット小文字を大文字に、英数字半角を全角に変換
                billnm  = StringUtil.toFullWidthChar(billnm);
                billknm = StringUtil.toFullWidthChar(billknm);
                // ビル名称 + " " + ビル読み仮名称を設定する
                bill = billnm + PaddingCharConstants.PADDING_CHAR + billknm;
                // ビル一覧リストBOのビル名称（絞込み用）に編集結果を設定する
                row.setFilterBillNm(bill);

                // ビル名称（表示用）の編集（ビルランク + ビル名称）
                row.setDispBillNm(row.getBlrankNm() + row.getBillNm());

                // リストにSQL取得結果を結合する
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: KanniThrhldWizListGetKikibillKobetuDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
