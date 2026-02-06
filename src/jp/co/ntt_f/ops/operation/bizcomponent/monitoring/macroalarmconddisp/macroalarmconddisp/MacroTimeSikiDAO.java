package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.macroalarmconddisp.macroalarmconddisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 時間しきい値履歴取得処理永続化クラスです。</p>
 * <p>[詳 細] 時間しきい値履歴取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class MacroTimeSikiDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroTimeSikiDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "時間しきい値履歴取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "MacroTimeSikiDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
            + HINT
            + " NVL(A_TM1_VALUE, "        // 時間しきい値１設定値
            + NullValueConstants.INT_NULL
            + ")"
            + " ,NVL(A_TM2_VALUE, "       // 時間しきい値２設定値
            + NullValueConstants.INT_NULL
            + ")"
            + " FROM "
            + " E_TIME_SIKI "             // 時間しきい値履歴
            + " WHERE "
            + " A_KEIHO_ID = ? ";         // 警報ID

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MacroTimeSikiDAO() {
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
        MacroTimeSikiBO reqTimeSikiBO = (MacroTimeSikiBO) bo;
        long keihoID = reqTimeSikiBO.getAlarmID(); // 警報ＩＤ

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 結果格納用リスト
        List timeSikiList = new ArrayList();

        try {

            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);

            // SQLのパラメータ設定
            pstmt.setLong  (1, keihoID);

            // 処理実行
            rs = pstmt.executeQuery();
            if (rs.next()) {
                // 時間しきい値１設定値
                reqTimeSikiBO.setTm1Value(rs.getBigDecimal(1).intValue());
                // 時間しきい値２設定値
                reqTimeSikiBO.setTm2Value(rs.getBigDecimal(2).intValue());

                // 結果格納用CollectionにＤＢ検索結果を格納
                timeSikiList.add(reqTimeSikiBO);
            }

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(reqTimeSikiBO.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(reqTimeSikiBO.getUserId(), e);
                }
            }
        }
        return timeSikiList;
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
 * $Log: MacroTimeSikiDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
