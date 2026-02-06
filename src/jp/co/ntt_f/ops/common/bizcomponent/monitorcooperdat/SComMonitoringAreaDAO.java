package jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataReqBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視区域情報取得のためのデータベースアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/13 CWK2-0153FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発 初版
 * @author 2006/06/13 山口 優 CWK2-0153FC コンボリスト作成時バグ対応
 */
public class SComMonitoringAreaDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComMonitoringAreaDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視区域情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SComMonitoringAreaDAO");


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public SComMonitoringAreaDAO(String userId) {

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

        // SQLの作成
        String sql = new String();

        SComMonitoringAreaBO condBo = (SComMonitoringAreaBO)bo;

        int srchPattern = condBo.getSrchPattern();
        switch (srchPattern) {

          case BilDataReqBO.PATTERN_BASIC_MONITORING_REGULATION:
              // 【パターン１】
              sql = createSqlPatter1(condBo);
              break;
          case BilDataReqBO.PATTERN_BASIC_MONITORING_REGULATION_ALL:
              // 【パターン２】
              sql = createSqlPatter2(condBo);
              break;
          case BilDataReqBO.PATTERN_BASIC_RESCUE_INFO_CUSTOMER_MONITORING:
              // 【パターン３】
              sql = createSqlPatter3(condBo);
              break;
          case BilDataReqBO.PATTERN_BASIC_RESCUE_INFO_CUSTOMER_MONITORING_ALL:
              // 【パターン４】
              sql = createSqlPatter4(condBo);
              break;
          case BilDataReqBO.PATTERN_INDIVIDUAL_MONITORING_REGULATION:
              // 【パターン５】
              sql = createSqlPatter5(condBo);
              break;
          case BilDataReqBO.PATTERN_INDIVIDUAL_MONITORING_REGULATION_ALL:
              // 【パターン６】
              sql = createSqlPatter6(condBo);
              break;
          case BilDataReqBO.PATTERN_INDIVIDUAL_RESCUE_INFO_CUSTOMER_MONITORING:
              // 【パターン７】
              sql = createSqlPatter7(condBo);
              break;
          case BilDataReqBO.PATTERN_INDIVIDUAL_CUSTOMER:
              // 【パターン８】
              sql = createSqlPatter8(condBo);
              break;
          default:
              // 上記以外
              break;
        }

        return sql;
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
        sql.append(" TO_NUMBER(SUBSTR(MAX(TO_CHAR(A_GENYOU_FLG) ");
        sql.append(" || TO_CHAR(A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') ");
        // CWK2-0153FC 修正行
//        sql.append(" || TO_CHAR(A_SITEN_RID)),16)) AS A_SITEN_RID ");
        sql.append(" || TO_CHAR(A_SITEN_RID, '0000000000000000')),16)) AS A_SITEN_RID ");
        sql.append("FROM ");
        sql.append(" E_SITEN ");
        sql.append("WHERE ");
        sql.append(" A_GENYOU_FLG = ? ");
        // CWK2-0153FC 修正開始
//        sql.append(" OR (A_YUKO_FROM_DT < A_YUKO_END_DT ");
//        sql.append(" AND A_YUKO_FROM_DT < SYSDATE) ");
        sql.append(" OR A_YUKO_FROM_DT < SYSDATE ");
        // CWK2-0153FC 修正終了
        sql.append("GROUP BY ");
        sql.append(" A_SITEN_CD ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(STEP2)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    private String createSqlStep2() {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(" TO_NUMBER(SUBSTR(MAX(TO_CHAR(A_GENYOU_FLG) ");
        sql.append(" || TO_CHAR(A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') ");
        // CWK2-0153FC 修正行
//        sql.append(" || TO_CHAR(A_EIGYO_RID)),16)) AS A_EIGYO_RID ");
        sql.append(" || TO_CHAR(A_EIGYO_RID, '0000000000000000')),16)) AS A_EIGYO_RID ");
        sql.append("FROM ");
        sql.append(" E_EIGYO ");
        sql.append("WHERE ");
        sql.append(" A_GENYOU_FLG = ? ");
        // CWK2-0153FC 修正開始
//        sql.append(" OR (A_YUKO_FROM_DT < A_YUKO_END_DT ");
//        sql.append(" AND A_YUKO_FROM_DT < SYSDATE) ");
        sql.append(" OR A_YUKO_FROM_DT < SYSDATE ");
        // CWK2-0153FC 修正終了
        sql.append("GROUP BY ");
        sql.append(" A_EIGYO_CD ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(STEP3)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    private String createSqlStep3() {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(" TO_NUMBER(SUBSTR(MAX(TO_CHAR(A_GENYOU_FLG) ");
        sql.append(" || TO_CHAR(A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') ");
        // CWK2-0153FC 修正行
//        sql.append(" || TO_CHAR(A_SC_RID)),16)) AS A_SC_RID ");
        sql.append(" || TO_CHAR(A_SC_RID, '0000000000000000')),16)) AS A_SC_RID ");
        sql.append("FROM ");
        sql.append(" E_SC ");
        sql.append("WHERE ");
        sql.append(" A_GENYOU_FLG = ? ");
        // CWK2-0153FC 修正開始
//        sql.append(" OR (A_YUKO_FROM_DT < A_YUKO_END_DT ");
//        sql.append(" AND A_YUKO_FROM_DT < SYSDATE) ");
        sql.append(" OR A_YUKO_FROM_DT < SYSDATE ");
        // CWK2-0153FC 修正終了
        sql.append("GROUP BY ");
        sql.append(" A_SC_CD ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(パターン1)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSqlPatter1(SComMonitoringAreaBO bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" SC.A_SITEN_CD AS COLUMN1, ");
        sql.append(" ST.A_OPSSBT_CD AS COLUMN2, ");
        sql.append(" ST.A_SITEN_NM AS COLUMN3, ");
        sql.append(" SC.A_EIGYO_CD AS COLUMN4, ");
        sql.append(" EG.A_EIGYO_NM AS COLUMN5, ");
        sql.append(" SC.A_SC_CD AS COLUMN6, ");
        sql.append(" SC.A_SC_NM AS COLUMN7, ");
        sql.append(" SC.A_GYKKNS_FLG AS COLUMN8 ");
        sql.append("FROM ");
        sql.append(" E_SITEN ST, E_EIGYO EG, E_SC SC ");
        sql.append("WHERE ");
        sql.append(" SC.A_SITEN_CD = ST.A_SITEN_CD ");
        sql.append(" AND SC.A_EIGYO_CD = EG.A_EIGYO_CD ");

        if (bo.getGykknsFlg() == BilDataReqBO.GYOKAKU_MODE_ON) {
            // 業拡ＳＣを含まない場合
            sql.append(" AND SC.A_GYKKNS_FLG <> ? ");
        }

        if (!bo.isAllOpcFlg()) {
            // 全国フラグが false の場合
            sql.append(" AND ST.A_OPSSBT_CD = ? ");
        }

        if (!bo.isInvalidDataGetFlg()) {
            // 履歴対象では無い場合
            sql.append(" AND ST.A_GENYOU_FLG = ? ");
            sql.append(" AND EG.A_GENYOU_FLG = ? ");
            sql.append(" AND SC.A_GENYOU_FLG = ? ");
        } else {
            // 履歴対象の場合
            sql.append(" AND ST.A_SITEN_RID IN (" + createSqlStep1() + ") ");
            sql.append(" AND EG.A_EIGYO_RID IN (" + createSqlStep2() + ") ");
            sql.append(" AND SC.A_SC_RID IN (" + createSqlStep3() + ") ");
        }

        sql.append("ORDER BY ");
        sql.append(" COLUMN1, COLUMN4, COLUMN6 ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(パターン2)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSqlPatter2(SComMonitoringAreaBO bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" SC.A_SITEN_CD AS COLUMN1, ");
        sql.append(" ST.A_OPSSBT_CD AS COLUMN2, ");
        sql.append(" ST.A_SITEN_NM AS COLUMN3, ");
        sql.append(" SC.A_EIGYO_CD AS COLUMN4, ");
        sql.append(" EG.A_EIGYO_NM AS COLUMN5, ");
        sql.append(" SC.A_SC_CD AS COLUMN6, ");
        sql.append(" SC.A_SC_NM AS COLUMN7, ");
        sql.append(" SC.A_GYKKNS_FLG AS COLUMN8 ");
        sql.append("FROM ");
        sql.append(" E_SITEN ST, E_EIGYO EG, E_SC SC ");
        sql.append("WHERE ");
        sql.append(" SC.A_SITEN_CD = ST.A_SITEN_CD ");
        sql.append(" AND SC.A_EIGYO_CD = EG.A_EIGYO_CD ");

        if (bo.getGykknsFlg() == BilDataReqBO.GYOKAKU_MODE_ON) {
            // 業拡ＳＣを含まない場合
            sql.append(" AND SC.A_GYKKNS_FLG <> ? ");
        }

        if (!bo.isAllOpcFlg()) {
            // 全国フラグが false の場合
            sql.append(" AND ST.A_OPSSBT_CD = ? ");
        }

        if (!bo.isInvalidDataGetFlg()) {
            // 履歴対象では無い場合
            sql.append(" AND ST.A_GENYOU_FLG = ? ");
            sql.append(" AND EG.A_GENYOU_FLG = ? ");
            sql.append(" AND SC.A_GENYOU_FLG = ? ");
        } else {
            // 履歴対象の場合
            sql.append(" AND ST.A_SITEN_RID IN (" + createSqlStep1() + ") ");
            sql.append(" AND EG.A_EIGYO_RID IN (" + createSqlStep2() + ") ");
            sql.append(" AND SC.A_SC_RID IN (" + createSqlStep3() + ") ");
        }
        sql.append("ORDER BY ");
        sql.append(" COLUMN1, COLUMN4, COLUMN6 ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(パターン3)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSqlPatter3(SComMonitoringAreaBO bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" SC.A_SITEN_CD  AS COLUMN1, ");
        sql.append(" ST.A_OPSSBT_CD AS COLUMN2, ");
        sql.append(" ST.A_SITEN_NM AS COLUMN3, ");
        sql.append(" SC.A_EIGYO_CD AS COLUMN4, ");
        sql.append(" EG.A_EIGYO_NM AS COLUMN5, ");
        sql.append(" SC.A_SC_CD AS COLUMN6, ");
        sql.append(" SC.A_SC_NM AS COLUMN7, ");
        sql.append(" SC.A_GYKKNS_FLG AS COLUMN8 ");
        sql.append("FROM ");
        sql.append(" E_SITEN ST, E_EIGYO EG, E_SC SC, E_USER US ");
        sql.append("WHERE ");
        sql.append(" SC.A_SITEN_CD = ST.A_SITEN_CD ");
        sql.append(" AND SC.A_EIGYO_CD = EG.A_EIGYO_CD ");
        sql.append(" AND US.A_TERM_ID = ? ");
        sql.append(" AND US.A_USERKBN_CD = ? ");
        sql.append(" AND ( ");
        sql.append("    (US.A_SITEN_CD = SC.A_SITEN_CD ");
        sql.append(" AND US.A_EIGYO_CD = SC.A_EIGYO_CD ");
        sql.append(" AND US.A_SC_CD = SC.A_SC_CD ) ");
        sql.append(" OR (US.A_SITEN_CD = SC.A_SITEN_CD ");
        sql.append(" AND US.A_EIGYO_CD = SC.A_EIGYO_CD ");
        sql.append(" AND US.A_SC_CD = ? ) ");
        sql.append(" OR (US.A_SITEN_CD = SC.A_SITEN_CD ");
        sql.append(" AND US.A_EIGYO_CD = ? ");
        sql.append(" AND US.A_SC_CD = ? )) ");

        if (bo.getGykknsFlg() == BilDataReqBO.GYOKAKU_MODE_ON) {
            // 業拡ＳＣを含まない場合
            sql.append(" AND SC.A_GYKKNS_FLG <> ? ");
        }

        if (!bo.isAllOpcFlg()) {
            // 全国フラグが false の場合
            sql.append(" AND ST.A_OPSSBT_CD = ? ");
        }

        if (!bo.isInvalidDataGetFlg()) {
            // 履歴対象では無い場合
            sql.append(" AND ST.A_GENYOU_FLG = ? ");
            sql.append(" AND EG.A_GENYOU_FLG = ? ");
            sql.append(" AND SC.A_GENYOU_FLG = ? ");
        } else {
            // 履歴対象の場合
            sql.append(" AND ST.A_SITEN_RID IN (" + createSqlStep1() + ") ");
            sql.append(" AND EG.A_EIGYO_RID IN (" + createSqlStep2() + ") ");
            sql.append(" AND SC.A_SC_RID IN (" + createSqlStep3() + ") ");
        }
        sql.append("ORDER BY ");
        sql.append(" COLUMN1, COLUMN4, COLUMN6 ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(パターン4)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSqlPatter4(SComMonitoringAreaBO bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" SC.A_SITEN_CD AS COLUMN1, ");
        sql.append(" ST.A_OPSSBT_CD AS COLUMN2, ");
        sql.append(" ST.A_SITEN_NM AS COLUMN3, ");
        sql.append(" SC.A_EIGYO_CD AS COLUMN4, ");
        sql.append(" EG.A_EIGYO_NM AS COLUMN5, ");
        sql.append(" SC.A_SC_CD AS COLUMN6, ");
        sql.append(" SC.A_SC_NM AS COLUMN7, ");
        sql.append(" SC.A_GYKKNS_FLG AS COLUMN8 ");
        sql.append("FROM ");
        sql.append(" E_SITEN ST, E_EIGYO EG, E_SC SC ");
        sql.append("WHERE ");
        sql.append(" SC.A_SITEN_CD = ST.A_SITEN_CD ");
        sql.append(" AND SC.A_EIGYO_CD = EG.A_EIGYO_CD ");

        if (bo.getGykknsFlg() == BilDataReqBO.GYOKAKU_MODE_ON) {
            // 業拡ＳＣを含まない場合
            sql.append(" AND SC.A_GYKKNS_FLG <> ? ");
        }

        if (!bo.isAllOpcFlg()) {
            // 全国フラグが false の場合
            sql.append(" AND ST.A_OPSSBT_CD = ? ");
        }

        if (!bo.isInvalidDataGetFlg()) {
            // 履歴対象では無い場合
            sql.append(" AND ST.A_GENYOU_FLG = ? ");
            sql.append(" AND EG.A_GENYOU_FLG = ? ");
            sql.append(" AND SC.A_GENYOU_FLG = ? ");
        } else {
            // 履歴対象の場合
            sql.append(" AND ST.A_SITEN_RID IN (" + createSqlStep1() + ") ");
            sql.append(" AND EG.A_EIGYO_RID IN (" + createSqlStep2() + ") ");
            sql.append(" AND SC.A_SC_RID IN (" + createSqlStep3() + ") ");
        }
        sql.append("ORDER BY ");
        sql.append(" COLUMN1, COLUMN4, COLUMN6 ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(パターン5)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSqlPatter5(SComMonitoringAreaBO bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" KO.A_SITEN_CD  AS COLUMN1, ");
        sql.append(" ST.A_OPSSBT_CD AS COLUMN2, ");
        sql.append(" ST.A_SITEN_NM AS COLUMN3, ");
        sql.append(" KO.A_EIGYO_CD AS COLUMN4, ");
        sql.append(" EG.A_EIGYO_NM AS COLUMN5, ");
        sql.append(" KO.A_SC_CD AS COLUMN6, ");
        sql.append(" SC.A_SC_NM AS COLUMN7, ");
        sql.append(" SC.A_GYKKNS_FLG AS COLUMN8 ");
        sql.append("FROM ");
        sql.append(" E_SITEN ST, E_EIGYO EG, E_SC SC, E_KTERM_KOAREA KO ");
        sql.append("WHERE ");
        sql.append(" KO.A_SITEN_CD = ST.A_SITEN_CD ");
        sql.append(" AND KO.A_EIGYO_CD = EG.A_EIGYO_CD ");
        sql.append(" AND KO.A_SC_CD = SC.A_SC_CD ");
        sql.append(" AND KO.A_TERM_ID = ? ");

        if (bo.getGykknsFlg() == BilDataReqBO.GYOKAKU_MODE_ON) {
            // 業拡ＳＣを含まない場合
            sql.append(" AND SC.A_GYKKNS_FLG <> ? ");
        }

        if (!bo.isAllOpcFlg()) {
            // 全国フラグが false の場合
            sql.append(" AND ST.A_OPSSBT_CD = ? ");
        }

        if (!bo.isInvalidDataGetFlg()) {
            // 履歴対象では無い場合
            sql.append(" AND ST.A_GENYOU_FLG = ? ");
            sql.append(" AND EG.A_GENYOU_FLG = ? ");
            sql.append(" AND SC.A_GENYOU_FLG = ? ");
        } else {
            // 履歴対象の場合
            sql.append(" AND ST.A_SITEN_RID IN (" + createSqlStep1() + ") ");
            sql.append(" AND EG.A_EIGYO_RID IN (" + createSqlStep2() + ") ");
            sql.append(" AND SC.A_SC_RID IN (" + createSqlStep3() + ") ");
        }
        sql.append("ORDER BY ");
        sql.append(" COLUMN1, COLUMN4, COLUMN6 ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(パターン6)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSqlPatter6(SComMonitoringAreaBO bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" KO.A_SITEN_CD  AS COLUMN1, ");
        sql.append(" ST.A_OPSSBT_CD AS COLUMN2, ");
        sql.append(" ST.A_SITEN_NM AS COLUMN3, ");
        sql.append(" KO.A_EIGYO_CD AS COLUMN4, ");
        sql.append(" EG.A_EIGYO_NM AS COLUMN5, ");
        sql.append(" KO.A_SC_CD AS COLUMN6, ");
        sql.append(" SC.A_SC_NM AS COLUMN7, ");
        sql.append(" SC.A_GYKKNS_FLG AS COLUMN8 ");
        sql.append("FROM ");
        sql.append(" E_SITEN ST, E_EIGYO EG, E_SC SC, E_KTERM_KOAREA KO ");
        sql.append("WHERE ");
        sql.append(" KO.A_SITEN_CD = ST.A_SITEN_CD ");
        sql.append(" AND KO.A_EIGYO_CD = EG.A_EIGYO_CD ");
        sql.append(" AND KO.A_SC_CD = SC.A_SC_CD ");
        sql.append(" AND KO.A_TERM_ID = ? ");

        if (bo.getGykknsFlg() == BilDataReqBO.GYOKAKU_MODE_ON) {
            // 業拡ＳＣを含まない場合
            sql.append(" AND SC.A_GYKKNS_FLG <> ? ");
        }

        if (!bo.isAllOpcFlg()) {
            // 全国フラグが false の場合
            sql.append(" AND ST.A_OPSSBT_CD = ? ");
        }

        if (!bo.isInvalidDataGetFlg()) {
            // 履歴対象では無い場合
            sql.append(" AND ST.A_GENYOU_FLG = ? ");
            sql.append(" AND EG.A_GENYOU_FLG = ? ");
            sql.append(" AND SC.A_GENYOU_FLG = ? ");
        } else {
            // 履歴対象の場合
            sql.append(" AND ST.A_SITEN_RID IN (" + createSqlStep1() + ") ");
            sql.append(" AND EG.A_EIGYO_RID IN (" + createSqlStep2() + ") ");
            sql.append(" AND SC.A_SC_RID IN (" + createSqlStep3() + ") ");
        }
        sql.append("ORDER BY ");
        sql.append(" COLUMN1, COLUMN4, COLUMN6 ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(パターン7)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSqlPatter7(SComMonitoringAreaBO bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" KO.A_SITEN_CD  AS COLUMN1, ");
        sql.append(" ST.A_OPSSBT_CD AS COLUMN2, ");
        sql.append(" ST.A_SITEN_NM AS COLUMN3, ");
        sql.append(" KO.A_EIGYO_CD AS COLUMN4, ");
        sql.append(" EG.A_EIGYO_NM AS COLUMN5, ");
        sql.append(" KO.A_SC_CD AS COLUMN6, ");
        sql.append(" SC.A_SC_NM AS COLUMN7, ");
        sql.append(" SC.A_GYKKNS_FLG AS COLUMN8 ");
        sql.append("FROM ");
        sql.append(" E_SITEN ST, E_EIGYO EG, E_SC SC, E_TS_KOAREA KO ");
        sql.append("WHERE ");
        sql.append(" KO.A_SITEN_CD = ST.A_SITEN_CD ");
        sql.append(" AND KO.A_EIGYO_CD = EG.A_EIGYO_CD ");
        sql.append(" AND KO.A_SC_CD = SC.A_SC_CD ");
        sql.append(" AND KO.A_TERM_ID = ? ");
        sql.append(" AND KO.A_USERKBN_CD = ? ");

        if (bo.getGykknsFlg() == BilDataReqBO.GYOKAKU_MODE_ON) {
            // 業拡ＳＣを含まない場合
            sql.append(" AND SC.A_GYKKNS_FLG <> ? ");
        }

        if (!bo.isAllOpcFlg()) {
            // 全国フラグが false の場合
            sql.append(" AND ST.A_OPSSBT_CD = ? ");
        }

        if (!bo.isInvalidDataGetFlg()) {
            // 履歴対象では無い場合
            sql.append(" AND ST.A_GENYOU_FLG = ? ");
            sql.append(" AND EG.A_GENYOU_FLG = ? ");
            sql.append(" AND SC.A_GENYOU_FLG = ? ");
        } else {
            // 履歴対象の場合
            sql.append(" AND ST.A_SITEN_RID IN (" + createSqlStep1() + ") ");
            sql.append(" AND EG.A_EIGYO_RID IN (" + createSqlStep2() + ") ");
            sql.append(" AND SC.A_SC_RID IN (" + createSqlStep3() + ") ");
        }
        sql.append("ORDER BY ");
        sql.append(" COLUMN1, COLUMN4, COLUMN6 ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQL(パターン8)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSqlPatter8(SComMonitoringAreaBO bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT DISTINCT ");
        sql.append(HINT);
        sql.append(" KO.A_SITEN_CD  AS COLUMN1, ");
        sql.append(" ST.A_OPSSBT_CD AS COLUMN2, ");
        sql.append(" ST.A_SITEN_NM AS COLUMN3, ");
        sql.append(" KO.A_EIGYO_CD AS COLUMN4, ");
        sql.append(" EG.A_EIGYO_NM AS COLUMN5, ");
        sql.append(" KO.A_SC_CD AS COLUMN6, ");
        sql.append(" SC.A_SC_NM AS COLUMN7, ");
        sql.append(" SC.A_GYKKNS_FLG AS COLUMN8 ");
        sql.append("FROM ");
        sql.append(" E_SITEN ST, E_EIGYO EG, E_SC SC, E_OK_KOAREA KO ");
        sql.append("WHERE ");
        sql.append(" KO.A_SITEN_CD = ST.A_SITEN_CD ");
        sql.append(" AND KO.A_EIGYO_CD = EG.A_EIGYO_CD ");
        sql.append(" AND KO.A_SC_CD = SC.A_SC_CD ");
        sql.append(" AND KO.A_TERM_ID = ? ");

        if (bo.getGykknsFlg() == BilDataReqBO.GYOKAKU_MODE_ON) {
            // 業拡ＳＣを含まない場合
            sql.append(" AND SC.A_GYKKNS_FLG <> ? ");
        }

        if (!bo.isAllOpcFlg()) {
            // 全国フラグが false の場合
            sql.append(" AND ST.A_OPSSBT_CD = ? ");
        }

        if (!bo.isInvalidDataGetFlg()) {
            // 履歴対象では無い場合
            sql.append(" AND ST.A_GENYOU_FLG = ? ");
            sql.append(" AND EG.A_GENYOU_FLG = ? ");
            sql.append(" AND SC.A_GENYOU_FLG = ? ");
        } else {
            // 履歴対象の場合
            sql.append(" AND ST.A_SITEN_RID IN (" + createSqlStep1() + ") ");
            sql.append(" AND EG.A_EIGYO_RID IN (" + createSqlStep2() + ") ");
            sql.append(" AND SC.A_SC_RID IN (" + createSqlStep3() + ") ");
        }
        sql.append("ORDER BY ");
        sql.append(" COLUMN1, COLUMN4, COLUMN6 ");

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

        SComMonitoringAreaBO paramBO = (SComMonitoringAreaBO) bo;

        int index = 0;

        int srchPattern = paramBO.getSrchPattern();
        if (srchPattern == BilDataReqBO.PATTERN_BASIC_RESCUE_INFO_CUSTOMER_MONITORING) {
            // 【パターン３】
            ps.setString(++index, paramBO.getTermId());
            ps.setInt(++index, paramBO.getUserKbnCd());
            ps.setInt(++index, 0);
            ps.setInt(++index, 0);
            ps.setInt(++index, 0);
        } else if (srchPattern == BilDataReqBO.PATTERN_INDIVIDUAL_MONITORING_REGULATION) {
            // 【パターン５】
            ps.setString(++index, paramBO.getTermId());
        } else if (srchPattern == BilDataReqBO.PATTERN_INDIVIDUAL_MONITORING_REGULATION_ALL) {
            // 【パターン６】
            ps.setString(++index, paramBO.getTermId());
        } else if (srchPattern == BilDataReqBO.PATTERN_INDIVIDUAL_RESCUE_INFO_CUSTOMER_MONITORING) {
            // 【パターン７】
            ps.setString(++index, paramBO.getTermId());
            ps.setInt(++index, paramBO.getUserKbnCd());
        } else if (srchPattern == BilDataReqBO.PATTERN_INDIVIDUAL_CUSTOMER) {
            // 【パターン８】
            ps.setString(++index, paramBO.getTermId());
        }

        if (paramBO.getGykknsFlg() == BilDataReqBO.GYOKAKU_MODE_ON) {
            // 業拡ＳＣを含まない場合
            ps.setInt(++index, BilDataReqBO.GYOKAKU_MODE_ON);
        }
        if (!paramBO.isAllOpcFlg()) {
            // 全国フラグが false の場合
            ps.setInt(++index, paramBO.getOpcSbtCd());
        }
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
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
            ResultSetWrap rsWrap = new ResultSetWrap(rs);
            while (rsWrap.next()) {
                // １レコード分の検索結果をMapにセットします。
                Map row = new HashMap();

                row.put(SComMonitoringAreaBO.SITEN_CD, new Integer(rsWrap.getIntNull("COLUMN1")));
                row.put(SComMonitoringAreaBO.OPSSBT_CD, new Integer(rsWrap.getIntNull("COLUMN2")));
                row.put(SComMonitoringAreaBO.SITEN_NM, rs.getString("COLUMN3"));
                row.put(SComMonitoringAreaBO.EIGYO_CD, new Integer(rsWrap.getIntNull("COLUMN4")));
                row.put(SComMonitoringAreaBO.EIGYO_NM, rs.getString("COLUMN5"));
                row.put(SComMonitoringAreaBO.SC_CD, new Integer(rsWrap.getIntNull("COLUMN6")));
                row.put(SComMonitoringAreaBO.SC_NM, rs.getString("COLUMN7"));
                row.put(SComMonitoringAreaBO.GYKKNS_FLG, new Integer(rsWrap.getIntNull("COLUMN8")));

                // セットが完了したMapをリストに追加します。
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: SComMonitoringAreaDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
