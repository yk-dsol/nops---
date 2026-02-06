package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.confirmalarm.confirmalarmdetail;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmBO;

/**
 * <p>[概 要] 警報履歴更新処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
final class ConfirmAlarmHistoryUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmHistoryUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報履歴更新処理";

    /**
     * 更新用ヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("", "ConfirmAlarmHistoryUpdDAO");

    /**
     * ロック用ヒント句です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("", "ConfirmAlarmHistoryUpdDAO");

    /**
     * ロック用の SQL 文です。
     */
    private static final String LOCK_SQL =
        "SELECT "
            + HINT_LOCK
            + " A_KEIHO_ID "            // 警報ID
            + " from "
            + "    E_KEIHOR"            // 警報履歴En
            + " WHERE "
            + "     A_KEIHO_ID = ?"     // 警報ID
            + " FOR UPDATE NOWAIT";

    /**
     * 更新用の SQL 文です。
     */
    private static final String UPDATE_SQL =
        "UPDATE"
            + HINT_UPD
            + " E_KEIHOR"                   // 警報履歴En
            + " SET A_MIKAKU_FLG = "        // 配信対象区分
            + MikakuFlgConstants.CONFIRMED  // 配信対象区分 = 確認したこと
            + ", A_REC_TIMESTAMP = SYSDATE" // レコード更新日時
            + ", A_REC_UPDATE_ID = ?"       // レコード更新者
            + " WHERE"
            + " A_KEIHO_ID = ?";            // 警報ＩＤ

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public ConfirmAlarmHistoryUpdDAO(String newUserId) {
        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するテーブルロック用のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createLockSql(IBusinessObject bo) {
        return LOCK_SQL;
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return UPDATE_SQL;
    }

    /**
     * <p>[概 要] テーブルロック用のSQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        ConfirmAlarmBO lockBO = (ConfirmAlarmBO) bo;
        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        // 更新条件
        psW.setLong(1, lockBO.getTempAlarmID()); // 警報ＩＤ

        return null;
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

        ConfirmAlarmBO updateBO = (ConfirmAlarmBO) bo;
        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        // 更新する情報
        psW.setString(1, updateBO.getUserId());             // レコード更新者

        // 更新条件
        psW.setLong(2, updateBO.getTempAlarmID());          // 警報ID

        return ps;
    }
}

/*
 * $Log: ConfirmAlarmHistoryUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
