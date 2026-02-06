package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitornodetrbl.monitornodetrbl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.DataSaStsConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成要求管理異常更新処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/05/17 CWK2-0258SI4 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西田 淳 2006/05/17 初版
 */
final class DataSakuseiErrorUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSakuseiErrorUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成要求管理異常更新処理";

    /**
     * ヒント句（LOCK）です。
     */
    private static final String LOCK_HINT =
        DBUtil.createSelHint("", "DataSakuseiErrorUpdateDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createUpdHint("", "DataSakuseiErrorUpdateDAO");

    /**
     * ロック用のSQL文です。
     */
    private static final String LOCK_SQL =
          "SELECT " + LOCK_HINT + " A.A_DATA_SAKUSEI_ID "
        + "  FROM E_DATA_SAKUSEI A "
        + " WHERE A.A_SERVERM_ID IN( "
        + "      SELECT B.A_SERVERM_ID "
        + "        FROM E_SERVER B "
        + "       WHERE B.A_IP_ADDRESS = ? "
        + "         AND B.A_SERVER_SBT = " + ServerSbtConstants.MONITORING
        + " ) "
        + "   AND A.A_DATA_SA_STS = " + DataSaStsConstants.DATA_UPD_DURING
        + "   FOR UPDATE NOWAIT "
        + "";

    /**
     * 更新用のSQL文です。
     */
    private static final String SQL =
          "UPDATE " + HINT + " E_DATA_SAKUSEI A SET "
        + "       A.A_DATA_SA_STS = " + DataSaStsConstants.TRBL_END + ", "
        + "       A.A_ERROR_NAIYO = ?, "
        + "       A.A_REC_TIMESTAMP = SYSDATE, "
        + "       A.A_REC_UPDATE_ID = '" + FunctionConstants.MONITOR_NODE_TRBL_ID + "' "
        + " WHERE A.A_SERVERM_ID IN( "
        + "        SELECT B.A_SERVERM_ID "
        + "          FROM E_SERVER B "
        + "         WHERE B.A_IP_ADDRESS = ? "
        + "           AND B.A_SERVER_SBT = " + ServerSbtConstants.MONITORING
        + " ) "
        + "   AND A.A_DATA_SA_STS = " + DataSaStsConstants.DATA_UPD_DURING
        + "";

    /**
     * エラー内容です。
     */
    private static final String ERROR_NAIYO
        = MessageHandlerUtil.getMessage("LA00031");


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DataSakuseiErrorUpdateDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public DataSakuseiErrorUpdateDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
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
        TrblNodeInfoBO param = (TrblNodeInfoBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);
        psWrap.setString(1, param.getIpAddress());
        return ps;
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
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
    protected PreparedStatement setParameter(
            PreparedStatement ps, IBusinessObject bo) throws SQLException {
        TrblNodeInfoBO param = (TrblNodeInfoBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);
        psWrap.setString(1, ERROR_NAIYO);
        psWrap.setString(2, param.getIpAddress());
        return ps;
    }

}

/*
 * $Log: DataSakuseiErrorUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
