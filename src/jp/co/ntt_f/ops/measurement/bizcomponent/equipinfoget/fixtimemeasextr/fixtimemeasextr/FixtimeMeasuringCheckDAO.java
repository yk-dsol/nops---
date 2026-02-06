package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測中チェッククラスです。</p>
 * <p>[詳 細] 定時計測中でない情報転送装置を取得するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class FixtimeMeasuringCheckDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasuringCheckDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasuringCheckDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定時計測中チェック";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "FixtimeMeasuringCheckDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasuringCheckDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }


    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        FixtimeMeasuringCheckBO condBO = (FixtimeMeasuringCheckBO)bo;

        StringBuffer sql = new StringBuffer();

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" DISTINCT X.A_XFER_ID XFER_ID");
        sql.append(" FROM");
        sql.append(" E_SOTI S");
        sql.append(", E_XFER X");
        sql.append(" WHERE");
        sql.append(" (");
        for (int i = 0; i < condBO.getSotiId().length; i++) {
            if (i > 0) {
                sql.append(" OR");
            }
            sql.append(" S.A_SOTI_ID = ?");
        }
        sql.append(")");
        sql.append(" AND");
        sql.append(" S.A_GENYOU_FLG = ?");
        sql.append(" AND");
        sql.append(" X.A_XFER_ID = S.A_XFER_ID");
        sql.append(" AND");
        sql.append(" X.A_GENYOU_FLG = ?");
        sql.append(" AND");
        sql.append(" X.A_XFER_ID");
        sql.append(" NOT IN");
        sql.append(" (");
        sql.append("SELECT");
        sql.append(" DISTINCT X.A_XFER_ID");
        sql.append(" FROM");
        sql.append(" E_TEIIJ_TIME_LINE_S TS");
        sql.append(", E_SOTI S");
        sql.append(", E_XFER X");
        sql.append(" WHERE");
        sql.append(" TS.A_TEIJI_SCHE_ID = ?");
        sql.append(" AND");
        sql.append(" (");
        for (int i = 0; i < condBO.getSotiId().length; i++) {
            if (i > 0) {
                sql.append(" AND");
            }
            sql.append(" TS.A_SOTI_ID <> ?");
        }
        sql.append(")");
        sql.append(" AND");
        sql.append(" S.A_SOTI_ID = TS.A_SOTI_ID");
        sql.append(" AND");
        sql.append(" S.A_GENYOU_FLG = ?");
        sql.append(" AND");
        sql.append(" X.A_XFER_ID = S.A_XFER_ID");
        sql.append(" AND");
        sql.append(" X.A_GENYOU_FLG = ?");
        sql.append(")");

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

        FixtimeMeasuringCheckBO condBO = (FixtimeMeasuringCheckBO)bo;

        int index = 1;
        for (int i = 0; i < condBO.getSotiId().length; i++) {
            ps.setString(index++, condBO.getSotiId()[i]);
        }
        ps.setInt(index++, condBO.getGenyouFlg());
        ps.setInt(index++, condBO.getGenyouFlg());

        ps.setLong(index++, condBO.getTeijiScheId());
        for (int i = 0; i < condBO.getSotiId().length; i++) {
            ps.setString(index++, condBO.getSotiId()[i]);
        }
        ps.setInt(index++, condBO.getGenyouFlg());
        ps.setInt(index++, condBO.getGenyouFlg());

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

        while (rs.next()) {
            list.add(rs.getString("XFER_ID"));
        }

        return list;
    }

}

/*
 * $Log: FixtimeMeasuringCheckDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
