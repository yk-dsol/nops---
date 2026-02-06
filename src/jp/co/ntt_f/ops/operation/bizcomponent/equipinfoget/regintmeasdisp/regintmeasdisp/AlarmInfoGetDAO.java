package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0089MA 追加開始
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
//CWK2-0089MA 追加終了
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IAlarmInfoGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 警報情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/01/30 CWK2-0022 SI3 対応。</p>
 * <p>[履 歴] 2006/08/04 CWK2-0089MA 対応。</p>
 * <p>[履 歴] 2007/01/22 v2_2-15,28 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/08/04 伊藤正顕 CWK2-0089MA 故障改修
 * @author 2007/01/22 重井 真 v2_2-15,28 変更
 */
public class AlarmInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報情報取得";

    /**
     * ヒント句1です。
     */
    //v2_2-28 変更開始
    //private static final String HINT1 = DBUtil.createSelHint
    //    ("USE_NL(K KKR SS C1 C2) INDEX(C1 E_MULTIPURP_CODE_N1) INDEX(C2 E_MULTIPURP_CODE_N1)"
    //    + " INDEX(SS E_SETTEI_SBT_P) INDEX(KKR E_KIKEISOKUR_N1) INDEX(K E_KEIHO_N5)", "AlarmInfoGetDAO");
    private static final String HINT1 = DBUtil.createSelHint(
        "USE_NL(K KKR SS C1 C2 C3) "
        + "INDEX(C1 E_MULTIPURP_CODE_N1) "
        + "INDEX(C2 E_MULTIPURP_CODE_N1) "
        + "INDEX(C3 E_MULTIPURP_CODE_N1) "
        + "INDEX(SS E_SETTEI_SBT_P) "
        + "INDEX(KKR E_KIKEISOKUR_N1) "
        + "INDEX(K E_KEIHO_N5)"
        , "AlarmInfoGetDAO");
    //v2_2-28 変更終了

    /**
     * ヒント句2です。
     */
    private static final String HINT2 = DBUtil.createSelHint
        ("USE_NL(K TS S1 S2 C1) INDEX(K E_KEIHO_N5) INDEX(S1 E_SETTEI_SBT_P)"
        + " INDEX(S2 E_SETTEI_SBT_P) INDEX(TS E_TIME_SIKI_P) INDEX(C1 E_MULTIPURP_CODE_N1)", "AlarmInfoGetDAO");

    /**
     * ヒント句3です。
     */
    private static final String HINT3 = DBUtil.createSelHint
        ("USE_NL(K C1) INDEX(K E_KEIHO_N5) INDEX(C1 E_MULTIPURP_CODE_N1)", "AlarmInfoGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
                = MessageHandlerUtil.getMessageHandlingHelper(AlarmInfoGetDAO.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public AlarmInfoGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // 警報情報取得実行パラメータ
        IAlarmInfoGetBO paramBO = (IAlarmInfoGetBO) bo;

        StringBuffer sql = new StringBuffer();

        // 【パターン 1】計測しきい値警報
        createPattern1(paramBO, sql);
        //v2_2-15 変更行
        //sql.append(" UNION ");
        sql.append(" UNION ALL ");

        // 【パターン 2】時間しきい値警報
        createPattern2(paramBO, sql);
        //v2_2-15 変更行
        //sql.append(" UNION ");
        sql.append(" UNION ALL ");

        // 【パターン 3】しきい値以外の警報
        createPattern3(paramBO, sql);

        sql.append(" ORDER BY SOTI_ID, KEIHOUSBT_CD, KHATU_DT DESC, KEIHOU_CD");

        return sql.toString();
    }

    /**
     * <p>[概 要] 【パターン 1】計測しきい値警報のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern1(IAlarmInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT1);
        sql.append(" K.A_SOTI_ID SOTI_ID");
        sql.append(", K.A_KEIHO_ID KEIHO_ID");
        //v2_2-15 変更行
        //sql.append(", TRUNC(K.A_KHATU_DT, 'MI') KHATU_DT");
        sql.append(", K.A_KHATU_DT KHATU_DT");
        sql.append(", K.A_KEIHOU_CD KEIHOU_CD");
        sql.append(", K.A_KEIHOU_NM KEIHOU_NM");
        sql.append(", K.A_KEIHOUSBT_CD KEIHOUSBT_CD");
        sql.append(", K.A_KEIHOUSBT_NM KEIHOUSBT_NM");
        sql.append(", K.A_KEIHODT_SBT KEIHODT_SBT");
        sql.append(", K.A_KEIHO_SIBT_CD KEIHO_SIBT_CD");
        //CWK2-0089MA 修正開始
//        sql.append(", K.A_TAIOUBUNRUI_CD TAIOUBUNRUI_CD");
//        sql.append(", CASE ");
//        sql.append(" WHEN K.A_TAIOUBUNRUI_NM IS NULL AND K.A_TAIOUBUNRUI_CD IS NOT NULL THEN '？？？？？？？？？？？？？？？'");
//        sql.append(" WHEN K.A_TAIOUBUNRUI_NM IS NULL AND K.A_TAIOUBUNRUI_CD IS NULL THEN '－'");
//        sql.append(" ELSE K.A_TAIOUBUNRUI_NM END TAIOUBUNRUI_NM");
        if (paramBO.isCustomerUser()) {
            //v2_2-15 変更開始
            //sql.append(", null TAIOUBUNRUI_CD");
            //sql.append(", null TAIOUBUNRUI_NM");
            sql.append(", NULL TAIOUBUNRUI_CD");
            sql.append(", NULL TAIOUBUNRUI_NM");
            //v2_2-15 変更終了
        } else {
            sql.append(", K.A_TAIOUBUNRUI_CD TAIOUBUNRUI_CD");
            sql.append(", CASE ");
            sql.append(" WHEN K.A_TAIOUBUNRUI_NM IS NULL AND K.A_TAIOUBUNRUI_CD IS NOT NULL THEN '？？？？？？？？？？？？？？？'");
            sql.append(" WHEN K.A_TAIOUBUNRUI_NM IS NULL AND K.A_TAIOUBUNRUI_CD IS NULL THEN '－'");
            sql.append(" ELSE K.A_TAIOUBUNRUI_NM END TAIOUBUNRUI_NM");
        }
        //CWK2-0089MA 修正終了
        sql.append(", K.A_KYOYU_FLG KYOYU_FLG");
        sql.append(", NVL(C1.A_CODE_PROP1, '？？？？') FLG_NM");
        sql.append(", KKR.A_KEISOKUTANSISBT_CD KEISOKUTANSISBT_CD");
        sql.append(", KKR.A_KYOKUSEI KYOKUSEI");
        //v2_2-15 変更行
        //sql.append(", null KEN_VAL_NM");
        sql.append(", NULL KEN_VAL_NM");
        sql.append(", NVL(SS.A_SETTEISBT_NM, '？？？？') SET_VAL_NM");
        sql.append(", KKR.A_KEISOKU KEN_VAL");
        sql.append(", KKR.A_SIKI_VALUE SET_VAL");
        sql.append(", KKR.A_KEISOKUTANI_CD KEISOKUTANI_CD");
        sql.append(", KKR.A_KEISOKUTANI_NM KEISOKUTANI_NM");
        sql.append(", KKR.A_KEISOKU_ERR_CD KEISOKU_ERR_CD");
        sql.append(", NVL(C2.A_CODE_PROP1, '？？？？？') KEISOKU_ERR_NM");
        //v2_2-28 追加開始
        sql.append(", KKR.A_SETTEI_JYOTAISBT_CD SETTEI_JYOTAISBT_CD");
        sql.append(", NVL(C3.A_CODE_PROP1, '？？？') SETTEI_JYOTAISBT_NM");
        //v2_2-28 追加終了
        sql.append(" FROM");
        sql.append(" E_KEIHO K");
        sql.append(", E_KIKEISOKUR KKR");
        sql.append(", E_SETTEI_SBT SS");
        sql.append(", E_MULTIPURP_CODE C1");
        sql.append(", E_MULTIPURP_CODE C2");
        //v2_2-28 追加行
        sql.append(", E_MULTIPURP_CODE C3");
        sql.append(" WHERE");
        sql.append(" K.A_BILL_ID = ?");
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            sql.append(" AND K.A_SOTI_ID IN (");
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append(")");
        }


        sql.append(" AND K.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.MEAS_THRESHOLD);
        sql.append(" AND K.A_KEIHOUSBT_CD != " + KeihouSbtCdConstants.RE_TESTING);
        sql.append(" AND NOT (K.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE);
        sql.append(" AND K.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT + ")");
        sql.append(" AND K.A_TIDENMSKC_FLG != " + TidenMskcFlgConstants.BEFORE_JUDGE);
        sql.append(" AND K.A_HOUDEN_FLG != " + HoudenFlgConstants.BEFORE_JUDGE);
        sql.append(" AND KKR.A_KEISOKU_GID = K.A_KEISOKU_GID");
        sql.append(" AND SS.A_SETTEISBT_CD(+) = KKR.A_SETTEISBT_CD");
        sql.append(" AND C1.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.COMMON_ALARM + "'");
        sql.append(" AND C1.A_CODE_PROP(+) = K.A_KYOYU_FLG");
        sql.append(" AND C1.A_YUKO_FROM_DT(+) <= SYSDATE");
        sql.append(" AND C1.A_YUKO_END_DT(+) > SYSDATE");
        sql.append(" AND C2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.MEAS_VALUE_ERROR + "'");
        sql.append(" AND C2.A_CODE_PROP(+) = KKR.A_KEISOKU_ERR_CD");
        sql.append(" AND C2.A_YUKO_FROM_DT(+) <= SYSDATE");
        sql.append(" AND C2.A_YUKO_END_DT(+) > SYSDATE");
        //v2_2-28 追加開始
        sql.append(" AND C3.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.SETUP_VALUE_STAT + "'");
        sql.append(" AND C3.A_CODE_PROP(+) = KKR.A_SETTEI_JYOTAISBT_CD");
        sql.append(" AND C3.A_YUKO_FROM_DT(+) <= SYSDATE");
        sql.append(" AND C3.A_YUKO_END_DT(+) > SYSDATE");
        //v2_2-28 追加終了
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND");
            sql.append(" ((");
            sql.append(" EXISTS");
            sql.append("(");
            sql.append(" SELECT 1");
            sql.append(" FROM E_KANSI_KEIHOSBT KKS");
            sql.append(" WHERE");
            sql.append(" KKS.A_TERM_ID = ?");
            sql.append(" AND KKS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER);
            sql.append(" AND KKS.A_KEIHOUSBT_CD = K.A_KEIHOUSBT_CD");
            sql.append("))");
            sql.append(" OR");
            sql.append("(");
            sql.append(" EXISTS");
            sql.append("(");
            sql.append(" SELECT 1");
            sql.append(" FROM E_KANSI_TIKISBT KTS");
            sql.append(" WHERE");
            sql.append(" KTS.A_TERM_ID = ?");
            sql.append(" AND KTS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER);
            sql.append(" AND KTS.A_TIKITANSISBT_CD = K.A_TIKITANSISBT_CD");
            sql.append(")))");
        }

    }

    /**
     * <p>[概 要] 【パターン 2】時間しきい値警報のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern2(IAlarmInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT2);
        sql.append(" K.A_SOTI_ID SOTI_ID");
        sql.append(", K.A_KEIHO_ID KEIHO_ID");
        //v2_2-15 変更行
        //sql.append(", TRUNC(K.A_KHATU_DT, 'MI') KHATU_DT");
        sql.append(", K.A_KHATU_DT KHATU_DT");
        sql.append(", K.A_KEIHOU_CD KEIHOU_CD");
        sql.append(", K.A_KEIHOU_NM KEIHOU_NM");
        sql.append(", K.A_KEIHOUSBT_CD KEIHOUSBT_CD");
        sql.append(", K.A_KEIHOUSBT_NM KEIHOUSBT_NM");
        sql.append(", K.A_KEIHODT_SBT KEIHODT_SBT");
        sql.append(", K.A_KEIHO_SIBT_CD KEIHO_SIBT_CD");
        //CWK2-0089MA 修正開始
//        sql.append(", K.A_TAIOUBUNRUI_CD TAIOUBUNRUI_CD");
//        sql.append(", CASE ");
//        sql.append(" WHEN K.A_TAIOUBUNRUI_NM IS NULL AND K.A_TAIOUBUNRUI_CD IS NOT NULL THEN '？？？？？？？？？？？？？？？'");
//        sql.append(" WHEN K.A_TAIOUBUNRUI_NM IS NULL AND K.A_TAIOUBUNRUI_CD IS NULL THEN '－'");
//        sql.append(" ELSE K.A_TAIOUBUNRUI_NM END TAIOUBUNRUI_NM");
        if (paramBO.isCustomerUser()) {
            //v2_2-15 変更開始
            //sql.append(", null TAIOUBUNRUI_CD");
            //sql.append(", null TAIOUBUNRUI_NM");
            sql.append(", NULL TAIOUBUNRUI_CD");
            sql.append(", NULL TAIOUBUNRUI_NM");
            //v2_2-15 変更終了
        } else {
            sql.append(", K.A_TAIOUBUNRUI_CD TAIOUBUNRUI_CD");
            sql.append(", CASE ");
            sql.append(" WHEN K.A_TAIOUBUNRUI_NM IS NULL AND K.A_TAIOUBUNRUI_CD IS NOT NULL THEN '？？？？？？？？？？？？？？？'");
            sql.append(" WHEN K.A_TAIOUBUNRUI_NM IS NULL AND K.A_TAIOUBUNRUI_CD IS NULL THEN '－'");
            sql.append(" ELSE K.A_TAIOUBUNRUI_NM END TAIOUBUNRUI_NM");
        }
        //CWK2-0089MA 修正終了
        sql.append(", K.A_KYOYU_FLG KYOYU_FLG");
        sql.append(", NVL(C1.A_CODE_PROP1, '？？？？') FLG_NM");
        //v2_2-15 変更開始
        //sql.append(", null KEISOKUTANSISBT_CD");
        //sql.append(", null KYOKUSEI");
        sql.append(", NULL KEISOKUTANSISBT_CD");
        sql.append(", NULL KYOKUSEI");
        //v2_2-15 変更終了
        sql.append(", NVL(S1.A_SETTEISBT_NM, '？？？？') KEN_VAL_NM");
        sql.append(", NVL(S2.A_SETTEISBT_NM, '？？？？') SET_VAL_NM");
        sql.append(", TS.A_TM1_VALUE KEN_VAL");
        sql.append(", TS.A_TM2_VALUE SET_VAL");
        //v2_2-15 変更行
        //sql.append(", null KEISOKUTANI_CD");
        sql.append(", NULL KEISOKUTANI_CD");
        sql.append(", 'H' KEISOKUTANI_NM");
        //v2_2-15 変更開始
        //sql.append(", null KEISOKU_ERR_CD");
        //sql.append(", null KEISOKU_ERR_NM");
        sql.append(", NULL KEISOKU_ERR_CD");
        sql.append(", NULL KEISOKU_ERR_NM");
        //v2_2-15 変更終了
        //v2_2-28 追加開始
        sql.append(", NULL SETTEI_JYOTAISBT_CD");
        sql.append(", NULL SETTEI_JYOTAISBT_NM");
        //v2_2-28 追加終了
        sql.append(" FROM");
        sql.append(" E_KEIHO K");
        sql.append(", E_TIME_SIKI TS");
        sql.append(", E_SETTEI_SBT S1");
        sql.append(", E_SETTEI_SBT S2");
        sql.append(", E_MULTIPURP_CODE C1");
        sql.append(" WHERE");
        sql.append(" K.A_BILL_ID = ?");
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            sql.append(" AND K.A_SOTI_ID IN (");
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append(")");
        }
        sql.append(" AND K.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.TIME_THRESHOLD);
        sql.append(" AND K.A_KEIHOUSBT_CD != " + KeihouSbtCdConstants.RE_TESTING);
        sql.append(" AND NOT (K.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE);
        sql.append(" AND K.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT + ")");
        sql.append(" AND K.A_TIDENMSKC_FLG != " + TidenMskcFlgConstants.BEFORE_JUDGE);
        sql.append(" AND K.A_HOUDEN_FLG != " + HoudenFlgConstants.BEFORE_JUDGE);
        sql.append(" AND TS.A_KEIHO_ID = K.A_KEIHO_ID");
        sql.append(" AND S1.A_SETTEISBT_CD(+) = TS.A_SETTEISBT_CD1");
        sql.append(" AND S2.A_SETTEISBT_CD(+) = TS.A_SETTEISBT_CD2");
        sql.append(" AND C1.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.COMMON_ALARM + "'");
        sql.append(" AND C1.A_CODE_PROP(+) = K.A_KYOYU_FLG");
        sql.append(" AND C1.A_YUKO_FROM_DT(+) <= SYSDATE");
        sql.append(" AND C1.A_YUKO_END_DT(+) > SYSDATE");
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND");
            sql.append(" ((");
            sql.append(" EXISTS");
            sql.append("(");
            sql.append(" SELECT 1");
            sql.append(" FROM E_KANSI_KEIHOSBT KKS");
            sql.append(" WHERE");
            sql.append(" KKS.A_TERM_ID = ?");
            sql.append(" AND KKS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER);
            sql.append(" AND KKS.A_KEIHOUSBT_CD = K.A_KEIHOUSBT_CD");
            sql.append("))");
            sql.append(" OR");
            sql.append("(");
            sql.append(" EXISTS");
            sql.append("(");
            sql.append(" SELECT 1");
            sql.append(" FROM E_KANSI_TIKISBT KTS");
            sql.append(" WHERE");
            sql.append(" KTS.A_TERM_ID = ?");
            sql.append(" AND KTS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER);
            sql.append(" AND KTS.A_TIKITANSISBT_CD = K.A_TIKITANSISBT_CD");
            sql.append(")))");
        }

    }

    /**
     * <p>[概 要] 【パターン 3】しきい値以外の警報のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern3(IAlarmInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT3);
        sql.append(" K.A_SOTI_ID SOTI_ID");
        sql.append(", K.A_KEIHO_ID KEIHO_ID");
        //v2_2-15 変更行
        //sql.append(", TRUNC(K.A_KHATU_DT, 'MI') KHATU_DT");
        sql.append(", K.A_KHATU_DT KHATU_DT");
        sql.append(", K.A_KEIHOU_CD KEIHOU_CD");
        sql.append(", K.A_KEIHOU_NM KEIHOU_NM");
        sql.append(", K.A_KEIHOUSBT_CD KEIHOUSBT_CD");
        sql.append(", K.A_KEIHOUSBT_NM KEIHOUSBT_NM");
        sql.append(", K.A_KEIHODT_SBT KEIHODT_SBT");
        sql.append(", K.A_KEIHO_SIBT_CD KEIHO_SIBT_CD");
        //CWK2-0089MA 修正開始
//        sql.append(", K.A_TAIOUBUNRUI_CD TAIOUBUNRUI_CD");
//        sql.append(", CASE ");
//        sql.append(" WHEN K.A_TAIOUBUNRUI_NM IS NULL AND K.A_TAIOUBUNRUI_CD IS NOT NULL THEN '？？？？？？？？？？？？？？？'");
//        sql.append(" WHEN K.A_TAIOUBUNRUI_NM IS NULL AND K.A_TAIOUBUNRUI_CD IS NULL THEN '－'");
//        sql.append(" ELSE K.A_TAIOUBUNRUI_NM END TAIOUBUNRUI_NM");
        if (paramBO.isCustomerUser()) {
            //v2_2-15 変更開始
            //sql.append(", null TAIOUBUNRUI_CD");
            //sql.append(", null TAIOUBUNRUI_NM");
            sql.append(", NULL TAIOUBUNRUI_CD");
            sql.append(", NULL TAIOUBUNRUI_NM");
            //v2_2-15 変更終了
        } else {
            sql.append(", K.A_TAIOUBUNRUI_CD TAIOUBUNRUI_CD");
            sql.append(", CASE ");
            sql.append(" WHEN K.A_TAIOUBUNRUI_NM IS NULL AND K.A_TAIOUBUNRUI_CD IS NOT NULL THEN '？？？？？？？？？？？？？？？'");
            sql.append(" WHEN K.A_TAIOUBUNRUI_NM IS NULL AND K.A_TAIOUBUNRUI_CD IS NULL THEN '－'");
            sql.append(" ELSE K.A_TAIOUBUNRUI_NM END TAIOUBUNRUI_NM");
        }
        //CWK2-0089MA 修正終了
        sql.append(", K.A_KYOYU_FLG KYOYU_FLG");
        sql.append(", NVL(C1.A_CODE_PROP1, '？？？？') FLG_NM");
        //v2_2-15 変更開始
        //sql.append(", null KEISOKUTANSISBT_CD");
        //sql.append(", null KYOKUSEI");
        //sql.append(", null KEN_VAL_NM");
        //sql.append(", null SET_VAL_NM");
        //sql.append(", null KEN_VAL");
        //sql.append(", null SET_VAL");
        //sql.append(", null KEISOKUTANI_CD");
        //sql.append(", null KEISOKUTANI_NM");
        //sql.append(", null KEISOKU_ERR_CD");
        //sql.append(", null KEISOKU_ERR_NM");
        sql.append(", NULL KEISOKUTANSISBT_CD");
        sql.append(", NULL KYOKUSEI");
        sql.append(", NULL KEN_VAL_NM");
        sql.append(", NULL SET_VAL_NM");
        sql.append(", NULL KEN_VAL");
        sql.append(", NULL SET_VAL");
        sql.append(", NULL KEISOKUTANI_CD");
        sql.append(", NULL KEISOKUTANI_NM");
        sql.append(", NULL KEISOKU_ERR_CD");
        sql.append(", NULL KEISOKU_ERR_NM");
        //v2_2-15 変更終了
        //v2_2-28 追加開始
        sql.append(", NULL SETTEI_JYOTAISBT_CD");
        sql.append(", NULL SETTEI_JYOTAISBT_NM");
        //v2_2-28 追加終了
        sql.append(" FROM");
        sql.append(" E_KEIHO K");
        sql.append(", E_MULTIPURP_CODE C1");
        sql.append(" WHERE");
        sql.append(" K.A_BILL_ID = ?");
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            sql.append(" AND K.A_SOTI_ID IN (");
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append(")");
        }
        sql.append(" AND K.A_KEIHO_SIBT_CD NOT IN (" + KeihoSibtCdConstants.MEAS_THRESHOLD + ", "
                                                     + KeihoSibtCdConstants.TIME_THRESHOLD + ")");
        sql.append(" AND K.A_KEIHOUSBT_CD != " + KeihouSbtCdConstants.RE_TESTING);
        sql.append(" AND NOT (K.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE);
        sql.append(" AND K.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT + ")");
        sql.append(" AND K.A_TIDENMSKC_FLG != " + TidenMskcFlgConstants.BEFORE_JUDGE);
        sql.append(" AND K.A_HOUDEN_FLG != " + HoudenFlgConstants.BEFORE_JUDGE);
        sql.append(" AND C1.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.COMMON_ALARM + "'");
        sql.append(" AND C1.A_CODE_PROP(+) = K.A_KYOYU_FLG");
        sql.append(" AND C1.A_YUKO_FROM_DT(+) <= SYSDATE");
        sql.append(" AND C1.A_YUKO_END_DT(+) > SYSDATE");
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND");
            sql.append(" ((");
            sql.append(" EXISTS");
            sql.append("(");
            sql.append(" SELECT 1");
            sql.append(" FROM E_KANSI_KEIHOSBT KKS");
            sql.append(" WHERE");
            sql.append(" KKS.A_TERM_ID = ?");
            sql.append(" AND KKS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER);
            sql.append(" AND KKS.A_KEIHOUSBT_CD = K.A_KEIHOUSBT_CD");
            sql.append("))");
            sql.append(" OR");
            sql.append("(");
            sql.append(" EXISTS");
            sql.append("(");
            sql.append(" SELECT 1");
            sql.append(" FROM E_KANSI_TIKISBT KTS");
            sql.append(" WHERE");
            sql.append(" KTS.A_TERM_ID = ?");
            sql.append(" AND KTS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER);
            sql.append(" AND KTS.A_TIKITANSISBT_CD = K.A_TIKITANSISBT_CD");
            sql.append(")))");
        }

    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        IAlarmInfoGetBO paramBO = (IAlarmInfoGetBO) bo;

        int index = 1;

        // パターン 1
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                ps.setString(index++, paramBO.getDivId()[i]);
            }
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
        }

        // パターン 2
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                ps.setString(index++, paramBO.getDivId()[i]);
            }
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
        }

        // パターン 3
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                ps.setString(index++, paramBO.getDivId()[i]);
            }
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
        }

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 返す java.util.List の各エレメントは警報情報
     *            (AlarmInfoBO) のみ設定されています。</p>
     * <p>[備 考] SQLで直接、nullを指定している項目が存在するので、null許可項目かどうかは関係なく、
     *            プリミティブ型はすべてnullかどうかの判定をします。 </p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        ResultSetWrap rsw = new ResultSetWrap(rs);

        while (rsw.next()) {

            // 警報情報
            AlarmInfoGetRsltBO alarmInfoBO = new AlarmInfoGetRsltBO();
            // 装置ID
            alarmInfoBO.setSotiId(rsw.getString("SOTI_ID"));
            // 警報ID
            alarmInfoBO.setKeihoId(rsw.getLongNull("KEIHO_ID"));
            // 警報発生日時
            alarmInfoBO.setKhatuDt(rsw.getTimestamp("KHATU_DT"));
            // 警報内容CD
            alarmInfoBO.setKeihouCd(rsw.getIntNull("KEIHOU_CD"));
            // 警報内容名称
            alarmInfoBO.setKeihouNm(rsw.getString("KEIHOU_NM"));
            // 警報種別CD
            alarmInfoBO.setKeihousbtCd(rsw.getIntNull("KEIHOUSBT_CD"));
            // 警報種別名称
            alarmInfoBO.setKeihousbtNm(rsw.getString("KEIHOUSBT_NM"));
            // 警報日時識別
            alarmInfoBO.setKeihodtSbt(rsw.getIntNull("KEIHODT_SBT"));
            // 警報識別CD
            alarmInfoBO.setKeihoSibtCd(rsw.getIntNull("KEIHO_SIBT_CD"));
            // 対応分類CD
            alarmInfoBO.setTaioubunruiCd(rsw.getIntNull("TAIOUBUNRUI_CD"));
            // 対応分類名称
            //CWK2-0089MA 修正開始
            //alarmInfoBO.setTaioubunruiNm(rsw.getString("TAIOUBUNRUI_NM"));
            alarmInfoBO.setTaioubunruiNm(StringUtil.toEmptyString(rsw.getString("TAIOUBUNRUI_NM")));
            //CWK2-0089MA 修正終了
            // 共有フラグ
            alarmInfoBO.setKyoyuFlg(rsw.getIntNull("KYOYU_FLG"));
            // 共有フラグ名称
            alarmInfoBO.setKyoyuFlgNm(rsw.getString("FLG_NM"));
            // 計測端子種別CD
            alarmInfoBO.setKeisokutansisbtCd(rsw.getIntNull("KEISOKUTANSISBT_CD"));
            // 極性
            alarmInfoBO.setKyokusei(rsw.getString("KYOKUSEI"));
            // 検出値名称/設定値識別名称1
            alarmInfoBO.setSetteisbtNm1(rsw.getString("KEN_VAL_NM"));
            // 設定値識別名称/設定値識別名称2
            alarmInfoBO.setSetteisbtNm2(rsw.getString("SET_VAL_NM"));
            // 検出値/設定値1
            alarmInfoBO.setSetteisbt1(rsw.getBigDecimal("KEN_VAL"));
            // 設定値/設定値2
            alarmInfoBO.setSetteisbt2(rsw.getBigDecimal("SET_VAL"));
            // 計測単位CD
            alarmInfoBO.setKeisokutaniCd(rsw.getIntNull("KEISOKUTANI_CD"));
            // 計測単位名称
            alarmInfoBO.setKeisokutaniNm(rsw.getString("KEISOKUTANI_NM"));
            // 計測値エラーコード
            alarmInfoBO.setKeisokuErrCd(rsw.getIntNull("KEISOKU_ERR_CD"));
            // 計測値エラー名称
            alarmInfoBO.setKeisokuErrNm(rsw.getString("KEISOKU_ERR_NM"));
            //v2_2-28 追加開始
            // 設定値状態識別CD
            alarmInfoBO.setSetteiJyotaiSbtCd(rsw.getIntNull("SETTEI_JYOTAISBT_CD"));
            // 設定値状態識別名称
            alarmInfoBO.setSetteiJyotaiSbtNm(rsw.getString("SETTEI_JYOTAISBT_NM"));
            //v2_2-28 追加終了

            list.add(alarmInfoBO);
        }

        return list;
    }

}

/*
 * $Log: AlarmInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */