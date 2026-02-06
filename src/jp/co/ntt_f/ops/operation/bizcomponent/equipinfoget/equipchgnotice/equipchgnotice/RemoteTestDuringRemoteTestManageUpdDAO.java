package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipchgnotice.equipchgnotice;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 遠隔試験中遠隔試験管理更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
final class RemoteTestDuringRemoteTestManageUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestDuringRemoteTestManageUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * SELECT のヒント句です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("",
    "RemoteTestDuringRemoteTestManageUpdDAO");

    /**
     * UPDATE のヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("",
    "RemoteTestDuringRemoteTestManageUpdDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RemoteTestDuringRemoteTestManageUpdDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "遠隔試験中遠隔試験管理更新";

    /**
     * WHERE 句です。
     */
    private static final String WHERE =
                     " WHERE"
                     // 遠隔試験管理 ID が一致
                     + " REM.A_ENSKN_ID IN "
                     + " ("
                         + " SELECT"
                         + " R.A_ENSKN_ID"
                         + " FROM"
                         + " E_SOTI S"                  // 監視装置
                         + ", E_REQUEST R"              // 要求管理
                         + " WHERE"
                         + " S.A_KSOUCHI_RID = ?"   // 監視装置履歴 ID が一致
                         + " AND"
                         // 要求管理と監視装置を結合
                         + " R.A_SOTI_ID = S.A_SOTI_ID"
                         + " AND"
                         + " R.A_YOUKYU_SBT = ?"    // 要求種別 CD 「遠隔試験」
                     + " )";

     /**
     * テーブルロック用の SQL です。
     */
    private static final String LOCK_SQL = "SELECT "
                    + HINT_LOCK
                    + " A_ENSKN_ID"
                    + " FROM"
                    + " E_REMSIKEN REM"            // 遠隔試験管理
                    + WHERE
                    + " FOR UPDATE NOWAIT";

    /**
     * SQL です。
     */
    private static final String SQL = "UPDATE "
                    + HINT
                    + " E_REMSIKEN REM"            // 遠隔試験管理
                    + " SET"
                    + " REM.A_SKNJIS_CD = ?"        // 試験状態 CD
                    + ", REM.A_ERROR_CD = ?"        // エラー CD
                    + ", REM.A_REC_UPDATE_ID = ?"   // レコード更新者を設定
                    + ", REM.A_REC_TIMESTAMP = SYSDATE" // レコード更新日時を設定
                    + WHERE;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public RemoteTestDuringRemoteTestManageUpdDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するテーブルロック用の SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行する SQL
     */
    protected String createLockSql(IBusinessObject bo) {
        return LOCK_SQL;
    }

    /**
     * <p>[概 要] テーブルロック用の SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        setConditionParameter(ps, bo, 1);

        return ps;
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        RemoteTestDuringRemoteTestManageUpdBO paramBO = (RemoteTestDuringRemoteTestManageUpdBO) bo;

        int paramNum = 1;
        ps.setInt(paramNum++, paramBO.getSknjisCd());
        ps.setString(paramNum++, paramBO.getErrorCd());
        ps.setString(paramNum++, paramBO.getRecUpdateId());
        setConditionParameter(ps, bo, paramNum);

        return ps;
    }

    /**
     * <p>[概 要] SQL の WHERE 句のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @param paramNum パラメータのインデックス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void setConditionParameter(PreparedStatement ps, IBusinessObject bo,
                                               int paramNum) throws SQLException {

        RemoteTestDuringRemoteTestManageUpdBO paramBO = (RemoteTestDuringRemoteTestManageUpdBO) bo;

        ps.setLong(paramNum++, paramBO.getKsouchiRid());
        ps.setInt(paramNum++, paramBO.getYoukyuSbt());

    }
}

/*
 * $Log: RemoteTestDuringRemoteTestManageUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
