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
// CWK2-00023S後 追加行
import jp.co.ntt_f.ops.base.util.db.IChangeableStmtCachePolicy;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 操作履歴に登録する資産管理会社、資産管理事業所の履歴ＩＤを取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/03/02 CWK2-0065SI4 対応。
 *            2006/06/06 CWK2-0110PT2 対応。
 *            2006/07/21 CWK2-0251PT2 対応。
 *            2006/12/26 CWK2-00023S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 田尻 秀信
 * @author 2006/04/03 山中 泉 CWK2-0065SI4 バグ修正
 * @author 2006/06/06 山口 優 CWK2-0110PT2 有効終了日時対応
 * @author 2006/07/21 山口 優 CWK2-0251PT2 項目自動設定対応
 * @author 2006/12/26 上間 祐芳 CWK2-00023S後 イベント履歴スキーマ不正修正
 */
public class EventHistoryRidGetSisnkaiDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryRidGetSisnkaiDAO.java,v 1.3 2017/06/26 09:37:13 chin Exp $";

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
    private static final String HINT = DBUtil.createSelHint("", "EventHistoryRidGetSisnkaiDAO");

    /**
     * SQL 文です。
     * 資産管理事業所ＣＤありの場合です。
     */
    private static final String SELECT_SQL1 = "SELECT " + HINT
        + " SISNKAI.A_SISNKAI_CD,"
        + " SISNKAI.A_SISNKAI_RID,"
        + " SISNJGSH.A_SISNJGSH_CD,"
        + " SISNJGSH.A_SISNJGSH_RID"
        + " FROM"
        + " E_SISNKAI@@@DB_LINK@@@ SISNKAI,"
        + " E_SISNJGSH@@@DB_LINK@@@ SISNJGSH"
        + " WHERE"
        + " SISNKAI.A_SISNKAI_CD = SISNJGSH.A_SISNKAI_CD(+) AND"
        // CWK2-0110PT2 修正開始
//        // CWK2-0065SI4 削除開始
////        + " SISNKAI.A_GENYOU_FLG = 1 AND"
////        + " SISNJGSH.A_GENYOU_FLG = 1 AND"
//        // CWK2-0065SI4 削除終了
//        + " SISNJGSH.A_SISNJGSH_CD = ?"
//        // CWK2-0065SI4 追加開始
//        + " ORDER BY SISNKAI.A_YUKO_END_DT desc,"
//        + " SISNJGSH.A_YUKO_END_DT desc";
//        // CWK2-0065SI4 追加終了
        + " SISNJGSH.A_SISNJGSH_CD = ?"
        + " ORDER BY"
        + " SISNKAI.A_GENYOU_FLG desc,"
        + " SISNJGSH.A_GENYOU_FLG desc,"
        + " SISNKAI.A_YUKO_FROM_DT desc,"
        + " SISNJGSH.A_YUKO_FROM_DT desc,"
        + " SISNKAI.A_SISNKAI_RID desc,"
        + " SISNJGSH.A_SISNJGSH_RID desc";
        // CWK2-0110PT2 修正終了

    /**
     * SQL 文です。
     * 資産管理事業所ＣＤ設定なし、資産管理会社ＣＤ設定ありの場合です。
     */
    private static final String SELECT_SQL2 = "SELECT " + HINT
        + " SISNKAI.A_SISNKAI_CD,"
        + " SISNKAI.A_SISNKAI_RID,"
        + " NULL A_SISNJGSH_CD,"
        + " NULL A_SISNJGSH_RID"
        + " FROM"
        + " E_SISNKAI@@@DB_LINK@@@ SISNKAI"
        + " WHERE"
        // CWK2-0110PT2 修正開始
//        // CWK2-0065SI4 削除開始
////        + " SISNKAI.A_GENYOU_FLG = 1 AND"
//        // CWK2-0065SI4 削除終了
//        + " SISNKAI.A_SISNKAI_CD = ?"
//        // CWK2-0065SI4 追加開始
//        + " ORDER BY SISNKAI.A_YUKO_END_DT desc";
//        // CWK2-0065SI4 追加終了
        + " SISNKAI.A_SISNKAI_CD = ?"
        + " ORDER BY"
        + " SISNKAI.A_GENYOU_FLG desc,"
        + " SISNKAI.A_YUKO_FROM_DT desc,"
        + " SISNKAI.A_SISNKAI_RID desc";
        // CWK2-0110PT2 修正終了

    // CWK2-0251PT2 追加開始
    /**
     * SQL判定フラグ（資産管理事業所ＣＤ有り）です。
     */
    private static final int SQL_FLG_SISNJGSH = 1;

    /**
     * SQL判定フラグ（資産管理会社ＣＤ有り）です。
     */
    private static final int SQL_FLG_SISNKAI = 2;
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

            String sql = null;

            // CWK2-0251PT2 修正開始
//            // 資産管理事業所ＣＤありの場合です。
//            if (req.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//                sql = SELECT_SQL1;
//            } else {
//                // 資産管理事業所ＣＤ設定なし、資産管理会社ＣＤ設定ありの場合です。
//                if (req.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//                    sql = SELECT_SQL2;
//                } else {
//                    // なにか一つは必須　設定なければ、すべてのフィールドNULLを設定して返却します。
//                    result = new ArrayList();
//
//                    // １レコード分の検索結果をMapにセットします
//                    Map row = new HashMap();
//
//                    row.put(EventHistoryManageBO.SISNKAI_CD_KEY, new Integer(rs.getInt("A_SISNKAI_CD")));
//                    row.put(EventHistoryManageBO.SISNKAI_RID_KEY, new Long(rs.getLong("A_SISNKAI_RID")));
//                    row.put(EventHistoryManageBO.SISNJGSH_CD_KEY, new Integer(rs.getInt("A_SISNJGSH_CD")));
//                    row.put(EventHistoryManageBO.SISNJGSH_RID_KEY, new Long(rs.getLong("A_SISNJGSH_RID")));
//
//                    // セットが完了したMapをリストに追加します
//                    result.add(row);
//
//                    // 返却します。
//                    return result;
//                }
//            }
            // SQL判定フラグ
            int sqlFlg = 0;

            // 資産管理事業所ＣＤありの場合です。
            if (req.getSisnjgshCd() != NullValueConstants.INT_NULL
                    && (req.getSisnjgshRid() == NullValueConstants.LONG_NULL
                    || req.getSisnkaiCd() == NullValueConstants.INT_NULL)) {
                sql = SELECT_SQL1;
                sqlFlg = SQL_FLG_SISNJGSH;
            // 資産管理事業所ＣＤ設定なし、資産管理会社ＣＤ設定ありの場合です。
            } else if (req.getSisnkaiCd() != NullValueConstants.INT_NULL
                    && req.getSisnkaiRid() == NullValueConstants.LONG_NULL) {
                sql = SELECT_SQL2;
                sqlFlg = SQL_FLG_SISNKAI;
            // なにか一つは必須　設定なければ、すべてのフィールドNULLを設定して返却します。
            } else {
                result = new ArrayList();

                // １レコード分の検索結果をMapにセットします
                Map row = new HashMap();

                row.put(EventHistoryManageBO.SISNKAI_CD_KEY, null);
                row.put(EventHistoryManageBO.SISNKAI_RID_KEY, null);
                row.put(EventHistoryManageBO.SISNJGSH_CD_KEY, null);
                row.put(EventHistoryManageBO.SISNJGSH_RID_KEY, null);

                // セットが完了したMapをリストに追加します
                result.add(row);

                // 返却します。
                return result;
            }
            // CWK2-0251PT2 修正終了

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
//            // 資産管理事業所ＣＤありの場合です。
//            if (req.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//                pstmt.setInt(1, req.getSisnjgshCd());
//            } else {
//                // 資産管理事業所ＣＤ設定なし、資産管理会社ＣＤ設定ありの場合です。
//                pstmt.setInt(1, req.getSisnkaiCd());
//            }
            // 資産管理事業所ＣＤありの場合です。
            if (sqlFlg == SQL_FLG_SISNJGSH) {
                pstmt.setInt(1, req.getSisnjgshCd());
            // 資産管理事業所ＣＤ設定なし、資産管理会社ＣＤ設定ありの場合です。
            } else if (sqlFlg == SQL_FLG_SISNKAI) {
                pstmt.setInt(1, req.getSisnkaiCd());
            }
            // CWK2-0251PT2 修正終了

            rsBase = pstmt.executeQuery();
            rs = new ResultSetWrap(rsBase);
            result = new ArrayList();

            // CWK2-0065SI4 修正開始
//            while (rs.next()) {
            if (rs.next()) {
            // CWK2-0065SI4 修正終了

                // １レコード分の検索結果をMapにセットします
                Map row = new HashMap();

                // CWK2-0251PT2 修正開始
//                row.put(EventHistoryManageBO.SISNKAI_CD_KEY, new Integer(rs.getIntNull("A_SISNKAI_CD")));
//                row.put(EventHistoryManageBO.SISNKAI_RID_KEY, new Long(rs.getLongNull("A_SISNKAI_RID")));
//                row.put(EventHistoryManageBO.SISNJGSH_CD_KEY, new Integer(rs.getIntNull("A_SISNJGSH_CD")));
//                row.put(EventHistoryManageBO.SISNJGSH_RID_KEY, new Long(rs.getLongNull("A_SISNJGSH_RID")));
                // 初期値の設定を行います。
                row.put(EventHistoryManageBO.SISNKAI_CD_KEY, null);
                row.put(EventHistoryManageBO.SISNKAI_RID_KEY, null);
                row.put(EventHistoryManageBO.SISNJGSH_CD_KEY, null);
                row.put(EventHistoryManageBO.SISNJGSH_RID_KEY, null);

                // 設定内容を検索結果情報で上書きを行います。
                // 資産管理事業所ＣＤありの場合です。
                if (sqlFlg == SQL_FLG_SISNJGSH) {
                    row.put(EventHistoryManageBO.SISNKAI_CD_KEY, new Integer(rs.getIntNull("A_SISNKAI_CD")));
                    row.put(EventHistoryManageBO.SISNKAI_RID_KEY, new Long(rs.getLongNull("A_SISNKAI_RID")));
                    row.put(EventHistoryManageBO.SISNJGSH_CD_KEY, new Integer(rs.getIntNull("A_SISNJGSH_CD")));
                    row.put(EventHistoryManageBO.SISNJGSH_RID_KEY, new Long(rs.getLongNull("A_SISNJGSH_RID")));
                // 資産管理事業所ＣＤ設定なし、資産管理会社ＣＤ設定ありの場合です。
                } else if (sqlFlg == SQL_FLG_SISNKAI) {
                    row.put(EventHistoryManageBO.SISNKAI_CD_KEY, new Integer(rs.getIntNull("A_SISNKAI_CD")));
                    row.put(EventHistoryManageBO.SISNKAI_RID_KEY, new Long(rs.getLongNull("A_SISNKAI_RID")));
                }
                // CWK2-0251PT2 修正終了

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
 * $Log: EventHistoryRidGetSisnkaiDAO.java,v $
 * Revision 1.3  2017/06/26 09:37:13  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */
