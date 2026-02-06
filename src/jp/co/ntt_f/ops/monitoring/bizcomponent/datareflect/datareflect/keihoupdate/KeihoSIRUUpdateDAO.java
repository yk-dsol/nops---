package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.alarmreevaluation.DataReflectEventBO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 発生中警報Enの更新処理(SIRU)です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Weblogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中谷 崇浩
 */
public final class KeihoSIRUUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoSIRUUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中警報更新(SIRU)機能";

    /**
     * ヒント句です。
     */
    private static final String HINT_LOCK =
        DBUtil.createSelHint("", "KeihoSIRUUpdateDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createUpdHint("", "KeihoSIRUUpdateDAO");


    /**
     * WHERE句です。
     */
    private static final String WHERE_SQL =
          "WHERE "
        +     "KHO.A_SOTI_ID        = ? "
        + "AND KANNIRE.A_KANNIRE_ID = KHO.A_SOTI_ID "
        + "AND KANNIRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        + "AND FLR.A_FLOOR_CD       = KANNIRE.A_FLOOR_CD ";

    /**
     * LOCK用SQL文です。
     */
    private static final String LOCK_SQL =
        "SELECT "
        + HINT_LOCK + " "
        +     "KHO.A_KEIHO_ID "
        + "FROM "
        +     "E_KEIHO KHO, "
        +     "E_KANNIRE KANNIRE, "
        +     "E_STFOOR FLR "
        + WHERE_SQL + " "
        + "FOR UPDATE NOWAIT ";

    /**
     * 更新用SQL文です。
     */
    private static final String SQL =
        "UPDATE "
        + HINT + " "
        +     "E_KEIHO KHO "
        + "SET "
        + "A_REC_TIMESTAMP = SYSDATE, "
        + "A_REC_UPDATE_ID = '" + FunctionConstants.DATA_REFLECT_ID + "', "
        + "( "
        +     "A_FLOOR_CD, "
        +     "A_FLOOR_NM "
        + ") = ( "
        +     "SELECT "
        +         "KANNIRE.A_FLOOR_CD, "
        +         "FLR.A_FLOOR_NM "
        +     "FROM "
        +         "E_KANNIRE KANNIRE, "
        +         "E_STFOOR FLR "
        +     WHERE_SQL + " "
        + ") "
        + "WHERE "
        +     "EXISTS ( "
        +         "SELECT "
        +             "1 "
        +         "FROM "
        +             "E_KANNIRE KANNIRE, "
        +             "E_STFOOR FLR "
        +         WHERE_SQL
        +     ") ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public KeihoSIRUUpdateDAO(String userId) {
        super(FUNCTION_NAME, userId);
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
        DataReflectEventBO reqBo = (DataReflectEventBO)bo;

        int index = 0;
        ps.setString(++index, reqBo.getSotiId());

        return ps;
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {
        DataReflectEventBO reqBo = (DataReflectEventBO)bo;

        int index = 0;
        ps.setString(++index, reqBo.getSotiId());
        ps.setString(++index, reqBo.getSotiId());

        return ps;
    }
}

/*
 * $Log: KeihoSIRUUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
