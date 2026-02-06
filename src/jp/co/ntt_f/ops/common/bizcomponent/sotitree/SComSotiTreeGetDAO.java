package jp.co.ntt_f.ops.common.bizcomponent.sotitree;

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
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 装置階層取得処理DAOクラスです。</p>
 * <p>[詳 細] 装置階層情報管理テーブルを検索し、対象装置を子監視装置IDに持つ監視装置IDを取得する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武正 貴嗣
 */
public class SComSotiTreeGetDAO
        implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSotiTreeGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
       = MessageHandlerUtil.getMessageHandlingHelper(SComSotiTreeGetDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置階層取得処理DAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SotiTreeGetDAO");

    /**
     * 検索用の SQL 文です。
     */
        private static final String SELECT_SQL =
                      " SELECT" + HINT
                        + " A_SOTI_ID"          // 監視装置ID
                    + " FROM"
                        + " E_SOUCI_TREE"       // 装置階層情報管理テーブル
                    + " WHERE"
                        + " A_KO_SOTI_ID = ?"   // 子監視装置ID
                    + " AND A_SOTI_ID <> ?";    // 監視装置ID

    /**
     * <p>[概 要] 検索処理を行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param ibo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject ibo) throws SQLException {

        // 変数の設定
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List result = null;

        try {
            SComSotiTreeGetBO req = (SComSotiTreeGetBO) ibo;

            pstmt = conn.prepareStatement(SELECT_SQL);

            // バインド用変数
            int index = 1;

            if (MHH.isDebug()) {
                MHH.debug("監視装置ＩＤ" + req.getSotiId());
            }
            // 変数のバインド
            pstmt.setString(index++, req.getSotiId());  // 監視装置ID
            pstmt.setString(index++, req.getSotiId());  // 監視装置ID

            rs = pstmt.executeQuery();

            result = new ArrayList();

            // 取得データをレスポンス情報に設定する。
            while (rs.next()) {
                if (MHH.isDebug()) {
                    MHH.debug("データを取得しました。(SotiTreeGetDAO))");
                }
                result.add(rs.getString(SComSotiTreeGetBO.SOTI_ID));  // 監視装置ID
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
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
 * $Log: SComSotiTreeGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */