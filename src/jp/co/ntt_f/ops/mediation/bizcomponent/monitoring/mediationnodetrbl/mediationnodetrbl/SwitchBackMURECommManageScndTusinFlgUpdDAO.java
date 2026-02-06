package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.common.constants.TusinFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] センタ接続装置・通信サーバ管理[通信SV状態]更新処理クラスです。(セカンダリ接続用)</p>
 * <p>[詳 細] 切戻し時の通信SV状態を更新します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/20 CWK2-0187 PT2 対応により追加。
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 */
public class SwitchBackMURECommManageScndTusinFlgUpdDAO extends
        AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SwitchBackMURECommManageScndTusinFlgUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置・通信サーバ管理[通信SV状態]更新処理(セカンダリ)";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SwitchBackMURECommManageScndTusinFlgUpdDAO.class);

    /**
     * 更新用ヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("", "SwitchBackMURECommManageScndTusinFlgUpdDAO");

    /**
     * ロック用ヒント句です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("", "SwitchBackMURECommManageScndTusinFlgUpdDAO");

    /**
     * ロック用の SQL 文です。
     */
    private static final String LOCK_SQL =

        "select" + HINT_LOCK + " ect.A_CENTER_DIV_ID"
        + " from E_CENT_TUSIN ect"
        + " where ect.A_SCND_IP_ADDRESS = ?"     // from
        + " and ect.A_PRIM_IP_ADDRESS = ?"       // to
        + " FOR UPDATE";

    /**
     * 更新用の SQL 文です。
     */
    private static final String UPDATE_SQL =

          " UPDATE" + HINT_UPD
        + "    E_CENT_TUSIN"
        + " SET "
        + "     A_PRIM_TUSIN_FLG = DECODE(A_PATH_FLG," + PathFlgConstants.CONNECT + ","
        + "                        " + TusinFlgConstants.CONNECT_WAIT + "," + TusinFlgConstants.MONITOR_WAIT + "),"
        + "     A_SCND_TUSIN_FLG = DECODE(A_PATH_FLG," + PathFlgConstants.CONNECT + ","
        + "                        " + TusinFlgConstants.DISCNCT_WAIT + "," + TusinFlgConstants.MONITOR_WAIT + "),"
        + "     A_REC_TIMESTAMP = SYSDATE,"
        + "     A_REC_UPDATE_ID = ?"
        + " WHERE "
        + "     A_SCND_IP_ADDRESS = ?"
        + "   AND "
        + "     A_PRIM_IP_ADDRESS = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SwitchBackMURECommManageScndTusinFlgUpdDAO(String newUserId) {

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

        MediationServerSwitchBO lockBO = (MediationServerSwitchBO)bo;
        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        psW.setString(1, lockBO.getFromIpAddress());  // 通信サーバのIPアドレス
        psW.setString(2, lockBO.getToIpAddress());    // 復旧通信サーバのIPアドレス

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

        MediationServerSwitchBO updateBO = (MediationServerSwitchBO)bo;
        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        psW.setString(1, FunctionConstants.TRBL_SUPPORT_ID);     // レコード更新者
        psW.setString(2, updateBO.getFromIpAddress());  // 通信サーバのIPアドレス
        psW.setString(3, updateBO.getToIpAddress());    // 復旧通信サーバのIPアドレス

        return ps;
    }

}

/*
 * $Log: SwitchBackMURECommManageScndTusinFlgUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
