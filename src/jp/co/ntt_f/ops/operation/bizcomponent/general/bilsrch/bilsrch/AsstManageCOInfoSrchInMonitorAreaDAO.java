package jp.co.ntt_f.ops.operation.bizcomponent.general.bilsrch.bilsrch;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataReqBO;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataResBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 資産管理会社情報検索（基本・個別）処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/03/24 CWK2-0155 SI3 SQL改善対応。
 *            2006/07/06 CWK2-0267PT2,CWK2-0269PT2 故障対応。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/03/24 中村 哲也 CWK2-0155 SI3 SQL改善対応
 * @author 2006/07/06 伊藤 正顕 CWK2-0267PT2,CWK2-0269PT2 故障対応
 */
public final class AsstManageCOInfoSrchInMonitorAreaDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AsstManageCOInfoSrchInMonitorAreaDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "資産管理会社情報検索（基本・個別）処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "AsstManageCOInfoSrchInMonitorAreaDAO");

//  CWK2-0155 SI3 追加開始
    /**
     * ヒント句（INDEX:E_KIKIBILL）です。
     */
    private static final String HINT_INDEX1 = "/*+ INDEX(U E_KIKIBILL_N7) */";

    //CWK2-0267PT2 削除開始
//    /**
//     * ヒント句（INDEX:E_SC）です。
//     */
//    private static final String HINT_INDEX2 = "/*+ INDEX(E_SC E_SC_N1) */";
//
//    /**
//     * ヒント句（FULL SCAN:E_SC）です。
//     */
//    private static final String HINT_FULL1 = "/*+ FULL(E_SC) */";
    //CWK2-0267PT2 削除終了

    //CWK2-0267PT2 修正開始
//    /**
//     * ヒント句（FULL SCAN:E_KIKIBILL）です。
//     */
//    private static final String HINT_FULL2 = "/*+ FULL(E_KIKIBILL) */";
    /**
     * ヒント句（INDEX:E_KIKIBILL2）です。
     */
    private static final String HINT_INDEX3 = "/*+ INDEX(E_KIKIBILL E_KIKIBILL_N9) */";
    //CWK2-0267PT2 修正終了

    /**
     * ヒント句（FULL SCAN:E_SISNKAI）です。
     */
    private static final String HINT_FULL3 = "/*+ FULL(E_SISNKAI ) */";
//  CWK2-0155 SI3 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public AsstManageCOInfoSrchInMonitorAreaDAO(String userId) {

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

        AsstManageCOInfoSrchInMonitorAreaBO condBO = (AsstManageCOInfoSrchInMonitorAreaBO)bo;

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT DISTINCT ");
        sql.append(HINT);
        sql.append(" A.A_SISNKAI_CD AS COLUMN1, ");
        sql.append(" A.A_SISNKAI_NM AS COLUMN2 ");
        sql.append("FROM ");
        sql.append(" E_SISNKAI A, ");
        sql.append(" (" + createSqlStep4(condBO) + ") STEP4 ");
        sql.append("WHERE ");
        if (condBO.getGyokakuFlg() == BilDataReqBO.GYOKAKU_MODE_ON) {
            sql.append(" STEP4.A_GYKKNS_FLG <> ? ");
            sql.append(" AND ");
        }
        sql.append(" A.A_SISNKAI_CD = STEP4.A_SISNKAI_CD ");
        if (!condBO.isHistoryTargetFlg()) {
            // 履歴対象では無い場合
            sql.append(" AND A_GENYOU_FLG = ? ");
        } else {
            sql.append(" AND A_SISNKAI_RID IN (" + createSqlStep1() + ") ");
        }
        sql.append("ORDER BY ");
        sql.append(" COLUMN1 ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(STEP1)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    private String createSqlStep1() {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
//      CWK2-0155 SI3 追加開始
        sql.append(HINT_FULL3);
//      CWK2-0155 SI3 追加終了
        sql.append(" TO_NUMBER(SUBSTR(MAX(TO_CHAR(A_GENYOU_FLG) ");
        sql.append(" || TO_CHAR(A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') ");
        //CWK2-0267PT2 修正開始
        //sql.append(" || TO_CHAR(A_SISNKAI_RID)),16)) AS A_SISNKAI_RID ");
        sql.append(" || TO_CHAR(A_SISNKAI_RID, '0000000000000000')),16)) AS A_SISNKAI_RID ");
        //CWK2-0267PT2 修正終了
        sql.append("FROM ");
        sql.append(" E_SISNKAI ");
        sql.append("WHERE ");
        sql.append(" A_GENYOU_FLG = ? ");
        //CWK2-0269PT2 修正開始
//        sql.append(" OR (A_YUKO_FROM_DT < A_YUKO_END_DT ");
//        sql.append(" AND A_YUKO_FROM_DT < SYSDATE) ");
        sql.append(" OR A_YUKO_FROM_DT < SYSDATE ");
        //CWK2-0269PT2 修正終了
        sql.append("GROUP BY ");
        sql.append(" A_SISNKAI_CD ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(STEP2)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    private String createSqlStep2(AsstManageCOInfoSrchInMonitorAreaBO bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
//      CWK2-0155 SI3 修正開始
        //CWK2-0267PT2 修正開始
        //sql.append(HINT_FULL2);
        sql.append(HINT_INDEX3);
        //CWK2-0267PT2 修正終了
//        sql.append("/*+ INDEX(E_KIKIBILL E_KIKIBILL_N2) */");
//      CWK2-0155 SI3 修正終了
        sql.append(" TO_NUMBER(SUBSTR(MAX(TO_CHAR(A_GENYOU_FLG) ");
        sql.append(" || TO_CHAR(A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') ");
        //CWK2-0267PT2 修正開始
        //sql.append(" || TO_CHAR(A_BILL_RID)),16)) AS A_BILL_RID ");
        sql.append(" || TO_CHAR(A_BILL_RID, '0000000000000000')),16)) AS A_BILL_RID ");
        //CWK2-0267PT2 修正終了
        sql.append("FROM ");
        sql.append(" E_KIKIBILL ");
        sql.append("WHERE ");
        sql.append(" A_SITEN_CD = ? ");
        if (bo.getEigyoCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND A_EIGYO_CD = ? ");
        }
        if (bo.getScCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND A_SC_CD = ? ");
        }
//      CWK2-0155 SI3 修正開始
//        sql.append(" AND A_GENYOU_FLG = ? ");
//        sql.append(" OR (A_YUKO_FROM_DT < A_YUKO_END_DT ");
//        sql.append(" AND A_YUKO_FROM_DT < SYSDATE) ");
        sql.append(" AND (A_GENYOU_FLG = ? ");
        //CWK2-0269PT2 修正開始
//        sql.append(" OR (A_YUKO_FROM_DT < A_YUKO_END_DT ");
//        sql.append(" AND A_YUKO_FROM_DT < SYSDATE)) ");
        sql.append(" OR A_YUKO_FROM_DT < SYSDATE) ");
        //CWK2-0269PT2 修正終了
//      CWK2-0155 SI3 修正終了
        sql.append("GROUP BY ");
        sql.append(" A_BILL_ID ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(STEP3_1)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0267PT2 対応により削除。</p>
     * @return SQL文
     */
//    private String createSqlStep31() {
//
//        // SQLの作成
//        StringBuffer sql = new StringBuffer();
//        sql.append("SELECT ");
////      CWK2-0155 SI3 追加開始
//        sql.append(HINT_FULL1);
////      CWK2-0155 SI3 追加終了
//        sql.append(" TO_NUMBER(SUBSTR(MAX(TO_CHAR(A_GENYOU_FLG) ");
//        sql.append(" || TO_CHAR(A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') ");
//        sql.append(" || TO_CHAR(A_SC_RID)),16)) AS A_SC_RID ");
//        sql.append("FROM ");
//        sql.append(" E_SC ");
//        sql.append("WHERE ");
//        sql.append(" A_GENYOU_FLG = ? ");
//        sql.append(" OR (A_YUKO_FROM_DT < A_YUKO_END_DT ");
//        sql.append(" AND A_YUKO_FROM_DT < SYSDATE) ");
//        sql.append("GROUP BY ");
//        sql.append(" A_SC_CD ");
//
//        return sql.toString();
//    }


    /**
     * <p>[概 要] SQL(STEP3_2)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0267PT2 対応により削除。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
//    private String createSqlStep32(AsstManageCOInfoSrchInMonitorAreaBO bo) {
//
//        // SQLの作成
//        StringBuffer sql = new StringBuffer();
//        sql.append("SELECT ");
////      CWK2-0155 SI3 追加開始
//        sql.append(HINT_INDEX2);
////      CWK2-0155 SI3 追加終了
//        sql.append(" A_SC_CD, ");
//        sql.append(" A_SC_NM, ");
//        sql.append(" A_GYKKNS_FLG ");
//        sql.append("FROM ");
//        sql.append(" E_SC ");
//        sql.append("WHERE ");
//        if (!bo.isHistoryTargetFlg()) {
//            // 履歴対象では無い場合
//            sql.append(" A_GENYOU_FLG = ? ");
//        } else {
//            // 履歴対象の場合
//            sql.append(" A_SC_RID IN (" + createSqlStep31() + ") ");
//        }
//
//        return sql.toString();
//    }


    /**
     * <p>[概 要] SQL(STEP4)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    private String createSqlStep4(AsstManageCOInfoSrchInMonitorAreaBO bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
//      CWK2-0155 SI3 追加開始
        sql.append(HINT_INDEX1);
//      CWK2-0155 SI3 追加終了
        sql.append(" U.A_BILL_ID, ");
        sql.append(" U.A_BILL_RID, ");
        sql.append(" U.A_SITEN_CD, ");
        sql.append(" U.A_EIGYO_CD, ");
        sql.append(" U.A_SC_CD, ");
        sql.append(" U.A_SISNKAI_CD, ");

        boolean historyTargetFlg = bo.isHistoryTargetFlg();
        if (!historyTargetFlg) {
            // 履歴対象では無い場合
            sql.append(" NVL(Z.A_GYKKNS_FLG, 0) A_GYKKNS_FLG ");
        } else {
            // 履歴対象の場合
            //CWK2-0267PT2 修正開始
            //sql.append(" NVL(STEP3.A_GYKKNS_FLG, 0) A_GYKKNS_FLG ");
            sql.append(" 0 A_GYKKNS_FLG ");
            //CWK2-0267PT2 修正終了
        }
        sql.append("FROM ");
        //CWK2-0267PT2 修正開始
        //sql.append(" E_KIKIBILL U, ");
        sql.append(" E_KIKIBILL U ");
        //CWK2-0267PT2 修正終了

        int srchPattern = bo.getSrchPattern();
        switch (srchPattern) {
          case  BilDataReqBO.PATTERN_BASIC_RESCUE_INFO_CUSTOMER_MONITORING:
              // 【パターン３】
              //CWK2-0267PT2 修正開始
              //sql.append(" E_USER V, ");
              sql.append(" ,E_USER V ");
              //CWK2-0267PT2 修正終了

              break;

          case BilDataReqBO.PATTERN_INDIVIDUAL_MONITORING_REGULATION:
          case BilDataReqBO.PATTERN_INDIVIDUAL_MONITORING_REGULATION_ALL:
              // 【パターン５～６】
              //CWK2-0267PT2 修正開始
              //sql.append(" E_KTERM_KOAREA W, ");
              sql.append(" ,E_KTERM_KOAREA W ");
              //CWK2-0267PT2 修正終了

              break;

          case BilDataReqBO.PATTERN_INDIVIDUAL_RESCUE_INFO_CUSTOMER_MONITORING:
              // 【パターン７】
              //CWK2-0267PT2 修正開始
              //sql.append(" E_TS_KOAREA X, ");
              sql.append(" ,E_TS_KOAREA X ");
              //CWK2-0267PT2 修正終了

              break;

          case BilDataReqBO.PATTERN_INDIVIDUAL_CUSTOMER:
              // 【パターン８】
              //CWK2-0267PT2 修正開始
              //sql.append(" E_OK_KOAREA Y, ");
              sql.append(" ,E_OK_KOAREA Y ");
              //CWK2-0267PT2 修正終了

              break;

          default:
              // 上記以外
              break;
        }

        if (!historyTargetFlg) {
            // 履歴対象では無い場合
            //CWK2-0267PT2 修正開始
            //sql.append(" E_SC Z ");
            sql.append(" ,E_SC Z ");
            //CWK2-0267PT2 修正終了

        //CWK2-0267PT2 削除開始
//        } else {
//            // 履歴対象の場合
//            sql.append(" (" + createSqlStep32(bo) + ") STEP3 ");
        //CWK2-0267PT2 削除終了
        }

        sql.append("WHERE ");
        sql.append(" U.A_SITEN_CD = ? ");
        if (bo.getEigyoCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND U.A_EIGYO_CD = ? ");
        }
        if (bo.getScCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND U.A_SC_CD = ? ");
        }
        if (!historyTargetFlg) {
            // 履歴対象では無い場合
            sql.append(" AND U.A_GENYOU_FLG = ? ");
        } else {
            // 履歴対象の場合
            sql.append(" AND U.A_BILL_RID IN (" + createSqlStep2(bo) + ") ");
        }

        switch (srchPattern) {
          case  BilDataReqBO.PATTERN_BASIC_RESCUE_INFO_CUSTOMER_MONITORING:
              // 【パターン３】
              sql.append(" AND V.A_TERM_ID = ? ");
              sql.append(" AND V.A_USERKBN_CD = ? ");
              sql.append(" AND ( ");
              sql.append("    (V.A_SITEN_CD = U.A_SITEN_CD ");
              sql.append(" AND V.A_EIGYO_CD = U.A_EIGYO_CD ");
              sql.append(" AND V.A_SC_CD = U.A_SC_CD) ");
              sql.append(" OR (V.A_SITEN_CD = U.A_SITEN_CD ");
              sql.append(" AND V.A_EIGYO_CD = U.A_EIGYO_CD ");
              sql.append(" AND V.A_SC_CD = ? ) ");
              sql.append(" OR (V.A_SITEN_CD = U.A_SITEN_CD ");
              sql.append(" AND V.A_EIGYO_CD = ? ");
              sql.append(" AND V.A_SC_CD = ? )) ");

              break;

          case BilDataReqBO.PATTERN_INDIVIDUAL_MONITORING_REGULATION:
          case BilDataReqBO.PATTERN_INDIVIDUAL_MONITORING_REGULATION_ALL:
              // 【パターン５～６】
              sql.append(" AND W.A_SITEN_CD = U.A_SITEN_CD ");
              sql.append(" AND W.A_EIGYO_CD = U.A_EIGYO_CD ");
              sql.append(" AND W.A_SC_CD = U.A_SC_CD ");
              sql.append(" AND W.A_BILL_ID = U.A_BILL_ID ");
              sql.append(" AND W.A_TERM_ID = ? ");

              break;

          case BilDataReqBO.PATTERN_INDIVIDUAL_RESCUE_INFO_CUSTOMER_MONITORING:
              // 【パターン７】
              sql.append(" AND X.A_SITEN_CD = U.A_SITEN_CD ");
              sql.append(" AND X.A_EIGYO_CD = U.A_EIGYO_CD ");
              sql.append(" AND X.A_SC_CD = U.A_SC_CD ");
              sql.append(" AND X.A_BILL_ID = U.A_BILL_ID ");
              sql.append(" AND X.A_TERM_ID = ? ");
              sql.append(" AND X.A_USERKBN_CD = ? ");

              break;

          case BilDataReqBO.PATTERN_INDIVIDUAL_CUSTOMER:
              // 【パターン８】
              sql.append(" AND Y.A_SITEN_CD = U.A_SITEN_CD ");
              sql.append(" AND Y.A_EIGYO_CD = U.A_EIGYO_CD ");
              sql.append(" AND Y.A_SC_CD = U.A_SC_CD ");
              sql.append(" AND Y.A_BILL_ID = U.A_BILL_ID ");
              sql.append(" AND Y.A_TERM_ID = ? ");

              break;

          default:
              // 上記以外
              break;
        }
        if (!historyTargetFlg) {
            // 履歴対象では無い場合
            sql.append(" AND Z.A_SC_CD(+) = U.A_SC_CD ");
            sql.append(" AND Z.A_GENYOU_FLG(+) = ? ");
        //CWK2-0267PT2 削除開始
//        } else {
//            // 履歴対象の場合
//            sql.append(" AND STEP3.A_SC_CD(+) = U.A_SC_CD ");
        //CWK2-0267PT2 削除終了
        }

        return sql.toString();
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

        AsstManageCOInfoSrchInMonitorAreaBO paramBO = (AsstManageCOInfoSrchInMonitorAreaBO) bo;
        boolean historyTargetFlg = paramBO.isHistoryTargetFlg();

        int index = 0;
        //CWK2-0267PT2 削除開始
//        if (historyTargetFlg) {
//            // 履歴対象の場合
//            ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
//        }
        //CWK2-0267PT2 削除終了
        ps.setInt(++index, paramBO.getSitenCd());
        if (paramBO.getEigyoCd() != NullValueConstants.INT_NULL) {
            ps.setInt(++index, paramBO.getEigyoCd());
        }
        if (paramBO.getScCd() != NullValueConstants.INT_NULL) {
            ps.setInt(++index, paramBO.getScCd());
        }
        if (!paramBO.isHistoryTargetFlg()) {
            // 履歴対象では無い場合
            ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        } else {
            // 履歴対象の場合
            ps.setInt(++index, paramBO.getSitenCd());
            if (paramBO.getEigyoCd() != NullValueConstants.INT_NULL) {
                ps.setInt(++index, paramBO.getEigyoCd());
            }
            if (paramBO.getScCd() != NullValueConstants.INT_NULL) {
                ps.setInt(++index, paramBO.getScCd());
            }
            ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        }

        int srchPattern = paramBO.getSrchPattern();
        switch (srchPattern) {
          case  BilDataReqBO.PATTERN_BASIC_RESCUE_INFO_CUSTOMER_MONITORING:
              // 【パターン３】
              ps.setString(++index, paramBO.getTermId());
              ps.setInt(++index, paramBO.getUserKbnCd());
              ps.setInt(++index, 0);
              ps.setInt(++index, 0);
              ps.setInt(++index, 0);

              break;

          case BilDataReqBO.PATTERN_INDIVIDUAL_MONITORING_REGULATION:
          case BilDataReqBO.PATTERN_INDIVIDUAL_MONITORING_REGULATION_ALL:
              // 【パターン５～６】
              ps.setString(++index, paramBO.getTermId());

              break;

          case BilDataReqBO.PATTERN_INDIVIDUAL_RESCUE_INFO_CUSTOMER_MONITORING:
              // 【パターン７】
              ps.setString(++index, paramBO.getTermId());
              ps.setInt(++index, paramBO.getUserKbnCd());

              break;

          case BilDataReqBO.PATTERN_INDIVIDUAL_CUSTOMER:
              // 【パターン８】
              ps.setString(++index, paramBO.getTermId());

              break;

          default:
              // 上記以外
              break;
        }
        if (!historyTargetFlg) {
            // 履歴対象では無い場合
            ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        }

        if (paramBO.getGyokakuFlg() == BilDataReqBO.GYOKAKU_MODE_ON) {
            // 業拡ＳＣを含まない場合
            ps.setInt(++index, BilDataReqBO.GYOKAKU_MODE_ON);
        }
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);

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
            while (rs.next()) {
                // １レコード分の検索結果をHashMapにセットします
                Map row = new HashMap();
                row.put(BilDataResBO.SISNKAI_CD, new Integer(rs.getInt("COLUMN1")));
                row.put(BilDataResBO.SISNKAI_NM, rs.getString("COLUMN2"));

                // セットが完了したHashMapをリストに追加します
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: AsstManageCOInfoSrchInMonitorAreaDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
