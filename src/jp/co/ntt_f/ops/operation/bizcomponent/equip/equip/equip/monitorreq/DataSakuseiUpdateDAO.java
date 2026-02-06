package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IUpdateDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.DataSaStsConstants;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成要求管理テーブルにデータを更新する永続化クラスです。</p>
 * <p>[詳 細] E_DATA_SAKUSEIテーブル更新(キー:A_DATA_SAKUSEI_ID)クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class DataSakuseiUpdateDAO extends AbstractSchemaDAO implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSakuseiUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成要求管理テーブルデータ更新機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DataSakuseiUpdateDAO.class);

    /**
     * ヒント句（LOCK）です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("", "DataSakuseiUpdateDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createUpdHint("", "DataSakuseiUpdateDAO");

    /**
     * LOCK用SQL文です。
     */
    private String lockSql;

    /**
     * 更新用SQL文です。
     */
    private String updateSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public DataSakuseiUpdateDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer lockBf = new StringBuffer();
        lockBf.append("SELECT ");
        lockBf.append(HINT_LOCK + " ");
        lockBf.append   ("A_DATA_SAKUSEI_ID ");
        lockBf.append("FROM ");
        lockBf.append   (concatKanshiSchemaNm("E_DATA_SAKUSEI "));
        lockBf.append("WHERE ");
        lockBf.append   ("A_DATA_SA_ID = ? ");
        lockBf.append   ("AND ");
        lockBf.append   ("A_DATA_SASBT_CD = ? ");
        lockBf.append   ("AND ");
        lockBf.append   ("A_DATA_SATBL_ID = ? ");
        lockBf.append("FOR UPDATE NOWAIT");
        lockSql = lockBf.toString();

        StringBuffer upBf = new StringBuffer();
        upBf.append("UPDATE ");
        upBf.append(HINT + " ");
        upBf.append   (concatKanshiSchemaNm("E_DATA_SAKUSEI "));
        upBf.append("SET ");
        upBf.append   ("A_DATA_SA_STS = ");
        upBf.append   (DataSaStsConstants.MONITOR_REQ_ACCEPT).append(", ");
        upBf.append   ("A_KANSI_IRAI_ID = ?, ");
        upBf.append   ("A_KANSI_IRAI_DT = SYSDATE, ");
        upBf.append   ("A_REC_TIMESTAMP = SYSDATE ");
        upBf.append("WHERE ");
        upBf.append   ("A_DATA_SA_ID = ? ");
        upBf.append   ("AND ");
        upBf.append   ("A_DATA_SASBT_CD = ? ");
        upBf.append   ("AND ");
        upBf.append   ("A_DATA_SATBL_ID = ? ");
        updateSql = upBf.toString();
    }

    /**
     * <p>[概 要] 検索（LOCK）処理を行なうメソッドです。</p>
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

        ArrayList list = new ArrayList();
        DataSakuseiBO dataSakusei = (DataSakuseiBO)bo;
        try {
            pstmt = conn.prepareStatement(lockSql);
            pstmt.setLong(1, dataSakusei.getDataSaId());
            pstmt.setInt(2, dataSakusei.getDataSasbtCd());
            pstmt.setString(3, dataSakusei.getDataSatblId());

            rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(rs.getString("A_DATA_SAKUSEI_ID"));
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
     * <p>[概 要] 更新処理を行なうメソッドです。</p>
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
        try {
            pstmt = conn.prepareStatement(updateSql);
            PreparedStatementWrap wrap = new PreparedStatementWrap(pstmt);
            wrap.setLongNull(1, dataSakusei.getKansiIraiId());
            pstmt.setLong(2, dataSakusei.getDataSaId());
            pstmt.setInt(3, dataSakusei.getDataSasbtCd());
            pstmt.setString(4, dataSakusei.getDataSatblId());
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
            MHH.debug("End " + this.getClass().getName());
        }

        return count;
    }

}

/*
 * $Log: DataSakuseiUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
