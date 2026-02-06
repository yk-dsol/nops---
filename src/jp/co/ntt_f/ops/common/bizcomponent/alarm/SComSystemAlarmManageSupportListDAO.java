package jp.co.ntt_f.ops.common.bizcomponent.alarm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.common.constants.AlmKidoFlgConstants;
import jp.co.ntt_f.ops.common.constants.MukoFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0041PT3 追加
import jp.co.ntt_f.ops.common.constants.TaiouSotiSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] システムアラーム設定DAOです。</p>
 * <p>[詳 細] システムアラーム設定判定処理する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2005/11/17 CWK2-0148PT 対応。
 *            2005/12/13 CWK2-0310PT 対応。
 *            2006/06/14 CWK2-0159SP 対応。
 *            2006/07/13 CWK2-0041PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福 初版
 * @author 2006/06/14 藤本 勇人 CWK2-0159SP 対応
 * @author 2006/07/13 内海 淳 CWK2-0041PT3 対応
 */
public class SComSystemAlarmManageSupportListDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSystemAlarmManageSupportListDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "システムアラーム設定判定DAO";

    /**
     * データベース異常ログのメッセージ ID です。
     */
    private static final String DB_ERROR = "LZ00101";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    // CWK2-0159SP 修正開始
    // private static final String RELEASE_ERROR = "LZ00102";
    private static final String RELEASE_ERROR = "LZ00110";
    // CWK2-0159SP 修正終了

    //CWK2-0041PT3 追加開始
    /**
     * DBでNullを設定。
     */
    private static final int DB_INT_NULL = -1;
    //CWK2-0041PT3 追加終了

    /**
     * ヒント句です。
     */
    private static final String HINT =
            DBUtil.createSelHint("INDEX(A E_SYSALM_N1)", "SComSystemAlarmManageSupportListDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT " + HINT
            + " A.A_SYS_ALM_RID,"   // システムアラーム設定ＩＤ
            + " A.A_ALM_NM,"        // アラーム名称
            + " A.A_ALM_KIDO_FLG,"  // アラーム起動設定フラグ
            + " A.A_SINCYOKU_S_CD," // 進捗状況区分ＣＤ（起動）
            + " A.A_ST_ED_S_FLG ,"  // 開始・完了フラグ（起動）
            + " A.A_SINCYOKU_E_CD," // 進捗状況区分（解除）
            + " A.A_ST_ED_E_FLG,"   // 開始・完了フラグ（解除）
            + " A.A_TUCHI_INTVAL,"  // 通知間隔
            + " A.A_ORIKAE_FLG,"    // 繰り返し有効フラグ
            + " A.A_TERM_TUCHI,"    // 通知端末種別ＣＤ
            + " A.A_TUCHI_NM,"      // 通知内容
            + " A.A_SITEN_CD,"      // ブロック支店ＣＤ
            + " A.A_EIGYO_CD,"      // 県域支店ＣＤ
            + " A.A_SC_CD,"         // サービスセンタＣＤ
            + " A.A_BILL_ID,"       // ビルＩＤ
            + " A.A_SOTI_ID,"       // 監視装置ＩＤ
            + " A.A_SOTIGN_CD,"     // 装置群ＣＤ
            + " A.A_SOTISBT_CD,"    // 装置種別群ＣＤ
            + " A.A_SISNKAI_CD"     // 資産管理会社ＣＤ
        + " FROM E_SYSALM A, E_SOTI S "     // システムアラーム設定ＴＢＬ、監視装置ＴＢＬ
        + " WHERE A.A_MUKO_FLG = ? AND "    // "無効化フラグ" = 0のもの(有効)
        + " A.A_ALM_KIDO_FLG = ? AND "      // アラーム起動設定フラグ"４"(対応)
        + " (A.A_YUKO_FROM_MDT IS NULL OR A.A_YUKO_FROM_MDT <= SYSDATE) AND "   // 有効期間開始日時
        + " (A.A_YUKO_END_MDT IS NULL OR A.A_YUKO_END_MDT >= SYSDATE) AND "     // 有効期間終了日時
        //CWK2-0041PT3 追加開始
        + " (A.A_SITEN_CD = ? OR A.A_SITEN_CD IS NULL) AND "        // ブロック支店
        //CWK2-0041PT3 追加終了
        + " (A.A_EIGYO_CD = ? OR A.A_EIGYO_CD IS NULL) AND "        // 県域支店
        + " (A.A_SC_CD = ? OR A.A_SC_CD IS NULL) AND "              // サービスセンタＣＤ
        + " (A.A_BILL_ID = ? OR A.A_BILL_ID IS NULL) AND "          // ビルＩＤ
        + " (A.A_SOTI_ID = ? OR A.A_SOTI_ID IS NULL) AND "          // 監視装置ＩＤ
        + " (A.A_SISNKAI_CD = ? OR A.A_SISNKAI_CD IS NULL) AND "    // 資産管理会社ＩＤ
        + " (A.A_SOTIGN_CD = S.A_SOTIGN_CD OR A.A_SOTIGN_CD IS NULL) AND "      // 装置群ＣＤ(JOINキー)
        + " (A.A_SOTISBT_CD = S.A_SOTISBT_CD OR A.A_SOTISBT_CD IS NULL) AND "   // 装置種別群ＣＤ(JOINキー)
        + " S.A_KSOUCHI_RID = ? ";    // 監視装置履歴ＩＤ

    //CWK2-0041PT3 追加開始
    /**
     * 検索用(装置IDを紐付けない検索)の SQL 文です。
     */
    private static final String SELECT_SQL2 =
        "SELECT " + HINT
            + " A.A_SYS_ALM_RID,"   // システムアラーム設定ＩＤ
            + " A.A_ALM_NM,"        // アラーム名称
            + " A.A_ALM_KIDO_FLG,"  // アラーム起動設定フラグ
            + " A.A_SINCYOKU_S_CD," // 進捗状況区分ＣＤ（起動）
            + " A.A_ST_ED_S_FLG ,"  // 開始・完了フラグ（起動）
            + " A.A_SINCYOKU_E_CD," // 進捗状況区分（解除）
            + " A.A_ST_ED_E_FLG,"   // 開始・完了フラグ（解除）
            + " A.A_TUCHI_INTVAL,"  // 通知間隔
            + " A.A_ORIKAE_FLG,"    // 繰り返し有効フラグ
            + " A.A_TERM_TUCHI,"    // 通知端末種別ＣＤ
            + " A.A_TUCHI_NM,"      // 通知内容
            + " A.A_SITEN_CD,"      // ブロック支店ＣＤ
            + " A.A_EIGYO_CD,"      // 県域支店ＣＤ
            + " A.A_SC_CD,"         // サービスセンタＣＤ
            + " A.A_BILL_ID,"       // ビルＩＤ
            + " A.A_SOTI_ID,"       // 監視装置ＩＤ
            + " A.A_SOTIGN_CD,"     // 装置群ＣＤ
            + " A.A_SOTISBT_CD,"    // 装置種別群ＣＤ
            + " A.A_SISNKAI_CD"     // 資産管理会社ＣＤ
        + " FROM E_SYSALM A "       // システムアラーム設定ＴＢＬ
        + " WHERE A.A_MUKO_FLG = ? AND "    // "無効化フラグ" = 0のもの(有効)
        + " A.A_ALM_KIDO_FLG = ? AND "      // アラーム起動設定フラグ"４"(対応)
        + " (A.A_YUKO_FROM_MDT IS NULL OR A.A_YUKO_FROM_MDT <= SYSDATE) AND "   // 有効期間開始日時
        + " (A.A_YUKO_END_MDT IS NULL OR A.A_YUKO_END_MDT >= SYSDATE) AND "     // 有効期間終了日時
        + " (A.A_SITEN_CD = ? OR A.A_SITEN_CD IS NULL) AND "        // ブロック支店
        + " (A.A_EIGYO_CD = ? OR A.A_EIGYO_CD IS NULL) AND "        // 県域支店
        + " (A.A_SC_CD = ? OR A.A_SC_CD IS NULL) AND "              // サービスセンタＣＤ
        + " (A.A_BILL_ID = ? OR A.A_BILL_ID IS NULL) AND "          // ビルＩＤ
        + " (A.A_SOTI_ID = ? OR A.A_SOTI_ID IS NULL) AND "          // 監視装置ＩＤ
        + " (A.A_SISNKAI_CD = ? OR A.A_SISNKAI_CD IS NULL) AND "    // 資産管理会社ＩＤ
        + " A.A_SOTIGN_CD IS NULL AND " // 装置群ＣＤ
        + " A.A_SOTISBT_CD IS NULL";    // 装置種別群ＣＤ
    //CWK2-0041PT3 追加終了

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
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
        ArrayList lst = new ArrayList();
        SComSupportAlarmAnalyzeLogUtil log = new SComSupportAlarmAnalyzeLogUtil();

        // BOのナローイング(対応履歴)
        SComSupportBasicEntryBO sComSupportBasicEntryBO = (SComSupportBasicEntryBO)bo;

        try {
            //CWK2-0041PT3 修正開始
            //// SQL文の準備
            //pstmt = conn.prepareStatement(SELECT_SQL);
            //
            //// SQLのパラメータ設定
            //
            //pstmt.setInt(1, MukoFlgConstants.FLG_YUKO);                         // "無効化フラグ" = 0のもの(有効)
            //pstmt.setInt(2, AlmKidoFlgConstants.FLG_TAIYO);                     // 起動フラグ（対応）”４”
            //pstmt.setInt(3, sComSupportBasicEntryBO.getEigyoCd());              // 県域支店ＣＤ
            //pstmt.setInt(4, sComSupportBasicEntryBO.getScCd());                 // サービスセンタＣＤ
            //pstmt.setString(5, sComSupportBasicEntryBO.getBillId());            // ビルＩＤ
            //pstmt.setString(6, sComSupportBasicEntryBO.getSotiId());            // 監視装置ＩＤ
            //pstmt.setInt(7, sComSupportBasicEntryBO.getSisnkaiSoCd());          // 資産管理会社ＣＤ
            //pstmt.setLong(8, sComSupportBasicEntryBO.getKsouchiRid());          // 監視装置履歴ＩＤ
            if (sComSupportBasicEntryBO.getKsouchiRid() != NullValueConstants.LONG_NULL
                    && sComSupportBasicEntryBO.getKsouchiRid() != DB_INT_NULL
                    && sComSupportBasicEntryBO.getTaiouSotiSbtCd() == TaiouSotiSbtCdConstants.E_SOTI) {
                // SQL文の準備
                pstmt = conn.prepareStatement(SELECT_SQL);

                // SQLのパラメータ設定
                pstmt.setInt(1, MukoFlgConstants.FLG_YUKO);                         // "無効化フラグ" = 0のもの(有効)
                pstmt.setInt(2, AlmKidoFlgConstants.FLG_TAIYO);                     // 起動フラグ（対応）”４”
                pstmt.setInt(3, sComSupportBasicEntryBO.getSitenCd());              // ブロック支店ＣＤ
                pstmt.setInt(4, sComSupportBasicEntryBO.getEigyoCd());              // 県域支店ＣＤ
                pstmt.setInt(5, sComSupportBasicEntryBO.getScCd());                 // サービスセンタＣＤ
                pstmt.setString(6, sComSupportBasicEntryBO.getBillId());            // ビルＩＤ
                pstmt.setString(7, sComSupportBasicEntryBO.getSotiId());            // 監視装置ＩＤ
                pstmt.setInt(8, sComSupportBasicEntryBO.getSisnkaiSoCd());          // 資産管理会社ＣＤ
                pstmt.setLong(9, sComSupportBasicEntryBO.getKsouchiRid());          // 監視装置履歴ＩＤ
            } else {
                // SQL文の準備
                pstmt = conn.prepareStatement(SELECT_SQL2);

                // SQLのパラメータ設定
                pstmt.setInt(1, MukoFlgConstants.FLG_YUKO);                         // "無効化フラグ" = 0のもの(有効)
                pstmt.setInt(2, AlmKidoFlgConstants.FLG_TAIYO);                     // 起動フラグ（対応）”４”
                pstmt.setInt(3, sComSupportBasicEntryBO.getSitenCd());              // ブロック支店ＣＤ
                pstmt.setInt(4, sComSupportBasicEntryBO.getEigyoCd());              // 県域支店ＣＤ
                pstmt.setInt(5, sComSupportBasicEntryBO.getScCd());                 // サービスセンタＣＤ
                pstmt.setString(6, sComSupportBasicEntryBO.getBillId());            // ビルＩＤ
                pstmt.setString(7, sComSupportBasicEntryBO.getSotiId());            // 監視装置ＩＤ
                pstmt.setInt(8, sComSupportBasicEntryBO.getSisnkaiSoCd());          // 資産管理会社ＣＤ
            }
            //CWK2-0041PT3 修正終了

            // SQL実行
            rs = pstmt.executeQuery();

            // データを取得(レザルトセット)
            while (rs.next()) {
                SComSystemAlarmListBO row = new SComSystemAlarmListBO();

                row.setSysAlmRid(rs.getString("A_SYS_ALM_RID"));
                row.setAlmNm(rs.getString("A_ALM_NM"));
                row.setAlmKidoFlg(Integer.toString(rs.getInt("A_ALM_KIDO_FLG")));
                row.setSincyokuSCd(Integer.toString(rs.getInt("A_SINCYOKU_S_CD")));
                row.setStEdSFlg(Integer.toString(rs.getInt("A_ST_ED_S_FLG")));
                if (rs.getString("A_SINCYOKU_E_CD") == null) {
                    // 進捗状況区分（解除）がNullの場合 INTの論理NULL値を設定
                    row.setSincyokuECd(String.valueOf(NullValueConstants.INT_NULL));
                } else {
                    row.setSincyokuECd(rs.getString("A_SINCYOKU_E_CD"));
                }
                if (rs.getString("A_ST_ED_E_FLG") == null) {
                    // 開始・完了フラグ（解除）がNullの場合 INTの論理NULL値を設定
                    row.setStEdEFlg(String.valueOf(NullValueConstants.INT_NULL));
                } else {
                    row.setStEdEFlg(rs.getString("A_ST_ED_E_FLG"));
                }
                row.setTuchiIntval(rs.getString("A_TUCHI_INTVAL"));
                row.setOrikaeFlg(Integer.toString(rs.getInt("A_ORIKAE_FLG")));
                row.setTermTuchi(Integer.toString(rs.getInt("A_TERM_TUCHI")));
                row.setTuchiNm(rs.getString("A_TUCHI_NM"));
                row.setSitenCd(rs.getString("A_SITEN_CD")); // NUMBER型　ブロック支店ＣＤ
                row.setEigyoCd(rs.getString("A_EIGYO_CD")); // NUMBER型　県域支店ＣＤ
                row.setScCd(rs.getString("A_SC_CD"));       // NUMBER型　サービスセンタＣＤ
                row.setBillId(rs.getString("A_BILL_ID"));
                row.setSotiId(rs.getString("A_SOTI_ID"));
                row.setSotignCd(rs.getString("A_SOTIGN_CD"));   // NUMBER型　装置群ＣＤ
                row.setSotisbtCd(rs.getString("A_SOTISBT_CD")); // NUMBER型　装置種別群ＣＤ
                row.setSisnkaiCd(rs.getString("A_SISNKAI_CD")); // NUMBER型　資産管理会社ＣＤ

                lst.add(row);
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    log.writeWarningLog(e, FUNCTION_NAME, RELEASE_ERROR);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    log.writeWarningLog(e, FUNCTION_NAME, RELEASE_ERROR);
                }
            }
        }
        return lst;
    }
}

/*
 * $Log: SComSystemAlarmManageSupportListDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
