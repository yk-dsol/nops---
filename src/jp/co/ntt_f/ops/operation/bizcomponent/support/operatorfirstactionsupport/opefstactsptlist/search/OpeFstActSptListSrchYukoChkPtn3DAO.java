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
 * <p>[概 要] 対応分類・アラーム・有効性判定パターン3検索DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>[履 歴] 2008/03/21 CW32-0390SI 修正</p>
 * <p>[履 歴] 2008/04/14 CW32-0468SI 修正</p>
 * <p>[履 歴] 2008/04/14 CW32-0469SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/28 平山　剛士 初版
 * @author 2008/03/21 平山  剛士 CW32-0390SI修正
 * @author 2008/04/14 平山  剛士 CW32-0468SI修正
 * @author 2008/04/14 平山  剛士 CW32-0469SI修正
 */

public class OpeFstActSptListSrchYukoChkPtn3DAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListSrchYukoChkPtn3DAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応分類・有効性判定パターン3検索DAO";

    /**
     * プログラム名です。
     */
    private static final String PROGRAM_NAME = "OpeFstActSptListSrchYukoChkPtn3DAO";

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
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_SOTI E_KEISOKU E_SISNKAI)";

    /**
     * ヒント句（計測しきい値2用）です。
     */
    private static final String HINT_TMP_KEISOKU2 =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_SOTI E_SOTI_N2)"
        + " INDEX(E_KEISOKU E_KEISOKU_N3)"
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

    // CW32-0390 SI修正開始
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
//        + " AND E_CHIKI.A_TIKITANSISBT_CD <> 7";
//
//    /**
//     * 地気用のSQL文です。
//     */
//    private static final String SELECT_SQL_CHIKI =
//        " SELECT "
//        + HINT_CHIKI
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
//        + " AND E_CHIKI.A_KEIHOUSBT_CD <> 3";
//
//    /**
//     * 計測しきい値1用のSQL文です。
//     */
//    private static final String SELECT_SQL_KEISOKU1 =
//        " SELECT "
//        + HINT_KEISOKU1
//        + " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
//        + " FROM"
//        + " E_SOTI,"
//        + " E_KIKIBILL,"
//        + " E_KEISOKU,"
//        + " E_SISNKAI"
//        + " WHERE"
//        + " E_KIKIBILL.A_BILL_ID = ?"
//        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
//        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
//        + " AND E_SOTI.A_GENYOU_FLG = 1"
//        + " AND E_KEISOKU.A_SOTI_ID = E_SOTI.A_SOTI_ID"
//        + " AND (E_KEISOKU.A_KN_UP_FLG = 1 AND E_KEISOKU.A_KEISOKU_CD =?)";
//
//    /**
//     * 計測しきい値2用のSQL文です。
//     */
//    private static final String SELECT_SQL_KEISOKU2 =
//        " SELECT "
//        + HINT_KEISOKU2
//        + " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
//        + " FROM"
//        + " E_SOTI,"
//        + " E_KIKIBILL,"
//        + " E_KEISOKU,"
//        + " E_SISNKAI"
//        + " WHERE"
//        + " E_KIKIBILL.A_BILL_ID = ?"
//        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
//        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
//        + " AND E_SOTI.A_GENYOU_FLG = 1"
//        + " AND E_KEISOKU.A_SOTI_ID = E_SOTI.A_SOTI_ID"
//        + " AND (E_KEISOKU.A_KN_DN_FLG = 1 AND E_KEISOKU.A_KEISOKU_CD =?)";
//
//    /**
//     * 時間しきい値1用のSQL文です。
//     */
//    private static final String SELECT_SQL_TIME1 =
//        " SELECT "
//        + HINT_TIME1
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
//        + " AND (E_CHIKI.A_TM1_FLG = 1 AND E_CHIKI.A_KEIHOU_CD = ?)";
//
//    /**
//     * 時間しきい値2用のSQL文です。
//     */
//    private static final String SELECT_SQL_TIME2 =
//        " SELECT "
//        + HINT_TIME2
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
//        + " AND (E_CHIKI.A_TM2_FLG = 1 AND E_CHIKI.A_KEIHOU_CD = ?)";
//
//    /**
//     * マクロ用のSQL文です。
//     */
//    private static final String SELECT_SQL_MACRO =
//        " SELECT "
//        + HINT_MACRO
//        + " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
//        + " FROM"
//        + " E_SOTI,"
//        + " E_KIKIBILL,"
//        + " E_MACRO_KEIHO,"
//        + " E_SISNKAI"
//        + " WHERE"
//        + " E_KIKIBILL.A_BILL_ID = ?"
//        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
//        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
//        + " AND E_SOTI.A_GENYOU_FLG = 1"
//        + " AND E_MACRO_KEIHO.A_SOTI_ID = E_SOTI.A_SOTI_ID"
//        + " AND E_MACRO_KEIHO.A_KEIHOU_CD = ?";
    /**
     * FROM句（共通部）の作成です。
     */
    private static final String FROM_COM =
        " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
        + " FROM"
        + " E_SOTI,"
        + " E_KIKIBILL,"
        + " E_SISNKAI,";
    /**
     * WHERE句（共通部）の作成です。
     */
    private static final String WHERE_COM =
        " WHERE"
        + " E_KIKIBILL.A_BILL_ID = ?"
        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
        + " AND E_SOTI.A_GENYOU_FLG = 1";

    // CW32-0468 SI修正開始
//    /**
//     * 通信異常用のSQL文です。
//     */
//    private static final String SELECT_SQL_TUSHIN =
//        " SELECT "
//        + HINT_TUSHIN
//        + FROM_COM
//        + " E_CHIKI"
//        + WHERE_COM
//        + " AND E_CHIKI.A_SOTI_ID = E_SOTI.A_SOTI_ID"
//        + " AND E_CHIKI.A_KEIHOU_CD = ?"
//        + " AND E_CHIKI.A_TIKITANSISBT_CD <> 7";
    // CW32-0468 SI修正終了

    /**
     * 地気用のSQL文です。
     */
    private static final String SELECT_SQL_CHIKI =
        " SELECT "
        + HINT_CHIKI
        + FROM_COM
        + " E_CHIKI"
        + WHERE_COM
        + " AND E_CHIKI.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        + " AND E_CHIKI.A_KEIHOU_CD = ?"
    // CW32-0469 SI修正開始
    //  + " AND E_CHIKI.A_KEIHOUSBT_CD <> 3";
        + " AND E_CHIKI.A_KEIHOUSBT_CD <= 6";
    // CW32-0469 SI修正終了

    /**
     * 計測しきい値1用のSQL文です。
     */
    private static final String SELECT_SQL_KEISOKU1 =
        " SELECT "
        + HINT_KEISOKU1
        + FROM_COM
        + " E_KEISOKU"
        + WHERE_COM
        + " AND E_KEISOKU.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        // CW32-0469 SI修正開始
        // + " AND (E_KEISOKU.A_KN_UP_FLG = 1 AND E_KEISOKU.A_KEISOKU_CD =?)";
        + " AND (E_KEISOKU.A_KN_UP_FLG = 1"
        + "      AND E_KEISOKU.A_KN_UP_KHSBT_CD <= 6"
        + "      AND E_KEISOKU.A_KEISOKU_CD =?)";
        // CW32-0469 SI修正終了

    /**
     * 計測しきい値2用のSQL文です。
     */
    private static final String SELECT_SQL_KEISOKU2 =
        " SELECT "
        + HINT_KEISOKU2
        + FROM_COM
        + " E_KEISOKU"
        + WHERE_COM
        + " AND E_KEISOKU.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        // CW32-0469 SI修正開始
        // + " AND (E_KEISOKU.A_KN_DN_FLG = 1 AND E_KEISOKU.A_KEISOKU_CD =?)";
        + " AND (E_KEISOKU.A_KN_DN_FLG = 1"
        + "      AND E_KEISOKU.A_KN_DN_KHSBT_CD <= 6"
        + "      AND E_KEISOKU.A_KEISOKU_CD =?)";
        // CW32-0469 SI修正終了

    /**
     * 時間しきい値1用のSQL文です。
     */
    private static final String SELECT_SQL_TIME1 =
        " SELECT "
        + HINT_TIME1
        + FROM_COM
        + " E_CHIKI"
        + WHERE_COM
        + " AND E_CHIKI.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        // CW32-0469 SI修正開始
        // + " AND (E_CHIKI.A_TM1_FLG = 1 AND E_CHIKI.A_KEIHOU_CD = ?)";
        + " AND (E_CHIKI.A_TM1_FLG = 1"
        + "      AND E_CHIKI.A_TM1_KHSBT_CD <= 6"
        + "      AND E_CHIKI.A_KEIHOU_CD = ?)";
        // CW32-0469 SI修正終了

    /**
     * 時間しきい値2用のSQL文です。
     */
    private static final String SELECT_SQL_TIME2 =
        " SELECT "
        + HINT_TIME2
        + FROM_COM
        + " E_CHIKI"
        + WHERE_COM
        + " AND E_CHIKI.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        // CW32-0469 SI修正開始
        // + " AND (E_CHIKI.A_TM2_FLG = 1 AND E_CHIKI.A_KEIHOU_CD = ?)";
        + " AND (E_CHIKI.A_TM2_FLG = 1"
        + "      AND E_CHIKI.A_TM2_KHSBT_CD <= 6"
        + "      AND E_CHIKI.A_KEIHOU_CD = ?)";
        // CW32-0469 SI修正終了

    /**
     * マクロ用のSQL文です。
     */
    private static final String SELECT_SQL_MACRO =
        " SELECT "
        + HINT_MACRO
        + FROM_COM
        + " E_MACRO_KEIHO"
        + WHERE_COM
        + " AND E_MACRO_KEIHO.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        // CW32-0469 SI修正開始
        + " AND E_MACRO_KEIHO.A_KEIHOUSBT_CD <= 6"
        // CW32-0469 SI修正終了
        + " AND E_MACRO_KEIHO.A_KEIHOU_CD = ?";
    // CW32-0390 SI修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public OpeFstActSptListSrchYukoChkPtn3DAO(String userId) {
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

        // CW32-0390 SI修正開始
        // 旧ソースは、以下、メソッド置き換えの為、削除

        StringBuffer sb  = new StringBuffer();               // SQL編集用

        // CW32-0468 SI修正開始
        // 警報識別CDが1（地気変化通知）、且つ、警報識別詳細CDが13（装置通信異常）の場合
//        if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.CHANGE_GROUND
//                && paramBO.getKeihouSistCd() == KeihoSistCdConstants.SOTI_COMM_ERROR) {
//            // 通信異常用SQL編集
//            sb.append(SELECT_SQL_TUSHIN);
//            sb.append(sqlCom(paramBO));
//        // 警報識別CDが1（地気変化通知）、且つ、警報識別詳細CDが13（装置通信異常）以外の場合
//        } else if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.CHANGE_GROUND
//                && paramBO.getKeihouSistCd() != KeihoSistCdConstants.SOTI_COMM_ERROR) {
//            // 地気用SQL編集
//            sb.append(SELECT_SQL_CHIKI);
//            sb.append(sqlCom(paramBO));
        // 警報識別CDが1（地気変化通知）の場合
            if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.CHANGE_GROUND) {
                // 地気用SQL編集
                sb.append(SELECT_SQL_CHIKI);
                sb.append(sqlCom(paramBO));
        // CW32-0468 SI修正終了

        // 警報識別CDが2（計測しきい値警報）、且つ、警報識別詳細CDが1（上限）の場合
        } else if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                && paramBO.getKeihouSistCd() == KeihoSistCdConstants.MONITOR_MAX) {
            // 計測しきい値１用SQL編集
            sb.append(SELECT_SQL_KEISOKU1);
            sb.append(sqlCom(paramBO));
        // 警報識別CDが2（計測しきい値警報）、且つ、警報識別詳細CDが2（下限）の場合
        } else if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                && paramBO.getKeihouSistCd() == KeihoSistCdConstants.MONITOR_MIN) {
            // 計測しきい値２用SQL編集
            sb.append(SELECT_SQL_KEISOKU2);
            sb.append(sqlCom(paramBO));
        // 警報識別CDが3（時間しきい値警報）、且つ、警報識別詳細CDが5（時間しきい値1）の場合
        } else if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD
                && paramBO.getKeihouSistCd() == KeihoSistCdConstants.TIME_THRHID1) {
            // 時間しきい値１用SQL編集
            sb.append(SELECT_SQL_TIME1);
            sb.append(sqlCom(paramBO));
        // 警報識別CDが3（時間しきい値警報）、且つ、警報識別詳細CDが6（時間しきい値2）の場合
        } else if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD
                && paramBO.getKeihouSistCd() == KeihoSistCdConstants.TIME_THRHID2) {
            // 時間しきい値２用SQL編集
            sb.append(SELECT_SQL_TIME2);
            sb.append(sqlCom(paramBO));
        // 警報識別CDが4（マクロ警報）の場合
        } else if (paramBO.getKeihouSibtCd() == KeihoSibtCdConstants.MACRO) {
            // マクロ用SQL編集
            sb.append(SELECT_SQL_MACRO);
            sb.append(sqlCom(paramBO));
        // 条件に一致しなかった場合
        } else {
            return null;
        }
        return sb.toString();
    }
    // CW32-0390 SI修正終了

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
        // CW32-0390 SI修正開始
        // 旧ソースは、以下、メソッド置き換えの為、削除
        ps.setString(paramIndex++, paramBO.getBillIdw());           // ビルID
        ps.setInt(paramIndex++, paramBO.getKeihouCdw());            // 警報内容CD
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
        return ps;
    }
    // CW32-0390 SI修正終了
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

    /**
     * <p>[概 要] SQL文の共通部を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/03/21 CW32-0390SI対応により追加。</p>
     * @param paramBO 有効性判定チェック要求BO
     * @return 編集したSQL文
     */
    protected String sqlCom(OpeFstActSptListSrchYukoChkReqBO paramBO) {

        StringBuffer sql = new StringBuffer();

        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            sql.append(" AND E_SOTI.A_SOTI_ID = ?");
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sql.append(" AND E_SOTI.A_SOTIGN_CD = ?");
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sql.append(" AND E_SOTI.A_SOTISBT_CD = ?");
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sql.append(" AND E_SOTI.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD");
        sql.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
        sql.append(" AND E_SISNKAI.A_GYK_FLG = 0");

        return sql.toString();
    }
}
/*
 * $Log: OpeFstActSptListSrchYukoChkPtn3DAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
