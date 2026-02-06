package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 多発警報判定DAOです。</p>
 * <p>[詳 細] 多発警報判定処理する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2005/11/17 CWK2-0146PT 対応。
 *            2005/12/08 CWK2-0250PT 対応。
 *            2006/06/28 CWK2-0161SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福
 * @author 2006/06/28 藤本 勇人 CWK2-0161SP 対応
 */
public class ManyAlarmJudgeDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmJudgeDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "多発警報判定DAO";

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
    private static final String HINT =
            DBUtil.createSelHint("ORDERED USE_NL(E_CHATTERING,E_TERM) INDEX(CHA E_CHATTERING_N1) INDEX(TER E_TERM_U1)",
                    "ManyAlarmJudgeDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT" + HINT + " "
            + "COUNT(A_CHATTERING_ID) "
        + "FROM "
            + "E_CHATTERING CHA, "
            + "E_TERM TER "
        + "WHERE "
            + "CHA.A_SOTI_ID = ? AND "
            + "CHA.A_TERM_ID = TER.A_TERM_ID AND "
            + "CHA.A_KEIHOUSBT_CD = ? AND "
            // CWK2-0161SP 追加開始
            + "CHA.A_KEIHO_SIBT_CD = ? AND "
            + "CHA.A_KEIHO_SIST_CD = ? AND "
            + "CHA.A_KEIHOU_CD = ? AND "
            // CWK2-0161SP 追加終了
            + "TER.A_USERKBN_CD IN(" + UserDivCdConstants.MONITORING_TERMINAL_USER + ", "
                                    + UserDivCdConstants.REGULATION_TERMINAL_USER + ", "
                                    + UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER + ") AND "
            + "TER.A_TERM_POS_CD IN(" + TermPosCdConstants.INDIVIDUAL + ", "
                                    + TermPosCdConstants.BASIC + ") ";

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

        ManyAlarmJudgeBO autoBo = (ManyAlarmJudgeBO)bo;
        try {
            pstmt = conn.prepareStatement(SELECT_SQL);
            pstmt.setString(1, autoBo.getSotiId());
            pstmt.setInt(2, autoBo.getKeihoSbtCd());
            // CWK2-0161SP 追加開始
            pstmt.setInt(3, autoBo.getKeihoSibtCd());
            pstmt.setInt(4, autoBo.getKeihoSistCd());
            pstmt.setInt(5, autoBo.getKeihouCd());
            // CWK2-0161SP 追加終了
            rs = pstmt.executeQuery();
            while (rs.next()) {
                ManyAlarmJudgeBO row = new ManyAlarmJudgeBO();
                row.setKensakukeka(Integer.toString(rs.getInt("COUNT(A_CHATTERING_ID)")));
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
 * $Log: ManyAlarmJudgeDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
