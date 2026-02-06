package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;

/**
 * <p>[概 要] 警報履歴更新処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/1/29 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/1/29 大久保彰 初版
 */
final class PowerfailAlarmHistoryUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailAlarmHistoryUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報履歴更新処理";

    /**
     * SELECT 文のヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHint("", "PowerfailAlarmHistoryUpdDAO");

    /**
     * UPDATE 文のヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("INDEX(E_KEIHOR E_KEIHOR_P)", "PowerfailAlarmHistoryUpdDAO");


    /**
     * ロック用の SQL 文です。
     */
    private static final String SQL_SEL
    = "SELECT "
    + HINT_SEL + " "
    + "A_KEIHO_ID "
    + "FROM E_KEIHOR "
    + "WHERE A_KEIHO_ID = ? "
    + "FOR UPDATE";


    /**
     * 更新用の SQL 文です。
     */
    private static final String UPDATE_SQL =

        "UPDATE " + HINT_UPD
        + "    E_KEIHOR SET"
        + "    A_MIKAKU_FLG = " + MikakuFlgConstants.CONFIRMED + ","
        + "    A_REC_TIMESTAMP = SYSDATE,"
        + "    A_REC_UPDATE_ID = '" + FunctionConstants.INFO_POWERFAILMANAGE_ID + "'"
        + " WHERE A_KEIHO_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public PowerfailAlarmHistoryUpdDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] レコードロック用の SQL 文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return レコードロック用の SQL 文
     */
    protected String createLockSql(IBusinessObject bo) {
        return SQL_SEL;
    }

    /**
     * <p>[概 要] レコードロック用の SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatement オブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatement オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter(
        PreparedStatement ps,
        IBusinessObject bo
    )   throws SQLException
    {
        PowerfailAlarmHistoryUpdBO powerfailAlarmBO = (PowerfailAlarmHistoryUpdBO)bo;
        PreparedStatementWrap psw = new PreparedStatementWrap(ps);

        psw.setLongNull(1, powerfailAlarmBO.getKeihoId());    // 警報情報・警報ＩＤを設定します。

        return ps;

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

        PowerfailAlarmHistoryUpdBO alarmHistoryUpdBO = (PowerfailAlarmHistoryUpdBO)bo;
        PreparedStatementWrap psw = new PreparedStatementWrap(ps);

        // 更新条件の設定です。
        psw.setLongNull(1, alarmHistoryUpdBO.getKeihoId());      // 警報情報・発生警報ＩＤを設定します。

        return ps;
    }
}

/*
 * $Log: PowerfailAlarmHistoryUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.2  2007/03/06 08:45:42  a-ookubo
 * UT Complete(SQL修正)
 *
 * Revision 1.1  2007/02/24 08:01:47  a-ookubo
 * UT　Complete(停電)
 *
 */
