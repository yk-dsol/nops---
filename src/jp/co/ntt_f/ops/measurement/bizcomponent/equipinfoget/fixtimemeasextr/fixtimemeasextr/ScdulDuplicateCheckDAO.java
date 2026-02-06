package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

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
 * <p>[概 要] スケジュール重複チェッククラスです。</p>
 * <p>[詳 細] スケジュールが重複している件数を取得するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class ScdulDuplicateCheckDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScdulDuplicateCheckDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ScdulDuplicateCheckDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "スケジュール重複チェック";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "ScdulDuplicateCheckDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public ScdulDuplicateCheckDAO(String userId) {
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

        ScdulDuplicateCheckBO scdulBO = (ScdulDuplicateCheckBO)bo;

        StringBuffer sql = new StringBuffer();

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" COUNT(A_TEIJI_SCHE_ID)");
        sql.append(" FROM");
        sql.append(" E_TEIIJ_TIME_LINE");   // 定時計測スケジュール
        sql.append(" WHERE");
        sql.append(" (A_BILL_ID = ?");
        sql.append(" AND");
        sql.append(" (A_SCHE_STRT_MDT <= ?");
        sql.append(" AND");
        sql.append(" A_SCHE_END_MDT >= ?)");
        sql.append(" AND");
        sql.append(" A_STATUS <> ?");
        if (scdulBO.getTeijiScheId() != NullValueConstants.LONG_NULL) {
            sql.append(" AND");
            sql.append(" A_TEIJI_SCHE_ID <> ?");
        }
        sql.append(")");
        sql.append(" OR");
        sql.append(" (A_BILL_ID = ?");
        sql.append(" AND");
        sql.append(" (A_SCHE_STRT_MDT <= ?");
        sql.append(" AND");
        sql.append(" A_SCHE_END_MDT >= ?)");
        sql.append(" AND");
        sql.append(" A_STATUS <> ?");
        if (scdulBO.getTeijiScheId() != NullValueConstants.LONG_NULL) {
            sql.append(" AND");
            sql.append(" A_TEIJI_SCHE_ID <> ?");
        }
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        ScdulDuplicateCheckBO condBO = (ScdulDuplicateCheckBO)bo;

        int i = 1;
        ps.setString(i++, condBO.getBillId());
        ps.setTimestamp(i++, condBO.getScheStrtMdt());
        ps.setTimestamp(i++, condBO.getScheStrtMdt());
        ps.setInt(i++, condBO.getStatus());
        if (condBO.getTeijiScheId() != NullValueConstants.LONG_NULL) {
            ps.setLong(i++, condBO.getTeijiScheId());
        }
        ps.setString(i++, condBO.getBillId());
        ps.setTimestamp(i++, condBO.getScheEndMdt());
        ps.setTimestamp(i++, condBO.getScheEndMdt());
        ps.setInt(i++, condBO.getStatus());
        if (condBO.getTeijiScheId() != NullValueConstants.LONG_NULL) {
            ps.setLong(i++, condBO.getTeijiScheId());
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

        ScdulDuplicateCheckBO record = new ScdulDuplicateCheckBO();
        record.setDuplicateCnt(rs.getInt(1));

        list.add(record);

        return list;
    }

}

/*
 * $Log: ScdulDuplicateCheckDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
