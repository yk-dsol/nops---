package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SComRelatedFileBO;
import jp.co.ntt_f.ops.message.cs.support.common.SComRelatedFileInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 関連ファイルデータベースアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/02/16 CWK2-0089 SI3 リソース改善対応。
 *            2006/06/06 CWK2-0123 PT2 nullチェック追加。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発 初版
 * @author 2006/02/16 内海 淳 CWK2-0089 SI3 リソース改善対応
 * @author 2006/06/06 和泉 龍 CWK2-0123 PT2 nullチェック追加
 */

public class SComRelatedFileDAO
        extends SComDBAccessDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComRelatedFileDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = " 関連ファイルデータベースアクセス";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHint("",
            "SComRelatedFileDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT_DEL = DBUtil.createDelHint("",
            "SComRelatedFileDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT_INS = DBUtil.createInsHint("",
            "SComRelatedFileDAO");

    /**
     * 登録用の SQL 文です。
     */
    private static final String INSERT_SQL = "INSERT " + HINT_INS
            + "INTO E_TAIO_TENP "
            + "(A_TAIOU_TENP_RID,A_TAIOU_RID,A_REN_HAISN_S_ID, "
            + "A_TEMP_FILE_NM,A_TEMP_FILE,A_REC_TIMESTAMP,A_REC_UPDATE_ID) "
            + "VALUES (A_TAIOU_TENP_RID_SEQ.NEXTVAL, ?, ?, ?, ?, ?, ?)";

    /**
     * メッセージ出力です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(SComRelatedFileDAO.class);

    /**
     * <p>[概 要] リストで渡って来た条件をIN句の中に追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 条件をセットするカラム名
     * @param list 追加する条件
     * @return リストに追加する条件
     */
    private String appendListCondition(String columnName, long[] list) {

        if (list == null || list.length < 1) {
            return "";
        }

        // リストの内容が250件以上あった場合はORでつなぎます。
        StringBuffer buf = new StringBuffer();
        buf.append(columnName + " IN (");

        for (int i = 0; i < list.length; i++) {

            buf.append(list[i]);

            if (i != 0 && i % 248 == 0 && i != (list.length - 1)) {
                buf.append(") OR " + columnName + " IN (");
            } else if (i == (list.length - 1)) {
                buf.append(")");
            } else {
                buf.append(", ");
            }
        }

        return buf.toString();
    }

    /**
     * <p>[概 要] 登録済み関連ファイル一覧を取得するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public List getFileList(DBConnection conn, SComRelatedFileBO req) throws SQLException {

        SComDBAccessBO bo = new SComDBAccessBO();

        String sql = "SELECT " + HINT_SEL + " "
                + "A_TAIOU_TENP_RID, A_TEMP_FILE_NM  " + "FROM E_TAIO_TENP ";

        if (req.getTaiouRId() != NullValueConstants.LONG_NULL) {
            sql = sql + "WHERE A_TAIOU_RID = " + req.getTaiouRId() + " ";
            if (req.getRenHaisnSId() != NullValueConstants.LONG_NULL) {
                sql = sql + "OR A_REN_HAISN_S_ID = " + req.getRenHaisnSId()
                        + " ";
            }
        } else if (req.getRenHaisnSId() != NullValueConstants.LONG_NULL) {
            sql = sql + "WHERE A_REN_HAISN_S_ID = " + req.getRenHaisnSId()
                    + " ";
        } else {
            return null;
        }
        bo.setSql(sql);
        select(conn, bo);
        List mapList = bo.getResultList();
        List boList = new ArrayList();
        if (mapList != null) {
            for (int i = 0; i < mapList.size(); i++) {
                Map map = (Map) mapList.get(i);
                SComRelatedFileInfoBO data = new SComRelatedFileInfoBO();
                data.setTaiouTenpRid(Long.parseLong(map.get("A_TAIOU_TENP_RID")
                        .toString()));
                data.setTempFileNm(map.get("A_TEMP_FILE_NM").toString());
                boList.add(data);
            }
        }
        return boList;
    }

    /**
     * <p>[概 要] 登録済み関連ファイルを削除するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int deleteFile(DBConnection conn, SComRelatedFileBO req) throws SQLException {

        if (req == null || req.getRelatedFileList() == null) {
            return 0;
        }
        SComRelatedFileInfoBO[] fileList = (SComRelatedFileInfoBO[]) req.getRelatedFileList()
                .toArray(new SComRelatedFileInfoBO[0]);
        int count = 0;
        long[] ids = null;
        if (fileList != null && fileList.length > 0) {
            ids = new long[fileList.length];
            for (int i = 0; i < fileList.length; i++) {
                if (SComRelatedFileInfoBO.DEL_FLG.equals(fileList[i].getAddDelFlg())) {
                    ids[count] = fileList[i].getTaiouTenpRid();
                    count++;
                }
            }
        }
        if (count < 1) {
            return 0;
        }

        long[] ids2 = new long[count];
        //CWK2-0089 SI3 リソース改善 修正開始
        //for (int i = 0; i < count; i++) {
        //    ids2[i] = ids[i];
        //}
        System.arraycopy(ids, 0, ids2, 0, count);
        //CWK2-0089 SI3 リソース改善 修正終了

        SComDBAccessBO bo = new SComDBAccessBO();
        String sql = "DELETE " + HINT_DEL + "FROM E_TAIO_TENP "
                + "WHERE ("
                        + appendListCondition("A_TAIOU_TENP_RID", ids2)
                        + ") ";

        bo.setSql(sql);
        delete(conn, bo);

        if (bo.getResultCount() < count) {
            return -1;
        }
        return count;
    }

    /**
     * <p>[概 要] 関連ファイルを新規追加登録するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int appendFile(DBConnection conn, SComRelatedFileBO req) throws SQLException {

        if (req == null || req.getRelatedFileList() == null) {
            return 0;
        }

        PreparedStatement pstmt = null;
        int count = 0;

        try {

            SComRelatedFileInfoBO[] fileList = (SComRelatedFileInfoBO[]) req.getRelatedFileList()
                    .toArray(new SComRelatedFileInfoBO[0]);
            if (fileList != null) {
                for (int i = 0; i < fileList.length; i++) {
                    if (SComRelatedFileInfoBO.ADD_FLG.equals(fileList[i].getAddDelFlg())) {

                        pstmt = conn.prepareStatement(INSERT_SQL);

                        // 対応履歴IDをセット
                        if (req.getTaiouRId() == NullValueConstants.LONG_NULL) {
                            pstmt.setString(1, null);
                        } else {
                            pstmt.setLong(1, req.getTaiouRId());
                        }
                        // 配信履歴IDをセット
                        if (req.getRenHaisnSId() == NullValueConstants.LONG_NULL) {
                            pstmt.setString(2, null);
                        } else {
                            pstmt.setLong(2, req.getRenHaisnSId());
                        }
                        // ファイル名称をセット
                        pstmt.setString(3, fileList[i].getTempFileNm());
                        // ファイル実体をセット
                        pstmt.setBytes(4, fileList[i].getTempFile());

                        // レコード更新日時をセット
                        pstmt.setTimestamp(5,
                                new Timestamp((new Date()).getTime()));
                        // レコード更新者をセット
                        pstmt.setString(6, req.getUserId());

                        // SQLを発行します。
                        count += pstmt.executeUpdate();
                    }
                }
            }

        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
        }
        return count;
    }

    /**
     * <p>[概 要] 関連ファイル内容を取得するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public List getFileContent(DBConnection conn, SComRelatedFileBO req) throws SQLException {

        if (req == null || req.getRelatedFileList() == null) {
            return null;
        }

        SComRelatedFileInfoBO[] fileList = (SComRelatedFileInfoBO[]) req.getRelatedFileList()
                .toArray(new SComRelatedFileInfoBO[0]);

        long[] ids = null;
        int count = 0;
        if (fileList != null) {
            ids = new long[fileList.length];
            for (int i = 0; i < fileList.length; i++) {
                ids[count] = fileList[i].getTaiouTenpRid();
                count++;
            }
        }
        if (count < 1) {
            return null;
        }

        long[] ids2 = new long[count];
        //CWK2-0089 SI3 リソース改善 修正開始
        //for (int i = 0; i < count; i++) {
        //    ids2[i] = ids[i];
        //}
        System.arraycopy(ids, 0, ids2, 0, count);
        //CWK2-0089 SI3 リソース改善 修正終了

        SComDBAccessBO bo = new SComDBAccessBO();
        String sql = "SELECT " + HINT_SEL + " " + "A_TAIOU_TENP_RID, "
                + "A_TEMP_FILE_NM, " + "A_TEMP_FILE " + "FROM E_TAIO_TENP "
                + "WHERE ("
                        + appendListCondition("A_TAIOU_TENP_RID", ids2)
                        + ") ";

        bo.setSql(sql);
        select(conn, bo);
        List mapList = bo.getResultList();
        List boList = new ArrayList();
        if (mapList != null) {
            for (int i = 0; i < mapList.size(); i++) {
                Map map = (Map) mapList.get(i);
                SComRelatedFileInfoBO data = new SComRelatedFileInfoBO();
                data.setTaiouTenpRid(Long.parseLong(map.get("A_TAIOU_TENP_RID")
                        .toString()));
                data.setTempFileNm(map.get("A_TEMP_FILE_NM").toString());
                // CWK2-0123 PT2 修正開始
//                data.setTempFile((byte[]) map.get("A_TEMP_FILE"));
                byte[] tempFile = (byte[]) map.get("A_TEMP_FILE");
                if (tempFile == null) {
                    tempFile = new byte[0];
                }
                data.setTempFile(tempFile);
                // CWK2-0123 PT2 修正終了
                boList.add(data);
            }
        }
        return boList;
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
 * $Log: SComRelatedFileDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
