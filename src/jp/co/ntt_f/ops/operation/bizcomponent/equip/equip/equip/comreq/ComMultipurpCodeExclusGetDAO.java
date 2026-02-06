package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 汎用コードマスタ排他取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/10/10 CWK2-0063MA 対応。
 *            2006/12/15 CWK2-026S後 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/10/10 広瀬 直之 初版
 * @author 2006/12/14 中村 哲也 CWK2-0026S後
 */
public final class ComMultipurpCodeExclusGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComMultipurpCodeExclusGetDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "汎用コードマスタ排他取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "ComMultipurpCodeExclusGetDAO");

    /**
     * ロック用汎用コード ID です。
     */
    private static final String LOCK_MULTCODE_ID = "001021";

    /**
     * ロック用コード値です。
     */
    private static final String LOCK_CODE_PROP = "01";

    // CWK2-0026S後 修正開始
    /**
     * SQL 文です。
     */
    private static final String SQL =
        "SELECT "
        + HINT + " "
        +     "A_CODE_PROP "
        + "FROM "
        +     "E_MULTIPURP_CODE "
        + "WHERE "
        +     "A_MULTCODE_ID = '" + LOCK_MULTCODE_ID + "' "
        +     "AND "
        +     "A_CODE_PROP = '" + LOCK_CODE_PROP + "' "
        + "FOR UPDATE ";
//    /**
//     * SQL 文です。
//     */
//    private static final String SQL =
//        "SELECT "
//        + HINT + " "
//        +     "A_CODE_PROP "
//        + "FROM "
//        +     "E_MULTIPURP_CODE "
//        + "WHERE "
//        +     "A_MULTCODE_ID = '" + LOCK_MULTCODE_ID + "' "
//        +     "AND "
//        +     "A_CODE_PROP = '" + LOCK_CODE_PROP + "' "
//        + "FOR UPDATE NOWAIT ";
    // CWK2-0026S後 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public ComMultipurpCodeExclusGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    // CWK2-0026S後 修正開始
    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newbo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject newbo) {
        ComExclusCheckBO chkBO = (ComExclusCheckBO) newbo;
        StringBuffer sqlBuf = new StringBuffer();
        sqlBuf.append(SQL);
        if (!ComExclusCheckBO.EXCLUS_WAIT.equals(chkBO.getExclusSbt())) {
            sqlBuf.append(ComExclusCheckBO.EXCLUS_NOWAIT);
        }
        return sqlBuf.toString();
    }
//    /**
//     * <p>[概 要] 実行するSQLを作成します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param bo ビジネスオブジェクト
//     * @return 実行するSQL
//     */
//    protected String createSql(IBusinessObject bo) {
//        return SQL;
//    }
    // CWK2-0026S後 修正終了

    /**
     * <p>[概 要] SQL実行結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        if (rs != null) {
            while (rs.next()) {

                list.add(rs.getString("A_CODE_PROP"));
            }
        }
        return list;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {
        return ps;
    }

}

/*
 * $Log: ComMultipurpCodeExclusGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
