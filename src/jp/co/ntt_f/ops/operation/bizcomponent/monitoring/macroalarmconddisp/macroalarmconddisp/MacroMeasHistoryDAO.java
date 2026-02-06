package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.macroalarmconddisp.macroalarmconddisp;

import java.math.BigDecimal;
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
import jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmGenCondBO;
import jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmCondDispListBO;

/**
 * <p>[概 要] 警報計測履歴取得処理永続化クラスです。</p>
 * <p>[詳 細] 警報計測履歴取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class MacroMeasHistoryDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroMeasHistoryDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報計測履歴取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "MacroMeasHistoryDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
            + HINT
            + " A_KEISOKU_CD"             // 計測値内容ＣＤ
            + " ,A_KEISOKU_NM"            // 計測値内容名称
            + " ,A_KEISOKUTANSISBT_CD"    // 計測値端子種別ＣＤ
            + " ,A_KEISOKUTANI_CD"        // 計測単位ＣＤ
            + " ,A_KEISOKUTANI_NM"        // 計測単位名称
            + " ,A_KYOKUSEI"              // 極性
            + " ,A_KEISOKU"               // 計測値
            + " ,A_KEISOKU_ERR_CD"        // 計測値エラーコード
            + " ,A_SETTEISBT_CD"          // 設定値識別ＣＤ
            + " ,A_SIKI_VALUE"            // しきい値設定値
            + " ,A_SETTEI_JYOTAISBT_CD"   // 設定値状態識別ＣＤ
            + " FROM "
            + " E_KIKEISOKUR "            // 警報計測値履歴
            + " WHERE "
            + " A_KEISOKU_GID = ? ";      // 警報計測値グループID

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MacroMeasHistoryDAO() {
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
        MacroAlarmGenCondBO measBO = (MacroAlarmGenCondBO) bo;
        long groupID = measBO.getKeisokuGID();    // 警報計測値グループＩＤ

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 結果格納用リスト
        List historyList = new ArrayList();

        try {

            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);

            // SQLのパラメータ設定
            pstmt.setLong  (1, groupID);

            // 処理実行
            rs = pstmt.executeQuery();
            while (rs.next()) {

                // 結果格納用ヘッダクラス
                MacroAlarmCondDispListBO listBO  = new MacroAlarmCondDispListBO();

                listBO.setKeisokuCD(rs.getBigDecimal(1).intValue());          // 計測値内容ＣＤ
                listBO.setKeisokuNM(rs.getString(2));                         // 計測値内容名称
                listBO.setKeisokuTansiSbtCD(rs.getBigDecimal(3).intValue());  // 計測値端子種別ＣＤ
                listBO.setKeisokuTaniCD(rs.getBigDecimal(4).intValue());      // 計測単位ＣＤ
                listBO.setKeisokuTaniNM(rs.getString(5));                     // 計測単位名称
                listBO.setKyokusei(rs.getString(6));                          // 極性
                // 計測値
                if (rs.getBigDecimal(7) == null) {
                    listBO.setKeisoku(new BigDecimal(NullValueConstants.LONG_NULL));
                } else {
                    listBO.setKeisoku(rs.getBigDecimal(7));
                }
                listBO.setKeisokuErrCD(rs.getBigDecimal(8).intValue());       // 計測値エラーコード
                listBO.setSetteiSbtCD(rs.getBigDecimal(9).intValue());        // 設定値識別ＣＤ
                // しきい値設定値
                if (rs.getBigDecimal(10) == null) {
                    listBO.setSikiValue(new BigDecimal(NullValueConstants.LONG_NULL));
                } else {
                    listBO.setSikiValue(rs.getBigDecimal(10));
                }
                listBO.setSetteiJyotaiSbtCD(rs.getBigDecimal(11).intValue()); // 設定値状態識別ＣＤ

                // 結果格納用CollectionにＤＢ検索結果を格納
                historyList.add(listBO);
            }

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(measBO.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(measBO.getUserId(), e);
                }
            }
        }
        return historyList;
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
 * $Log: MacroMeasHistoryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
