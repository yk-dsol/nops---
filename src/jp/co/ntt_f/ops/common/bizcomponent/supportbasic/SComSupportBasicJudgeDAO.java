package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.AlmKidoFlgConstants;
// V2_2-23 追加行
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MukoFlgConstants;
import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応基本の存在チェックを行います。</p>
 * <p>[詳 細] 対応基本テーブルを検索して、対応基本レコードの存在チェックを行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2005/11/29 CWK2-0212PT 対応。
 *            2007/01/24 v2_2-23 変更。
 *            2017/06/15 III-V1-4 対応。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 瀬尾 高史
 * @author 2007/01/24 田中 正晃 v2_2-23 変更
 * @author 2007/03/06 松島 寿   v2_2-23 変更
 * @author 2017/06/15 小池 弘幸 III-V1-4 変更
 */
public class SComSupportBasicJudgeDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportBasicJudgeDAO.java,v 1.2 2017/06/20 04:33:11 h-koike Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComSupportBasicJudgeDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応基本の存在チェック";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 対応IDのインデックスを使用したヒント句です。
     */
    private static final String HINT_E_TAIOU1 =
                    DBUtil.createSelHint("INDEX(E_TAIOU E_TAIOU_N5)", "SComSupportBasicJudgeDAO");
    /**
     * 対応IDのインデックスを使用したヒント句です。
     */
    private static final String HINT_E_TAIOU2 =
                    DBUtil.createSelHint("INDEX(E_TAIOU E_TAIOU_N2)", "SComSupportBasicJudgeDAO");
    // v2_2-23 追加開始
    /**
     * 対応IDのインデックスを使用したヒント句です。
     */
    private static final String HINT_E_TAIOU6 =
                    DBUtil.createSelHint("INDEX(E_TAIOU E_TAIOU_N6)", "SComSupportBasicJudgeDAO");
    // v2_2-23 追加終了
    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "SComSupportBasicJudgeDAO");
    /**
     * ヒント句です。
     */
    private static final String HINT_INT =
                    DBUtil.createInsHint("", "SComSupportBasicJudgeDAO");
    // v2_2-23 追加開始
    /**
     * 警報履歴エンティティのヒント句です。
     */
    private static final String HINT_E_KEIHOR =
                    DBUtil.createInsHint("INDEX(E_KEIHOR E_KEIHOR_N1)", "SComSupportBasicJudgeDAO");

    private static final String SELECT_SQL = 
        "SELECT" + HINT_E_TAIOU6 + " "
        + "A_TAIOU_ID, A_TAIOU_NO, A_KEIHO_ID, A_SOTI_ID, A_BILL_ID, A_KEIHOUSBT_CD, "
        + "A_KEIHOU_CD, A_KEIHO_SIBT_CD, A_KEIHO_SIST_CD "
        + "FROM E_TAIOU "
        + "WHERE A_KEIHO_ID = ?";
    /**
     * 検索用の SQL 文です。
     * 監視装置IDがパラメータにある場合のパターン
     */
    private static final String SELECT_SQL_SOTI =
        "SELECT " + HINT_E_TAIOU2 + " "
        + "A_TAIOU_ID, A_TAIOU_NO, A_KEIHO_ID, A_SOTI_ID, A_BILL_ID, A_KEIHOUSBT_CD, "
        + "A_KEIHOU_CD, A_KEIHO_SIBT_CD, A_KEIHO_SIST_CD "
        + "FROM E_TAIOU "
        + "WHERE A_HATU_DT >= TO_DATE(TO_CHAR(? - ?, 'YYYYMMDD'), 'YYYYMMDD') "
        + "AND A_HATU_DT < TO_DATE(TO_CHAR(? - ?, 'YYYYMMDD'), 'YYYYMMDD') + 1 "
        + "AND A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + "," + TaiouJyoutaiCdConstants.EXECUTING + ") "
        + "AND A_SOTI_ID = ? "
        + "AND (A_KEIHOUSBT_CD <> " + KeihouSbtCdConstants.POWER_FAILURE + " OR A_KEIHOUSBT_CD IS NULL) "
        + "AND A_TAIOU_YUSEN_CD IN(" + TaiouYusenCdConstants.GENERAL + "," + TaiouYusenCdConstants.IMPORTANT + ") "
        + "AND A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + "," + JohoKbnCdConstants.EXBIZ_MONITOR_ON + ") "
        + "FOR UPDATE NOWAIT";

    /**
     * 検索用の SQL 文です。
     * 監視装置IDがパラメータにない場合のパターン
     */
    private static final String SELECT_SQL_BILL =
        "SELECT " + HINT_E_TAIOU1 + " "
        + "A_TAIOU_ID, A_TAIOU_NO, A_KEIHO_ID, A_SOTI_ID, A_BILL_ID, A_KEIHOUSBT_CD, "
        + "A_KEIHOU_CD, A_KEIHO_SIBT_CD, A_KEIHO_SIST_CD "
        + "FROM E_TAIOU "
        + "WHERE A_HATU_DT >= TO_DATE(TO_CHAR(? - ?, 'YYYYMMDD'), 'YYYYMMDD') "
        + "AND A_HATU_DT < TO_DATE(TO_CHAR(? - ?, 'YYYYMMDD'), 'YYYYMMDD') + 1 "
        + "AND A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + "," + TaiouJyoutaiCdConstants.EXECUTING + ") "
        + "AND A_BILL_ID = ? "
        + "AND A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.POWER_FAILURE + " "
        + "AND A_TAIOU_YUSEN_CD IN(" + TaiouYusenCdConstants.GENERAL + "," + TaiouYusenCdConstants.IMPORTANT + ") "
        + "AND A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + "," + JohoKbnCdConstants.EXBIZ_MONITOR_ON + ") "
        + "FOR UPDATE NOWAIT";

    /**
     * 検索用の SQL 文です。
     * 監視装置IDがパラメータにない場合のパターン
     */
    private static final String SELECT_SQL_HOZEN =
        "SELECT " + HINT_E_TAIOU2 + " "
        + "A_TAIOU_ID, A_TAIOU_NO, A_KEIHO_ID, A_SOTI_ID, A_BILL_ID, A_KEIHOUSBT_CD, "
        + "A_KEIHOU_CD, A_KEIHO_SIBT_CD, A_KEIHO_SIST_CD "
        + "FROM E_TAIOU "
        + "WHERE A_HATU_DT >= TO_DATE(TO_CHAR(? - ?, 'YYYYMMDD'), 'YYYYMMDD') "
        + "AND A_HATU_DT < TO_DATE(TO_CHAR(? - ?, 'YYYYMMDD'), 'YYYYMMDD') + 1 "
        + "AND A_SOTI_ID = ? "
        + "AND A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + "," + TaiouJyoutaiCdConstants.EXECUTING + ") "
        + "AND A_TAIOU_YUSEN_CD = " + TaiouYusenCdConstants.PRESERVATION + " "
        + "AND A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + "," + JohoKbnCdConstants.EXBIZ_MONITOR_ON + ") "
        + "FOR UPDATE NOWAIT";

    // v2_2-23 削除開始
    ///**
    // * 検索用の SQL 文です。
    // * 監視装置IDがパラメータにある場合のパターン
    // */
    //private static final String SELECT_SQL_HK_SOTI =
        //"SELECT " + HINT_E_TAIOU2 + " "
        //+ "A_TAIOU_ID, A_TAIOU_NO, A_KEIHO_ID, A_SOTI_ID, A_BILL_ID, A_KEIHOUSBT_CD, "
        //+ "A_KEIHOU_CD, A_KEIHO_SIBT_CD, A_KEIHO_SIST_CD "
        //+ "FROM E_TAIOU "
        //+ "WHERE A_SOTI_ID = ? "
        //+ "AND A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + "," + TaiouJyoutaiCdConstants.EXECUTING + ") "
        //+ "AND (A_KEIHOUSBT_CD <> " + KeihouSbtCdConstants.POWER_FAILURE + " OR A_KEIHOUSBT_CD IS NULL) "
        //+ "AND A_TAIOU_YUSEN_CD IN(" + TaiouYusenCdConstants.GENERAL + "," + TaiouYusenCdConstants.IMPORTANT + ") "
        //+ "AND A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + "," + JohoKbnCdConstants.EXBIZ_MONITOR_ON + ") "
        //+ "AND A_HATU_DT = "
            //+ "(SELECT MAX(A_HATU_DT) FROM E_TAIOU "
            //+ "WHERE A_SOTI_ID = ? "
            //+ "AND A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + "," + TaiouJyoutaiCdConstants.EXECUTING + ") "
            //+ "AND (A_KEIHOUSBT_CD <> " + KeihouSbtCdConstants.POWER_FAILURE + " OR A_KEIHOUSBT_CD IS NULL) "
            //+ "AND A_TAIOU_YUSEN_CD IN(" + TaiouYusenCdConstants.GENERAL + ","
                //+ TaiouYusenCdConstants.IMPORTANT + ") "
            //+ "AND A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + ","
                //+ JohoKbnCdConstants.EXBIZ_MONITOR_ON + ")) "
        //+ "FOR UPDATE NOWAIT";

    ///**
    // * 検索用の SQL 文です。
    // * 監視装置IDがパラメータにない場合のパターン
    // */
    //private static final String SELECT_SQL_HK_BILL =
        //"SELECT " + HINT_E_TAIOU1 + " "
        //+ "A_TAIOU_ID, A_TAIOU_NO, A_KEIHO_ID, A_SOTI_ID, A_BILL_ID, A_KEIHOUSBT_CD, "
        //+ "A_KEIHOU_CD, A_KEIHO_SIBT_CD, A_KEIHO_SIST_CD "
        //+ "FROM E_TAIOU "
        //+ "WHERE A_BILL_ID = ? "
        //+ "AND A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + "," + TaiouJyoutaiCdConstants.EXECUTING + ") "
        //+ "AND A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.POWER_FAILURE + " "
        //+ "AND A_TAIOU_YUSEN_CD IN(" + TaiouYusenCdConstants.GENERAL + "," + TaiouYusenCdConstants.IMPORTANT + ") "
        //+ "AND A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + "," + JohoKbnCdConstants.EXBIZ_MONITOR_ON + ") "
        //+ "AND A_HATU_DT = "
            //+ "(SELECT MAX(A_HATU_DT) FROM E_TAIOU "
            //+ "WHERE A_BILL_ID = ? "
            //+ "AND A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + ","
                //+ TaiouJyoutaiCdConstants.EXECUTING + ") "
            //+ "AND A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.POWER_FAILURE + " "
            //+ "AND A_TAIOU_YUSEN_CD IN(" + TaiouYusenCdConstants.GENERAL + ","
                //+ TaiouYusenCdConstants.IMPORTANT + ") "
            //+ "AND A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + ","
                //+ JohoKbnCdConstants.EXBIZ_MONITOR_ON + ")) "
        //+ "FOR UPDATE NOWAIT";

    ///**
    // * 検索用の SQL 文です。
    // * 監視装置IDがパラメータにない場合のパターン
    // */
    //private static final String SELECT_SQL_HK_HOZEN =
        //"SELECT " + HINT_E_TAIOU2 + " "
        //+ "A_TAIOU_ID, A_TAIOU_NO, A_KEIHO_ID, A_SOTI_ID, A_BILL_ID, A_KEIHOUSBT_CD, "
        //+ "A_KEIHOU_CD, A_KEIHO_SIBT_CD, A_KEIHO_SIST_CD "
        //+ "FROM E_TAIOU "
        //+ "WHERE A_SOTI_ID = ? "
        //+ "AND A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + "," + TaiouJyoutaiCdConstants.EXECUTING + ") "
        //+ "AND A_TAIOU_YUSEN_CD = " + TaiouYusenCdConstants.PRESERVATION + " "
        //+ "AND A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + "," + JohoKbnCdConstants.EXBIZ_MONITOR_ON + ") "
        //+ "AND A_HATU_DT = "
            //+ "(SELECT MAX(A_HATU_DT) FROM E_TAIOU "
            //+ "WHERE A_SOTI_ID = ? "
            //+ "AND A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + ","
                //+ TaiouJyoutaiCdConstants.EXECUTING + ") "
            //+ "AND A_TAIOU_YUSEN_CD = " + TaiouYusenCdConstants.PRESERVATION + " "
            //+ "AND A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + ","
                //+ JohoKbnCdConstants.EXBIZ_MONITOR_ON + ")) "
        //+ "FOR UPDATE NOWAIT";
    // v2_2-23 削除終了

    // v2_2-23 追加開始
    /**
     * 検索用の SQL 文です。
     * 対応発行管理機能から呼ばれたパターン
     * (警報ＩＤで対応基本情報を検索する。)
     */
    private static final String SELECT_SQL_TAIO_HAKKOU =
        "SELECT" + HINT_E_TAIOU6 + " "
//        + "TAIOU.A_TAIOU_ID "
//        + "FROM E_TAIOU TAIOU,"
//        + "(SELECT" + HINT_E_KEIHOR + " "
//        + "A_KEIHO_ID "
//        + "FROM E_KEIHOR "
//        + "WHERE A_KEIHO_ID = ?"
//        + "AND A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + ") KEIHO "
//        + "WHERE TAIOU.A_KEIHO_ID = KEIHO.A_KEIHO_ID ";
        + "A_TAIOU_ID "
        + "FROM E_TAIOU "
        + "WHERE A_KEIHO_ID = ? ";
    // v2_2-23 追加終了

    /**
     * 登録用の SQL 文です。
     * 前日の未完了のデータがある場合のパターン
     */
    private static final String INSERT_SQL =
        " INSERT "
        + HINT_INT
        + " INTO E_TAIOUR "
        + " SELECT A_TAIOU_RID_SEQ.NEXTVAL, ?, A_TAIOU_MDT, A_TAIOU_KBN, A_TAIOU_NAIYO, "
        + "A_RENRAKUS_CD, A_RENRAKU_DOM, A_RENRAKU_KEKA, A_HA_SITEN_CD, A_JISYA, "
        + "A_JIBMN, A_USER_ID, A_TAIOU_NM, A_HA_USERKBN_CD, A_AUDI_COMP_NM, "
        + "A_AUDI_BUMN_NM, A_AUDI_TAIO_TA_NM, A_AUDI_TEL, A_SITEN_CD, A_SITEN_RID, "
        + "A_EIGYO_CD, A_EIGYO_RID, A_SC_CD, A_SC_RID, A_BILL_ID, A_BILL_RID, "
        + "A_BILL_TA_NM, A_FLOOR_CD, A_FLOOR_TA_NM, A_TAIOU_SOTISBT_CD, A_SOTI_ID, "
        + "A_KSOUCHI_RID, A_TAIOU_SOT_NM, A_SOT_NM2, A_GOKI, A_SISNKAI_BK_RID, "
        + "A_SISNKAI_SOTA_CD, A_SISNKAI_SO_RID, A_SISNKAI_TA_NM, A_SISNJGSH_CD, "
        + "A_SISNJGSH_RID, A_SISNJGSH_NM, A_UNIT_SU, A_HE_HU_FLG, A_KEIHOU_CD, "
        + "A_KEIHOU_TA_NM, A_KEIHOUSBT_CD, A_KEIHOUSBT_NM, A_KEIHODT_SBT, "
        + "A_KEIHO_SIBT_CD, A_KEIHO_SIST_CD, A_TAIOUBUNRUI_CD, A_TAIOUBUNRUI_NM, "
        + "A_TIDENMSK_FLG, A_TIDENMSKC_FLG, A_KEIHO_MSK_FLG, A_KEIHO_MSKC_FLG, "
        + "A_BKEI_FLG, A_SINSETU_FLG, A_RESIKEN_FLG, A_SIKEN_FLG, A_ENSIKEN_FLG, "
        + "A_TUSHINC_FLG, A_HOUDEN_FLG, A_SHINDAN_G, A_KEISOKU_GID, A_REN_HAISN_S_ID, "
        + "A_NG_YOUIN, A_REC_TIMESTAMP, A_REC_UPDATE_ID FROM E_TAIOUR WHERE A_TAIOU_ID = ? ";

    /**
     * 検索用の SQL 文です。
     * システムアラーム設定の情報を取得。
     */
    private static final String SELECT_SQL_SYSTEMALARM =
        "SELECT " + HINT + " "
        + "A_SINCYOKU_S_CD, A_ST_ED_S_FLG, A_SITEN_CD, A_EIGYO_CD, A_SC_CD, "
        + "A_BILL_ID, A_SOTI_ID, A_SISNKAI_CD, A_SOTIGN_CD, A_SOTISBT_CD, "
        + "A_ALM_NM, A_ALM_KIDO_FLG, A_SINCYOKU_E_CD, A_ST_ED_E_FLG, A_TUCHI_INTVAL, "
        + "A_ORIKAE_FLG, A_TERM_TUCHI, A_TUCHI_NM "
        + "FROM E_SYSALM "
        + "WHERE A_ALM_KIDO_FLG = " + AlmKidoFlgConstants.FLG_TAIYO + " "
        + "AND A_MUKO_FLG = " + MukoFlgConstants.FLG_YUKO + " "
        + "AND A_YUKO_FROM_MDT < sysdate "
        + "AND A_YUKO_END_MDT > sysdate ";

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 該当レコードが検索結果 存在しない場合、null ,存在する場合Collection。
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();

        // リクエストを取得
        SComSupportBasicEntryBO req = (SComSupportBasicEntryBO)bo;
        try {
            // v2_2-23 追加開始
            pstmt = conn.prepareStatement(SELECT_SQL);
            pstmt.setLong(1, req.getKeihoId());
            // v2_2-23 追加終了
            // v2_2-23 削除開始
            //// ＳＱＬ文を条件毎に取得する
            //if (req.getJohokbnCd() == 1 || req.getJohokbnCd() == 3) {
                //// 監視対象の場合
                //if (req.getTaiouYusenCd() == TaiouYusenCdConstants.PRESERVATION) {
                    //// 対応優先ＣＤが保全の場合
                    //pstmt = conn.prepareStatement(SELECT_SQL_HOZEN);
                    //pstmt.setTimestamp(1, req.getHatuDt()); // 発生日時
                    //pstmt.setInt(2, 0);                     // 日付マイナス値
                    //pstmt.setTimestamp(3, req.getHatuDt()); // 発生日時
                    //pstmt.setInt(4, 0);                     // 日付マイナス値
                    //pstmt.setString(5, req.getSotiId());    // 装置ＩＤ
                //} else {
                    //// 対応優先ＣＤが保全以外の場合
                    //if (req.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
                        //// 警報種別ＣＤが停電の場合
                        //pstmt = conn.prepareStatement(SELECT_SQL_BILL);
                        //pstmt.setTimestamp(1, req.getHatuDt()); // 発生日時
                        //pstmt.setInt(2, 0);                     // 日付マイナス値
                        //pstmt.setTimestamp(3, req.getHatuDt()); // 発生日時
                        //pstmt.setInt(4, 0);                     // 日付マイナス値
                        //pstmt.setString(5, req.getBillId());    // ビルＩＤ
                    //} else {
                        //// 警報種別ＣＤが停電以外の場合
                        //pstmt = conn.prepareStatement(SELECT_SQL_SOTI);
                        //pstmt.setTimestamp(1, req.getHatuDt()); // 発生日時
                        //pstmt.setInt(2, 0);                     // 日付マイナス値
                        //pstmt.setTimestamp(3, req.getHatuDt()); // 発生日時
                        //pstmt.setInt(4, 0);                     // 日付マイナス値
                        //pstmt.setString(5, req.getSotiId());    // 装置ＩＤ
                    //}
                //}
            //} else if (req.getJohokbnCd() == 2 || req.getJohokbnCd() == 4) {
                //// 監視対象外の場合
                //// 存在チェック無し
                //// 無条件で対応基本情報が存在しないとする。
            //}
            // v2_2-23 削除開始

            if (pstmt != null) {
                rs = pstmt.executeQuery();
                lst = getDataCollection(rs);
            }

            if (lst.size() != 0) {
                if (MHH.isDebug()) {
                    MHH.debug("■■検索結果がある■■");
                }
                return lst;
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("■■検索結果がなし■■");
                }
                return null;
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
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
        }
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 該当レコードが検索結果 存在しない場合、null ,存在する場合Collection。
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection selectMikanryo(DBConnection conn, IBusinessObject bo)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();

        // リクエストを取得
        SComSupportBasicEntryBO req = (SComSupportBasicEntryBO)bo;
        try {
            // ＳＱＬ文を条件毎に取得する
            if (req.getJohokbnCd() == 1 || req.getJohokbnCd() == 3) {
                // 監視対象の場合
                if (req.getTaiouYusenCd() == TaiouYusenCdConstants.PRESERVATION) {
                    // 対応優先ＣＤが保全の場合
                    pstmt = conn.prepareStatement(SELECT_SQL_HOZEN);
                    pstmt.setTimestamp(1, req.getHatuDt()); // 発生日時
                    pstmt.setInt(2, 1);                     // 日付マイナス値
                    pstmt.setTimestamp(3, req.getHatuDt()); // 発生日時
                    pstmt.setInt(4, 1);                     // 日付マイナス値
                    pstmt.setString(5, req.getSotiId());    // 装置ＩＤ
                } else {
                    // 対応優先ＣＤが保全以外の場合
                    if (req.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
                        // 警報種別ＣＤが停電の場合
                        pstmt = conn.prepareStatement(SELECT_SQL_BILL);
                        pstmt.setTimestamp(1, req.getHatuDt()); // 発生日時
                        pstmt.setInt(2, 1);                     // 日付マイナス値
                        pstmt.setTimestamp(3, req.getHatuDt()); // 発生日時
                        pstmt.setInt(4, 1);                     // 日付マイナス値
                        pstmt.setString(5, req.getBillId());    // ビルＩＤ
                    } else {
                        // 警報種別ＣＤが停電以外の場合
                        pstmt = conn.prepareStatement(SELECT_SQL_SOTI);
                        pstmt.setTimestamp(1, req.getHatuDt()); // 発生日時
                        pstmt.setInt(2, 1);                     // 日付マイナス値
                        pstmt.setTimestamp(3, req.getHatuDt()); // 発生日時
                        pstmt.setInt(4, 1);                     // 日付マイナス値
                        pstmt.setString(5, req.getSotiId());    // 装置ＩＤ
                    }
                }
            } else if (req.getJohokbnCd() == 2 || req.getJohokbnCd() == 4) {
                // 監視対象外の場合
                // 存在チェック無し
                // 無条件で対応基本情報が存在しないとする。
            }

            if (pstmt != null) {
                rs = pstmt.executeQuery();
                lst = getDataCollection(rs);
            }

            if (lst.size() != 0) {
                if (MHH.isDebug()) {
                    MHH.debug("■■検索結果がある■■");
                }
                return lst;
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("■■検索結果がなし■■");
                }
                return null;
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
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
        }
    }

    /**
     * <p>[概 要] 発生情報検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-23 削除。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 該当レコードが検索結果 存在しない場合、null ,存在する場合Collection。
     * @throws SQLException データベースアクセスエラーの場合
     */
    //public Collection selectRepair(DBConnection conn, IBusinessObject bo)
            //throws SQLException {

        //PreparedStatement pstmt = null;
        //ResultSet rs = null;
        //ArrayList lst = new ArrayList();

        //// リクエストを取得
        //SComSupportBasicEntryBO req = (SComSupportBasicEntryBO)bo;
        //try {
            //if (req.getTaiouYusenCd() == TaiouYusenCdConstants.PRESERVATION) {
                //// 対応優先ＣＤが保全の場合
                //pstmt = conn.prepareStatement(SELECT_SQL_HK_HOZEN);
                //pstmt.setString(1, req.getSotiId());    // 装置ＩＤ
                //pstmt.setString(2, req.getSotiId());    // 装置ＩＤ
            //} else {
                //// 対応優先ＣＤが保全以外の場合
                //if (req.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
                    //// 警報種別ＣＤが停電の場合
                    //pstmt = conn.prepareStatement(SELECT_SQL_HK_BILL);
                    //pstmt.setString(1, req.getBillId());    // ビルＩＤ
                    //pstmt.setString(2, req.getBillId());    // ビルＩＤ
                //} else {
                    //// 警報種別ＣＤが停電以外の場合
                    //pstmt = conn.prepareStatement(SELECT_SQL_HK_SOTI);
                    //pstmt.setString(1, req.getSotiId());    // 装置ＩＤ
                    //pstmt.setString(2, req.getSotiId());    // 装置ＩＤ
                //}
            //}

            //rs = pstmt.executeQuery();
            //lst = getDataCollection(rs);

            //if (lst.size() != 0) {
                //if (MHH.isDebug()) {
                    //MHH.debug("■■検索結果がある■■");
                //}
                //return lst;
            //} else {
                //if (MHH.isDebug()) {
                    //MHH.debug("■■検索結果がなし■■");
                //}
                //return null;
            //}

        //} finally {
            //if (rs != null) {
                //try {
                    //rs.close();
                //} catch (SQLException e) {
                    //writeWarningLog(req.getUserId(), e);
                //}
            //}
            //if (pstmt != null) {
                //try {
                    //pstmt.close();
                //} catch (SQLException e) {
                    //writeWarningLog(req.getUserId(), e);
                //}
            //}
        //}
    //}

    /**
     * <p>[概 要] 警報ＩＤに紐付く対応情報検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-23 追加。</p>
     * @param conn DBConnection オブジェクト
     * @param bo IBusinessObject ビジネスオブジェクト
     * @return 該当レコードが検索結果 存在しない場合、null ,存在する場合Collection。
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection selectKeiho(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();

        //リクエストを取得
        SComSupportBasicEntryBO req = (SComSupportBasicEntryBO)bo;
        pstmt = conn.prepareStatement(SELECT_SQL_TAIO_HAKKOU);
        pstmt.setLong(1, req.getKeihoId());
        try {
            rs = pstmt.executeQuery();
            lst = getDataCollection(rs);
            if (lst.size() != 0) {
                if (MHH.isDebug()) {
                    MHH.debug("■■検索結果がある■■");
                }
                return lst;
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("■■検索結果がなし■■");
                }
                return null;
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
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
        }
    }
    /**
     * <p>[概 要] 登録処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param taiyoId 対応基本ID
     * @param taiyoIdMae 未完了対応基本ID
     * @param userId ユーザＩＤ
     * @return 処理結果。
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int insertRireki(DBConnection conn, long taiyoId, long taiyoIdMae, String userId)
            throws SQLException {

        PreparedStatement pstmt = null;
        int count = 0;

        try {

            pstmt = conn.prepareStatement(INSERT_SQL);
            pstmt.setLong(1, taiyoId);
            pstmt.setLong(2, taiyoIdMae);

            count = pstmt.executeUpdate();

        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(userId, e);
                }
            }
        }
        return count;
    }

    /**
     * <p>[概 要] システムアラーム設定のデータを取得</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 処理結果。
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection selectSysAlm(DBConnection conn, SComSupportBasicEntryBO bo)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();

        try {

            pstmt = conn.prepareStatement(SELECT_SQL_SYSTEMALARM);

            rs = pstmt.executeQuery();

            lst = getDataCollection(rs);

            if (lst.size() != 0) {
                if (MHH.isDebug()) {
                    MHH.debug("■■検索結果がある■■");
                }

            } else {
                if (MHH.isDebug()) {
                    MHH.debug("■■検索結果がなし■■");
                }

            }

            return lst;

        } finally {
            //III-V1-4 対応 追加開始
            if(rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(bo.getUserId(), e);
                }
            }
            //III-V1-4 対応 追加終了
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(bo.getUserId(), e);
                }
            }
        }
    }

    /**
     * <p>[概 要] SELECT 文の結果を ArrayList に格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSet オブジェクト
     * @return 抽出結果を格納した ArrayList オブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    private static ArrayList getDataCollection(ResultSet rs) throws SQLException {
        ArrayList lst = new ArrayList();

        while (rs.next()) {
            HashMap row = new HashMap();
            for (int i = 1; i <= rs.getMetaData().getColumnCount(); i++) {
                String columnName = rs.getMetaData().getColumnName(i);
                Object data = rs.getObject(i);
                if (data instanceof Date) {
                    data = rs.getTimestamp(i);
                }
                row.put(columnName, data);
            }
            lst.add(row);
        }
        return lst;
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
 * $Log: SComSupportBasicJudgeDAO.java,v $
 * Revision 1.2  2017/06/20 04:33:11  h-koike
 * III-V1-4 APポーティング：コーディング完了
 *
 */
