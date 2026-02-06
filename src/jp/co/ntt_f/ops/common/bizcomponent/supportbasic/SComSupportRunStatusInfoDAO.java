package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.UsKbnConstants;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportRunStatusBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 運転状態情報検索のDAOクラスです。</p>
 * <p>[詳 細] 指定監視装置の運転状態情報を検索します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 */
public class SComSupportRunStatusInfoDAO extends SComDBAccessDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportRunStatusInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態情報検索DAO";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SComSupportRunStatusInfoDAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.
            getMessageHandlingHelper(SComSupportRunStatusInfoDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SComSupportRunStatusInfoDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT " + HINT
            + " A.A_SKNKOMOKU_NM, "
            + " A.A_SHORI_NO, "
            + " B.A_SITEN_CD, "
            + " B.A_EIGYO_CD, "
            + " B.A_SC_CD, "
            + " B.A_BILL_ID, "
            + " B.A_SOTI_ID, "
            + " B.A_SOTI_IF_CD, "
            + " C.A_KO_SOTI_ID "

            + " FROM E_SIKENKOMOKU A, E_SOTI B, E_SOUCI_TREE C "
            + " WHERE A.A_US_KBN(+) = " + UsKbnConstants.STATE_INFO + " "
            + " AND A.A_SIKENGRP_CD(+) = B.A_SIKENGRP_CD "
            + " AND C.A_SOTI_ID(+) = B.A_SOTI_ID "
            + " AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ";

    /**
     * <p>[概 要] 検索処理を行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param sotiIdList 監視装置ＩＤリスト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, String[] sotiIdList) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("sotiIdList:" + sotiIdList);
        }

        PreparedStatement pstmt = null;
        ResultSet rsBase = null;
        ResultSetWrap rs = null;
        List result = null;

        try {
            String sql = SELECT_SQL
                + " AND (" + appendListCondition("B.A_SOTI_ID", sotiIdList) + ") "
                + " ORDER BY B.A_SOTI_ID, C.A_KO_SOTI_ID ";

            pstmt = conn.prepareStatement(sql);

            rsBase = pstmt.executeQuery();
            rs = new ResultSetWrap(rsBase);

            result = new ArrayList();

            while (rs.next()) {
                SupportRunStatusBO runStatusBO = new SupportRunStatusBO();
                runStatusBO.setSitenCd(rs.getIntNull("A_SITEN_CD"));
                runStatusBO.setEigyoCd(rs.getIntNull("A_EIGYO_CD"));
                runStatusBO.setScCd(rs.getIntNull("A_SC_CD"));
                runStatusBO.setBillId(rs.getString("A_BILL_ID"));
                runStatusBO.setSotiId(rs.getString("A_SOTI_ID"));
                runStatusBO.setSotiIfCd(rs.getIntNull("A_SOTI_IF_CD"));
                runStatusBO.setKoSotiId(rs.getString("A_KO_SOTI_ID"));
                runStatusBO.setSknkomokuNm(rs.getString("A_SKNKOMOKU_NM"));
                runStatusBO.setShoriNo(rs.getString("A_SHORI_NO"));
                result.add(runStatusBO);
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
    private String appendListCondition(String columnName, String[] list) {

        if (list == null || list.length < 1) {
            return "";
        }

        // リストの内容が250件以上あった場合はORでつなぎます。
        StringBuffer buf = new StringBuffer();
        buf.append(columnName + " IN (");

        for (int i = 0; i < list.length; i++) {

            buf.append("'").append(list[i]).append("'");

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
 * $Log: SComSupportRunStatusInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */