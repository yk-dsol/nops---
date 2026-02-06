package jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視サーバのIP取得クラスです。</p>
 * <p>[詳 細] 監視装置IDを元に対象の監視サーバまでの接続パスを特定します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

public class NrmlMonitoringServerIpSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NrmlMonitoringServerIpSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名格納変数です。
     */
    private static final String FUNCTION_NAME = "送信先監視サーバIPアドレス取得処理（通常監視装置）";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "NrmlMonitoringServerIpSelectDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録しています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public NrmlMonitoringServerIpSelectDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject newBo) {
        StringBuffer sb = new StringBuffer();
        sb.append ("SELECT ");
        sb.append (HINT + " ");
        sb.append     ("KANSI.A_IP_ADDRESS HON_IP_ADDRESS, ");
        sb.append     ("KANSI.A_SVR_JOTAI_FLG HON_JOTAI_FLG, ");
        sb.append     ("SUB.A_IP_ADDRESS ERR_IP_ADDRESS, ");
        sb.append     ("SUB.A_SVR_JOTAI_FLG ERR_JOTAI_FLG ");
        sb.append ("FROM ");
        sb.append     ("E_SERVER KANSI, ");
        sb.append     ("E_SERVER TUSIN, ");
        sb.append     ("E_CENT_TUSIN CENT, ");
        sb.append     ("E_XFER SOTIJ, ");
        sb.append     ("E_SOTI SOTIK, ");
        sb.append     ("E_SERVER SUB ");
        sb.append ("WHERE ");
        sb.append     ("KANSI.A_SERVERM_ID = TUSIN.A_SETUZOKU_ID ");
        sb.append     ("AND ");
        sb.append     ("TUSIN.A_IP_ADDRESS = CENT.A_IP_ADDRESS ");
        sb.append     ("AND ");
        sb.append     ("CENT.A_CENTER_DIV_ID = SOTIJ.A_CENTER_DIV_ID ");
        sb.append     ("AND ");
        sb.append     ("SOTIJ.A_GENYOU_FLG = ");
        sb.append     (GenyouFlgConstants.FLAG_ON);
        sb.append     (" ");
        sb.append     ("AND ");
        sb.append     ("SOTIJ.A_XFER_ID = SOTIK.A_XFER_ID ");
        sb.append     ("AND ");
        sb.append     ("SOTIK.A_GENYOU_FLG = ");
        sb.append     (GenyouFlgConstants.FLAG_ON);
        sb.append     (" ");
        sb.append     ("AND ");
        sb.append     ("SOTIK.A_SOTI_IF_CD <> ");
        sb.append     (SotiIfCdConstants.SNMP);
        sb.append     (" ");
        sb.append     ("AND ");
        sb.append     ("SOTIK.A_SOTI_ID = ? ");
        sb.append     ("AND ");
        sb.append     ("KANSI.A_SUB_ID = SUB.A_SERVERM_ID(+) ");
        sb.append     ("AND ");
        sb.append     ("SUB.A_SERVER_SBT(+) = " + ServerSbtConstants.MONITORING + " ");
        sb.append ("UNION ");
        sb.append ("SELECT ");
        sb.append     ("KANSI.A_IP_ADDRESS HON_IP_ADDRESS, ");
        sb.append     ("KANSI.A_SVR_JOTAI_FLG HON_JOTAI_FLG, ");
        sb.append     ("SUB.A_IP_ADDRESS ERR_IP_ADDRESS, ");
        sb.append     ("SUB.A_SVR_JOTAI_FLG ERR_JOTAI_FLG ");
        sb.append ("FROM ");
        sb.append     ("E_SERVER KANSI, ");
        sb.append     ("E_SERVER TUSIN, ");
        sb.append     ("E_SNMP_MED SNMP, ");
        sb.append     ("E_SOTI SOTI, ");
        sb.append     ("E_SERVER SUB ");
        sb.append ("WHERE ");
        sb.append     ("KANSI.A_SERVERM_ID = TUSIN.A_SETUZOKU_ID ");
        sb.append     ("AND ");
        sb.append     ("TUSIN.A_SERVERM_ID = SNMP.A_SERVERM_ID ");
        sb.append     ("AND ");
        sb.append     ("SNMP.A_SOTI_ID = SOTI.A_SOTI_ID ");
        sb.append     ("AND ");
        sb.append     ("SOTI.A_GENYOU_FLG = ");
        sb.append     (GenyouFlgConstants.FLAG_ON);
        sb.append     (" ");
        sb.append     ("AND ");
        sb.append     ("SOTI.A_SOTI_IF_CD = ");
        sb.append     (SotiIfCdConstants.SNMP);
        sb.append     (" ");
        sb.append     ("AND ");
        sb.append     ("SOTI.A_SOTI_ID = ? ");
        sb.append     ("AND ");
        sb.append     ("KANSI.A_SUB_ID = SUB.A_SERVERM_ID(+) ");
        sb.append     ("AND ");
        sb.append     ("SUB.A_SERVER_SBT(+) = " + ServerSbtConstants.MONITORING + " ");

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメータを設定するプリペアドステートメント
     * @param newBo ビジネスオブジェクト
     * @return パラメータが設定されたプリペアドステートメント
     * @throws SQLException SQL例外
     */
    protected PreparedStatement setParameter(PreparedStatement newPs,
            IBusinessObject newBo) throws SQLException {
        DataRefrectDetailBO bo = (DataRefrectDetailBO)newBo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(newPs);

        psWrap.setString(1, bo.getDataSatblId());
        psWrap.setString(2, bo.getDataSatblId());

        return newPs;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRs 実行結果
     * @return 検索結果の監視サーバIP
     * @throws SQLException SQL例外
     */
    protected List getResult(ResultSet newRs) throws SQLException {

        ResultSetWrap rsWrap = new ResultSetWrap(newRs);
        ArrayList rsList = new ArrayList();

        while (rsWrap.next()) {
            MonitoringServerIpBO row = new MonitoringServerIpBO();

            row.setConnectIpAddress(rsWrap.getString("HON_IP_ADDRESS"));
            row.setConnectSvrJotaiFlg(rsWrap.getIntNull("HON_JOTAI_FLG"));
            row.setTrblIpAddress(rsWrap.getString("ERR_IP_ADDRESS"));
            row.setTrblSvrJotaiFlg(rsWrap.getIntNull("ERR_JOTAI_FLG"));
            rsList.add(row);
        }
        return rsList;
    }

}

/*
 * $Log: NrmlMonitoringServerIpSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
