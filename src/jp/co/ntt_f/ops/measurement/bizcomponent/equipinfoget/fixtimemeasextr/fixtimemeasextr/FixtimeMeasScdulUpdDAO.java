package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測スケジュール更新クラスします。</p>
 * <p>[詳 細] スケジュール管理タスクIDを設定するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class FixtimeMeasScdulUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasScdulUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasScdulUpdDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定時計測スケジュール更新";

    /**
     * WHERE句です。
     */
    private static final String WHERE =
                    " WHERE"
                    +   " A_TEIJI_SCHE_ID = ?";

    /**
     * ロック用SQLです。
     */
    private static final String LOCK_SQL =
                    "SELECT "
                    + DBUtil.createSelHint("", "FixtimeMeasScdulUpdDAO")
                    +   " A_TEIJI_SCHE_ID"
                    + " FROM"
                    +   " E_TEIIJ_TIME_LINE"
                    + WHERE
                    + " FOR UPDATE NOWAIT";

    /**
     * 更新用SQLです。
     */
    private static final String UPD_SQL =
                    "UPDATE "
                    + DBUtil.createUpdHint("", "FixtimeMeasScdulUpdDAO")
                    +   " E_TEIIJ_TIME_LINE"
                    + " SET"
                    +   " A_SCHE_TASK_ID = ?"
                    +   ", A_REC_TIMESTAMP = SYSDATE"
                    +   ", A_REC_UPDATE_ID = ?"
                    + WHERE;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasScdulUpdDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するテーブルロック用のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createLockSql(IBusinessObject bo) {
        return LOCK_SQL;
    }

    /**
     * <p>[概 要] テーブルロック用のSQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        setConditionParameter(ps, bo, 1);

        return ps;
    }

    /**
     * <p>[概 要] 更新用SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
        return UPD_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                                                            throws SQLException {

        // 定時計測スケジュール情報
        FixtimeMeasScdulBO scdulBO = (FixtimeMeasScdulBO)bo;

        int index = 1;
        ps.setString(index++, scdulBO.getScheTaskId());
        ps.setString(index++, scdulBO.getUserId());
        setConditionParameter(ps, bo, index);

        return ps;
    }

    /**
     * <p>[概 要] SQLのWHERE句のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @param index パラメータのインデックス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void setConditionParameter(PreparedStatement ps, IBusinessObject bo,
                                               int index) throws SQLException {

        // 定時計測スケジュール情報格納オブジェクトを取得
        FixtimeMeasScdulBO condBO = (FixtimeMeasScdulBO)bo;

        ps.setLong(index, condBO.getTeijiScheId());

    }

}

/*
 * $Log: FixtimeMeasScdulUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
