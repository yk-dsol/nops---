package jp.co.ntt_f.ops.operation.bizcomponent.eventhistory.eventhistorysrch.eventhistorysrch;

import java.sql.SQLException;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessDAO;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohosbtCdConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

import jp.co.ntt_f.ops.common.constants.SikibetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SupportRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouKbnConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;


import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchReqBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchTeisuuBO;

import jp.co.nttcom.parts.io.MessageHandlingHelper;


import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.EventHistoryDispCP;

/**
 * <p>[概 要] イベント履歴情報を取得のためのデータベースアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry1.4.1</p>
 * <p>[履 歴] 2012/02/15  故障管理ID：0001405 新規。</p>
 *            2012/09/24 CWII-1600 SIバグ修正</p>
 *            2019/07/26 CWIII-1252 対応
 * <p>Copyright(c) 2012,2019 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 2012/02/15 方 頴慧  初版
 * @author 2012/09/24 尹 喜眞 CWII-1600 SIバグ修正
 * @author 2019/07/26 鈴木 蒼也 CWIII-1252 対応
 * @author 2020/07/20 松山 勝彦 CWIII-1478 対応
 */
public class EventHistorySrchDataCountForMemoryDAO extends SComDBAccessDAO {

    /**
     * パターンＡを表します。
     */
    public static final int PATTERN_A = 1;

    /**
     * パターンＢを表します。
     */
    public static final int PATTERN_B = 2;

    /**
     * 件数取得時のパターンを表します。
     */
    public static final int PATTERN_ALL = 9;

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * クラス名称です。
     */
    private static final String CLASS_NAME = "EventHistorySrchDataCountForMemoryDAO";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "イベント履歴情報メモリチェック件数取得DAO";

    /**
     * 変換文字列です。
     */
    private static final String REPLACE_STRING = "XXXXXXXXXX";

    /**
     * 警報種別SMJ です。
     */
    private static final int ALARM_KIND_SMJ = 1;

    /**
     * 警報種別 MJ です。
     */
    private static final int ALARM_KIND_MJ = 2;

    /**
     * 警報種別 MN です。
     */
    private static final int ALARM_KIND_MN = 4;

    /**
     * 警報種別 ST です。
     */
    private static final int ALARM_KIND_ST = 8;

    /**
     * 警報種別 US です。
     */
    private static final int ALARM_KIND_US = 16;

    /**
     * INDEX E_KEIHOR_N1です。
     */
    private static final String INDEX_E_KEIHOR_N1 = "E_KEIHOR_N1";

    /**
     * INDEX E_KEIHOR_N2です。
     */
    private static final String INDEX_E_KEIHOR_N2 = "E_KEIHOR_N2";

    /**
     * 警報履歴取得用のヒント句です。
     */
    // CWIII-1252 変更開始
    //private static final String KEIHOR_SERCH_HINT =
    //    DBUtil.createSelHint("INDEX(A " + REPLACE_STRING + ") INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P) "
    //           + " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P) INDEX(D E_SC_P) INDEX(F1 E_SOTI_P) "
    //           + " INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P) INDEX(G E_SISNKAI_P) INDEX(H E_SISNJGSH_P) "
    //           + " INDEX(I E_SISNKAI_P) INDEX(Y E_KIKAKU_N1) INDEX(Z E_TERM_U1) INDEX(P1 E_XFER_P) "
    //           + " INDEX(P2 E_XFERUNIT_P) INDEX(P3 E_CENTER_DIV_P) INDEX(P4 E_KANNIRE_P) INDEX(K1 E_KIKEISOKUR_N1) "
    //           + " INDEX(K2 E_SETTEI_SBT_P) INDEX(L1 E_TIME_SIKI_P) INDEX(L2 E_SETTEI_SBT_P) INDEX(L3 E_SETTEI_SBT_P) "
    //           + " INDEX(AA E_KEIHOR_P) "
    //           + " USE_NL(A B B1 B2 C D G H I F1 F2 F3 Y Z P1 P2 P3 P4 K1 K2 L1 L2 L3 AA)", CLASS_NAME);
    private static final String KEIHOR_SERCH_HINT =
            DBUtil.createSelHint("", CLASS_NAME);
    // CWIII-1252 変更終了

    /**
     * 警報履歴の停電原因取得用のヒント句です。
     */
    // CWIII-1252 変更開始
    //private static final String KEIHOR_SERCH_TIDEN_HINT =
    //        DBUtil.createSelHint("INDEX(A " + REPLACE_STRING + ") "
    //               + " INDEX(T1 E_TAIOU_N6) INDEX(T2 E_TIDEN_GAIN_P)", CLASS_NAME);
    private static final String KEIHOR_SERCH_TIDEN_HINT =
            DBUtil.createSelHint("", CLASS_NAME);
    // CWIII-1252 変更終了

    /**
     * 警報マスク履歴取得用のヒント句です。
     */
    private static final String ALARMMASK_SERCH_HINT =
    		//CWIII-1478 変更開始
            //DBUtil.createSelHint("INDEX_SS(A E_KEIHO_MSKR_N1) INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P)"
                    //+ " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P)  INDEX(D E_SC_P) INDEX(F1 E_SOTI_P)"
                    //+ " INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P) INDEX(G E_SISNKAI_P)"
                    //+ " INDEX(I E_SISNKAI_P) USE_NL(A B B1 B2 C D F1 F2 F3 G I)", CLASS_NAME);
            DBUtil.createSelHint("", CLASS_NAME);
            //CWIII-1478 変更終了

    /**
     * 連絡・情報配信履歴取得用のヒント句です。
     */
    private static final String CONTACT_HIS_SERCH_HINT =
            //CWIII-1478 変更開始
            //DBUtil.createSelHint("LEADING(Y) INDEX(X E_REN_HAISN_P) INDEX(Y E_REN_HAISN_S_N2) INDEX(A E_KEIHOR_P )"
                    //+ " INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P) INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P)"
                    //+ " INDEX(D E_SC_P) INDEX(F1 E_SOTI_N1 E_SOTI_P) INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P)"
                    //+ " INDEX(G E_SISNKAI_P) INDEX(H E_SISNJGSH_P) INDEX(I E_SISNKAI_P) INDEX(P1 E_XFER_P)"
                    //+ " INDEX(P2 E_XFERUNIT_P) INDEX(P3 E_CENTER_DIV_P) INDEX(P4 E_KANNIRE_P)"
                    //+ " INDEX(O E_MULTIPURP_CODE_P) INDEX(Q E_MULTIPURP_CODE_P) INDEX(R E_MULTIPURP_CODE_P)"
                    //+ " INDEX(S E_MULTIPURP_CODE_P)"
                    //+ " USE_NL(X Y A B B1 B2 C D F1 F2 F3 G H I P1 P2 P3 P4 O Q R S)", CLASS_NAME);
			DBUtil.createSelHint("", CLASS_NAME);
			//CWIII-1478 変更終了
    /**
     * INDEX E_REMCONTL_N2です。
     */
    private static final String INDEX_E_REMCONTL_N2 = "E_REMCONTL_N2";

    /**
     * INDEX E_REMCONTL_N3です。
     */
    private static final String INDEX_E_REMCONTL_N3 = "E_REMCONTL_N3";


    /**
     * 一般遠隔制御履歴取得用のヒント句です。
     */
    private static final String GENERAL_CONTR_SERCH_HINT =
            //CWIII-1478 変更開始
            //DBUtil.createSelHint("LEADING(A) INDEX(A " + REPLACE_STRING + ") INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P)"
                    //+ " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P) INDEX(D E_SC_P) INDEX(F1 E_SOTI_N1 E_SOTI_P)"
                    //+ " INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P) INDEX(G E_SISNKAI_P) INDEX(H E_SISNJGSH_P)"
                    //+ " INDEX(I E_SISNKAI_P) INDEX(X1 E_IPAN_REMCONTL_K_N1) INDEX(X2 E_UNREMCONTL_P)"
                    //+ " INDEX(X3 E_ERROR_P) INDEX(U E_MULTIPURP_CODE_N1) "
                    //+ " USE_NL(A B B1 B2 C D F1 F2 F3 G H I X1 X2 X3 U)", CLASS_NAME);
            DBUtil.createSelHint("", CLASS_NAME);
            //CWIII-1478 変更終了

    /**
     * ＭＡＣＳ空調設備制御履歴取得用のヒント句です。
     */
    private static final String SUPPORT_MACS_CONTR_SERCH_HINT =
            //CWIII-1478 変更開始
            //DBUtil.createSelHint("LEADING(A) INDEX(A " + REPLACE_STRING + ") INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P)"
                    //+ " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P) INDEX(D E_SC_P) INDEX(F1 E_SOTI_N1 E_SOTI_P)"
                    //+ " INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P) INDEX(G E_SISNKAI_P) INDEX(H E_SISNJGSH_P)"
                    //+ " INDEX(I E_SISNKAI_P) INDEX(X1 E_MACS_REMCONTL_K_N1) INDEX(X2 E_UNREMCONTL_P)"
                    //+ " INDEX(X3 E_ERROR_P) INDEX(U E_MULTIPURP_CODE_N1)"
                    //+ " USE_NL(A B B1 B2 C D F1 F2 F3 G H I X1 X2 X3 U)", CLASS_NAME);
            DBUtil.createSelHint("", CLASS_NAME);
            //CWIII-1478 変更終了

    /**
     * INDEX E_EVENT_N1です。
     */
    private static final String INDEX_E_EVENT_N1 = "E_EVENT_N1";

    /**
     * INDEX E_EVENT_N2です。
     */
    private static final String INDEX_E_EVENT_N2 = "E_EVENT_N2";

    /**
     * 操作履歴取得用のヒント句です。
     */
    private static final String SUPPORT_EVENT_HIS_SERCH_HINT =
            //CWIII-1478 変更開始
            //DBUtil.createSelHint("INDEX(A " + REPLACE_STRING + ") INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P)"
                    //+ " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P) INDEX(D E_SC_P) INDEX(F E_XFER_P)"
                    //+ " INDEX(F1 E_SOTI_N1 E_SOTI_P) INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P) INDEX(G E_SISNKAI_P)"
                    //+ " INDEX(H E_SISNJGSH_P) INDEX(I E_SISNKAI_P) INDEX(L1 E_XFER_P) INDEX(L2 E_XFERUNIT_P)"
                    //+ " INDEX(L3 E_CENTER_DIV_P) INDEX(L4 E_KANNIRE_P)"
                    //+ " USE_NL(A B B1 B2 C D F1 F2 F3 F11 F12 F13 G H I L1 L2 L3 L4)", CLASS_NAME);
            DBUtil.createSelHint("", CLASS_NAME);
            //CWIII-1478 変更終了

    /**
     * システム警報試験取得用のヒント句です。
     */
    private static final String SUPPORT_SYSALARM_SERCH_HINT =
            //CWIII-1478 変更開始
            //DBUtil.createSelHint("INDEX_SS(A E_SYS_SIKEN_N1) INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P)"
                    //+ " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P) INDEX(D E_SC_P) INDEX(F E_XFER_P)"
                    //+ " INDEX(G E_SISNKAI_P) INDEX(H E_SISNJGSH_P) INDEX(I E_SISNKAI_P)"
                    //+ " INDEX(J E_MULTIPURP_CODE_N1) INDEX(K E_MULTIPURP_CODE_N1) INDEX(L E_MULTIPURP_CODE_N1)"
                    //+ " USE_NL(A B B1 B2 C D F1 F2 F3 F11 F12 F13 G H I J K L )", CLASS_NAME);
            DBUtil.createSelHint("", CLASS_NAME);
            //CWIII-1478 変更終了
    /**
     * INDEX E_TAIOU_N5です。
     */
    private static final String INDEX_E_TAIOU_N5 = "E_TAIOU_N5";

    /**
     * INDEX E_TAIOU_N5です。
     */
    private static final String INDEX_E_TAIOU_N9 = "E_TAIOU_N9";

    /**
     * INDEX E_TAIOU_N10です。
     */
    private static final String INDEX_E_TAIOU_N10 = "E_TAIOU_N10";

    /**
     * 対応基本用のヒント句です。
     */
    private static final String TAIO_BASIC_HINT =
        //CWIII-1478 変更開始
        //DBUtil.createSelHint("INDEX(A " + REPLACE_STRING + ")"
                //+ " INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P) INDEX(B2 E_MULTIPURP_CODE_P)"
                //+ " INDEX(C E_EIGYO_P) INDEX(D E_SC_P) INDEX(F1 E_SOTI_P)"
                //+ " INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P) INDEX(I E_SISNKAI_P)"
                //+ " INDEX(J E_JOHOSBT_P) INDEX(K E_JOHOKBN_P) INDEX(L E_TAIO_JTI_P)"
                //+ " INDEX(M E_TAIYO_YSEN_P) INDEX(N E_REN_END_P) INDEX(O E_ZEROHOU_P)"
                //+ " INDEX(P E_REN_DEN_P) INDEX(Q E_KAKETUKE_RE_P) INDEX(R E_SYUURI_P)"
                //+ " INDEX(S E_EKNSA_P) INDEX(T E_TIDEN_GAIN_P) INDEX(U E_KAKETUKE_P)"
                //+ " USE_NL(A B B1 B2 C D F1 F2 F3 I J K L M N O P Q R S T U )"
                //, CLASS_NAME);
        DBUtil.createSelHint("", CLASS_NAME);
        //CWIII-1478 変更終了
    /**
     * 対応履歴用のヒント句です。
     */
    private static final String SUPPORT_HIST_HINT =
        //CWIII-1478 変更開始
        //DBUtil.createSelHint("INDEX(A E_TAIOUR_N3) INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P)"
                //+ " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P) INDEX(D E_SC_P)"
                //+ " INDEX(F1 E_SOTI_N1 E_SOTI_P) INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P)"
                //+ " INDEX(I E_SISNKAI_P) INDEX(J E_TAIOU_P) INDEX(K E_TAIO_KBN_P)"
                //+ " INDEX(R E_REN_HAISN_S_P) INDEX(O E_MULTIPURP_CODE_P)"
                //+ " INDEX(Q E_MULTIPURP_CODE_P) INDEX(S E_MULTIPURP_CODE_P)"
                //+ " USE_NL(A B B1 B2 C D F1 F2 F3 I J K R O Q S)", CLASS_NAME);
        DBUtil.createSelHint("", CLASS_NAME);
        //CWIII-1478 変更終了

    /**
     * 対応基本 ＋ 対応履歴用のヒント句です。
     */
    private static final String BASIC_SUPPORT_HIST_HINT =
        //CWIII-1478 変更開始
        //DBUtil.createSelHint("INDEX(A E_TAIOUR_N1) INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P)"
                //+ " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P) INDEX(D E_SC_P)"
                //+ " INDEX(F1 E_SOTI_P) INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P)"
                //+ " INDEX(H E_SISNJGSH_P) INDEX(I E_SISNKAI_P) INDEX(J " + REPLACE_STRING + ")"
                //+ " INDEX(K E_TAIO_KBN_P) INDEX(R E_RENTAISN_S_P) INDEX(T E_SOTI_P)"
                //+ " INDEX(O E_MULTIPURP_CODE_P) INDEX(Q E_MULTIPURP_CODE_P) INDEX(S E_MULTIPURP_CODE_P)"
                //+ " USE_NL(A B B1 B2 C D F1 F2 F3 H I J K R T O Q S)", CLASS_NAME);
        DBUtil.createSelHint("", CLASS_NAME);
        //CWIII-1478 変更終了
    /**
     * INDEX E_SINDAN_N1です。
     */
    private static final String INDEX_E_SINDAN_N1 = "E_SINDAN_N1";

    /**
     * INDEX E_SINDAN_N4です。
     */
    private static final String INDEX_E_SINDAN_N4 = "E_SINDAN_N4";

    /**
     * 診断情報のヒント句です。
     */
    // CWII-1600 SI 変更開始
    //private static final String SINDAN_HINT =
    //        DBUtil.createSelHint("USE_NL(A B1 B2 B C D G H I F1 F2 S1 S2 T1 T2) INDEX(A E_SINDAN_N1)"
    //            + " INDEX(B1 E_KIKIBILL_P) INDEX(B2 E_MULTIPURP_CODE_P) INDEX(B E_SITEN_P) INDEX(C E_EIGYO_P)"
    //            + " INDEX(D E_SC_P) INDEX(G E_SISNKAI_P E_SISNKAI_N1) INDEX(H E_SISNJGSH_P) INDEX(I E_SISNKAI_P)"
    //            + " INDEX(F1 E_SOTI_P) INDEX(F2 E_SOTI_P) INDEX(S1 E_SOTIGN_P) INDEX(S2 E_SOTIGN_P)"
    //            + " INDEX(T1 E_SOTISBT_P) INDEX(T2 E_SOTISBT_P)", CLASS_NAME);
    private static final String SINDAN_HINT =
                DBUtil.createSelHint("", CLASS_NAME);
    // CWII-1600 SI 変更終了

    // CWII-1600 SI 削除開始
    ///**
    // * 診断情報の診断グループ識別取得用のヒント句です。
    // */
    //private static final String SINDAN_SHINDANG_IN_HINT =
    //        DBUtil.createSelHint("USE_NL(INA ING INH INF1 INF2) INDEX_SS(INA " + REPLACE_STRING + ")"
    //                + " INDEX(ING E_SISNKAI_P E_SISNKAI_N1) INDEX(INH E_SISNJGSH_P) INDEX(INF1 E_SOTI_P)"
    //                + " INDEX(INF2 E_SOTI_P)", CLASS_NAME);
    // CWII-1600 SI 削除終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(EventHistorySrchDataCountForMemoryDAO.class);

    /**
     * 機能起動を表すイベント種別ＣＤです。
     */
    private static final String FUNC_START_EVENT_SBT = "1";

    /**
     * データ操作を表すイベント種別ＣＤです。
     */
    private static final String DATA_OPERA_EVENT_SBT = "2";

    /**
     * 警報確認を表すイベント種別ＣＤです。
     */
    private static final String ALARM_CONFIRM_EVENT_SBT = "3";

    /**
     * システムアラーム通知を表すイベント種別ＣＤです。
     */
    private static final String ALARME_EVENT_SBT = "75";

    /**
     * 「？」 です。
     */
    private static final String STR_NO_DATA = "？";

    /**
     * 「－」 です。
     */
    private static final String STR_NULL = "－";

    /**
     * 件数制御を行う為のWHERE句のROWNUM です。
     */
    private static final String WHERE_ROWNUM_SQL = "";

    /**
     * システム警報試験件数取得用SELECT句のSQL文です。
     */

    private static final String SELECT_SYSALARM_COUNT_SQL = "SELECT " + SUPPORT_SYSALARM_SERCH_HINT
    + " COUNT(A.A_SYTSK_ID) DATA_COUNT ";

    /**
     * システム警報試験検索用FROM句以降のSQL文です。
     */
    private static final String FROM_SYSALARM_SQL = " FROM "
            + " E_SYS_SIKEN A, "    // システムアラーム試験
            + " E_KIKIBILL B1,"
            + " E_MULTIPURP_CODE B2,"
            + " E_SITEN     B, "    // エリア
            + " E_EIGYO     C, "    // 県域
            + " E_SC        D, "    // サービスセンタ
            + " E_XFER      F, "    // 情報転送装置
            + " E_SISNKAI   G, "    // 資産管理会社（装置）
            + " E_SISNJGSH  H, "    // 資産管理事業所
            + " E_SISNKAI   I, "    // 資産管理会社（ビル）
            + " E_MULTIPURP_CODE J, "
            + " E_MULTIPURP_CODE K, "
            + " E_MULTIPURP_CODE L "
            + " WHERE B.A_SITEN_RID(+)    = A.A_SITEN_RID "         // エリア履歴ID
            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "         // 県域履歴ID
            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "            // サービスセンタ履歴ID
            + " AND   B1.A_BILL_RID(+) = A.A_BILL_RID"
            + " AND   B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "'"
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD"
            + " AND   F.A_XFER_RID(+)     = A.A_XFER_RID "          // 装置履歴ID
            + " AND   G.A_SISNKAI_RID(+)  = A.A_SISNKAI_SO_RID "    // 設備資産管理会社履歴ID
            + " AND   H.A_SISNJGSH_RID(+) = A.A_SISNJGSH_RID "      // 資産管理事業所履歴ID
            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID "    // ビル資産管理会社履歴ID
            + " AND   J.A_CODE_PROP(+)    = TO_CHAR(A.A_SIKENKM_CD) "        // 試験結果（Ｍ系）ＣＤ
            + " AND   J.A_MULTCODE_ID(+)  = '" + MultipurpCodeManager.TEST_RESULT + "' "
            + " AND   K.A_CODE_PROP(+)    = TO_CHAR(A.A_SIKENKB_CD) "        // 試験結果（Ｂ系）ＣＤ
            + " AND   K.A_MULTCODE_ID(+)  = '" + MultipurpCodeManager.TEST_RESULT + "' "
            + " AND   L.A_CODE_PROP(+)    = A.A_ERROR_CD "          // エラーＣＤ
            + " AND   L.A_MULTCODE_ID(+)  = '" + MultipurpCodeManager.TEST_STATUS + "' "
            + " AND   A.A_JYOTAISBT_FLG   = " + JyotaiSbtFlgConstants.FIN + " "; // 状態識別フラグ = １（完了）

    /**
     * 警報履歴件数取得用SELECT句のSQL文です。
     */
    private static final String SELECT_ALARM_HIS_COUNT_SQL = "SELECT " + KEIHOR_SERCH_HINT
            + " COUNT(A.A_KEIHO_ID) DATA_COUNT ";


    /**
     * 警報履歴検索用FROM句のSQLです。
     */
    private static final String FROM_ALARM_HIS_PAIR_SQL =
              ", E_KEIHOR    AA"; // 警報履歴

    /**
     * 警報履歴検索用FROM句以降のSQL文です。
     */
    private static final String FROM_ALARM_HIS_SQL = " FROM "
            + " E_KEIHOR    A, " // 警報履歴
            + " E_SITEN     B, " // エリア
            + " E_EIGYO     C, " // 県域
            + " E_SC        D, " // サービスセンタ
            + " E_SISNKAI   G, " // 資産管理会社（装置）
            + " E_SISNJGSH  H, " // 資産管理事業所
            + " E_SISNKAI   I, " // 資産管理会社（ビル）
            + " E_USERKBN   U, " // ユーザ区分
            + " E_KIKAKU    Y, " // 警報確認
            + " E_TERM      Z, " // 端末管理
            + " E_XFER       P1, " // 情報転送装置
            + " E_XFERUNIT   P2, " // 情報転送装置ユニット
            + " E_CENTER_DIV P3, " // センタ接続装置
            + " E_KANNIRE    P4, " // 簡易RE
            + " E_KIKIBILL B1, "        // ビル
            + " E_MULTIPURP_CODE B2, "  // 汎用コード
            + " E_MULTIPURP_CODE B3, "
            + " E_SOTI F1, "            // 監視装置
            + " E_SOTIGN F2, "          // 装置郡
            + " E_SOTISBT F3, "         // 装置種別郡
            + " ("
            + " SELECT " + KEIHOR_SERCH_TIDEN_HINT
            + " MAX(T1.A_TAIOU_ID) AS A_TAIOU_ID, "
            + " T1.A_TIDEN_GEIN_CD AS A_TIDEN_GEIN_CD, "
            + " T2.A_TIDEN_GEIN_CD AS A_TIDEN_GEIN_CD_T, "
            + " DECODE(T2.A_TIDEN_GEIN_CD, NULL, DECODE(T1.A_TIDEN_GEIN_CD, NULL, "
            + " '" + STR_NULL + "', '" + STR_NO_DATA + "'), T2.A_TIDEN_GEIN) AS A_TIDEN_GEIN, "
            + " T1.A_KEIHO_ID "
            + " FROM "
            + " E_TAIOU T1, "
            + " E_TIDEN_GAIN T2, "
            + " E_KEIHOR A "
            + " WHERE T1.A_TIDEN_GEIN_CD = T2.A_TIDEN_GEIN_CD(+) ";

    /**
     * 警報履歴検索用FROM句以降のSQL文です。
     */
    private static final String FROM_ALARM_HIS_TIDEN_SQL = ""
            + " AND T1.A_KEIHO_ID = A.A_KEIHO_ID "
            + "    GROUP BY T1.A_TIDEN_GEIN_CD, "
            + "      T2.A_TIDEN_GEIN_CD, "
            + "      T2.A_TIDEN_GEIN, "
            + "      T1.A_KEIHO_ID) T  ";

    /**
     * 警報履歴検索用FROM句以降のSQL文です。
     */
    private static final String WHERE_ALARM_HIS_SQL =
              " WHERE B.A_SITEN_RID(+)    = A.A_SITEN_RID "         // エリア履歴ID
            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "         // 県域履歴ID
            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "            // サービスセンタ履歴ID
            + " AND B1.A_BILL_RID(+) = A.A_BILL_RID "
            + " AND B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "' "
            + " AND TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD"
            + " AND F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID "
            + " AND F1.A_SOTI_ID(+) = A.A_SOTI_ID "
            + " AND F2.A_SOTIGN_CD(+) = F1.A_SOTIGN_CD "
            + " AND F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD "
            + " AND   G.A_SISNKAI_RID(+)  = A.A_SISNKAI_SO_RID "    // 設備資産管理会社履歴ID
            + " AND   H.A_SISNJGSH_RID(+) = A.A_SISNJGSH_RID "      // 資産管理事業所履歴ID
            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID "    // ビル資産管理会社履歴ID
            + " AND   T.A_KEIHO_ID(+)     = A.A_KEIHO_ID "          // 警報ID
            + " AND   P1.A_XFER_RID(+)       = A.A_KSOUCHI_RID "    // 情報転送装置履歴ID
            + " AND   P1.A_XFER_ID(+)        = A.A_SOTI_ID "        // 情報転送装置ID
            + " AND   P2.A_XFERUNIT_RID(+)   = A.A_KSOUCHI_RID "    // 情報転送装置ユニット履歴ID
            + " AND   P2.A_XFERUNIT_ID(+)    = A.A_SOTI_ID "        // 情報転送装置ユニットID
            + " AND   P3.A_CENTER_DIV_RID(+) = A.A_KSOUCHI_RID "    // センタ接続装置履歴ID
            + " AND   P3.A_CENTER_DIV_ID(+)  = A.A_SOTI_ID "        // センタ接続装置ID
            + " AND   P4.A_KANNIRE_RID(+)    = A.A_KSOUCHI_RID "    // 簡易RE履歴ID
            + " AND   P4.A_KANNIRE_ID(+)     = A.A_SOTI_ID "        // 簡易REID
            + " AND   Y.A_KEIHO_ID(+)        = A.A_KEIHO_ID "       // 警報ID
            + " AND Z.A_USERKBN_CD(+) = Y.A_USERKBN_CD "            // ユーザ区分ＣＤ
            + " AND Z.A_TERM_ID(+) = NVL(Y.A_TERM_ID, ' ') "        // 端末管理ＩＤ
            + " AND U.A_USERKBN_CD(+) = Y.A_USERKBN_CD ";           // ユーザ区分ＣＤ

    /**
     * 警報履歴検索用FROM句以降のSQLです。
     */
    private static final String WHERE_ALARM_PAIR_HIS_SQL =
              " WHERE A.A_HE_HU_FLG = '" + HeHuFlgConstants.GENERATING + "' " // 発生・復旧フラグが１(発生)
            + " AND   B.A_SITEN_RID(+)    = A.A_SITEN_RID "     // エリア履歴ID
            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "     // 県域履歴ID
            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "        // サービスセンタ履歴ID
            + " AND   B1.A_BILL_RID(+) = A.A_BILL_RID "
            + " AND   B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "' "
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD"
            + " AND   F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID "
            + " AND   F1.A_SOTI_ID(+) = A.A_SOTI_ID "
            + " AND   F2.A_SOTIGN_CD(+) = F1.A_SOTIGN_CD "
            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD "
            + " AND   G.A_SISNKAI_RID(+)  = A.A_SISNKAI_SO_RID "    // 設備資産管理会社履歴ID
            + " AND   H.A_SISNJGSH_RID(+) = A.A_SISNJGSH_RID "      // 資産管理事業所履歴ID
            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID "    // ビル資産管理会社履歴ID
            + " AND   T.A_KEIHO_ID(+)     = A.A_KEIHO_ID "          // 警報ID
            + " AND   P1.A_XFER_RID(+)       = A.A_KSOUCHI_RID "    // 情報転送装置履歴ID
            + " AND   P1.A_XFER_ID(+)        = A.A_SOTI_ID "        // 情報転送装置ID
            + " AND   P2.A_XFERUNIT_RID(+)   = A.A_KSOUCHI_RID "    // 情報転送装置ユニット履歴ID
            + " AND   P2.A_XFERUNIT_ID(+)    = A.A_SOTI_ID "        // 情報転送装置ユニットID
            + " AND   P3.A_CENTER_DIV_RID(+) = A.A_KSOUCHI_RID "    // センタ接続装置履歴ID
            + " AND   P3.A_CENTER_DIV_ID(+)  = A.A_SOTI_ID "        // センタ接続装置ID
            + " AND   P4.A_KANNIRE_RID(+)    = A.A_KSOUCHI_RID "    // 簡易RE履歴ID
            + " AND   P4.A_KANNIRE_ID(+)     = A.A_SOTI_ID "        // 簡易REID
            + " AND   Y.A_KEIHO_ID(+)        = A.A_KEIHO_ID "       // 警報ID
            + " AND   Z.A_USERKBN_CD(+) = Y.A_USERKBN_CD "
            + " AND   Z.A_TERM_ID(+) = NVL(Y.A_TERM_ID, ' ') "      // 端末管理ＩＤ
            + " AND   U.A_USERKBN_CD(+) = Y.A_USERKBN_CD "          // ユーザ区分ＣＤ
            + " AND   A.A_RECV_ID = AA.A_KEIHO_ID(+)";              // 復旧警報ID

    /**
     * 警報マスク履歴数取得用SELECT句のSQL文です。
     */
    private static final String SELECT_ALARMMASK_COUNT_HIS_SQL = "SELECT " + ALARMMASK_SERCH_HINT
           + " COUNT(A.A_KEIHO_MASK_RID) DATA_COUNT ";


    /**
     * 警報マスク履歴検索用FROM句以降のSQL文です。
     */
    private static final String FROM_ALARMMASK_HIS_SQL = " FROM "
            + " E_KEIHO_MSKR    A, " // 警報マスク履歴
            + " E_SITEN         B, " // エリア
            + " E_KIKIBILL B1, "
            + " E_MULTIPURP_CODE B2, "
            + " E_EIGYO         C, " // 県域
            + " E_SC            D, " // サービスセンタ
            + " E_SISNKAI       G, " // 資産管理会社（装置）
            + " E_SISNKAI       I, " // 資産管理会社（ビル）
            + " E_SOTI F1, "
            + " E_SOTIGN F2, "
            + " E_SOTISBT F3 "
            + " WHERE B.A_SITEN_RID(+)    = A.A_SITEN_RID "         // エリア履歴ID
            + " AND   B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "' "
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD "
            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "         // 県域履歴ID
            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "            // サービスセンタ履歴ID
            + " AND   B1.A_BILL_RID(+) = A.A_BILL_RID "
            + " AND   F2.A_SOTIGN_CD(+) = F1.A_SOTIGN_CD "
            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD "
            + " AND   F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID "
            + " AND   G.A_SISNKAI_RID(+)  = A.A_SISNKAI_SO_RID "    // 設備資産管理会社履歴ID
            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID ";   // ビル資産管理会社履歴ID

    /**
     * 操作履歴数取得用SELECT句のSQL文です。(アラーム通知)
     */

    private static final String SELECT_EVENT_HIS_COUNT_SQL = "SELECT " + SUPPORT_EVENT_HIS_SERCH_HINT
             + " COUNT(A.A_EVENT_SBT) DATA_COUNT ";

    /**
     * 操作履歴検索用FROM句以降のSQL文です。
     */
    private static final String FROM_EVENT_HIS_SQL = " FROM "
            + " E_EVENT     A, " // 操作履歴
            + " E_SITEN     B, " // エリア
            + " E_KIKIBILL B1,"
            + " E_MULTIPURP_CODE B2,"
            + " E_EIGYO     C, " // 県域
            + " E_SC        D, " // サービスセンタ
            + " E_SOTI F1,"
            + " E_SOTIGN F2,"
            + " E_SOTISBT F3,"
            + " E_SISNKAI   G, " // 資産管理会社（設備）
            + " E_SISNJGSH  H, " // 資産管理事業所
            + " E_SISNKAI   I, " // 資産管理会社（ビル）
            + " E_XFER       L1, " // 情報転送装置
            + " E_XFERUNIT   L2, " // 情報転送装置ユニット
            + " E_CENTER_DIV L3, " // センタ接続装置
            + " E_KANNIRE    L4 " // 簡易RE
            + " WHERE B.A_SITEN_RID(+)       = A.A_SITEN_RID "         // エリア履歴ID
            + " AND   B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "'"
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD"
            + " AND   C.A_EIGYO_RID(+)       = A.A_EIGYO_RID "         // 県域履歴ID
            + " AND   D.A_SC_RID(+)          = A.A_SC_RID "            // サービスセンタ履歴ID
            + " AND   B1.A_BILL_RID(+)        = A.A_BILL_RID "          // ビルID履歴ID
            + " AND   F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID"
            + " AND   F1.A_SOTI_ID(+) = A.A_SOTI_ID"
            + " AND   F2.A_SOTIGN_CD(+) = F1.A_SOTIGN_CD"
            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD"
            + " AND   G.A_SISNKAI_RID(+)     = A.A_SISNKAI_SO_RID "    // 設備資産管理会社履歴ID
            + " AND   H.A_SISNJGSH_RID(+)    = A.A_SISNJGSH_RID "      // 資産管理事業所履歴ID
            + " AND   I.A_SISNKAI_RID(+)     = A.A_SISNKAI_BK_RID "    // ビル資産管理会社履歴ID
            + " AND   L1.A_XFER_RID(+)       = A.A_KSOUCHI_RID "       // 情報転送装置履歴ID
            + " AND   L1.A_XFER_ID(+)        = A.A_SOTI_ID "           // 情報転送装置ID
            + " AND   L2.A_XFERUNIT_RID(+)   = A.A_KSOUCHI_RID "       // 情報転送装置ユニット履歴ID
            + " AND   L2.A_XFERUNIT_ID(+)    = A.A_SOTI_ID "           // 情報転送装置ユニットID
            + " AND   L3.A_CENTER_DIV_RID(+) = A.A_KSOUCHI_RID "       // センタ接続装置履歴ID
            + " AND   L3.A_CENTER_DIV_ID(+)  = A.A_SOTI_ID "           // センタ接続装置ID
            + " AND   L4.A_KANNIRE_RID(+)    = A.A_KSOUCHI_RID "       // 簡易RE履歴ID
            + " AND   L4.A_KANNIRE_ID(+)     = A.A_SOTI_ID ";          // 簡易REID

    /**
     * 一般遠隔制御数取得用SELECT句のSQL文です。
     */
    private static final String SELECT_GENERAL_CONTR_COUNT_SQL = "SELECT " + GENERAL_CONTR_SERCH_HINT
            + " COUNT(A.A_ENKSE_ID) DATA_COUNT ";

    /**
     * 一般遠隔制御検索用FROM句以降のSQL文です。
     */
    private static final String FROM_GENERAL_CONTR_SQL = " FROM "
            + " E_REMCONTL  A, " // 遠隔制御設定
            + " E_SITEN     B, " // エリア
            + " E_KIKIBILL B1, "
            + " E_MULTIPURP_CODE B2, "
            + " E_EIGYO     C, " // 県域
            + " E_SC        D, " // サービスセンタ
            + " E_SOTI F1,"
            + " E_SOTIGN F2,"
            + " E_SOTISBT F3,"
            + " E_SISNKAI   G, " // 資産管理会社（装置）
            + " E_SISNJGSH  H, " // 資産管理事業所
            + " E_SISNKAI   I, " // 資産管理会社（ビル）
            + " E_IPAN_REMCONTL_K X1,"  // 一般遠隔制御
            + " E_UNREMCONTL X2,"       // 制御不可情報
            + " E_ERROR X3,"            // エラー
            + "E_MULTIPURP_CODE U "     // 汎用コードマスタ
            + " WHERE B.A_SITEN_RID(+)    = A.A_SITEN_RID "         // エリア履歴ID
            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "         // 県域履歴ID
            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "            // サービスセンタ履歴ID
            + " AND   B1.A_BILL_RID(+) = A.A_BILL_RID"
            + " AND   B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "'"
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD"
            + " AND   F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID"
            + " AND   F2.A_SOTIGN_CD(+) = F1.A_SOTIGN_CD"
            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD"
            + " AND   G.A_SISNKAI_RID(+)  = A.A_SISNKAI_SO_RID "    // 設備資産管理会社履歴ID
            + " AND   H.A_SISNJGSH_RID(+) = A.A_SISNJGSH_RID "      // 資産管理事業所履歴ID
            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID "    // ビル資産管理会社履歴ID
            + " AND TO_NUMBER(U.A_CODE_PROP(+)) = A.A_DIV_SBT_FLG "
            + " AND U.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.DEVICE_NM + "' "
            + " AND X1.A_ENKSE_ID(+) = A.A_ENKSE_ID"
            + " AND X1.A_ERROR_CD = X3.A_ERROR_CD(+)"
            + " AND X1.A_SEIGYOFUKAINFO_CD = X2.A_SEIGYOFUKAINFO_CD(+)";

    /**
     * ＭＡＣＳ空調制御数取得用SELECT句のSQL文です。
     */
    private static final String SELECT_MACS_CONTR_COUNT_SQL = "SELECT " + SUPPORT_MACS_CONTR_SERCH_HINT
             + " COUNT(Y.A_MACS_SEIGYOS_ID) DATA_COUNT ";

    /**
     * ＭＡＣＳ空調制御検索用FROM句以降のSQL文です。
     */
    private static final String FROM_MACS_CONTR_SQL = " FROM "
            + " E_REMCONTL          A, " // 遠隔制御設定
            + " E_SITEN             B, " // エリア
            + " E_KIKIBILL          B1, "
            + " E_MULTIPURP_CODE    B2,"
            + " E_EIGYO             C, " // 県域
            + " E_SC                D, " // サービスセンタ
            + " E_SOTI              F1, "
            + " E_SOTIGN            F2, "
            + " E_SOTISBT           F3, "
            + " E_SISNKAI           G, " // 資産管理会社（装置）
            + " E_SISNJGSH          H, " // 資産管理事業所
            + " E_SISNKAI           I, " // 資産管理会社（ビル）
            + " E_MACS_REMCONTL_S   Y, " // ＭＡＣＳ空調遠隔制御設定
            + " E_MACS_REMCONTL_K   X1, "
            + " E_UNREMCONTL        X2, "
            + " E_ERROR             X3, "
            + " E_MULTIPURP_CODE U "
            + " WHERE B.A_SITEN_RID(+)    = A.A_SITEN_RID "             // エリア履歴ID
            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "             // 県域履歴ID
            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "                // サービスセンタ履歴ID
            + " AND   B1.A_BILL_RID(+) = A.A_BILL_RID"
            + " AND   B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "'"
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD"
            + " AND   F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID"
            + " AND   F2.A_SOTIGN_CD(+) = F1.A_SOTIGN_CD"
            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD"
            + " AND   G.A_SISNKAI_RID(+)  = A.A_SISNKAI_SO_RID "        // 設備資産管理会社履歴ID
            + " AND   H.A_SISNJGSH_RID(+) = A.A_SISNJGSH_RID "          // 資産管理事業所履歴ID
            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID "        // ビル資産管理会社履歴ID
            + " AND TO_NUMBER(U.A_CODE_PROP(+)) = A.A_DIV_SBT_FLG "     // デバイス識別フラグ
            + " AND U.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.DEVICE_NM + "' "
            + " AND   A.A_ENKSE_ID        = Y.A_ENKSE_ID "              // 遠隔制御ID
            + " AND   X1.A_MACS_SEIGYOS_ID(+) = Y.A_MACS_SEIGYOS_ID"
            + " AND   X1.A_ERROR_CD = X3.A_ERROR_CD(+)"
            + " AND   X1.A_SEIGYOFUKAINFO_CD = X2.A_SEIGYOFUKAINFO_CD(+)";

    /**
     * 連絡・情報配信履歴数取得用SELECT句のSQL文です。
     */
    private static final String SELECT_CONTACT_HIS_COUNT_SQL = "SELECT " + CONTACT_HIS_SERCH_HINT
            + " COUNT(Y.A_REN_HAISN_ID) DATA_COUNT ";

    /**
     * 連絡・情報配信履歴検索用FROM句以降のSQL文です。
     */
    private static final String FROM_CONTACT_HIS_SQL = " FROM "
            + " E_REN_HAISN_S Y,"       // 連絡情報配信履歴
            + " E_REN_HAISN X,"         // 連絡情報配信
            + " E_KEIHOR        A, "    // 警報履歴
            + " E_SITEN         B, "    // エリア
            + " E_KIKIBILL B1,"         // ビル
            + " E_MULTIPURP_CODE B2,"   // 汎用コード
            + " E_EIGYO         C, "    // 県域
            + " E_SC            D, "    // サービスセンタ
            + " E_SOTI F1,"
            + " E_SOTIGN F2,"
            + " E_SOTISBT F3,"
            + " E_SISNKAI       G, "    // 資産管理会社（装置）
            + " E_SISNJGSH      H, "    // 資産管理事業所
            + " E_SISNKAI       I, "    // 資産管理会社（ビル）
            + " E_XFER          P1, "    // 情報転送装置
            + " E_XFERUNIT      P2, "    // 情報転送装置ユニット
            + " E_CENTER_DIV    P3, "    // センタ接続装置
            + " E_KANNIRE       P4, "    // 簡易RE
            + " E_MULTIPURP_CODE O, "
            + " E_MULTIPURP_CODE Q, "
            + " E_MULTIPURP_CODE R, "
            + " E_MULTIPURP_CODE S "
            + " WHERE B.A_SITEN_RID(+)    = A.A_SITEN_RID "         // エリア履歴ID
            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "         // 県域履歴ID
            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "            // サービスセンタ履歴ID
            + " AND   B1.A_BILL_RID(+) = A.A_BILL_RID"
            + " AND   B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "'"
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD"
            + " AND   F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID"
            + " AND   F1.A_SOTI_ID(+) = A.A_SOTI_ID"
            + " AND   F2.A_SOTIGN_CD(+) = F1.A_SOTIGN_CD"
            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD"
            + " AND   G.A_SISNKAI_RID(+)  = A.A_SISNKAI_SO_RID "    // 設備資産管理会社履歴ID
            + " AND   H.A_SISNJGSH_RID(+) = A.A_SISNJGSH_RID "      // 資産管理事業所履歴ID
            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID "    // ビル資産管理会社履歴ID
            + " AND   Y.A_KEIHO_ID        = A.A_KEIHO_ID(+) "       // 警報ID
            + " AND   X.A_REN_HAISN_ID    = Y.A_REN_HAISN_ID "      // 連絡先表示管理ＩＤ
            + " AND   TO_NUMBER(O.A_CODE_PROP(+)) = Y.A_RENRAKU_KEKA "  // 連絡結果
            + " AND   O.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.CONTACT_RESULT + "' "
            + " AND   TO_NUMBER(Q.A_CODE_PROP(+)) = Y.A_SOSHIN_CD "     // 送信手段ＣＤ
            + " AND   Q.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.SEND_MEANS + "' "
            + " AND   TO_NUMBER(R.A_CODE_PROP(+)) = Y.A_AUTO_KBN_CD "   // 自動／手動区分ＣＤ
            + " AND   R.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.MOVEMENT_DIV + "' "
            + " AND   TO_NUMBER(S.A_CODE_PROP(+)) = Y.A_REN_HAISN_SBT " // 連絡・情報配信種別
            + " AND   S.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.REN_HAISN_SBT + "' "
            + " AND   P1.A_XFER_RID(+)       = A.A_KSOUCHI_RID "    // 情報転送装置履歴ID
            + " AND   P1.A_XFER_ID(+)        = A.A_SOTI_ID "        // 情報転送装置ID
            + " AND   P2.A_XFERUNIT_RID(+)   = A.A_KSOUCHI_RID "    // 情報転送装置ユニット履歴ID
            + " AND   P2.A_XFERUNIT_ID(+)    = A.A_SOTI_ID "        // 情報転送装置ユニットID
            + " AND   P3.A_CENTER_DIV_RID(+) = A.A_KSOUCHI_RID "    // センタ接続装置履歴ID
            + " AND   P3.A_CENTER_DIV_ID(+)  = A.A_SOTI_ID "        // センタ接続装置ID
            + " AND   P4.A_KANNIRE_RID(+)    = A.A_KSOUCHI_RID "    // 簡易RE履歴ID
            + " AND   P4.A_KANNIRE_ID(+)     = A.A_SOTI_ID ";       // 簡易REID

    /**
     * 対応基本数取得用SELECT句のSQL文です。
     */

    private static final String SELECT_SUPPORT_BASIC_COUNT_SQL = "SELECT " + TAIO_BASIC_HINT
              + " COUNT(A.A_TAIOU_ID) DATA_COUNT ";


    /**
     * 対応基本検索用FROM句以降のSQL文です。
     */
    private static final String FROM_SUPPORT_BASIC_SQL = " FROM "
            + " E_TAIOU         A, " // 対応基本
            + " E_SITEN         B, " // エリア
            + " E_KIKIBILL      B1,"  // ビル
            + " E_MULTIPURP_CODE B2," // 汎用コードマスタ
            + " E_EIGYO         C, " // 県域
            + " E_SC            D, " // サービスセンタ
            + " E_SOTI          F1," // 監視装置
            + " E_SOTIGN        F2," // 装置群
            + " E_SOTISBT       F3," // 装置種別群
            + " E_SISNKAI       I, " // 資産管理会社（ビル）
            + " E_JOHOSBT       J, " // 情報種別
            + " E_JOHOKBN       K, " // 情報区分
            + " E_TAIO_JTI      L, " // 対応状態
            + " E_TAIYO_YSEN    M, " // 対応優先
            + " E_REN_END       N, " // 終報連絡状態
            + " E_ZEROHOU       O, " // ０報連絡状態
            + " E_REN_DEN       P, " // 電力会社連絡状態
            + " E_KAKETUKE_RE   Q, " // 駆付要請状態
            + " E_SYUURI        R, " // 修理措置状態
            + " E_EKNSA         S, " // 最終検査状態
            + " E_TIDEN_GAIN    T, " // 停電原因
            + " E_KAKETUKE      U " // 駆付状態
            + " WHERE B.A_SITEN_RID(+)      = A.A_SITEN_RID "       // エリア履歴ID
            + " AND   C.A_EIGYO_RID(+)      = A.A_EIGYO_RID "       // 県域履歴ID
            + " AND   D.A_SC_RID(+)         = A.A_SC_RID "          // サービスセンタ履歴ID
            + " AND   B1.A_BILL_RID(+) = A.A_BILL_RID"
            + " AND   B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "'"
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD"
            + " AND   F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID"
            + " AND   F1.A_SOTI_ID(+) = A.A_SOTI_ID"
            + " AND   F2.A_SOTIGN_CD(+) = F1.A_SOTIGN_CD"
            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD"
            + " AND   I.A_SISNKAI_RID(+)    = A.A_SISNKAI_BK_RID "  // ビル資産管理会社履歴ID
            + " AND   J.A_JOHOSBT_CD(+)     = A.A_JOHOSBT_CD "      // 情報種別ＣＤ
            + " AND   K.A_JOHOKBN_CD(+)     = A.A_JOHOKBN_CD "      // 情報区分ＣＤ
            + " AND   L.A_TAIOU_JYOUTAI(+)  = A.A_TAIOU_JYOUTAI "   // 対応状態ＣＤ
            + " AND   M.A_TAIOU_YUSEN_CD(+) = A.A_TAIOU_YUSEN_CD "  // 対応優先ＣＤ
            + " AND   N.A_REN_END_CD(+)     = A.A_REN_END_CD "      // 終報連絡状態ＣＤ
            + " AND   O.A_ZEROHOU_CD(+)     = A.A_ZEROHOU_CD "      // ０報連絡状態ＣＤ
            + " AND   P.A_REN_DEN_CD(+)     = A.A_REN_DEN_CD "      // 電力会社連絡状態ＣＤ
            + " AND   Q.A_KAKETUKE_RE_CD(+) = A.A_KAKETUKE_RE_CD "  // 駆付要請状態ＣＤ
            + " AND   R.A_SYUURI_CD(+)      = A.A_SYUURI_CD "       // 修理措置状態ＣＤ
            + " AND   S.A_EKNSA_CD(+)       = A.A_EKNSA_CD "        // 最終検査状態ＣＤ
            + " AND   T.A_TIDEN_GEIN_CD(+)  = A.A_TIDEN_GEIN_CD "   // 停電原因CD
            + " AND   U.A_KAKETUKE_CD(+)    = A.A_KAKETUKE_CD ";    // 駆付状態CD

    /**
     * 対応履歴数取得用SELECT句のSQL文です。
     */

    private static final String SELECT_SUPPORT_HIST_COUNT_SQL = "SELECT " + SUPPORT_HIST_HINT
            + " COUNT(A.A_TAIOU_RID) DATA_COUNT ";

    /**
     * 対応履歴検索用FROM句以降のSQL文です。
     */
    private static final String FROM_SUPPORT_HIST_SQL = " FROM "
            + " E_TAIOUR        A, " // 対応履歴
            + " E_SITEN         B, " // エリア
            + " E_KIKIBILL      B1, " // ビル
            + " E_MULTIPURP_CODE B2,"
            + " E_EIGYO         C, " // 県域
            + " E_SC            D, " // サービスセンタ
            + " E_SOTI          F1, " // 監視装置
            + " E_SOTIGN        F2, " // 装置郡
            + " E_SOTISBT       F3, " // 装置種別郡
            + " E_SISNKAI       I, " // 資産管理会社（ビル）
            + " E_TAIOU         J, " // 対応基本
            + " E_TAIO_KBN      K, " // 対応区分
            + " E_REN_HAISN_S   R, " // 連絡・情報配信履歴
            + " E_MULTIPURP_CODE O,"
            + " E_MULTIPURP_CODE Q,"
            + " E_MULTIPURP_CODE S"
            + " WHERE B.A_SITEN_RID(+)    = A.A_SITEN_RID "         // エリア履歴ID
            + " AND   B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "'"
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD  "
            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "         // 県域履歴ID
            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "            // サービスセンタ履歴ID
            + " AND   B1.A_BILL_RID(+)      = A.A_BILL_RID "        // ビルID履歴ID
            + " AND   F1.A_KSOUCHI_RID(+)   = A.A_KSOUCHI_RID "     // 装置履歴ID
            + " AND   F2.A_SOTIGN_CD(+)     = F1.A_SOTIGN_CD "      // 監視装置ID
            + " AND   F3.A_SOTISBT_CD(+)    = F1.A_SOTISBT_CD "     // 監視装置ID
            + " AND   F1.A_SOTI_ID(+)       = A.A_SOTI_ID "         // 監視装置ID
            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID "    // ビル資産管理会社履歴ID
            + " AND   J.A_TAIOU_ID(+)     = A.A_TAIOU_ID "          // 対応基本ＩＤ
            + " AND   K.A_TAIOU_KBN(+)    = A.A_TAIOU_KBN "         // 情報区分ＣＤ
            + " AND TO_NUMBER(O.A_CODE_PROP(+)) = A.A_RENRAKU_KEKA" // 連絡結果
            + " AND O.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.CONTACT_RESULT + "'"
            + " AND TO_NUMBER(Q.A_CODE_PROP(+)) = A.A_RENRAKUS_CD"  // 連絡手段ＣＤ
            + " AND Q.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.SEND_MEANS + "'"
            + " AND R.A_REN_HAISN_S_ID(+) = A.A_REN_HAISN_S_ID"     // 連絡・情報配信履歴ＩＤ
            + " AND TO_NUMBER(S.A_CODE_PROP(+)) = A.A_HE_HU_FLG"    // 発生・復旧フラグ
            + " AND S.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.GEN_REST_KBN + "'";

    /**
     * 対応基本＋対応履歴数取得用SELECT句のSQL文です。
     */
    private static final String SELECT_BASIC_SUPPORT_HIST_COUNT_SQL = "SELECT " + BASIC_SUPPORT_HIST_HINT
            + " COUNT(A.A_TAIOU_RID) DATA_COUNT ";

    /**
     * 対応基本＋対応履歴検索用FROM句以降のSQL文です。
     */
    private static final String FROM_BASIC_SUPPORT_HIST_SQL = " FROM "
            + " E_TAIOUR        A, " // 対応履歴
            + " E_SITEN         B, " // エリア
            + " E_KIKIBILL      B1," // ビル
            + " E_MULTIPURP_CODE B2," // 汎用コードマスタ
            + " E_EIGYO         C, " // 県域
            + " E_SC            D, " // サービスセンタ
            + " E_SOTI          F1," // 監視装置
            + " E_SOTIGN        F2," // 装置群
            + " E_SOTISBT       F3," // 装置種別群
            + " E_SISNJGSH      H, " // 資産管理事業所
            + " E_SISNKAI       I, " // 資産管理会社（ビル）
            + " E_TAIOU         J, " // 対応基本
            + " E_TAIO_KBN      K, " // 対応区分
            + " E_REN_HAISN_S   R, " // 連絡・情報配信履歴
            + " E_SOTI          T, " // 監視装置２
            + " E_MULTIPURP_CODE O,"
            + " E_MULTIPURP_CODE Q,"
            + " E_MULTIPURP_CODE S"
            + " WHERE B.A_SITEN_RID(+)    = A.A_SITEN_RID "         // エリア履歴ID
            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "         // 県域履歴ID
            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "            // サービスセンタ履歴ID
            + " AND B1.A_BILL_RID(+) = A.A_BILL_RID"                // ビルID履歴ID
            + " AND B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "'"
            + " AND TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD"
            + " AND F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID"          // 装置履歴ID
            + " AND F1.A_SOTI_ID(+) = A.A_SOTI_ID"                  // 監視装置ID
            + " AND F2.A_SOTIGN_CD(+) = F1.A_SOTIGN_CD"
            + " AND F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD"
            + " AND   H.A_SISNJGSH_RID(+) = A.A_SISNJGSH_RID "      // 資産管理事業所履歴ID
            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID "    // ビル資産管理会社履歴ID
            + " AND   J.A_TAIOU_ID     = A.A_TAIOU_ID "          // 対応基本ＩＤ
            + " AND   K.A_TAIOU_KBN(+)    = A.A_TAIOU_KBN "         // 情報区分ＣＤ
            + " AND TO_NUMBER(O.A_CODE_PROP(+)) = A.A_RENRAKU_KEKA" // 連絡結果
            + " AND O.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.CONTACT_RESULT + "'"
            + " AND TO_NUMBER(Q.A_CODE_PROP(+)) = A.A_RENRAKUS_CD"  // 連絡手段ＣＤ
            + " AND Q.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.SEND_MEANS + "'"
            + " AND R.A_REN_HAISN_S_ID(+) = A.A_REN_HAISN_S_ID"     // 連絡・情報配信履歴ＩＤ
            + " AND TO_NUMBER(S.A_CODE_PROP(+)) = A.A_HE_HU_FLG"    // 発生・復旧フラグ
            + " AND S.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.GEN_REST_KBN + "'"
            + " AND   T.A_SOTI_ID(+)      = J.A_SOTI_ID"            // 監視装置ＩＤ
            + " AND   T.A_KSOUCHI_RID(+)  = J.A_KSOUCHI_RID";       // 監視装置履歴ＩＤ


    /**
     * しきい値検索時追加用FROM句のSQL文です。
     */
    private static final String FROM_SIKI_VALUE_SQL = ","
            + " E_KIKEISOKUR K1, "      // 警報計測値履歴
            + " E_SETTEI_SBT K2, "      // 設定値識別
            + " E_TIME_SIKI L1, "       // 時間しきい値履歴
            + " E_SETTEI_SBT L2, "      // 設定値識別
            + " E_SETTEI_SBT L3 ";      // 設定値識別

    /**
     * しきい値検索時追加用WHERE句のSQL文です。
     */
    private static final String WHERE_SIKI_VALUE_SQL =
              " AND K1.A_KEISOKU_GID(+) = A.A_KEISOKU_GID "       // 警報計測値グループID
            + " AND K2.A_SETTEISBT_CD(+) = K1.A_SETTEISBT_CD "    // 設定値識別ＣＤ
            + " AND B3.A_MULTCODE_ID(+) = '004006' "                 // 汎用コードＩＤ
            + " AND TO_NUMBER(B3.A_CODE_PROP(+)) = K1.A_SETTEI_JYOTAISBT_CD "     // 設定値状態識別ＣＤ
            + " AND L1.A_KEIHO_ID(+) = A.A_KEIHO_ID "             // 警報ID
            + " AND L2.A_SETTEISBT_CD(+) = L1.A_SETTEISBT_CD1 "   // 設定値識別ＣＤ１
            + " AND L3.A_SETTEISBT_CD(+) = L1.A_SETTEISBT_CD2 ";  // 設定値識別ＣＤ２

    /**
     * 診断情報リスト（警報履歴用）件数取得用のSQL文です。
     */
     private static final String SELECT_SINDAN_INFO_COUNT_SQL = "SELECT " + SINDAN_HINT
            + " COUNT(A.A_SINDAN_ID) DATA_COUNT  ";

    /**
     * 診断情報リスト（警報履歴用）検索用FROM句以降のSQL文です。
     */
    private static final String FROM_SINDAN_INFO_SQL = " FROM "

            + " E_SINDAN    A, "    // 診断
            + " E_KIKIBILL B1,"     // ビル
            + " E_MULTIPURP_CODE B2,"
            + " E_SITEN     B, "    // エリア
            + " E_EIGYO     C, "    // 県域
            + " E_SC        D, "    // サービスセンタ
            + " E_SISNKAI   G, "    // 資産管理会社（装置）
            + " E_SISNJGSH  H, "    // 資産管理事業所
            + " E_SISNKAI   I, "    // 資産管理会社（ビル）
            + " E_SOTI     F1, "    // 監視装置（親）
            + " E_SOTI     F2, "    // 監視装置（子）
            + " E_SOTIGN   S1, "    // 装置郡（親）
            + " E_SOTIGN   S2, "    // 装置群（子）
            + " E_SOTISBT  T1, "    // 装置種別群（親）
            + " E_SOTISBT  T2, "    // 装置種別郡（子）
            + " E_ERROR    X3  "    // エラーコード

            + " WHERE F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID "       // 監視装置履歴ＩＤ
            + " AND   F2.A_KSOUCHI_RID(+) = A.A_KO_SOTI_RID "       // 子監視装置履歴ＩＤ
            + " AND   G.A_SISNKAI_RID(+)  = A.A_SISNKAI_SO_RID "    // 資産管理会社履歴ＩＤ（装置）
            + " AND   H.A_SISNJGSH_RID(+) = A.A_SISNJGSH_RID "      // 資産管理事業所履歴ＩＤ
            + " AND   A.A_SIKIBETU_FLG      = '" + SikibetuFlgConstants.TROUBLE_CHECK + "' "; // 識別フラグ

    /**
     * 診断グループ識別取得（警報履歴用）検索用のSQL文です。
     */
    private static final String FROM_SINDAN_INFO_SQL2 = ""
            + " AND (A.A_SOTI_ID, A.A_KO_SOTI_ID, A.A_SHINDAN_G) IN (";

    /**
     * 診断グループ識別取得（警報履歴用）検索用のSQL文です。
     */
    private static final String FROM_SINDAN_INFO_SQL3 = ""
            + " AND   B.A_SITEN_RID(+)    = A.A_SITEN_RID "         // ブロック支店履歴ＩＤ
            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "         // 県域支店履歴ＩＤ
            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "            // サービスセンタ履歴ＩＤ
            + " AND   B1.A_BILL_RID(+)    = A.A_BILL_RID"           // ビル履歴ＩＤ
            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID "    // 資産管理会社履歴ＩＤ（ビル）
            + " AND   B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "'"
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD"
            + " AND   S1.A_SOTIGN_CD(+)  = F1.A_SOTIGN_CD"          // 装置群ＣＤ１（親）
            + " AND   T1.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD"         // 装置種別群ＣＤ１（親）
            + " AND   S2.A_SOTIGN_CD(+)  = F2.A_SOTIGN_CD"          // 装置群ＣＤ２（子）
            + " AND   T2.A_SOTISBT_CD(+) = F2.A_SOTISBT_CD"         // 装置種別郡ＣＤ２（子）
            + " AND   X3.A_ERROR_CD(+)   = A.A_ERROR_CD";           // エラーコード

    /**
     * 診断グループ識別取得（警報履歴用）検索用のSQL文です。
     */
    // CWII-1600 SI 変更行
     // private static final String SELECT_SINDANG_INFO_SQL = "SELECT " + SINDAN_SHINDANG_IN_HINT
    private static final String SELECT_SINDANG_INFO_SQL = "SELECT "
        + " INA.A_SOTI_ID,"
        + " INA.A_KO_SOTI_ID,"
        + " INA.A_SHINDAN_G "
        + " FROM "
        + " E_SINDAN    INA, " // 診断
        + " E_SISNKAI   ING, " // 資産管理会社（装置）
        + " E_SISNJGSH  INH, " // 資産管理事業所
        + " E_SOTI      INF1," // 監視装置
        + " E_SOTI      INF2 "

        + " WHERE INF1.A_KSOUCHI_RID (+) = INA.A_KSOUCHI_RID "          // 監視装置履歴ID
        + " AND   INF2.A_KSOUCHI_RID (+) = INA.A_KO_SOTI_RID "
        + " AND   ING.A_SISNKAI_RID  (+) = INA.A_SISNKAI_SO_RID "       // 設備資産管理会社履歴ID
        + " AND   INH.A_SISNJGSH_RID (+) = INA.A_SISNJGSH_RID "         // 資産管理事業所履歴ID
        + " AND   INA.A_SIKIBETU_FLG       = '" + SikibetuFlgConstants.TROUBLE_CHECK + "' "; // 識別フラグ


    /**
     * ＤＢタイムアウト値です。
     */
    private int queryTimeOut = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] システムアラーム試験検索結果の件数を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getSysAlarmTestListCount(DBConnection conn, EventHistorySrchReqBO req)
            throws SQLException {

        int intReturn = 0;
        ArrayList altSearch = new ArrayList();
        SComDBAccessBO bo = new SComDBAccessBO();

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(SELECT_SYSALARM_COUNT_SQL);

        // FROM句以降を設定
        query.append(FROM_SYSALARM_SQL);


        // 共通検索条件からSQLを作成します。
        query.append(commWhereSql(req, "A.A_SIKEN_YOKYU_DT", "A.A_SISNKAI_SO_CD",
                                    "A.A_XFER_ID", "", altSearch, false));
        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());

        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            Map wkMap = (Map) resultList.get(0);
            intReturn = transObj2Int(wkMap.get("DATA_COUNT"));
        }

        if (MHH.isDebug()) {
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("システムアラーム試験カウント:" +  bo.getResultList());
        }
        return intReturn;
    }


    /**
     * <p>[概 要] 警報履歴検索結果の件数を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getAlarmHistoryListCount(DBConnection conn, EventHistorySrchReqBO req)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        int intReturn = 0;
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // CWIII-1252 変更開始
        // // SQL文を生成します。
        //String selectSql = null;
        // // 追加
        //String fromSql = null;
        // 
        //if (req.getBillId() != null) {
        //    selectSql = SELECT_ALARM_HIS_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_KEIHOR_N2);
        //
        //    fromSql = FROM_ALARM_HIS_SQL.replaceAll(REPLACE_STRING, INDEX_E_KEIHOR_N2);
        //} else {
        //    selectSql = SELECT_ALARM_HIS_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_KEIHOR_N1);
        //
        //    fromSql = FROM_ALARM_HIS_SQL.replaceAll(REPLACE_STRING, INDEX_E_KEIHOR_N1);
        //}
        //StringBuffer query = new StringBuffer(selectSql);
        //
        // FROM句以降を設定
        //query.append(fromSql);

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(SELECT_ALARM_HIS_COUNT_SQL);
        
        // FROM句以降を設定
        query.append(FROM_ALARM_HIS_SQL);
        // CWIII-1252 変更終了

        // 停電原因取得時の警報履歴検索条件を設定
        query.append(commWhereSql(req, "A.A_KHAFU_DT", "A.A_SISNKAI_SO_CD", "A.A_SOTI_ID", "", altSearch, false));
        setAlarmHistoryWhere(req, bo, query, altSearch);
        query.append(FROM_ALARM_HIS_TIDEN_SQL);

        setAlarmHistoryFrom(req, query);

        if (req.getOutJoken() == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
            query.append(WHERE_ALARM_PAIR_HIS_SQL);
        } else {
            query.append(WHERE_ALARM_HIS_SQL);
        }

        // 故障・停電・しきい値の選択がある場合
        query.append(WHERE_SIKI_VALUE_SQL);
        query.append(commWhereSql(req, "A.A_KHAFU_DT", "A.A_SISNKAI_SO_CD",
                                    "A.A_SOTI_ID", "F1.A_SOTIGN_CD", altSearch, true));
        setAlarmHistoryWhere(req, bo, query, altSearch);

        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        bo.setPar(altSearch.toArray());

        // データの検索を行います。
        bo.setSql(query.toString());
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            Map wkMap = (Map) resultList.get(0);
            intReturn = transObj2Int(wkMap.get("DATA_COUNT"));
        }

        if (MHH.isDebug()) {
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        return intReturn;
    }


    /**
     * <p>[概 要] 警報履歴テーブルの検索条件のSQLを設定するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @param bo DBConnection オブジェクト
     * @param query SQL文字列
     * @param altSearch バインドする検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void setAlarmHistoryWhere(EventHistorySrchReqBO req, SComDBAccessBO bo,
            StringBuffer query, ArrayList altSearch) throws SQLException {


        // 警報の検索条件を追加
        // 中区分存在フラグ
        boolean isMCdExist = false;

        // Where文を生成します。
        StringBuffer wq = new StringBuffer();
        wq.append(" AND ( ");

        // 故障の選択あるか
        if (req.getTroubleSrchFlg()) {
            wq.append(" (");
            wq.append(" A.A_KEIHO_SIBT_CD IN (?, ?, ?) ");
            altSearch.add(transInt2Integer(KeihoSibtCdConstants.CHANGE_GROUND));
            altSearch.add(transInt2Integer(KeihoSibtCdConstants.MACRO));
            altSearch.add(transInt2Integer(KeihoSibtCdConstants.COMM_TROUBLE));
            wq.append(" AND A.A_MB_FLG = ? ");
            altSearch.add(transInt2Integer(MbFlgConstants.M));

            // 故障小区分を取得します。
            int trlScd = new Integer(req.getTroubleSrchType()).intValue();


            wq.append(" AND A.A_KEIHOUSBT_CD IN (");
            if ((trlScd & ALARM_KIND_SMJ) == ALARM_KIND_SMJ) {
                // SMJ
                wq.append("?, ");
                altSearch.add(transInt2Integer(KeihouSbtCdConstants.SMJ));
            }
            if ((trlScd & ALARM_KIND_MJ) == ALARM_KIND_MJ) {
                // MJ
                wq.append("?, ");
                altSearch.add(transInt2Integer(KeihouSbtCdConstants.MJ));
            }
            if ((trlScd & ALARM_KIND_MN) == ALARM_KIND_MN) {
                // MN
                wq.append("?, ");
                altSearch.add(transInt2Integer(KeihouSbtCdConstants.MN));
            }
            if ((trlScd & ALARM_KIND_ST) == ALARM_KIND_ST) {
                // ST
                wq.append("?, ");
                altSearch.add(transInt2Integer(KeihouSbtCdConstants.ST));
            }
            if ((trlScd & ALARM_KIND_US) == ALARM_KIND_US) {
                // US
                wq.append("?, ");
                altSearch.add(transInt2Integer(KeihouSbtCdConstants.US));
            }
            wq.delete(wq.length() - 2, wq.length());
            wq.append(" )");

            wq.append(" )");

            // 中区分フラグをtrueに設定
            isMCdExist = true;
        }

        // 停電が選択されているか
        if (req.getTeiDenSrchFlg()) {
            // 中区分条件を反映します。
            if (isMCdExist) {
                wq.append(" OR (");
            } else {
                wq.append(" (");
            }
            // 警報種別CD条件


            // M系・簡易RE識別フラグ条件
            wq.append(" A.A_MB_FLG = ? ");
            altSearch.add(transInt2Integer(MbFlgConstants.M));

            // 警報種別条件
            wq.append(" AND A.A_KEIHOUSBT_CD = ? ");
            altSearch.add(transInt2Integer(KeihouSbtCdConstants.POWER_FAILURE));

            wq.append(" )");
            // 中区分フラグをtrueに設定
            isMCdExist = true;
        }

        // B系含むを選択されているか
        if (req.getTeiDenBSrchFlg()) {

            wq.append(" OR (");

            // 警報識別CD条件
            wq.append(" A.A_KEIHO_SIBT_CD = ? ");
            altSearch.add(transInt2Integer(KeihoSibtCdConstants.CHANGE_GROUND));

            // M系・簡易RE識別フラグ条件
            wq.append(" AND A.A_MB_FLG != ? ");
            altSearch.add(transInt2Integer(MbFlgConstants.M));

            wq.append(" )");

        }

        // 閾値が選択されているか
        if (req.getSikiSrchFlg()) {
            // 中区分条件を反映します。
            if (isMCdExist) {
                wq.append(" OR (");
            } else {
                wq.append(" (");
            }
            // 警報識別CD条件
            wq.append(" A.A_KEIHO_SIBT_CD IN (?, ?) ");
            altSearch.add(transInt2Integer(KeihoSibtCdConstants.MEAS_THRESHOLD));
            altSearch.add(transInt2Integer(KeihoSibtCdConstants.TIME_THRESHOLD));

            // 閾値小区分を取得します。
            int skiScd = new Integer(req.getSikiSrchType()).intValue();


            wq.append(" AND A.A_KEIHOUSBT_CD IN (");
            if ((skiScd & ALARM_KIND_SMJ) == ALARM_KIND_SMJ) {
                // SMJ
                wq.append("?, ");
                altSearch.add(transInt2Integer(KeihouSbtCdConstants.SMJ));
            }
            if ((skiScd & ALARM_KIND_MJ) == ALARM_KIND_MJ) {
                // MJ
                wq.append("?, ");
                altSearch.add(transInt2Integer(KeihouSbtCdConstants.MJ));
            }
            if ((skiScd & ALARM_KIND_MN) == ALARM_KIND_MN) {
                // MN
                wq.append("?, ");
                altSearch.add(transInt2Integer(KeihouSbtCdConstants.MN));
            }
            if ((skiScd & ALARM_KIND_ST) == ALARM_KIND_ST) {
                // ST
                wq.append("?, ");
                altSearch.add(transInt2Integer(KeihouSbtCdConstants.ST));
            }
            if ((skiScd & ALARM_KIND_US) == ALARM_KIND_US) {
                // US
                wq.append("?, ");
                altSearch.add(transInt2Integer(KeihouSbtCdConstants.US));
            }
            wq.delete(wq.length() - 2, wq.length());
            wq.append(" )");

            wq.append(" )");
            // 中区分フラグをtrueに設定
            isMCdExist = true;
        }
        // 通信異常が選択されているか
        if (req.getCommErrSrchFlg()) {
            // 中区分条件を反映します。
            if (isMCdExist) {
                wq.append(" OR (");
            } else {
                wq.append(" (");
            }
            // 警報識別CD条件
            wq.append(" A.A_KEIHOUSBT_CD = ?");
            altSearch.add(transInt2Integer(KeihouSbtCdConstants.COMM_TROUBLE));

            // 通信異常小区分を取得します。
            String commScd = req.getCommErrSrchType();
            if (commScd != null && commScd.length() > 0) {

                String keihoSistCdSql = " AND A.A_KEIHO_SIST_CD = ?";
                // 通信異常に業務規製含むが選択されている場合
                if (req.getCommErrBSrchFlg()) {
                    keihoSistCdSql = " AND A.A_KEIHO_SIST_CD IN (?, ?)";
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.BIZ_RGLT));
                }

                if (commScd.equals(EventHistorySrchTeisuuBO.MURE_COMM_ERROR)) {
                    // ＭＵＲＥ／ＩＭＲＥ
                    wq.append(keihoSistCdSql);
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.MURE_COMM_ERROR));
                } else if (commScd.equals(EventHistorySrchTeisuuBO.RE_COMM_ERROR)) {
                    // ＲＥ
                    wq.append(keihoSistCdSql);
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.RE_COMM_ERROR));
                } else if (commScd.equals(EventHistorySrchTeisuuBO.SLU_COMM_ERROR)) {
                    // S/L
                    wq.append(keihoSistCdSql);
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.SLU_COMM_ERROR));
                } else if (commScd.equals(EventHistorySrchTeisuuBO.MLU_COMM_ERROR)) {
                    // Ｍ／Ｌ‐Ｕ
                    wq.append(keihoSistCdSql);
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.MLU_COMM_ERROR));
                } else if (commScd.equals(EventHistorySrchTeisuuBO.FU_COMM_ERROR)) {
                    // FU
                    wq.append(keihoSistCdSql);
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.FU_COMM_ERROR));
                } else if (commScd.equals(EventHistorySrchTeisuuBO.SOTI_COMM_ERROR)) {
                    // 装置
                    wq.append(keihoSistCdSql);
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.SOTI_COMM_ERROR));
                } else if (commScd.equals(EventHistorySrchTeisuuBO.SNMP_COMM_ERROR)) {
                    // SNMP
                    wq.append(keihoSistCdSql);
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.SNMP_COMM_ERROR));
                } else if (commScd.equals(EventHistorySrchTeisuuBO.BKUPRE_COMM_ERROR)) {
                    // SIRU
                    wq.append(keihoSistCdSql);
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.BKUPRE_COMM_ERROR));
                } else if (commScd.equals(EventHistorySrchTeisuuBO.BASE_ERROR)) {
                    // 基板
                    wq.append(keihoSistCdSql);
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.BASE_ERROR));
                }
            } else {
                // 通信異常小区分が設定されていない場合
                if (!req.getCommErrBSrchFlg()) {
                    // 通信異常に業務規製含むが選択されていない場合
                    wq.append(" AND A.A_KEIHO_SIST_CD IN (?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.MURE_COMM_ERROR));
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.RE_COMM_ERROR));
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.SLU_COMM_ERROR));
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.MLU_COMM_ERROR));
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.FU_COMM_ERROR));
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.SOTI_COMM_ERROR));
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.SNMP_COMM_ERROR));
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.BKUPRE_COMM_ERROR));
                    altSearch.add(transInt2Integer(KeihoSistCdConstants.BASE_ERROR));
                  }
            }
            wq.append(" )");
            // 中区分フラグをtrueに設定
            isMCdExist = true;
        }

        // 試験情報が選択されているか
        if (req.getTestSrchFlg()) {
            // 中区分条件を反映します。
            if (isMCdExist) {
                wq.append(" OR ");
            }
            // RE試験中フラグ識別

            wq.append("((A.A_KEIHOUSBT_CD = ?) OR (A.A_KEIHOUSBT_CD = ?))");
            altSearch.add(transInt2Integer(KeihouSbtCdConstants.RE_TESTING));
            altSearch.add(transInt2Integer(KeihouSbtCdConstants.DT));

            // 中区分フラグをtrueに設定
            isMCdExist = true;
        }

        wq.append(" )");

        // 中区分は少なくても一つ選んだ場合、検索条件を追加します。
        if (isMCdExist) {
            query.append(wq.toString());
        }
    }

    /**
     * <p>[概 要] 診断情報(警報履歴用)検索結果の件数を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getSindanInfoListCount(DBConnection conn, EventHistorySrchReqBO req)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        int intReturn = 0;
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(SELECT_SINDAN_INFO_COUNT_SQL);

        query.append(FROM_SINDAN_INFO_SQL);
        query.append(FROM_SINDAN_INFO_SQL2);    // 診断グループ識別用IN句

        // CWII-1600 SI 変更開始
        //String selectSubSql = null;
        //if (req.getBillId() != null) {
        //    selectSubSql = SELECT_SINDANG_INFO_SQL.replaceAll(REPLACE_STRING, INDEX_E_SINDAN_N4);
        //} else {
        //    selectSubSql = SELECT_SINDANG_INFO_SQL.replaceAll(REPLACE_STRING, INDEX_E_SINDAN_N1);
        //}
        //query.append(selectSubSql);  // 診断グループ識別取得SQL
        query.append(SELECT_SINDANG_INFO_SQL);  // 診断グループ識別取得SQL
        // CWII-1600 SI 変更終了

        setSindanInfoWhere(req, bo, query, "IN", altSearch, true);
        query.append(")");
        query.append(FROM_SINDAN_INFO_SQL3);
        // WHERE句を設定
        setSindanInfoWhere(req, bo, query, "", altSearch, false);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            Map wkMap = (Map) resultList.get(0);
            intReturn = transObj2Int(wkMap.get("DATA_COUNT"));
        }

        if (MHH.isDebug()) {

            MHH.debug("診断情報カウント結果：" + intReturn);
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        return intReturn;
    }


    /**
     * <p>[概 要] 操作履歴検索結果の件数を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getEventHistoryListCount(DBConnection conn, EventHistorySrchReqBO req)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        int intReturn = 0;
        ArrayList altSearch = new ArrayList();
        SComDBAccessBO bo = new SComDBAccessBO();

        // SQL文を生成します。
        String selectSql = null;
        if (req.getBillId() != null) {
            selectSql = SELECT_EVENT_HIS_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_EVENT_N2);
        } else {
            selectSql = SELECT_EVENT_HIS_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_EVENT_N1);
        }
        StringBuffer query = new StringBuffer(selectSql);
        // FROM句以降を設定

        query.append(FROM_EVENT_HIS_SQL);

        // 共通検索条件からSQLを作成します。
        query.append(commWhereSql(req, "A.A_EVENT_DT", "A.A_SISNKAI_SOTA_CD",
                                     "A.A_SOTI_ID", "F1.A_SOTIGN_CD", altSearch, true));

        // Where文を生成します。
        StringBuffer wq = new StringBuffer();

        // イベント種別ＣＤ検索条件を追加
        String eventType = req.getEventSrchType();
        if (eventType != null && eventType.length() > 0) {
            if (eventType.equals(EventHistorySrchTeisuuBO.FUNC_START)) {
                // 機能起動
                // イベント種別ＣＤ＝１
                wq.append(" AND A.A_EVENT_SBT = ?");
                altSearch.add(FUNC_START_EVENT_SBT);
            } else if (eventType.equals(EventHistorySrchTeisuuBO.DATA_OPERA)) {
                // データ操作
                // イベント種別ＣＤ＝２
                wq.append(" AND A.A_EVENT_SBT = ?");
                altSearch.add(DATA_OPERA_EVENT_SBT);
            } else if (eventType.equals(EventHistorySrchTeisuuBO.ALARM_CONFIRM_M)) {
                // 警報確認
                // イベント種別ＣＤ＝３
                wq.append(" AND A.A_EVENT_SBT = ?");
                altSearch.add(ALARM_CONFIRM_EVENT_SBT);
            }
        } else {
            wq.append(" AND A.A_EVENT_SBT IN (?, ?, ?)");
            altSearch.add(FUNC_START_EVENT_SBT);
            altSearch.add(DATA_OPERA_EVENT_SBT);
            altSearch.add(ALARM_CONFIRM_EVENT_SBT);
        }

        // 画面入力条件を反映します。
        query.append(wq.toString());
        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            Map wkMap = (Map) resultList.get(0);
            intReturn = transObj2Int(wkMap.get("DATA_COUNT"));
        }

        if (MHH.isDebug()) {
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("操作履歴カウント:" +  bo.getResultList());
        }
        return intReturn;
    }


    /**
     * <p>[概 要] アラーム通知検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getAlarmeNotificationListCount(DBConnection conn, EventHistorySrchReqBO req)
            throws SQLException {


        if (MHH.isDebug()) {
            MHH.debug("アラーム通知件数取得処理開始");
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        int intReturn = 0;
        ArrayList altSearch = new ArrayList();
        SComDBAccessBO bo = new SComDBAccessBO();

        // SQL文を生成します。
        String selectSql = null;
        if (req.getBillId() != null) {
            selectSql = SELECT_EVENT_HIS_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_EVENT_N2);
        } else {
            selectSql = SELECT_EVENT_HIS_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_EVENT_N1);
        }
        StringBuffer query = new StringBuffer(selectSql);

        // FROM句以降を設定
        query.append(FROM_EVENT_HIS_SQL);


        // 共通検索条件からSQLを作成します。
        query.append(commWhereSql(req, "A.A_EVENT_DT", "A.A_SISNKAI_SOTA_CD",
              "A.A_SOTI_ID", "F1.A_SOTIGN_CD", altSearch, true));

        // イベント種別ＣＤ検索条件を追加
        query.append(" AND A.A_EVENT_SBT = " + ALARME_EVENT_SBT);

        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            Map wkMap = (Map) resultList.get(0);
            intReturn = transObj2Int(wkMap.get("DATA_COUNT"));
        }

        if (MHH.isDebug()) {
            MHH.debug("アラーム通知件数:" +  intReturn);
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("アラーム通知件数取得処理終了");
        }

        return intReturn;
    }


    /**
     * <p>[概 要] 連絡・情報配信履歴テーブル検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */

    public int getContactHistoryListCount(DBConnection conn, EventHistorySrchReqBO req)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        int intReturn = 0;
        ArrayList altSearch = new ArrayList();
        SComDBAccessBO bo = new SComDBAccessBO();

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(SELECT_CONTACT_HIS_COUNT_SQL);
        // FROM句以降を設定
        query.append(FROM_CONTACT_HIS_SQL);

        // WHERE句以降を設定
        setContactHistoryWhere(req, bo, query, altSearch);
        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            Map wkMap = (Map) resultList.get(0);
            intReturn = transObj2Int(wkMap.get("DATA_COUNT"));
        }
        if (MHH.isDebug()) {
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("連絡・情報配信履歴カウント:" +  bo.getResultList());
        }

        return intReturn;
    }


    /**
     * <p>[概 要] 連絡・情報配信履歴テーブルの検索条件のSQLを設定するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @param bo DBConnection オブジェクト
     * @param query SQL文字列
     * @param altSearch バインドする検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void setContactHistoryWhere(EventHistorySrchReqBO req, SComDBAccessBO bo,
                                                StringBuffer query, ArrayList altSearch) throws SQLException {
        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        // 検索条件からSQLを作成します。
        SimpleDateFormat sdfTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        if (req.getStartDt() != null) {
            // 試験要求開始日時
            query.append(" AND ").append("Y.A_RENRAKU_DT").append(" >= TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS')");
            altSearch.add(sdfTime.format(new Date(req.getStartDt().getTime())));
        }
        if (req.getOverDt() != null) {
            // 試験要求終了日時
            query.append(" AND ").append("Y.A_RENRAKU_DT").append(" <= TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS')");
            altSearch.add(sdfTime.format(new Date(req.getOverDt().getTime())));
        }

        // Where文を生成します。
        StringBuffer wq = new StringBuffer();

        // 連絡・情報配信小区分
        String contScd = req.getContactSrchType();
        if (contScd != null && contScd.length() > 0) {
            if (contScd.equals(EventHistorySrchTeisuuBO.CUSTOMER_SRCH)) {
                // お客様連絡
                wq.append(" AND X.A_RENRAKU_KBN = ?");
                altSearch.add(transInt2Integer(SupportRenrakuKbnCdConstants.CUSTOMER));
            } else if (contScd.equals(EventHistorySrchTeisuuBO.NTTFFE_CONTACT)) {
                // NTT-F/FE
                wq.append(" AND (X.A_RENRAKU_KBN = ? OR X.A_RENRAKU_KBN = ?)");
                altSearch.add(transInt2Integer(SupportRenrakuKbnCdConstants.NTTFFE_ORGANIZATION));
                altSearch.add(transInt2Integer(SupportRenrakuKbnCdConstants.NTTFFE_INDIVIDUAL));
            } else if (contScd.equals(EventHistorySrchTeisuuBO.REN_DEN)) {
                // 電力会社連絡
                wq.append(" AND X.A_RENRAKU_KBN = ?");
                altSearch.add(transInt2Integer(SupportRenrakuKbnCdConstants.EPC));
            } else if (contScd.equals(EventHistorySrchTeisuuBO.MAKERREN)) {
                // メーカ連絡
                wq.append(" AND X.A_RENRAKU_KBN = ?");
                altSearch.add(transInt2Integer(SupportRenrakuKbnCdConstants.MAKER));
            } else if (contScd.equals(EventHistorySrchTeisuuBO.BIL_CONTACT)) {
                // ビル連絡
                wq.append(" AND X.A_RENRAKU_KBN = ?");
                altSearch.add(transInt2Integer(SupportRenrakuKbnCdConstants.BUILDING));
            } else if (contScd.equals(EventHistorySrchTeisuuBO.SUPPLY_ADDRESS_CONTACT)) {
                // 調達先連絡
                wq.append(" AND X.A_RENRAKU_KBN = ?");
                altSearch.add(transInt2Integer(SupportRenrakuKbnCdConstants.SUPPLIER));
            } else if (contScd.equals(EventHistorySrchTeisuuBO.ELSE)) {
                // その他
                wq.append(" AND X.A_RENRAKU_KBN = ?");
                altSearch.add(transInt2Integer(SupportRenrakuKbnCdConstants.OTHER));
            }
        }

        // 画面入力条件を反映します。
        query.append(wq.toString());

        if (MHH.isDebug()) {
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
    }

    /**
     * <p>[概 要] 対応基本検索結果の件数を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getSupportBasicListCount(DBConnection conn, EventHistorySrchReqBO req)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        int intReturn = 0;
        ArrayList altSearch = new ArrayList();
        SComDBAccessBO bo = new SComDBAccessBO();

        // SQL文を生成します。
        String selectSql = null;
        if (req.getSotiId() != null) {
            selectSql = SELECT_SUPPORT_BASIC_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N9);
        } else if (req.getBillId() != null) {
            selectSql = SELECT_SUPPORT_BASIC_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N5);
        } else {
            selectSql = SELECT_SUPPORT_BASIC_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N10);
        }
        StringBuffer query = new StringBuffer(selectSql);

        // FROM句以降を設定
        query.append(FROM_SUPPORT_BASIC_SQL);

        // WHERE句を設定
        setSupportBasicWhere(req, bo, query, altSearch, "F1.A_SOTIGN_CD");

        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());

        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            Map wkMap = (Map) resultList.get(0);
            intReturn = transObj2Int(wkMap.get("DATA_COUNT"));
        }
        if (MHH.isDebug()) {
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return intReturn;
    }



    /**
     * <p>[概 要] 対応基本テーブルの検索条件のSQLを設定するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @param bo DBConnection オブジェクト
     * @param query SQL文字列
     * @param altSearch バインドする検索条件
     * @param sotignColNm 装置郡カラム名
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void setSupportBasicWhere(EventHistorySrchReqBO req, SComDBAccessBO bo,
                                    StringBuffer query, ArrayList altSearch, String sotignColNm) throws SQLException {
        // 共通検索条件からSQLを作成します。
        String allSql = commWhereSql(req, "A.A_TAIOU_HAKKOU_MDT",
                "A.A_SISNKAI_SOTA_CD", "A.A_SOTI_ID", sotignColNm, altSearch, true);
        if (allSql.length() > 0) {
            query.append(allSql);
        }

        // Where文を生成します。
        StringBuffer wq = new StringBuffer();
        // 対応小区分を取得します。
        String supporType = req.getTaiouSSrchType();
        if (supporType != null) {
            if (supporType.equals(EventHistorySrchTeisuuBO.ALARM_BL)) {
                // 警報BL
                // 情報区分CD＝１条件
                wq.append(" AND (A.A_JOHOKBN_CD = ? OR A.A_JOHOKBN_CD = ?)");
                altSearch.add(transInt2Integer(JohoKbnCdConstants.BL_MONITOR_ON));
                altSearch.add(transInt2Integer(JohoKbnCdConstants.BL_MONITOR_OFF));
                // 情報種別CD＝０条件
                wq.append(" AND A.A_JOHOSBT_CD = ?");
                altSearch.add(transInt2Integer(JohosbtCdConstants.ALARM));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.REQ_BL)) {
                // 問合せBL
                // 情報区分CD＝１条件
                wq.append(" AND (A.A_JOHOKBN_CD = ? OR A.A_JOHOKBN_CD = ?)");
                altSearch.add(transInt2Integer(JohoKbnCdConstants.BL_MONITOR_ON));
                altSearch.add(transInt2Integer(JohoKbnCdConstants.BL_MONITOR_OFF));
                // 情報種別CD＝２条件
                wq.append(" AND A.A_JOHOSBT_CD = ?");
                altSearch.add(transInt2Integer(JohosbtCdConstants.INQUIRY));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.DECLARATION_BL)) {
                // 申告BL
                // 情報区分CD＝１条件
                wq.append(" AND (A.A_JOHOKBN_CD = ? OR A.A_JOHOKBN_CD = ?)");
                altSearch.add(transInt2Integer(JohoKbnCdConstants.BL_MONITOR_ON));
                altSearch.add(transInt2Integer(JohoKbnCdConstants.BL_MONITOR_OFF));
                // 情報種別CD＝１条件
                wq.append(" AND A.A_JOHOSBT_CD = ?");
                altSearch.add(transInt2Integer(JohosbtCdConstants.DECLARATION));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.WORK_DISCOVERY_BL)) {
                // 作業発見BL
                // 情報区分CD＝１条件
                wq.append(" AND (A.A_JOHOKBN_CD = ? OR A.A_JOHOKBN_CD = ?)");
                altSearch.add(transInt2Integer(JohoKbnCdConstants.BL_MONITOR_ON));
                altSearch.add(transInt2Integer(JohoKbnCdConstants.BL_MONITOR_OFF));
                // 情報種別CD＝３条件
                wq.append(" AND A.A_JOHOSBT_CD = ?");
                altSearch.add(transInt2Integer(JohosbtCdConstants.WORK_DISCOVERY));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.ALARM_GYOKA)) {
                // 警報（業拡）
                // 情報区分CD＝３条件
                wq.append(" AND (A.A_JOHOKBN_CD = ? OR A.A_JOHOKBN_CD = ?)");
                altSearch.add(transInt2Integer(JohoKbnCdConstants.EXBIZ_MONITOR_ON));
                altSearch.add(transInt2Integer(JohoKbnCdConstants.EXBIZ_MONITOR_OFF));
                // 情報種別CD＝０条件
                wq.append(" AND A.A_JOHOSBT_CD = ?");
                altSearch.add(transInt2Integer(JohosbtCdConstants.ALARM));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.REQ_GYOKA)) {
                // 問合せ（業拡）
                // 情報区分CD＝３条件
                wq.append(" AND (A.A_JOHOKBN_CD = ? OR A.A_JOHOKBN_CD = ?)");
                altSearch.add(transInt2Integer(JohoKbnCdConstants.EXBIZ_MONITOR_ON));
                altSearch.add(transInt2Integer(JohoKbnCdConstants.EXBIZ_MONITOR_OFF));
                // 情報種別CD＝２条件
                wq.append(" AND A.A_JOHOSBT_CD = ?");
                altSearch.add(transInt2Integer(JohosbtCdConstants.INQUIRY));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.DECLARATION_GYOKA)) {
                // 申告（業拡）
                // 情報区分CD＝３条件
                wq.append(" AND (A.A_JOHOKBN_CD = ? OR A.A_JOHOKBN_CD = ?)");
                altSearch.add(transInt2Integer(JohoKbnCdConstants.EXBIZ_MONITOR_ON));
                altSearch.add(transInt2Integer(JohoKbnCdConstants.EXBIZ_MONITOR_OFF));
                // 情報種別CD＝１条件
                wq.append(" AND A.A_JOHOSBT_CD = ?");
                altSearch.add(transInt2Integer(JohosbtCdConstants.DECLARATION));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.WORK_DISCOVERY_GYOKA)) {
                // 作業発見（業拡）
                // 情報区分CD＝３条件
                wq.append(" AND (A.A_JOHOKBN_CD = ? OR A.A_JOHOKBN_CD = ?)");
                altSearch.add(transInt2Integer(JohoKbnCdConstants.EXBIZ_MONITOR_ON));
                altSearch.add(transInt2Integer(JohoKbnCdConstants.EXBIZ_MONITOR_OFF));
                // 情報種別CD＝３条件
                wq.append(" AND A.A_JOHOSBT_CD = ?");
                altSearch.add(transInt2Integer(JohosbtCdConstants.WORK_DISCOVERY));
            }
        }
        // 画面入力条件を反映します。
        query.append(wq.toString());
    }

    /**
     * <p>[概 要] 対応履歴検索結果の件数を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getSupportHistoryListCount(DBConnection conn, EventHistorySrchReqBO req)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        int intReturn = 0;
        ArrayList altSearch = new ArrayList();
        SComDBAccessBO bo = new SComDBAccessBO();

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(SELECT_SUPPORT_HIST_COUNT_SQL);

        // FROM句以降を設定
        query.append(FROM_SUPPORT_HIST_SQL);

        // WHERE句を設定
        setSupportHistoryWhere(req, bo, query, altSearch, "F1.A_SOTIGN_CD");

        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            Map wkMap = (Map) resultList.get(0);
            intReturn = transObj2Int(wkMap.get("DATA_COUNT"));
        }
        if (MHH.isDebug()) {
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return intReturn;
    }


    /**
     * <p>[概 要] 対応基本＋対応履歴検索結果の件数を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getSupportBasicHistoryListCount(DBConnection conn, EventHistorySrchReqBO req)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        int intReturn = 0;
        ArrayList altSearch = new ArrayList();
        SComDBAccessBO bo = new SComDBAccessBO();

        // SQL文を生成します。
        String selectSql = null;
        if (req.getSotiId() != null) {
            selectSql = SELECT_BASIC_SUPPORT_HIST_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N9);
        } else if (req.getBillId() != null) {
            selectSql = SELECT_BASIC_SUPPORT_HIST_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N5);
        } else {
            selectSql = SELECT_BASIC_SUPPORT_HIST_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N10);
        }
        StringBuffer query = new StringBuffer(selectSql);

        // FROM句以降を設定
        query.append(FROM_BASIC_SUPPORT_HIST_SQL);

        // WHERE句を設定
        setSupportBasicHistoryWhere(req, bo, query, altSearch);

        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            Map wkMap = (Map) resultList.get(0);
            intReturn = transObj2Int(wkMap.get("DATA_COUNT"));
        }
        if (MHH.isDebug()) {
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return intReturn;
    }


    /**
     * <p>[概 要] 対応履歴テーブルの検索条件のSQLを設定するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @param bo DBConnection オブジェクト
     * @param query SQL文字列
     * @param altSearch バインドする検索条件
     * @param sotignColNm 装置郡カラム名
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void setSupportHistoryWhere(EventHistorySrchReqBO req, SComDBAccessBO bo,
            StringBuffer query, ArrayList altSearch, String sotignColNm) throws SQLException {

        // 共通検索条件からSQLを作成します。
        String allSql = commWhereSql(req, "A.A_TAIOU_MDT", "A.A_SISNKAI_SOTA_CD",
                                        "A.A_SOTI_ID", sotignColNm, altSearch, true);

        if (allSql.length() > 0) {
            query.append(allSql);
        }

        // Where文を生成します。
        StringBuffer wq = new StringBuffer();
        // 対応小区分を取得します。
        String supporType = req.getTaiouSSrchType();
        if (supporType != null) {
            if (supporType.equals(EventHistorySrchTeisuuBO.REQ)) {
                // 問合せ
                // 対応区分ＣＤ＝１８
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.REQ));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.DECLARATION)) {
                // 申告
                // 対応区分ＣＤ＝１９
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.DECLARATION));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.WORK_DISCOVERY)) {
                // 作業発見
                // 対応区分ＣＤ＝２０
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.WORK_DISCOVERY));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.ALARM_GEN)) {
                // 警報発生
                // 対応区分ＣＤ＝００
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.ALARM_GEN));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.ALARM_REST)) {
                // 警報復旧
                // 対応区分ＣＤ＝０１
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.ALARM_REST));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.ALARM_CONFIRM_S)) {
                // 警報確認
                // 対応区分ＣＤ＝０２
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.ALARM_CONFIRM));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.ZEROHOU_CONTACT)) {
                // ０報連絡
                // 対応区分ＣＤ＝０３
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.ZEROHOU_CONTACT));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.KAKETUKE_RE)) {
                // 駆付け要請
                // 対応区分ＣＤ＝０８
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.KAKETUKE_RE));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.KAKETUKE)) {
                // 駆付け
                // 対応区分ＣＤ＝１１
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.KAKETUKE));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.CUSTOMER_SRCH)) {
                // お客様連絡
                // 対応区分ＣＤ＝０５
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.CUSTOMER_SRCH));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.REN_DEN)) {
                // 電力会社連絡
                // 対応区分ＣＤ＝０９
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.REN_DEN));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.MAKERREN)) {
                // メーカ連絡
                // 対応区分ＣＤ＝１０
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.MAKERREN));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.REN_END_CONTACT)) {
                // 終報連絡
                // 対応区分ＣＤ＝０４
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.REN_END_CONTACT));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.TEMP_RECOVERY)) {
                // 仮復旧
                // 対応区分ＣＤ＝１５
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.TEMP_RECOVERY));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.RECOVERY)) {
                // 本復旧
                // 対応区分ＣＤ＝１６
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.RECOVERY));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.EKNSA)) {
                // 最終検索
                // 対応区分ＣＤ＝１７
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.EKNSA));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.INFO_CONTACT)) {
                // 情報連絡
                // 対応区分ＣＤ＝０６
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.INFO_CONTACT));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.INFO_PUBLISH)) {
                // 情報配信
                // 対応区分ＣＤ＝０７
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.INFO_PUBLISH));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.ENTER)) {
                // 入局
                // 対応区分ＣＤ＝１２
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.ENTER));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.EXIT)) {
                // 退局
                // 対応区分ＣＤ＝１３
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.EXIT));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.SYUURI)) {
                // 修理・措置
                // 対応区分ＣＤ＝１４
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.SYUURI));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.ELSE)) {
                // その他
                // 対応区分ＣＤ＝２１
                wq.append(" AND A.A_TAIOU_KBN = ?");
                altSearch.add(transInt2Integer(TaiouKbnConstants.ELSE));
            }
        }

        // 画面入力条件を反映します。
        query.append(wq.toString());
    }

    /**
     * <p>[概 要] 対応基本＋対応履歴テーブルの検索条件のSQLを設定するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @param bo DBConnection オブジェクト
     * @param query SQL文字列
     * @param altSearch バインドする検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void setSupportBasicHistoryWhere(EventHistorySrchReqBO req, SComDBAccessBO bo,
                                            StringBuffer query, ArrayList altSearch) throws SQLException {
        // 対応基本＋対応履歴からSQLを作成します。
        String allSql = supportBasicHistoryWhere(req, "J.A_TAIOU_HAKKOU_MDT",
                "J.A_SISNKAI_SOTA_CD", "J.A_SOTI_ID", true, true, altSearch);

        if (allSql.length() > 0) {
            query.append(allSql);
        }

        // Where文を生成します。
        StringBuffer wq = new StringBuffer();
        // 対応小区分を取得します。
        String supporType = req.getTaiouSSrchType();
        if (supporType != null) {
            if (supporType.equals(EventHistorySrchTeisuuBO.ALARM_BL)) {
                // 警報BL
                // 情報区分CD＝１条件
                wq.append(" AND (J.A_JOHOKBN_CD = ? OR J.A_JOHOKBN_CD = ?)");
                altSearch.add(transInt2Integer(JohoKbnCdConstants.BL_MONITOR_ON));
                altSearch.add(transInt2Integer(JohoKbnCdConstants.BL_MONITOR_OFF));
                // 情報種別CD＝０条件
                wq.append(" AND J.A_JOHOSBT_CD = ?");
                altSearch.add(transInt2Integer(JohosbtCdConstants.ALARM));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.REQ_BL)) {
                // 問合せBL
                // 情報区分CD＝１条件
                wq.append(" AND (J.A_JOHOKBN_CD = ? OR J.A_JOHOKBN_CD = ?)");
                altSearch.add(transInt2Integer(JohoKbnCdConstants.BL_MONITOR_ON));
                altSearch.add(transInt2Integer(JohoKbnCdConstants.BL_MONITOR_OFF));
                // 情報種別CD＝２条件
                wq.append(" AND J.A_JOHOSBT_CD = ?");
                altSearch.add(transInt2Integer(JohosbtCdConstants.INQUIRY));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.DECLARATION_BL)) {
                // 申告BL
                // 情報区分CD＝１条件
                wq.append(" AND (J.A_JOHOKBN_CD = ? OR J.A_JOHOKBN_CD = ?)");
                altSearch.add(transInt2Integer(JohoKbnCdConstants.BL_MONITOR_ON));
                altSearch.add(transInt2Integer(JohoKbnCdConstants.BL_MONITOR_OFF));
                // 情報種別CD＝１条件
                wq.append(" AND J.A_JOHOSBT_CD = ?");
                altSearch.add(transInt2Integer(JohosbtCdConstants.DECLARATION));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.WORK_DISCOVERY_BL)) {
                // 作業発見BL
                // 情報区分CD＝１条件
                wq.append(" AND (J.A_JOHOKBN_CD = ? OR J.A_JOHOKBN_CD = ?)");
                altSearch.add(transInt2Integer(JohoKbnCdConstants.BL_MONITOR_ON));
                altSearch.add(transInt2Integer(JohoKbnCdConstants.BL_MONITOR_OFF));
                // 情報種別CD＝３条件
                wq.append(" AND J.A_JOHOSBT_CD = ?");
                altSearch.add(transInt2Integer(JohosbtCdConstants.WORK_DISCOVERY));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.ALARM_GYOKA)) {
                // 警報（業拡）
                // 情報区分CD＝３条件
                wq.append(" AND (J.A_JOHOKBN_CD = ? OR J.A_JOHOKBN_CD = ?)");
                altSearch.add(transInt2Integer(JohoKbnCdConstants.EXBIZ_MONITOR_ON));
                altSearch.add(transInt2Integer(JohoKbnCdConstants.EXBIZ_MONITOR_OFF));
                // 情報種別CD＝０条件
                wq.append(" AND J.A_JOHOSBT_CD = ?");
                altSearch.add(transInt2Integer(JohosbtCdConstants.ALARM));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.REQ_GYOKA)) {
                // 問合せ（業拡）
                // 情報区分CD＝３条件
                wq.append(" AND (J.A_JOHOKBN_CD = ? OR J.A_JOHOKBN_CD = ?)");
                altSearch.add(transInt2Integer(JohoKbnCdConstants.EXBIZ_MONITOR_ON));
                altSearch.add(transInt2Integer(JohoKbnCdConstants.EXBIZ_MONITOR_OFF));
                // 情報種別CD＝２条件
                wq.append(" AND J.A_JOHOSBT_CD = ?");
                altSearch.add(transInt2Integer(JohosbtCdConstants.INQUIRY));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.DECLARATION_GYOKA)) {
                // 申告（業拡）
                // 情報区分CD＝３条件
                wq.append(" AND (J.A_JOHOKBN_CD = ? OR J.A_JOHOKBN_CD = ?)");
                altSearch.add(transInt2Integer(JohoKbnCdConstants.EXBIZ_MONITOR_ON));
                altSearch.add(transInt2Integer(JohoKbnCdConstants.EXBIZ_MONITOR_OFF));
                // 情報種別CD＝１条件
                wq.append(" AND J.A_JOHOSBT_CD = ?");
                altSearch.add(transInt2Integer(JohosbtCdConstants.DECLARATION));
            } else if (supporType.equals(EventHistorySrchTeisuuBO.WORK_DISCOVERY_GYOKA)) {
                // 作業発見（業拡）
                // 情報区分CD＝３条件
                wq.append(" AND (J.A_JOHOKBN_CD = ? OR J.A_JOHOKBN_CD = ?)");
                altSearch.add(transInt2Integer(JohoKbnCdConstants.EXBIZ_MONITOR_ON));
                altSearch.add(transInt2Integer(JohoKbnCdConstants.EXBIZ_MONITOR_OFF));
                // 情報種別CD＝３条件
                wq.append(" AND J.A_JOHOSBT_CD = ?");
                altSearch.add(transInt2Integer(JohosbtCdConstants.WORK_DISCOVERY));
            }
        }
        // 画面入力条件を反映します。
        query.append(wq.toString());
    }

    /**
     * <p>[概 要] 警報マスク履歴検索結果数を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getAlarmMaskRListCount(DBConnection conn, EventHistorySrchReqBO req)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        int intReturn = 0;
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(SELECT_ALARMMASK_COUNT_HIS_SQL);

        // FROM句以降を設定
        query.append(FROM_ALARMMASK_HIS_SQL);


        // 共通検索条件からSQLを作成します。
        query.append(commWhereSql(req, "A.A_SET_KAI_DT", "A.A_SISNKAI_SO_CD",
                "A.A_SOTI_ID", "F3.A_SOTIGN_CD", false, true, altSearch));

        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            Map wkMap = (Map) resultList.get(0);
            intReturn = transObj2Int(wkMap.get("DATA_COUNT"));
        }
        if (MHH.isDebug()) {
            MHH.debug("警報マスクカウント結果：" + intReturn);
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return intReturn;
    }


    /**
     * <p>[概 要] 一般遠隔制御検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getGeneralRemoteListCount(DBConnection conn, EventHistorySrchReqBO req)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        int intReturn = 0;
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        String selectSql = null;
        // ビルＩＤ条件の追加
        if (req.getBillId() != null) {
            selectSql = SELECT_GENERAL_CONTR_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_REMCONTL_N3);
        } else {
            selectSql = SELECT_GENERAL_CONTR_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_REMCONTL_N2);
        }

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(selectSql);

        // FROM句以降を設定
        query.append(FROM_GENERAL_CONTR_SQL);

        // 共通検索条件からSQLを作成します。

        query.append(commWhereSql(req, "A.A_JIKKOU_DT", "A.A_SISNKAI_SO_CD",
                                    "A.A_SOTI_ID", "F1.A_SOTIGN_CD", false, true, altSearch));
        // 資産管理事業所ＣＤ条件の追加
        if (req.getSisnjgshCd() != NullValueConstants.INT_NULL) {
            query.append(" AND H.A_SISNJGSH_CD = ? ");
            altSearch.add(transInt2Integer(req.getSisnjgshCd()));
        }

        // 制御区分（一般遠隔制御対象）
        query.append(" AND A.A_CONTL_KBN IN (?, ?)");
        altSearch.add(String.valueOf(ContlKbnCdConstants.RELAY));   // リレー一般
        altSearch.add(String.valueOf(ContlKbnCdConstants.SERIAL));  // シリアル一般

        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            Map wkMap = (Map) resultList.get(0);
            intReturn = transObj2Int(wkMap.get("DATA_COUNT"));
        }
        if (MHH.isDebug()) {
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("一般遠隔制御カウント:" +  bo.getResultList());
        }

        return intReturn;
    }



    /**
     * <p>[概 要] ＭＡＣＳ空調制御検索結果の件数を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getMACSControlListCount(DBConnection conn, EventHistorySrchReqBO req)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        int intReturn = 0;
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        String selectSql = null;
        // ビルＩＤ条件の追加
        if (req.getBillId() != null) {
            selectSql = SELECT_MACS_CONTR_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_REMCONTL_N3);
        } else {
            selectSql = SELECT_MACS_CONTR_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_REMCONTL_N2);
        }

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(selectSql);

        // FROM句以降を設定
        query.append(FROM_MACS_CONTR_SQL);

        // 共通検索条件からSQLを作成します。

        query.append(commWhereSql(req, "A.A_JIKKOU_DT", "A.A_SISNKAI_SO_CD",
                                    "A.A_SOTI_ID", "F1.A_SOTIGN_CD", false, true, altSearch));
        // 資産管理事業所ＣＤ条件の追加
        if (req.getSisnjgshCd() != NullValueConstants.INT_NULL) {
            query.append(" AND H.A_SISNJGSH_CD = ? ");
            altSearch.add(transInt2Integer(req.getSisnjgshCd()));
        }

        // 制御区分（ＭＡＣＳ遠隔制御対象のみ）
        query.append(" AND A.A_CONTL_KBN IN (?, ?)");
        altSearch.add(String.valueOf(ContlKbnCdConstants.SERIAL_MACS));   // シリアルＭＡＣＳ
        altSearch.add(String.valueOf(ContlKbnCdConstants.TEMPT_CHANGE));  // 温度変更

        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            Map wkMap = (Map) resultList.get(0);
            intReturn = transObj2Int(wkMap.get("DATA_COUNT"));
        }

        if (MHH.isDebug()) {
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("ＭＡＣＳ空調制御カウント:" +  bo.getResultList());
        }
        return intReturn;
    }

    /**
     * <p>[概 要] 共通検索条件からSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 検索条件
     * @param dateClumName 日付項目を表すカラム名
     * @param sisanClumNm 資産管理会社を表すカラム名
     * @param sotiIdClumNm 監視装置IDを表すカラム名
     * @param sotignClumNm 装置郡CDを表すカラム名
     * @param selJgsCd 資産事業所CD
     * @param selSgnFlg 装置郡を検索条件に付加するかの区分
     * @param altSearch バインドする検索条件
     * @return 編集済みSQL文
     */
    private String commWhereSql(EventHistorySrchReqBO req, String dateClumName, String sisanClumNm,
            String sotiIdClumNm, String sotignClumNm, boolean selJgsCd, boolean selSgnFlg, ArrayList altSearch) {

        SimpleDateFormat sdfTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        // SQL文を生成します。
        StringBuffer sql = new StringBuffer();

        // 情報表示端末ユーザor災対・情報端末orお客様監視端末で県域支店が指定されているユーザの場合
        if ((req.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                || req.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                || req.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                && req.getSitenFlg() == 1) {

            sql.append(" AND (A.A_SITEN_CD IN ");
            sql.append("  (SELECT A_SITEN_CD FROM E_USER ");
            sql.append("   WHERE A_TERM_ID = ? ");
            sql.append("     AND A_USERKBN_CD = ? ");
            sql.append("     AND A_EIGYO_CD = 0 ");
            sql.append("     AND A_SC_CD = 0) ");
            sql.append(" OR A.A_EIGYO_CD IN ");
            sql.append("   (SELECT A_EIGYO_CD FROM E_USER ");
            sql.append("    WHERE A_TERM_ID = ? ");
            sql.append("      AND A_USERKBN_CD = ? ");
            sql.append("      AND A_EIGYO_CD > 0 ");
            sql.append("      AND A_SC_CD = 0) ");
            sql.append(" OR A.A_SC_CD IN ");
            sql.append("   (SELECT A_SC_CD FROM E_USER ");
            sql.append("    WHERE A_TERM_ID = ? ");
            sql.append("      AND A_USERKBN_CD = ? ");
            sql.append("      AND A_EIGYO_CD > 0 ");
            sql.append("      AND A_SC_CD > 0))");

            altSearch.add(req.getTermId());
            altSearch.add(transInt2Integer(req.getUserKbnCd()));
            altSearch.add(req.getTermId());
            altSearch.add(transInt2Integer(req.getUserKbnCd()));
            altSearch.add(req.getTermId());
            altSearch.add(transInt2Integer(req.getUserKbnCd()));

        }

        // エリア条件の追加
        if (req.getSitenCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND A.A_SITEN_CD = ? ");
            altSearch.add(transInt2Integer(req.getSitenCd()));
        }

        // 県域条件の追加
        if (req.getEigyoCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND A.A_EIGYO_CD = ? ");
            altSearch.add(transInt2Integer(req.getEigyoCd()));
        }

        // サービスセンタ条件の追加
        if (req.getScCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND A.A_SC_CD = ? ");
            altSearch.add(transInt2Integer(req.getScCd()));
        }

        // ビルＩＤ条件の追加
        if (req.getBillId() != null) {
            sql.append(" AND A.A_BILL_ID = ? ");
            altSearch.add(req.getBillId().trim());
        }

        // 監視装置ＩＤ条件の追加
        if (req.getSotiId() != null) {
            sql.append(" AND ").append(sotiIdClumNm).append(" = ? ");
            altSearch.add(req.getSotiId().trim());
        }

        // 設置フロアＣＤ条件の追加
        if (req.getFloorCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND A.A_FLOOR_CD = ? ");
            altSearch.add(transInt2Integer(req.getFloorCd()));
        }

        // 資産管理会社ＣＤ条件の追加
        if (req.getSisnkaiCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND ").append(sisanClumNm).append(" = ? ");
            altSearch.add(transInt2Integer(req.getSisnkaiCd()));
        }

        // 資産管理事業所ＣＤ条件の追加
        if (req.getSisnjgshCd() != NullValueConstants.INT_NULL && selJgsCd) {
            sql.append(" AND A.A_SISNJGSH_CD = ? ");
            altSearch.add(transInt2Integer(req.getSisnjgshCd()));
        }

        // 装置郡
        if (req.getSotignCd() != NullValueConstants.INT_NULL && selSgnFlg) {
            sql.append(" AND ").append(sotignClumNm).append(" = ? ");
            altSearch.add(transInt2Integer(req.getSotignCd()));
        }

        // 試験要求開始日時
        if (req.getStartDt() != null) {
            sql.append(" AND ").append(dateClumName).append(" >= TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS')");
            altSearch.add(sdfTime.format(new Date(req.getStartDt().getTime())));
        }

        // 試験要求終了日時
        if (req.getOverDt() != null) {
            sql.append(" AND ").append(dateClumName).append(" <= TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS')");
            altSearch.add(sdfTime.format(new Date(req.getOverDt().getTime())));
        }

        return sql.toString();
    }


    /**
     * <p>[概 要] 対応基本＋対応履歴用のWHERE句を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 検索条件
     * @param dateClumName 日付項目名称
     * @param sisanClumNm 資産管理会社項目
     * @param sotiIdClumNm 装置ID項目
     * @param selJgsCd 資産事業所CD
     * @param selSgnFlg 装置郡を検索条件に付加するかの区分
     * @param altSearch バインドする検索条件
     * @return 編集済みSQL文
     */
    private String supportBasicHistoryWhere(EventHistorySrchReqBO req, String dateClumName,
                String sisanClumNm, String sotiIdClumNm, boolean selJgsCd, boolean selSgnFlg, ArrayList altSearch) {

        SimpleDateFormat sdfTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        // SQL文を生成します。
        StringBuffer sql = new StringBuffer();

        // 情報表示端末ユーザor災対・情報端末orお客様監視端末で県域支店が指定されているユーザの場合
        if ((req.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                || req.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                || req.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                && req.getSitenFlg() == 1) {

            sql.append(" AND (J.A_SITEN_CD IN ");
            sql.append("  (SELECT A_SITEN_CD FROM E_USER ");
            sql.append("   WHERE A_TERM_ID = ? ");
            sql.append("     AND A_USERKBN_CD = ? ");
            sql.append("     AND A_EIGYO_CD = 0 ");
            sql.append("     AND A_SC_CD = 0) ");
            sql.append(" OR J.A_EIGYO_CD IN ");
            sql.append("   (SELECT A_EIGYO_CD FROM E_USER ");
            sql.append("    WHERE A_TERM_ID = ? ");
            sql.append("      AND A_USERKBN_CD = ? ");
            sql.append("      AND A_EIGYO_CD > 0 ");
            sql.append("      AND A_SC_CD = 0) ");
            sql.append(" OR J.A_SC_CD IN ");
            sql.append("   (SELECT A_SC_CD FROM E_USER ");
            sql.append("    WHERE A_TERM_ID = ? ");
            sql.append("      AND A_USERKBN_CD = ? ");
            sql.append("      AND A_EIGYO_CD > 0 ");
            sql.append("      AND A_SC_CD > 0))");

            altSearch.add(req.getTermId());
            altSearch.add(transInt2Integer(req.getUserKbnCd()));
            altSearch.add(req.getTermId());
            altSearch.add(transInt2Integer(req.getUserKbnCd()));
            altSearch.add(req.getTermId());
            altSearch.add(transInt2Integer(req.getUserKbnCd()));

        }

        // エリア条件の追加
        if (req.getSitenCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND J.A_SITEN_CD = ? ");
            altSearch.add(transInt2Integer(req.getSitenCd()));
        }

        // 県域条件の追加
        if (req.getEigyoCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND J.A_EIGYO_CD = ? ");
            altSearch.add(transInt2Integer(req.getEigyoCd()));
        }

        // サービスセンタ条件の追加
        if (req.getScCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND J.A_SC_CD = ? ");
            altSearch.add(transInt2Integer(req.getScCd()));
        }

        // ビルＩＤ条件の追加
        if (req.getBillId() != null) {
            sql.append(" AND J.A_BILL_ID = ? ");
            altSearch.add(req.getBillId().trim());
        }

        // 監視装置ＩＤ条件の追加
        if (req.getSotiId() != null) {
            sql.append(" AND ").append(sotiIdClumNm).append(" = ? ");
            altSearch.add(req.getSotiId().trim());
        }

        // 設置フロアＣＤ条件の追加
        if (req.getFloorCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND J.A_FLOOR_CD = ? ");
            altSearch.add(transInt2Integer(req.getFloorCd()));
        }

        // 資産管理会社ＣＤ条件の追加
        if (req.getSisnkaiCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND ").append(sisanClumNm).append(" = ? ");
            altSearch.add(transInt2Integer(req.getSisnkaiCd()));
        }

        // 資産管理事業所ＣＤ条件の追加
        if (req.getSisnjgshCd() != NullValueConstants.INT_NULL && selJgsCd) {
            sql.append(" AND J.A_SISNJGSH_CD = ? ");
            altSearch.add(transInt2Integer(req.getSisnjgshCd()));
        }

        // 装置郡
        if (req.getSotignCd() != NullValueConstants.INT_NULL && selSgnFlg) {
            sql.append(" AND T.A_SOTIGN_CD = ? ");
            altSearch.add(transInt2Integer(req.getSotignCd()));
        }

        // 試験要求開始日時
        if (req.getStartDt() != null) {
            sql.append(" AND ").append(dateClumName).append(" >= TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS')");
            altSearch.add(sdfTime.format(new Date(req.getStartDt().getTime())));
        }

        // 試験要求終了日時
        if (req.getOverDt() != null) {
            sql.append(" AND ").append(dateClumName).append(" <= TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS')");
            altSearch.add(sdfTime.format(new Date(req.getOverDt().getTime())));
        }

        return sql.toString();
    }

    /**
     * <p>[概 要] 共通検索条件からSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 検索条件
     * @param dateClumName 日付項目を表すカラム名
     * @param sisanClumNm 資産管理会社を表すカラム名
     * @param sotiIdClumNm 監視装置IDを表すカラム名
     * @param sotignClumNm 装置郡CDを表すカラム名
     * @param altSearch バインドする検索条件
     * @param blnSgnFlg 装置郡を検索条件に付加するかの区分
     * @return 編集済みSQL文
     */
    private String commWhereSql(EventHistorySrchReqBO req, String dateClumName,
                String sisanClumNm, String sotiIdClumNm, String sotignClumNm, ArrayList altSearch, boolean blnSgnFlg) {
        return commWhereSql(req, dateClumName, sisanClumNm, sotiIdClumNm, sotignClumNm, true, blnSgnFlg, altSearch);
    }


    /**
     * <p>[概 要] Objectからintへ変換する関数です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param obj 編集元データ
     * @return 編集済みデータ
     */
    private int transObj2Int(Object obj) {
        int rtnInt = NullValueConstants.INT_NULL;
        if (obj != null) {
            rtnInt = Integer.parseInt(obj.toString());
        }
        return rtnInt;
    }

    /**
     * <p>[概 要] int型の値をObjectに格納できる値に変換する関数です。</p>
     * <p>[詳 細] int型の値をオブジェクトに格納する為にIntegerクラスにラップさせます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 編集元データ
     * @return 編集済みデータ
     */
    private Integer transInt2Integer(int val) {
        return new Integer(val);
    }

    /**
     * <p>[概 要] 警報履歴テーブルのFROM句のSQLを設定するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @param query SQL文字列
     * @throws SQLException データベースアクセスエラーの場合
     */

     private void setAlarmHistoryFrom(EventHistorySrchReqBO req, StringBuffer query
              ) throws SQLException {

        // 故障・停電・しきい値の選択がある場合
        query.append(FROM_SIKI_VALUE_SQL);

        if (req.getOutJoken() == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
            query.append(FROM_ALARM_HIS_PAIR_SQL);
        }

    }

    /**
     * <p>[概 要] 診断テーブルの検索条件のSQLを設定するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @param bo DBConnection オブジェクト
     * @param query SQL文字列
     * @param altSearch バインドする検索条件
     * @param tableNm テーブル別名称
     * @param dateflg 日付条件付加フラグ
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void setSindanInfoWhere(EventHistorySrchReqBO req, SComDBAccessBO bo, StringBuffer query,
                                    String tableNm, ArrayList altSearch, boolean dateflg) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        // SQL文を生成します。
        StringBuffer sql = new StringBuffer();

        // 日付を条件に含める場合
        if (dateflg) {
            SimpleDateFormat sdfTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

            sql.append(" AND  (").append(tableNm).append("A.A_TIME  >=  TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS') ");
            sql.append(" AND   ").append(tableNm).append("A.A_TIME  <=  TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS')) ");

            // 検索条件の時計情報
            altSearch.add(sdfTime.format(new Date(req.getStartDt().getTime())));
            altSearch.add(sdfTime.format(new Date(req.getOverDt().getTime())));
        }

        // エリア条件の追加
        if (req.getSitenCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND ").append(tableNm).append("A.A_SITEN_CD = ? ");
            altSearch.add(transInt2Integer(req.getSitenCd()));
        }

        // 県域条件の追加
        if (req.getEigyoCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND ").append(tableNm).append("A.A_EIGYO_CD = ? ");
            altSearch.add(transInt2Integer(req.getEigyoCd()));
        }

        // サービスセンタ条件の追加
        if (req.getScCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND ").append(tableNm).append("A.A_SC_CD = ? ");
            altSearch.add(transInt2Integer(req.getScCd()));
        }

        // ビルＩＤ条件の追加（ビルまたがりの装置検索を考慮）
        if (req.getBillId() != null && req.getSotiId() == null) {
            sql.append(" AND ").append(tableNm).append("A.A_BILL_ID = ? ");
            altSearch.add(req.getBillId().trim());
        }



        // 設置フロアＣＤ条件の追加
        if (req.getFloorCd()  != NullValueConstants.INT_NULL && req.getSotiId() == null) {
            sql.append(" AND ").append(tableNm).append("A.A_FLOOR_CD = ? ");
            altSearch.add(transInt2Integer(req.getFloorCd()));
        }

        // 監視装置ＩＤ条件の追加
        if (req.getSotiId() != null) {
            sql.append(" AND (").append(tableNm).append("A.A_SOTI_ID = ? OR ")
                .append(tableNm).append("A.A_KO_SOTI_ID = ?) ");
            altSearch.add(req.getSotiId().trim());
            altSearch.add(req.getSotiId().trim());
        }

        // 資産管理会社ＣＤ条件の追加
        if (req.getSisnkaiCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND ").append(tableNm).append("G.A_SISNKAI_CD = ? ");
            altSearch.add(transInt2Integer(req.getSisnkaiCd()));
        }

        // 資産管理事業所ＣＤ条件の追加
        if (req.getSisnjgshCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND ").append(tableNm).append("H.A_SISNJGSH_CD = ? ");
            altSearch.add(transInt2Integer(req.getSisnjgshCd()));
        }

        // 装置群
        if (req.getSotignCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND ((").append(tableNm).append("F1.A_SOTIGN_CD = ? AND ")
                    .append(tableNm).append("A.A_SOTI_ID = A.A_KO_SOTI_ID) ");
            sql.append(" OR ").append(tableNm).append("F2.A_SOTIGN_CD = ?) ");
            altSearch.add(transInt2Integer(req.getSotignCd()));
            altSearch.add(transInt2Integer(req.getSotignCd()));
        }

        // 情報表示端末ユーザor災対・情報端末orお客様監視端末で県域支店が指定されているユーザの場合
        if ((req.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                || req.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                || req.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                && req.getSitenFlg() == 1) {

            sql.append(" AND (").append(tableNm).append("A.A_SITEN_CD IN ");
            sql.append("  (SELECT A_SITEN_CD FROM E_USER ");
            sql.append("   WHERE A_TERM_ID = ? ");
            sql.append("     AND A_USERKBN_CD = ? ");
            sql.append("     AND A_EIGYO_CD = 0 ");
            sql.append("     AND A_SC_CD = 0) ");
            sql.append(" OR ").append(tableNm).append("A.A_EIGYO_CD IN ");
            sql.append("   (SELECT A_EIGYO_CD FROM E_USER ");
            sql.append("    WHERE A_TERM_ID = ? ");
            sql.append("      AND A_USERKBN_CD = ? ");
            sql.append("      AND A_EIGYO_CD > 0 ");
            sql.append("      AND A_SC_CD = 0) ");
            sql.append(" OR ").append(tableNm).append("A.A_SC_CD IN ");
            sql.append("   (SELECT A_SC_CD FROM E_USER ");
            sql.append("    WHERE A_TERM_ID = ? ");
            sql.append("      AND A_USERKBN_CD = ? ");
            sql.append("      AND A_EIGYO_CD > 0 ");
            sql.append("      AND A_SC_CD > 0))");

            altSearch.add(req.getTermId());
            altSearch.add(transInt2Integer(req.getUserKbnCd()));
            altSearch.add(req.getTermId());
            altSearch.add(transInt2Integer(req.getUserKbnCd()));
            altSearch.add(req.getTermId());
            altSearch.add(transInt2Integer(req.getUserKbnCd()));
        }

        if (sql.length() > 0) {
            query.append(sql.toString());
        }
    }

    /**
     * <p>[概 要] DBタイムアウト値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newQueryTimeOut DBタイムアウト値
     */
    public void setQueryTimeOut(int newQueryTimeOut) {
        queryTimeOut = newQueryTimeOut;
    }

}

/*
 * $Log$
 */
