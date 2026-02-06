package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze;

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
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
//CWK2-0018SP 削除
//import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応基本の存在チェックを行います。</p>
 * <p>[詳 細] 対応基本テーブルを検索して、対応基本レコードの存在チェックを行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2005/11/29 CWK2-0212PT 対応。
 *            2005/11/30 CWK2-0235PT 対応。
 *            2006/05/09 CWK2-0018SP 対応。
 *            2006/05/25 CWK2-0012PT2 対応。
 *            2006/12/27 v2_2-23 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 内海 淳 初版
 * @author 2006/05/09 内海 淳 CWK2-0018SP 対応
 * @author 2006/05/25 藤本 勇人 CWK2-0012PT2 対応
 * @author 2006/12/27 寺下 真理子 v2_2-23 対応
 */
public class SupportBasicSearchDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportBasicSearchDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SupportBasicSearchDAO.class);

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
                    DBUtil.createSelHint("INDEX(E_TAIOU E_TAIOU_N5)", "SupportBasicSearchDAO");

    /**
     * 対応IDのインデックスを使用したヒント句です。
     */
    private static final String HINT_E_TAIOU2 =
                    DBUtil.createSelHint("INDEX(E_TAIOU E_TAIOU_N2)", "SupportBasicSearchDAO");

    /**
     * 検索用の SQL 文です。
     * 監視装置IDがパラメータにある場合のパターン
     */
    private static final String SELECT_SQL_SOTI =
        "SELECT " + HINT_E_TAIOU2 + " A_TAIOU_ID "
        + "FROM E_TAIOU "
        //v2_2-23 修正開始
        //+ "WHERE A_HATU_DT >= TO_DATE(TO_CHAR(?, 'YYYYMMDD'), 'YYYYMMDD') "
        //+ "AND A_HATU_DT < TO_DATE(TO_CHAR(?, 'YYYYMMDD'), 'YYYYMMDD') + 1 "
        //+ "AND A_SOTI_ID = ? "
        + "WHERE A_SOTI_ID = ? "
        //v2_2-23 修正終了
        + "AND A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + "," + TaiouJyoutaiCdConstants.EXECUTING + ") "
        + "AND (A_KEIHOUSBT_CD <> " + KeihouSbtCdConstants.POWER_FAILURE + " OR A_KEIHOUSBT_CD IS NULL) "
        + "AND A_TAIOU_YUSEN_CD IN(" + TaiouYusenCdConstants.GENERAL + "," + TaiouYusenCdConstants.IMPORTANT + ") "
        + "AND A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + "," + JohoKbnCdConstants.EXBIZ_MONITOR_ON + ") ";

    /**
     * 検索用の SQL 文です。
     * 監視装置IDがパラメータにない場合のパターン
     */
    private static final String SELECT_SQL_BILL =
        "SELECT " + HINT_E_TAIOU1 + " A_TAIOU_ID "
        + "FROM E_TAIOU "
        //v2_2-23 修正開始
        //+ "WHERE A_HATU_DT >= TO_DATE(TO_CHAR(?, 'YYYYMMDD'), 'YYYYMMDD') "
        //+ "AND A_HATU_DT < TO_DATE(TO_CHAR(?, 'YYYYMMDD'), 'YYYYMMDD') + 1 "
        //+ "AND A_BILL_ID = ? "
        + "WHERE A_BILL_ID = ? "
        //v2_2-23 修正終了
        + "AND A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + "," + TaiouJyoutaiCdConstants.EXECUTING + ") "
        + "AND A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.POWER_FAILURE + " "
        + "AND A_TAIOU_YUSEN_CD IN(" + TaiouYusenCdConstants.GENERAL + "," + TaiouYusenCdConstants.IMPORTANT + ") "
        + "AND A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + "," + JohoKbnCdConstants.EXBIZ_MONITOR_ON + ") ";

    //CWK2-0018SP 追加開始
    /**
     * 検索用の SQL 文です。
     * 監視装置IDがパラメータにない場合のパターン
     */
    private static final String SELECT_SQL_HOZEN =
        "SELECT " + HINT_E_TAIOU2 + " "
        + "A_TAIOU_ID, A_TAIOU_NO, A_KEIHO_ID, A_SOTI_ID, A_BILL_ID, A_KEIHOUSBT_CD, "
        + "A_KEIHOU_CD, A_KEIHO_SIBT_CD, A_KEIHO_SIST_CD "
        + "FROM E_TAIOU "
        //v2_2-23 修正開始
        //+ "WHERE A_HATU_DT >= TO_DATE(TO_CHAR(?, 'YYYYMMDD'), 'YYYYMMDD') "
        //+ "AND A_HATU_DT < TO_DATE(TO_CHAR(?, 'YYYYMMDD'), 'YYYYMMDD') + 1 "
        //+ "AND A_SOTI_ID = ? "
        + "WHERE A_SOTI_ID = ? "
        //v2_2-23 修正終了
        + "AND A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + "," + TaiouJyoutaiCdConstants.EXECUTING + ") "
        + "AND A_TAIOU_YUSEN_CD = " + TaiouYusenCdConstants.PRESERVATION + " "
        + "AND A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + "," + JohoKbnCdConstants.EXBIZ_MONITOR_ON + ") ";
    //CWK2-0018SP 追加終了

    //CWK2-0018SP 追加開始
    /**
     * 検索用の SQL 文です。
     * 直近の監視装置IDがパラメータにある場合のパターン
     */
    private static final String SELECT_SQL_SOTI_ZEN =
        "SELECT " + HINT_E_TAIOU2 + " A_TAIOU_ID "
        + "FROM E_TAIOU "
        //CWK2-0012PT2 修正開始
        //+ "WHERE A_HATU_DT >= TO_DATE(TO_CHAR(? - 1, 'YYYYMMDD'), 'YYYYMMDD') "
        //+ "AND A_HATU_DT < TO_DATE(TO_CHAR(? - 1, 'YYYYMMDD'), 'YYYYMMDD') + 1 "
        + "WHERE A_HATU_DT = "
        + "("
        + "SELECT MAX(A_HATU_DT) FROM E_TAIOU "
        + "WHERE A_HATU_DT < TO_DATE(TO_CHAR(?, 'YYYYMMDD'), 'YYYYMMDD') "
        + "AND A_SOTI_ID = ? "
        + "AND A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + "," + TaiouJyoutaiCdConstants.EXECUTING + ") "
        + "AND (A_KEIHOUSBT_CD <> " + KeihouSbtCdConstants.POWER_FAILURE + " OR A_KEIHOUSBT_CD IS NULL) "
        + "AND A_TAIOU_YUSEN_CD IN(" + TaiouYusenCdConstants.GENERAL + "," + TaiouYusenCdConstants.IMPORTANT + ") "
        + "AND A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + "," + JohoKbnCdConstants.EXBIZ_MONITOR_ON + ") "
        + ") "
        //CWK2-0012PT2 修正終了
        + "AND A_SOTI_ID = ? "
        + "AND A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + "," + TaiouJyoutaiCdConstants.EXECUTING + ") "
        + "AND (A_KEIHOUSBT_CD <> " + KeihouSbtCdConstants.POWER_FAILURE + " OR A_KEIHOUSBT_CD IS NULL) "
        + "AND A_TAIOU_YUSEN_CD IN(" + TaiouYusenCdConstants.GENERAL + "," + TaiouYusenCdConstants.IMPORTANT + ") "
        + "AND A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + "," + JohoKbnCdConstants.EXBIZ_MONITOR_ON + ") ";
    //CWK2-0018SP 追加開始

    //CWK2-0018SP 追加終了
    /**
     * 検索用の SQL 文です。
     * 直近の監視装置IDがパラメータにない場合のパターン
     */
    private static final String SELECT_SQL_BILL_ZEN =
        "SELECT " + HINT_E_TAIOU1 + " A_TAIOU_ID "
        + "FROM E_TAIOU "
        //CWK2-0012PT2 修正開始
        //+ "WHERE A_HATU_DT >= TO_DATE(TO_CHAR(? - 1, 'YYYYMMDD'), 'YYYYMMDD') "
        //+ "AND A_HATU_DT < TO_DATE(TO_CHAR(? - 1, 'YYYYMMDD'), 'YYYYMMDD') + 1 "
        + "WHERE A_HATU_DT = "
        + "("
        + "SELECT MAX(A_HATU_DT) FROM E_TAIOU "
        + "WHERE A_HATU_DT < TO_DATE(TO_CHAR(?, 'YYYYMMDD'), 'YYYYMMDD') "
        + "AND A_BILL_ID = ? "
        + "AND A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + "," + TaiouJyoutaiCdConstants.EXECUTING + ") "
        + "AND A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.POWER_FAILURE + " "
        + "AND A_TAIOU_YUSEN_CD IN(" + TaiouYusenCdConstants.GENERAL + "," + TaiouYusenCdConstants.IMPORTANT + ") "
        + "AND A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + "," + JohoKbnCdConstants.EXBIZ_MONITOR_ON + ") "
        + ") "
        //CWK2-0012PT2 修正終了
        + "AND A_BILL_ID = ? "
        + "AND A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + "," + TaiouJyoutaiCdConstants.EXECUTING + ") "
        + "AND A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.POWER_FAILURE + " "
        + "AND A_TAIOU_YUSEN_CD IN(" + TaiouYusenCdConstants.GENERAL + "," + TaiouYusenCdConstants.IMPORTANT + ") "
        + "AND A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + "," + JohoKbnCdConstants.EXBIZ_MONITOR_ON + ") ";
    //CWK2-0018SP 追加終了

    //CWK2-0018SP 追加開始
    /**
     * 検索用の SQL 文です。
     * 直近の保全パターン
     */
    private static final String SELECT_SQL_HOZEN_ZEN =
        "SELECT " + HINT_E_TAIOU2 + " "
        + "A_TAIOU_ID, A_TAIOU_NO, A_KEIHO_ID, A_SOTI_ID, A_BILL_ID, A_KEIHOUSBT_CD, "
        + "A_KEIHOU_CD, A_KEIHO_SIBT_CD, A_KEIHO_SIST_CD "
        + "FROM E_TAIOU "
        //CWK2-0012PT2 修正開始
        //+ "WHERE A_HATU_DT >= TO_DATE(TO_CHAR(? - 1, 'YYYYMMDD'), 'YYYYMMDD') "
        //+ "AND A_HATU_DT < TO_DATE(TO_CHAR(? - 1, 'YYYYMMDD'), 'YYYYMMDD') + 1 "
        + "WHERE A_HATU_DT = "
        + "("
        + "SELECT MAX(A_HATU_DT) FROM E_TAIOU "
        + "WHERE A_HATU_DT < TO_DATE(TO_CHAR(?, 'YYYYMMDD'), 'YYYYMMDD') "
        + "AND A_SOTI_ID = ? "
        + "AND A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + "," + TaiouJyoutaiCdConstants.EXECUTING + ") "
        + "AND A_TAIOU_YUSEN_CD = " + TaiouYusenCdConstants.PRESERVATION + " "
        + "AND A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + "," + JohoKbnCdConstants.EXBIZ_MONITOR_ON + ") "
        + ") "
        //CWK2-0012PT2 修正終了
        + "AND A_SOTI_ID = ? "
        + "AND A_TAIOU_JYOUTAI IN(" + TaiouJyoutaiCdConstants.YET + "," + TaiouJyoutaiCdConstants.EXECUTING + ") "
        + "AND A_TAIOU_YUSEN_CD = " + TaiouYusenCdConstants.PRESERVATION + " "
        + "AND A_JOHOKBN_CD IN(" + JohoKbnCdConstants.BL_MONITOR_ON + "," + JohoKbnCdConstants.EXBIZ_MONITOR_ON + ") ";
    //CWK2-0018SP 追加終了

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
        //CWK2-0018SP 修正
        //SComSupportBasicEntryBO req = (SComSupportBasicEntryBO)bo;
        EditInfoAlarmBO req = (EditInfoAlarmBO)bo;
        try {
            // ＳＱＬ文を条件毎に取得する
            //CWK2-0018SP 修正開始
            //if (req.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
            //    // 警報種別ＣＤが停電の場合
            //    pstmt = conn.prepareStatement(SELECT_SQL_BILL);
            //    pstmt.setTimestamp(1, req.getHatuDt()); // 発生日時
            //    pstmt.setTimestamp(2, req.getHatuDt()); // 発生日時
            //    pstmt.setString(3, req.getBillId());    // ビルＩＤ
            //} else {
            //    // 警報種別ＣＤが停電以外の場合
            //    pstmt = conn.prepareStatement(SELECT_SQL_SOTI);
            //    pstmt.setTimestamp(1, req.getHatuDt()); // 発生日時
            //    pstmt.setTimestamp(2, req.getHatuDt()); // 発生日時
            //    pstmt.setString(3, req.getSotiId());    // 装置ＩＤ
            //}
            
            //v2_2-23 修正開始
            //if (req.getTaiouYusenCd() == TaiouYusenCdConstants.PRESERVATION) {
            //    // 対応優先ＣＤが保全の場合
            //    pstmt = conn.prepareStatement(SELECT_SQL_HOZEN);
            //    pstmt.setTimestamp(1, req.getTime());   // 発生日時
            //    pstmt.setTimestamp(2, req.getTime());   // 発生日時
            //    pstmt.setString(3, req.getSotiId());    // 装置ＩＤ
            //} else if (req.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
            //    // 警報種別ＣＤが停電の場合
            //    pstmt = conn.prepareStatement(SELECT_SQL_BILL);
            //    pstmt.setTimestamp(1, req.getTime());   // 発生日時
            //    pstmt.setTimestamp(2, req.getTime());   // 発生日時
            //    pstmt.setString(3, req.getBillId());    // ビルＩＤ
            //} else {
            //    // 警報種別ＣＤが停電以外の場合
            //    pstmt = conn.prepareStatement(SELECT_SQL_SOTI);
            //    pstmt.setTimestamp(1, req.getTime());   // 発生日時
            //    pstmt.setTimestamp(2, req.getTime());   // 発生日時
            //    pstmt.setString(3, req.getSotiId());    // 装置ＩＤ
            //}
            if (req.getTaiouYusenCd() == TaiouYusenCdConstants.PRESERVATION) {
                // 対応優先ＣＤが保全の場合
                pstmt = conn.prepareStatement(SELECT_SQL_HOZEN);
                pstmt.setString(1, req.getSotiId());    // 装置ＩＤ
            } else if (req.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
                // 警報種別ＣＤが停電の場合
                pstmt = conn.prepareStatement(SELECT_SQL_BILL);
                pstmt.setString(1, req.getBillId());    // ビルＩＤ
            } else {
                // 警報種別ＣＤが停電以外の場合
                pstmt = conn.prepareStatement(SELECT_SQL_SOTI);
                pstmt.setString(1, req.getSotiId());    // 装置ＩＤ
            }
            //v2_2-23 修正終了
            
            //CWK2-0018SP 修正終了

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

    //CWK2-0018SP 追加開始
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
        //SComSupportBasicEntryBO req = (SComSupportBasicEntryBO)bo;
        EditInfoAlarmBO req = (EditInfoAlarmBO)bo;
        try {
            // ＳＱＬ文を条件毎に取得する
            // 対応優先ＣＤが保全以外の場合
            if (req.getTaiouYusenCd() == TaiouYusenCdConstants.PRESERVATION) {
                // 対応優先ＣＤが保全の場合
                pstmt = conn.prepareStatement(SELECT_SQL_HOZEN_ZEN);
                pstmt.setTimestamp(1, req.getTime()); // 発生日時
                //CWK2-0012PT2 修正開始
                //pstmt.setTimestamp(2, req.getTime()); // 発生日時
                pstmt.setString(2, req.getSotiId());    // 装置ＩＤ
                //CWK2-0012PT2 修正終了
                pstmt.setString(3, req.getSotiId());    // 装置ＩＤ
            } else if (req.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
                // 警報種別ＣＤが停電の場合
                pstmt = conn.prepareStatement(SELECT_SQL_BILL_ZEN);
                pstmt.setTimestamp(1, req.getTime()); // 発生日時
                //CWK2-0012PT2 修正開始
                //pstmt.setTimestamp(2, req.getTime()); // 発生日時
                pstmt.setString(2, req.getBillId());    // ビルＩＤ
                //CWK2-0012PT2 修正終了
                pstmt.setString(3, req.getBillId());    // ビルＩＤ
            } else {
                // 警報種別ＣＤが停電以外の場合
                pstmt = conn.prepareStatement(SELECT_SQL_SOTI_ZEN);
                pstmt.setTimestamp(1, req.getTime()); // 発生日時
                //CWK2-0012PT2 修正開始
                //pstmt.setTimestamp(2, req.getTime()); // 発生日時
                pstmt.setString(2, req.getSotiId());    // 装置ＩＤ
                //CWK2-0012PT2 修正終了
                pstmt.setString(3, req.getSotiId());    // 装置ＩＤ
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
    //CWK2-0018SP 追加終了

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
 * $Log: SupportBasicSearchDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
