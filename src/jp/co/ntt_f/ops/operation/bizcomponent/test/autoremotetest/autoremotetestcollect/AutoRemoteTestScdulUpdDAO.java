package jp.co.ntt_f.ops.operation.bizcomponent.test.autoremotetest.autoremotetestcollect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 自動遠隔試験スケジュール更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/28 CWK2-0409PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
final class AutoRemoteTestScdulUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestScdulUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * SELECT のヒント句です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint
        ("INDEX(A E_AUTO_REMSIKEN_N1)", "AutoRemoteTestScdulUpdDAO");

    /**
     * UPDATE のヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("",
    "AutoRemoteTestScdulUpdDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AutoRemoteTestScdulUpdDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "自動遠隔試験スケジュール更新";

    /**
     * WHERE 句です。
     */
    private static final String WHERE =
                     " WHERE"
                     + " EXISTS"
                     + " (SELECT /*+ INDEX(S E_SOTI_N10) */"
                     + " 'X'"
                     + " FROM"
                     + " E_SOTI S"                  // 監視装置
                     + " WHERE"
                     + " S.A_XFER_ID = ?"           // 情報転送装置 ID が合致
                     + " AND"
                     + " S.A_SERIAL_CH_NO = ?"      // シリアルチャネル番号が合致
                     + " AND"
                     + " S.A_GENYOU_FLG = ?"        // 現用フラグ 「現用」
                     + " AND"
                     + " A.A_SOTI_ID = S.A_SOTI_ID)"
                     + " AND"
                     + " A.A_SKNJIS_CD = ?"         // 試験状態 CD
                     + " AND"
                     + " A.A_KIDO_MDT >= SYSDATE - 1/24";    // 起動日時

     /**
     * テーブルロック用の SQL です。
     */
    private static final String LOCK_SQL = "SELECT "
                    + HINT_LOCK
                    + " A_AUTO_REM_ID"
                    + " FROM"
                    + " E_AUTO_REMSIKEN A"            // 自動遠隔試験スケジュール
                    + WHERE
                    + " FOR UPDATE NOWAIT";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public AutoRemoteTestScdulUpdDAO(String userId) {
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

        AutoRemoteTestScdulUpdBO paramBO = (AutoRemoteTestScdulUpdBO) bo;

        StringBuffer sql = new StringBuffer();
        sql.append("UPDATE ");
        sql.append(HINT);
        sql.append(" E_AUTO_REMSIKEN A");            // 自動遠隔試験スケジュール
        sql.append(" SET");
        if (!paramBO.getErrorCd().equals(ErrorCdConstants.NORMAL)) {
            sql.append(" A.A_END_MDT = SYSDATE");        // 終了日時
            sql.append(",");
        }
        sql.append(" A.A_SKNJIS_CD = ?");        // 試験状態 CD
        sql.append(", A.A_ERROR_CD = ?");        // エラー CD
        sql.append(", A.A_REC_UPDATE_ID = ?");   // レコード更新者を設定
        sql.append(", A.A_REC_TIMESTAMP = SYSDATE"); // レコード更新日時を設定
        sql.append(WHERE);

        return sql.toString();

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

        AutoRemoteTestScdulUpdBO paramBO = (AutoRemoteTestScdulUpdBO) bo;

        int paramNum = 1;
        ps.setInt(paramNum++, paramBO.getUpdAftrSknjisCd());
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

        AutoRemoteTestScdulUpdBO paramBO = (AutoRemoteTestScdulUpdBO) bo;

        ps.setString(paramNum++, paramBO.getXferId());
        ps.setInt(paramNum++, paramBO.getSerialChNo());
        ps.setInt(paramNum++, paramBO.getGenyouFlg());
        ps.setInt(paramNum++, paramBO.getUpdPrevSknjisCd());

    }
}

/*
 * $Log: AutoRemoteTestScdulUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
