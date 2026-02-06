package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitortimermanage.monitortimermanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視タイマ管理更新処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class KansiTimerUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KansiTimerUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視タイマ管理更新処理";

    /**
     * 更新用ヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("", "KansiTimerUpdDAO");

    /**
     * 更新用の SQL 文です。
     */
    private static final String UPDATE_SQL =

          " UPDATE" + HINT_UPD
        + "    E_KANSI_TIMER"
        + " SET"
        + "     A_TASK_ID = ?,"
        + "     A_TIME_OUT = ?,"
        + "     A_REC_TIMESTAMP = SYSDATE,"
        + "     A_REC_UPDATE_ID = ?"
        + " WHERE"
        + "     A_KINOU_CD = ? and"
        + "     A_BILL_ID = ? and"
        + "     A_SERVERM_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public KansiTimerUpdDAO(String newUserId) {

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

        KansiTimerInfoBO updateBO = (KansiTimerInfoBO)bo;
        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        psW.setString(1, updateBO.getTaskId());                     // タスクＩＤ
        psW.setTimestamp(2, updateBO.getTimeoutDt());               // タイムアウト日時
        psW.setString(3, FunctionConstants.MONITOR_TIMER_MANAGE_ID); // レコード更新者
        psW.setString(4, updateBO.getFuncId());                     // 機能ＩＤ
        psW.setString(5, updateBO.getBillId());                     // ビルＩＤ
        psW.setLong(6, updateBO.getServermId());                    // サーバ管理ＩＤ

        return ps;
    }
}

/*
 * $Log: KansiTimerUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
