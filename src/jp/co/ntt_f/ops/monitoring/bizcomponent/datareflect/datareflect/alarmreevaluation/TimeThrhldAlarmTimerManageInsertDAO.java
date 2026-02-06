package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.alarmreevaluation;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 時間しきい値逸脱警報追加時の時間しきい値警報タイマ管理登録処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/13 CWK2-0034MA 対応のため追加</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 */
public class TimeThrhldAlarmTimerManageInsertDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimeThrhldAlarmTimerManageInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "時間しきい値警報タイマ管理登録処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "TimeThrhldAlarmTimerManageInsertDAO");

    /**
     * 登録用の SQL 文です。
     */
    private static final String INSERT_SQL =

        "INSERT " + HINT
        + "    INTO E_TIME_SIKI_TIMER ("
        + "    A_TIME_SIKI_TIMER_ID,"
        + "    A_CHIKI_ID,"
        + "    A_BILL_ID,"
        + "    A_SETTEISBT_CD,"
        + "    A_SIKI_TIMEOUT_DT,"
        + "    A_REC_TIMESTAMP,"
        + "    A_REC_UPDATE_ID)"
        + " VALUES"
        + "    (?,?,?,?,?,SYSDATE,'"
        + FunctionConstants.DATA_REFLECT_ID + "')";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TimeThrhldAlarmTimerManageInsertDAO() {
        super (FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public TimeThrhldAlarmTimerManageInsertDAO(String newUserId) {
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
        return INSERT_SQL;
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
    protected PreparedStatement setParameter(
                PreparedStatement ps, IBusinessObject bo) throws SQLException {

        TimeThrhldAlarmAddBO addBO
            = (TimeThrhldAlarmAddBO)bo;

        ps.setLong(1, addBO.getTimeSikiTimerId());
        ps.setString(2, addBO.getChikiId());
        ps.setString(3, addBO.getBillId());
        ps.setInt(4, addBO.getSetteisbtCd());
        ps.setTimestamp(5, addBO.getTimeOutDt());

        return ps;
    }

}

/*
 * $Log: TimeThrhldAlarmTimerManageInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
