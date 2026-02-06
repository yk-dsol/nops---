package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.combolistget;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeihouNaiyoListBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 警報内容（ビル）一覧リスト取得DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/19 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/19 平山 剛士 初版
 * @author 2008/03/19 平山 剛士 CW32-0377SI修正
 */

public final class TaiouNoticeInfoWizListGetKeihouNaiyoBillDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizListGetKeihouNaiyoBillDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報内容（ビル）一覧リスト取得DAO";

    /**
     * ヒント句1です。
     */
    private static final String HINT_TMP1 =
        "LEADING(ES) USE_NL(EK EC EN)"
        + " INDEX(ES E_SOTI_N2)"
        + " INDEX(EK E_SISNKAI_N2)"
        + " INDEX(EC E_CHIKI_N2)"
        + " INDEX(EN E_KEIHOU_NAIYO_P)";

    /**
     * ヒント句2です。
     */
    private static final String HINT_TMP2 =
        "LEADING(ES) USE_NL(EK EC EN)"
        + " INDEX(ES E_SOTI_N2)"
        + " INDEX(EK E_SISNKAI_N2)"
        + " INDEX(EC E_CHIKI_N2)"
        + " INDEX(EN E_KEIHOU_NAIYO_P)";

    /**
     * ヒント句3です。
     */
    private static final String HINT_TMP3 =
        "LEADING(ES) USE_NL(EK EC EN)"
        + " INDEX(ES E_SOTI_N2)"
        + " INDEX(EK E_SISNKAI_N2)"
        + " INDEX(EC E_CHIKI_N2)"
        + " INDEX(EN E_KEIHOU_NAIYO_P)";

    /**
     * ヒント句4です。
     */
    private static final String HINT_TMP4 =
        "LEADING(ES) USE_NL(EK EE EN)"
        + " INDEX(ES E_SOTI_N2)"
        + " INDEX(EK E_SISNKAI_N2)"
        + " INDEX(EE E_KEISOKU_N3)"
        + " INDEX(EN E_KEISOKUNAIYO_P)";

    /**
     * ヒント句5です。
     */
    private static final String HINT_TMP5 =
        "LEADING(ES) USE_NL(EK EE EN)"
        + " INDEX(ES E_SOTI_N2)"
        + " INDEX(EK E_SISNKAI_N2)"
        + " INDEX(EE E_KEISOKU_N3)"
        + " INDEX(EN E_KEISOKUNAIYO_P)";

    /**
     * ヒント句6です。
     */
    private static final String HINT_TMP6 =
        "LEADING(ES) USE_NL(EK EM EN)"
        + " INDEX(ES E_SOTI_N2)"
        + " INDEX(EK E_SISNKAI_N2)"
        + " INDEX(EM E_MACRO_KEIHO_N1)"
        + " INDEX(EN E_KEIHOU_NAIYO_P)";

    /**
     * ヒント句1の作成です。
     */
    private static final String HINT1
    = DBUtil.createSelHint(HINT_TMP1, "TaiouNoticeInfoWizListGetKeihouNaiyoBillDAO");
    /**
     * ヒント句2の作成です。
     */
    private static final String HINT2
    = DBUtil.createSelHint(HINT_TMP2, "TaiouNoticeInfoWizListGetKeihouNaiyoBillDAO");
    /**
     * ヒント句3の作成です。
     */
    private static final String HINT3
    = DBUtil.createSelHint(HINT_TMP3, "TaiouNoticeInfoWizListGetKeihouNaiyoBillDAO");
    /**
     * ヒント句4の作成です。
     */
    private static final String HINT4
    = DBUtil.createSelHint(HINT_TMP4, "TaiouNoticeInfoWizListGetKeihouNaiyoBillDAO");
    /**
     * ヒント句5の作成です。
     */
    private static final String HINT5
    = DBUtil.createSelHint(HINT_TMP5, "TaiouNoticeInfoWizListGetKeihouNaiyoBillDAO");
    /**
     * ヒント句6の作成です。
     */
    private static final String HINT6
    = DBUtil.createSelHint(HINT_TMP6, "TaiouNoticeInfoWizListGetKeihouNaiyoBillDAO");


    /**
     * 地気変化通知警報を求めるSQL(警報種別指定有Ver)
     */
    private static final String SELECT_SQL1_1 =
                    "SELECT "
                    + HINT1
                    + " EC.A_KEIHOU_CD AS KEIHOU_CD ,"
                    + " TO_NUMBER(1) AS KEIHOU_SRT ,"
                    + " EC.A_KEIHOUSBT_CD AS KEIHOUSBT_CD ,"
                    + " EN.A_KEIHOU_NM AS KEIHOU_NM ,"
                    + " TO_NUMBER(1) AS KEIHO_SIBT_CD ,"
                    // CW32-0377 SI修正開始
                    // + " TO_NUMBER(0) AS KEIHO_SIST_CD"
                    + " TO_NUMBER(999) AS KEIHO_SIST_CD"
                    // CW32-0377 SI修正終了
                    + " FROM"
                    + " E_SOTI ES ,"
                    + " E_SISNKAI EK ,"
                    + " E_CHIKI EC ,"
                    + " E_KEIHOU_NAIYO EN"
                    + " WHERE"
                    + " ES.A_BILL_ID = ?"
                    + " AND ES.A_GENYOU_FLG = 1"
                    + " AND ES.A_SISNKAI_CD = EK.A_SISNKAI_CD"
                    + " AND EK.A_GENYOU_FLG = 1"
                    + " AND EK.A_GYK_FLG = 0"
                    + " AND EC.A_SOTI_ID = ES.A_SOTI_ID"
                    + " AND EC.A_KEIHOUSBT_CD = ?"
                    + " AND EC.A_KEIHOU_CD = EN.A_KEIHOU_CD";

    /**
     * 地気変化通知警報を求めるSQL(警報種別指定無Ver)
     */
    private static final String SELECT_SQL1_2 =
                    "SELECT "
                    + HINT1
                    + " EC.A_KEIHOU_CD AS KEIHOU_CD ,"
                    + " TO_NUMBER(1) AS KEIHOU_SRT ,"
                    + " TO_NUMBER(0) AS KEIHOUSBT_CD ,"
                    + " EN.A_KEIHOU_NM AS KEIHOU_NM ,"
                    + " TO_NUMBER(1) AS KEIHO_SIBT_CD ,"
                    // CW32-0377 SI修正開始
                    // + " TO_NUMBER(0) AS KEIHO_SIST_CD"
                    + " TO_NUMBER(999) AS KEIHO_SIST_CD"
                    // CW32-0377 SI修正終了
                    + " FROM"
                    + " E_SOTI ES ,"
                    + " E_SISNKAI EK ,"
                    + " E_CHIKI EC ,"
                    + " E_KEIHOU_NAIYO EN"
                    + " WHERE"
                    + " ES.A_BILL_ID = ?"
                    + " AND ES.A_GENYOU_FLG = 1"
                    + " AND ES.A_SISNKAI_CD = EK.A_SISNKAI_CD"
                    + " AND EK.A_GENYOU_FLG = 1"
                    + " AND EK.A_GYK_FLG = 0"
                    + " AND EC.A_SOTI_ID = ES.A_SOTI_ID"
                    + " AND EC.A_KEIHOUSBT_CD <= 6"
                    + " AND EC.A_KEIHOU_CD = EN.A_KEIHOU_CD";

    /**
     * 時間しきい値１警報を求めるSQL(警報種別指定有Ver)
     */
    private static final String SELECT_SQL2_1 =
                    "SELECT "
                    + HINT2
                    + " EC.A_KEIHOU_CD AS KEIHOU_CD ,"
                    + " TO_NUMBER(3) AS KEIHOU_SRT ,"
                    + " EC.A_TM1_KHSBT_CD AS KEIHOUSBT_CD ,"
                    + " EN.A_KEIHOU_NM || '　長時間１' AS KEIHOU_NM ,"
                    + " TO_NUMBER(3) AS KEIHO_SIBT_CD ,"
                    + " TO_NUMBER(5) AS KEIHO_SIST_CD"
                    + " FROM"
                    + " E_SOTI ES ,"
                    + " E_SISNKAI EK ,"
                    + " E_CHIKI EC ,"
                    + " E_KEIHOU_NAIYO EN"
                    + " WHERE"
                    + " ES.A_BILL_ID = ?"
                    + " AND ES.A_GENYOU_FLG = 1"
                    + " AND ES.A_SISNKAI_CD = EK.A_SISNKAI_CD"
                    + " AND EK.A_GENYOU_FLG = 1"
                    + " AND EK.A_GYK_FLG = 0"
                    + " AND EC.A_SOTI_ID = ES.A_SOTI_ID"
                    + " AND EC.A_TM1_FLG = 1"
                    + " AND EC.A_TM1_KHSBT_CD = ?"
                    + " AND EC.A_KEIHOU_CD = EN.A_KEIHOU_CD";

    /**
     * 時間しきい値１警報を求めるSQL(警報種別指定無Ver)
     */
    private static final String SELECT_SQL2_2 =
                    "SELECT "
                    + HINT2
                    + " EC.A_KEIHOU_CD AS KEIHOU_CD ,"
                    + " TO_NUMBER(3) AS KEIHOU_SRT ,"
                    + " TO_NUMBER(0) AS KEIHOUSBT_CD ,"
                    + " EN.A_KEIHOU_NM || '　長時間１' AS KEIHOU_NM ,"
                    + " TO_NUMBER(3) AS KEIHO_SIBT_CD ,"
                    + " TO_NUMBER(5) AS KEIHO_SIST_CD"
                    + " FROM"
                    + " E_SOTI ES ,"
                    + " E_SISNKAI EK ,"
                    + " E_CHIKI EC ,"
                    + " E_KEIHOU_NAIYO EN"
                    + " WHERE"
                    + " ES.A_BILL_ID = ?"
                    + " AND ES.A_GENYOU_FLG = 1"
                    + " AND ES.A_SISNKAI_CD = EK.A_SISNKAI_CD"
                    + " AND EK.A_GENYOU_FLG = 1"
                    + " AND EK.A_GYK_FLG = 0"
                    + " AND EC.A_SOTI_ID = ES.A_SOTI_ID"
                    + " AND EC.A_TM1_FLG = 1"
                    + " AND EC.A_TM1_KHSBT_CD <= 6"
                    + " AND EC.A_KEIHOU_CD = EN.A_KEIHOU_CD";

    /**
     * 時間しきい値２警報を求めるSQL(警報種別指定有Ver)
     */
    private static final String SELECT_SQL3_1 =
                    "SELECT "
                    + HINT3
                    + " EC.A_KEIHOU_CD AS KEIHOU_CD ,"
                    + " TO_NUMBER(4) AS KEIHOU_SRT ,"
                    + " EC.A_TM2_KHSBT_CD AS KEIHOUSBT_CD ,"
                    + " EN.A_KEIHOU_NM || '　長時間２' AS KEIHOU_NM ,"
                    + " TO_NUMBER(3) AS KEIHO_SIBT_CD ,"
                    + " TO_NUMBER(6) AS KEIHO_SIST_CD"
                    + " FROM"
                    + " E_SOTI ES ,"
                    + " E_SISNKAI EK ,"
                    + " E_CHIKI EC ,"
                    + " E_KEIHOU_NAIYO EN"
                    + " WHERE"
                    + " ES.A_BILL_ID = ?"
                    + " AND ES.A_GENYOU_FLG = 1"
                    + " AND ES.A_SISNKAI_CD = EK.A_SISNKAI_CD"
                    + " AND EK.A_GENYOU_FLG = 1"
                    + " AND EK.A_GYK_FLG = 0"
                    + " AND EC.A_SOTI_ID = ES.A_SOTI_ID"
                    + " AND EC.A_TM2_FLG = 1"
                    + " AND EC.A_TM2_KHSBT_CD = ?"
                    + " AND EC.A_KEIHOU_CD = EN.A_KEIHOU_CD";

    /**
     * 時間しきい値２警報を求めるSQL(警報種別指定無Ver)
     */
    private static final String SELECT_SQL3_2 =
                    "SELECT "
                    + HINT3
                    + " EC.A_KEIHOU_CD AS KEIHOU_CD ,"
                    + " TO_NUMBER(4) AS KEIHOU_SRT ,"
                    + " TO_NUMBER(0) AS KEIHOUSBT_CD ,"
                    + " EN.A_KEIHOU_NM || '　長時間２' AS KEIHOU_NM ,"
                    + " TO_NUMBER(3) AS KEIHO_SIBT_CD ,"
                    + " TO_NUMBER(6) AS KEIHO_SIST_CD"
                    + " FROM"
                    + " E_SOTI ES ,"
                    + " E_SISNKAI EK ,"
                    + " E_CHIKI EC ,"
                    + " E_KEIHOU_NAIYO EN"
                    + " WHERE"
                    + " ES.A_BILL_ID = ?"
                    + " AND ES.A_GENYOU_FLG = 1"
                    + " AND ES.A_SISNKAI_CD = EK.A_SISNKAI_CD"
                    + " AND EK.A_GENYOU_FLG = 1"
                    + " AND EK.A_GYK_FLG = 0"
                    + " AND EC.A_SOTI_ID = ES.A_SOTI_ID"
                    + " AND EC.A_TM2_FLG = 1"
                    + " AND EC.A_TM2_KHSBT_CD <= 6"
                    + " AND EC.A_KEIHOU_CD = EN.A_KEIHOU_CD";

    /**
     * 監視上限警報を求めるSQL(警報種別指定有Ver)
     */
    private static final String SELECT_SQL4_1 =
                    "SELECT "
                    + HINT4
                    + " EE.A_KEISOKU_CD AS KEIHOU_CD ,"
                    + " TO_NUMBER(5) AS KEIHOU_SRT ,"
                    + " EE.A_KN_UP_KHSBT_CD AS KEIHOUSBT_CD ,"
                    + " EN.A_KEISOKU_NM || '　上限' AS KEIHOU_NM ,"
                    + " TO_NUMBER(2) AS KEIHO_SIBT_CD ,"
                    + " TO_NUMBER(1) AS KEIHO_SIST_CD"
                    + " FROM"
                    + " E_SOTI ES ,"
                    + " E_SISNKAI EK ,"
                    + " E_KEISOKU EE ,"
                    + " E_KEISOKUNAIYO EN"
                    + " WHERE"
                    + " ES.A_BILL_ID = ?"
                    + " AND ES.A_GENYOU_FLG = 1"
                    + " AND ES.A_SISNKAI_CD = EK.A_SISNKAI_CD"
                    + " AND EK.A_GENYOU_FLG = 1"
                    + " AND EK.A_GYK_FLG = 0"
                    + " AND EE.A_SOTI_ID = ES.A_SOTI_ID"
                    + " AND EE.A_KN_UP_FLG = 1"
                    + " AND EE.A_KN_UP_KHSBT_CD = ?"
                    + " AND EE.A_KEISOKU_CD = EN.A_KEISOKU_CD";

    /**
     * 監視上限警報を求めるSQL(警報種別指定無Ver)
     */
    private static final String SELECT_SQL4_2 =
                    "SELECT "
                    + HINT4
                    + " EE.A_KEISOKU_CD AS KEIHOU_CD ,"
                    + " TO_NUMBER(5) AS KEIHOU_SRT ,"
                    + " TO_NUMBER(0) AS KEIHOUSBT_CD ,"
                    + " EN.A_KEISOKU_NM || '　上限' AS KEIHOU_NM ,"
                    + " TO_NUMBER(2) AS KEIHO_SIBT_CD ,"
                    + " TO_NUMBER(1) AS KEIHO_SIST_CD"
                    + " FROM"
                    + " E_SOTI ES ,"
                    + " E_SISNKAI EK ,"
                    + " E_KEISOKU EE ,"
                    + " E_KEISOKUNAIYO EN"
                    + " WHERE"
                    + " ES.A_BILL_ID = ?"
                    + " AND ES.A_GENYOU_FLG = 1"
                    + " AND ES.A_SISNKAI_CD = EK.A_SISNKAI_CD"
                    + " AND EK.A_GENYOU_FLG = 1"
                    + " AND EK.A_GYK_FLG = 0"
                    + " AND EE.A_SOTI_ID = ES.A_SOTI_ID"
                    + " AND EE.A_KN_UP_FLG = 1"
                    + " AND EE.A_KN_UP_KHSBT_CD <= 6"
                    + " AND EE.A_KEISOKU_CD = EN.A_KEISOKU_CD";

    /**
     * 監視下限警報を求めるSQL(警報種別指定有Ver)
     */
    private static final String SELECT_SQL5_1 =
                    "SELECT "
                    + HINT5
                    + " EE.A_KEISOKU_CD AS KEIHOU_CD ,"
                    + " TO_NUMBER(6) AS KEIHOU_SRT ,"
                    + " EE.A_KN_DN_KHSBT_CD AS KEIHOUSBT_CD ,"
                    + " EN.A_KEISOKU_NM || '　下限' AS KEIHOU_NM ,"
                    + " TO_NUMBER(2) AS KEIHO_SIBT_CD ,"
                    + " TO_NUMBER(2) AS KEIHO_SIST_CD"
                    + " FROM"
                    + " E_SOTI ES ,"
                    + " E_SISNKAI EK ,"
                    + " E_KEISOKU EE ,"
                    + " E_KEISOKUNAIYO EN"
                    + " WHERE"
                    + " ES.A_BILL_ID = ?"
                    + " AND ES.A_GENYOU_FLG = 1"
                    + " AND ES.A_SISNKAI_CD = EK.A_SISNKAI_CD"
                    + " AND EK.A_GENYOU_FLG = 1"
                    + " AND EK.A_GYK_FLG = 0"
                    + " AND EE.A_SOTI_ID = ES.A_SOTI_ID"
                    + " AND EE.A_KN_DN_FLG = 1"
                    + " AND EE.A_KN_DN_KHSBT_CD = ?"
                    + " AND EE.A_KEISOKU_CD = EN.A_KEISOKU_CD";

    /**
     * 監視下限警報を求めるSQL(警報種別指定無Ver)
     */
    private static final String SELECT_SQL5_2 =
                    "SELECT "
                    + HINT5
                    + " EE.A_KEISOKU_CD AS KEIHOU_CD ,"
                    + " TO_NUMBER(6) AS KEIHOU_SRT ,"
                    + " TO_NUMBER(0) AS KEIHOUSBT_CD ,"
                    + " EN.A_KEISOKU_NM || '　下限' AS KEIHOU_NM ,"
                    + " TO_NUMBER(2) AS KEIHO_SIBT_CD ,"
                    + " TO_NUMBER(2) AS KEIHO_SIST_CD"
                    + " FROM"
                    + " E_SOTI ES ,"
                    + " E_SISNKAI EK ,"
                    + " E_KEISOKU EE ,"
                    + " E_KEISOKUNAIYO EN"
                    + " WHERE"
                    + " ES.A_BILL_ID = ?"
                    + " AND ES.A_GENYOU_FLG = 1"
                    + " AND ES.A_SISNKAI_CD = EK.A_SISNKAI_CD"
                    + " AND EK.A_GENYOU_FLG = 1"
                    + " AND EK.A_GYK_FLG = 0"
                    + " AND EE.A_SOTI_ID = ES.A_SOTI_ID"
                    + " AND EE.A_KN_DN_FLG = 1"
                    + " AND EE.A_KN_DN_KHSBT_CD <= 6"
                    + " AND EE.A_KEISOKU_CD = EN.A_KEISOKU_CD";

    /**
     * マクロ警報を求めるSQL(警報種別指定有Ver)
     */
    private static final String SELECT_SQL6_1 =
                    "SELECT "
                    + HINT6
                    + " EM.A_KEIHOU_CD AS KEIHOU_CD ,"
                    + " TO_NUMBER(2) AS KEIHOU_SRT,"
                    + " EM.A_KEIHOUSBT_CD AS KEIHOUSBT_CD ,"
                    + " EN.A_KEIHOU_NM || '（マクロ）' AS KEIHOU_NM ,"
                    + " TO_NUMBER(4) AS KEIHO_SIBT_CD ,"
                    // CW32-0377 SI修正開始
                    // + " TO_NUMBER(0) AS KEIHO_SIST_CD"
                    + " TO_NUMBER(999) AS KEIHO_SIST_CD"
                    // CW32-0377 SI修正終了
                    + " FROM"
                    + " E_SOTI ES ,"
                    + " E_SISNKAI EK ,"
                    + " E_MACRO_KEIHO EM ,"
                    + " E_KEIHOU_NAIYO EN"
                    + " WHERE"
                    + " ES.A_BILL_ID = ?"
                    + " AND ES.A_GENYOU_FLG = 1"
                    + " AND ES.A_SISNKAI_CD = EK.A_SISNKAI_CD"
                    + " AND EK.A_GENYOU_FLG = 1"
                    + " AND EK.A_GYK_FLG = 0"
                    + " AND EM.A_SOTI_ID = ES.A_SOTI_ID"
                    + " AND EM.A_KEIHOUSBT_CD = ?"
                    + " AND  EM.A_KEIHOU_CD = EN.A_KEIHOU_CD";

    /**
     * マクロ警報を求めるSQL(警報種別指定無Ver)
     */
    private static final String SELECT_SQL6_2 =
                    "SELECT "
                    + HINT6
                    + " EM.A_KEIHOU_CD AS KEIHOU_CD ,"
                    + " TO_NUMBER(2) AS KEIHOU_SRT,"
                    + " TO_NUMBER(0) AS KEIHOUSBT_CD ,"
                    + " EN.A_KEIHOU_NM || '（マクロ）' AS KEIHOU_NM ,"
                    + " TO_NUMBER(4) AS KEIHO_SIBT_CD ,"
                    // CW32-0377 SI修正開始
                    // + " TO_NUMBER(0) AS KEIHO_SIST_CD"
                    + " TO_NUMBER(999) AS KEIHO_SIST_CD"
                    // CW32-0377 SI修正終了
                    + " FROM"
                    + " E_SOTI ES ,"
                    + " E_SISNKAI EK ,"
                    + " E_MACRO_KEIHO EM ,"
                    + " E_KEIHOU_NAIYO EN"
                    + " WHERE"
                    + " ES.A_BILL_ID = ?"
                    + " AND ES.A_GENYOU_FLG = 1"
                    + " AND ES.A_SISNKAI_CD = EK.A_SISNKAI_CD"
                    + " AND EK.A_GENYOU_FLG = 1"
                    + " AND EK.A_GYK_FLG = 0"
                    + " AND EM.A_SOTI_ID = ES.A_SOTI_ID"
                    + " AND EM.A_KEIHOUSBT_CD <= 6"
                    + " AND  EM.A_KEIHOU_CD = EN.A_KEIHOU_CD";

    /**
     * UNION(警報種別指定有Ver)
     */
    private static final String SELECT_SQL0_1 =
        SELECT_SQL1_1
        + " UNION "
        + SELECT_SQL2_1
        + " UNION "
        + SELECT_SQL3_1
        + " UNION "
        + SELECT_SQL4_1
        + " UNION "
        + SELECT_SQL5_1
        + " UNION "
        + SELECT_SQL6_1
        + " ORDER BY"
        + " KEIHOU_CD,"
        + " KEIHOU_SRT";
    /**
     * UNION(警報種別指定無Ver)
     */
    private static final String SELECT_SQL0_2 =
        SELECT_SQL1_2
        + " UNION "
        + SELECT_SQL2_2
        + " UNION "
        + SELECT_SQL3_2
        + " UNION "
        + SELECT_SQL4_2
        + " UNION "
        + SELECT_SQL5_2
        + " UNION "
        + SELECT_SQL6_2
        + " ORDER BY"
        + " KEIHOU_CD,"
        + " KEIHOU_SRT";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TaiouNoticeInfoWizListGetKeihouNaiyoBillDAO(String userId) {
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

        // リクエストBOを使用
        OpeFstActSptComComboListGetReqBO paramBO = (OpeFstActSptComComboListGetReqBO) bo;

        String sql = null;

        // 警報種別指定がある場合
        if (paramBO.getKeyEnData().getKeihousbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW
                && paramBO.getKeyEnData().getKeihousbtCdw() != NullValueConstants.INT_NULL) {
            sql = SELECT_SQL0_1;    // 最終連結用（UNION）
        } else {
            sql = SELECT_SQL0_2;    // 最終連結用（UNION）
        }
        return sql;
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

        // 警報種別指定がある場合
        if (paramBO.getKeyEnData().getKeihousbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW
                && paramBO.getKeyEnData().getKeihousbtCdw() != NullValueConstants.INT_NULL) {
            ps.setString(1, paramBO.getBillId());                       // 電文中のビルID
            ps.setInt(2, paramBO.getKeyEnData().getKeihousbtCdw());     // 警報種別CD
            ps.setString(3, paramBO.getBillId());                       // 電文中のビルID
            ps.setInt(4, paramBO.getKeyEnData().getKeihousbtCdw());     // 警報種別CD
            ps.setString(5, paramBO.getBillId());                       // 電文中のビルID
            ps.setInt(6, paramBO.getKeyEnData().getKeihousbtCdw());     // 警報種別CD
            ps.setString(7, paramBO.getBillId());                       // 電文中のビルID
            ps.setInt(8, paramBO.getKeyEnData().getKeihousbtCdw());     // 警報種別CD
            ps.setString(9, paramBO.getBillId());                       // 電文中のビルID
            ps.setInt(10, paramBO.getKeyEnData().getKeihousbtCdw());    // 警報種別CD
            ps.setString(11, paramBO.getBillId());                      // 電文中のビルID
            ps.setInt(12, paramBO.getKeyEnData().getKeihousbtCdw());    // 警報種別CD
        } else {
            ps.setString(1, paramBO.getBillId());                       // 電文中のビルID
            ps.setString(2, paramBO.getBillId());                       // 電文中のビルID
            ps.setString(3, paramBO.getBillId());                       // 電文中のビルID
            ps.setString(4, paramBO.getBillId());                       // 電文中のビルID
            ps.setString(5, paramBO.getBillId());                       // 電文中のビルID
            ps.setString(6, paramBO.getBillId());                       // 電文中のビルID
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

        // 返却用リストを定義
        List list = new ArrayList();

        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);
            // 取得数分、ループする
            while (rsWrap.next()) {
                // 警報内容コンボリストBO
                OpeFstActSptComKeihouNaiyoListBO row = new OpeFstActSptComKeihouNaiyoListBO();
                // 警報種別CD
                row.setKeihousbtCd(rsWrap.getInt("KEIHOUSBT_CD"));
                // 警報内容CD
                row.setKeihouCd(rsWrap.getInt("KEIHOU_CD"));
                // 警報内容名称
                String keihouNm = null;
                keihouNm = StringUtil.toEmptyString(rsWrap.getString("KEIHOU_NM"));
                row.setKeihouNm(keihouNm);

                // 警報名称（検索用）の編集
                String keihouNmSerch = keihouNm;
                // 半角スペースを削除
                keihouNmSerch  = keihouNmSerch.replaceAll(PaddingCharConstants.PADDING_CHAR, "");
                // 全角スペースを削除
                keihouNmSerch  = keihouNmSerch.replaceAll(PaddingCharConstants.DOUBLE_PADDING_CHAR, "");
                //アルファベット小文字を大文字に、英数字半角を全角に変換
                keihouNmSerch  = StringUtil.toFullWidthChar(keihouNmSerch);
                row.setKeihouNmSearch(keihouNmSerch);

                // 警報識別CD
                row.setKeihouSibtCd(rsWrap.getInt("KEIHO_SIBT_CD"));
                // 警報識別詳細CD
                row.setKeihouSistCd(rsWrap.getInt("KEIHO_SIST_CD"));

                // リストにSQL取得結果を結合する
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: TaiouNoticeInfoWizListGetKeihouNaiyoBillDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
