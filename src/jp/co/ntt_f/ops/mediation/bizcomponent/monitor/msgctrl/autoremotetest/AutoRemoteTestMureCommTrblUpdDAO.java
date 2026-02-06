package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.autoremotetest;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 自動遠隔試験スケジュール異常更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/02/02 CWK2-0031 SI3 対応。
 *            2006/02/07 CWK2-0047 SI3 対応。
 *            2006/06/29 CWK2-0260 PT2 対応。
 *            2006/07/13 CWK2-0045 PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/6/29 野崎 啓史 CWK2-0260 PT2 故障対応
 * @author 2006/7/13 野崎 啓史 CWK2-0045 PT3 故障対応
 */
public class AutoRemoteTestMureCommTrblUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestMureCommTrblUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "自動遠隔試験スケジュール異常更新";

    /**
     * ヒント句です。
     */
    // CWK2-0045PT3 修正開始
    // private static final String HINT = DBUtil.createUpdHint("",
    //                 "AutoRemoteTestMureCommTrblUpdDAO");
    private static final String HINT = DBUtil.createUpdHint("INDEX(A E_AUTO_REMSIKEN_P)",
                    "AutoRemoteTestMureCommTrblUpdDAO");
    // CWK2-0045PT3 修正終了

    /**
     * SELECTのヒント句です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint
        ("USE_NL(A) INDEX(A E_AUTO_REMSIKEN_P)", "AutoRemoteTestMureCommTrblUpdDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AutoRemoteTestMureCommTrblUpdDAO.class);

    /**
     * ロック用SELECT文のリストです。
     */
    private static final String LOCK_SELECT_LIST =
                    "SELECT "
                    + HINT_LOCK
                    + " A.A_AUTO_REM_ID"
                    + " FROM"
                    + " E_AUTO_REMSIKEN A";

    /**
     * UPDATE文のSET句です。
     */
    private static final String UPDATE_SET =
                    "UPDATE "
                    + HINT
                    + " E_AUTO_REMSIKEN A"
                    + " SET"
                    + " A.A_END_MDT = SYSDATE"
                    + ", A.A_SKNJIS_CD ="
                    + " (CASE A.A_SKNJIS_CD"
                    + " WHEN ? THEN ?"
                    + " WHEN ? THEN ?"
                    + " WHEN ? THEN ?"
                    + " ELSE A.A_SKNJIS_CD"
                    + " END)"
                    + ", A.A_ERROR_CD = ?"
                    + ", A.A_REC_TIMESTAMP = SYSDATE"
                    + ", A.A_REC_UPDATE_ID = ?";

    /**
     * WHERE句(センタ接続装置IDによる条件)です。
     */
    private static final String WHERE_CENTER_DIV_ID =
                    " WHERE"
                    + " A.A_AUTO_REM_ID IN"
                    + " ("
                    // CWK2-0045PT3 修正開始
                    // + " SELECT /*+ INDEX_SS(D E_AUTO_REMSIKEN_N1)"
                    // + " INDEX(C E_REQUEST_N2) INDEX(B E_XFER_N1) USE_NL(B C D) */"
                    + " SELECT"
                    + " /*+ INDEX(D E_AUTO_REMSIKEN_P) INDEX(C E_REQUEST_N2) USE_NL(D) */"
                    // CWK2-0045PT3 修正終了
                    + " D.A_AUTO_REM_ID"
                    + " FROM E_XFER B"
                    + ", E_REQUEST C"
                    + ", E_AUTO_REMSIKEN D"
                    + " WHERE"
                    + " B.A_CENTER_DIV_ID = ?"
                    + " AND"
                    + " B.A_GENYOU_FLG = ?"
                    + " AND"
                    + " C.A_XFER_ID = B.A_XFER_ID"
                    + " AND"
                    + " C.A_YOUKYU_SBT = ?"
                    + " AND"
                    + " D.A_AUTO_REM_ID = C.A_AUTO_REM_ID"
                    + " AND"
                    + " D.A_SKNJIS_CD NOT IN (?, ?)"
                    // CWK2-0260PT2 削除開始
                    // + " AND"
                    // + " D.A_KIDO_MDT >= SYSDATE - 1/24"
                    // CWK2-0260PT2 削除終了
                    + " )";

    /**
     * WHERE句(情報転送装置IDによる条件)です。
     */
    private static final String WHERE_XFER_ID =
                    " WHERE"
                    + " A.A_AUTO_REM_ID IN"
                    + " ("
                    // CWK2-0045PT3 修正開始
                    // + " SELECT /*+ INDEX_SS(D E_AUTO_REMSIKEN_N1) INDEX(C E_REQUEST_N2) USE_NL(C D) */"
                    + " SELECT /*+ INDEX(D E_AUTO_REMSIKEN_P) INDEX(C E_REQUEST_N2) USE_NL(D) */"
                    // CWK2-0045PT3 修正終了
                    + " D.A_AUTO_REM_ID"
                    + " FROM E_REQUEST C"
                    + ", E_AUTO_REMSIKEN D"
                    + " WHERE"
                    + " C.A_XFER_ID = ?"
                    + " AND"
                    + " C.A_YOUKYU_SBT = ?"
                    + " AND"
                    + " D.A_AUTO_REM_ID = C.A_AUTO_REM_ID"
                    + " AND"
                    + " D.A_SKNJIS_CD NOT IN (?, ?)"
                    // CWK2-0260PT2 削除開始
                    // + " AND"
                    // + " D.A_KIDO_MDT >= SYSDATE - 1/24"
                    // CWK2-0260PT2 削除終了
                    + " )";

    /**
     * WHERE句(情報転送装置ユニットIDによる条件)です。
     */
    private static final String WHERE_XFERUNIT_ID =
                    " WHERE"
                    + " A.A_AUTO_REM_ID IN"
                    + " ("
                    // CWK2-0045PT3 修正開始
                    // + " SELECT /*+ INDEX_SS(D E_AUTO_REMSIKEN_N1) INDEX(C E_REQUEST_N2)"
                    // + " INDEX(B E_SOTI_N11) USE_NL(B C D) */"
                    + " SELECT /*+ INDEX(D E_AUTO_REMSIKEN_P) INDEX(C E_REQUEST_N2) USE_NL(D) */"
                    // CWK2-0045PT3 修正終了
                    + " D.A_AUTO_REM_ID"
                    + " FROM E_SOTI B"
                    + ", E_REQUEST C"
                    + ", E_AUTO_REMSIKEN D"
                    + " WHERE"
                    + " B.A_XFERUNIT_ID = ?"
                    + " AND"
                    + " B.A_GENYOU_FLG = ?"
                    + " AND"
                    + " C.A_SOTI_ID = B.A_SOTI_ID"
                    + " AND"
                    + " C.A_YOUKYU_SBT = ?"
                    + " AND"
                    + " D.A_AUTO_REM_ID = C.A_AUTO_REM_ID"
                    + " AND"
                    + " D.A_SKNJIS_CD NOT IN (?, ?)"
                    // CWK2-0260PT2 削除開始
                    // + " AND"
                    // + " D.A_KIDO_MDT >= SYSDATE - 1/24"
                    // CWK2-0260PT2 削除終了
                    + " )";

    /**
     * WHERE句(監視装置IDによる条件)です。
     */
    private static final String WHERE_SOTI_ID =
                    " WHERE"
                    + " A.A_AUTO_REM_ID IN"
                    + " ("
                    // CWK2-0045PT3 修正開始
                    // + " SELECT /*+ INDEX_SS(D E_AUTO_REMSIKEN_N1) INDEX(C E_REQUEST_N2) USE_NL(C D) */"
                    + " SELECT /*+ INDEX(D E_AUTO_REMSIKEN_P) INDEX(C E_REQUEST_N2) USE_NL(D) */"
                    // CWK2-0045PT3 修正終了
                    + " D.A_AUTO_REM_ID"
                    + " FROM E_REQUEST C"
                    + ", E_AUTO_REMSIKEN D"
                    + " WHERE"
                    + " C.A_SOTI_ID = ?"
                    + " AND"
                    + " C.A_YOUKYU_SBT = ?"
                    + " AND"
                    + " D.A_AUTO_REM_ID = C.A_AUTO_REM_ID"
                    + " AND"
                    + " D.A_SKNJIS_CD NOT IN (?, ?)"
                    // CWK2-0260PT2 削除開始
                    // + " AND"
                    // + " D.A_KIDO_MDT >= SYSDATE - 1/24"
                    // CWK2-0260PT2 削除終了
                    + " )";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public AutoRemoteTestMureCommTrblUpdDAO(String userId) {

        super(FUNCTION_NAME, userId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        return UPDATE_SET + getWhere((AutoRemoteTestMureCommTrblUpdBO)bo);
    }

    /**
     * <p>[概 要] 実行するテーブルロック用のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createLockSql(IBusinessObject bo) {

        return LOCK_SELECT_LIST + getWhere((AutoRemoteTestMureCommTrblUpdBO)bo) + " FOR UPDATE NOWAIT";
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
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        AutoRemoteTestMureCommTrblUpdBO paramBO = (AutoRemoteTestMureCommTrblUpdBO) bo;

        int i = 1;
        ps.setInt(i++, SknJisCdConstants.REQ_ON);
        ps.setInt(i++, SknJisCdConstants.TEST_ERROR);
        ps.setInt(i++, SknJisCdConstants.TEST_ON);
        ps.setInt(i++, SknJisCdConstants.TEST_ERROR);
        ps.setInt(i++, SknJisCdConstants.CHECK_ON);
        ps.setInt(i++, SknJisCdConstants.END);
        ps.setString(i++, paramBO.getErrorCd());
        ps.setString(i++, paramBO.getRecUpdateId());

        setWhereParameter(ps, paramBO, i);

        return ps;
    }

    /**
     * <p>[概 要] レコードロック用SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setLockParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        AutoRemoteTestMureCommTrblUpdBO paramBO = (AutoRemoteTestMureCommTrblUpdBO) bo;

        setWhereParameter(ps, paramBO, 1);

        return ps;
    }

    /**
     * <p>[概 要] WHERE句のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param paramBO 自動遠隔試験管理ＭＵＲＥ通信異常更新条件
     * @param i パラメータのインデックス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void setWhereParameter(PreparedStatement ps, AutoRemoteTestMureCommTrblUpdBO paramBO, int i)
                                                                    throws SQLException {

        String where = getWhere(paramBO);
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
        }

        ps.setInt(i++, YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);
        ps.setInt(i++, SknJisCdConstants.END);
        ps.setInt(i++, SknJisCdConstants.TEST_ERROR);
    }

    /**
     * <p>[概 要] WHERE句を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO 自動遠隔試験管理ＭＵＲＥ通信異常更新条件
     * @return WHERE句
     */
    private String getWhere(AutoRemoteTestMureCommTrblUpdBO paramBO) {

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
 * $Log: AutoRemoteTestMureCommTrblUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
