package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.alarmreevaluation;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.monitoring.common.message.TimerSetupInfoBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 次回実行設定日時情報検索クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/13 CWK2-0034MA 対応のため追加</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 */
final class NextSikiTimeOutSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NextSikiTimeOutSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "次回実行設定日時情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "NextSikiTimeOutSelectDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        " SELECT " + HINT
        + "        MIN(A_SIKI_TIMEOUT_DT) AS A_SIKI_TIMEOUT_DT"
        + "   FROM E_TIME_SIKI_TIMER"
        + "  WHERE A_BILL_ID = ?"
        + "    AND A_SIKI_TIMEOUT_DT IS NOT NULL";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NextSikiTimeOutSelectDAO() {
        super (FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public NextSikiTimeOutSelectDAO(String newUserId) {

        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        TimeThrhldAlarmAddBO timeThrhldAlarmTimerBO = (TimeThrhldAlarmAddBO)bo;

        ps.setString(1, timeThrhldAlarmTimerBO.getBillId());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs)
                                            throws SQLException {

        // 検索結果格納リストを作成します。
        ArrayList lst = new ArrayList();
        // SQL実行結果を取得します。
        ResultSetWrap rsW = new ResultSetWrap(rs);

        // 取得件数 処理を繰り返します。
        while (rsW.next()) {
            TimerSetupInfoBO row = new TimerSetupInfoBO();

            // 時間しきい値警報タイマ管理を格納します。
            row.setTimeoutDt(rsW.getTimestamp("A_SIKI_TIMEOUT_DT"));

            // 格納した時間しきい値警報タイマ情報をリストに格納します。
            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: NextSikiTimeOutSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

