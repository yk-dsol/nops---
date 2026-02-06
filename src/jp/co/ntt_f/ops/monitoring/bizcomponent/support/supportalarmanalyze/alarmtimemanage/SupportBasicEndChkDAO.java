package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.alarmtimemanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;


import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.SupportAlarmAnalyzeLogUtil;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] タイムアウトの判定DAOです。</p>
 * <p>[詳 細] タイムアウトの判定処理する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/14 CWK2-0162SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福
 * @author 2006/06/14 藤本 勇人 CWK2-0162SP 対応
 */
public class SupportBasicEndChkDAO implements IDeleteDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportBasicEndChkDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "タイムアウト判定DAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    // CWK2-0162SP 修正開始
    // private static final String RELEASE_ERROR = "LZ00102";
    private static final String RELEASE_ERROR = "LZ00110";
    // CWK2-0162SP 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "SupportBasicEndChkDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("", "SupportBasicEndChkDAO");

    /**
     * 削除用の SQL 文です。
     */
    private static final String DELETE_SQL =
        "DELETE "
        + HINT
        + " FROM E_ALM "
        + " WHERE E_ALM.A_TASK_ID = ? "
        + " AND E_ALM.A_TAIOU_ID IN "
        + " (SELECT A_TAIOU_ID FROM E_TAIOU "
        + "  WHERE E_TAIOU.A_TAIOU_JYOUTAI = ?) ";

    /**
     * 変更用の SQL 文です。
     */
    private static final String UPDATE_SQL =
        "UPDATE "
        + HINT_UPD
        + "E_ALM "
        + "SET E_ALM.A_TUCHI_MTM = to_date( ? , 'YYYY-MM-DD hh24:mi:ss') "
        + "WHERE E_ALM.A_ALMS_ID = ? ";

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int delete(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        int count = 0;
        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();

        SupportBasicEndChkBO endChkBo = (SupportBasicEndChkBO)bo;

        try {

            pstmt = conn.prepareStatement(DELETE_SQL);
            // SQLのパラメータ
            pstmt.setString(1, endChkBo.getTaskId());
            pstmt.setInt(2, TaiouJyoutaiCdConstants.FIN);

            count = pstmt.executeUpdate();
        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    log.writeWarningLog(e, FUNCTION_NAME, RELEASE_ERROR);
                }
            }
        }
        return count;

    }

    /**
     * <p>[概 要] 更新処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param bo ビジネスオブジェクト
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int update(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        int count = 0;
        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();

        SupportBasicEndChkBO endChkBo = (SupportBasicEndChkBO)bo;
        try {
            pstmt = conn.prepareStatement(UPDATE_SQL);
            pstmt.setString(1, endChkBo.getTuchiMtm());
            pstmt.setLong(2, endChkBo.getAlmsId());

            count = pstmt.executeUpdate();

        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    log.writeWarningLog(e, FUNCTION_NAME, RELEASE_ERROR);
                }
            }
        }
        return count;
    }
}

/*
 * $Log: SupportBasicEndChkDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
