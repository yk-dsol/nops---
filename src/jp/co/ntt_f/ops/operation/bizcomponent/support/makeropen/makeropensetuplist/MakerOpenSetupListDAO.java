package jp.co.ntt_f.ops.operation.bizcomponent.support.makeropen.makeropensetuplist;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.message.cs.support.makeropen.makeropensetuplist.MakerOpenSetupListBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] メーカ公開情報一覧検索DAOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class MakerOpenSetupListDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MakerOpenSetupListDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
       = MessageHandlerUtil.getMessageHandlingHelper(MakerOpenSetupListDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "メーカ公開情報一覧検索";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "MakerOpenSetupListDAO");

    /**
     * 検索用の SQL 文です。
     */
        private static final String SELECT_SQL =
                      " SELECT " + HINT
                    + "       MAKER.A_MAKER_CD    AS A_MAKER_CD,  "
                    + "       MAKER.A_MAKER_NM    AS A_MAKER_NM,  "
                    + "       TAIOU.A_JOHOSBT_FLG AS A_JOHOSBT_FLG "
                    + " FROM  E_MAKERKOUKAI MAKER, "
                    + "       E_TAIOU TAIOU "
                    + " WHERE MAKER.A_TAIOU_ID = ?  "
                    + " AND   MAKER.A_TAIOU_ID = TAIOU.A_TAIOU_ID";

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
            PreparedStatement pstmt = null;
            ResultSet rs = null;
            ArrayList list = new ArrayList();
            HashMap record  = null;

            // リクエストを取得
            MakerOpenSetupListBO req = (MakerOpenSetupListBO)bo;
            try {
                pstmt = conn.prepareStatement(SELECT_SQL);
                pstmt.setLong(1, req.getTaiouId());
                // 検索を実行
                rs = pstmt.executeQuery();

                // 検索結果をBOに格納
                while (rs.next()) {
                    record = new HashMap();

                    record.put(MakerOpenSetupListBO.MAKER_CD_KEY,      rs.getString("A_MAKER_CD"));
                    record.put(MakerOpenSetupListBO.MAKER_NM_KEY,      rs.getString("A_MAKER_NM"));
                    record.put(MakerOpenSetupListBO.PUBLISH_STATE_KEY, rs.getString("A_JOHOSBT_FLG"));

                    // リストに検索結果を1件追加します。
                    list.add(record);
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
            return list;
        }

        /**
         * <p>[概 要] 警告ログを出力します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param userId ユーザーID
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
 * $Log: MakerOpenSetupListDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
