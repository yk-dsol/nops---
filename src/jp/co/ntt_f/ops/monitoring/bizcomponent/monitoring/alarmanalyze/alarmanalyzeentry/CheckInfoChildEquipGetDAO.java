package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry;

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
 * <p>[概 要] 子装置ＩＤ検索クラスです。</p>
 * <p>[詳 細] 電文装置ＩＤを元に親装置ＩＤを検索します。
 *            検索ヒットした全件(複数件)を返却します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/01 v2_2-22 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/01 田中 壮一 初版
 */
public class CheckInfoChildEquipGetDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoChildEquipGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "子装置ＩＤ取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("INDEX(E_SOUCI_TREE E_SOUCI_TREE_U1)", "CheckInfoChildEquipGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + "  A_KO_SOTI_ID"            // 子監視装置ＩＤ
        + " FROM E_SOUCI_TREE"        // エンティティ名：装置階層情報管理
        + " WHERE A_SOTI_ID = ?";     // 親監視装置ＩＤ

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CheckInfoChildEquipGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckInfoChildEquipGetDAO() {
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException SQL異常
     */
    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {

        // 引継ぎ検索条件
        CheckInfoEquipSrchBO sotiSrchReqBO = (CheckInfoEquipSrchBO) bo;
        String sotiId = sotiSrchReqBO.getSotiId();

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 結果格納(返信)用Collection
        List list = new ArrayList();

        try {
            if (MHH.isDebug()) {
                MHH.debug("KEY: " + sotiId);
            }

            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);

            // SQLのパラメータ設定
            pstmt.setString(1, sotiId);

            // 処理実行
            rs = pstmt.executeQuery();

            if (MHH.isDebug()) {
                MHH.debug("executeQuery success:");
            }

            // SELECT結果が終わるまで繰り返す
            while (rs.next()) {
                
                String koSotiId = "";
                
                // SELECT結果を取得する
                koSotiId = rs.getString("A_KO_SOTI_ID");
                
                // listへ設定する
                list.add(koSotiId);
            }
            
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(sotiSrchReqBO.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(sotiSrchReqBO.getUserId(), e);
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("CheckInfoChildEquipGetDAO.select success:");
        }
        return list;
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
 * $Log: CheckInfoChildEquipGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.2  2007/01/23 12:06:58  s-tanaka
 * UT Complete
 *
 * Revision 1.1  2007/01/16 05:49:18  s-tanaka
 * CD Complete
 *
 */
