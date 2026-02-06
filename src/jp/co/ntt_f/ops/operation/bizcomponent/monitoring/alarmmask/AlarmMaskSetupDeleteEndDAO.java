
package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;

/**
 * <p>[概 要] 警報マスク設定テーブルの物理削除クラスです。</p>
 * <p>[詳 細] 終了日時がシステム日時より１日前の過去のレコードを削除します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class AlarmMaskSetupDeleteEndDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskSetupDeleteEndDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク設定終了日削除処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "AlarmMaskSetupDeleteEndDAO");

    /**
     * 削除用の SQL 文です。
     */
    private static final String DELETE_SQL =
        "DELETE "
        + HINT
        + "  FROM E_KEIHO_MASK "
        + " WHERE A_SGU_JISI_E_YMD <= SYSDATE -1 "
        + "   AND A_SOTI_ID = ? ";

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return DELETE_SQL;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public AlarmMaskSetupDeleteEndDAO(String newUserId) {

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
        AlarmMaskSetupEndYmdDeleteBO alarmMaskSetupEndYmdDeleteBO = (AlarmMaskSetupEndYmdDeleteBO)bo;
        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        // SQLのパラメータ
        psW.setString(1, alarmMaskSetupEndYmdDeleteBO.getEndYmdSotiId());

        return ps;
    }
}

/*
 * $Log: AlarmMaskSetupDeleteEndDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
