package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビルの重複分削除処理です。</p>
 * <p>[詳 細] 重複しているレコードを削除します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 石川 知恵子
 */
public final class EngineFlgHistoryDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngineFlgHistoryDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル重複分削除機能";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createDelHint("", "EngineFlgHistoryDeleteDAO");

    /**
     * 削除用SQL文です。
     */
    private static final String SQL =
        "DELETE "
        + HINT + " "
        + "FROM "
        +     "E_KIKIBILL KKB "
        + "WHERE "
        +     "A_ENGINE_FLG = ? "
        +     "AND "
        +     "EXISTS( "
        +         "SELECT "
        +             "1 "
        +         "FROM "
        +             "E_KIKIBILL "
        +         "WHERE "
        +             "A_BILL_ID = KKB.A_BILL_ID "
        +             "AND "
        +             "A_ENGINE_FLG = ? "
        +             "AND "
        +             "A_GENYOU_FLG = ? "
        +     ")";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public EngineFlgHistoryDeleteDAO(String userId) {
        super(FUNCTION_NAME, userId);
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
        int i = 0;

        EDataSakuseiBO dbo = (EDataSakuseiBO)bo;
        int[] row = dbo.getParamList();
        ps.setInt(++index, row[i++]);
        ps.setInt(++index, row[i++]);
        ps.setInt(++index, row[i++]);
        return ps;
    }
}

/*
 * $Log: EngineFlgHistoryDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
