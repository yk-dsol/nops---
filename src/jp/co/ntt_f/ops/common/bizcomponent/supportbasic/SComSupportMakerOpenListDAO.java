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
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportMakerOpenBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応基本メーカ公開情報検索のDAOクラスです。</p>
 * <p>[詳 細] 指定対応基本IDのメーカ公開情を検索します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/4/05 CWK2-0236 SI3 SQL改善対応。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 * @author 2006/4/05 中村 哲也 CWK2-0236 SI3 SQL改善
 */

public class SComSupportMakerOpenListDAO
        implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportMakerOpenListDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応基本メーカ公開情報検索DAO";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SComSupportMakerOpenListDAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.
            getMessageHandlingHelper(SComSupportMakerOpenListDAO.class);

    // CWK2-0236 SI3 修正開始
//    /**
//     * ヒント句です。
//     */
//    private static final String HINT = DBUtil.createSelHint("",
//            "SComSupportMakerOpenListDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT =
                DBUtil.createSelHint("INDEX(E_MAKERKOUKAI E_MAKERKOUKAI_N1)",
                                     "SComSupportMakerOpenListDAO");
    // CWK2-0236 SI3 修正終了

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =  "SELECT "
            + HINT
            + " A_TAIOU_ID, "
            + " A_MAKER_ID, "
            + " A_MAKER_CD, "
            + " A_MAKER_NM "
            + "FROM E_MAKERKOUKAI ";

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

            sql = sql + "WHERE (" + appendListCondition("A_TAIOU_ID", idList) + ") "
            + "ORDER BY A_TAIOU_ID,A_MAKER_ID ";

            pstmt = conn.prepareStatement(sql);

            rsBase = pstmt.executeQuery();
            rs = new ResultSetWrap(rsBase);

            result = new ArrayList();

            while (rs.next()) {
                SupportMakerOpenBO makerOpenBO = new SupportMakerOpenBO();

                makerOpenBO.setMakerCd(rs.getIntNull("A_MAKER_CD"));
                makerOpenBO.setMakerId(rs.getLongNull("A_MAKER_ID"));
                makerOpenBO.setMakerNm(rs.getString("A_MAKER_NM"));
                makerOpenBO.setTaiouId(rs.getLongNull("A_TAIOU_ID"));
                result.add(makerOpenBO);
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
 * $Log: SComSupportMakerOpenListDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */