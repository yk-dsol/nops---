
package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask;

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
 * <p>[概 要] 警報マスク設定監視装置ＩＤ取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class AlarmMaskSetupSotiIdSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskSetupSotiIdSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク設定監視装置ⅠＤ取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "AlarmMaskSetupSotiIdSelectDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        " SELECT "
        + HINT
        + "       A_SOTI_ID "
        + "  FROM E_KEIHO_MASK "
        + " WHERE A_KEIHO_MSK_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public AlarmMaskSetupSotiIdSelectDAO(String newUserId) {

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

        //BOの作成
        AlarmMaskSetupEndYmdDeleteBO alarmMaskSetupEndYmdDeleteBO = (AlarmMaskSetupEndYmdDeleteBO)bo;

        ps.setString(1, alarmMaskSetupEndYmdDeleteBO.getEndYmdKeihoMaskId());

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
            AlarmMaskSetupEndYmdDeleteBO row = new AlarmMaskSetupEndYmdDeleteBO();
            row.setEndYmdSotiId(rs.getString("A_SOTI_ID"));
            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: AlarmMaskSetupSotiIdSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
