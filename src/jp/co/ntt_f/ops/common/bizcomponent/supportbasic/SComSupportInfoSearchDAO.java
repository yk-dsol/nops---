package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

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
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応情報用の排他検索用データアクセスクラスです。</p>
 * <p>[詳 細] 対応基本、対応履歴の排他検索を行うクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/12 内海 淳 初版
 */
public class SComSupportInfoSearchDAO
        implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportInfoSearchDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応情報用の排他検索用データアクセスクラス";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SComSupportInfoSearchDAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.
            getMessageHandlingHelper(SComSupportInfoSearchDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SComSupportInfoSearchDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_BASIC_SQL =
            "SELECT "
            + HINT
            + " A_TAIOU_ID"
            + " FROM"
            + " E_TAIOU"
            + " WHERE"
            + " A_TAIOU_ID = ?"
            + " FOR UPDATE NOWAIT";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_HISTORY_SQL =
            "SELECT "
            + HINT
            + " A_TAIOU_RID"
            + " FROM"
            + " E_TAIOUR"
            + " WHERE"
            + " A_TAIOU_RID = ?"
            + " FOR UPDATE NOWAIT";

    /**
     * <p>[概 要] 検索処理を行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("bo:" + bo);
        }

        PreparedStatement pstmt = null;
        ResultSet rsBase = null;
        ResultSetWrap rs = null;
        List result = new ArrayList();

        try {
            SComSupportInfoSearchBO reqBo = (SComSupportInfoSearchBO)bo;
            if (reqBo.getTaiouId() != NullValueConstants.LONG_NULL) {
                String sql = SELECT_BASIC_SQL;

                pstmt = conn.prepareStatement(sql);
                pstmt.setLong(1, reqBo.getTaiouId());

                rsBase = pstmt.executeQuery();
                rs = new ResultSetWrap(rsBase);

                result = new ArrayList();

                //検索結果をBOに格納
                while (rs.next()) {
                    // リストに検索結果を1件追加します。
                    result.add(Long.toString(rs.getLongNull("A_TAIOU_ID")));
                }
            } else if (reqBo.getTaiouRid() != NullValueConstants.LONG_NULL) {
                String sql = SELECT_HISTORY_SQL;

                pstmt = conn.prepareStatement(sql);
                pstmt.setLong(1, reqBo.getTaiouRid());

                rsBase = pstmt.executeQuery();
                rs = new ResultSetWrap(rsBase);

                result = new ArrayList();

                //検索結果をBOに格納
                while (rs.next()) {
                    // リストに検索結果を1件追加します。
                    result.add(Long.toString(rs.getLongNull("A_TAIOU_RID")));
                }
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
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
            if (MHH.isDebug()) {
                MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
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
 * $Log: SComSupportInfoSearchDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
