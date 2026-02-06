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
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 操作履歴に登録するブロック支店、県域、サービスセンタ、ビルの履歴ＩＤを取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2005/12/08 CWK2-0248PT 対応。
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
public class EventHistoryRidGetSitenDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryRidGetSitenDAO.java,v 1.3 2017/06/26 09:36:51 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "イベント履歴管理機能";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EventHistoryRidGetSitenDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT_BILL =
            DBUtil.createSelHint("ORDERED USE_NL(E_SITEN,E_EIGYO, E_SC,E_KIKIBILL) INDEX(KIKIBILL E_KIKIBILL_N1)",
                    "EventHistoryRidGetSitenDAO");

    /**
     * SQL 文です。
     * ビルＩＤ設定ありの場合です。
     */
    private static final String SELECT_SQL1 = "SELECT " + HINT_BILL
        + " SITEN.A_SITEN_CD A_SITEN_CD,"
        + " SITEN.A_SITEN_RID A_SITEN_RID,"
        + " EIGYO.A_EIGYO_CD A_EIGYO_CD,"
        + " EIGYO.A_EIGYO_RID A_EIGYO_RID,"
        + " SC.A_SC_CD A_SC_CD,"
        + " SC.A_SC_RID A_SC_RID,"
        + " KIKIBILL.A_BILL_ID A_BILL_ID,"
        // CWK2-0110PT2 修正開始
//        + " KIKIBILL.A_BILL_RID A_BILL_RID"
        + " KIKIBILL.A_BILL_RID A_BILL_RID,"
        + " KIKIBILL.A_SISNKAI_CD A_SISNKAI_CD"
        // CWK2-0110PT2 修正終了
        + " FROM"
        + " E_KIKIBILL@@@DB_LINK@@@ KIKIBILL,"
        + " E_SITEN@@@DB_LINK@@@ SITEN,"
        + " E_EIGYO@@@DB_LINK@@@ EIGYO,"
        + " E_SC@@@DB_LINK@@@ SC"
        + " WHERE"
        + " KIKIBILL.A_SITEN_CD = SITEN.A_SITEN_CD"
        + " AND KIKIBILL.A_EIGYO_CD = EIGYO.A_EIGYO_CD"
        + " AND KIKIBILL.A_SC_CD = SC.A_SC_CD"
        // CWK2-0110PT2 修正開始
//        // CWK2-0065SI4 修正開始
////        + " AND SITEN.A_GENYOU_FLG = 1"
////        + " AND EIGYO.A_GENYOU_FLG = 1"
////        + " AND SC.A_GENYOU_FLG = 1"
////        + " AND KIKIBILL.A_GENYOU_FLG = 1"
////        + " AND KIKIBILL.A_BILL_ID = ?";
//        + " AND KIKIBILL.A_BILL_ID = ?"
//        + " ORDER BY SITEN.A_YUKO_END_DT desc,"
//        + " EIGYO.A_YUKO_END_DT desc,"
//        + " SC.A_YUKO_END_DT desc,"
//        + " KIKIBILL.A_YUKO_END_DT desc"
//        // CWK2-0065SI4 修正終了
        + " AND KIKIBILL.A_BILL_ID = ?"
        + " ORDER BY"
        + " SITEN.A_GENYOU_FLG desc,"
        + " EIGYO.A_GENYOU_FLG desc,"
        + " SC.A_GENYOU_FLG desc,"
        + " KIKIBILL.A_GENYOU_FLG desc,"
        + " SITEN.A_YUKO_FROM_DT desc,"
        + " EIGYO.A_YUKO_FROM_DT desc,"
        + " SC.A_YUKO_FROM_DT desc,"
        + " KIKIBILL.A_YUKO_FROM_DT desc,"
        + " SITEN.A_SITEN_RID desc,"
        + " EIGYO.A_EIGYO_RID desc,"
        + " SC.A_SC_RID desc,"
        + " KIKIBILL.A_BILL_RID desc";
        // CWK2-0110PT2 修正終了

    /**
     * SQL 文です。
     * ビルＩＤ設定なし、サービスセンタＣＤ設定ありの場合です。
     */
    private static final String SELECT_SQL2 = "SELECT " + HINT
        + " SITEN.A_SITEN_CD A_SITEN_CD,"
        + " SITEN.A_SITEN_RID A_SITEN_RID,"
        + " EIGYO.A_EIGYO_CD A_EIGYO_CD,"
        + " EIGYO.A_EIGYO_RID A_EIGYO_RID,"
        + " SC.A_SC_CD A_SC_CD,"
        + " SC.A_SC_RID A_SC_RID,"
        + " NULL A_BILL_ID,"
        // CWK2-0110PT2 修正開始
//        + " NULL A_BILL_RID"
        + " NULL A_BILL_RID,"
        + " NULL A_SISNKAI_CD"
        // CWK2-0110PT2 修正終了
        + " FROM"
        + " E_SITEN@@@DB_LINK@@@ SITEN,"
        + " E_EIGYO@@@DB_LINK@@@ EIGYO,"
        + " E_SC@@@DB_LINK@@@ SC"
        + " WHERE"
        + " SC.A_SITEN_CD = SITEN.A_SITEN_CD"
        + " AND SC.A_EIGYO_CD = EIGYO.A_EIGYO_CD"
        // CWK2-0110PT2 修正開始
//        // CWK2-0065SI4 修正開始
////        + " AND SITEN.A_GENYOU_FLG = 1"
////        + " AND EIGYO.A_GENYOU_FLG = 1"
////        + " AND SC.A_GENYOU_FLG = 1"
////        + " AND SC.A_SC_CD = ?";
//        + " AND SC.A_SC_CD = ?"
//        + " ORDER BY SITEN.A_YUKO_END_DT desc,"
//        + " EIGYO.A_YUKO_END_DT desc,"
//        + " SC.A_YUKO_END_DT desc";
//        // CWK2-0065SI4 修正終了
        + " AND SC.A_SC_CD = ?"
        + " ORDER BY"
        + " SITEN.A_GENYOU_FLG desc,"
        + " EIGYO.A_GENYOU_FLG desc,"
        + " SC.A_GENYOU_FLG desc,"
        + " SITEN.A_YUKO_FROM_DT desc,"
        + " EIGYO.A_YUKO_FROM_DT desc,"
        + " SC.A_YUKO_FROM_DT desc,"
        + " SITEN.A_SITEN_RID desc,"
        + " EIGYO.A_EIGYO_RID desc,"
        + " SC.A_SC_RID desc";
        // CWK2-0110PT2 修正終了

    /**
     * SQL 文です。
     * ビルＩＤ設定なし、サービスセンタＣＤ設定なし、県域支店ＣＤ設定ありの場合です。
     */
    private static final String SELECT_SQL3 = "SELECT " + HINT
        + " SITEN.A_SITEN_CD A_SITEN_CD,"
        + " SITEN.A_SITEN_RID A_SITEN_RID,"
        + " EIGYO.A_EIGYO_CD A_EIGYO_CD,"
        + " EIGYO.A_EIGYO_RID A_EIGYO_RID,"
        + " NULL A_SC_CD,"
        + " NULL A_SC_RID,"
        + " NULL A_BILL_ID,"
        // CWK2-0110PT2 修正開始
//        + " NULL A_BILL_RID"
        + " NULL A_BILL_RID,"
        + " NULL A_SISNKAI_CD"
        // CWK2-0110PT2 修正終了
        + " FROM"
        + " E_SITEN@@@DB_LINK@@@ SITEN,"
        + " E_EIGYO@@@DB_LINK@@@ EIGYO"
        + " WHERE"
        + " EIGYO.A_SITEN_CD = SITEN.A_SITEN_CD"
        // CWK2-0110PT2 修正開始
//        // CWK2-0065SI4 修正開始
////        + " AND SITEN.A_GENYOU_FLG = 1"
////        + " AND EIGYO.A_GENYOU_FLG = 1"
////        + " AND EIGYO.A_EIGYO_CD = ?";
//        + " AND EIGYO.A_EIGYO_CD = ?"
//        + " ORDER BY SITEN.A_YUKO_END_DT desc,"
//        + " EIGYO.A_YUKO_END_DT desc";
//        // CWK2-0065SI4 修正終了
        + " AND EIGYO.A_EIGYO_CD = ?"
        + " ORDER BY"
        + " SITEN.A_GENYOU_FLG desc,"
        + " EIGYO.A_GENYOU_FLG desc,"
        + " SITEN.A_YUKO_FROM_DT desc,"
        + " EIGYO.A_YUKO_FROM_DT desc,"
        + " SITEN.A_SITEN_RID desc,"
        + " EIGYO.A_EIGYO_RID desc";
        // CWK2-0110PT2 修正終了

    /**
     * SQL 文です。
     * ビルＩＤ設定なし、サービスセンタＣＤ設定なし、県域支店ＣＤ設定なし、支店ＣＤありの場合です。
     */
    private static final String SELECT_SQL4 = "SELECT " + HINT
        + " SITEN.A_SITEN_CD A_SITEN_CD,"
        + " SITEN.A_SITEN_RID A_SITEN_RID,"
        + " NULL A_EIGYO_CD,"
        + " NULL A_EIGYO_RID,"
        + " NULL A_SC_CD,"
        + " NULL A_SC_RID,"
        + " NULL A_BILL_ID,"
        // CWK2-0110PT2 修正開始
//        + " NULL A_BILL_RID"
        + " NULL A_BILL_RID,"
        + " NULL A_SISNKAI_CD"
        // CWK2-0110PT2 修正終了
        + " FROM"
        + " E_SITEN@@@DB_LINK@@@ SITEN"
        + " WHERE"
        // CWK2-0110PT2 修正開始
//        // CWK2-0065SI4 修正開始
////        + " SITEN.A_GENYOU_FLG = 1"
////        + " AND SITEN.A_SITEN_CD = ?";
//        + " SITEN.A_SITEN_CD = ?"
//        + " ORDER BY SITEN.A_YUKO_END_DT desc";
//        // CWK2-0065SI4 修正終了
        + " SITEN.A_SITEN_CD = ?"
        + " ORDER BY"
        + " SITEN.A_GENYOU_FLG desc,"
        + " SITEN.A_YUKO_FROM_DT desc,"
        + " SITEN.A_SITEN_RID desc";
        // CWK2-0110PT2 修正終了

    // CWK2-0251PT2 追加開始
    /**
     * SQL判定フラグ（ビルＩＤ有り）です。
     */
    private static final int SQL_FLG_BILL = 1;

    /**
     * SQL判定フラグ（サービスセンタＣＤ有り）です。
     */
    private static final int SQL_FLG_SC = 2;

    /**
     * SQL判定フラグ（県域支店ＣＤ有り）です。
     */
    private static final int SQL_FLG_EIGYO = 3;

    /**
     * SQL判定フラグ（ブロック支店ＣＤ有り）です。
     */
    private static final int SQL_FLG_SITEN = 4;
    // CWK2-0251PT2 追加終了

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
        ResultSet rsBase = null;
        ResultSetWrap rs = null;
        List result = null;

        try {
            // ビジネスオブジェクトを取得します。
            EventHistoryManageBO req = (EventHistoryManageBO) bo;

            // SQL文を生成します。
            String sql = null;

            // CWK2-0251 PT2 修正開始
//            // ビルＩＤ設定ありの場合です。
//            if (req.getBillId() != null) {
//                sql = SELECT_SQL1;
//            } else {
//                // ビルＩＤ設定なし、サービスセンタＣＤ設定ありの場合です。
//                if (req.getScCd() != NullValueConstants.INT_NULL) {
//                    sql = SELECT_SQL2;
//                } else {
//                    // ビルＩＤ設定なし、サービスセンタＣＤ設定なし、県域支店ＣＤ設定ありの場合です。
//                    if (req.getEigyoCd() != NullValueConstants.INT_NULL) {
//                        sql = SELECT_SQL3;
//                    } else {
//                        // ビルＩＤ設定なし、サービスセンタＣＤ設定なし、県域支店ＣＤ設定なし、支店ＣＤありの場合です。
//                        if (req.getSitenCd() != NullValueConstants.INT_NULL) {
//                            sql = SELECT_SQL4;
//                        } else {
//                            // なにか一つは必須　設定なければ、すべてのフィールドNULLを設定して返却します。
//                            result = new ArrayList();
//
//                            // １レコード分の検索結果をMapにセットします
//                            Map row = new HashMap();
//
//                            row.put(EventHistoryManageBO.SITEN_CD_KEY, null);
//                            row.put(EventHistoryManageBO.SITEN_RID_KEY, null);
//                            row.put(EventHistoryManageBO.EIGYO_CD_KEY, null);
//                            row.put(EventHistoryManageBO.EIGYO_RID_KEY, null);
//                            row.put(EventHistoryManageBO.SC_CD_KEY, null);
//                            row.put(EventHistoryManageBO.SC_RID_KEY, null);
//                            row.put(EventHistoryManageBO.BILL_ID_KEY, null);
//                            row.put(EventHistoryManageBO.BILL_RID_KEY, null);
//                            // CWK2-0110PT2 追加行
//                            row.put(EventHistoryManageBO.SISNKAI_CD_KEY, null);
//
//                            // セットが完了したMapをリストに追加します
//                            result.add(row);
//
//                            // 返却します。
//                            return result;
//                        }
//                    }
//                }
//            }
            // SQL判定フラグ
            int sqlFlg = 0;

            // ビルＩＤ設定ありの場合です。
            if (req.getBillId() != null
                    && (req.getBillRid() == NullValueConstants.LONG_NULL
                    || req.getSisnkaiBiCd() == NullValueConstants.INT_NULL
                    || req.getScCd() == NullValueConstants.INT_NULL)) {
                sql = SELECT_SQL1;
                sqlFlg = SQL_FLG_BILL;
            // ビルＩＤ設定なし、サービスセンタＣＤ設定ありの場合です。
            } else if (req.getScCd() != NullValueConstants.INT_NULL
                    && (req.getScRid() == NullValueConstants.LONG_NULL
                    || req.getEigyoCd() == NullValueConstants.INT_NULL)) {
                sql = SELECT_SQL2;
                sqlFlg = SQL_FLG_SC;
            // ビルＩＤ設定なし、サービスセンタＣＤ設定なし、県域支店ＣＤ設定ありの場合です。
            } else if (req.getEigyoCd() != NullValueConstants.INT_NULL
                    && (req.getEigyoRid() == NullValueConstants.LONG_NULL
                    || req.getSitenCd() == NullValueConstants.INT_NULL)) {
                sql = SELECT_SQL3;
                sqlFlg = SQL_FLG_EIGYO;
            // ビルＩＤ設定なし、サービスセンタＣＤ設定なし、県域支店ＣＤ設定なし、支店ＣＤありの場合です。
            } else if (req.getSitenCd() != NullValueConstants.INT_NULL
                    && req.getSitenRid() == NullValueConstants.LONG_NULL) {
                sql = SELECT_SQL4;
                sqlFlg = SQL_FLG_SITEN;
            // なにか一つは必須　設定なければ、すべてのフィールドNULLを設定して返却します。
            } else {
                result = new ArrayList();
                // １レコード分の検索結果をMapにセットします
                Map row = new HashMap();

                row.put(EventHistoryManageBO.SITEN_CD_KEY, null);
                row.put(EventHistoryManageBO.SITEN_RID_KEY, null);
                row.put(EventHistoryManageBO.EIGYO_CD_KEY, null);
                row.put(EventHistoryManageBO.EIGYO_RID_KEY, null);
                row.put(EventHistoryManageBO.SC_CD_KEY, null);
                row.put(EventHistoryManageBO.SC_RID_KEY, null);
                row.put(EventHistoryManageBO.BILL_ID_KEY, null);
                row.put(EventHistoryManageBO.BILL_RID_KEY, null);
                // CWK2-0110PT2 追加行
                row.put(EventHistoryManageBO.SISNKAI_CD_KEY, null);

                // セットが完了したMapをリストに追加します
                result.add(row);

                // 返却します。
                return result;
            }
            // CWK2-0251 PT2 修正終了

            // DBリンク名が設定されている場合は、各テーブルにDBリンク名をつける。
            String strDbLink = ((EventHistoryManageBO)bo).getDblinkNm();
            if (strDbLink != null && strDbLink.length() > 0) {
                sql = sql.replaceAll("@@@DB_LINK@@@", "@".concat(strDbLink));
            } else {
                sql = sql.replaceAll("@@@DB_LINK@@@", "");
            }

            // 検索処理を行います。
            pstmt = conn.prepareStatement(sql);

            // CWK2-0251PT2 修正開始
//            // ビルＩＤ設定ありの場合です。
//            if (req.getBillId() != null) {
//                pstmt.setString(1, req.getBillId());
//            } else {
//                // ビルＩＤ設定なし、サービスセンタＣＤ設定ありの場合です。
//                if (req.getScCd() != NullValueConstants.INT_NULL) {
//                    pstmt.setInt(1, req.getScCd());
//                } else {
//                    // ビルＩＤ設定なし、サービスセンタＣＤ設定なし、県域支店ＣＤ設定ありの場合です。
//                    if (req.getEigyoCd() != NullValueConstants.INT_NULL) {
//                        pstmt.setInt(1, req.getEigyoCd());
//                    } else {
//                        // ビルＩＤ設定なし、サービスセンタＣＤ設定なし、県域支店ＣＤ設定なし、支店ＣＤありの場合です。
//                        pstmt.setInt(1, req.getSitenCd());
//                    }
//                }
//            }
            // ビルＩＤ設定ありの場合
            if (sqlFlg == SQL_FLG_BILL) {
                pstmt.setString(1, req.getBillId());
            // ビルＩＤ設定なし、サービスセンタＣＤ設定ありの場合です。
            } else if (sqlFlg == SQL_FLG_SC) {
                pstmt.setInt(1, req.getScCd());
            // ビルＩＤ設定なし、サービスセンタＣＤ設定なし、県域支店ＣＤ設定ありの場合です。
            } else if (sqlFlg == SQL_FLG_EIGYO) {
                pstmt.setInt(1, req.getEigyoCd());
            // ビルＩＤ設定なし、サービスセンタＣＤ設定なし、県域支店ＣＤ設定なし、支店ＣＤありの場合です。
            } else if (sqlFlg == SQL_FLG_SITEN) {
                pstmt.setInt(1, req.getSitenCd());
            }
            // CWK2-0251PT2 修正終了

            // 検索を実行
            rsBase = pstmt.executeQuery();
            rs = new ResultSetWrap(rsBase);
            result = new ArrayList();

            // CWK2-0065SI4 修正開始
//            while (rs.next()) {
            if (rs.next()) {
            // CWK2-0065SI4 修正終了

                // １レコード分の検索結果をMapにセットします
                Map row = new HashMap();

                // CWK2-0251 PT2 修正開始
//                row.put(EventHistoryManageBO.SITEN_CD_KEY, new Integer(rs.getIntNull("A_SITEN_CD")));
//                row.put(EventHistoryManageBO.SITEN_RID_KEY, new Long(rs.getLongNull("A_SITEN_RID")));
//                row.put(EventHistoryManageBO.EIGYO_CD_KEY, new Integer(rs.getIntNull("A_EIGYO_CD")));
//                row.put(EventHistoryManageBO.EIGYO_RID_KEY, new Long(rs.getLongNull("A_EIGYO_RID")));
//                row.put(EventHistoryManageBO.SC_CD_KEY, new Integer(rs.getIntNull("A_SC_CD")));
//                row.put(EventHistoryManageBO.SC_RID_KEY, new Long(rs.getLongNull("A_SC_RID")));
//                row.put(EventHistoryManageBO.BILL_ID_KEY, rs.getString("A_BILL_ID"));
//                row.put(EventHistoryManageBO.BILL_RID_KEY, new Long(rs.getLongNull("A_BILL_RID")));
//                // CWK2-0110PT2 追加行
//                row.put(EventHistoryManageBO.SISNKAI_CD_KEY, new Integer(rs.getIntNull("A_SISNKAI_CD")));
                // 初期値の設定を行います。
                row.put(EventHistoryManageBO.SITEN_CD_KEY, null);
                row.put(EventHistoryManageBO.SITEN_RID_KEY, null);
                row.put(EventHistoryManageBO.EIGYO_CD_KEY, null);
                row.put(EventHistoryManageBO.EIGYO_RID_KEY, null);
                row.put(EventHistoryManageBO.SC_CD_KEY, null);
                row.put(EventHistoryManageBO.SC_RID_KEY, null);
                row.put(EventHistoryManageBO.BILL_ID_KEY, null);
                row.put(EventHistoryManageBO.BILL_RID_KEY, null);
                row.put(EventHistoryManageBO.SISNKAI_CD_KEY, null);

                // 設定内容を検索結果情報で上書きを行います。
                // ビルＩＤ設定ありの場合
                if (sqlFlg == SQL_FLG_BILL) {
                    row.put(EventHistoryManageBO.SITEN_CD_KEY, new Integer(rs.getIntNull("A_SITEN_CD")));
                    row.put(EventHistoryManageBO.SITEN_RID_KEY, new Long(rs.getLongNull("A_SITEN_RID")));
                    row.put(EventHistoryManageBO.EIGYO_CD_KEY, new Integer(rs.getIntNull("A_EIGYO_CD")));
                    row.put(EventHistoryManageBO.EIGYO_RID_KEY, new Long(rs.getLongNull("A_EIGYO_RID")));
                    row.put(EventHistoryManageBO.SC_CD_KEY, new Integer(rs.getIntNull("A_SC_CD")));
                    row.put(EventHistoryManageBO.SC_RID_KEY, new Long(rs.getLongNull("A_SC_RID")));
                    row.put(EventHistoryManageBO.BILL_ID_KEY, rs.getString("A_BILL_ID"));
                    row.put(EventHistoryManageBO.BILL_RID_KEY, new Long(rs.getLongNull("A_BILL_RID")));
                    row.put(EventHistoryManageBO.SISNKAI_CD_KEY, new Integer(rs.getIntNull("A_SISNKAI_CD")));
                // ビルＩＤ設定なし、サービスセンタＣＤ設定ありの場合です。
                } else if (sqlFlg == SQL_FLG_SC) {
                    row.put(EventHistoryManageBO.SITEN_CD_KEY, new Integer(rs.getIntNull("A_SITEN_CD")));
                    row.put(EventHistoryManageBO.SITEN_RID_KEY, new Long(rs.getLongNull("A_SITEN_RID")));
                    row.put(EventHistoryManageBO.EIGYO_CD_KEY, new Integer(rs.getIntNull("A_EIGYO_CD")));
                    row.put(EventHistoryManageBO.EIGYO_RID_KEY, new Long(rs.getLongNull("A_EIGYO_RID")));
                    row.put(EventHistoryManageBO.SC_CD_KEY, new Integer(rs.getIntNull("A_SC_CD")));
                    row.put(EventHistoryManageBO.SC_RID_KEY, new Long(rs.getLongNull("A_SC_RID")));
                    row.put(EventHistoryManageBO.SISNKAI_CD_KEY, null);
                // ビルＩＤ設定なし、サービスセンタＣＤ設定なし、県域支店ＣＤ設定ありの場合です。
                } else if (sqlFlg == SQL_FLG_EIGYO) {
                    row.put(EventHistoryManageBO.SITEN_CD_KEY, new Integer(rs.getIntNull("A_SITEN_CD")));
                    row.put(EventHistoryManageBO.SITEN_RID_KEY, new Long(rs.getLongNull("A_SITEN_RID")));
                    row.put(EventHistoryManageBO.EIGYO_CD_KEY, new Integer(rs.getIntNull("A_EIGYO_CD")));
                    row.put(EventHistoryManageBO.EIGYO_RID_KEY, new Long(rs.getLongNull("A_EIGYO_RID")));
                // ビルＩＤ設定なし、サービスセンタＣＤ設定なし、県域支店ＣＤ設定なし、支店ＣＤありの場合です。
                } else if (sqlFlg == SQL_FLG_SITEN) {
                    row.put(EventHistoryManageBO.SITEN_CD_KEY, new Integer(rs.getIntNull("A_SITEN_CD")));
                    row.put(EventHistoryManageBO.SITEN_RID_KEY, new Long(rs.getLongNull("A_SITEN_RID")));
                }
                // CWK2-0251 PT2 修正終了

                // セットが完了したMapをリストに追加します
                result.add(row);
            }
        } finally {
            if (rs != null) {
                try {
                    rsBase.close();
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
 * $Log: EventHistoryRidGetSitenDAO.java,v $
 * Revision 1.3  2017/06/26 09:36:51  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */
