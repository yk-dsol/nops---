package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 運転可能初期時間（分）更新クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/27 CWK2-0271PT2 対応。
 * </p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/07/27 広瀬 直之 初版
 */
public final class EUntenTmUntenImTmUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EUntenTmUntenImTmUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転可能初期時間（分）更新処理";

    /**
     * ヒント句（LOCK）です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("", "EUntenTmUntenImTmUpdateDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "EUntenTmUntenImTmUpdateDAO");

    /**
     * LOCK用SQL文です。
     */
    private static final String LOCK_SQL =
        "SELECT "
            + HINT_LOCK + " "
            +     "A_SOTI_ID "
            + "FROM "
            +     "E_UNTEN_TM "
            + "WHERE "
            +     "A_SOTI_ID = ? "
            +     "AND "
            +     "A_ENGBATSBT_CD = ? ";

    /**
     * 更新用SQL文です。
     */
    private static final String SQL =
        "UPDATE "
            + HINT + " "
            +     "E_UNTEN_TM "
            + "SET "
            +     "A_UNTEN_IM_TM = ?, "
            +     "A_REC_TIMESTAMP = SYSDATE, "
            +     "A_REC_UPDATE_ID = ? "
            + "WHERE "
            +     "A_SOTI_ID = ? "
            +     "AND "
            +     "A_ENGBATSBT_CD = ? ";

    /**
     * 条件用SQL文(一部)です。
     */
    private static final String[] SQL_WHERE =
        new String[]{"AND (A_UNTEN_IM_TM <> ? OR A_UNTEN_IM_TM IS NULL) ", "AND A_UNTEN_IM_TM IS NOT NULL "};

    /**
     * NOWAIT文です。
     */
    private static final String SQL_NOWAIT =
        "FOR UPDATE NOWAIT ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public EUntenTmUntenImTmUpdateDAO(String userId) {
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
        EUntenTmBO paramBo = (EUntenTmBO) bo;
        if (paramBo.getUntenImTm() != NullValueConstants.INT_NULL) {
            return LOCK_SQL + SQL_WHERE[0] + SQL_NOWAIT;
        }
        return LOCK_SQL + SQL_WHERE[1] + SQL_NOWAIT;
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
        EUntenTmBO paramBo = (EUntenTmBO) bo;
        int index = 0;
        ps.setString(++index, paramBo.getSotiId());
        ps.setString(++index, paramBo.getEngbatsbtCd());
        if (paramBo.getUntenImTm() != NullValueConstants.INT_NULL) {
            ps.setInt(++index, paramBo.getUntenImTm());
        }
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
        EUntenTmBO paramBo = (EUntenTmBO) bo;
        if (paramBo.getUntenImTm() != NullValueConstants.INT_NULL) {
            return SQL + SQL_WHERE[0];
        }
        return SQL + SQL_WHERE[1];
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
        EUntenTmBO paramBo = (EUntenTmBO) bo;
        PreparedStatementWrap psw = new PreparedStatementWrap(ps);
        int index = 0;
        psw.setIntNull(++index, paramBo.getUntenImTm());
        psw.setString(++index, EquipConstants.REC_UPDATE_ID);
        psw.setString(++index, paramBo.getSotiId());
        psw.setString(++index, paramBo.getEngbatsbtCd());
        if (paramBo.getUntenImTm() != NullValueConstants.INT_NULL) {
            psw.setInt(++index, paramBo.getUntenImTm());
        }
        return ps;
    }
}

/*
 * $Log: EUntenTmUntenImTmUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
