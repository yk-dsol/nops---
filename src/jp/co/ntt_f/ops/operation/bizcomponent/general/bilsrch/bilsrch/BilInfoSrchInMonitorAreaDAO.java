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
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataReqBO;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataResBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ビル情報検索（基本・個別）処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/03/27 CWK2-0156 SI3 SQL改善対応。
 *            2006/07/06 CWK2-0267PT2,CWK2-0269PT2 故障対応。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/04 CWK2-0004FC2 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/03/27 中村 哲也 CWK2-0156 SI3 SQL改善対応
 * @author 2006/07/06 伊藤 正顕 CWK2-0267PT2,CWK2-0269PT2 故障対応
 * @author 2006/08/04 伊藤正顕 CWK2-0004FC2 故障改修
 */
public final class BilInfoSrchInMonitorAreaDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilInfoSrchInMonitorAreaDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "資産管理会社情報検索（基本・個別）処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "BilInfoSrchInMonitorAreaDAO");

//  CWK2-0156 SI3 追加開始
    /**
     * ヒント句（INDEX:E_SITEN）です。
     */
    private static final String HINT_INDEX1 = "/*+ INDEX(E_SITEN E_SITEN_N1) */";

    /**
     * ヒント句（INDEX:E_EIGYO）です。
     */
    private static final String HINT_INDEX2 = "/*+ INDEX(E_EIGYO E_EIGYO_N1) */";

    /**
     * ヒント句（INDEX:E_SC）です。
     */
    private static final String HINT_INDEX3 = "/*+ INDEX(E_SC E_SC_P) */";

    /**
     * ヒント句（INDEX:E_SISNKAI）です。
     */
    private static final String HINT_INDEX4 = "/*+ INDEX(E_SISNKAI E_SISNKAI_N1) */";

    /**
     * ヒント句（INDEX:E_KIKIBILL）です。
     */
    private static final String HINT_INDEX5 = "/*+ INDEX(U E_KIKIBILL_N9) */";

    /**
     * ヒント句（FULL SCAN:E_SC）です。
     */
    private static final String HINT_FULL1 = "/*+ FULL(E_SC) */";

    /**
     * ヒント句（FULL SCAN:E_SISNKAI）です。
     */
    private static final String HINT_FULL2 = "/*+ FULL(E_SISNKAI) */";

    //CWK2-0267PT2 修正開始
//    /**
//     * ヒント句（FULL SCAN:E_KIKIBILL）です。
//     */
//    private static final String HINT_FULL3 = "/*+ FULL(E_KIKIBILL) */";
    /**
     * ヒント句（INDEX:E_KIKIBILL2）です。
     */
    private static final String HINT_INDEX6 = "/*+ INDEX(E_KIKIBILL E_KIKIBILL_N9) */";
    //CWK2-0267PT2 修正終了
//  CWK2-0156 SI3 追加終了

    //CWK2-0004FC2 追加開始
    /**
     * ヒント句（INDEX:E_SC）です。
     */
    private static final String HINT_INDEX7 = "/*+ INDEX(E_SC E_SC_N1) */";

    /**
     * ヒント句（INDEX:E_KIKIBILL、E_USER、E_SC）です。【パターン３】
     */
    private static final String HINT_INDEX8 =
        "/*+ USE_NL(U Z) INDEX(U E_KIKIBILL_N7) INDEX(V E_USER_N1) INDEX(Z E_SC_N1) */";

    /**
     * ヒント句（INDEX:E_KIKIBILL、E_KTERM_KOAREA、E_SC）です。【パターン５～６】
     */
    private static final String HINT_INDEX9 =
        "/*+ USE_NL(U Z) INDEX(U E_KIKIBILL_N7) INDEX(W E_KTERM_KOAREA_N1) INDEX(Z E_SC_N1) */";

    /**
     * ヒント句（INDEX:E_KIKIBILL、E_TS_KOAREA、E_SC）です。【パターン７】
     */
    private static final String HINT_INDEX10 =
        "/*+ USE_NL(U Z) INDEX(U E_KIKIBILL_N7) INDEX(X E_TS_KOAREA_N1) INDEX(Z E_SC_N1) */";

    /**
     * ヒント句（INDEX:E_KIKIBILL、E_OK_KOAREA、E_SC）です。【パターン８】
     */
    private static final String HINT_INDEX11 =
        "/*+ USE_NL(U Z) INDEX(U E_KIKIBILL_N7) INDEX(Y E_OK_KOAREA_N1) INDEX(Z E_SC_N1) */";

    /**
     * ヒント句（INDEX:E_KIKIBILL、E_SC）です。【パターン１、２、４】
     */
    private static final String HINT_INDEX12 =
        "/*+ USE_NL(U Z) INDEX(U E_KIKIBILL_N7) INDEX(Z E_SC_N1) */";
    //CWK2-0004FC2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public BilInfoSrchInMonitorAreaDAO(String userId) {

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

        BilDataReqBO condBO = (BilDataReqBO)bo;

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" STEP7.A_SITEN_CD AS COLUMN1, ");
        sql.append(" STEP1.A_OPSSBT_CD AS COLUMN2, ");
        sql.append(" STEP1.A_SITEN_NM AS COLUMN3, ");
        sql.append(" STEP7.A_EIGYO_CD AS COLUMN4, ");
        sql.append(" STEP2.A_EIGYO_NM AS COLUMN5, ");
        sql.append(" STEP7.A_SC_CD AS COLUMN6, ");
        sql.append(" STEP3.A_SC_NM AS COLUMN7, ");
        sql.append(" STEP7.A_SISNKAI_CD AS COLUMN8, ");
        sql.append(" STEP4.A_SISNKAI_NM AS COLUMN9, ");
        sql.append(" STEP7.A_BILL_ID AS COLUMN10, ");
        sql.append(" STEP7.A_BILL_NM AS COLUMN11, ");
        sql.append(" STEP7.A_BILL_KNM AS COLUMN12, ");
        sql.append(" STEP7.A_BLRANK_CD AS COLUMN13, ");
        sql.append(" STEP6.A_CODE_PROP_NM AS COLUMN14 ");

        sql.append("FROM ");
        sql.append(" (" + createSqlStep12(condBO) + ") STEP1, ");
        sql.append(" (" + createSqlStep22(condBO) + ") STEP2, ");
        sql.append(" (" + createSqlStep32(condBO) + ") STEP3, ");
        sql.append(" (" + createSqlStep42(condBO) + ") STEP4, ");
        sql.append(" (" + createSqlStep6() + ") STEP6, ");
        sql.append(" (" + createSqlStep7(condBO) + ") STEP7 ");

        sql.append("WHERE ");
        if (condBO.getGyokakuFlg() == BilDataReqBO.GYOKAKU_MODE_ON) {
            sql.append(" STEP7.A_GYKKNS_FLG <> ? ");
            sql.append(" AND ");
        }
        sql.append(" STEP1.A_SITEN_CD(+) = STEP7.A_SITEN_CD ");
        sql.append(" AND STEP2.A_EIGYO_CD(+) = STEP7.A_EIGYO_CD ");
        sql.append(" AND STEP3.A_SC_CD(+) = STEP7.A_SC_CD ");
        sql.append(" AND STEP4.A_SISNKAI_CD(+) = STEP7.A_SISNKAI_CD ");
        sql.append(" AND STEP6.A_CODE_PROP(+) = STEP7.A_BLRANK_CD ");

        sql.append("ORDER BY ");
        sql.append(" COLUMN12, ");
        sql.append(" COLUMN10 ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(STEP1_1)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    private String createSqlStep11() {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(" TO_NUMBER(SUBSTR(MAX(TO_CHAR(A_GENYOU_FLG) ");
        sql.append(" || TO_CHAR(A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') ");
        //CWK2-0267PT2 修正開始
        //sql.append(" || TO_CHAR(A_SITEN_RID)),16)) AS A_SITEN_RID ");
        sql.append(" || TO_CHAR(A_SITEN_RID, '0000000000000000')),16)) AS A_SITEN_RID ");
        //CWK2-0267PT2 修正終了
        sql.append("FROM ");
        sql.append(" E_SITEN ");
        sql.append("WHERE ");
        sql.append(" A_GENYOU_FLG = ? ");
        //CWK2-0269PT2 修正開始
//        sql.append(" OR (A_YUKO_FROM_DT < A_YUKO_END_DT ");
//        sql.append(" AND A_YUKO_FROM_DT < SYSDATE) ");
        sql.append(" OR A_YUKO_FROM_DT < SYSDATE ");
        //CWK2-0269PT2 修正終了
        sql.append("GROUP BY ");
        sql.append(" A_SITEN_CD ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(STEP1_2)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    private String createSqlStep12(BilDataReqBO bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
//      CWK2-0156 SI3 追加開始
        sql.append(HINT_INDEX1);
//      CWK2-0156 SI3 追加終了
        sql.append(" A_SITEN_CD, ");
        sql.append(" A_SITEN_NM, ");
        sql.append(" A_OPSSBT_CD ");
        sql.append("FROM ");
        sql.append(" E_SITEN ");
        sql.append("WHERE ");
        if (!bo.isHistoryTargetFlg()) {
            // 履歴対象では無い場合
            sql.append(" A_GENYOU_FLG = ? ");
        } else {
            // 履歴対象の場合
            sql.append(" A_SITEN_RID IN (" + createSqlStep11() + ") ");
        }

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(STEP2_1)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    private String createSqlStep21() {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(" TO_NUMBER(SUBSTR(MAX(TO_CHAR(A_GENYOU_FLG) ");
        sql.append(" || TO_CHAR(A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') ");
        //CWK2-0267PT2 修正開始
        //sql.append(" || TO_CHAR(A_EIGYO_RID)),16)) AS A_EIGYO_RID ");
        sql.append(" || TO_CHAR(A_EIGYO_RID, '0000000000000000')),16)) AS A_EIGYO_RID ");
        //CWK2-0267PT2 修正終了
        sql.append("FROM ");
        sql.append(" E_EIGYO ");
        sql.append("WHERE ");
        sql.append(" A_GENYOU_FLG = ? ");
        //CWK2-0269PT2 修正開始
//        sql.append(" OR (A_YUKO_FROM_DT < A_YUKO_END_DT ");
//        sql.append(" AND A_YUKO_FROM_DT < SYSDATE) ");
        sql.append(" OR A_YUKO_FROM_DT < SYSDATE ");
        //CWK2-0269PT2 修正終了
        sql.append("GROUP BY ");
        sql.append(" A_EIGYO_CD ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(STEP2_2)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    private String createSqlStep22(BilDataReqBO bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
//      CWK2-0156 SI3 追加開始
        sql.append(HINT_INDEX2);
//      CWK2-0156 SI3 追加終了
        sql.append(" A_EIGYO_CD, ");
        sql.append(" A_EIGYO_NM ");
        sql.append("FROM ");
        sql.append(" E_EIGYO ");
        sql.append("WHERE ");
        if (!bo.isHistoryTargetFlg()) {
            // 履歴対象では無い場合
            sql.append(" A_GENYOU_FLG = ? ");
        } else {
            // 履歴対象の場合
            sql.append(" A_EIGYO_RID IN (" + createSqlStep21() + ") ");
        }

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(STEP3_1)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    private String createSqlStep31() {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
//      CWK2-0156 SI3 追加開始
        sql.append(HINT_FULL1);
//      CWK2-0156 SI3 追加終了
        sql.append(" TO_NUMBER(SUBSTR(MAX(TO_CHAR(A_GENYOU_FLG) ");
        sql.append(" || TO_CHAR(A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') ");
        //CWK2-0267PT2 修正開始
        //sql.append(" || TO_CHAR(A_SC_RID)),16)) AS A_SC_RID ");
        sql.append(" || TO_CHAR(A_SC_RID, '0000000000000000')),16)) AS A_SC_RID ");
        //CWK2-0267PT2 修正終了
        sql.append("FROM ");
        sql.append(" E_SC ");
        sql.append("WHERE ");
        sql.append(" A_GENYOU_FLG = ? ");
        //CWK2-0269PT2 修正開始
//        sql.append(" OR (A_YUKO_FROM_DT < A_YUKO_END_DT ");
//        sql.append(" AND A_YUKO_FROM_DT < SYSDATE) ");
        sql.append(" OR A_YUKO_FROM_DT < SYSDATE ");
        //CWK2-0269PT2 修正終了
        sql.append("GROUP BY ");
        sql.append(" A_SC_CD ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(STEP3_2)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    private String createSqlStep32(BilDataReqBO bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        //CWK2-0004FC2 修正開始
////      CWK2-0156 SI3 追加開始
//        sql.append(HINT_INDEX3);
////      CWK2-0156 SI3 追加終了

        if (!bo.isHistoryTargetFlg()) {
            // 履歴対象では無い場合
            sql.append(HINT_INDEX7);
        } else {
            // 履歴対象の場合
            sql.append(HINT_INDEX3);
        }
        //CWK2-0004FC2 修正終了

        sql.append(" A_SC_CD, ");
        sql.append(" A_SC_NM, ");
        sql.append(" A_GYKKNS_FLG ");
        sql.append("FROM ");
        sql.append(" E_SC ");
        sql.append("WHERE ");
        if (!bo.isHistoryTargetFlg()) {
            // 履歴対象では無い場合
            sql.append(" A_GENYOU_FLG = ? ");
        } else {
            // 履歴対象の場合
            sql.append(" A_SC_RID IN (" + createSqlStep31() + ") ");
        }

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(STEP4_1)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    private String createSqlStep41() {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
//      CWK2-0156 SI3 追加開始
        sql.append(HINT_FULL2);
//      CWK2-0156 SI3 追加終了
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
     * <p>[概 要] SQL(STEP4_2)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    private String createSqlStep42(BilDataReqBO bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
//      CWK2-0156 SI3 追加開始
        sql.append(HINT_INDEX4);
//      CWK2-0156 SI3 追加終了
        sql.append(" A_SISNKAI_CD, ");
        sql.append(" A_SISNKAI_NM ");
        sql.append("FROM ");
        sql.append(" E_SISNKAI ");
        sql.append("WHERE ");
        if (!bo.isHistoryTargetFlg()) {
            // 履歴対象では無い場合
            sql.append(" A_GENYOU_FLG = ? ");
        } else {
            // 履歴対象の場合
            sql.append(" A_SISNKAI_RID IN (" + createSqlStep41() + ") ");
        }

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(STEP5)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    private String createSqlStep5(BilDataReqBO bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
//      CWK2-0156 SI3 追加開始
        //CWK2-0267PT2 修正開始
        //sql.append(HINT_FULL3);
        sql.append(HINT_INDEX6);
        //CWK2-0267PT2 修正終了
//      CWK2-0156 SI3 追加終了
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
//      CWK2-0156 SI3 修正開始
//        sql.append(" AND A_GENYOU_FLG = ? ");
//        sql.append(" OR (A_YUKO_FROM_DT < A_YUKO_END_DT ");
//        sql.append(" AND A_YUKO_FROM_DT < SYSDATE) ");
        sql.append(" AND (A_GENYOU_FLG = ? ");
        //CWK2-0269PT2 修正開始
//        sql.append(" OR (A_YUKO_FROM_DT < A_YUKO_END_DT ");
//        sql.append(" AND A_YUKO_FROM_DT < SYSDATE)) ");
        sql.append(" OR A_YUKO_FROM_DT < SYSDATE) ");
        //CWK2-0269PT2 修正終了
//      CWK2-0156 SI3 修正終了
        sql.append("GROUP BY ");
        sql.append(" A_BILL_ID ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(STEP6)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    private String createSqlStep6() {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(" A_CODE_PROP, ");
        sql.append(" A_CODE_PROP_NM ");
        sql.append("FROM ");
        sql.append(" E_MULTIPURP_CODE ");
        sql.append("WHERE ");
        sql.append(" A_MULTCODE_ID = ? ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(STEP7)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    private String createSqlStep7(BilDataReqBO bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        //CWK2-0004FC2 修正開始
////      CWK2-0156 SI3 追加開始
//        sql.append(HINT_INDEX5);
////      CWK2-0156 SI3 追加終了

        boolean historyTargetFlg = bo.isHistoryTargetFlg();
        int srchPattern = bo.getSrchPattern();
        if (!historyTargetFlg) {
            // 履歴対象では無い場合
            switch (srchPattern) {
              case  BilDataReqBO.PATTERN_BASIC_RESCUE_INFO_CUSTOMER_MONITORING:
                  // 【パターン３】
                  sql.append(HINT_INDEX8);

                  break;

              case BilDataReqBO.PATTERN_INDIVIDUAL_MONITORING_REGULATION:
              case BilDataReqBO.PATTERN_INDIVIDUAL_MONITORING_REGULATION_ALL:
                  // 【パターン５～６】
                  sql.append(HINT_INDEX9);

                  break;

              case BilDataReqBO.PATTERN_INDIVIDUAL_RESCUE_INFO_CUSTOMER_MONITORING:
                  // 【パターン７】
                  sql.append(HINT_INDEX10);

                  break;

              case BilDataReqBO.PATTERN_INDIVIDUAL_CUSTOMER:
                  // 【パターン８】
                  sql.append(HINT_INDEX11);

                  break;

              case BilDataReqBO.PATTERN_BASIC_MONITORING_REGULATION:
              case BilDataReqBO.PATTERN_BASIC_MONITORING_REGULATION_ALL:
              case BilDataReqBO.PATTERN_BASIC_RESCUE_INFO_CUSTOMER_MONITORING_ALL:
                  // 【パターン１、２、４】
                  sql.append(HINT_INDEX12);

                  break;

              default:
                  // 上記以外
                  break;
            }
        } else {
            // 履歴対象の場合
            sql.append(HINT_INDEX5);
        }
        sql.append(" U.A_BILL_ID, ");
        sql.append(" U.A_BILL_RID, ");
        sql.append(" U.A_SITEN_CD, ");
        sql.append(" U.A_EIGYO_CD, ");
        sql.append(" U.A_SC_CD, ");
        sql.append(" U.A_BILL_NM, ");
        sql.append(" U.A_BILL_KNM, ");
        sql.append(" U.A_SISNKAI_CD, ");
        sql.append(" U.A_BLRANK_CD, ");

        //CWK2-0004FC2 削除開始
        //boolean historyTargetFlg = bo.isHistoryTargetFlg();
        //CWK2-0004FC2 削除終了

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

        //CWK2-0004FC2 削除開始
        //int srchPattern = bo.getSrchPattern();
        //CWK2-0004FC2 削除終了
        switch (srchPattern) {
          case  BilDataReqBO.PATTERN_BASIC_RESCUE_INFO_CUSTOMER_MONITORING:
              // 【パターン３】
              // CWK2-0267PT2 修正開始
              //sql.append(" E_USER V, ");
              sql.append(" ,E_USER V ");
              //CWK2-0267PT2 修正終了

              break;

          case BilDataReqBO.PATTERN_INDIVIDUAL_MONITORING_REGULATION:
          case BilDataReqBO.PATTERN_INDIVIDUAL_MONITORING_REGULATION_ALL:
              // 【パターン５～６】
              // CWK2-0267PT2 修正開始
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
              //CWK2-0267PT2 追加終了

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
        if (bo.getSisnkaiCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND U.A_SISNKAI_CD = ? ");
        }
        if (!bo.isHistoryTargetFlg()) {
            // 履歴対象では無い場合
            sql.append(" AND U.A_GENYOU_FLG = ? ");
        } else {
            // 履歴対象の場合
            sql.append(" AND U.A_BILL_RID IN (" + createSqlStep5(bo) + ") ");
        }
        if (bo.getBillNm() != null) {
            sql.append(" AND (U.A_BILL_NM LIKE ? ");
            sql.append("      OR U.A_BILL_KNM LIKE ? ) ");
        }

        switch (srchPattern) {
          case  BilDataReqBO.PATTERN_BASIC_RESCUE_INFO_CUSTOMER_MONITORING:
              // 【パターン３】
              sql.append(" AND V.A_TERM_ID = ? ");
              sql.append(" AND V.A_USERKBN_CD = ? ");
              sql.append(" AND (( ");
              sql.append("     V.A_SITEN_CD = U.A_SITEN_CD ");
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

        BilDataReqBO paramBO = (BilDataReqBO) bo;

        int index = 0;

        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setString(++index, MultipurpCodeManager.BILL_RANK);

        boolean historyTargetFlg = paramBO.isHistoryTargetFlg();
        //CWK2-0227PT2 削除開始
//        if (historyTargetFlg) {
//            // 履歴対象の場合
//            ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
//        }
        //CWK2-0227PT2 削除終了
        ps.setInt(++index, paramBO.getSitenCd());
        if (paramBO.getEigyoCd() != NullValueConstants.INT_NULL) {
            ps.setInt(++index, paramBO.getEigyoCd());
        }
        if (paramBO.getScCd() != NullValueConstants.INT_NULL) {
            ps.setInt(++index, paramBO.getScCd());
        }
        if (paramBO.getSisnkaiCd() != NullValueConstants.INT_NULL) {
            ps.setInt(++index, paramBO.getSisnkaiCd());
        }

        if (!historyTargetFlg) {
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
        if (paramBO.getBillNm() != null) {
            ps.setString(++index, "%" + paramBO.getBillNm() + "%");
            ps.setString(++index, "%" + paramBO.getBillNm() + "%");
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
            ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        }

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
                // １レコード分の検索結果をMapにセットします。
                Map row = new HashMap();
                int sitenCd = rsWrap.getIntNull("COLUMN1");
                String sitenNm = rs.getString("COLUMN3");
                if (sitenNm == null) {
                    // ブロック支店名称が未設定の場合
                    if (sitenCd == NullValueConstants.INT_NULL) {
                        sitenNm = "－";
                    } else {
                        sitenNm = "？？？？？";
                    }
                }
                row.put(BilDataResBO.SITEN_CD, new Integer(sitenCd));
                row.put(BilDataResBO.OPSSBT_CD, new Integer(rsWrap.getIntNull("COLUMN2")));
                row.put(BilDataResBO.SITEN_NM, sitenNm);

                int eigyoCd = rsWrap.getIntNull("COLUMN4");
                String eigyoNm = rs.getString("COLUMN5");
                if (eigyoNm == null) {
                    // 県域支店名称が未設定の場合
                    if (eigyoCd == NullValueConstants.INT_NULL) {
                        eigyoNm = "－";
                    } else {
                        eigyoNm = "？？？？？";
                    }
                }
                row.put(BilDataResBO.EIGYO_CD, new Integer(eigyoCd));
                row.put(BilDataResBO.EIGYO_NM, eigyoNm);

                int scCd = rsWrap.getIntNull("COLUMN6");
                String scNm = rs.getString("COLUMN7");
                if (scNm == null) {
                    // サービスセンタ名称が未設定の場合
                    if (scCd == NullValueConstants.INT_NULL) {
                        scNm = "－";
                    } else {
                        scNm = "？？？？？？？？？？";
                    }
                }
                row.put(BilDataResBO.SC_CD, new Integer(scCd));
                row.put(BilDataResBO.SC_NM, scNm);

                int sisnkaiCd = rsWrap.getIntNull("COLUMN8");
                String sisnkaiNm = rs.getString("COLUMN9");
                if (sisnkaiNm == null) {
                    // 資産管理会社名称が未設定の場合
                    if (sisnkaiCd == NullValueConstants.INT_NULL) {
                        sisnkaiNm = "－";
                    } else {
                        sisnkaiNm = "？？？？？？？？？？？？？？？？？？？？";
                    }
                }
                row.put(BilDataResBO.SISNKAI_CD, new Integer(sisnkaiCd));
                row.put(BilDataResBO.SISNKAI_NM, sisnkaiNm);

                row.put(BilDataResBO.BILL_ID, rs.getString("COLUMN10"));
                row.put(BilDataResBO.BILL_NM, rs.getString("COLUMN11"));
                String billKnm = rs.getString("COLUMN12");
                if (billKnm == null) {
                    billKnm = "－";
                }
                row.put(BilDataResBO.BILL_KNM, billKnm);
                row.put(BilDataResBO.BLRANK_CD, new Integer(rsWrap.getIntNull("COLUMN13")));

                String blrankNm = rs.getString("COLUMN14");
                if (blrankNm == null) {
                    // ビルランク名称が未設定の場合
                    blrankNm = "？";
                }
                row.put(BilDataResBO.BLRANK_NM, blrankNm);

                // セットが完了したHashMapをリストに追加します
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: BilInfoSrchInMonitorAreaDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
