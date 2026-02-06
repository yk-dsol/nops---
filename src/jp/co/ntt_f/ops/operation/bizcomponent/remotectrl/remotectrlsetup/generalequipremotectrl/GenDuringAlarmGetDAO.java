package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
//CWK2-0057PT3 削除行
//import jp.co.ntt_f.ops.common.constants.KyokuseiConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GenDuringAlarmInfo;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 発生中警報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/19 CWK2-0057PT3 対応</p>
 * <p>[履 歴] 2007/01/30 v2_2-15,28 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/07/19 瀧宮 善正 CWK2-0057PT3 故障対応
 * @author 2007/01/30 服部 俊平 v2_2-15,28 変更
 */
public final class GenDuringAlarmGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenDuringAlarmGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中警報取得処理";

    //v2_2-15,28 変更開始
    ///**
    // * ヒント句です。
    // */
    //private static final String HINT = DBUtil.createSelHint("", "GenDuringAlarmGetDAO");

    /**
     * ヒント句パターン1です。
     */
    private static final String HINT_PATTERN1 = DBUtil.createSelHint("LEADING(A) USE_NL(A,C,D,E,F,G,H) "
            + "INDEX(A E_KEIHO_N8) INDEX(C E_KIKEISOKUR_N1) INDEX(D E_SETTEI_SBT_P) INDEX(E E_MULTIPURP_CODE_N1) "
            + "INDEX(F E_MULTIPURP_CODE_N1) INDEX(G E_MULTIPURP_CODE_N1) INDEX(H E_MULTIPURP_CODE_N1)"
            , "GenDuringAlarmGetDAO");

    /**
     * ヒント句パターン2です。
     */
    private static final String HINT_PATTERN2 = DBUtil.createSelHint("LEADING(A) USE_NL(A,C,D,E,F) "
            + "INDEX(A E_KEIHO_N8) INDEX(C E_TIME_SIKI_P) INDEX(D E_SETTEI_SBT_P) "
            + "INDEX(E E_SETTEI_SBT_P) INDEX(F E_MULTIPURP_CODE_N1) " 
            , "GenDuringAlarmGetDAO");

    /**
     * ヒント句パターン3です。
     */
    private static final String HINT_PATTERN3 = DBUtil.createSelHint(
            "LEADING(A) USE_NL(A,C) INDEX(A E_KEIHO_N8) INDEX(C E_MULTIPURP_CODE_N1) "
            , "GenDuringAlarmGetDAO");
    //v2_2-15,28 変更終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public GenDuringAlarmGetDAO(String userId) {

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

        String pateern1 = sqlPattern1();
        String pateern2 = sqlPattern2();
        String pateern3 = sqlPattern3();

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append(pateern1);
        //v2_2-15,28 変更行
        //sql.append("UNION ");
        sql.append("UNION ALL ");
        sql.append(pateern2);
        //v2_2-15,28 変更行
        //sql.append("UNION ");
        sql.append("UNION ALL ");
        sql.append(pateern3);
        sql.append("ORDER BY ");
        sql.append(" COLUMN4 ");
        sql.append(",COLUMN1 DESC ");
        sql.append(",COLUMN2 ");
        return sql.toString();
    }


    /**
     * <p>[概 要] SQLパターン1を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQLパターン1
     */
    private String sqlPattern1() {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        //v2_2-15,28 変更行
        //sql.append(HINT);
        sql.append(HINT_PATTERN1);
        //v2_2-15 変更行
        //sql.append(" TO_CHAR(a.A_KHATU_DT, 'YYYY/MM/DD HH24:MI') AS COLUMN1 ");
        sql.append(" TO_CHAR(A.A_KHATU_DT, 'YYYY/MM/DD HH24:MI:SS') AS COLUMN1 ");
        sql.append(",A.A_KEIHOU_CD AS COLUMN2 ");
        sql.append(",A.A_KEIHOU_NM AS COLUMN3 ");
        sql.append(",A.A_KEIHOUSBT_CD AS COLUMN4 ");
        sql.append(",A.A_KEIHOUSBT_NM AS COLUMN5 ");
        sql.append(",A.A_KEIHODT_SBT AS COLUMN6 ");
        sql.append(",A.A_KEIHO_SIBT_CD AS COLUMN7 ");
        sql.append(",A.A_TAIOUBUNRUI_CD AS COLUMN8 ");
        sql.append(",NVL(A.A_TAIOUBUNRUI_NM, '－') AS COLUMN9 ");
        sql.append(",NVL(E.A_CODE_PROP1, '？？？？') AS COLUMN10 ");
        sql.append(",C.A_KEISOKUTANSISBT_CD AS COLUMN11 ");
        //CWK2-0057PT3 修正開始
//        sql.append(",DECODE(c.A_KYOKUSEI, '" + KyokuseiConstants.MINUS
//                        + "', '-' , '') AS COLUMN12 ");
        sql.append(",DECODE(C.A_KYOKUSEI, '-', '-', '') AS COLUMN12 ");
        //CWK2-0057PT3 修正終了
        sql.append(",NVL(F.A_CODE_PROP1, '？？？？') AS COLUMN13 ");
        sql.append(",NVL(D.A_SETTEISBT_NM, '？？？？') AS COLUMN14 ");
        sql.append(",C.A_KEISOKU AS COLUMN15 ");
        sql.append(",C.A_SIKI_VALUE AS COLUMN16 ");
        sql.append(",C.A_KEISOKUTANI_CD AS COLUMN17 ");
        sql.append(",C.A_KEISOKUTANI_NM AS COLUMN18 ");
        sql.append(",C.A_KEISOKU_ERR_CD AS COLUMN19 ");
        sql.append(",NVL(G.A_CODE_PROP1, '？？？？？') AS COLUMN20 ");
        //v2_2-28 追加開始
        sql.append(",C.A_SETTEI_JYOTAISBT_CD AS COLUMN21 ");
        sql.append(",NVL(H.A_CODE_PROP1, '？？？') AS COLUMN22 ");
        //v2_2-28 追加終了
        
        sql.append("FROM ");
        sql.append(" E_KEIHO A ");
        sql.append(",E_KIKEISOKUR C ");
        sql.append(",E_SETTEI_SBT D ");
        sql.append(",E_MULTIPURP_CODE E ");
        sql.append(",E_MULTIPURP_CODE F ");
        sql.append(",E_MULTIPURP_CODE G ");
        //v2_2-28 追加行
        sql.append(",E_MULTIPURP_CODE H ");

        sql.append("WHERE ");
        sql.append("     A.A_SOTI_ID = ? ");
        sql.append(" AND A.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.MEAS_THRESHOLD);
        sql.append(" AND A.A_KEIHOUSBT_CD != " + KeihouSbtCdConstants.RE_TESTING);
        sql.append(" AND NOT (A.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE);
        sql.append("          AND A.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT
                        + " )");
        sql.append(" AND A.A_TIDENMSKC_FLG != " + TidenMskPosFlgConstants.BEFORE_JUDGE);
        sql.append(" AND A.A_HOUDEN_FLG != " + HoudenFlgConstants.BEFORE_JUDGE);
        sql.append(" AND C.A_KEISOKU_GID = A.A_KEISOKU_GID ");
        sql.append(" AND D.A_SETTEISBT_CD (+) = C.A_SETTEISBT_CD ");
        //v2_2-15,28 変更行
        //sql.append(" AND E.A_MULTCODE_ID (+) = " + MultipurpCodeManager.COMMON_ALARM);
        sql.append(" AND E.A_MULTCODE_ID (+) = '" + MultipurpCodeManager.COMMON_ALARM + "'");
        sql.append(" AND E.A_CODE_PROP (+) = A.A_KYOYU_FLG ");
        sql.append(" AND E.A_YUKO_FROM_DT (+) <= SYSDATE ");
        sql.append(" AND E.A_YUKO_END_DT (+) > SYSDATE ");
        //v2_2-15,28 変更行
        //sql.append(" AND F.A_MULTCODE_ID (+) = " + MultipurpCodeManager.DETECT_VALUE);
        sql.append(" AND F.A_MULTCODE_ID (+) = '" + MultipurpCodeManager.DETECT_VALUE + "'");
        sql.append(" AND F.A_CODE_PROP (+) = '" + GenDuringAlarmGetBO.DETECT_VALUE + "'");
        sql.append(" AND F.A_YUKO_FROM_DT (+) <= SYSDATE ");
        sql.append(" AND F.A_YUKO_END_DT (+) > SYSDATE ");
        //v2_2-15,28 変更行
        //sql.append(" AND G.A_MULTCODE_ID (+) = " + MultipurpCodeManager.MEAS_VALUE_ERROR);
        sql.append(" AND G.A_MULTCODE_ID (+) = '" + MultipurpCodeManager.MEAS_VALUE_ERROR + "'");
        sql.append(" AND G.A_CODE_PROP (+) = C.A_KEISOKU_ERR_CD ");
        sql.append(" AND G.A_YUKO_FROM_DT (+) <= SYSDATE ");
        sql.append(" AND G.A_YUKO_END_DT (+) > SYSDATE ");
        //v2_2-28 追加開始
        sql.append(" AND H.A_MULTCODE_ID (+) = '" + MultipurpCodeManager.SETUP_VALUE_STAT + "'");
        sql.append(" AND H.A_CODE_PROP (+) = C.A_SETTEI_JYOTAISBT_CD ");
        sql.append(" AND H.A_YUKO_FROM_DT (+) <= SYSDATE ");
        sql.append(" AND H.A_YUKO_END_DT (+) > SYSDATE ");
        //v2_2-28 追加終了

        return sql.toString();
    }


    /**
     * <p>[概 要] SQLパターン2を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQLパターン2
     */
    private String sqlPattern2() {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        //v2_2-15,28 変更行
        //sql.append(HINT);
        sql.append(HINT_PATTERN2);
        //v2_2-15 変更行
        //sql.append(" TO_CHAR(a.A_KHATU_DT, 'YYYY/MM/DD HH24:MI') AS COLUMN1 ");
        sql.append(" TO_CHAR(A.A_KHATU_DT, 'YYYY/MM/DD HH24:MI:SS') AS COLUMN1 ");
        sql.append(",A.A_KEIHOU_CD AS COLUMN2 ");
        sql.append(",A.A_KEIHOU_NM AS COLUMN3 ");
        sql.append(",A.A_KEIHOUSBT_CD AS COLUMN4 ");
        sql.append(",A.A_KEIHOUSBT_NM AS COLUMN5 ");
        sql.append(",A.A_KEIHODT_SBT AS COLUMN6 ");
        sql.append(",A.A_KEIHO_SIBT_CD AS COLUMN7 ");
        sql.append(",A.A_TAIOUBUNRUI_CD AS COLUMN8 ");
        sql.append(",NVL(A.A_TAIOUBUNRUI_NM, '－') AS COLUMN9 ");
        sql.append(",NVL(F.A_CODE_PROP1, '？？？？') AS COLUMN10 ");
        sql.append(",NULL AS COLUMN11 ");
        sql.append(",NULL AS COLUMN12 ");
        sql.append(",NVL(D.A_SETTEISBT_NM, '？？？？') AS COLUMN13 ");
        sql.append(",NVL(E.A_SETTEISBT_NM, '？？？？') AS COLUMN14 ");
        sql.append(",C.A_TM1_VALUE AS COLUMN15 ");
        sql.append(",C.A_TM2_VALUE AS COLUMN16 ");
        sql.append(",NULL AS COLUMN17 ");
        sql.append(",'H' AS COLUMN18 ");
        sql.append(",NULL AS COLUMN19 ");
        sql.append(",NULL AS COLUMN20 ");
        //v2_2-28 追加開始
        sql.append(",NULL AS COLUMN21 ");
        sql.append(",NULL AS COLUMN22 ");
        //v2_2-28 追加終了

        sql.append("FROM ");
        sql.append(" E_KEIHO A ");
        sql.append(",E_TIME_SIKI C ");
        sql.append(",E_SETTEI_SBT D ");
        sql.append(",E_SETTEI_SBT E ");
        sql.append(",E_MULTIPURP_CODE F ");

        sql.append("WHERE ");
        sql.append("     A.A_SOTI_ID = ? ");
        sql.append(" AND A.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.TIME_THRESHOLD);
        sql.append(" AND A.A_KEIHOUSBT_CD != " + KeihouSbtCdConstants.RE_TESTING);
        sql.append(" AND NOT (A.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE);
        sql.append("          AND A.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT
                        + " )");
        sql.append(" AND A.A_TIDENMSKC_FLG != " + TidenMskPosFlgConstants.BEFORE_JUDGE);
        sql.append(" AND A.A_HOUDEN_FLG != " + HoudenFlgConstants.BEFORE_JUDGE);
        sql.append(" AND C.A_KEIHO_ID = A.A_KEIHO_ID ");
        sql.append(" AND D.A_SETTEISBT_CD (+) = C.A_SETTEISBT_CD1 ");
        sql.append(" AND E.A_SETTEISBT_CD (+) = C.A_SETTEISBT_CD2 ");
        //v2_2-15,28 変更行
        //sql.append(" AND F.A_MULTCODE_ID (+) = " + MultipurpCodeManager.COMMON_ALARM);
        sql.append(" AND F.A_MULTCODE_ID (+) = '" + MultipurpCodeManager.COMMON_ALARM + "'");
        sql.append(" AND F.A_CODE_PROP (+) = A.A_KYOYU_FLG ");
        sql.append(" AND F.A_YUKO_FROM_DT (+) <= SYSDATE ");
        sql.append(" AND F.A_YUKO_END_DT (+) > SYSDATE ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQLパターン3を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQLパターン3
     */
    private String sqlPattern3() {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        //v2_2-15,28 変更行
        //sql.append(HINT);
        sql.append(HINT_PATTERN3);
        //v2_2-15 変更行
        //sql.append(" TO_CHAR(a.A_KHATU_DT, 'YYYY/MM/DD HH24:MI') AS COLUMN1 ");
        sql.append(" TO_CHAR(A.A_KHATU_DT, 'YYYY/MM/DD HH24:MI:SS') AS COLUMN1 ");
        sql.append(",A.A_KEIHOU_CD AS COLUMN2 ");
        sql.append(",A.A_KEIHOU_NM AS COLUMN3 ");
        sql.append(",A.A_KEIHOUSBT_CD AS COLUMN4 ");
        sql.append(",A.A_KEIHOUSBT_NM AS COLUMN5 ");
        sql.append(",A.A_KEIHODT_SBT AS COLUMN6 ");
        sql.append(",A.A_KEIHO_SIBT_CD AS COLUMN7 ");
        sql.append(",A.A_TAIOUBUNRUI_CD AS COLUMN8 ");
        sql.append(",NVL(A.A_TAIOUBUNRUI_NM, '－') AS COLUMN9 ");
        sql.append(",NVL(C.A_CODE_PROP1, '？？？？') AS COLUMN10 ");
        sql.append(",NULL AS COLUMN11 ");
        sql.append(",NULL AS COLUMN12 ");
        sql.append(",NULL AS COLUMN13 ");
        sql.append(",NULL AS COLUMN14 ");
        sql.append(",NULL AS COLUMN15 ");
        sql.append(",NULL AS COLUMN16 ");
        sql.append(",NULL AS COLUMN17 ");
        sql.append(",NULL AS COLUMN18 ");
        sql.append(",NULL AS COLUMN19 ");
        sql.append(",NULL AS COLUMN20 ");
        //v2_2-28 追加開始
        sql.append(",NULL AS COLUMN21 ");
        sql.append(",NULL AS COLUMN22 ");
        //v2_2-28 追加終了

        sql.append("FROM ");
        sql.append(" E_KEIHO A");
        sql.append(",E_MULTIPURP_CODE C ");

        sql.append("WHERE ");
        sql.append("     A.A_SOTI_ID = ? ");
        sql.append(" AND A.A_KEIHO_SIBT_CD NOT IN ("
                        + KeihoSibtCdConstants.MEAS_THRESHOLD + ","
                        + KeihoSibtCdConstants.TIME_THRESHOLD + " )");
        sql.append(" AND A.A_KEIHOUSBT_CD != " + KeihouSbtCdConstants.RE_TESTING);
        sql.append(" AND NOT (A.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE);
        sql.append("          AND A.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT
                        + " )");
        sql.append(" AND A.A_TIDENMSKC_FLG != " + TidenMskPosFlgConstants.BEFORE_JUDGE);
        sql.append(" AND A.A_HOUDEN_FLG != " + HoudenFlgConstants.BEFORE_JUDGE);
        //v2_2-15,28 変更行
        //sql.append(" AND C.A_MULTCODE_ID (+) = " + MultipurpCodeManager.COMMON_ALARM);
        sql.append(" AND C.A_MULTCODE_ID (+) = '" + MultipurpCodeManager.COMMON_ALARM + "'");
        sql.append(" AND C.A_CODE_PROP (+) = A.A_KYOYU_FLG ");
        sql.append(" AND C.A_YUKO_FROM_DT (+) <= SYSDATE ");
        sql.append(" AND C.A_YUKO_END_DT (+) > SYSDATE ");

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

        GenDuringAlarmGetBO paramBO = (GenDuringAlarmGetBO) bo;

        int index = 0;
        ps.setString(++index, paramBO.getSotiId());
        ps.setString(++index, paramBO.getSotiId());
        ps.setString(++index, paramBO.getSotiId());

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
            while (rs.next()) {
                // 発生中警報情報
                GenDuringAlarmInfo rec = new GenDuringAlarmInfo();
                rec.setKhatuDt(rs.getString("COLUMN1"));
                rec.setKeihouCd(rs.getBigDecimal("COLUMN2").intValue());
                rec.setKeihouNm(rs.getString("COLUMN3"));
                rec.setKeihousbtCd(rs.getBigDecimal("COLUMN4").intValue());
                rec.setKeihousbtNm(rs.getString("COLUMN5"));
                rec.setKeihodtSbt(rs.getBigDecimal("COLUMN6").intValue());
                rec.setKeihoSibtCd(rs.getBigDecimal("COLUMN7").intValue());
                rec.setTaioubunruiCd(rsWrap.getIntNull("COLUMN8"));
                rec.setTaioubunruiNm(rs.getString("COLUMN9"));
                rec.setCommonFlgNm(rs.getString("COLUMN10"));
                rec.setKeisokutansisbtCd(rsWrap.getIntNull("COLUMN11"));
                rec.setKyokusei(rs.getString("COLUMN12"));
                rec.setSetteisbtNm1(rs.getString("COLUMN13"));
                rec.setSetteisbtNm2(rs.getString("COLUMN14"));
                rec.setSetteiVal1(rs.getBigDecimal("COLUMN15"));
                rec.setSetteiVal2(rs.getBigDecimal("COLUMN16"));
                rec.setKeisokutaniCd(rsWrap.getIntNull("COLUMN17"));
                rec.setKeisokutaniNm(rs.getString("COLUMN18"));
                rec.setKeisokuErrCd(rsWrap.getIntNull("COLUMN19"));
                rec.setKeisokuErrNm(rs.getString("COLUMN20"));
                //v2_2-28 追加開始
                rec.setSetteiJyotaiSbtCd(rsWrap.getIntNull("COLUMN21"));
                rec.setSetteiJyotaiSbtNm(rs.getString("COLUMN22"));
                //v2_2-28 追加終了
                
                list.add(rec);
            }
        }
        return list;
    }

}

/*
 * $Log: GenDuringAlarmGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
