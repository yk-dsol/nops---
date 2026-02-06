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
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] フィルタリング情報取得永続化パターン5クラスです。</p>
 * <p>[詳 細] フィルタリング情報の取得に利用します。
 *            個別監視エリア、かつ統制または監視端末、かつ通常モードの場合に呼び出されます。
 *            仕様書上のSQLパターン5の場合です。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/26 CWK2-0410 PT 対応。
 *            2006/3/6   CWK2-0225 PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/3/6 橋本 浩一 CWK2-0225 PT バグ修正
 */
public class FilteringInfoSeprtNrmlMonitorGetDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FilteringInfoSeprtNrmlMonitorGetDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "フィルタリング情報取得パターン5処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
            "LEADING(KK)"
            + " USE_NL(KK ST EG SC KB SK1 SOT SK2)"
            + " INDEX(KK E_KTERM_KOAREA_N1)"
            + " INDEX(ST E_SITEN_N1)"
            + " INDEX(EG E_EIGYO_N1)"
            + " INDEX(SC E_SC_N1)"
            + " INDEX(KB E_KIKIBILL_N1)"
            + " INDEX(SK1 E_SISNKAI_N1)"
            + " INDEX(SOT E_SOTI_N2)"
            + " INDEX(SK2 E_SISNKAI_N1)",
            "FilteringInfoSeprtNrmlMonitorGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    // CWK2-0225 PT 修正開始
    // private static final String SELECT_SQL = "SELECT "
    //     + HINT
    //     + " ST.A_SITEN_CD"
    //     + ", ST.A_SITEN_NM"
    //     + ", EG.A_EIGYO_CD"
    //     + ", EG.A_EIGYO_NM"
    //     + ", SC.A_SC_CD"
    //     + ", SC.A_SC_NM"
    //     + ", RTRIM(KB.A_BILL_ID)"
    //     + ", KB.A_BILL_NM"
    //     + ", KB.A_BILL_KNM"
    //     + ", SK1.A_SISNKAI_CD"
    //     + ", SK1.A_SISNKAI_NM"
    //     + ", SK2.A_SISNKAI_CD"
    //     + ", SK2.A_SISNKAI_NM"
    private static final String SELECT_SQL =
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
        + "  ST.A_SITEN_CD AS ST_SITEN_CD"
        + ", ST.A_SITEN_NM AS ST_SITEN_NM"
        + ", EG.A_EIGYO_CD AS EG_EIGYO_CD"
        + ", EG.A_EIGYO_NM AS EG_EIGYO_NM"
        + ", SC.A_SC_CD AS SC_SC_CD"
        + ", SC.A_SC_NM AS SC_SC_NM"
        + ", RTRIM(KB.A_BILL_ID) AS KB_BILL_ID"
        + ", KB.A_BILL_NM AS KB_BILL_NM"
        + ", KB.A_BILL_KNM AS KB_BILL_KNM"
        + ", SK1.A_SISNKAI_CD AS SK1_SISNKAI_CD"
        + ", SK1.A_SISNKAI_NM AS SK1_SISNKAI_NM"
        + ", SK2.A_SISNKAI_CD AS SK2_SISNKAI_CD"
        + ", SK2.A_SISNKAI_NM AS SK2_SISNKAI_NM"
        // CWK2-0225 PT 修正終了
        + " FROM"
        + " E_KTERM_KOAREA KK"
        + " LEFT JOIN"
        + " E_SITEN ST"
        + " ON"
        + " KK.A_SITEN_CD = ST.A_SITEN_CD"
        + " LEFT JOIN"
        + " E_EIGYO EG"
        + " ON"
        + " KK.A_EIGYO_CD = EG.A_EIGYO_CD"
        + " AND"
        + " ST.A_GENYOU_FLG = EG.A_GENYOU_FLG"
        + " LEFT JOIN"
        + " E_SC SC"
        + " ON"
        + " KK.A_SC_CD = SC.A_SC_CD"
        + " AND"
        + " ST.A_GENYOU_FLG = SC.A_GENYOU_FLG"
        + " LEFT JOIN"
        + " E_KIKIBILL KB"
        + " ON"
        + " KK.A_SITEN_CD = KB.A_SITEN_CD"
        + " AND"
        + " KK.A_EIGYO_CD = KB.A_EIGYO_CD"
        + " AND"
        + " KK.A_SC_CD = KB.A_SC_CD"
        + " AND"
        + " KK.A_BILL_ID = KB.A_BILL_ID"
        + " AND"
        + " SC.A_GENYOU_FLG = KB.A_GENYOU_FLG"
        + " LEFT JOIN"
        + " E_SISNKAI SK1"
        + " ON"
        + " KB.A_SISNKAI_CD = SK1.A_SISNKAI_CD"
        + " AND"
        + " KB.A_GENYOU_FLG = SK1.A_GENYOU_FLG"
        + " LEFT JOIN"
        + " E_SOTI SOT"
        + " ON"
        + " KB.A_BILL_ID = SOT.A_BILL_ID"
        + " AND"
        + " KB.A_GENYOU_FLG = SOT.A_GENYOU_FLG"
        + " LEFT JOIN"
        + " E_SISNKAI SK2"
        + " ON"
        + " SOT.A_SISNKAI_CD = SK2.A_SISNKAI_CD"
        + " AND"
        + " SOT.A_GENYOU_FLG = SK2.A_GENYOU_FLG"
        + " WHERE"
        + " KK.A_TERM_ID = ?"
        + " AND"
        + " ST.A_OPSSBT_CD = ?"
        + " AND"
        // CWK2-0225 PT 修正開始
        // + " ST.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;
        + " ST.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + " )";
        // CWK2-0225 PT 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(FilteringInfoSeprtNrmlMonitorGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FilteringInfoSeprtNrmlMonitorGetDAO() {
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
            MHH.debug("FilteringInfoSeprtNrmlMonitorGetDAO.select Start:");
        }

        // 引継ぎ検索条件
        FilteringInfoSrchBO srchBO = (FilteringInfoSrchBO) bo;
        String termId = srchBO.getTermId(); // 端末管理ID取得
        int opcCd = srchBO.getOpsSbtCd(); // 東西OPC識別CD取得

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 結果格納(返信)用Collection
        List list = new ArrayList();

        try {
            if (MHH.isDebug()) {
                MHH.debug("KEY: " + termId);
                MHH.debug("KEY: " + opcCd);
            }

            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);

            // SQLのパラメータ設定
            pstmt.setString(1, termId);
            pstmt.setInt(2, opcCd);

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
                MHH.debug("FilteringInfoSeprtNrmlMonitorGetDAO.select End:");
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
 * $Log: FilteringInfoSeprtNrmlMonitorGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
