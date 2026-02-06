package jp.co.ntt_f.ops.operation.bizcomponent.test.test.remotetestcollect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 遠隔試験管理更新クラスです。</p>
 * <p>[詳 細] 遠隔試験管理テーブルを更新するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/28 CWK2-0248 PT2 対応</p>
 * <p>[履 歴] 2007/03/27 故障管理ID:0000209 対応</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/06/28 野崎 啓史 CWK2-0248 PT2 故障対応
 * @author 2007/03/27 野崎 啓史 故障管理ID:0000209 対応
 */
final class RemoteTestManageUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestManageUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RemoteTestManageUpdDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "遠隔試験管理更新";

    /**
     * WHERE句です。
     */
    private static final String WHERE =
                    " WHERE"
                    +   " A_ENSKN_ID = ?"
                    +   " AND"
                    +   " A_SKNJIS_CD IN (?, ?)";
                    //故障管理ID:0000209 削除開始
                    //+   " AND"
                    //+   " A_SHINDAN_G IS NULL";
                    //故障管理ID:0000209 削除終了

    /**
     * ロック用SQLです。
     */
    private static final String LOCK_SQL =
                    "SELECT "
                    + DBUtil.createSelHint("", "RemoteTestManageUpdDAO")
                    +   " A_ENSKN_ID"
                    + " FROM"
                    +   " E_REMSIKEN"
                    + WHERE
                    // CWK2-0248PT2 修正開始
                    // + " FOR UPDATE NOWAIT";
                    + " FOR UPDATE";
                    // CWK2-0248PT2 修正終了

    /**
     * 更新用SQLです。
     */
    private static final String UPD_SQL =
                    "UPDATE "
                    + DBUtil.createUpdHint("", "RemoteTestManageUpdDAO")
                    +   " E_REMSIKEN"
                    + " SET"
                    +   " A_SKNJIS_CD = DECODE(A_SKNJIS_CD, ?, ?"
                    +                                    ", ?, ?)"
                    //故障管理ID:0000209 修正開始
                    //+   ", A_SHINDAN_G = ?"
                    //+   ", A_SINDANUM_FLG = ?"
                    +   ", A_SHINDAN_G = CASE WHEN A_SHINDAN_G IS NULL THEN ?"
                    +                  " ELSE A_SHINDAN_G END"
                    +   ", A_SINDANUM_FLG = CASE WHEN A_SHINDAN_G IS NULL THEN ?"
                    +                     " ELSE A_SINDANUM_FLG END"
                    //故障管理ID:0000209 修正終了
                    +   ", A_REC_TIMESTAMP = SYSDATE"
                    +   ", A_REC_UPDATE_ID = ?"
                    + WHERE;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RemoteTestManageUpdDAO(String userId) {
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

        // 遠隔試験監視更新情報取得
        RemoteTestManageUpdBO updBO = (RemoteTestManageUpdBO)bo;

        int index = 1;
        // パラメータを設定
        ps.setInt(index++, updBO.getWhereSknjisCd1());
        ps.setInt(index++, updBO.getUpdSknjisCd1());
        ps.setInt(index++, updBO.getWhereSknjisCd2());
        ps.setInt(index++, updBO.getUpdSknjisCd2());
        ps.setString(index++, updBO.getShindanG());
        ps.setInt(index++, updBO.getSindanumFlg());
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
    private void setConditionParameter(PreparedStatement ps, IBusinessObject bo,
                                               int index) throws SQLException {

        // 遠隔試験監視更新情報取得
        RemoteTestManageUpdBO condBO = (RemoteTestManageUpdBO)bo;

        ps.setLong(index++, condBO.getEnsknId());
        ps.setInt(index++, condBO.getWhereSknjisCd1());
        ps.setInt(index++, condBO.getWhereSknjisCd2());

    }

}

/*
 * $Log: RemoteTestManageUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
