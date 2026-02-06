package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.snmpconnectinfoupd;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect.MUREInfoBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] センタ接続装置収容通信サーバ取得処理クラスです。</p>
 * <p>[詳 細] 検索キーはセンタ接続装置ＩＤです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class MUREEntryCommGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MUREEntryCommGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置収容通信サーバ取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "MUREEntryCommGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        " select" + HINT
        + "     E_CENTER_DIV.A_BILL_ID,"
        + "     E_SERVER.A_SERVERM_ID,"
        + "     E_SERVER.A_SERVER_GRP_NO"
        + " from"
        + "     E_CENTER_DIV"
        + " inner join"
        + "      E_CENT_TUSIN"
        + "     inner join E_SERVER"
        + "     on"
        + "     E_CENT_TUSIN.A_IP_ADDRESS = E_SERVER.A_IP_ADDRESS"
        + " on"
        + " E_CENTER_DIV.A_CENTER_DIV_ID = E_CENT_TUSIN.A_CENTER_DIV_ID and"
        + " E_CENTER_DIV.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " and"
        + " E_CENTER_DIV.A_CENTER_DIV_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MUREEntryCommGetDAO(String newUserId) {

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

        MUREInfoBO selectBo = (MUREInfoBO)bo;

        ps.setString(1, selectBo.getCenterDivId().getValue());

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
            MUREEntryCommBO row = new MUREEntryCommBO();

            row.setBillId(rsW.getString("A_BILL_ID"));
            row.setServermId(rsW.getLong("A_SERVERM_ID"));
            row.setServerGrpNo(rsW.getInt("A_SERVER_GRP_NO"));

            lst.add(row);
        }
        return lst;
    }
}

/*
 * $Log: MUREEntryCommGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
