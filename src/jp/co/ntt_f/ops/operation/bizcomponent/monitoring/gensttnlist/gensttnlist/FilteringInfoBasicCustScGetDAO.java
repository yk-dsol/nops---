package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.gensttnlist.gensttnlist;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
// CWK2-0225 PT 削除行
//import java.util.Collection;
import java.util.List;
// CWK2-0225 PT 削除行
//import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// CWK2-0225 PT 削除開始
//import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// CWK2-0225 PT 削除終了
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
// CWK2-0225 PT 削除行
//import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0225 PT 追加行
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] フィルタリング情報取得永続化パターン3クラスです。</p>
 * <p>[詳 細] フィルタリング情報の取得に利用します。
 *            基本監視エリア、かつ災対/情報またはお客様監視端末、かつユーザEnのブロック支店CDが
 *            Null以外の場合に呼び出されます。
 *            仕様書上のSQLパターン3の場合です。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/2/2  CWK2-0039 SI3 対応。
 *            2006/3/6  CWK2-0225 PT  対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/3/6 橋本 浩一 CWK2-0225 PT バグ修正
 */
// CWK2-0225 PT 修正開始
//public class FilteringInfoBasicCustScGetDAO implements ISelectDataAccessObject {
//
//    /**
//     * 履歴情報格納変数です。
//     */
//    private static final String rcsid = "$Id: FilteringInfoBasicCustScGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
//
//    /**
//     * 実行機能名です。
//     */
//    private static final String FUNCTION_NAME = "フィルタリング情報取得パターン3処理";
//
//    /**
//     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
//     */
//    private static final String RELEASE_ERROR = "LZ00110";
//
//    /**
//     * ヒント句です。
//     */
//    private static final String HINT =
//        DBUtil.createSelHint(
//        "INDEX(KB E_KIKIBILL_N7) INDEX(SOT E_SOTI_N2) INDEX(SK1 E_SISNKAI_N2) INDEX(SK2 E_SISNKAI_N2) INDEX(ST E_SITEN_N1) INDEX(EG E_EIGYO_N1)  USE_NL(WK ST EG KB SK1 SOT SK2) ",
//        "FilteringInfoBasicCustScGetDAO");
//
//    /**
//     * 検索用の SQL 文です。
//     */
//    private static final String SELECT_SQL =
//          " select "
//        + HINT
//        + "     ST.A_SITEN_CD, "
//        + "     ST.A_SITEN_NM, "
//        + "     EG.A_EIGYO_CD, "
//        + "     EG.A_EIGYO_NM, "
//        + "     WK.A_SC_CD, "
//        + "     WK.A_SC_NM, "
//        + "     RTRIM(KB.A_BILL_ID), "
//        + "     KB.A_BILL_NM, "
//        + "     KB.A_BILL_KNM, "
//        + "     SK1.A_SISNKAI_CD, "
//        + "     SK1.A_SISNKAI_NM,  "
//        + "     SK2.A_SISNKAI_CD, "
//        + "     SK2.A_SISNKAI_NM "
//        + " from "
//        + "     (select "
//        + "/*+USE_NL(UR SC) INDEX(UR E_USER_N1) INDEX(SC E_SC_N1) */"
//        + "         SC.A_SITEN_CD, "
//        + "         SC.A_EIGYO_CD, "
//        + "         SC.A_SC_CD, "
//        + "         SC.A_SC_NM "
//        + "     from "
//        + "         E_USER UR "
//        + "         inner join E_SC SC "
//        + "             on UR.A_SITEN_CD = SC.A_SITEN_CD "
//        + "             and UR.A_EIGYO_CD = SC.A_EIGYO_CD "
//        + "             and UR.A_SC_CD = SC.A_SC_CD "
//        + "     where "
//        + "         UR.A_USERKBN_CD = ? "
//        + "         and UR.A_TERM_ID = ? "
//        + "         and SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
//        + "     union "
//        + "     select  "
//        + "/*+ USE_NL(UR SC) INDEX(SC E_SC_N2) INDEX(UR E_USER_N1) */"
//        + "         SC.A_SITEN_CD, "
//        + "         SC.A_EIGYO_CD, "
//        + "         SC.A_SC_CD, "
//        + "         SC.A_SC_NM "
//        + "     from "
//        + "         E_USER UR "
//        + "         inner join E_SC SC "
//        + "             on UR.A_SITEN_CD = SC.A_SITEN_CD "
//        + "             and UR.A_EIGYO_CD = SC.A_EIGYO_CD "
//        + "     where "
//        + "         UR.A_USERKBN_CD = ? "
//        + "         and UR.A_SC_CD = 0 "
//        + "         and UR.A_TERM_ID = ? "
//        + "         and SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
//        + "     union "
//        + "     select  "
//        + "/*+ USE_NL(UR SC) INDEX(SC E_SC_N2) INDEX(UR E_USER_N1) */ "
//        + "         SC.A_SITEN_CD, "
//        + "         SC.A_EIGYO_CD, "
//        + "         SC.A_SC_CD, "
//        + "         SC.A_SC_NM "
//        + "     from "
//        + "         E_USER UR "
//        + "         inner join E_SC SC "
//        + "             on UR.A_SITEN_CD = SC.A_SITEN_CD "
//        + "     where "
//        + "         UR.A_USERKBN_CD = ? "
//        + "         and UR.A_EIGYO_CD = 0 "
//        + "         and UR.A_SC_CD = 0 "
//        + "         and UR.A_TERM_ID = ? "
//        + "         and SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ) WK "
//        + "     left join E_SITEN ST "
//        + "         on WK.A_SITEN_CD = ST.A_SITEN_CD "
//        + "     left join E_EIGYO EG "
//        + "         on WK.A_EIGYO_CD = EG.A_EIGYO_CD "
//        + "         and ST.A_GENYOU_FLG = EG.A_GENYOU_FLG "
//        + "     left join E_KIKIBILL KB "
//        + "         on WK.A_SC_CD = KB.A_SC_CD "
//        + "         and EG.A_GENYOU_FLG = KB.A_GENYOU_FLG "
//        + "     left join E_SISNKAI SK1 "
//        + "         on KB.A_SISNKAI_CD = SK1.A_SISNKAI_CD "
//        + "         and KB.A_GENYOU_FLG = SK1.A_GENYOU_FLG "
//        + "     left join E_SOTI SOT "
//        + "         on KB.A_BILL_ID = SOT.A_BILL_ID "
//        + "         and KB.A_GENYOU_FLG = SOT.A_GENYOU_FLG "
//        + "     left join E_SISNKAI SK2 "
//        + "         on SOT.A_SISNKAI_CD = SK2.A_SISNKAI_CD "
//        + "         and SOT.A_GENYOU_FLG = SK2.A_GENYOU_FLG "
//        + " where "
//        + "     ST.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;
//
//
//    /**
//     * デバッグログの出力を行うための MessageHandlingHelper です。
//     */
//    private static final MessageHandlingHelper MHH
//        = MessageHandlerUtil.getMessageHandlingHelper(FilteringInfoBasicCustScGetDAO.class);
//
//    /**
//     * <p>[概 要] コンストラクタです。 </p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     */
//    public FilteringInfoBasicCustScGetDAO() {
//    }
//
//    /**
//     * <p>[概 要] 検索処理を行なうメソッドです。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param conn コネクション
//     * @param bo ビジネスオブジェクト
//     * @return 検索結果
//     * @throws SQLException SQL異常
//     */
//    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {
//
//        if (MHH.isDebug()) {
//            MHH.debug("FilteringInfoBasicCustScGetDAO.select Start:");
//        }
//
//        // 引継ぎ検索条件
//        FilteringInfoSrchBO srchBO = (FilteringInfoSrchBO) bo;
//        int userKbnCd = srchBO.getUserKbnCd(); // ユーザ区分CD取得
//        String termId = srchBO.getTermId(); // 端末管理ID取得
//
//        PreparedStatement pstmt = null;
//        ResultSet rs = null;
//
//        // 結果格納(返信)用Collection
//        List list = new ArrayList();
//
//        try {
//            if (MHH.isDebug()) {
//                MHH.debug("KEY: " + userKbnCd);
//                MHH.debug("KEY: " + termId);
//            }
//
//            // SQLのプリコンパイル
//            pstmt = conn.prepareStatement(SELECT_SQL);
//
//            // SQLのパラメータ設定
//            pstmt.setInt(1, userKbnCd);
//            pstmt.setString(2, termId);
//            pstmt.setInt(3, userKbnCd);
//            pstmt.setString(4, termId);
//            pstmt.setInt(5, userKbnCd);
//            pstmt.setString(6, termId);
//
//            // SQL発行
//            rs = pstmt.executeQuery();
//
//            if (MHH.isDebug()) {
//                MHH.debug("executeQuery success:");
//            }
//
//            // 取得結果数分ループ
//            FilteringInfoBO resultBO;   // 取得結果格納用BO
//            while (rs.next()) {
//
//                resultBO = new FilteringInfoBO();
//                resultBO.setSitenCd(rs.getInt(1));
//                resultBO.setSitenNm(rs.getString(2));
//                resultBO.setEigyoCd(rs.getInt(3));
//                resultBO.setEigyoNm(rs.getString(4));
//                resultBO.setScCd(rs.getInt(5));
//                resultBO.setScNm(rs.getString(6));
//                resultBO.setBillId(rs.getString(7));
//                resultBO.setBillNm(rs.getString(8));
//                resultBO.setBillKnm(rs.getString(9));
//                resultBO.setBillSisnkaiCd(rs.getInt(10));
//                resultBO.setBillSisnkaiNm(rs.getString(11));
//                resultBO.setEquipSisnkaiCd(rs.getInt(12));
//                resultBO.setEquipSisnkaiNm(rs.getString(13));
//                list.add(resultBO);
//
//                if (MHH.isDebug()) {
//                    MHH.debug("FilteringInfoBasicCustScGetDAO Set Data: " + resultBO.toString());
//                }
//            }
//
//            if (MHH.isDebug()) {
//                MHH.debug("FilteringInfoBasicCustScGetDAO.select End:");
//            }
//
//            return list;
//
//        } finally {
//            if (rs != null) {
//                try {
//                    rs.close();
//                } catch (SQLException e) {
//                    writeWarningLog(srchBO.getUserId(), e);
//                }
//            }
//            if (pstmt != null) {
//                try {
//                    pstmt.close();
//                } catch (SQLException e) {
//                    writeWarningLog(srchBO.getUserId(), e);
//                }
//            }
//        }
//    }
//
//
//    /**
//     * <p>[概 要] 警告ログを出力します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param userId ユーザーＩＤ
//     * @param e 警告ログの出力原因となった例外
//     */
//    private void writeWarningLog(String userId, Exception e) {
//        WarningLogHelper logHelper = new WarningLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(userId);
//        logHelper.setMessageId(RELEASE_ERROR);
//        logHelper.setException(e);
//        logHelper.writeLog();
//    }
//}
public class FilteringInfoBasicCustScGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FilteringInfoBasicCustScGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "フィルタリング情報取得パターン3処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint(
                "INDEX(KB E_KIKIBILL_N7) INDEX(SOT E_SOTI_N2) INDEX(SK1 E_SISNKAI_N2) INDEX(SK2 E_SISNKAI_N2) INDEX(ST E_SITEN_N1) INDEX(EG E_EIGYO_N1)  USE_NL(WK ST EG KB SK1 SOT SK2) ",
                "FilteringInfoBasicCustScGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "select "
        + HINT
        + "     ST.A_SITEN_CD as ST_SITEN_CD, "
        + "     ST.A_SITEN_NM as ST_SITEN_NM, "
        + "     EG.A_EIGYO_CD as EG_EIGYO_CD, "
        + "     EG.A_EIGYO_NM as EG_EIGYO_NM, "
        + "     WK.A_SC_CD as WK_SC_CD, "
        + "     WK.A_SC_NM as WK_SC_NM, "
        + "     RTRIM(KB.A_BILL_ID) as KB_BILL_ID, "
        + "     KB.A_BILL_NM as KB_BILL_NM, "
        + "     KB.A_BILL_KNM as KB_BILL_KNM, "
        + "     SK1.A_SISNKAI_CD as SK1_SISNKAI_CD, "
        + "     SK1.A_SISNKAI_NM as SK1_SISNKAI_NM,  "
        + "     SK2.A_SISNKAI_CD as SK2_SISNKAI_CD, "
        + "     SK2.A_SISNKAI_NM as SK2_SISNKAI_NM "
        + " from "
        + "     (select "
        + "/*+USE_NL(UR SC) INDEX(UR E_USER_N1) INDEX(SC E_SC_N1) */"
        + "         SC.A_SITEN_CD, "
        + "         SC.A_EIGYO_CD, "
        + "         SC.A_SC_CD, "
        + "         SC.A_SC_NM "
        + "     from "
        + "         E_USER UR "
        + "         inner join E_SC SC "
        + "             on UR.A_SITEN_CD = SC.A_SITEN_CD "
        + "             and UR.A_EIGYO_CD = SC.A_EIGYO_CD "
        + "             and UR.A_SC_CD = SC.A_SC_CD "
        + "     where "
        + "         UR.A_USERKBN_CD = ? "
        + "         and UR.A_TERM_ID = ? "
        + "         and SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "     union "
        + "     select  "
        + "/*+ USE_NL(UR SC) INDEX(SC E_SC_N2) INDEX(UR E_USER_N1) */"
        + "         SC.A_SITEN_CD, "
        + "         SC.A_EIGYO_CD, "
        + "         SC.A_SC_CD, "
        + "         SC.A_SC_NM "
        + "     from "
        + "         E_USER UR "
        + "         inner join E_SC SC "
        + "             on UR.A_SITEN_CD = SC.A_SITEN_CD "
        + "             and UR.A_EIGYO_CD = SC.A_EIGYO_CD "
        + "     where "
        + "         UR.A_USERKBN_CD = ? "
        + "         and UR.A_SC_CD = 0 "
        + "         and UR.A_TERM_ID = ? "
        + "         and SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "     union "
        + "     select  "
        + "/*+ USE_NL(UR SC) INDEX(SC E_SC_N2) INDEX(UR E_USER_N1) */ "
        + "         SC.A_SITEN_CD, "
        + "         SC.A_EIGYO_CD, "
        + "         SC.A_SC_CD, "
        + "         SC.A_SC_NM "
        + "     from "
        + "         E_USER UR "
        + "         inner join E_SC SC "
        + "             on UR.A_SITEN_CD = SC.A_SITEN_CD "
        + "     where "
        + "         UR.A_USERKBN_CD = ? "
        + "         and UR.A_EIGYO_CD = 0 "
        + "         and UR.A_SC_CD = 0 "
        + "         and UR.A_TERM_ID = ? "
        + "         and SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ) WK "
        + "     left join E_SITEN ST "
        + "         on WK.A_SITEN_CD = ST.A_SITEN_CD "
        + "     left join E_EIGYO EG "
        + "         on WK.A_EIGYO_CD = EG.A_EIGYO_CD "
        + "         and ST.A_GENYOU_FLG = EG.A_GENYOU_FLG "
        + "     left join E_KIKIBILL KB "
        + "         on WK.A_SC_CD = KB.A_SC_CD "
        + "         and EG.A_GENYOU_FLG = KB.A_GENYOU_FLG "
        + "     left join E_SISNKAI SK1 "
        + "         on KB.A_SISNKAI_CD = SK1.A_SISNKAI_CD "
        + "         and KB.A_GENYOU_FLG = SK1.A_GENYOU_FLG "
        + "     left join E_SOTI SOT "
        + "         on KB.A_BILL_ID = SOT.A_BILL_ID "
        + "         and KB.A_GENYOU_FLG = SOT.A_GENYOU_FLG "
        + "     left join E_SISNKAI SK2 "
        + "         on SOT.A_SISNKAI_CD = SK2.A_SISNKAI_CD "
        + "         and SOT.A_GENYOU_FLG = SK2.A_GENYOU_FLG "
        + " where "
        + "     ST.A_OPSSBT_CD = ? "
        + "     and ST.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FilteringInfoBasicCustScGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {
        // 引継ぎ検索条件
        FilteringInfoSrchBO paramBO = (FilteringInfoSrchBO) bo;
        int index = 0;

        // ユーザ区分ＣＤ
        ps.setInt(++index, paramBO.getUserKbnCd());
        // 端末管理ＩＤ
        ps.setString(++index, paramBO.getTermId());
        // ユーザ区分ＣＤ
        ps.setInt(++index, paramBO.getUserKbnCd());
        // 端末管理ＩＤ
        ps.setString(++index, paramBO.getTermId());
        // ユーザ区分ＣＤ
        ps.setInt(++index, paramBO.getUserKbnCd());
        // 端末管理ＩＤ
        ps.setString(++index, paramBO.getTermId());
        // 東西OPC識別CD
        ps.setInt(++index, paramBO.getOpsSbtCd());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        ArrayList lst = new ArrayList();
        // 取得結果格納用BO
        FilteringInfoBO record;
        // 取得結果数分ループ
        while (rs.next()) {
            record = new FilteringInfoBO();
            record.setSitenCd(rs.getInt("ST_SITEN_CD"));
            record.setSitenNm(rs.getString("ST_SITEN_NM"));
            record.setEigyoCd(rs.getInt("EG_EIGYO_CD"));
            record.setEigyoNm(rs.getString("EG_EIGYO_NM"));
            record.setScCd(rs.getInt("WK_SC_CD"));
            record.setScNm(rs.getString("WK_SC_NM"));
            record.setBillId(rs.getString("KB_BILL_ID"));
            record.setBillNm(rs.getString("KB_BILL_NM"));
            record.setBillKnm(rs.getString("KB_BILL_KNM"));
            record.setBillSisnkaiCd(rs.getInt("SK1_SISNKAI_CD"));
            record.setBillSisnkaiNm(rs.getString("SK1_SISNKAI_NM"));
            record.setEquipSisnkaiCd(rs.getInt("SK2_SISNKAI_CD"));
            record.setEquipSisnkaiNm(rs.getString("SK2_SISNKAI_NM"));
            lst.add(record);
        }
        return lst;
    }
}
// CWK2-0225 PT 修正終了

/*
 * $Log: FilteringInfoBasicCustScGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
