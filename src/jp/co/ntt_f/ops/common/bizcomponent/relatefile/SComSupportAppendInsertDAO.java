package jp.co.ntt_f.ops.common.bizcomponent.relatefile;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.io.InputStream;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 関連ファイル登録に必要なSQL文（insert）を発行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 */
public class SComSupportAppendInsertDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportAppendInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "関連ファイル登録DAO";

    /**
     * メッセージ出力です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComSupportAppendInsertDAO.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "SComSupportAppendInsertDAO");

    /**
     * 登録用の SQL 文です。
     */
    private static final String INSERT_SQL1 =
        "INSERT " + HINT
        + "INTO E_TAIO_TENP ("
        + "A_TAIOU_TENP_RID,"
        + "A_TAIOU_RID,"
        + "A_REN_HAISN_S_ID,"
        + "A_TEMP_FILE_NM,"
        + "A_TEMP_FILE,"
        + "A_REC_TIMESTAMP,"
        + "A_REC_UPDATE_ID"
        + ") "
        + "VALUES ("
        + "A_TAIOU_TENP_RID_SEQ.NEXTVAL,"
        + "?,"
        + "?,"
        + "?,"
        + "?,"
        + "?,"
        + "?)";

    /**
     * 登録用の SQL 文（直接入力）です。
     */
    private static final String INSERT_SQL2 =
        "INSERT " + HINT
        + "INTO E_TAIO_TENP ("
        + "A_TAIOU_TENP_RID,"
        + "A_REN_HAISN_S_ID,"
        + "A_TEMP_FILE_NM,"
        + "A_TEMP_FILE,"
        + "A_REC_TIMESTAMP,"
        + "A_REC_UPDATE_ID"
        + ") "
        + "VALUES ("
        + "A_TAIOU_TENP_RID_SEQ.NEXTVAL,"
        + "?,"
        + "?,"
        + "?,"
        + "?,"
        + "?)";

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ここで登録するのはIDとファイル名称と。</p>
     * @param conn 接続コネクション
     * @param businessObject　リクエストビジネスオブジェクト
     * @throws SQLException　業務内のSQL発行に失敗した場合
     * @return int
     */
    public int insert(DBConnection conn, IBusinessObject businessObject) throws SQLException {

        // 値を取得するためにBOを定義します。
        SComSupportAppendEntryInsertBO bo = (SComSupportAppendEntryInsertBO)businessObject;
        PreparedStatement pstmt = null;

        int count = 0;

        try {

            // BOに格納した対応履歴IDを取り出します。
            String taiouRID = bo.getTaiouRID();
            // BOに格納した連絡･情報配信履歴IDを取り出します。
            String renrakuJyouhouHaisinRID = bo.getRenrakuJyouhouHaisinRID();
            // BOに格納したファイル名称を取り出します。
            String fileName = bo.getFileName();
            // BOに格納したファイル実体を取り出します。
            InputStream file = bo.getFile();
            // BOに格納したファイルの長さを取り出します。
            int fileLength = bo.getFileLength();
            // BOに格納した更新者を取り出します。
            String userID = bo.getUserID();

            // 対応履歴IDが登録されている場合です。
            if (taiouRID != null && !taiouRID.equals(String.valueOf(NullValueConstants.LONG_NULL))) {
                pstmt = conn.prepareStatement(INSERT_SQL1);
                int prmCnt = 0;
                // 対応履歴IDをセット
                pstmt.setLong(++prmCnt, (new Long(taiouRID)).longValue());
                // 連絡･情報配信履歴IDをセット
                pstmt.setLong(++prmCnt, (new Long(renrakuJyouhouHaisinRID)).longValue());
                // ファイル名称をセット
                pstmt.setString(++prmCnt, fileName);
                // ファイル実体をセット
                pstmt.setBinaryStream(++prmCnt, file, fileLength);
                // レコード更新日時をセット
                pstmt.setTimestamp(++prmCnt, new Timestamp((new Date()).getTime()));
                // レコード更新者をセット
                pstmt.setString(++prmCnt, userID);
            } else {
            // 対応履歴IDが登録されていない場合です。
                pstmt = conn.prepareStatement(INSERT_SQL2);
                int prmCnt = 0;
                // 連絡･情報配信履歴IDをセット
                pstmt.setLong(++prmCnt, (new Long(renrakuJyouhouHaisinRID)).longValue());
                // ファイル名称をセット
                pstmt.setString(++prmCnt, fileName);
                // ファイル実体をセット
                pstmt.setBinaryStream(++prmCnt, file, fileLength);
                // レコード更新日時をセット
                pstmt.setTimestamp(++prmCnt, new Timestamp((new Date()).getTime()));
                // レコード更新者をセット
                pstmt.setString(++prmCnt, userID);
            }

            // SQLを発行します。
            count = pstmt.executeUpdate();

        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(bo.getUserID(), e);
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
}

/*
 * $Log: SComSupportAppendInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
