package jp.co.ntt_f.ops.operation.bizcomponent.eventhistory.eventhistorysrch.eventhistorysrch;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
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
// CWK2-0316PT 修正行
//import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
//CWK2-0040SI4 により追加
import jp.co.ntt_f.ops.common.constants.SikibetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SupportRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouKbnConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventAlarmConfirmInfoGetBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchDataBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchReqBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchTeisuuBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistoryTimeSikiGetBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventMeasValInfoGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

// v2_2-33 追加開始
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.EventHistoryDispCP;
// v2_2-33 追加終了

/**
 * <p>[概 要] イベント履歴情報を取得のためのデータベースアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/02 CWK2-0123SI3 対応。
 *            2006/03/10 CWK2-0044SI4、CWK2-0316PT  対応。
 *            2006/03/15 CWK2-0189SI3、CWK2-0180SI3 対応。
 *            2006/03/28 CWK2-0068SI4 対応。
 *            2006/03/29 CWK2-0221SI3 対応。
 *            2006/04/05 CWK2-0069SI4 対応。
 *            2006/04/13 CWK2-0272SI3 対応。
 *            2006/04/17 CWK2-0136SI4 対応。
 *            2006/05/10 CWK2-0040SI4 対応。
 *            2006/05/12 CWK2-0144SP  対応。
 *            2006/06/05 CWK2-0082PT2 対応。
 *            2006/06/07 CWK2-0127PT2 対応。
 *            2006/06/09 CWK2-0153FC  対応。
 *            2006/06/28 CWK2-0175PT2 対応。
 *            2006/07/04 CWK2-0266PT2 対応。
 *            2006/08/09 CWK2-0078MA  対応。
 *            2006/08/09 CWK2-0030MA  対応。
 *            2006/10/16 CWK2-0175MA  対応。
 *            2007/01/11 v2_2-33,28   変更。
 *            2007/03/30 CW22-0263SI  対応。
 *            2011/08/30 故障管理ID：0001313  対応。
 *            2012/08/28 CWII-1547 SIバグ修正</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/03/03 千葉 哲也 CWK2-0123SI3 SQL性能改善
 * @author 2006/03/10 山中 泉   CWK2-0044SI4 バグ修正
 * @author 2006/03/10 千葉 哲也 CWK2-0316PT  試験情報取得部改善
 * @author 2006/03/15 山中 泉   CWK2-0189SI3 SQL性能改善
 * @author 2006/03/15 山中 泉   CWK2-0180SI3 SQL性能改善
 * @author 2006/03/28 千葉 哲也 CWK2-0068SI4 通信異常の警報条件部改修
 * @author 2006/03/29 千葉 哲也 CWK2-0221SI3 対応履歴のSQL性能改善
 * @author 2006/04/05 山中 泉   CWK2-0069SI4 バグ修正
 * @author 2006/04/13 山口 優   CWK2-0272SI3 対応基本・対応履歴のインデックス修正
 * @author 2006/04/17 山口 優   CWK2-0136SI4 対応基本＋対応履歴の関連ファイル取得SQL修正
 * @author 2006/05/10 千葉 哲也 CWK2-0040SI4 診断情報SQL修正
 * @author 2006/05/12 内海 淳, 山口 優 CWK2-0144SP SQL性能改善
 * @author 2006/06/05 山口 優   CWK2-0082PT2 警報確認取得項目変更
 * @author 2006/06/07 山口 優   CWK2-0127PT2 連絡・情報配信、操作履歴対応
 * @author 2006/06/09 山口 優   CWK2-0153FC  計測値表示バグ対応
 * @author 2006/06/28 山口 優   CWK2-0175PT2 ＤＢタイムアウト
 * @author 2006/07/04 山口 優   CWK2-0266PT2 インデックス変更
 * @author 2006/08/09 山口 優   CWK2-0078MA  Long変換対応
 * @author 2006/08/18 山口 優   CWK2-0030MA  アラーム通知検索対応
 * @author 2006/10/16 山口 優   CWK2-0175MA  診断情報Clob対応
 * @author 2007/01/11 松島 寿   v2_2-33,28 変更
 * @author 2007/03/30 松島 寿   CW22-0263SI 対応
 * @author 2011/08/30 方 頴慧   故障管理ID：0001313 対応
 * @author 2012/08/28 尹 喜眞 CWII-1547 SIバグ修正
 * @author 2020/07/20 松山 勝彦 CWIII-1478 対応
 */
public class EventHistorySrchDataGetDAO extends SComDBAccessDAO {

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
    private static final String rcsid = "$Id: EventHistorySrchDataGetDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * クラス名称です。
     */
    private static final String CLASS_NAME = "EventHistorySrchDataGetDAO";

    /**
     * 制御不可結果の文字列です。
     */
    private static final String DEF_SEIGYO_KEKA = "異常なし";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "イベント履歴情報取得DAO";

    /**
     * 警報詳細を格納する最大件数 です。
     */
    private static final int KEIHO_MAX_COMP_COUNT = 5;

    // CWK2-0266PT2 追加開始
    /**
     * 変換文字列です。
     */
    private static final String REPLACE_STRING = "XXXXXXXXXX";
    // CWK2-0266PT2 追加終了

    // v2_2-33 追加開始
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
    // v2_2-33 追加終了

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EventHistorySrchDataGetDAO");

    // CWK2-0123SI3 修正開始
    // CWK2-0144SP 修正開始
//    /**
//     * 警報履歴件数取得用のヒント句です。
//     */
//    private static final String KEIHOR_COUNT_HINT =
//            DBUtil.createSelHint("INDEX(A E_KEIHOR_N1) INDEX(F E_SOTI_P) USE_NL(A F)", CLASS_NAME);
//
//    /**
//     * 警報履歴取得用のヒント句です。
//     */
//    private static final String KEIHOR_SERCH_HINT =
//            DBUtil.createSelHint("INDEX(A E_KEIHOR_P E_KEIHOR_N1 E_KEIHOR_N2 E_KEIHOR_N3 E_KEIHOR_N4"
//                   + " E_KEIHOR_N5 E_KEIHOR_N7 E_KEIHOR_N8 E_KEIHOR_N9 E_KEIHOR_N10 E_KEIHOR_N11 E_KEIHOR_N12)"
//                   + "  INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P) INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P)"
//                   + "  INDEX(D E_SC_P) INDEX(F1 E_SOTI_N1 E_SOTI_P) INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P)"
//                   + "  INDEX(G E_SISNKAI_P) INDEX(H E_SISNJGSH_P) INDEX(I E_SISNKAI_P) INDEX(Y E_KIKAKU_N1)"
//                   + "  INDEX(Z E_TERM_U1) INDEX(P1 E_XFER_P) INDEX(P2 E_XFERUNIT_P) INDEX(P3 E_CENTER_DIV_P)"
//                   + "  INDEX(P4 E_KANNIRE_P) USE_NL(A B B1 B2 C D G H I F1 F2 F3 Y Z P1 P2 P3 P4)", CLASS_NAME);
//
//    /**
//     * 警報履歴の停電原因取得用のヒント句です。
//     */
//    private static final String KEIHOR_SERCH_TIDEN_HINT =
//            DBUtil.createSelHint("INDEX(A E_KEIHOR_P E_KEIHOR_N1 E_KEIHOR_N2 E_KEIHOR_N3 E_KEIHOR_N4 E_KEIHOR_N5"
//                   + " E_KEIHOR_N7 E_KEIHOR_N8 E_KEIHOR_N9 E_KEIHOR_N10 E_KEIHOR_N11 E_KEIHOR_N12)"
//                   + " INDEX(T1 E_TAIOU_N6) INDEX(T2 E_TIDEN_GAIN_P)", CLASS_NAME);

    // CWK2-0266PT2 追加開始
    /**
     * INDEX E_KEIHOR_N1です。
     */
    private static final String INDEX_E_KEIHOR_N1 = "E_KEIHOR_N1";

    /**
     * INDEX E_KEIHOR_N2です。
     */
    private static final String INDEX_E_KEIHOR_N2 = "E_KEIHOR_N2";
    // CWK2-0266PT2 追加終了

    /**
     * 警報履歴取得用のヒント句です。
     */
    private static final String KEIHOR_SERCH_HINT =
        // CWK2-0266PT2 修正行
//        DBUtil.createSelHint("INDEX(A E_KEIHOR_N1 E_KEIHOR_N2) INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P) "
        //CWIII-1478 変更開始
        //DBUtil.createSelHint("INDEX(A " + REPLACE_STRING + ") INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P) "
               //+ " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P) INDEX(D E_SC_P) INDEX(F1 E_SOTI_P) "
               //+ " INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P) INDEX(G E_SISNKAI_P) INDEX(H E_SISNJGSH_P) "
               //+ " INDEX(I E_SISNKAI_P) INDEX(Y E_KIKAKU_N1) INDEX(Z E_TERM_U1) INDEX(P1 E_XFER_P) "
               //+ " INDEX(P2 E_XFERUNIT_P) INDEX(P3 E_CENTER_DIV_P) INDEX(P4 E_KANNIRE_P) INDEX(K1 E_KIKEISOKUR_N1) "
               //+ " INDEX(K2 E_SETTEI_SBT_P) INDEX(L1 E_TIME_SIKI_P) INDEX(L2 E_SETTEI_SBT_P) INDEX(L3 E_SETTEI_SBT_P) "
               // v2_2-33 変更開始
               //+ " USE_NL(A B B1 B2 C D G H I F1 F2 F3 Y Z P1 P2 P3 P4 K1 K2 L1 L2 L3)", CLASS_NAME);
               //+ " INDEX(AA E_KEIHOR_P) "
               //+ " USE_NL(A B B1 B2 C D G H I F1 F2 F3 Y Z P1 P2 P3 P4 K1 K2 L1 L2 L3 AA)", CLASS_NAME);
               // v2_2-33 変更終了
        DBUtil.createSelHint("", CLASS_NAME);
        //CWIII-1478 変更開始

    /**
     * 警報履歴件数取得用のヒント句です。
     */
    private static final String KEIHOR_COUNT_HINT =
            // CWK2-0266PT2 修正行
//            DBUtil.createSelHint("INDEX(A E_KEIHOR_N1 E_KEIHOR_N2) INDEX(F E_SOTI_P) USE_NL(A F)", CLASS_NAME);
            // v2_2-33 変更開始
            //DBUtil.createSelHint("INDEX(A " + REPLACE_STRING + ") INDEX(F E_SOTI_P) USE_NL(A F)", CLASS_NAME);
            DBUtil.createSelHint("INDEX(A " + REPLACE_STRING
                    + ") INDEX(F E_SOTI_P) INDEX(AA E_KEIHOR_P) USE_NL(A F AA)", CLASS_NAME);
            // v2_2-33 変更終了

    /**
     * 警報履歴の停電原因取得用のヒント句です。
     */
    private static final String KEIHOR_SERCH_TIDEN_HINT =
            // CWK2-0266PT2 修正行
//            DBUtil.createSelHint("INDEX(A E_KEIHOR_N1 E_KEIHOR_N2) "
            //CWIII-1478 変更開始
//            DBUtil.createSelHint("INDEX(A " + REPLACE_STRING + ") "
//                   + " INDEX(T1 E_TAIOU_N6) INDEX(T2 E_TIDEN_GAIN_P)", CLASS_NAME);
            DBUtil.createSelHint("", CLASS_NAME);
            //CWIII-1478 変更終了
    // CWK2-0144SP 修正終了

    // CWK2-0040SI4 修正開始
    /**
     * 警報履歴の計測閾値取得用のヒント句です。
     */
//    private static final String KEIHOR_SERCH_KEISOKU_HINT =
//            DBUtil.createSelHint("USE_NL(K1 K2) INDEX(K1 E_KIKEISOKUR_N1 E_KIKEISOKUR_P)"
//                    + " INDEX(K2 E_SOTISBT_P)", CLASS_NAME);

    /**
     * 警報履歴の時間閾値取得用のヒント句です。
     */
//    private static final String KEIHOR_SERCH_TIME_SIKI_HINT =
//            DBUtil.createSelHint("USE_NL(L1 L2 L3) INDEX(L1 E_TIME_SIKI_P) INDEX(L2 E_SOTISBT_P)"
//                    + " INDEX(L3 E_SOTISBT_P)", CLASS_NAME);
    // CWK2-0040SI4 修正終了

    // CWK2-0144SP 修正開始
//    /**
//     * 警報マスク履歴取得用のヒント句です。
//     */
//    private static final String ALARMMASK_SERCH_HINT =
//            DBUtil.createSelHint("INDEX_SS(A A E_KEIHO_MSKR_N1) INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P)"
//                    + " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P)  INDEX(D E_SC_P) INDEX(F1 E_SOTI_N1 E_SOTI_P)"
//                    + " INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P) INDEX(G E_SISNKAI_P) INDEX(H E_SISNJGSH_P)"
//                    + " INDEX(I E_SISNKAI_P) USE_NL(A B B1 B2 C D F1 F2 F3 G H I)", CLASS_NAME);
//
//    /**
//     * 警報マスク履歴の件数取得用のヒント句です。
//     */
//    private static final String ALARMMASK_COUNT_HINT =
//            DBUtil.createSelHint("INDEX_SS(A E_KEIHO_MSKR_N1) INDEX(B E_SITEN_P) INDEX(C E_EIGYO_P) INDEX(D E_SC_P)"
//                    + " INDEX(E E_KIKIBILL_P) INDEX(F E_SOTI_P) INDEX(G E_SISNKAI_P) INDEX(I E_SISNKAI_P)"
//                    + " USE_NL(A B C D E F G H)", CLASS_NAME);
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
     * 警報マスク履歴の件数取得用のヒント句です。
     */
    private static final String ALARMMASK_COUNT_HINT =
            //CWIII-1478 変更行
            //DBUtil.createSelHint("INDEX_SS(A E_KEIHO_MSKR_N1) INDEX(F E_SOTI_P) USE_NL(A F)", CLASS_NAME);
            DBUtil.createSelHint("", CLASS_NAME);
    // CWK2-0144SP 修正終了

    // CWK2-0030MA 削除開始
//    /**
//     * アラーム通知の件数取得用のヒント句です。
//     */
//    private static final String SUPPORT_ALARM_COUNT_HINT =
//            DBUtil.createSelHint("INDEX(A E_EVENT_N1)", CLASS_NAME);
//
//    /**
//     * アラーム通知の取得用のヒント句です。
//     */
//    private static final String SUPPORT_ALARM_SERCH_HINT =
//            DBUtil.createSelHint("INDEX(A E_EVENT_N1)", CLASS_NAME);
    // CWK2-0030MA 削除終了

    /**
     * 連絡・情報配信履歴の関連ファイル取得用のヒント句です。
     */
    private static final String CONTACT_FILE_SERCH_HINT =
            //CWIII-1478 変更行
            //DBUtil.createSelHint("INDEX(A E_TAIO_TENP_N2)", CLASS_NAME);
            DBUtil.createSelHint("", CLASS_NAME);

    /**
     * 連絡・情報配信履歴の関連ファイル取得時のIN条件用のヒント句です。
     */
    private static final String CONTACT_FILE_SERCH_IN_HINT =
            //CWIII-1478 変更行
            //DBUtil.createSelHint("LEADING(Y) INDEX(X E_REN_HAISN_P) INDEX(Y E_REN_HAISN_S_N2)", CLASS_NAME);
            DBUtil.createSelHint("", CLASS_NAME);

    /**
     * 連絡・情報配信履歴の件数取得用のヒント句です。
     */
    private static final String CONTACT_HIS_COUNT_HINT =
            //CWIII-1478 変更行
            //DBUtil.createSelHint("LEADING(Y) INDEX(X E_REN_HAISN_P) INDEX(Y E_REN_HAISN_S_N2)", CLASS_NAME);
            DBUtil.createSelHint("", CLASS_NAME);    

    // CWK2-0144SP 修正開始
//    /**
//     * 連絡・情報配信履歴取得用のヒント句です。
//     */
//    private static final String CONTACT_HIS_SERCH_HINT =
//            DBUtil.createSelHint("LEADING(Y) INDEX(X E_REN_HAISN_P) INDEX(Y E_REN_HＡISN_S_N2) INDEX(A E_KEIHOR_P )"
//                    + " INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P) INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P)"
//                    + " INDEX(D E_SC_P) INDEX(F1 E_SOTI_N1 E_SOTI_P) INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P)"
//                    + " INDEX(G E_SISNKAI_P) INDEX(H E_SISNJGSH_P) INDEX(I E_SISNKAI_P) INDEX(P1 E_XFER_P)"
//                    + " INDEX(P2 E_XFERUNIT_P) INDEX(P3 E_CENTER_DIV_P) INDEX(P4 E_KANNIRE_P)"
//                    + " USE_NL(X Y A B B1 B2 C D F1 F2 F3 G H I P1 P2 P3 P4)", CLASS_NAME);
    /**
     * 連絡・情報配信履歴取得用のヒント句です。
     */
    private static final String CONTACT_HIS_SERCH_HINT =
            //CWIII-1478 変更開始
//            DBUtil.createSelHint("LEADING(Y) INDEX(X E_REN_HAISN_P) INDEX(Y E_REN_HＡISN_S_N2) INDEX(A E_KEIHOR_P )"
//                    + " INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P) INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P)"
//                    + " INDEX(D E_SC_P) INDEX(F1 E_SOTI_N1 E_SOTI_P) INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P)"
//                    + " INDEX(G E_SISNKAI_P) INDEX(H E_SISNJGSH_P) INDEX(I E_SISNKAI_P) INDEX(P1 E_XFER_P)"
//                    + " INDEX(P2 E_XFERUNIT_P) INDEX(P3 E_CENTER_DIV_P) INDEX(P4 E_KANNIRE_P)"
//                    + " INDEX(O E_MULTIPURP_CODE_P) INDEX(Q E_MULTIPURP_CODE_P) INDEX(R E_MULTIPURP_CODE_P)"
//                    + " INDEX(S E_MULTIPURP_CODE_P)"
//                    + " USE_NL(X Y A B B1 B2 C D F1 F2 F3 G H I P1 P2 P3 P4 O Q R S)", CLASS_NAME);
            DBUtil.createSelHint("", CLASS_NAME);
            //CWIII-1478 変更終了
    // CWK2-0144SP 修正終了

    // CWK2-0144SP 追加開始
    // CWK2-0266PT2 削除開始
//    /**
//     * 変換文字列です。
//     */
//    private static final String REPLACE_STRING = "XXXXXXXXXX";
    // CWK2-0266PT2 削除終了

    /**
     * INDEX E_REMCONTL_N2です。
     */
    private static final String INDEX_E_REMCONTL_N2 = "E_REMCONTL_N2";

    /**
     * INDEX E_REMCONTL_N3です。
     */
    private static final String INDEX_E_REMCONTL_N3 = "E_REMCONTL_N3";
    // CWK2-0144SP 追加終了

    // CWK2-0144SP 修正開始
//    // CWK2-0189SI3 修正開始
////    /**
////     * 一般遠隔制御履歴の件数取得用のヒント句です。
////     */
////    private static final String GENERAL_CONTR_COUNT_HINT =
////            DBUtil.createSelHint("USE_NL(A F X) INDEX_SS(A E_REMCONTL_N1) INDEX(F E_SOTI_P) INDEX(H E_SISNJGSH_P)"
////                    + " INDEX(X E_IPAN_REMCONTL_K_N1)", CLASS_NAME);
//    /**
//     * 一般遠隔制御履歴の件数取得用のヒント句です。
//     */
//    private static final String GENERAL_CONTR_COUNT_HINT =
//            DBUtil.createSelHint("USE_NL(A F X) INDEX(A E_REMCONTL_N2) INDEX(F E_SOTI_P) INDEX(H E_SISNJGSH_P)"
//                    + " INDEX(X E_IPAN_REMCONTL_K_N1)", CLASS_NAME);
//    // CWK2-0189SI3 修正終了
//
//    // CWK2-0189SI3 修正開始
////    /**
////     * 一般遠隔制御履歴取得用のヒント句です。
////     */
////    private static final String GENERAL_CONTR_SERCH_HINT =
////            DBUtil.createSelHint("INDEX(A E_REMCONTL_N1 ) INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P)"
////                + " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P) INDEX(D E_SC_P) INDEX(F1 E_SOTI_N1 E_SOTI_P)"
////                + " INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P) INDEX(G E_SISNKAI_P) INDEX(H E_SISNJGSH_P)"
////                + " INDEX(I E_SISNKAI_P) INDEX(X1 E_IPAN_REMCONTL_K_N1) INDEX(X2 E_UNREMCONTL_P)"
////                + " INDEX(X3 E_ERROR_P) USE_NL(A B B1 B2 C D F1 F2 F3 G H I X1 X2 X3)", CLASS_NAME);
//    /**
//     * 一般遠隔制御履歴取得用のヒント句です。
//     */
//    private static final String GENERAL_CONTR_SERCH_HINT =
//            DBUtil.createSelHint("INDEX(A E_REMCONTL_N2) INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P)"
//                    + " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P) INDEX(D E_SC_P) INDEX(F1 E_SOTI_N1 E_SOTI_P)"
//                    + " INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P) INDEX(G E_SISNKAI_P) INDEX(H E_SISNJGSH_P)"
//                    + " INDEX(I E_SISNKAI_P) INDEX(X1 E_IPAN_REMCONTL_K_N1) INDEX(X2 E_UNREMCONTL_P)"
//                    + " INDEX(X3 E_ERROR_P) USE_NL(A B B1 B2 C D F1 F2 F3 G H I X1 X2 X3)", CLASS_NAME);
//    // CWK2-0189SI3 修正終了
    /**
     * 一般遠隔制御履歴の件数取得用のヒント句です。
     */
    private static final String GENERAL_CONTR_COUNT_HINT =
            //CWIII-1478 変更開始
            //DBUtil.createSelHint("USE_NL(A F X) LEADING(A) INDEX(A " + REPLACE_STRING + ") INDEX(F E_SOTI_P)"
                    //+ " INDEX(H E_SISNJGSH_P) INDEX(X E_IPAN_REMCONTL_K_N1)", CLASS_NAME);
            DBUtil.createSelHint("", CLASS_NAME);
            //CWIII-1478 変更終了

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
    // CWK2-0144SP 修正終了

    // CWK2-0144SP 修正開始
//    // CWK2-0189SI3 修正開始
////    /**
////     * ＭＡＣＳ空調設備制御履歴の件数取得用のヒント句です。
////     */
////    private static final String SUPPORT_MACS_CONTR_COUNT_HINT =
////            DBUtil.createSelHint("USE_NL(A F X) INDEX_SS(A E_REMCONTL_N1) INDEX(F E_SOTI_P) INDEX(H E_SISNJGSH_P)"
////                    + "INDEX(X E_MACS_REMCONTL_K_N1) INDEX(X E_MACS_REMCONTL_S_P) USE_NL(A F H X Y)", CLASS_NAME);
//    /**
//     * ＭＡＣＳ空調設備制御履歴の件数取得用のヒント句です。
//     */
//    private static final String SUPPORT_MACS_CONTR_COUNT_HINT =
//            DBUtil.createSelHint("USE_NL(A F X) INDEX(A E_REMCONTL_N2) INDEX(F E_SOTI_P) INDEX(H E_SISNJGSH_P)"
//                    + "INDEX(X E_MACS_REMCONTL_K_N1) INDEX(X E_MACS_REMCONTL_S_P) USE_NL(A F H X Y)", CLASS_NAME);
//    // CWK2-0189SI3 修正終了
//
//    // CWK2-0189SI3 修正開始
////    /**
////     * ＭＡＣＳ空調設備制御履歴取得用のヒント句です。
////     */
////    private static final String SUPPORT_MACS_CONTR_SERCH_HINT =
////            DBUtil.createSelHint("INDEX(A E_REMCONTL_N1) INDEX(B E_SITEN_P)  INDEX(B1 E_KIKIBILL_P)"
////                + " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P)  INDEX(D E_SC_P) INDEX(F1 E_SOTI_N1 E_SOTI_P)"
////                + " INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P)  INDEX(G E_SISNKAI_P) INDEX(H E_SISNJGSH_P)"
////                + " INDEX(I E_SISNKAI_P) INDEX(X1 E_MACS_REMCONTL_K_P) INDEX(X2 E_UNREMCONTL_P)"
////                + " INDEX(X3 E_ERROR_P) USE_NL(A B B1 B2 C D F1 F2 F3 G H I X1 X2 X3)", CLASS_NAME);
//    /**
//     * ＭＡＣＳ空調設備制御履歴取得用のヒント句です。
//     */
//    private static final String SUPPORT_MACS_CONTR_SERCH_HINT =
//            DBUtil.createSelHint("INDEX(A E_REMCONTL_N2) INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P)"
//                    + " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P) INDEX(D E_SC_P) INDEX(F1 E_SOTI_N1 E_SOTI_P)"
//                    + " INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P) INDEX(G E_SISNKAI_P) INDEX(H E_SISNJGSH_P)"
//                    + " INDEX(I E_SISNKAI_P) INDEX(X1 E_MACS_REMCONTL_K_P) INDEX(X2 E_UNREMCONTL_P)"
//                    + " INDEX(X3 E_ERROR_P) USE_NL(A B B1 B2 C D F1 F2 F3 G H I X1 X2 X3)", CLASS_NAME);
//    // CWK2-0189SI3 修正終了
    /**
     * ＭＡＣＳ空調設備制御履歴の件数取得用のヒント句です。
     */
    private static final String SUPPORT_MACS_CONTR_COUNT_HINT =
            //CWIII-1478 変更開始
            //DBUtil.createSelHint("USE_NL(A F X) LEADING(A) INDEX(A " + REPLACE_STRING + ") INDEX(F E_SOTI_P)"
                    //+ " INDEX(H E_SISNJGSH_P) INDEX(X E_MACS_REMCONTL_K_N1) INDEX(Y E_MACS_REMCONTL_S_N1)"
                    //+ " USE_NL(A F H X Y)", CLASS_NAME);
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
    // CWK2-0144SP 修正終了

    // CWK2-0144SP 修正開始
//    /**
//     * 操作履歴の件数取得用のヒント句です。
//     */
//    private static final String SUPPORT_EVENT_HIS_COUNT_HINT =
//            DBUtil.createSelHint("INDEX(F E_SOTI_P) INDEX(A E_EVENT_N1) USE_NL(F A)", CLASS_NAME);
//
//    /**
//     * 操作履歴取得用のヒント句です。
//     */
//    private static final String SUPPORT_EVENT_HIS_SERCH_HINT =
//            DBUtil.createSelHint("INDEX(A E_EVENT_N1) INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P)"
//                    + " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P) INDEX(D E_SC_P) INDEX(F E_XFER_P)"
//                    + " INDEX(F1 E_SOTI_N1 E_SOTI_P) INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P) INDEX(G E_SISNKAI_P)"
//                    + " INDEX(H E_SISNJGSH_P) INDEX(I E_SISNKAI_P) INDEX(L1 E_XFER_P) INDEX(L2 E_XFERUNIT_P)"
//                    + " INDEX(L3 E_CENTER_DIV_P) INDEX(L4 E_KANNIRE_P)"
//                    + " USE_NL(A B B1 B2 C D F1 F2 F3 F11 F12 F13 G H I L1 L2 L3 L4)", CLASS_NAME);

    // CWK2-0266PT2 追加開始
    /**
     * INDEX E_EVENT_N1です。
     */
    private static final String INDEX_E_EVENT_N1 = "E_EVENT_N1";

    /**
     * INDEX E_EVENT_N2です。
     */
    private static final String INDEX_E_EVENT_N2 = "E_EVENT_N2";
    // CWK2-0266PT2 追加終了

    /**
     * 操作履歴の件数取得用のヒント句です。
     */
    private static final String SUPPORT_EVENT_HIS_COUNT_HINT =
            // CWK2-0266PT2 修正行
//            DBUtil.createSelHint("INDEX(F E_SOTI_P) INDEX(A E_EVENT_N2 E_EVENT_N1) USE_NL(F A)", CLASS_NAME);
            //CWIII-1478 変更行
//            DBUtil.createSelHint("INDEX(F E_SOTI_P) INDEX(A " + REPLACE_STRING + ") USE_NL(F A)", CLASS_NAME);
            DBUtil.createSelHint("", CLASS_NAME); 

    /**
     * 操作履歴取得用のヒント句です。
     */
    private static final String SUPPORT_EVENT_HIS_SERCH_HINT =
            // CWK2-0266PT2 修正行
//            DBUtil.createSelHint("INDEX(A E_EVENT_N2 E_EVENT_N1) INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P)"
            //CWIII-1478 変更開始
//           DBUtil.createSelHint("INDEX(A " + REPLACE_STRING + ") INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P)"
//                    + " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P) INDEX(D E_SC_P) INDEX(F E_XFER_P)"
//                    + " INDEX(F1 E_SOTI_N1 E_SOTI_P) INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P) INDEX(G E_SISNKAI_P)"
//                    + " INDEX(H E_SISNJGSH_P) INDEX(I E_SISNKAI_P) INDEX(L1 E_XFER_P) INDEX(L2 E_XFERUNIT_P)"
//                    + " INDEX(L3 E_CENTER_DIV_P) INDEX(L4 E_KANNIRE_P)"
//                    + " USE_NL(A B B1 B2 C D F1 F2 F3 F11 F12 F13 G H I L1 L2 L3 L4)", CLASS_NAME);
            DBUtil.createSelHint("", CLASS_NAME);    
            //CWIII-1478 変更終了
    // CWK2-0144SP 修正終了

    /**
     * システム警報試験の件数取得用のヒント句です。
     */
    private static final String SUPPORT_SYSALARM_COUNT_HINT =
    //CWIII-1478 変更行
    //        DBUtil.createSelHint("USE_NL(A H) INDEX(H E_SISNJGSH_P) INDEX(A E_SYS_SIKEN_N1)", CLASS_NAME);
            DBUtil.createSelHint("", CLASS_NAME);

    // CWK2-0144SP 修正開始
//    /**
//     * システム警報試験取得用のヒント句です。
//     */
//    private static final String SUPPORT_SYSALARM_SERCH_HINT =
//            DBUtil.createSelHint("INDEX_SS(A E_SYS_SIKEN_N1) INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P)"
//                    + " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P) INDEX(D E_SC_P) INDEX(F E_XFER_P)"
//                    + " INDEX(G E_SISNKAI_P) INDEX(H E_SISNJGSH_P) INDEX(I E_SISNKAI_P)"
//                    + " USE_NL(A B B1 B2 C D F1 F2 F3 F11 F12 F13 G H I)", CLASS_NAME);
    /**
     * システム警報試験取得用のヒント句です。
     */
    private static final String SUPPORT_SYSALARM_SERCH_HINT =
    //CWIII-1478 変更開始
    //        DBUtil.createSelHint("INDEX_SS(A E_SYS_SIKEN_N1) INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P)"
    //                + " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P) INDEX(D E_SC_P) INDEX(F E_XFER_P)"
    //                + " INDEX(G E_SISNKAI_P) INDEX(H E_SISNJGSH_P) INDEX(I E_SISNKAI_P)"
    //                + " INDEX(J E_MULTIPURP_CODE_N1) INDEX(K E_MULTIPURP_CODE_N1) INDEX(L E_MULTIPURP_CODE_N1)"
    //                + " USE_NL(A B B1 B2 C D F1 F2 F3 F11 F12 F13 G H I J K L )", CLASS_NAME);
    // CWK2-0144SP 修正終了
            DBUtil.createSelHint("", CLASS_NAME);
    //CWIII-1478 変更終了
    

    // CWK2-0040SI4 修正開始
    /**
     * 汎用コードマスタのヒント句です。
     */
//    private static final String MULTIPURP_CODE_SERCH_HINT =
//            DBUtil.createSelHint("INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_P)", CLASS_NAME);
    // CWK2-0040SI4 修正終了

    // CWK2-0123SI3 修正終了

    //CWK2-0266PT2 追加開始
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
    //CWK2-0266PT2 追加開始

    // CWK2-0180SI3 修正開始
    /**
     * 対応基本カウント用のヒント句です。
     */
    private static final String TAIO_BASIC_COUNT_HINT =
            //CWIII-1478 変更開始
            //DBUtil.createSelHint("USE_NL(A F) INDEX(F E_SOTI_P)"
            //CWK2-0144SP 修正開始
            //        + " INDEX_SS(A E_TAIOU_N10 E_TAIOU_N1 E_TAIOU_N9 E_TAIOU_N5)", CLASS_NAME);
                    // CWK2-0266PT2 修正行
//                    + " INDEX(A E_TAIOU_N5 E_TAIOU_N9 E_TAIOU_N10)", CLASS_NAME);
//                    + " INDEX(A " + REPLACE_STRING + ")", CLASS_NAME);
            //CWK2-0144SP 修正終了
            DBUtil.createSelHint("", CLASS_NAME);
            //CWIII-1478 変更終了

    /**
     * 対応基本用のヒント句です。
     */
    private static final String TAIO_BASIC_HINT =
        //CWIII-1478 変更開始
        //CWK2-0144SP 修正開始
        //DBUtil.createSelHint("INDEX_SS(A E_TAIOU_N10 E_TAIOU_N1 E_TAIOU_N4 E_TAIOU_N9 E_TAIOU_N5)"
        // CWK2-0266PT2 修正行
//        DBUtil.createSelHint("INDEX(A E_TAIOU_N5 E_TAIOU_N9 E_TAIOU_N10)"
//        DBUtil.createSelHint("INDEX(A " + REPLACE_STRING + ")"
        //CWK2-0144SP 修正終了
                //+ " INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P) INDEX(B2 E_MULTIPURP_CODE_P)"
                //CWK2-0144SP 修正開始
                //+ " INDEX(C E_EIGYO_P) INDEX(D E_SC_P) INDEX(F1 E_SOTI_N1 E_SOTI_P)"
                //+ " INDEX(C E_EIGYO_P) INDEX(D E_SC_P) INDEX(F1 E_SOTI_P)"
                //CWK2-0144SP 修正終了
                //+ " INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P) INDEX(I E_SISNKAI_P)"
                //+ " INDEX(J E_JOHOSBT_P) INDEX(K E_JOHOKBN_P) INDEX(L E_TAIO_JTI_P)"
                //+ " INDEX(M E_TAIYO_YSEN_P) INDEX(N E_REN_END_P) INDEX(O E_ZEROHOU_P)"
                //+ " INDEX(P E_REN_DEN_P) INDEX(Q E_KAKETUKE_RE_P) INDEX(R E_SYUURI_P)"
                //+ " INDEX(S E_EKNSA_P) INDEX(T E_TIDEN_GAIN_P) INDEX(U E_KAKETUKE_P)"
                //+ " USE_NL(A B B1 B2 C D F1 F2 F3 I J K L M N O P Q R S T U )"
                //, CLASS_NAME);
        DBUtil.createSelHint("", CLASS_NAME);
        //CWIII-1478 変更終了
    //CWK2-0144SP 追加開始
    /**
     * 関連ファイルリスト（対応履歴）検索用のヒント句です。
     */
    private static final String SUPPORT_FILE_HINT =
            DBUtil.createSelHint("USE_NL(A C F) INDEX(A E_TAIOUR_N3) INDEX(F E_SOTI_P)"
                    + " INDEX(C E_TAIO_TENP_N1)", CLASS_NAME);
        //CWK2-0144SP 追加終了

        //CWK2-0144SP 追加開始
    /**
     * 関連ファイルリスト（対応基本＋履歴）検索用のヒント句です。
     */
    private static final String SUPPORTBASIC_FILE_HINT =
        // CWK2-0266PT2 修正行
//        DBUtil.createSelHint("USE_NL(J A T C) INDEX(J E_TAIOU_N5 E_TAIOU_N9 E_TAIOU_N10)"
        //CWIII-1478 変更開始
        //DBUtil.createSelHint("USE_NL(J A T C) INDEX(J " + REPLACE_STRING + ")"
                //+ "INDEX(A E_TAIOUR_N1) INDEX(T E_SOTI_P) INDEX(C E_TAIO_TENP_N1)", CLASS_NAME);
        DBUtil.createSelHint("", CLASS_NAME);
        //CWIII-1478 変更終了
    //CWK2-0144SP 追加終了

    /**
     * カード番号取得用のヒント句です。
     */
    private static final String CARD_NUMBER_HINT =
            //CWIII-1478 変更行
            //DBUtil.createSelHint("INDEX(A E_KOSYO_U1)", CLASS_NAME);
            DBUtil.createSelHint("", CLASS_NAME);

    /**
     * 対応基本ID取得用のヒント句です。
     */
    private static final String TAIO_ID_GET_HINT =
        //CWK2-0144SP 修正開始
        //DBUtil.createSelHint("INDEX_SS(A E_TAIOU_N10 E_TAIOU_N1 E_TAIOU_N4 E_TAIOU_N9 E_TAIOU_N5)"
        // CWK2-0266PT2 修正行
//        DBUtil.createSelHint("INDEX(A E_TAIOU_N5 E_TAIOU_N9 E_TAIOU_N10)"
        //CWIII-1478 変更開始
        //DBUtil.createSelHint("INDEX(A " + REPLACE_STRING + ")"
        //CWK2-0144SP 修正終了
                //+ " INDEX(F E_SOTI_P) USE_NL(A F)", CLASS_NAME);
        DBUtil.createSelHint("", CLASS_NAME);
        //CWIII-1478 変更終了

    // CWK2-0221SI3 修正開始
    /**
     * 対応履歴カウント用のヒント句です。
     */
    private static final String SUPPORT_HIST_COUNT_HINT =
            //CWK2-0144SP 修正開始
            //DBUtil.createSelHint("INDEX(A E_TAIOUR_N2) INDEX(F E_SOTI_P)", CLASS_NAME);
            DBUtil.createSelHint("INDEX(A E_TAIOUR_N3) INDEX(F E_SOTI_P)", CLASS_NAME);
            //CWK2-0144SP 修正終了
        // CWK2-0221SI3 修正終了

    /**
     * 対応基本 ＋ 対応履歴カウント用のヒント句です。
     */
    private static final String BASIC_SUPPORT_HIST_COUNT_HINT =
        //CWIII-1478 変更開始
        //DBUtil.createSelHint("USE_NL(A T J) INDEX(T E_SOTI_P)"
        //CWK2-0144SP 修正開始
        //        + " INDEX_SS(J E_TAIOU_N10 E_TAIOU_N1 E_TAIOU_N4 E_TAIOU_N9 E_TAIOU_N5)"
                // CWK2-0266PT2 修正行
//                + " INDEX(J E_TAIOU_N5 E_TAIOU_N9 E_TAIOU_N10)"
//                + " INDEX(J " + REPLACE_STRING + ")"
        //CWK2-0144SP 修正終了
    // CWK2-0272SI3 修正行
//                + " INDEX(A E_TAIOUR_P)", CLASS_NAME);
//                + " INDEX(A E_TAIOUR_N1)", CLASS_NAME);
        DBUtil.createSelHint("", CLASS_NAME);
        //CWIII-1478 変更終了
    // CWK2-0221SI3 修正開始
    /**
     * 対応履歴用のヒント句です。
     */
    private static final String SUPPORT_HIST_HINT =
        //CWK2-0144SP 修正開始
        //DBUtil.createSelHint("INDEX_SS(A E_TAIOUR_N2) INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P)"
        //    + " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P) INDEX(D E_SC_P) INDEX(F1 E_SOTI_N1 E_SOTI_P)"
        //    + " INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P) INDEX(I E_SISNKAI_P) INDEX(J E_TAIOU_P)"
        //    + " INDEX(K E_TAIO_KBN_P) INDEX(R E_REN_HAISN_S_P) USE_NL(A B B1 B2 C D F1 F2 F3 I J K R)", CLASS_NAME);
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
        //CWK2-0144SP 修正終了
    // CWK2-0221SI3 修正終了

    /**
     * 対応基本 ＋ 対応履歴用のヒント句です。
     */
    private static final String BASIC_SUPPORT_HIST_HINT =
    // CWK2-0272SI3 修正行
//        DBUtil.createSelHint("INDEX(A E_TAIOUR_P)"
        //CWK2-0144SP 修正開始
        //DBUtil.createSelHint("INDEX(A E_TAIOUR_N1)"
        //        + " INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P) INDEX(B2 E_MULTIPURP_CODE_P)"
        //        + " INDEX(C E_EIGYO_P) INDEX(D E_SC_P) INDEX(F1 E_SOTI_P)"
        //        + " INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P)INDEX(H E_SISNJGSH_P) INDEX(I E_SISNKAI_P)"
        //        + " INDEX_SS(J E_TAIOU_N10 E_TAIOU_N1 E_TAIOU_N4 E_TAIOU_N9 E_TAIOU_N5)"
        //        + " INDEX(K E_TAIO_KBN_P) INDEX(R E_RENTAISN_S_P) INDEX(T E_SOTI_P)"
        //        + " USE_NL(A B B1 B2 C D F1 F2 F3 H I J K R T)", CLASS_NAME);
        //CWIII-1478 変更開始
        //DBUtil.createSelHint("INDEX(A E_TAIOUR_N1) INDEX(B E_SITEN_P) INDEX(B1 E_KIKIBILL_P)"
//                + " INDEX(B2 E_MULTIPURP_CODE_P) INDEX(C E_EIGYO_P) INDEX(D E_SC_P)"
//                + " INDEX(F1 E_SOTI_P) INDEX(F2 E_SOTIGN_P) INDEX(F3 E_SOTISBT_P)"
                // CWK2-0266PT2 修正行
//                + " INDEX(H E_SISNJGSH_P) INDEX(I E_SISNKAI_P) INDEX(J E_TAIOU_N5 E_TAIOU_N9 E_TAIOU_N10)"
//                + " INDEX(H E_SISNJGSH_P) INDEX(I E_SISNKAI_P) INDEX(J " + REPLACE_STRING + ")"
//                + " INDEX(K E_TAIO_KBN_P) INDEX(R E_RENTAISN_S_P) INDEX(T E_SOTI_P)"
//                + " INDEX(O E_MULTIPURP_CODE_P) INDEX(Q E_MULTIPURP_CODE_P) INDEX(S E_MULTIPURP_CODE_P)"
//                + " USE_NL(A B B1 B2 C D F1 F2 F3 H I J K R T O Q S)", CLASS_NAME);
        DBUtil.createSelHint("", CLASS_NAME);
        //CWIII-1478 変更終了
        //CWK2-0144SP 修正終了

    // CWK2-0180SI3 修正終了

    // CWK2-0266PT2 追加開始
    /**
     * INDEX E_SINDAN_N1です。
     */
    private static final String INDEX_E_SINDAN_N1 = "E_SINDAN_N1";

    /**
     * INDEX E_SINDAN_N4です。
     */
    private static final String INDEX_E_SINDAN_N4 = "E_SINDAN_N4";
    // CWK2-0266PT2 追加終了

    // CWK2-0040SI4 修正開始
    /**
     * 診断情報のヒント句です。
     */
    private static final String SINDAN_HINT =
             //CWIII-1478 変更開始
//           DBUtil.createSelHint("USE_NL(A B1 B2 B C D G H I F1 F2 S1 S2 T1 T2) INDEX(A E_SINDAN_N1)"
//                + " INDEX(B1 E_KIKIBILL_P) INDEX(B2 E_MULTIPURP_CODE_P) INDEX(B E_SITEN_P) INDEX(C E_EIGYO_P)"
//                + " INDEX(D E_SC_P) INDEX(G E_SISNKAI_P E_SISNKAI_N1) INDEX(H E_SISNJGSH_P) INDEX(I E_SISNKAI_P)"
//                + " INDEX(F1 E_SOTI_P) INDEX(F2 E_SOTI_P) INDEX(S1 E_SOTIGN_P) INDEX(S2 E_SOTIGN_P)"
//                + " INDEX(T1 E_SOTISBT_P) INDEX(T2 E_SOTISBT_P)", CLASS_NAME);
              DBUtil.createSelHint("", CLASS_NAME);
              //CWIII-1478 変更終了

    /**
     * 診断情報の診断グループ識別取得用のヒント句です。
     */
    private static final String SINDAN_SHINDANG_IN_HINT =
        // CWK2-0266PT2 修正行
//        DBUtil.createSelHint("USE_NL(INA ING INH INF1 INF2) INDEX_SS(INA E_SINDAN_N4)"
        // CWII-1547 SI 修正開始
        //DBUtil.createSelHint("USE_NL(INA ING INH INF1 INF2) INDEX_SS(INA " + REPLACE_STRING + ")"
        //       + " INDEX(ING E_SISNKAI_P E_SISNKAI_N1) INDEX(INH E_SISNJGSH_P) INDEX(INF1 E_SOTI_P)"
        //      + " INDEX(INF2 E_SOTI_P)", CLASS_NAME);
        DBUtil.createSelHint("", CLASS_NAME);
        // CWII-1547 SI 修正終了

    /**
     * 診断情報カウント用のヒント句です。
     */
    private static final String SINDAN_COUNT_HINT =
    // CWII-1547 SI 修正開始
    //        DBUtil.createSelHint("USE_NL(A G H F1 F2) INDEX(A E_SINDAN_N1) INDEX(G E_SISNKAI_P E_SISNKAI_N1)"
    //            + " INDEX(H E_SISNJGSH_P) INDEX(F1 E_SOTI_P) INDEX(F2 E_SOTI_P)", CLASS_NAME);
        DBUtil.createSelHint("", CLASS_NAME);
    // CWII-1547 SI 修正終了

    // CWK2-0040SI4 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(EventHistorySrchDataGetDAO.class);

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

    // CWK2-0082PT2 修正開始
    /**
     * 連絡・情報配信区分名称の検索用 です。
     */
//    private static final String REN_HAISN_SBT = "003021";
    // CWK2-0082PT2 修正終了

    /**
     * 件数制御を行う為のWHERE句のROWNUM です。
     */
    private static final String WHERE_ROWNUM_SQL = "";

    /**
     * システム警報試験件数取得用SELECT句のSQL文です。
     */
    // CWK2-0123SI3 修正行
//    private static final String SELECT_SYSALARM_COUNT_SQL = "SELECT " + HINT
    private static final String SELECT_SYSALARM_COUNT_SQL = "SELECT " + SUPPORT_SYSALARM_COUNT_HINT
            + " COUNT(A.A_SYTSK_ID) DATA_COUNT ";

    /**
     * システム警報試験検索用SELECT句のSQL文です。
     */
    // CWK2-0123SI3 修正行
//    private static final String SELECT_SYSALARM_SQL = "SELECT " + HINT
    private static final String SELECT_SYSALARM_SQL = "SELECT " + SUPPORT_SYSALARM_SERCH_HINT
            + " A.A_SIKEN_YOKYU_DT  AS A_EVENT_DT,"         // イベント日付
            + " A.A_USERKBN_NM      AS A_KTERM_SBT_NM,"     // 端末種別名称
            + " A.A_IP_ADDRESS      AS A_IP_ADDRESS,"       // IPアドレス
            + " A.A_JISSI_KAI_NM    AS A_KAISYA_NM, "       // ユーザ所属会社
            + " A.A_JISSI_BUMN_NM   AS A_BUSYO_NM,"         // ユーザ所属部署
            + " A.A_JISSI_NM        AS A_TANTOSYA_NM,"      // ユーザ名称

            + " DECODE(A.A_SITEN_CD,       NULL, '" + STR_NULL + "', DECODE(B.A_SITEN_RID,     NULL, '"
            +   STR_NO_DATA + "', B.A_SITEN_NM))    AS A_SITEN_NM,"            // エリア名称
            + " A.A_SITEN_CD        AS A_SITEN_CD,"         // エリアCD

            + " DECODE(A.A_EIGYO_CD,       NULL, '" + STR_NULL + "', DECODE(C.A_EIGYO_RID,     NULL, '"
            +   STR_NO_DATA + "', C.A_EIGYO_NM))    AS A_EIGYO_NM,"            // 県域名称
            + " A.A_EIGYO_CD        AS A_EIGYO_CD,"         // 県域CD

            + " DECODE(A.A_SC_CD,          NULL, '" + STR_NULL + "', DECODE(D.A_SC_RID,        NULL, '"
            +   STR_NO_DATA + "', D.A_SC_NM))       AS A_SC_NM,"               // サービスセンタ名称
            + " A.A_SC_CD           AS A_SC_CD,"            // サービスセンタCD

            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_NM))     AS A_BILL_NM,"             // ビル名称
//            + " A.A_BILL_ID         AS A_BILL_ID,"          // ビルID
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_KNM))    AS A_BILL_KNM,"            // ビル読み仮名
//            + " E.A_RANK            AS A_BLRANK_NM,"        // ビルランク
//            + " E.A_BLRANK_CD       AS A_BLRANK_CD,"        // ビルランクCD
//            + " E.A_ENGINE_FLG      AS A_ENGINE_FLG,"       // エンジン有無
//            + " DECODE(A.A_FLOOR_NM,       NULL, DECODE(A.A_FLOOR_CD,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_FLOOR_NM)    AS A_FLOOR_NM,"         // フロア
            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(B1.A_BILL_NM, NULL, '" + STR_NULL + "', B1.A_BILL_NM))) AS A_BILL_NM,"   // ビル名称
            + " A.A_BILL_ID AS A_BILL_ID,"
            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(B1.A_BILL_KNM, NULL, '" + STR_NULL + "', B1.A_BILL_KNM))) AS A_BILL_KNM,"    // ビル読み仮名
            + " B2.A_CODE_PROP_NM AS A_BLRANK_NM," // ビルランク名称
            + " B1.A_BLRANK_CD AS A_BLRANK_CD,"
            + " B1.A_ENGINE_FLG AS A_ENGINE_FLG,"
            + " DECODE(A.A_FLOOR_NM, NULL, '" + STR_NULL + "', A.A_FLOOR_NM) AS A_FLOOR_NM," // フロア名称
            // CWK2-0123SI3 修正終了

            + " A.A_FLOOR_CD        AS A_FLOOR_CD,"         // フロアCD

            + " F.A_XFER_ID         AS A_SOTI_ID,"          // 装置ID
            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_XFER_RID,       NULL, '" + STR_NULL + "', DECODE(F.A_XFER_RID,       NULL, '"
//            +   STR_NO_DATA + "', F.A_XFER_CNM))    AS A_SOT_NM1,"          // 装置名称(共有)
//            + " DECODE(A.A_XFER_RID,       NULL, '" + STR_NULL + "', DECODE(F.A_XFER_RID,       NULL, '"
//            +   STR_NO_DATA + "', F.A_XFER_KNM))    AS A_SOT_NM2,"          // 装置名称(個別)
            + " DECODE(A.A_XFER_RID, NULL, '" + STR_NULL + "', DECODE(F.A_XFER_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F.A_XFER_CNM, NULL, '" + STR_NULL + "', F.A_XFER_CNM))) AS A_SOT_NM1," // 装置名称(共有)
            + " DECODE(A.A_XFER_RID, NULL, '" + STR_NULL + "', DECODE(F.A_XFER_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F.A_XFER_KNM, NULL, '" + STR_NULL + "', F.A_XFER_KNM))) AS A_SOT_NM2," // 装置名称(個別)
            // CWK2-0123SI3 修正終了

            + " F.A_GOKI            AS A_GOKI,"             // 号器

            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_SISNKAI_SO_CD,  NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID,   NULL, '"
//            +   STR_NO_DATA + "', G.A_SISNKAI_NM))  AS A_SISNKAI_NM_SET,"      // 装置資産管理会社

            // CWK2-0040SI4 修正開始
//            + " DECODE(A.A_SISNKAI_SO_CD, NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID, NULL, '"
//            + STR_NO_DATA + "', DECODE(G.A_SISNKAI_NM, NULL, '" + STR_NULL + "', G.A_SISNKAI_NM)))"
//            + " AS A_SISNKAI_NM_SET,"    // 装置資産管理会社
            + " DECODE(A.A_SISNKAI_SO_RID, NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID, NULL, '"
            + STR_NO_DATA + "', DECODE(G.A_SISNKAI_NM, NULL, '" + STR_NULL + "', G.A_SISNKAI_NM)))"
            + " AS A_SISNKAI_NM_SET,"    // 装置資産管理会社
            // CWK2-0040SI4 修正終了
            // CWK2-0123SI3 修正終了

            + " A.A_SISNKAI_SO_CD   AS A_SISNKAI_SO_CD,"    // 装置資産管理会社CD
            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_SISNJGSH_CD,    NULL, '" + STR_NULL + "', DECODE(H.A_SISNJGSH_RID,  NULL, '"
//            +   STR_NO_DATA + "', H.A_SISNJGSH_NM)) AS A_SISNJGSH_NM,"         // 資産管理事業所名称
            // CWK2-0040SI4 修正開始
//          + " DECODE(A.A_SISNJGSH_CD, NULL, '" + STR_NULL + "', DECODE(H.A_SISNJGSH_RID, NULL, '" + STR_NO_DATA + "',"
//            + " DECODE(H.A_SISNJGSH_NM, NULL, '" + STR_NULL + "', H.A_SISNJGSH_NM))) AS A_SISNJGSH_NM," // 資産管理事業所名称
            + " DECODE(A.A_SISNJGSH_RID, NULL, '" + STR_NULL + "',"
            + " DECODE(H.A_SISNJGSH_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(H.A_SISNJGSH_NM, NULL, '" + STR_NULL + "', H.A_SISNJGSH_NM))) AS A_SISNJGSH_NM," // 資産管理事業所名称
            // CWK2-0040SI4 修正終了

            // CWK2-0123SI3 修正終了

            + " H.A_SISNJGSH_CD     AS A_SISNJGSH_CD,"      // 資産管理事業所CD
            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_SISNKAI_BI_CD, NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID,   NULL, '"
//            +   STR_NO_DATA + "', I.A_SISNKAI_NM))  AS A_SISNKAI_NM_BIL,"      // ビル資産管理会社
            // CWK2-0040SI4 修正開始
//            + " DECODE(A.A_SISNKAI_BI_CD, NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID, NULL, '"
//            + STR_NO_DATA + "', DECODE(I.A_SISNKAI_NM, NULL, '" + STR_NULL + "', I.A_SISNKAI_NM)))"
            + " DECODE(A.A_SISNKAI_BK_RID, NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID, NULL, '"
            + STR_NO_DATA + "', DECODE(I.A_SISNKAI_NM, NULL, '" + STR_NULL + "', I.A_SISNKAI_NM)))"
            // CWK2-0040SI4 修正終了

            + " AS A_SISNKAI_NM_BIL,"    // ビル資産管理会社
            // CWK2-0123SI3 修正終了

            + " A.A_SISNKAI_BI_CD   AS A_SISNKAI_BI_CD,"    // ビル資産管理会社CD
            + " A.A_SIKEN_YOKYU_DT  AS A_SIKEN_YOKYU_DT,"   // 試験開始日時
            + " A.A_SIKEN_END_DT    AS A_SIKEN_END_DT,"     // 試験終了日時
            + " A.A_SIKENKM_CD      AS A_SIKENKM_CD,"       // Ｍ系試験結果
            + " A.A_SIKENKB_CD      AS A_SIKENKB_CD,"       // Ｂ系試験結果
            + " A.A_KEIHO_SMJM_FLG  AS A_KEIHO_SMJM_FLG,"   // Ｍ系ＳＭＪ
            + " A.A_KEIHO_MJM_FLG   AS A_KEIHO_MJM_FLG,"    // Ｍ系ＭＪ
            + " A.A_KEIHO_TEIM_FLG  AS A_KEIHO_TEIM_FLG,"   // Ｍ系停電
            + " A.A_KEIHO_MNM_FLG   AS A_KEIHO_MNM_FLG,"    // Ｍ系ＭＮ
            + " A.A_KEIHO_MJB_FLG   AS A_KEIHO_MJB_FLG,"    // Ｂ系ＭＪ
            + " A.A_KEIHO_MNB_FLG   AS A_KEIHO_MNB_FLG,"    // Ｂ系ＭＮ
            + " A.A_ERROR_CD        AS A_ERROR_CD, "        // エラーＣＤ
            // CWK2-0144SP 修正開始
//            + " J.A_SIKENKM         AS A_SIKENKM, "         // 試験結果(Ｍ系)
//            + " K.A_SIKENKB         AS A_SIKENKB, "         // 試験結果(Ｂ系)
//            + " L.A_SKNJIS          AS A_SKNJIS ";          // 試験状態
            + " DECODE(A.A_SIKENKM_CD, NULL, '" + STR_NULL + "', "
            + " DECODE(J.A_CODE_PROP, NULL, '" + STR_NO_DATA + "', "
            + " DECODE(J.A_CODE_PROP_NM, NULL, '" + STR_NULL + "', "
            + " J.A_CODE_PROP_NM))) AS A_SIKENKM, "         // 試験結果(Ｍ系)
            + " DECODE(A.A_SIKENKB_CD, NULL, '" + STR_NULL + "', "
            + " DECODE(K.A_CODE_PROP, NULL, '" + STR_NO_DATA + "', "
            + " DECODE(K.A_CODE_PROP_NM, NULL, '" + STR_NULL + "', "
            + " K.A_CODE_PROP_NM))) AS A_SIKENKB, "         // 試験結果(Ｂ系)
            + " DECODE(A.A_ERROR_CD, NULL, '" + STR_NULL + "', "
            + " DECODE(L.A_CODE_PROP, NULL, '" + STR_NO_DATA + "', "
            + " DECODE(L.A_CODE_PROP_NM, NULL, '" + STR_NULL + "', "
            + " L.A_CODE_PROP_NM))) AS A_SKNJIS ";          // 試験状態
            // CWK2-0144SP 修正終了

    /**
     * システム警報試験カウント用FROM句以降のSQL文です。
     */
    private static final String FROM_SYSALARM_COUNT_SQL = " FROM"
            + " E_SYS_SIKEN A,"  // システムアラーム試験
            + " E_SISNJGSH H"    // 資産管理事業所
            + " WHERE H.A_SISNJGSH_RID(+) = A.A_SISNJGSH_RID"  // 資産管理事業所履歴ID
            + " AND A.A_JYOTAISBT_FLG = " + JyotaiSbtFlgConstants.FIN; // 状態識別フラグ = １（完了）

    /**
     * システム警報試験検索用FROM句以降のSQL文です。
     */
    private static final String FROM_SYSALARM_SQL = " FROM "
            + " E_SYS_SIKEN A, "    // システムアラーム試験
            // CWK2-0123SI3 修正開始
            + " E_KIKIBILL B1,"
            + " E_MULTIPURP_CODE B2,"
            // CWK2-0123SI3 修正終了
            + " E_SITEN     B, "    // エリア
            + " E_EIGYO     C, "    // 県域
            + " E_SC        D, "    // サービスセンタ
            + " E_XFER      F, "    // 情報転送装置
            + " E_SISNKAI   G, "    // 資産管理会社（装置）
            + " E_SISNJGSH  H, "    // 資産管理事業所
            + " E_SISNKAI   I, "    // 資産管理会社（ビル）
            // CWK2-0144SP 修正開始
//            // CWK2-0123SI3 修正開始
////            + " (SELECT "                               //
////            + " B1.A_BILL_RID       AS A_BILL_RID, "    // ビル履歴ID
////            + " B1.A_BILL_ID        AS A_BILL_ID, "     // ビルID
////            + " DECODE(B1.A_BILL_NM,       NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
////            +   STR_NULL + "'), B1.A_BILL_NM)      AS A_BILL_NM, "       // ビル名称
////            + " DECODE(B1.A_BILL_KNM,      NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
////            +   STR_NULL + "'), B1.A_BILL_KNM)     AS A_BILL_KNM, "      // ビル名称（仮）
////            + " B1.A_BLRANK_CD      AS A_BLRANK_CD, "   // ビルランクCD
////            + " B1.A_ENGINE_FLG     AS A_ENGINE_FLG, "  // エンジン有無
////            + " DECODE(B1.A_BLRANK_CD,     NULL, '" + STR_NULL + "', DECODE(B2.A_CODE_PROP,    NULL, '"
////            +   STR_NO_DATA + "', B2.A_CODE_PROP_NM)) AS A_RANK  "          // ビルランク名称
////            + " FROM "                                  //
////            + " E_KIKIBILL       B1, "                  // ビル
////            + " E_MULTIPURP_CODE B2  "                  // 汎用マスタ
////            + " WHERE B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "' "
////            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD ) E, "
//            // CWK2-0123SI3 修正終了
//
//            // CWK2-0123SI3 修正行
////            + " (SELECT A_CODE_PROP As A_SIKENKM_CD, "                  // 試験結果(Ｍ系)ＣＤ
//            + " (SELECT " + MULTIPURP_CODE_SERCH_HINT
//            + " A_CODE_PROP As A_SIKENKM_CD, "                  // 試験結果(Ｍ系)ＣＤ
//            // CWK2-0123SI3 修正開始
////            + " DECODE(A_CODE_PROP_NM,     NULL, DECODE(A_CODE_PROP,        NULL, '" + STR_NULL + "', '"
////            +   STR_NULL + "'), A_CODE_PROP_NM)    As A_SIKENKM "       // 試験結果(Ｍ系)
//            + " DECODE(A_CODE_PROP_NM, NULL, '" + STR_NULL + "', A_CODE_PROP_NM) As A_SIKENKM " // 試験結果(Ｍ系)
//            // CWK2-0123SI3 修正終了
//            + " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.TEST_RESULT + "') J, "
//
//            // CWK2-0123SI3 修正行
////            + " (SELECT A_CODE_PROP As A_SIKENKB_CD, "                  // 試験結果(Ｂ系)ＣＤ
//            + " (SELECT " + MULTIPURP_CODE_SERCH_HINT
//            + " A_CODE_PROP As A_SIKENKB_CD, "                  // 試験結果(Ｂ系)ＣＤ
//            // CWK2-0123SI3 修正開始
////            + " DECODE(A_CODE_PROP_NM,     NULL, DECODE(A_CODE_PROP,        NULL, '" + STR_NULL + "', '"
////            +   STR_NULL + "'), A_CODE_PROP_NM)    As A_SIKENKB "       // 試験結果(Ｂ系)
//            + " DECODE(A_CODE_PROP_NM, NULL, '" + STR_NULL + "', A_CODE_PROP_NM) As A_SIKENKB " // 試験結果(Ｂ系)
//            // CWK2-0123SI3 修正終了
//            + " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.TEST_RESULT + "') K, "
//
//            // CWK2-0123SI3 修正行
////            + " (SELECT A_CODE_PROP As A_ERROR_CD, "                    // エラーＣＤ
//            + " (SELECT " + MULTIPURP_CODE_SERCH_HINT
//            + " A_CODE_PROP As A_ERROR_CD, "                    // エラーＣＤ
//            // CWK2-0123SI3 修正開始
////            + " DECODE(A_CODE_PROP_NM,     NULL, DECODE(A_CODE_PROP,        NULL, '" + STR_NULL + "', '"
////            +   STR_NULL + "'), A_CODE_PROP_NM)    As A_SKNJIS "        // 試験状態
//            + " DECODE(A_CODE_PROP_NM, NULL, '" + STR_NULL + "', A_CODE_PROP_NM) As A_SKNJIS "  // 試験状態
//            // CWK2-0123SI3 修正終了
//            + " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.TEST_STATUS + "') L "
            + " E_MULTIPURP_CODE J, "
            + " E_MULTIPURP_CODE K, "
            + " E_MULTIPURP_CODE L "
            // CWK2-0144SP 修正終了

            + " WHERE B.A_SITEN_RID(+)    = A.A_SITEN_RID "         // エリア履歴ID
            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "         // 県域履歴ID
            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "            // サービスセンタ履歴ID
            // CWK2-0123SI3 修正開始
//            + " AND   E.A_BILL_RID(+)     = A.A_BILL_RID "          // ビルID履歴ID
            + " AND   B1.A_BILL_RID(+) = A.A_BILL_RID"
            + " AND   B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "'"
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD"
            // CWK2-0123SI3 修正終了
            + " AND   F.A_XFER_RID(+)     = A.A_XFER_RID "          // 装置履歴ID
            + " AND   G.A_SISNKAI_RID(+)  = A.A_SISNKAI_SO_RID "    // 設備資産管理会社履歴ID
            + " AND   H.A_SISNJGSH_RID(+) = A.A_SISNJGSH_RID "      // 資産管理事業所履歴ID
            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID "    // ビル資産管理会社履歴ID
            // CWK2-0144SP 修正開始
//            + " AND   J.A_SIKENKM_CD(+)   = A.A_SIKENKM_CD "        // 試験結果(Ｍ系)ＣＤ
//            + " AND   K.A_SIKENKB_CD(+)   = A.A_SIKENKB_CD "        // エラーＣＤ
//            + " AND   L.A_ERROR_CD(+)     = A.A_ERROR_CD "          // ビル資産管理会社履歴ID

            // CWK2-0040SI4 修正開始
//            + " AND   J.A_CODE_PROP(+)    = A.A_SIKENKM_CD "        // 試験結果(Ｍ系)ＣＤ
//            + " AND   J.A_MULTCODE_ID(+)  = '" + MultipurpCodeManager.TEST_RESULT + "' "
//            + " AND   K.A_CODE_PROP(+)    = A.A_SIKENKB_CD "        // エラーＣＤ
//            + " AND   K.A_MULTCODE_ID(+)  = '" + MultipurpCodeManager.TEST_RESULT + "' "
            + " AND   J.A_CODE_PROP(+)    = TO_CHAR(A.A_SIKENKM_CD) "        // 試験結果（Ｍ系）ＣＤ
            + " AND   J.A_MULTCODE_ID(+)  = '" + MultipurpCodeManager.TEST_RESULT + "' "
            + " AND   K.A_CODE_PROP(+)    = TO_CHAR(A.A_SIKENKB_CD) "        // 試験結果（Ｂ系）ＣＤ
            + " AND   K.A_MULTCODE_ID(+)  = '" + MultipurpCodeManager.TEST_RESULT + "' "
            // CWK2-0040SI4 修正終了

            + " AND   L.A_CODE_PROP(+)    = A.A_ERROR_CD "          // エラーＣＤ
            + " AND   L.A_MULTCODE_ID(+)  = '" + MultipurpCodeManager.TEST_STATUS + "' "
            // CWK2-0144SP 修正終了
            + " AND   A.A_JYOTAISBT_FLG   = " + JyotaiSbtFlgConstants.FIN + " "; // 状態識別フラグ = １（完了）

    /**
     * 警報履歴件数取得用SELECT句のSQL文です。
     */
    // CWK2-0123SI3 修正開始
//    private static final String SELECT_ALARM_HIS_COUNT_SQL = "SELECT " + HINT
//            + " COUNT(A.A_KEIHO_ID) DATA_COUNT ";
    private static final String SELECT_ALARM_HIS_COUNT_SQL = "SELECT " + KEIHOR_COUNT_HINT
            + " COUNT(A.A_KEIHO_ID) DATA_COUNT ";
    // CWK2-0123SI3 修正終了

    // v2_2-33 追加開始
    /**
     * 警報履歴（復旧データ）検索用SELECT句のSQLです。（発生・復旧ペア用）
     */
    private static final String SELECT_ALARM_HIS_PAIR_SQL =
             ", AA.A_KHAFU_DT       AS A_RECV_DT,"             // 復旧日時
            + " AA.A_KEIHODT_SBT    AS A_KEIHODT_FU_SBT,"      // 警報復旧識別
            + " AA.A_KEIHO_ID       AS A_KEIHO_ID_RECV,"       // 警報ＩＤ
            + " AA.A_UNIT_SU        AS A_UNIT_SU_RECV,"        // ユニット数
            + " AA.A_HE_HU_FLG      AS A_HE_HU_FLG_RECV,"      // 発生復旧フラグ
            + " AA.A_SINSETU_FLG    AS A_SINSETU_FLG_RECV,"    // 新設中試験モードフラグ
            + " AA.A_TIDENMSK_FLG   AS A_TIDENMSK_FLG_RECV,"   // 停電マスクフラグ
            + " AA.A_TIDENMSKC_FLG  AS A_TIDENMSKC_FLG_RECV,"  // 停電マスク中フラグ
            + " AA.A_KEIHO_MSK_FLG  AS A_KEIHO_MSK_FLG_RECV,"  // 警報マスクフラグ
            + " AA.A_KEIHO_MSKC_FLG AS A_KEIHO_MSK_FLGC_RECV," // 警報マスク中フラグ
            + " AA.A_BKEI_FLG       AS A_BKEI_FLG_RECV,"       // Ｂ系マスク中フラグ
            + " AA.A_RESIKEN_FLG    AS A_RESIKEN_FLG_RECV,"    // ＲＥ試験中フラグ
            + " AA.A_SIKEN_FLG      AS A_SIKEN_FLG_RECV,"      // 装置試験中フラグ
            + " AA.A_ENSIKEN_FLG    AS A_ENSIKEN_FLG_RECV,"    // 遠隔地試験フラグ
            + " AA.A_TUSHINC_FLG    AS A_TUSHINC_FLG_RECV,"    // 通信異常マスク中フラグ
            + " AA.A_HOUDEN_FLG     AS A_HOUDEN_FLG_RECV,"     // 放電マスク中フラグ
            + " AA.A_SHINDAN_G      AS A_SHINDAN_G_RECV,"      // 診断グループ識別
            + " AA.A_KEISOKU_GID    AS A_KEISOKU_GID_RECV";    // 警報測定値グループＩＤ
    // v2_2-33 追加終了

    /**
     * 警報履歴検索用SELECT句のSQL文です。
     */
    // CWK2-0123SI3 修正行
//    private static final String SELECT_ALARM_HIS_SQL = "SELECT " + HINT
    private static final String SELECT_ALARM_HIS_SQL = "SELECT " + KEIHOR_SERCH_HINT
            + " A.A_KHAFU_DT        AS A_EVENT_DT,"         // 発生復旧日付
            + " NULL                AS A_KTERM_SBT_NM,"     // 端末種別名称
            + " Y.A_IP_ADDRESS      AS A_IP_ADDRESS,"       // IPアドレス
            + " Y.A_KAKU_COMP_NM    AS A_KAISYA_NM, "       // ユーザ所属会社
            + " Y.A_KAKU_BUMN_NM    AS A_BUSYO_NM,"         // ユーザ所属部署
            + " Y.A_KAKUNIN_NM      AS A_TANTOSYA_NM,"      // ユーザ名称
            + " Y.A_KAKUNIN_ID      AS A_KAKUNIN_ID,"       // 警報確認ID
            + " Y.A_KAKUNIN_MDT     AS A_KAKUNIN_MDT, "      // 警報確認日時
            + " DECODE(Y.A_TERM_ID,   NULL, '" + STR_NULL + "', DECODE(Z.A_TERM_ID,   NULL, '"
            +   STR_NO_DATA + "', Z.A_TERM_NM))   AS A_TERM_NM,"      // 端末名称
            // CWK2-0082PT2 追加開始
            + " DECODE(Y.A_USERKBN_CD,   NULL, '" + STR_NULL + "', DECODE(U.A_USERKBN_CD,   NULL, '"
            +   STR_NO_DATA + "', U.A_USERKBN_NM))   AS A_USERKBN_NM,"      // 端末種別
            // CWK2-0082PT2 追加終了

            + " DECODE(A.A_SITEN_CD,       NULL, '" + STR_NULL + "', DECODE(B.A_SITEN_RID,     NULL, '"
            +   STR_NO_DATA + "', B.A_SITEN_NM))    AS A_SITEN_NM,"            // エリア名称
            + " A.A_SITEN_CD        AS A_SITEN_CD,"     // エリアCD

            + " DECODE(A.A_EIGYO_CD,       NULL, '" + STR_NULL + "', DECODE(C.A_EIGYO_RID,     NULL, '"
            +   STR_NO_DATA + "', C.A_EIGYO_NM))    AS A_EIGYO_NM,"            // 県域名称
            + " A.A_EIGYO_CD        AS A_EIGYO_CD,"     // 県域CD

            + " DECODE(A.A_SC_CD,          NULL, '" + STR_NULL + "', DECODE(D.A_SC_RID,        NULL, '"
            +   STR_NO_DATA + "', D.A_SC_NM))       AS A_SC_NM,"               // サービスセンタ名称
            + " A.A_SC_CD           AS A_SC_CD,"        // サービスセンタCD

            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_NM))     AS A_BILL_NM,"             // ビル名称
            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(B1.A_BILL_NM, NULL, '" + STR_NULL + "', B1.A_BILL_NM))) AS A_BILL_NM,"
            // CWK2-0123SI3 修正終了
            + " A.A_BILL_ID         AS A_BILL_ID,"         // ビルID
            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_KNM))    AS A_BILL_KNM,"            // ビル読み仮名
//            + " E.A_RANK            AS A_BLRANK_NM,"    // ビルランク
//            + " E.A_BLRANK_CD       AS A_BLRANK_CD,"    // ビルランクCD
//            + " E.A_ENGINE_FLG      AS A_ENGINE_FLG,"   // エンジン有無
//            + " DECODE(A.A_FLOOR_NM,       NULL, DECODE(A.A_FLOOR_CD,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_FLOOR_NM) AS A_FLOOR_NM,"              // フロア
            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(B1.A_BILL_KNM, NULL, '" + STR_NULL + "', B1.A_BILL_KNM))) AS A_BILL_KNM,"
            + " B2.A_CODE_PROP_NM AS A_BLRANK_NM,"  // ビルランク名称
            + " B2.A_CODE_PROP AS A_BLRANK_CD,"     // ビルランクCD
            + " B1.A_ENGINE_FLG AS A_ENGINE_FLG,"   // エンジン有無
            + " DECODE(A.A_FLOOR_NM, NULL, '" + STR_NULL + "', A.A_FLOOR_NM) AS A_FLOOR_NM," // フロア
            // CWK2-0123SI3 修正終了

            + " A.A_FLOOR_CD        AS A_FLOOR_CD,"     // フロアCD

            // CWK2-0123SI3 修正開始
//            + " F.A_SOTI_ID         AS A_SOTI_ID,"      // 装置ID
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F.A_SOT_NM1))     AS A_SOT_NM1,"             // 装置名称(共有)
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F.A_SOT_NM2))     AS A_SOT_NM2,"             // 装置名称(個別)
//            + " F.A_GOKI            AS A_GOKI,"         // 号器
//
//            + " F.A_SOTIGN_CD       AS A_SOTIGN_CD,"    // 装置群ＣＤ
//            + " F.A_SOTISBT_CD      AS A_SOTISBT_CD,"   // 装置種別群ＣＤ
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F.A_SOTIGN_NM))   AS A_SOTIGN_NM,"           // 装置群名称
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F.A_SOTISBT_NM))  AS A_SOTISBT_NM, "         // 装置種別群名称
//            + " A.A_UNIT_SU         AS A_UNIT_SU,"      // ユニット数
            + " F1.A_SOTI_ID         AS A_SOTI_ID,"      // 装置ID
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F1.A_SOT_NM1, NULL, '" + STR_NULL + "', F1.A_SOT_NM1))) AS A_SOT_NM1,"   // 装置名称(共有)
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F1.A_SOT_NM2, NULL, '" + STR_NULL + "', F1.A_SOT_NM2))) AS A_SOT_NM2,"   // 装置名称(個別)
            + " F1.A_GOKI AS A_GOKI,"         // 号器
            + " F1.A_SOTIGN_CD AS A_SOTIGN_CD,"    // 装置群ＣＤ
            + " F1.A_SOTISBT_CD AS A_SOTISBT_CD,"   // 装置種別群ＣＤ
            // CWK2-0153FC 追加行
            + " F1.A_SOTI_IF_CD AS A_SOTI_IF_CD,"   // 設備Ｉ／Ｆ種別

            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F1.A_SOTIGN_CD, NULL, '" + STR_NULL + "', DECODE(F2.A_SOTIGN_CD, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F2.A_SOTIGN_NM, NULL, '" + STR_NULL + "', F2.A_SOTIGN_NM))))) AS A_SOTIGN_NM,"   // 装置郡名称
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F1.A_SOTISBT_CD, NULL, '" + STR_NULL + "', DECODE(F3.A_SOTISBT_CD, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F3.A_SOTISBT_NM, NULL, '" + STR_NULL + "', F3.A_SOTISBT_NM))))) AS A_SOTISBT_NM," // 装置種別郡名称
            // CWK2-0123SI3 修正終了
            + " A.A_UNIT_SU         AS A_UNIT_SU,"      // ユニット数
            // CWK2-0123SI3 修正行
//            + " F.A_UNIT_SYU_MDT    AS A_UNIT_SYU_MDT," // ユニット数取得日時
            + " F1.A_UNIT_SYU_MDT AS A_UNIT_SYU_MDT," // ユニット数取得日時

            // CWK2-0040SI4 修正開始
//            + " DECODE(A.A_SISNKAI_SO_CD,  NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID,   NULL, '"
//            +   STR_NO_DATA + "', G.A_SISNKAI_NM))  AS A_SISNKAI_NM_SET,"      // 装置資産管理会社
            + " DECODE(A.A_SISNKAI_SO_RID,  NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID,   NULL, '"
            +   STR_NO_DATA + "', G.A_SISNKAI_NM))  AS A_SISNKAI_NM_SET,"      // 装置資産管理会社
            // CWK2-0040SI4 修正終了

            + " A.A_SISNKAI_SO_CD   AS A_SISNKAI_SO_CD,"    // 装置資産管理会社CD

            // CWK2-0040SI4 修正開始
//            + " DECODE(A.A_SISNJGSH_CD,    NULL, '" + STR_NULL + "', DECODE(H.A_SISNJGSH_RID,  NULL, '"
//            +   STR_NO_DATA + "', H.A_SISNJGSH_NM)) AS A_SISNJGSH_NM,"         // 資産管理事業所名称
            + " DECODE(A.A_SISNJGSH_RID, NULL, '" + STR_NULL + "', DECODE(H.A_SISNJGSH_RID, NULL, '"
            +   STR_NO_DATA + "', H.A_SISNJGSH_NM)) AS A_SISNJGSH_NM,"         // 資産管理事業所名称
            // CWK2-0040SI4 修正終了

            + " A.A_SISNJGSH_CD     AS A_SISNJGSH_CD,"      // 資産管理事業所CD

            + " DECODE(A.A_SISNKAI_BK_RID, NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID,   NULL, '"
            +   STR_NO_DATA + "', I.A_SISNKAI_NM))  AS A_SISNKAI_NM_BIL,"      // ビル資産管理会社
            + " I.A_SISNKAI_CD      AS A_SISNKAI_BI_CD,"    // ビル資産管理会社CD

            + " T.A_TAIOU_ID        AS A_TAIOU_ID, "        // 対応基本ID
            + " T.A_KEIHO_ID        AS A_KEIHO_ID_T, "      // 警報ID（対応基本En）
            + " DECODE(T.A_TIDEN_GEIN, NULL, '" + STR_NULL + "', T.A_TIDEN_GEIN) AS A_TIDEN_GEIN, " // 停電原因
            + " T.A_TIDEN_GEIN_CD_T AS A_TIDEN_GEIN_CD_T, " // 停電原因CD（停電原因En）
            + " T.A_TIDEN_GEIN_CD   AS A_TIDEN_GEIN_CD,"    // 停電原因CD（対応基本En）

            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_KEIHOU_NM,      NULL, DECODE(A.A_KEIHOU_CD,      NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_KEIHOU_NM)    AS A_KEIHOU_NM,"         // 警報内容名称
//            + " DECODE(A.A_KEIHOUSBT_NM,   NULL, DECODE(A.A_KEIHOUSBT_CD,   NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_KEIHOUSBT_NM) AS A_KEIHOUSBT_NM,"      // 警報種別名称
            + " DECODE(A.A_KEIHOU_NM, NULL, '" + STR_NULL + "', A.A_KEIHOU_NM) AS A_KEIHOU_NM,"             // 警報内容名称
            + " DECODE(A.A_KEIHOUSBT_NM, NULL, '" + STR_NULL + "', A.A_KEIHOUSBT_NM) AS A_KEIHOUSBT_NM,"    // 警報種別名称
            // CWK2-0123SI3 修正終了

            + " A.A_KEIHOU_CD       AS A_KEIHOU_CD,"        // 警報内容CD
            + " A.A_KEIHOUSBT_CD    AS A_KEIHOUSBT_CD,"     // 警報種別CD
            + " A.A_KEIHODT_SBT     AS A_KEIHODT_SBT,"      // 警報日時種別
            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_TAIOUBUNRUI_NM, NULL, DECODE(A.A_TAIOUBUNRUI_CD, NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_TAIOUBUNRUI_NM) AS A_TAIOUBUNRUI_NM,"  // 対応分類名称
            + " DECODE(A.A_TAIOUBUNRUI_NM, NULL, '" + STR_NULL + "', A.A_TAIOUBUNRUI_NM)"
            + " AS A_TAIOUBUNRUI_NM,"  // 対応分類名称
            // CWK2-0123SI3 修正終了
            + " A.A_TAIOUBUNRUI_CD  AS A_TAIOUBUNRUI_CD,"   // 対応分類CD
            + " A.A_HE_HU_FLG       AS A_HE_HU_FLG,"        // 発生・復旧フラグ
            + " A.A_SHINDAN_G       AS A_SHINDAN_G,"        // 診断グループ識別
            + " A.A_KEIHO_ID        AS A_KEIHO_ID,"         // 警報ID
            + " A.A_KEIHO_SIBT_CD   AS A_KEIHO_SIBT_CD,"    // 警報識別ＣＤ
            + " A.A_KEIHO_SIST_CD   AS A_KEIHO_SIST_CD,"    // 警報識別詳細ＣＤ
            + " A.A_KEISOKU_GID     AS A_KEISOKU_GID,"      // 警報計測値グループＩＤ

            + " A.A_MB_FLG          AS A_MB_FLG,"           // Ｍ／Ｂフラグ
            + " A.A_RESIKEN_FLG     AS A_RESIKEN_FLG,"      // ＲＥ試験
            + " A.A_SIKEN_FLG       AS A_SIKEN_FLG,"        // 設備試験
            + " A.A_ENSIKEN_FLG     AS A_ENSIKEN_FLG,"      // 遠隔試験
            + " A.A_SINSETU_FLG     AS A_SINSETU_FLG,"      // 新設中
            + " A.A_KEIHO_MSK_FLG   AS A_KEIHO_MSK_FLG,"    // 警報マスク設定
            + " A.A_KEIHO_MSKC_FLG  AS A_KEIHO_MSKC_FLG,"   // 警報マスク
            + " A.A_TIDENMSK_FLG    AS A_TIDENMSK_FLG,"     // 停電マスク設定
            + " A.A_TIDENMSKC_FLG   AS A_TIDENMSKC_FLG,"    // 停電マスク
            + " A.A_TUSHINC_FLG     AS A_TUSHINC_FLG,"      // 通信異常マスク
            + " A.A_HOUDEN_FLG      AS A_HOUDEN_FLG,"       // 放電中マスク
            + " A.A_BKEI_FLG        AS A_BKEI_FLG, "        // Ｂ系マスク
            + " A.A_YOKUKAI_MDT     AS A_YOKUKAI_MDT, "     // 確認決定日時
            + " A.A_RECV_ID         AS A_RECV_ID, "         // 復旧警報ＩＤ

            + " A.A_SITEN_RID       AS A_SITEN_RID, "       // ブロック支店履歴ＩＤ
            + " A.A_EIGYO_RID       AS A_EIGYO_RID, "       // 県域支店履歴ＩＤ
            + " A.A_SC_RID          AS A_SC_RID, "          // サービスセンタ履歴ＩＤ
            + " A.A_BILL_RID        AS A_BILL_RID, "        // ビル履歴ＩＤ
            + " A.A_KSOUCHI_RID     AS A_KSOUCHI_RID, "     // 監視装置履歴ＩＤ
            + " A.A_SISNKAI_BK_RID  AS A_SISNKAI_BK_RID, "  // 資産管理会社履歴ＩＤ（ビル）
            + " A.A_SISNKAI_SO_RID  AS A_SISNKAI_SO_RID, "  // 資産管理会社履歴ＩＤ（装置）
            + " A.A_SISNJGSH_RID    AS A_SISNJGSH_RID, "    // 資産管理事業所履歴ＩＤ
            + " A.A_KYOYU_FLG       AS A_KYOYU_FLG, "       // 共有フラグ

            // v2_2-28 追加開始
            + " B3.A_CODE_PROP1           AS A_CODE_PROP1, "         // 設定状態識別名称
            + " K1.A_SETTEI_JYOTAISBT_CD  AS A_SETTEI_JYOTAISBT_CD, "  // 設定状態識別ＣＤ
            // v2_2-28 追加終了

            + " P1.A_XFER_ID           AS A_XFER_ID, "             // 情報転送装置ＩＤ
            + " P1.A_XFER_RID          AS A_XFER_RID, "            // 情報転送装置履歴ＩＤ
            + " P1.A_XFER_CNM          AS A_XFER_CNM, "            // 情報転送装置名称（共有）
            + " P1.A_XFER_KNM          AS A_XFER_KNM, "            // 情報転送装置名称（個別）
            + " P1.A_GOKI              AS A_GOKI1, "               // 号器
            + " P2.A_XFERUNIT_ID       AS A_XFERUNIT_ID, "         // 情報転送装置ユニットＩＤ
            + " P2.A_XFERUNIT_RID      AS A_XFERUNIT_RID, "        // 情報転送装置ユニット履歴ＩＤ
            + " P2.A_XFERUNIT_CNM      AS A_XFERUNIT_CNM, "        // 情報転送装置ユニット名称（共有）
            + " P2.A_XFERUNIT_KNM      AS A_XFERUNIT_KNM, "        // 情報転送装置ユニット名称（個別）
            + " P2.A_GOKI              AS A_GOKI2, "               // 号器
            + " P3.A_CENTER_DIV_ID     AS A_CENTER_DIV_ID, "       // センタ接続装置ＩＤ
            + " P3.A_CENTER_DIV_RID    AS A_CENTER_DIV_RID, "      // センタ接続装置履歴ＩＤ
            + " P3.A_CENTER_DIV_C_NM   AS A_CENTER_DIV_C_NM, "     // センタ接続装置名称（共有）
            + " P3.A_CENTER_DIV_K_NM   AS A_CENTER_DIV_K_NM, "     // センタ接続装置名称（個別）
            + " P3.A_GOKI              AS A_GOKI3, "               // 号器
            + " P4.A_KANNIRE_ID        AS A_KANNIRE_ID, "          // 簡易ＲＥＩＤ
            + " P4.A_KANNIRE_RID       AS A_KANNIRE_RID, "         // 簡易ＲＥ履歴ＩＤ
            + " P4.A_KANNIRE_CNM       AS A_KANNIRE_CNM, "         // 簡易RE名称（共有）
            + " P4.A_KANNIRE_KNM       AS A_KANNIRE_KNM, "         // 簡易RE名称（個別）
            + " P4.A_GOKI              AS A_GOKI4 ";               // 号器

    // v2_2-33 追加開始
    /**
     * 警報履歴検索用FROM句のSQLです。
     */
    private static final String FROM_ALARM_HIS_PAIR_SQL =
              ", E_KEIHOR    AA"; // 警報履歴
    // v2_2-33 追加終了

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
            // CWK2-0082PT2 追加行
            + " E_USERKBN   U, " // ユーザ区分
            + " E_KIKAKU    Y, " // 警報確認
            + " E_TERM      Z, " // 端末管理

            + " E_XFER       P1, " // 情報転送装置
            + " E_XFERUNIT   P2, " // 情報転送装置ユニット
            + " E_CENTER_DIV P3, " // センタ接続装置
            + " E_KANNIRE    P4, " // 簡易RE

            // CWK2-0123SI3 修正開始
            + " E_KIKIBILL B1, "        // ビル
            + " E_MULTIPURP_CODE B2, "  // 汎用コード
            // v2_2-28 追加開始
            + " E_MULTIPURP_CODE B3, "
            // v2_2-28 追加終了
            + " E_SOTI F1, "            // 監視装置
            + " E_SOTIGN F2, "          // 装置郡
            + " E_SOTISBT F3, "         // 装置種別郡

//            + " (SELECT " //
//            + " B1.A_BILL_RID     AS A_BILL_RID, "      // ビル履歴ID
//            + " B1.A_BILL_ID      AS A_BILL_ID, "       // ビルID
//            + " DECODE(B1.A_BILL_NM,       NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_NM)      AS A_BILL_NM, "       // ビル名称
//            + " DECODE(B1.A_BILL_KNM,      NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_KNM)     AS A_BILL_KNM, "      // ビル名称（仮）
//            + " B2.A_CODE_PROP    AS A_BLRANK_CD, "     // ビルランクCD
//            + " B1.A_ENGINE_FLG   AS A_ENGINE_FLG, "    // エンジン有無
//            + " DECODE(B1.A_BLRANK_CD,     NULL, '" + STR_NULL + "', DECODE(B2.A_CODE_PROP,    NULL, '"
//            +   STR_NO_DATA + "', B2.A_CODE_PROP_NM)) AS A_RANK  "       // ビルランク名称
//            + " FROM " //
//            + " E_KIKIBILL       B1, " // ビル
//            + " E_MULTIPURP_CODE B2 "  // 汎用マスタ
//            + " WHERE B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "' "
//            + " AND   TO_NUMBER(B2.A_CODE_PROP(+))     = B1.A_BLRANK_CD ) E, "
//
//            + " (SELECT " //
//            + " F1.A_KSOUCHI_RID     AS A_KSOUCHI_RID," // 監視装置履歴ＩＤ
//            + " F1.A_SOTI_ID         AS A_SOTI_ID,"     // 装置ID
//            + " DECODE(F1.A_SOT_NM1,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM1)      AS A_SOT_NM1,"        // 装置名称(共有)
//            + " DECODE(F1.A_SOT_NM2,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM2)      AS A_SOT_NM2,"        // 装置名称(個別)
//            + " F1.A_GOKI            AS A_GOKI,"        // 号器
//            + " F1.A_UNIT_SYU_MDT    AS A_UNIT_SYU_MDT,"// ユニット数取得日時
//            + " F1.A_SOTIGN_CD       AS A_SOTIGN_CD,"   // 装置群ＣＤ
//            + " F1.A_SOTISBT_CD      AS A_SOTISBT_CD,"  // 装置種別群ＣＤ
//            + " DECODE(F1.A_SOTIGN_CD,     NULL, '" + STR_NULL + "', DECODE(F2.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F2.A_SOTIGN_NM))    AS A_SOTIGN_NM,"      // 装置群名称
//            + " DECODE(F1.A_SOTISBT_CD,    NULL, '" + STR_NULL + "', DECODE(F3.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F3.A_SOTISBT_NM))   AS A_SOTISBT_NM "     // 装置種別群名称
//            + " FROM "                  //
//            + " E_SOTI          F1, "   // 監視装置
//            + " E_SOTIGN        F2, "   // 装置群
//            + " E_SOTISBT       F3  "   // 装置種別群
//            + " WHERE F2.A_SOTIGN_CD(+)  = F1.A_SOTIGN_CD "
//            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD) F, "
//
//            + " (SELECT "
//            + " MAX(T1.A_TAIOU_ID) AS A_TAIOU_ID, "
//            + " T1.A_TIDEN_GEIN_CD AS A_TIDEN_GEIN_CD, "
//            + " T2.A_TIDEN_GEIN_CD AS A_TIDEN_GEIN_CD_T, "
//            + " DECODE(T2.A_TIDEN_GEIN_CD, NULL, DECODE(T1.A_TIDEN_GEIN_CD, NULL, '"
//            +   STR_NULL + "', '" + STR_NO_DATA + "'), T2.A_TIDEN_GEIN) AS A_TIDEN_GEIN, "
//            + " T1.A_KEIHO_ID "
//            + " FROM "
//            + " E_TAIOU T1, "
//            + " E_TIDEN_GAIN T2 "
//            + " WHERE T1.A_TIDEN_GEIN_CD = T2.A_TIDEN_GEIN_CD(+) "
//            + " GROUP BY T1.A_TIDEN_GEIN_CD, T2.A_TIDEN_GEIN_CD, T2.A_TIDEN_GEIN, T1.A_KEIHO_ID) T ";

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
            // CWK2-0123SI3 修正終了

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
            // CWK2-0123SI3 修正開始
//            + " AND   E.A_BILL_RID(+)     = A.A_BILL_RID "          // ビルID履歴ID
//            + " AND   F.A_KSOUCHI_RID(+)  = A.A_KSOUCHI_RID "       // 監視装置履歴ID
//            + " AND   F.A_SOTI_ID(+)      = A.A_SOTI_ID "           // 監視装置ID
            + " AND B1.A_BILL_RID(+) = A.A_BILL_RID "
            + " AND B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "' "
            + " AND TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD"
            + " AND F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID "
            + " AND F1.A_SOTI_ID(+) = A.A_SOTI_ID "
            + " AND F2.A_SOTIGN_CD(+) = F1.A_SOTIGN_CD "
            + " AND F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD "
            // CWK2-0123SI3 修正終了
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
            // CWK2-0144SP 修正開始
//            + " AND   Y.A_USERKBN_CD         = Z.A_USERKBN_CD(+)"   // ユーザ区分ＣＤ
//            + " AND   NVL(Y.A_TERM_ID,' ')   = Z.A_TERM_ID(+) ";    // 端末管理ＩＤ
            + " AND Z.A_USERKBN_CD(+) = Y.A_USERKBN_CD "            // ユーザ区分ＣＤ
            // CWK2-0082PT2 修正開始
//            + " AND Z.A_TERM_ID(+) = NVL(Y.A_TERM_ID, ' ') ";       // 端末管理ＩＤ
            + " AND Z.A_TERM_ID(+) = NVL(Y.A_TERM_ID, ' ') "        // 端末管理ＩＤ
            + " AND U.A_USERKBN_CD(+) = Y.A_USERKBN_CD ";           // ユーザ区分ＣＤ
            // CWK2-0082PT2 修正終了
            // CWK2-0144SP 修正終了

    // v2_2-33 追加開始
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
    // v2_2-33 追加終了

    /**
     * 警報マスク履歴数取得用SELECT句のSQL文です。
     */
    // CWK2-0123SI3 修正開始
//    private static final String SELECT_ALARMMASK_COUNT_HIS_SQL = "SELECT " + HINT
    private static final String SELECT_ALARMMASK_COUNT_HIS_SQL = "SELECT " + ALARMMASK_COUNT_HINT
            + " COUNT(A.A_KEIHO_MASK_RID) DATA_COUNT ";
    // CWK2-0123SI3 修正終了

    /**
     * 警報マスク履歴検索用SELECT句のSQL文です。
     */
    // CWK2-0123SI3 修正開始
//    private static final String SELECT_ALARMMASK_HIS_SQL = "SELECT " + HINT
    private static final String SELECT_ALARMMASK_HIS_SQL = "SELECT " + ALARMMASK_SERCH_HINT
    // CWK2-0123SI3 修正終了
            + " A.A_SET_KAI_DT      AS A_EVENT_DT,"         // イベント日付
            + " NULL                AS A_KTERM_SBT_NM,"     // 端末種別名称
            + " NULL                AS A_IP_ADDRESS,"       // IPアドレス
            + " NULL                AS A_KAISYA_NM, "       // ユーザ所属会社
            + " NULL                AS A_BUSYO_NM,"         // ユーザ所属部署
            + " NULL                AS A_TANTOSYA_NM,"      // ユーザ名称

            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_SITEN_CD,       NULL, '" + STR_NULL + "', DECODE(B.A_SITEN_RID,     NULL, '"
//            +   STR_NO_DATA + "', B.A_SITEN_NM))    AS A_SITEN_NM,"            // エリア名称
            + " DECODE(A.A_SITEN_RID,       NULL, '" + STR_NULL + "', DECODE(B.A_SITEN_RID,     NULL, '"
            +   STR_NO_DATA + "', B.A_SITEN_NM))    AS A_SITEN_NM,"            // エリア名称
            // CWK2-0123SI3 修正終了
            + " A.A_SITEN_CD        AS A_SITEN_CD,"         // エリアCD

            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_EIGYO_CD,       NULL, '" + STR_NULL + "', DECODE(C.A_EIGYO_RID,     NULL, '"
//            +   STR_NO_DATA + "', C.A_EIGYO_NM))    AS A_EIGYO_NM,"            // 県域名称
            + " DECODE(A.A_EIGYO_RID,       NULL, '" + STR_NULL + "', DECODE(C.A_EIGYO_RID,     NULL, '"
            +   STR_NO_DATA + "', C.A_EIGYO_NM))    AS A_EIGYO_NM,"            // 県域名称
            // CWK2-0123SI3 修正終了
            + " A.A_EIGYO_CD        AS A_EIGYO_CD,"         // 県域CD

            + " DECODE(A.A_SC_CD,          NULL, '" + STR_NULL + "', DECODE(D.A_SC_RID,        NULL, '"
            +   STR_NO_DATA + "', D.A_SC_NM))       AS A_SC_NM,"               // サービスセンタ名称
            + " A.A_SC_CD           AS A_SC_CD,"            // サービスセンタCD

            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_NM))     AS A_BILL_NM,"             // ビル名称
//            + " A.A_BILL_ID         AS A_BILL_ID,"          // ビルID
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_KNM))    AS A_BILL_KNM,"            // ビル読み仮名
//            + " E.A_RANK            AS A_BLRANK_NM,"        // ビルランク
//            + " E.A_BLRANK_CD       AS A_BLRANK_CD,"        // ビルランクCD
//            + " E.A_ENGINE_FLG      AS A_ENGINE_FLG,"       // エンジン有無
//            + " DECODE(A.A_FLOOR_NM,       NULL, DECODE(A.A_FLOOR_CD,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_FLOOR_NM) AS A_FLOOR_NM,"               // フロア
            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(B1.A_BILL_NM, NULL, '" + STR_NULL + "', B1.A_BILL_NM))) AS A_BILL_NM,"   // ビル名称
            + " A.A_BILL_ID AS A_BILL_ID,"
            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(B1.A_BILL_KNM, NULL, '" + STR_NULL + "', B1.A_BILL_KNM))) AS A_BILL_KNM,"
            + " B2.A_CODE_PROP_NM AS A_BLRANK_NM,"  // ビルランク名称
            + " B1.A_BLRANK_CD AS A_BLRANK_CD,"
            + " B1.A_ENGINE_FLG AS A_ENGINE_FLG,"
            + " DECODE(A.A_FLOOR_NM, NULL, '" + STR_NULL + "', A.A_FLOOR_NM) AS A_FLOOR_NM," // フロア
            // CWK2-0123SI3 修正終了

            + " A.A_FLOOR_CD        AS A_FLOOR_CD,"         // フロアCD

            // CWK2-0123SI3 修正開始
//            + " F.A_SOTI_ID         AS A_SOTI_ID,"          // 装置ID
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F.A_SOT_NM1))     AS A_SOT_NM1,"             // 装置名称(共有)
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F.A_SOT_NM2))     AS A_SOT_NM2,"             // 装置名称(個別)
//            + " F.A_GOKI            AS A_GOKI,"             // 号器
//            + " F.A_SOTIGN_CD       AS A_SOTIGN_CD,"        // 装置群ＣＤ
//            + " F.A_SOTISBT_CD      AS A_SOTISBT_CD,"       // 装置種別群ＣＤ
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F.A_SOTIGN_NM))   AS A_SOTIGN_NM,"           // 装置群名称
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F.A_SOTISBT_NM))  AS A_SOTISBT_NM, "         // 装置種別群名称
//            + " NULL                AS A_UNIT_SU,"          // ユニット数
//            + " F.A_UNIT_SYU_MDT    AS A_UNIT_SYU_MDT,"     // ユニット数取得日時
//            + " DECODE(A.A_SISNKAI_SO_CD,  NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID,   NULL, '"
//            +   STR_NO_DATA + "', G.A_SISNKAI_NM))  AS A_SISNKAI_NM_SET,"      // 装置資産管理会社
//            + " A.A_SISNKAI_SO_CD   AS A_SISNKAI_SO_CD,"    // 装置資産管理会社CD
//            + " DECODE(A.A_SISNKAI_BI_CD, NULL, '"  + STR_NULL + "', DECODE(I.A_SISNKAI_RID,   NULL, '"
//            +   STR_NO_DATA + "', I.A_SISNKAI_NM))  AS A_SISNKAI_NM_BIL,"      // ビル資産管理会社
//            + " A.A_SISNKAI_BI_CD   AS A_SISNKAI_BI_CD, "   // ビル資産管理会社CD
//            + " A.A_SITEN_RID       AS A_SITEN_RID, "       // ブロック支店履歴ＩＤ
//            + " A.A_EIGYO_RID       AS A_EIGYO_RID, "       // 県域支店履歴ＩＤ
//            + " A.A_SC_RID          AS A_SC_RID, "          // サービスセンタ履歴ＩＤ
            + " F1.A_SOTI_ID AS A_SOTI_ID,"
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F1.A_SOT_NM1, NULL, '" + STR_NULL + "', F1.A_SOT_NM1))) AS A_SOT_NM1,"
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F1.A_SOT_NM2, NULL, '" + STR_NULL + "', F1.A_SOT_NM2))) AS A_SOT_NM2,"
            + " F1.A_GOKI AS A_GOKI,"
            + " F1.A_SOTIGN_CD AS A_SOTIGN_CD,"
            + " F1.A_SOTISBT_CD AS A_SOTISBT_CD,"
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F1.A_SOTIGN_CD, NULL, '" + STR_NULL + "', DECODE(F2.A_SOTIGN_CD, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F2.A_SOTIGN_NM, NULL, '" + STR_NULL + "', F2.A_SOTIGN_NM))))) AS A_SOTIGN_NM,"
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F1.A_SOTISBT_CD, NULL, '" + STR_NULL + "', DECODE(F3.A_SOTISBT_CD, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F3.A_SOTISBT_NM, NULL, '" + STR_NULL + "', F3.A_SOTISBT_NM))))) AS A_SOTISBT_NM,"
            + " NULL AS A_UNIT_SU,"
            + " F1.A_UNIT_SYU_MDT AS A_UNIT_SYU_MDT,"

            // CWK2-0040SI4 修正開始
//            + " DECODE(A.A_SISNKAI_SO_CD, NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID, NULL, '"
//            + STR_NO_DATA + "', G.A_SISNKAI_NM)) AS A_SISNKAI_NM_SET,"
            + " DECODE(A.A_SISNKAI_SO_RID, NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID, NULL, '"
            + STR_NO_DATA + "', G.A_SISNKAI_NM)) AS A_SISNKAI_NM_SET,"
            // CWK2-0040SI4 修正終了

            + " A.A_SISNKAI_SO_CD AS A_SISNKAI_SO_CD,"

            // CWK2-0040SI4 修正開始
//            + " DECODE(A.A_SISNKAI_BI_CD, NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID, NULL, '"
//            + STR_NO_DATA + "', I.A_SISNKAI_NM)) AS A_SISNKAI_NM_BIL,"
            + " DECODE(A.A_SISNKAI_BK_RID, NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID, NULL, '"
            + STR_NO_DATA + "', I.A_SISNKAI_NM)) AS A_SISNKAI_NM_BIL,"
            // CWK2-0040SI4 修正終了

            + " A.A_SISNKAI_BI_CD AS A_SISNKAI_BI_CD,"
            + " A.A_SITEN_RID AS A_SITEN_RID,"
            + " A.A_EIGYO_RID AS A_EIGYO_RID,"
            + " A.A_SC_RID AS A_SC_RID,"
            // CWK2-0123SI3 修正終了

            + " A.A_BILL_RID        AS A_BILL_RID, "        // ビル履歴ＩＤ
            + " A.A_KSOUCHI_RID     AS A_KSOUCHI_RID, "     // 監視装置履歴ＩＤ
            + " A.A_SISNKAI_BK_RID  AS A_SISNKAI_BK_RID, "  // 資産管理会社履歴ＩＤ（ビル）
            + " A.A_SISNKAI_SO_RID  AS A_SISNKAI_SO_RID, "  // 資産管理会社履歴ＩＤ（装置）
            + " '1' AS A_TAIOU_SOTISBT_CD, "                // 対応装置種別ＣＤ（固定値）
            + " A.A_JYOTAI_KBN_CD   AS A_JYOTAI_KBN_CD ";   // 状態区分ＣＤ

    /**
     * 警報マスク履歴検索カウント用FROM句以降のSQL文です。
     */
    private static final String FROM_ALARMMASK_HIS_COUNT_SQL = " FROM"
            + " E_KEIHO_MSKR    A, " // 警報マスク履歴
            + " E_SOTI          F  " // 監視装置
            + " WHERE F.A_KSOUCHI_RID (+) = A.A_KSOUCHI_RID ";  // 監視装置履歴ID

    /**
     * 警報マスク履歴検索用FROM句以降のSQL文です。
     */
    private static final String FROM_ALARMMASK_HIS_SQL = " FROM "
            + " E_KEIHO_MSKR    A, " // 警報マスク履歴
            + " E_SITEN         B, " // エリア
            // CWK2-0123SI3 修正開始
            + " E_KIKIBILL B1, "
            + " E_MULTIPURP_CODE B2, "
            // CWK2-0123SI3 修正終了
            + " E_EIGYO         C, " // 県域
            + " E_SC            D, " // サービスセンタ
            + " E_SISNKAI       G, " // 資産管理会社（装置）
            + " E_SISNKAI       I, " // 資産管理会社（ビル）
            // CWK2-0123SI3 修正開始
            + " E_SOTI F1, "
            + " E_SOTIGN F2, "
            + " E_SOTISBT F3 "

//            + " (SELECT "                                   //
//            + " B1.A_BILL_RID  AS A_BILL_RID, "             // ビル履歴ID
//            + " B1.A_BILL_ID      AS A_BILL_ID, "           // ビルID
//            + " DECODE(B1.A_BILL_NM,       NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_NM)      AS A_BILL_NM, "       // ビル名称
//            + " DECODE(B1.A_BILL_KNM,      NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_KNM)     AS A_BILL_KNM, "      // ビル名称（仮）
//            + " B1.A_BLRANK_CD    AS A_BLRANK_CD, "         // ビルランクCD
//            + " B1.A_ENGINE_FLG   AS A_ENGINE_FLG,"         // エンジン有無
//            + " DECODE(B1.A_BLRANK_CD,     NULL, '" + STR_NULL + "', DECODE(B2.A_CODE_PROP,    NULL, '"
//            +   STR_NO_DATA + "', B2.A_CODE_PROP_NM)) AS A_RANK  "          // ビルランク名称
//            + " FROM " //
//            + " E_KIKIBILL       B1, " // ビル
//            + " E_MULTIPURP_CODE B2  " // 汎用マスタ
//            + " WHERE B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "' "
//            + " AND   TO_NUMBER(B2.A_CODE_PROP(+))     = B1.A_BLRANK_CD ) E, "
//
//            + " (SELECT " //
//            + " F1.A_KSOUCHI_RID     AS A_KSOUCHI_RID,"     // 監視装置履歴ＩＤ
//            + " F1.A_SOTI_ID         AS A_SOTI_ID,"         // 装置ID
//            + " DECODE(F1.A_SOT_NM1,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM1)      AS A_SOT_NM1,"        // 装置名称(共有)
//            + " DECODE(F1.A_SOT_NM2,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM2)      AS A_SOT_NM2,"        // 装置名称(個別)
//            + " F1.A_GOKI            AS A_GOKI,"            // 号器
//            + " F1.A_UNIT_SYU_MDT    AS A_UNIT_SYU_MDT,"    // ユニット数取得日時
//            + " F1.A_SOTIGN_CD       AS A_SOTIGN_CD,"       // 装置群ＣＤ
//            + " F1.A_SOTISBT_CD      AS A_SOTISBT_CD,"      // 装置種別群ＣＤ
//            + " DECODE(F1.A_SOTIGN_CD,     NULL, '" + STR_NULL + "', DECODE(F2.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F2.A_SOTIGN_NM))    AS A_SOTIGN_NM,"      // 装置群名称
//            + " DECODE(F1.A_SOTISBT_CD,    NULL, '" + STR_NULL + "', DECODE(F3.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F3.A_SOTISBT_NM))   AS A_SOTISBT_NM "     // 装置種別群名称
//            + " FROM "                  //
//            + " E_SOTI          F1, "   // 監視装置
//            + " E_SOTIGN        F2, "   // 装置群
//            + " E_SOTISBT       F3  "   // 装置種別群
//            + " WHERE F2.A_SOTIGN_CD(+)  = F1.A_SOTIGN_CD "
//            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD) F "
            // CWK2-0123SI3 修正終了

            + " WHERE B.A_SITEN_RID(+)    = A.A_SITEN_RID "         // エリア履歴ID
            // CWK2-0123SI3 修正開始
            + " AND   B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "' "
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD "
            // CWK2-0123SI3 修正終了
            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "         // 県域履歴ID
            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "            // サービスセンタ履歴ID
            // CWK2-0123SI3 修正開始
//            + " AND   E.A_BILL_RID(+)     = A.A_BILL_RID "          // ビルID履歴ID
//            + " AND   F.A_KSOUCHI_RID(+)  = A.A_KSOUCHI_RID "       // 装置履歴ID
            + " AND   B1.A_BILL_RID(+) = A.A_BILL_RID "
            + " AND   F2.A_SOTIGN_CD(+) = F1.A_SOTIGN_CD "
            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD "
            + " AND   F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID "
            // CWK2-0123SI3 修正終了
            + " AND   G.A_SISNKAI_RID(+)  = A.A_SISNKAI_SO_RID "    // 設備資産管理会社履歴ID
            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID ";   // ビル資産管理会社履歴ID

    /**
     * 警報確認数取得用SELECT句のSQL文です。
     */
    private static final String SELECT_ALARM_CONFIRM_COUNT_SQL = "SELECT " + HINT
            + " COUNT(A.A_KEIHO_ID) DATA_COUNT ";

    /**
     * 警報確認検索用SELECT句のSQL文です。
     */
    private static final String SELECT_ALARM_CONFIRM_SQL = "SELECT " + HINT
            + " Y.A_KAKUNIN_MDT     AS A_EVENT_DT,"         // （警報確認日時）イベント日付
            + " X.A_KTERM_SBT_NM    AS A_KTERM_SBT_NM,"     // 端末種別名称
            + " Y.A_IP_ADDRESS      AS A_IP_ADDRESS,"       // IPアドレス
            + " Y.A_KAKU_COMP_NM    AS A_KAISYA_NM, "       // ユーザ所属会社
            + " Y.A_KAKU_BUMN_NM    AS A_BUSYO_NM,"         // ユーザ所属部署
            + " Y.A_KAKUNIN_NM      AS A_TANTOSYA_NM,"      // ユーザ名称

            + " DECODE(A.A_SITEN_CD,       NULL, '" + STR_NULL + "', DECODE(B.A_SITEN_RID,     NULL, '"
            +   STR_NO_DATA + "', B.A_SITEN_NM))    AS A_SITEN_NM,"            // エリア名称
            + " A.A_SITEN_CD        AS A_SITEN_CD,"         // エリアCD

            + " DECODE(A.A_EIGYO_CD,       NULL, '" + STR_NULL + "', DECODE(C.A_EIGYO_RID,     NULL, '"
            +   STR_NO_DATA + "', C.A_EIGYO_NM))    AS A_EIGYO_NM,"            // 県域名称
            + " A.A_EIGYO_CD        AS A_EIGYO_CD,"         // 県域CD

            + " DECODE(A.A_SC_CD,          NULL, '" + STR_NULL + "', DECODE(D.A_SC_RID,        NULL, '"
            +   STR_NO_DATA + "', D.A_SC_NM))       AS A_SC_NM,"               // サービスセンタ名称
            + " A.A_SC_CD           AS A_SC_CD,"            // サービスセンタCD

            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
            +   STR_NO_DATA + "', E.A_BILL_NM))     AS A_BILL_NM,"             // ビル名称
            + " A.A_BILL_ID         AS A_BILL_ID,"          // ビルID
            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
            +   STR_NO_DATA + "', E.A_BILL_KNM))    AS A_BILL_KNM,"            // ビル読み仮名
            + " E.A_RANK            AS A_BLRANK_NM,"        // ビルランク
            + " E.A_BLRANK_CD       AS A_BLRANK_CD,"        // ビルランクCD
            + " E.A_ENGINE_FLG      AS A_ENGINE_FLG,"       // エンジン有無

            + " DECODE(A.A_FLOOR_NM,       NULL, DECODE(A.A_FLOOR_CD,       NULL, '" + STR_NULL + "', '"
            +   STR_NULL + "'), A.A_FLOOR_NM) AS A_FLOOR_NM,"              // フロア
            + " A.A_FLOOR_CD        AS A_FLOOR_CD,"         // フロアCD

            + " F.A_SOTI_ID         AS A_SOTI_ID,"          // 装置ID
            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
            +   STR_NO_DATA + "', F.A_SOT_NM1))     AS A_SOT_NM1,"             // 装置名称(共有)
            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
            +   STR_NO_DATA + "', F.A_SOT_NM2))     AS A_SOT_NM2,"             // 装置名称(個別)
            + " F.A_GOKI            AS A_GOKI,"             // 号器
            + " F.A_SOTIGN_CD       AS A_SOTIGN_CD,"        // 装置群ＣＤ
            + " F.A_SOTISBT_CD      AS A_SOTISBT_CD,"       // 装置種別群ＣＤ
            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
            +   STR_NO_DATA + "', F.A_SOTIGN_NM))   AS A_SOTIGN_NM,"           // 装置群名称
            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
            +   STR_NO_DATA + "', F.A_SOTISBT_NM))  AS A_SOTISBT_NM, "         // 装置種別群名称
            + " A.A_UNIT_SU         AS A_UNIT_SU,"          // ユニット数
            + " F.A_UNIT_SYU_MDT    AS A_UNIT_SYU_MDT,"     // ユニット数取得日時

            // CWK2-0040SI4 修正開始
//            + " DECODE(A.A_SISNKAI_SO_CD,  NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID,   NULL, '"
//            +   STR_NO_DATA + "', G.A_SISNKAI_NM))  AS A_SISNKAI_NM_SET,"      // 装置資産管理会社
            + " DECODE(A.A_SISNKAI_SO_RID,  NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID,   NULL, '"
            +   STR_NO_DATA + "', G.A_SISNKAI_NM))  AS A_SISNKAI_NM_SET,"      // 装置資産管理会社
            // CWK2-0040SI4 修正終了

            + " A.A_SISNKAI_SO_CD   AS A_SISNKAI_SO_CD,"    // 装置資産管理会社CD

            // CWK2-0040SI4 修正開始
//            + " DECODE(A.A_SISNJGSH_CD,    NULL, '" + STR_NULL + "', DECODE(H.A_SISNJGSH_RID,  NULL, '"
//            +   STR_NO_DATA + "', H.A_SISNJGSH_NM)) AS A_SISNJGSH_NM,"         // 資産管理事業所名称
            + " DECODE(A.A_SISNJGSH_RID,    NULL, '" + STR_NULL + "', DECODE(H.A_SISNJGSH_RID,  NULL, '"
            +   STR_NO_DATA + "', H.A_SISNJGSH_NM)) AS A_SISNJGSH_NM,"         // 資産管理事業所名称
            // CWK2-0040SI4 修正終了

            + " A.A_SISNJGSH_CD     AS A_SISNJGSH_CD,"      // 資産管理事業所CD

            + " DECODE(A.A_SISNKAI_BK_RID, NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID,   NULL, '"
            +   STR_NO_DATA + "', I.A_SISNKAI_NM))  AS A_SISNKAI_NM_BIL,"      // ビル資産管理会社
            + " I.A_SISNKAI_CD      AS A_SISNKAI_BI_CD,"    // ビル資産管理会社CD

            // －？対応（DECODE除去）
            + " T.A_KEIHO_ID        AS A_KEIHO_ID_T, "      // 警報ID（対応基本En）
            + " T.A_TIDEN_GEIN      AS A_TIDEN_GEIN, "      // 停電原因（対応基本En）
            + " T.A_TIDEN_GEIN_CD_T AS A_TIDEN_GEIN_CD_T, " // 停電原因（停電原因En）
            + " T.A_TIDEN_GEIN_CD   AS A_TIDEN_GEIN_CD,"    // 停電原因CD

            + " DECODE(A.A_KEIHOU_NM,      NULL, DECODE(A.A_KEIHOU_CD,      NULL, '" + STR_NULL + "', '"
            +   STR_NULL + "'), A.A_KEIHOU_NM)    AS A_KEIHOU_NM,"         // 警報内容名称
            + " DECODE(A.A_KEIHOUSBT_NM,   NULL, DECODE(A.A_KEIHOUSBT_CD,   NULL, '" + STR_NULL + "', '"
            +   STR_NULL + "'), A.A_KEIHOUSBT_NM) AS A_KEIHOUSBT_NM,"      // 警報種別名称
            + " DECODE(A.A_TAIOUBUNRUI_NM, NULL, DECODE(A.A_TAIOUBUNRUI_CD, NULL, '" + STR_NULL + "', '"
            +   STR_NULL + "'), A.A_TAIOUBUNRUI_NM) AS A_TAIOUBUNRUI_NM,"  // 対応分類名称

            + " A.A_KEIHOU_CD       AS A_KEIHOU_CD,"        // 警報内容CD
            + " A.A_KEIHOUSBT_CD    AS A_KEIHOUSBT_CD,"     // 警報種別CD
            + " A.A_TAIOUBUNRUI_CD  AS A_TAIOUBUNRUI_CD,"   // 対応分類CD
            + " A.A_HE_HU_FLG       AS A_HE_HU_FLG,"        // 発生・復旧フラグ

            + " A.A_MB_FLG          AS A_MB_FLG,"           // Ｍ／Ｂフラグ
            + " A.A_RESIKEN_FLG     AS A_RESIKEN_FLG,"      // ＲＥ試験
            + " A.A_SIKEN_FLG       AS A_SIKEN_FLG,"        // 設備試験
            + " A.A_ENSIKEN_FLG     AS A_ENSIKEN_FLG,"      // 遠隔試験
            + " A.A_SINSETU_FLG     AS A_SINSETU_FLG,"      // 新設中
            + " A.A_KEIHO_MSK_FLG   AS A_KEIHO_MSK_FLG,"    // 警報マスク設定
            + " A.A_KEIHO_MSKC_FLG  AS A_KEIHO_MSKC_FLG,"   // 警報マスク
            + " A.A_TIDENMSK_FLG    AS A_TIDENMSK_FLG,"     // 停電マスク設定
            + " A.A_TIDENMSKC_FLG   AS A_TIDENMSKC_FLG,"    // 停電マスク
            + " A.A_TUSHINC_FLG     AS A_TUSHINC_FLG,"      // 通信異常マスク
            + " A.A_HOUDEN_FLG      AS A_HOUDEN_FLG,"       // 放電中マスク
            + " A.A_BKEI_FLG        AS A_BKEI_FLG ";        // Ｂ系マスク

    /**
     * 警報確認検索用FROM句以降のSQL文です。
     */
    private static final String FROM_ALARM_CONFIRM_SQL = " FROM "
            + " E_KEIHOR    A, " // 警報履歴
            + " E_SITEN     B, " // エリア
            + " E_EIGYO     C, " // 県域
            + " E_SC        D, " // サービスセンタ
            + " E_SISNKAI   G, " // 資産管理会社（装置）
            + " E_SISNJGSH  H, " // 資産管理事業所
            + " E_SISNKAI   I, " // 資産管理会社（ビル）
            + " E_KIKAKU    Y, " // 警報確認
            + " E_KTERMSBT  X, " // 監視端末種別
            + " E_TERM      Z, " // 端末管理

            + " (SELECT " //
            + " B1.A_BILL_RID  AS A_BILL_RID, "         // ビル履歴ID
            + " B1.A_BILL_ID      AS A_BILL_ID, "       // ビルID
            + " DECODE(B1.A_BILL_NM,       NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
            +   STR_NULL + "'), B1.A_BILL_NM)      AS A_BILL_NM, "       // ビル名称
            + " DECODE(B1.A_BILL_KNM,      NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
            +   STR_NULL + "'), B1.A_BILL_KNM)     AS A_BILL_KNM, "      // ビル名称（仮）
            + " B1.A_BLRANK_CD    AS A_BLRANK_CD, "     // ビルランクCD
            + " B1.A_ENGINE_FLG   AS A_ENGINE_FLG,"     // エンジン有無
            + " DECODE(B1.A_BLRANK_CD,     NULL, '" + STR_NULL + "', DECODE(B2.A_CODE_PROP,    NULL, '"
            +   STR_NO_DATA + "', B2.A_CODE_PROP_NM)) AS A_RANK  "          // ビルランク名称
            + " FROM " //
            + " E_KIKIBILL       B1, "                  // ビル
            + " E_MULTIPURP_CODE B2  "                  // 汎用マスタ
            + " WHERE B2.A_MULTCODE_ID(+)  = '" + MultipurpCodeManager.BILL_RANK + "' "
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+))     = B1.A_BLRANK_CD ) E, "

            + " (SELECT " //
            + " F1.A_KSOUCHI_RID     AS A_KSOUCHI_RID," // 監視装置履歴ＩＤ
            + " F1.A_SOTI_ID         AS A_SOTI_ID,"     // 装置ID
            + " DECODE(F1.A_SOT_NM1,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
            +   STR_NULL + "'), F1.A_SOT_NM1)      AS A_SOT_NM1,"        // 装置名称(共有)
            + " DECODE(F1.A_SOT_NM2,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
            +   STR_NULL + "'), F1.A_SOT_NM2)      AS A_SOT_NM2,"        // 装置名称(個別)
            + " F1.A_GOKI            AS A_GOKI,"        // 号器
            + " F1.A_UNIT_SYU_MDT    AS A_UNIT_SYU_MDT,"// ユニット数取得日時
            + " F1.A_SOTIGN_CD       AS A_SOTIGN_CD,"   // 装置群ＣＤ
            + " F1.A_SOTISBT_CD      AS A_SOTISBT_CD,"  // 装置種別群ＣＤ
            + " DECODE(F1.A_SOTIGN_CD,     NULL, '" + STR_NULL + "', DECODE(F2.A_SOTIGN_CD,    NULL, '"
            +   STR_NO_DATA + "', F2.A_SOTIGN_NM))    AS A_SOTIGN_NM,"      // 装置群名称
            + " DECODE(F1.A_SOTISBT_CD,    NULL, '" + STR_NULL + "', DECODE(F3.A_SOTIGN_CD,    NULL, '"
            +   STR_NO_DATA + "', F3.A_SOTISBT_NM))   AS A_SOTISBT_NM "     // 装置種別群名称
            + " FROM " //
            + " E_SOTI          F1, " // 監視装置
            + " E_SOTIGN        F2, " // 装置群
            + " E_SOTISBT       F3  " // 装置種別群
            + " WHERE F2.A_SOTIGN_CD(+)  = F1.A_SOTIGN_CD "
            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD) F, "

            // －？対応（取得キー項目追加）
            + " (SELECT " //
            + " T1.A_TIDEN_GEIN_CD AS A_TIDEN_GEIN_CD, "    // 停電原因ＣＤ（対応基本En）
            + " T2.A_TIDEN_GEIN_CD AS A_TIDEN_GEIN_CD_T, "   // 停電原因ＣＤ（停電原因En）
            + " T2.A_TIDEN_GEIN, "      // 停電原因
            + " T1.A_KEIHO_ID       "   // 警報ＩＤ
            + " FROM E_TAIOU T1, E_TIDEN_GAIN T2  "
            + " WHERE T1.A_TAIOU_NO IN ("
            + " (SELECT MAX(E_TAIOU.A_TAIOU_NO) AS A_TAIOU_NO "
            + " FROM E_TAIOU GROUP BY E_TAIOU.A_KEIHO_ID)) "
            + " AND T1.A_TIDEN_GEIN_CD = T2.A_TIDEN_GEIN_CD(+)) T " // 停電原因を取得するため

            + " WHERE B.A_SITEN_RID(+)    = A.A_SITEN_RID "         // エリア履歴ID
            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "         // 県域履歴ID
            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "            // サービスセンタ履歴ID
            + " AND   E.A_BILL_RID(+)     = A.A_BILL_RID "          // ビルID履歴ID
            + " AND   F.A_KSOUCHI_RID(+)  = A.A_KSOUCHI_RID "       // 装置履歴ID
            + " AND   G.A_SISNKAI_RID(+)  = A.A_SISNKAI_SO_RID "    // 設備資産管理会社履歴ID
            + " AND   H.A_SISNJGSH_RID(+) = A.A_SISNJGSH_RID "      // 資産管理事業所履歴ID
            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID "    // ビル資産管理会社履歴ID
            + " AND   T.A_KEIHO_ID(+)     = A.A_KEIHO_ID "          // 警報ID
            + " AND   Y.A_KEIHO_ID        = A.A_KEIHO_ID "          // 警報ID
            + " AND   Y.A_USERKBN_CD      = Z.A_USERKBN_CD(+)"      // ユーザ区分ＣＤ
            + " AND   NVL(Y.A_TERM_ID,' ')= Z.A_TERM_ID(+) "        // 端末管理ＩＤ
            + " AND   Z.A_KTERM_SBT       = X.A_KTERM_SBT(+) ";     // 監視端末種別ＣＤ

    /**
     * 操作履歴数取得用SELECT句のSQL文です。
     */
    // CWK2-0123SI3 修正行
//    private static final String SELECT_EVENT_HIS_COUNT_SQL = "SELECT " + HINT
    private static final String SELECT_EVENT_HIS_COUNT_SQL = "SELECT " + SUPPORT_EVENT_HIS_COUNT_HINT
            + " COUNT(A.A_EVENT_SBT) DATA_COUNT ";

    /**
     * 操作履歴検索用SELECT句のSQL文です。
     */
    // CWK2-0123SI3 修正行
//    private static final String SELECT_EVENT_HIS_SQL = "SELECT " + HINT
    private static final String SELECT_EVENT_HIS_SQL = "SELECT " + SUPPORT_EVENT_HIS_SERCH_HINT
            + " A.A_EVENT_DT        AS A_EVENT_DT,"     // イベント日付
            + " A.A_EVENT_SBT       AS A_EVENT_SBT,"    // イベント種別
            + " A.A_USERKBN_NM      AS A_KTERM_SBT_NM," // 端末種別名称
            + " A.A_IP_ADDRESS      AS A_IP_ADDRESS,"   // IPアドレス
            + " A.A_USER_COMP_NM    AS A_KAISYA_NM, "   // ユーザ所属会社
            + " A.A_USER_BUMN_NM    AS A_BUSYO_NM,"     // ユーザ所属部署
            + " A.A_USER_NM         AS A_TANTOSYA_NM,"  // ユーザ名称

            + " DECODE(A.A_SISNKAI_SO_RID, NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID, NULL, '"
            +   STR_NO_DATA + "', G.A_SISNKAI_NM))    AS A_SISNKAI_NM_SET," // 資産管理会社名称（混在）

            + " DECODE(A.A_SITEN_CD,       NULL, '" + STR_NULL + "', DECODE(B.A_SITEN_RID,     NULL, '"
            +   STR_NO_DATA + "', B.A_SITEN_NM))    AS A_SITEN_NM,"            // エリア名称
            + " A.A_SITEN_CD        AS A_SITEN_CD,"     // エリアCD
            // CWK2-0127PT2 追加行
            + " A.A_SITEN_RID       AS A_SITEN_RID,"    // ブロック支店履歴ID

            + " DECODE(A.A_EIGYO_CD,       NULL, '" + STR_NULL + "', DECODE(C.A_EIGYO_RID,     NULL, '"
            +   STR_NO_DATA + "', C.A_EIGYO_NM))    AS A_EIGYO_NM,"            // 県域名称
            + " A.A_EIGYO_CD        AS A_EIGYO_CD,"     // 県域CD
            // CWK2-0127PT2 追加行
            + " A.A_EIGYO_RID       AS A_EIGYO_RID,"    // 県域支店履歴ID

            + " DECODE(A.A_SC_CD,          NULL, '" + STR_NULL + "', DECODE(D.A_SC_RID,        NULL, '"
            +   STR_NO_DATA + "', D.A_SC_NM))       AS A_SC_NM,"               // サービスセンタ名称
            + " A.A_SC_CD           AS A_SC_CD,"        // サービスセンタCD
            // CWK2-0127PT2 追加行
            + " A.A_SC_RID          AS A_SC_RID,"       // サービスセンタ履歴ID

            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID, NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_NM))     AS A_BILL_NM,"             // ビル名称
//            + " A.A_BILL_ID         AS A_BILL_ID,"      // ビルID
//            + " A.A_BILL_RID         AS A_BILL_RID,"    // ビル履歴ＩＤ
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_KNM))    AS A_BILL_KNM,"            // ビル読み仮名
//            + " E.A_RANK            AS A_BLRANK_NM,"    // ビルランク
//            + " E.A_BLRANK_CD       AS A_BLRANK_CD,"    // ビルランクCD
//            + " E.A_ENGINE_FLG      AS A_ENGINE_FLG,"   // エンジン有無
//            + " A.A_FLOOR_NM AS A_FLOOR_NM,"         // 設置フロア名称
            // CWK2-0127PT2 修正開始
//            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '"
//          +   STR_NO_DATA + "', DECODE(B1.A_BILL_NM, NULL, '" + STR_NULL + "', B1.A_BILL_NM))) AS A_BILL_NM," // ビル名称
            // CWK2-0127PT2 修正終了
            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(B1.A_BILL_NM, NULL, '" + STR_NULL + "', B1.A_BILL_NM))) AS A_BILL_NM,"       // ビル名称
            + " A.A_BILL_RID         AS A_BILL_RID,"    // ビル履歴ＩＤ
            + " A.A_BILL_ID AS A_BILL_ID,"
            + " DECODE(A.A_BILL_ID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(B1.A_BILL_KNM, NULL, '" + STR_NULL + "', B1.A_BILL_KNM))) AS A_BILL_KNM,"    // ビル名称仮名
            + " B2.A_CODE_PROP_NM AS A_BLRANK_NM,"  // ビルランク名称
            + " B1.A_BLRANK_CD AS A_BLRANK_CD,"
            + " B1.A_ENGINE_FLG AS A_ENGINE_FLG,"
            + " DECODE(A.A_FLOOR_TA_NM, NULL, DECODE(A.A_FLOOR_NM, NULL, '" + STR_NULL + "', A.A_FLOOR_NM),"
            + " A.A_FLOOR_TA_NM) AS A_FLOOR_NM,"    // 設置フロア名称
            // CWK2-0123SI3 修正終了

            + " A.A_FLOOR_CD        AS A_FLOOR_CD,"     // フロアCD
            + " A.A_BILL_TA_NM AS A_BILL_TA_NM,"        // ビル名称（混在）

            + " A.A_SISNKAI_TA_NM AS A_SISNKAI_TA_NM,"  // 資産管理会社名称（混在）
            + " A.A_TAIOU_SOT_NM AS A_TAIOU_SOT_NM,"    // 対応装置名称
            + " A.A_FLOOR_TA_NM AS A_FLOOR_TA_NM,"      // 設置フロア名称（混在）
            + " A.A_SISNKAI_SO_RID AS A_SISNKAI_SO_RID," // 資産管理会社履歴ＩＤ

            + " A.A_SOTI_ID         AS A_SOTI_ID,"      // 装置ID
            + " A.A_KSOUCHI_RID         AS A_KSOUCHI_RID," // 監視装置履歴ＩＤ

            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID, NULL, '"
//            +   STR_NO_DATA + "', F.A_SOT_NM1)) AS A_SOT_NM1,"    // 装置名称(共有)
//            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID, NULL, '"
//            +   STR_NO_DATA + "', F.A_SOT_NM2)) AS A_SOT_NM2,"    // 装置名称(個別)
//            + " F.A_GOKI            AS A_GOKI,"         // 号器
//            + " F.A_REC_TIMESTAMP   AS A_SOTI_REC_TIMESTAMP, "                 // レコード更新日時(監視装置)
//            + " F.A_SOTIGN_CD       AS A_SOTIGN_CD,"    // 装置群ＣＤ
//            + " F.A_SOTISBT_CD      AS A_SOTISBT_CD,"   // 装置種別群ＣＤ
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NULL + "', F.A_SOTIGN_NM))   AS A_SOTIGN_NM,"           // 装置群名称
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NULL + "', F.A_SOTISBT_NM))  AS A_SOTISBT_NM, "         // 装置種別群名称
//            + " NULL                AS A_UNIT_SU,"      // ユニット数
//            + " F.A_UNIT_SYU_MDT    AS A_UNIT_SYU_MDT," // ユニット数取得日時
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "',"
            + " DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "', F1.A_SOT_NM1)) AS A_SOT_NM1,"
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "',"
            + " DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "', F1.A_SOT_NM2)) AS A_SOT_NM2,"
            + " F1.A_GOKI AS A_GOKI,"
            + " F1.A_REC_TIMESTAMP AS A_SOTI_REC_TIMESTAMP,"
            + " F1.A_SOTIGN_CD AS A_SOTIGN_CD,"
            + " F1.A_SOTISBT_CD AS A_SOTISBT_CD,"
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NULL + "',"
            + " DECODE(F1.A_SOTIGN_CD, NULL, '" + STR_NULL + "', DECODE(F2.A_SOTIGN_CD, NULL, '" + STR_NO_DATA + "',"
            + " F2.A_SOTIGN_NM)))) AS A_SOTIGN_NM,"
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NULL + "',"
            + " DECODE(F1.A_SOTISBT_CD, NULL, '" + STR_NULL + "', DECODE(F3.A_SOTIGN_CD, NULL, '" + STR_NO_DATA + "',"
            + " F3.A_SOTISBT_NM)))) AS A_SOTISBT_NM,"
            + " NULL AS A_UNIT_SU,"
            + " F1.A_UNIT_SYU_MDT AS A_UNIT_SYU_MDT,"
            // CWK2-0123SI3 修正終了

            + " A.A_SISNKAI_SOTA_CD AS A_SISNKAI_SO_CD,"    // 装置資産管理会社CD

            + " DECODE(A.A_SISNJGSH_RID, NULL, '" + STR_NULL + "', DECODE(H.A_SISNJGSH_RID, NULL, '"
            +   STR_NO_DATA + "', H.A_SISNJGSH_NM)) AS A_SISNJGSH_NM," // 資産管理事業所名称

            + " A.A_SISNJGSH_CD     AS A_SISNJGSH_CD,"      // 資産管理事業所CD
            // CWK2-0127PT2 追加行
            + " A.A_SISNJGSH_RID    AS A_SISNJGSH_RID,"     // 資産管理事業所履歴ID

            // CWK2-0040SI4 修正開始
//            + " DECODE(A.A_SISNKAI_BI_CD,  NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID,   NULL, '"
//            +   STR_NO_DATA + "', I.A_SISNKAI_NM))  AS A_SISNKAI_NM_BIL,"      // ビル資産管理会社
            + " DECODE(A.A_SISNKAI_BK_RID,  NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID,   NULL, '"
            +   STR_NO_DATA + "', I.A_SISNKAI_NM))  AS A_SISNKAI_NM_BIL,"      // ビル資産管理会社
            // CWK2-0040SI4 改修終了

            + " A.A_SISNKAI_BI_CD   AS A_SISNKAI_BI_CD,"    // ビル資産管理会社CD
            // CWK2-0127PT2 追加行
            + " A.A_SISNKAI_BK_RID  AS A_SISNKAI_BK_RID,"   // ビル資産管理会社履歴ID

            + " A.A_KEIHOU_NM       AS A_KEIHOU_NM,"        // 警報内容名称
            + " A.A_KEIHOUSBT_NM    AS A_KEIHOUSBT_NM,"     // 警報種別名称
            + " A.A_TAIOUBUNRUI_NM  AS A_TAIOUBUNRUI_NM,"   // 対応分類名称
            + " NULL                AS A_TAIOUBUNRUI_CD,"   // 対応分類CD
            + " NULL                AS A_KEIHOU_CD,"        // 警報内容CD
            + " NULL                AS A_KEIHOUSBT_CD,"     // 警報種別CD
            + " A.A_EVENT_NAIYO     AS A_EVENT_NAIYO,"      // イベント内容

            + " L1.A_XFER_ID         AS A_XFER_ID, "            // 情報転送装置ＩＤ
            + " L1.A_XFER_RID        AS A_XFER_RID, "           // 情報転送装置履歴ＩＤ
            + " L1.A_XFER_CNM        AS A_XFER_CNM,"            // 情報転送装置名称（共有）
            + " DECODE(L1.A_XFER_KNM, NULL, '" + STR_NULL
            + "', L1.A_XFER_KNM) AS A_XFER_KNM,"                // 情報転送装置名称（個別）
            + " L1.A_GOKI            AS A_XFER_GOKI,"           // 号器（情報転送装置）
            + " L1.A_REC_TIMESTAMP   AS A_XFER_REC_TIMESTAMP,"  // レコード更新日時（情報転送装置）
            + " L2.A_XFERUNIT_ID     AS A_XFERUNIT_ID, "        // 情報転送装置ユニットＩＤ
            + " L2.A_XFERUNIT_RID    AS A_XFERUNIT_RID, "       // 情報転送装置ユニット履歴ＩＤ
            + " L2.A_XFERUNIT_CNM    AS A_XFERUNIT_CNM,"        // 情報転送装置ユニット名称（共有）
            + " DECODE(L2.A_XFERUNIT_KNM, NULL, '" + STR_NULL
            + "', L2.A_XFERUNIT_KNM) AS A_XFERUNIT_KNM,"        // 情報転送装置ユニット名称（個別）
            + " L2.A_GOKI            AS A_XFERUNIT_GOKI,"       // 号器（情報転送装置ユニット）
            + " L2.A_REC_TIMESTAMP   AS A_XFERUNIT_TIMESTAMP,"  // レコード更新日時（情報転送装置ユニット）
            + " L3.A_CENTER_DIV_ID   AS A_CENTER_DIV_ID, "      // センタ接続装置ＩＤ
            + " L3.A_CENTER_DIV_RID  AS A_CENTER_DIV_RID, "     // センタ接続装置履歴ＩＤ
            + " L3.A_CENTER_DIV_C_NM AS A_CENTER_CNM,"          // センタ接続装置名称（共有）
            + " DECODE(L3.A_CENTER_DIV_K_NM, NULL, '" + STR_NULL
            + "', L3.A_CENTER_DIV_K_NM) AS A_CENTER_KNM,"       // センタ接続装置名称（個別）
            + " L3.A_GOKI            AS A_CENTER_GOKI,"         // 号器（センタ接続装置）
            + " L3.A_REC_TIMESTAMP   AS A_CENTER_TIMESTAMP, "   // レコード更新日時（センタ接続装置）
            + " L4.A_KANNIRE_ID      AS A_KANNIRE_ID, "         // 簡易ＲＥＩＤ
            + " L4.A_KANNIRE_RID     AS A_KANNIRE_RID, "        // 簡易ＲＥ履歴ＩＤ
            + " L4.A_KANNIRE_CNM     AS A_KANNIRE_CNM,"         // 簡易RE名称（共有）
            + " DECODE(L4.A_KANNIRE_KNM, NULL, '" + STR_NULL
            + "', L4.A_KANNIRE_KNM)  AS A_KANNIRE_KNM,"         // 簡易RE名称（個別）
            + " L4.A_GOKI            AS A_KANNIRE_GOKI,"        // 号器（簡易RE）
            + " L4.A_REC_TIMESTAMP   AS A_KANNIRE_TIMESTAMP ";  // レコード更新日時（簡易RE）

    /**
     * 操作履歴カウント用FROM句以降のSQL文です。
     */
    private static final String FROM_EVENT_HIS_COUNT_SQL = " FROM"
            + " E_EVENT A," // 操作履歴
            + " E_SOTI F"   // 監視装置
            + " WHERE F.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID " // 装置履歴ID
            + " AND F.A_SOTI_ID(+) = A.A_SOTI_ID";           // 監視装置ID

    /**
     * 操作履歴検索用FROM句以降のSQL文です。
     */
    private static final String FROM_EVENT_HIS_SQL = " FROM "
            + " E_EVENT     A, " // 操作履歴
            + " E_SITEN     B, " // エリア
            // CWK2-0123SI3 修正開始
            + " E_KIKIBILL B1,"
            + " E_MULTIPURP_CODE B2,"
            // CWK2-0123SI3 修正終了
            + " E_EIGYO     C, " // 県域
            + " E_SC        D, " // サービスセンタ
            // CWK2-0123SI3 修正開始
            + " E_SOTI F1,"
            + " E_SOTIGN F2,"
            + " E_SOTISBT F3,"
            // CWK2-0123SI3 修正終了
            + " E_SISNKAI   G, " // 資産管理会社（設備）
            + " E_SISNJGSH  H, " // 資産管理事業所
            + " E_SISNKAI   I, " // 資産管理会社（ビル）
            + " E_XFER       L1, " // 情報転送装置
            + " E_XFERUNIT   L2, " // 情報転送装置ユニット
            + " E_CENTER_DIV L3, " // センタ接続装置
            // CWK2-0123SI3 修正行
//            + " E_KANNIRE    L4, " // 簡易RE
            + " E_KANNIRE    L4 " // 簡易RE

            // CWK2-0123SI3 修正開始
//            + " (SELECT "                               //
//            + " B1.A_BILL_RID       AS A_BILL_RID, "    // ビル履歴ID
//            + " B1.A_BILL_ID        AS A_BILL_ID, "     // ビルID
//            + " DECODE(B1.A_BILL_NM,       NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_NM)      AS A_BILL_NM, "       // ビル名称
//            + " DECODE(B1.A_BILL_KNM,      NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_KNM)     AS A_BILL_KNM, "      // ビル名称（仮）
//            + " B1.A_BLRANK_CD      AS A_BLRANK_CD, "   // ビルランクCD
//            + " B1.A_ENGINE_FLG     AS A_ENGINE_FLG,"   // エンジン有無
//            + " DECODE(B1.A_BLRANK_CD,     NULL, '" + STR_NULL + "', DECODE(B2.A_CODE_PROP,    NULL, '"
//            +   STR_NO_DATA + "', B2.A_CODE_PROP_NM)) AS A_RANK  "          // ビルランク名称
//            + " FROM " //
//            + " E_KIKIBILL       B1, " // ビル
//            + " E_MULTIPURP_CODE B2  " // 汎用マスタ
//            + " WHERE B2.A_MULTCODE_ID(+)  = '" + MultipurpCodeManager.BILL_RANK + "' "
//            + " AND   TO_NUMBER(B2.A_CODE_PROP(+))     = B1.A_BLRANK_CD ) E, "
//
//            + " (SELECT " //
//            + " F1.A_REC_TIMESTAMP   AS A_REC_TIMESTAMP,"
//            + " F1.A_KSOUCHI_RID     AS A_KSOUCHI_RID," // 監視装置履歴ＩＤ
//            + " F1.A_SOTI_ID         AS A_SOTI_ID,"     // 装置ID
//            + " F1.A_SOT_NM1         AS A_SOT_NM1,"        // 装置名称(共有)
//            + " F1.A_SOT_NM2         AS A_SOT_NM2,"        // 装置名称(個別)
//            + " F1.A_GOKI            AS A_GOKI,"        // 号器
//            + " F1.A_UNIT_SYU_MDT    AS A_UNIT_SYU_MDT,"// ユニット数取得日時
//            + " F1.A_SOTIGN_CD       AS A_SOTIGN_CD,"   // 装置群ＣＤ
//            + " F1.A_SOTISBT_CD      AS A_SOTISBT_CD,"  // 装置種別群ＣＤ
//            + " DECODE(F1.A_SOTIGN_CD,     NULL, '" + STR_NULL + "', DECODE(F2.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F2.A_SOTIGN_NM))    AS A_SOTIGN_NM,"      // 装置群名称
//            + " DECODE(F1.A_SOTISBT_CD,    NULL, '" + STR_NULL + "', DECODE(F3.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F3.A_SOTISBT_NM))   AS A_SOTISBT_NM "     // 装置種別群名称
//            + " FROM " //
//            + " E_SOTI          F1, " // 監視装置
//            + " E_SOTIGN        F2, " // 装置群
//            + " E_SOTISBT       F3  " // 装置種別群
//            + " WHERE F2.A_SOTIGN_CD(+)  = F1.A_SOTIGN_CD "
//            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD) F "
            // CWK2-0123SI3 修正終了

            + " WHERE B.A_SITEN_RID(+)       = A.A_SITEN_RID "         // エリア履歴ID
            // CWK2-0123SI3 修正開始
            + " AND   B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "'"
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD"
            // CWK2-0123SI3 修正終了
            + " AND   C.A_EIGYO_RID(+)       = A.A_EIGYO_RID "         // 県域履歴ID
            + " AND   D.A_SC_RID(+)          = A.A_SC_RID "            // サービスセンタ履歴ID
            // CWK2-0123SI3 修正開始
//            + " AND   E.A_BILL_RID(+)        = A.A_BILL_RID "          // ビルID履歴ID
//            + " AND   F.A_KSOUCHI_RID(+)     = A.A_KSOUCHI_RID "       // 装置履歴ID
//            + " AND   F.A_SOTI_ID(+)         = A.A_SOTI_ID "           // 監視装置ID
            + " AND   B1.A_BILL_RID(+)        = A.A_BILL_RID "          // ビルID履歴ID
            + " AND   F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID"
            + " AND   F1.A_SOTI_ID(+) = A.A_SOTI_ID"
            + " AND   F2.A_SOTIGN_CD(+) = F1.A_SOTIGN_CD"
            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD"
            // CWK2-0123SI3 修正終了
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
    // CWK2-0123SI3 修正行
//    private static final String SELECT_GENERAL_CONTR_COUNT_SQL = "SELECT " + HINT
    private static final String SELECT_GENERAL_CONTR_COUNT_SQL = "SELECT " + GENERAL_CONTR_COUNT_HINT
            + " COUNT(A.A_ENKSE_ID) DATA_COUNT ";

    /**
     * 一般遠隔制御検索用SELECT句のSQL文です。
     */
//    private static final String SELECT_GENERAL_CONTR_SQL = "SELECT " + HINT
    private static final String SELECT_GENERAL_CONTR_SQL = "SELECT " + GENERAL_CONTR_SERCH_HINT
            + " A.A_JIKKOU_DT       AS A_EVENT_DT,"         // イベント日付
            + " A.A_USERKBN_NM      AS A_KTERM_SBT_NM,"     // 端末種別名称
            + " A.A_IP_ADDRESS      AS A_IP_ADDRESS,"       // IPアドレス
            + " A.A_JISSI_KAI_NM    AS A_KAISYA_NM, "       // ユーザ所属会社
            + " A.A_JISSI_BUMN_NM   AS A_BUSYO_NM,"         // ユーザ所属部署
            + " A.A_JISSI_NM        AS A_TANTOSYA_NM,"      // ユーザ名称

            + " DECODE(A.A_SITEN_CD,       NULL, '" + STR_NULL + "', DECODE(B.A_SITEN_RID,     NULL, '"
            +   STR_NO_DATA + "', B.A_SITEN_NM))    AS A_SITEN_NM,"            // エリア名称
            + " A.A_SITEN_CD        AS A_SITEN_CD,"         // エリアCD

            + " DECODE(A.A_EIGYO_CD,       NULL, '" + STR_NULL + "', DECODE(C.A_EIGYO_RID,     NULL, '"
            +   STR_NO_DATA + "', C.A_EIGYO_NM))    AS A_EIGYO_NM,"            // 県域名称
            + " A.A_EIGYO_CD        AS A_EIGYO_CD,"         // 県域CD

            + " DECODE(A.A_SC_CD,          NULL, '" + STR_NULL + "', DECODE(D.A_SC_RID,        NULL, '"
            +   STR_NO_DATA + "', D.A_SC_NM))       AS A_SC_NM,"               // サービスセンタ名称
            + " A.A_SC_CD           AS A_SC_CD,"            // サービスセンタCD

            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_NM))     AS A_BILL_NM,"             // ビル名称
//            + " A.A_BILL_ID         AS A_BILL_ID,"          // ビルID
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_KNM))    AS A_BILL_KNM,"            // ビル読み仮名
//            + " E.A_RANK            AS A_BLRANK_NM,"        // ビルランク
//            + " E.A_BLRANK_CD       AS A_BLRANK_CD,"        // ビルランクCD
//            + " E.A_ENGINE_FLG      AS A_ENGINE_FLG,"       // エンジン有無
//            + " DECODE(A.A_FLOOR_NM,       NULL, DECODE(A.A_FLOOR_CD,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_FLOOR_NM) AS A_FLOOR_NM,"              // フロア
            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(B1.A_BILL_NM, NULL, '" + STR_NULL + "', B1.A_BILL_NM))) AS A_BILL_NM,"
            + " A.A_BILL_ID AS A_BILL_ID,"
            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(B1.A_BILL_KNM, NULL, '" + STR_NULL + "', B1.A_BILL_KNM))) AS A_BILL_KNM,"
            + " B2.A_CODE_PROP_NM AS A_BLRANK_NM,"  // ビルランク名称
            + " B1.A_BLRANK_CD AS A_BLRANK_CD,"
            + " B1.A_ENGINE_FLG AS A_ENGINE_FLG,"
            + " DECODE(A.A_FLOOR_NM, NULL, '" + STR_NULL + "', A.A_FLOOR_NM) AS A_FLOOR_NM,"    // フロア名称
            // CWK2-0123SI3 修正終了

            + " A.A_FLOOR_CD        AS A_FLOOR_CD,"         // フロアCD

            + " A.A_SOTIGN_CD       AS A_SOTIGN_CD,"        // 装置群ＣＤ
            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_SOTIGN_NM,      NULL, DECODE(A.A_SOTIGN_CD,      NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_SOTIGN_NM) AS A_SOTIGN_NM,"            // 装置群名称
            + " DECODE(A.A_SOTIGN_NM, NULL, '" + STR_NULL + "', A.A_SOTIGN_NM) AS A_SOTIGN_NM," // 装置群名称
            // CWK2-0123SI3 修正終了
            + " A.A_SOTISBT_CD      AS A_SOTISBT_CD,"       // 装置種別群ＣＤ
            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_SOTISBT_NM,     NULL, DECODE(A.A_SOTISBT_NM,     NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_SOTISBT_NM) AS A_SOTISBT_NM,"          // 装置種別群名称
            + " DECODE(A.A_SOTISBT_NM, NULL, '" + STR_NULL + "', A.A_SOTISBT_NM) AS A_SOTISBT_NM,"  // 装置種別群名称
            // CWK2-0123SI3 修正終了

            + " A.A_SOTI_ID         AS A_SOTI_ID,"          // 装置ID

            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F.A_SOT_NM1))     AS A_SOT_NM1,"             // 装置名称(共有)
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F.A_SOT_NM2))     AS A_SOT_NM2,"             // 装置名称(個別)
//            + " F.A_GOKI            AS A_GOKI,"             // 号器
//            + " F.A_UNIT_SYU_MDT    AS A_UNIT_SYU_MDT,"     // ユニット数取得日時
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F1.A_SOT_NM1, NULL, '" + STR_NULL + "', F1.A_SOT_NM1))) AS A_SOT_NM1,"
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F1.A_SOT_NM2, NULL, '" + STR_NULL + "', F1.A_SOT_NM2))) AS A_SOT_NM2,"
            + " F1.A_GOKI AS A_GOKI,"
            + " F1.A_UNIT_SYU_MDT AS A_UNIT_SYU_MDT,"
            // CWK2-0123SI3 修正終了

            // CWK2-0040SI4 修正開始
//            + " DECODE(A.A_SISNKAI_SO_CD,  NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID,   NULL, '"
//            +   STR_NO_DATA + "', G.A_SISNKAI_NM))  AS A_SISNKAI_NM_SET,"      // 装置資産管理会社
            + " DECODE(A.A_SISNKAI_SO_RID,  NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID,   NULL, '"
            +   STR_NO_DATA + "', G.A_SISNKAI_NM))  AS A_SISNKAI_NM_SET,"      // 装置資産管理会社
            // CWK2-0040SI4 修正終了

            + " A.A_SISNKAI_SO_CD   AS A_SISNKAI_SO_CD,"    // 装置資産管理会社CD

            + " DECODE(A.A_SISNJGSH_RID,   NULL, '" + STR_NULL + "', DECODE(H.A_SISNJGSH_RID,  NULL, '"
            +   STR_NO_DATA + "', H.A_SISNJGSH_NM)) AS A_SISNJGSH_NM,"         // 資産管理事業所名称
            + " H.A_SISNJGSH_CD     AS A_SISNJGSH_CD,"      // 資産管理事業所CD

            // CWK2-0040SI4 修正開始
//            + " DECODE(A.A_SISNKAI_BI_CD,  NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID,   NULL, '"
//            +   STR_NO_DATA + "', I.A_SISNKAI_NM))  AS A_SISNKAI_NM_BIL,"      // ビル資産管理会社
            + " DECODE(A.A_SISNKAI_BK_RID,  NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID,   NULL, '"
            +   STR_NO_DATA + "', I.A_SISNKAI_NM))  AS A_SISNKAI_NM_BIL,"      // ビル資産管理会社
            // CWK2-0040SI4 修正終了

            + " A.A_SISNKAI_BI_CD   AS A_SISNKAI_BI_CD,"    // ビル資産管理会社CD

            + " A.A_SEIGYOKOMOKU        AS A_SEIGYOKOMOKU,"         // 制御項目
            + " A.A_CONTL_KBN           AS A_CONTL_KBN,"            // 制御区分
            + " A.A_SEIGYO_RELAY_NO     AS A_SEIGYO_RELAY_NO,"      // 制御・リレー番号
            + " A.A_DIV_SBT_FLG         AS A_DIV_SBT_FLG, "         // 制御実施デバイス
            // CWK2-0144SP 修正開始
//            + " U.A_DIV_NM              AS A_DIV_NM, "              // デバイス名称
            + " DECODE(A.A_DIV_SBT_FLG, NULL, '" + STR_NULL + "', "
            + " DECODE(U.A_CODE_PROP, NULL, '" + STR_NO_DATA + "', "
            + " DECODE(U.A_CODE_PROP_NM, NULL, '" + STR_NULL + "', "
            + " U.A_CODE_PROP_NM))) As A_DIV_NM, "                  // デバイス名称
            // CWK2-0144SP 修正終了
//            + " X.A_MESSAGE_NYU         AS A_MESSAGE_NYU, "         // 制御結果
//            + " DECODE(A.A_ENKSE_ID,       NULL, '" + STR_NULL + "', DECODE(X.A_ENKSE_ID,      NULL, '"
//            +   STR_NO_DATA + "', X.A_SEIGYOFUKAINFO_NM))   AS A_SEIGYOFUKAINFO_NM, "   // 制御不可情報名称
            + " DECODE(X1.A_ERROR_CD, '0000', '" + DEF_SEIGYO_KEKA + "', X3.A_MESSAGE_NYU ) AS A_MESSAGE_NYU,"
            + " DECODE(A.A_ENKSE_ID, NULL, '" + STR_NULL + "', DECODE(X1.A_ENKSE_ID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(X1.A_SEIGYOFUKAINFO_CD, NULL, '" + STR_NULL + "', DECODE(X2.A_SEIGYOFUKAINFO_CD, NULL, '"
            + STR_NO_DATA + "', DECODE(X2.A_SEIGYOFUKAINFO_NM, NULL, '" + STR_NULL + "', X2.A_SEIGYOFUKAINFO_NM))))) "
            + " AS A_SEIGYOFUKAINFO_NM,"

            // CWK2-0123SI3 修正行
//            + " F.A_UNIT_SU         AS A_UNIT_SU, "         // ユニット数
            + " F1.A_UNIT_SU         AS A_UNIT_SU, "         // ユニット数

            + " '1' AS A_TAIOU_SOTISBT_CD, "                // 対応装置種別ＣＤ（固定値）
            + " A.A_SITEN_RID       AS A_SITEN_RID, "       // ブロック支店履歴ＩＤ
            + " A.A_EIGYO_RID       AS A_EIGYO_RID, "       // 県域支店履歴ＩＤ
            + " A.A_SC_RID          AS A_SC_RID, "          // サービスセンタ履歴ＩＤ
            + " A.A_BILL_RID        AS A_BILL_RID, "        // ビル履歴ＩＤ
            + " A.A_KSOUCHI_RID     AS A_KSOUCHI_RID, "     // 監視装置履歴ＩＤ
            + " A.A_SISNKAI_BK_RID  AS A_SISNKAI_BK_RID, "  // 資産管理会社履歴ＩＤ（ビル）
            + " A.A_SISNKAI_SO_RID  AS A_SISNKAI_SO_RID, "  // 資産管理会社履歴ＩＤ（装置）
            + " A.A_SISNJGSH_RID    AS A_SISNJGSH_RID ";    // 資産管理事業所履歴ＩＤ

    /**
     * 一般遠隔制御カウント用FROM句以降のSQL文です。
     */
    private static final String FROM_GENERAL_CONTR_COUNT_SQL = " FROM"
            + " E_REMCONTL  A,"
            + " E_SOTI F,"
            + " E_SISNJGSH  H,"
            + " E_IPAN_REMCONTL_K X"
            + " WHERE X.A_ENKSE_ID(+)  = A.A_ENKSE_ID "        // 遠隔制御設定ＩＤ
            + " AND F.A_KSOUCHI_RID(+)  = A.A_KSOUCHI_RID "    // 装置履歴ID
            + " AND H.A_SISNJGSH_RID(+) = A.A_SISNJGSH_RID";   // 資産管理事業所履歴ID

    /**
     * 一般遠隔制御検索用FROM句以降のSQL文です。
     */
    private static final String FROM_GENERAL_CONTR_SQL = " FROM "
            + " E_REMCONTL  A, " // 遠隔制御設定
            + " E_SITEN     B, " // エリア
            // CWK2-0123SI3 修正開始
            + " E_KIKIBILL B1, "
            + " E_MULTIPURP_CODE B2, "
            // CWK2-0123SI3 修正終了
            + " E_EIGYO     C, " // 県域
            + " E_SC        D, " // サービスセンタ
            // CWK2-0123SI3 修正開始
            + " E_SOTI F1,"
            + " E_SOTIGN F2,"
            + " E_SOTISBT F3,"
            // CWK2-0123SI3 修正終了
            + " E_SISNKAI   G, " // 資産管理会社（装置）
            + " E_SISNJGSH  H, " // 資産管理事業所
            + " E_SISNKAI   I, " // 資産管理会社（ビル）
            // CWK2-0123SI3 修正開始
            + " E_IPAN_REMCONTL_K X1,"  // 一般遠隔制御
            + " E_UNREMCONTL X2,"       // 制御不可情報
            + " E_ERROR X3,"            // エラー

//            + " (SELECT " //
//            + " B1.A_BILL_RID       AS A_BILL_RID, "    // ビル履歴ID
//            + " B1.A_BILL_ID        AS A_BILL_ID, "     // ビルID
//            + " DECODE(B1.A_BILL_NM,       NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_NM)      AS A_BILL_NM, "       // ビル名称
//            + " DECODE(B1.A_BILL_KNM,      NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_KNM)     AS A_BILL_KNM, "      // ビル名称（仮）
//            + " B1.A_BLRANK_CD      AS A_BLRANK_CD, "   // ビルランクCD
//            + " B1.A_ENGINE_FLG     AS A_ENGINE_FLG,"   // エンジン有無
//            + " DECODE(B1.A_BLRANK_CD,     NULL, '" + STR_NULL + "', DECODE(B2.A_CODE_PROP,    NULL, '"
//            +   STR_NO_DATA + "', B2.A_CODE_PROP_NM)) AS A_RANK  "          // ビルランク名称
//            + " FROM " //
//            + " E_KIKIBILL       B1, "                  // ビル
//            + " E_MULTIPURP_CODE B2  "                  // 汎用マスタ
//            + " WHERE B2.A_MULTCODE_ID(+)  = '" + MultipurpCodeManager.BILL_RANK + "' "
//            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD ) E, "
//
//            + " (SELECT "                               //
//            + " F1.A_KSOUCHI_RID     AS A_KSOUCHI_RID," // 監視装置履歴ＩＤ
//            + " F1.A_SOTI_ID         AS A_SOTI_ID,"     // 装置ID
//            + " DECODE(F1.A_SOT_NM1,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM1)      AS A_SOT_NM1,"        // 装置名称(共有)
//            + " DECODE(F1.A_SOT_NM2,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM2)      AS A_SOT_NM2,"        // 装置名称(個別)
//            + " F1.A_GOKI            AS A_GOKI,"        // 号器
//            + " F1.A_UNIT_SYU_MDT    AS A_UNIT_SYU_MDT,"// ユニット数取得日時
//            + " F1.A_SOTIGN_CD       AS A_SOTIGN_CD,"   // 装置群ＣＤ
//            + " F1.A_SOTISBT_CD      AS A_SOTISBT_CD,"  // 装置種別群ＣＤ
//            + " F1.A_UNIT_SU         AS A_UNIT_SU,"     // ユニット数
//            + " DECODE(F1.A_SOTIGN_CD,     NULL, '" + STR_NULL + "', DECODE(F2.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F2.A_SOTIGN_NM))    AS A_SOTIGN_NM,"      // 装置群名称
//            + " DECODE(F1.A_SOTISBT_CD,    NULL, '" + STR_NULL + "', DECODE(F3.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F3.A_SOTISBT_NM))   AS A_SOTISBT_NM "     // 装置種別群名称
//            + " FROM " //
//            + " E_SOTI          F1, " // 監視装置
//            + " E_SOTIGN        F2, " // 装置群
//            + " E_SOTISBT       F3  " // 装置種別群
//            + " WHERE F2.A_SOTIGN_CD(+)  = F1.A_SOTIGN_CD "
//            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD) F, "
//            + " (SELECT TO_NUMBER(A_CODE_PROP) As A_DIV_SBT_FLG, "  // デバイス識別フラグ
//            + " TO_NUMBER(A_CODE_PROP) As A_DIV_SBT_FLG, "  // デバイス識別フラグ
//            + " DECODE(A_CODE_PROP_NM,     NULL, DECODE(A_CODE_PROP,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A_CODE_PROP_NM)    As A_DIV_NM "    // デバイス名称
//            + " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.DEVICE_NM + "') U, "

            // CWK2-0144SP 修正開始
//            + " (SELECT " + MULTIPURP_CODE_SERCH_HINT
//            + " TO_NUMBER(A_CODE_PROP) As A_DIV_SBT_FLG, "  // デバイス識別フラグ
//            + " DECODE(A_CODE_PROP_NM, NULL, '" + STR_NULL + "', A_CODE_PROP_NM) As A_DIV_NM " // デバイス名称
//            + " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.DEVICE_NM + "') U "
            + "E_MULTIPURP_CODE U "     // 汎用コードマスタ
            // CWK2-0144SP 修正終了
            // CWK2-0123SI3 修正終了

            // CWK2-0123SI3 修正開始
//            + " (SELECT "                                           //
//            + " X1.A_ERROR_CD           AS A_ERROR_CD, "            // エラーＣＤ
//            + " X1.A_ENKSE_ID           AS A_ENKSE_ID, "            // 遠隔制御設定ＩＤ
//            + " X1.A_SEIGYOFUKAINFO_CD  AS A_SEIGYOFUKAINFO_CD, "   // 制御不可情報ＣＤ
//            + " DECODE(X1.A_SEIGYOFUKAINFO_CD, NULL, '" + STR_NULL + "', DECODE(X2.A_SEIGYOFUKAINFO_CD, NULL, '"
//            +   STR_NO_DATA + "', X2.A_SEIGYOFUKAINFO_NM))  AS A_SEIGYOFUKAINFO_NM, "   // 制御不可情報名称
//            + " DECODE(X1.A_ERROR_CD, '0000', '" + DEF_SEIGYO_KEKA + "', X3.A_MESSAGE_NYU ) AS A_MESSAGE_NYU " // 制御結果
//            + " FROM E_IPAN_REMCONTL_K X1, E_UNREMCONTL X2, E_ERROR X3 "
//            + " WHERE X1.A_ERROR_CD          = X3.A_ERROR_CD(+)"
//            + " AND   X1.A_SEIGYOFUKAINFO_CD = X2.A_SEIGYOFUKAINFO_CD(+)) X " //
            // CWK2-0123SI3 修正終了

            + " WHERE B.A_SITEN_RID(+)    = A.A_SITEN_RID "         // エリア履歴ID
            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "         // 県域履歴ID
            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "            // サービスセンタ履歴ID
//            + " AND   E.A_BILL_RID(+)     = A.A_BILL_RID "          // ビル履歴ID
//            + " AND   F.A_KSOUCHI_RID(+)  = A.A_KSOUCHI_RID "       // 装置履歴ID
            // CWK2-0123SI3 修正開始
            + " AND   B1.A_BILL_RID(+) = A.A_BILL_RID"
            + " AND   B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "'"
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD"
            + " AND   F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID"
            + " AND   F2.A_SOTIGN_CD(+) = F1.A_SOTIGN_CD"
            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD"
            // CWK2-0123SI3 修正終了
            + " AND   G.A_SISNKAI_RID(+)  = A.A_SISNKAI_SO_RID "    // 設備資産管理会社履歴ID
            + " AND   H.A_SISNJGSH_RID(+) = A.A_SISNJGSH_RID "      // 資産管理事業所履歴ID
            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID "    // ビル資産管理会社履歴ID
            // CWK2-0144SP 修正開始
//            + " AND   U.A_DIV_SBT_FLG(+)  = A.A_DIV_SBT_FLG "       // デバイス識別フラグ
            + " AND TO_NUMBER(U.A_CODE_PROP(+)) = A.A_DIV_SBT_FLG "
            + " AND U.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.DEVICE_NM + "' "
            // CWK2-0144SP 修正終了
            // CWK2-0123SI3 修正開始
//            + " AND   X.A_ENKSE_ID(+)     = A.A_ENKSE_ID ";         // 遠隔制御設定ＩＤ
            + " AND X1.A_ENKSE_ID(+) = A.A_ENKSE_ID"
            + " AND X1.A_ERROR_CD = X3.A_ERROR_CD(+)"
            + " AND X1.A_SEIGYOFUKAINFO_CD = X2.A_SEIGYOFUKAINFO_CD(+)";
            // CWK2-0123SI3 修正終了

    /**
     * ＭＡＣＳ空調制御数取得用SELECT句のSQL文です。
     */
    // CWK2-0123SI3 修正行
//    private static final String SELECT_MACS_CONTR_COUNT_SQL = "SELECT " + HINT
    private static final String SELECT_MACS_CONTR_COUNT_SQL = "SELECT " + SUPPORT_MACS_CONTR_COUNT_HINT
            + " COUNT(Y.A_MACS_SEIGYOS_ID) DATA_COUNT ";

    /**
     * ＭＡＣＳ空調制御検索用SELECT句のSQL文です。
     */
    // CWK2-0123SI3 修正行
//    private static final String SELECT_MACS_CONTR_SQL = "SELECT " + HINT
    private static final String SELECT_MACS_CONTR_SQL = "SELECT " + SUPPORT_MACS_CONTR_SERCH_HINT
            + " A.A_JIKKOU_DT       AS A_EVENT_DT,"         // イベント日付
            + " A.A_USERKBN_NM      AS A_KTERM_SBT_NM,"     // 端末種別名称
            + " A.A_IP_ADDRESS      AS A_IP_ADDRESS,"       // IPアドレス
            + " A.A_JISSI_KAI_NM    AS A_KAISYA_NM, "       // ユーザ所属会社
            + " A.A_JISSI_BUMN_NM   AS A_BUSYO_NM,"         // ユーザ所属部署
            + " A.A_JISSI_NM        AS A_TANTOSYA_NM,"      // ユーザ名称

            + " DECODE(A.A_SITEN_CD,       NULL, '" + STR_NULL + "', DECODE(B.A_SITEN_RID,     NULL, '"
            +   STR_NO_DATA + "', B.A_SITEN_NM))    AS A_SITEN_NM,"            // エリア名称
            + " A.A_SITEN_CD        AS A_SITEN_CD,"         // エリアCD

            + " DECODE(A.A_EIGYO_CD,       NULL, '" + STR_NULL + "', DECODE(C.A_EIGYO_RID,     NULL, '"
            +   STR_NO_DATA + "', C.A_EIGYO_NM))    AS A_EIGYO_NM,"            // 県域名称
            + " A.A_EIGYO_CD        AS A_EIGYO_CD,"         // 県域CD

            + " DECODE(A.A_SC_CD,          NULL, '" + STR_NULL + "', DECODE(D.A_SC_RID,        NULL, '"
            +   STR_NO_DATA + "', D.A_SC_NM))       AS A_SC_NM,"               // サービスセンタ名称
            + " A.A_SC_CD           AS A_SC_CD,"            // サービスセンタCD

            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_NM))     AS A_BILL_NM,"             // ビル名称
//            + " A.A_BILL_ID         AS A_BILL_ID,"          // ビルID
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_KNM))    AS A_BILL_KNM,"            // ビル読み仮名
//            + " E.A_RANK            AS A_BLRANK_NM,"        // ビルランク
//            + " E.A_BLRANK_CD       AS A_BLRANK_CD,"        // ビルランクCD
//            + " E.A_ENGINE_FLG      AS A_ENGINE_FLG,"       // エンジン有無
//            + " DECODE(A.A_FLOOR_NM,       NULL, DECODE(A.A_FLOOR_CD,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_FLOOR_NM) AS A_FLOOR_NM,"              // フロア
            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(B1.A_BILL_NM, NULL, '" + STR_NULL + "', B1.A_BILL_NM))) AS A_BILL_NM,"
            + " A.A_BILL_ID AS A_BILL_ID,"
            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(B1.A_BILL_KNM, NULL, '" + STR_NULL + "', B1.A_BILL_KNM))) AS A_BILL_KNM,"
            + " B2.A_CODE_PROP_NM AS A_BLRANK_NM,"  // ビルランク名称
            + " B1.A_BLRANK_CD AS A_BLRANK_CD,"
            + " B1.A_ENGINE_FLG AS A_ENGINE_FLG,"
            + " DECODE(A.A_FLOOR_NM, NULL, '" + STR_NULL + "', A.A_FLOOR_NM) AS A_FLOOR_NM,"    // フロア名称
            // CWK2-0123SI3 修正終了

            + " A.A_FLOOR_CD        AS A_FLOOR_CD,"         // フロアCD

            + " A.A_SOTIGN_CD       AS A_SOTIGN_CD,"        // 装置群ＣＤ
            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_SOTIGN_NM,      NULL, DECODE(A.A_SOTIGN_CD,      NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_SOTIGN_NM) AS A_SOTIGN_NM,"            // 装置群名称
            + " DECODE(A.A_SOTIGN_NM, NULL, '" + STR_NULL + "', A.A_SOTIGN_NM) AS A_SOTIGN_NM," // 装置群名称
            // CWK2-0123SI3 修正終了
            + " A.A_SOTISBT_CD      AS A_SOTISBT_CD,"       // 装置種別群ＣＤ
            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_SOTISBT_NM,     NULL, DECODE(A.A_SOTISBT_NM,     NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_SOTISBT_NM) AS A_SOTISBT_NM,"          // 装置種別群名称
            + " DECODE(A.A_SOTISBT_NM, NULL, '" + STR_NULL + "', A.A_SOTISBT_NM) AS A_SOTISBT_NM,"  // 装置種別群名称
            // CWK2-0123SI3 修正終了

            + " A.A_SOTI_ID         AS A_SOTI_ID,"          // 装置ID
            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F.A_SOT_NM1))     AS A_SOT_NM1,"             // 装置名称(共有)
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F.A_SOT_NM2))     AS A_SOT_NM2,"             // 装置名称(個別)
//            + " F.A_GOKI            AS A_GOKI,"             // 号器
//            + " F.A_UNIT_SYU_MDT    AS A_UNIT_SYU_MDT,"    // ユニット数取得日時
//            + " DECODE(A.A_SISNKAI_SO_CD,  NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID,   NULL, '"
//            +   STR_NO_DATA + "', G.A_SISNKAI_NM))  AS A_SISNKAI_NM_SET,"      // 装置資産管理会社
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F1.A_SOT_NM1, NULL, '" + STR_NULL + "', F1.A_SOT_NM1))) AS A_SOT_NM1,"
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F1.A_SOT_NM2, NULL, '" + STR_NULL + "', F1.A_SOT_NM2))) AS A_SOT_NM2,"
            + " F1.A_GOKI AS A_GOKI,"
            + " F1.A_UNIT_SYU_MDT AS A_UNIT_SYU_MDT,"
            // CWK2-0040SI4 修正開始
//            + " DECODE(A.A_SISNKAI_SO_CD, NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID, NULL, '"
//          + STR_NO_DATA + "', DECODE(G.A_SISNKAI_NM, NULL, '" + STR_NULL + "', G.A_SISNKAI_NM))) AS A_SISNKAI_NM_SET,"
            + " DECODE(A.A_SISNKAI_SO_RID, NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID, NULL, '"
            + STR_NO_DATA + "', DECODE(G.A_SISNKAI_NM, NULL, '" + STR_NULL + "', G.A_SISNKAI_NM))) AS A_SISNKAI_NM_SET,"
            // CWK2-0040SI4 修正終了
            // CWK2-0123SI3 修正終了

            + " A.A_SISNKAI_SO_CD   AS A_SISNKAI_SO_CD,"    // 装置資産管理会社CD
            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_SISNJGSH_RID,   NULL, '" + STR_NULL + "', DECODE(H.A_SISNJGSH_RID,  NULL, '"
//            +   STR_NO_DATA + "', H.A_SISNJGSH_NM)) AS A_SISNJGSH_NM,"         // 資産管理事業所名称
            + " DECODE(A.A_SISNJGSH_RID, NULL, '" + STR_NULL + "', DECODE(H.A_SISNJGSH_RID, NULL, '"
            + STR_NO_DATA + "', DECODE(H.A_SISNJGSH_NM, NULL, '" + STR_NULL + "', H.A_SISNJGSH_NM))) AS A_SISNJGSH_NM,"
            // CWK2-0123SI3 修正終了

            + " H.A_SISNJGSH_CD     AS A_SISNJGSH_CD,"      // 資産管理事業所CD
            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_SISNKAI_BI_CD,  NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID,   NULL, '"
//            +   STR_NO_DATA + "', I.A_SISNKAI_NM))  AS A_SISNKAI_NM_BIL,"      // ビル資産管理会社
            // CWK2-0040SI4 修正開始
//            + " DECODE(A.A_SISNKAI_BI_CD, NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID, NULL, '"
//          + STR_NO_DATA + "', DECODE(I.A_SISNKAI_NM, NULL, '" + STR_NULL + "', I.A_SISNKAI_NM))) AS A_SISNKAI_NM_BIL,"
            // CWK2-0123SI3 修正終了
            + " DECODE(A.A_SISNKAI_BK_RID, NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID, NULL, '"
            + STR_NO_DATA + "', DECODE(I.A_SISNKAI_NM, NULL, '" + STR_NULL + "', I.A_SISNKAI_NM))) AS A_SISNKAI_NM_BIL,"
            // CWK2-0040SI4 修正終了
            + " A.A_SISNKAI_BI_CD   AS A_SISNKAI_BI_CD,"    // ビル資産管理会社CD

            + " A.A_CONTL_KBN       AS A_CONTL_KBN,"        // 制御区分
            + " A.A_DIV_SBT_FLG     AS A_DIV_SBT_FLG, "     // 制御実施デバイス
            // CWK2-0144SP 修正開始
//            + " U.A_DIV_NM          AS A_DIV_NM, "          // デバイス名称
            + " DECODE(A.A_DIV_SBT_FLG, NULL, '" + STR_NULL + "', "
            + " DECODE(U.A_CODE_PROP, NULL, '" + STR_NO_DATA + "', "
            + " DECODE(U.A_CODE_PROP_NM, NULL, '" + STR_NULL + "', "
            + " U.A_CODE_PROP_NM))) As A_DIV_NM, "          // デバイス名称
            // CWK2-0144SP 修正終了

            + " Y.A_SEIGYOKOMOKU    AS A_SEIGYOKOMOKU,"     // 遠隔制御項目
            + " Y.A_ONDO_SET        AS A_ONDO_SET,"         // 温度設定値
            + " Y.A_ZONE_NO         AS A_ZONE_NO,"          // ゾーン番号
            + " Y.A_UNIT_NO         AS A_UNIT_NO,"          // ＭＡＣＳ空調ユニット番号
            + " Y.A_SEIGYO_NO       AS A_SEIGYO_NO,"        // 制御番号
            + " Y.A_UNTN_CD         AS A_UNTN_CD,"          // 運転モードＣＤ
            + " Y.A_SITU_ONDO_MAE   AS A_SITU_ONDO_MAE,"    // 室内温度（制御実施前）
            + " Y.A_ONDO_MAE_S      AS A_ONDO_MAE_S,"       // 吸込み温度設定値（制御実施前）
            + " Y.A_ONDO_MAE_H      AS A_ONDO_MAE_H,"       // 吹出し温度設定値（制御実施前）

            // CWK2-0123SI3 修正開始
//            + " X.A_MESSAGE_NYU         AS A_MESSAGE_NYU, "         // メッセージ内容
//            + " X.A_ONDO_SET_AFTER      AS A_ONDO_SET_AFTER, "      // 温度設定値(制御後)
//            + " X.A_STE_HUKA_CD         AS A_STE_HUKA_CD, "         // 設定不可情報ＣＤ
//            + " DECODE(A.A_ENKSE_ID,       NULL, '" + STR_NULL + "', DECODE(X.A_MACS_SEIGYOS_ID,      NULL, '"
//            +   STR_NO_DATA + "', X.A_SEIGYOFUKAINFO_NM))   AS A_SEIGYOFUKAINFO_NM, "    // 制御不可情報名称
//            + " X.A_SEIGYOFUKAINFO_CD AS A_SEIGYOFUKAINFO_CD, "     // 制御不可情報ＣＤ
//            + " F.A_UNIT_SU         AS A_UNIT_SU, "         // ユニット数
            + " DECODE(X1.A_ERROR_CD, '0000', '" + DEF_SEIGYO_KEKA + "', X3.A_MESSAGE_NYU ) AS A_MESSAGE_NYU, "
            + " X1.A_ONDO_SET          AS A_ONDO_SET_AFTER, "
            + " X1.A_STE_HUKA_CD       AS A_STE_HUKA_CD, "
            + " DECODE(A.A_ENKSE_ID, NULL, '" + STR_NULL + "', DECODE(X1.A_MACS_SEIGYOS_ID, NULL, '"
            + STR_NO_DATA + "', DECODE(X1.A_SEIGYOFUKAINFO_CD, NULL, '" + STR_NULL + "', DECODE(X2.A_SEIGYOFUKAINFO_CD,"
            + "NULL, '" + STR_NO_DATA + "', DECODE(X2.A_SEIGYOFUKAINFO_NM, NULL, '" + STR_NULL + "',"
            + "X2.A_SEIGYOFUKAINFO_NM))))) AS A_SEIGYOFUKAINFO_NM,"
            + " X1.A_SEIGYOFUKAINFO_CD AS A_SEIGYOFUKAINFO_CD,"     // 制御不可情報ＣＤ
            + " F1.A_UNIT_SU           AS A_UNIT_SU, "        // ユニット数
            // CWK2-0123SI3 修正終了

            + " '1' AS A_TAIOU_SOTISBT_CD, "                // 対応装置種別ＣＤ（固定値）
            + " A.A_SITEN_RID       AS A_SITEN_RID, "       // ブロック支店履歴ＩＤ
            + " A.A_EIGYO_RID       AS A_EIGYO_RID, "       // 県域支店履歴ＩＤ
            + " A.A_SC_RID          AS A_SC_RID, "          // サービスセンタ履歴ＩＤ
            + " A.A_BILL_RID        AS A_BILL_RID, "        // ビル履歴ＩＤ
            + " A.A_KSOUCHI_RID     AS A_KSOUCHI_RID, "     // 監視装置履歴ＩＤ
            + " A.A_SISNKAI_BK_RID  AS A_SISNKAI_BK_RID, "  // 資産管理会社履歴ＩＤ（ビル）
            + " A.A_SISNKAI_SO_RID  AS A_SISNKAI_SO_RID, "  // 資産管理会社履歴ＩＤ（装置）
            + " A.A_SISNJGSH_RID    AS A_SISNJGSH_RID ";    // 資産管理事業所履歴ＩＤ

    /**
     * ＭＡＣＳ空調制御カウント用FROM句以降のSQL文です。
     */
    private static final String FROM_MACS_CONTR_COUNT_SQL = " FROM"
            + " E_REMCONTL A,"        // 遠隔制御設定
            + " E_SOTI F,"
            + " E_SISNJGSH H,"        // 資産管理事業所
            + " E_MACS_REMCONTL_S Y," // ＭＡＣＳ空調遠隔制御設定
            + " E_MACS_REMCONTL_K X"  // ＭＡＣＳ空調遠隔制御結果
            + " WHERE A.A_ENKSE_ID         = Y.A_ENKSE_ID"         // 遠隔制御ID
            + " AND F.A_KSOUCHI_RID(+)     = A.A_KSOUCHI_RID "     // 装置履歴ID
            + " AND X.A_MACS_SEIGYOS_ID(+) = Y.A_MACS_SEIGYOS_ID"  // ＭＡＣＳ空調遠隔制御設定ＩＤ
            + " AND H.A_SISNJGSH_RID(+)    = A.A_SISNJGSH_RID";    // 資産管理事業所履歴ID

    /**
     * ＭＡＣＳ空調制御検索用FROM句以降のSQL文です。
     */
    private static final String FROM_MACS_CONTR_SQL = " FROM "
            + " E_REMCONTL          A, " // 遠隔制御設定
            + " E_SITEN             B, " // エリア
            // CWK2-0123SI3 修正開始
            + " E_KIKIBILL          B1, "
            + " E_MULTIPURP_CODE    B2,"
            // CWK2-0123SI3 修正終了
            + " E_EIGYO             C, " // 県域
            + " E_SC                D, " // サービスセンタ
            // CWK2-0123SI3 修正開始
            + " E_SOTI              F1, "
            + " E_SOTIGN            F2, "
            + " E_SOTISBT           F3, "
            // CWK2-0123SI3 修正終了
            + " E_SISNKAI           G, " // 資産管理会社（装置）
            + " E_SISNJGSH          H, " // 資産管理事業所
            + " E_SISNKAI           I, " // 資産管理会社（ビル）
            + " E_MACS_REMCONTL_S   Y, " // ＭＡＣＳ空調遠隔制御設定

            // CWK2-0123SI3 修正開始
            + " E_MACS_REMCONTL_K   X1, "
            + " E_UNREMCONTL        X2, "
            + " E_ERROR             X3, "
            // CWK2-0123SI3 修正終了

            // CWK2-0123SI3 修正開始
//            + " (SELECT " //
//            + " B1.A_BILL_RID  AS A_BILL_RID, "         // ビル履歴ID
//            + " B1.A_BILL_ID      AS A_BILL_ID, "       // ビルID
//            + " DECODE(B1.A_BILL_NM,       NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_NM)      AS A_BILL_NM, "       // ビル名称
//            + " DECODE(B1.A_BILL_KNM,      NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_KNM)     AS A_BILL_KNM, "      // ビル名称（仮）
//            + " B1.A_BLRANK_CD    AS A_BLRANK_CD, "     // ビルランクCD
//            + " B1.A_ENGINE_FLG   AS A_ENGINE_FLG,"     // エンジン有無
//            + " DECODE(B1.A_BLRANK_CD,     NULL, '" + STR_NULL + "', DECODE(B2.A_CODE_PROP,    NULL, '"
//            +   STR_NO_DATA + "', B2.A_CODE_PROP_NM)) AS A_RANK  "          // ビルランク名称
//            + " FROM "                                  //
//            + " E_KIKIBILL       B1, "                  // ビル
//            + " E_MULTIPURP_CODE B2  "                  // 汎用マスタ
//            + " WHERE B2.A_MULTCODE_ID(+)  = '" + MultipurpCodeManager.BILL_RANK + "' "
//            + " AND   TO_NUMBER(B2.A_CODE_PROP(+))     = B1.A_BLRANK_CD ) E, "
//
//            + " (SELECT "                               //
//            + " F1.A_KSOUCHI_RID     AS A_KSOUCHI_RID," // 監視装置履歴ＩＤ
//            + " F1.A_SOTI_ID         AS A_SOTI_ID,"     // 装置ID
//            + " DECODE(F1.A_SOT_NM1,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM1)      AS A_SOT_NM1,"        // 装置名称(共有)
//            + " DECODE(F1.A_SOT_NM2,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM2)      AS A_SOT_NM2,"        // 装置名称(個別)
//            + " F1.A_GOKI            AS A_GOKI,"        // 号器
//            + " F1.A_UNIT_SYU_MDT    AS A_UNIT_SYU_MDT,"// ユニット数取得日時
//            + " F1.A_SOTIGN_CD       AS A_SOTIGN_CD,"   // 装置群ＣＤ
//            + " F1.A_SOTISBT_CD      AS A_SOTISBT_CD,"  // 装置種別群ＣＤ
//            + " F1.A_UNIT_SU         AS A_UNIT_SU,"     // ユニット数
//            + " DECODE(F1.A_SOTIGN_CD,     NULL, '" + STR_NULL + "', DECODE(F2.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F2.A_SOTIGN_NM))    AS A_SOTIGN_NM,"      // 装置群名称
//            + " DECODE(F1.A_SOTISBT_CD,    NULL, '" + STR_NULL + "', DECODE(F3.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F3.A_SOTISBT_NM))   AS A_SOTISBT_NM "     // 装置種別群名称
//            + " FROM " //
//            + " E_SOTI          F1, " // 監視装置
//            + " E_SOTIGN        F2, " // 装置群
//            + " E_SOTISBT       F3  " // 装置種別群
//            + " WHERE F2.A_SOTIGN_CD(+)  = F1.A_SOTIGN_CD "
//            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD) F, "

//            + " (SELECT TO_NUMBER(A_CODE_PROP) As A_DIV_SBT_FLG, "  // デバイス識別フラグ
//            + " DECODE(A_CODE_PROP_NM,     NULL, DECODE(A_CODE_PROP,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A_CODE_PROP_NM)    As A_DIV_NM "    // デバイス名称
//            + " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.DEVICE_NM + "') U, "
            // CWK2-0144SP 修正開始
//            + " (SELECT " + MULTIPURP_CODE_SERCH_HINT
//            + " TO_NUMBER(A_CODE_PROP) As A_DIV_SBT_FLG, "  // デバイス識別フラグ
//            + " DECODE(A_CODE_PROP_NM, NULL, DECODE(A_CODE_PROP, NULL, '" + STR_NULL + "'),"
//            + " A_CODE_PROP_NM) As A_DIV_NM "    // デバイス名称
//            + " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.DEVICE_NM + "') U "
            + " E_MULTIPURP_CODE U "
            // CWK2-0144SP 修正終了
            // CWK2-0123SI3 修正終了

            // CWK2-0123SI3 修正開始
//            + " (SELECT "                                           //
//            + " X1.A_ERROR_CD           AS A_ERROR_CD, "            // エラーＣＤ
//            + " X1.A_MACS_SEIGYOS_ID    AS A_MACS_SEIGYOS_ID, "     // ＭＡＣＳ空調遠隔制御設定ＩＤ
//            + " X1.A_STE_HUKA_CD        AS A_STE_HUKA_CD, "         // 設定不可情報ＣＤ
//            + " X1.A_SEIGYOFUKAINFO_CD  AS A_SEIGYOFUKAINFO_CD, "   // 制御不可情報ＣＤ
//            + " X1.A_ONDO_SET           AS A_ONDO_SET_AFTER, "      // 温度設定値(制御後)
//            + " DECODE(X1.A_SEIGYOFUKAINFO_CD, NULL, '" + STR_NULL + "', DECODE(X2.A_SEIGYOFUKAINFO_CD, NULL, '"
//            +   STR_NO_DATA + "', X2.A_SEIGYOFUKAINFO_NM))  AS A_SEIGYOFUKAINFO_NM, '"   // 制御不可情報名称
//            + " DECODE(X1.A_ERROR_CD, '0000', '" + DEF_SEIGYO_KEKA + "', X3.A_MESSAGE_NYU ) AS A_MESSAGE_NYU " // 制御結果
//            + " FROM E_MACS_REMCONTL_K X1, E_UNREMCONTL X2, E_ERROR X3 "
//            + " WHERE X1.A_ERROR_CD          = X3.A_ERROR_CD(+)"
//            + " AND   X1.A_SEIGYOFUKAINFO_CD = X2.A_SEIGYOFUKAINFO_CD(+)) X " //
            // CWK2-0123SI3 修正終了

            + " WHERE B.A_SITEN_RID(+)    = A.A_SITEN_RID "             // エリア履歴ID
            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "             // 県域履歴ID
            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "                // サービスセンタ履歴ID
            // CWK2-0123SI3 修正開始
//            + " AND   E.A_BILL_RID(+)     = A.A_BILL_RID "              // ビルID履歴ID
//            + " AND   F.A_KSOUCHI_RID(+)  = A.A_KSOUCHI_RID "           // 装置履歴ID
            + " AND   B1.A_BILL_RID(+) = A.A_BILL_RID"
            + " AND   B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "'"
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD"
            + " AND   F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID"
            + " AND   F2.A_SOTIGN_CD(+) = F1.A_SOTIGN_CD"
            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD"
            // CWK2-0123SI3 修正終了
            + " AND   G.A_SISNKAI_RID(+)  = A.A_SISNKAI_SO_RID "        // 設備資産管理会社履歴ID
            + " AND   H.A_SISNJGSH_RID(+) = A.A_SISNJGSH_RID "          // 資産管理事業所履歴ID
            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID "        // ビル資産管理会社履歴ID
            // CWK2-0144SP 修正開始
//            + " AND   U.A_DIV_SBT_FLG(+)  = A.A_DIV_SBT_FLG "           // デバイス識別フラグ
            + " AND TO_NUMBER(U.A_CODE_PROP(+)) = A.A_DIV_SBT_FLG "     // デバイス識別フラグ
            + " AND U.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.DEVICE_NM + "' "
            // CWK2-0144SP 修正終了
            + " AND   A.A_ENKSE_ID        = Y.A_ENKSE_ID "              // 遠隔制御ID
            // CWK2-0123SI3 修正開始
//            + " AND   X.A_MACS_SEIGYOS_ID(+)  = Y.A_MACS_SEIGYOS_ID ";  // ＭＡＣＳ空調遠隔制御設定ＩＤ
            + " AND   X1.A_MACS_SEIGYOS_ID(+) = Y.A_MACS_SEIGYOS_ID"
            + " AND   X1.A_ERROR_CD = X3.A_ERROR_CD(+)"
            + " AND   X1.A_SEIGYOFUKAINFO_CD = X2.A_SEIGYOFUKAINFO_CD(+)";
            // CWK2-0123SI3 修正終了

    /**
     * 連絡・情報配信履歴数取得用SELECT句のSQL文です。
     */
    // CWK2-0123SI3 修正行
//    private static final String SELECT_CONTACT_HIS_COUNT_SQL = "SELECT " + HINT
    private static final String SELECT_CONTACT_HIS_COUNT_SQL = "SELECT " + CONTACT_HIS_COUNT_HINT
    + " COUNT(Y.A_REN_HAISN_ID) DATA_COUNT ";

    // CWK2-0040SI4 修正開始
    /**
     * 連絡・情報配信履歴ID取得用SELECT句のSQL文です。
     */
//    private static final String SELECT_CONTACT_HIS_IN_SQL = "SELECT "
//            + " Y.A_REN_HAISN_S_ID  AS A_REN_HAISN_S_ID ";   // 連絡・情報配信履歴ＩＤ
    // CWK2-0040SI4 修正終了

    /**
     * 連絡・情報配信履歴検索用SELECT句のSQL文です。
     */
    // CWK2-0123SI3 修正行
//    private static final String SELECT_CONTACT_HIS_SQL = "SELECT " + HINT
    private static final String SELECT_CONTACT_HIS_SQL = "SELECT " + CONTACT_HIS_SERCH_HINT
            + " Y.A_RENRAKU_DT      AS A_EVENT_DT,"         // イベント日付
            + " Y.A_USERKBN_NM      AS A_KTERM_SBT_NM,"     // 端末種別名称
            + " Y.A_IP_ADDRESS      AS A_IP_ADDRESS,"       // IPアドレス
            + " Y.A_JIKKOU_COMP_NM  AS A_KAISYA_NM, "       // ユーザ所属会社
            + " Y.A_JIKKOU_BUMN_NM  AS A_BUSYO_NM,"         // ユーザ所属部署
            + " Y.A_JIKKOU_NM       AS A_TANTOSYA_NM,"      // ユーザ名称

            + " X.A_RENRAKU_KBN     AS A_RENRAKU_KBN,"      // 連絡先区分
            + " X.A_REN_HAISN_ID    AS A_REN_HAISN_ID,"     // 連絡先表示管理ＩＤ

            // CWK2-0040SI4 修正行
            + " A.A_KEIHO_ID        AS A_KEIHO_ID, "        // 警報ＩＤ

            + " DECODE(A.A_SITEN_CD,       NULL, '" + STR_NULL + "', DECODE(B.A_SITEN_RID,     NULL, '"
            +   STR_NO_DATA + "', B.A_SITEN_NM))    AS A_SITEN_NM,"            // エリア名称
            + " A.A_SITEN_CD        AS A_SITEN_CD,"         // エリアCD
            // CWK2-0127PT2 追加行
            + " A.A_SITEN_RID       AS A_SITEN_RID,"        // ブロック支店履歴ID

            + " DECODE(A.A_EIGYO_CD,       NULL, '" + STR_NULL + "', DECODE(C.A_EIGYO_RID,     NULL, '"
            +   STR_NO_DATA + "', C.A_EIGYO_NM))    AS A_EIGYO_NM,"            // 県域名称
            + " A.A_EIGYO_CD        AS A_EIGYO_CD,"         // 県域CD
            // CWK2-0127PT2 追加行
            + " A.A_EIGYO_RID       AS A_EIGYO_RID,"        // 県域支店履歴ID

            + " DECODE(A.A_SC_CD,          NULL, '" + STR_NULL + "', DECODE(D.A_SC_RID,        NULL, '"
            +   STR_NO_DATA + "', D.A_SC_NM))       AS A_SC_NM,"               // サービスセンタ名称
            + " A.A_SC_CD           AS A_SC_CD,"            // サービスセンタCD
            // CWK2-0127PT2 追加行
            + " A.A_SC_RID          AS A_SC_RID,"           // サービスセンタ履歴ID

            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_NM))     AS A_BILL_NM,"             // ビル名称
//            + " A.A_BILL_ID         AS A_BILL_ID,"          // ビルID
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_KNM))    AS A_BILL_KNM,"            // ビル読み仮名
//            + " E.A_RANK            AS A_BLRANK_NM,"        // ビルランク
//            + " E.A_BLRANK_CD       AS A_BLRANK_CD,"        // ビルランクCD
//            + " E.A_ENGINE_FLG      AS A_ENGINE_FLG,"       // エンジン有無
//            + " DECODE(A.A_FLOOR_NM,       NULL, DECODE(A.A_FLOOR_CD,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_FLOOR_NM) AS A_FLOOR_NM,"              // フロア
            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(B1.A_BILL_NM, NULL, '" + STR_NULL + "', B1.A_BILL_NM))) AS A_BILL_NM,"
            + " A.A_BILL_ID AS A_BILL_ID,"
            // CWK2-0127PT2 追加行
            + " A.A_BILL_RID AS A_BILL_RID,"

            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(B1.A_BILL_KNM, NULL, '" + STR_NULL + "', B1.A_BILL_KNM))) AS A_BILL_KNM,"
            + " B2.A_CODE_PROP_NM AS A_BLRANK_NM," // ビルランク名称

            + " B1.A_BLRANK_CD AS A_BLRANK_CD,"
            + " B1.A_ENGINE_FLG AS A_ENGINE_FLG,"
            + " DECODE(A.A_FLOOR_NM, NULL, '" + STR_NULL + "', A.A_FLOOR_NM) AS A_FLOOR_NM,"    // フロア
            // CWK2-0123SI3 修正終了

            + " A.A_FLOOR_CD        AS A_FLOOR_CD,"         // フロアCD

            // CWK2-0123SI3 修正開始
//            + " F.A_SOTI_ID         AS A_SOTI_ID,"          // 装置ID
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F.A_SOT_NM1))     AS A_SOT_NM1,"             // 装置名称(共有)
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F.A_SOT_NM2))     AS A_SOT_NM2,"             // 装置名称(個別)
//            + " F.A_GOKI            AS A_GOKI,"             // 号器
//
//            + " F.A_SOTIGN_CD       AS A_SOTIGN_CD,"        // 装置群ＣＤ
//            + " F.A_SOTISBT_CD      AS A_SOTISBT_CD,"       // 装置種別群ＣＤ
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F.A_SOTIGN_NM))   AS A_SOTIGN_NM,"           // 装置群名称
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F.A_SOTISBT_NM))  AS A_SOTISBT_NM, "         // 装置種別群名称
            + " F1.A_SOTI_ID AS A_SOTI_ID,"
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '"
            + STR_NO_DATA + "', DECODE(F1.A_SOT_NM1, NULL, '" + STR_NULL + "', F1.A_SOT_NM1))) AS A_SOT_NM1,"
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '"
            + STR_NO_DATA + "', DECODE(F1.A_SOT_NM2, NULL, '" + STR_NULL + "', F1.A_SOT_NM2))) AS A_SOT_NM2,"
            + " F1.A_GOKI AS A_GOKI,"
            + " F1.A_SOTIGN_CD AS A_SOTIGN_CD,"
            + " F1.A_SOTISBT_CD AS A_SOTISBT_CD,"
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F1.A_SOTIGN_CD, NULL, '" + STR_NULL + "', DECODE(F2.A_SOTIGN_CD, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F2.A_SOTIGN_NM, NULL, '" + STR_NULL + "', F2.A_SOTIGN_NM))))) AS A_SOTIGN_NM,"
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F1.A_SOTISBT_CD, NULL, '" + STR_NULL + "', DECODE(F3.A_SOTISBT_CD, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F3.A_SOTISBT_NM, NULL, '" + STR_NULL + "', F3.A_SOTISBT_NM))))) AS A_SOTISBT_NM,"
            // CWK2-0123SI3 修正終了

            + " A.A_UNIT_SU         AS A_UNIT_SU,"          // ユニット数
            // CWK2-0123SI3 修正行
//            + " F.A_UNIT_SYU_MDT   AS A_UNIT_SYU_MDT,"     // ユニット数取得日時
            + " F1.A_UNIT_SYU_MDT AS A_UNIT_SYU_MDT,"     // ユニット数取得日時

            // CWK2-0040SI4 修正開始
//            + " DECODE(A.A_SISNKAI_SO_CD,  NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID,   NULL, '"
//            +   STR_NO_DATA + "', G.A_SISNKAI_NM))  AS A_SISNKAI_NM_SET,"      // 装置資産管理会社
            + " DECODE(A.A_SISNKAI_SO_RID,  NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID,   NULL, '"
            +   STR_NO_DATA + "', G.A_SISNKAI_NM))  AS A_SISNKAI_NM_SET,"      // 装置資産管理会社
            // CWK2-0040SI4 修正終了

            + " A.A_SISNKAI_SO_CD   AS A_SISNKAI_SO_CD,"    // 装置資産管理会社CD
            // CWK2-0127PT2 追加行
            + " A.A_SISNKAI_SO_RID  AS A_SISNKAI_SO_RID,"   // 装置資産管理会社履歴ID

            // CWK2-0040SI4 修正開始
//            + " DECODE(A.A_SISNJGSH_CD,    NULL, '" + STR_NULL + "', DECODE(H.A_SISNJGSH_RID,  NULL, '"
//            +   STR_NO_DATA + "', H.A_SISNJGSH_NM)) AS A_SISNJGSH_NM,"         // 資産管理事業所名称
            + " DECODE(A.A_SISNJGSH_RID,    NULL, '" + STR_NULL + "', DECODE(H.A_SISNJGSH_RID,  NULL, '"
            +   STR_NO_DATA + "', H.A_SISNJGSH_NM)) AS A_SISNJGSH_NM,"         // 資産管理事業所名称
            // CWK2-0040SI4 修正終了

            + " A.A_SISNJGSH_CD     AS A_SISNJGSH_CD,"      // 資産管理事業所CD
            // CWK2-0127PT2 追加行
            + " A.A_SISNJGSH_RID    AS A_SISNJGSH_RID,"     // 資産管理事業所履歴ID

            + " DECODE(A.A_SISNKAI_BK_RID, NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID,   NULL, '"
            +   STR_NO_DATA + "', I.A_SISNKAI_NM))  AS A_SISNKAI_NM_BIL,"      // ビル資産管理会社
            + " I.A_SISNKAI_CD      AS A_SISNKAI_BI_CD,"    // ビル資産管理会社CD
            // CWK2-0127PT2 追加行
            + " A.A_SISNKAI_BK_RID      AS A_SISNKAI_BK_RID,"// ビル資産管理会社履歴ID

            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_KEIHOU_NM,      NULL, DECODE(A.A_KEIHOU_CD,      NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_KEIHOU_NM)    AS A_KEIHOU_NM,"         // 警報内容名称
            + " DECODE(A.A_KEIHOU_NM, NULL, '" + STR_NULL + "', A.A_KEIHOU_NM) AS A_KEIHOU_NM,"  // 警報内容名称
            // CWK2-0123SI3 修正終了

            + " A.A_KEIHOU_CD       AS A_KEIHOU_CD,"        // 警報内容ＣＤ

            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_KEIHOUSBT_NM,   NULL, DECODE(A.A_KEIHOUSBT_CD,   NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_KEIHOUSBT_NM) AS A_KEIHOUSBT_NM,"      // 警報種別名称
            + " DECODE(A.A_KEIHOUSBT_NM, NULL, '" + STR_NULL + "', A.A_KEIHOUSBT_NM) AS A_KEIHOUSBT_NM,"    // 警報種別名称
            // CWK2-0123SI3 修正終了

            + " A.A_KEIHOUSBT_CD    AS A_KEIHOUSBT_CD,"     // 警報種別ＣＤ

            // CWK2-0127PT2 追加行
            + " A.A_KEIHODT_SBT     AS A_KEIHODT_SBT,"      // 警報日時識別

            // CWK2-0123SI3 修正開始
//            + " DECODE(A.A_TAIOUBUNRUI_NM, NULL, DECODE(A.A_TAIOUBUNRUI_CD, NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_TAIOUBUNRUI_NM) AS A_TAIOUBUNRUI_NM,"  // 対応分類名称
            + " DECODE(A.A_TAIOUBUNRUI_NM, NULL, '" + STR_NULL + "', A.A_TAIOUBUNRUI_NM)"
            + "AS A_TAIOUBUNRUI_NM,"  // 対応分類名称
            // CWK2-0123SI3 修正終了

            + " A.A_TAIOUBUNRUI_CD  AS A_TAIOUBUNRUI_CD,"   // 対応分類ＣＤ
            + " A.A_HE_HU_FLG       AS A_HE_HU_FLG,"        // 発生・復旧フラグ
            + " A.A_MB_FLG          AS A_MB_FLG,"           // Ｍ／Ｂフラグ

            + " Y.A_REN_HAISN_S_ID  AS A_REN_HAISN_S_ID,"   // 連絡・情報配信履歴ＩＤ

            + " Y.A_TAIOU_COMP_NM   AS A_TAIOU_COMP_NM,"    // 対応元会社名称
            + " Y.A_TAIOU_BUMN_NM   AS A_TAIOU_BUMN_NM,"    // 対応元部署名称
            + " Y.A_TAIOUMOTO_NM    AS A_TAIOU_NM,"         // 対応元担当者名称
            + " Y.A_RENRAKU_COMP_NM AS A_RENRAKU_COMP_NM,"  // 連絡先会社名称
            + " Y.A_RENRAKU_BUMN_NM AS A_RENRAKU_BUMN_NM,"  // 連絡先部署名称
            + " Y.A_RENRAKU_AITE_NM AS A_RENRAKU_AITE_NM,"  // 連絡先相手名称
            + " Y.A_AUDI_JRYO_DT    AS A_AUDI_JRYO_DT,"     // メール受領確認日時
            + " Y.A_RENRAKU_TFM     AS A_RENRAKU_TFM,"      // 連絡先（ＴＥＬ・ＦＡＸ・メール）
            + " Y.A_RENRAKU_NAIYO   AS A_RENRAKU_NAIYO, "   // 連絡内容
            + " Y.A_REN_HAISN_SBT   AS A_REN_HAISN_SBT,"    // 連絡・情報配信識別ＣＤ
            // CWK2-0144SP 修正開始
//            + " DECODE(Y.A_REN_HAISN_SBT,   NULL, '" + STR_NULL + "', DECODE(S.A_REN_HAISN_SBT, NULL, '"
//            +   STR_NO_DATA + "', S.A_REN_HAISN_SBT_NM)) AS A_REN_HAISN_SBT_NM, " // 連絡・情報配信識別名称
            + " DECODE(Y.A_REN_HAISN_SBT, NULL, '" + STR_NULL + "', "
            + " DECODE(S.A_CODE_PROP, NULL, '" + STR_NO_DATA + "', "
            + " DECODE(S.A_CODE_PROP_NM, NULL, '" + STR_NULL + "', "
            + " S.A_CODE_PROP_NM))) AS A_REN_HAISN_SBT_NM, " // 連絡・情報配信識別名称
            // CWK2-0144SP 修正終了

            + " Y.A_RENRAKU_KEKA    AS A_RENRAKU_KEKA, "    // 連絡結果
            // CWK2-0144SP 修正開始
//            + " DECODE(Y.A_RENRAKU_KEKA,   NULL, '" + STR_NULL + "', DECODE(O.A_RENRAKU_KEKA, NULL, '"
//            +   STR_NO_DATA + "', O.A_RENRAKU_KEKA_NM)) AS A_RENRAKU_KEKA_NM, " // 連絡結果名称
            + " DECODE(Y.A_RENRAKU_KEKA, NULL, '" + STR_NULL + "', "
            + " DECODE(O.A_CODE_PROP, NULL, '" + STR_NO_DATA + "', "
            + " DECODE(O.A_CODE_PROP_NM, NULL, '" + STR_NULL + "', "
            + " O.A_CODE_PROP_NM))) AS A_RENRAKU_KEKA_NM, " // 連絡結果名称
            // CWK2-0144SP 修正終了

            + " Y.A_NG_YOUIN        AS A_NG_YOUIN, "        // ＮＧ要因
            + " Y.A_SOSHIN_CD       AS A_SOSHIN_CD,"        // 送信手段ＣＤ
            // CWK2-0144SP 修正開始
//            + " DECODE(Y.A_SOSHIN_CD,      NULL, '" + STR_NULL + "', DECODE(Q.A_SOSHIN_CD,    NULL, '"
//            +   STR_NO_DATA + "', Q.A_SOSHIN_NM))       AS A_SOSHIN_NM,"        // 送信手段名称
            + " DECODE(Y.A_SOSHIN_CD, NULL, '" + STR_NULL + "', "
            + " DECODE(Q.A_CODE_PROP, NULL, '" + STR_NO_DATA + "', "
            + " DECODE(Q.A_CODE_PROP_NM, NULL, '" + STR_NULL + "', "
            + " Q.A_CODE_PROP_NM))) AS A_SOSHIN_NM, "     // 送信手段名称
            // CWK2-0144SP 修正終了

            + " Y.A_AUTO_KBN_CD     AS A_AUTO_KBN_CD,"      // 自動／手動区分ＣＤ
            // CWK2-0144SP 修正開始
//            + " DECODE(Y.A_AUTO_KBN_CD,    NULL, '" + STR_NULL + "', DECODE(R.A_AUTO_KBN_CD,  NULL, '"
//            +   STR_NO_DATA + "', R.A_AUTO_KBN_NM))     AS A_AUTO_KBN_NM, "     // 自動／手動区分名称
            + " DECODE(Y.A_AUTO_KBN_CD, NULL, '" + STR_NULL + "', "
            + " DECODE(R.A_CODE_PROP, NULL, '" + STR_NO_DATA + "', "
            + " DECODE(R.A_CODE_PROP_NM, NULL, '" + STR_NULL + "', "
            + " R.A_CODE_PROP_NM))) AS A_AUTO_KBN_NM, "     // 自動／手動区分名称
            // CWK2-0144SP 修正終了

            + " A.A_KEIHO_SIBT_CD    AS A_KEIHO_SIBT_CD,"       // 警報識別ＣＤ
            + " A.A_KEIHO_SIST_CD    AS A_KEIHO_SIST_CD,"       // 警報識別詳細ＣＤ
            + " A.A_KSOUCHI_RID        AS A_KSOUCHI_RID, "      // 監視装置履歴ＩＤ
            + " P1.A_XFER_ID           AS A_XFER_ID, "          // 情報転送装置ＩＤ
            + " P1.A_XFER_RID          AS A_XFER_RID, "         // 情報転送装置履歴ＩＤ
            + " P1.A_XFER_CNM          AS A_XFER_CNM, "         // 情報転送装置名称（共有）
            + " P1.A_XFER_KNM          AS A_XFER_KNM, "         // 情報転送装置名称（個別）
            + " P1.A_GOKI  AS A_GOKI1, "   // 号器
            + " P2.A_XFERUNIT_ID       AS A_XFERUNIT_ID, "      // 情報転送装置ユニットＩＤ
            + " P2.A_XFERUNIT_RID      AS A_XFERUNIT_RID, "     // 情報転送装置ユニット履歴ＩＤ
            + " P2.A_XFERUNIT_CNM      AS A_XFERUNIT_CNM, "     // 情報転送装置ユニット名称（共有）
            + " P2.A_XFERUNIT_KNM      AS A_XFERUNIT_KNM, "     // 情報転送装置ユニット名称（個別）
            + " P2.A_GOKI  AS A_GOKI2, "   // 号器
            + " P3.A_CENTER_DIV_ID     AS A_CENTER_DIV_ID, "    // センタ接続装置ＩＤ
            + " P3.A_CENTER_DIV_RID    AS A_CENTER_DIV_RID, "   // センタ接続装置履歴ＩＤ
            + " P3.A_CENTER_DIV_C_NM   AS A_CENTER_DIV_C_NM, "  // センタ接続装置名称（共有）
            + " P3.A_CENTER_DIV_K_NM   AS A_CENTER_DIV_K_NM, "  // センタ接続装置名称（個別）
            + " P3.A_GOKI  AS A_GOKI3, "   // 号器
            + " P4.A_KANNIRE_ID        AS A_KANNIRE_ID, "       // 簡易ＲＥＩＤ
            + " P4.A_KANNIRE_RID       AS A_KANNIRE_RID, "      // 簡易ＲＥ履歴ＩＤ
            + " P4.A_KANNIRE_CNM       AS A_KANNIRE_CNM, "      // 簡易RE名称（共有）
            + " P4.A_KANNIRE_KNM       AS A_KANNIRE_KNM, "      // 簡易RE名称（個別）
            + " P4.A_GOKI  AS A_GOKI4 ";   // 号器

    /**
     * 連絡・情報配信履歴カウント用FROM句以降のSQL分です。
     */
    private static final String FROM_CONTACT_HIS_COUNT_SQL = " FROM"
            + " E_REN_HAISN     X,"
            + " E_REN_HAISN_S   Y"
            + " WHERE X.A_REN_HAISN_ID  = Y.A_REN_HAISN_ID ";   // 連絡先表示管理ＩＤ

    /**
     * 連絡・情報配信履歴検索用FROM句以降のSQL文です。
     */
    private static final String FROM_CONTACT_HIS_SQL = " FROM "
            + " E_REN_HAISN_S Y,"       // 連絡情報配信履歴
            // CWK2-0123SI3 修正開始
            + " E_REN_HAISN X,"         // 連絡情報配信
            // CWK2-0123SI3 修正終了
            + " E_KEIHOR        A, "    // 警報履歴
            + " E_SITEN         B, "    // エリア
            // CWK2-0123SI3 修正開始
            + " E_KIKIBILL B1,"         // ビル
            + " E_MULTIPURP_CODE B2,"   // 汎用コード
            // CWK2-0123SI3 修正終了
            + " E_EIGYO         C, "    // 県域
            + " E_SC            D, "    // サービスセンタ
            // CWK2-0123SI3 修正開始
            + " E_SOTI F1,"
            + " E_SOTIGN F2,"
            + " E_SOTISBT F3,"
            // CWK2-0123SI3 修正終了
            + " E_SISNKAI       G, "    // 資産管理会社（装置）
            + " E_SISNJGSH      H, "    // 資産管理事業所
            + " E_SISNKAI       I, "    // 資産管理会社（ビル）
            + " E_XFER          P1, "    // 情報転送装置
            + " E_XFERUNIT      P2, "    // 情報転送装置ユニット
            + " E_CENTER_DIV    P3, "    // センタ接続装置
            + " E_KANNIRE       P4, "    // 簡易RE

            // CWK2-0123SI3 修正開始
//            + " (SELECT "
//            + " B1.A_BILL_RID  AS A_BILL_RID, "     // ビル履歴ID
//            + " B1.A_BILL_ID      AS A_BILL_ID, "   // ビルID
//            + " DECODE(B1.A_BILL_NM,       NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_NM)      AS A_BILL_NM, "       // ビル名称
//            + " DECODE(B1.A_BILL_KNM,      NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_KNM)     AS A_BILL_KNM, "      // ビル名称（仮）
//            + " B1.A_BLRANK_CD    AS A_BLRANK_CD, " // ビルランクCD
//            + " B1.A_ENGINE_FLG   AS A_ENGINE_FLG," // エンジン有無
//            + " DECODE(B1.A_BLRANK_CD,     NULL, '" + STR_NULL + "', DECODE(B2.A_CODE_PROP,    NULL, '"
//            +   STR_NO_DATA + "', B2.A_CODE_PROP_NM)) AS A_RANK  "          // ビルランク名称
//            + " FROM " //
//            + " E_KIKIBILL       B1, " // ビル
//            + " E_MULTIPURP_CODE B2  " // 汎用マスタ
//            + " WHERE B2.A_MULTCODE_ID(+)  = '" + MultipurpCodeManager.BILL_RANK + "' "
//            + " AND   TO_NUMBER(B2.A_CODE_PROP)     = B1.A_BLRANK_CD ) E, "
//
//            + " (SELECT " //
//            + " F1.A_KSOUCHI_RID     AS A_KSOUCHI_RID,"     // 監視装置履歴ＩＤ
//            + " F1.A_SOTI_ID         AS A_SOTI_ID,"         // 装置ID
//            + " DECODE(F1.A_SOT_NM1,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM1)      AS A_SOT_NM1,"        // 装置名称(共有)
//            + " DECODE(F1.A_SOT_NM2,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM2)      AS A_SOT_NM2,"        // 装置名称(個別)
//            + " F1.A_GOKI            AS A_GOKI,"            // 号器
//            + " F1.A_UNIT_SYU_MDT    AS A_UNIT_SYU_MDT,"    // ユニット数取得日時
//            + " F1.A_SOTIGN_CD       AS A_SOTIGN_CD,"       // 装置群ＣＤ
//            + " F1.A_SOTISBT_CD      AS A_SOTISBT_CD,"      // 装置種別群ＣＤ
//            + " DECODE(F1.A_SOTIGN_CD,     NULL, '" + STR_NULL + "', DECODE(F2.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F2.A_SOTIGN_NM))    AS A_SOTIGN_NM,"      // 装置群名称
//            + " DECODE(F1.A_SOTISBT_CD,    NULL, '" + STR_NULL + "', DECODE(F3.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F3.A_SOTISBT_NM))   AS A_SOTISBT_NM "     // 装置種別群名称
//            + " FROM " //
//            + " E_SOTI          F1, "   // 監視装置
//            + " E_SOTIGN        F2, "   // 装置群
//            + " E_SOTISBT       F3  "   // 装置種別群
//            + " WHERE F2.A_SOTIGN_CD(+)  = F1.A_SOTIGN_CD "
//            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD) F, "
            // CWK2-0123SI3 修正終了

            // CWK2-0144SP 修正開始
//            // CWK2-0123SI3 修正行
////            + "(SELECT TO_NUMBER(A_CODE_PROP) As A_RENRAKU_KEKA, "
//            + "(SELECT " + MULTIPURP_CODE_SERCH_HINT
//            + " TO_NUMBER(A_CODE_PROP) As A_RENRAKU_KEKA, "
//            + " DECODE(A_CODE_PROP_NM,     NULL, DECODE(A_CODE_PROP,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A_CODE_PROP_NM)    As A_RENRAKU_KEKA_NM "
//            + " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.CONTACT_RESULT + "') O, "
//            // CWK2-0123SI3 修正行
////            + " (SELECT TO_NUMBER(A_CODE_PROP) As A_SOSHIN_CD, "
//            + "(SELECT " + MULTIPURP_CODE_SERCH_HINT
//            + " TO_NUMBER(A_CODE_PROP) As A_SOSHIN_CD, "
//            + " DECODE(A_CODE_PROP_NM,     NULL, DECODE(A_CODE_PROP,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A_CODE_PROP_NM)    As A_SOSHIN_NM "
//            + "  FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.SEND_MEANS + "') Q, "
//            // CWK2-0123SI3 修正行
////            + " (SELECT TO_NUMBER(A_CODE_PROP) As A_AUTO_KBN_CD, "
//            + "(SELECT " + MULTIPURP_CODE_SERCH_HINT
//            + " TO_NUMBER(A_CODE_PROP) As A_AUTO_KBN_CD, "
//            + " DECODE(A_CODE_PROP_NM,     NULL, DECODE(A_CODE_PROP,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A_CODE_PROP_NM)    As A_AUTO_KBN_NM "
//            + "  FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.MOVEMENT_DIV + "') R, "
//            // CWK2-0123SI3 修正行
////            + " (SELECT TO_NUMBER(A_CODE_PROP) As A_REN_HAISN_SBT, "
//            + "(SELECT " + MULTIPURP_CODE_SERCH_HINT
//            + " TO_NUMBER(A_CODE_PROP) As A_REN_HAISN_SBT, "
//            + " DECODE(A_CODE_PROP_NM,     NULL, DECODE(A_CODE_PROP,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A_CODE_PROP_NM)    As A_REN_HAISN_SBT_NM "
//            + "  FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + REN_HAISN_SBT + "') S "
            + " E_MULTIPURP_CODE O, "
            + " E_MULTIPURP_CODE Q, "
            + " E_MULTIPURP_CODE R, "
            + " E_MULTIPURP_CODE S "
            // CWK2-0144SP 修正終了

            + " WHERE B.A_SITEN_RID(+)    = A.A_SITEN_RID "         // エリア履歴ID
            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "         // 県域履歴ID
            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "            // サービスセンタ履歴ID
            // CWK2-0123SI3 修正開始
//            + " AND   E.A_BILL_RID(+)     = A.A_BILL_RID "          // ビルID履歴ID
//            + " AND   F.A_KSOUCHI_RID(+)  = A.A_KSOUCHI_RID "       // 装置履歴ID
//            + " AND   F.A_SOTI_ID(+)      = A.A_SOTI_ID "           // 監視装置ID
            + " AND   B1.A_BILL_RID(+) = A.A_BILL_RID"
            + " AND   B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "'"
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD"
            + " AND   F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID"
            + " AND   F1.A_SOTI_ID(+) = A.A_SOTI_ID"
            + " AND   F2.A_SOTIGN_CD(+) = F1.A_SOTIGN_CD"
            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD"
            // CWK2-0123SI3 修正終了
            + " AND   G.A_SISNKAI_RID(+)  = A.A_SISNKAI_SO_RID "    // 設備資産管理会社履歴ID
            + " AND   H.A_SISNJGSH_RID(+) = A.A_SISNJGSH_RID "      // 資産管理事業所履歴ID
            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID "    // ビル資産管理会社履歴ID
            + " AND   Y.A_KEIHO_ID        = A.A_KEIHO_ID(+) "       // 警報ID
            + " AND   X.A_REN_HAISN_ID    = Y.A_REN_HAISN_ID "      // 連絡先表示管理ＩＤ
            // CWK20144SP 修正開始
//            + " AND   O.A_RENRAKU_KEKA(+) = Y.A_RENRAKU_KEKA "      // 連絡結果
//            + " AND   Q.A_SOSHIN_CD(+)    = Y.A_SOSHIN_CD "         // 送信手段ＣＤ
//            + " AND   R.A_AUTO_KBN_CD(+)  = Y.A_AUTO_KBN_CD "       // 自動／手動区分ＣＤ
//            + " AND   S.A_REN_HAISN_SBT(+)  = Y.A_REN_HAISN_SBT "   // 連絡・情報配信種別
            + " AND   TO_NUMBER(O.A_CODE_PROP(+)) = Y.A_RENRAKU_KEKA "  // 連絡結果
            + " AND   O.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.CONTACT_RESULT + "' "
            + " AND   TO_NUMBER(Q.A_CODE_PROP(+)) = Y.A_SOSHIN_CD "     // 送信手段ＣＤ
            + " AND   Q.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.SEND_MEANS + "' "
            + " AND   TO_NUMBER(R.A_CODE_PROP(+)) = Y.A_AUTO_KBN_CD "   // 自動／手動区分ＣＤ
            + " AND   R.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.MOVEMENT_DIV + "' "
            + " AND   TO_NUMBER(S.A_CODE_PROP(+)) = Y.A_REN_HAISN_SBT " // 連絡・情報配信種別
            // CWK2-0082PT2 修正行
//            + " AND   S.A_MULTCODE_ID(+) = '" + REN_HAISN_SBT + "' "
            + " AND   S.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.REN_HAISN_SBT + "' "
            // CWK20144SP 修正終了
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
    private static final String SELECT_SUPPORT_BASIC_COUNT_SQL = "SELECT " + TAIO_BASIC_COUNT_HINT
            + " COUNT(A.A_TAIOU_ID) DATA_COUNT ";

    /**
     * 対応基本ID取得用SELECT句のSQL文です。
     */
    private static final String SELECT_SUPPORT_BASIC_IN_SQL = "SELECT " + TAIO_ID_GET_HINT
            + " A.A_TAIOU_ID            AS A_TAIOU_ID ";         // 対応基本ＩＤ

    /**
     * 対応基本数取得・対応基本ID取得用FROM句以降のSQL文です。
     */
    private static final String FROM_SUPPORT_BASIC_COUNT_SQL = " FROM "
            + " E_TAIOU         A, " // 対応基本
            + " E_SOTI          F "  // 監視装置
            + " WHERE F.A_KSOUCHI_RID(+)  = A.A_KSOUCHI_RID "        // 装置履歴ID
            + " AND   F.A_SOTI_ID(+)      = A.A_SOTI_ID ";           // 監視装置ID

    /**
     * 対応基本検索検索用SELECT句のSQL文です。
     */
    private static final String SELECT_SUPPORT_BASIC_SQL = "SELECT " + TAIO_BASIC_HINT
            + " A.A_TAIOU_HAKKOU_MDT    AS A_EVENT_DT,"         // イベント日付
            + " NULL                    AS A_KTERM_SBT_NM,"     // 端末種別名称
            + " NULL                    AS A_IP_ADDRESS,"       // IPアドレス
            + " A.A_TAIOU_HAKKOU_KNM    AS A_KAISYA_NM, "       // ユーザ所属会社
            + " A.A_TAIOU_HAKKOU_BNM    AS A_BUSYO_NM,"         // ユーザ所属部署
            + " A.A_TAIOU_HAKKOU_NM     AS A_TANTOSYA_NM,"      // ユーザ名称
            // CWK2-0040SI4 修正行
            + " A.A_KEIHO_ID            AS A_KEIHO_ID, "              // 警報ＩＤ

            + " DECODE(A.A_SITEN_CD,       NULL, '" + STR_NULL + "', DECODE(B.A_SITEN_RID,     NULL, '"
            +   STR_NO_DATA + "', B.A_SITEN_NM))    AS A_SITEN_NM,"            // エリア名称
            + " A.A_SITEN_CD            AS A_SITEN_CD,"         // エリアCD

            + " DECODE(A.A_EIGYO_CD,       NULL, '" + STR_NULL + "', DECODE(C.A_EIGYO_RID,     NULL, '"
            +   STR_NO_DATA + "', C.A_EIGYO_NM))    AS A_EIGYO_NM,"            // 県域名称
            + " A.A_EIGYO_CD            AS A_EIGYO_CD,"         // 県域CD

            + " DECODE(A.A_SC_CD,          NULL, '" + STR_NULL + "', DECODE(D.A_SC_RID,        NULL, '"
            +   STR_NO_DATA + "', D.A_SC_NM))       AS A_SC_NM,"               // サービスセンタ名称
            + " A.A_SC_CD               AS A_SC_CD,"            // サービスセンタCD

//          CWK2-0180SI3 修正開始
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_NM))     AS A_BILL_NM,"             // ビル名称
//            + " DECODE(A.A_BILL_TA_NM,     NULL, DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_BILL_TA_NM)    AS A_BILL_TA_NM,"        // ビル名称（混在）
//            + " A.A_BILL_ID             AS A_BILL_ID,"          // ビルID
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_KNM))    AS A_BILL_KNM,"            // ビル読み仮名
//            + " E.A_RANK                AS A_BLRANK_NM,"        // ビルランク
//            + " E.A_BLRANK_CD           AS A_BLRANK_CD,"        // ビルランクCD
//
//            + " DECODE(A.A_FLOOR_TA_NM,    NULL, DECODE(A.A_FLOOR_CD,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_FLOOR_TA_NM) AS A_FLOOR_NM,"           // 設置フロア名称（混在）
//            + " A.A_FLOOR_CD            AS A_FLOOR_CD,"         // フロアCD
//
//            + " A.A_SOTI_ID             AS A_SOTI_ID,"          // 装置ID
//            + " DECODE(A.A_TAIOU_SOT_NM,   NULL, DECODE(A.A_SOTI_ID,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_TAIOU_SOT_NM) AS A_TAIOU_SOT_NM,"            // 装置名称(共有)
//            + " DECODE(A.A_SOT_NM2,        NULL, DECODE(A.A_SOTI_ID,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_SOT_NM2)      AS A_SOT_NM2,"                // 装置名称(個別)
//            + " A.A_GOKI                AS A_GOKI,"             // 号器
//            + " F.A_SOTIGN_CD           AS A_SOTIGN_CD,"        // 装置群ＣＤ
//            + " F.A_SOTISBT_CD          AS A_SOTISBT_CD,"       // 装置種別群ＣＤ
//            // 装置郡、装置種別郡は精査の必要が有る
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NULL + "', F.A_SOTIGN_NM))   AS A_SOTIGN_NM,"           // 装置群名称
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NULL + "', F.A_SOTISBT_NM))  AS A_SOTISBT_NM, "         // 装置種別群名称
//            + " A.A_UNIT_SU             AS A_UNIT_SU,"          // ユニット数
//            + " F.A_UNIT_SYU_MDT       AS A_UNIT_SYU_MDT,"      // ユニット数取得日時
//
//            + " DECODE(A.A_SISNJGSH_NM,     NULL, DECODE(A.A_SISNJGSH_CD,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_SISNJGSH_NM)    AS A_SISNJGSH_NM,"          // 資産管理事業所名称
//            + " DECODE(A.A_SISNKAI_TA_NM,     NULL, DECODE(A.A_SISNKAI_SOTA_CD,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_SISNKAI_TA_NM)    AS A_SISNKAI_NM_SET,"     // 資産管理会社名称（混在）
//            + " A.A_SISNJGSH_CD         AS A_SISNJGSH_CD,"      // 資産管理事業所CD
//
//            + " DECODE(A.A_SISNKAI_BK_RID, NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID,   NULL, '"
//            +   STR_NO_DATA + "', I.A_SISNKAI_NM))  AS A_SISNKAI_NM_BIL,"      // ビル資産管理会社
//            + " I.A_SISNKAI_CD          AS A_SISNKAI_BI_CD,"    // ビル資産管理会社CD
//
//            + " DECODE(A.A_KEIHOU_TA_NM,   NULL, DECODE(A.A_KEIHOU_CD,      NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_KEIHOU_TA_NM)    AS A_KEIHOU_NM,"         // 警報内容名称
//            + " A.A_KEIHOU_CD           AS A_KEIHOU_CD,"        // 警報内容ＣＤ
//            + " DECODE(A.A_KEIHOUSBT_NM,   NULL, DECODE(A.A_KEIHOUSBT_CD,   NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_KEIHOUSBT_NM) AS A_KEIHOUSBT_NM,"      // 警報種別名称

            + " DECODE(A.A_BILL_RID,       NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID,      NULL, '"
            +   STR_NO_DATA + "', DECODE(B1.A_BILL_NM, NULL, '"
            + STR_NULL + "', B1.A_BILL_NM)))     AS A_BILL_NM,"             // ビル名称
            + " DECODE(A.A_BILL_TA_NM, NULL, '" + STR_NULL + "', A.A_BILL_TA_NM) AS A_BILL_TA_NM," // ビル名称（混在）
            + " A.A_BILL_ID             AS A_BILL_ID,"          // ビルID
            + " DECODE(A.A_BILL_RID,        NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID,      NULL, '"
            +   STR_NO_DATA + "', DECODE(B1.A_BILL_KNM, NULL, '"
            + STR_NULL + "', B1.A_BILL_KNM)))    AS A_BILL_KNM,"            // ビル読み仮名
            + " B2.A_CODE_PROP_NM AS A_BLRANK_NM,"
            + " B1.A_BLRANK_CD AS A_BLRANK_CD,"

            + " DECODE(A.A_FLOOR_TA_NM, NULL, '" + STR_NULL
            + "', A.A_FLOOR_TA_NM) AS A_FLOOR_NM,"              // 設置フロア名称（混在）
            + " A.A_FLOOR_CD            AS A_FLOOR_CD,"         // フロアCD

            + " A.A_SOTI_ID             AS A_SOTI_ID,"          // 装置ID
            + " DECODE(A.A_TAIOU_SOT_NM, NULL, '" + STR_NULL
            + "', A.A_TAIOU_SOT_NM)     AS A_TAIOU_SOT_NM,"     // 装置名称(共有)
            + " DECODE(A.A_SOT_NM2,        NULL, '" + STR_NULL
            + "', A.A_SOT_NM2)          AS A_SOT_NM2,"          // 装置名称(個別)

            + " A.A_GOKI                AS A_GOKI,"             // 号器
            + " F1.A_SOTIGN_CD           AS A_SOTIGN_CD,"        // 装置群ＣＤ
            + " F1.A_SOTISBT_CD          AS A_SOTISBT_CD,"       // 装置種別群ＣＤ

            // CWK2-0040SI4 修正開始
//          + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "',"
//          + " DECODE(F1.A_SOTIGN_CD, NULL, '" + STR_NULL + "', DECODE(F2.A_SOTIGN_CD, NULL, '" + STR_NO_DATA + "',"
//          + " DECODE(F2.A_SOTIGN_NM, NULL, '" + STR_NULL + "', F2.A_SOTIGN_NM))))) AS A_SOTIGN_NM," // 装置群名称
//          + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "',"
//          + " DECODE(F1.A_SOTISBT_CD, NULL, '" + STR_NULL + "', DECODE(F3.A_SOTISBT_CD, NULL, '" + STR_NO_DATA + "',"
//          + " DECODE(F3.A_SOTISBT_NM, NULL, '" + STR_NULL + "',"
//          + " F3.A_SOTISBT_NM))))) AS A_SOTISBT_NM,"          // 装置種別群名称
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NULL + "',"
            + " DECODE(F1.A_SOTIGN_CD, NULL, '" + STR_NULL + "', DECODE(F2.A_SOTIGN_CD, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F2.A_SOTIGN_NM, NULL, '" + STR_NULL + "', F2.A_SOTIGN_NM))))) AS A_SOTIGN_NM," // 装置群名称
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NULL + "',"
            + " DECODE(F1.A_SOTISBT_CD, NULL, '" + STR_NULL + "', DECODE(F3.A_SOTISBT_CD, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F3.A_SOTISBT_NM, NULL, '" + STR_NULL + "',"
            + " F3.A_SOTISBT_NM))))) AS A_SOTISBT_NM,"          // 装置種別群名称
            // CWK2-0040SI4 修正終了

            + " A.A_UNIT_SU             AS A_UNIT_SU,"          // ユニット数
            + " F1.A_UNIT_SYU_MDT       AS A_UNIT_SYU_MDT,"      // ユニット数取得日時

            + " DECODE(A.A_SISNJGSH_NM, NULL, '" + STR_NULL + "', A.A_SISNJGSH_NM) AS A_SISNJGSH_NM," // 資産管理事業所名称
            + " DECODE(A.A_SISNKAI_TA_NM, NULL, '" + STR_NULL + "',"
            + " A.A_SISNKAI_TA_NM) AS A_SISNKAI_NM_SET," // 資産管理会社名称（混在）
            + " A.A_SISNJGSH_CD         AS A_SISNJGSH_CD,"      // 資産管理事業所CD

            + " DECODE(A.A_SISNKAI_BK_RID, NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID,   NULL, '"
            +   STR_NO_DATA + "', I.A_SISNKAI_NM))  AS A_SISNKAI_NM_BIL,"      // ビル資産管理会社
            + " I.A_SISNKAI_CD          AS A_SISNKAI_BI_CD,"    // ビル資産管理会社CD

            + " DECODE(A.A_KEIHOU_TA_NM, NULL, '" + STR_NULL + "', A.A_KEIHOU_TA_NM) AS A_KEIHOU_NM," // 警報内容名称
            + " A.A_KEIHOU_CD           AS A_KEIHOU_CD,"        // 警報内容ＣＤ
            + " DECODE(A.A_KEIHOUSBT_NM, NULL, '" + STR_NULL + "', A.A_KEIHOUSBT_NM) AS A_KEIHOUSBT_NM," // 警報種別名称
            // CWK2-0180SI3 修正終了
            + " A.A_KEIHOUSBT_CD        AS A_KEIHOUSBT_CD,"     // 警報種別ＣＤ

            + " A.A_KEIHO_SIBT_CD       AS A_KEIHO_SIBT_CD,"    // 警報識別ＣＤ
            + " A.A_KEIHO_SIST_CD       AS A_KEIHO_SIST_CD,"    // 警報識別詳細ＣＤ

            // CWK2-0180SI3 修正開始
//            + " DECODE(A.A_TAIOUBUNRUI_NM, NULL, DECODE(A.A_TAIOUBUNRUI_CD, NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_TAIOUBUNRUI_NM) AS A_TAIOUBUNRUI_NM,"  // 対応分類名称
            + " DECODE(A.A_TAIOUBUNRUI_NM, NULL, '" + STR_NULL + "',"
            + " A.A_TAIOUBUNRUI_NM) AS A_TAIOUBUNRUI_NM," // 対応分類名称
            // CWK2-0180SI3 修正終了

            + " A.A_TAIOUBUNRUI_CD      AS A_TAIOUBUNRUI_CD,"   // 対応分類ＣＤ

            + " A.A_TAIOU_ID            AS A_TAIOU_ID,"         // 対応基本ＩＤ
            + " A.A_TAIOU_NO            AS A_TAIOU_NO,"         // 対応番号
            + " A.A_HATU_DT             AS A_HATU_DT,"          // 発生日時
            + " A.A_HUKU_DT             AS A_HUKU_DT,"          // 復旧日時
            + " A.A_SC_HIKITUGI_FLG     AS A_SC_HIKITUGI_FLG,"  // ＳＣ引継ぎフラグ

            + " A.A_JOHOSBT_CD          AS A_JOHOSBT_CD,"       // 情報種別ＣＤ
            + " DECODE(A.A_JOHOSBT_CD,     NULL, '" + STR_NULL + "', DECODE(J.A_JOHOSBT_CD,     NULL, '"
            +   STR_NO_DATA + "', J.A_JOHOSBT_NM))       AS A_JOHOSBT_NM,"       // 情報種別名称

            + " A.A_JOHOKBN_CD          AS A_JOHOKBN_CD,"       // 情報区分ＣＤ
            + " DECODE(A.A_JOHOKBN_CD,     NULL, '" + STR_NULL + "', DECODE(K.A_JOHOKBN_CD,     NULL, '"
            +   STR_NO_DATA + "', K.A_JOHOKBN_NM))       AS A_JOHOKBN_NM,"       // 情報区分名称

            + " A.A_TAIOU_JYOUTAI       AS A_TAIOU_JYOUTAI,"    // 対応状態ＣＤ
            + " DECODE(A.A_TAIOU_JYOUTAI,  NULL, '" + STR_NULL + "', DECODE(L.A_TAIOU_JYOUTAI,  NULL, '"
            +   STR_NO_DATA + "', L.A_TAIOU_JYOUTAI_NM)) AS A_TAIOU_JYOUTAI_NM," // 対応状態名称

            + " A.A_TAIOU_YUSEN_CD      AS A_TAIOU_YUSEN_CD,"   // 対応優先ＣＤ
            + " DECODE(A.A_TAIOU_YUSEN_CD, NULL, '" + STR_NULL + "', DECODE(M.A_TAIOU_YUSEN_CD, NULL, '"
            +   STR_NO_DATA + "', M.A_TAIOU_YUSEN_NM))   AS A_TAIOU_YUSEN_NM,"   // 対応優先名称

            + " A.A_REN_END_E           AS A_REN_END_E,"        // 終報連絡終了数
            + " A.A_REN_END_CD          AS A_REN_END_CD,"       // 終報連絡状態ＣＤ
            + " DECODE(A.A_REN_END_CD,     NULL, '" + STR_NULL + "', DECODE(N.A_REN_END_CD,     NULL, '"
            +   STR_NO_DATA + "', N.A_REN_END_NM))       AS A_REN_END_NM,"       // 終報連絡状態名称

            + " A.A_ZEROHOU_CD          AS A_ZEROHOU_CD,"       // ０報連絡状態ＣＤ
            + " DECODE(A.A_ZEROHOU_CD,     NULL, '" + STR_NULL + "', DECODE(O.A_ZEROHOU_CD,     NULL, '"
            +   STR_NO_DATA + "', O.A_ZEROHOU_NM))       AS A_ZEROHOU_NM,"       // ０報連絡状態名称
            + " A.A_ZEROHOU_SU          AS A_ZEROHOU_SU,"       // ０報・終報連絡必要数
            + " A.A_ZEROHOU_E           AS A_ZEROHOU_E,"        // ０報連絡終了数

            + " A.A_REN_DEN_CD          AS A_REN_DEN_CD,"       // 電力会社連絡状態ＣＤ
            + " DECODE(A.A_REN_DEN_CD,     NULL, '" + STR_NULL + "', DECODE(P.A_REN_DEN_CD,      NULL, '"
            +   STR_NO_DATA + "', P.A_REN_DEN_NM))       AS A_REN_DEN_NM,"       // 電力会社連絡状態名称

            + " A.A_KAKETUKE_RE_CD      AS A_KAKETUKE_RE_CD,"   // 駆付要請状態ＣＤ
            + " DECODE(A.A_KAKETUKE_RE_CD, NULL, '" + STR_NULL + "', DECODE(Q.A_KAKETUKE_RE_CD,  NULL, '"
            +   STR_NO_DATA + "', Q.A_KAKETUKE_RE_NM))   AS A_KAKETUKE_RE_NM,"   // 駆付要請状態名称

            + " A.A_SYUURI_CD           AS A_SYUURI_CD,"        // 修理措置状態ＣＤ
            + " DECODE(A.A_SYUURI_CD,      NULL, '" + STR_NULL + "', DECODE(R.A_SYUURI_CD,       NULL, '"
            +   STR_NO_DATA + "', R.A_SYUURI_NM))        AS A_SYUURI_NM,"        // 修理措置状態名称

            + " A.A_EKNSA_CD            AS A_EKNSA_CD,"         // 最終検査状態ＣＤ
            + " DECODE(A.A_EKNSA_CD,       NULL, '" + STR_NULL + "', DECODE(S.A_EKNSA_CD,        NULL, '"
            +   STR_NO_DATA + "', S.A_EKNSA_NM))         AS A_EKNSA_NM,"         // 最終検査状態名称

            + " DECODE(A.A_TIDEN_GEIN_CD,   NULL, '" + STR_NULL + "', DECODE(T.A_TIDEN_GEIN_CD,      NULL, "
            + " '" + STR_NO_DATA + "', T.A_TIDEN_GEIN))    AS A_TIDEN_GEIN,"     // 停電原因
            + " A.A_TIDEN_GEIN_CD       AS A_TIDEN_GEIN_CD,"    // 停電原因CD

            + " A.A_KIJI_400            AS A_KIJI_400,"         // 記事（４００）
            + " A.A_SYUKEI_KBN          AS A_SYUKEI_KBN,"       // 集計区分
            + " A.A_TAIOU_HAKKOU_KNM    AS A_TAIOU_HAKKOU_KNM," // 会社名（対応発行）
            + " A.A_TAIOU_HAKKOU_BNM    AS A_TAIOU_HAKKOU_BNM," // 部署名（対応発行）
            + " A.A_TAIOU_HAKKOU_NM     AS A_TAIOU_HAKKOU_NM,"  // 担当者（対応発行）
            + " A.A_TAIOU_HAKKOU_MDT    AS A_TAIOU_HAKKOU_MDT," // 対応発行日時

            + " A.A_TAIOU_END_KNM       AS A_TAIOU_END_KNM,"    // 会社名（対応完了）
            + " A.A_TAIOU_END_BNM       AS A_TAIOU_END_BNM,"    // 部署名（対応完了）
            + " A.A_TAIOU_END_NM        AS A_TAIOU_END_NM,"     // 担当者（対応完了）
            + " A.A_TAIOU_KAN_MDT       AS A_TAIOU_KAN_MDT,"    // 対応完了日時

            + " A.A_TCARD_UM_FLG        AS A_TCARD_UM_FLG,"     // 故障カード有無フラグ
            + " A.A_JOHOSBT_FLG         AS A_JOHOSBT_FLG,"      // 情報公開フラグ

            + " A.A_KEIHODT_HA_SBT      AS A_KEIHODT_HA_SBT,"   // 警報日時識別（発生）
            + " A.A_KEIHODT_FU_SBT      AS A_KEIHODT_FU_SBT,"   // 警報日時識別（復旧）
            + " U.A_KAKETUKE_NM         AS A_KAKETUKE_NM ";     // 駆付状態名称

    /**
     * 対応基本検索用FROM句以降のSQL文です。
     */
    private static final String FROM_SUPPORT_BASIC_SQL = " FROM "
            + " E_TAIOU         A, " // 対応基本
            + " E_SITEN         B, " // エリア
            // CWK2-0180SI3 修正開始
            + " E_KIKIBILL      B1,"  // ビル
            + " E_MULTIPURP_CODE B2," // 汎用コードマスタ
            // CWK2-0180SI3 修正終了
            + " E_EIGYO         C, " // 県域
            + " E_SC            D, " // サービスセンタ
            // CWK2-0180SI3 修正開始
            + " E_SOTI          F1," // 監視装置
            + " E_SOTIGN        F2," // 装置群
            + " E_SOTISBT       F3," // 装置種別群
            // CWK2-0180SI3 修正終了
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

            // CWK2-0180SI3 修正開始
//            + " (SELECT " //
//            + " B1.A_BILL_RID  AS A_BILL_RID, "     // ビル履歴ID
//            + " B1.A_BILL_ID      AS A_BILL_ID, "   // ビルID
//            + " DECODE(B1.A_BILL_NM,       NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_NM)      AS A_BILL_NM, "       // ビル名称
//            + " DECODE(B1.A_BILL_KNM,      NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_KNM)     AS A_BILL_KNM, "      // ビル名称（仮）
//            + " B1.A_BLRANK_CD    AS A_BLRANK_CD, " // ビルランクCD
//            + " DECODE(B1.A_BLRANK_CD,     NULL, '" + STR_NULL + "', DECODE(B2.A_CODE_PROP,    NULL, '"
//            +   STR_NO_DATA + "', B2.A_CODE_PROP_NM)) AS A_RANK  "          // ビルランク名称
//            + " FROM " //
//            + " E_KIKIBILL       B1, " // ビル
//            + " E_MULTIPURP_CODE B2  " // 汎用マスタ
//            + " WHERE B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "' "
//            + " AND   TO_NUMBER(B2.A_CODE_PROP)     = B1.A_BLRANK_CD ) E, "
//
//            + " (SELECT " //
//            + " F1.A_KSOUCHI_RID     AS A_KSOUCHI_RID,"     // 監視装置履歴ＩＤ
//            + " F1.A_SOTI_ID         AS A_SOTI_ID,"         // 装置ID
//            + " DECODE(F1.A_SOT_NM1,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM1)      AS A_SOT_NM1,"        // 装置名称(共有)
//            + " DECODE(F1.A_SOT_NM2,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM2)      AS A_SOT_NM2,"        // 装置名称(個別)
//            + " F1.A_GOKI            AS A_GOKI,"            // 号器
//            + " F1.A_UNIT_SYU_MDT    AS A_UNIT_SYU_MDT,"    // ユニット数取得日時
//            + " F1.A_SOTIGN_CD       AS A_SOTIGN_CD,"       // 装置群ＣＤ
//            + " F1.A_SOTISBT_CD      AS A_SOTISBT_CD,"      // 装置種別群ＣＤ
//            + " DECODE(F1.A_SOTIGN_CD,     NULL, '" + STR_NULL + "', DECODE(F2.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F2.A_SOTIGN_NM))    AS A_SOTIGN_NM,"      // 装置群名称
//            + " DECODE(F1.A_SOTISBT_CD,    NULL, '" + STR_NULL + "', DECODE(F3.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F3.A_SOTISBT_NM))   AS A_SOTISBT_NM "     // 装置種別群名称
//            + " FROM " //
//            + " E_SOTI          F1, " // 監視装置
//            + " E_SOTIGN        F2, " // 装置群
//            + " E_SOTISBT       F3  " // 装置種別群
//            + " WHERE F2.A_SOTIGN_CD(+)  = F1.A_SOTIGN_CD "
//            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD) F  "
            // CWK2-0180SI3 修正終了

            + " WHERE B.A_SITEN_RID(+)      = A.A_SITEN_RID "       // エリア履歴ID
            + " AND   C.A_EIGYO_RID(+)      = A.A_EIGYO_RID "       // 県域履歴ID
            + " AND   D.A_SC_RID(+)         = A.A_SC_RID "          // サービスセンタ履歴ID
            // CWK2-0180SI3 修正開始
//            + " AND   E.A_BILL_RID(+)       = A.A_BILL_RID "        // ビルID履歴ID
//            + " AND   F.A_KSOUCHI_RID(+)    = A.A_KSOUCHI_RID "     // 装置履歴ID
//            + " AND   F.A_SOTI_ID(+)        = A.A_SOTI_ID "         // 監視装置ID
            + " AND   B1.A_BILL_RID(+) = A.A_BILL_RID"
            + " AND   B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "'"
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD"
            + " AND   F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID"
            + " AND   F1.A_SOTI_ID(+) = A.A_SOTI_ID"
            + " AND   F2.A_SOTIGN_CD(+) = F1.A_SOTIGN_CD"
            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD"
            // CWK2-0180SI3 修正終了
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
    // CWK2-0221SI3 修正行
//    private static final String SELECT_SUPPORT_HIST_COUNT_SQL = "SELECT " + HINT
    private static final String SELECT_SUPPORT_HIST_COUNT_SQL = "SELECT " + SUPPORT_HIST_COUNT_HINT
            + " COUNT(A.A_TAIOU_RID) DATA_COUNT ";

    /**
     * 対応履歴数取得・対応履歴ID取得用FROM句以降のSQL文です。
     */
    private static final String FROM_SUPPORT_HIST_COUNT_SQL = " FROM "
            + " E_TAIOUR        A, " // 対応履歴
            + " E_SOTI          F "  // 監視装置
            + " WHERE F.A_KSOUCHI_RID(+)  = A.A_KSOUCHI_RID "        // 装置履歴ID
            + " AND   F.A_SOTI_ID(+)      = A.A_SOTI_ID ";           // 監視装置ID

    /**
     * 対応履歴検索用SELECT句のSQL文です。
     */
    // CWK2-0221SI3 修正行
//    private static final String SELECT_SUPPORT_HIST_SQL = "SELECT " + HINT
    private static final String SELECT_SUPPORT_HIST_SQL = "SELECT " + SUPPORT_HIST_HINT
            + " A.A_TAIOU_MDT       AS A_EVENT_DT,"         // イベント日付
            + " NULL                AS A_KTERM_SBT_NM,"     // 端末種別名称
            + " NULL                AS A_IP_ADDRESS,"       // IPアドレス
            // CWK2-0127PT2 修正開始
//            + " NULL                AS A_KAISYA_NM, "       // ユーザ所属会社
//            + " NULL                AS A_BUSYO_NM,"         // ユーザ所属部署
//            + " NULL                AS A_TANTOSYA_NM,"      // ユーザ名称
            + " A.A_JISYA           AS A_KAISYA_NM, "       // ユーザ所属会社
            + " A.A_JIBMN           AS A_BUSYO_NM,"         // ユーザ所属部署
            + " A.A_TAIOU_NM        AS A_TANTOSYA_NM,"      // ユーザ名称
            // CWK2-0127PT2 修正終了
            // CWK2-0040SI4 修正行
            + " J.A_KEIHO_ID        AS A_KEIHO_ID, "        // 警報ＩＤ

            // CWK2-0221SI3 修正開始
//            + " DECODE(A.A_SITEN_CD,       NULL, '" + STR_NULL + "', DECODE(B.A_SITEN_RID,     NULL, '"
//            +   STR_NO_DATA + "', B.A_SITEN_NM))    AS A_SITEN_NM,"            // エリア名称
            + " DECODE(A.A_SITEN_RID,       NULL, '" + STR_NULL + "', DECODE(B.A_SITEN_RID,     NULL, '"
            +   STR_NO_DATA + "', B.A_SITEN_NM))    AS A_SITEN_NM,"            // エリア名称
            // CWK2-0221SI3 修正終了

            + " A.A_SITEN_CD        AS A_SITEN_CD,"         // エリアCD

            // CWK2-0221SI3 修正開始
//            + " DECODE(A.A_EIGYO_CD,       NULL, '" + STR_NULL + "', DECODE(C.A_EIGYO_RID,     NULL, '"
//            +   STR_NO_DATA + "', C.A_EIGYO_NM))    AS A_EIGYO_NM,"            // 県域名称
            + " DECODE(A.A_EIGYO_RID,       NULL, '" + STR_NULL + "', DECODE(C.A_EIGYO_RID,     NULL, '"
            +   STR_NO_DATA + "', C.A_EIGYO_NM))    AS A_EIGYO_NM,"            // 県域名称
            // CWK2-0221SI3 修正終了

            + " A.A_EIGYO_CD        AS A_EIGYO_CD,"         // 県域CD

            // CWK2-0221SI3 修正開始
//            + " DECODE(A.A_SC_CD,          NULL, '" + STR_NULL + "', DECODE(D.A_SC_RID,        NULL, '"
//            +   STR_NO_DATA + "', D.A_SC_NM))       AS A_SC_NM,"               // サービスセンタ名称
            + " DECODE(A.A_SC_RID,          NULL, '" + STR_NULL + "', DECODE(D.A_SC_RID,        NULL, '"
            +   STR_NO_DATA + "', D.A_SC_NM))       AS A_SC_NM,"               // サービスセンタ名称
            // CWK2-0221SI3 修正終了

            + " A.A_SC_CD           AS A_SC_CD,"            // サービスセンタCD

            + " A.A_BILL_ID         AS A_BILL_ID,"          // ビルID
            // CWK2-0221SI3 修正開始
//            + " DECODE(A.A_BILL_TA_NM,     NULL, DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_BILL_TA_NM)    AS A_BILL_TA_NM,"        // ビル名称（混在）
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_NM))     AS A_BILL_NM,"             // ビル名称
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_KNM))    AS A_BILL_KNM,"            // ビル読み仮名
//            + " E.A_RANK            AS A_BLRANK_NM,"        // ビルランク
//            + " E.A_BLRANK_CD       AS A_BLRANK_CD,"        // ビルランクCD
//
//            + " DECODE(A.A_FLOOR_TA_NM,    NULL, DECODE(A.A_FLOOR_CD,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_FLOOR_TA_NM)  AS A_FLOOR_NM,"           // 設置フロア名称（混在）
            + " DECODE(A.A_BILL_TA_NM, NULL, '" + STR_NULL + "', A.A_BILL_TA_NM) AS A_BILL_TA_NM,"   // ビル名称（混在）
            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '"
            +   STR_NO_DATA + "', DECODE(B1.A_BILL_NM, NULL, '" + STR_NULL + "', B1.A_BILL_NM))) AS A_BILL_NM,"  // ビル名称
            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '"
            +   STR_NO_DATA + "', DECODE(B1.A_BILL_KNM, NULL, '" + STR_NULL + "'"
            + ", B1.A_BILL_KNM))) AS A_BILL_KNM,"  // ビル読み仮名
            + " B2.A_CODE_PROP_NM AS A_BLRANK_NM,"        // ビルランク
            + " B1.A_BLRANK_CD AS A_BLRANK_CD,"        // ビルランクCD
            + " DECODE(A.A_FLOOR_TA_NM, NULL, '" + STR_NULL + "', A.A_FLOOR_TA_NM) AS A_FLOOR_NM," // 設置フロア名称（混在）
            // CWK2-0221SI3 修正終了

            + " A.A_FLOOR_CD        AS A_FLOOR_CD,"         // フロアCD

            // CWK2-0221SI3 修正開始
//            + " DECODE(A.A_SISNKAI_TA_NM,     NULL, DECODE(A.A_SISNKAI_SOTA_CD,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_SISNKAI_TA_NM)    AS A_SISNKAI_NM_SET,"     // 資産管理会社名称（混在）
            + " DECODE(A.A_SISNKAI_TA_NM, NULL, '" + STR_NULL + "'"
            + ", A.A_SISNKAI_TA_NM) AS A_SISNKAI_NM_SET,"    // 資産管理会社名称（混在）
            // CWK2-0221SI3 修正終了

            + " A.A_SOTI_ID         AS A_SOTI_ID,"          // 装置ID

            // CWK2-0221SI3 修正開始
//            + " DECODE(A.A_TAIOU_SOT_NM,   NULL, DECODE(A.A_SOTI_ID,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_TAIOU_SOT_NM) AS A_TAIOU_SOT_NM,"       // 装置名称(共有)
//            + " DECODE(A.A_SOT_NM2,        NULL, DECODE(A.A_SOTI_ID,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_SOT_NM2)      AS A_SOT_NM2,"            // 装置名称(個別)
            + " DECODE(A.A_TAIOU_SOT_NM, NULL, '" + STR_NULL + "', A.A_TAIOU_SOT_NM) AS A_TAIOU_SOT_NM,"    // 装置名称(共有)
            + " DECODE(A.A_SOT_NM2, NULL, '" + STR_NULL + "', A.A_SOT_NM2) AS A_SOT_NM2,"   // 装置名称(個別)
            // CWK2-0221SI3 修正終了

            + " A.A_GOKI            AS A_GOKI,"             // 号器

            // CWK2-0221SI3 修正開始
//            + " F.A_SOTIGN_CD       AS A_SOTIGN_CD,"        // 装置群ＣＤ
//            + " F.A_SOTISBT_CD      AS A_SOTISBT_CD,"       // 装置種別群ＣＤ
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NULL + "', F.A_SOTIGN_NM))   AS A_SOTIGN_NM,"           // 装置群名称
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NULL + "', F.A_SOTISBT_NM))  AS A_SOTISBT_NM, "         // 装置種別群名称
            + " F1.A_SOTIGN_CD AS A_SOTIGN_CD,"     // 装置群ＣＤ
            + " F1.A_SOTISBT_CD AS A_SOTISBT_CD,"   // 装置種別群ＣＤ

            // CWK2-0040SI4 修正開始
//            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '"
//            +   STR_NO_DATA + "', DECODE(F1.A_SOTIGN_CD, NULL, '" + STR_NULL + "',"
//            + " DECODE(F2.A_SOTIGN_CD, NULL, '" + STR_NO_DATA + "', F2.A_SOTIGN_NM)))) AS A_SOTIGN_NM," // 装置群名称
//            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '"
//            +   STR_NO_DATA + "', DECODE(F1.A_SOTISBT_CD, NULL, '" + STR_NULL + "',"
//            + " DECODE(F3.A_SOTISBT_CD, NULL, '" + STR_NO_DATA + "', F3.A_SOTISBT_NM)))) AS A_SOTISBT_NM, " // 装置種別群名称
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '"
            +   STR_NULL + "', DECODE(F1.A_SOTIGN_CD, NULL, '" + STR_NULL + "',"
            + " DECODE(F2.A_SOTIGN_CD, NULL, '" + STR_NO_DATA + "', F2.A_SOTIGN_NM)))) AS A_SOTIGN_NM," // 装置群名称
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '"
            +   STR_NULL + "', DECODE(F1.A_SOTISBT_CD, NULL, '" + STR_NULL + "',"
            + " DECODE(F3.A_SOTISBT_CD, NULL, '" + STR_NO_DATA + "', F3.A_SOTISBT_NM)))) AS A_SOTISBT_NM, " // 装置種別群名称
            // CWK2-0040SI4 修正終了
            // CWK2-0221SI3 修正終了

            + " A.A_UNIT_SU         AS A_UNIT_SU,"          // ユニット数
            // CWK2-0221SI3 修正開始
//            + " F.A_UNIT_SYU_MDT   AS A_UNIT_SYU_MDT,"      // ユニット数取得日時
//
//            + " DECODE(A.A_SISNJGSH_NM,     NULL, DECODE(A.A_SISNJGSH_CD,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_SISNJGSH_NM)    AS A_SISNJGSH_NM,"          // 資産管理事業所名称
            + " F1.A_UNIT_SYU_MDT AS A_UNIT_SYU_MDT,"      // ユニット数取得日時
            + " DECODE(A.A_SISNJGSH_NM, NULL, '" + STR_NULL + "', A.A_SISNJGSH_NM) AS A_SISNJGSH_NM,"   // 資産管理事業所名称
            // CWK2-0221SI3 修正終了

            + " A.A_SISNJGSH_CD     AS A_SISNJGSH_CD,"      // 資産管理事業所CD

            + " DECODE(A.A_SISNKAI_BK_RID, NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID,   NULL, '"
            +   STR_NO_DATA + "', I.A_SISNKAI_NM))  AS A_SISNKAI_NM_BIL,"      // ビル資産管理会社
            + " I.A_SISNKAI_CD      AS A_SISNKAI_BI_CD,"    // ビル資産管理会社CD

            // CWK2-0221SI3 修正開始
//            + " DECODE(A.A_SISNKAI_TA_NM,     NULL, DECODE(A.A_SISNKAI_SOTA_CD,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_SISNKAI_TA_NM)    AS A_SISNKAI_TA_NM,"     // 資産管理会社名称（混在）
//
//            + " DECODE(A.A_KEIHOU_TA_NM,      NULL, DECODE(A.A_KEIHOU_CD,      NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_KEIHOU_TA_NM) AS A_KEIHOU_NM,"          // 警報内容名称（混在）
            + " DECODE(A.A_SISNKAI_TA_NM, NULL, '" + STR_NULL + "'"
            + ", A.A_SISNKAI_TA_NM) AS A_SISNKAI_TA_NM," // 資産管理会社名称（混在）
            + " DECODE(A.A_KEIHOU_TA_NM, NULL, '" + STR_NULL + "'"
            + ", A.A_KEIHOU_TA_NM) AS A_KEIHOU_NM,"   // 警報内容名称（混在）
            // CWK2-0221SI3 修正終了

            + " A.A_KEIHOU_CD       AS A_KEIHOU_CD,"        // 警報内容ＣＤ

            // CWK2-0221SI3 修正開始
//            + " DECODE(A.A_KEIHOUSBT_NM,   NULL, DECODE(A.A_KEIHOUSBT_CD,      NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_KEIHOUSBT_NM) AS A_KEIHOUSBT_NM,"       // 警報種別名称
            + " DECODE(A.A_KEIHOUSBT_NM, NULL, '" + STR_NULL + "', A.A_KEIHOUSBT_NM) AS A_KEIHOUSBT_NM,"    // 警報種別名称
            // CWK2-0221SI3 修正終了

            + " A.A_KEIHOUSBT_CD    AS A_KEIHOUSBT_CD,"     // 警報種別ＣＤ
            + " A.A_KEIHODT_SBT     AS A_KEIHODT_SBT,"      // 警報日時種別

            + " A.A_KEIHO_SIBT_CD   AS A_KEIHO_SIBT_CD,"    // 警報識別ＣＤ
            + " A.A_KEIHO_SIST_CD   AS A_KEIHO_SIST_CD,"    // 警報識別詳細ＣＤ
            + " A.A_HE_HU_FLG       AS A_HE_HU_FLG,"        // 発生・復旧フラグ

            // CWK2-0221SI3 修正開始
//            + " DECODE(A.A_TAIOUBUNRUI_NM,  NULL, DECODE(A.A_TAIOUBUNRUI_CD,    NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_TAIOUBUNRUI_NM) AS A_TAIOUBUNRUI_NM,"    // 対応分類名称
            + " DECODE(A.A_TAIOUBUNRUI_NM, NULL, '" + STR_NULL + "'"
            + ", A.A_TAIOUBUNRUI_NM) AS A_TAIOUBUNRUI_NM,"  // 対応分類名称
            // CWK2-0221SI3 修正終了

            + " A.A_TAIOUBUNRUI_CD  AS A_TAIOUBUNRUI_CD,"   // 対応分類ＣＤ

            + " A.A_TAIOU_RID       AS A_TAIOU_RID,"        // 対応履歴ＩＤ

            + " A.A_TAIOU_ID        AS A_TAIOU_ID,"         // 対応基本ＩＤ
            + " J.A_TAIOU_NO        AS A_TAIOU_NO,"         // 対応番号

            + " A.A_TAIOU_KBN       AS A_TAIOU_KBN,"        // 対応区分ＣＤ
            + " DECODE(A.A_TAIOU_KBN,       NULL, '" + STR_NULL + "', DECODE(K.A_TAIOU_KBN,    NULL, '"
            +   STR_NO_DATA + "', K.A_TAIOU_KBN_NM))   AS A_TAIOU_KBN_NM,"      // 対応区分名称

            + " A.A_AUDI_COMP_NM    AS A_AUDI_COMP_NM,"     // 相手先会社名称
            + " A.A_AUDI_BUMN_NM    AS A_AUDI_BUMN_NM,"     // 相手先部門名称
            + " A.A_AUDI_TAIO_TA_NM AS A_AUDI_TAIO_TA_NM,"  // 相手先対応者名（混在）

            + " A.A_RENRAKU_DOM     AS A_RENRAKU_DOM,"      // 連絡方向
            + " A.A_JISYA           AS A_JISYA,"            // 自社名称
            + " A.A_JIBMN           AS A_JIBMN,"            // 自部門名称
            + " A.A_TAIOU_NM        AS A_TAIOU_NM,"         // 対応者名称
            + " A.A_TAIOU_NAIYO     AS A_TAIOU_NAIYO,"      // 対応内容

            + " A.A_RENRAKU_KEKA    AS A_RENRAKU_KEKA, "    // 連絡結果
            //CWK2-0144SP 修正開始
            //+ " DECODE(A.A_RENRAKU_KEKA,    NULL, '" + STR_NULL + "', DECODE(O.A_RENRAKU_KEKA,   NULL, '"
            //+   STR_NO_DATA + "', O.A_RENRAKU_KEKA_NM)) AS A_RENRAKU_KEKA_NM, "  // 連絡結果名称
            + " DECODE(A.A_RENRAKU_KEKA, NULL, '" + STR_NULL + "', DECODE(O.A_CODE_PROP, NULL, '"
            +   STR_NO_DATA + "', O.A_CODE_PROP_NM)) AS A_RENRAKU_KEKA_NM,"   // 連絡結果名称
            //CWK2-0144SP 修正終了

            + " A.A_NG_YOUIN        AS A_NG_YOUIN, "        // ＮＧ要因
            + " A.A_RENRAKUS_CD     AS A_RENRAKUS_CD, "     // 連絡手段ＣＤ
            //CWK2-0144SP 修正開始
            //+ " DECODE(A.A_RENRAKUS_CD,     NULL, '" + STR_NULL + "', DECODE(Q.A_RENRAKUS_CD,     NULL, '"
            //+   STR_NO_DATA + "', Q.A_RENRAKUS_NM))     AS A_RENRAKUS_NM, "      // 連絡手段名称
            + " DECODE(A.A_RENRAKUS_CD, NULL, '" + STR_NULL + "', DECODE(Q.A_CODE_PROP, NULL, '"
            +   STR_NO_DATA + "', Q.A_CODE_PROP_NM)) AS A_RENRAKUS_NM,"   // 連絡手段名称
            //CWK2-0144SP 修正終了

            + " A.A_HE_HU_FLG     AS A_HE_HU_FLG, "         // 発生・復旧フラグ
            //CWK2-0144SP 修正開始
            //+ " DECODE(A.A_HE_HU_FLG,     NULL, '" + STR_NULL + "', DECODE(S.A_HE_HU_FLG,     NULL, '"
            //+   STR_NO_DATA + "', S.A_HE_HU_KBN))     AS A_HE_HU_KBN, "          // 発生・復旧区分
            + " DECODE(A.A_HE_HU_FLG, NULL, '" + STR_NULL + "', DECODE(S.A_CODE_PROP, NULL, '"
            +   STR_NO_DATA + "', S.A_CODE_PROP_NM)) AS A_HE_HU_KBN,"     // 発生・復旧区分
            //CWK2-0144SP 修正終了

            + " A.A_TIDENMSK_FLG    AS A_TIDENMSK_FLG,"     // 停電マスクフラグ
            + " A.A_TIDENMSKC_FLG   AS A_TIDENMSKC_FLG,"    // 停電マスク中フラグ
            + " A.A_KEIHO_MSK_FLG   AS A_KEIHO_MSK_FLG,"    // 警報マスクフラグ
            + " A.A_KEIHO_MSKC_FLG  AS A_KEIHO_MSKC_FLG,"   // 警報マスク中フラグ

            + " A.A_BKEI_FLG        AS A_BKEI_FLG,"         // Ｂ系マスク中フラグ
            + " A.A_SINSETU_FLG     AS A_SINSETU_FLG,"      // 新設中試験モードフラグ
            + " A.A_RESIKEN_FLG     AS A_RESIKEN_FLG,"      // ＲＥ試験中フラグ

            + " A.A_SIKEN_FLG       AS A_SIKEN_FLG,"        // 装置試験中フラグ
            + " A.A_ENSIKEN_FLG     AS A_ENSIKEN_FLG,"      // 遠隔試験中フラグ
            + " A.A_TUSHINC_FLG     AS A_TUSHINC_FLG,"      // 通信異常マスク中フラグ

            + " A.A_HOUDEN_FLG      AS A_HOUDEN_FLG,"       // 放電マスク中フラグ
            + " A.A_SHINDAN_G       AS A_SHINDAN_G,"        // 診断グループ識別
            + " A.A_KEISOKU_GID     AS A_KEISOKU_GID,"      // 警報計測値グループＩＤ

            + " A.A_REN_HAISN_S_ID  AS A_REN_HAISN_S_ID,"   // 連絡・情報配信履歴ＩＤ
            + " R.A_AUDI_JRYO_DT    AS A_AUDI_JRYO_DT, "    // メール受領確認日時
            + " A.A_AUDI_TEL        AS A_AUDI_TEL, "        // 相手先連絡番号
            + " A.A_SITEN_RID       AS A_SITEN_RID, "       // ブロック支店履歴ＩＤ
            + " A.A_EIGYO_RID       AS A_EIGYO_RID, "       // 県域支店履歴ＩＤ
            + " A.A_SC_RID          AS A_SC_RID, "          // サービスセンタ履歴ＩＤ
            + " A.A_BILL_RID        AS A_BILL_RID, "        // ビル履歴ＩＤ
            + " A.A_KSOUCHI_RID     AS A_KSOUCHI_RID, "     // 監視装置履歴ＩＤ
            + " A.A_SISNKAI_BK_RID  AS A_SISNKAI_BK_RID, "  // 資産管理会社履歴ＩＤ（ビル）
            + " A.A_SISNKAI_SO_RID  AS A_SISNKAI_SO_RID, "  // 資産管理会社履歴ＩＤ（装置）
            + " A.A_SISNJGSH_RID    AS A_SISNJGSH_RID, "    // 資産管理事業所履歴ＩＤ
            + " A.A_KYOYU_FLG       AS A_KYOYU_FLG, "       // 共有フラグ
            + " A.A_SISNKAI_SOTA_CD  AS A_SISNKAI_SO_CD, "  // 資産管理会社ＣＤ（装置・混在）
            + " A.A_TAIOU_SOTISBT_CD AS A_TAIOU_SOTISBT_CD "; // 対応装置種別ＣＤ

    /**
     * 対応履歴検索用FROM句以降のSQL文です。
     */
    private static final String FROM_SUPPORT_HIST_SQL = " FROM "
            + " E_TAIOUR        A, " // 対応履歴
            + " E_SITEN         B, " // エリア
            // CWK2-0221SI3 修正開始
            + " E_KIKIBILL      B1, " // ビル
            + " E_MULTIPURP_CODE B2,"
            // CWK2-0221SI3 修正終了
            + " E_EIGYO         C, " // 県域
            + " E_SC            D, " // サービスセンタ
            // CWK2-0221SI3 修正開始
            + " E_SOTI          F1, " // 監視装置
            + " E_SOTIGN        F2, " // 装置郡
            + " E_SOTISBT       F3, " // 装置種別郡
            // CWK2-0221SI3 修正終了
            + " E_SISNKAI       I, " // 資産管理会社（ビル）
            + " E_TAIOU         J, " // 対応基本
            + " E_TAIO_KBN      K, " // 対応区分
            + " E_REN_HAISN_S   R, " // 連絡・情報配信履歴

            // CWK2-0221SI3 修正開始
//            + " (SELECT "                               //
//            + " B1.A_BILL_RID       AS A_BILL_RID, "    // ビル履歴ID
//            + " B1.A_BILL_ID        AS A_BILL_ID, "     // ビルID
//            + " DECODE(B1.A_BILL_NM,       NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_NM)      AS A_BILL_NM, "       // ビル名称
//            + " DECODE(B1.A_BILL_KNM,      NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_KNM)     AS A_BILL_KNM, "      // ビル名称（仮）
//            + " B1.A_BLRANK_CD      AS A_BLRANK_CD, "   // ビルランクCD
//            + " DECODE(B1.A_BLRANK_CD,     NULL, '" + STR_NULL + "', DECODE(B2.A_CODE_PROP,    NULL, '"
//            +   STR_NO_DATA + "', B2.A_CODE_PROP_NM)) AS A_RANK  "          // ビルランク名称
//            + " FROM "                                  //
//            + " E_KIKIBILL       B1, "                  // ビル
//            + " E_MULTIPURP_CODE B2  "                  // 汎用マスタ
//            + " WHERE B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "' "
//            + " AND   TO_NUMBER(B2.A_CODE_PROP)     = B1.A_BLRANK_CD ) E, "
//
//            + " (SELECT "                               //
//            + " F1.A_KSOUCHI_RID     AS A_KSOUCHI_RID," // 監視装置履歴ＩＤ
//            + " F1.A_SOTI_ID         AS A_SOTI_ID,"     // 装置ID
//            + " DECODE(F1.A_SOT_NM1,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM1)      AS A_SOT_NM1,"        // 装置名称(共有)
//            + " DECODE(F1.A_SOT_NM2,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM2)      AS A_SOT_NM2,"        // 装置名称(個別)
//            + " F1.A_GOKI            AS A_GOKI,"        // 号器
//            + " F1.A_UNIT_SYU_MDT    AS A_UNIT_SYU_MDT,"// ユニット数取得日時
//            + " F1.A_SOTIGN_CD       AS A_SOTIGN_CD,"   // 装置群ＣＤ
//            + " F1.A_SOTISBT_CD      AS A_SOTISBT_CD,"  // 装置種別群ＣＤ
//            + " DECODE(F1.A_SOTIGN_CD,     NULL, '" + STR_NULL + "', DECODE(F2.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F2.A_SOTIGN_NM))    AS A_SOTIGN_NM,"      // 装置群名称
//            + " DECODE(F1.A_SOTISBT_CD,    NULL, '" + STR_NULL + "', DECODE(F3.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F3.A_SOTISBT_NM))   AS A_SOTISBT_NM "     // 装置種別群名称
//            + " FROM "                                  //
//            + " E_SOTI          F1, "                   // 監視装置
//            + " E_SOTIGN        F2, "                   // 装置群
//            + " E_SOTISBT       F3  "                   // 装置種別群
//            + " WHERE F2.A_SOTIGN_CD(+)  = F1.A_SOTIGN_CD "
//            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD) F,  "
            // CWK2-0221SI3 修正終了

            //CWK2-0144SP 修正開始
            //// CWK2-0221SI3 修正行
            ////  + "(SELECT TO_NUMBER(A_CODE_PROP) As A_RENRAKU_KEKA, "
            //+ " (SELECT " + MULTIPURP_CODE_SERCH_HINT
            //+ " TO_NUMBER(A_CODE_PROP) As A_RENRAKU_KEKA, "                  // 連絡結果
            //// CWK2-0221SI3 修正開始
            ////  + " DECODE(A_CODE_PROP_NM,     NULL, DECODE(A_CODE_PROP,        NULL, '" + STR_NULL + "', '"
            ////  +   STR_NULL + "'), A_CODE_PROP_NM)    As A_RENRAKU_KEKA_NM "
            //+ " DECODE(A_CODE_PROP_NM, NULL, '" + STR_NULL + "', A_CODE_PROP_NM) As A_RENRAKU_KEKA_NM "
            //// CWK2-0221SI3 修正終了
            //+ " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.CONTACT_RESULT + "') O, "
            + " E_MULTIPURP_CODE O,"
            //CWK2-0144SP 修正終了

            //CWK2-0144SP 修正開始
            //// CWK2-0221SI3 修正行
            ////  + " (SELECT TO_NUMBER(A_CODE_PROP) As A_RENRAKUS_CD, "
            //+ " (SELECT " + MULTIPURP_CODE_SERCH_HINT
            //+ " TO_NUMBER(A_CODE_PROP) As A_RENRAKUS_CD, "                  // 連絡数
            //// CWK2-0221SI3 修正開始
            ////  + " DECODE(A_CODE_PROP_NM,     NULL, DECODE(A_CODE_PROP,        NULL, '" + STR_NULL + "', '"
            ////  +   STR_NULL + "'), A_CODE_PROP_NM)    As A_RENRAKUS_NM "
            //+ " DECODE(A_CODE_PROP_NM, NULL, '" + STR_NULL + "', A_CODE_PROP_NM) As A_RENRAKUS_NM "
            //// CWK2-0221SI3 修正終了
            //+ " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.SEND_MEANS + "') Q, "
            + " E_MULTIPURP_CODE Q,"
            //CWK2-0144SP 修正終了

            //CWK2-0144SP 修正開始
            //// CWK2-0221SI3 修正行
            ////  + " (SELECT TO_NUMBER(A_CODE_PROP) As A_HE_HU_FLG, "
            //+ " (SELECT " + MULTIPURP_CODE_SERCH_HINT
            //+ " TO_NUMBER(A_CODE_PROP) As A_HE_HU_FLG, "                    // 発生復旧フラグ
            //// CWK2-0221SI3 修正開始
            ////  + " DECODE(A_CODE_PROP_NM,     NULL, DECODE(A_CODE_PROP,        NULL, '" + STR_NULL + "', '"
            ////  +   STR_NULL + "'), A_CODE_PROP_NM)    As A_HE_HU_KBN "
            //+ " DECODE(A_CODE_PROP_NM, NULL, '" + STR_NULL + "', A_CODE_PROP_NM) As A_HE_HU_KBN "
            //// CWK2-0221SI3 修正終了
            //+ " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.GEN_REST_KBN + "') S "
            + " E_MULTIPURP_CODE S"
            //CWK2-0144SP 修正終了

            + " WHERE B.A_SITEN_RID(+)    = A.A_SITEN_RID "         // エリア履歴ID
            // CWK2-0221SI3 修正開始
            + " AND   B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "'"
            + " AND   TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD  "
            // CWK2-0221SI3 修正終了
            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "         // 県域履歴ID
            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "            // サービスセンタ履歴ID
            // CWK2-0221SI3 修正開始
//            + " AND   E.A_BILL_RID(+)     = A.A_BILL_RID "          // ビルID履歴ID
//            + " AND   F.A_KSOUCHI_RID(+)  = A.A_KSOUCHI_RID "       // 装置履歴ID
//            + " AND   F.A_SOTI_ID(+)      = A.A_SOTI_ID "           // 監視装置ID
            + " AND   B1.A_BILL_RID(+)      = A.A_BILL_RID "        // ビルID履歴ID
            + " AND   F1.A_KSOUCHI_RID(+)   = A.A_KSOUCHI_RID "     // 装置履歴ID
            + " AND   F2.A_SOTIGN_CD(+)     = F1.A_SOTIGN_CD "      // 監視装置ID
            + " AND   F3.A_SOTISBT_CD(+)    = F1.A_SOTISBT_CD "     // 監視装置ID
            + " AND   F1.A_SOTI_ID(+)       = A.A_SOTI_ID "         // 監視装置ID
            // CWK2-0221SI3 修正終了
            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID "    // ビル資産管理会社履歴ID
            + " AND   J.A_TAIOU_ID(+)     = A.A_TAIOU_ID "          // 対応基本ＩＤ
            + " AND   K.A_TAIOU_KBN(+)    = A.A_TAIOU_KBN "         // 情報区分ＣＤ
            //CWK2-0144SP 修正開始
            //+ " AND   O.A_RENRAKU_KEKA(+) = A.A_RENRAKU_KEKA "      // 連絡結果
            //+ " AND   Q.A_RENRAKUS_CD(+)  = A.A_RENRAKUS_CD "       // 連絡手段ＣＤ
            //+ " AND   R.A_REN_HAISN_S_ID(+) = A.A_REN_HAISN_S_ID "  // 連絡・情報配信履歴ＩＤ
            //+ " AND   S.A_HE_HU_FLG(+)    = A.A_HE_HU_FLG ";        // 発生・復旧フラグ
            + " AND TO_NUMBER(O.A_CODE_PROP(+)) = A.A_RENRAKU_KEKA" // 連絡結果
            + " AND O.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.CONTACT_RESULT + "'"
            + " AND TO_NUMBER(Q.A_CODE_PROP(+)) = A.A_RENRAKUS_CD"  // 連絡手段ＣＤ
            + " AND Q.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.SEND_MEANS + "'"
            + " AND R.A_REN_HAISN_S_ID(+) = A.A_REN_HAISN_S_ID"     // 連絡・情報配信履歴ＩＤ
            + " AND TO_NUMBER(S.A_CODE_PROP(+)) = A.A_HE_HU_FLG"    // 発生・復旧フラグ
            + " AND S.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.GEN_REST_KBN + "'";
            //CWK2-0144SP 修正終了

    /**
     * 対応基本＋対応履歴数取得用SELECT句のSQL文です。
     */
    private static final String SELECT_BASIC_SUPPORT_HIST_COUNT_SQL = "SELECT " + BASIC_SUPPORT_HIST_COUNT_HINT
            + " COUNT(A.A_TAIOU_RID) DATA_COUNT ";

    /**
     * 対応基本＋対応履歴検索用SELECT句のSQL文です。
     */
    private static final String SELECT_BASIC_SUPPORT_HIST_SQL = "SELECT " + BASIC_SUPPORT_HIST_HINT
            + " A.A_TAIOU_MDT       AS A_EVENT_DT,"         // イベント日付
            + " NULL                AS A_KTERM_SBT_NM,"     // 端末種別名称
            + " NULL                AS A_IP_ADDRESS,"       // IPアドレス
            // CWK2-0127PT2 修正開始
//            + " NULL                AS A_KAISYA_NM, "       // ユーザ所属会社
//            + " NULL                AS A_BUSYO_NM,"         // ユーザ所属部署
//            + " NULL                AS A_TANTOSYA_NM,"      // ユーザ名称
            + " A.A_JISYA           AS A_KAISYA_NM, "       // ユーザ所属会社
            + " A.A_JIBMN           AS A_BUSYO_NM,"         // ユーザ所属部署
            + " A.A_TAIOU_NM        AS A_TANTOSYA_NM,"      // ユーザ名称
            // CWK2-0127PT2 修正終了
            // CWK2-0040SI4 修正行
            + " J.A_KEIHO_ID        AS A_KEIHO_ID, "        // 警報ＩＤ

            // CWK2-0180SI3 修正開始
//            + " DECODE(A.A_SITEN_CD,       NULL, '" + STR_NULL + "', DECODE(B.A_SITEN_RID,     NULL, '"
//            +   STR_NO_DATA + "', B.A_SITEN_NM))    AS A_SITEN_NM,"            // エリア名称
            + " DECODE(A.A_SITEN_RID, NULL, '" + STR_NULL + "',"
            + " DECODE(B.A_SITEN_RID, NULL, '" + STR_NO_DATA + "', B.A_SITEN_NM)) AS A_SITEN_NM," // エリア名称
            // CWK2-0180SI3 修正終了
            + " A.A_SITEN_CD        AS A_SITEN_CD,"         // エリアCD

            // CWK2-0180SI3 修正開始
//            + " DECODE(A.A_EIGYO_CD,       NULL, '" + STR_NULL + "', DECODE(C.A_EIGYO_RID,     NULL, '"
//            +   STR_NO_DATA + "', C.A_EIGYO_NM))    AS A_EIGYO_NM,"            // 県域名称
            + " DECODE(A.A_EIGYO_RID, NULL, '" + STR_NULL + "',"
            + " DECODE(C.A_EIGYO_RID, NULL, '" + STR_NO_DATA + "', C.A_EIGYO_NM)) AS A_EIGYO_NM,"
            // CWK2-0180SI3 修正終了
            + " A.A_EIGYO_CD        AS A_EIGYO_CD,"         // 県域CD

            // CWK2-0180SI3 修正開始
//            + " DECODE(A.A_SC_CD,          NULL, '" + STR_NULL + "', DECODE(D.A_SC_RID,        NULL, '"
//            +   STR_NO_DATA + "', D.A_SC_NM))       AS A_SC_NM,"               // サービスセンタ名称
            + " DECODE(A.A_SC_RID, NULL, '" + STR_NULL + "',"
            + " DECODE(D.A_SC_RID, NULL, '" + STR_NO_DATA + "', D.A_SC_NM)) AS A_SC_NM,"
            // CWK2-0180SI3 修正終了
            + " A.A_SC_CD           AS A_SC_CD,"            // サービスセンタCD

            + " A.A_BILL_ID         AS A_BILL_ID,"          // ビルID
            // CWK2-0180SI3 修正開始
//            + " DECODE(A.A_BILL_TA_NM,     NULL, DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_BILL_TA_NM)    AS A_BILL_TA_NM,"        // ビル名称（混在）
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_NM))     AS A_BILL_NM,"             // ビル名称
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_KNM))    AS A_BILL_KNM,"            // ビル読み仮名
//            + " E.A_RANK            AS A_BLRANK_NM,"        // ビルランク
//            + " E.A_BLRANK_CD       AS A_BLRANK_CD,"        // ビルランクCD
            + " DECODE(A.A_BILL_TA_NM, NULL, '" + STR_NULL + "', A.A_BILL_TA_NM) AS A_BILL_TA_NM," // ビル名称（混在）
            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "',"
            + " DECODE(B1.A_BILL_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(B1.A_BILL_NM, NULL, '" + STR_NULL + "', B1.A_BILL_NM))) AS A_BILL_NM," // ビル名称
            + " DECODE(A.A_BILL_RID, NULL, '" + STR_NULL + "',"
            + " DECODE(B1.A_BILL_RID, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(B1.A_BILL_KNM, NULL, '" + STR_NULL + "', B1.A_BILL_KNM) )) AS A_BILL_KNM," // ビル読み仮名
            + " B2.A_CODE_PROP_NM AS A_BLRANK_NM," // ビルランク
            + " B1.A_BLRANK_CD       AS A_BLRANK_CD,"        // ビルランクCD
            // CWK2-0180SI3 修正終了

            // CWK2-0180SI3 修正開始
//            + " DECODE(A.A_FLOOR_TA_NM,    NULL, DECODE(A.A_FLOOR_CD,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_FLOOR_TA_NM)  AS A_FLOOR_NM,"           // 設置フロア名称（混在）
            + " DECODE(A.A_FLOOR_TA_NM, NULL, '" + STR_NULL + "', A.A_FLOOR_TA_NM) AS A_FLOOR_NM," // 設置フロア名称（混在）
            // CWK2-0180SI3 修正終了
            + " A.A_FLOOR_CD        AS A_FLOOR_CD,"         // フロアCD

            // CWK2-0180SI3 修正開始
//            + " DECODE(A.A_SISNKAI_TA_NM,     NULL, DECODE(A.A_SISNKAI_SOTA_CD,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_SISNKAI_TA_NM)    AS A_SISNKAI_NM_SET,"     // 資産管理会社名称（混在）
            + " DECODE(A.A_SISNKAI_TA_NM, NULL, '" + STR_NULL + "', A.A_SISNKAI_TA_NM) AS A_SISNKAI_NM_SET,"
            // CWK2-0180SI3 修正終了

            + " A.A_SOTI_ID         AS A_SOTI_ID,"          // 装置ID
            // CWK2-0180SI3 修正開始
//            + " DECODE(A.A_TAIOU_SOT_NM,   NULL, DECODE(A.A_SOTI_ID,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_TAIOU_SOT_NM) AS A_TAIOU_SOT_NM,"       // 装置名称(共有)
//            + " DECODE(A.A_SOT_NM2,        NULL, DECODE(A.A_SOTI_ID,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_SOT_NM2)      AS A_SOT_NM2,"            // 装置名称(個別)
            + " DECODE(A.A_TAIOU_SOT_NM, NULL, '" + STR_NULL + "', A.A_TAIOU_SOT_NM) AS A_TAIOU_SOT_NM," // 装置名称(共有)
            + " DECODE(A.A_SOT_NM2, NULL, '" + STR_NULL + "', A.A_SOT_NM2) AS A_SOT_NM2," // 装置名称(個別)
            // CWK2-0180SI3 修正終了
            + " A.A_GOKI            AS A_GOKI,"             // 号器
            // CWK2-0180SI3 修正開始
//            + " F.A_SOTIGN_CD       AS A_SOTIGN_CD,"        // 装置群ＣＤ
//            + " F.A_SOTISBT_CD      AS A_SOTISBT_CD,"       // 装置種別群ＣＤ
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NULL + "', F.A_SOTIGN_NM))   AS A_SOTIGN_NM,"           // 装置群名称
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NULL + "', F.A_SOTISBT_NM))  AS A_SOTISBT_NM, "         // 装置種別群名称
            + " F1.A_SOTIGN_CD       AS A_SOTIGN_CD,"        // 装置群ＣＤ
            + " F1.A_SOTISBT_CD      AS A_SOTISBT_CD,"       // 装置種別群ＣＤ

            // CWK2-0040SI4 修正開始
//            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "',"
//            + " DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "',"
//            + " DECODE(F1.A_SOTIGN_CD, NULL, '" + STR_NULL + "',"
//            + " DECODE(F2.A_SOTIGN_CD, NULL, '" + STR_NO_DATA + "',"
//            + " DECODE(F2.A_SOTIGN_NM,NULL,'" + STR_NULL + "',F2.A_SOTIGN_NM))))) AS A_SOTIGN_NM," // 装置群名称
//
//            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "',"
//            + " DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NO_DATA + "',"
//            + " DECODE(F1.A_SOTISBT_CD, NULL, '" + STR_NULL + "',"
//            + " DECODE(F3.A_SOTISBT_CD, NULL, '" + STR_NO_DATA + "',"
//            + " DECODE(A_SOTISBT_NM, NULL, '" + STR_NULL + "',F3.A_SOTISBT_NM))))) AS A_SOTISBT_NM," // 装置種別群名称
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "',"
            + " DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NULL + "',"
            + " DECODE(F1.A_SOTIGN_CD, NULL, '" + STR_NULL + "',"
            + " DECODE(F2.A_SOTIGN_CD, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(F2.A_SOTIGN_NM,NULL,'" + STR_NULL + "',F2.A_SOTIGN_NM))))) AS A_SOTIGN_NM," // 装置群名称

            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "',"
            + " DECODE(F1.A_KSOUCHI_RID, NULL, '" + STR_NULL + "',"
            + " DECODE(F1.A_SOTISBT_CD, NULL, '" + STR_NULL + "',"
            + " DECODE(F3.A_SOTISBT_CD, NULL, '" + STR_NO_DATA + "',"
            + " DECODE(A_SOTISBT_NM, NULL, '" + STR_NULL + "',F3.A_SOTISBT_NM))))) AS A_SOTISBT_NM," // 装置種別群名称
            // CWK2-0040SI4 修正終了

            // CWK2-0180SI3 修正終了
            + " A.A_UNIT_SU         AS A_UNIT_SU,"          // ユニット数
            // CWK2-0180SI3 修正開始
//            + " F.A_UNIT_SYU_MDT   AS A_UNIT_SYU_MDT,"      // ユニット数取得日時
//            + " DECODE(A.A_SISNJGSH_NM,     NULL, DECODE(A.A_SISNJGSH_CD,        NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_SISNJGSH_NM)    AS A_SISNJGSH_NM,"          // 資産管理事業所名称
            + " F1.A_UNIT_SYU_MDT   AS A_UNIT_SYU_MDT," // ユニット数取得日時
            + " DECODE(A.A_SISNJGSH_NM, NULL, '" + STR_NULL + "', A.A_SISNJGSH_NM) AS A_SISNJGSH_NM," // 資産管理事業所名称
            // CWK2-0180SI3 修正終了
            + " A.A_SISNJGSH_CD     AS A_SISNJGSH_CD,"      // 資産管理事業所CD

            + " DECODE(A.A_SISNKAI_BK_RID, NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID,   NULL, '"
            +   STR_NO_DATA + "', I.A_SISNKAI_NM))  AS A_SISNKAI_NM_BIL,"      // ビル資産管理会社
            + " I.A_SISNKAI_CD      AS A_SISNKAI_BI_CD,"    // ビル資産管理会社CD

            // CWK2-0180SI3 修正開始
//          + " DECODE(A.A_SISNKAI_TA_NM,     NULL, DECODE(A.A_SISNKAI_SOTA_CD,        NULL, '" + STR_NULL + "', '"
//          +   STR_NULL + "'), A.A_SISNKAI_TA_NM)    AS A_SISNKAI_TA_NM,"     // 資産管理会社名称（混在）
//
//          + " DECODE(A.A_KEIHOU_TA_NM,      NULL, DECODE(A.A_KEIHOU_CD,      NULL, '" + STR_NULL + "', '"
//          +   STR_NULL + "'), A.A_KEIHOU_TA_NM) AS A_KEIHOU_NM,"          // 警報内容名称（混在）
            + " DECODE(A.A_SISNKAI_TA_NM, NULL, '" + STR_NULL + "',"
            + " A.A_SISNKAI_TA_NM) AS A_SISNKAI_TA_NM," // 資産管理会社名称（混在）
            + " DECODE(A.A_KEIHOU_TA_NM, NULL, '" + STR_NULL + "',"
            + " A.A_KEIHOU_TA_NM) AS A_KEIHOU_NM," // 警報内容名称（混在）
            // CWK2-0180SI3 修正終了
            + " A.A_KEIHOU_CD       AS A_KEIHOU_CD,"        // 警報内容ＣＤ
            // CWK2-0180SI3 修正開始
//            + " DECODE(A.A_KEIHOUSBT_NM,   NULL, DECODE(A.A_KEIHOUSBT_CD,      NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_KEIHOUSBT_NM) AS A_KEIHOUSBT_NM,"       // 警報種別名称
            + " DECODE(A.A_KEIHOUSBT_NM, NULL, '" + STR_NULL + "', A.A_KEIHOUSBT_NM) AS A_KEIHOUSBT_NM," // 警報種別名称
            // CWK2-0180SI3 修正終了
            + " A.A_KEIHOUSBT_CD    AS A_KEIHOUSBT_CD,"     // 警報種別ＣＤ
            + " A.A_KEIHODT_SBT     AS A_KEIHODT_SBT,"      // 警報日時種別

            + " A.A_KEIHO_SIBT_CD   AS A_KEIHO_SIBT_CD,"    // 警報識別ＣＤ
            + " A.A_KEIHO_SIST_CD   AS A_KEIHO_SIST_CD,"    // 警報識別詳細ＣＤ
            + " A.A_HE_HU_FLG       AS A_HE_HU_FLG,"        // 発生・復旧フラグ

            // CWK2-0180SI3 修正開始
//            + " DECODE(A.A_TAIOUBUNRUI_NM,  NULL, DECODE(A.A_TAIOUBUNRUI_CD,    NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_TAIOUBUNRUI_NM) AS A_TAIOUBUNRUI_NM,"    // 対応分類名称
            + " DECODE(A.A_TAIOUBUNRUI_NM, NULL, '" + STR_NULL + "',"
            + " A.A_TAIOUBUNRUI_NM) AS A_TAIOUBUNRUI_NM," // 発生・復旧フラグ
            // CWK2-0180SI3 修正終了

            + " A.A_TAIOUBUNRUI_CD  AS A_TAIOUBUNRUI_CD,"   // 対応分類ＣＤ

            + " A.A_TAIOU_RID       AS A_TAIOU_RID,"        // 対応履歴ＩＤ

            + " A.A_TAIOU_ID        AS A_TAIOU_ID,"         // 対応基本ＩＤ
            + " J.A_TAIOU_NO        AS A_TAIOU_NO,"         // 対応番号

            + " A.A_TAIOU_KBN       AS A_TAIOU_KBN,"        // 対応区分ＣＤ
            + " DECODE(A.A_TAIOU_KBN,       NULL, '" + STR_NULL + "', DECODE(K.A_TAIOU_KBN,    NULL, '"
            +   STR_NO_DATA + "', K.A_TAIOU_KBN_NM))   AS A_TAIOU_KBN_NM,"      // 対応区分名称

            + " A.A_AUDI_COMP_NM    AS A_AUDI_COMP_NM,"     // 相手先会社名称
            + " A.A_AUDI_BUMN_NM    AS A_AUDI_BUMN_NM,"     // 相手先部門名称
            + " A.A_AUDI_TAIO_TA_NM AS A_AUDI_TAIO_TA_NM,"  // 相手先対応者名（混在）

            + " A.A_RENRAKU_DOM     AS A_RENRAKU_DOM,"      // 連絡方向
            + " A.A_JISYA           AS A_JISYA,"            // 自社名称
            + " A.A_JIBMN           AS A_JIBMN,"            // 自部門名称
            + " A.A_TAIOU_NM        AS A_TAIOU_NM,"         // 対応者名称
            + " A.A_TAIOU_NAIYO     AS A_TAIOU_NAIYO,"      // 対応内容

            + " A.A_RENRAKU_KEKA    AS A_RENRAKU_KEKA, "    // 連絡結果
            //CWK2-0144SP 修正開始
            //+ " DECODE(A.A_RENRAKU_KEKA,    NULL, '" + STR_NULL + "', DECODE(O.A_RENRAKU_KEKA,   NULL, '"
            //+   STR_NO_DATA + "', O.A_RENRAKU_KEKA_NM)) AS A_RENRAKU_KEKA_NM, "  // 連絡結果名称
            + " DECODE(A.A_RENRAKU_KEKA, NULL, '" + STR_NULL + "', DECODE(O.A_CODE_PROP, NULL, '"
            +   STR_NO_DATA + "', O.A_CODE_PROP_NM)) AS A_RENRAKU_KEKA_NM,"   // 連絡結果名称
            //CWK2-0144SP 修正終了

            + " A.A_NG_YOUIN        AS A_NG_YOUIN, "        // ＮＧ要因
            + " A.A_RENRAKUS_CD     AS A_RENRAKUS_CD, "     // 連絡手段ＣＤ
            //CWK2-0144SP 修正開始
            //+ " DECODE(A.A_RENRAKUS_CD,     NULL, '" + STR_NULL + "', DECODE(Q.A_RENRAKUS_CD,     NULL, '"
            //+   STR_NO_DATA + "', Q.A_RENRAKUS_NM))     AS A_RENRAKUS_NM, "      // 連絡手段名称
            + " DECODE(A.A_RENRAKUS_CD, NULL, '" + STR_NULL + "', DECODE(Q.A_CODE_PROP, NULL, '"
            +   STR_NO_DATA + "', Q.A_CODE_PROP_NM)) AS A_RENRAKUS_NM,"   // 連絡手段名称
            //CWK2-0144SP 修正終了

            + " A.A_HE_HU_FLG     AS A_HE_HU_FLG, "         // 発生・復旧フラグ
            //CWK2-0144SP 修正開始
            //+ " DECODE(A.A_HE_HU_FLG,     NULL, '" + STR_NULL + "', DECODE(S.A_HE_HU_FLG,     NULL, '"
            //+   STR_NO_DATA + "', S.A_HE_HU_KBN))     AS A_HE_HU_KBN, "          // 発生・復旧区分
            + " DECODE(A.A_HE_HU_FLG, NULL, '" + STR_NULL + "', DECODE(S.A_CODE_PROP, NULL, '"
            +   STR_NO_DATA + "', S.A_CODE_PROP_NM)) AS A_HE_HU_KBN,"     // 発生・復旧区分
            //CWK2-0144SP 修正終了

            + " A.A_TIDENMSK_FLG    AS A_TIDENMSK_FLG,"     // 停電マスクフラグ
            + " A.A_TIDENMSKC_FLG   AS A_TIDENMSKC_FLG,"    // 停電マスク中フラグ
            + " A.A_KEIHO_MSK_FLG   AS A_KEIHO_MSK_FLG,"    // 警報マスクフラグ
            + " A.A_KEIHO_MSKC_FLG  AS A_KEIHO_MSKC_FLG,"   // 警報マスク中フラグ

            + " A.A_BKEI_FLG        AS A_BKEI_FLG,"         // Ｂ系マスク中フラグ
            + " A.A_SINSETU_FLG     AS A_SINSETU_FLG,"      // 新設中試験モードフラグ
            + " A.A_RESIKEN_FLG     AS A_RESIKEN_FLG,"      // ＲＥ試験中フラグ

            + " A.A_SIKEN_FLG       AS A_SIKEN_FLG,"        // 装置試験中フラグ
            + " A.A_ENSIKEN_FLG     AS A_ENSIKEN_FLG,"      // 遠隔試験中フラグ
            + " A.A_TUSHINC_FLG     AS A_TUSHINC_FLG,"      // 通信異常マスク中フラグ

            + " A.A_HOUDEN_FLG      AS A_HOUDEN_FLG,"       // 放電マスク中フラグ
            + " A.A_SHINDAN_G       AS A_SHINDAN_G,"        // 診断グループ識別
            + " A.A_KEISOKU_GID     AS A_KEISOKU_GID,"      // 警報計測値グループＩＤ

            + " A.A_REN_HAISN_S_ID  AS A_REN_HAISN_S_ID,"   // 連絡・情報配信履歴ＩＤ
            + " R.A_AUDI_JRYO_DT    AS A_AUDI_JRYO_DT, "    // メール受領確認日時
            + " A.A_AUDI_TEL        AS A_AUDI_TEL, "        // 相手先連絡番号
            + " A.A_SITEN_RID       AS A_SITEN_RID, "       // ブロック支店履歴ＩＤ
            + " A.A_EIGYO_RID       AS A_EIGYO_RID, "       // 県域支店履歴ＩＤ
            + " A.A_SC_RID          AS A_SC_RID, "          // サービスセンタ履歴ＩＤ
            + " A.A_BILL_RID        AS A_BILL_RID, "        // ビル履歴ＩＤ
            + " A.A_KSOUCHI_RID     AS A_KSOUCHI_RID, "     // 監視装置履歴ＩＤ
            + " A.A_SISNKAI_BK_RID  AS A_SISNKAI_BK_RID, "  // 資産管理会社履歴ＩＤ（ビル）
            + " A.A_SISNKAI_SO_RID  AS A_SISNKAI_SO_RID, "  // 資産管理会社履歴ＩＤ（装置）
            + " A.A_SISNJGSH_RID    AS A_SISNJGSH_RID, "    // 資産管理事業所履歴ＩＤ
            + " A.A_KYOYU_FLG       AS A_KYOYU_FLG, "       // 共有フラグ
            + " A.A_SISNKAI_SOTA_CD  AS A_SISNKAI_SO_CD, "  // 資産管理会社ＣＤ（装置・混在）
            + " A.A_TAIOU_SOTISBT_CD AS A_TAIOU_SOTISBT_CD "; // 対応装置種別ＣＤ

    /**
     * 対応基本＋対応履歴カウント用FROM句以降のSQL文です。

     */
    private static final String FROM_BASIC_SUPPORT_HIST_COUNT_SQL = " FROM "
            + " E_TAIOUR A," // 対応履歴
            + " E_TAIOU J,"  // 対応基本２
            + " E_SOTI T"    // 監視装置２
            + " WHERE A.A_TAIOU_ID = J.A_TAIOU_ID" // 対応基本ＩＤ
            + " AND T.A_SOTI_ID(+) = J.A_SOTI_ID"  // 監視装置ＩＤ
            + " AND T.A_KSOUCHI_RID(+) = J.A_KSOUCHI_RID"; // 監視装置履歴ＩＤ

    /**
     * 対応基本＋対応履歴検索用FROM句以降のSQL文です。
     */
    private static final String FROM_BASIC_SUPPORT_HIST_SQL = " FROM "
            + " E_TAIOUR        A, " // 対応履歴
            + " E_SITEN         B, " // エリア
            // CWK2-0180SI3 修正開始
            + " E_KIKIBILL      B1," // ビル
            + " E_MULTIPURP_CODE B2," // 汎用コードマスタ
            // CWK2-0180SI3 修正終了
            + " E_EIGYO         C, " // 県域
            + " E_SC            D, " // サービスセンタ
            // CWK2-0180SI3 修正開始
            + " E_SOTI          F1," // 監視装置
            + " E_SOTIGN        F2," // 装置群
            + " E_SOTISBT       F3," // 装置種別群
            // CWK2-0180SI3 修正終了
            + " E_SISNJGSH      H, " // 資産管理事業所
            + " E_SISNKAI       I, " // 資産管理会社（ビル）
            + " E_TAIOU         J, " // 対応基本
            + " E_TAIO_KBN      K, " // 対応区分
            + " E_REN_HAISN_S   R, " // 連絡・情報配信履歴
            + " E_SOTI          T, " // 監視装置２

            // CWK2-0180SI3 修正開始
//            + " (SELECT "                               //
//            + " B1.A_BILL_RID       AS A_BILL_RID, "    // ビル履歴ID
//            + " B1.A_BILL_ID        AS A_BILL_ID, "     // ビルID
//            + " DECODE(B1.A_BILL_NM,       NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_NM)      AS A_BILL_NM, "       // ビル名称
//            + " DECODE(B1.A_BILL_KNM,      NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_KNM)     AS A_BILL_KNM, "      // ビル名称（仮）
//            + " B1.A_BLRANK_CD      AS A_BLRANK_CD, "   // ビルランクCD
//            + " DECODE(B1.A_BLRANK_CD,     NULL, '" + STR_NULL + "', DECODE(B2.A_CODE_PROP,    NULL, '"
//            +   STR_NO_DATA + "', B2.A_CODE_PROP_NM)) AS A_RANK  "          // ビルランク名称
//            + " FROM "                                  //
//            + " E_KIKIBILL       B1, "                  // ビル
//            + " E_MULTIPURP_CODE B2  "                  // 汎用マスタ
//            + " WHERE B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "' "
//            + " AND   TO_NUMBER(B2.A_CODE_PROP)     = B1.A_BLRANK_CD ) E, "
//
//            + " (SELECT "                               //
//            + " F1.A_KSOUCHI_RID     AS A_KSOUCHI_RID," // 監視装置履歴ＩＤ
//            + " F1.A_SOTI_ID         AS A_SOTI_ID,"     // 装置ID
//            + " DECODE(F1.A_SOT_NM1,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM1)      AS A_SOT_NM1,"        // 装置名称(共有)
//            + " DECODE(F1.A_SOT_NM2,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM2)      AS A_SOT_NM2,"        // 装置名称(個別)
//            + " F1.A_GOKI            AS A_GOKI,"        // 号器
//            + " F1.A_UNIT_SYU_MDT    AS A_UNIT_SYU_MDT,"// ユニット数取得日時
//            + " F1.A_SOTIGN_CD       AS A_SOTIGN_CD,"   // 装置群ＣＤ
//            + " F1.A_SOTISBT_CD      AS A_SOTISBT_CD,"  // 装置種別群ＣＤ
//            + " DECODE(F1.A_SOTIGN_CD,     NULL, '" + STR_NULL + "', DECODE(F2.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F2.A_SOTIGN_NM))    AS A_SOTIGN_NM,"      // 装置群名称
//            + " DECODE(F1.A_SOTISBT_CD,    NULL, '" + STR_NULL + "', DECODE(F3.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F3.A_SOTISBT_NM))   AS A_SOTISBT_NM "     // 装置種別群名称
//            + " FROM "                                  //
//            + " E_SOTI          F1, "                   // 監視装置
//            + " E_SOTIGN        F2, "                   // 装置群
//            + " E_SOTISBT       F3  "                   // 装置種別群
//            + " WHERE F2.A_SOTIGN_CD(+)  = F1.A_SOTIGN_CD "
//            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD) F,  "
            // CWK2-0180SI3 修正終了

            //CWK2-0144SP 修正開始
            //// CWK2-0180SI3 修正開始
            ////  + "(SELECT TO_NUMBER(A_CODE_PROP) As A_RENRAKU_KEKA, "
            ////  + " DECODE(A_CODE_PROP_NM,     NULL, DECODE(A_CODE_PROP,        NULL, '" + STR_NULL + "', '"
            ////  +   STR_NULL + "'), A_CODE_PROP_NM)    As A_RENRAKU_KEKA_NM "
            ////  + " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.CONTACT_RESULT + "') O, "
            //+ " (SELECT　/*+ INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_P) */"
            //+ " TO_NUMBER(A_CODE_PROP) As A_RENRAKU_KEKA,"
            //+ " DECODE(A_CODE_PROP_NM, NULL, '" + STR_NULL + "', A_CODE_PROP_NM) As A_RENRAKU_KEKA_NM"
            //+ " FROM E_MULTIPURP_CODE"
            //+ " WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.CONTACT_RESULT + "') O,"
            //// CWK2-0180SI3 修正終了
            + " E_MULTIPURP_CODE O,"
            //CWK2-0144SP 修正終了

            //CWK2-0144SP 修正開始
            //// CWK2-0180SI3 修正開始
            ////  + " (SELECT TO_NUMBER(A_CODE_PROP) As A_RENRAKUS_CD, "
            ////  + " DECODE(A_CODE_PROP_NM,     NULL, DECODE(A_CODE_PROP,        NULL, '" + STR_NULL + "', '"
            ////  +   STR_NULL + "'), A_CODE_PROP_NM)    As A_RENRAKUS_NM "
            ////  + " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.SEND_MEANS + "') Q, "
            //+ " (SELECT　/*+ INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_P) */"
            //+ " TO_NUMBER(A_CODE_PROP) As A_RENRAKUS_CD,"
            //+ " DECODE(A_CODE_PROP_NM, NULL, '" + STR_NULL + "', A_CODE_PROP_NM) As A_RENRAKUS_NM"
            //+ " FROM E_MULTIPURP_CODE"
            //+ " WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.SEND_MEANS + "') Q,"
            //// CWK2-0180SI3 修正終了
            + " E_MULTIPURP_CODE Q,"
            //CWK2-0144SP 修正終了

            //CWK2-0144SP 修正開始
            //// CWK2-0180SI3 修正開始
            ////  + " (SELECT TO_NUMBER(A_CODE_PROP) As A_HE_HU_FLG, "
            ////  + " DECODE(A_CODE_PROP_NM,     NULL, DECODE(A_CODE_PROP,        NULL, '" + STR_NULL + "', '"
            ////  +   STR_NULL + "'), A_CODE_PROP_NM)    As A_HE_HU_KBN "
            //+ " (SELECT /*+ INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_P) */ TO_NUMBER(A_CODE_PROP) AS A_HE_HU_FLG,"
            //+ "  DECODE(A_CODE_PROP_NM, NULL, '" + STR_NULL + "', A_CODE_PROP_NM) As A_HE_HU_KBN"
            //// CWK2-0180SI3 修正終了
            //+ " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.GEN_REST_KBN + "') S "
            + " E_MULTIPURP_CODE S"
            //CWK2-0144SP 修正終了

            + " WHERE B.A_SITEN_RID(+)    = A.A_SITEN_RID "         // エリア履歴ID
            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "         // 県域履歴ID
            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "            // サービスセンタ履歴ID
            // CWK2-0180SI3 修正開始
//            + " AND   E.A_BILL_RID(+)     = A.A_BILL_RID "          // ビルID履歴ID
//            + " AND   F.A_KSOUCHI_RID(+)  = A.A_KSOUCHI_RID "       // 装置履歴ID
//            + " AND   F.A_SOTI_ID(+)      = A.A_SOTI_ID "           // 監視装置ID
            + " AND B1.A_BILL_RID(+) = A.A_BILL_RID"                // ビルID履歴ID
            + " AND B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "'"
            + " AND TO_NUMBER(B2.A_CODE_PROP(+)) = B1.A_BLRANK_CD"
            + " AND F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID"          // 装置履歴ID
            + " AND F1.A_SOTI_ID(+) = A.A_SOTI_ID"                  // 監視装置ID
            + " AND F2.A_SOTIGN_CD(+) = F1.A_SOTIGN_CD"
            + " AND F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD"
            // CWK2-0180SI3 修正終了
            + " AND   H.A_SISNJGSH_RID(+) = A.A_SISNJGSH_RID "      // 資産管理事業所履歴ID
            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID "    // ビル資産管理会社履歴ID
            + " AND   J.A_TAIOU_ID     = A.A_TAIOU_ID "          // 対応基本ＩＤ
            + " AND   K.A_TAIOU_KBN(+)    = A.A_TAIOU_KBN "         // 情報区分ＣＤ
            //CWK2-0144SP 修正開始
            //+ " AND   O.A_RENRAKU_KEKA(+) = A.A_RENRAKU_KEKA "      // 連絡結果
            //+ " AND   Q.A_RENRAKUS_CD(+)  = A.A_RENRAKUS_CD "       // 連絡手段ＣＤ
            //+ " AND   R.A_REN_HAISN_S_ID(+) = A.A_REN_HAISN_S_ID "  // 連絡・情報配信履歴ＩＤ
            //+ " AND   S.A_HE_HU_FLG(+)    = A.A_HE_HU_FLG "         // 発生・復旧フラグ
            + " AND TO_NUMBER(O.A_CODE_PROP(+)) = A.A_RENRAKU_KEKA" // 連絡結果
            + " AND O.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.CONTACT_RESULT + "'"
            + " AND TO_NUMBER(Q.A_CODE_PROP(+)) = A.A_RENRAKUS_CD"  // 連絡手段ＣＤ
            + " AND Q.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.SEND_MEANS + "'"
            + " AND R.A_REN_HAISN_S_ID(+) = A.A_REN_HAISN_S_ID"     // 連絡・情報配信履歴ＩＤ
            + " AND TO_NUMBER(S.A_CODE_PROP(+)) = A.A_HE_HU_FLG"    // 発生・復旧フラグ
            + " AND S.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.GEN_REST_KBN + "'"
            //CWK2-0144SP 修正終了
            + " AND   T.A_SOTI_ID(+)      = J.A_SOTI_ID"            // 監視装置ＩＤ
            + " AND   T.A_KSOUCHI_RID(+)  = J.A_KSOUCHI_RID";       // 監視装置履歴ＩＤ

    /**
     * 警報計測値履歴検索用のSQL文です。
     */
    //CWK2-0040SI4 修正開始
//    private static final String SELECT_ALARM_KEISOKUR_IN_SQL = "SELECT " + HINT
//            + " A.A_KEISOKU_RID         AS A_KEISOKU_RID,"      // 警報計測値履歴ＩＤ
//            + " A.A_KEISOKU_GID         AS A_KEISOKU_GID,"      // 警報計測値グループＩＤ
//            + " A.A_KEISOKU_CD          AS A_KEISOKU_CD,"       // 計測内容ＣＤ
//            + " DECODE(A.A_KEISOKU_NM,     NULL, DECODE(A.A_KEISOKU_CD,     NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_KEISOKU_NM)     AS A_KEISOKU_NM,"        // 計測内容名称
//            + " A.A_KEISOKU             AS A_KEISOKU,"          // 計測値
//            + " DECODE(A.A_KEISOKUTANI_NM, NULL, DECODE(A.A_KEISOKU_CD,     NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_KEISOKUTANI_NM) AS A_KEISOKUTANI_NM,"    // 計測単位名称
//            + " A.A_KEISOKUTANI_CD      AS A_KEISOKUTANI_CD,"   // 計測単位ＣＤ
//            + " A.A_KYOKUSEI            AS A_KYOKUSEI,"         // 極性
//            + " A.A_SETTEISBT_CD        AS A_SETTEISBT_CD,"     // 設定値識別ＣＤ
//            + " DECODE(A.A_SETTEISBT_CD,   NULL, '" + STR_NULL + "', DECODE(B.A_SETTEISBT_CD,   NULL, '"
//            +   STR_NO_DATA + "', B.A_SETTEISBT_NM))   AS A_SETTEISBT_NM,"      // 設定値識別名称
//            + " A.A_KEISOKU_ERR_CD      AS A_KEISOKU_ERR_CD,"   // 計測値エラーコード
//            + " A.A_SIKI_VALUE          AS A_SIKI_VALUE "       // しきい値設定値
//            + " FROM "                  //
//            + " E_KIKEISOKUR    A, "    // 警報計測値履歴
//            + " E_SETTEI_SBT    B "     // 設定値識別
//            + " WHERE A.A_SETTEISBT_CD  =  B.A_SETTEISBT_CD(+) "    // 設定値識別ＣＤ
//            + " AND   A.A_KEISOKU_GID   IN ";                       // 警報計測値グループＩＤ
    //CWK2-0040SI4 修正終了

    /**
     * 時間しきい値履歴検索用のSQL文です。
     */
    //CWK2-0040SI4 修正開始
//    private static final String SELECT_TIME_KEISOKUR_IN_SQL = "SELECT " + HINT
//            + " A.A_KEIHO_ID        AS A_KEIHO_ID,"         // 警報ＩＤ
//            + " A.A_SETTEISBT_CD1   AS A_SETTEISBT_CD1,"    // 設定値識別ＣＤ１
//            + " DECODE(A.A_SETTEISBT_CD1,  NULL, '" + STR_NULL + "', DECODE(B.A_SETTEISBT_CD,   NULL, '"
//            +   STR_NO_DATA + "',B.A_SETTEISBT_NM))   AS A_SETTEISBT_NM1,"      // 設定値識別名称１
//            + " A.A_TM1_VALUE       AS A_TM1_VALUE,"        // 時間しきい値１設定値
//            + " A.A_SETTEISBT_CD2   AS A_SETTEISBT_CD2,"    // 計測内容ＣＤ２
//            + " DECODE(A.A_SETTEISBT_CD2,  NULL, '" + STR_NULL + "', DECODE(C.A_SETTEISBT_CD,   NULL, '"
//            +   STR_NO_DATA + "',C.A_SETTEISBT_NM))   AS A_SETTEISBT_NM2,"      // 設定値識別名称２
//            + " A.A_TM2_VALUE       AS A_TM2_VALUE "        // 時間しきい値２設定値
//
//            + " FROM " //
//            + " E_TIME_SIKI     A, "        // 時間しきい値履歴
//            + " E_SETTEI_SBT    B, "        // 設定値識別
//            + " E_SETTEI_SBT    C  "        // 設定値識別
//
//            + " WHERE A.A_SETTEISBT_CD1 =  B.A_SETTEISBT_CD(+) "    // 設定値識別ＣＤ１
//            + " AND   A.A_SETTEISBT_CD2 =  C.A_SETTEISBT_CD(+) "    // 設定値識別ＣＤ２
//            + " AND A.A_KEIHO_ID        IN ";                       // 警報ＩＤ
    //CWK2-0040SI4 修正終了

    /**
     * 警報確認(警報履歴用)検索用のSQL 文です。
     */
    //CWK2-0040SI4 修正開始
//    private static final String SELECT_CONFIRM_ALARM_IN_SQL = "SELECT " + HINT
//            + " A.A_KAKUNIN_MDT     AS A_KAKUNIN_MDT,"          // イベント日付
//            + " DECODE(C.A_KTERM_SBT,      NULL, '" + STR_NULL + "', DECODE(B.A_KTERM_SBT,       NULL, '"
//            +   STR_NO_DATA + "', B.A_KTERM_SBT_NM))   AS A_KTERM_SBT_NM,"         // 監視端末種別名称
//            + " C.A_KTERM_SBT       AS A_KTERM_SBT,"            // 監視端末種別ＣＤ
//            + " A.A_IP_ADDRESS      AS A_IP_ADDRESS,"           // IPアドレス
//            + " A.A_KAKU_COMP_NM    AS A_KAKU_COMP_NM,"         // ユーザ所属会社
//            + " A.A_KAKU_BUMN_NM    AS A_KAKU_BUMN_NM, "        // ユーザ所属部署
//            + " A.A_KAKUNIN_NM      AS A_KAKUNIN_NM, "          // ユーザ名称
//            + " A.A_KEIHO_ID        AS A_KEIHO_ID "             // 警報ＩＤ
//            + " FROM "                                          //
//            + " E_KIKAKU        A, "                            // 警報確認
//            + " E_KTERMSBT      B, "                            // 監視端末種別
//            + " E_TERM          C  "                            // 端末管理
//            + " WHERE A.A_USERKBN_CD        = C.A_USERKBN_CD(+)"// ユーザ区分ＣＤ
//            + " AND   NVL(A.A_TERM_ID,' ')  = C.A_TERM_ID(+) "  // 端末管理ＩＤ
//            + " AND   C.A_KTERM_SBT         = B.A_KTERM_SBT(+) "// 監視端末種別ＣＤ
//            + " AND   A.A_KEIHO_ID          IN ";               // 警報ＩＤ
    //CWK2-0040SI4 修正終了

    /**
     * 診断情報リスト（警報履歴用）検索用のSQL文です。
     */
    // CWK2-0040SI4 修正開始
//    private static final String SELECT_SINDAN_INFO_IN_SQL = "SELECT " + HINT
//            + " A.A_SINDAN1  AS A_SINDAN1,"         // 診断情報１
//            + " A.A_SHINDAN_G  AS A_SHINDAN_G "     // 診断情報１
//            + " FROM "                              //
//            + " E_SINDAN    A "                     // 診断
//            + " WHERE A.A_SHINDAN_G IN ";           // 診断グループ識別
    // CWK2-0040SI4 修正終了

    /**
     * 関連ファイルリスト（対応履歴）検索用のSQL文です。
     */
    //CWK2-0144SP 修正開始
    //private static final String SELECT_SUPPORT_FILE_IN_SQL = "SELECT " + HINT
    private static final String SELECT_SUPPORT_FILE_IN_SQL = "SELECT " + SUPPORT_FILE_HINT
    //CWK2-0144SP 修正終了
            + " A.A_TAIOU_RID       AS A_TAIOU_RID,"        // 対応履歴ＩＤ
            + " C.A_TEMP_FILE_NM    AS A_TEMP_FILE_NM "     // ファイル名称

            + " FROM "
            + " E_TAIOUR    A, "            // 対応履歴
            + " E_SOTI      F, "
            + " E_TAIO_TENP C "             // 関連ファイル
            + " WHERE "
            + " A.A_TAIOU_RID = C.A_TAIOU_RID "
            + " AND F.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID "
            + " AND F.A_SOTI_ID(+) = A.A_SOTI_ID ";

    /**
     * 関連ファイルリスト（対応基本＋履歴）検索用のSQL文です。
     */
    //CWK2-0144SP 修正開始
    //private static final String SELECT_SUPPORTBASIC_FILE_IN_SQL = "SELECT " + HINT
    private static final String SELECT_SUPPORTBASIC_FILE_IN_SQL = "SELECT " + SUPPORTBASIC_FILE_HINT
    //CWK2-0144SP 修正終了
            + " A.A_TAIOU_RID       AS A_TAIOU_RID,"        // 対応履歴ＩＤ
            + " C.A_TEMP_FILE_NM    AS A_TEMP_FILE_NM "     // ファイル名称

            + " FROM "
            + " E_TAIOU     J, "
            + " E_TAIOUR    A, "            // 対応履歴
            + " E_SOTI      T, "
            + " E_TAIO_TENP C "             // 関連ファイル
            + " WHERE "
            + " J.A_TAIOU_ID = A.A_TAIOU_ID"
            + " AND A.A_TAIOU_RID = C.A_TAIOU_RID "
    // CWK2-0136SI4 修正開始
//            + " AND T.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID "
//            + " AND T.A_SOTI_ID(+) = A.A_SOTI_ID ";
            + " AND T.A_KSOUCHI_RID(+) = J.A_KSOUCHI_RID "
            + " AND T.A_SOTI_ID(+) = J.A_SOTI_ID ";
    // CWK2-0136SI4 修正終了

    /**
     * 関連ファイルリスト（情報連絡）検索用のSQL文です。
     */
    private static final String SELECT_CONTACT_FILE_IN_SQL = "SELECT " + CONTACT_FILE_SERCH_HINT
            + " A.A_REN_HAISN_S_ID  AS A_REN_HAISN_S_ID,"   // 連絡・情報配信履歴ＩＤ
            + " A.A_TEMP_FILE_NM    AS A_TEMP_FILE_NM "     // ファイル名称
            // CWK2-0123SI3 修正開始
            + " FROM E_TAIO_TENP A"
            + " WHERE A.A_REN_HAISN_S_ID IN (";
            // CWK2-0123SI3 修正終了

    /**
     * 連絡・情報配信履歴カウント用FROM句以降のSQL分です。
     */
    // CWK2-0123SI3 修正開始
//    private static final String FROM_CONTACT_FILE_IN_SQL = " FROM"
//            + " E_REN_HAISN     X,"
//            + " E_REN_HAISN_S   Y,"
//            + " E_TAIO_TENP     A "
//            + " WHERE A.A_REN_HAISN_S_ID = Y.A_REN_HAISN_S_ID "
//            + " AND X.A_REN_HAISN_ID  = Y.A_REN_HAISN_ID ";   // 連絡先表示管理ＩＤ
    private static final String FROM_CONTACT_FILE_IN_SQL = " SELECT " + CONTACT_FILE_SERCH_IN_HINT
        + " Y.A_REN_HAISN_S_ID AS A_REN_HAISN_S_ID "
        + " FROM "
        + " E_REN_HAISN X, "
        + " E_REN_HAISN_S Y "
        + " WHERE X.A_REN_HAISN_ID = Y.A_REN_HAISN_ID ";
        // CWK2-0123SI3 修正終了

    /**
     * 故障カードリスト（対応基本）検索用のSQL文です。
     */
    private static final String SELECT_ERR_CARD_IN_SQL = "SELECT " + CARD_NUMBER_HINT
            + " A.A_TAIOU_ID    AS A_TAIOU_ID,"     // 対応基本ＩＤ
            + " A.A_CARD_NO     AS A_CARD_NO "      // カード番号
            + " FROM "                      //
            + " E_KOSYO    A "              // 故障カード
            + " WHERE A.A_TAIOU_ID IN ";    // 対応基本ＩＤ

    // CWK2-0030MA 削除開始
//    /**
//     * 対応（警報アラーム）検索用のSQL文です。
//     */
//    // CWK2-0123SI3 修正開始
////    private static final String SELECT_SUPPORT_ALARM_COUNT_SQL = "SELECT " + HINT
//    private static final String SELECT_SUPPORT_ALARM_COUNT_SQL = "SELECT " + SUPPORT_ALARM_COUNT_HINT
//    // CWK2-0123SI3 修正終了
//            + " COUNT(A.A_EVENT_DT) DATA_COUNT "
//            + " FROM "                      //
//            + " E_EVENT    A "              // 操作履歴
//            + " WHERE A.A_EVENT_SBT = " + ALARME_EVENT_SBT;   // イベント種別ＣＤ＝７５
//
//    /**
//     * 対応（警報アラーム）検索用のSQL文です。
//     */
//    // CWK2-0123SI3 修正開始
////    private static final String SELECT_SUPPORT_ALARM_SQL = "SELECT " + HINT
//    private static final String SELECT_SUPPORT_ALARM_SQL = "SELECT " + SUPPORT_ALARM_SERCH_HINT
//    // CWK2-0123SI3 修正終了
//            + " A.A_EVENT_DT        AS A_EVENT_DT, "          // イベント日付
//            + " A.A_EVENT_NAIYO     AS A_EVENT_NAIYO, "       // イベント内容
//            + " A.A_IP_ADDRESS      AS A_IP_ADDRESS, "        // IPアドレス
//
//            + " '" + STR_NULL + "'  AS A_SITEN_NM, "          // エリア名称
//            + " '" + STR_NULL + "'  AS A_EIGYO_NM, "          // 県域名称
//            + " '" + STR_NULL + "'  AS A_SC_NM, "             // サービスセンタ名称
//
//            + " '" + STR_NULL + "'  AS A_BLRANK_NM, "         // ビルランク
//            + " '" + STR_NULL + "'  AS A_BILL_NM, "           // ビル名称
//            + " '" + STR_NULL + "'  AS A_SISNKAI_NM_BIL, "    // ビル資産管理会社
//            + " '" + STR_NULL + "'  AS A_FLOOR_NM, "          // 設置フロア名称
//            + " '" + STR_NULL + "'  AS A_FLOOR_TA_NM, "       // 設置フロア名称（混在）
//
//            + " '" + STR_NULL + "'  AS A_SOT_NM1, "           // 装置名称(共有)
//            + " '" + STR_NULL + "'  AS A_SOT_NM2, "           // 装置名称(個別)
//            + " NULL　              AS A_GOKI, "              // 号器
//
//            + " '" + STR_NULL + "'  AS A_SISNKAI_TA_NM, "     // 資産管理会社名称（混在）
//            + " '" + STR_NULL + "'  AS A_SISNKAI_NM_SET, "    // 装置資産管理会社
//
//            + " '" + STR_NULL + "'  AS A_KEIHOUSBT_NM, "      // 警報種別名称
//            + " '" + STR_NULL + "'  AS A_KEIHOU_NM, "         // 警報内容名称
//            + " '" + STR_NULL + "'  AS A_TAIOUBUNRUI_NM "     // 対応分類名称
//
//            + " FROM "                      //
//            + " E_EVENT    A "              // 操作履歴
//            + " WHERE A.A_EVENT_SBT = " + ALARME_EVENT_SBT;   // イベント種別ＣＤ＝７５
    // CWK2-0030MA 削除終了

    /**
     * 警報履歴件数取得用FROM句以降のSQL文です。
     */
    private static final String FROM_ALARM_HIS_COUNT_SQL = " FROM "
            + " E_KEIHOR    A, "    // 警報履歴
            + " E_SOTI      F "     // 監視装置
            + " WHERE "
            + " F.A_KSOUCHI_RID(+)  = A.A_KSOUCHI_RID ";    // 監視装置履歴ＩＤ

    // v2_2-33 追加開始
   /**
    * 警報履歴(ペア)件数取得用FROM句以降のSQL文です。
    */
   private static final String FROM_ALARM_PAIR_HIS_COUNT_SQL =
             " FROM "
           + " E_KEIHOR    A, "    // 警報履歴
           + " E_KEIHOR    AA, "
           + " E_SOTI      F "     // 監視装置
           + " WHERE "
           + " A.A_HE_HU_FLG = '" + HeHuFlgConstants.GENERATING + "' "
           + " AND F.A_KSOUCHI_RID(+)  = A.A_KSOUCHI_RID "    // 監視装置履歴ＩＤ]
           + " AND A.A_RECV_ID = AA.A_KEIHO_ID(+)";           // 復旧ＩＤ
   // v2_2-33 追加終了

    /**
     * 警報確認(警報履歴用)結合時追加用SELECT句のSQL文です。
     */
    //CWK2-0040SI4 修正開始
//    private static final String SELECT_CONFIRM_ALARM_SQL = ","
//            + " J.A_KAKUNIN_ID      AS  A_KAKUNIN_ID, "       // 警報確認ID
//            + " J.A_KAKUNIN_MDT     AS  A_KAKUNIN_MDT, "      // 警報確認日時
//            + " J.A_TERM_NM         AS  A_TERM_NM, "          // 端末名称
//            + " J.A_IP_ADDRESS      AS  A_IP_ADDRESS_J, "     // IPアドレス
//            + " J.A_KAKU_COMP_NM    AS  A_KAKU_COMP_NM, "     // 確認者所属会社名称
//            + " J.A_KAKU_BUMN_NM    AS  A_KAKU_BUMN_NM, "     // 確認者所属部署名称
//            + " J.A_KAKUNIN_NM      AS  A_KAKUNIN_NM ";       // 警報確認者名
    //CWK2-0040SI4 修正終了

    /**
     * 警報確認(警報履歴用)結合時追加用FROM句のSQL文です。
     */
    //CWK2-0040SI4 修正開始
//    private static final String FROM_CONFIRM_ALARM_SQL = ","
//            + " (SELECT "
//            + " J1.A_KEIHO_ID          AS  A_KEIHO_ID, "     // 警報ID
//            + " J1.A_KAKUNIN_ID        AS  A_KAKUNIN_ID, "   // 警報確認ID
//            + " J1.A_KAKUNIN_MDT       AS  A_KAKUNIN_MDT, "  // 警報確認日時
//            + " DECODE(J1.A_TERM_ID,   NULL, '" + STR_NULL + "', DECODE(J2.A_TERM_ID,   NULL, '"
//            +   STR_NO_DATA + "', J2.A_TERM_NM))   AS A_TERM_NM,"      // 端末名称
//            + " J1.A_IP_ADDRESS        AS  A_IP_ADDRESS, "   // IPアドレス
//            + " J1.A_KAKU_COMP_NM      AS  A_KAKU_COMP_NM, " // 確認者所属会社名称
//            + " J1.A_KAKU_BUMN_NM      AS  A_KAKU_BUMN_NM, " // 確認者所属部署名称
//            + " J1.A_KAKUNIN_NM        AS  A_KAKUNIN_NM "    // 警報確認者名
//            + " FROM "
//            + " E_KIKAKU J1, "    // 警報確認
//            + " E_TERM   J2 "     // 端末管理
//            + " WHERE J1.A_TERM_ID           =   J2.A_TERM_ID(+) "          // 端末ID
//            + " AND   J1.A_USERKBN_CD        =   J2.A_USERKBN_CD(+)) J ";   // ユーザ区分CD
    //CWK2-0040SI4 修正終了

    // CWK2-0078 MA 削除開始
//    /**
//     * 警報確認(警報履歴用)結合時追加用WHERE句のSQL文です。
//     */
//    private static final String WHERE_CONFIRM_ALARM_SQL =
//            " AND   J.A_KEIHO_ID(+)     =  A.A_KEIHO_ID ";         // 警報ID
    // CWK2-0078 MA 削除終了

    // CWK2-0144SP 修正開始
//    /**
//     * しきい値検索時追加用SELECT句のSQL文です。
//     */
//    private static final String SELECT_SIKI_VALUE_SQL = ","
//            + " K.A_KEISOKU_RID     AS  A_KEISOKU_RID, "      // 警報計測値履歴ＩＤ
//            + " K.A_KEISOKU_NM      AS  A_KEISOKU_NM, "       // 計測内容名称
//            + " K.A_KEISOKU         AS  A_KEISOKU, "          // 計測値
//            + " K.A_KEISOKUTANI_NM  AS  A_KEISOKUTANI_NM, "   // 計測単位名称
//            + " K.A_KYOKUSEI        AS  A_KYOKUSEI, "         // 極性
//            + " K.A_SETTEISBT_CD    AS  A_SETTEISBT_CD, "     // 設定値識別ＣＤ
//            + " K.A_SETTEISBT_NM    AS  A_SETTEISBT_NM, "     // 設定値識別名称
//            + " K.A_KEISOKU_ERR_CD  AS  A_KEISOKU_ERR_CD, "   // 計測値エラーコード
//            + " K.A_SIKI_VALUE      AS  A_SIKI_VALUE, "       // しきい値設定値
//            + " L.A_KEIHO_ID        AS  A_KEIHO_ID_L, "       // 警報ID（時間しきい値）
//            + " L.A_SETTEISBT_NM1   AS  A_SETTEISBT_NM1, "    // 設定値識別名称１
//            + " L.A_TM1_VALUE       AS  A_TM1_VALUE, "        // 時間しきい値１設定値
//            + " L.A_SETTEISBT_NM2   AS  A_SETTEISBT_NM2, "    // 設定値識別名称２
//            + " L.A_TM2_VALUE       AS  A_TM2_VALUE ";        // 時間しきい値２設定値
//
//    /**
//     * しきい値検索時追加用FROM句のSQL文です。
//     */
//    private static final String FROM_SIKI_VALUE_SQL = ","
//            // CWK2-0123SI3 修正行
////            + " (SELECT "
//            + " (SELECT " + KEIHOR_SERCH_KEISOKU_HINT
//            + " K1.A_KEISOKU_RID         AS A_KEISOKU_RID,"      // 警報計測値履歴ＩＤ
//            + " K1.A_KEISOKU_GID         AS A_KEISOKU_GID,"      // 警報計測値グループＩＤ
//            + " K1.A_KEISOKU_CD          AS A_KEISOKU_CD,"       // 計測内容ＣＤ
//            // CWK2-0123SI3 修正開始
////            + " DECODE(K1.A_KEISOKU_NM,     NULL, DECODE(K1.A_KEISOKU_CD,     NULL, '" + STR_NULL + "', '"
////            +   STR_NULL + "'), K1.A_KEISOKU_NM)     AS A_KEISOKU_NM,"        // 計測内容名称
//            + " DECODE(K1.A_KEISOKU_NM, NULL, '" + STR_NULL + "', K1.A_KEISOKU_NM) AS A_KEISOKU_NM," // 計測内容名称
//            // CWK2-0123SI3 修正終了
//            + " K1.A_KEISOKU             AS A_KEISOKU,"          // 計測値
//            // CWK2-0123SI3 修正開始
////            + " DECODE(K1.A_KEISOKUTANI_NM, NULL, DECODE(K1.A_KEISOKU_CD,     NULL, '" + STR_NULL + "', '"
////            +   STR_NULL + "'), K1.A_KEISOKUTANI_NM) AS A_KEISOKUTANI_NM,"    // 計測単位名称
//            + " DECODE(K1.A_KEISOKUTANI_NM, NULL, '" + STR_NULL + "', K1.A_KEISOKUTANI_NM)"
//            + " AS A_KEISOKUTANI_NM," // 計測単位名称
//            // CWK2-0123SI3 修正終了
//            + " K1.A_KEISOKUTANI_CD      AS A_KEISOKUTANI_CD,"   // 計測単位ＣＤ
//            + " K1.A_KYOKUSEI            AS A_KYOKUSEI,"         // 極性
//            + " K1.A_SETTEISBT_CD        AS A_SETTEISBT_CD,"     // 設定値識別ＣＤ
//            + " DECODE(K1.A_SETTEISBT_CD,   NULL, '" + STR_NULL + "', DECODE(K2.A_SETTEISBT_CD,   NULL, '"
//            +   STR_NO_DATA + "', K2.A_SETTEISBT_NM))   AS A_SETTEISBT_NM,"      // 設定値識別名称
//            + " K1.A_KEISOKU_ERR_CD      AS A_KEISOKU_ERR_CD,"   // 計測値エラーコード
//            + " K1.A_SIKI_VALUE          AS A_SIKI_VALUE "       // しきい値設定値
//            + " FROM "
//            + " E_KIKEISOKUR    K1, "    // 警報計測値履歴
//            + " E_SETTEI_SBT    K2 "     // 設定値識別
//            + " WHERE K1.A_SETTEISBT_CD  =  K2.A_SETTEISBT_CD(+)) K, "    // 設定値識別ＣＤ
//            // CWK2-0123SI3 修正行
////            + " (SELECT "
//            + " (SELECT " + KEIHOR_SERCH_TIME_SIKI_HINT
//            + " L1.A_KEIHO_ID        AS A_KEIHO_ID,"         // 警報ＩＤ
//            + " L1.A_SETTEISBT_CD1   AS A_SETTEISBT_CD1,"    // 設定値識別ＣＤ１
//            + " DECODE(L1.A_SETTEISBT_CD1,  NULL, '" + STR_NULL + "', DECODE(L2.A_SETTEISBT_CD,   NULL, '"
//            +   STR_NO_DATA + "',L2.A_SETTEISBT_NM))   AS A_SETTEISBT_NM1,"      // 設定値識別名称１
//            + " L1.A_TM1_VALUE       AS A_TM1_VALUE,"        // 時間しきい値１設定値
//            + " L1.A_SETTEISBT_CD2   AS A_SETTEISBT_CD2,"    // 計測内容ＣＤ２
//            + " DECODE(L1.A_SETTEISBT_CD2,  NULL, '" + STR_NULL + "', DECODE(L3.A_SETTEISBT_CD,   NULL, '"
//            +   STR_NO_DATA + "',L3.A_SETTEISBT_NM))   AS A_SETTEISBT_NM2,"      // 設定値識別名称２
//            + " L1.A_TM2_VALUE       AS A_TM2_VALUE "        // 時間しきい値２設定値
//            + " FROM "
//            + " E_TIME_SIKI     L1, "        // 時間しきい値履歴
//            + " E_SETTEI_SBT    L2, "        // 設定値識別
//            + " E_SETTEI_SBT    L3  "        // 設定値識別
//            + " WHERE L1.A_SETTEISBT_CD1 =  L2.A_SETTEISBT_CD(+) "        // 設定値識別ＣＤ１
//            + " AND   L1.A_SETTEISBT_CD2 =  L3.A_SETTEISBT_CD(+)) L ";    // 設定値識別ＣＤ２
//
//    /**
//     * しきい値検索時追加用WHERE句のSQL文です。
//     */
//    private static final String WHERE_SIKI_VALUE_SQL =
//              " AND   K.A_KEISOKU_GID(+)  =  A.A_KEISOKU_GID "       // 警報計測値グループID
//            + " AND   L.A_KEIHO_ID(+)     =  A.A_KEIHO_ID ";         // 警報ID

    /**
     * しきい値検索時追加用SELECT句のSQL文です。
     */
    private static final String SELECT_SIKI_VALUE_SQL = ","
            + " K1.A_KEISOKU_RID AS A_KEISOKU_RID, "           // 警報計測値履歴ＩＤ
            + " DECODE(A.A_KEISOKU_GID, NULL, '" + STR_NULL + "', "
            + " DECODE(K1.A_KEISOKU_GID, NULL, '" + STR_NO_DATA + "', "
            + " DECODE(K1.A_KEISOKU_NM, NULL, '" + STR_NULL + "', "
            + " K1.A_KEISOKU_NM))) AS A_KEISOKU_NM, "          // 計測内容名称
            + " K1.A_KEISOKU AS A_KEISOKU, "                    // 計測値
            + " DECODE(A.A_KEISOKU_GID, NULL, '" + STR_NULL + "', "
            + " DECODE(K1.A_KEISOKU_GID, NULL, '" + STR_NO_DATA + "', "
            + " DECODE(K1.A_KEISOKUTANI_NM, NULL, '" + STR_NULL + "', "
            + " K1.A_KEISOKUTANI_NM))) AS A_KEISOKUTANI_NM, "  // 計測単位名称
            + " K1.A_KYOKUSEI AS A_KYOKUSEI, "                 // 極性
            + " K1.A_SETTEISBT_CD AS A_SETTEISBT_CD, "         // 設定値識別ＣＤ
            + " DECODE(K1.A_SETTEISBT_CD, NULL, '" + STR_NULL + "', "
            + " DECODE(K2.A_SETTEISBT_CD, NULL, '" + STR_NO_DATA + "', "
            + " DECODE(K2.A_SETTEISBT_NM, NULL, '" + STR_NULL + "', "
            + " K2.A_SETTEISBT_NM))) AS A_SETTEISBT_NM, "      // 設定値識別名称
            + " K1.A_KEISOKU_ERR_CD AS A_KEISOKU_ERR_CD, "     // 計測値エラーコード
            + " K1.A_SIKI_VALUE AS A_SIKI_VALUE, "             // しきい値設定値
            + " L1.A_KEIHO_ID AS A_KEIHO_ID_L, "               // 警報ID（時間しきい値）
            + " DECODE(L1.A_SETTEISBT_CD1, NULL, '" + STR_NULL + "', "
            + " DECODE(L2.A_SETTEISBT_CD, NULL, '" + STR_NO_DATA + "', "
            + " DECODE(L2.A_SETTEISBT_NM, NULL, '" + STR_NULL + "', "
            + " L2.A_SETTEISBT_NM))) AS A_SETTEISBT_NM1, "     // 設定値識別名称１
            + " L1.A_TM1_VALUE AS A_TM1_VALUE, "               // 時間しきい値１設定値
            + " DECODE(L1.A_SETTEISBT_CD2, NULL, '" + STR_NULL + "', "
            + " DECODE(L3.A_SETTEISBT_CD, NULL, '" + STR_NO_DATA + "', "
            + " DECODE(L3.A_SETTEISBT_NM, NULL, '" + STR_NULL + "', "
            + " L3.A_SETTEISBT_NM))) AS A_SETTEISBT_NM2, "     // 設定値識別名称２
            + " L1.A_TM2_VALUE AS A_TM2_VALUE ";               // 時間しきい値２設定値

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
            // v2_2-28 追加開始
            + " AND B3.A_MULTCODE_ID(+) = '004006' "                 // 汎用コードＩＤ
            + " AND TO_NUMBER(B3.A_CODE_PROP(+)) = K1.A_SETTEI_JYOTAISBT_CD "     // 設定値状態識別ＣＤ
            // v2_2-28 追加終了
            + " AND L1.A_KEIHO_ID(+) = A.A_KEIHO_ID "             // 警報ID
            + " AND L2.A_SETTEISBT_CD(+) = L1.A_SETTEISBT_CD1 "   // 設定値識別ＣＤ１
            + " AND L3.A_SETTEISBT_CD(+) = L1.A_SETTEISBT_CD2 ";  // 設定値識別ＣＤ２
    // CWK2-0144SP 修正終了

    /**
     * 診断情報リスト（警報履歴用）件数取得用のSQL文です。
     */
    // CWK2-0040SI4 修正開始
//    private static final String SELECT_SINDAN_INFO_COUNT_SQL = "SELECT " + HINT
//            + " COUNT(A_SINDAN_ID) DATA_COUNT "
//
//            + " FROM "
//            + " E_SINDAN    A, " // 診断
//            + " E_SISNKAI   G, " // 資産管理会社（装置）
//            + " E_SISNJGSH  H, " // 資産管理事業所
//            + " E_SOTI      F1," // 監視装置
//            + " E_SOTI      F2 "
//
//            + " WHERE F1.A_KSOUCHI_RID (+) = A.A_KSOUCHI_RID "       // 監視装置履歴ID
//            + " AND   F2.A_KSOUCHI_RID (+) = A.A_KO_SOTI_RID "
//            + " AND   G.A_SISNKAI_RID  (+) = A.A_SISNKAI_SO_RID "    // 設備資産管理会社履歴ID
//            + " AND   H.A_SISNJGSH_RID (+) = A.A_SISNJGSH_RID "      // 資産管理事業所履歴ID
//            + " AND   A.A_TEXT_NO          IN ( 0, 1 ) "             // テキスト管理番号
//            + " AND   A.A_SHINDAN_G       IN "                      // 診断グループ識別
//            + " (SELECT"
//            + " XF1.A_SHINDAN_G     AS  A_SHINDAN_G "
//            + " FROM "
//            + " E_SINDAN XF1 "
//            + " WHERE XF1.A_TIME  >=  TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS') "
//            + " AND   XF1.A_TIME  <=  TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS')) "
//            + " AND   A.A_SIKIBETU_FLG     = 1 ";

    private static final String SELECT_SINDAN_INFO_COUNT_SQL = "SELECT " + HINT
            + " COUNT(*) DATA_COUNT  FROM ( "
            + " SELECT" + SINDAN_COUNT_HINT
            + " A.A_SHINDAN_G , A.A_SOTI_ID , A.A_KO_SOTI_ID "
            + " FROM "
            + " E_SINDAN    A, " // 診断
            + " E_SISNKAI   G, " // 資産管理会社（装置）
            + " E_SISNJGSH  H, " // 資産管理事業所
            + " E_SOTI      F1," // 監視装置
            + " E_SOTI      F2 "

            + " WHERE F1.A_KSOUCHI_RID (+) = A.A_KSOUCHI_RID "       // 監視装置履歴ID
            + " AND   F2.A_KSOUCHI_RID (+) = A.A_KO_SOTI_RID "
            + " AND   G.A_SISNKAI_RID  (+) = A.A_SISNKAI_SO_RID "    // 設備資産管理会社履歴ID
            + " AND   H.A_SISNJGSH_RID (+) = A.A_SISNJGSH_RID "      // 資産管理事業所履歴ID
            + " AND   A_SIKIBETU_FLG      = '" + SikibetuFlgConstants.TROUBLE_CHECK + "' "; // 識別フラグ
    // CWK2-0040SI4 修正終了

    /**
     * 診断情報リスト（警報履歴用）検索用のSQL文です。
     */
    // CWK2-0040SI4 修正開始
//    private static final String SELECT_SINDAN_INFO_SQL = "SELECT " + HINT
//            + " A.A_TIME            AS  A_EVENT_DT,"            // 時計情報
//            + " A.A_SINDAN1         AS  A_SINDAN1,"             // 診断情報１
//
//            + " DECODE(A.A_SITEN_CD,       NULL, '" + STR_NULL + "', DECODE(B.A_SITEN_RID,     NULL, '"
//            +   STR_NO_DATA + "', B.A_SITEN_NM))    AS A_SITEN_NM,"            // ブロック支店名称
//            + " DECODE(A.A_EIGYO_CD,       NULL, '" + STR_NULL + "', DECODE(C.A_EIGYO_RID,     NULL, '"
//            +   STR_NO_DATA + "', C.A_EIGYO_NM))    AS A_EIGYO_NM,"            // 県域支店名称
//            + " DECODE(A.A_SC_CD,          NULL, '" + STR_NULL + "', DECODE(D.A_SC_RID,        NULL, '"
//            +   STR_NO_DATA + "', D.A_SC_NM))       AS A_SC_NM,"               // サービスセンタ名称
//            + " E.A_BLRANK_CD       AS  A_BLRANK_CD,"           // ビルランクCD
//            + " E.A_RANK            AS  A_BLRANK_NM,"           // ビルランク名称
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_NM))     AS A_BILL_NM,"             // ビル名称
//
//            + " DECODE(G.A_SISNKAI_CD,  NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID,   NULL, '"
//            +   STR_NO_DATA + "', G.A_SISNKAI_NM))  AS A_SISNKAI_NM_SET,"      // 資産管理会社名称（装置）
//            + " DECODE(A.A_FLOOR_NM,       NULL, DECODE(A.A_FLOOR_CD,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), A.A_FLOOR_NM) AS A_FLOOR_NM,"                  // 設置フロア名称
//            + " DECODE(I.A_SISNKAI_CD, NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID,   NULL, '"
//            +   STR_NO_DATA + "', I.A_SISNKAI_NM))  AS A_SISNKAI_NM_BIL,"      // 資産管理会社名称（ビル）
//            + " DECODE(A.A_BILL_ID,        NULL, '" + STR_NULL + "', DECODE(E.A_BILL_RID,      NULL, '"
//            +   STR_NO_DATA + "', E.A_BILL_KNM))    AS A_BILL_KNM,"            // ビル読み仮名
//            + " E.A_ENGINE_FLG      AS  A_ENGINE_FLG,"          // エンジン有無
//            + " DECODE(H.A_SISNJGSH_CD,    NULL, '" + STR_NULL + "', DECODE(H.A_SISNJGSH_RID,  NULL, '"
//            +   STR_NO_DATA + "', H.A_SISNJGSH_NM)) AS A_SISNJGSH_NM,"         // 資産管理事業所名称
//
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F1.A_SOT_NM1))    AS A_SOT_NM1,"             // 監視装置名称（共有）
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F1.A_SOT_NM2))    AS A_SOT_NM2,"             // 監視装置名称（個別）
//            + " F1.A_GOKI           AS  A_GOKI,"                // 号器
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F1.A_SOTIGN_NM))  AS A_SOTIGN_NM,"           // 装置群名称
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F1.A_SOTISBT_NM)) AS A_SOTISBT_NM, "         // 装置群種別名称
//
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F2.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F2.A_SOT_NM1))    AS A_KO_SOT_NM1,"          // 監視装置名称（共有）
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F2.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F2.A_SOT_NM2))    AS A_KO_SOT_NM2,"          // 監視装置名称（個別）
//            + " F2.A_GOKI           AS  A_KO_GOKI,"             // 号器
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F2.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F2.A_SOTIGN_NM))  AS A_KO_SOTIGN_NM,"        // 装置群名称
//            + " DECODE(A.A_KSOUCHI_RID,    NULL, '" + STR_NULL + "', DECODE(F2.A_KSOUCHI_RID,   NULL, '"
//            +   STR_NO_DATA + "', F2.A_SOTISBT_NM)) AS A_KO_SOTISBT_NM,"       // 装置群種別名称
//
//            + " A.A_KO_SOTI_ID      AS  A_KO_SOTI_ID ";         // 子監視装置ＩＤ

    private static final String SELECT_SINDAN_INFO_SQL = "SELECT " + SINDAN_HINT
            + " A.A_TIME            AS  A_EVENT_DT,"                // 時計情報
            + " A.A_SINDAN2         AS  A_SINDAN2,"                 // 診断情報２
            + " A.A_SHINDAN_G       AS  A_SHINDAN_G,"               // 診断グループ識別
            + " A.A_SOTI_ID         AS  A_SOTI_ID,"                 // 監視装置ＩＤ
            + " A.A_KO_SOTI_ID      AS  A_KO_SOTI_ID,"              // 子監視装置ＩＤ

            + " DECODE(A.A_SOTI_ID, A.A_KO_SOTI_ID, NULL, A.A_KO_SOTI_ID)"
            + " AS A_SORT_KO_SOTI_ID,"                             // ソート用子監視装置ＩＤ

            + " TO_NUMBER(A.A_SOUCHI_NO) AS  A_SORT_SOUCHI_NO,"     // 装置番号
            + " A.A_SINDAN_ID       AS  A_SINDAN_ID,"               // 診断ＩＤ
            + " A.A_SITEN_CD        AS  A_SITEN_CD,"                // ブロック支店ＣＤ
            + " DECODE(A.A_SITEN_CD, NULL, '" + STR_NULL + "', DECODE(B.A_SITEN_RID, NULL, '"
            +   STR_NO_DATA + "', B.A_SITEN_NM)) AS A_SITEN_NM,"    // ブロック支店名称
            + " A.A_EIGYO_CD        AS  A_EIGYO_CD,"                // 県域支店
            + " DECODE(A.A_EIGYO_CD, NULL, '" + STR_NULL + "', DECODE(C.A_EIGYO_RID, NULL, '"
            +   STR_NO_DATA + "', C.A_EIGYO_NM)) AS A_EIGYO_NM,"    // 県域支店名称
            + " A.A_SC_CD           AS  A_SC_CD,"                   //  サービスセンタＣＤ
            + " DECODE(A.A_SC_CD, NULL, '" + STR_NULL + "', DECODE(D.A_SC_RID, NULL, '"
            +   STR_NO_DATA + "', D.A_SC_NM)) AS A_SC_NM,"          // サービスセンタ名称
            + " A.A_BILL_ID         AS  A_BILL_ID,"                 // ブロック支店ＣＤ
            + " DECODE(A.A_BILL_ID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '"
            +   STR_NO_DATA + "', B1.A_BILL_NM)) AS A_BILL_NM,"      // ビル名称
            + " DECODE(A.A_BILL_ID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '"
            +   STR_NO_DATA + "', B1.A_BILL_KNM)) AS A_BILL_KNM,"    // ビル読み仮名
            + " B1.A_BLRANK_CD       AS  A_BLRANK_CD,"               // ビルランクＣＤ
            + " DECODE(A.A_BILL_ID, NULL, '" + STR_NULL + "', DECODE(B1.A_BILL_RID, NULL, '"
            +   STR_NO_DATA + "', B2.A_CODE_PROP_NM)) AS A_BLRANK_NM,"      // ビルランク名称
            + " B1.A_ENGINE_FLG      AS  A_ENGINE_FLG,"                     // エンジン有無
            + " I.A_SISNKAI_CD       AS  A_SISNKAI_BI_CD,"                  // 資産管理会社ＣＤ（ビル）
            + " DECODE(I.A_SISNKAI_CD, NULL, '" + STR_NULL + "', DECODE(I.A_SISNKAI_RID, NULL, '"
            +   STR_NO_DATA + "', I.A_SISNKAI_NM))  AS A_SISNKAI_NM_BIL,"   // 資産管理会社名称（ビル）
            + " A.A_FLOOR_CD        AS  A_FLOOR_CD,"                        // 設置フロアＣＤ
            + " DECODE(A.A_FLOOR_NM, NULL, '" + STR_NULL + "', A.A_FLOOR_NM) AS A_FLOOR_NM,"   // 設置フロア名称
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '"
            +   STR_NO_DATA + "', F1.A_SOT_NM1)) AS A_SOT_NM1,"             // 監視装置名称（共有）
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '"
            +   STR_NO_DATA + "', F1.A_SOT_NM2)) AS A_SOT_NM2,"             // 監視装置名称（個別）
            + " F1.A_GOKI           AS  A_GOKI,"                            // 号器
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '"
            +   STR_NO_DATA + "', S1.A_SOTIGN_NM))  AS A_SOTIGN_NM,"        // 装置群名称
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F1.A_KSOUCHI_RID, NULL, '"
            +   STR_NO_DATA + "', T1.A_SOTISBT_NM)) AS A_SOTISBT_NM, "      // 装置群種別名称
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F2.A_KSOUCHI_RID, NULL, '"
            +   STR_NO_DATA + "', F2.A_SOT_NM1))    AS A_KO_SOT_NM1,"       // 監視装置名称（共有）
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F2.A_KSOUCHI_RID, NULL, '"
            +   STR_NO_DATA + "', F2.A_SOT_NM2))    AS A_KO_SOT_NM2,"       // 監視装置名称（個別）
            + " F2.A_GOKI           AS  A_KO_GOKI,"                         // 号器（子監視装置号器）
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F2.A_KSOUCHI_RID, NULL, '"
            +   STR_NO_DATA + "', S2.A_SOTIGN_NM))  AS A_KO_SOTIGN_NM,"     // 装置群名称（子監視装置郡名称）
            + " DECODE(A.A_KSOUCHI_RID, NULL, '" + STR_NULL + "', DECODE(F2.A_KSOUCHI_RID, NULL, '"
            +   STR_NO_DATA + "', T2.A_SOTISBT_NM)) AS A_KO_SOTISBT_NM,"    // 装置群種別名称（子監視装置種別名称）
            + " G.A_SISNKAI_CD      AS  A_SISNKAI_SO_CD,"                   // 資産管理会社ＣＤ（装置）
            + " DECODE(G.A_SISNKAI_CD, NULL, '" + STR_NULL + "', DECODE(G.A_SISNKAI_RID, NULL, '"
            +   STR_NO_DATA + "', G.A_SISNKAI_NM)) AS A_SISNKAI_NM_SET,"    // 資産管理会社名称（装置）
            + " H.A_SISNJGSH_CD     AS  A_SISNJGSH_CD,"                     // 資産管理会社ＣＤ（装置）
            + " DECODE(H.A_SISNJGSH_CD, NULL, '" + STR_NULL + "', DECODE(H.A_SISNJGSH_RID, NULL, '"
            +   STR_NO_DATA + "', H.A_SISNJGSH_NM)) AS A_SISNJGSH_NM,"      // 資産管理事業所名称
            + " A.A_ERROR_CD AS A_ERROR_CD,"    // エラーコード
            + " DECODE(A.A_ERROR_CD, NULL, '" + STR_NULL + "', DECODE(X3.A_ERROR_CD, NULL, '"
            +   STR_NO_DATA + "', X3.A_MESSAGE_NYU)) AS A_MESSAGE_NYU";     // エラー名称
            // CWK2-0040SI4 修正終了

    /**
     * 診断情報リスト（警報履歴用）検索用FROM句以降のSQL文です。
     */
    private static final String FROM_SINDAN_INFO_SQL = " FROM "
            // CWK2-0040SI4 修正開始
//            + " E_SINDAN    A, " // 診断
//            + " E_SITEN     B, " // エリア
//            + " E_EIGYO     C, " // 県域
//            + " E_SC        D, " // サービスセンタ
//            + " E_SISNKAI   G, " // 資産管理会社（装置）
//            + " E_SISNJGSH  H, " // 資産管理事業所
//            + " E_SISNKAI   I, " // 資産管理会社（ビル）
//
//            + " (SELECT " //
//            + " B1.A_BILL_RID     AS A_BILL_RID, "      // ビル履歴ID
//            + " B1.A_BILL_ID      AS A_BILL_ID, "       // ビルID
//            + " DECODE(B1.A_BILL_NM,       NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_NM)      AS A_BILL_NM, "       // ビル名称
//            + " DECODE(B1.A_BILL_KNM,      NULL, DECODE(B1.A_BILL_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), B1.A_BILL_KNM)     AS A_BILL_KNM, "      // ビル名称（仮）
//            + " B2.A_CODE_PROP    AS A_BLRANK_CD, "     // ビルランクCD
//            + " B1.A_ENGINE_FLG   AS A_ENGINE_FLG, "    // エンジン有無
//            + " DECODE(B1.A_BLRANK_CD,     NULL, '" + STR_NULL + "', DECODE(B2.A_CODE_PROP,    NULL, '"
//            +   STR_NO_DATA + "', B2.A_CODE_PROP_NM)) AS A_RANK  "       // ビルランク名称
//            + " FROM " //
//            + " E_KIKIBILL       B1, " // ビル
//            + " E_MULTIPURP_CODE B2 "  // 汎用マスタ
//            + " WHERE B2.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.BILL_RANK + "' "
//            + " AND   TO_NUMBER(B2.A_CODE_PROP(+))     = B1.A_BLRANK_CD ) E, "
//
//            + " (SELECT " //
//            + " F1.A_KSOUCHI_RID     AS A_KSOUCHI_RID," // 監視装置履歴ＩＤ
//            + " F1.A_SOTI_ID         AS A_SOTI_ID,"     // 装置ＩＤ
//            + " DECODE(F1.A_SOT_NM1,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM1)      AS A_SOT_NM1,"        // 装置名称(共有)
//            + " DECODE(F1.A_SOT_NM2,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM2)      AS A_SOT_NM2,"        // 装置名称(個別)
//            + " F1.A_GOKI            AS A_GOKI,"        // 号器
//            + " F1.A_UNIT_SYU_MDT    AS A_UNIT_SYU_MDT,"// ユニット数取得日時
//            + " F1.A_SOTIGN_CD       AS A_SOTIGN_CD,"   // 装置群ＣＤ
//            + " F1.A_SOTISBT_CD      AS A_SOTISBT_CD,"  // 装置種別群ＣＤ
//            + " DECODE(F1.A_SOTIGN_CD,     NULL, '" + STR_NULL + "', DECODE(F2.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F2.A_SOTIGN_NM))    AS A_SOTIGN_NM,"      // 装置群名称
//            + " DECODE(F1.A_SOTISBT_CD,    NULL, '" + STR_NULL + "', DECODE(F3.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F3.A_SOTISBT_NM))   AS A_SOTISBT_NM "     // 装置種別群名称
//            + " FROM "                  //
//            + " E_SOTI          F1, "   // 監視装置
//            + " E_SOTIGN        F2, "   // 装置群
//            + " E_SOTISBT       F3  "   // 装置種別群
//            + " WHERE F2.A_SOTIGN_CD(+)  = F1.A_SOTIGN_CD "
//            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD ) F1, "
//
//            + " (SELECT " //
//            + " F1.A_KSOUCHI_RID     AS A_KSOUCHI_RID," // 監視装置履歴ＩＤ
//            + " F1.A_SOTI_ID         AS A_SOTI_ID,"     // 装置ＩＤ
//            + " DECODE(F1.A_SOT_NM1,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM1)      AS A_SOT_NM1,"        // 装置名称(共有)
//            + " DECODE(F1.A_SOT_NM2,       NULL, DECODE(F1.A_SOTI_ID,       NULL, '" + STR_NULL + "', '"
//            +   STR_NULL + "'), F1.A_SOT_NM2)      AS A_SOT_NM2,"        // 装置名称(個別)
//            + " F1.A_GOKI            AS A_GOKI,"        // 号器
//            + " F1.A_UNIT_SYU_MDT    AS A_UNIT_SYU_MDT,"// ユニット数取得日時
//            + " F1.A_SOTIGN_CD       AS A_SOTIGN_CD,"   // 装置群ＣＤ
//            + " F1.A_SOTISBT_CD      AS A_SOTISBT_CD,"  // 装置種別群ＣＤ
//            + " DECODE(F1.A_SOTIGN_CD,     NULL, '" + STR_NULL + "', DECODE(F2.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F2.A_SOTIGN_NM))    AS A_SOTIGN_NM,"      // 装置群名称
//            + " DECODE(F1.A_SOTISBT_CD,    NULL, '" + STR_NULL + "', DECODE(F3.A_SOTIGN_CD,    NULL, '"
//            +   STR_NO_DATA + "', F3.A_SOTISBT_NM))   AS A_SOTISBT_NM "     // 装置種別群名称
//            + " FROM "                  //
//            + " E_SOTI          F1, "   // 監視装置
//            + " E_SOTIGN        F2, "   // 装置群
//            + " E_SOTISBT       F3  "   // 装置種別群
//            + " WHERE F2.A_SOTIGN_CD(+)  = F1.A_SOTIGN_CD "
//            + " AND   F3.A_SOTISBT_CD(+) = F1.A_SOTISBT_CD ) F2 "
//
//            + " WHERE B.A_SITEN_RID(+)    = A.A_SITEN_RID "         // ブロック支店履歴ID
//            + " AND   C.A_EIGYO_RID(+)    = A.A_EIGYO_RID "         // 県域支店履歴ID
//            + " AND   D.A_SC_RID(+)       = A.A_SC_RID "            // サービスセンタ履歴ID
//            + " AND   E.A_BILL_RID(+)     = A.A_BILL_RID "          // ビル履歴ID
//            + " AND   F1.A_KSOUCHI_RID(+) = A.A_KSOUCHI_RID "       // 監視装置履歴ID
//            + " AND   F2.A_KSOUCHI_RID(+) = A.A_KO_SOTI_RID "       // 子監視装置履歴ID
//            + " AND   G.A_SISNKAI_RID(+)  = A.A_SISNKAI_SO_RID "    // 資産管理会社履歴ＩＤ（装置）
//            + " AND   H.A_SISNJGSH_RID(+) = A.A_SISNJGSH_RID "      // 資産管理事業所履歴ID
//            + " AND   I.A_SISNKAI_RID(+)  = A.A_SISNKAI_BK_RID "    // 資産管理会社履歴ＩＤ（ビル）
//            + " AND   A.A_TEXT_NO         IN ( 0, 1 ) "             // テキスト管理番号
//            + " AND   A.A_SHINDAN_G       IN "                      // 診断グループ識別
//            + " (SELECT"
//            + " XF1.A_SHINDAN_G     AS  A_SHINDAN_G "
//            + " FROM "
//            + " E_SINDAN XF1 "
//            + " WHERE XF1.A_TIME  >=  TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS') "
//            + " AND   XF1.A_TIME  <=  TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS')) "
//            + " AND   A.A_SIKIBETU_FLG = 1 ";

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
    private static final String SELECT_SINDANG_INFO_SQL = "SELECT " + SINDAN_SHINDANG_IN_HINT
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
     * 診断情報リスト（警報履歴用）グループ化のSQL文です。
     */
    private static final String GROUP_SINDAN_INFO_SQL = "GROUP BY A.A_SHINDAN_G , A.A_SOTI_ID , A.A_KO_SOTI_ID";

    /**
     * 診断情報リスト（警報履歴用）並び替え用のSQL文です。
     */
    private static final String ORDER_SINDAN_INFO_SQL = " ORDER BY A.A_SHINDAN_G , A.A_SOTI_ID ,"
            + " A_SORT_KO_SOTI_ID NULLS FIRST, A_SORT_SOUCHI_NO, A.A_SINDAN_ID";

    // CWK2-0040SI4 修正終了

    // CWK2-0175PT2 追加開始
    /**
     * ＤＢタイムアウト値です。
     */
    private int queryTimeOut = NullValueConstants.INT_NULL;
    // CWK2-0175PT2 追加終了

    /**
     * <p>[概 要] システムアラーム試験検索結果の件数を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getSysAlarmTestListCount(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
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
        query.append(FROM_SYSALARM_COUNT_SQL);

        // 共通検索条件からSQLを作成します。
        // CWK2-0123SI3 修正開始
//        String allSql = commWhereSql(req, "A.A_SIKEN_YOKYU_DT", "A.A_SISNKAI_SO_CD", "A.A_XFER_ID", altSearch, false);
//        if (allSql.length() > 0) {
//            query.append(allSql);
//        }
        query.append(commWhereSql(req, "A.A_SIKEN_YOKYU_DT", "A.A_SISNKAI_SO_CD",
                                    "A.A_XFER_ID", "", altSearch, false));
        // CWK2-0123SI3 修正終了
        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());

        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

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
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("システムアラーム試験カウント:" +  bo.getResultList());
        }
        return intReturn;
    }

    /**
     * <p>[概 要] システムアラーム試験検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public List getSysAlarmTestList(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(SELECT_SYSALARM_SQL);
        // FROM句以降を設定
        query.append(FROM_SYSALARM_SQL);

        // 共通検索条件からSQLを作成します。
        // CWK2-0123SI3 修正開始
//        String allSql = commWhereSql(req, "A.A_SIKEN_YOKYU_DT", "A.A_SISNKAI_SO_CD", "A.A_XFER_ID", altSearch, false);
//        if (allSql.length() > 0) {
//            query.append(allSql);
//        }
        query.append(commWhereSql(req, "A.A_SIKEN_YOKYU_DT",
                "A.A_SISNKAI_SO_CD", "A.A_XFER_ID", "", altSearch, false));
        // CWK2-0123SI3 修正終了

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();
        List newRstList = new ArrayList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            for (int i = 0; i < resultList.size(); i++) {
                Map wkMap = (Map) resultList.get(i);
                EventHistorySrchDataBO dataBo = setDetailSrchInfo(req, wkMap);
                newRstList.add(dataBo);
            }
        }

        if (MHH.isDebug()) {
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return newRstList;
    }

    /**
     * <p>[概 要] 警報履歴検索結果の件数を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getAlarmHistoryListCount(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        int intReturn = 0;
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // SQL文を生成します。
        // CWK2-0266PT2 修正開始
//        StringBuffer query = new StringBuffer(SELECT_ALARM_HIS_COUNT_SQL);
        String selectSql = null;
        if (req.getBillId() != null) {
            selectSql = SELECT_ALARM_HIS_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_KEIHOR_N2);
        } else {
            selectSql = SELECT_ALARM_HIS_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_KEIHOR_N1);
        }
        StringBuffer query = new StringBuffer(selectSql);
        // CWK2-0266PT2 修正終了
        // FROM句以降を設定
        // v2_2-33 変更開始
        //query.append(FROM_ALARM_HIS_COUNT_SQL);
        if (req.getOutJoken() == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
            query.append(FROM_ALARM_PAIR_HIS_COUNT_SQL);
        } else {
            query.append(FROM_ALARM_HIS_COUNT_SQL);
        }
        // v2_2-33 変更終了

        // WHERE句以降を設定
        // CWK2-0123SI3 修正行
        query.append(commWhereSql(req, "A.A_KHAFU_DT", "A.A_SISNKAI_SO_CD",
                                    "A.A_SOTI_ID", "F.A_SOTIGN_CD", altSearch, true));
        setAlarmHistoryWhere(req, bo, query, altSearch);
        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        bo.setPar(altSearch.toArray());

        // データの検索を行います。
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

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
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        return intReturn;
    }

    /**
     * <p>[概 要] 警報履歴検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @param alarmFlg 警報フォーマットか
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public List getAlarmHistoryList(DBConnection conn, EventHistorySrchReqBO req, int srchCount, boolean alarmFlg)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // SQL文を生成します。
        // CWK2-0266PT2 修正開始
//        StringBuffer query = new StringBuffer(SELECT_ALARM_HIS_SQL);
        String selectSql = null;
        String fromSql = null;
        if (req.getBillId() != null) {
            selectSql = SELECT_ALARM_HIS_SQL.replaceAll(REPLACE_STRING, INDEX_E_KEIHOR_N2);
            fromSql = FROM_ALARM_HIS_SQL.replaceAll(REPLACE_STRING, INDEX_E_KEIHOR_N2);
        } else {
            selectSql = SELECT_ALARM_HIS_SQL.replaceAll(REPLACE_STRING, INDEX_E_KEIHOR_N1);
            fromSql = FROM_ALARM_HIS_SQL.replaceAll(REPLACE_STRING, INDEX_E_KEIHOR_N1);
        }

        // v2_2-33 追加開始
        if (req.getOutJoken() == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
            selectSql = selectSql + SELECT_ALARM_HIS_PAIR_SQL;
        }
        // v2_2-33 追加終了

        StringBuffer query = new StringBuffer(selectSql);
        // CWK2-0266PT2 修正終了
        setAlarmHistorySelect(req, query, alarmFlg);

        // FROM句以降を設定
        // CWK2-0266PT2 修正行
//        query.append(FROM_ALARM_HIS_SQL);
        query.append(fromSql);

        // CWK2-0123SI3 修正開始
        // 停電原因取得時の警報履歴検索条件を設定
        query.append(commWhereSql(req, "A.A_KHAFU_DT", "A.A_SISNKAI_SO_CD", "A.A_SOTI_ID", "", altSearch, false));
        setAlarmHistoryWhere(req, bo, query, altSearch);
        query.append(FROM_ALARM_HIS_TIDEN_SQL);
        // CWK2-0123SI3 修正終了

        setAlarmHistoryFrom(req, query, alarmFlg);

        // v2_2-33 変更開始
        // WHERE句以降を設定
        //query.append(WHERE_ALARM_HIS_SQL);
        if (req.getOutJoken() == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
            query.append(WHERE_ALARM_PAIR_HIS_SQL);
        } else {
            query.append(WHERE_ALARM_HIS_SQL);
        }
        // v2_2-33 変更終了

        // 故障・停電・しきい値の選択がある場合
        query.append(WHERE_SIKI_VALUE_SQL);
        // CWK2-0123SI3 修正行
        query.append(commWhereSql(req, "A.A_KHAFU_DT", "A.A_SISNKAI_SO_CD",
                                    "A.A_SOTI_ID", "F1.A_SOTIGN_CD", altSearch, true));
        setAlarmHistoryWhere(req, bo, query, altSearch);

        // ORDER BY句を設定
        query.append(" ORDER BY A_KEIHO_ID");

        // 複合フォーマットも警報確認日時を取得
        query.append(", A_KAKUNIN_MDT");
        // CWK2-0044SI4 修正行
        // 警報確認IDをソートに追加
        query.append(", A_KAKUNIN_ID");
        query.append(", A_TAIOU_ID DESC");
        // 故障・停電・しきい値の選択がある場合
        query.append(", A_KEISOKU_RID");
        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());

        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了
        altSearch = null;
        query = null;

        // 検索結果を取得します。
        int ifCnt = 0;
        List resultList = bo.getResultList();
        List newRstList = new ArrayList();

        // 時間しきい値用リスト
        List timeSikiList = new ArrayList();
        // 警報計測値用リスト
        List alarmKeisokuList = new ArrayList();
        // 警報確認用リスト
        List alarmConfirmList = new ArrayList();

        // 警報識別CD
        int keihoSibtCd = NullValueConstants.INT_NULL;
        // CWK2-0078 MA 削除開始
//        // 警報確認ID
//        int kakuninId = NullValueConstants.INT_NULL;
//        // 対応基本ID
//        int taiouId = NullValueConstants.INT_NULL;
//        // CWK2-0044SI4 修正開始
//        // 対応基本ID（計測値取得のブレイク用）
//        int breakTaiouId = NullValueConstants.INT_NULL;
//        // 警報計測ID（計測値取得のブレイク用）
//        int breakKeisokuRid = NullValueConstants.INT_NULL;
//        // 停電原因の対応基本ID
//        int teidenTaiouId = NullValueConstants.INT_NULL;
        // CWK2-0078 MA 削除終了
        // CWK2-0044SI4 修正終了
        // 停電原因
        String teidenGein = STR_NULL;
        // CWK2-0078 MA 削除開始
//        // CWK2-0044SI4 修正行
//        // 警報計測値履歴ID
//        int keisokuRid = NullValueConstants.INT_NULL;
        // CWK2-0078 MA 削除終了

        // CWK2-0078 MA 追加開始
        // 警報確認ID
        long kakuninId = NullValueConstants.LONG_NULL;
        // 対応基本ID
        long taiouId = NullValueConstants.LONG_NULL;
        // 警報計測履歴ID
        long keisokuRid = NullValueConstants.LONG_NULL;
        // 対応基本ID（計測値取得のブレイク用）
        long breakTaiouId = NullValueConstants.LONG_NULL;
        // 警報計測履歴ID（計測値取得のブレイク用）
        long breakKeisokuRid = NullValueConstants.LONG_NULL;
        // 停電原因の対応基本ID
        long teidenTaiouId = NullValueConstants.LONG_NULL;
        // CWK2-0078 MA 追加終了

        // 警報計測値用フラグ
        boolean alarmKeisokuFlg = true;
        // CWK2-0044SI4 修正行
        // 警報確認用フラグ
        boolean alarmKakuninFlg = true;

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            for (int i = 0; i < resultList.size(); i++) {
                Map wkMap = (Map) resultList.get(i);
                // 警報識別CD
                keihoSibtCd = transObj2Int(wkMap.get("A_KEIHO_SIBT_CD"));

                // 先の値取得用
                ifCnt = i + 1;

                // 最後の場合
                if (ifCnt >= resultList.size()) {
                    EventHistorySrchDataBO dataBo = getDataBo(req, wkMap);

                    // しきい値
                    if (wkMap.get("A_KEIHO_ID_L") != null
                            && keihoSibtCd == KeihoSibtCdConstants.TIME_THRESHOLD) {
                        // 時間しきい値
                        timeSikiList.add(getTimeSikiBo(wkMap));
                        dataBo.setMeasValInfoList(timeSikiList);
                    }
                    if (alarmKeisokuFlg) {
                        if (wkMap.get("A_KEISOKU_RID") != null
                                && (keihoSibtCd != KeihoSibtCdConstants.TIME_THRESHOLD)) {
                            // 警報計測値
                            alarmKeisokuList.add(getAlarmKeisokuBo(wkMap));
                        }
                    }
                    if (!alarmKeisokuList.isEmpty()) {
                        dataBo.setMeasValInfoList(alarmKeisokuList);
                    }

                    // 警報確認
                    // CWK2-0044SI4 修正行
                    if (alarmKakuninFlg) {
                        if (wkMap.get("A_KAKUNIN_ID") != null
                                // CWK2-0044SI4 修正行
                                // && kakuninId != transObj2Int(wkMap.get("A_KAKUNIN_ID"))
                                    && alarmConfirmList.size() < KEIHO_MAX_COMP_COUNT) {
                            alarmConfirmList.add(getAlarmConfirmBo(wkMap));
                        }
                    // CWK2-0044SI4 修正行
                    }
                    if (!alarmConfirmList.isEmpty()) {
                        dataBo.setAlarmConfirmInfoList(alarmConfirmList);
                    }

                    // 停電原因
                    // CWK2-0044SI4 修正行
                    //if (wkMap.get("A_TIDEN_GEIN_CD_T") != null
                    //        && transObj2Int(wkMap.get("A_TAIOU_ID")) > taiouId) {
                    if (wkMap.get("A_TIDEN_GEIN_CD_T") != null
                            // CWK2-0078 MA 修正行
//                            && transObj2Int(wkMap.get("A_TAIOU_ID")) > teidenTaiouId) {
                            && transObj2Long(wkMap.get("A_TAIOU_ID")) > teidenTaiouId) {
                        dataBo.setTidenGein((String) wkMap.get("A_TIDEN_GEIN"));
                    } else {
                        dataBo.setTidenGein(teidenGein);
                    }

                    // v2_2-33 追加開始
                    if (req.getOutJoken() == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
                        setRecvData(dataBo, wkMap);
                    }
                    // v2_2-33 追加終了

                    // 警報パターンがＮＵＬＬの場合は検索結果から削除する
                    if (dataBo.getAlarmPattern() != NullValueConstants.INT_NULL) {
                        newRstList.add(dataBo);
                    }
                } else {

                    // CWK2-0044SI4 修正行
                    // CWK2-0078 MA 修正開始
//                    taiouId = transObj2Int(wkMap.get("A_TAIOU_ID"));
//                    kakuninId = transObj2Int(wkMap.get("A_KAKUNIN_ID"));
//                    keisokuRid = transObj2Int(wkMap.get("A_KEISOKU_RID"));
                    taiouId = transObj2Long(wkMap.get("A_TAIOU_ID"));
                    kakuninId = transObj2Long(wkMap.get("A_KAKUNIN_ID"));
                    keisokuRid = transObj2Long(wkMap.get("A_KEISOKU_RID"));
                    // CWK2-0078 MA 修正終了

                    // 警報計測値
                    if (alarmKeisokuFlg) {
                        if (wkMap.get("A_KEISOKU_RID") != null
                                && keihoSibtCd != KeihoSibtCdConstants.TIME_THRESHOLD) {
                            alarmKeisokuList.add(getAlarmKeisokuBo(wkMap));
                        }
                    }

                    // 警報確認
                    // CWK2-0044SI4 修正行
                    if (alarmKakuninFlg) {
                        if (wkMap.get("A_KAKUNIN_ID") != null
                                // CWK2-0044SI4 修正行
                                // && kakuninId != transObj2Int(wkMap.get("A_KAKUNIN_ID"))
                                && alarmConfirmList.size() < KEIHO_MAX_COMP_COUNT) {
                            alarmConfirmList.add(getAlarmConfirmBo(wkMap));
                            // CWK2-0044SI4 修正開始
                            // kakuninId = transObj2Int(wkMap.get("A_KAKUNIN_ID"));
                            breakTaiouId = taiouId;         // 対応基本ID（警報計測値取得用）
                            breakKeisokuRid = keisokuRid;   // 計測値履歴ID（警報計測値取得用）
                            // CWK2-0044SI4 修正終了
                        }
                    // CWK2-0044SI4 修正行
                    }

                    // 停電原因
                    // CWK2-0044SI4 修正行
                    //if (wkMap.get("A_TIDEN_GEIN_CD_T") != null
                    //        && transObj2Int(wkMap.get("A_TAIOU_ID")) > taiouId) {
                    if (wkMap.get("A_TIDEN_GEIN_CD_T") != null
                            // CWK2-0078 MA 修正行
//                            && transObj2Int(wkMap.get("A_TAIOU_ID")) > teidenTaiouId) {
                            && transObj2Long(wkMap.get("A_TAIOU_ID")) > teidenTaiouId) {
                        teidenGein = (String) wkMap.get("A_TIDEN_GEIN");
                        // CWK2-0044SI4 修正行
                        //taiouId = transObj2Int(wkMap.get("A_TAIOU_ID"));
                        // CWK2-0078 MA 修正行
//                        teidenTaiouId = transObj2Int(wkMap.get("A_TAIOU_ID"));
                        teidenTaiouId = transObj2Long(wkMap.get("A_TAIOU_ID"));
                    }

                    // 警報ID
                    Object keihoId = wkMap.get("A_KEIHO_ID");
                    Map wkMap2 = (Map) resultList.get(ifCnt);

                    if (!keihoId.equals(wkMap2.get("A_KEIHO_ID"))) {
                        EventHistorySrchDataBO dataBo = getDataBo(req, wkMap);

                        if (wkMap.get("A_KEIHO_ID_L") != null
                                && keihoSibtCd == KeihoSibtCdConstants.TIME_THRESHOLD) {
                            // 時間しきい値
                            timeSikiList.add(getTimeSikiBo(wkMap));
                            dataBo.setMeasValInfoList(timeSikiList);
                            timeSikiList = new ArrayList();
                        }
                        if (!alarmKeisokuList.isEmpty()) {
                            dataBo.setMeasValInfoList(alarmKeisokuList);
                            alarmKeisokuList = new ArrayList();
                        }
                        if (!alarmConfirmList.isEmpty()) {
                            dataBo.setAlarmConfirmInfoList(alarmConfirmList);
                            alarmConfirmList = new ArrayList();
                        }
                        dataBo.setTidenGein(teidenGein);

                        // CWK2-0078 MA 修正開始
//                        taiouId = NullValueConstants.INT_NULL;
//                        kakuninId = NullValueConstants.INT_NULL;
                        taiouId = NullValueConstants.LONG_NULL;
                        kakuninId = NullValueConstants.LONG_NULL;
                        // CWK2-0078 MA 修正終了
                        teidenGein = STR_NULL;
                        alarmKeisokuFlg = true;
                        // CWK2-0044SI4 修正行
                        alarmKakuninFlg = true;
                        // CWK2-0044SI4 修正開始
                        // CWK2-0078 MA 修正開始
//                        breakTaiouId = NullValueConstants.INT_NULL;
//                        breakKeisokuRid = NullValueConstants.INT_NULL;
                        breakTaiouId = NullValueConstants.LONG_NULL;
                        breakKeisokuRid = NullValueConstants.LONG_NULL;
                        // CWK2-0078 MA 修正終了
                        // CWK2-0044SI4 修正終了

                        // v2_2-33 追加開始
                        if (req.getOutJoken() == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
                            setRecvData(dataBo, wkMap);
                        }
                        // v2_2-33 追加終了

                        // 警報パターンがＮＵＬＬの場合は検索結果から削除する
                        if (dataBo.getAlarmPattern() != NullValueConstants.INT_NULL) {
                            newRstList.add(dataBo);
                        }

                        // CWK2-0044SI4 修正開始
//                    } else if (taiouId != transObj2Int(wkMap2.get("A_TAIOU_ID"))
//                            || (kakuninId != transObj2Int(wkMap2.get("A_KAKUNIN_ID")))) {
//                        alarmKeisokuFlg = false;
//                    // CWK2-0044SI4 修正行
//                    } else if (keisokuRid != transObj2Int(wkMap.get("A_KEISOKU_RID"))
//                            || taiouId != transObj2Int(wkMap2.get("A_TAIOU_ID"))) {
//                        alarmKakuninFlg = false;
                    } else {
                        // 警報計測値
                        // CWK2-0078 MA 修正開始
//                        if (taiouId != transObj2Int(wkMap2.get("A_TAIOU_ID"))
//                                || (kakuninId != transObj2Int(wkMap2.get("A_KAKUNIN_ID")))) {
                        if (taiouId != transObj2Long(wkMap2.get("A_TAIOU_ID"))
                                || (kakuninId != transObj2Long(wkMap2.get("A_KAKUNIN_ID")))) {
                        // CWK2-0078 MA 修正終了
                            alarmKeisokuFlg = false;
                        }
                        // 警報確認
                        // CWK2-0078 MA 修正開始
//                        if (breakKeisokuRid != transObj2Int(wkMap2.get("A_KEISOKU_RID"))
//                                || breakTaiouId != transObj2Int(wkMap2.get("A_TAIOU_ID"))) {
                        if (breakKeisokuRid != transObj2Long(wkMap2.get("A_KEISOKU_RID"))
                                || breakTaiouId != transObj2Long(wkMap2.get("A_TAIOU_ID"))) {
                        // CWK2-0078 MA 修正終了
                            alarmKakuninFlg = false;
                        } else {
                            alarmKakuninFlg = true;
                        }
                        // CWK2-0044SI4 修正終了
                    }
                }
            }
        }

        if (MHH.isDebug()) {
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);

        }

        return newRstList;
    }

    /**
     * <p>[概 要] DBから取得した復旧データを設定するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-33 追加</p>
     * @param dataBo データBO
     * @param wkMap  取得データ
     */
    private void setRecvData(EventHistorySrchDataBO dataBo, Map wkMap) {
        //復旧日時を設定します。
        dataBo.setHukuDt(transObj2Tms(wkMap.get("A_RECV_DT")));
        //警報復旧識別を設定します。
        dataBo.setKeihodtFuSbt(transObj2Int(wkMap.get("A_KEIHODT_FU_SBT")));
        //警報ＩＤを設定します。
        dataBo.setKeihoIdRecv(transObj2Long(wkMap.get("A_KEIHO_ID_RECV")));
        //ユニット数を設定します。
        dataBo.setUnitSuRecv(transObj2Int(wkMap.get("A_UNIT_SU_RECV")));
        //発生復旧フラグを設定します。
        dataBo.setHeHuFlgRecv(transObj2Int(wkMap.get("A_HE_HU_FLG_RECV")));
        //新設中試験モードフラグを設定します。
        dataBo.setSinsetuFlgRecv(transObj2Int(wkMap.get("A_SINSETU_FLG_RECV")));
        //停電マスクフラグを設定します。
        dataBo.setTidenmskFlgRecv(transObj2Int(wkMap.get("A_TIDENMSK_FLG_RECV")));
        //停電マスク中フラグを設定します。
        dataBo.setTidenmskcFlgRecv(transObj2Int(wkMap.get("A_TIDENMSKC_FLG_RECV")));
        //警報マスクフラグを設定します。
        dataBo.setKeihoMskFlgRecv(transObj2Int(wkMap.get("A_KEIHO_MSK_FLG_RECV")));
        //警報マスク中フラグを設定します。
        dataBo.setKeihoMskcFlgRecv(transObj2Int(wkMap.get("A_KEIHO_MSK_FLGC_RECV")));
        //Ｂ系マスク中フラグを設定します。
        dataBo.setBkeiFlgRecv(transObj2Int(wkMap.get("A_BKEI_FLG_RECV")));
        //ＲＥ試験中フラグを設定します。
        dataBo.setResikenFlgRecv(transObj2Int(wkMap.get("A_RESIKEN_FLG_RECV")));
        //装置試験中フラグを設定します。
        dataBo.setSikenFlgRecv(transObj2Int(wkMap.get("A_SIKEN_FLG_RECV")));
        //遠隔地試験フラグを設定します。
        dataBo.setEnsikenFlgRecv(transObj2Int(wkMap.get("A_ENSIKEN_FLG_RECV")));
        //通信以上マスク中フラグを設定します。
        dataBo.setTushincFlgRecv(transObj2Int(wkMap.get("A_TUSHINC_FLG_RECV")));
        //放電マスク中フラグを設定します。
        dataBo.setHoudenFlgRecv(transObj2Int(wkMap.get("A_HOUDEN_FLG_RECV")));
        //診断グループ識別を設定します。
        dataBo.setShindanGRecv((String) wkMap.get("A_SHINDAN_G_RECV"));
        //警報測定値グループＩＤを設定します。
        dataBo.setKeisokuGidRecv(transObj2Long(wkMap.get("A_KEISOKU_GID_RECV")));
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

        // CWK2-0123SI3 修正開始
//        // 共通検索条件からSQLを作成します。
//        String allSql = commWhereSql(req, "A.A_KHAFU_DT", "A.A_SISNKAI_SO_CD", "A.A_SOTI_ID", altSearch, true);
//        if (allSql.length() > 0) {
//            query.append(allSql);
//        }
        // CWK2-0123SI3 修正終了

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

            // v2_2-33 変更開始
            // 故障小区分を取得します。
            // String skiScd = req.getSikiSrchType();
            int trlScd = new Integer(req.getTroubleSrchType()).intValue();

//            if (trlScd != null && trlScd.length() > 0) {
//                if (trlScd.equals(EventHistorySrchTeisuuBO.IMPORTANT)) {
//                    // SMJ
//                    wq.append(" AND (A.A_KEIHOUSBT_CD = ? )");
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.SMJ));
//                } else if (trlScd.equals(EventHistorySrchTeisuuBO.MJ)) {
//                    // MJ
//                    wq.append(" AND (A.A_KEIHOUSBT_CD = ? )");
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.MJ));
//                } else if (trlScd.equals(EventHistorySrchTeisuuBO.MN)) {
//                    // MN
//                    wq.append(" AND (A.A_KEIHOUSBT_CD = ? )");
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.MN));
//                } else if (trlScd.equals(EventHistorySrchTeisuuBO.ST)) {
//                    // ST
//                    wq.append(" AND (A.A_KEIHOUSBT_CD = ? )");
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.ST));
//                } else if (trlScd.equals(EventHistorySrchTeisuuBO.US)) {
//                    // US
//                    wq.append(" AND (A.A_KEIHOUSBT_CD = ? )");
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.US));
//                } else if (trlScd.equals(EventHistorySrchTeisuuBO.MJ_UP)) {
//                    // MJ以上
//                    wq.append(" AND A.A_KEIHOUSBT_CD IN (?, ?)");
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.SMJ));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.MJ));
//                } else if (trlScd.equals(EventHistorySrchTeisuuBO.MN_UP)) {
//                    // MN以上
//                    wq.append(" AND A.A_KEIHOUSBT_CD IN (?, ?, ?)");
//                   altSearch.add(transInt2Integer(KeihouSbtCdConstants.SMJ));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.MJ));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.MN));
//                } else if (trlScd.equals(EventHistorySrchTeisuuBO.ST_UP)) {
//                    // ST以上
//                    wq.append(" AND A.A_KEIHOUSBT_CD IN (?, ?, ?, ?)");
//                   altSearch.add(transInt2Integer(KeihouSbtCdConstants.SMJ));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.MJ));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.MN));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.ST));
//                } else if (trlScd.equals(EventHistorySrchTeisuuBO.US_UP)) {
//                    // US以上
//                    wq.append(" AND A.A_KEIHOUSBT_CD IN (?, ?, ?, ?, ?)");
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.SMJ));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.MJ));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.MN));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.ST));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.US));
//                }
//            } else {
//                // 故障小区分が設定されていない場合
//                wq.append(" AND A.A_KEIHOUSBT_CD IN (?, ?, ?, ?, ?)");
//                altSearch.add(transInt2Integer(KeihouSbtCdConstants.SMJ));
//                altSearch.add(transInt2Integer(KeihouSbtCdConstants.MJ));
//                altSearch.add(transInt2Integer(KeihouSbtCdConstants.MN));
//                altSearch.add(transInt2Integer(KeihouSbtCdConstants.ST));
//                altSearch.add(transInt2Integer(KeihouSbtCdConstants.US));
//            }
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
            // v2_2-33 変更終了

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
            // CW22-0263SI 削除開始
            //wq.append(" A.A_KEIHO_SIBT_CD = ?");
            //altSearch.add(transInt2Integer(KeihoSibtCdConstants.CHANGE_GROUND));
            // CW22-0263SI 削除終了

            // M系・簡易RE識別フラグ条件
            // CW22-0263SI 変更行
            //wq.append(" AND A.A_MB_FLG = ? ");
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

            // v2_2-33 変更開始
            // 閾値小区分を取得します。
//            String skiScd = req.getSikiSrchType();
            int skiScd = new Integer(req.getSikiSrchType()).intValue();

//            if (skiScd != null && skiScd.length() > 0) {
//                if (skiScd.equals(EventHistorySrchTeisuuBO.IMPORTANT)) {
//                    // SMJ
//                    wq.append(" AND (A.A_KEIHOUSBT_CD = ?)");
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.SMJ));
//                } else if (skiScd.equals(EventHistorySrchTeisuuBO.MJ)) {
//                    // MJ
//                    wq.append(" AND (A.A_KEIHOUSBT_CD = ?)");
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.MJ));
//                } else if (skiScd.equals(EventHistorySrchTeisuuBO.MN)) {
//                    // MN
//                    wq.append(" AND (A.A_KEIHOUSBT_CD = ?)");
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.MN));
//                } else if (skiScd.equals(EventHistorySrchTeisuuBO.ST)) {
//                    // ST
//                    wq.append(" AND (A.A_KEIHOUSBT_CD = ?)");
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.ST));
//                } else if (skiScd.equals(EventHistorySrchTeisuuBO.US)) {
//                    // US
//                    wq.append(" AND (A.A_KEIHOUSBT_CD = ?)");
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.US));
//                } else if (skiScd.equals(EventHistorySrchTeisuuBO.MJ_UP)) {
//                    // MJ以上
//                    wq.append(" AND A.A_KEIHOUSBT_CD IN (?, ?)");
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.SMJ));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.MJ));
//                } else if (skiScd.equals(EventHistorySrchTeisuuBO.MN_UP)) {
//                    // MN以上
//                    wq.append(" AND A.A_KEIHOUSBT_CD IN (?, ?, ?)");
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.SMJ));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.MJ));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.MN));
//                } else if (skiScd.equals(EventHistorySrchTeisuuBO.ST_UP)) {
//                    // ST以上
//                    wq.append(" AND A.A_KEIHOUSBT_CD IN (?, ?, ?, ?)");
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.SMJ));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.MJ));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.MN));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.ST));
//                } else if (skiScd.equals(EventHistorySrchTeisuuBO.US_UP)) {
//                    // US以上
//                    wq.append(" AND A.A_KEIHOUSBT_CD IN (?, ?, ?, ?, ?)");
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.SMJ));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.MJ));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.MN));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.ST));
//                    altSearch.add(transInt2Integer(KeihouSbtCdConstants.US));
//                }
//            } else {
//                // 閾値小区分が設定されていない場合
//                wq.append(" AND A.A_KEIHOUSBT_CD IN (?, ?, ?, ?, ?)");
//                altSearch.add(transInt2Integer(KeihouSbtCdConstants.SMJ));
//                altSearch.add(transInt2Integer(KeihouSbtCdConstants.MJ));
//                altSearch.add(transInt2Integer(KeihouSbtCdConstants.MN));
//                altSearch.add(transInt2Integer(KeihouSbtCdConstants.ST));
//                altSearch.add(transInt2Integer(KeihouSbtCdConstants.US));
//            }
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
            // v2_2-33 変更終了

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
//            wq.append(" (A.A_RESIKEN_FLG = ? OR A.A_SIKEN_FLG = ?) ");
            // CWK2-0316PT 修正開始
//            wq.append(" A.A_RESIKEN_FLG = ?");
//            altSearch.add(transInt2Integer(ReSikenFlgConstants.FLAG_ON));
            wq.append("((A.A_KEIHOUSBT_CD = ?) OR (A.A_KEIHOUSBT_CD = ?))");
            altSearch.add(transInt2Integer(KeihouSbtCdConstants.RE_TESTING));
            altSearch.add(transInt2Integer(KeihouSbtCdConstants.DT));
            // CWK2-0316PT 修正終了
//            altSearch.add(transInt2Integer(SikenFlgConstants.FLAG_ON));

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
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getSindanInfoListCount(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        int intReturn = 0;
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // CWK2-0040SI4 修正開始
//        StringBuffer query = new StringBuffer(SELECT_SINDAN_INFO_COUNT_SQL);
//        // WHERE句を設定
//        setSindanInfoWhere(req, bo, query, altSearch);
//        // 件数制御
//        query.append(WHERE_ROWNUM_SQL);

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(SELECT_SINDAN_INFO_COUNT_SQL);
        query.append(FROM_SINDAN_INFO_SQL2);    // 診断グループ識別用IN句
        // CWK2-0266PT2 修正開始
//        query.append(SELECT_SINDANG_INFO_SQL);  // 診断グループ識別取得SQL
        String selectSubSql = null;
        if (req.getBillId() != null) {
            selectSubSql = SELECT_SINDANG_INFO_SQL.replaceAll(REPLACE_STRING, INDEX_E_SINDAN_N4);
        } else {
            selectSubSql = SELECT_SINDANG_INFO_SQL.replaceAll(REPLACE_STRING, INDEX_E_SINDAN_N1);
        }
        query.append(selectSubSql);  // 診断グループ識別取得SQL
        // CWK2-0266PT2 修正終了
        // WHERE句を設定
        setSindanInfoWhere(req, bo, query, "IN", altSearch, true);
        query.append(")");
        // WHERE句を設定
        setSindanInfoWhere(req, bo, query, "", altSearch, false);
        query.append(GROUP_SINDAN_INFO_SQL);
        // CWK2-0040SI4 修正終了
        query.append(")");

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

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
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        return intReturn;
    }

    /**
     * <p>[概 要] 診断情報(警報履歴用)検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public List getSindanInfoList(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // CWK2-0040SI4 修正開始
//        // SQL文を生成します。
//        StringBuffer query = new StringBuffer(SELECT_SINDAN_INFO_SQL);
//        // FROM句以降を設定
//        query.append(FROM_SINDAN_INFO_SQL);
//        // WHERE句を設定
//        setSindanInfoWhere(req, bo, query, altSearch);

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(SELECT_SINDAN_INFO_SQL);
        // FROM句以降を設定
        query.append(FROM_SINDAN_INFO_SQL);
        query.append(FROM_SINDAN_INFO_SQL2);    // 診断グループ識別用IN句
        // CWK2-0266PT2 修正開始
//        query.append(SELECT_SINDANG_INFO_SQL);  // 診断グループ識別取得SQL
        String selectSubSql = null;
        if (req.getBillId() != null) {
            selectSubSql = SELECT_SINDANG_INFO_SQL.replaceAll(REPLACE_STRING, INDEX_E_SINDAN_N4);
        } else {
            selectSubSql = SELECT_SINDANG_INFO_SQL.replaceAll(REPLACE_STRING, INDEX_E_SINDAN_N1);
        }
        query.append(selectSubSql);  // 診断グループ識別取得SQL
        // CWK2-0266PT2 修正終了
        setSindanInfoWhere(req, bo, query, "IN", altSearch, true);
        query.append(")");
        query.append(FROM_SINDAN_INFO_SQL3);
        // WHERE句を設定
        setSindanInfoWhere(req, bo, query, "", altSearch, false);
        query.append(ORDER_SINDAN_INFO_SQL);
        // CWK2-0040SI4 修正終了

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            // CWK2-0175MA 修正行
//            select_event(conn, bo);
            selectSindan(conn, bo);
        } else {
            // CWK2-0175MA 修正行
//            select_event(conn, bo, queryTimeOut);
            selectSindan(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

        altSearch = null;
        query = null;

        // CWK2-0040SI4 修正開始
        int endCount = 0;
        String strShindanG = STR_NULL;      // 診断グループ識別
        String strSotiId   = STR_NULL;      // 監視装置ＩＤ
        String strKoSotiId = STR_NULL;      // 子監視装置ＩＤ
        List sindan2List   = null;          // 診断情報２格納用
        List errorCdList   = null;          // エラーコード格納用
        List msgNyuList    = null;          // メッセージ内容格納用
        EventHistorySrchDataBO dataBo = null;
        // CWK2-0040SI4 修正終了

        // 検索結果を取得します。
        List resultList = bo.getResultList();
        List newRstList = new ArrayList();

        // 最終カウント
        endCount = resultList.size() - 1;

        // データを編集します。
        if (resultList != null) {
            for (int i = 0; i < resultList.size(); i++) {
                Map wkMap = (Map) resultList.get(i);
                // CWK2-0040SI4 修正開始
//                // 監視装置ビューから取得した値を編集します。
//                EventHistorySrchDataBO dataBo = getSindanInfoDataBo(req, wkMap);
//                newRstList.add(dataBo);

                // 最後レコードの場合
                if (i >= endCount) {
                    // 診断グループ識別、監視装置ＩＤ、子監視装置ＩＤのいずれかが異なる場合
                    if (!strShindanG.equals(wkMap.get("A_SHINDAN_G"))
                        || !strSotiId.equals(wkMap.get("A_SOTI_ID"))
                        || !isEquals(strKoSotiId, (String)wkMap.get("A_KO_SOTI_ID"))) {

                        // 総数が１件で無い場合
                        if (resultList.size() != 1) {
                            // 蓄積した診断情報２を格納
                            dataBo.setSindan2(sindan2List);
                            dataBo.setErrorCdList(errorCdList);
                            dataBo.setMessageNyuList(msgNyuList);
                            // 結果の格納
                            newRstList.add(dataBo);
                        }

                        dataBo = getSindanInfoDataBo(req, wkMap);

                        sindan2List = new ArrayList();
                        errorCdList = new ArrayList();
                        msgNyuList  = new ArrayList();
                    }

                    // 診断情報２を蓄積
                    if (wkMap.get("A_SINDAN2") != null) {
                        sindan2List.add(wkMap.get("A_SINDAN2"));
                    } else {
                        if (wkMap.get("A_ERROR_CD") != null) {
                            sindan2List.add("");
                        }
                    }
                    // エラーコード、メッセージ内容を蓄積
                    if (wkMap.get("A_ERROR_CD") != null) {
                        errorCdList.add(wkMap.get("A_ERROR_CD"));
                        msgNyuList.add(wkMap.get("A_MESSAGE_NYU"));
                    } else {
                        errorCdList.add("");
                        msgNyuList.add("");
                    }

                    // 蓄積した診断情報２を格納
                    dataBo.setSindan2(sindan2List);
                    dataBo.setErrorCdList(errorCdList);
                    dataBo.setMessageNyuList(msgNyuList);

                    // 結果の格納
                    newRstList.add(dataBo);

                // １件目の場合
                } else if (i == 0) {

                    dataBo = getSindanInfoDataBo(req, wkMap);

                    sindan2List = new ArrayList();
                    errorCdList = new ArrayList();
                    msgNyuList  = new ArrayList();

                    // 診断情報２を蓄積
                    if (wkMap.get("A_SINDAN2") != null) {
                        sindan2List.add(wkMap.get("A_SINDAN2"));
                    } else {
                        if (wkMap.get("A_ERROR_CD") != null) {
                            sindan2List.add("");
                        }
                    }
                    // エラーコード、メッセージ内容を蓄積
                    if (wkMap.get("A_ERROR_CD") != null) {
                        errorCdList.add(wkMap.get("A_ERROR_CD"));
                        msgNyuList.add(wkMap.get("A_MESSAGE_NYU"));
                    } else {
                        errorCdList.add("");
                        msgNyuList.add("");
                    }

                    // 比較用の値を設定
                    strShindanG = (String)wkMap.get("A_SHINDAN_G");
                    strSotiId   = (String)wkMap.get("A_SOTI_ID");
                    strKoSotiId = (String)wkMap.get("A_KO_SOTI_ID");

                } else {

                    // 診断グループ識別、監視装置ＩＤ、子監視装置ＩＤのいずれかが異なる場合
                    if (!strShindanG.equals(wkMap.get("A_SHINDAN_G"))
                        || !strSotiId.equals(wkMap.get("A_SOTI_ID"))
                        || !isEquals(strKoSotiId, (String)wkMap.get("A_KO_SOTI_ID"))) {

                        // 蓄積した診断情報２を格納
                        dataBo.setSindan2(sindan2List);
                        dataBo.setErrorCdList(errorCdList);
                        dataBo.setMessageNyuList(msgNyuList);
                        // 結果の格納
                        newRstList.add(dataBo);

                        dataBo = getSindanInfoDataBo(req, wkMap);

                        // 比較用の値を設定
                        strShindanG = (String)wkMap.get("A_SHINDAN_G");
                        strSotiId   = (String)wkMap.get("A_SOTI_ID");
                        strKoSotiId = (String)wkMap.get("A_KO_SOTI_ID");
                        sindan2List = new ArrayList();
                        errorCdList = new ArrayList();
                        msgNyuList  = new ArrayList();
                    }

                    // 診断情報２を蓄積
                    if (wkMap.get("A_SINDAN2") != null) {
                        sindan2List.add(wkMap.get("A_SINDAN2"));
                    } else {
                        if (wkMap.get("A_ERROR_CD") != null) {
                            sindan2List.add("");
                        }
                    }
                    // エラーコード、メッセージ内容を蓄積
                    if (wkMap.get("A_ERROR_CD") != null) {
                        errorCdList.add(wkMap.get("A_ERROR_CD"));
                        msgNyuList.add(wkMap.get("A_MESSAGE_NYU"));
                    } else {
                        errorCdList.add("");
                        msgNyuList.add("");
                    }
                }
                // CWK2-0040SI4 修正終了
            }
        }
        if (MHH.isDebug()) {
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return newRstList;
    }

    /**
     * <p>[概 要] 文字列が同じであるか判断するメソッドです。</p>
     * <p>[詳 細] 比較文字列がNullの場合も同じとして判断します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strA 比較文字列
     * @param strB 比較文字列
     * @return 比較結果 同じ場合 true、違う場合 false
     */
    public boolean isEquals(String strA, String strB) {

        if (strA == null || strB == null) {
            if (strA == null && strB == null) {
                return true;
            }
            return false;
        }
        if (strA.equals(strB)) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 操作履歴検索結果の件数を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getEventHistoryListCount(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        int intReturn = 0;
        ArrayList altSearch = new ArrayList();
        SComDBAccessBO bo = new SComDBAccessBO();

        // SQL文を生成します。
        // CWK2-0266PT2 修正開始
//        StringBuffer query = new StringBuffer(SELECT_EVENT_HIS_COUNT_SQL);
        String selectSql = null;
        if (req.getBillId() != null) {
            selectSql = SELECT_EVENT_HIS_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_EVENT_N2);
        } else {
            selectSql = SELECT_EVENT_HIS_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_EVENT_N1);
        }
        StringBuffer query = new StringBuffer(selectSql);
        // CWK2-0266PT2 修正終了
        // FROM句以降を設定
        query.append(FROM_EVENT_HIS_COUNT_SQL);

        // 共通検索条件からSQLを作成します。
        // CWK2-0123SI3 修正開始
//        String allSql = commWhereSql(req, "A.A_EVENT_DT", "A.A_SISNKAI_SOTA_CD", "A.A_SOTI_ID", altSearch, true);
//        if (allSql.length() > 0) {
//            query.append(allSql);
//        }
        query.append(commWhereSql(req, "A.A_EVENT_DT", "A.A_SISNKAI_SOTA_CD",
                                    "A.A_SOTI_ID", "F.A_SOTIGN_CD", altSearch, true));
        // CWK2-0123SI3 修正終了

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
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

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
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("操作履歴カウント:" +  bo.getResultList());
        }
        return intReturn;
    }

    /**
     * <p>[概 要] 操作履歴検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @param srchCount 検索制限件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public List getEventHistoryList(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("操作履歴検索");
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // SQL文を生成します。
        // CWK2-0266PT2 修正開始
//        StringBuffer query = new StringBuffer(SELECT_EVENT_HIS_SQL);
        String selectSql = null;
        if (req.getBillId() != null) {
            selectSql = SELECT_EVENT_HIS_SQL.replaceAll(REPLACE_STRING, INDEX_E_EVENT_N2);
        } else {
            selectSql = SELECT_EVENT_HIS_SQL.replaceAll(REPLACE_STRING, INDEX_E_EVENT_N1);
        }
        StringBuffer query = new StringBuffer(selectSql);
        // CWK2-0266PT2 修正終了
        // FROM句以降を設定
        query.append(FROM_EVENT_HIS_SQL);

        // 共通検索条件からSQLを作成します。
        // CWK2-0123SI3 修正開始
//        String allSql = commWhereSql(req, "A.A_EVENT_DT", "A.A_SISNKAI_SOTA_CD", "A.A_SOTI_ID", altSearch, true);
//        if (allSql.length() > 0) {
//            query.append(allSql);
//        }
        query.append(commWhereSql(req, "A.A_EVENT_DT", "A.A_SISNKAI_SOTA_CD",
                                    "A.A_SOTI_ID", "F1.A_SOTIGN_CD", altSearch, true));
        // CWK2-0123SI3 修正開始

        // Where文を生成します。
        StringBuffer wq = new StringBuffer();

        // イベント種別ＣＤ検索条件を追加
        String eventType = req.getEventSrchType();
        if (eventType != null && eventType.length() > 0) {
            if (eventType.equals(EventHistorySrchTeisuuBO.FUNC_START)) {
                // 機能起動
                // イベント種別ＣＤ＝００００１
                wq.append(" AND A.A_EVENT_SBT = ?");
                altSearch.add(FUNC_START_EVENT_SBT);
            } else if (eventType.equals(EventHistorySrchTeisuuBO.DATA_OPERA)) {
                // データ操作
                // イベント種別ＣＤ＝００００２
                wq.append(" AND A.A_EVENT_SBT = ?");
                altSearch.add(DATA_OPERA_EVENT_SBT);
            } else if (eventType.equals(EventHistorySrchTeisuuBO.ALARM_CONFIRM_M)) {
                // 警報確認
                // イベント種別ＣＤ＝００００３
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

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();
        List newRstList = new ArrayList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            for (int i = 0; i < resultList.size(); i++) {
                Map wkMap = (Map) resultList.get(i);
                EventHistorySrchDataBO dataBo = setDetailSrchInfo(req, wkMap);
                setEventDetailSrchInfo(req, wkMap, dataBo);
                newRstList.add(dataBo);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("操作履歴検索結果：" + bo.toString());
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return newRstList;
    }

    /**
     * <p>[概 要] アラーム通知検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getAlarmeNotificationListCount(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {

        // CWK2-0030MA 修正開始
//        if (MHH.isDebug()) {
//            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
//        }
//
//        int intReturn = 0;
//        SComDBAccessBO bo = new SComDBAccessBO();
//        ArrayList altSearch = new ArrayList();
//
//        // SQL文を生成します。
//        StringBuffer query = new StringBuffer(SELECT_SUPPORT_ALARM_COUNT_SQL);
//
//        // 共通検索条件を追加
//        SimpleDateFormat sdfTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//        // イベント開始日時
//        query.append(" AND ").append("A.A_EVENT_DT").append(" >= TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS')");
//        altSearch.add(sdfTime.format(new Date(req.getStartDt().getTime())));
//        // イベント終了日時
//        query.append(" AND ").append("A.A_EVENT_DT").append(" <= TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS')");
//        altSearch.add(sdfTime.format(new Date(req.getOverDt().getTime())));
//
//        // 件数制御
//        query.append(WHERE_ROWNUM_SQL);
//
//        // データの検索を行います。
//        bo.setPar(altSearch.toArray());
//        bo.setSql(query.toString());
//        // CWK2-0175PT2 修正開始
////        select_event(conn, bo);
//        if (queryTimeOut == NullValueConstants.INT_NULL) {
//            select_event(conn, bo);
//        } else {
//            select_event(conn, bo, queryTimeOut);
//        }
//        // CWK2-0175PT2 修正終了
//
//        altSearch = null;
//        query = null;
//
//        // 検索結果を取得します。
//        List resultList = bo.getResultList();
//
//        // データを編集します。
//        if (resultList != null && !resultList.isEmpty()) {
//            Map wkMap = (Map) resultList.get(0);
//            intReturn = transObj2Int(wkMap.get("DATA_COUNT"));
//        }
//        if (MHH.isDebug()) {
////            MHH.debug("result:" +  bo.getResultList());
//            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
//        }
        if (MHH.isDebug()) {
            // CWK2-0030MA 追加行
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
        query.append(FROM_EVENT_HIS_COUNT_SQL);

        // 共通検索条件からSQLを作成します。
        query.append(commWhereSql(req, "A.A_EVENT_DT", "A.A_SISNKAI_SOTA_CD",
                "A.A_SOTI_ID", "F.A_SOTIGN_CD", altSearch, true));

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

        // CWK2-0030MA 修正終了
        return intReturn;
    }

    /**
     * <p>[概 要] アラーム通知検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public List getAlarmeNotificationList(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {
        // CWK2-0030MA 修正開始
//        if (MHH.isDebug()) {
//            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
//        }
//        SComDBAccessBO bo = new SComDBAccessBO();
//        ArrayList altSearch = new ArrayList();
//
//        // SQL文を生成します。
//        StringBuffer query = new StringBuffer(SELECT_SUPPORT_ALARM_SQL);
//
//        // 共通検索条件を追加
//        SimpleDateFormat sdfTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//        // イベント開始日時
//        query.append(" AND ").append("A.A_EVENT_DT").append(" >= TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS')");
//        altSearch.add(sdfTime.format(new Date(req.getStartDt().getTime())));
//        // イベント終了日時
//        query.append(" AND ").append("A.A_EVENT_DT").append(" <= TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS')");
//        altSearch.add(sdfTime.format(new Date(req.getOverDt().getTime())));
//
//        // データの検索を行います。
//        bo.setPar(altSearch.toArray());
//        bo.setSql(query.toString());
//        // CWK2-0175PT2 修正開始
////        select_event(conn, bo);
//        if (queryTimeOut == NullValueConstants.INT_NULL) {
//            select_event(conn, bo);
//        } else {
//            select_event(conn, bo, queryTimeOut);
//        }
//        // CWK2-0175PT2 修正終了
//
//        query = null;
//
//        // 検索結果を取得します。
//        List resultList = bo.getResultList();
//        List newRstList = new ArrayList();
//
//        // データを編集します。
//        if (resultList != null && !resultList.isEmpty()) {
//            for (int i = 0; i < resultList.size(); i++) {
//                Map wkMap = (Map) resultList.get(i);
//                EventHistorySrchDataBO dataBo = setDetailSrchInfo(req, wkMap);
//                newRstList.add(dataBo);
//            }
//        }
//        if (MHH.isDebug()) {
////            MHH.debug("result:" +  bo.getResultList());
//            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
//        }
        if (MHH.isDebug()) {
            MHH.debug("アラーム通知検索処理開始");
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // SQL文を生成します。
        String selectSql = null;
        if (req.getBillId() != null) {
            selectSql = SELECT_EVENT_HIS_SQL.replaceAll(REPLACE_STRING, INDEX_E_EVENT_N2);
        } else {
            selectSql = SELECT_EVENT_HIS_SQL.replaceAll(REPLACE_STRING, INDEX_E_EVENT_N1);
        }
        StringBuffer query = new StringBuffer(selectSql);

        // FROM句以降を設定
        query.append(FROM_EVENT_HIS_SQL);

        // 共通検索条件からSQLを作成します。
        query.append(commWhereSql(req, "A.A_EVENT_DT", "A.A_SISNKAI_SOTA_CD",
                "A.A_SOTI_ID", "F1.A_SOTIGN_CD", altSearch, true));

        // イベント種別ＣＤ検索条件を追加
        query.append(" AND A.A_EVENT_SBT = 75");

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());

        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }

        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();
        List newRstList = new ArrayList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            for (int i = 0; i < resultList.size(); i++) {
                Map wkMap = (Map) resultList.get(i);
                EventHistorySrchDataBO dataBo = setDetailSrchInfo(req, wkMap);
                setEventDetailSrchInfo(req, wkMap, dataBo);
                newRstList.add(dataBo);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("アラーム通知検索処理修了");
        }
        // CWK2-0030MA 修正終了
        return newRstList;
    }

    /**
     * <p>[概 要] 連絡・情報配信履歴テーブル検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */

    public int getContactHistoryListCount(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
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
        query.append(FROM_CONTACT_HIS_COUNT_SQL);
        // WHERE句以降を設定
        setContactHistoryWhere(req, bo, query, altSearch);
        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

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
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("連絡・情報配信履歴カウント:" +  bo.getResultList());
        }

        return intReturn;
    }

   /**
     * <p>[概 要] 連絡・情報配信履歴テーブル検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public List getContactHistoryList(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("連絡・情報配信履歴テーブルを検索します。");
        }
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(SELECT_CONTACT_HIS_SQL);
        // FROM句以降を設定
        query.append(FROM_CONTACT_HIS_SQL);
        // WHERE句以降を設定
        setContactHistoryWhere(req, bo, query, altSearch);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();
        // CWK2-0030MA 削除開始
//        if (MHH.isDebug()) {
////            MHH.debug("連絡・情報配信履歴検索結果：" + resultList.toString());
//        }
        // CWK2-0030MA 削除終了
        List newRstList = new ArrayList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            for (int i = 0; i < resultList.size(); i++) {
                Map wkMap = (Map) resultList.get(i);
                // 監視装置名称（共有、個別）、号器を設定します。
                getDeviceNm(wkMap);
                EventHistorySrchDataBO dataBo = setDetailSrchInfo(req, wkMap);

                newRstList.add(dataBo);
            }
        }
        if (MHH.isDebug()) {
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
//            MHH.debug("連絡・情報配信履歴テーブル検索結果：" + newRstList);
        }

        return newRstList;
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
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
    }

    /**
     * <p>[概 要] 対応基本検索結果の件数を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getSupportBasicListCount(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        int intReturn = 0;
        ArrayList altSearch = new ArrayList();
        SComDBAccessBO bo = new SComDBAccessBO();

        // SQL文を生成します。
        // CWK2-0266PT2 修正開始
//        StringBuffer query = new StringBuffer(SELECT_SUPPORT_BASIC_COUNT_SQL);
        String selectSql = null;
        if (req.getSotiId() != null) {
            selectSql = SELECT_SUPPORT_BASIC_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N9);
        } else if (req.getBillId() != null) {
            selectSql = SELECT_SUPPORT_BASIC_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N5);
        } else {
            selectSql = SELECT_SUPPORT_BASIC_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N10);
        }
        StringBuffer query = new StringBuffer(selectSql);
        // CWK2-0266PT2 修正終了
        // FROM句以降を設定
        query.append(FROM_SUPPORT_BASIC_COUNT_SQL);
        // WHERE句を設定
        setSupportBasicWhere(req, bo, query, altSearch, "F.A_SOTIGN_CD");
        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());

        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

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
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return intReturn;
    }

    /**
     * <p>[概 要] 対応基本検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public List getSupportBasicList(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // SQL文を生成します。
        // CWK2-0266PT2 修正開始
//        StringBuffer query = new StringBuffer(SELECT_SUPPORT_BASIC_SQL);
        String selectSql = null;
        if (req.getSotiId() != null) {
            selectSql = SELECT_SUPPORT_BASIC_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N9);
        } else if (req.getBillId() != null) {
            selectSql = SELECT_SUPPORT_BASIC_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N5);
        } else {
            selectSql = SELECT_SUPPORT_BASIC_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N10);
        }
        StringBuffer query = new StringBuffer(selectSql);
        // CWK2-0266PT2 修正終了

        // FROM句以降を設定
        query.append(FROM_SUPPORT_BASIC_SQL);
        // WHERE句を設定
        setSupportBasicWhere(req, bo, query, altSearch, "F1.A_SOTIGN_CD");

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();
        List newRstList = new ArrayList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            for (int i = 0; i < resultList.size(); i++) {
                Map wkMap = (Map) resultList.get(i);
                EventHistorySrchDataBO dataBo = setDetailSrchInfo(req, wkMap);
                newRstList.add(dataBo);
            }
        }
        if (MHH.isDebug()) {
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return newRstList;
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
//        String allSql = commWhereSql(req, "A.A_TAIOU_HAKKOU_MDT",
//                                        "A.A_SISNKAI_SOTA_CD", "A.A_SOTI_ID", altSearch, true);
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
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getSupportHistoryListCount(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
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
        query.append(FROM_SUPPORT_HIST_COUNT_SQL);

        // WHERE句を設定
        // CWK2-0221SI3 修正開始
//        setSupportHistoryWhere(req, bo, query, altSearch);
        setSupportHistoryWhere(req, bo, query, altSearch, "F.A_SOTIGN_CD");
        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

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
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return intReturn;
    }

   /**
     * <p>[概 要] 対応履歴検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public List getSupportHistoryList(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(SELECT_SUPPORT_HIST_SQL);
        // FROM句以降を設定
        query.append(FROM_SUPPORT_HIST_SQL);
        // WHERE句を設定
        // CWK2-0221SI3 修正行
//        setSupportHistoryWhere(req, bo, query, altSearch);
        setSupportHistoryWhere(req, bo, query, altSearch, "F1.A_SOTIGN_CD");

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();
        List newRstList = new ArrayList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            for (int i = 0; i < resultList.size(); i++) {
                Map wkMap = (Map) resultList.get(i);
                EventHistorySrchDataBO dataBo = setDetailSrchInfo(req, wkMap);
                newRstList.add(dataBo);
            }
        }
        if (MHH.isDebug()) {
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return newRstList;
    }

    /**
     * <p>[概 要] 対応基本＋対応履歴検索結果の件数を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getSupportBasicHistoryListCount(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        int intReturn = 0;
        ArrayList altSearch = new ArrayList();
        SComDBAccessBO bo = new SComDBAccessBO();

        // SQL文を生成します。
        // CWK2-0180SI3 修正行
//        StringBuffer query = new StringBuffer(SELECT_SUPPORT_HIST_COUNT_SQL);
        // CWK2-0266PT2 修正開始
//        StringBuffer query = new StringBuffer(SELECT_BASIC_SUPPORT_HIST_COUNT_SQL);
        String selectSql = null;
        if (req.getSotiId() != null) {
            selectSql = SELECT_BASIC_SUPPORT_HIST_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N9);
        } else if (req.getBillId() != null) {
            selectSql = SELECT_BASIC_SUPPORT_HIST_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N5);
        } else {
            selectSql = SELECT_BASIC_SUPPORT_HIST_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N10);
        }
        StringBuffer query = new StringBuffer(selectSql);
        // CWK2-0266PT2 修正終了
        // FROM句以降を設定
        query.append(FROM_BASIC_SUPPORT_HIST_COUNT_SQL);

        // WHERE句を設定
        setSupportBasicHistoryWhere(req, bo, query, altSearch);
        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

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
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return intReturn;
    }

    /**
      * <p>[概 要] 対応基本＋対応履歴検索結果を返すメソッドです。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param conn DBConnection オブジェクト
      * @param req リクエストBO
      * @param srchCount 検索制限件数
      * @return 検索結果
      * @throws SQLException データベースアクセスエラーの場合
      */
     public List getSupportBasicHistoryList(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
             throws SQLException {

         if (MHH.isDebug()) {
             MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
         }
         SComDBAccessBO bo = new SComDBAccessBO();
         ArrayList altSearch = new ArrayList();

         // SQL文を生成します。
         // CWK2-0180SI3 修正行
//         StringBuffer query = new StringBuffer(SELECT_SUPPORT_HIST_SQL);
         // CWK2-0266PT2 修正開始
//         StringBuffer query = new StringBuffer(SELECT_BASIC_SUPPORT_HIST_SQL);
         String selectSql = null;
         if (req.getSotiId() != null) {
             selectSql = SELECT_BASIC_SUPPORT_HIST_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N9);
         } else if (req.getBillId() != null) {
             selectSql = SELECT_BASIC_SUPPORT_HIST_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N5);
         } else {
             selectSql = SELECT_BASIC_SUPPORT_HIST_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N10);
         }
         StringBuffer query = new StringBuffer(selectSql);
         // CWK2-0266PT2 修正終了

         // FROM句以降を設定
         query.append(FROM_BASIC_SUPPORT_HIST_SQL);
         // WHERE句を設定
         setSupportBasicHistoryWhere(req, bo, query, altSearch);

         // データの検索を行います。
         bo.setPar(altSearch.toArray());
         bo.setSql(query.toString());

         // CWK2-0175PT2 修正開始
//         select_event(conn, bo);
         if (queryTimeOut == NullValueConstants.INT_NULL) {
             select_event(conn, bo);
         } else {
             select_event(conn, bo, queryTimeOut);
         }
         // CWK2-0175PT2 修正終了
         altSearch = null;
         query = null;

         // 検索結果を取得します。
         List resultList = bo.getResultList();
         List newRstList = new ArrayList();

         // データを編集します。
         if (resultList != null && !resultList.isEmpty()) {
             for (int i = 0; i < resultList.size(); i++) {
                 Map wkMap = (Map) resultList.get(i);
                 EventHistorySrchDataBO dataBo = setDetailSrchInfo(req, wkMap);
                 newRstList.add(dataBo);
             }
         }
         if (MHH.isDebug()) {
//             MHH.debug("result:" +  bo.getResultList());
             MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
         }

         return newRstList;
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
     // CWK2-0221SI3 修正行
//    public void setSupportHistoryWhere(EventHistorySrchReqBO req, SComDBAccessBO bo,
//                                            StringBuffer query, ArrayList altSearch) throws SQLException {
    public void setSupportHistoryWhere(EventHistorySrchReqBO req, SComDBAccessBO bo,
            StringBuffer query, ArrayList altSearch, String sotignColNm) throws SQLException {

        // 共通検索条件からSQLを作成します。
        // CWK2-0221SI3 修正開始
//        String allSql = commWhereSql(req, "A.A_TAIOU_MDT", "A.A_SISNKAI_SOTA_CD", "A.A_SOTI_ID", altSearch, true);
//        String allSql = commWhereSql(req, "A.A_TAIOU_MDT", "A.A_SISNKAI_SOTA_CD",
//                                        "A.A_SOTI_ID", "F.A_SOTIGN_CD", altSearch, true);
        String allSql = commWhereSql(req, "A.A_TAIOU_MDT", "A.A_SISNKAI_SOTA_CD",
                                        "A.A_SOTI_ID", sotignColNm, altSearch, true);
        // CWK2-0221SI3 修正終了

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
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getAlarmMaskRListCount(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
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
        query.append(FROM_ALARMMASK_HIS_COUNT_SQL);

        // 共通検索条件からSQLを作成します。
//      String allSql = commWhereSql(req, "A.A_SET_KAI_DT", "A.A_SISNKAI_SO_CD", "A.A_SOTI_ID", false, true, altSearch);
//      if (allSql.length() > 0) {
//         query.append(allSql);
//      }
        query.append(commWhereSql(req, "A.A_SET_KAI_DT", "A.A_SISNKAI_SO_CD",
                                    "A.A_SOTI_ID", "F.A_SOTIGN_CD", false, true, altSearch));
        // CWK2-0123SI3 修正終了

        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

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
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return intReturn;
    }

    /**
     * <p>[概 要] 警報マスク履歴検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public List getAlarmMaskRList(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(SELECT_ALARMMASK_HIS_SQL);
        // FROM句以降を設定
        query.append(FROM_ALARMMASK_HIS_SQL);

        // 共通検索条件からSQLを作成します。
        // CWK2-0123SI3 修正開始
//      String allSql = commWhereSql(req, "A.A_SET_KAI_DT", "A.A_SISNKAI_SO_CD", "A.A_SOTI_ID", false, true, altSearch);
//      if (allSql.length() > 0) {
//          query.append(allSql);
//      }
        query.append(commWhereSql(req, "A.A_SET_KAI_DT", "A.A_SISNKAI_SO_CD",
                                    "A.A_SOTI_ID", "F3.A_SOTIGN_CD", false, true, altSearch));
        // CWK2-0123SI3 修正終了

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();
        List newRstList = new ArrayList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            for (int i = 0; i < resultList.size(); i++) {
                Map wkMap = (Map) resultList.get(i);
                EventHistorySrchDataBO dataBo = setDetailSrchInfo(req, wkMap);
                newRstList.add(dataBo);
            }
        }
        if (MHH.isDebug()) {
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return newRstList;
    }

    /**
     * <p>[概 要] 一般遠隔制御検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getGeneralRemoteListCount(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        int intReturn = 0;
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // CWK2-0109SP 追加開始
        String selectSql = null;
        // ビルＩＤ条件の追加
        if (req.getBillId() != null) {
            selectSql = SELECT_GENERAL_CONTR_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_REMCONTL_N3);
        } else {
            selectSql = SELECT_GENERAL_CONTR_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_REMCONTL_N2);
        }
        // CWK2-0109SP 追加終了

        // SQL文を生成します。
        // CWK2-0109SP 修正行
//        StringBuffer query = new StringBuffer(SELECT_GENERAL_CONTR_COUNT_SQL);
        StringBuffer query = new StringBuffer(selectSql);

        // FROM句以降を設定
        query.append(FROM_GENERAL_CONTR_COUNT_SQL);

        // 共通検索条件からSQLを作成します。
        // CWK2-0123SI3 修正開始
//      String allSql = commWhereSql(req, "A.A_JIKKOU_DT", "A.A_SISNKAI_SO_CD", "A.A_SOTI_ID", false, true, altSearch);
//      if (allSql.length() > 0) {
//          query.append(allSql);
//      }
        query.append(commWhereSql(req, "A.A_JIKKOU_DT", "A.A_SISNKAI_SO_CD",
                                    "A.A_SOTI_ID", "F.A_SOTIGN_CD", false, true, altSearch));
        // CWK2-0123SI3 修正終了
        // CWK2-0069SI4 追加開始
        // 資産管理事業所ＣＤ条件の追加
        if (req.getSisnjgshCd() != NullValueConstants.INT_NULL) {
            query.append(" AND H.A_SISNJGSH_CD = ? ");
            altSearch.add(transInt2Integer(req.getSisnjgshCd()));
        }
        // CWK2-0069SI4 追加終了

        // 制御区分（一般遠隔制御対象）
        query.append(" AND A.A_CONTL_KBN IN (?, ?)");
        altSearch.add(String.valueOf(ContlKbnCdConstants.RELAY));   // リレー一般
        altSearch.add(String.valueOf(ContlKbnCdConstants.SERIAL));  // シリアル一般

        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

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
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("一般遠隔制御カウント:" +  bo.getResultList());
        }

        return intReturn;
    }

    /**
     * <p>[概 要] 一般遠隔制御検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public List getGeneralRemoteList(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // CWK2-0109SP 追加開始
        String selectSql = null;
        // ビルＩＤ条件の追加
        if (req.getBillId() != null) {
            selectSql = SELECT_GENERAL_CONTR_SQL.replaceAll(REPLACE_STRING, INDEX_E_REMCONTL_N3);
        } else {
            selectSql = SELECT_GENERAL_CONTR_SQL.replaceAll(REPLACE_STRING, INDEX_E_REMCONTL_N2);
        }
        // CWK2-0109SP 追加終了

        // SQL文を生成します。
        // CWK2-0109SP 修正行
//        StringBuffer query = new StringBuffer(SELECT_GENERAL_CONTR_SQL);
        StringBuffer query = new StringBuffer(selectSql);

        // FROM句以降を設定
        query.append(FROM_GENERAL_CONTR_SQL);

        // 共通検索条件からSQLを作成します。
        // CWK2-0123SI3 修正開始
//      String allSql = commWhereSql(req, "A.A_JIKKOU_DT", "A.A_SISNKAI_SO_CD", "A.A_SOTI_ID", false, true, altSearch);
//      if (allSql.length() > 0) {
//          query.append(allSql);
//      }
        query.append(commWhereSql(req, "A.A_JIKKOU_DT", "A.A_SISNKAI_SO_CD",
                                    "A.A_SOTI_ID", "F1.A_SOTIGN_CD", false, true, altSearch));
        // CWK2-0123SI3 修正終了
        // CWK2-0069SI4 追加開始
        // 資産管理事業所ＣＤ条件の追加
        if (req.getSisnjgshCd() != NullValueConstants.INT_NULL) {
            query.append(" AND H.A_SISNJGSH_CD = ? ");
            altSearch.add(transInt2Integer(req.getSisnjgshCd()));
        }
        // CWK2-0069SI4 追加終了

        // 制御区分（一般遠隔制御対象）
        query.append(" AND A.A_CONTL_KBN IN (?, ?)");
        altSearch.add(String.valueOf(ContlKbnCdConstants.RELAY));   // リレー一般
        altSearch.add(String.valueOf(ContlKbnCdConstants.SERIAL));  // シリアル一般

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();
        List newRstList = new ArrayList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            for (int i = 0; i < resultList.size(); i++) {
                Map wkMap = (Map) resultList.get(i);
                EventHistorySrchDataBO dataBo = setDetailSrchInfo(req, wkMap);
                newRstList.add(dataBo);
            }
        }
        if (MHH.isDebug()) {
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        return newRstList;
    }

    /**
     * <p>[概 要] ＭＡＣＳ空調制御検索結果の件数を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getMACSControlListCount(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        int intReturn = 0;
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // CWK2-0109SP 追加開始
        String selectSql = null;
        // ビルＩＤ条件の追加
        if (req.getBillId() != null) {
            selectSql = SELECT_MACS_CONTR_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_REMCONTL_N3);
        } else {
            selectSql = SELECT_MACS_CONTR_COUNT_SQL.replaceAll(REPLACE_STRING, INDEX_E_REMCONTL_N2);
        }
        // CWK2-0109SP 追加終了

        // SQL文を生成します。
        // CWK2-0109SP 修正行
//      StringBuffer query = new StringBuffer(SELECT_MACS_CONTR_COUNT_SQL);
        StringBuffer query = new StringBuffer(selectSql);

        // FROM句以降を設定
        query.append(FROM_MACS_CONTR_COUNT_SQL);

        // 共通検索条件からSQLを作成します。
        // CWK2-0123SI3 修正開始
//      String allSql = commWhereSql(req, "A.A_JIKKOU_DT", "A.A_SISNKAI_SO_CD", "A.A_SOTI_ID", false, true, altSearch);
//      if (allSql.length() > 0) {
//          query.append(allSql);
//      }
        query.append(commWhereSql(req, "A.A_JIKKOU_DT", "A.A_SISNKAI_SO_CD",
                                    "A.A_SOTI_ID", "F.A_SOTIGN_CD", false, true, altSearch));
        // CWK2-0123SI3 修正終了
        // CWK2-0069SI4 追加開始
        // 資産管理事業所ＣＤ条件の追加
        if (req.getSisnjgshCd() != NullValueConstants.INT_NULL) {
            query.append(" AND H.A_SISNJGSH_CD = ? ");
            altSearch.add(transInt2Integer(req.getSisnjgshCd()));
        }
        // CWK2-0069SI4 追加終了
        // 制御区分（ＭＡＣＳ遠隔制御対象のみ）
        query.append(" AND A.A_CONTL_KBN IN (?, ?)");
        altSearch.add(String.valueOf(ContlKbnCdConstants.SERIAL_MACS));   // シリアルＭＡＣＳ
        altSearch.add(String.valueOf(ContlKbnCdConstants.TEMPT_CHANGE));  // 温度変更

        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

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
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("ＭＡＣＳ空調制御カウント:" +  bo.getResultList());
        }
        return intReturn;
    }

    /**
     * <p>[概 要] ＭＡＣＳ空調制御検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public List getMACSControlList(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // CWK2-0109SP 追加開始
        String selectSql = null;
        // ビルＩＤ条件の追加
        if (req.getBillId() != null) {
            selectSql = SELECT_MACS_CONTR_SQL.replaceAll(REPLACE_STRING, INDEX_E_REMCONTL_N3);
        } else {
            selectSql = SELECT_MACS_CONTR_SQL.replaceAll(REPLACE_STRING, INDEX_E_REMCONTL_N2);
        }
        // CWK2-0109SP 追加終了

        // SQL文を生成します。
        // CWK2-0109SP 修正行
//      StringBuffer query = new StringBuffer(SELECT_MACS_CONTR_SQL);
        StringBuffer query = new StringBuffer(selectSql);

        // FROM句以降を設定
        query.append(FROM_MACS_CONTR_SQL);

        // 共通検索条件からSQLを作成します。
        // CWK2-0123SI3 修正開始
//      String allSql = commWhereSql(req, "A.A_JIKKOU_DT", "A.A_SISNKAI_SO_CD", "A.A_SOTI_ID", false, true, altSearch);
//      if (allSql.length() > 0) {
//          query.append(allSql);
//      }
        query.append(commWhereSql(req, "A.A_JIKKOU_DT", "A.A_SISNKAI_SO_CD",
                                    "A.A_SOTI_ID", "F1.A_SOTIGN_CD", false, true, altSearch));
        // CWK2-0123SI3 修正終了
        // CWK2-0069SI4 追加開始
        // 資産管理事業所ＣＤ条件の追加
        if (req.getSisnjgshCd() != NullValueConstants.INT_NULL) {
            query.append(" AND H.A_SISNJGSH_CD = ? ");
            altSearch.add(transInt2Integer(req.getSisnjgshCd()));
        }
        // CWK2-0069SI4 追加終了

        // 制御区分（ＭＡＣＳ遠隔制御対象のみ）
        query.append(" AND A.A_CONTL_KBN IN (?, ?)");
        altSearch.add(String.valueOf(ContlKbnCdConstants.SERIAL_MACS));   // シリアルＭＡＣＳ
        altSearch.add(String.valueOf(ContlKbnCdConstants.TEMPT_CHANGE));  // 温度変更

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();
        List newRstList = new ArrayList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            for (int i = 0; i < resultList.size(); i++) {
                Map wkMap = (Map) resultList.get(i);
                EventHistorySrchDataBO dataBo = setDetailSrchInfo(req, wkMap);
                newRstList.add(dataBo);
            }
        }

        if (MHH.isDebug()) {
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return newRstList;
    }

    /**
     * <p>[概 要] 警報確認（操作履歴）検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int getAlarmConfirmEventListCount(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        int intReturn = 0;
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(SELECT_ALARM_CONFIRM_COUNT_SQL);
        // FROM句以降を設定
        query.append(FROM_ALARM_CONFIRM_SQL);

        // 共通検索条件からSQLを作成します。
        // 資料をもらってから対応
//        String allSql = commWhereSql(req, "Y.A_KAKUNIN_MDT", "A.A_SISNKAI_SO_CD", "A.A_SOTI_ID", altSearch, true);
        String allSql = commWhereSql(req, "Y.A_KAKUNIN_MDT", "A.A_SISNKAI_SO_CD",
                                        "A.A_SOTI_ID", "", altSearch, true);
        if (allSql.length() > 0) {
            query.append(allSql);
        }
        // 件数制御
        query.append(WHERE_ROWNUM_SQL);

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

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
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return intReturn;
    }

    /**
     * <p>[概 要] 警報確認（操作履歴）検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @param srchCount 検索制限件数
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public List getAlarmConfirmEventList(DBConnection conn, EventHistorySrchReqBO req, int srchCount)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(SELECT_ALARM_CONFIRM_SQL);
        // FROM句以降を設定
        query.append(FROM_ALARM_CONFIRM_SQL);

        // 共通検索条件からSQLを作成します。
//        String allSql = commWhereSql(req, "Y.A_KAKUNIN_MDT", "A.A_SISNKAI_SO_CD", "A.A_SOTI_ID", altSearch, true);
        String allSql = commWhereSql(req, "Y.A_KAKUNIN_MDT", "A.A_SISNKAI_SO_CD",
                                        "A.A_SOTI_ID", "", altSearch, true);
        if (allSql.length() > 0) {
            query.append(allSql);
        }

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

        query = null;

        // 検索結果を取得します。
        List resultList = bo.getResultList();
        List newRstList = new ArrayList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            for (int i = 0; i < resultList.size(); i++) {
                Map wkMap = (Map) resultList.get(i);
                EventHistorySrchDataBO dataBo = setDetailSrchInfo(req, wkMap);
                newRstList.add(dataBo);
            }
        }

        if (MHH.isDebug()) {
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return newRstList;
    }

    /**
     * <p>[概 要] 故障カード検索結果を返すメソッドです。</p>
     * <p>[詳 細] 対応IDをキーとして故障カードのリストを格納したMapを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Map getErrCardMap(DBConnection conn, EventHistorySrchReqBO req)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(SELECT_ERR_CARD_IN_SQL);

        // 検索条件を設定します。
        query.append(" (");
        // CWK2-0266PT2 修正開始
//        query.append(SELECT_SUPPORT_BASIC_IN_SQL);
        String selectSubSql = null;
        if (req.getSotiId() != null) {
            selectSubSql = SELECT_SUPPORT_BASIC_IN_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N9);
        } else if (req.getBillId() != null) {
            selectSubSql = SELECT_SUPPORT_BASIC_IN_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N5);

        } else {
            selectSubSql = SELECT_SUPPORT_BASIC_IN_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N10);
        }
        query.append(selectSubSql);
        // CWK2-0266PT2 修正終了
        query.append(FROM_SUPPORT_BASIC_COUNT_SQL);

        // WHERE句を設定
        setSupportBasicWhere(req, bo, query, altSearch, "F.A_SOTIGN_CD");
        query.append(") ");
        query.append(" ORDER BY A_TAIOU_ID ");

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        int ifCnt = 0;
        Map newRstMap = new HashMap();
        List wkList = null;
        List resultList = bo.getResultList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            wkList = new ArrayList();
            for (int i = 0; i < resultList.size(); i++) {
                Map wkMap = (Map) resultList.get(i);
                Object obj = wkMap.get("A_TAIOU_ID");

                // 件数が1件のみの場合
                if (resultList.size() == 1) {
                    wkList.add(wkMap.get("A_CARD_NO"));
                    newRstMap.put(obj, wkList);
                    break;
                } else {
                    // 先の値取得用
                    ifCnt = i + 1;
                    // 最後の場合
                    if (ifCnt >= resultList.size()) {
                        wkList.add(wkMap.get("A_CARD_NO"));
                        newRstMap.put(obj, wkList);
                    } else {
                        Map wkMap2 = (Map) resultList.get(ifCnt);
                        wkList.add(wkMap.get("A_CARD_NO"));
                        if (!obj.equals(wkMap2.get("A_TAIOU_ID"))) {
                            newRstMap.put(obj, wkList);
                            wkList = new ArrayList();
                        }
                    }
                }
            }
        }
        if (MHH.isDebug()) {
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return newRstMap;
    }

    /**
     * <p>[概 要] 関連ファイル（対応履歴）検索結果を返すメソッドです。</p>
     * <p>[詳 細] 対応履歴IDをキーとして関連ファイル名のリストを格納したMapを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Map getSupportFileMap(DBConnection conn, EventHistorySrchReqBO req)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("対応履歴の関連ファイル検索");
        }
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(SELECT_SUPPORT_FILE_IN_SQL);
        // 検索条件を設定します。

        // WHERE句を設定
        // CWK2-0221SI3 修正行
//        setSupportHistoryWhere(req, bo, query, altSearch);
        setSupportHistoryWhere(req, bo, query, altSearch, "F.A_SOTIGN_CD");
        query.append(" ORDER BY A.A_TAIOU_RID ");

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        int ifCnt = 0;
        Map newRstMap = new HashMap();
        List wkList = null;
        List resultList = bo.getResultList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            wkList = new ArrayList();
            for (int i = 0; i < resultList.size(); i++) {
                Map wkMap = (Map) resultList.get(i);
                Object obj = wkMap.get("A_TAIOU_RID");

                // 件数が1件のみの場合
                if (resultList.size() == 1) {
                    wkList.add(wkMap.get("A_TEMP_FILE_NM"));
                    newRstMap.put(obj, wkList);
                    break;
                } else {
                    // 先の値取得用
                    ifCnt = i + 1;
                    // 最後の場合
                    if (ifCnt >= resultList.size()) {
                        wkList.add(wkMap.get("A_TEMP_FILE_NM"));
                        newRstMap.put(obj, wkList);
                    } else {
                        Map wkMap2 = (Map) resultList.get(ifCnt);
                        wkList.add(wkMap.get("A_TEMP_FILE_NM"));
                        if (!obj.equals(wkMap2.get("A_TAIOU_RID"))) {
                            newRstMap.put(obj, wkList);
                            wkList = new ArrayList();
                        }
                    }
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("対応履歴の関連ファイル検索結果：" + bo.toString());
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return newRstMap;
    }

    /**
     * <p>[概 要] 関連ファイル（対応基本＋履歴）検索結果を返すメソッドです。</p>
     * <p>[詳 細] 対応履歴IDをキーとして関連ファイル名のリストを格納したMapを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Map getSupportBasicFileMap(DBConnection conn, EventHistorySrchReqBO req)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("対応基本＋履歴の関連ファイル検索");
        }
        SComDBAccessBO bo = new SComDBAccessBO();
        ArrayList altSearch = new ArrayList();

        // SQL文を生成します。
        // CWK2-0266PT2 修正開始
//        StringBuffer query = new StringBuffer(SELECT_SUPPORTBASIC_FILE_IN_SQL);
        String selectSql = null;
        if (req.getSotiId() != null) {
            selectSql = SELECT_SUPPORTBASIC_FILE_IN_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N9);
        } else if (req.getBillId() != null) {
            selectSql = SELECT_SUPPORTBASIC_FILE_IN_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N5);
        } else {
            selectSql = SELECT_SUPPORTBASIC_FILE_IN_SQL.replaceAll(REPLACE_STRING, INDEX_E_TAIOU_N10);
        }
        StringBuffer query = new StringBuffer(selectSql);
        // CWK2-0266PT2 修正終了
        // 検索条件を設定します。
        // WHERE句を設定
        setSupportBasicHistoryWhere(req, bo, query, altSearch);
        query.append(" ORDER BY A.A_TAIOU_RID ");

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
        // CWK2-0175PT2 修正終了

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        int ifCnt = 0;
        Map newRstMap = new HashMap();
        List wkList = null;
        List resultList = bo.getResultList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            wkList = new ArrayList();
            for (int i = 0; i < resultList.size(); i++) {
                Map wkMap = (Map) resultList.get(i);
                Object obj = wkMap.get("A_TAIOU_RID");

                // 件数が1件のみの場合
                if (resultList.size() == 1) {
                    wkList.add(wkMap.get("A_TEMP_FILE_NM"));
                    newRstMap.put(obj, wkList);
                    break;
                } else {
                    // 先の値取得用
                    ifCnt = i + 1;
                    // 最後の場合
                    if (ifCnt >= resultList.size()) {
                        wkList.add(wkMap.get("A_TEMP_FILE_NM"));
                        newRstMap.put(obj, wkList);
                    } else {
                        Map wkMap2 = (Map) resultList.get(ifCnt);
                        wkList.add(wkMap.get("A_TEMP_FILE_NM"));
                        if (!obj.equals(wkMap2.get("A_TAIOU_RID"))) {
                            newRstMap.put(obj, wkList);
                            wkList = new ArrayList();
                        }
                    }
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("対応基本＋履歴の関連ファイル検索結果：" + bo.toString());
//            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return newRstMap;
    }

    /**
     * <p>[概 要] 関連ファイル（情報連絡）検索結果を返すメソッドです。</p>
     * <p>[詳 細] 連絡・情報配信履歴ＩＤをキーとして関連ファイル（情報連絡）のリストを格納したMapを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Map getContactFileMap(DBConnection conn, EventHistorySrchReqBO req)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("関連ファイル情報検索開始");
        }
        int ifCnt = 0;
        SComDBAccessBO bo = new SComDBAccessBO();
        Map newRstMap = new HashMap();

        // SQL文を生成します。
        StringBuffer query = new StringBuffer(SELECT_CONTACT_FILE_IN_SQL);
        ArrayList altSearch = new ArrayList();

        // 検索条件を設定します。

        // FROM句以降を設定
        query.append(FROM_CONTACT_FILE_IN_SQL);
        // WHERE句以降を設定
        setContactHistoryWhere(req, bo, query, altSearch);
        // CWK2-0123SI3 修正行
        query.append(")");

        // ORDER BY句を設定
        query.append(" ORDER BY A_REN_HAISN_S_ID ");

        // データの検索を行います。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        // CWK2-0175PT2 修正開始
//        select_event(conn, bo);
        if (queryTimeOut == NullValueConstants.INT_NULL) {
            select_event(conn, bo);
        } else {
            select_event(conn, bo, queryTimeOut);
        }
      // CWK2-0175PT2 修正終了

        altSearch = null;
        query = null;

        // 検索結果を取得します。
        List wkList = null;
        List resultList = bo.getResultList();

        // データを編集します。
        if (resultList != null && !resultList.isEmpty()) {
            wkList = new ArrayList();
            for (int i = 0; i < resultList.size(); i++) {
                Map wkMap = (Map) resultList.get(i);
                Object obj = wkMap.get("A_REN_HAISN_S_ID");

                // 件数が1件のみの場合
                if (resultList.size() == 1) {
                    wkList.add(wkMap.get("A_TEMP_FILE_NM"));
                    newRstMap.put(obj, wkList);
                    break;
                } else {
                    // 先の値取得用
                    ifCnt = i + 1;
                    // 最後の場合
                    if (ifCnt >= resultList.size()) {
                        wkList.add(wkMap.get("A_TEMP_FILE_NM"));
                        newRstMap.put(obj, wkList);
                    } else {
                        Map wkMap2 = (Map) resultList.get(ifCnt);
                        wkList.add(wkMap.get("A_TEMP_FILE_NM"));
                        if (!obj.equals(wkMap2.get("A_REN_HAISN_S_ID"))) {
                            newRstMap.put(obj, wkList);
                            wkList = new ArrayList();
                        }
                    }
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("情報連絡の関連ファイル情報検索結果：" +  bo.toString());
            MHH.debug("テスト：" + wkList);
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return newRstMap;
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
    // CWK2-0123SI3 修正開始
//    private String commWhereSql(EventHistorySrchReqBO req, String dateClumName,
//                String sisanClumNm, String sotiIdClumNm, boolean selJgsCd, boolean selSgnFlg, ArrayList altSearch) {
    private String commWhereSql(EventHistorySrchReqBO req, String dateClumName, String sisanClumNm,
            String sotiIdClumNm, String sotignClumNm, boolean selJgsCd, boolean selSgnFlg, ArrayList altSearch) {
    // CWK2-0123SI3 修正終了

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
            // CWK2-0123SI3 修正行
//            sql.append(" AND F.A_SOTIGN_CD = ? ");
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
     * <p>[概 要] 検索結果からBOのリストを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエスト情報
     * @param srchDataMap 編集元データ
     * @return 結果BOリスト
     */
    private EventHistorySrchDataBO setDetailSrchInfo(EventHistorySrchReqBO req, Map srchDataMap) {
        EventHistorySrchDataBO dataBo = new EventHistorySrchDataBO();
        Map wkMap = srchDataMap;

        // 共通項目です。↓
        // 東西OPC識別CD
        dataBo.setOpsSbtCd(req.getOpcSbtCd());
        // イベント発生日時
        dataBo.setEventDt(transObj2Tms(wkMap.get("A_EVENT_DT")));
        // ブロック支店ＣＤ
        dataBo.setSitenCd(transObj2Int(wkMap.get("A_SITEN_CD")));
        // ブロック支店名称
        dataBo.setSitenNm((String) wkMap.get("A_SITEN_NM"));
        // 県域支店ＣＤ
        dataBo.setEigyoCd(transObj2Int(wkMap.get("A_EIGYO_CD")));
        // 県域支店名称
        dataBo.setEigyoNm((String) wkMap.get("A_EIGYO_NM"));
        // サービスセンタＣＤ
        dataBo.setScCd(transObj2Int(wkMap.get("A_SC_CD")));
        // サービスセンタ名称
        dataBo.setScNm((String) wkMap.get("A_SC_NM"));
        // ビルＩＤ
        dataBo.setBillId((String) wkMap.get("A_BILL_ID"));
        // ビルランク名称
        dataBo.setBlrankNm((String) wkMap.get("A_BLRANK_NM"));
        // ビルランクＣＤ
        dataBo.setBlrankCd(transObj2Int(wkMap.get("A_BLRANK_CD")));
        // ビル名称
        dataBo.setBillNm((String) wkMap.get("A_BILL_NM"));
        // ビル名称（混在）
        dataBo.setBillTaNm((String) wkMap.get("A_BILL_TA_NM"));
        // ビル読み仮名称
        dataBo.setBillKnm((String) wkMap.get("A_BILL_KNM"));
        // エンジン有無
        dataBo.setEngineFlg(transObj2Int(wkMap.get("A_ENGINE_FLG")));
        // 資産管理会社ＣＤ（ビル）
        dataBo.setSisnkaiBiCd(transObj2Int(wkMap.get("A_SISNKAI_BI_CD")));
        // ビル資産管理会社
        dataBo.setSisnkaiNmBil((String) wkMap.get("A_SISNKAI_NM_BIL"));
        // 設置フロアＣＤ
        dataBo.setFloorCd(transObj2Int(wkMap.get("A_FLOOR_CD")));
        // 設置フロア名称
        dataBo.setFloorNm((String) wkMap.get("A_FLOOR_NM"));
        // 監視装置ＩＤ
        dataBo.setSotiId((String) wkMap.get("A_SOTI_ID"));
        // 監視装置名称（共有）
        dataBo.setSotNm1((String) wkMap.get("A_SOT_NM1"));
        // 監視装置名称（個別）
        dataBo.setSotNm2((String) wkMap.get("A_SOT_NM2"));
        // 対応装置名称
        dataBo.setTaiouSotNm((String) wkMap.get("A_TAIOU_SOT_NM"));
        // 号器
        dataBo.setGoki(transObj2Int(wkMap.get("A_GOKI")));
        // 資産管理会社ＣＤ（装置）
        dataBo.setSisnkaiSoCd(transObj2Int(wkMap.get("A_SISNKAI_SO_CD")));
        // 設備資産管理会社
        dataBo.setSisnkaiNmSet((String) wkMap.get("A_SISNKAI_NM_SET"));
        // 資産管理事業所ＣＤ
        dataBo.setSisnjgshCd(transObj2Int(wkMap.get("A_SISNJGSH_CD")));
        // 資産管理事業所名称
        dataBo.setSisnjgshNm((String) wkMap.get("A_SISNJGSH_NM"));
        // ユニット数
        dataBo.setUnitSu(transObj2Int(wkMap.get("A_UNIT_SU")));
        // ユニット数取得日時
        dataBo.setUnitSyuMdt(transObj2Tms(wkMap.get("A_UNIT_SYU_MDT")));
        // 装置群ＣＤ
        dataBo.setSotignCd(transObj2Int(wkMap.get("A_SOTIGN_CD")));
        // 装置群名称
        dataBo.setSotignNm((String) wkMap.get("A_SOTIGN_NM"));
        // 装置種別群ＣＤ
        dataBo.setSotisbtCd(transObj2Int(wkMap.get("A_SOTISBT_CD")));
        // 装置種別群名称
        // CWK2-0153FC 追加開始
        // 設備Ｉ／Ｆ種別
        dataBo.setSotiIfCd(transObj2Int(wkMap.get("A_SOTI_IF_CD")));
        // CWK2-0153FC 追加終了
        dataBo.setSotisbtNm((String) wkMap.get("A_SOTISBT_NM"));
        // 警報種別ＣＤ
        dataBo.setKeihousbtCd(transObj2Int(wkMap.get("A_KEIHOUSBT_CD")));
        // 警報種別名称
        dataBo.setKeihousbtNm((String) wkMap.get("A_KEIHOUSBT_NM"));
        // 警報内容ＣＤ
        dataBo.setKeihouCd(transObj2Int(wkMap.get("A_KEIHOU_CD")));
        // 警報内容名称
        dataBo.setKeihouNm((String) wkMap.get("A_KEIHOU_NM"));
        // 対応分類ＣＤ
        dataBo.setTaioubunruiCd(transObj2Int(wkMap.get("A_TAIOUBUNRUI_CD")));
        // 対応分類名称
        dataBo.setTaioubunruiNm((String) wkMap.get("A_TAIOUBUNRUI_NM"));
        // 発生・復旧フラグ
        dataBo.setHeHuFlg(transObj2Int(wkMap.get("A_HE_HU_FLG")));
        // 監視端末種別ＣＤ
        dataBo.setKtermSbt(transObj2Int(wkMap.get("A_KTERM_SBT")));
        // 監視端末種別名称
        dataBo.setKtermSbtNm((String) wkMap.get("A_KTERM_SBT_NM"));
        // IPアドレス
        dataBo.setIpAddress((String) wkMap.get("A_IP_ADDRESS"));
        // 会社
        dataBo.setKaisyaNm((String) wkMap.get("A_KAISYA_NM"));
        // 部署
        dataBo.setBusyoNm((String) wkMap.get("A_BUSYO_NM"));
        // 担当者
        dataBo.setTantosyaNm((String) wkMap.get("A_TANTOSYA_NM"));
        // イベント内容
        dataBo.setEventNaiyo((String) wkMap.get("A_EVENT_NAIYO"));
        // イベント履歴大区分ＣＤ
        dataBo.setEventLCd(transObj2Int(wkMap.get("A_EVENT_L_CD")));
        // イベント履歴中区分ＣＤ
        dataBo.setEventMCd(transObj2Int(wkMap.get("A_EVENT_M_CD")));
        // イベント履歴小区分ＣＤ
        dataBo.setEventSCd(transObj2Int(wkMap.get("A_EVENT_S_CD")));
        // イベント種別ＣＤ
        dataBo.setEventSbt(transObj2Int(wkMap.get("A_EVENT_SBT")));
        // 共通項目はここまで。↑

        // 対応履歴の項目です。↓
        // 対応履歴ID
        dataBo.setTaiouRid(transObj2Long(wkMap.get("A_TAIOU_RID")));
        // 対応番号
        dataBo.setTaiouNo((String) wkMap.get("A_TAIOU_NO"));
        // 対応状態名称
        dataBo.setTaiouJyoutaiNm((String) wkMap.get("A_TAIOU_JYOUTAI_NM"));
        // SC引継ぎフラグ
        dataBo.setScHikitugiFlg(transObj2Int(wkMap.get("A_SC_HIKITUGI_FLG")));
        // 対応優先名称
        dataBo.setTaiouYusenNm((String) wkMap.get("A_TAIOU_YUSEN_NM"));
        // 情報区分ＣＤ
        dataBo.setJohokbnCd(transObj2Int(wkMap.get("A_JOHOKBN_CD")));
        // 情報区分名称
        dataBo.setJohokbnNm((String) wkMap.get("A_JOHOKBN_NM"));
        // 情報種別ＣＤ
        dataBo.setJohosbtCd(transObj2Int(wkMap.get("A_JOHOSBT_CD")));
        // 情報種別名称
        dataBo.setJohosbtNm((String) wkMap.get("A_JOHOSBT_NM"));
        // 発生日時
        dataBo.setHatuDt(transObj2Tms(wkMap.get("A_HATU_DT")));
        // 復旧日時
        dataBo.setHukuDt(transObj2Tms(wkMap.get("A_HUKU_DT")));
        // ０報・終報連絡必要数
        dataBo.setZerohouSu(transObj2Int(wkMap.get("A_ZEROHOU_SU")));
        // ０報連絡終了数
        dataBo.setZerohouE(transObj2Int(wkMap.get("A_ZEROHOU_E")));
        // ０報連絡状態名称
        dataBo.setZerohouNm((String) wkMap.get("A_ZEROHOU_NM"));
        // 電力会社連絡状態名称
        dataBo.setRenDenNm((String) wkMap.get("A_REN_DEN_NM"));
        // 駆付要請状態ＣＤ
        dataBo.setKaketukeReCd(transObj2Int(wkMap.get("A_KAKETUKE_RE_CD")));
        // 駆付要請状態名称
        dataBo.setKaketukeReNm((String) wkMap.get("A_KAKETUKE_RE_NM"));
        // 修理措置状態名称
        dataBo.setSyuuriNm((String) wkMap.get("A_SYUURI_NM"));
        // ０報・終報連絡必要数
        dataBo.setZerohouSu(transObj2Int(wkMap.get("A_ZEROHOU_SU")));
        // 終報連絡終了数
        dataBo.setRenEndE(transObj2Int(wkMap.get("A_REN_END_E")));
        // 終報連絡状態名称
        dataBo.setRenEndNm((String) wkMap.get("A_REN_END_NM"));
        // 最終検査状態名称
        dataBo.setEknsaNm((String) wkMap.get("A_EKNSA_NM"));
        // 記事（４００）
        dataBo.setKiji400((String) wkMap.get("A_KIJI_400"));
        // －？対応（SQL文変更によるロジック変更）
        // 停電原因
        // 停電原因En．停電原因が存在しない場合
        if (wkMap.get("A_TIDEN_GEIN") == null) {
            // 停電原因En．停電原因CDが存在しない場合
            if (wkMap.get("A_TIDEN_GEIN_CD_T") == null) {
                // 対応基本En．停電原因CDが存在しない場合
                if (wkMap.get("A_TIDEN_GEIN_CD") == null) {
                    dataBo.setTidenGein(STR_NULL);                      // －を設定
                } else {
                    dataBo.setTidenGein(STR_NO_DATA);                   // ？を設定
                }
            } else {
                dataBo.setTidenGein(STR_NULL);                          // －を設定
            }
        } else {
            dataBo.setTidenGein((String) wkMap.get("A_TIDEN_GEIN"));    // 停電原因を設定
        }
        // 集計区分
        dataBo.setSyukeiKbn((String) wkMap.get("A_SYUKEI_KBN"));
        // 情報公開フラグ
        dataBo.setJohosbtFlg(transObj2Int(wkMap.get("A_JOHOSBT_FLG")));
        // 故障カード有無フラグ
        dataBo.setTcardUmFlg(transObj2Int(wkMap.get("A_TCARD_UM_FLG")));
        // 警報日時識別（発生）
        dataBo.setKeihodtHaSbt(transObj2Int(wkMap.get("A_KEIHODT_HA_SBT")));
        // 警報日時識別（復旧）
        dataBo.setKeihodtFuSbt(transObj2Int(wkMap.get("A_KEIHODT_FU_SBT")));
        // 駆付状態名称
        dataBo.setKaketukeNm((String) wkMap.get("A_KAKETUKE_NM"));
        // カード番号
        dataBo.setCardNo((String) wkMap.get("A_CARD_NO"));
        // 対応発行日時
        dataBo.setTaiouHakkouMdt(transObj2Tms(wkMap.get("A_TAIOU_HAKKOU_MDT")));
        // 会社名（対応発行）
        dataBo.setTaiouHakkouKnm((String) wkMap.get("A_TAIOU_HAKKOU_KNM"));
        // 部署名（対応発行）
        dataBo.setTaiouHakkouBnm((String) wkMap.get("A_TAIOU_HAKKOU_BNM"));
        // 担当者（対応発行）
        dataBo.setTaiouHakkouNm((String) wkMap.get("A_TAIOU_HAKKOU_NM"));
        // 発生・復旧区分
        dataBo.setHeHuKbn((String) wkMap.get("A_HE_HU_KBN"));
        // 対応履歴項目です。↑

        // 対応基本ID
        dataBo.setTaiouId(transObj2Long(wkMap.get("A_TAIOU_ID")));
        // 連絡・情報配信履歴ID
        dataBo.setRenHaisnSId(transObj2Long(wkMap.get("A_REN_HAISN_S_ID")));
        // 連絡先区分
        dataBo.setRenrakuKbn(transObj2Int(wkMap.get("A_RENRAKU_KBN")));

        // 警報日時識別
        dataBo.setKeihodtSbt(transObj2Int(wkMap.get("A_KEIHODT_SBT")));
        // Ｍ系・ＳＩＲＵ識別フラグ
        dataBo.setMbFlg(transObj2Int(wkMap.get("A_MB_FLG")));
        // 復旧警報ＩＤ
        dataBo.setRecvId(transObj2Long(wkMap.get("A_RECV_ID")));
        // 警報識別CD
        dataBo.setKeihoSibtCd(transObj2Int(wkMap.get("A_KEIHO_SIBT_CD")));
        // 警報識別詳細CD
        dataBo.setKeihoSistCd(transObj2Int(wkMap.get("A_KEIHO_SIST_CD")));
        // 警報ID
        dataBo.setKeihoId(transObj2Long(wkMap.get("A_KEIHO_ID")));

        // 対応完了日時
        dataBo.setTaiouKanMdt(transObj2Tms(wkMap.get("A_TAIOU_KAN_MDT")));
        // 会社名（対応完了）
        dataBo.setTaiouEndKnm((String) wkMap.get("A_TAIOU_END_KNM"));
        // 部署名（対応完了）
        dataBo.setTaiouEndBnm((String) wkMap.get("A_TAIOU_END_BNM"));
        // 担当者（対応完了）
        dataBo.setTaiouEndNm((String) wkMap.get("A_TAIOU_END_NM"));
        // 対応区分ＣＤ
        dataBo.setTaiouKbn(transObj2Int(wkMap.get("A_TAIOU_KBN")));
        // 対応区分名称
        dataBo.setTaiouKbnNm((String) wkMap.get("A_TAIOU_KBN_NM"));
        // 相手先会社名称
        dataBo.setAudiCompNm((String) wkMap.get("A_AUDI_COMP_NM"));
        // 相手先部門名称
        dataBo.setAudiBumnNm((String) wkMap.get("A_AUDI_BUMN_NM"));
        // 相手先対応者名（混在）
        dataBo.setAudiTaioTaNm((String) wkMap.get("A_AUDI_TAIO_TA_NM"));
        // 連絡方向
        dataBo.setRenrakuDom(transObj2Int(wkMap.get("A_RENRAKU_DOM")));
        // 自社名称
        dataBo.setJisya((String) wkMap.get("A_JISYA"));
        // 自部門名称
        dataBo.setJibmn((String) wkMap.get("A_JIBMN"));
        // 対応者名称
        dataBo.setTaiouNm((String) wkMap.get("A_TAIOU_NM"));
        // 対応内容
        dataBo.setTaiouNaiyo((String) wkMap.get("A_TAIOU_NAIYO"));
        // 送信手段ＣＤ
        dataBo.setSoshinCd(transObj2Int(wkMap.get("A_SOSHIN_CD")));
        // 相手先連絡番号
        dataBo.setAudiTel((String) wkMap.get("A_AUDI_TEL"));
        // 連絡結果
        dataBo.setRenrakuKeka(transObj2Int(wkMap.get("A_RENRAKU_KEKA")));
        // 連絡結果名称
        dataBo.setRenrakuKekaNm((String) (wkMap.get("A_RENRAKU_KEKA_NM")));
        // 連絡送信ＣＤ
        dataBo.setRenrakuSCd(transObj2Int(wkMap.get("A_RENRAKUS_CD")));
        // 連絡送信名称
        dataBo.setRenrakuSNm((String) (wkMap.get("A_RENRAKUS_NM")));
        // NG要因
        dataBo.setNgYouin((String) wkMap.get("A_NG_YOUIN"));
        // NG要因名称
        dataBo.setNgYouinNm((String) wkMap.get("A_NG_YOUIN_NM"));
        // メール受領確認日時
        dataBo.setAudiJryoDt(transObj2Tms(wkMap.get("A_AUDI_JRYO_DT")));
        // 警報計測値グループID
        dataBo.setKeisokuGid(transObj2Long(wkMap.get("A_KEISOKU_GID")));
        // 診断グループ識別
        dataBo.setShindanG((String) wkMap.get("A_SHINDAN_G"));
        // RE試験中フラグ
        dataBo.setResikenFlg(transObj2Int(wkMap.get("A_RESIKEN_FLG")));
        // 装置試験中フラグ
        dataBo.setSikenFlg(transObj2Int(wkMap.get("A_SIKEN_FLG")));
        // 遠隔試験中フラグ
        dataBo.setEnsikenFlg(transObj2Int(wkMap.get("A_ENSIKEN_FLG")));
        // 新設中試験モードフラグ
        dataBo.setSinsetuFlg(transObj2Int(wkMap.get("A_SINSETU_FLG")));
        // 状況区分ＣＤ
        dataBo.setJyotaiKbnCd(transObj2Int(wkMap.get("A_JYOTAI_KBN_CD")));
        // 警報マスクフラグ
        dataBo.setKeihoMskFlg(transObj2Int(wkMap.get("A_KEIHO_MSK_FLG")));
        // 警報マスク中フラグ
        dataBo.setKeihoMskcFlg(transObj2Int(wkMap.get("A_KEIHO_MSKC_FLG")));
        // 停電マスクフラグ
        dataBo.setTidenmskFlg(transObj2Int(wkMap.get("A_TIDENMSK_FLG")));
        // 停電マスク中フラグ
        dataBo.setTidenmskcFlg(transObj2Int(wkMap.get("A_TIDENMSKC_FLG")));
        // 通信異常マスク中フラグ
        dataBo.setTushincFlg(transObj2Int(wkMap.get("A_TUSHINC_FLG")));
        // 放電マスク中フラグ
        dataBo.setHoudenFlg(transObj2Int(wkMap.get("A_HOUDEN_FLG")));
        // B系マスク中フラグ
        dataBo.setBkeiFlg(transObj2Int(wkMap.get("A_BKEI_FLG")));
        // 連絡・情報配信識別ＣＤ
        dataBo.setRenHaisnSbt(transObj2Int(wkMap.get("A_REN_HAISN_SBT")));
        // 連絡先（ＴＥＬ・ＦＡＸ・メール）
        dataBo.setRenrakuTfm((String) wkMap.get("A_RENRAKU_TFM"));
        // 連絡先会社名称
        dataBo.setRenrakuCompNm((String) wkMap.get("A_RENRAKU_COMP_NM"));
        // 連絡先部署名称
        dataBo.setRenrakuBumnNm((String) wkMap.get("A_RENRAKU_BUMN_NM"));
        // 連絡先相手名称
        dataBo.setRenrakuAiteNm((String) wkMap.get("A_RENRAKU_AITE_NM"));
        // 対応元会社名称
        dataBo.setTaiouCompNm((String) wkMap.get("A_TAIOU_COMP_NM"));
        // 対応元部署名称
        dataBo.setTaiouBumnNm((String) wkMap.get("A_TAIOU_BUMN_NM"));
        // 対応者名称
        dataBo.setTaiouNm((String) wkMap.get("A_TAIOU_NM"));
        // 連絡内容
        dataBo.setRenrakuNaiyo((String) wkMap.get("A_RENRAKU_NAIYO"));
        // 自動／手動区分ＣＤ
        dataBo.setAutoKbnCd(transObj2Int(wkMap.get("A_AUTO_KBN_CD")));
        // 遠隔制御項目
        dataBo.setSeigyokomoku((String) wkMap.get("A_SEIGYOKOMOKU"));
        // 制御区分
        dataBo.setContlKbn(transObj2Int(wkMap.get("A_CONTL_KBN")));
        // 制御・リレー番号
        dataBo.setSeigyoRelayNo(transObj2Int(wkMap.get("A_SEIGYO_RELAY_NO")));
        // メッセージ内容
        dataBo.setMessageNyu((String) wkMap.get("A_MESSAGE_NYU"));
        // 設定不可情報CD
        dataBo.setSteHukaCd((String) wkMap.get("A_STE_HUKA_CD"));
        // 制御不可情報名称
        dataBo.setSeigyofukainfoNm((String) wkMap.get("A_SEIGYOFUKAINFO_NM"));
        // 時計情報
        dataBo.setTime(transObj2Tms(wkMap.get("A_TIME")));
        // デバイス識別フラグ
        dataBo.setDivSbtFlg(transObj2Int(wkMap.get("A_DIV_SBT_FLG")));
        // デバイス名称
        dataBo.setDivNm((String) wkMap.get("A_DIV_NM"));
        // ゾーン番号
        dataBo.setZoneNo((String) wkMap.get("A_ZONE_NO"));
        // MACS空調ユニット番号
        dataBo.setUnitNo((String) wkMap.get("A_UNIT_NO"));
        // 制御番号
        dataBo.setSeigyoNo(transObj2Int(wkMap.get("A_SEIGYO_NO")));
        // 吸込み温度設定値（制御実施前）
        dataBo.setOndoMaeS((String) wkMap.get("A_ONDO_MAE_S"));
        // 吹出し温度設定値（制御実施前）
        dataBo.setOndoMaeH((String) wkMap.get("A_ONDO_MAE_H"));
        // 室内温度（制御実施前）
        dataBo.setSituOndoMae((String) wkMap.get("A_SITU_ONDO_MAE"));
        // 運転モードＣＤ
        dataBo.setUntnCd(transObj2Int(wkMap.get("A_UNTN_CD")));
        // 温度設定値
        dataBo.setOndoSet((String) wkMap.get("A_ONDO_SET"));
        // 温度設定値(制御後)
        dataBo.setOndoSetAfter((String) wkMap.get("A_ONDO_SET_AFTER"));
        // 状態種別フラグ
        dataBo.setJyotaisbtFlg(transObj2Int(wkMap.get("A_JYOTAISBT_FLG")));
        // 試験要求開始日時
        dataBo.setSikenYokyuDt(transObj2Tms(wkMap.get("A_SIKEN_YOKYU_DT")));
        // 試験終了（タイムアウト）日時
        dataBo.setSikenEndDt(transObj2Tms(wkMap.get("A_SIKEN_END_DT")));
        // 試験結果（M系）CD
        dataBo.setSikenkmCd(transObj2Int(wkMap.get("A_SIKENKM_CD")));
        // 試験結果（B系）CD
        dataBo.setSikenkbCd(transObj2Int(wkMap.get("A_SIKENKB_CD")));
        // 発生中警報SMJ（M系）有無フラグ
        dataBo.setKeihoSmjmFlg(transObj2Int(wkMap.get("A_KEIHO_SMJM_FLG")));
        // 発生中警報MJ（M系）有無フラグ
        dataBo.setKeihoMjmFlg(transObj2Int(wkMap.get("A_KEIHO_MJM_FLG")));
        // 発生中警報停電（M系）有無フラグ
        dataBo.setKeihoTeimFlg(transObj2Int(wkMap.get("A_KEIHO_TEIM_FLG")));
        // 発生中警報MN（M系）有無フラグ
        dataBo.setKeihoMnmFlg(transObj2Int(wkMap.get("A_KEIHO_MNM_FLG")));
        // 発生中警報MJ（B系）有無フラグ
        dataBo.setKeihoMjbFlg(transObj2Int(wkMap.get("A_KEIHO_MJB_FLG")));
        // 発生中警報MN（B系）有無フラグ
        dataBo.setKeihoMnbFlg(transObj2Int(wkMap.get("A_KEIHO_MNB_FLG")));
        // 確認決定日時
        dataBo.setYokukaiMdt(transObj2Tms(wkMap.get("A_YOKUKAI_MDT")));
        // エラーＣＤ
        dataBo.setErrorCd((String) wkMap.get("A_ERROR_CD"));
        // 試験結果（M系）
        dataBo.setSikenkm((String) wkMap.get("A_SIKENKM"));
        // 試験結果（B系）
        dataBo.setSikenkb((String) wkMap.get("A_SIKENKB"));
        // 試験状態
        dataBo.setSknjis((String) wkMap.get("A_SKNJIS"));
        // 資産管理会社名称（混在）
        dataBo.setSisnkaiTaNm((String) wkMap.get("A_SISNKAI_TA_NM"));
        // 連絡・情報配信識別名称
        dataBo.setRenHaisnSbtNm((String) wkMap.get("A_REN_HAISN_SBT_NM"));
        // 送信手段名称
        dataBo.setSoshinNm((String) wkMap.get("A_SOSHIN_NM"));
        // 自動／手動区分名称
        dataBo.setAutoKbnNm((String) wkMap.get("A_AUTO_KBN_NM"));
        // ブロック支店履歴ＩＤ
        dataBo.setSitenRid(transObj2Long(wkMap.get("A_SITEN_RID")));
        // 県域支店履歴ＩＤ
        dataBo.setEigyoRid(transObj2Long(wkMap.get("A_EIGYO_RID")));
        // サービスセンタ履歴ＩＤ
        dataBo.setScRid(transObj2Long(wkMap.get("A_SC_RID")));
        // ビル履歴ＩＤ
        dataBo.setBillRid(transObj2Long(wkMap.get("A_BILL_RID")));
        // 監視装置履歴ＩＤ
        dataBo.setSotiRid(transObj2Long(wkMap.get("A_KSOUCHI_RID")));
        // 資産管理会社履歴ＩＤ（ビル）
        dataBo.setSisnkaiBkRid(transObj2Long(wkMap.get("A_SISNKAI_BK_RID")));
        // 資産管理会社履歴ＩＤ（装置）
        dataBo.setSisnkaiSoRid(transObj2Long(wkMap.get("A_SISNKAI_SO_RID")));
        // 資産管理事業所履歴ＩＤ
        dataBo.setSisnjgshRid(transObj2Long(wkMap.get("A_SISNJGSH_RID")));
        // 対応装置種別ＣＤ
        dataBo.setTaiouSotiSbtCd(transObj2Int(wkMap.get("A_TAIOU_SOTISBT_CD")));
        // 共有フラグ
        dataBo.setKyoyuFlg(transObj2Int(wkMap.get("A_KYOYU_FLG")));
        // 設置フロア名称（混在）
        dataBo.setFloorTaNm((String) wkMap.get("A_FLOOR_TA_NM"));

        return dataBo;
    }

    /**
     * <p>[概 要] 検索結果からBOのリストを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエスト情報
     * @param srchDataMap 編集元データ
     * @param dataBo 結果格納用BO
     */
    private void setEventDetailSrchInfo(EventHistorySrchReqBO req,
                                                    Map srchDataMap, EventHistorySrchDataBO dataBo) {

        Map wkMap = srchDataMap;

        Timestamp time = null;

        // 装置フラグ(1:監視装置, 2:センタ接続装置, 3:情報転送装置, 4:情報転送装置ユニット, 5:簡易RE)
        int sotiFlg = 0;

        // 比較基準となる更新日付を取得
        if (wkMap.get("A_SOTI_REC_TIMESTAMP") != null) {
            sotiFlg = 1;
            time = (Timestamp) wkMap.get("A_SOTI_REC_TIMESTAMP");
        } else if (wkMap.get("A_CENTER_TIMESTAMP") != null) {
            sotiFlg = 2;
            time = (Timestamp) wkMap.get("A_CENTER_TIMESTAMP");
        } else if (wkMap.get("A_XFER_REC_TIMESTAMP") != null) {
            sotiFlg = 3;
            time = (Timestamp) wkMap.get("A_XFER_REC_TIMESTAMP");
        } else if (wkMap.get("A_XFERUNIT_TIMESTAMP") != null) {
            sotiFlg = 4;
            time = (Timestamp) wkMap.get("A_XFERUNIT_TIMESTAMP");
        } else if (wkMap.get("A_KANNIRE_TIMESTAMP") != null) {
            sotiFlg = 5;
            time = (Timestamp) wkMap.get("A_KANNIRE_TIMESTAMP");
        }

        // センタ接続装置
        if (sotiFlg == 1
            && (Timestamp) wkMap.get("A_CENTER_TIMESTAMP") != null
            && time.before((Timestamp) wkMap.get("A_CENTER_TIMESTAMP"))) {
            sotiFlg = 2;
            time = (Timestamp) wkMap.get("A_CENTER_TIMESTAMP");
        }
        // 情報転送装置
        if (sotiFlg != 0 && sotiFlg <= 2
            && wkMap.get("A_XFER_REC_TIMESTAMP") != null
            && time.before((Timestamp) wkMap.get("A_XFER_REC_TIMESTAMP"))) {
            sotiFlg = 3;
            time = (Timestamp) wkMap.get("A_XFER_REC_TIMESTAMP");
        }
        // 情報転送装置ユニット
        if (sotiFlg != 0 && sotiFlg <= 3
            && wkMap.get("A_XFERUNIT_TIMESTAMP") != null
            && time.before((Timestamp) wkMap.get("A_XFERUNIT_TIMESTAMP"))) {
            sotiFlg = 4;
            time = (Timestamp) wkMap.get("A_XFERUNIT_TIMESTAMP");
        }
        // 簡易RE
        if (sotiFlg != 0 && sotiFlg <= 4
            && wkMap.get("A_KANNIRE_TIMESTAMP") != null
            && time.before((Timestamp) wkMap.get("A_KANNIRE_TIMESTAMP"))) {
            sotiFlg = 5;
            time = (Timestamp) wkMap.get("A_KANNIRE_TIMESTAMP");
        }

        // 装置名称を設定する。
        if (sotiFlg ==  1) {

            if (MHH.isDebug()) {
                MHH.debug("監視装置テーブルから装置名称を取得する。");
            }
            // 監視装置ＩＤ
            dataBo.setSotiId((String) wkMap.get("A_SOTI_ID"));
            // 監視装置履歴ＩＤ
            dataBo.setSotiRid(transObj2Long(wkMap.get("A_KSOUCHI_RID")));
            // 監視装置名称（共有）
            dataBo.setSotNm1((String) wkMap.get("A_SOT_NM1"));
            // 監視装置名称（個別）
            dataBo.setSotNm2((String) wkMap.get("A_SOT_NM2"));
            // 号器
            dataBo.setGoki(transObj2Int(wkMap.get("A_GOKI")));

        } else if (sotiFlg == 2) {

            if (MHH.isDebug()) {
                MHH.debug("センタ接続装置テーブルから装置名称を取得する。");
            }
            // 監視装置ＩＤ
            dataBo.setSotiId((String) wkMap.get("A_CENTER_DIV_ID"));
            // 監視装置履歴ＩＤ
            dataBo.setSotiRid(transObj2Long(wkMap.get("A_CENTER_DIV_RID")));
            // センタ接続装置名称（共有）
            dataBo.setSotNm1((String) wkMap.get("A_CENTER_CNM"));
            // センタ接続装置名称（個別）
            dataBo.setSotNm2((String) wkMap.get("A_CENTER_KNM"));
            // 号器（センタ接続装置）
            dataBo.setGoki(transObj2Int(wkMap.get("A_CENTER_GOKI")));
            // 設備郡名称
            dataBo.setSotignNm(STR_NULL);
            // 設備種別郡名称
            dataBo.setSotisbtNm(STR_NULL);

        } else if (sotiFlg == 3) {

            if (MHH.isDebug()) {
                MHH.debug("情報転送装置テーブルから装置名称を取得する。");
            }
            // 監視装置ＩＤ
            dataBo.setSotiId((String) wkMap.get("A_XFER_ID"));
            // 監視装置履歴ＩＤ
            dataBo.setSotiRid(transObj2Long(wkMap.get("A_XFER_RID")));
            // 情報転送装置名称（共有）
            dataBo.setSotNm1((String) wkMap.get("A_XFER_CNM"));
            // 情報転送装置名称（個別）
            dataBo.setSotNm2((String) wkMap.get("A_XFER_KNM"));
            // 号器（情報転送装置）
            dataBo.setGoki(transObj2Int(wkMap.get("A_XFER_GOKI")));
            // 設備郡名称
            dataBo.setSotignNm(STR_NULL);
            // 設備種別郡名称
            dataBo.setSotisbtNm(STR_NULL);

        } else if (sotiFlg == 4) {

            if (MHH.isDebug()) {
                MHH.debug("情報転送装置ユニットテーブルから装置名称を取得する。");
            }
            // 監視装置ＩＤ
            dataBo.setSotiId((String) wkMap.get("A_XFERUNIT_ID"));
            // 監視装置履歴ＩＤ
            dataBo.setSotiRid(transObj2Long(wkMap.get("A_XFERUNIT_RID")));
            // 情報転送装置ユニット名称（共有）
            dataBo.setSotNm1((String) wkMap.get("A_XFERUNIT_CNM"));
            // 情報転送装置ユニット名称（個別）
            dataBo.setSotNm2((String) wkMap.get("A_XFERUNIT_KNM"));
            // 号器（情報転送装置ユニット）
            dataBo.setGoki(transObj2Int(wkMap.get("A_XFERUNIT_GOKI")));
            // 設備郡名称
            dataBo.setSotignNm(STR_NULL);
            // 設備種別郡名称
            dataBo.setSotisbtNm(STR_NULL);

        } else if (sotiFlg == 5) {

            if (MHH.isDebug()) {
                MHH.debug("簡易REテーブルから装置名称を取得する。");
            }
            // 監視装置ＩＤ
            dataBo.setSotiId((String) wkMap.get("A_KANNIRE_ID"));
            // 監視装置履歴ＩＤ
            dataBo.setSotiRid(transObj2Long(wkMap.get("A_KANNIRE_RID")));
            // 簡易RE名称（共有）
            dataBo.setSotNm1((String) wkMap.get("A_KANNIRE_CNM"));
            // 簡易RE名称（個別）
            dataBo.setSotNm2((String) wkMap.get("A_KANNIRE_KNM"));
            // 号器（簡易RE）
            dataBo.setGoki(transObj2Int(wkMap.get("A_KANNIRE_GOKI")));
            // 設備郡名称
            dataBo.setSotignNm(STR_NULL);
            // 設備種別郡名称
            dataBo.setSotisbtNm(STR_NULL);

        }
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
     * <p>[概 要] Objectからlongへ変換する関数です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param obj 編集元データ
     * @return 編集済みデータ
     */
    private long transObj2Long(Object obj) {
        long rtnLong = NullValueConstants.LONG_NULL;
        if (obj != null) {
            rtnLong = Long.parseLong(obj.toString());
        }
        return rtnLong;
    }

    /**
     * <p>[概 要] ObjectからTimestampへ変換する関数です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param obj 編集元データ
     * @return 編集済みデータ
     */
    private Timestamp transObj2Tms(Object obj) {
        return (obj == null) ? null : (new Timestamp(((java.util.Date) obj)
                .getTime()));
    }

    /**
     * <p>[概 要] 監視装置名称（個別、共有）、号器の取得時の判定を行います。</p>
     * <p>[詳 細] 条件にしたがってセンタ接続装置、情報転送装置、情報転送装置ユニット、簡易REの
     *            いずれかのエンティティから、監視装置名称（個別、共有）、号器を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param wkMap 検索結果のマップ
     */
    private void getDeviceNm(Map wkMap) {

        // 監視装置名称(共有/個別)・号器の編集
        int keihoSibtCd = transObj2Int(wkMap.get("A_KEIHO_SIBT_CD"));
        int keihoSistCd = transObj2Int(wkMap.get("A_KEIHO_SIST_CD"));
        // CWK2-0069SI4 追加開始
        // 警報種別の取得
        int keihousbtCd = transObj2Int(wkMap.get("A_KEIHOUSBT_CD"));
        // CWK2-0069SI4 追加終了

        if (keihoSibtCd == KeihoSibtCdConstants.COMM_TROUBLE) {
            // 警報識別：５
            if (keihoSistCd == KeihoSistCdConstants.BASE_ERROR
                    || keihoSistCd == KeihoSistCdConstants.MURE_COMM_ERROR) {
                // 警報識別詳細：７ or ８
                // センタ接続装置Enから取得
                wkMap.put("A_SOTI_ID",     wkMap.get("A_CENTER_DIV_ID"));
                wkMap.put("A_KSOUCHI_RID", wkMap.get("A_CENTER_DIV_RID"));
                wkMap.put("A_SOT_NM1",     wkMap.get("A_CENTER_DIV_C_NM"));
                wkMap.put("A_SOT_NM2",     wkMap.get("A_CENTER_DIV_K_NM"));
                wkMap.put("A_GOKI",        wkMap.get("A_GOKI3"));
                wkMap.put("A_TAIOU_SOTISBT_CD", "2");
                // 監視装置外から取得した場合は、強制的に｢ー｣を設定
                // 装置群名称、装置種別群名称はEnに存在しない為
                wkMap.put("A_SOTIGN_NM",   STR_NULL);
                wkMap.put("A_SOTISBT_NM",  STR_NULL);
            } else if (keihoSistCd == KeihoSistCdConstants.RE_COMM_ERROR
                    || keihoSistCd == KeihoSistCdConstants.BIZ_RGLT) {
                // 警報識別詳細：９ or １６
                // 情報転送装置Enから取得
                wkMap.put("A_SOTI_ID",     wkMap.get("A_XFER_ID"));
                wkMap.put("A_KSOUCHI_RID", wkMap.get("A_XFER_RID"));
                wkMap.put("A_SOT_NM1",     wkMap.get("A_XFER_CNM"));
                wkMap.put("A_SOT_NM2",     wkMap.get("A_XFER_KNM"));
                wkMap.put("A_GOKI",        wkMap.get("A_GOKI1"));
                wkMap.put("A_TAIOU_SOTISBT_CD", "3");
                // 監視装置外から取得した場合は、強制的に｢ー｣を設定
                // 装置群名称、装置種別群名称はEnに存在しない為
                wkMap.put("A_SOTIGN_NM",   STR_NULL);
                wkMap.put("A_SOTISBT_NM",  STR_NULL);
            } else if (keihoSistCd == KeihoSistCdConstants.SLU_COMM_ERROR
                    || keihoSistCd == KeihoSistCdConstants.MLU_COMM_ERROR
                    || keihoSistCd == KeihoSistCdConstants.FU_COMM_ERROR) {
                // 警報識別詳細：１０ or １１ or １２
                // 情報転送装置ユニットEnから取得
                wkMap.put("A_SOTI_ID",     wkMap.get("A_XFERUNIT_ID"));
                wkMap.put("A_KSOUCHI_RID", wkMap.get("A_XFERUNIT_RID"));
                wkMap.put("A_SOT_NM1",     wkMap.get("A_XFERUNIT_CNM"));
                wkMap.put("A_SOT_NM2",     wkMap.get("A_XFERUNIT_KNM"));
                wkMap.put("A_GOKI",        wkMap.get("A_GOKI2"));
                wkMap.put("A_TAIOU_SOTISBT_CD", "4");
                // 監視装置外から取得した場合は、強制的に｢ー｣を設定
                // 装置群名称、装置種別群名称はEnに存在しない為
                wkMap.put("A_SOTIGN_NM",   STR_NULL);
                wkMap.put("A_SOTISBT_NM",  STR_NULL);
            } else if (keihoSistCd == KeihoSistCdConstants.BKUPRE_COMM_ERROR) {
                // 警報識別詳細：１５
                // 簡易ＲＥEnから取得
                wkMap.put("A_SOTI_ID",     wkMap.get("A_KANNIRE_ID"));
                wkMap.put("A_KSOUCHI_RID", wkMap.get("A_KANNIRE_RID"));
                wkMap.put("A_SOT_NM1",     wkMap.get("A_KANNIRE_CNM"));
                wkMap.put("A_SOT_NM2",     wkMap.get("A_KANNIRE_KNM"));
                wkMap.put("A_GOKI",        wkMap.get("A_GOKI4"));
                wkMap.put("A_TAIOU_SOTISBT_CD", "5");
                // 監視装置外から取得した場合は、強制的に｢ー｣を設定
                // 装置群名称、装置種別群名称はEnに存在しない為
                wkMap.put("A_SOTIGN_NM",   STR_NULL);
                wkMap.put("A_SOTISBT_NM",  STR_NULL);
            } else {
                // 監視装置から取得
                if (wkMap.get("A_SOTI_ID") != null) {
                    wkMap.put("A_TAIOU_SOTISBT_CD", "1");
                }
            }
        // CWK2-0069SI4 追加開始
        // 警報識別が「1：地気変化通知」
        // 且つ 警報識別詳細が「0：未設定」の場合
        } else if (keihoSibtCd == KeihoSibtCdConstants.CHANGE_GROUND
                && keihoSistCd == KeihoSistCdConstants.NON_SETUP) {

            // 警報種別が「100：RE試験中」の場合
            if (keihousbtCd == KeihouSbtCdConstants.RE_TESTING) {
                // 情報転送装置Enから取得
                wkMap.put("A_SOTI_ID",     wkMap.get("A_XFER_ID"));
                wkMap.put("A_KSOUCHI_RID", wkMap.get("A_XFER_RID"));
                wkMap.put("A_SOT_NM1",     wkMap.get("A_XFER_CNM"));
                wkMap.put("A_SOT_NM2",     wkMap.get("A_XFER_KNM"));
                wkMap.put("A_GOKI",        wkMap.get("A_GOKI1"));
                wkMap.put("A_TAIOU_SOTISBT_CD", "3");
                // 監視装置外から取得した場合は、強制的に｢ー｣を設定
                // 装置群名称、装置種別群名称はEnに存在しない為
                wkMap.put("A_SOTIGN_NM",   STR_NULL);
                wkMap.put("A_SOTISBT_NM",  STR_NULL);
            // 警報種別が「100：RE試験中」以外
            } else {
                // Ｍ系・簡易ＲＥ識別フラグを取得する
                int mbFlg = transObj2Int(wkMap.get("A_MB_FLG"));
                // Ｍ系・簡易ＲＥ識別フラグが「１：簡易ＲＥ」の場合
                if (mbFlg == MbFlgConstants.BKUPRE) {
                    // 簡易ＲＥEnから取得
                    wkMap.put("A_SOTI_ID",     wkMap.get("A_KANNIRE_ID"));
                    wkMap.put("A_KSOUCHI_RID", wkMap.get("A_KANNIRE_RID"));
                    wkMap.put("A_SOT_NM1",     wkMap.get("A_KANNIRE_CNM"));
                    wkMap.put("A_SOT_NM2",     wkMap.get("A_KANNIRE_KNM"));
                    wkMap.put("A_GOKI",        wkMap.get("A_GOKI4"));
                    wkMap.put("A_TAIOU_SOTISBT_CD", "5");
                    // 監視装置外から取得した場合は、強制的に｢ー｣を設定
                    // 装置群名称、装置種別群名称はEnに存在しない為
                    wkMap.put("A_SOTIGN_NM",   STR_NULL);
                    wkMap.put("A_SOTISBT_NM",  STR_NULL);
                } else {
                    // 監視装置から取得
                    if (wkMap.get("A_SOTI_ID") != null) {
                        wkMap.put("A_TAIOU_SOTISBT_CD", "1");
                    }
                }
            }
        // CWK2-0069SI4 追加終了
        } else {
            // 監視装置から取得
            if (wkMap.get("A_SOTI_ID") != null) {
                wkMap.put("A_TAIOU_SOTISBT_CD", "1");
            }
        }
    }

    /**
     * <p>[概 要] イベント履歴検索設定機能用データBOを取得するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @param wkMap 検索結果のマップ
     * @return イベント履歴検索設定機能用データBO
     */
    private EventHistorySrchDataBO getDataBo(EventHistorySrchReqBO req, Map wkMap) {

        // 監視装置名称(共有/個別)・号器の編集
        getDeviceNm(wkMap);

        EventHistorySrchDataBO dataBo = setDetailSrchInfo(req, wkMap);

        // 警報パターンを設定します。
        dataBo.setAlarmPattern(getAlarmPattern(req, wkMap));

        return dataBo;
    }

    /**
     * <p>[概 要] イベント履歴検索設定用時間しきい値情報BOを取得するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param wkMap 検索結果
     * @return イベント履歴検索設定用時間しきい値情報BO
     */
    private EventHistoryTimeSikiGetBO getTimeSikiBo(Map wkMap) {
        EventHistoryTimeSikiGetBO dataBo = new EventHistoryTimeSikiGetBO();

        // 設定値識別名称1
        dataBo.setSetteisbtNm1((String)wkMap.get("A_SETTEISBT_NM1"));
        // 設定値識別名称2
        dataBo.setSetteisbtNm2((String)wkMap.get("A_SETTEISBT_NM2"));
        // 時間しきい値1設定値
        dataBo.setTm1Value(transObj2Int(wkMap.get("A_TM1_VALUE")));
        // 時間しきい値2設定値
        dataBo.setTm2Value(transObj2Int(wkMap.get("A_TM2_VALUE")));

        return dataBo;
    }

    /**
     * <p>[概 要] イベント履歴検索設定用警報計測値情報BOを取得するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param wkMap 検索結果
     * @return イベント履歴検索設定用警報計測値情報BO
     */
    private EventMeasValInfoGetBO getAlarmKeisokuBo(Map wkMap) {
        EventMeasValInfoGetBO dataBo = new EventMeasValInfoGetBO();

        // 計測値
        dataBo.setKeisoku((BigDecimal)wkMap.get("A_KEISOKU"));
        // 設定値識別ＣＤ
        dataBo.setSetteisbtCd(transObj2Int(wkMap.get("A_SETTEISBT_CD")));
        // 設定値識別名称
        dataBo.setSetteisbtNm((String)wkMap.get("A_SETTEISBT_NM"));
        // 計測内容名称
        dataBo.setKeisokuNm((String)wkMap.get("A_KEISOKU_NM"));
        // 計測単位名称
        dataBo.setKeisokutaniNm((String)wkMap.get("A_KEISOKUTANI_NM"));
        // 極性
        dataBo.setKyokusei((String)wkMap.get("A_KYOKUSEI"));
        // 計測値エラー
        dataBo.setKeisokuErrCd(transObj2Int(wkMap.get("A_KEISOKU_ERR_CD")));
        // しきい値設定値
        dataBo.setSikiValue((BigDecimal)wkMap.get("A_SIKI_VALUE"));
        // v2_2-28 追加開始
        // 設定値状態識別名称
        dataBo.setSetteiJyotaiSbtNm((String)wkMap.get("A_CODE_PROP1"));
        // 設定値状態識別CD
        dataBo.setSetteiJyotaiSbtCd((transObj2Int(wkMap.get("A_SETTEI_JYOTAISBT_CD"))));
        // v2_2-28 変更終了

        return dataBo;
    }

    /**
     * <p>[概 要] イベント履歴検索設定用警報確認情報BOを取得するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param wkMap 検索結果
     * @return イベント履歴検索設定用警報確認情報BO
     */
    private EventAlarmConfirmInfoGetBO getAlarmConfirmBo(Map wkMap) {
        EventAlarmConfirmInfoGetBO dataBo = new EventAlarmConfirmInfoGetBO();

        // 警報確認日時
        dataBo.setKakuninMdt(transObj2Tms(wkMap.get("A_KAKUNIN_MDT")));
        // CWK2-0082PT2 修正開始
//        // 端末名称
//        dataBo.setTermNm((String)wkMap.get("A_TERM_NM"));
        // 端末種別
        dataBo.setUserKbnNm((String)wkMap.get("A_USERKBN_NM"));
        // CWK2-0082PT2 修正終了
        // IPアドレス
        dataBo.setIpAddress((String)wkMap.get("A_IP_ADDRESS"));
        // 確認者所属会社名称
        dataBo.setKakuCompNm((String)wkMap.get("A_KAISYA_NM"));
        // 確認者所属部署名称
        dataBo.setKakuBumnNm((String)wkMap.get("A_BUSYO_NM"));
        // 警報確認者名称
        dataBo.setKakuninNm((String)wkMap.get("A_TANTOSYA_NM"));

        return dataBo;
    }

    /**
     * <p>[概 要] 警報履歴テーブルの取得項目のSQLを設定するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @param query SQL文字列
     * @param alarmFlg 警報フォーマットか
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void setAlarmHistorySelect(EventHistorySrchReqBO req, StringBuffer query,
            boolean alarmFlg) throws SQLException {

        // 故障・停電・しきい値の選択がある場合
        query.append(SELECT_SIKI_VALUE_SQL);
    }

    /**
     * <p>[概 要] 警報履歴テーブルのFROM句のSQLを設定するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @param query SQL文字列
     * @param alarmFlg 警報フォーマットか
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void setAlarmHistoryFrom(EventHistorySrchReqBO req, StringBuffer query,
            boolean alarmFlg) throws SQLException {

        // 故障・停電・しきい値の選択がある場合
        query.append(FROM_SIKI_VALUE_SQL);

        // v2_2-33 追加開始
        if (req.getOutJoken() == EventHistoryDispCP.OUTPUT_HAHUDT_PAIR) {
            query.append(FROM_ALARM_HIS_PAIR_SQL);
        }
        // v2_2-33 追加終了

    }

    /**
     * <p>[概 要] 警報パターンを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @param wkMap 検索結果
     * @return 警報パターン
     */
    private int getAlarmPattern(EventHistorySrchReqBO req, Map wkMap) {

        // 警報識別ＣＤ
        int keihoSibtCd = transObj2Int(wkMap.get("A_KEIHO_SIBT_CD"));

        // 警報種別ＣＤ
        int keihousbtCd = transObj2Int(wkMap.get("A_KEIHOUSBT_CD"));

        // CWK2-0316PT 修正開始
        // 検索条件が警報全てか、試験情報を選択されている場合
//        if (((req.getTroubleSrchFlg() && req.getTeiDenSrchFlg() && req.getSikiSrchFlg()
//                && req.getCommErrSrchFlg() && req.getSikiSrchFlg() && req.getTestSrchFlg())
//                || (req.getTestSrchFlg()))
//                && (transObj2Int(wkMap.get("A_RESIKEN_FLG")) == ReSikenFlgConstants.FLAG_ON)) {
        if (((req.getTroubleSrchFlg() && req.getTeiDenSrchFlg() && req.getSikiSrchFlg()
                && req.getCommErrSrchFlg() && req.getSikiSrchFlg() && req.getTestSrchFlg())
                || (req.getTestSrchFlg()))
                && ((keihousbtCd == KeihouSbtCdConstants.RE_TESTING) || (keihousbtCd == KeihouSbtCdConstants.DT))) {
        // CWK2-0316PT 修正終了

            // 試験情報とする
            return EventHistorySrchDataBO.M_CD_TESTRIREKI;
        } else {
            // 故障
            if ((keihoSibtCd == KeihoSibtCdConstants.CHANGE_GROUND
                    // 故障管理ID：0001313　修正開始
                    //|| keihoSibtCd == KeihoSibtCdConstants.MACRO)
                    || keihoSibtCd == KeihoSibtCdConstants.MACRO
                    || keihoSibtCd == KeihoSibtCdConstants.COMM_TROUBLE)
                    // 故障管理ID：0001313　修正終了
                    && (keihousbtCd == KeihouSbtCdConstants.SMJ
                        || keihousbtCd == KeihouSbtCdConstants.MJ
                        || keihousbtCd == KeihouSbtCdConstants.MN
                        || keihousbtCd == KeihouSbtCdConstants.ST
                        || keihousbtCd == KeihouSbtCdConstants.US)) {
                return EventHistorySrchDataBO.M_CD_TROUBLE;
            }
            // 停電
            // CW22-0263SI 変更開始
            //if (keihoSibtCd == KeihoSibtCdConstants.CHANGE_GROUND
            //        && keihousbtCd == KeihouSbtCdConstants.POWER_FAILURE) {
            if (keihousbtCd == KeihouSbtCdConstants.POWER_FAILURE) {
            // CW22-0263SI 変更終了
                return EventHistorySrchDataBO.M_CD_TEIDEN;
            }
            // しきい値
            if ((keihoSibtCd == KeihoSibtCdConstants.MEAS_THRESHOLD
                    || keihoSibtCd == KeihoSibtCdConstants.TIME_THRESHOLD)
                    && (keihousbtCd == KeihouSbtCdConstants.SMJ
                        || keihousbtCd == KeihouSbtCdConstants.MJ
                        || keihousbtCd == KeihouSbtCdConstants.MN
                        || keihousbtCd == KeihouSbtCdConstants.ST
                        || keihousbtCd == KeihouSbtCdConstants.US)) {
                return EventHistorySrchDataBO.M_CD_SIKI;
            }
            // 通信異常
            // CWK2-0068SI4 修正行
//            if (keihoSibtCd == KeihoSibtCdConstants.COMM_TROUBLE) {
            if (keihousbtCd == KeihouSbtCdConstants.COMM_TROUBLE) {
                return EventHistorySrchDataBO.M_CD_COMMERR;
            }
            // 試験情報
            // CWK2-0316PT 修正行
//            if (transObj2Int(wkMap.get("A_RESIKEN_FLG")) == ReSikenFlgConstants.FLAG_ON) {
            if ((keihousbtCd == KeihouSbtCdConstants.RE_TESTING) || (keihousbtCd == KeihouSbtCdConstants.DT)) {
                return EventHistorySrchDataBO.M_CD_TESTRIREKI;
            }
        }

        return NullValueConstants.INT_NULL;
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
    // CWK2-0040SI4 修正行
//    private void setSindanInfoWhere(EventHistorySrchReqBO req, SComDBAccessBO bo,
//            StringBuffer query, ArrayList altSearch) throws SQLException {
    private void setSindanInfoWhere(EventHistorySrchReqBO req, SComDBAccessBO bo, StringBuffer query,
                                    String tableNm, ArrayList altSearch, boolean dateflg) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        // CWK2-0040SI4 修正開始
//        SimpleDateFormat sdfTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//
//        // 診断のサブクエリ用
//        altSearch.add(sdfTime.format(new Date(req.getStartDt().getTime())));
//        altSearch.add(sdfTime.format(new Date(req.getOverDt().getTime())));
//
//        // SQL文を生成します。
//        StringBuffer sql = new StringBuffer();
//
//        // 情報表示端末ユーザor災対・情報端末orお客様監視端末で県域支店が指定されているユーザの場合
//        if ((req.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
//                || req.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
//                || req.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
//                && req.getSitenFlg() == 1) {
//
//            sql.append(" AND (A.A_SITEN_CD IN ");
//            sql.append("  (SELECT A_SITEN_CD FROM E_USER ");
//            sql.append("   WHERE A_TERM_ID = ? ");
//            sql.append("     AND A_USERKBN_CD = ? ");
//            sql.append("     AND A_EIGYO_CD = 0 ");
//            sql.append("     AND A_SC_CD = 0) ");
//            sql.append(" OR A.A_EIGYO_CD IN ");
//            sql.append("   (SELECT A_EIGYO_CD FROM E_USER ");
//            sql.append("    WHERE A_TERM_ID = ? ");
//            sql.append("      AND A_USERKBN_CD = ? ");
//            sql.append("      AND A_EIGYO_CD > 0 ");
//            sql.append("      AND A_SC_CD = 0) ");
//            sql.append(" OR A.A_SC_CD IN ");
//            sql.append("   (SELECT A_SC_CD FROM E_USER ");
//            sql.append("    WHERE A_TERM_ID = ? ");
//            sql.append("      AND A_USERKBN_CD = ? ");
//            sql.append("      AND A_EIGYO_CD > 0 ");
//            sql.append("      AND A_SC_CD > 0))");
//
//            altSearch.add(req.getTermId());
//            altSearch.add(transInt2Integer(req.getUserKbnCd()));
//            altSearch.add(req.getTermId());
//            altSearch.add(transInt2Integer(req.getUserKbnCd()));
//            altSearch.add(req.getTermId());
//            altSearch.add(transInt2Integer(req.getUserKbnCd()));
//        }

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
        // CWK2-0040SI4 修正終了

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

        // CWK2-0040SI4 修正行
        // ビルＩＤ条件の追加（ビルまたがりの装置検索を考慮）
//        if (req.getBillId() != null) {
        if (req.getBillId() != null && req.getSotiId() == null) {
            sql.append(" AND ").append(tableNm).append("A.A_BILL_ID = ? ");
            altSearch.add(req.getBillId().trim());
        }

        // CWK2-0040SI4 修正開始
//        // 監視装置ＩＤ条件の追加
//        if (req.getSotiId() != null) {
//            sql.append(" AND ((A.A_SOTI_ID = ? AND A.A_KO_SOTI_ID IS NULL) ");
//            sql.append(" OR  A.A_KO_SOTI_ID = ?) ");
//            altSearch.add(req.getSotiId().trim());
//            altSearch.add(req.getSotiId().trim());
//        }
        // CWK2-0040SI4 修正終了

        // 設置フロアＣＤ条件の追加
//        if (req.getFloorCd() != NullValueConstants.INT_NULL) {
        if (req.getFloorCd()  != NullValueConstants.INT_NULL && req.getSotiId() == null) {
            sql.append(" AND ").append(tableNm).append("A.A_FLOOR_CD = ? ");
            altSearch.add(transInt2Integer(req.getFloorCd()));
        }

        // CWK2-0040SI4 修正開始
        // 監視装置ＩＤ条件の追加
        if (req.getSotiId() != null) {
            sql.append(" AND (").append(tableNm).append("A.A_SOTI_ID = ? OR ")
                .append(tableNm).append("A.A_KO_SOTI_ID = ?) ");
            altSearch.add(req.getSotiId().trim());
            altSearch.add(req.getSotiId().trim());
        }
        // CWK2-0040SI4 修正終了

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

        // CWK2-0040SI4 修正開始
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
        // CWK2-0040SI4 修正終了

        if (sql.length() > 0) {
            query.append(sql.toString());
        }
    }

    /**
     * <p>[概 要] 診断情報用データBOを取得するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @param wkMap 検索結果のマップ
     * @return イベント履歴検索設定機能用データBO
     */
    private EventHistorySrchDataBO getSindanInfoDataBo(EventHistorySrchReqBO req, Map wkMap) {

        // CWK2-0040SI4 修正開始
//        // 監視装置名称(共有/個別)・号器・装置群名称・装置群種別名称の編集
//        if (wkMap.get("A_KO_SOTI_ID") != null) {
//            wkMap.put("A_SOT_NM1",    wkMap.get("A_KO_SOT_NM1"));
//            wkMap.put("A_SOT_NM2",    wkMap.get("A_KO_SOT_NM2"));
//            wkMap.put("A_GOKI",       wkMap.get("A_KO_GOKI"));
//            wkMap.put("A_SOTIGN_NM",  wkMap.get("A_KO_SOTIGN_NM"));
//            wkMap.put("A_SOTISBT_NM", wkMap.get("A_KO_SOTISBT_NM"));
//        }
        // CWK2-0040SI4 修正終了

        EventHistorySrchDataBO dataBo = setDetailSrchInfo(req, wkMap);

        // CWK2-0040SI4 修正開始
        dataBo.setKoSotiId((String)wkMap.get("A_KO_SOTI_ID"));          // 子監視装置ＩＤ
        dataBo.setKoSotiNm1((String)wkMap.get("A_KO_SOT_NM1"));         // 子監視装置名称（共有）
        dataBo.setKoSotiNm2((String)wkMap.get("A_KO_SOT_NM2"));         // 子監視装置名称（個別）
        dataBo.setKoGoki(transObj2Int(wkMap.get("A_KO_GOKI")));         // 子号器
        dataBo.setKoSotignNm((String)wkMap.get("A_KO_SOTIGN_NM"));      // 子装置群名称
        dataBo.setKoSotisbtNm((String)wkMap.get("A_KO_SOTISBT_NM"));    // 子装置種別郡名称
        // CWK2-0040SI4 修正終了

//        // 診断情報１
//        dataBo.setSindan1((String) wkMap.get("A_SINDAN1"));
        // CWK2-0040SI4 修正終了

        // 警報パターンを設定します。
        dataBo.setAlarmPattern(EventHistorySrchDataBO.M_CD_SINDAN);

        return dataBo;
    }

    // CWK2-0175PT2 追加開始
    /**
     * <p>[概 要] DBタイムアウト値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0180 PT2, CWK2-0181 PT2, CWK2-0182 PT2, CWK2-0183 PT2対応により追加。</p>
     * @param newQueryTimeOut DBタイムアウト値
     */
    public void setQueryTimeOut(int newQueryTimeOut) {
        queryTimeOut = newQueryTimeOut;
    }
    // CWK2-0175PT2 追加終了

}

/*
 * $Log: EventHistorySrchDataGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
