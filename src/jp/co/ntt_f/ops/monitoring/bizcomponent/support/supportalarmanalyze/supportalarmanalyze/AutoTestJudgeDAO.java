package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 自動試験中判定DAOです。</p>
 * <p>[詳 細] 自動試験中判定処理する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/28 CWK2-0161SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福
 * @author 2006/06/28 藤本 勇人 CWK2-0161SP 対応
 */
public class AutoTestJudgeDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoTestJudgeDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "自動試験中判定DAO";

    /**
     * データベース異常ログのメッセージ ID です。
     */
    private static final String DB_ERROR = "LZ00101";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    //  CWK2-0161SP 修正開始
    //private static final String RELEASE_ERROR = "LZ00102";
    private static final String RELEASE_ERROR = "LZ00110";
    //  CWK2-0161SP 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "AutoTestJudgeDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " COUNT(*)"
        + " FROM E_REQUEST "
        + " WHERE A_SOTI_ID = ?"
        + " AND A_YOUKYU_SBT = 7";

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
        ArrayList lst = new ArrayList();
        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();

        AutoTestJudgeBO autoBo = (AutoTestJudgeBO)bo;
        try {
            pstmt = conn.prepareStatement(SELECT_SQL);
            pstmt.setString(1, autoBo.getSotiId());
            rs = pstmt.executeQuery();

            while (rs.next()) {
                AutoTestJudgeBO row = new AutoTestJudgeBO();
                row.setKensakukeka(Integer.toString(rs.getInt("COUNT(*)")));
                lst.add(row);
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    log.writeWarningLog(e, FUNCTION_NAME, RELEASE_ERROR);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    log.writeWarningLog(e, FUNCTION_NAME, RELEASE_ERROR);
                }
            }
        }
        return lst;
    }

}

/*
 * $Log: AutoTestJudgeDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
