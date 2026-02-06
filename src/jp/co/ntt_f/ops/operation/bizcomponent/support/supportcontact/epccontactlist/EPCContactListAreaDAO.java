package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.epccontactlist;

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
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist.EPCContactListReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist.EPCContactListResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 電力会社連絡先一覧件数取得用クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 */
public class EPCContactListAreaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EPCContactListAreaDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電力会社連絡先一覧件数取得用DAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
            "EPCContactListAreaDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(EPCContactListAreaDAO.class);

    /**
     * <p>[概 要] 監視エリアを取得します。</p>
     * <p>[詳 細] 統制措置者端末、監視端末の通常モード時のエリアを表します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param bo 検索条件
     * @return エリア情報
     * @throws SQLException SQL例外 コンポーネント実行例外
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + FUNCTION_NAME + "] " + FUNCTION_NAME);
            MHH.debug("bo:" + bo);
        }
        List lst = new ArrayList();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        //リクエストを取得
        EPCContactListReqBO req = (EPCContactListReqBO) bo;

        try {
            String strSql = "SELECT DISTINCT "
                    + "KA.A_SITEN_CD, KA.A_EIGYO_CD, KA.A_SC_CD, KA.A_BILL_ID "
                    + "FROM E_KTERM_KOAREA KA, E_SITEN ST " + "WHERE "
                    + "ST.A_OPSSBT_CD = ? AND " + "ST.A_GENYOU_FLG= ? AND "
                    + "KA.A_SITEN_CD  = ST.A_SITEN_CD and "
                    + "KA.A_TERM_ID   = ?";

            pstmt = conn.prepareStatement(strSql);

            // SQL のパラメータ
            pstmt.setString(1, req.getSetuzokuOpcCd());
            pstmt.setInt(2, GenyouFlgConstants.FLAG_ON);
            pstmt.setString(3, req.getTermId());

            // SQL の実行
            rs = pstmt.executeQuery();

            //検索結果をBOに格納
            while (rs.next()) {
                Map record = new HashMap();
                record.put(EPCContactListResBO.SITEN_CD, new Integer(rs
                        .getInt("A_SITEN_CD")));
                record.put(EPCContactListResBO.EIGYO_CD, new Integer(rs
                        .getInt("A_EIGYO_CD")));
                record.put(EPCContactListResBO.SC_CD, new Integer(rs
                        .getInt("A_SC_CD")));

                record.put(EPCContactListResBO.BILL_ID, rs
                        .getString("A_BILL_ID"));

                //リストに検索結果を1件追加します。
                lst.add(record);
            }
        } catch (SQLException e) {
            throw (e);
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
            if (MHH.isDebug()) {
                MHH.debug("result:" + lst);
                MHH.debug("End [" + FUNCTION_NAME + "] " + FUNCTION_NAME);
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
 * $Log: EPCContactListAreaDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */