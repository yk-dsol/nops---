package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.alarmreevaluation.DataReflectEventBO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 発生中警報Enの更新処理(地気⑧)です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Weblogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/07/13 CWK2-0007PT3,CWK2-0008PT3 対応により追加</p>
 * <p>[履 歴] 2008/01/19 v3_2-35 変更
 *            2008/03/31 CW32-0405 SI修正
 * <p>Copyright(c) 2006,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 * @author 2008/01/19 井堀 亮佑 v3_2-35 変更
 * @author 2008/03/31 井堀 亮佑 CW32-0405 SI修正
 */
public class KeihoChikiUpdate8DAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoChikiUpdate8DAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中警報更新(地気８)機能";

    // v3_2-35 変更開始
    /**
     * ヒント句です。
     */
    // private static final String HINT_LOCK =
    //     DBUtil.createSelHint("", "KeihoChikiUpdate8DAO");
    private static final String HINT_LOCK =
        // CW32-0405 変更開始
        // DBUtil.createSelHint("LEADING(MACRO) INDEX(MACRO E_MACRO_KEIHO_TEST1) INDEX(KHO E_KEIHO_N2) USE_NL(KHO)",
        //         "KeihoChikiUpdate8DAO");
        DBUtil.createSelHint("LEADING(KHO) INDEX(MACRO E_MACRO_KEIHO_N1) INDEX(KHO E_KEIHO_N2) USE_NL(MACRO)",
                    "KeihoChikiUpdate8DAO");
        // CW32-0405 変更終了

    /**
     * ヒント句です。
     */
    private static final String HINT =
        // DBUtil.createUpdHint("", "KeihoChikiUpdate8DAO");
        DBUtil.createUpdHint("INDEX(KHO E_KEIHO_N2)", "KeihoChikiUpdate8DAO");

    /**
     * ヒント句です。
     */
   private static final String HINT_SEL =
       // CW32-0405 変更開始
       // DBUtil.createSelHint("INDEX(MACRO E_MACRO_KEIHO_TEST1)", "KeihoChikiUpdate8DAO");
       DBUtil.createSelHint("INDEX(MACRO E_MACRO_KEIHO_N1)", "KeihoChikiUpdate8DAO");
       // CW32-0405 変更終了
    // v3_2-35 変更終了

    /**
     * WHERE句です。
     */
    private static final String WHERE_SQL =
          "WHERE "
        +     "KHO.A_SOTI_ID          = ? "
        + "AND KHO.A_KEIHOUSBT_CD     = ? "
        + "AND KHO.A_KEIHOU_CD        = ? "
        + "AND KHO.A_KEIHO_SIBT_CD    = ? "
        + "AND KHO.A_KEIHO_SIST_CD    = ? "
        + "AND MACRO.A_SOTI_ID        = KHO.A_SOTI_ID "
        + "AND MACRO.A_KEIHOU_CD      = KHO.A_KEIHOU_CD "
        + "AND MACRO.A_KEIHOUSBT_CD   = KHO.A_KEIHOUSBT_CD "
        // v3_2-35 変更開始
        // + "AND TAIO.A_TAIOUBUNRUI_CD(+)  = MACRO.A_TAIOUBUNRUI_CD ";
        + "";
        // v3_2-35 変更終了

    // v3_2-35 追加開始
    /**
     * UPDATE用のWHERE句です。
     */
    private static final String UPD_WHERE_SQL =
          "AND KHO.A_SOTI_ID          = ? "
        + "AND KHO.A_KEIHOUSBT_CD     = ? "
        + "AND KHO.A_KEIHOU_CD        = ? "
        + "AND KHO.A_KEIHO_SIBT_CD    = ? "
        + "AND KHO.A_KEIHO_SIST_CD    = ? ";
    // v3_2-35 追加終了

    /**
     * LOCK用SQL文です。
     */
    private static final String LOCK_SQL =
        "SELECT "
        + HINT_LOCK + " "
        +     "KHO.A_KEIHO_ID "
        + "FROM "
        +     "E_KEIHO       KHO, "
        // v3_2-35 変更開始
        // +     "E_MACRO_KEIHO MACRO, "
        // +     "E_TAIO_BUNRUI TAIO "
        +     "E_MACRO_KEIHO MACRO "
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
        // v3_2-35 削除開始
        // +     "A_TAIOUBUNRUI_CD, "
        // +     "A_TAIOUBUNRUI_NM, "
        // v3_2-35 削除終了
        +     "A_TIDENMSK_FLG, "
        +     "A_KEIHO_MSK_FLG "
        + ") = ( "
        +     "SELECT "
        // v3_2-35 変更開始
        // +         "MACRO.A_TAIOUBUNRUI_CD, "
        // +         "TAIO.A_TAIOUBUNRUI_NM, "
        +       HINT_SEL + " "
        // v3_2-35 変更終了
        +         "MACRO.A_TIDENMSK_FLG, "
        +         "MACRO.A_KEIHO_MSK_FLG "
        +     "FROM "
        // v3_2-35 変更開始
        // +         "E_MACRO_KEIHO MACRO, "
        // +         "E_TAIO_BUNRUI TAIO "
        +         "E_MACRO_KEIHO MACRO "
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
        // v3_2-35 変更開始
        // +             "E_MACRO_KEIHO MACRO, "
        // +             "E_TAIO_BUNRUI TAIO "
        +             "E_MACRO_KEIHO MACRO "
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
    public KeihoChikiUpdate8DAO(String userId) {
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
        ps.setInt   (++index, reqBo.getKeihousbtCd());
        ps.setInt   (++index, reqBo.getKeihouCd());
        ps.setInt   (++index, reqBo.getKeihoSibtCd());
        ps.setInt   (++index, reqBo.getKeihoSistCd());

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
        ps.setInt   (++index, reqBo.getKeihousbtCd());
        ps.setInt   (++index, reqBo.getKeihouCd());
        ps.setInt   (++index, reqBo.getKeihoSibtCd());
        ps.setInt   (++index, reqBo.getKeihoSistCd());
        ps.setString(++index, reqBo.getSotiId());
        ps.setInt   (++index, reqBo.getKeihousbtCd());
        ps.setInt   (++index, reqBo.getKeihouCd());
        ps.setInt   (++index, reqBo.getKeihoSibtCd());
        ps.setInt   (++index, reqBo.getKeihoSistCd());
        // v3_2-35 追加開始
        ps.setString(++index, reqBo.getSotiId());
        ps.setInt   (++index, reqBo.getKeihousbtCd());
        ps.setInt   (++index, reqBo.getKeihouCd());
        ps.setInt   (++index, reqBo.getKeihoSibtCd());
        ps.setInt   (++index, reqBo.getKeihoSistCd());
        // v3_2-35 追加終了

        return ps;
    }
}

/*
 * $Log: KeihoChikiUpdate8DAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
