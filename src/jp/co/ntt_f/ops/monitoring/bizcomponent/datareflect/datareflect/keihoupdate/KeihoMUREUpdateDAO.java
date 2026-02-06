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
 * <p>[概 要] 発生中警報Enの更新処理(MURE)です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Weblogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/07/13 CWK2-0059 PT2 対応</p>
 * <p>[履 歴] 2008/01/19 v3_2-35 変更
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中谷 崇浩
 * @author 2006/07/13 津崎 真一 CWK2-0059 PT2 故障対応
 * @author 2008/01/19 井堀 亮佑 v3_2-35 変更
 */
public final class KeihoMUREUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoMUREUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中警報更新(MURE)機能";

    // v3_2-35 変更開始
    /**
     * ヒント句です。
     */
    // private static final String HINT_LOCK =
    //     DBUtil.createSelHint("", "KeihoMUREUpdateDAO");
    private static final String HINT_LOCK =
        DBUtil.createSelHint("LEADING(KHO) "
                + "INDEX(KHO E_KEIHO_N2) INDEX(MURE E_CENTER_DIV_N1) INDEX(FLR E_STFOOR_P) "
                + "USE_NL(MURE FLR)", "KeihoMUREUpdateDAO");

    /**
     * ヒント句です。
     */
    // private static final String HINT =
    //     DBUtil.createUpdHint("", "KeihoMUREUpdateDAO");
    private static final String HINT =
        DBUtil.createUpdHint("INDEX(KHO E_KEIHO_N2)", "KeihoMUREUpdateDAO");

    /**
     * ヒント句です。
     */
   private static final String HINT_SEL =
       DBUtil.createSelHint("LEADING(MURE) INDEX(MURE E_CENTER_DIV_N1) INDEX(FLR E_STFOOR_P) USE_NL(FLR)",
               "KeihoMUREUpdateDAO");
    // v3_2-35 変更終了

    /**
     * WHERE句です。
     */
    private static final String WHERE_SQL =
          "WHERE "
        +     "KHO.A_SOTI_ID         = ? "
        + "AND MURE.A_CENTER_DIV_ID  = KHO.A_SOTI_ID "
        + "AND MURE.A_GENYOU_FLG     = " + GenyouFlgConstants.FLAG_ON + " "
        + "AND FLR.A_FLOOR_CD        = MURE.A_FLOOR_CD "
// CWK2-0059 PT2 修正開始
        //+ "AND TAIO.A_TAIOUBUNRUI_CD = MURE.A_TAIOUBUNRUI_CD";
        // v3_2-35 変更開始
        // + "AND TAIO.A_TAIOUBUNRUI_CD(+) = MURE.A_TAIOUBUNRUI_CD";
        + "";
        // v3_2-35 変更終了
// CWK2-0059 PT2 修正終了

    // v3_2-35 追加開始
    /**
     * UPDATE用のWHERE句です。
     */
    private static final String UPD_WHERE_SQL =
          "AND KHO.A_SOTI_ID         = ? ";
    // v3_2-35 追加終了

    /**
     * LOCK用SQL文です。
     */
    private static final String LOCK_SQL =
        "SELECT "
        + HINT_LOCK + " "
        +     "KHO.A_KEIHO_ID "
        + "FROM "
        +     "E_KEIHO KHO, "
        +     "E_CENTER_DIV MURE, "
        // v3_2-35 変更開始
        // +     "E_STFOOR FLR, "
        // +     "E_TAIO_BUNRUI TAIO "
        +     "E_STFOOR FLR "
        // v3_2-35 変更終了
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
        // v3_2-35 変更開始
        //+     "A_FLOOR_NM, "
        //+     "A_TAIOUBUNRUI_CD, "
        //+     "A_TAIOUBUNRUI_NM "
        +     "A_FLOOR_NM "
        // v3_2-35 変更終了
        + ") = ( "
        +     "SELECT "
        // v3_2-35 追加開始
        +       HINT_SEL + " "
        // v3_2-35 追加終了
        +         "MURE.A_FLOOR_CD, "
        // v3_2-35 変更開始
        // +         "FLR.A_FLOOR_NM, "
        // +         "MURE.A_TAIOUBUNRUI_CD, "
        // +         "TAIO.A_TAIOUBUNRUI_NM "
        +         "FLR.A_FLOOR_NM "
        // v3_2-35 変更終了
        +     "FROM "
        +         "E_CENTER_DIV MURE, "
        // v3_2-35 変更開始
        // +         "E_STFOOR FLR, "
        // +         "E_TAIO_BUNRUI TAIO "
        +         "E_STFOOR FLR "
        // v3_2-35 変更終了
        +     WHERE_SQL + " "
        + ") "
        + "WHERE "
        +     "EXISTS ( "
        +         "SELECT "
        // v3_2-35 追加開始
        +           HINT_SEL + " "
        // v3_2-35 追加終了
        +             "1 "
        +         "FROM "
        +             "E_CENTER_DIV MURE, "
        // v3_2-35 変更開始
        // +             "E_STFOOR FLR, "
        // +             "E_TAIO_BUNRUI TAIO "
        +             "E_STFOOR FLR "
        // v3_2-35 変更終了
        +         WHERE_SQL
        // v3_2-35 変更開始
        // +     ") ";
        +     ") "
        + UPD_WHERE_SQL;
        // v3_2-35 変更終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public KeihoMUREUpdateDAO(String userId) {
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
        // v3_2-35 追加開始
        ps.setString(++index, reqBo.getSotiId());
        // v3_2-35 追加終了

        return ps;
    }
}

/*
 * $Log: KeihoMUREUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
