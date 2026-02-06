package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.common;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0160SI4 追加行
import jp.co.ntt_f.ops.common.constants.TaiouSotiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportBasicOutputBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoSearchBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応情報検索永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/03 CWK2-0146 SI3 SQL改善対応。
 *            2006/04/24 CWK2-0141SP 対応。
 *            2006/05/15 CWK2-0105SP, CWK2-0107SP, CWK2-0108SP 対応。
 *            2006/05/24 CWK2-0282SI3 対応。
 *            2006/06/05 CWK2-0160SI4 対応。
 *            2006/06/05 CWK2-0180 PT2 対応。
 *            2006/06/29 CWK2-0263PT2 対応。
 *            2006/07/28 CWK2-0027MA 対応。
 *            2007/01/15 v2_2-32 変更。
 *            2012/08/30 CWII-1547 SIバグ修正</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/04/03 中村 哲也 CWK2-0146 SI3 SQL改善対応
 * @author 2006/04/24 内海 淳 CWK2-0141SP 対応
 * @author 2006/05/15 山中 泉 CWK2-0105SP, CWK2-0107SP, CWK2-0108SP 対応
 * @author 2006/05/24 山中 泉 CWK2-0282SI3 対応
 * @author 2006/06/05 山中 泉 CWK2-0160SI4 対応
 * @author 2006/06/28 山口 優 CWK2-0180 PT2 ＤＢタイムアウト値
 * @author 2006/06/29 武正 貴嗣 CWK2-0263PT2 対応
 * @author 2006/07/28 内海 淳 CWK2-0027MA 対応
 * @author 2007/01/15 田中 正晃 v2_2-32 変更
 * @author 2012/08/30 尹 喜眞 CWII-1547 SIバグ修正
 */
public class SupportBasicListDAO implements ISelectDataAccessObject {

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SupportBasicListDAO.class);

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportBasicListDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応情報検索永続化DAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    // CWK2-0146 SI3 削除開始
//    /**
//     * ヒント句です。
//     */
//    private static final String HINT =
//                    DBUtil.createSelHint("", "SupportBasicListDAO");
    // CWK2-0146 SI3 削除終了

    // CWK2-0146 SI3 追加開始
    /**
     * ヒント句です。
     */
    private static final StringBuffer HINT_BASE =
                    new StringBuffer("INDEX(B E_JOHOKBN_P) ").append
                                    ("INDEX(C E_JOHOSBT_P) ").append
                                    ("INDEX(D E_SITEN_P) ").append
                                    ("INDEX(E E_EIGYO_P) ").append
                                    ("INDEX(F E_SC_P) ").append
                                    ("INDEX(G E_KIKIBILL_P) ").append
                                    ("INDEX(H E_SISNKAI_P) ").append
                                    ("INDEX(K E_ENGINE_P) ").append
                                    ("INDEX(O E_SOTI_P) ").append
                                    ("INDEX(P E_SOTIGN_P) ").append
                                    ("INDEX(Q E_SOTISBT_P) ").append
                                    ("INDEX(R E_TAIO_JTI_P) ").append
                                    ("INDEX(S E_TAIYO_YSEN_P) ").append
                                    ("INDEX(T E_TIDEN_GAIN_) ").append
                                    ("USE_NL(A B C D E F G H T I J K L M N O P Q R S)");

    // CWII-1547 SI 追加開始
    /**
     * ヒント句です。
     */
    private static final StringBuffer HINT =
                    new StringBuffer("INDEX(B E_JOHOKBN_P) ").append
                                    ("INDEX(C E_JOHOSBT_P) ").append
                                    ("INDEX(D E_SITEN_P) ").append
                                    ("INDEX(E E_EIGYO_P) ").append
                                    ("INDEX(F E_SC_P) ").append
                                    ("INDEX(G E_KIKIBILL_P) ").append
                                    ("INDEX(H E_SISNKAI_P) ").append
                                    ("INDEX(K E_ENGINE_P) ").append
                                    ("INDEX(O E_SOTI_P) ").append
                                    ("INDEX(P E_SOTIGN_P) ").append
                                    ("INDEX(Q E_SOTISBT_P) ").append
                                    ("INDEX(R E_TAIO_JTI_P) ").append
                                    ("INDEX(S E_TAIYO_YSEN_P) ").append
                                    ("INDEX(T E_TIDEN_GAIN_) ").append
                                    ("USE_NL(B C D E F G H T I J K L M N O P Q R S)");
    // CWII-1547 SI 追加終了

    // CWK2-0282SI3 追加開始
    /**
     * ヒント句（INDEX:E_TAIOU_N8）です。
     */
    private static final String HINT_HEAD0 =
        DBUtil.createSelHint(
                new StringBuffer("INDEX(A E_TAIOU_P) ").append(HINT_BASE).toString(),
                "SupportBasicListDAO");
    // CWK2-0282SI3 追加終了

    /**
     * ヒント句（INDEX:E_TAIOU_N8）です。
     */
    private static final String HINT_HEAD1 =
                    DBUtil.createSelHint(
                            new StringBuffer("INDEX(A E_TAIOU_N8) ").append(HINT_BASE).toString(),
                            "SupportBasicListDAO");

    /**
     * ヒント句（INDEX:E_TAIOU_N1）です。
     */
    private static final String HINT_HEAD2 =
                    DBUtil.createSelHint(
                            new StringBuffer("INDEX(A E_TAIOU_N1) ").append(HINT_BASE).toString(),
                            "SupportBasicListDAO");

    /**
     * ヒント句（INDEX:E_TAIOU_N5）です。
     */
    private static final String HINT_HEAD3 =
                    DBUtil.createSelHint(
                            new StringBuffer("INDEX_SS(A E_TAIOU_N5) ").append(HINT_BASE).toString(),
                            "SupportBasicListDAO");

    /**
     * ヒント句（INDEX:E_TAIOU_N2）です。
     */
    private static final String HINT_HEAD4 =
                    DBUtil.createSelHint(
                            new StringBuffer("INDEX_SS(A E_TAIOU_N2) ").append(HINT_BASE).toString(),
                            "SupportBasicListDAO");

    /**
     * ヒント句（INDEX:E_TAIOU_N7）です。
     */
    // CWII-1547 SI 修正開始
    // private static final String HINT_HEAD5 =
    //                DBUtil.createSelHint(
    //                        new StringBuffer("INDEX_SS(A E_TAIOU_N7) ").append(HINT_BASE).toString(),
    //                        "SupportBasicListDAO");
    private static final String HINT_HEAD5 =
        DBUtil.createSelHint(
                new StringBuffer("USE_MARGE(A) INDEX_SS(A E_TAIOU_N7) ").append(HINT).toString(),
                "SupportBasicListDAO");
    // CWII-1547 SI 修正終了

    /**
     * ヒント句（INDEX:E_TAIOU_N10）です。
     */
    // CWII-1547 SI 修正開始
    // private static final String HINT_HEAD6 =
    //                DBUtil.createSelHint(
    //                        new StringBuffer("INDEX_SS(A E_TAIOU_N10) ").append(HINT_BASE).toString(),
    //                        "SupportBasicListDAO");
    private static final String HINT_HEAD6 =
        DBUtil.createSelHint(
                new StringBuffer("USE_MARGE(A) INDEX_SS(A E_TAIOU_N10) ").append(HINT).toString(),
                "SupportBasicListDAO");
     // CWII-1547 SI 修正終了

    /**
     * ヒント句（INDEX:E_MULTIPURP_CODE）です。
     */
    private static final String HINT_INDEX1 =
                    "/*+ INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_P) */";
    // CWK2-0146 SI3 追加終了

    // CWK2-0146 SI3 修正開始
    /**
     * 対応情報検索の SQL 文です。
     */
//    private StringBuffer sql = new StringBuffer("SELECT ").append(HINT).append(" ");

    // CWK2-0105SP, CWK2-0107SP, CWK2-0108SP 追加開始
    private StringBuffer countSql = new StringBuffer();
    // CWK2-0105SP, CWK2-0107SP, CWK2-0108SP 追加終了

    /**
     * 対応情報検索の SQL 文です。
     */
    private StringBuffer sql = new StringBuffer();
    // CWK2-0146 SI3 修正終了

    /**
     * 対応情報検索の SQL の Where句です。
     */
    private StringBuffer where = new StringBuffer("");

    /**
     * 対応情報検索の SQL の Order by 句です。
     */
    private StringBuffer order = new StringBuffer("");

    // CWK2-0180 PT2 追加開始
    /**
     * DBタイムアウト値です。
     */
    private int queryTimeOut = NullValueConstants.INT_NULL;
    // CWK2-0180 PT2 追加終了

    // CWK2-0105SP, CWK2-0107SP, CWK2-0108SP 追加開始
    /**
     * <p>[概 要] 対応情報の件数をカウントします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setCountSQL() {

        // SELECT句
        countSql.append("COUNT(*) COUNT ");
        // ＦＲＯＭ句
        countSql.append("FROM E_TAIOU A, E_JOHOKBN B, E_JOHOSBT C, E_SITEN D, ");
        countSql.append("E_EIGYO E, E_SC F, E_KIKIBILL G, E_SISNKAI H, E_TIDEN_GAIN T, ");
        countSql.append("E_ENGINE K, ");
        countSql.append("E_SOTI O, E_SOTIGN P, E_SOTISBT Q,  E_TAIO_JTI R, E_TAIYO_YSEN S ");

        // ＷＨＥＲＥ句
        countSql.append("WHERE " + "A.A_JOHOKBN_CD = B.A_JOHOKBN_CD(+) ");
        countSql.append("AND A.A_JOHOSBT_CD = C.A_JOHOSBT_CD(+) ");
        countSql.append("AND A.A_SITEN_RID = D.A_SITEN_RID ");
        countSql.append("AND A.A_EIGYO_RID = E.A_EIGYO_RID(+) ");
        countSql.append("AND A.A_SC_RID = F.A_SC_RID(+) ");
        countSql.append("AND A.A_BILL_RID = G.A_BILL_RID(+) ");
        // CWII-1547 SI 修正開始
        // countSql.append("AND NVL(A.A_SISNKAI_BK_RID,-1) = H.A_SISNKAI_RID(+) ");
        // countSql.append("AND NVL(G.A_ENGINE_FLG,-1) = K.A_ENGINE_FLG(+) ");
        // countSql.append("AND NVL(A.A_TIDEN_GEIN_CD, -1) = T.A_TIDEN_GEIN_CD(+) ");
        // countSql.append("AND NVL(A.A_KSOUCHI_RID, -1) = O.A_KSOUCHI_RID(+) ");
        // countSql.append("AND NVL(O.A_SOTIGN_CD, -1) = P.A_SOTIGN_CD(+) ");
        // countSql.append("AND NVL(O.A_SOTISBT_CD, -1) = Q.A_SOTISBT_CD(+) ");
        // countSql.append("AND NVL(A.A_TAIOU_JYOUTAI, -1) = R.A_TAIOU_JYOUTAI(+) ");
        // countSql.append("AND NVL(A.A_TAIOU_YUSEN_CD, -1) = S.A_TAIOU_YUSEN_CD(+) ");
        countSql.append("AND A.A_SISNKAI_BK_RID = H.A_SISNKAI_RID(+) ");
        countSql.append("AND G.A_ENGINE_FLG = K.A_ENGINE_FLG(+) ");
        countSql.append("AND A.A_TIDEN_GEIN_CD = T.A_TIDEN_GEIN_CD(+) ");
        countSql.append("AND A.A_KSOUCHI_RID = O.A_KSOUCHI_RID(+) ");
        countSql.append("AND O.A_SOTIGN_CD = P.A_SOTIGN_CD(+) ");
        countSql.append("AND O.A_SOTISBT_CD = Q.A_SOTISBT_CD(+) ");
        countSql.append("AND A.A_TAIOU_JYOUTAI = R.A_TAIOU_JYOUTAI(+) ");
        countSql.append("AND A.A_TAIOU_YUSEN_CD = S.A_TAIOU_YUSEN_CD(+) ");
        // CWII-1547 SI 修正終了
    }
    // CWK2-0105SP, CWK2-0107SP, CWK2-0108SP 追加終了

    /**
     * <p>[概 要] 対応情報検索のSQLの基本部分（抽出対象カラムとテーブルの結合）を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setupBaseSQL() {

        // SELECT句
        sql.append("A.A_TAIOU_ID,");
        // 対応番号
        sql.append("A.A_TAIOU_NO,");
        // 情報種別ＣＤ
        sql.append("A.A_JOHOSBT_CD,");
        // 情報区分ＣＤ
        sql.append("A.A_JOHOKBN_CD,");
        // 情報区分名称
        sql.append("B.A_JOHOKBN_CD As A_JOHOKBN_CD_EX,");
        sql.append("B.A_JOHOKBN_NM,");
        // 情報種別名称
        sql.append("C.A_JOHOSBT_CD As A_JOHOSBT_CD_EX,");
        sql.append("C.A_JOHOSBT_NM,");
        // 対応状態ＣＤ
        sql.append("A.A_TAIOU_JYOUTAI,");
        // 対応状態名称
        sql.append("R.A_TAIOU_JYOUTAI As A_TAIOU_JYOUTAI_EX,");
        sql.append("R.A_TAIOU_JYOUTAI_NM,");
        // 対応中フラグ
        sql.append("A.A_TAIOCYU_FLG,");
        // 故障カード有無フラグ
        sql.append("A.A_TCARD_UM_FLG,");
        // 対応優先ＣＤ
        sql.append("A.A_TAIOU_YUSEN_CD,");
        // 対応優先名称
        sql.append("S.A_TAIOU_YUSEN_CD As A_TAIOU_YUSEN_CD_EX,");
        sql.append("S.A_TAIOU_YUSEN_NM,");
        // 情報公開フラグ
        sql.append("A.A_JOHOSBT_FLG,");
        // 発行者ブロック支店ＣＤ
        sql.append("A.A_HA_SITEN_CD,");
        // 会社名（対応発行）
        sql.append("A.A_TAIOU_HAKKOU_KNM,");
        // 部署名（対応発行）
        sql.append("A.A_TAIOU_HAKKOU_BNM,");
        // ユーザＩＤ
        sql.append("A.A_USER_ID,");
        // 担当者（対応発行）
        sql.append("A.A_TAIOU_HAKKOU_NM,");
        // 発行者ユーザ区分ＣＤ
        sql.append("A.A_HA_USERKBN_CD,");
        // 対応発行日時
        sql.append("A.A_TAIOU_HAKKOU_MDT,");
        // 会社名（対応完了）
        sql.append("A.A_TAIOU_END_KNM,");
        // 部署名（対応完了）
        sql.append("A.A_TAIOU_END_BNM,");
        // 担当者（対応完了）
        sql.append("A.A_TAIOU_END_NM,");
        // 対応完了日時
        sql.append("A.A_TAIOU_KAN_MDT,");
        // ブロック支店ＣＤ
        sql.append("A.A_SITEN_CD,");
        // ブロック支店履歴ＩＤ
        sql.append("A.A_SITEN_RID,");
        // ブロック支店名称
        sql.append("D.A_SITEN_RID As A_SITEN_RID_EX,");
        sql.append("D.A_SITEN_NM,");
        // 東西OPC区分
        sql.append("D.A_OPSSBT_CD,");
        // 県域支店ＣＤ
        sql.append("A.A_EIGYO_CD,");
        // 県域支店履歴ＩＤ
        sql.append("A.A_EIGYO_RID,");
        // 県域支店名称
        sql.append("E.A_EIGYO_RID As A_EIGYO_RID_EX,");
        sql.append("E.A_EIGYO_NM,");
        // サービスセンタＣＤ
        sql.append("A.A_SC_CD,");
        // サービスセンタ履歴ＩＤ
        sql.append("A.A_SC_RID,");
        // サービスセンタ名称
        sql.append("F.A_SC_RID As A_SC_RID_EX,");
        sql.append("F.A_SC_NM,");
        // ビルＩＤ
        sql.append("A.A_BILL_ID,");
        // ビル履歴ＩＤ
        sql.append("A.A_BILL_RID,");
        // ビル名称（混在）
        sql.append("A.A_BILL_TA_NM,");
        // ビル読み仮名
        sql.append("G.A_BILL_RID As A_BILL_RID_EX,");
        sql.append("G.A_BILL_KNM,");
        // ビルランクＣＤ
        sql.append("G.A_BLRANK_CD,");
        // 設置フロアＣＤ
        sql.append("A.A_FLOOR_CD,");
        // 設置フロア名称（混在）
        sql.append("A.A_FLOOR_TA_NM,");
        // 対応装置種別ＣＤ
        sql.append("A.A_TAIOU_SOTISBT_CD,");
        // 監視装置ＩＤ
        sql.append("A.A_SOTI_ID,");
        // 監視装置履歴ＩＤ
        sql.append("A.A_KSOUCHI_RID,");
        // 対応装置名称
        sql.append("A.A_TAIOU_SOT_NM,");
        // 監視装置名称（個別）
        sql.append("A.A_SOT_NM2,");
        // 号器
        sql.append("A.A_GOKI,");
        // 資産管理会社履歴ＩＤ（ビル）
        sql.append("A.A_SISNKAI_BK_RID,");
        // 資産管理会社名称（ビル）
        sql.append("H.A_SISNKAI_RID As A_SISNKAI_BK_RID_EX,");
        sql.append("H.A_SISNKAI_NM,");
        // 資産管理会社ＣＤ（ビル）
        sql.append("H.A_SISNKAI_CD,");
        // 資産管理会社ＣＤ（装置・混在）
        sql.append("A.A_SISNKAI_SOTA_CD,");
        // 資産管理会社履歴ＩＤ（装置）
        sql.append("A.A_SISNKAI_SO_RID,");
        // 資産管理会社名称（設備）
        sql.append("A.A_SISNKAI_TA_NM,");
        // 資産管理事業所ＣＤ
        sql.append("A.A_SISNJGSH_CD,");
        // 資産管理事業所履歴ＩＤ
        sql.append("A.A_SISNJGSH_RID,");
        // 資産管理事業所名称（設備）
        sql.append("A.A_SISNJGSH_NM,");
        // 資産管理事業本部ＣＤ
        sql.append("A.A_SISNJGHB_CD,");
        // 資産管理事業部ＣＤ
        sql.append("A.A_SISNJGBU_CD,");
        // ユニット数
        sql.append("A.A_UNIT_SU,");
        // 警報継続中フラグ
        sql.append("A.A_KEIZOKU_FLG,");
        // 発生日時
        sql.append("A.A_HATU_DT,");
        // 警報日時識別（発生）
        sql.append("A.A_KEIHODT_HA_SBT,");
        // 復旧日時
        sql.append("A.A_HUKU_DT,");
        // 警報日時識別（復旧）
        sql.append("A.A_KEIHODT_FU_SBT,");
        // 警報ＩＤ
        sql.append("A.A_KEIHO_ID,");
        // 警報内容ＣＤ
        sql.append("A.A_KEIHOU_CD,");
        // 警報内容名称（混在）
        sql.append("A.A_KEIHOU_TA_NM,");
        // 警報種別ＣＤ
        sql.append("A.A_KEIHOUSBT_CD,");
        // 警報種別名称
        sql.append("A.A_KEIHOUSBT_NM,");
        // 警報識別ＣＤ
        sql.append("A.A_KEIHO_SIBT_CD,");
        // 警報識別詳細ＣＤ
        sql.append("A.A_KEIHO_SIST_CD,");
        // 対応分類ＣＤ
        sql.append("A.A_TAIOUBUNRUI_CD,");
        // 対応分類名称
        sql.append("A.A_TAIOUBUNRUI_NM,");
        // 共有フラグ
        sql.append("A.A_KYOYU_FLG,");
        // 特定作業フラグ
        sql.append("A.A_TOKUTEI_FLG,");
        // 停電原因ＣＤ
        sql.append("A.A_TIDEN_GEIN_CD,");
        // 停電原因名称
        sql.append("T.A_TIDEN_GEIN_CD As A_TIDEN_GEIN_CD_EX,");
        sql.append("T.A_TIDEN_GEIN,");
        // ０報連絡状態ＣＤ
        sql.append("A.A_ZEROHOU_CD,");
        // ０報・終報連絡必要数
        sql.append("A.A_ZEROHOU_SU,");
        // ０報連絡終了数
        sql.append("A.A_ZEROHOU_E,");
        // 電力会社連絡状態ＣＤ
        sql.append("A.A_REN_DEN_CD,");
        // 駆付要請状態ＣＤ
        sql.append("A.A_KAKETUKE_RE_CD,");
        // 駆付状態ＣＤ
        sql.append("A.A_KAKETUKE_CD,");
        // 修理措置状態ＣＤ
        sql.append("A.A_SYUURI_CD,");
        // 最終検査状態ＣＤ
        sql.append("A.A_EKNSA_CD,");
        // 終報連絡状態ＣＤ
        sql.append("A.A_REN_END_CD,");
        // 終報連絡終了数
        sql.append("A.A_REN_END_E,");
        // 集計区分
        sql.append("A.A_SYUKEI_KBN,");
        // 記事（４００）
        sql.append("A.A_KIJI_400,");
        // ＥＮＧ有無
        sql.append("G.A_ENGINE_FLG,");
        // ＳＣ引継フラグ
        sql.append("A.A_SC_HIKITUGI_FLG,");
        // ビルランク名称
        sql.append("I.A_BLRANK_CD As A_BLRANK_CD_EX,");
        sql.append("I.A_BLRANK_NM,");
        // 共有警報名称
        sql.append("J.A_KYOYU_FLG_NM,");
        // エンジン有無名称
        sql.append("K.A_ENGINE_FLG As A_ENGINE_FLG_EX,");
        sql.append("K.A_ENGINE_NM,");
        // 故障カード有無フラグ名称
        sql.append("L.A_TCARD_UM_FLG As A_TCARD_UM_FLG_EX,");
        sql.append("L.A_TCARD_UM_FLG_NM,");
        // 情報公開フラグ名称
        sql.append("M.A_JOHOSBT_FLG As A_JOHOSBT_FLG_EX,");
        sql.append("M.A_JOHOSBT_FLG_NM,");
        // ＳＣ引継フラグ名称
        sql.append("N.A_SC_HIKITUGI_FLG As A_SC_HIKITUGI_FLG_EX,");
        sql.append("N.A_SC_HIKITUGI_FLG_NM,");
        // 装置群ＣＤ
        sql.append("O.A_SOTIGN_CD,");
        // 装置群名称
        sql.append("P.A_SOTIGN_CD As A_SOTIGN_CD_EX,");
        sql.append("P.A_SOTIGN_NM,");
        // 装置種別群ＣＤ
        sql.append("O.A_SOTISBT_CD,");
        // 装置種別群名称
        sql.append("Q.A_SOTISBT_CD As A_SOTISBT_CD_EX,");
        sql.append("Q.A_SOTISBT_NM ");
        //CWK2-0141SP 追加
        sql.append(",A.A_OPC_HYOUJI_FLG ");
        // v2_2-32 変更開始
        sql.append(", OP.A_OPC_HYOJI_FLG As A_OPC_HYOJI_FLG_EX");
        sql.append(", OP.A_OPC_HYOJI_NM");
        // v2_2-32 変更終了
        // CWK2-0160SI4 追加開始
        sql.append(", O.A_KIKI_CD AS SOTI_KIKI_CD ");
        sql.append(", P1.A_KIKI_CD AS XFER_KIKI_CD ");
        sql.append(", P2.A_KIKI_CD AS XFERUNIT_KIKI_CD ");
        sql.append(", P3.A_KIKI_CD AS CENTER_DIV_KIKI_CD ");
        sql.append(", P4.A_KIKI_CD AS KANNIRE_KIKI_CD ");
        // CWK2-0160SI4 追加終了

        // ＦＲＯＭ句
        sql.append("FROM E_TAIOU A, E_JOHOKBN B, E_JOHOSBT C, E_SITEN D,  ");
        sql.append("E_EIGYO E, E_SC F, E_KIKIBILL G, E_SISNKAI H, E_TIDEN_GAIN T,");

        // ビルランク名称
        // CWK2-0146 SI3 修正開始
//        sql.append(" (SELECT TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, A_CODE_PROP_NM As A_BLRANK_NM ");
        sql.append(" (SELECT ");
        sql.append(HINT_INDEX1);
        sql.append(" TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, A_CODE_PROP_NM As A_BLRANK_NM ");
        // CWK2-0146 SI3 修正終了
        sql.append("  FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '");
        sql.append(MultipurpCodeManager.BILL_RANK).append("') I, ");

        // 共有警報名称
        // CWK2-0146 SI3 修正開始
//        sql.append(" (SELECT TO_NUMBER(A_CODE_PROP) As A_KYOYU_FLG, A_CODE_PROP1 As A_KYOYU_FLG_NM ");
        sql.append(" (SELECT ");
        sql.append(HINT_INDEX1);
        sql.append(" TO_NUMBER(A_CODE_PROP) As A_KYOYU_FLG, A_CODE_PROP1 As A_KYOYU_FLG_NM ");
        // CWK2-0146 SI3 修正終了
        sql.append("  FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '");
        sql.append(MultipurpCodeManager.COMMON_ALARM).append("') J, ");
        sql.append(" E_ENGINE K, ");

        // 故障カード有無フラグ名称
        // CWK2-0146 SI3 修正開始
//        sql.append(" (SELECT TO_NUMBER(A_CODE_PROP) As A_TCARD_UM_FLG, A_CODE_PROP_NM As A_TCARD_UM_FLG_NM ");
        sql.append(" (SELECT ");
        sql.append(HINT_INDEX1);
        sql.append(" TO_NUMBER(A_CODE_PROP) As A_TCARD_UM_FLG, A_CODE_PROP_NM As A_TCARD_UM_FLG_NM ");
        // CWK2-0146 SI3 修正終了
        sql.append("  FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '");
        sql.append(MultipurpCodeManager.TROUBLE_CARD_FLG).append("') L, ");

        // 情報公開フラグ名称
        // CWK2-0146 SI3 修正開始
//        sql.append(" (SELECT TO_NUMBER(A_CODE_PROP) As A_JOHOSBT_FLG, A_CODE_PROP_NM As A_JOHOSBT_FLG_NM ");
        sql.append(" (SELECT ");
        sql.append(HINT_INDEX1);
        sql.append(" TO_NUMBER(A_CODE_PROP) As A_JOHOSBT_FLG, A_CODE_PROP_NM As A_JOHOSBT_FLG_NM ");
        // CWK2-0146 SI3 修正終了
        sql.append(" FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '");
        sql.append(MultipurpCodeManager.INFO_OPEN_FLG).append("') M, ");

        // ＳＣ引継フラグ名称
        // CWK2-0146 SI3 修正開始
//        sql.append(" (SELECT TO_NUMBER(A_CODE_PROP) As A_SC_HIKITUGI_FLG, A_CODE_PROP_NM As A_SC_HIKITUGI_FLG_NM ");
        sql.append(" (SELECT ");
        sql.append(HINT_INDEX1);
        sql.append(" TO_NUMBER(A_CODE_PROP) As A_SC_HIKITUGI_FLG, A_CODE_PROP_NM As A_SC_HIKITUGI_FLG_NM ");
        // CWK2-0146 SI3 修正終了
        sql.append("  FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '");
        sql.append(MultipurpCodeManager.SC_TRANSFER_FLG).append("') N, ");

        // v2_2-32 変更開始
        //ＯＰＣ表示名称
        sql.append(" (SELECT ");
        sql.append(HINT_INDEX1);
        sql.append(" TO_NUMBER(A_CODE_PROP) As A_OPC_HYOJI_FLG, A_CODE_PROP_NM As A_OPC_HYOJI_NM ");
        sql.append("  FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '");
        sql.append(MultipurpCodeManager.OPC_HYOJI_FLG).append("') OP, ");
        // v2_2-32 変更終了

        // CWK2-0160SI4 修正開始
//        sql.append(" E_SOTI O, E_SOTIGN P, E_SOTISBT Q,  E_TAIO_JTI R, E_TAIYO_YSEN S ");
        sql.append(" E_SOTI O, E_SOTIGN P, E_SOTISBT Q,  E_TAIO_JTI R, E_TAIYO_YSEN S, ");
        sql.append("E_XFER P1, E_XFERUNIT P2, E_CENTER_DIV P3, E_KANNIRE P4 ");
        // CWK2-0160SI4 修正終了

        // ＷＨＥＲＥ句
        sql.append("WHERE " + "A.A_JOHOKBN_CD = B.A_JOHOKBN_CD(+) ");
        sql.append("AND A.A_JOHOSBT_CD = C.A_JOHOSBT_CD(+) ");
        sql.append("AND A.A_SITEN_RID = D.A_SITEN_RID ");
        sql.append("AND A.A_EIGYO_RID = E.A_EIGYO_RID(+) ");
        sql.append("AND A.A_SC_RID = F.A_SC_RID(+) ");
        sql.append("AND A.A_BILL_RID = G.A_BILL_RID(+) ");
        sql.append("AND NVL(A.A_SISNKAI_BK_RID,-1) = H.A_SISNKAI_RID(+) ");
        sql.append("AND NVL(G.A_BLRANK_CD,-1) = I.A_BLRANK_CD(+) ");
        sql.append("AND NVL(A.A_KYOYU_FLG,-1) = J.A_KYOYU_FLG(+) ");
        sql.append("AND NVL(G.A_ENGINE_FLG,-1) = K.A_ENGINE_FLG(+) ");
        sql.append("AND NVL(A.A_TCARD_UM_FLG,-1) = L.A_TCARD_UM_FLG(+) ");
        sql.append("AND NVL(A.A_JOHOSBT_FLG,-1) = M.A_JOHOSBT_FLG(+) ");
        sql.append("AND NVL(A.A_SC_HIKITUGI_FLG,-1) = N.A_SC_HIKITUGI_FLG(+) ");
        // v2_2-32 追加行
        sql.append("AND NVL(A.A_OPC_HYOUJI_FLG,-1) = OP.A_OPC_HYOJI_FLG(+) ");
        sql.append("AND NVL(A.A_TIDEN_GEIN_CD, -1) = T.A_TIDEN_GEIN_CD(+) ");
        sql.append("AND NVL(A.A_KSOUCHI_RID, -1) = O.A_KSOUCHI_RID(+) ");
        // CWK2-0160SI4 追加開始
        sql.append("AND O.A_KSOUCHI_RID (+)= A.A_KSOUCHI_RID ");
        sql.append("AND O.A_SOTI_ID (+)= A.A_SOTI_ID ");
        sql.append("AND P1.A_XFER_RID (+)= A.A_KSOUCHI_RID ");
        sql.append("AND P1.A_XFER_ID (+)= A.A_SOTI_ID ");
        sql.append("AND P2.A_XFERUNIT_RID (+)= A.A_KSOUCHI_RID ");
        sql.append("AND P2.A_XFERUNIT_ID (+)= A.A_SOTI_ID ");
        sql.append("AND P3.A_CENTER_DIV_RID (+)= A.A_KSOUCHI_RID ");
        sql.append("AND P3.A_CENTER_DIV_ID (+)= A.A_SOTI_ID ");
        sql.append("AND P4.A_KANNIRE_RID (+)= A.A_KSOUCHI_RID ");
        sql.append("AND P4.A_KANNIRE_ID (+)= A.A_SOTI_ID ");
        // CWK2-0160SI4 追加終了
        sql.append("AND NVL(O.A_SOTIGN_CD, -1) = P.A_SOTIGN_CD(+) ");
        sql.append("AND NVL(O.A_SOTISBT_CD, -1) = Q.A_SOTISBT_CD(+) ");
        sql.append("AND NVL(A.A_TAIOU_JYOUTAI, -1) = R.A_TAIOU_JYOUTAI(+) ");
        sql.append("AND NVL(A.A_TAIOU_YUSEN_CD, -1) = S.A_TAIOU_YUSEN_CD(+) ");

    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportBasicListDAO() {
        super();
        // CWK2-0105SP, CWK2-0107SP, CWK2-0108SP 削除行
//        setupBaseSQL();
    }

    /**
     * <p>[概 要] WHERE句にAND条件で追加設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param whereAND 追加するWHERE条件
     */
    public void addWhereAND(String whereAND) {
        if (whereAND != null && whereAND.length() > 0) {
            if (where.toString().length() == 0) {
                where.append(" AND (");
            } else {
                where.append(" AND (");
            }
            where.append(whereAND);
            where.append(")");
        }
    }

    // CWK2-0105SP, CWK2-0107SP, CWK2-0108SP 追加開始
    /**
     * <p>[概 要] 件数取得処理を行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int selectCount(DBConnection conn, IBusinessObject bo) throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // リクエストを取得
        SupportInfoReqBO req = (SupportInfoReqBO)bo;
        try {
            setCountSQL();
            // CWK2-0263 PT2 修正開始
//          countSql.insert(0, setDynamicHint(req.getSearchBO()).insert(0, "SELECT ").toString());
            countSql.insert(0,
                  setDynamicHint(req.getSearchBO(), req.getSearchMode()).insert(0, "SELECT ").toString());
            // CWK2-0263 PT2 修正終了

            // WHERE条件節を追加
            countSql.append(where);

            pstmt = conn.prepareStatement(countSql.toString());

            // CWK2-0180 PT2 追加開始
            if (queryTimeOut != NullValueConstants.INT_NULL) {
                pstmt.setQueryTimeout(queryTimeOut);
            }
            // CWK2-0180 PT2 追加終了

            // 検索を実行
            rs = pstmt.executeQuery();
            int count = NullValueConstants.INT_NULL;
            // 検索結果をBOに格納
            if (rs.next()) {
                count = rs.getInt("COUNT");
            }
            return count;
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
            if (pstmt != null) {
                // CWK2-0180 PT2 追加開始
                if (queryTimeOut != NullValueConstants.INT_NULL) {
                    pstmt.setQueryTimeout(0);
                    if (MHH.isDebug()) {
                        MHH.debug("ＤＢタイムアウト値クリア：" + pstmt.getQueryTimeout());
                    }
                }
                // CWK2-0180 PT2 追加終了
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
        }
    }
    // CWK2-0105SP, CWK2-0107SP, CWK2-0108SP 追加終了

    /**
     * <p>[概 要] 検索処理を行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList result = new ArrayList();

        // リクエストを取得
        SupportInfoReqBO req = (SupportInfoReqBO)bo;
        try {
            //CWK2-0105SP, CWK2-0107SP, CWK2-0108SP 追加行
            setupBaseSQL();

            // CWK2-0146 SI3 追加開始
            sql.insert(0,
                    // CWK2-0263 PT2 修正開始
//                  setDynamicHint(req.getSearchBO()).insert(0, "SELECT ").toString());
                    setDynamicHint(req.getSearchBO(), req.getSearchMode()).insert(0, "SELECT ").toString());
                    // CWK2-0263 PT2 修正終了
            // CWK2-0146 SI3 追加終了

            // WHERE条件節を追加
            sql.append(where);
            sql.append(order);

            pstmt = conn.prepareStatement(sql.toString());

            // CWK2-0180 PT2 追加開始
            if (queryTimeOut != NullValueConstants.INT_NULL) {
                pstmt.setQueryTimeout(queryTimeOut);
            }
            // CWK2-0180 PT2 追加終了

            // 検索を実行
            rs = pstmt.executeQuery();
            ResultSetWrap wrap = new ResultSetWrap(rs);

            // 検索結果をBOに格納
            while (rs.next()) {
                SupportBasicOutputBO row = new SupportBasicOutputBO();
                // 対応基本ＩＤ
                row.setTaiouId(wrap.getLongNull("A_TAIOU_ID"));
                // 対応番号
                row.setTaiouNo(wrap.getString("A_TAIOU_NO"));
                // 情報種別ＣＤ
                row.setJohosbtCd(wrap.getIntNull("A_JOHOSBT_CD"));
                // 情報区分ＣＤ
                row.setJohokbnCd(wrap.getIntNull("A_JOHOKBN_CD"));
                // 情報区分名称
                row.setJohokbnNm(wrap.getString("A_JOHOKBN_NM"));
                if (row.getJohokbnNm() == null) {
                    if (wrap.getString("A_JOHOKBN_CD") != null && wrap.getString("A_JOHOKBN_CD_EX") == null) {
                        row.setJohokbnNm("？？？？？？？？？？");
                    } else {
                        row.setJohokbnNm("－");
                    }
                }
                // 情報種別名称
                row.setJohosbtNm(wrap.getString("A_JOHOSBT_NM"));
                if (row.getJohosbtNm() == null) {
                    if (wrap.getString("A_JOHOSBT_CD") != null && wrap.getString("A_JOHOSBT_CD_EX") == null) {
                        row.setJohosbtNm("？？？？？");
                    } else  {
                        row.setJohosbtNm("－");
                    }
                }
                // 対応状態ＣＤ
                row.setTaiouJyoutai(wrap.getIntNull("A_TAIOU_JYOUTAI"));
                // 対応状態名称
                row.setTaiouJyoutaiNm(wrap.getString("A_TAIOU_JYOUTAI_NM"));
                if (row.getTaiouJyoutaiNm() == null) {
                    if (wrap.getString("A_TAIOU_JYOUTAI") != null && wrap.getString("A_TAIOU_JYOUTAI_EX") == null) {
                        row.setTaiouJyoutaiNm("？？？？？");
                    } else  {
                        row.setTaiouJyoutaiNm("－");
                    }
                }
                // 対応中フラグ
                row.setTaiocyuFlg(wrap.getIntNull("A_TAIOCYU_FLG"));
                // 故障カード有無フラグ
                row.setTcardUmFlg(wrap.getIntNull("A_TCARD_UM_FLG"));
                // 対応優先ＣＤ
                row.setTaiouYusenCd(wrap.getIntNull("A_TAIOU_YUSEN_CD"));
                // 対応優先名称
                row.setTaiouYusenNm(wrap.getString("A_TAIOU_YUSEN_NM"));
                if (row.getTaiouYusenNm() == null) {
                    if (wrap.getString("A_TAIOU_YUSEN_CD") != null && wrap.getString("A_TAIOU_YUSEN_CD_EX") == null) {
                        row.setTaiouYusenNm("？？？？？");
                    } else {
                        row.setTaiouYusenNm("－");
                    }
                }
                // 情報公開フラグ
                row.setJohosbtFlg(wrap.getIntNull("A_JOHOSBT_FLG"));
                // 発行者ブロック支店ＣＤ
                row.setHaSitenCd(wrap.getIntNull("A_HA_SITEN_CD"));
                // 会社名（対応発行）
                row.setTaiouHakkouKnm(wrap.getString("A_TAIOU_HAKKOU_KNM"));
                if (row.getTaiouHakkouKnm() == null) {
                    row.setTaiouHakkouKnm("－");
                }
                // 部署名（対応発行）
                row.setTaiouHakkouBnm(wrap.getString("A_TAIOU_HAKKOU_BNM"));
                if (row.getTaiouHakkouBnm() == null) {
                    row.setTaiouHakkouBnm("－");
                }
                // ユーザＩＤ
                row.setUserId(wrap.getString("A_USER_ID"));
                // 担当者（対応発行）
                row.setTaiouHakkouNm(wrap.getString("A_TAIOU_HAKKOU_NM"));
                if (row.getTaiouHakkouNm() == null) {
                    row.setTaiouHakkouNm("－");
                }
                // 発行者ユーザ区分ＣＤ
                row.setHaUserkbnCd(wrap.getIntNull("A_HA_USERKBN_CD"));
                // 対応発行日時
                row.setTaiouHakkouMdt(wrap.getTimestamp("A_TAIOU_HAKKOU_MDT"));
                // 会社名（対応完了）
                row.setTaiouEndKnm(wrap.getString("A_TAIOU_END_KNM"));
                // 部署名（対応完了）
                row.setTaiouEndBnm(wrap.getString("A_TAIOU_END_BNM"));
                // 担当者（対応完了）
                row.setTaiouEndNm(wrap.getString("A_TAIOU_END_NM"));
                if (row.getTaiouJyoutai() == 2) {
                    if (row.getTaiouEndKnm() == null) {
                        row.setTaiouEndKnm("－");
                    }
                    if (row.getTaiouEndBnm() == null) {
                        row.setTaiouEndBnm("－");
                    }
                    if (row.getTaiouEndNm() == null) {
                        row.setTaiouEndNm("－");
                    }

                }
                // 対応完了日時
                row.setTaiouKanMdt(wrap.getTimestamp("A_TAIOU_KAN_MDT"));
                // ブロック支店ＣＤ
                row.setSitenCd(wrap.getIntNull("A_SITEN_CD"));
                // ブロック支店履歴ＩＤ
                row.setSitenRid(wrap.getLongNull("A_SITEN_RID"));
                // ブロック支店名称
                row.setSitenNm(wrap.getString("A_SITEN_NM"));
                if (row.getSitenNm() == null) {
                    if (wrap.getString("A_SITEN_RID") != null && wrap.getString("A_SITEN_RID_EX") == null) {
                        row.setSitenNm("？？？？？");
                    } else  {
                        row.setSitenNm("－");
                    }
                }
                // 東西ＯＰＣ区分ＣＤ
                row.setOpssbtCd(wrap.getIntNull("A_OPSSBT_CD"));
                // 県域支店ＣＤ
                row.setEigyoCd(wrap.getIntNull("A_EIGYO_CD"));
                // 県域支店履歴ＩＤ
                row.setEigyoRid(wrap.getLongNull("A_EIGYO_RID"));
                // 県域支店名称
                row.setEigyoNm(wrap.getString("A_EIGYO_NM"));
                if (row.getEigyoNm() == null) {
                    if (wrap.getString("A_EIGYO_RID") != null && wrap.getString("A_EIGYO_RID_EX") == null) {
                        row.setEigyoNm("？？？？？");
                    } else  {
                        row.setEigyoNm("－");
                    }
                }
                // サービスセンタＣＤ
                row.setScCd(wrap.getIntNull("A_SC_CD"));
                // サービスセンタ履歴ＩＤ
                row.setScRid(wrap.getLongNull("A_SC_RID"));
                // サービスセンタ名称
                row.setScNm(wrap.getString("A_SC_NM"));
                if (row.getScNm() == null) {
                    if (wrap.getString("A_SC_RID") != null && wrap.getString("A_SC_RID_EX") == null) {
                        row.setScNm("？？？？？？？？？？");
                    } else  {
                        row.setScNm("－");
                    }
                }
                // ビルＩＤ
                row.setBillId(wrap.getString("A_BILL_ID"));
                // ビル履歴ＩＤ
                row.setBillRid(wrap.getLongNull("A_BILL_RID"));
                // ビル読み仮名
                row.setBillKnm(wrap.getString("A_BILL_KNM"));
                if (row.getBillTaNm() != null) {
                    if (row.getBillKnm() == null) {
                        if (wrap.getString("A_BILL_RID") != null && wrap.getString("A_BILL_RID_EX") == null) {
                            row.setBillKnm("？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？");
                        } else  {
                            row.setBillKnm("－");
                        }
                    }
                }
                // ビルランクＣＤ
                row.setBlrankCd(wrap.getIntNull("A_BLRANK_CD"));
                // 設置フロアＣＤ
                row.setFloorCd(wrap.getIntNull("A_FLOOR_CD"));
                // 設置フロア名称（混在）
                row.setFloorTaNm(wrap.getString("A_FLOOR_TA_NM"));
                if (row.getFloorTaNm() == null) {
                    row.setFloorTaNm("－");
                }
                // 対応装置種別ＣＤ
                row.setTaiouSotisbtCd(wrap.getIntNull("A_TAIOU_SOTISBT_CD"));
                // 監視装置ＩＤ
                row.setSotiId(wrap.getString("A_SOTI_ID"));
                // 監視装置履歴ＩＤ
                row.setKsouchiRid(wrap.getLongNull("A_KSOUCHI_RID"));
                // 対応装置名称
                row.setTaiouSotNm(wrap.getString("A_TAIOU_SOT_NM"));
                if (row.getTaiouSotNm() == null) {
                    row.setTaiouSotNm("－");
                }
                // 監視装置名称（個別）
                row.setSotNm2(wrap.getString("A_SOT_NM2"));
                if (row.getSotNm2() == null) {
                    row.setSotNm2("");
                }
                // 号器
                row.setGoki(wrap.getIntNull("A_GOKI"));
                // 資産管理会社履歴ＩＤ（ビル）
                row.setSisnkaiBkRid(wrap.getLongNull("A_SISNKAI_BK_RID"));
                // 資産管理会社名称（ビル）
                row.setSisnkaiNm(wrap.getString("A_SISNKAI_NM"));
                if (row.getBillTaNm() != null) {
                    if (row.getSisnkaiNm() == null) {
                        if (wrap.getString("A_SISNKAI_BK_RID") != null
                                && wrap.getString("A_SISNKAI_BK_RID_EX") == null) {
                            row.setSisnkaiNm("？？？？？？？？？？？？？？？？？？？？");
                        } else  {
                            row.setSisnkaiNm("－");
                        }
                    }
                }
                // 資産管理会社ＣＤ（ビル）
                //CWK2-0027MA 修正開始
                //row.setSisnkaiCd(wrap.getInt("A_SISNKAI_CD"));
                row.setSisnkaiCd(wrap.getIntNull("A_SISNKAI_CD"));
                //CWK2-0027MA 修正終了

                // ビル名称（混在）
                row.setBillTaNm(wrap.getString("A_BILL_TA_NM"));
                if (row.getBillTaNm() == null) {
                    row.setBillTaNm("－");
                }

                // 資産管理会社ＣＤ（装置・混在）
                row.setSisnkaiSotaCd(wrap.getIntNull("A_SISNKAI_SOTA_CD"));
                // 資産管理会社履歴ＩＤ（装置）
                row.setSisnkaiSoRid(wrap.getLongNull("A_SISNKAI_SO_RID"));
                // 資産管理会社名称（設備）
                row.setSisnkaiTaNm(wrap.getString("A_SISNKAI_TA_NM"));
                if (row.getSisnkaiTaNm() == null) {
                    row.setSisnkaiTaNm("－");
                }
                // 資産管理事業所ＣＤ
                row.setSisnjgshCd(wrap.getIntNull("A_SISNJGSH_CD"));
                // 資産管理事業所履歴ＩＤ
                row.setSisnjgshRid(wrap.getLongNull("A_SISNJGSH_RID"));
                // 資産管理事業所名称（設備）
                row.setSisnjgshNm(wrap.getString("A_SISNJGSH_NM"));
                if (row.getSisnjgshNm() == null) {
                    row.setSisnjgshNm("－");
                }
                // ユニット数
                row.setUnitSu(wrap.getIntNull("A_UNIT_SU"));
                // 警報継続中フラグ
                row.setKeizokuFlg(wrap.getIntNull("A_KEIZOKU_FLG"));
                // 発生日時
                row.setHatuDt(wrap.getTimestamp("A_HATU_DT"));
                // 警報日時識別（発生）
                row.setKeihodtHaSbt(wrap.getIntNull("A_KEIHODT_HA_SBT"));
                // 復旧日時
                row.setHukuDt(wrap.getTimestamp("A_HUKU_DT"));
                // 警報日時識別（復旧）
                row.setKeihodtFuSbt(wrap.getIntNull("A_KEIHODT_FU_SBT"));
                // 警報ＩＤ
                row.setKeihoId(wrap.getLongNull("A_KEIHO_ID"));
                // 警報内容ＣＤ
                row.setKeihouCd(wrap.getIntNull("A_KEIHOU_CD"));
                // 警報内容名称（混在）
                row.setKeihouTaNm(wrap.getString("A_KEIHOU_TA_NM"));
                if (row.getKeihouTaNm() == null) {
                    row.setKeihouTaNm("－");
                }
                // 警報種別ＣＤ
                row.setKeihousbtCd(wrap.getIntNull("A_KEIHOUSBT_CD"));
                // 警報種別名称
                row.setKeihousbtNm(wrap.getString("A_KEIHOUSBT_NM"));
                if (row.getKeihousbtNm() == null) {
                    row.setKeihousbtNm("－");
                }
                // 警報識別ＣＤ
                row.setKeihoSibtCd(wrap.getIntNull("A_KEIHO_SIBT_CD"));
                // 警報識別詳細ＣＤ
                row.setKeihoSistCd(wrap.getIntNull("A_KEIHO_SIST_CD"));
                // 対応分類ＣＤ
                row.setTaioubunruiCd(wrap.getIntNull("A_TAIOUBUNRUI_CD"));
                // 対応分類名称
                row.setTaioubunruiNm(wrap.getString("A_TAIOUBUNRUI_NM"));
                if (row.getTaioubunruiNm() == null) {
                    row.setTaioubunruiNm("－");
                }
                // 共有フラグ
                row.setKyoyuFlg(wrap.getIntNull("A_KYOYU_FLG"));
                // 特定作業フラグ
                row.setTokuteiFlg(wrap.getIntNull("A_TOKUTEI_FLG"));
                // 停電原因ＣＤ
                row.setTidenGeinCd(wrap.getIntNull("A_TIDEN_GEIN_CD"));
                // 停電原因名称
                row.setTidenGein(wrap.getString("A_TIDEN_GEIN"));
                if (row.getTidenGein() == null) {
                    if (wrap.getString("A_TIDEN_GEIN_CD") != null && wrap.getString("A_TIDEN_GEIN_CD_EX") == null) {
                        row.setTidenGein("？？？？？？？？？？");
                    } else  {
                        row.setTidenGein("－");
                    }
                }
                // ０報連絡状態ＣＤ
                row.setZerohouCd(wrap.getIntNull("A_ZEROHOU_CD"));
                // ０報・終報連絡必要数
                row.setZerohouSu(wrap.getIntNull("A_ZEROHOU_SU"));
                // ０報連絡終了数
                row.setZerohouE(wrap.getIntNull("A_ZEROHOU_E"));
                // 電力会社連絡状態ＣＤ
                row.setRenDenCd(wrap.getIntNull("A_REN_DEN_CD"));
                // 駆付要請状態ＣＤ
                row.setKaketukeReCd(wrap.getIntNull("A_KAKETUKE_RE_CD"));
                // 駆付状態ＣＤ
                row.setKaketukeCd(wrap.getIntNull("A_KAKETUKE_CD"));
                // 修理措置状態ＣＤ
                row.setSyuuriCd(wrap.getIntNull("A_SYUURI_CD"));
                // 最終検査状態ＣＤ
                row.setEknsaCd(wrap.getIntNull("A_EKNSA_CD"));
                // 終報連絡状態ＣＤ
                row.setRenEndCd(wrap.getIntNull("A_REN_END_CD"));
                // 終報連絡終了数
                row.setRenEndE(wrap.getIntNull("A_REN_END_E"));
                // 集計区分
                row.setSyukeiKbn(wrap.getString("A_SYUKEI_KBN"));
                if (row.getSyukeiKbn() == null) {
                    row.setSyukeiKbn("－");
                }
                // 記事（４００）
                row.setKiji400(wrap.getString("A_KIJI_400"));
                if (row.getKiji400() == null) {
                    row.setKiji400("－");
                }
                // 設備群ＣＤ
                row.setSotignCd(wrap.getIntNull("A_SOTIGN_CD"));
                // 設備群名称
                row.setSotignNm(wrap.getString("A_SOTIGN_NM"));
                if (row.getSotignNm() == null) {
                    if (wrap.getString("A_SOTIGN_CD") != null && wrap.getString("A_SOTIGN_CD_EX") == null) {
                        row.setSotignNm("？？？？？？？？？？？？");
                    } else  {
                        row.setSotignNm("－");
                    }
                }
                // 設備種別群ＣＤ
                row.setSotisbtCd(wrap.getIntNull("A_SOTISBT_CD"));
                // 設備種別群名称
                row.setSotisbtNm(wrap.getString("A_SOTISBT_NM"));
                if (row.getSotisbtNm() == null) {
                    if (wrap.getString("A_SOTISBT_CD") != null && wrap.getString("A_SOTISBT_CD_EX") == null) {
                        row.setSotisbtNm("？？？？？？？？？？？？？？？？？？？？？？？？");
                    } else  {
                        row.setSotisbtNm("－");
                    }
                }
                // ＥＮＧ有無
                row.setEngineFlg(wrap.getIntNull("A_ENGINE_FLG"));
                // ＥＮＧ有無名称
                row.setEngineFlgNm(wrap.getString("A_ENGINE_NM"));
                if (row.getEngineFlgNm() == null) {
                    if (wrap.getString("A_ENGINE_FLG") != null && wrap.getString("A_ENGINE_FLG_EX") == null) {
                        row.setEngineFlgNm("？？？？？");
                    } else  {
                        row.setEngineFlgNm("－");
                    }
                }
                // ビルランク名称
                row.setBlrankNm(wrap.getString("A_BLRANK_NM"));
                if (row.getBlrankNm() == null) {
                    if (wrap.getString("A_BLRANK_CD") != null && wrap.getString("A_BLRANK_CD_EX") == null) {
                        row.setBlrankNm("？");
                    } else  {
                        row.setBlrankNm("");
                    }
                }
                // 資産管理事業本部ＣＤ
                row.setSisnjghbCd(wrap.getIntNull("A_SISNJGHB_CD"));
                // 資産管理事業部ＣＤ
                row.setSisnjgbuCd(wrap.getIntNull("A_SISNJGBU_CD"));
                // 故障カード有無フラグ名称
                row.setTcardUmFlgNm(wrap.getString("A_TCARD_UM_FLG_NM"));
                if (row.getTcardUmFlgNm() == null) {
                    if (wrap.getString("A_TCARD_UM_FLG") != null && wrap.getString("A_TCARD_UM_FLG_EX") == null) {
                        row.setTcardUmFlgNm("？");
                    } else  {
                        row.setTcardUmFlgNm("－");
                    }
                }
                // 情報公開フラグ名称
                row.setJohosbtFlgNm(wrap.getString("A_JOHOSBT_FLG_NM"));
                if (row.getJohosbtFlgNm() == null) {
                    if (wrap.getString("A_JOHOSBT_FLG") != null && wrap.getString("A_JOHOSBT_FLG_EX") == null) {
                        row.setJohosbtFlgNm("？");
                    } else  {
                        row.setJohosbtFlgNm("－");
                    }
                }
                // 共有警報名称
                row.setKyoyuFlgNm(wrap.getString("A_KYOYU_FLG_NM"));
                if (row.getKyoyuFlgNm() == null) {
                    if (wrap.getString("A_KYOYU_FLG") != null && wrap.getString("A_KYOYU_FLG_EX") == null) {
                        row.setKyoyuFlgNm("？");
                    } else  {
                        row.setKyoyuFlgNm("");
                    }
                }
                // ＳＣ引継フラグ名称
                row.setScHikitugiFlgNm(wrap.getString("A_SC_HIKITUGI_FLG_NM"));
                if (row.getScHikitugiFlgNm() == null) {
                    if (wrap.getString("A_SC_HIKITUGI_FLG") != null && wrap.getString("A_SC_HIKITUGI_FLG_EX") == null) {
                        row.setScHikitugiFlgNm("？");
                    } else  {
                        row.setScHikitugiFlgNm("－");
                    }
                }
                // v2_2-32 追加開始
                // ＯＰＣ表示名称
                row.setOpcHyoujiNm(wrap.getString("A_OPC_HYOJI_NM"));
                if (row.getOpcHyoujiNm() == null) {
                    if (wrap.getString("A_OPC_HYOJI_FLG") != null && wrap.getString("A_OPC_HYOJI_FLG_EX") == null) {
                        row.setOpcHyoujiNm("？");
                    } else  {
                        row.setOpcHyoujiNm("－");
                    }
                }
                // v2_2_32 追加終了
                // ＳＣ引継フラグ
                row.setScHikitugiFlg(wrap.getInt("A_SC_HIKITUGI_FLG"));
                //CWK2-0141SP 追加開始
                // ＯＰＣ表示フラグ
                row.setOpcHyoujiFlg(wrap.getIntNull("A_OPC_HYOUJI_FLG"));
                //CWK2-0141SP 追加終了
                //CWK2-0160SI4 追加開始
                // 対応装置種別CDごとに機器品名CDを設定
                if (row.getTaiouSotisbtCd() == TaiouSotiSbtCdConstants.E_SOTI) {
                    row.setKikiCd(wrap.getLongNull("SOTI_KIKI_CD"));
                } else if (row.getTaiouSotisbtCd() == TaiouSotiSbtCdConstants.E_CENTER_DIV) {
                    row.setKikiCd(wrap.getLongNull("CENTER_DIV_KIKI_CD"));
                } else if (row.getTaiouSotisbtCd() == TaiouSotiSbtCdConstants.E_XFER) {
                    row.setKikiCd(wrap.getLongNull("XFER_KIKI_CD"));
                } else if (row.getTaiouSotisbtCd() == TaiouSotiSbtCdConstants.E_XFERUNIT) {
                    row.setKikiCd(wrap.getLongNull("XFERUNIT_KIKI_CD"));
                } else if (row.getTaiouSotisbtCd() == TaiouSotiSbtCdConstants.E_KANNIRE) {
                    row.setKikiCd(wrap.getLongNull("KANNIRE_KIKI_CD"));
                }
                //CWK2-0160SI4 追加終了

                // このメソッドからの戻り値に行データを追加
                result.add(row);
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
            if (pstmt != null) {
                // CWK2-0180 PT2 追加開始
                if (queryTimeOut != NullValueConstants.INT_NULL) {
                    pstmt.setQueryTimeout(0);
                    if (MHH.isDebug()) {
                        MHH.debug("ＤＢタイムアウト値クリア：" + pstmt.getQueryTimeout());
                    }
                }
                // CWK2-0180 PT2 追加終了
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
        }
        return result;
    }

    /**
     * <p>[概 要] ORDER BY 句を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param str ORDER BY に設定するSQL
     */
    public void setOrderBy(String str) {
        order.append(" ORDER BY " + str);
    }

    // CWK2-0180 PT2 追加開始
    /**
     * <p>[概 要] DBタイムアウト値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0180 PT2対応により追加。</p>
     * @param newQueryTimeOut DBタイムアウト値
     */
    public void setQueryTimeOut(int newQueryTimeOut) {
        queryTimeOut = newQueryTimeOut;
    }
    // CWK2-0180 PT2 追加終了

    /**
     * <p>[概 要] HINT句を動的に生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param condition ビジネスオブジェクト
     * @param searchMode 検索画面
     * @return 動的に生成したヒント句
     */
    // CWK2-0263 PT2 修正開始
//  private StringBuffer setDynamicHint(SupportInfoSearchBO condition) {
    private StringBuffer setDynamicHint(SupportInfoSearchBO condition, int searchMode) {
    // CWK2-0263 PT2 修正終了
        StringBuffer dynamicHint = new StringBuffer();

        // CWK2-0263PT2 追加開始
        /*
         * 対応情報一覧画面(1)、監視対象エリア外重要対応情報一覧画面(2)からのリクエストでは
         * OPC表示フラグがインデックスに含まれるヒント句(E_TAIOU_N7)を使用します。
         */
        if (SupportInfoReqBO.SEARCH_MODE_BASIC == searchMode
         || SupportInfoReqBO.SEARCH_MODE_OUTAREA == searchMode
         || SupportInfoReqBO.SEARCH_COUNT_BASIC == searchMode
         || SupportInfoReqBO.SEARCH_COUNT_OUTAREA == searchMode) {
            return dynamicHint.append(HINT_HEAD5).append(" ");
        }
        // CWK2-0263PT2 追加終了

        // CWK2-0282SI3 追加開始
        if (condition.getTaiouId() != NullValueConstants.LONG_NULL) {
            // 対応番号が指定されている場合
            return dynamicHint.append(HINT_HEAD0).append(" ");
        }
        // CWK2-0282SI3 追加終了

        if (condition.getTaiouNo() != null && !condition.getTaiouNo().equals("")) {
            // 対応番号が指定されている場合
            return dynamicHint.append(HINT_HEAD1).append(" ");
        }

        if (isSet(condition.getSitenCd())) {
            // ブロック支店ＣＤが指定されている場合
            return dynamicHint.append(HINT_HEAD2).append(" ");
        }

        if (condition.getKeihoHasseiDtSt() != null && !condition.getKeihoHasseiDtSt().equals(" 0:0")
            || condition.getKeihoHasseiDtEn() != null && !condition.getKeihoHasseiDtEn().equals(" 0:0")) {
            // 警報発生日時が指定されている場合
            return dynamicHint.append(HINT_HEAD3).append(" ");
        }

        if (isSet(condition.getTaiouJotaiCd1())
            || isSet(condition.getTaiouJotaiCd2())
            || isSet(condition.getTaiouJotaiCd3())) {
            // 対応状態が指定されている場合
            return dynamicHint.append(HINT_HEAD3).append(" ");
        }

        if (isSet(condition.getKeihoSbtCd1())
            || isSet(condition.getKeihoSbtCd2())
            || isSet(condition.getKeihoSbtCd3())
            || isSet(condition.getKeihoSbtCd4())
            || isSet(condition.getKeihoSbtCd5())
            || isSet(condition.getKeihoSbtCd6())
            || isSet(condition.getKeihoSbtCd7())
            || isSet(condition.getKeihoSbtCd8())
            || isSet(condition.getKeihoSbtCd9())) {
            // 警報識別ＣＤが指定されている場合
            return dynamicHint.append(HINT_HEAD4).append(" ");
        }

        if (isSet(condition.getJohokbnCd())) {
            // 情報区分ＣＤが指定されている場合
            return dynamicHint.append(HINT_HEAD4).append(" ");
        }

        if (isSet(condition.getTaiouYusenCd1())
            || isSet(condition.getTaiouYusenCd2())
            || isSet(condition.getTaiouYusenCd3())) {
            // 対応優先ＣＤが指定されている場合
            return dynamicHint.append(HINT_HEAD5).append(" ");
        }

        if (isSet(condition.getTaiouSbtCd1())
            || isSet(condition.getTaiouSbtCd2())
            || isSet(condition.getTaiouSbtCd3())
            || isSet(condition.getTaiouSbtCd4())) {
            // 情報種別ＣＤが指定されている場合
            return dynamicHint.append(HINT_HEAD5).append(" ");
        }

        // デフォルト
        return dynamicHint.append(HINT_HEAD6).append(" ");
    }

    /**
     * <p>[概 要] パラメータvalを検査して検索条件が設定有無を返します。</p>
     * <p>[詳 細] 検索条件にNullValueConstants.INT_NULL以外が設定してある場合trueを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 対応情報検索条件
     * @return 検索条件設定有無フラグ
     */
    private boolean isSet(int val) {
        boolean result = false;
        if (val != NullValueConstants.INT_NULL) {
            result = true;
        }
        return result;
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(String userId, Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log: SupportBasicListDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */