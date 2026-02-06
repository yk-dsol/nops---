package jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.common.SComMonitorCooperDataBO;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataReqBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 資産管理会社情報取得のためのデータベースアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 */
public class SComPortManageCompDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComPortManageCompDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "資産管理会社情報取得";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句1です。
     */
    private static final String HINT1 = DBUtil.createSelHint("", "SComPortManageCompDAO");

    /**
     * ヒント句2です。
     */
    private static final String HINT2 = DBUtil.createSelHint("INDEX(B E_SC_N1)", "SComPortManageCompDAO");


    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList result = null;

        try {
            SComMonitorCooperDataBO req = (SComMonitorCooperDataBO) bo;

            // SQLの作成
            StringBuffer sql = new StringBuffer();
            sql.append("SELECT ");
            sql.append(HINT1);
            sql.append(" DISTINCT SI.A_SISNKAI_CD AS COLUMN1, ");
            sql.append(" SI.A_SISNKAI_NM AS COLUMN2 ");
            sql.append("FROM ");
            sql.append(" E_SISNKAI SI, ");
            sql.append(" (" + createSqlStep1(req) + ") STEP1 ");
            sql.append("WHERE ");
            if (req.getGykknsFlg() == BilDataReqBO.GYOKAKU_MODE_ON) {
                sql.append(" STEP1.A_GYKKNS_FLG <> ? ");
                sql.append(" AND ");
            }
            sql.append(" SI.A_SISNKAI_CD = STEP1.A_SISNKAI_CD ");
            sql.append(" AND SI.A_GENYOU_FLG = ? ");
            sql.append("ORDER BY ");
            sql.append(" COLUMN1 ");

            pstmt = conn.prepareStatement(sql.toString());

            // パラメータの設定をします。
            int index = 0;
            pstmt.setInt(++index, req.getSitenKeyCd());
            if (req.getEigyoKeyCd() != NullValueConstants.INT_NULL) {
                pstmt.setInt(++index, req.getEigyoKeyCd());
            }
            if (req.getScKeyCd() != NullValueConstants.INT_NULL) {
                pstmt.setInt(++index, req.getScKeyCd());
            }
            pstmt.setInt(++index, GenyouFlgConstants.FLAG_ON);
            pstmt.setInt(++index, GenyouFlgConstants.FLAG_ON);
            if (req.getGykknsFlg() == BilDataReqBO.GYOKAKU_MODE_ON) {
                pstmt.setInt(++index, req.getGykknsFlg());
            }
            pstmt.setInt(++index, GenyouFlgConstants.FLAG_ON);

            // SQLを実行します。
            rs = pstmt.executeQuery();

            // 結果を取得します。
            result = new ArrayList();
            while (rs.next()) {
                // １レコード分の検索結果をHashMapにセットします。
                HashMap row = new HashMap();
                row.put(SComPortManageCompDataBO.SISNKAI_CD, new Integer(rs.getInt("COLUMN1")));
                row.put(SComPortManageCompDataBO.SISNKAI_NM, rs.getString("COLUMN2"));

                // セットが完了したHashMapをリストに追加します。
                result.add(row);
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
        }

        return result;
    }


    /**
     * <p>[概 要] SQL(STEP1)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    private String createSqlStep1(SComMonitorCooperDataBO bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT2);
        sql.append(" DISTINCT BI.A_SISNKAI_CD, ");
        sql.append(" NVL(SC.A_GYKKNS_FLG, 0) A_GYKKNS_FLG ");
        sql.append("FROM ");
        sql.append(" E_KIKIBILL BI, ");
        sql.append(" E_SC SC ");
        sql.append("WHERE ");
        sql.append(" BI.A_SITEN_CD = ? ");
        if (bo.getEigyoKeyCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND BI.A_EIGYO_CD = ? ");
        }
        if (bo.getScKeyCd() != NullValueConstants.INT_NULL) {
            sql.append(" AND BI.A_SC_CD = ? ");
        }
        sql.append(" AND BI.A_GENYOU_FLG = ? ");
        sql.append(" AND SC.A_SC_CD(+) = BI.A_SC_CD ");
        sql.append(" AND SC.A_GENYOU_FLG(+) = ? ");

        return sql.toString();
    }


    /**
     * <p>[概 要] 検索結果をSComEquipDataBOにセットして返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public SComPortManageCompDataBO getResult(DBConnection conn,
            SComMonitorCooperDataBO req) throws SQLException {

        SComPortManageCompDataBO res = new SComPortManageCompDataBO(req);
        Collection list = select(conn, req);

        for (Iterator it = list.iterator(); it.hasNext();) {
            HashMap row = (HashMap) it.next();
            res.addResult(row);
        }
        return res;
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
 * $Log: SComPortManageCompDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
