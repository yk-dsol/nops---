package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IUpdateDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置ユニットに履歴クラスです。</p>
 * <p>[詳 細] EsXferunitREテーブル更新クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EXferunitUpdateReDAO extends AbstractSchemaDAO implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EXferunitUpdateReDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置ユニット履歴機能";

    /**
     * ヒント句（LOCK）です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("", "EXferunitUpdateReDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "EXferunitUpdateReDAO");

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
    public EXferunitUpdateReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer lockBf = new StringBuffer();
        lockBf.append("SELECT ");
        lockBf.append(HINT_LOCK + " ");
        lockBf.append   ("A_XFERUNIT_RID ");
        lockBf.append("FROM ");
        lockBf.append   (concatKanshiSchemaNm("E_XFERUNIT "));
        lockBf.append("WHERE ");
        lockBf.append   ("A_XFERUNIT_RID IN ( ");
        lockBf.append       ("SELECT ");
        lockBf.append           ("A_XFERUNIT_RID ");                                                // 情報転送装置ユニット履歴ＩＤ
        lockBf.append       ("FROM ");
        lockBf.append           (concatWkSchemaNm("ES_XFERUNIT "));
        lockBf.append       ("WHERE ");
        lockBf.append           ("A_DATA_SAKUSEI_ID = ? ");                                         // データ作成要求管理ＩＤ
        lockBf.append           ("AND ");
        lockBf.append           ("A_DATA_SA_FLG = " + DataSaFlgConstants.BEFORE_UPDATE + " ) ");    // データ作成フラグ
        lockBf.append("FOR UPDATE NOWAIT ");
        lockSQL = lockBf.toString();

        StringBuffer upBf = new StringBuffer();
        upBf.append("UPDATE ");
        upBf.append(HINT + " ");
        upBf.append   (concatKanshiSchemaNm("E_XFERUNIT "));
        upBf.append("SET ");
        upBf.append   ("A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_OFF + ", ");                 // 現用フラグ
        upBf.append   ("A_YUKO_END_DT = ?, ");                                                  // 有効終了日時
        upBf.append   ("A_REC_TIMESTAMP = SYSDATE, ");
        upBf.append   ("A_REC_UPDATE_ID = '" + FunctionConstants.DATA_REFLECT_ID + "' "); // レコード更新者
        upBf.append("WHERE ");
        upBf.append   ("A_XFERUNIT_RID IN ( ");
        upBf.append       ("SELECT ");
        upBf.append           ("A_XFERUNIT_RID ");                                              // 情報転送装置ユニット履歴ＩＤ
        upBf.append       ("FROM ");
        upBf.append           (concatWkSchemaNm("ES_XFERUNIT "));
        upBf.append       ("WHERE ");
        upBf.append           ("A_DATA_SAKUSEI_ID = ? ");                                       // データ作成要求管理ＩＤ
        upBf.append           ("AND ");
        upBf.append           ("A_DATA_SA_FLG = " + DataSaFlgConstants.BEFORE_UPDATE + " ) ");  // データ作成フラグ
        updateSQL = upBf.toString();
    }

    /**
     * <p>[概 要] 検索（LOCK）処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 取得項目
     * @throws SQLException データベースアクセスエラーの場合
     */
    public ArrayList select(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        DataSakuseiBO reqBo = (DataSakuseiBO)bo;
        ArrayList list = new ArrayList();

        try {
            pstmt = conn.prepareStatement(lockSQL);

            pstmt.setLong(1, reqBo.getDataSakuseiId());     // データ作成要求管理ＩＤ

            rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(rs.getString("A_XFERUNIT_RID"));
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
        PreparedStatement pstmt = null;
        int count = 0;

        DataSakuseiBO reqBO = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(updateSQL);

            pstmt.setTimestamp(1, (Timestamp) reqBO.getKansiIraiDt());      // 監視依頼日時
            pstmt.setLong(2, reqBO.getDataSakuseiId());                     // データ作成要求管理ＩＤ

            // 処理実行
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
        return count;
    }

}

/*
 * $Log: EXferunitUpdateReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
