package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測値通信異常更新クラスです。</p>
 * <p>[詳 細] 通信異常時に定時計測値テーブルを更新するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/17 CWK2-0105PT 対応。
 *            2006/07/07 CWK2-0019PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/07/07 野崎 啓史 CWK2-0019PT3 故障対応
 */
final class FixtimeMeasValCommTrblUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasValCommTrblUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasValCommTrblUpdDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定時計測値通信異常更新";

    /**
     * WHERE句です。
     */
    private static final String WHERE =
                    " WHERE A_TEIJI_KEISOKU_VAL_ID IN"
                    + " (SELECT"
                    // CWK2-0019PT3 追加開始
                    +     " /*+ INDEX(TV2 E_TEIJI_VAL_P) */"
                    // CWK2-0019PT3 追加終了
                    +   " TV2.A_TEIJI_KEISOKU_VAL_ID"
                    + " FROM"
                    +   " (SELECT"
                    // CWK2-0019PT3 追加開始
                    +     " /*+ USE_NL(TV TT S) INDEX(TV E_TEIJI_VAL_N1)"
                    +     " INDEX(TT E_TEIJI_TANSI_N1) INDEX(S E_SOTI_N13) */"
                    // CWK2-0019PT3 追加終了
                    +     " MAX(TV.A_TIME),"
                    +     " TV.A_TEIJI_KEISOKU_TERM_ID,"
                    +     " MAX(TV.A_TEIJI_KEISOKU_VAL_ID) A_TEIJI_KEISOKU_VAL_ID"
                    +   " FROM"
                    +     " E_TEIJI_TANSI TT"
                    +     ", E_TEIJI_VAL TV"
                    +     ", E_SOTI S"
                    +   " WHERE TT.A_TEIJI_SCHE_ID = ?"
                    +   " AND TT.A_TEIJI_KEISOKU_TERM_ID = TV.A_TEIJI_KEISOKU_TERM_ID"
                    +   " AND TV.A_KEISOKU_ERR_CD = ?"
                    +   " AND TT.A_SOTI_ID = S.A_SOTI_ID"
                    +   " AND S.A_GENYOU_FLG = ?"
                    +   " AND S.A_SOTI_IF_CD <> ?"
                    +   " GROUP BY TV.A_TEIJI_KEISOKU_TERM_ID"
                    +   " ) MAXTV"
                    +   ", E_TEIJI_VAL TV2"
                    + " WHERE MAXTV.A_TEIJI_KEISOKU_VAL_ID = TV2.A_TEIJI_KEISOKU_VAL_ID"
                    + ")";

    /**
     * ロック用SQLです。
     */
    private static final String LOCK_SQL =
                    "SELECT "
                    // CWK2-0019PT3 修正開始
                    // + DBUtil.createSelHint("", "FixtimeMeasValCommTrblUpdDAO")
                    + DBUtil.createSelHint("INDEX(E_TEIJI_VAL E_TEIJI_VAL_P)", "FixtimeMeasValCommTrblUpdDAO")
                    // CWK2-0019PT3 修正終了
                    +   " A_TEIJI_KEISOKU_VAL_ID"
                    + " FROM"
                    +   " E_TEIJI_VAL"
                    + WHERE
                    + " FOR UPDATE NOWAIT";

    /**
     * SQLです。
     */
    private static final String SQL =
                    "UPDATE "
                    // CWK2-0019PT3 修正開始
                    // + DBUtil.createUpdHint("", "FixtimeMeasValCommTrblUpdDAO")
                    + DBUtil.createUpdHint("INDEX(E_TEIJI_VAL E_TEIJI_VAL_P)", "FixtimeMeasValCommTrblUpdDAO")
                    // CWK2-0019PT3 修正終了
                    +   " E_TEIJI_VAL"
                    + " SET"
                    +   " A_KEISOKU_ERR_CD = ?"
                    +   ", A_REC_TIMESTAMP = SYSDATE"
                    +   ", A_REC_UPDATE_ID = ?"
                    + WHERE;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasValCommTrblUpdDAO(String userId) {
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
     * <p>[概 要] 定時計測値テーブル更新SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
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

        FixtimeMeasValUpdBO updBO = (FixtimeMeasValUpdBO)bo;

        int index = 1;
        ps.setInt(index++, updBO.getKeisokuErrCd());
        ps.setString(index++, updBO.getRecUpdateId());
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
    private void setConditionParameter(PreparedStatement ps, IBusinessObject bo, int index) throws SQLException {

        FixtimeMeasValUpdBO condBO = (FixtimeMeasValUpdBO)bo;

        ps.setLong(index++, condBO.getTeijiScheId());
        ps.setInt(index++, condBO.getWhereKeisokuErrCd());
        ps.setInt(index++, condBO.getGenyouFlg());
        ps.setInt(index++, condBO.getSotiIfCd());
    }
}

/*
 * $Log: FixtimeMeasValCommTrblUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
