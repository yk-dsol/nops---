package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitornodetrbl.monitornodetrbl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 再構築対象となる監視タイマの情報を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class RebuildTimerGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RebuildTimerGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "再構築対象タイマ情報取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "RebuildTimerGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private StringBuffer selectSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RebuildTimerGetDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public RebuildTimerGetDAO(String newUserId) {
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
        // 現用フラグの定数定義です。
        final int genyou = GenyouFlgConstants.FLAG_ON;  // "現用データ"


        selectSQL = new StringBuffer();
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append(      " A_KINOU_CD,");    // 1 機能CD
        selectSQL.append(      " A_BILL_ID,");     // 2 ビルID
        selectSQL.append(      " A_TIME_OUT");     // 3 タイムアウト日時
        selectSQL.append( " FROM E_KANSI_TIMER");
        selectSQL.append(" WHERE A_KINOU_CD IN (");
        selectSQL.append(          "'").append(commTrbl).append("', ");     // "通信異常管理機能"
        selectSQL.append(          "'").append(timerThrhld).append("', ");  // "時間しきい値管理機能"
        selectSQL.append(          "'").append(mask).append("')");          // "マスク管理機能"

        // 対象となるビルの条件を追加していきます。
        selectSQL.append(  " AND (");

        // 1) 対象サーバ配下のセンタ接続装置が所属するビルです。
        selectSQL.append(        " EXISTS (");
        selectSQL.append(                 " SELECT E_CENTER_DIV.ROWID");
        selectSQL.append(                   " FROM E_CENT_TUSIN,");
        selectSQL.append(                        " E_CENTER_DIV");
        selectSQL.append(                  " WHERE E_CENT_TUSIN.A_IP_ADDRESS    = ?");  // パラメータ1: IPアドレス
        selectSQL.append(                    " AND E_CENTER_DIV.A_CENTER_DIV_ID = E_CENT_TUSIN.A_CENTER_DIV_ID");
        selectSQL.append(                    " AND E_CENTER_DIV.A_GENYOU_FLG    = ").append(genyou);
        selectSQL.append(                    " AND E_CENTER_DIV.A_BILL_ID       = E_KANSI_TIMER.A_BILL_ID");
        selectSQL.append(               " )");

        // 2) センタ接続装置配下の情報転送装置が所属するビルです。
        selectSQL.append(     " OR EXISTS (");
        selectSQL.append(                 " SELECT E_XFER.ROWID");
        selectSQL.append(                   " FROM E_CENT_TUSIN,");
        selectSQL.append(                        " E_XFER");
        selectSQL.append(                  " WHERE E_CENT_TUSIN.A_IP_ADDRESS = ?");  // パラメータ2: IPアドレス
        selectSQL.append(                    " AND E_XFER.A_CENTER_DIV_ID    = E_CENT_TUSIN.A_CENTER_DIV_ID");
        selectSQL.append(                    " AND E_XFER.A_GENYOU_FLG       = ").append(genyou);
        selectSQL.append(                    " AND E_XFER.A_BILL_ID          = E_KANSI_TIMER.A_BILL_ID");
        selectSQL.append(               " )");

        // 3) センタ接続装置配下の情報転送装置ユニットが所属するビルです。
        selectSQL.append(     " OR EXISTS (");
        selectSQL.append(                 " SELECT E_XFERUNIT.ROWID");
        selectSQL.append(                   " FROM E_CENT_TUSIN,");
        selectSQL.append(                        " E_XFERUNIT");
        selectSQL.append(                  " WHERE E_CENT_TUSIN.A_IP_ADDRESS  = ?");  // パラメータ3: IPアドレス
        selectSQL.append(                    " AND E_XFERUNIT.A_CENTER_DIV_ID = E_CENT_TUSIN.A_CENTER_DIV_ID");
        selectSQL.append(                    " AND E_XFERUNIT.A_GENYOU_FLG    = ").append(genyou);
        selectSQL.append(                    " AND E_XFERUNIT.A_BILL_ID       = E_KANSI_TIMER.A_BILL_ID");
        selectSQL.append(               " )");

        // 4) センタ接続装置配下の監視装置が所属するビルです。
        selectSQL.append(     " OR EXISTS (");
        selectSQL.append(                 " SELECT E_SOTI.ROWID");
        selectSQL.append(                   " FROM E_CENT_TUSIN,");
        selectSQL.append(                        " E_XFER,");
        selectSQL.append(                        " E_SOTI");
        selectSQL.append(                  " WHERE E_CENT_TUSIN.A_IP_ADDRESS = ?");  // パラメータ4: IPアドレス
        selectSQL.append(                    " AND E_XFER.A_CENTER_DIV_ID    = E_CENT_TUSIN.A_CENTER_DIV_ID");
        selectSQL.append(                    " AND E_XFER.A_GENYOU_FLG       = ").append(genyou);
        selectSQL.append(                    " AND E_SOTI.A_XFER_ID          = E_XFER.A_XFER_ID");
        selectSQL.append(                    " AND E_SOTI.A_GENYOU_FLG       = ").append(genyou);
        selectSQL.append(                    " AND E_SOTI.A_BILL_ID          = E_KANSI_TIMER.A_BILL_ID");
        selectSQL.append(               " )");

        // 5) 対象通信サーバ配下のSNMP装置が所属するビルです。
        selectSQL.append(     " OR EXISTS (");
        selectSQL.append(                 " SELECT E_SOTI.ROWID");
        selectSQL.append(                   " FROM E_SERVER,");
        selectSQL.append(                        " E_SNMP_MED,");
        selectSQL.append(                        " E_SOTI");
        selectSQL.append(                  " WHERE E_SERVER.A_IP_ADDRESS   = ?");  // パラメータ5: IPアドレス
        selectSQL.append(                    " AND E_SERVER.A_SERVER_SBT   = ?");  // パラメータ6: サーバ種別
        selectSQL.append(                    " AND E_SNMP_MED.A_SERVERM_ID = E_SERVER.A_SERVERM_ID");
        selectSQL.append(                    " AND E_SOTI.A_SOTI_ID        = E_SNMP_MED.A_SOTI_ID");
        selectSQL.append(                    " AND E_SOTI.A_GENYOU_FLG     = ").append(genyou);
        selectSQL.append(                    " AND E_SOTI.A_BILL_ID        = E_KANSI_TIMER.A_BILL_ID");
        selectSQL.append(               " )");

        selectSQL.append(      " )");


        return selectSQL.toString();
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

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List ret = new ArrayList();
        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        while (rsWrap.next()) {
            // 再構築タイマ情報を返します。
            RebuildTimerInfoBO row = new RebuildTimerInfoBO();

            row.setKinouCd(rsWrap.getString("A_KINOU_CD"));      // 1 機能CD
            row.setBillId(rsWrap.getString("A_BILL_ID"));        // 2 ビルID
            row.setTimeOut(rsWrap.getTimestamp("A_TIME_OUT"));   // 3 タイムアウト日時

            ret.add(row);
        }


        return ret;
    }

}

/*
 * $Log: RebuildTimerGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
