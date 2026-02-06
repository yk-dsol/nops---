package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.search;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 対応分類・アラーム・有効性判定パターン4検索DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/14 CW32-0468SI 修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/28 平山　剛士 初版
 * @author 2008/04/14 平山  剛士 CW32-0468SI修正
 */

public class OpeFstActSptListSrchYukoChkPtn4DAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListSrchYukoChkPtn4DAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応分類・有効性判定パターン4検索DAO";

    /**
     * プログラム名です。
     */
    private static final String PROGRAM_NAME = "OpeFstActSptListSrchYukoChkPtn4DAO";

    // CW32-0468 SI修正開始
//    /**
//     * ヒント句（通信異常用）です。
//     */
//    private static final String HINT_TMP_TUSHIN =
//        "LEADING(E_KIKIBILL)"
//        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
//        + " INDEX(E_SOTI E_SOTI_N2)"
//        + " INDEX(E_CHIKI E_CHIKI_N2)"
//        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
//        + " USE_NL(E_SOTI E_CHIKI E_SISNKAI)";
    // CW32-0468 SI修正終了

    /**
     * ヒント句（地気用）です。
     */
    private static final String HINT_TMP_CHIKI =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_SOTI E_SOTI_N2)"
        + " INDEX(E_CHIKI E_CHIKI_N2)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_SOTI E_CHIKI E_SISNKAI)";

    /**
     * ヒント句（計測しきい値1用）です。
     */
    private static final String HINT_TMP_KEISOKU1 =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_SOTI E_SOTI_N2)"
        + " INDEX(E_KEISOKU E_KEISOKU_N3)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_SOTI E_KEISOKU E_SISNKAI)";

    /**
     * ヒント句（計測しきい値2用）です。
     */
    private static final String HINT_TMP_KEISOKU2 =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_SOTI E_SOTI_N2)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_SOTI E_KEISOKU E_SISNKAI)";

    /**
     * ヒント句（時間しきい値1用）です。
     */
    private static final String HINT_TMP_TIME1 =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_SOTI E_SOTI_N2)"
        + " INDEX(E_CHIKI E_CHIKI_N2)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_SOTI E_CHIKI E_SISNKAI)";

    /**
     * ヒント句（時間しきい値2用）です。
     */
    private static final String HINT_TMP_TIME2 =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_SOTI E_SOTI_N2)"
        + " INDEX(E_CHIKI E_CHIKI_N2)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_SOTI E_CHIKI E_SISNKAI)";

    /**
     * ヒント句（マクロ用）です。
     */
    private static final String HINT_TMP_MACRO =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_SOTI E_SOTI_N2)"
        + " INDEX(E_MACRO_KEIHO E_MACRO_KEIHO_N1)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_SOTI E_MACRO_KEIHO E_SISNKAI)";

    // CW32-0468 SI修正開始
//    /**
//     * ヒント句（通信異常用）の作成です。
//     */
//    private static final String HINT_TUSHIN =
//        DBUtil.createSelHint(HINT_TMP_TUSHIN, PROGRAM_NAME);
    // CW32-0468 SI修正終了

    /**
     * ヒント句（地気用）の作成です。
     */
    private static final String HINT_CHIKI =
        DBUtil.createSelHint(HINT_TMP_CHIKI, PROGRAM_NAME);

    /**
     * ヒント句（計測しきい値1用）の作成です。
     */
    private static final String HINT_KEISOKU1 =
        DBUtil.createSelHint(HINT_TMP_KEISOKU1, PROGRAM_NAME);

    /**
     * ヒント句（計測しきい値2用）の作成です。
     */
    private static final String HINT_KEISOKU2 =
        DBUtil.createSelHint(HINT_TMP_KEISOKU2, PROGRAM_NAME);

    /**
     * ヒント句（時間しきい値1用）の作成です。
     */
    private static final String HINT_TIME1 =
        DBUtil.createSelHint(HINT_TMP_TIME1, PROGRAM_NAME);

    /**
     * ヒント句（時間しきい値2用）の作成です。
     */
    private static final String HINT_TIME2 =
        DBUtil.createSelHint(HINT_TMP_TIME2, PROGRAM_NAME);

    /**
     * ヒント句（マクロ用）の作成です。
     */
    private static final String HINT_MACRO =
        DBUtil.createSelHint(HINT_TMP_MACRO, PROGRAM_NAME);

    // CW32-0468 SI修正開始
//    /**
//     * 通信異常用のSQL文です。
//     */
//    private static final String SELECT_SQL_TUSHIN =
//        " SELECT "
//        + HINT_TUSHIN
//        + " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
//        + " FROM"
//        + " E_SOTI,"
//        + " E_KIKIBILL,"
//        + " E_CHIKI,"
//        + " E_SISNKAI"
//        + " WHERE"
//        + " E_KIKIBILL.A_BILL_ID = ?"
//        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
//        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
//        + " AND E_SOTI.A_GENYOU_FLG = 1"
//        + " AND E_CHIKI.A_SOTI_ID = E_SOTI.A_SOTI_ID"
//        + " AND E_CHIKI.A_KEIHOU_CD = ?"
//        + " AND E_CHIKI.A_KEIHOUSBT_CD = ?"
//        + " AND E_CHIKI.A_TIKITANSISBT_CD <> 7";
    // CW32-0468 SI修正終了

    /**
     * 地気用のSQL文です。
     */
    private static final String SELECT_SQL_CHIKI =
        " SELECT "
        + HINT_CHIKI
        + " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
        + " FROM"
        + " E_SOTI,"
        + " E_KIKIBILL,"
        + " E_CHIKI,"
        + " E_SISNKAI"
        + " WHERE"
        + " E_KIKIBILL.A_BILL_ID = ?"
        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
        + " AND E_SOTI.A_GENYOU_FLG = 1"
        + " AND E_CHIKI.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        + " AND E_CHIKI.A_KEIHOU_CD = ?"
        + " AND E_CHIKI.A_KEIHOUSBT_CD = ?";

    /**
     * 計測しきい値1用のSQL文です。
     */
    private static final String SELECT_SQL_KEISOKU1 =
        " SELECT "
        + HINT_KEISOKU1
        + " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
        + " FROM"
        + " E_SOTI,"
        + " E_KIKIBILL,"
        + " E_KEISOKU,"
        + " E_SISNKAI"
        + " WHERE"
        + " E_KIKIBILL.A_BILL_ID = ?"
        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
        + " AND E_SOTI.A_GENYOU_FLG = 1"
        + " AND E_KEISOKU.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        + " AND (E_KEISOKU.A_KN_UP_FLG = 1 AND E_KEISOKU.A_KEISOKU_CD =?"
        + " AND E_KEISOKU.A_KN_UP_KHSBT_CD =?)";

    /**
     * 計測しきい値2用のSQL文です。
     */
    private static final String SELECT_SQL_KEISOKU2 =
        " SELECT "
        + HINT_KEISOKU2
        + " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
        + " FROM"
        + " E_SOTI,"
        + " E_KIKIBILL,"
        + " E_KEISOKU,"
        + " E_SISNKAI"
        + " WHERE"
        + " E_KIKIBILL.A_BILL_ID = ?"
        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
        + " AND E_SOTI.A_GENYOU_FLG = 1"
        + " AND E_KEISOKU.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        + " AND (E_KEISOKU.A_KN_DN_FLG = 1 AND E_KEISOKU.A_KEISOKU_CD =?"
        + " AND E_KEISOKU.A_KN_DN_KHSBT_CD =?)";

    /**
     * 時間しきい値1用のSQL文です。
     */
    private static final String SELECT_SQL_TIME1 =
        " SELECT "
        + HINT_TIME1
        + " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
        + " FROM"
        + " E_SOTI,"
        + " E_KIKIBILL,"
        + " E_CHIKI,"
        + " E_SISNKAI"
        + " WHERE"
        + " E_KIKIBILL.A_BILL_ID = ?"
        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
        + " AND E_SOTI.A_GENYOU_FLG = 1"
        + " AND E_CHIKI.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        + " AND (E_CHIKI.A_TM1_FLG = 1 AND E_CHIKI.A_KEIHOU_CD = ?"
        + " AND E_CHIKI.A_TM1_KHSBT_CD = ?)";

    /**
     * 時間しきい値2用のSQL文です。
     */
    private static final String SELECT_SQL_TIME2 =
        " SELECT "
        + HINT_TIME2
        + " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
        + " FROM"
        + " E_SOTI,"
        + " E_KIKIBILL,"
        + " E_CHIKI,"
        + " E_SISNKAI"
        + " WHERE"
        + " E_KIKIBILL.A_BILL_ID = ?"
        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
        + " AND E_SOTI.A_GENYOU_FLG = 1"
        + " AND E_CHIKI.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        + " AND (E_CHIKI.A_TM2_FLG = 1 AND E_CHIKI.A_KEIHOU_CD = ?"
        + " AND E_CHIKI.A_TM2_KHSBT_CD = ?)";

    /**
     * マクロ用のSQL文です。
     */
    private static final String SELECT_SQL_MACRO =
        " SELECT "
        + HINT_MACRO
        + " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
        + " FROM"
        + " E_SOTI,"
        + " E_KIKIBILL,"
        + " E_MACRO_KEIHO,"
        + " E_SISNKAI"
        + " WHERE"
        + " E_KIKIBILL.A_BILL_ID = ?"
        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
        + " AND E_SOTI.A_GENYOU_FLG = 1"
        + " AND E_MACRO_KEIHO.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        + " AND E_MACRO_KEIHO.A_KEIHOU_CD = ?"
        + " AND E_MACRO_KEIHO.A_KEIHOUSBT_CD = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public OpeFstActSptListSrchYukoChkPtn4DAO(String userId) {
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
        // 有効性判定チェック要求BO
        OpeFstActSptListSrchYukoChkReqBO paramBO = (OpeFstActSptListSrchYukoChkReqBO) bo;

        // 初期重複部分をバッファに格納する
        // CW32-0468 SI修正開始
//        StringBuffer sbTushin   = new StringBuffer(SELECT_SQL_TUSHIN);   // 通信異常用
        // CW32-0468 SI修正終了
        StringBuffer sbChiki    = new StringBuffer(SELECT_SQL_CHIKI);    // 地気用
        StringBuffer sbKeisoku1 = new StringBuffer(SELECT_SQL_KEISOKU1); // 計測しきい値1用
        StringBuffer sbKeisoku2 = new StringBuffer(SELECT_SQL_KEISOKU2); // 計測しきい値2用
        StringBuffer sbTime1    = new StringBuffer(SELECT_SQL_TIME1);    // 時間しきい値1用
        StringBuffer sbTime2    = new StringBuffer(SELECT_SQL_TIME2);    // 時間しきい値2用
        StringBuffer sbMacro    = new StringBuffer(SELECT_SQL_MACRO);    // マクロ用
        StringBuffer sbAll      = new StringBuffer();                    // 全てをUNIONするSQL編集用
        // CW32-0468 SI修正開始
        // 警報識別CDが1（地気変化通知）、且つ、警報識別詳細CDが13（装置通信異常）の場合
//        if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.CHANGE_GROUND
//                && paramBO.getKeihouSistCd() == KeihoSistCdConstants.SOTI_COMM_ERROR) {
//            // ================================
//            // 通信異常用のSQL組立て
//            // ================================
//            // 監視装置IDが指定されている場合
//            if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
//                sbTushin.append(" AND E_SOTI.A_SOTI_ID = ?");
//            }
//            // 装置群が指定されている場合
//            if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
//                sbTushin.append(" AND E_SOTI.A_SOTIGN_CD = ?");
//            }
//            // 装置種別群が指定されている場合
//            if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
//                sbTushin.append(" AND E_SOTI.A_SOTISBT_CD = ?");
//            }
//            // 装置資産管理会社が指定されている場合
//            if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
//                sbTushin.append(" AND E_SOTI.A_SISNKAI_CD = ?");
//            }
//            sbTushin.append(" AND E_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD");
//            sbTushin.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
//            sbTushin.append(" AND E_SISNKAI.A_GYK_FLG = 0");
//            sbAll.append(sbTushin);
//        // 警報識別CDが1（地気変化通知）、且つ、警報識別詳細CDが13（装置通信異常）以外の場合
//        } else if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.CHANGE_GROUND
//                && paramBO.getKeihouSistCd() != KeihoSistCdConstants.SOTI_COMM_ERROR) {
        // 警報識別CDが1（地気変化通知）の場合
        if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.CHANGE_GROUND) {
        // CW32-0468 SI修正終了
            // ================================
            // 地気用のSQL組立て
            // ================================
            // 監視装置IDが指定されている場合
            if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
                sbChiki.append(" AND E_SOTI.A_SOTI_ID = ?");
            }
            // 装置群が指定されている場合
            if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
                sbChiki.append(" AND E_SOTI.A_SOTIGN_CD = ?");
            }
            // 装置種別群が指定されている場合
            if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
                sbChiki.append(" AND E_SOTI.A_SOTISBT_CD = ?");
            }
            // 装置資産管理会社が指定されている場合
            if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
                sbChiki.append(" AND E_SOTI.A_SISNKAI_CD = ?");
            }
            sbChiki.append(" AND E_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD");
            sbChiki.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
            sbChiki.append(" AND E_SISNKAI.A_GYK_FLG = 0");
            sbAll.append(sbChiki);
        // 警報識別CDが2（計測しきい値警報）、且つ、警報識別詳細CDが1（上限）の場合
        } else if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                && paramBO.getKeihouSistCd() == KeihoSistCdConstants.MONITOR_MAX) {
            // ================================
            // 計測しきい値1用のSQL組立て
            // ================================
            // 監視装置IDが指定されている場合
            if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
                sbKeisoku1.append(" AND E_SOTI.A_SOTI_ID = ?");
            }
            // 装置群が指定されている場合
            if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
                sbKeisoku1.append(" AND E_SOTI.A_SOTIGN_CD = ?");
            }
            // 装置種別群が指定されている場合
            if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
                sbKeisoku1.append(" AND E_SOTI.A_SOTISBT_CD = ?");
            }
            // 装置資産管理会社が指定されている場合
            if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
                sbKeisoku1.append(" AND E_SOTI.A_SISNKAI_CD = ?");
            }
            sbKeisoku1.append(" AND E_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD");
            sbKeisoku1.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
            sbKeisoku1.append(" AND E_SISNKAI.A_GYK_FLG = 0");
            sbAll.append(sbKeisoku1);
        // 警報識別CDが2（計測しきい値警報）、且つ、警報識別詳細CDが2（下限）の場合
        } else if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                && paramBO.getKeihouSistCd() == KeihoSistCdConstants.MONITOR_MIN) {
            // ================================
            // 計測しきい値2用のSQL組立て
            // ================================
            // 監視装置IDが指定されている場合
            if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
                sbKeisoku2.append(" AND E_SOTI.A_SOTI_ID = ?");
            }
            // 装置群が指定されている場合
            if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
                sbKeisoku2.append(" AND E_SOTI.A_SOTIGN_CD = ?");
            }
            // 装置種別群が指定されている場合
            if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
                sbKeisoku2.append(" AND E_SOTI.A_SOTISBT_CD = ?");
            }
            // 装置資産管理会社が指定されている場合
            if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
                sbKeisoku2.append(" AND E_SOTI.A_SISNKAI_CD = ?");
            }
            sbKeisoku2.append(" AND E_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD");
            sbKeisoku2.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
            sbKeisoku2.append(" AND E_SISNKAI.A_GYK_FLG = 0");
            sbAll.append(sbKeisoku2);
        // 警報識別CDが3（時間しきい値警報）、且つ、警報識別詳細CDが5（時間しきい値1）の場合
        } else if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD
                && paramBO.getKeihouSistCd() == KeihoSistCdConstants.TIME_THRHID1) {
            // ================================
            // 時間しきい値1用のSQL組立て
            // ================================
            // 監視装置IDが指定されている場合
            if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
                sbTime1.append(" AND E_SOTI.A_SOTI_ID = ?");
            }
            // 装置群が指定されている場合
            if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
                sbTime1.append(" AND E_SOTI.A_SOTIGN_CD = ?");
            }
            // 装置種別群が指定されている場合
            if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
                sbTime1.append(" AND E_SOTI.A_SOTISBT_CD = ?");
            }
            // 装置資産管理会社が指定されている場合
            if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
                sbTime1.append(" AND E_SOTI.A_SISNKAI_CD = ?");
            }
            sbTime1.append(" AND E_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD");
            sbTime1.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
            sbTime1.append(" AND E_SISNKAI.A_GYK_FLG = 0");
            sbAll.append(sbTime1);
        // 警報識別CDが3（時間しきい値警報）、且つ、警報識別詳細CDが6（時間しきい値2）の場合
        } else if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD
                && paramBO.getKeihouSistCd() == KeihoSistCdConstants.TIME_THRHID2) {
            // ================================
            // 時間しきい値2用のSQL組立て
            // ================================
            // 監視装置IDが指定されている場合
            if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
                sbTime2.append(" AND E_SOTI.A_SOTI_ID = ?");
            }
            // 装置群が指定されている場合
            if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
                sbTime2.append(" AND E_SOTI.A_SOTIGN_CD = ?");
            }
            // 装置種別群が指定されている場合
            if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
                sbTime2.append(" AND E_SOTI.A_SOTISBT_CD = ?");
            }
            // 装置資産管理会社が指定されている場合
            if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
                sbTime2.append(" AND E_SOTI.A_SISNKAI_CD = ?");
            }
            sbTime2.append(" AND E_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD");
            sbTime2.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
            sbTime2.append(" AND E_SISNKAI.A_GYK_FLG = 0");
            sbAll.append(sbTime2);
        // 警報識別CDが4（マクロ警報）の場合
        } else if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.MACRO) {
            // ================================
            // マクロ用のSQL組立て
            // ================================
            // 監視装置IDが指定されている場合
            if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
                sbMacro.append(" AND E_SOTI.A_SOTI_ID = ?");
            }
            // 装置群が指定されている場合
            if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
                sbMacro.append(" AND E_SOTI.A_SOTIGN_CD = ?");
            }
            // 装置種別群が指定されている場合
            if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
                sbMacro.append(" AND E_SOTI.A_SOTISBT_CD = ?");
            }
            // 装置資産管理会社が指定されている場合
            if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
                sbMacro.append(" AND E_SOTI.A_SISNKAI_CD = ?");
            }
            sbMacro.append(" AND E_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD");
            sbMacro.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
            sbMacro.append(" AND E_SISNKAI.A_GYK_FLG = 0");
            sbAll.append(sbMacro);
            // 条件に一致しなかった場合
        } else {
            return null;
        }
        return sbAll.toString();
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

        // 有効性判定チェック要求BO
        OpeFstActSptListSrchYukoChkReqBO paramBO = (OpeFstActSptListSrchYukoChkReqBO) bo;
        // バインドパラメータのカウント用
        int paramIndex = 1;
        // CW32-0468 SI修正開始
//        // 警報識別CDが1（地気変化通知）、且つ、警報識別詳細CDが13（装置通信異常）の場合
//        if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.CHANGE_GROUND
//                && paramBO.getKeihouSistCd() == KeihoSistCdConstants.SOTI_COMM_ERROR) {
//            // ================================
//            // 通信異常
//            // ================================
//            ps.setString(paramIndex++, paramBO.getBillIdw());           // ビルID
//            ps.setInt(paramIndex++, paramBO.getKeihouCdw());            // 警報内容CD
//            ps.setInt(paramIndex++, paramBO.getKeihousbtCd());          // 警報種別CD
//            // 監視装置IDが指定されている場合
//            if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
//                ps.setString(paramIndex++, paramBO.getSotiIdw());       // 監視装置ID
//            }
//            // 装置群が指定されている場合
//            if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
//                ps.setInt(paramIndex++, paramBO.getSotignCdw());        // 装置群CD
//            }
//            // 装置種別群が指定されている場合
//            if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
//                ps.setInt(paramIndex++, paramBO.getSotisbtCdw());       // 装置種別群CD
//            }
//            // 装置資産管理会社が指定されている場合
//            if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
//                ps.setInt(paramIndex++, paramBO.getSisnkaiSotCdw());    // 装置資産管理会社CD
//            }
//        // 警報識別CDが1（地気変化通知）、且つ、警報識別詳細CDが13（装置通信異常）以外の場合
//        } else if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.CHANGE_GROUND
//                && paramBO.getKeihouSistCd() != KeihoSistCdConstants.SOTI_COMM_ERROR) {

      // 警報識別CDが1（地気変化通知）の場合
      if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.CHANGE_GROUND) {
      // CW32-0468 SI修正終了
            // ================================
            // 地気
            // ================================
            ps.setString(paramIndex++, paramBO.getBillIdw());           // ビルID
            ps.setInt(paramIndex++, paramBO.getKeihouCdw());            // 警報内容CD
            ps.setInt(paramIndex++, paramBO.getKeihousbtCd());          // 警報種別CD
            // 監視装置IDが指定されている場合
            if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
                ps.setString(paramIndex++, paramBO.getSotiIdw());       // 監視装置ID
            }
            // 装置群が指定されている場合
            if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
                ps.setInt(paramIndex++, paramBO.getSotignCdw());        // 装置群CD
            }
            // 装置種別群が指定されている場合
            if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
                ps.setInt(paramIndex++, paramBO.getSotisbtCdw());       // 装置種別群CD
            }
            // 装置資産管理会社が指定されている場合
            if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
                ps.setInt(paramIndex++, paramBO.getSisnkaiSotCdw());    // 装置資産管理会社CD
            }
        // 警報識別CDが2（計測しきい値警報）、且つ、警報識別詳細CDが1（上限）の場合
        } else if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                && paramBO.getKeihouSistCd() == KeihoSistCdConstants.MONITOR_MAX) {
            // ================================
            // 計測しきい値1
            // ================================
            ps.setString(paramIndex++, paramBO.getBillIdw());           // ビルID
            ps.setInt(paramIndex++, paramBO.getKeihouCdw());            // 警報内容CD
            ps.setInt(paramIndex++, paramBO.getKeihousbtCd());          // 警報種別CD
            // 監視装置IDが指定されている場合
            if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
                ps.setString(paramIndex++, paramBO.getSotiIdw());       // 監視装置ID
            }
            // 装置群が指定されている場合
            if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
                ps.setInt(paramIndex++, paramBO.getSotignCdw());        // 装置群CD
            }
            // 装置種別群が指定されている場合
            if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
                ps.setInt(paramIndex++, paramBO.getSotisbtCdw());       // 装置種別群CD
            }
            // 装置資産管理会社が指定されている場合
            if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
                ps.setInt(paramIndex++, paramBO.getSisnkaiSotCdw());    // 装置資産管理会社CD
            }
        // 警報識別CDが2（計測しきい値警報）、且つ、警報識別詳細CDが2（下限）の場合
        } else if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                && paramBO.getKeihouSistCd() == KeihoSistCdConstants.MONITOR_MIN) {
            // ================================
            // 計測しきい値2
            // ================================
            ps.setString(paramIndex++, paramBO.getBillIdw());           // ビルID
            ps.setInt(paramIndex++, paramBO.getKeihouCdw());            // 警報内容CD
            ps.setInt(paramIndex++, paramBO.getKeihousbtCd());          // 警報種別CD
            // 監視装置IDが指定されている場合
            if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
                ps.setString(paramIndex++, paramBO.getSotiIdw());       // 監視装置ID
            }
            // 装置群が指定されている場合
            if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
                ps.setInt(paramIndex++, paramBO.getSotignCdw());        // 装置群CD
            }
            // 装置種別群が指定されている場合
            if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
                ps.setInt(paramIndex++, paramBO.getSotisbtCdw());       // 装置種別群CD
            }
            // 装置資産管理会社が指定されている場合
            if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
                ps.setInt(paramIndex++, paramBO.getSisnkaiSotCdw());    // 装置資産管理会社CD
            }
        // 警報識別CDが3（時間しきい値警報）、且つ、警報識別詳細CDが5（時間しきい値1）の場合
        } else if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD
                && paramBO.getKeihouSistCd() == KeihoSistCdConstants.TIME_THRHID1) {
            // ================================
            // 時間しきい値1
            // ================================
            ps.setString(paramIndex++, paramBO.getBillIdw());           // ビルID
            ps.setInt(paramIndex++, paramBO.getKeihouCdw());            // 警報内容CD
            ps.setInt(paramIndex++, paramBO.getKeihousbtCd());          // 警報種別CD
            // 監視装置IDが指定されている場合
            if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
                ps.setString(paramIndex++, paramBO.getSotiIdw());       // 監視装置ID
            }
            // 装置群が指定されている場合
            if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
                ps.setInt(paramIndex++, paramBO.getSotignCdw());        // 装置群CD
            }
            // 装置種別群が指定されている場合
            if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
                ps.setInt(paramIndex++, paramBO.getSotisbtCdw());       // 装置種別群CD
            }
            // 装置資産管理会社が指定されている場合
            if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
                ps.setInt(paramIndex++, paramBO.getSisnkaiSotCdw());    // 装置資産管理会社CD
            }
        // 警報識別CDが3（時間しきい値警報）、且つ、警報識別詳細CDが6（時間しきい値2）の場合
        } else if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD
                && paramBO.getKeihouSistCd() == KeihoSistCdConstants.TIME_THRHID2) {
            // ================================
            // 時間しきい値2
            // ================================
            ps.setString(paramIndex++, paramBO.getBillIdw());           // ビルID
            ps.setInt(paramIndex++, paramBO.getKeihouCdw());            // 警報内容CD
            ps.setInt(paramIndex++, paramBO.getKeihousbtCd());          // 警報種別CD
            // 監視装置IDが指定されている場合
            if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
                ps.setString(paramIndex++, paramBO.getSotiIdw());       // 監視装置ID
            }
            // 装置群が指定されている場合
            if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
                ps.setInt(paramIndex++, paramBO.getSotignCdw());        // 装置群CD
            }
            // 装置種別群が指定されている場合
            if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
                ps.setInt(paramIndex++, paramBO.getSotisbtCdw());       // 装置種別群CD
            }
            // 装置資産管理会社が指定されている場合
            if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
                ps.setInt(paramIndex++, paramBO.getSisnkaiSotCdw());    // 装置資産管理会社CD
            }
        // 警報識別CDが4（マクロ警報）の場合
        } else if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.MACRO) {
            // ================================
            // マクロ
            // ================================
            ps.setString(paramIndex++, paramBO.getBillIdw());           // ビルID
            ps.setInt(paramIndex++, paramBO.getKeihouCdw());            // 警報内容CD
            ps.setInt(paramIndex++, paramBO.getKeihousbtCd());          // 警報種別CD
            // 監視装置IDが指定されている場合
            if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
                ps.setString(paramIndex++, paramBO.getSotiIdw());       // 監視装置ID
            }
            // 装置群が指定されている場合
            if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
                ps.setInt(paramIndex++, paramBO.getSotignCdw());        // 装置群CD
            }
            // 装置種別群が指定されている場合
            if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
                ps.setInt(paramIndex++, paramBO.getSotisbtCdw());       // 装置種別群CD
            }
            // 装置資産管理会社が指定されている場合
            if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
                ps.setInt(paramIndex++, paramBO.getSisnkaiSotCdw());    // 装置資産管理会社CD
            }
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

        if (rs.next()) {
            list.add(rs.getBigDecimal("COUNT"));
        }
        return list;
    }
}
/*
 * $Log: OpeFstActSptListSrchYukoChkPtn4DAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
