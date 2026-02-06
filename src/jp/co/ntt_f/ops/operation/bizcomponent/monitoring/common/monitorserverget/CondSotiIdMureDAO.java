package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.common.monitorserverget;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＭＵＲＥ用ＩＰアドレス取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class CondSotiIdMureDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CondSotiIdMureDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＵＲＥＩＰアドレス取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "CondSotiIdMureDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + "       ECXSV.A_IP_ADDRESS HON_IP_ADDRESS, "
        + "       ECXSV.A_SVR_JOTAI_FLG HON_JOTAI_FLG, "
        + "       ESERV.A_IP_ADDRESS ERR_IP_ADDRESS, "
        + "       ESERV.A_SVR_JOTAI_FLG ERR_JOTAI_FLG "
        + "  FROM E_SERVER ESERV,  "
        + "       (SELECT ESVR.A_SERVERM_ID, "
        + "               ESVR.A_IP_ADDRESS, "
        + "               ESVR.A_SVR_JOTAI_FLG, "
        + "               ESVR.A_SUB_ID "
        + "          FROM E_SERVER ESVR, "
        + "               (SELECT ESV.A_SETUZOKU_ID "
        + "                  FROM E_SERVER ESV, "
        + "                       (SELECT EC.A_IP_ADDRESS "
        + "                          FROM E_CENT_TUSIN EC, "
        + "                               (SELECT A_CENTER_DIV_ID "
        + "                                  FROM E_XFER "
        + "                                 WHERE A_XFER_ID = ?"
        + "                                   AND A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") EX "
        + "                         WHERE EX.A_CENTER_DIV_ID = EC.A_CENTER_DIV_ID) ECX "
        + "                 WHERE ECX.A_IP_ADDRESS = ESV.A_IP_ADDRESS"
        + "                   AND ESV.A_SERVER_SBT = '" + ServerSbtConstants.MEDIATION + "') ECXS "
        + "         WHERE ECXS.A_SETUZOKU_ID = ESVR.A_SERVERM_ID"
        + "           AND ESVR.A_SERVER_SBT = '" + ServerSbtConstants.MONITORING + "') ECXSV "
        + " WHERE ECXSV.A_SUB_ID = ESERV.A_SERVERM_ID(+)"
        + "   AND ESERV.A_SERVER_SBT(+) = '" + ServerSbtConstants.MONITORING + "'";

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
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public CondSotiIdMureDAO(String newUserId) {

        super (FUNCTION_NAME, newUserId);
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

        //BOの作成
        CondSotiIdBO condSotiIdBO = (CondSotiIdBO)bo;

        ps.setString(1, condSotiIdBO.getXferId());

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
    protected List getResult(ResultSet rs)
        throws SQLException {
        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {
            CondSotiIdBO row = new CondSotiIdBO();

            row.setConnectIpAddress(rsW.getString("HON_IP_ADDRESS"));
            row.setConnectSvrJotaiFlg(rsW.getIntNull("HON_JOTAI_FLG"));
            row.setTrblIpAddress(rsW.getString("ERR_IP_ADDRESS"));
            row.setTrblSvrJotaiFlg(rsW.getIntNull("ERR_JOTAI_FLG"));
            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: CondSotiIdMureDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
