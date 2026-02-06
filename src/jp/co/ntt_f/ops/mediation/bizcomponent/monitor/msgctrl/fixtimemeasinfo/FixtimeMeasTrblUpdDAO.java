package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測値異常更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/11 CWK2-0117PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 廣瀬 直之
 */
final class FixtimeMeasTrblUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasTrblUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHint("RULE", "FixtimeMeasTrblUpdDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("RULE", "FixtimeMeasTrblUpdDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "定時計測値異常更新";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasTrblUpdDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するテーブルロック用のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createLockSql(IBusinessObject bo) {

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT_SEL);
        sql.append(" A_TEIJI_KEISOKU_VAL_ID");
        sql.append(" FROM E_TEIJI_VAL");
        sql.append(createWhere(bo));
        sql.append(" FOR UPDATE NOWAIT");

        return sql.toString();
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sql = new StringBuffer();
        sql.append("UPDATE ");
        sql.append(HINT_UPD);
        sql.append(" E_TEIJI_VAL");
        sql.append(" SET");
        sql.append(" A_KEISOKU_ERR_CD = ?");
        sql.append(", A_REC_TIMESTAMP = SYSDATE");
        sql.append(", A_REC_UPDATE_ID = ?");
        sql.append(createWhere(bo));

        return sql.toString();
    }

    /**
     * <p>[概 要] WHERE条件を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return WHERE句
     */
    private String createWhere(IBusinessObject bo) {

        int cnt = ((FixtimeMeasTrblUpdBO) bo).getXferId().size();

        StringBuffer sql = new StringBuffer();
        sql.append(" WHERE A_TEIJI_KEISOKU_VAL_ID IN");
        sql.append(" (");
        sql.append(" SELECT");
        sql.append(" TV.A_TEIJI_KEISOKU_VAL_ID");
        sql.append(" FROM E_TEIJI_VAL TV, E_TEIJI_TANSI TT, E_SOTI SO");
        sql.append(" WHERE (");
        for (int i = 1; i <= cnt; i++) {
            sql.append(" (SO.A_XFER_ID = ?");
            sql.append(" AND");
            sql.append(" SO.A_GENYOU_FLG = ?)");
            if (i < cnt) {
                sql.append(" OR");
            }
        }
        sql.append(" )");
        sql.append(" AND TT.A_SOTI_ID = SO.A_SOTI_ID");
        sql.append(" AND TV.A_TEIJI_KEISOKU_TERM_ID = TT.A_TEIJI_KEISOKU_TERM_ID");
        sql.append(" AND TV.A_KEISOKU_ERR_CD IN (");
        for (int i = 1, max = ((FixtimeMeasTrblUpdBO)bo).getKeisokuErrCds().length; i <= max; i++) {
            sql.append("?");
            if (i < max) {
                sql.append(", ");
            }
        }
        sql.append(")");
        sql.append(" AND TV.A_TIME");
        sql.append(" = (SELECT MAX(A_TIME)");
        sql.append(" FROM E_TEIJI_VAL");
        sql.append(" WHERE A_TEIJI_KEISOKU_TERM_ID = TV.A_TEIJI_KEISOKU_TERM_ID)");
        sql.append(" )");

        return sql.toString();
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

        FixtimeMeasTrblUpdBO paramBO = (FixtimeMeasTrblUpdBO) bo;
        int cnt = paramBO.getXferId().size();

        int index = 0;
        ps.setInt(++index, paramBO.getKeisokuErrCd());
        ps.setString(++index, paramBO.getRecUpdateId());
        for (int i = 0; i < cnt; i++) {
            ps.setString(++index, (String) paramBO.getXferId().get(i));
            ps.setInt(++index, paramBO.getGenyouFlg());
        }
        for (int i = 0; i < paramBO.getKeisokuErrCds().length; i++) {
            ps.setInt(++index, paramBO.getKeisokuErrCds()[i]);
        }

        return ps;
    }

    /**
     * <p>[概 要] テーブルロック用のSQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {
        FixtimeMeasTrblUpdBO paramBO = (FixtimeMeasTrblUpdBO) bo;
        int cnt = paramBO.getXferId().size();

        int index = 0;
        for (int i = 0; i < cnt; i++) {
            ps.setString(++index, (String) paramBO.getXferId().get(i));
            ps.setInt(++index, paramBO.getGenyouFlg());
        }
        for (int i = 0; i < paramBO.getKeisokuErrCds().length; i++) {
            ps.setInt(++index, paramBO.getKeisokuErrCds()[i]);
        }

        return ps;
    }
}

/*
 * $Log: FixtimeMeasTrblUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
