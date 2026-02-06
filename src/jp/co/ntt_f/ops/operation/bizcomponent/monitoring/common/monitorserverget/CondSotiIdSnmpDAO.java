package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.common.monitorserverget;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＳＮＭＰ用ＩＰアドレス取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class CondSotiIdSnmpDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CondSotiIdSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰＩＰアドレス取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "CondSotiIdSnmpDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + "       HON.A_IP_ADDRESS HON_IP_ADDRESS,"
        + "       HON.A_SVR_JOTAI_FLG HON_JOTAI_FLG,"
        + "       DAI.A_IP_ADDRESS ERR_IP_ADDRESS,"
        + "       DAI.A_SVR_JOTAI_FLG ERR_JOTAI_FLG"
        + "  FROM E_SERVER DAI,"
        + "       (SELECT A_IP_ADDRESS,"
        + "               A_SVR_JOTAI_FLG,"
        + "               A_SUB_ID"
        + "          FROM E_SERVER ESV, "
        + "               (SELECT ES.A_SETUZOKU_ID"
        + "                  FROM E_SERVER ES,"
        + "                       (SELECT A_SERVERM_ID"
        + "                          FROM E_SNMP_MED"
        + "                         WHERE A_SOTI_ID = ?) EM"
        + "                 WHERE ES.A_SERVERM_ID = EM.A_SERVERM_ID"
        + "                   AND ES.A_SERVER_SBT = '" + ServerSbtConstants.MEDIATION + "') ESM "
        + "         WHERE ESV.A_SERVERM_ID = ESM.A_SETUZOKU_ID"
        + "           AND ESV.A_SERVER_SBT = '" + ServerSbtConstants.MONITORING + "') HON "
        + " WHERE DAI.A_SERVERM_ID(+) = HON.A_SUB_ID"
        + "   AND DAI.A_SERVER_SBT(+) = '" + ServerSbtConstants.MONITORING + "'";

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
    public CondSotiIdSnmpDAO(String newUserId) {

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

        ps.setString(1, condSotiIdBO.getSotiId());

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
 * $Log: CondSotiIdSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
