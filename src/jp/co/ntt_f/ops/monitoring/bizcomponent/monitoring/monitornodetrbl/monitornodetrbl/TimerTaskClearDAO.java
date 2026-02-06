package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitornodetrbl.monitornodetrbl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 切戻対象となる監視SV配下のビルについて、監視タイマのタスクをクリアします。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class TimerTaskClearDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimerTaskClearDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視タイマタスク削除クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "TimerTaskClearDAO");

    /**
     * 更新用のSQL文です。
     */
    private StringBuffer updateSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TimerTaskClearDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public TimerTaskClearDAO(String newUserId) {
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

        // 機能IDの定数定義です。
        final String commTrbl = FunctionConstants.COMM_TRBL_MANAGE_ID;        // "通信異常管理機能"
        final String timerThrhld = FunctionConstants.TIMER_THRHLD_MANAGE_ID;  // "時間しきい値管理機能"
        final String mask = FunctionConstants.MSK_MANAGE_ID;                  // "マスク管理機能"
        final String nodeTrbl = FunctionConstants.MONITOR_NODE_TRBL_ID;       // "監視サーバ障害対応機能"
        // 現用フラグの定数です。
        final int genyou = GenyouFlgConstants.FLAG_ON;  // "現用データ"


        updateSQL = new StringBuffer();
        updateSQL.append("UPDATE ").append(HINT).append(" E_KANSI_TIMER");  // 監視タイマ管理E
        updateSQL.append(  " SET A_TASK_ID       = ' ',");         // タスクID
        updateSQL.append(      " A_REC_TIMESTAMP = SYSDATE,");     // レコード更新日時
        updateSQL.append(      " A_REC_UPDATE_ID = '").append(nodeTrbl).append("'");  // レコード更新者
        updateSQL.append(" WHERE A_KINOU_CD IN (");
        updateSQL.append(          "'").append(commTrbl).append("', ");     // "通信異常管理機能"
        updateSQL.append(          "'").append(timerThrhld).append("', ");  // "時間しきい値管理機能"
        updateSQL.append(          "'").append(mask).append("')");          // "マスク管理機能"

        // 対象となるビルの条件を追加していきます。
        updateSQL.append(  " AND (");

        // 1) 対象サーバ配下のセンタ接続装置が所属するビルです。
        updateSQL.append(        " EXISTS (");
        updateSQL.append(                 " SELECT E_CENTER_DIV.ROWID");
        updateSQL.append(                   " FROM E_CENT_TUSIN,");
        updateSQL.append(                        " E_CENTER_DIV");
        updateSQL.append(                  " WHERE E_CENT_TUSIN.A_IP_ADDRESS    = ?");  // パラメータ1: IPアドレス
        updateSQL.append(                    " AND E_CENTER_DIV.A_CENTER_DIV_ID = E_CENT_TUSIN.A_CENTER_DIV_ID");
        updateSQL.append(                    " AND E_CENTER_DIV.A_GENYOU_FLG    = ").append(genyou);
        updateSQL.append(                    " AND E_CENTER_DIV.A_BILL_ID       = E_KANSI_TIMER.A_BILL_ID");
        updateSQL.append(               " )");

        // 2) センタ接続装置配下の情報転送装置が所属するビルです。
        updateSQL.append(     " OR EXISTS (");
        updateSQL.append(                 " SELECT E_XFER.ROWID");
        updateSQL.append(                   " FROM E_CENT_TUSIN,");
        updateSQL.append(                        " E_XFER");
        updateSQL.append(                  " WHERE E_CENT_TUSIN.A_IP_ADDRESS = ?");  // パラメータ2: IPアドレス
        updateSQL.append(                    " AND E_XFER.A_CENTER_DIV_ID    = E_CENT_TUSIN.A_CENTER_DIV_ID");
        updateSQL.append(                    " AND E_XFER.A_GENYOU_FLG       = ").append(genyou);
        updateSQL.append(                    " AND E_XFER.A_BILL_ID          = E_KANSI_TIMER.A_BILL_ID");
        updateSQL.append(               " )");

        // 3) センタ接続装置配下の情報転送装置ユニットが所属するビルです。
        updateSQL.append(     " OR EXISTS (");
        updateSQL.append(                 " SELECT E_XFERUNIT.ROWID");
        updateSQL.append(                   " FROM E_CENT_TUSIN,");
        updateSQL.append(                        " E_XFERUNIT");
        updateSQL.append(                  " WHERE E_CENT_TUSIN.A_IP_ADDRESS  = ?");  // パラメータ3: IPアドレス
        updateSQL.append(                    " AND E_XFERUNIT.A_CENTER_DIV_ID = E_CENT_TUSIN.A_CENTER_DIV_ID");
        updateSQL.append(                    " AND E_XFERUNIT.A_GENYOU_FLG    = ").append(genyou);
        updateSQL.append(                    " AND E_XFERUNIT.A_BILL_ID       = E_KANSI_TIMER.A_BILL_ID");
        updateSQL.append(               " )");

        // 4) センタ接続装置配下の監視装置が所属するビルです。
        updateSQL.append(     " OR EXISTS (");
        updateSQL.append(                 " SELECT E_SOTI.ROWID");
        updateSQL.append(                   " FROM E_CENT_TUSIN,");
        updateSQL.append(                        " E_XFER,");
        updateSQL.append(                        " E_SOTI");
        updateSQL.append(                  " WHERE E_CENT_TUSIN.A_IP_ADDRESS = ?");  // パラメータ4: IPアドレス
        updateSQL.append(                    " AND E_XFER.A_CENTER_DIV_ID    = E_CENT_TUSIN.A_CENTER_DIV_ID");
        updateSQL.append(                    " AND E_XFER.A_GENYOU_FLG       = ").append(genyou);
        updateSQL.append(                    " AND E_SOTI.A_XFER_ID          = E_XFER.A_XFER_ID");
        updateSQL.append(                    " AND E_SOTI.A_GENYOU_FLG       = ").append(genyou);
        updateSQL.append(                    " AND E_SOTI.A_BILL_ID          = E_KANSI_TIMER.A_BILL_ID");
        updateSQL.append(               " )");

        // 5) 対象通信サーバ配下のSNMP装置が所属するビルです。
        updateSQL.append(     " OR EXISTS (");
        updateSQL.append(                 " SELECT E_SOTI.ROWID");
        updateSQL.append(                   " FROM E_SERVER,");
        updateSQL.append(                        " E_SNMP_MED,");
        updateSQL.append(                        " E_SOTI");
        updateSQL.append(                  " WHERE E_SERVER.A_IP_ADDRESS   = ?");  // パラメータ5: IPアドレス
        updateSQL.append(                    " AND E_SERVER.A_SERVER_SBT   = ?");  // パラメータ6: サーバ種別
        updateSQL.append(                    " AND E_SNMP_MED.A_SERVERM_ID = E_SERVER.A_SERVERM_ID");
        updateSQL.append(                    " AND E_SOTI.A_SOTI_ID        = E_SNMP_MED.A_SOTI_ID");
        updateSQL.append(                    " AND E_SOTI.A_GENYOU_FLG     = ").append(genyou);
        updateSQL.append(                    " AND E_SOTI.A_BILL_ID        = E_KANSI_TIMER.A_BILL_ID");
        updateSQL.append(               " )");

        updateSQL.append(      " )");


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

        // 受け取るのは障害ノード情報です。
        TrblNodeInfoBO param = (TrblNodeInfoBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        String ipAddress = param.getIpAddress();

        psWrap.setString(1, ipAddress);    // 1) センタ接続装置ぶん
        psWrap.setString(2, ipAddress);    // 2) 情報転送装置ぶん
        psWrap.setString(3, ipAddress);    // 3) 情報転送装置ユニットぶん
        psWrap.setString(4, ipAddress);    // 4) 監視装置ぶん
        psWrap.setString(5, ipAddress);    // 5) SNMP装置ぶん
        psWrap.setString(6, ServerSbtConstants.MEDIATION);  // サーバ種別("通信サーバ")


        return ps;
    }

}

/*
 * $Log: TimerTaskClearDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
