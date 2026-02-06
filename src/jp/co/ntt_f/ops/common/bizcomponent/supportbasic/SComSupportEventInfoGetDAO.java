package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応連絡先一覧のヘッダ情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/08/01 内海 淳 初版
 */
public class SComSupportEventInfoGetDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportEventInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SComSupportEventInfoGetDAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT_TAIOU =
            DBUtil.createSelHint("INDEX(E_TAIOU E_TAIOU_P) "
                    + "INDEX(E_SISNKAI E_SISNKAI_P)", "SComSupportEventInfoGetDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT_TAIOUR =
            DBUtil.createSelHint("INDEX(E_TAIOU E_TAIOUR_P) "
                    + "INDEX(E_TAIOU E_TAIOU_P) "
                    + "INDEX(E_SISNKAI E_SISNKAI_P)", "SComSupportEventInfoGetDAO");

    /**
     * SQL 文です。
     */
    private static final String SQL_SELECT_TAIOU = "SELECT " + HINT_TAIOU
            + "E_TAIOU.A_TAIOU_ID TAIOU_ID, "
            + "E_TAIOU.A_TAIOU_NO TAIOU_NO, "
            + "E_TAIOU.A_SITEN_CD SITEN_CD, "
            + "E_TAIOU.A_SITEN_RID SITEN_RID, "
            + "E_TAIOU.A_EIGYO_CD EIGYO_CD, "
            + "E_TAIOU.A_EIGYO_RID EIGYO_RID, "
            + "E_TAIOU.A_SC_CD SC_CD, "
            + "E_TAIOU.A_SC_RID SC_RID, "
            + "E_TAIOU.A_BILL_ID BILL_ID, "
            + "E_TAIOU.A_BILL_RID BILL_RID, "
            + "E_TAIOU.A_BILL_TA_NM BILL_TA_NM, "
            + "E_TAIOU.A_FLOOR_CD FLOOR_CD, "
            + "E_TAIOU.A_FLOOR_TA_NM FLOOR_TA_NM, "
            + "E_TAIOU.A_SOTI_ID SOTI_ID, "
            + "E_TAIOU.A_KSOUCHI_RID KSOUCHI_RID, "
            + "E_TAIOU.A_TAIOU_SOT_NM TAIOU_SOT_NM, "
            + "E_SISNKAI.A_SISNKAI_CD SISNKAI_BK_CD, "
            + "E_TAIOU.A_SISNKAI_BK_RID SISNKAI_BK_RID, "
            + "E_TAIOU.A_SISNKAI_SOTA_CD SISNKAI_SOTA_CD, "
            + "E_TAIOU.A_SISNKAI_SO_RID SISNKAI_SO_RID, "
            + "E_TAIOU.A_SISNKAI_TA_NM SISNKAI_NM, "
            + "E_TAIOU.A_SISNJGSH_CD SISNJGSH_CD, "
            + "E_TAIOU.A_SISNJGSH_RID SISNJGSH_RID, "
            + "E_TAIOU.A_KEIHOU_TA_NM KEIHOU_TA_NM, "
            + "E_TAIOU.A_KEIHOUSBT_NM KEIHOUSBT_NM, "
            + "E_TAIOU.A_TAIOUBUNRUI_NM TAIOUBUNRUI_NM "
        + "FROM "
            + "E_TAIOU, E_SISNKAI "
        + "WHERE E_TAIOU.A_TAIOU_ID = ? "
        + "AND E_TAIOU.A_SISNKAI_BK_RID = E_SISNKAI.A_SISNKAI_RID(+)";

    /**
     * SQL 文です。
     */
    private static final String SQL_SELECT_TAIOUR = "SELECT " + HINT_TAIOUR
            + "E_TAIOUR.A_TAIOU_ID TAIOU_ID, "
            + "E_TAIOU.A_TAIOU_NO TAIOU_NO, "
            + "E_TAIOUR.A_SITEN_CD SITEN_CD, "
            + "E_TAIOUR.A_SITEN_RID SITEN_RID, "
            + "E_TAIOUR.A_EIGYO_CD EIGYO_CD, "
            + "E_TAIOUR.A_EIGYO_RID EIGYO_RID, "
            + "E_TAIOUR.A_SC_CD SC_CD, "
            + "E_TAIOUR.A_SC_RID SC_RID, "
            + "E_TAIOUR.A_BILL_ID BILL_ID, "
            + "E_TAIOUR.A_BILL_RID BILL_RID, "
            + "E_TAIOUR.A_BILL_TA_NM BILL_TA_NM, "
            + "E_TAIOUR.A_FLOOR_CD FLOOR_CD, "
            + "E_TAIOUR.A_FLOOR_TA_NM FLOOR_TA_NM, "
            + "E_TAIOUR.A_SOTI_ID SOTI_ID, "
            + "E_TAIOUR.A_KSOUCHI_RID KSOUCHI_RID, "
            + "E_TAIOUR.A_TAIOU_SOT_NM TAIOU_SOT_NM, "
            + "E_SISNKAI.A_SISNKAI_CD SISNKAI_BK_CD, "
            + "E_TAIOUR.A_SISNKAI_BK_RID SISNKAI_BK_RID, "
            + "E_TAIOUR.A_SISNKAI_SOTA_CD SISNKAI_SOTA_CD, "
            + "E_TAIOUR.A_SISNKAI_SO_RID SISNKAI_SO_RID, "
            + "E_TAIOUR.A_SISNKAI_TA_NM SISNKAI_NM, "
            + "E_TAIOUR.A_SISNJGSH_CD SISNJGSH_CD, "
            + "E_TAIOUR.A_SISNJGSH_RID SISNJGSH_RID, "
            + "E_TAIOUR.A_KEIHOU_TA_NM KEIHOU_TA_NM, "
            + "E_TAIOUR.A_KEIHOUSBT_NM KEIHOUSBT_NM, "
            + "E_TAIOUR.A_TAIOUBUNRUI_NM TAIOUBUNRUI_NM "
        + "FROM "
            + "E_TAIOUR, E_TAIOU, E_SISNKAI "
        + "WHERE E_TAIOUR.A_TAIOU_ID = E_TAIOU.A_TAIOU_ID "
        + "AND E_TAIOUR.A_TAIOU_RID = ? "
        + "AND E_TAIOUR.A_SISNKAI_BK_RID = E_SISNKAI.A_SISNKAI_RID(+)";

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dbConn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection dbConn, IBusinessObject bo) throws SQLException {

        // レスポンスＢＯです。
        SComSupportEventInfoBO req = null;
        // ＤＢコネクションです。
        DBConnection conn = null;
        // プリペアードステートメントです。
        PreparedStatement pstmt = null;
        // リザルトセットです。
        ResultSet rs = null;
        // レコードを格納するＭＡＰです。
        HashMap record  = null;

        ArrayList lst = new ArrayList();

        // リクエストを取得
        req = (SComSupportEventInfoBO)bo;

        // コネクションの受け渡し
        conn = dbConn;

        try {
            record = new HashMap();
            if (req.getTaiouId() != NullValueConstants.LONG_NULL) {
                // 対応基本IDより、対応基本情報の取得を行います。
                pstmt = conn.prepareStatement(SQL_SELECT_TAIOU);
                // select条件句を設定します。
                pstmt.setLong(1, req.getTaiouId());
            } else {
                // 対応履歴IDより、対応履歴情報の取得を行います。
                pstmt = conn.prepareStatement(SQL_SELECT_TAIOUR);
                // select条件句を設定します。
                pstmt.setLong(1, req.getTaiouRid());
            }

            // 検索を実行
            rs = pstmt.executeQuery();

            // 検索結果をBOに格納
            if (rs.next()) {
                record.put(SComSupportEventInfoBO.TAIOU_ID_KEY,
                        rs.getString(SComSupportEventInfoBO.TAIOU_ID_KEY));
                record.put(SComSupportEventInfoBO.TAIOU_NO_KEY,
                        rs.getString(SComSupportEventInfoBO.TAIOU_NO_KEY));
                record.put(SComSupportEventInfoBO.SITEN_CD_KEY,
                        rs.getString(SComSupportEventInfoBO.SITEN_CD_KEY));
                record.put(SComSupportEventInfoBO.SITEN_RID_KEY,
                        rs.getString(SComSupportEventInfoBO.SITEN_RID_KEY));
                record.put(SComSupportEventInfoBO.EIGYO_CD_KEY,
                        rs.getString(SComSupportEventInfoBO.EIGYO_CD_KEY));
                record.put(SComSupportEventInfoBO.EIGYO_RID_KEY,
                        rs.getString(SComSupportEventInfoBO.EIGYO_RID_KEY));
                record.put(SComSupportEventInfoBO.SC_CD_KEY,
                        rs.getString(SComSupportEventInfoBO.SC_CD_KEY));
                record.put(SComSupportEventInfoBO.SC_RID_KEY,
                        rs.getString(SComSupportEventInfoBO.SC_RID_KEY));
                record.put(SComSupportEventInfoBO.BILL_ID_KEY,
                        rs.getString(SComSupportEventInfoBO.BILL_ID_KEY));
                record.put(SComSupportEventInfoBO.BILL_RID_KEY,
                        rs.getString(SComSupportEventInfoBO.BILL_RID_KEY));
                record.put(SComSupportEventInfoBO.BILL_TA_NM_KEY,
                        rs.getString(SComSupportEventInfoBO.BILL_TA_NM_KEY));
                record.put(SComSupportEventInfoBO.FLOOR_CD_KEY,
                        rs.getString(SComSupportEventInfoBO.FLOOR_CD_KEY));
                record.put(SComSupportEventInfoBO.FLOOR_TA_NM_KEY,
                        rs.getString(SComSupportEventInfoBO.FLOOR_TA_NM_KEY));
                record.put(SComSupportEventInfoBO.SOTI_ID_KEY,
                        rs.getString(SComSupportEventInfoBO.SOTI_ID_KEY));
                record.put(SComSupportEventInfoBO.KSOUCHI_RID_KEY,
                        rs.getString(SComSupportEventInfoBO.KSOUCHI_RID_KEY));
                record.put(SComSupportEventInfoBO.TAIOU_SOT_NM_KEY,
                        rs.getString(SComSupportEventInfoBO.TAIOU_SOT_NM_KEY));
                record.put(SComSupportEventInfoBO.SISNKAI_BK_CD_KEY,
                        rs.getString(SComSupportEventInfoBO.SISNKAI_BK_CD_KEY));
                record.put(SComSupportEventInfoBO.SISNKAI_BK_RID_KEY,
                        rs.getString(SComSupportEventInfoBO.SISNKAI_BK_RID_KEY));
                record.put(SComSupportEventInfoBO.SISNKAI_SOTA_CD_KEY,
                        rs.getString(SComSupportEventInfoBO.SISNKAI_SOTA_CD_KEY));
                record.put(SComSupportEventInfoBO.SISNKAI_SO_RID_KEY,
                        rs.getString(SComSupportEventInfoBO.SISNKAI_SO_RID_KEY));
                record.put(SComSupportEventInfoBO.SISNKAI_NM_KEY,
                        rs.getString(SComSupportEventInfoBO.SISNKAI_NM_KEY));
                record.put(SComSupportEventInfoBO.SISNJGSH_CD_KEY,
                        rs.getString(SComSupportEventInfoBO.SISNJGSH_CD_KEY));
                record.put(SComSupportEventInfoBO.SISNJGSH_RID_KEY,
                        rs.getString(SComSupportEventInfoBO.SISNJGSH_RID_KEY));
                record.put(SComSupportEventInfoBO.KEIHOU_TA_NM_KEY,
                        rs.getString(SComSupportEventInfoBO.KEIHOU_TA_NM_KEY));
                record.put(SComSupportEventInfoBO.KEIHOUSBT_NM_KEY,
                        rs.getString(SComSupportEventInfoBO.KEIHOUSBT_NM_KEY));
                record.put(SComSupportEventInfoBO.TAIOUBUNRUI_NM_KEY,
                        rs.getString(SComSupportEventInfoBO.TAIOUBUNRUI_NM_KEY));
            }
            // リストに検索結果を1件追加します。
            lst.add(record);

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
 * $Log: SComSupportEventInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
