package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.timethrhld;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 自監視サーバ判定情報検索クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
public class MonitorServerJudgeDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorServerJudgeDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "自監視サーバ判定情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "MonitorServerJudgeDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        " SELECT " + HINT
        + "        COUNT(A_KINOU_CD) AS DATA_CNT"
        + "   FROM E_KANSI_TIMER,"
        + "        E_SERVER"
        + "  WHERE E_KANSI_TIMER.A_KINOU_CD = ?"
        + "    AND E_KANSI_TIMER.A_BILL_ID = ?"
        + "    AND E_SERVER.A_IP_ADDRESS = ?"
        + "    AND E_SERVER.A_SERVER_SBT = ?"
        + "    AND E_KANSI_TIMER.A_SERVERM_ID = E_SERVER.A_SERVERM_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MonitorServerJudgeDAO(String newUserId) {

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

        MonitorServerJudgeBO serverJudgeBO = (MonitorServerJudgeBO)bo;

        ps.setString(1, serverJudgeBO.getFuncId());
        ps.setString(2, serverJudgeBO.getBillId());
        ps.setString(3, serverJudgeBO.getIpAddress());
        ps.setString(4, serverJudgeBO.getServerSbt());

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

        // 検索結果格納リストを作成します。
        ArrayList lst = new ArrayList();
        // SQL実行結果を取得します。
        ResultSetWrap rsW = new ResultSetWrap(rs);

        // 取得件数 処理を繰り返します。
        while (rsW.next()) {
            MonitorServerJudgeBO row = new MonitorServerJudgeBO();

            // データ件数を自監視サーバ判定情報に格納します。
            row.setDataCnt(rsW.getLong("DATA_CNT"));

            // 格納した自監視サーバ判定情報をリストに格納します。
            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: MonitorServerJudgeDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

