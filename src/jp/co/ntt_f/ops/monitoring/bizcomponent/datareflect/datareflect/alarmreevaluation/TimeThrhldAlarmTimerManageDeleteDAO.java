package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.alarmreevaluation;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 時間しきい値警報タイマ管理削除クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梅崎 聡
 */
public class TimeThrhldAlarmTimerManageDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: TimeThrhldAlarmTimerManageDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TimeThrhldAlarmTimerManageDeleteDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "時間しきい値警報タイマ管理削除";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "TimeThrhldAlarmTimerManageDeleteDAO");

    /**
     * SQLです。
     */
    private static final String DELETE_SQL =
                      "DELETE "
                    + HINT
                    + " FROM "
                    + " E_TIME_SIKI_TIMER "
                    + " WHERE "
                    + " A_CHIKI_ID = ? "
                    + " AND A_SETTEISBT_CD = ? "
                    + " AND A_SETTEISBT_CD IN (1, 2)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TimeThrhldAlarmTimerManageDeleteDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
        return DELETE_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                                                            throws SQLException {

        TimeThrhldAlarmTimerManageDeleteBO deleteBO = (TimeThrhldAlarmTimerManageDeleteBO)bo;
        // 地気ID
        ps.setString(1, deleteBO.getChikiId());
        // 設定値識別CD
        ps.setInt(2, deleteBO.getSetteisbtCd());

        return ps;
    }
}

/*
 * $Log: TimeThrhldAlarmTimerManageDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
