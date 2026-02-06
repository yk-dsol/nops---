package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.epccontactlist;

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
import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 電力連絡先一覧対応基本情報取得DAOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class EPCContactListGetTaiouIdDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EPCContactListGetTaiouIdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電力連絡先一覧表示対応基本情報取得処理DAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
            "EPCContactListGetDetailInfoDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(EPCContactListGetTaiouIdDAO.class);

    /**
     * 対応基本IDが存在する場合に実行する検索SQL文です。
     */
    private static final String SELECT_TAIOU = "SELECT "
            + HINT
            + " A_TAIOU_ID "     // 対応基本ID
            + " FROM E_TAIOU  "
            + " WHERE A_TAIOU_YUSEN_CD = ? "
            + " AND   TO_CHAR(A_TAIOU_HAKKOU_MDT, 'YYYY/MM/DD') = ? "
            + " AND   A_TAIOU_JYOUTAI <> " + TaiouJyoutaiCdConstants.FIN + " ";
    /**
     * <p>[概 要] 検索処理を行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + FUNCTION_NAME + "] " + FUNCTION_NAME);
            MHH.debug("bo:" + bo);
        }

        PreparedStatement pstmt = null;
        ResultSet rsBase = null;
        ResultSetWrap rs = null;
        List lst = new ArrayList();

        //リクエストを取得
        EPCContactListTaiouIdBO req = (EPCContactListTaiouIdBO) bo;

        try {

            StringBuffer sql = new StringBuffer(SELECT_TAIOU);
            if (req.getBillId() != null) {
                sql.append(" AND A_BILL_ID = '").append(req.getBillId()).append("'");
            } else {
                sql.append(" AND A_SOTI_ID = '").append(req.getSotiId()).append("'");
            }

            // リクエスト情報を条件に追加
            pstmt = conn.prepareStatement(sql.toString());
            pstmt.setInt(1, req.getTaiouYusendo());
            pstmt.setString(2, req.getHatuDt().substring(0, 10));

            //検索を実行
            rsBase = pstmt.executeQuery();
            rs = new ResultSetWrap(rsBase);
            //検索結果をBOに格納
            if (rs.next()) {
                // リストに検索結果を1件追加します。
                lst.add(rs.getString("A_TAIOU_ID"));
            }

        } catch (SQLException e) {
            throw (e);
        } finally {
            if (rs != null) {
                try {
                    rsBase.close();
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
 * $Log: EPCContactListGetTaiouIdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */