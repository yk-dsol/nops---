package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] センタ接続装置・通信サーバ管理[パス接続状態]更新処理クラスです。</p>
 * <p>[詳 細] 切断時のパス接続状態を更新します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/30 CWK2-0187 PT2 対応。
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 * @author 2006/06/30 鈴木 加奈 CWK2-0187 PT2 故障対応
 */
public class MURECommManagePathFlgUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MURECommManagePathFlgUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置・通信サーバ管理[パス接続状態]更新処理";

    /**
     * 更新用ヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("", "MURECommManagePathFlgUpdDAO");

    /**
     * ロック用ヒント句です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("", "MURECommManagePathFlgUpdDAO");

    /**
     * ロック用の SQL 文です。
     */
    private static final String LOCK_SQL =

          " select " + HINT_LOCK
        + " A_CENTER_DIV_ID "
        + " from "
        + "    E_CENT_TUSIN"
        + " WHERE "
        + "     A_CENTER_DIV_ID = ?"
        // CWK2-0187 PT2 追加開始
        + " AND"
        + "     A_PATH_FLG = " + PathFlgConstants.CONNECT
        // CWK2-0187 PT2 追加終了
        + " FOR UPDATE";

    /**
     * 更新用の SQL 文です。
     */
    private static final String UPDATE_SQL =

          " UPDATE" + HINT_UPD
        + "    E_CENT_TUSIN"
        + " SET "
        + "     A_PATH_FLG = " + PathFlgConstants.DISCONNECT + ","
        + "     A_REC_TIMESTAMP = SYSDATE,"
        + "     A_REC_UPDATE_ID = ?"
        + " WHERE "
        // CWK2-0187 PT2 追加開始
//        + "     A_CENTER_DIV_ID = ?";
        + "     A_CENTER_DIV_ID = ?"
        + " AND"
        + "     A_PATH_FLG = " + PathFlgConstants.CONNECT;
        // CWK2-0187 PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MURECommManagePathFlgUpdDAO(String newUserId) {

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

        MURECommManageEntryBO lockBO = (MURECommManageEntryBO)bo;
        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        psW.setString(1, lockBO.getCenterDivId());  // センタ接続装置ＩＤ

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

        MURECommManageEntryBO updateBO = (MURECommManageEntryBO)bo;
        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        psW.setString(1, FunctionConstants.MURE_CONNECT_ID);     // レコード更新者
        psW.setString(2, updateBO.getCenterDivId());  // センタ接続装置ＩＤ

        return ps;
    }
}

/*
 * $Log: MURECommManagePathFlgUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
