package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitornodetrbl.monitornodetrbl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 再構築したタイマの情報を、監視タイマ管理Eに反映します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class TimerRebuildReflectDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimerRebuildReflectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視タイマ再構築情報反映クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "TimerRebuildReflectDAO");

    /**
     * 更新用のSQL文です。
     */
    private StringBuffer updateSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TimerRebuildReflectDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public TimerRebuildReflectDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        updateSQL = new StringBuffer();
        updateSQL.append("UPDATE ").append(HINT).append(" E_KANSI_TIMER");  // 監視タイマ管理E
        updateSQL.append(  " SET A_TASK_ID       = ?,");         // 1 タスクID
        updateSQL.append(      " A_SERVERM_ID    = ?,");         // 2 サーバ管理ID
        updateSQL.append(      " A_REC_TIMESTAMP = SYSDATE,");   //   レコード更新日時
        updateSQL.append(      " A_REC_UPDATE_ID = ?");          // 3 レコード更新者
        updateSQL.append(" WHERE A_KINOU_CD = ?");      // 4 機能CD
        updateSQL.append(  " AND A_BILL_ID  = ?");      // 5 ビルID

        return updateSQL.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        // 受け取るのは再構築タイマ情報です。
        RebuildTimerInfoBO param = (RebuildTimerInfoBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setString(1, param.getTaskId());        // 1 タスクID
        psWrap.setLongNull(2, param.getServermId());   // 2 サーバ管理ID
        psWrap.setString(3, FunctionConstants.MONITOR_NODE_TRBL_ID);   // 3 レコード更新者
        psWrap.setString(4, param.getKinouCd());       // 4 機能CD
        psWrap.setString(5, param.getBillId());        // 5 ビルID

        return ps;
    }

}

/*
 * $Log: TimerRebuildReflectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
