package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.remotetest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 遠隔試験管理ID取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2005/12/26 CWK2-0389PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class RemoteTestManageIdGet2DAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestManageIdGet2DAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "RemoteTestManageIdGet2DAO");

    /**
     * 実行機能名（処理名）
     */
    private static final String FUNCTION_NAME = "遠隔試験管理ID取得";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RemoteTestManageIdGet2DAO.class);

    /**
     * SQL(センタ接続装置IDによる条件)です。
     */
    private static final String SQL_CENTER_DIV_ID =
                    "SELECT "
                    + DBUtil.createSelHint("USE_NL(X,R) INDEX(X E_XFER_N1) INDEX(R E_REQUEST_N2)",
                                           "RemoteTestManageIdGet2DAO")
                    + " A_ENSKN_ID"
                    + " FROM"
                    + " E_XFER X"
                    + ", E_REQUEST R"
                    + " WHERE"
                    + " X.A_CENTER_DIV_ID = ?"
                    + " AND"
                    + " X.A_GENYOU_FLG = ?"
                    + " AND"
                    + " R.A_XFER_ID = X.A_XFER_ID"
                    + " AND"
                    + " R.A_YOUKYU_SBT = ?";

    /**
     * SQL(情報転送装置IDによる条件)です。
     */
    private static final String SQL_XFER_ID =
                    "SELECT "
                    + HINT
                    + " A_ENSKN_ID"
                    + " FROM"
                    + " E_REQUEST R"
                    + " WHERE"
                    + " R.A_XFER_ID = ?"
                    + " AND"
                    + " R.A_YOUKYU_SBT = ?";

    /**
     * SQL(情報転送装置ユニットIDによる条件)です。
     */
    private static final String SQL_XFERUNIT_ID =
                    "SELECT "
                    + HINT
                    + " A_ENSKN_ID"
                    + " FROM"
                    + " E_SOTI S"
                    + ", E_REQUEST R"
                    + " WHERE"
                    + " S.A_XFERUNIT_ID = ?"
                    + " AND"
                    + " S.A_GENYOU_FLG = ?"
                    + " AND"
                    + " R.A_SOTI_ID = S.A_SOTI_ID"
                    + " AND"
                    + " R.A_YOUKYU_SBT = ?";

    /**
     * SQL(監視装置IDによる条件)です。
     */
    private static final String SQL_SOTI_ID =
                    "SELECT "
                    + HINT
                    + " A_ENSKN_ID"
                    + " FROM"
                    + " E_SOTI S"
                    + ", E_REQUEST R"
                    + " WHERE"
                    + " S.A_SOTI_ID = ?"
                    + " AND"
                    + " S.A_GENYOU_FLG = ?"
                    + " AND"
                    + " R.A_SOTI_ID = S.A_SOTI_ID"
                    + " AND"
                    + " R.A_YOUKYU_SBT = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RemoteTestManageIdGet2DAO(String userId) {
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

        RemoteTestManageIdGet2BO paramBO = (RemoteTestManageIdGet2BO)bo;

        String sql = null;
        if (paramBO.getCenterDivId() != null) {
            // センタ接続装置IDによる条件の場合
            sql = SQL_CENTER_DIV_ID;
        } else if (paramBO.getXferId() != null) {
            // 情報転送装置IDによる条件の場合
            sql = SQL_XFER_ID;
        } else if (paramBO.getXferunitId() != null) {
            // 情報転送装置ユニットIDによる条件の場合
            sql = SQL_XFERUNIT_ID;
        } else if (paramBO.getSotiId() != null) {
            // 監視装置IDによる条件の場合
            sql = SQL_SOTI_ID;
        }

        return sql;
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

        RemoteTestManageIdGet2BO paramBO = (RemoteTestManageIdGet2BO)bo;

        int i = 1;

        if (paramBO.getCenterDivId() != null) {
            // センタ接続装置IDによる条件の場合
            ps.setString(i++, paramBO.getCenterDivId());
            ps.setInt(i++, paramBO.getGenyouFlg());
        } else if (paramBO.getXferId() != null) {
            // 情報転送装置IDによる条件の場合
            ps.setString(i++, paramBO.getXferId());
        } else if (paramBO.getXferunitId() != null) {
            // 情報転送装置ユニットIDによる条件の場合
            ps.setString(i++, paramBO.getXferunitId());
            ps.setInt(i++, paramBO.getGenyouFlg());
        } else if (paramBO.getSotiId() != null) {
            // 監視装置IDによる条件の場合
            ps.setString(i++, paramBO.getSotiId());
            ps.setInt(i++, paramBO.getGenyouFlg());
        }

        ps.setInt(i++, paramBO.getYoukyuSbt());

        return ps;
    }


    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();

        while (rs.next()) {
            RemoteTestManageIdGet2BO record = new RemoteTestManageIdGet2BO();
            record.setEnsknId(rs.getLong("A_ENSKN_ID"));
            list.add(record);
        }

        return list;
    }
}

/*
 * $Log: RemoteTestManageIdGet2DAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */