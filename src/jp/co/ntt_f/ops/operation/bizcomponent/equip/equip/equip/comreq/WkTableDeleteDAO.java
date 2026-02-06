package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
//CWK2-0076FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.DataCreateConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.AbstractGetWKSchemaNameDAO;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq.ComDataCreateMdbMessageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ワークテーブルのデータを削除する永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <P>[履 歴] 2006/08/09 CWK2-0076 FC2 対応。<br>
 *            2017/06/22 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 松田 哲郎
 * @author 2006/08/09 広瀬 直之 CWK2-0076FC2
 * @author 2017/06/22 陳 ろ III-V1-5-1 変更
 */
// III-V1-5-1 変更行
//public final class WkTableDeleteDAO implements IDeleteDataAccessObject {
public final class WkTableDeleteDAO extends AbstractGetWKSchemaNameDAO
        implements IDeleteDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WkTableDeleteDAO.java,v 1.2 2017/06/23 01:31:41 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ワークテーブルデータ削除機能";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * DBアクセス異常場合に出力するFATALログのメッセージ ID です。
     */
    private static final String DB_ERROR = "LZ00101";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(WkTableDeleteDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "WkTableDeleteDAO");

    /**
     * 削除用の SQL 文です。
     */
    private String deleteSQL;

    /**
     * テーブル名です。
     */
    private String tableNm;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableName テーブルの名前
     */
    public WkTableDeleteDAO(String tableName) {
        deleteSQL =
            "DELETE "
                + HINT + " "
                // III-V1-5-1 変更行
                //+  DataCreateConstants.WK_SCHEMA_NM + "." + tableName;
                +  "@@@WK_SCHEMA@@@" + tableName;
        tableNm = tableName;
    }

    /**
     * <p>[概 要] 削除処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/22 III-V1-5-1 変更。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 削除件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int delete(DBConnection conn, IBusinessObject bo)
        throws SQLException {
        PreparedStatement pstmt = null;
        int count = 0;
        ComDataCreateMdbMessageBO dataBo = (ComDataCreateMdbMessageBO)bo;
        // III-V1-5-1 追加行
        // WK差分スキーマ名を取得する
        getWKSchemaName(conn);
        try {

            // III-V1-5-1 変更行
            //pstmt = conn.prepareStatement(deleteSQL);
            pstmt = conn.prepareStatement(
                    deleteSQL.replaceAll("@@@WK_SCHEMA@@@", wkSchemaNm.concat(".")));
            // CWK2-0076FC2 削除開始
            //if (MHH.isDebug()) {
            //    MHH.debug("BEFOR SQL QUE");
            //}
            // CWK2-0076FC2 削除終了

            count = pstmt.executeUpdate();

            if (MHH.isDebug()) {
                MHH.debug(tableNm + " テーブルの削除件数 : " + count);
            }

        // CWK2-0076FC2 修正開始
        //} catch (Exception e) {
        } catch (SQLException e) {
            //writeFatalLog(dataBo.getUserId(), e);
            writeDbErrorLog(dataBo.getUserId(), e);
        // CWK2-0076FC2 修正終了
        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(dataBo.getUserId(), e);
                }
            }
        }
        return count;
    }

    /**
     * <p>[概 要] DB エラー用警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param e 警告ログの出力原因となった例外
     */
    // CWK2-0076FC2 修正開始
    //private void writeFatalLog(String userId, Exception e) {
    private void writeDbErrorLog(String userId, SQLException e) {
        //FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(DB_ERROR);
        logHelper.setMessageValues(new String[]{"" + e.getErrorCode()});
        logHelper.setException(e);
        logHelper.writeLog();
    }
    // CWK2-0076FC2 修正終了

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
 * $Log: WkTableDeleteDAO.java,v $
 * Revision 1.2  2017/06/23 01:31:41  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
