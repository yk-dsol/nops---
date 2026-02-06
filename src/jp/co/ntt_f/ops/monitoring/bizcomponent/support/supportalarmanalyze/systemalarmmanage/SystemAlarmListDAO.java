package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.systemalarmmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComSystemAlarmListBO;
import jp.co.ntt_f.ops.common.constants.AlmKidoFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.MukoFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.SupportAlarmAnalyzeLogUtil;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] システムアラーム設定DAOです。</p>
 * <p>[詳 細] システムアラーム設定判定処理する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/4/17 CWK2-0052 SI4 バグ対応。
 *            2006/06/14 CWK2-0160SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福
 * @author 2006/04/18 山中 泉 CWK2-0052 SI4 バグ修正
 * @author 2006/06/14 藤本 勇人 CWK2-0160SP 対応
 */
public class SystemAlarmListDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmListDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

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
    // CWK2-0160SP 修正開始
    //private static final String RELEASE_ERROR = "LZ00102";
    private static final String RELEASE_ERROR = "LZ00110";
    // CWK2-0160SP 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SystemAlarmListDAO");

    /**
     * 対応基本ＩＤ取得用の SQL 文です。
     */
    private static final String SELECT_SQL11 =    // 監視設備が存在する場合
        "SELECT " + HINT
        + " A_TAIOU_ID"
        + " FROM E_TAIOU"
        + " WHERE"
        + " A_SOTI_ID = ? AND"
        + " A_TAIOU_JYOUTAI != ? AND"
        + " TO_CHAR(A_HATU_DT, 'YYYYMMDD') = TO_CHAR(?, 'YYYYMMDD')";

    /**
     * 対応基本ＩＤ取得用の SQL 文です。
     */
    private static final String SELECT_SQL22 =    // 監視設備が存在しない場合
        "SELECT " + HINT
        + " A_TAIOU_ID"
        + " FROM E_TAIOU"
        + " WHERE"
        + " A_BILL_ID = ? AND"
        + " A_TAIOU_JYOUTAI != ? AND"
        + " TO_CHAR(A_HATU_DT, 'YYYYMMDD') = TO_CHAR(?, 'YYYYMMDD')";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT " + HINT
            + " A_SYS_ALM_RID,"
            + " A_ALM_NM,"
            + " A_ALM_KIDO_FLG,"
            + " A_SINCYOKU_S_CD,"
            + " A_ST_ED_S_FLG ,"
            + " A_SINCYOKU_E_CD,"
            + " A_ST_ED_E_FLG,"
            + " A_TUCHI_INTVAL,"
            + " A_ORIKAE_FLG,"
            + " A_TERM_TUCHI,"
            + " A_TUCHI_NM,"
            + " A_SITEN_CD,"
            + " A_EIGYO_CD,"
            + " A_SC_CD,"
            + " A_BILL_ID,"
            + " A_SOTI_ID,"
            + " A_SOTIGN_CD,"
            + " A_SOTISBT_CD,"
            + " A_SISNKAI_CD,"
            + " A_KEIHOU_CD,"
            + " A_KEIHOUSBT_CD,"
            + " A_KEIHO_SIBT_CD,"
            + " A_KEIHO_SIST_CD,"
            + " A_MUKO_FLG,"
            + " A_YUKO_FROM_MDT,"
            + " A_YUKO_END_MDT"
        + " FROM E_SYSALM"
        + " WHERE A_MUKO_FLG != ? AND"                          // "無効化フラグ" != １のもの　MukoFlgConstants
        // CWK2-0052 SI4 修正開始
//        + " (((A_ALM_KIDO_FLG = ? OR A_ALM_KIDO_FLG = ?) AND"   // AlmKidoFlgConstants
//            + " A_KEIHOUSBT_CD = ? AND"                         // 配信警報情報編集用電文パラメータ中の警報種別ＣＤ
//            + " A_KEIHOU_CD = ?) OR"                            // 配信警報情報編集用電文パラメータ中の警報内容ＣＤ
//        + " (A_ALM_KIDO_FLG = ? AND"
//            + " A_KEIHOUSBT_CD = ? AND"                         // 配信警報情報編集用電文パラメータ中の警報種別ＣＤ
//            + " A_KEIHOU_CD = ? AND"                            // 配信警報情報編集用電文パラメータ中の計測内容ＣＤ
//            + " A_KEIHO_SIST_CD = ?) OR"                        // 配信警報情報編集用電文パラメータ中の警報識別詳細ＣＤ
        + " ((A_ALM_KIDO_FLG = ? AND"                           // アラーム起動設定フラグが「警報」
            + " A_KEIHOUSBT_CD = ? AND"                         // 配信警報情報編集用電文パラメータ中の警報種別ＣＤ
            + " A_KEIHOU_CD = ? AND "                           // 配信警報情報編集用電文パラメータ中の警報内容ＣＤ
            + KeihoSibtCdConstants.CHANGE_GROUND + " = ?) OR"      // 配信警報情報編集用電文パラメータ中の警報識別ＣＤ
        + " (A_ALM_KIDO_FLG = ? AND"                            // アラーム起動設定フラグが「計測しきい値」
            + " A_KEIHOUSBT_CD = ? AND"                         // 配信警報情報編集用電文パラメータ中の警報種別ＣＤ
            + " A_KEIHOU_CD = ? AND"                            // 配信警報情報編集用電文パラメータ中の計測内容ＣＤ
            + " A_KEIHO_SIST_CD = ? AND "                       // 配信警報情報編集用電文パラメータ中の警報識別詳細ＣＤ
            + KeihoSibtCdConstants.MEAS_THRESHOLD + " = ?) OR"  // 配信警報情報編集用電文パラメータ中の警報識別ＣＤ
        + " (A_ALM_KIDO_FLG = ? AND"                            // アラーム起動設定フラグが「マクロ」
            + " A_KEIHOUSBT_CD = ? AND"                         // 配信警報情報編集用電文パラメータ中の警報種別ＣＤ
            + " A_KEIHOU_CD = ? AND "                           // 配信警報情報編集用電文パラメータ中の警報内容ＣＤ
            + KeihoSibtCdConstants.MACRO + " = ?) OR"           // 配信警報情報編集用電文パラメータ中の警報識別ＣＤ
        // CWK2-0052 SI4 修正終了
        + " (A_ALM_KIDO_FLG = ? AND"
            + " A_KEIHOUSBT_CD = ? AND"                         // 配信警報情報編集用電文パラメータ中の警報種別ＣＤ
            + " A_KEIHOU_CD = ?)) AND"                          // 配信警報情報編集用電文パラメータ中の警報内容ＣＤ
        + " (A_YUKO_FROM_MDT IS NULL OR"
            + " TO_DATE(A_YUKO_FROM_MDT, 'YYYY/MM/DD') <= TO_DATE(SYSDATE, 'YYYY/MM/DD')) AND"
        + " (A_YUKO_END_MDT IS NULL OR"
            + " TO_DATE(A_YUKO_END_MDT, 'YYYY/MM/DD') >= TO_DATE(SYSDATE, 'YYYY/MM/DD')) AND"
        + " (A_SITEN_CD = ? OR A_SITEN_CD IS NULL) AND"
        + " (A_EIGYO_CD = ? OR A_EIGYO_CD IS NULL) AND"
        + " (A_SC_CD = ? OR A_SC_CD IS NULL) AND"
        + " (A_BILL_ID = ? OR A_BILL_ID IS NULL) AND"
        + " (A_SISNKAI_CD = ? OR A_SISNKAI_CD IS NULL) AND"
        + " (A_SOTIGN_CD = ? OR A_SOTIGN_CD IS NULL) AND"
        // CWK2-0052 SI4 修正開始
//        + " (A_SOTISBT_CD = ? OR A_SOTISBT_CD IS NULL)";
        + " (A_SOTISBT_CD = ? OR A_SOTISBT_CD IS NULL) AND"
        + " (A_SOTI_ID = ? OR A_SOTI_ID IS NULL)";
        // CWK2-0052 SI4 修正終了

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
        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();

        SComSystemAlarmListBO systemBo = (SComSystemAlarmListBO)bo;
        try {
            pstmt = conn.prepareStatement(SELECT_SQL);
            int bindCnt = 0;
            // SQLのパラメータ
            pstmt.setInt(++bindCnt, MukoFlgConstants.FLG_MUKO);
            // CWK2-0052 SI4 修正開始
            // アラーム起動設定フラグが“１“（警報）
            pstmt.setInt(++bindCnt, AlmKidoFlgConstants.FLG_KEHO);
//            pstmt.setInt(++bindCnt, AlmKidoFlgConstants.FLG_MAKRO);
            // CWK2-0052 SI4 修正終了
            if (isNumeric(systemBo.getKeihousbtCd())) {
                pstmt.setInt(++bindCnt, Integer.parseInt(systemBo.getKeihousbtCd()));
            } else {
                pstmt.setInt(++bindCnt, NullValueConstants.INT_NULL);
            }
            if (isNumeric(systemBo.getKeihouCd())) {
                pstmt.setInt(++bindCnt, Integer.parseInt(systemBo.getKeihouCd()));
            } else {
                pstmt.setInt(++bindCnt, NullValueConstants.INT_NULL);
            }
            // CWK2-0052 SI4 追加開始
            // 警報識別ＣＤ
            if (isNumeric(systemBo.getKeihoSibtCd())) {
                pstmt.setInt(++bindCnt, Integer.parseInt(systemBo.getKeihoSibtCd()));
            } else {
                pstmt.setInt(++bindCnt, NullValueConstants.INT_NULL);
            }
            // CWK2-0052 SI4 追加終了
            pstmt.setInt(++bindCnt, AlmKidoFlgConstants.FLG_KEISOKU);
            if (isNumeric(systemBo.getKeihousbtCd())) {
                pstmt.setInt(++bindCnt, Integer.parseInt(systemBo.getKeihousbtCd()));
            } else {
                pstmt.setInt(++bindCnt, NullValueConstants.INT_NULL);
            }
            if (isNumeric(systemBo.getKeisokuCd())) {
                pstmt.setInt(++bindCnt, Integer.parseInt(systemBo.getKeisokuCd()));
            } else {
                pstmt.setInt(++bindCnt, NullValueConstants.INT_NULL);
            }
            if (isNumeric(systemBo.getKeihoSistCd())) {
                pstmt.setInt(++bindCnt, Integer.parseInt(systemBo.getKeihoSistCd()));
            } else {
                pstmt.setInt(++bindCnt, NullValueConstants.INT_NULL);
            }
            // CWK2-0052 SI4 追加開始
            // 警報識別ＣＤ
            if (isNumeric(systemBo.getKeihoSibtCd())) {
                pstmt.setInt(++bindCnt, Integer.parseInt(systemBo.getKeihoSibtCd()));
            } else {
                pstmt.setInt(++bindCnt, NullValueConstants.INT_NULL);
            }
            // CWK2-0052 SI4 追加終了

            // CWK2-0052 SI4 追加開始
            // アラーム起動設定フラグが“３“（マクロ）
            pstmt.setInt(++bindCnt, AlmKidoFlgConstants.FLG_MAKRO);
            if (isNumeric(systemBo.getKeihousbtCd())) {
                pstmt.setInt(++bindCnt, Integer.parseInt(systemBo.getKeihousbtCd()));
            } else {
                pstmt.setInt(++bindCnt, NullValueConstants.INT_NULL);
            }
            if (isNumeric(systemBo.getKeihouCd())) {
                pstmt.setInt(++bindCnt, Integer.parseInt(systemBo.getKeihouCd()));
            } else {
                pstmt.setInt(++bindCnt, NullValueConstants.INT_NULL);
            }
            // 警報識別ＣＤ
            if (isNumeric(systemBo.getKeihoSibtCd())) {
                pstmt.setInt(++bindCnt, Integer.parseInt(systemBo.getKeihoSibtCd()));
            } else {
                pstmt.setInt(++bindCnt, NullValueConstants.INT_NULL);
            }
            // CWK2-0052 SI4 追加終了

            pstmt.setInt(++bindCnt, AlmKidoFlgConstants.FLG_TAIYO);
            if (isNumeric(systemBo.getKeihousbtCd())) {
                pstmt.setInt(++bindCnt, Integer.parseInt(systemBo.getKeihousbtCd()));
            } else {
                pstmt.setInt(++bindCnt, NullValueConstants.INT_NULL);
            }
            if (isNumeric(systemBo.getKeihouCd())) {
                pstmt.setInt(++bindCnt, Integer.parseInt(systemBo.getKeihouCd()));
            } else {
                pstmt.setInt(++bindCnt, NullValueConstants.INT_NULL);
            }
            if (isNumeric(systemBo.getSitenCd())) {
                pstmt.setInt(++bindCnt, Integer.parseInt(systemBo.getSitenCd()));
            } else {
                pstmt.setInt(++bindCnt, NullValueConstants.INT_NULL);
            }
            if (isNumeric(systemBo.getEigyoCd())) {
                pstmt.setInt(++bindCnt, Integer.parseInt(systemBo.getEigyoCd()));
            } else {
                pstmt.setInt(++bindCnt, NullValueConstants.INT_NULL);
            }
            if (isNumeric(systemBo.getScCd())) {
                pstmt.setInt(++bindCnt, Integer.parseInt(systemBo.getScCd()));
            } else {
                pstmt.setInt(++bindCnt, NullValueConstants.INT_NULL);
            }
            pstmt.setString(++bindCnt, systemBo.getBillId());
            if (isNumeric(systemBo.getSisnkaiCd())) {
                pstmt.setInt(++bindCnt, Integer.parseInt(systemBo.getSisnkaiCd()));
            } else {
                pstmt.setInt(++bindCnt, NullValueConstants.INT_NULL);
            }
            if (isNumeric(systemBo.getSotignCd())) {
                pstmt.setInt(++bindCnt, Integer.parseInt(systemBo.getSotignCd()));
            } else {
                pstmt.setInt(++bindCnt, NullValueConstants.INT_NULL);
            }
            if (isNumeric(systemBo.getSotisbtCd())) {
                pstmt.setInt(++bindCnt, Integer.parseInt(systemBo.getSotisbtCd()));
            } else {
                pstmt.setInt(++bindCnt, NullValueConstants.INT_NULL);
            }
            // CWK2-0052 SI4 追加開始
            pstmt.setString(++bindCnt, systemBo.getSotiId());
            // CWK2-0052 SI4 追加終了

            rs = pstmt.executeQuery();
            // データを取得
            while (rs.next()) {
                SComSystemAlarmListBO row = new SComSystemAlarmListBO();

                row.setSysAlmRid(rs.getString("A_SYS_ALM_RID"));
                row.setAlmNm(rs.getString("A_ALM_NM"));
                row.setAlmKidoFlg(Integer.toString(rs.getInt("A_ALM_KIDO_FLG")));

                String sincyokuSCD = rs.getString("A_SINCYOKU_S_CD"); // 進捗状況区分ＣＤ（起動）
                if (sincyokuSCD != null) {
                    row.setSincyokuSCd(rs.getString("A_SINCYOKU_S_CD")); // そのまま設定
                } else {
                    row.setSincyokuSCd(Integer.toString(NullValueConstants.INT_NULL)); // 論理ＮＵＬＬ
                }

                String stEdSFlg = rs.getString("A_ST_ED_S_FLG"); // 開始・完了フラグ（起動）
                if (stEdSFlg != null) {
                    row.setStEdSFlg(rs.getString("A_ST_ED_S_FLG")); // そのまま設定
                } else {
                    row.setStEdSFlg(Integer.toString(NullValueConstants.INT_NULL)); // 論理ＮＵＬＬ
                }

                // CWK2-0160SP 修正開始
                if (rs.getObject("A_SINCYOKU_E_CD") == null) {
                    row.setSincyokuECd(Integer.toString(NullValueConstants.INT_NULL));
                } else {
                    row.setSincyokuECd(Integer.toString(rs.getInt("A_SINCYOKU_E_CD")));
                }

                if (rs.getObject("A_ST_ED_E_FLG") == null) {
                    row.setStEdEFlg(Integer.toString(NullValueConstants.INT_NULL));
                } else {
                    row.setStEdEFlg(Integer.toString(rs.getInt("A_ST_ED_E_FLG")));
                }
                // CWK2-0160SP 修正終了
                row.setTuchiIntval(rs.getString("A_TUCHI_INTVAL"));
                row.setOrikaeFlg(Integer.toString(rs.getInt("A_ORIKAE_FLG")));
                row.setTermTuchi(Integer.toString(rs.getInt("A_TERM_TUCHI")));
                row.setTuchiNm(rs.getString("A_TUCHI_NM"));
                row.setEigyoCd(Integer.toString(rs.getInt("A_EIGYO_CD")));
                row.setScCd(Integer.toString(rs.getInt("A_SC_CD")));
                row.setBillId(rs.getString("A_BILL_ID"));
                row.setSotiId(rs.getString("A_SOTI_ID"));
                row.setSotignCd(Integer.toString(rs.getInt("A_SOTIGN_CD")));
                row.setSotisbtCd(Integer.toString(rs.getInt("A_SOTISBT_CD")));
                row.setSisnkaiCd(Integer.toString(rs.getInt("A_SISNKAI_CD")));
                row.setKeihouCd(Integer.toString(rs.getInt("A_KEIHOU_CD")));
                row.setKeihousbtCd(Integer.toString(rs.getInt("A_KEIHOUSBT_CD")));
                row.setKeihoSibtCd(Integer.toString(rs.getInt("A_KEIHO_SIBT_CD")));
                row.setKeihoSistCd(Integer.toString(rs.getInt("A_KEIHO_SIST_CD")));
                row.setMukoFlg(Integer.toString(rs.getInt("A_MUKO_FLG")));
                row.setYukoFromMdt(rs.getTime("A_YUKO_FROM_MDT"));
                row.setYukoEndMdt(rs.getTime("A_YUKO_END_MDT"));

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

    /**
     * <p>[概 要] 指定文字列が数値型判定。</p>
     * <p>[詳 細] 指定文字列が数値型に変換可能かを判定する。</p>
     * <p>[備 考] true:変更可
     *            false:変更不可</p>
     * @return 判定結果
     * @param strValue 指定文字列
     */
    private static boolean isNumeric(String strValue) {

        if (strValue == null ||  strValue.equals("")) {
            return false;
        }
        Pattern pattern = Pattern.compile("\\d+");
        Matcher matcher = pattern.matcher(strValue);
        return matcher.matches();
    }

}

/*
 * $Log: SystemAlarmListDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
