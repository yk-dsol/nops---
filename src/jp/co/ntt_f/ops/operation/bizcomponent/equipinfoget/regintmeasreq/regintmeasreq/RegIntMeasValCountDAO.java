package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定間隔計測値件数取得クラスです。</p>
 * <p>[詳 細] 定間隔計測値テーブルをカウントするSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class RegIntMeasValCountDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasValCountDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasValCountDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定間隔計測値件数取得";

    /**
     * ヒント句です。
     */
    private static final String HINT
                = DBUtil.createSelHint("INDEX(E_TEIKAN E_TEIKAN_N1)", "RegIntMeasValCountDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RegIntMeasValCountDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] タイムアウト時間が設定されている場合は、時計情報を検索条件に含めます。
     *            時計情報が、現在日時よりタイムアウト時間分前から現在日時までの間
     *            (これらの日時を含む)になっているレコードが検索対象になります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        RegIntMeasValCountBO countBO = (RegIntMeasValCountBO)bo;

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" COUNT(A_TEIKAN_ID) CNT");
        sql.append(" FROM");
        sql.append(" E_TEIKAN");
        sql.append(" WHERE");
        sql.append(" (");
        for (int i = 0; i < countBO.getTeikanKid().length; i++) {
            if (i > 0) {
                sql.append(" OR");
            }
            sql.append(" A_TEIKAN_KID = ?");
        }
        sql.append(")");
        sql.append(" AND");
        sql.append(" (");
        for (int i = 0; i < countBO.getKeisokuErrCds().length; i++) {
            if (i > 0) {
                sql.append(" OR");
            }
            sql.append(" A_KEISOKU_ERR_CD = ?");
        }
        sql.append(")");
        if (countBO.getTimeout() != NullValueConstants.INT_NULL) {
            sql.append(" AND");
            sql.append(" A_TIME <= SYSDATE");
            sql.append(" AND");
            sql.append(" A_TIME >= SYSDATE - ? / 86400");   // 秒に換算(24*60*60)
        }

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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                                                            throws SQLException {

        RegIntMeasValCountBO countBO = (RegIntMeasValCountBO)bo;

        int index = 1;
        for (int i = 0; i < countBO.getTeikanKid().length; i++) {
            ps.setLong(index++, countBO.getTeikanKid()[i]);
        }
        for (int i = 0; i < countBO.getKeisokuErrCds().length; i++) {
            ps.setInt(index++, countBO.getKeisokuErrCds()[i]);
        }
        if (countBO.getTimeout() != NullValueConstants.INT_NULL) {
            ps.setInt(index++, countBO.getTimeout());
        }

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();

        rs.next();

        RegIntMeasValCountBO countBO = new RegIntMeasValCountBO();
        countBO.setCount(rs.getInt("CNT"));
        list.add(countBO);

        return list;
    }

}

/*
 * $Log: RegIntMeasValCountDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
