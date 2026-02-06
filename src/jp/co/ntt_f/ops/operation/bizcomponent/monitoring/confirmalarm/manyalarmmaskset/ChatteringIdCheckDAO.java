package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.confirmalarm.manyalarmmaskset;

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
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ManyAlarmMaskBO;

/**
 * <p>[概 要] 多発警報設定永続化クラスです。</p>
 * <p>[詳 細] 多発警報設定の多発警報設定ID取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] JavaSE6 1.6.0, Raspberry 1.3.7</p>
 * <p>[履 歴] 2013/02/28 故障管理ID:0001854 対応。</p>
 * <p>Copyright(c) 2005, 2013 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2013/02/28 林 範そく 故障管理ID:0001854 故障対応
 */
public class ChatteringIdCheckDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ChatteringIdCheckDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "多発警報設定の多発警報設定ID取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "ManyAlarmMaskIdCheckDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT"
        + HINT
        + " A_CHATTERING_ID"         // 多発警報設定ID
        + " FROM"
        + " E_CHATTERING"            // 多発警報設定En
        + " WHERE"
        + " A_KEIHOU_CD = ?"         // 警報内容CD
        + " AND"
        + " A_KEIHOUSBT_CD = ?"      // 警報種別CD
        + " AND"
        + " A_KEIHO_SIBT_CD = ?"     // 警報識別CD
        + " AND"
        + " A_KEIHO_SIST_CD = ?"     // 警報識別詳細CD
        + " AND"
        + " A_SOTI_ID = ?"           // 監視装置ID
        + " AND"
        + " A_TERM_ID = ?";          // 端末管理ＩＤ

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ChatteringIdCheckDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ChatteringIdCheckDAO() {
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
        ManyAlarmMaskBO manyAlarmMaskBO = (ManyAlarmMaskBO) bo;
        // 警報内容CD
        int alarmContentCd = manyAlarmMaskBO.getAlarmContentCD();
        // 警報種別CD
        int alarmKindCd = manyAlarmMaskBO.getAlarmKindCD();
        // 警報識別CD
        int alarmJudgeCd = manyAlarmMaskBO.getAlarmJudgeCD();
        // 警報識別詳細CD
        int alarmJudgeDetailCd = manyAlarmMaskBO.getAlarmJudgeDetailCD();
        // 監視装置ID
        String monitorEquipId = manyAlarmMaskBO.getMonitorEquipID();
        // 端末管理ＩＤ
        String termId = manyAlarmMaskBO.getTermId();

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 結果格納用Collection
        List list = new ArrayList();

        // 結果格納用パラメータ
        long chatteringId = NullValueConstants.LONG_NULL;

        try {

            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);

            // SQLのパラメータ設定
            pstmt.setInt(1, alarmContentCd);
            pstmt.setInt(2, alarmKindCd);
            pstmt.setInt(3, alarmJudgeCd);
            pstmt.setInt(4, alarmJudgeDetailCd);
            pstmt.setString(5, monitorEquipId);
            pstmt.setString(6, termId);

            // 処理実行
            rs = pstmt.executeQuery();
            if (rs.next()) {
                // 故障管理ID:0001854 変更行
                //chatteringId = rs.getInt(1);
                chatteringId = rs.getLong(1);
            }

            // 結果格納用CollectionにＤＢ検索オブジェクトを格納
            list.add(new Long(chatteringId));
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(manyAlarmMaskBO.getUserId(), e);
                    if (MHH.isDebug()) {
                        MHH.debug("SQL_EX: " + e.toString());
                    }
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(manyAlarmMaskBO.getUserId(), e);
                    if (MHH.isDebug()) {
                        MHH.debug("SQL_EX: " + e.toString());
                    }
                }
            }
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
 * $Log: ChatteringIdCheckDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
