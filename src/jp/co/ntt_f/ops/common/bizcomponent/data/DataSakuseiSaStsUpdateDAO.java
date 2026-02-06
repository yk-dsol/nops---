package jp.co.ntt_f.ops.common.bizcomponent.data;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IUpdateDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成要求管理テーブルのデータを更新する永続化クラスです。</p>
 * <p>[詳 細] E_DATA_SAKUSEIテーブル更新(キー:A_DATA_SAKUSEI_ID)クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class DataSakuseiSaStsUpdateDAO extends AbstractSchemaDAO implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSakuseiSaStsUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成要求管理テーブル状態更新機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DataSakuseiSaStsUpdateDAO.class);

    /**
     * ヒント句（LOCK）です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("", "DataSakuseiSaStsUpdateDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createUpdHint("", "DataSakuseiSaStsUpdateDAO");

    /**
     * LOCK用のSQL文です。
     */
    private String lockSql;

    /**
     * 更新用の SQL 文です。
     */
    private String updateSql;

    /**
     * 更新用の SQL 文です。
     */
    private static final String UPDATE_SQL_B =
        ", "
            +   "A_ERROR_NAIYO = ? ";

    /**
     * 更新用の SQL 文です。
     */
    private static final String UPDATE_SQL_C =
        "WHERE "
            +   "A_DATA_SAKUSEI_ID = ? ";

    /**
     * データ反映処理状態の更新値です。
     */
    private int status;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     * @param statValue データ反映処理状態の更新値
     */
    public DataSakuseiSaStsUpdateDAO(BusinessComponentContext context, String userId, int statValue) {
        super(context, FUNCTION_NAME, userId);
        status = statValue;

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT_LOCK + " ");
        bf.append   ("A_DATA_SA_ID ");
        bf.append("FROM ");
        bf.append   (concatKanshiSchemaNm("E_DATA_SAKUSEI "));
        bf.append("WHERE ");
        bf.append   ("A_DATA_SAKUSEI_ID = ? ");
        bf.append("FOR UPDATE NOWAIT ");
        lockSql = bf.toString();

        StringBuffer upBf = new StringBuffer();
        upBf.append("UPDATE ");
        upBf.append(HINT + " ");
        upBf.append   (concatKanshiSchemaNm("E_DATA_SAKUSEI "));
        upBf.append("SET ");
        upBf.append   ("A_DATA_SA_STS = ?, ");
        upBf.append   ("A_REC_TIMESTAMP = SYSDATE, ");
        upBf.append   ("A_REC_UPDATE_ID = ? ");
        updateSql = upBf.toString();
    }

    /**
     * <p>[概 要] 検索（LOCK）処理を行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 取得件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public ArrayList select(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        DataSakuseiBO dataSakusei = (DataSakuseiBO)bo;
        ArrayList list = new ArrayList();
        try {
            pstmt = conn.prepareStatement(lockSql);
            pstmt.setLong(1, dataSakusei.getDataSakuseiId());        // データ作成要求管理ＩＤ
            rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(rs.getString("A_DATA_SA_ID"));
            }

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return list;
    }

    /**
     * <p>[概 要] 更新処理を行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int update(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        PreparedStatement pstmt = null;
        int count = 0;

        DataSakuseiBO dataSakusei = (DataSakuseiBO)bo;
        String sql = updateSql;

        // データ反映処理が「9：異常終了」ならエラー内容を更新する。
        if (status == MonitorDataCreateCommon.STATUS_9) {
            sql = sql + UPDATE_SQL_B;
        }

        sql = sql + UPDATE_SQL_C;

        try {
            pstmt = conn.prepareStatement(sql);

            int i = 1;
            pstmt.setInt(i++, status);                                  // データ反映処理状態
            pstmt.setString(i++, dataSakusei.getSenderFunctionId());    // データ反映機能ID

            // データ反映処理が「9：異常終了」ならエラー内容を更新する。
            if (status == MonitorDataCreateCommon.STATUS_9) {

                if (dataSakusei.getErrorNaiyo() == null) {
                    dataSakusei.setErrorNaiyo("");
                }

                pstmt.setString(i++, dataSakusei.getErrorNaiyo());      // エラー内容
            }

            pstmt.setLong(i++, dataSakusei.getDataSakuseiId());         // データ作成要求管理ＩＤ

            count = pstmt.executeUpdate();
        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("更新件数：" + count + "件 End " + this.getClass().getName());
        }

        return count;
    }

}

/*
 * $Log: DataSakuseiSaStsUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
