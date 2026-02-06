package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.remotetest;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0248PT2 削除開始
// import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
// CWK2-0248PT2 削除終了
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 遠隔試験管理通信異常更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/02/03 CWK2-0038 SI3 対応。
 *            2006/6/26 CWK2-0248 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 * @author 2006/6/26 野崎 啓史 CWK2-0248 PT2 故障対応
 */
public class RemoteTestManageCommTrblDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestManageCommTrblDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * SELECTのヒント句です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint
        ("USE_NL(E_REMSIKEN) INDEX(E_REMSIKEN E_REMSIKEN_P)", "RemoteTestManageCommTrblDAO");

    /**
     * UPDATEのヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("",
                    "RemoteTestManageCommTrblDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RemoteTestManageCommTrblDAO.class);

    /**
     * 実行機能名（処理名）
     */
    private static final String FUNCTION_NAME = "遠隔試験管理通信異常処理";

    /**
     * ロック用SELECT文のリストです。
     */
    private static final String LOCK_SELECT_LIST =
                    "SELECT "
                    + HINT_LOCK
                    + " A_ENSKN_ID"
                    + " FROM"
                    + " E_REMSIKEN";

    /**
     * UPDATE文のSET句です。
     */
    private static final String UPDATE_SET =
                    "UPDATE "
                    + HINT
                    + " E_REMSIKEN"
                    + " SET"
                    // CWK2-0248PT2 修正開始
                    // + " A_SKNJIS_CD = ?"
                    + " A_SKNJIS_CD = "
                    + " (CASE A_SKNJIS_CD"
                    + " WHEN ? THEN ?"
                    + " WHEN ? THEN ?"
                    + " ELSE ?"
                    + " END)"
                    // CWK2-0248PT2 修正終了
                    + ", A_ERROR_CD = ?"
                    + ", A_REC_TIMESTAMP = SYSDATE"
                    + ", A_REC_UPDATE_ID = ?";

    /**
     * WHERE句(センタ接続装置IDによる条件)です。
     */
    private static final String WHERE_CENTER_DIV_ID =
                    " WHERE"
                    // CWK2-0248PT2 修正開始
                    // + " A_ERROR_CD = ?"
                    + " A_SKNJIS_CD NOT IN (?, ?, ?)"
                    // CWK2-0248PT2 修正終了
                    + " AND"
                    + " A_ENSKN_ID IN "
                    + " ("
                    + " SELECT /*+ USE_NL(R X) INDEX(R E_REQUEST_N2) INDEX(X E_XFER_N1) */"
                    + " R.A_ENSKN_ID"
                    + " FROM"
                    + " E_REQUEST R"
                    + ", E_XFER X"
                    + " WHERE"
                    + " R.A_XFER_ID = X.A_XFER_ID"
                    + " AND"
                    + " R.A_YOUKYU_SBT = ?"
                    + " AND"
                    + " X.A_CENTER_DIV_ID = ?"
                    + " AND"
                    + " X.A_GENYOU_FLG = ?"
                    + " )";

    /**
     * WHERE句(情報転送装置IDによる条件)です。
     */
    private static final String WHERE_XFER_ID =
                    " WHERE"
                    // CWK2-0248PT2 修正開始
                    // + " A_ERROR_CD = ?"
                    + " A_SKNJIS_CD NOT IN (?, ?, ?)"
                    // CWK2-0248PT2 修正終了
                    + " AND"
                    + " A_ENSKN_ID IN "
                    + " ("
                    + " SELECT /*+ USE_NL(R) INDEX(R E_REQUEST_N2) */"
                    + " R.A_ENSKN_ID"
                    + " FROM"
                    + " E_REQUEST R"
                    + " WHERE"
                    + " R.A_YOUKYU_SBT = ?"
                    + " AND"
                    + " R.A_XFER_ID = ?"
                    + " )";

    /**
     * WHERE句(情報転送装置ユニットIDによる条件)です。
     */
    private static final String WHERE_XFERUNIT_ID =
                    " WHERE"
                    // CWK2-0248PT2 修正開始
                    // + " A_ERROR_CD = ?"
                    + " A_SKNJIS_CD NOT IN (?, ?, ?)"
                    // CWK2-0248PT2 修正終了
                    + " AND"
                    + " A_ENSKN_ID IN "
                    + " ("
                    + " SELECT /*+ USE_NL(R S) INDEX(R E_REQUEST_N2) INDEX(S E_SOTI_N11) */"
                    + " R.A_ENSKN_ID"
                    + " FROM"
                    + " E_REQUEST R"
                    + ", E_SOTI S"
                    + " WHERE"
                    + " R.A_SOTI_ID = S.A_SOTI_ID"
                    + " AND"
                    + " R.A_YOUKYU_SBT = ?"
                    + " AND"
                    + " S.A_XFERUNIT_ID = ?"
                    + " AND"
                    + " S.A_GENYOU_FLG = ?"
                    + " )";

    /**
     * WHERE句(監視装置IDによる条件)です。
     */
    private static final String WHERE_SOTI_ID =
                    " WHERE"
                    // CWK2-0248PT2 修正開始
                    // + " A_ERROR_CD = ?"
                    + " A_SKNJIS_CD NOT IN (?, ?, ?)"
                    // CWK2-0248PT2 修正終了
                    + " AND"
                    + " A_ENSKN_ID IN "
                    + " ("
                    + " SELECT /*+ USE_NL(R S) INDEX(R E_REQUEST_N2) INDEX(S E_SOTI_N1) */"
                    + " R.A_ENSKN_ID"
                    + " FROM"
                    + " E_REQUEST R"
                    + ", E_SOTI S"
                    + " WHERE"
                    + " R.A_SOTI_ID = S.A_SOTI_ID"
                    + " AND"
                    + " R.A_YOUKYU_SBT = ?"
                    + " AND"
                    + " S.A_SOTI_ID = ?"
                    + " AND"
                    + " S.A_GENYOU_FLG = ?"
                    + " )";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RemoteTestManageCommTrblDAO(String userId) {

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

        // CWK2-0248PT2 修正開始
        // return LOCK_SELECT_LIST + getWhere((RemoteTestManageCommTrblBO)bo) + " FOR UPDATE NOWAIT";
        return LOCK_SELECT_LIST + getWhere((RemoteTestManageCommTrblBO)bo) + " FOR UPDATE";
        // CWK2-0248PT2 修正終了
    }

    /**
     * <p>[概 要] テーブルロック用のSQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

        RemoteTestManageCommTrblBO paramBO = (RemoteTestManageCommTrblBO) bo;

        setWhereParameter(ps, paramBO, 1);

        return ps;

    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        return UPDATE_SET + getWhere((RemoteTestManageCommTrblBO)bo);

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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

        RemoteTestManageCommTrblBO paramBO = (RemoteTestManageCommTrblBO) bo;

        int i = 1;
        // CWK2-0248PT2 追加開始
        ps.setInt(i++, SknJisCdConstants.CHECK_ON);
        ps.setInt(i++, SknJisCdConstants.END);
        ps.setInt(i++, SknJisCdConstants.STOP_REQ_ON);
        ps.setInt(i++, SknJisCdConstants.STOP);
        // CWK2-0248PT2 追加終了
        ps.setInt(i++, SknJisCdConstants.TEST_ERROR);
        ps.setString(i++, paramBO.getErrorCd());
        ps.setString(i++, paramBO.getRecUpdateId());

        setWhereParameter(ps, paramBO, i);

        return ps;

    }

    /**
     * <p>[概 要] WHERE句のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param paramBO 遠隔試験管理異常更新条件
     * @param i パラメータのインデックス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void setWhereParameter(PreparedStatement ps, RemoteTestManageCommTrblBO paramBO, int i)
                                                                    throws SQLException {

        String where = getWhere(paramBO);

        // CWK2-0248PT2 修正開始
        // ps.setString(i++, ErrorCdConstants.NORMAL);
        ps.setInt(i++, SknJisCdConstants.END);
        ps.setInt(i++, SknJisCdConstants.STOP);
        ps.setInt(i++, SknJisCdConstants.TEST_ERROR);
        // CWK2-0248PT2 修正終了
        ps.setInt(i++, YoukyuSbtConstants.REMOTE_TEST);
        if (where.equals(WHERE_CENTER_DIV_ID)) {
            // センタ接続装置IDによる条件の場合
            ps.setString(i++, paramBO.getCenterDivId());
            ps.setInt(i++, GenyouFlgConstants.FLAG_ON);

        } else if (where.equals(WHERE_XFER_ID)) {
            // 情報転送装置IDによる条件の場合
            ps.setString(i++, paramBO.getXferId());

        } else if (where.equals(WHERE_XFERUNIT_ID)) {
            // 情報転送装置ユニットIDによる条件の場合
            ps.setString(i++, paramBO.getXferunitId());
            ps.setInt(i++, GenyouFlgConstants.FLAG_ON);

        } else if (where.equals(WHERE_SOTI_ID)) {
            // 監視装置IDによる条件の場合
            ps.setString(i++, paramBO.getSotiId());
            ps.setInt(i++, GenyouFlgConstants.FLAG_ON);
        }
    }

    /**
     * <p>[概 要] WHERE句を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO 遠隔試験管理異常更新条件
     * @return WHERE句
     */
    private String getWhere(RemoteTestManageCommTrblBO paramBO) {

        if (paramBO.getCenterDivId() != null) {
            // センタ接続装置IDによる条件の場合
            return WHERE_CENTER_DIV_ID;
        }
        if (paramBO.getXferId() != null) {
            // 情報転送装置IDによる条件の場合
            return WHERE_XFER_ID;
        }
        if (paramBO.getXferunitId() != null) {
            // 情報転送装置ユニットIDによる条件の場合
            return WHERE_XFERUNIT_ID;
        }
        if (paramBO.getSotiId() != null) {
            // 監視装置IDによる条件の場合
            return WHERE_SOTI_ID;
        }

        return null;
    }

}

/*
 * $Log: RemoteTestManageCommTrblDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
