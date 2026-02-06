package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備運転状態テーブルより削除済みの装置データを削除します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中村 哲也
 */
public class EUntenTmDeletionOfSotiDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EUntenTmDeletionOfSotiDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備運転状態テーブル削除済装置データ削除機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "EUntenTmDeletionOfSotiDeleteDAO");

    /**
     * 削除用SQL文です。
     */
    private static final String DELETE_SQL =
        "DELETE "
        + HINT + " "
        + "E_UNTEN_TM "
        + "WHERE "
        + "A_SOTI_ID IN "
        +     "( "
        +     "SELECT "
        +         "A_SOTI_ID "
        +     "FROM "
        +         "ES_SOTI "
        +     "WHERE "
        +         "A_SOTI_ID NOT IN "
        +         "( "
        +         "SELECT "
        +             "A_SOTI_ID "
        +         "FROM "
        +             "ES_SOTI "
        +         "WHERE "
        +             "A_DATA_SA_FLG <> "
        +             DataSaFlgConstants.BEFORE_UPDATE
        +         " ) "
        +     "AND "
        +     "A_DATA_SAKUSEI_ID = ? "
        +     ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EUntenTmDeletionOfSotiDeleteDAO(String userId) {
        super(FUNCTION_NAME, userId);
     }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     * @see jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO
     *         #createSql(jp.co.nttcom.raspberry.common.connection.IBusinessObject)
     */
    protected String createSql(IBusinessObject bo) {
        return DELETE_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO
     *         #setParameter(java.sql.PreparedStatement, jp.co.nttcom.raspberry.common.connection.IBusinessObject)
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
        throws SQLException {

        DataSakuseiBO dbo = (DataSakuseiBO)bo;
        ps.setLong(1, dbo.getDataSakuseiId());

        return ps;
    }
}

/*
 * $Log: EUntenTmDeletionOfSotiDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */