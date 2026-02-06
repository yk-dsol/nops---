package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.common;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 発生中警報．共有フラグを更新するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/26 広瀬 直之 初版
 */
public final class KeihoKyoyuFlgUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoKyoyuFlgUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中警報．共有フラグ更新処理";

    /**
     * ヒント句（LOCK）です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("", "KeihoKyoyuFlgUpdateDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "KeihoKyoyuFlgUpdateDAO");

    /**
     * LOCK用SQL文です。
     */
    private static final String LOCK_SQL =
        "SELECT "
            + HINT_LOCK + " "
            +     "A_KEIHO_ID "
            + "FROM "
            +     "E_KEIHO "
            + "WHERE "
            +     "A_KEIHO_ID = ? "
            +     "AND "
            +     "A_KYOYU_FLG <> ? "
            + "FOR UPDATE NOWAIT ";

    /**
     * 更新用SQL文です。
     */
    private static final String SQL =
        "UPDATE "
            + HINT + " "
            +     "E_KEIHO "
            + "SET "
            +     "A_KYOYU_FLG = ?, "
            +     "A_REC_TIMESTAMP = SYSDATE, "
            +     "A_REC_UPDATE_ID = '" + FunctionConstants.DATA_REFLECT_ID + "' "
            + "WHERE "
            +     "A_KEIHO_ID = ? "
            +     "AND "
            +     "A_KYOYU_FLG <> ? ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public KeihoKyoyuFlgUpdateDAO(String userId) {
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

        KeihoKyoyuFlgUpdateBO paramBo = (KeihoKyoyuFlgUpdateBO) bo;
        int index = 0;
        ps.setLong(++index, paramBo.getKeihoId());
        ps.setInt(++index, paramBo.getKyoyuFlg());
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

        KeihoKyoyuFlgUpdateBO paramBo = (KeihoKyoyuFlgUpdateBO) bo;
        int index = 0;
        ps.setInt(++index, paramBo.getKyoyuFlg());
        ps.setLong(++index, paramBo.getKeihoId());
        ps.setInt(++index, paramBo.getKyoyuFlg());
        return ps;
    }
}

/*
 * $Log: KeihoKyoyuFlgUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
