package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.autoremotetest;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 要求管理削除クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2006/02/02 CWK2-0033 SI3 対応。
 *            2006/02/07 CWK2-0048 SI3 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class RequestManageDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RequestManageDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "要求管理削除";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RequestManageDeleteDAO";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
       = MessageHandlerUtil.getMessageHandlingHelper(RequestManageDeleteDAO.class);

    /**
     * SQL(センタ接続装置IDによる条件)です。
     */
    private static final String SQL_CENTER_DIV_ID =
                    "DELETE "
                    + DBUtil.createDelHint("INDEX(R E_REQUEST_N2)", PG_NAME)
                    + " FROM"
                    + " E_REQUEST R"
                    + " WHERE"
                    + " EXISTS"
                    + " (SELECT /*+ USE_NL(R X) INDEX(R E_REQUEST_N2) INDEX(X E_XFER_N1) */ 1"
                    + " FROM"
                    + " E_XFER X"
                    + " WHERE"
                    + " X.A_CENTER_DIV_ID = ?"
                    + " AND"
                    + " X.A_GENYOU_FLG = ?"
                    + " AND"
                    + " R.A_XFER_ID = X.A_XFER_ID"
                    + " AND"
                    + " R.A_YOUKYU_SBT = ?)";

    /**
     * SQL(情報転送装置IDによる条件)です。
     */
    private static final String SQL_XFER_ID =
                    "DELETE "
                    + DBUtil.createDelHint("INDEX(E_REQUEST E_REQUEST_N2)", PG_NAME)
                    + " FROM"
                    + " E_REQUEST"
                    + " WHERE"
                    + " A_XFER_ID = ?"
                    + " AND"
                    + " A_YOUKYU_SBT = ?";

    /**
     * SQL(情報転送装置ユニットIDによる条件)です。
     */
    private static final String SQL_XFERUNIT_ID =
                    "DELETE "
                    + DBUtil.createDelHint("INDEX(R E_REQUEST_N2)", PG_NAME)
                    + " FROM"
                    + " E_REQUEST R"
                    + " WHERE"
                    + " EXISTS"
                    + " (SELECT /*+ USE_NL(R S) INDEX(R E_REQUEST_N2) INDEX(S E_SOTI_N13) */ 1"
                    + " FROM"
                    + " E_SOTI S"
                    + " WHERE"
                    + " S.A_XFERUNIT_ID = ?"
                    + " AND"
                    + " S.A_GENYOU_FLG = ?"
                    + " AND"
                    + " R.A_SOTI_ID = S.A_SOTI_ID"
                    + " AND"
                    + " R.A_YOUKYU_SBT = ?)";

    /**
     * SQL(監視装置IDによる条件)です。
     */
    private static final String SQL_SOTI_ID =
                    "DELETE "
                    + DBUtil.createDelHint("INDEX(E_REQUEST E_REQUEST_N6)", PG_NAME)
                    + " FROM"
                    + " E_REQUEST"
                    + " WHERE"
                    + " A_SOTI_ID = ?"
                    + " AND"
                    + " A_YOUKYU_SBT = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RequestManageDeleteDAO(String userId) {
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
        return getSql((RequestManageDeleteBO)bo);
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        RequestManageDeleteBO condBO = (RequestManageDeleteBO)bo;

        int i = 1;
        String sql = getSql(condBO);
        if (sql.equals(SQL_CENTER_DIV_ID)) {
            // センタ接続装置IDによる条件の場合
            ps.setString(i++, condBO.getCenterDivId());
            ps.setInt(i++, condBO.getGenyouFlg());

        } else if (sql.equals(SQL_XFER_ID)) {
            // 情報転送装置IDによる条件の場合
            ps.setString(i++, condBO.getXferId());

        } else if (sql.equals(SQL_XFERUNIT_ID)) {
            // 情報転送装置ユニットIDによる条件の場合
            ps.setString(i++, condBO.getXferunitId());
            ps.setInt(i++, condBO.getGenyouFlg());

        } else if (sql.equals(SQL_SOTI_ID)) {
            // 監視装置IDによる条件の場合
            ps.setString(i++, condBO.getSotiId());
        }

        ps.setInt(i++, condBO.getYoukyuSbt());

        return ps;
    }

    /**
     * <p>[概 要] SQLを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param condBO 要求管理削除条件
     * @return SQL
     */
    private String getSql(RequestManageDeleteBO condBO) {

        if (condBO.getCenterDivId() != null) {
            // センタ接続装置IDによる条件の場合
            return SQL_CENTER_DIV_ID;
        }
        if (condBO.getXferId() != null) {
            // 情報転送装置IDによる条件の場合
            return SQL_XFER_ID;
        }
        if (condBO.getXferunitId() != null) {
            // 情報転送装置ユニットIDによる条件の場合
            return SQL_XFERUNIT_ID;
        }
        if (condBO.getSotiId() != null) {
            // 監視装置IDによる条件の場合
            return SQL_SOTI_ID;
        }

        return null;
    }

}

/*
 * $Log: RequestManageDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
