package jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成要求管理テーブル更新処理です。</p>
 * <p>[詳 細] サーバ管理IDを更新します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/05/17 CWK2-0258SI4 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/17 西田 淳 初版
 */
final class DataSakuseiUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSakuseiUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成要求管理テーブル更新処理";

    /**
     * ヒント句（LOCK）です。
     */
    private static final String LOCK_HINT =
        DBUtil.createSelHint("", "DataSakuseiUpdateDAO");

    /**
     * ヒント句です。
     */
    private static final String UPDATE_HINT =
        DBUtil.createUpdHint("", "DataSakuseiUpdateDAO");

    /**
     * ロック用のSQLです。
     */
    private static final String LOCK_SQL =
        "SELECT " + LOCK_HINT + " A.A_DATA_SAKUSEI_ID "
      + "  FROM E_DATA_SAKUSEI A "
      + " WHERE A.A_DATA_SA_ID = ? "
      + "   FOR UPDATE NOWAIT "
      + "";

    /**
     * 更新用のSQLです。
     */
    private static final String UPDATE_SQL =
        "UPDATE " + UPDATE_HINT + " E_DATA_SAKUSEI A SET"
      + "       A.A_SERVERM_ID = ( "
      + "            SELECT B.A_SERVERM_ID "
      + "              FROM E_SERVER B "
      + "             WHERE B.A_IP_ADDRESS = ? "
      + "               AND B.A_SERVER_SBT = " + ServerSbtConstants.MONITORING
      + "       ), "
      + "       A.A_REC_TIMESTAMP = SYSDATE, "
      + "       A.A_REC_UPDATE_ID = '" + EquipConstants.REC_UPDATE_ID + "' "
      + " WHERE A.A_DATA_SA_ID = ? "
      + "";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public DataSakuseiUpdateDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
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
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {
        MonitoringServerIpBO param = (MonitoringServerIpBO)bo;
        ps.setLong(1, param.getDataSaId());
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
        return UPDATE_SQL;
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
        MonitoringServerIpBO param = (MonitoringServerIpBO)bo;
        ps.setString(1, param.getConnectIpAddress());
        ps.setLong(2, param.getDataSaId());
        return ps;
    }

}

/*
 * $Log: DataSakuseiUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
