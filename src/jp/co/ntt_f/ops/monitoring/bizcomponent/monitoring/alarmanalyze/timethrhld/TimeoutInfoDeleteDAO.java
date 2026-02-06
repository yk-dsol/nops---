package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.timethrhld;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 時間しきい値警報タイマ管理削除処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class TimeoutInfoDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimeoutInfoDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "時間しきい値警報タイマ管理削除処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "TimeoutInfoDeleteDAO");

    /**
     * 削除用の SQL 文です。
     */
    private static final String DELETE_SQL =

        "DELETE " + HINT
        + "  FROM E_TIME_SIKI_TIMER"
        + "  WHERE A_BILL_ID = ?"
        + "    AND A_SIKI_TIMEOUT_DT <= ? ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public TimeoutInfoDeleteDAO(String newUserId) {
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
        return DELETE_SQL;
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

        TimeThrhldAlarmTimerBO timeThrhldAlarmTimerBO = (TimeThrhldAlarmTimerBO)bo;

        ps.setString(1, timeThrhldAlarmTimerBO.getBillId());
        ps.setTimestamp(2, timeThrhldAlarmTimerBO.getSysDate());

        return ps;
    }

}

/*
 * $Log: TimeoutInfoDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
