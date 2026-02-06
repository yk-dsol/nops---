package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.gensttnlist.gensttnlist;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GykknsFlgConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] フィルタリング情報取得永続化パターン1クラスです。</p>
 * <p>[詳 細] フィルタリング情報の取得に利用します。
 *            基本監視エリア、かつ通常モード、かつ統制または監視端末の場合に呼び出されます。
 *            仕様書上のSQLパターン1の場合です。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/11 CWK2-0122 PT 対応。
 *            2006/3/6   CWK2-0225 PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/3/6 橋本 浩一 CWK2-0225 PT バグ修正
 */
public class FilteringInfoBasicNrmlMonitorGetDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FilteringInfoBasicNrmlMonitorGetDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "フィルタリング情報取得パターン1処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
            "INDEX(SOT) INDEX(SC) INDEX(SK1) INDEX(SK2)", "FilteringInfoBasicNrmlMonitorGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        // CWK2-0225 PT 修正開始
        //   "SELECT "
        // + HINT
        // + " ST.A_SITEN_CD"         // ブロック支店CD
        // + ", ST.A_SITEN_NM"        // ブロック支店名称
        // + ", EG.A_EIGYO_CD"        // 県域支店CD
        // + ", EG.A_EIGYO_NM"        // 県域支店名称
        // + ", SC.A_SC_CD"           // サービスセンタCD
        // + ", SC.A_SC_NM"           // サービスセンタ名称
        // + ", RTRIM(KB.A_BILL_ID)"  // ビルID
        // + ", KB.A_BILL_NM"         // ビル名称
        // + ", KB.A_BILL_KNM"        // ビル読み仮名
        // + ", SK1.A_SISNKAI_CD"     // 資産管理会社CD
        // + ", SK1.A_SISNKAI_NM"     // 資産管理会社名称
        // + ", SK2.A_SISNKAI_CD"     // 資産管理会社CD
        // + ", SK2.A_SISNKAI_NM"     // 資産管理会社名称
        "SELECT DISTINCT "
        + "  ST_SITEN_CD, "
        + "  ST_SITEN_NM, "
        + "  EG_EIGYO_CD, "
        + "  EG_EIGYO_NM, "
        + "  SC_SC_CD, "
        + "  SC_SC_NM, "
        + "  KB_BILL_ID, "
        + "  KB_BILL_NM, "
        + "  KB_BILL_KNM, "
        + "  SK1_SISNKAI_CD, "
        + "  SK1_SISNKAI_NM, "
        + "  SK2_SISNKAI_CD, "
        + "  SK2_SISNKAI_NM"
        + " FROM ("
        + " SELECT "
        + HINT
        + "  ST.A_SITEN_CD AS ST_SITEN_CD"       // ブロック支店CD
        + ", ST.A_SITEN_NM AS ST_SITEN_NM"       // ブロック支店名称
        + ", EG.A_EIGYO_CD AS EG_EIGYO_CD"       // 県域支店CD
        + ", EG.A_EIGYO_NM AS EG_EIGYO_NM"       // 県域支店名称
        + ", SC.A_SC_CD AS SC_SC_CD"             // サービスセンタCD
        + ", SC.A_SC_NM AS SC_SC_NM"             // サービスセンタ名称
        + ", RTRIM(KB.A_BILL_ID) AS KB_BILL_ID"  // ビルID
        + ", KB.A_BILL_NM AS KB_BILL_NM"         // ビル名称
        + ", KB.A_BILL_KNM AS KB_BILL_KNM"       // ビル読み仮名
        + ", SK1.A_SISNKAI_CD AS SK1_SISNKAI_CD" // 資産管理会社CD
        + ", SK1.A_SISNKAI_NM AS SK1_SISNKAI_NM" // 資産管理会社名称
        + ", SK2.A_SISNKAI_CD AS SK2_SISNKAI_CD" // 資産管理会社CD
        + ", SK2.A_SISNKAI_NM AS SK2_SISNKAI_NM" // 資産管理会社名称
        // CWK2-0225 PT 修正終了
        + " FROM"
        + " E_SITEN ST"            // ブロック支店En
        + " LEFT JOIN"
        + " E_EIGYO EG"            // 県域支店En
        + " ON"
        + " ST.A_SITEN_CD = EG.A_SITEN_CD"
        + " AND"
        + " ST.A_GENYOU_FLG = EG.A_GENYOU_FLG"
        + " LEFT JOIN"
        + " E_SC SC"               // サービスセンタEn
        + " ON"
        + " EG.A_EIGYO_CD = SC.A_EIGYO_CD"
        + " AND"
        + " EG.A_GENYOU_FLG = SC.A_GENYOU_FLG"
        + " LEFT JOIN"
        + " E_KIKIBILL KB"   // ビルEn
        + " ON"
        + " SC.A_SC_CD = KB.A_SC_CD"
        + " AND"
        + " SC.A_GENYOU_FLG = KB.A_GENYOU_FLG"
        + " LEFT JOIN"
        + " E_SISNKAI SK1"    // 資産管理会社En
        + " ON"
        + " KB.A_SISNKAI_CD = SK1.A_SISNKAI_CD"
        + " AND"
        + " KB.A_GENYOU_FLG = SK1.A_GENYOU_FLG"
        + " LEFT JOIN"
        + " E_SOTI SOT"      // 監視装置En
        + " ON"
        + " KB.A_BILL_ID = SOT.A_BILL_ID"
        + " AND"
        + " KB.A_GENYOU_FLG = SOT.A_GENYOU_FLG"
        + " LEFT JOIN"
        + " E_SISNKAI SK2"   // 資産管理会社En
        + " ON"
        + " SOT.A_SISNKAI_CD = SK2.A_SISNKAI_CD"
        + " AND"
        + " SOT.A_GENYOU_FLG = SK2.A_GENYOU_FLG"
        + " WHERE"
        + " ST.A_OPSSBT_CD = ?"        // 東西OPC識別CD
        + " AND"
        + " SC.A_GYKKNS_FLG = " + GykknsFlgConstants.FLAG_OFF   // 業拡用監視フラグ
        + " AND"
        // CWK2-0225 PT 修正開始
        // + " ST.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;   // 現用フラグ
        + " ST.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON   // 現用フラグ
        + " )";
        // CWK2-0225 PT 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(FilteringInfoBasicNrmlMonitorGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FilteringInfoBasicNrmlMonitorGetDAO() {
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException SQL異常
     */
    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBasicNrmlMonitorGetDAO.select Start:");
        }

        // 引継ぎ検索条件
        FilteringInfoSrchBO srchBO = (FilteringInfoSrchBO) bo;
        int opcCd = srchBO.getOpsSbtCd(); // 東西OPC識別CD取得

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 結果格納(返信)用Collection
        List list = new ArrayList();

        try {
            if (MHH.isDebug()) {
                MHH.debug("KEY: " + opcCd);
            }

            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);

            // SQLのパラメータ設定
            pstmt.setInt(1, opcCd);

            // SQL発行
            rs = pstmt.executeQuery();

            if (MHH.isDebug()) {
                MHH.debug("executeQuery success:");
            }

            // 取得結果数分ループ
            FilteringInfoBO resultBO;   // 取得結果格納用BO
            while (rs.next()) {

                resultBO = new FilteringInfoBO();
                resultBO.setSitenCd(rs.getInt(1));
                resultBO.setSitenNm(rs.getString(2));
                resultBO.setEigyoCd(rs.getInt(3));
                resultBO.setEigyoNm(rs.getString(4));
                resultBO.setScCd(rs.getInt(5));
                resultBO.setScNm(rs.getString(6));
                resultBO.setBillId(rs.getString(7));
                resultBO.setBillNm(rs.getString(8));
                resultBO.setBillKnm(rs.getString(9));
                resultBO.setBillSisnkaiCd(rs.getInt(10));
                resultBO.setBillSisnkaiNm(rs.getString(11));
                resultBO.setEquipSisnkaiCd(rs.getInt(12));
                resultBO.setEquipSisnkaiNm(rs.getString(13));
                list.add(resultBO);
            }

            if (MHH.isDebug()) {
                MHH.debug("data count = " + list.size());
                MHH.debug("FilteringInfoBasicNrmlMonitorGetDAO.select End:");
            }

            return list;

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(srchBO.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(srchBO.getUserId(), e);
                }
            }
        }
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
 * $Log: FilteringInfoBasicNrmlMonitorGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
