package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.timethrhld;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 時間しきい値警報履歴登録処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class TimeThrhldHistoryInsertDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimeThrhldHistoryInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "時間しきい値警報履歴登録処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "TimeThrhldHistoryInsertDAO");

    /**
     * 登録用の SQL 文です。
     */
    private static final String INSERT_SQL =

        "INSERT " + HINT
        + "    INTO E_TIME_SIKI ("
        + "            A_KEIHO_ID,"
        + "            A_SETTEISBT_CD1,"
        + "            A_TM1_VALUE,"
        + "            A_SETTEISBT_CD2,"
        + "            A_TM2_VALUE,"
        + "            A_REC_TIMESTAMP,"
        + "            A_REC_UPDATE_ID)"
        + "    VALUES (?, ?, ?, ?, ?, SYSDATE, '" + FunctionConstants.TIMER_THRHLD_MANAGE_ID + "')";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public TimeThrhldHistoryInsertDAO(String newUserId) {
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

        TimeThrhldHistoryBO timeThrhldHistoryBO = (TimeThrhldHistoryBO)bo;
        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        psW.setLong(1, timeThrhldHistoryBO.getKeihoId());
        psW.setInt(2, timeThrhldHistoryBO.getSetteisbtCd1());
        psW.setIntNull(3, timeThrhldHistoryBO.getTm1Value());
        psW.setInt(4, timeThrhldHistoryBO.getSetteisbtCd2());
        psW.setIntNull(5, timeThrhldHistoryBO.getTm2Value());

        return ps;
    }

}

/*
 * $Log: TimeThrhldHistoryInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
