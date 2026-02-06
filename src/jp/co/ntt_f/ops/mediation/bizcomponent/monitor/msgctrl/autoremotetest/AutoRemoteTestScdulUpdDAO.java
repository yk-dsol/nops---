package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.autoremotetest;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 自動遠隔試験スケジュール更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public class AutoRemoteTestScdulUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestScdulUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "自動遠隔試験スケジュール更新";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("",
                    "AutoRemotoTestScdulUpdDAO");

    /**
     * SELECTのヒント句です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("",
                    "AutoRemotoTestScdulUpdDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AutoRemoteTestScdulUpdDAO.class);

    /**
     * SQLのWHERE句です。
     */
    private static final String WHERE =
                    " WHERE"
                    + " A.A_AUTO_REM_ID ="
                    + " ("
                    + " SELECT"
                    + " D.A_AUTO_REM_ID"
                    + " FROM E_XFER B"
                    + ", E_SOTI C"
                    + ", E_AUTO_REMSIKEN D"
                    + " WHERE"
                    + " B.A_CENTER_DIV_ID = ?"
                    + " AND"
                    + " B.A_XFERUA_NO = ?"
                    + " AND"
                    + " B.A_GENYOU_FLG = ?"
                    + " AND"
                    + " C.A_XFER_ID = B.A_XFER_ID"
                    + " AND"
                    + " C.A_SERIAL_CH_NO = ?"
                    + " AND"
                    + " C.A_GENYOU_FLG = ?"
                    + " AND"
                    + " D.A_SOTI_ID = C.A_SOTI_ID"
                    + " AND"
                    + " D.A_SKNJIS_CD = ?"
                    + " )";

    /**
     * UPDATE文です。
     */
    private static final String SQL =
                    "UPDATE "
                    + HINT
                    + " E_AUTO_REMSIKEN A"
                    + " SET"
                    + " A.A_SKNJIS_CD = ?"
                    + ", A.A_SKN_KEKKA = ?"
                    + ", A.A_REC_TIMESTAMP = SYSDATE"
                    + ", A.A_REC_UPDATE_ID = ?"
                    + WHERE;

    /**
     * ロック用SELECT文です。
     */
    private static final String LOCK_SQL =
                    "SELECT "
                    + HINT_LOCK
                    + " A.A_AUTO_REM_ID"                 // 自動遠隔試験ID
                    + " FROM"
                    + " E_AUTO_REMSIKEN A"               // 自動遠隔試験
                    + WHERE
                    + " FOR UPDATE NOWAIT";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public AutoRemoteTestScdulUpdDAO(String userId) {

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

        return SQL;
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

        AutoRemoteTestScdulUpdBO paramBO = (AutoRemoteTestScdulUpdBO) bo;

        ps.setInt(1, paramBO.getSknjisCd());            // 試験状態CD
        ps.setString(2, paramBO.getSknKekka());         // 試験結果情報
        ps.setString(3, paramBO.getRecUpdateId());      // レコード更新者
        ps.setString(4, paramBO.getCenterDivId());      // センタ接続装置ＩＤ
        ps.setInt(5, paramBO.getXferuaNo());            // 情報転送装置ＵＡ
        ps.setInt(6, GenyouFlgConstants.FLAG_ON);       // 現用フラグ（現用）
        ps.setInt(7, paramBO.getSerialChNo());          // チャネル番号
        ps.setInt(8, GenyouFlgConstants.FLAG_ON);       // 現用フラグ（現用）
        ps.setInt(9, SknJisCdConstants.TEST_ON);        // 試験状態ＣＤ（試験中）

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

        AutoRemoteTestScdulUpdBO paramBO = (AutoRemoteTestScdulUpdBO) bo;

        ps.setString(1, paramBO.getCenterDivId());      // センタ接続装置ＩＤ
        ps.setInt(2, paramBO.getXferuaNo());            // 情報転送装置ＵＡ
        ps.setInt(3, GenyouFlgConstants.FLAG_ON);       // 現用フラグ（現用）
        ps.setInt(4, paramBO.getSerialChNo());          // チャネル番号
        ps.setInt(5, GenyouFlgConstants.FLAG_ON);       // 現用フラグ（現用）
        ps.setInt(6, SknJisCdConstants.TEST_ON);        // 試験状態ＣＤ（試験中）

        return ps;
    }
}

/*
 * $Log: AutoRemoteTestScdulUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
