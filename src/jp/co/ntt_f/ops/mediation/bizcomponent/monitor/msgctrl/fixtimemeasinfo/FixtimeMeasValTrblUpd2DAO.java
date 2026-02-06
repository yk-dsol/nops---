package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測値異常更新クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2005/11/11 CWK2-0117PT 対応。
 *            2006/01/25 CWK2-0015 SI3 対応。
 *            2006/01/25 CWK2-0016 SI3 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class FixtimeMeasValTrblUpd2DAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasValTrblUpd2DAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHint
        ("USE_NL(E_TEIJI_VAL) INDEX(E_TEIJI_VAL E_TEIJI_VAL_P)", "FixtimeMeasValTrblUpd2DAO");

    /**
     * ヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint
        ("USE_NL(E_TEIJI_VAL) INDEX(E_TEIJI_VAL E_TEIJI_VAL_P)", "FixtimeMeasValTrblUpd2DAO");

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
    public FixtimeMeasValTrblUpd2DAO(String userId) {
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

        StringBuffer sql = new StringBuffer();
        sql.append(" WHERE A_TEIJI_KEISOKU_VAL_ID IN");
        sql.append(" (");
        sql.append(" SELECT /*+ USE_NL(TV2 MAXTV) INDEX(TV2 E_TEIJI_VAL_P) */");
        sql.append(" TV2.A_TEIJI_KEISOKU_VAL_ID");
        sql.append(" FROM");
        sql.append(" (");
        sql.append("SELECT /*+ USE_NL(TT TV S) INDEX(TV E_TEIJI_VAL_N1)");
        sql.append(" INDEX(TT E_TEIJI_TANSI_N1) INDEX(S E_SOTI_N13) */");
        sql.append(" MAX(TV.A_TIME),");
        sql.append(" TV.A_TEIJI_KEISOKU_TERM_ID,");
        sql.append(" MAX(TV.A_TEIJI_KEISOKU_VAL_ID) A_TEIJI_KEISOKU_VAL_ID");
        sql.append(" FROM");
        sql.append(" E_TEIJI_TANSI TT");
        sql.append(", E_TEIJI_VAL TV");
        sql.append(", E_SOTI S");
        sql.append(" WHERE TT.A_TEIJI_SCHE_ID = ?");
        sql.append(" AND TT.A_TEIJI_KEISOKU_TERM_ID = TV.A_TEIJI_KEISOKU_TERM_ID");
        sql.append(" AND TV.A_KEISOKU_ERR_CD = ?");
        sql.append(" AND TT.A_SOTI_ID = S.A_SOTI_ID");
        sql.append(" AND S.A_GENYOU_FLG = ?");
        sql.append(" AND S.A_SOTI_IF_CD <> ?");
        sql.append(" GROUP BY TV.A_TEIJI_KEISOKU_TERM_ID");
        sql.append(" ) MAXTV");
        sql.append(", E_TEIJI_VAL TV2");
        sql.append(" WHERE MAXTV.A_TEIJI_KEISOKU_VAL_ID = TV2.A_TEIJI_KEISOKU_VAL_ID");
        sql.append(")");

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

        int index = 0;
        ps.setInt(++index, paramBO.getKeisokuErrCd());
        ps.setString(++index, paramBO.getRecUpdateId());
        ps.setLong(++index, paramBO.getTeijiScheId());
        ps.setInt(++index, paramBO.getKeisokuErrCds()[0]);
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getSotiIfCd());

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

        int index = 0;
        ps.setLong(++index, paramBO.getTeijiScheId());
        ps.setInt(++index, paramBO.getKeisokuErrCds()[0]);
        ps.setInt(++index, paramBO.getGenyouFlg());
        ps.setInt(++index, paramBO.getSotiIfCd());

        return ps;
    }
}

/*
 * $Log: FixtimeMeasValTrblUpd2DAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
