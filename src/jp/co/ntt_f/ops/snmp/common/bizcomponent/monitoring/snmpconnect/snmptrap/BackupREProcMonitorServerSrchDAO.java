package jp.co.ntt_f.ops.snmp.common.bizcomponent.monitoring.snmpconnect.snmptrap;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易ＲＥ処理監視サーバ検索クラスです。</p>
 * <p>[詳 細] 検索キー(簡易REID:kannireId)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class BackupREProcMonitorServerSrchDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BackupREProcMonitorServerSrchDAO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易ＲＥ処理監視サーバ検索";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "BackupREProcMonitorServerSrchDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        " SELECT DISTINCT " + HINT
      + "     E_SERVER.A_SETUZOKU_ID"
      + " FROM"
      + "     E_KANNI_SYUU     "
      + "     INNER JOIN E_XFER ON      "
      + "         (E_XFER.A_XFER_ID = E_KANNI_SYUU.A_XFER_ID and "
      + "          E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
      + "     INNER JOIN E_CENT_TUSIN ON"
      + "         (E_CENT_TUSIN.A_CENTER_DIV_ID = E_XFER.A_CENTER_DIV_ID )"
      + "     INNER JOIN E_SERVER ON"
      + "         (E_SERVER.A_IP_ADDRESS = E_CENT_TUSIN.A_IP_ADDRESS)"
      + " WHERE"
      + "     E_KANNI_SYUU.A_KANNIRE_ID = ?"
      + " UNION ALL "

      + " SELECT DISTINCT "
      + "     E_SERVER.A_SETUZOKU_ID"
      + " FROM"
      + "     E_KANNI_SYUU     "
      + "     INNER JOIN E_SNMP_MED ON      "
      + "         (E_SNMP_MED.A_SOTI_ID= E_KANNI_SYUU.A_SNMP_SOTI_ID)"
      + "     INNER JOIN E_SERVER ON"
      + "         (E_SERVER.A_SERVERM_ID = E_SNMP_MED.A_SERVERM_ID)"
      + " WHERE"
      + "     E_KANNI_SYUU.A_KANNIRE_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public BackupREProcMonitorServerSrchDAO(String newUserId) {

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
        return SELECT_SQL;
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

        BackupREProcMonitorServerSrchBO selectBO = (BackupREProcMonitorServerSrchBO)bo;

        ps.setString(1, selectBO.getKannireId());
        ps.setString(2, selectBO.getKannireId());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {
            BackupREProcMonitorServerSrchBO row = new BackupREProcMonitorServerSrchBO();

            row.setSetuzokuId(rsW.getLong("A_SETUZOKU_ID"));

            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: BackupREProcMonitorServerSrchDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
