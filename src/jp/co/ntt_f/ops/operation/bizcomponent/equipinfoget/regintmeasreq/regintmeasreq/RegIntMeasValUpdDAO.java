package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定間隔計測値更新クラスです。</p>
 * <p>[詳 細] 定間隔計測値テーブルを更新するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class RegIntMeasValUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasValUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasValUpdDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定間隔計測値更新";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RegIntMeasValUpdDAO(String userId) {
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

        RegIntMeasValUpdBO condBO = (RegIntMeasValUpdBO)bo;

        StringBuffer sql = new StringBuffer();

        sql.append("SELECT ");
        sql.append(DBUtil.createSelHint("", "RegIntMeasValUpdDAO"));
        sql.append(" A_TEIKAN_ID");
        sql.append(" FROM");
        sql.append(" E_TEIKAN T1");
        sql.append(" WHERE");
        createCondition(condBO.getTeikanKids().length, condBO.getKeisokuErrCds().length, sql);
        sql.append(" FOR UPDATE NOWAIT");

        return sql.toString();
    }

    /**
     * <p>[概 要] テーブルロック用のSQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        setConditionParameter(ps, bo, 1);

        return ps;
    }

    /**
     * <p>[概 要] 更新用SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        RegIntMeasValUpdBO condBO = (RegIntMeasValUpdBO)bo;

        StringBuffer sql = new StringBuffer();

        sql.append("UPDATE ");
        sql.append(DBUtil.createUpdHint("", "RegIntMeasValUpdDAO"));
        sql.append(" E_TEIKAN T1");
        sql.append(" SET");
        sql.append(" A_KEISOKU_ERR_CD = ?");
        sql.append(", A_REC_TIMESTAMP = SYSDATE");
        sql.append(", A_REC_UPDATE_ID = ?");
        sql.append(" WHERE");
        createCondition(condBO.getTeikanKids().length, condBO.getKeisokuErrCds().length, sql);

        return sql.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        RegIntMeasValUpdBO updBO = (RegIntMeasValUpdBO)bo;

        int index = 1;
        // パラメータを設定
        ps.setInt(index++, updBO.getKeisokuErrCd());
        ps.setString(index++, updBO.getRecUpdateId());
        setConditionParameter(ps, bo, index);

        return ps;
    }

    /**
     * <p>[概 要] SQLのWHERE句を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param teikanKidCnt 定間隔計測管理IDの数
     * @param keisokuErrCdCnt 計測値エラーコードの数
     * @param sql SQL文
     */
    private void createCondition(int teikanKidCnt, int keisokuErrCdCnt, StringBuffer sql) {

        sql.append(" (");
        for (int i = 0; i < teikanKidCnt; i++) {
            if (i > 0) {
                sql.append(" OR");
            }
            sql.append(" T1.A_TEIKAN_KID = ?");
        }
        sql.append(")");
        sql.append(" AND");
        sql.append(" (");
        for (int i = 0; i < keisokuErrCdCnt; i++) {
            if (i > 0) {
                sql.append(" OR");
            }
            sql.append(" T1.A_KEISOKU_ERR_CD = ?");
        }
        sql.append(")");
        sql.append(" AND");
        sql.append(" NOT EXISTS");
        sql.append(" (");
        sql.append("SELECT 1");
        sql.append(" FROM");
        sql.append(" E_TEIKAN T2");
        sql.append(" WHERE");
        sql.append(" T1.A_TEIKAN_ID = T2.A_TEIKAN_ID");
        sql.append(" AND");
        sql.append(" T2.A_TIME <= SYSDATE");
        sql.append(" AND");
        sql.append(" T2.A_TIME >= SYSDATE - ? / 86400");   // 秒に換算(24*60*60)
        sql.append(")");
    }

    /**
     * <p>[概 要] SQLのWHERE句のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @param index パラメータのインデックス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void setConditionParameter(PreparedStatement ps, IBusinessObject bo, int index) throws SQLException {

        RegIntMeasValUpdBO condBO = (RegIntMeasValUpdBO)bo;

        for (int i = 0; i < condBO.getTeikanKids().length; i++) {
            ps.setLong(index++, condBO.getTeikanKids()[i]);
        }
        for (int i = 0; i < condBO.getKeisokuErrCds().length; i++) {
            ps.setInt(index++, condBO.getKeisokuErrCds()[i]);
        }
        ps.setInt(index++, condBO.getTimeout());
    }

}

/*
 * $Log: RegIntMeasValUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
