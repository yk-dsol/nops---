package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.wkdel;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.DataCreateConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.AbstractGetWKSchemaNameDAO;

/**
 * <p>[概 要] 装置・エンジン情報テーブル削除永続化クラスです。</p>
 * <p>[詳 細] TW_SOTI_ENGINEテーブル削除クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2012/08/22 CWII-1532 SIバグ修正。<br>
 *            2012/08/27 CWII-1552 SIバグ修正。<br>
 *            2017/06/22 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005, 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 胡 震鈺
 * @author 2012/08/22 林 範そく CWII-1532 SIバグ修正
 * @author 2012/08/27 林 範そく CWII-1552 SIバグ修正
 * @author 2017/06/22 陳 ろ III-V1-5-1 変更
 */
// III-V1-5-1 変更行
//public final class SotiEngineDAO implements IDeleteDataAccessObject {
public final class SotiEngineDAO extends AbstractGetWKSchemaNameDAO
        implements IDeleteDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SotiEngineDAO.java,v 1.2 2017/06/23 04:43:20 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置・エンジン情報テーブル削除機能";

    /**
     * DBアクセス警告場合に出力するFATALログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "SotiEngineDAO");

    /**
     * 削除用の SQL 文です。
     */
    private static final String DELETE_SQL =
        "DELETE "
            + HINT + " "
            + "FROM "
            // III-V1-5-1 変更行
            //+    DataCreateConstants.WK_SCHEMA_NM + ".TW_SOTI_ENGINE_KS "
            +    "@@@WK_SCHEMA@@@TW_SOTI_ENGINE_KS "
            + "WHERE "
            +   "C_DATA_SA_ID = ? "
            +   "AND "
            +   "C_KANSI_IRAI_ID = ? ";

    /**
     * <p>[概 要] 削除処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/22 III-V1-5-1 変更。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int delete(DBConnection conn, IBusinessObject bo)
            throws SQLException {

        PreparedStatement pstmt = null;
        int count = 0;
        int index = 0;
        DataSakuseiBO dataSakuseiBO = (DataSakuseiBO)bo;
        // III-V1-5-1 追加行
        // WK差分スキーマ名を取得する
        getWKSchemaName(conn);
        try {

            // III-V1-5-1 変更行
            //pstmt = conn.prepareStatement(DELETE_SQL);
            pstmt = conn.prepareStatement(
                    DELETE_SQL.replaceAll("@@@WK_SCHEMA@@@", wkSchemaNm.concat(".")));
            // SQLのパラメータ
            // CWII-1532 SI 修正行
            //pstmt.setInt(++index, dataSakuseiBO.getDataSaId());
            pstmt.setLong(++index, dataSakuseiBO.getDataSaId());
            // CWII-1552 SI 修正行
            //pstmt.setInt(++index, dataSakuseiBO.getKansiIraiId());
            pstmt.setLong(++index, dataSakuseiBO.getKansiIraiId());
            count = pstmt.executeUpdate();
        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(dataSakuseiBO.getUserId(), e);
                }
            }
        }
        return count;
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

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

}

/*
 * $Log: SotiEngineDAO.java,v $
 * Revision 1.2  2017/06/23 04:43:20  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
