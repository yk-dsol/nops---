package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.common.DoubleXferuaNoTargetUtil;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置Enの情報転送装置UAの更新処理です。</p>
 * <p>[詳 細] 情報転送装置Enを履歴化します。</p>
 * <p>[備 考] 情報転送装置UA = 99 のレコードを追加すると、
 *            現用フラグ = 1 のレコードが2件ある為、
 *            99ではない方を履歴化(現用フラグ = 0に更新)します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class DoubleXferuaNoUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DoubleXferuaNoUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置UA一時退避(履歴化)機能";

    /**
     * ヒント句です。
     */
    private static final String HINT_LOCK =
        DBUtil.createSelHint("", "DoubleXferuaNoUpdateDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createUpdHint("", "DoubleXferuaNoUpdateDAO");

    /**
     * LOCK用SQL文です。
     */
    private static final String LOCK_SQL =
        "SELECT "
        + HINT_LOCK + " "
        +     "A_XFER_RID "
        + "FROM "
        +     "E_XFER "
        + "WHERE "
        +     "ROWID IN ( "
        +         DoubleXferuaNoTargetUtil.getSQL()
        +     ") "
        + "FOR UPDATE NOWAIT ";

    /**
     * 更新用SQL文です。
     */
    private static final String SQL =
        "UPDATE "
        + HINT + " "
        +     "E_XFER "
        + "SET "
        +     "A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_OFF + ", "
        +     "A_DATA_TIMESTANP = SYSDATE, "
        +     "A_REC_UPDATE_ID = '" + FunctionConstants.DATA_REFLECT_ID  + "' "
        + "WHERE "
        +     "ROWID IN ( "
        +         DoubleXferuaNoTargetUtil.getSQL()
        +     ") ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public DoubleXferuaNoUpdateDAO(String userId) {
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
        int index = 0;
        DoubleXferuaNoTargetUtil.setParameter(ps, index, bo);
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
        int index = 0;
        DoubleXferuaNoTargetUtil.setParameter(ps, index, bo);
        return ps;
    }
}

/*
 * $Log: DoubleXferuaNoUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
