package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] センタ接続装置・サーバ管理 パス状態更新処理クラスです。</p>
 * <p>[詳 細] 検索キーは IPアドレス：ipAddress です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class ServerStartPathFlgUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServerStartPathFlgUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置・サーバ管理 パス状態更新更新処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "ServerStartPathFlgUpdDAO");

    /**
     * 更新用の SQL 文です。
     */
    private static final String UPDATE_SQL =

        "UPDATE " + HINT
        + "       E_CENT_TUSIN SET A_PATH_FLG = " + PathFlgConstants.DISCONNECT + ","
        + "       A_REC_TIMESTAMP = sysdate,"
        + "       A_REC_UPDATE_ID = '" + FunctionConstants.TRBL_SUPPORT_ID + "'"
        + " WHERE A_IP_ADDRESS = ?"
        + "   AND A_PATH_FLG = " + PathFlgConstants.CONNECT;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public ServerStartPathFlgUpdDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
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

        ServerStartPathFlgUpdBO serverStartPathFlgUpdBO = (ServerStartPathFlgUpdBO)bo;

        ps.setString(1, serverStartPathFlgUpdBO.getMediationIpAddress());

        return ps;
    }

}

/*
 * $Log: ServerStartPathFlgUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
