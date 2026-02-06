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
 * <p>[概 要] 自動配信抑止DAOです。</p>
 * <p>[詳 細] 自動配信抑止判定処理する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/12/27 v2_2-25 新規</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 寺下 真理子 初版
 */
public class AutoPublishDeterDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoPublishDeterDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "自動配信抑止DAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * DBアクセス異常場合に出力するFATALログのメッセージ ID です。
     */
    private static final String DB_ERROR = "LZ00101";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "AutoPublishDeterDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT " + HINT + " "
            + "COUNT(A_BILL_ID) AS COUNT "
        + "FROM "
            + "E_AUTODELI_CONTROL "
        + "WHERE "
            + "A_BILL_ID = ? "
            + "AND ROWNUM = 1";

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     */
    public Collection select(DBConnection conn, IBusinessObject bo) {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();
        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();

        AutoPublishDeterBO autoBo = (AutoPublishDeterBO)bo;
        try {
            pstmt = conn.prepareStatement(SELECT_SQL);
            pstmt.setString(1, autoBo.getBillId());
            rs = pstmt.executeQuery();

            while (rs.next()) {
                AutoPublishDeterBO row = new AutoPublishDeterBO();
                row.setKensakukeka(Integer.toString(rs.getInt("COUNT")));
                lst.add(row);
            }
        } catch (SQLException e) {
            log.writeWarningLog(e, FUNCTION_NAME, DB_ERROR);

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
