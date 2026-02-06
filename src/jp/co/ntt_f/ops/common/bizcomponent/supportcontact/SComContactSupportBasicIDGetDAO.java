package jp.co.ntt_f.ops.common.bizcomponent.supportcontact;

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
import jp.co.ntt_f.ops.message.cs.support.supportcontact.common.SComContactHeaderGetResBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応連絡先一覧の対応基本ID取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 */
public class SComContactSupportBasicIDGetDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComContactSupportBasicIDGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SComContactSupportBasicIDGetDAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "SComContactSupportBasicIDGetDAO");

    /**
     * SQL 文です。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " A_TAIOU_ID FROM E_TAIOU WHERE"
                    + " A_SITEN_CD = ? AND A_BILL_ID = ?"
                    + " AND A_EIGYO_CD = ? AND A_SC_CD = ?";

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();
        HashMap record  = null;

        //リクエストを取得
        SComContactHeaderGetResBO req = (SComContactHeaderGetResBO)bo;

        try {
            String sql = SQL;
            if (req.getSotiId() == null) {
                sql = sql
                + " AND A_HATU_DT = (SELECT MAX(A_HATU_DT) FROM E_TAIOU"
                + " WHERE A_SITEN_CD = ? AND A_BILL_ID = ?"
                + " AND A_EIGYO_CD = ? AND A_SC_CD = ?)";
            } else {
                sql = sql
                + " AND A_SOTI_ID = ?"
                + " AND A_HATU_DT = (SELECT MAX(A_HATU_DT) FROM E_TAIOU"
                + " WHERE A_SITEN_CD = ? AND A_BILL_ID = ?"
                + " AND A_EIGYO_CD = ? AND A_SC_CD = ? AND A_SOTI_ID = ?)";
            }

            pstmt = conn.prepareStatement(sql);
            //select条件句を設定します。
            if (req.getSotiId() == null) {
                pstmt.setLong(1, req.getSitenCd());
                pstmt.setString(2, req.getBillId());
                pstmt.setInt(3, req.getEigyoCd());
                pstmt.setLong(4, req.getScCd());
                pstmt.setLong(5, req.getSitenCd());
                pstmt.setString(6, req.getBillId());
                pstmt.setInt(7, req.getEigyoCd());
                pstmt.setLong(8, req.getScCd());
            } else {
                pstmt.setLong(1, req.getSitenCd());
                pstmt.setString(2, req.getBillId());
                pstmt.setInt(3, req.getEigyoCd());
                pstmt.setLong(4, req.getScCd());
                pstmt.setString(5, req.getSotiId());
                pstmt.setLong(6, req.getSitenCd());
                pstmt.setString(7, req.getBillId());
                pstmt.setInt(8, req.getEigyoCd());
                pstmt.setLong(9, req.getScCd());
                pstmt.setString(10, req.getSotiId());
            }

            //検索を実行
            rs = pstmt.executeQuery();

            //検索結果をBOに格納
            if (rs.next()) {
                record = new HashMap();
                record.put(SComContactHeaderGetResBO.TAIOU_ID, rs.getString("A_TAIOU_ID"));
                //リストに検索結果を1件追加します。
                lst.add(record);
            }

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
 * $Log: SComContactSupportBasicIDGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */