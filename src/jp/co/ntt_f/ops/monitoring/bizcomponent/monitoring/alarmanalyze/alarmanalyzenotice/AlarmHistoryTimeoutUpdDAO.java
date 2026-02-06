package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzenotice;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 通信異常マスクタイムアウト時 警報履歴更新処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class AlarmHistoryTimeoutUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmHistoryTimeoutUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通信異常マスクタイムアウト時 警報履歴更新処理";

    /**
     * ヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("", "AlarmHistoryTimeoutUpdDAO");

    /**
     * ロック用ヒント句です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("", "AlarmHistoryTimeoutUpdDAO");

    /**
     * ロック用の SQL 文です。
     */
    private static final String LOCK_SQL =

          " SELECT " + HINT_LOCK
        + "       A_KEIHO_ID "
        + "  FROM E_KEIHOR"
        + " WHERE A_KEIHO_ID = ?"
        + " FOR UPDATE";

    /**
     * 更新用の SQL 文です。
     */
    private static final String UPDATE_SQL =

        "UPDATE " + HINT_UPD
        + "    E_KEIHOR SET"
        + "    A_TUSHINC_FLG = " + TushinCFlgConstants.NORMAL + ","
        + "    A_YOKUKAI_MDT = ?,"
        + "    A_GEN_ID = ?,"
        + "    A_REC_TIMESTAMP = SYSDATE,"
        + "    A_REC_UPDATE_ID = ?"
        + " WHERE A_KEIHO_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public AlarmHistoryTimeoutUpdDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するテーブルロック用のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createLockSql(IBusinessObject bo) {
        return LOCK_SQL;
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return UPDATE_SQL;
    }

    /**
     * <p>[概 要] テーブルロック用のSQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        AbstractEditAlarmInfoGroup recvAlarmInfoBO = (AbstractEditAlarmInfoGroup)bo;
        PreparedStatementWrap psw = new PreparedStatementWrap(ps);

        psw.setLongNull(1, recvAlarmInfoBO.getKeihoId());    // 警報情報・警報ＩＤを設定します。

        return null;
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

        AbstractEditAlarmInfoGroup recvAlarmInfoBO = (AbstractEditAlarmInfoGroup)bo;
        PreparedStatementWrap psw = new PreparedStatementWrap(ps);

        // 更新内容の設定です。
        psw.setTimestamp(1, recvAlarmInfoBO.getTourokuMdt());  // 警報情報・登録日時を設定します。
        psw.setLongNull(2, recvAlarmInfoBO.getHAKeihoId());    // 警報情報・発生警報ＩＤを設定します。
        psw.setString(3, recvAlarmInfoBO.getRecUpdateId());    // 警報情報・レコード更新者を設定します。
        // 更新条件の設定です。
        psw.setLongNull(4, recvAlarmInfoBO.getKeihoId());      // 警報情報・警報ＩＤを設定します。

        return ps;
    }
}

/*
 * $Log: AlarmHistoryTimeoutUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
