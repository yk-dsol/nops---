package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測端子ID取得クラスです。</p>
 * <p>[詳 細] 定時計測採取応答受付処理で削除対象となる定時計測端子IDを取得するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class FixtimeMeasTermIdGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasTermIdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasTermIdGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定時計測端子ID取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "FixtimeMeasTermIdGetDAO");

    /**
     * SQLです。
     */
    private static final String SQL =
        "SELECT "
        + HINT
        +   " TT.A_TEIJI_KEISOKU_TERM_ID"
        + " FROM"
        +   " E_TEIJI_TANSI TT"              // 定時計測端子
        +   ", E_TEIJI_VAL TV"               // 定時計測値
        + " WHERE"
        +   " TT.A_TEIJI_SCHE_ID = ?"
        +   " AND"
        +   " TT.A_SOTI_ID = ?"
        +   " AND"
        +   " TT.A_KEISOKU_CD IS NULL"
        +   " AND"
        +   " TV.A_TEIJI_KEISOKU_TERM_ID = TT.A_TEIJI_KEISOKU_TERM_ID"
        +   " AND"
        +   " TV.A_KEISOKU_ERR_CD = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasTermIdGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }


    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 電文送信処理で、センタ接続装置、情報転送装置ごとに処理を行うため、
     *            センタ接続装置、情報転送装置の順でソートします。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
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

        FixtimeMeasTermBO condBO = (FixtimeMeasTermBO)bo;

        int index = 1;
        ps.setLong(index++, condBO.getTeijiScheId());
        ps.setString(index++, condBO.getSotiId());
        ps.setInt(index++, KeisokuErrCdConstants.INITIAL_VALUE);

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
            FixtimeMeasTermBO record = new FixtimeMeasTermBO();
            record.setTeijiKeisokuTermId(rs.getLong("A_TEIJI_KEISOKU_TERM_ID"));
            list.add(record);
        }

        return list;
    }

}

/*
 * $Log: FixtimeMeasTermIdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
