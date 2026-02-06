package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応基本復旧日時更新クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/31 CWK2-0114MA 対応</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/08/31 広瀬 直之 初版
 */
public final class TaiouHukuDtUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouHukuDtUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応基本復旧日時更新処理";

    /**
     * ヒント句です。
     */
    private static final String HINT_LOCK =
        DBUtil.createSelHint("", "TaiouHukuDtUpdateDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createUpdHint("", "TaiouHukuDtUpdateDAO");

    /**
     * LOCK用SQL文です。
     */
    private static final String LOCK_SQL =
        "SELECT "
        + HINT_LOCK + " "
        +     "A_TAIOU_ID "
        + "FROM "
        +     "E_TAIOU "
        + "WHERE "
        +     "A_KEIHO_ID = ? " // 対応基本を取得するため「発生」の警報ID
        +     "AND "
        +     "A_HUKU_DT IS NULL "
        +     "AND "
        +     "EXISTS ( "
        +         "SELECT "
        +             "1 "
        +         "FROM "
        +             "E_KEIHOR "
        +         "WHERE "
        +             "A_KEIHO_ID = ? " // 復旧日時を取得するため「復旧」の警報ID
        +     ") "
        + "FOR UPDATE NOWAIT ";

    /**
     * 更新用SQL文です。
     */
    private static final String SQL =
        "UPDATE "
        + HINT + " "
        +     "E_TAIOU "
        + "SET "
        +     "A_HUKU_DT = (SELECT A_KHAFU_DT FROM E_KEIHOR WHERE A_KEIHO_ID = ? ), "
        +     "A_KEIHODT_FU_SBT = " + KeihoDtSbtFlgConstants.INIT_INFO + ", "
        +     "A_REC_TIMESTAMP = SYSDATE, "
        +     "A_REC_UPDATE_ID = '" + FunctionConstants.DATA_REFLECT_ID + "' "
        + "WHERE "
        +     "A_KEIHO_ID = ? " // 対応基本を取得するため「発生」の警報ID
        +     "AND "
        +     "A_HUKU_DT IS NULL "
        +     "AND "
        +     "EXISTS ( "
        +         "SELECT "
        +             "1 "
        +         "FROM "
        +             "E_KEIHOR "
        +         "WHERE "
        +             "A_KEIHO_ID = ? " // 復旧日時を取得するため「復旧」の警報ID
        +     ") ";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public TaiouHukuDtUpdateDAO(String userId) {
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
        KeihorBO reqBo = (KeihorBO) bo;

        int index = 0;
        ps.setLong(++index, reqBo.getKeihoKeihoId());
        ps.setLong(++index, reqBo.getFukkyuKeihoId());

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
        KeihorBO reqBo = (KeihorBO) bo;

        int index = 0;
        ps.setLong(++index, reqBo.getFukkyuKeihoId());
        ps.setLong(++index, reqBo.getKeihoKeihoId());
        ps.setLong(++index, reqBo.getFukkyuKeihoId());

        return ps;
    }
}

/*
 * $Log: TaiouHukuDtUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
