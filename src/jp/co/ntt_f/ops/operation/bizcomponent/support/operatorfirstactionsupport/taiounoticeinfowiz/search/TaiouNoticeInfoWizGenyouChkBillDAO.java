package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.search;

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
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizResBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル現用チェック・ビル情報DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/16 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/16 平山 剛士 初版
 */
public final class TaiouNoticeInfoWizGenyouChkBillDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizGenyouChkBillDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル現用チェック・ビル情報DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP =
        " INDEX(EM E_MULTIPURP_CODE_N1) ";

    /**
     * ヒント句2です。
     */
    private static final String HINT_TMP2 =
        " LEADING(EB)"
        + " INDEX(EB E_KIKIBILL_N1)"
        + " USE_NL(VM)";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT
    = DBUtil.createSelHint(HINT_TMP, "TaiouSysalmWizGenyouChkBillDAO");

    /**
     * ヒント句2の作成です。
     */
    private static final String HINT2
    = DBUtil.createSelHint(HINT_TMP2, "TaiouSysalmWizGenyouChkBillDAO");

    /**
     * ビルランク名称変換の副表を作成するSQL文です。
     */
    private static final String SELECT_SQL_VM =
                    "SELECT "
                    + HINT
                    + " TO_NUMBER(A_CODE_PROP) AS BLRANK_CD ,"
                    + " A_CODE_PROP_NM AS BLRANK_NM"
                    + " FROM"
                    + " E_MULTIPURP_CODE EM"
                    + " WHERE"
                    + " EM.A_MULTCODE_ID = '002013'"
                    + " AND EM.A_YUKO_FROM_DT <= SYSDATE"
                    + " AND EM.A_YUKO_END_DT > SYSDATE";

    /**
     * 計測しきい値の条件を求めるSQL文です。
     */
     private static final String SELECT_SQL =
                    "SELECT "
                    + HINT2
                    + " EB.A_BILL_RID ,"
                    + " EB.A_EIGYO_CD ,"
                    + " EB.A_SC_CD ,"
                    + " EB.A_BILL_ID ,"
                    + " EB.A_BILL_NM ,"
                    + " EB.A_GENYOU_FLG ,"
                    + " VM.BLRANK_CD ,"
                    + " VM.BLRANK_NM ,"
                    + " TO_CHAR(EB.A_GENYOU_FLG) ||"
                    + " TO_CHAR(EB.A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') ||"
                    + " TO_CHAR(EB.A_BILL_RID,'0000000000000000') AS BILL_RID"
                    + " FROM"
                    + " E_KIKIBILL EB, ( "
                    +   SELECT_SQL_VM
                    + " ) VM"
                    + " WHERE"
                    + " EB.A_BILL_ID = ?"
                    + " AND EB.A_BLRANK_CD = VM.BLRANK_CD(+)"
                    + " ORDER BY BILL_RID DESC";

     /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TaiouNoticeInfoWizGenyouChkBillDAO(String userId) {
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

        // 対応分類条件・アラーム作成ウィザード要求BOを使用
        TaiouNoticeInfoWizReqBO paramBO = (TaiouNoticeInfoWizReqBO) bo;

        // 対応分類条件・電文中のビルID
         ps.setString(1, paramBO.getKeyData().getBillIdw());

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

        List list = new ArrayList();

        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);
            while (rsWrap.next()) {
                // 対応分類・アラーム作成ウィザード結果BO
                TaiouNoticeInfoWizResBO row = new TaiouNoticeInfoWizResBO();

                // 県域支店CD
                row.setEigyoCd(rsWrap.getInt("A_EIGYO_CD"));
                // サービスセンタCD
                row.setScCd(rsWrap.getInt("A_SC_CD"));
                // ビルID
                row.setBillId(rsWrap.getString("A_BILL_ID"));
                // ビル名称
                row.setBillNm(rsWrap.getString("A_BILL_NM"));
                // 現用フラグ
                row.setGenyouFlg(rsWrap.getInt("A_GENYOU_FLG"));
                // ビルランク名称
                int blrankCd = NullValueConstants.INT_NULL;
                blrankCd = rsWrap.getInt("BLRANK_CD");
                // ビルランクCDがNULLの場合、ビルランク名称に全角スペースを設定
                if (blrankCd == NullValueConstants.INT_NULL) {
                    row.setBlrankNm(PaddingCharConstants.DOUBLE_PADDING_CHAR);
                    // ビルランクCDがNULL以外の場合、ビルランク名称に取得値を設定
                } else {
                    row.setBlrankNm(rsWrap.getString("BLRANK_NM"));
                }

                // リストにSQL取得結果を結合する
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: TaiouNoticeInfoWizGenyouChkBillDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
