package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.search;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizResBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル現用チェック・県域名称情報DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/16 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/16 平山 剛士 初版
 */
public final class TaiouNoticeInfoWizGenyouChkBillEigyoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizGenyouChkBillEigyoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル現用チェック・県域名称情報DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP = " INDEX(EE E_EIGYO_N1) ";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT
    = DBUtil.createSelHint(HINT_TMP, "TaiouSysalmWizGenyouChkBillEigyoDAO");

    /**
     * ビルランク名称変換の副表を作成するSQL文です。
     */
    private static final String SELECT_SQL =
                    "SELECT "
                    + HINT
                    + " EE.A_EIGYO_CD,"                                          // 県域支店CD
                    + " EE.A_EIGYO_NM,"                                          // 県域支店名称
                    + " TO_CHAR(EE.A_GENYOU_FLG) ||"                             // 現用フラグ
                    + " TO_CHAR(EE.A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') ||"        // 有効開始日時
                    + " TO_CHAR(EE.A_EIGYO_RID,'0000000000000000') AS EIGYO_RID" // 県域支店履歴ID
                    + " FROM"
                    + " E_EIGYO EE"                                              // 県域支店En
                    + " WHERE"
                    + " EE.A_EIGYO_CD = ?"                                       // 県域支店CD
                    + " ORDER BY EIGYO_RID DESC";                                // ソート条件

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TaiouNoticeInfoWizGenyouChkBillEigyoDAO(String userId) {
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

        // 県域支店CD
         ps.setInt(1, paramBO.getEigyoCd());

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
                // 県域支店名称
                row.setEigyoNm(rsWrap.getString("A_EIGYO_NM"));

                // リストにSQL取得結果を結合する
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: TaiouNoticeInfoWizGenyouChkBillEigyoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
