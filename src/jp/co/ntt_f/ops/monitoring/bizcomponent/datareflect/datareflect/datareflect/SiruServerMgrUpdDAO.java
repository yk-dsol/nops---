package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易 RE ・通信サーバ管理更新処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/26 広瀬 直之 初版
 */
final class SiruServerMgrUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SiruServerMgrUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易 RE ・通信サーバ管理更新";

    /**
     * ロック用ヒント句です。
     */
    private static final String SEL_HINT = DBUtil.createSelHint("", "SnmpServerMgrUpdDAO");

    /**
     * 更新用ヒント句です。
     */
    private static final String UPD_HINT = DBUtil.createUpdHint("", "SnmpServerMgrUpdDAO");

    /**
     * ロック用SQLです。
     */
    private static final String LOCK_SQL =
        "SELECT "
        + SEL_HINT + " "
        +     "A_KANNIRE_TUSIN_ID "
        + "FROM "
        +     "E_BLINE_MED "
        + "WHERE "
        +     "A_KANNIRE_ID IN "
        +         "( "
        +         "SELECT "
        +             "A_KANNIRE_ID "
        +         "FROM "
        +             "E_KANNIRE "
        +         "WHERE "
        +             "A_BILL_ID = ? "
        +             "AND "
        +             "A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +         ") "
        + "FOR UPDATE NOWAIT ";

    /**
     * SQL 文です。
     */
    private static final String UPD_SQL =
        "UPDATE "
        + UPD_HINT + " "
        +     "E_BLINE_MED "
        + "SET "
        +     "A_SERVERM_ID = ? "
        + "WHERE "
        +     "A_KANNIRE_ID IN "
        +         "( "
        +         "SELECT "
        +             "A_KANNIRE_ID "
        +         "FROM "
        +             "E_KANNIRE "
        +         "WHERE "
        +             "A_BILL_ID = ? "
        +             "AND "
        +             "A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +         ") ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SiruServerMgrUpdDAO(String newUserId) {
        super (FUNCTION_NAME, newUserId);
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
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return UPD_SQL;
    }

    /**
     * <p>[概 要] テーブルロック用のSQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {
        ServerMgrInfoGetBO paramBo = (ServerMgrInfoGetBO)bo;

        int index = 0;
        ps.setString(++index, paramBo.getDataSatblId());

        return ps;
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
        ServerMgrInfoGetBO paramBo = (ServerMgrInfoGetBO)bo;

        int index = 0;
        ps.setLong(++index, paramBo.getServermId());
        ps.setString(++index, paramBo.getDataSatblId());

        return ps;
    }
}

/*
 * $Log: SiruServerMgrUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
