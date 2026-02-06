package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.endnotice;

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
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成要求管理テーブルを更新する永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2012/08/22 CWII-1532 SIバグ修正。</p>
 * <p>Copyright(c) 2005, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 智明
 * @author 2012/08/22 林 範そく CWII-1532 SIバグ修正
 */
public final class RequestUpdataDAO extends AbstractSchemaDAO implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RequestUpdataDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RequestUpdataDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成要求管理テーブル更新機能";

    /**
     * ヒント句（LOCK）です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("", "RequestUpdataDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "RequestUpdataDAO");

    /**
     * LOCK用の SQL 文です。
     */
    private String lockSql;

    /**
     * 更新用の SQL 文です。
     */
    private String updateSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public RequestUpdataDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT_LOCK + " ");
        bf.append   ("A_DATA_SAKUSEI_ID ");
        bf.append("FROM ");
        bf.append   (concatKanshiSchemaNm("E_DATA_SAKUSEI "));
        bf.append("WHERE ");
        bf.append   ("A_DATA_SA_ID = ? ");
        bf.append("FOR UPDATE NOWAIT");
        lockSql = bf.toString();

        bf = new StringBuffer();
        bf.append("UPDATE ");
        bf.append(HINT + " ");
        bf.append   (concatKanshiSchemaNm("E_DATA_SAKUSEI "));
        bf.append("SET ");
        bf.append   ("A_DATA_SA_FLG = ?, ");
        bf.append   ("A_REC_TIMESTAMP = SYSDATE, ");
        bf.append   ("A_REC_UPDATE_ID = '" + EquipConstants.REC_UPDATE_ID + "' ");
        bf.append("WHERE ");
        bf.append   ("A_DATA_SA_ID = ?");
        updateSql = bf.toString();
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

        DataSakuseiBO dataSakuseiBO = (DataSakuseiBO)bo;
        ArrayList list = new ArrayList();
        try {
            pstmt = conn.prepareStatement(lockSql);
            // CWII-1532 SI 修正行
            //pstmt.setInt(1, dataSakuseiBO.getDataSaId());
            pstmt.setLong(1, dataSakuseiBO.getDataSaId());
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

        DataSakuseiBO dataSakuseiBO = (DataSakuseiBO)bo;
        try {
            pstmt = conn.prepareStatement(updateSql);
            pstmt.setInt(1, dataSakuseiBO.getDataSaFlg());
            // CWII-1532 SI 修正行
            //pstmt.setInt(2, dataSakuseiBO.getDataSaId());
            pstmt.setLong(2, dataSakuseiBO.getDataSaId());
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
 * $Log: RequestUpdataDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
