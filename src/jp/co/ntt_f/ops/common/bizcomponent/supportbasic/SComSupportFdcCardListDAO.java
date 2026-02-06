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
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportFdcCardBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応基本故障カード情報検索のDAOクラスです。</p>
 * <p>[詳 細] 指定対応基本IDの故障カード情を検索します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/23 CWK2-0193PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 * @author 2006/06/23 山口 優 CWK2-0193PT2 SQL改善対応
 */

public class SComSupportFdcCardListDAO
        implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportFdcCardListDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応基本故障カード情報検索DAO";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SComSupportFdcCardListDAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.
            getMessageHandlingHelper(SComSupportFdcCardListDAO.class);

    /**
     * ヒント句です。
     */
    // CWK2-0193PT2 修正開始
//    private static final String HINT = DBUtil.createSelHint("",
//            "SComSupportFdcCardListDAO");
    private static final String HINT =
        DBUtil.createSelHint("INDEX(E_KOSYO E_KOSYO_U1)", "SComSupportFdcCardListDAO");
    // CWK2-0193PT2 修正終了

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =  "SELECT "
            + HINT
            + " A_TAIOU_ID, "
            + " A_FDC_ID, "
            + " A_CARD_NO, "
            + " A_SOPHIA_CARD_NO "
            + "FROM E_KOSYO ";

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
        List result = null;

        try {
            SupportInfoReqBO req = (SupportInfoReqBO) bo;

            String sql = SELECT_SQL;

            long[] idList = req.getTaiouIdList();
            sql = sql
                + "WHERE (" + appendListCondition("A_TAIOU_ID", idList) + ") "
                + "ORDER BY A_TAIOU_ID,A_FDC_ID ";

            pstmt = conn.prepareStatement(sql);

            rsBase = pstmt.executeQuery();
            rs = new ResultSetWrap(rsBase);

            result = new ArrayList();

            while (rs.next()) {
                SupportFdcCardBO fdcCardBO = new SupportFdcCardBO();

                fdcCardBO.setCardNo(rs.getString("A_CARD_NO"));
                fdcCardBO.setFdcId(rs.getLongNull("A_FDC_ID"));
                fdcCardBO.setSophiaCardNo(rs.getString("A_SOPHIA_CARD_NO"));
                fdcCardBO.setTaiouId(rs.getLongNull("A_TAIOU_ID"));
                result.add(fdcCardBO);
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
                MHH.debug("result:" + result);
                MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            }
        }

        return result;
    }

    /**
     * <p>[概 要] リストで渡って来た条件をIN句の中に追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 条件をセットするカラム名
     * @param list 追加する条件
     * @return リストに追加する条件
     */
    private String appendListCondition(String columnName, long[] list) {

        if (list == null || list.length < 1) {
            return "";
        }

        // リストの内容が250件以上あった場合はORでつなぎます。
        StringBuffer buf = new StringBuffer();
        buf.append(columnName + " IN (");

        for (int i = 0; i < list.length; i++) {

            buf.append(list[i]);

            if (i != 0 && i % 248 == 0 && i != (list.length - 1)) {
                buf.append(") OR " + columnName + " IN (");
            } else if (i == (list.length - 1)) {
                buf.append(")");
            } else {
                buf.append(", ");
            }
        }

        return buf.toString();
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
 * $Log: SComSupportFdcCardListDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */