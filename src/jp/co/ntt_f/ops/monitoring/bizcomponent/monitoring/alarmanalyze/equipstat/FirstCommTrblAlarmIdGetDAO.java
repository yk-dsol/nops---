package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.equipstat;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.monitoring.common.message.group.AlarmStatChgGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 発生中の通信異常警報の、初回発生時警報ＩＤを取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
final class FirstCommTrblAlarmIdGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FirstCommTrblAlarmIdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初回通信異常警報ＩＤ取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "FirstCommTrblAlarmIdGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL
        = "SELECT " + HINT
        +   " A_KEIHO_ID"   // 警報ID
        + " FROM"
        +   " E_KEIHO"      // 発生中警報E
        + " WHERE"
        +       " A_SOTI_ID = ?"            // パラメータ1: 監視装置ID
        +   " AND A_KEIHOU_CD = ?"          // パラメータ2: 警報内容CD
        +   " AND A_KEIHOUSBT_CD = ?"       // パラメータ3: 警報種別CD
        +   " AND A_KEIHO_SIBT_CD = ?"      // パラメータ4: 警報識別CD
        +   " AND A_KEIHO_SIST_CD = ?";     // パラメータ5: 警報識別詳細CD

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FirstCommTrblAlarmIdGetDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public FirstCommTrblAlarmIdGetDAO(String newUserId) {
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
        return SELECT_SQL;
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

        // 受け取るのは状態変化です。
        AlarmStatChgGroup param = (AlarmStatChgGroup)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setString(1, param.getSotiId());             // パラメータ1: 監視装置ID
        psWrap.setIntNull(2, param.getKeihouCd());          // パラメータ2: 警報内容CD
        psWrap.setIntNull(3, param.getKeihousbtCd());       // パラメータ3: 警報種別CD
        psWrap.setIntNull(4, param.getKeihoSibtCd());       // パラメータ4: 警報識別CD
        psWrap.setIntNull(5, param.getKeihoSistCd());       // パラメータ5: 警報識別詳細CD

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

        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        List ret = new ArrayList();

        if (rsWrap.next()) {
            ret.add(rsWrap.getLongClass("A_KEIHO_ID"));
        }

        return ret;
    }

}

/*
 * $Log: FirstCommTrblAlarmIdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
