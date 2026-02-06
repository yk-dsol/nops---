package jp.co.ntt_f.ops.common.bizcomponent.eventhistory;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
//CWK2-00023S後 追加行
import jp.co.ntt_f.ops.base.util.db.IChangeableStmtCachePolicy;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// CWK2-0251PT2 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 操作履歴に登録する監視装置履歴ＩＤを取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2005/12/01 CWK2-0244PT 対応。
 *            2006/03/02 CWK2-0065SI4 対応。
 *            2006/06/06 CWK2-0110PT2 対応。
 *            2006/07/21 CWK2-0251PT2 対応。
 *            2006/12/26 CWK2-00023S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 田尻 秀信 初版
 * @author 2006/04/03 山中 泉 CWK2-0065SI4 バグ修正
 * @author 2006/06/06 山口 優 CWK2-0110PT2 有効終了日時対応
 * @author 2006/07/21 山口 優 CWK2-0251PT2 項目自動設定対応
 * @author 2006/12/26 上間 祐芳 CWK2-00023S後 イベント履歴スキーマ不正修正
 */
public class EventHistoryRidGetSotiDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryRidGetSotiDAO.java,v 1.3 2017/06/26 09:37:35 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "イベント履歴管理機能";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    // CWK2-0251PT2 修正開始
//    /**
//     * ヒント句です。
//     */
//    private static final String HINT =
//            DBUtil.createSelHint("USE_NL(E_SISNKAI,E_SISNJGBU,E_SISNJGSH,E_SISNJGHB,E_STFOOR)",
//                                 "EventHistoryRidGetSotiDAO");
    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "EventHistoryRidGetSotiDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", CLASS_NAME);

    /**
     * ヒント句（E_XFER）です。
     */
    private static final String HINT_E_XFER =
        DBUtil.createSelHint("INDEX(E_XFER E_XFER_N7)", CLASS_NAME);

    /**
     * ヒント句（E_XFERUNIT）です。
     */
    private static final String HINT_E_XFERUNIT =
        DBUtil.createSelHint("INDEX(E_XFERUNIT E_XFERUNIT_N1)", CLASS_NAME);

    /**
     * ヒント句（E_CENTER_DIV）です。
     */
    private static final String HINT_E_CENTER_DIV =
        DBUtil.createSelHint("INDEX(E_CENTER_DIV E_CENTER_DIV_N1)", CLASS_NAME);

    /**
     * ヒント句（E_SOTI）です。
     */
    private static final String HINT_E_SOTI =
        DBUtil.createSelHint("INDEX(E_SOTI E_SOTI_N1)", CLASS_NAME);

    /**
     * ヒント句（E_KANNIRE）です。
     */
    private static final String HINT_E_KANNIRE =
        DBUtil.createSelHint("INDEX(E_KANNIRE E_KANNIRE_N1)", CLASS_NAME);
    // CWK2-0251PT2 修正終了

    /**
     * SQL 文です。
     */
    // CWK2-0251PT2 修正開始
//    private static final String SELECT_SQL = "SELECT " + HINT
//            + " E_SOTI_GUN.A_SOTI_ID A_SOTI_ID,"
//            + " E_SOTI_GUN.A_SOTI_RID A_SOTI_RID"
//        + " FROM"
//            + " E_SISNKAI@@@DB_LINK@@@ E_SISNKAI,"
//            + " E_SISNJGBU@@@DB_LINK@@@ E_SISNJGBU,"
//            + " E_SISNJGSH@@@DB_LINK@@@ E_SISNJGSH,"
//            + " E_SISNJGHB@@@DB_LINK@@@ E_SISNJGHB,"
//            + " E_STFOOR@@@DB_LINK@@@ E_STFOOR,"
//            + " (SELECT"
//                + " A_SOTI_RID,"
//                + " A_SOTI_ID,"
//                + " A_FLOOR_CD,"
//                + " A_BILL_ID,"
//                + " A_SISNKAI_CD,"
//                + " A_SISNJGHB_CD,"
//                + " A_SISNJGBU_CD,"
//                // CWK2-0065SI4 修正開始
////                + " A_SISNJGSH_CD"
//                + " A_SISNJGSH_CD,"
//                // CWK2-0110PT2 修正行
////                + " A_YUKO_END_DT"
//                + " A_YUKO_FROM_DT,"
//                + " A_GENYOU_FLG"
//                // CWK2-0065SI4 修正終了
//            + " FROM"
//                + " (SELECT"
//                    + " E_XFER.A_XFER_RID A_SOTI_RID,"
//                    + " E_XFER.A_XFER_ID A_SOTI_ID,"
//                    + " E_XFER.A_FLOOR_CD A_FLOOR_CD,"
//                    + " E_XFER.A_BILL_ID A_BILL_ID,"
//                    + " E_XFER.A_SISNKAI_CD A_SISNKAI_CD,"
//                    + " E_XFER.A_SISNJGHB_CD A_SISNJGHB_CD,"
//                    + " E_XFER.A_SISNJGBU_CD A_SISNJGBU_CD,"
//                    // CWK2-0065SI4 修正開始
////                    + " E_XFER.A_SISNJGSH_CD A_SISNJGSH_CD"
//                    + " E_XFER.A_SISNJGSH_CD A_SISNJGSH_CD,"
//                    // CWK2-0110PT2 修正行
////                    + " E_XFER.A_YUKO_END_DT A_YUKO_END_DT"
//                    + " E_XFER.A_YUKO_FROM_DT A_YUKO_FROM_DT,"
//                    + " E_XFER.A_GENYOU_FLG A_GENYOU_FLG"
//                    // CWK2-0065SI4 修正終了
//                + " FROM"
//                    + " E_XFER@@@DB_LINK@@@ E_XFER"
//                + " WHERE"
//                    // CWK2-0065SI4 修正開始
////                    + " E_XFER.A_GENYOU_FLG = 1)"
//                    + " E_XFER.A_XFER_ID = ?)"
//                    // CWK2-0065SI4 修正終了
//                + " UNION ALL"
//                + " (SELECT"
//                    + " E_XFERUNIT.A_XFERUNIT_RID A_SOTI_RID,"
//                    + " E_XFERUNIT.A_XFERUNIT_ID A_SOTI_ID,"
//                    + " E_XFERUNIT.A_FLOOR_CD A_FLOOR_CD,"
//                    + " E_XFERUNIT.A_BILL_ID A_BILL_ID,"
//                    + " E_XFERUNIT.A_SISNKAI_CD A_SISNKAI_CD,"
//                    + " E_XFERUNIT.A_SISNJGHB_CD A_SISNJGHB_CD,"
//                    + " E_XFERUNIT.A_SISNJGBU_CD A_SISNJGBU_CD,"
//                    // CWK2-0065SI4 修正開始
////                    + " E_XFERUNIT.A_SISNJGSH_CD A_SISNJGSH_CD"
//                    + " E_XFERUNIT.A_SISNJGSH_CD A_SISNJGSH_CD,"
//                    // CWK2-0110PT2 修正行
////                    + " E_XFERUNIT.A_YUKO_END_DT A_A_YUKO_END_DT"
//                    + " E_XFERUNIT.A_YUKO_FROM_DT A_YUKO_FROM_DT,"
//                    + " E_XFERUNIT.A_GENYOU_FLG A_GENYOU_FLG"
//                    // CWK2-0065SI4 修正終了
//                + " FROM"
//                    + " E_XFERUNIT@@@DB_LINK@@@ E_XFERUNIT"
//                + " WHERE"
//                    // CWK2-0065SI4 修正開始
////                    + " E_XFERUNIT.A_GENYOU_FLG = 1)"
//                    + " E_XFERUNIT.A_XFERUNIT_ID = ?)"
//                    // CWK2-0065SI4 修正終了
//                + " UNION ALL"
//                + " (SELECT"
//                    + " E_CENTER_DIV.A_CENTER_DIV_RID A_SOTI_RID,"
//                    + " E_CENTER_DIV.A_CENTER_DIV_ID A_SOTI_ID,"
//                    + " E_CENTER_DIV.A_FLOOR_CD A_FLOOR_CD,"
//                    + " E_CENTER_DIV.A_BILL_ID A_BILL_ID,"
//                    + " E_CENTER_DIV.A_SISNKAI_CD A_SISNKAI_CD,"
//                    + " E_CENTER_DIV.A_SISNJGHB_CD A_SISNJGHB_CD,"
//                    + " E_CENTER_DIV.A_SISNJGBU_CD A_SISNJGBU_CD,"
//                    // CWK2-0065SI4 修正開始
////                    + " E_CENTER_DIV.A_SISNJGSH_CD A_SISNJGSH_CD"
//                    + " E_CENTER_DIV.A_SISNJGSH_CD A_SISNJGSH_CD,"
//                    // CWK2-0110PT2 修正行
////                    + " E_CENTER_DIV.A_YUKO_END_DT A_YUKO_END_DT"
//                    + " E_CENTER_DIV.A_YUKO_FROM_DT A_YUKO_FROM_DT,"
//                    + " E_CENTER_DIV.A_GENYOU_FLG A_GENYOU_FLG"
//                    // CWK2-0065SI4 修正終了
//                + " FROM"
//                    + " E_CENTER_DIV@@@DB_LINK@@@ E_CENTER_DIV"
//                + " WHERE"
//                    // CWK2-0065SI4 修正開始
////                    + " E_CENTER_DIV.A_GENYOU_FLG = 1)"
//                    + " E_CENTER_DIV.A_CENTER_DIV_ID = ?)"
//                    // CWK2-0065SI4 修正終了
//                + " UNION ALL"
//                + " (SELECT"
//                    + " E_SOTI.A_KSOUCHI_RID A_SOTI_RID,"
//                    + " E_SOTI.A_SOTI_ID A_SOTI_ID,"
//                    + " E_SOTI.A_FLOOR_CD A_FLOOR_CD,"
//                    + " E_SOTI.A_BILL_ID A_BILL_ID,"
//                    + " E_SOTI.A_SISNKAI_CD A_SISNKAI_CD,"
//                    + " E_SOTI.A_SISNJGHB_CD A_SISNJGHB_CD,"
//                    + " E_SOTI.A_SISNJGBU_CD A_SISNJGBU_CD,"
//                    // CWK2-0065SI4 修正開始
////                    + " E_SOTI.A_SISNJGSH_CD A_SISNJGSH_CD"
//                    + " E_SOTI.A_SISNJGSH_CD A_SISNJGSH_CD,"
//                    // CWK2-0110PT2 修正行
////                    + " E_SOTI.A_YUKO_END_DT A_YUKO_END_DT"
//                    + " E_SOTI.A_YUKO_FROM_DT A_YUKO_FROM_DT,"
//                    + " E_SOTI.A_GENYOU_FLG A_GENYOU_FLG"
//                    // CWK2-0065SI4 修正終了
//                + " FROM"
//                    + " E_SOTI@@@DB_LINK@@@ E_SOTI"
//                + " WHERE"
//                    // CWK2-0065SI4 修正開始
////                    + " E_SOTI.A_GENYOU_FLG = 1)"
//                    + " E_SOTI.A_SOTI_ID = ?)"
//                    // CWK2-0065SI4 修正終了
//                + " UNION ALL"
//                + " (SELECT"
//                    + " E_KANNIRE.A_KANNIRE_RID A_SOTI_RID,"
//                    + " E_KANNIRE.A_KANNIRE_ID A_SOTI_ID,"
//                    + " E_KANNIRE.A_FLOOR_CD A_FLOOR_CD,"
//                    + " E_KANNIRE.A_BILL_ID A_BILL_ID,"
//                    + " E_KANNIRE.A_SISNKAI_CD A_SISNKAI_CD,"
//                    + " E_KANNIRE.A_SISNJGHB_CD A_SISNJGHB_CD,"
//                    + " E_KANNIRE.A_SISNJGBU_CD A_SISNJGBU_CD,"
//                    // CWK2-0065SI4 修正開始
////                    + " E_KANNIRE.A_SISNJGSH_CD A_SISNJGSH_CD"
//                    + " E_KANNIRE.A_SISNJGSH_CD A_SISNJGSH_CD,"
//                    // CWK2-0110PT2 修正行
////                    + " E_KANNIRE.A_YUKO_END_DT A_YUKO_END_DT"
//                    + " E_KANNIRE.A_YUKO_FROM_DT A_YUKO_FROM_DT,"
//                    + " E_KANNIRE.A_GENYOU_FLG A_GENYOU_FLG"
//                    // CWK2-0065SI4 修正終了
//                + " FROM"
//                    + " E_KANNIRE@@@DB_LINK@@@ E_KANNIRE"
//                + " WHERE"
//                    // CWK2-0065SI4 修正開始
////                    + " E_KANNIRE.A_GENYOU_FLG = 1)) E_SOTI_GUN"
//                    + " E_KANNIRE.A_KANNIRE_ID = ?)) E_SOTI_GUN"
//                    // CWK2-0065SI4 修正終了
//        + " WHERE"
//            + " E_SISNKAI.A_SISNKAI_CD(+) = E_SOTI_GUN.A_SISNKAI_CD"
//            + " AND E_SISNJGBU.A_SISNJGBU_CD(+) = E_SOTI_GUN.A_SISNJGBU_CD"
//            + " AND E_SISNJGSH.A_SISNJGSH_CD(+) = E_SOTI_GUN.A_SISNJGSH_CD"
//            + " AND E_SISNJGHB.A_SISNJGHB_CD(+) = E_SOTI_GUN.A_SISNJGHB_CD"
//            // CWK2-0065SI4 修正開始
////            + " AND E_STFOOR.A_FLOOR_CD(+) = E_SOTI_GUN.A_FLOOR_CD";
//            + " AND E_STFOOR.A_FLOOR_CD(+) = E_SOTI_GUN.A_FLOOR_CD"
//            + " AND E_SOTI_GUN.A_SOTI_ID = ?"
//            // CWK2-0110PT2 修正開始
////            + " AND E_SOTI_GUN.A_YUKO_END_DT IS NOT NULL"
////            + " ORDER BY E_SOTI_GUN.A_YUKO_END_DT DESC";
//            + " AND E_SOTI_GUN.A_YUKO_FROM_DT IS NOT NULL"
//            + " ORDER BY"
//            + " E_SOTI_GUN.A_GENYOU_FLG DESC,"
//            + " E_SOTI_GUN.A_YUKO_FROM_DT DESC,"
//            + " E_SOTI_GUN.A_SOTI_RID DESC";
//            // CWK2-0110PT2 修正終了
//            // CWK2-0065SI4 修正終了
    private static final String SELECT_SQL =
        "SELECT " + HINT
            + " E_SOTI_GUN.A_SOTI_ID A_SOTI_ID,"
            + " E_SOTI_GUN.A_SOTI_RID A_SOTI_RID,"
            + " E_SOTI_GUN.A_FLOOR_CD A_FLOOR_CD,"
            + " E_SOTI_GUN.A_BILL_ID A_BILL_ID,"
            + " E_SOTI_GUN.A_SISNJGSH_CD A_SISNJGSH_CD"
        + " FROM"
            + " (SELECT"
                + " A_SOTI_RID,"
                + " A_SOTI_ID,"
                + " A_FLOOR_CD,"
                + " A_BILL_ID,"
                + " A_SISNJGSH_CD,"
                + " A_YUKO_FROM_DT,"
                + " A_GENYOU_FLG"
            + " FROM"
                + " (SELECT " + HINT_E_XFER
                    + " E_XFER.A_XFER_RID A_SOTI_RID,"
                    + " E_XFER.A_XFER_ID A_SOTI_ID,"
                    + " E_XFER.A_FLOOR_CD A_FLOOR_CD,"
                    + " E_XFER.A_BILL_ID A_BILL_ID,"
                    + " E_XFER.A_SISNJGSH_CD A_SISNJGSH_CD,"
                    + " E_XFER.A_YUKO_FROM_DT A_YUKO_FROM_DT,"
                    + " E_XFER.A_GENYOU_FLG A_GENYOU_FLG"
                + " FROM"
                    + " E_XFER@@@DB_LINK@@@ E_XFER"
                + " WHERE"
                    + " E_XFER.A_XFER_ID = ?)"
                + " UNION ALL"
                + " (SELECT " + HINT_E_XFERUNIT
                    + " E_XFERUNIT.A_XFERUNIT_RID A_SOTI_RID,"
                    + " E_XFERUNIT.A_XFERUNIT_ID A_SOTI_ID,"
                    + " E_XFERUNIT.A_FLOOR_CD A_FLOOR_CD,"
                    + " E_XFERUNIT.A_BILL_ID A_BILL_ID,"
                    + " E_XFERUNIT.A_SISNJGSH_CD A_SISNJGSH_CD,"
                    + " E_XFERUNIT.A_YUKO_FROM_DT A_YUKO_FROM_DT,"
                    + " E_XFERUNIT.A_GENYOU_FLG A_GENYOU_FLG"
                + " FROM"
                    + " E_XFERUNIT@@@DB_LINK@@@ E_XFERUNIT"
                + " WHERE"
                    + " E_XFERUNIT.A_XFERUNIT_ID = ?)"
                + " UNION ALL"
                + " (SELECT " + HINT_E_CENTER_DIV
                    + " E_CENTER_DIV.A_CENTER_DIV_RID A_SOTI_RID,"
                    + " E_CENTER_DIV.A_CENTER_DIV_ID A_SOTI_ID,"
                    + " E_CENTER_DIV.A_FLOOR_CD A_FLOOR_CD,"
                    + " E_CENTER_DIV.A_BILL_ID A_BILL_ID,"
                    + " E_CENTER_DIV.A_SISNJGSH_CD A_SISNJGSH_CD,"
                    + " E_CENTER_DIV.A_YUKO_FROM_DT A_YUKO_FROM_DT,"
                    + " E_CENTER_DIV.A_GENYOU_FLG A_GENYOU_FLG"
                + " FROM"
                    + " E_CENTER_DIV@@@DB_LINK@@@ E_CENTER_DIV"
                + " WHERE"
                    + " E_CENTER_DIV.A_CENTER_DIV_ID = ?)"
                + " UNION ALL"
                + " (SELECT " + HINT_E_SOTI
                    + " E_SOTI.A_KSOUCHI_RID A_SOTI_RID,"
                    + " E_SOTI.A_SOTI_ID A_SOTI_ID,"
                    + " E_SOTI.A_FLOOR_CD A_FLOOR_CD,"
                    + " E_SOTI.A_BILL_ID A_BILL_ID,"
                    + " E_SOTI.A_SISNJGSH_CD A_SISNJGSH_CD,"
                    + " E_SOTI.A_YUKO_FROM_DT A_YUKO_FROM_DT,"
                    + " E_SOTI.A_GENYOU_FLG A_GENYOU_FLG"
                + " FROM"
                    + " E_SOTI@@@DB_LINK@@@ E_SOTI"
                + " WHERE"
                    + " E_SOTI.A_SOTI_ID = ?)"
                + " UNION ALL"
                + " (SELECT " + HINT_E_KANNIRE
                    + " E_KANNIRE.A_KANNIRE_RID A_SOTI_RID,"
                    + " E_KANNIRE.A_KANNIRE_ID A_SOTI_ID,"
                    + " E_KANNIRE.A_FLOOR_CD A_FLOOR_CD,"
                    + " E_KANNIRE.A_BILL_ID A_BILL_ID,"
                    + " E_KANNIRE.A_SISNJGSH_CD A_SISNJGSH_CD,"
                    + " E_KANNIRE.A_YUKO_FROM_DT A_YUKO_FROM_DT,"
                    + " E_KANNIRE.A_GENYOU_FLG A_GENYOU_FLG"
                + " FROM"
                    + " E_KANNIRE@@@DB_LINK@@@ E_KANNIRE"
                + " WHERE"
                    + " E_KANNIRE.A_KANNIRE_ID = ?)) E_SOTI_GUN"
        + " WHERE"
            + " E_SOTI_GUN.A_YUKO_FROM_DT IS NOT NULL"
        + " ORDER BY"
            + " E_SOTI_GUN.A_GENYOU_FLG DESC,"
            + " E_SOTI_GUN.A_YUKO_FROM_DT DESC,"
            + " E_SOTI_GUN.A_SOTI_RID DESC";
    // CWK2-0251PT2 修正終了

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
        List result = null;

        try {
            // ビジネスオブジェクトを取得します。
            EventHistoryManageBO req = (EventHistoryManageBO) bo;

            String sql = null;
            // CWK2-0251PT2 修正開始
//            sql = SELECT_SQL;
            if (req.getSotiId() != null
                    && (req.getKsouchiRid() == NullValueConstants.LONG_NULL
                    || req.getBillId() == null
                    || req.getFloorCd() == NullValueConstants.INT_NULL
                    || req.getSisnjgshCd() == NullValueConstants.INT_NULL)) {
                sql = SELECT_SQL;
            } else {
                result = new ArrayList();

                // １レコード分の検索結果をMapにセットします
                Map row = new HashMap();
                row.put(EventHistoryManageBO.SOTI_ID_KEY, null);
                row.put(EventHistoryManageBO.SOTI_RID_KEY, null);
                row.put(EventHistoryManageBO.FLOOR_CD_KEY, null);
                row.put(EventHistoryManageBO.BILL_ID_KEY, null);
                row.put(EventHistoryManageBO.SISNJGSH_CD_KEY, null);

                // セットが完了したMapをリストに追加します
                result.add(row);

                // 返却します。
                return result;
            }
            // CWK2-0251PT2 修正終了

            // CWK2-0065SI4 削除開始
            // 監視装置ＩＤを設定します。
//            if (req.getSotiId() != null) {
//                sql = sql + " AND E_SOTI_GUN.A_SOTI_ID = '" + req.getSotiId() + "'";
//            }
            // CWK2-0065SI4 削除終了

            // DBリンク名が設定されている場合は、各テーブルにDBリンク名をつける。
            String strDbLink = ((EventHistoryManageBO)bo).getDblinkNm();
            if (strDbLink != null && strDbLink.length() > 0) {
                sql = sql.replaceAll("@@@DB_LINK@@@", "@".concat(strDbLink));
            } else {
                sql = sql.replaceAll("@@@DB_LINK@@@", "");
            }

            // 検索処理を行います。
            pstmt = conn.prepareStatement(sql);
            // CWK2-0065SI4 追加開始
            pstmt.setString(1, req.getSotiId());
            pstmt.setString(2, req.getSotiId());
            pstmt.setString(3, req.getSotiId());
            pstmt.setString(4, req.getSotiId());
            pstmt.setString(5, req.getSotiId());
            // CWK2-0251PT2 削除行
//            pstmt.setString(6, req.getSotiId());
            // CWK2-0065SI4 追加終了

            rs = pstmt.executeQuery();
            result = new ArrayList();

            // CWK2-0065SI4 修正開始
//            while (rs.next()) {
            if (rs.next()) {
            // CWK2-0065SI4 修正終了

                // １レコード分の検索結果をMapにセットします
                Map row = new HashMap();

                row.put(EventHistoryManageBO.SOTI_ID_KEY, rs.getString("A_SOTI_ID"));
                row.put(EventHistoryManageBO.SOTI_RID_KEY, new Long(rs.getLong("A_SOTI_RID")));
                // CWK2-0251 PT2 追加開始
                row.put(EventHistoryManageBO.FLOOR_CD_KEY, new Integer(rs.getInt("A_FLOOR_CD")));
                row.put(EventHistoryManageBO.BILL_ID_KEY, rs.getString("A_BILL_ID"));
                row.put(EventHistoryManageBO.SISNJGSH_CD_KEY, new Integer(rs.getInt("A_SISNJGSH_CD")));
                // CWK2-0251 PT2 追加終了

                // セットが完了したMapをリストに追加します
                result.add(row);

            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
            if (pstmt != null) {
                // CWK2-0025S後 追加開始
                // DBリンクを使用した場合は文キャッシュ無効化処理を行う。
                String strDbLink = ((EventHistoryManageBO)bo).getDblinkNm();
                if (strDbLink != null && strDbLink.length() > 0 && pstmt instanceof IChangeableStmtCachePolicy) {
                    ((IChangeableStmtCachePolicy)pstmt).disableStatementCaching();
                }
                // CWK2-0025S後 追加終了
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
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
 * $Log: EventHistoryRidGetSotiDAO.java,v $
 * Revision 1.3  2017/06/26 09:37:35  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */
