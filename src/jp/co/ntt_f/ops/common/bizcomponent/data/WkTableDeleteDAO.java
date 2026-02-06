package jp.co.ntt_f.ops.common.bizcomponent.data;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ワークテーブルのデータを削除する永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class WkTableDeleteDAO extends AbstractSchemaDAO implements IDeleteDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WkTableDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ワークテーブルデータ削除機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "WkTableDeleteDAO");

    /**
     * DBアクセス異常の場合に出力するFATALログのメッセージ ID です。
     */
    private static final String DB_ERROR = "LZ00101";

    /**
     * 削除用の SQL 文です。
     */
    private String deleteSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     * @param tableName テーブルの名前
     */
    public WkTableDeleteDAO(BusinessComponentContext context, String userId, String tableName) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("DELETE ");
        bf.append(HINT + " ");
        bf.append   (concatWkSchemaNm(tableName + " "));
        bf.append("WHERE ");
        bf.append   ("C_DATA_SAKUSEI_ID = ?");       //データ作成要求管理ＩＤ
        deleteSQL = bf.toString();
    }

    /**
     * <p>[概 要] 削除処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 削除件数
     */
    public int delete(DBConnection conn, IBusinessObject bo) {
        PreparedStatement pstmt = null;

        int count = 0;

        DataSakuseiBO reqBo = (DataSakuseiBO)bo;
        try {
            pstmt = conn.prepareStatement(deleteSQL);

            pstmt.setLong(1, reqBo.getDataSakuseiId());               // データ作成要求管理ＩＤ

            // 削除処理実行
            count = pstmt.executeUpdate();

        } catch (SQLException e) {
            writeFatalLog(reqBo.getDataYoukyuId(), e);
        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return count;
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param e 異常ログの出力原因となった例外
     */
    private void writeFatalLog(String userId, Exception e) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(DB_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

}

/*
 * $Log: WkTableDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
