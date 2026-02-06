package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.normalmonitorreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IUpdateDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置テーブル更新する永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 胡 震鈺
 */
public final class NormalMonitorUpdataDAO extends AbstractSchemaDAO implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NormalMonitorUpdataDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(NormalMonitorUpdataDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視装置テーブル更新機能";

    /**
     * ヒント句（LOCK）です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("", "NormalMonitorUpdataDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createUpdHint("", "NormalMonitorUpdataDAO");

    /**
     * LOCK用のSQL文です。
     */
    private String lockSQL;

    /**
     * 更新用の SQL 文です。
     */
    private String updateSQL;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public NormalMonitorUpdataDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer lockBf = new StringBuffer();
        lockBf.append("SELECT ");
        lockBf.append(HINT_LOCK + " ");
        lockBf.append   ("A_KSOUCHI_RID, ");
        lockBf.append   ("A_BILL_ID  ");
        lockBf.append("FROM ");
        lockBf.append   (concatKanshiSchemaNm("E_SOTI "));
        lockBf.append("WHERE ");
        lockBf.append   ("A_SOTI_ID = ? ");
        lockBf.append   ("AND ");
        lockBf.append   ("A_GENYOU_FLG = ? ");
        lockBf.append("FOR UPDATE NOWAIT ");
        lockSQL = lockBf.toString();

        StringBuffer upBf = new StringBuffer();
        upBf.append("UPDATE ");
        upBf.append(HINT + " ");
        upBf.append   (concatKanshiSchemaNm("E_SOTI "));
        upBf.append("SET ");
        upBf.append   ("A_SINSETU_FLG = ?, ");
        upBf.append   ("A_UNYO_FROM_DT = SYSDATE, ");
        upBf.append   ("A_REC_TIMESTAMP = SYSDATE, ");
        upBf.append   ("A_REC_UPDATE_ID = ? ");
        upBf.append("WHERE ");
        upBf.append   ("A_SOTI_ID = ? ");
        upBf.append   ("AND ");
        upBf.append   ("A_GENYOU_FLG = ? ");
        updateSQL = upBf.toString();
    }

    /**
     * <p>[概 要] 検索（LOCK）処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return ビルＩＤ
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        SotiBO sotiBO = (SotiBO)bo;
        try {
            pstmt = conn.prepareStatement(lockSQL);
            pstmt.setString(1, sotiBO.getSotiId());
            pstmt.setInt(2, GenyouFlgConstants.FLAG_ON);
            rs = pstmt.executeQuery();

            return getResult(rs);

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
        SotiBO sotiBO = (SotiBO)bo;
        try {
            pstmt = conn.prepareStatement(updateSQL);
            PreparedStatementWrap wrap = new PreparedStatementWrap(pstmt);
            wrap.setIntNull(1, sotiBO.getSinsetuFlg());
            pstmt.setString(2, sotiBO.getRecUpdateId());
            pstmt.setString(3, sotiBO.getSotiId());
            pstmt.setInt(4, GenyouFlgConstants.FLAG_ON);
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

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        ArrayList rsList = new ArrayList();

        while (rsWrap.next()) {
            SotiResultBO row = new SotiResultBO();
            row.setBillId(rsWrap.getString("A_BILL_ID"));
            rsList.add(row);
        }
        return rsList;
    }

}

/*
 * $Log: NormalMonitorUpdataDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
