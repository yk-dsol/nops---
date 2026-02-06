package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.wkdel;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.DataCreateConstants;
// CWK2-0150 MA 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] データ作成要求管理テーブル削除する永続化クラスです。</p>
 * <p>[詳 細] E_DATA_SAKUSEIテーブル削除クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/09/22 CWK2-0150 MA 対応。<br>
 *            2012/08/22 CWII-1532 SIバグ修正。<br>
 *            2012/08/27 CWII-1552 SIバグ修正。<br>
 *            2017/06/23 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005, 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 胡 震鈺
 * @author 2006/09/22 鈴木 加奈 CWK2-0150 MA 故障対応
 * @author 2012/08/22 林 範そく CWII-1532 SIバグ修正
 * @author 2012/08/27 林 範そく CWII-1552 SIバグ修正
 * @author 2017/06/23 陳 ろ III-V1-5-1 変更
 */
public final class DataSakuseiDelDAO implements IDeleteDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSakuseiDelDAO.java,v 1.2 2017/06/23 10:22:56 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成要求管理テーブル削除機能";

    /**
     * DBアクセス警告場合に出力するFATALログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "DataSakuseiDelDAO");

    /**
     * 削除用の SQL 文です。
     */
    private static final String DELETE_SQL =
        "DELETE "
            + HINT + " "
            + "FROM "
            // III-V1-5-1 変更行
            //+    DataCreateConstants.KANSHI_SCHEMA_NM + ".E_DATA_SAKUSEI "
            +    "E_DATA_SAKUSEI "
            + "WHERE "
            +   "A_DATA_SA_ID = ? "
            +   "AND "
            +   "A_DATA_SA_FLG = " + DataSaFlgConstants.NOTICE_END + " "
            +   "AND "
            +   "A_KANSI_IRAI_ID ";

    /**
     * <p>[概 要] 削除処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int delete(DBConnection conn, IBusinessObject bo)
            throws SQLException {

        PreparedStatement pstmt = null;
        int count = 0;
        DataSakuseiBO dataSakuseiBO = (DataSakuseiBO)bo;
        try {

            // 監視依頼ＩＤがNULLの場合に対応
            StringBuffer sql = new StringBuffer(DELETE_SQL);

            // CWK2-0150 MA 修正行
            //if (dataSakuseiBO.getKansiIraiId() == 0) {
            // CWII-1552 SI 修正行
            //if (dataSakuseiBO.getKansiIraiId() == NullValueConstants.INT_NULL) {
            if (dataSakuseiBO.getKansiIraiId() == NullValueConstants.LONG_NULL) {
                sql.append("IS NULL ");
            } else {
                sql.append("= ? ");
            }

            pstmt = conn.prepareStatement(sql.toString());
            // SQLのパラメータ
            // CWII-1532 SI 修正行
            //pstmt.setInt(1, dataSakuseiBO.getDataSaId());
            pstmt.setLong(1, dataSakuseiBO.getDataSaId());
            // セットされている監視依頼ＩＤが0でない場合のみセット
            // CWK2-0150 MA 修正行
            //if (dataSakuseiBO.getKansiIraiId() != 0) {
            // CWII-1552 SI 修正開始
            //if (dataSakuseiBO.getKansiIraiId() != NullValueConstants.INT_NULL) {
            //    pstmt.setInt(2, dataSakuseiBO.getKansiIraiId());
            //}
            if (dataSakuseiBO.getKansiIraiId() != NullValueConstants.LONG_NULL) {
                pstmt.setLong(2, dataSakuseiBO.getKansiIraiId());
            }
            // CWII-1552 SI 修正終了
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
 * $Log: DataSakuseiDelDAO.java,v $
 * Revision 1.2  2017/06/23 10:22:56  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
