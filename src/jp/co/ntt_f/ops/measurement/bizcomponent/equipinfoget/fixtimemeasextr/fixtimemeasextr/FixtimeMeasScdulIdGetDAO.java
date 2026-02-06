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
 * <p>[概 要] 定時計測スケジュールID情報取得クラスです。</p>
 * <p>[詳 細] 計測情報を取得するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class FixtimeMeasScdulIdGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasScdulIdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
          = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasScdulIdGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定時計測スケジュールID情報";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "FixtimeMeasScdulIdGetDAO");

    /**
     * SQLです。
     */
    private static final String SQL =
                    "SELECT "
                    + HINT
                    +   " T.A_TEIJI_SCHE_ID"          // 定時計測スケジュールID
                    +   ", T.A_SCHE_STRT_MDT"         // スケジュール開始日時
                    +   ", T.A_SCHE_EXE"              // スケジュール実行間隔
                    + " FROM"
                    +   " E_TEIIJ_REQ TR"             // 定時計測要求管理
                    +   ", E_TEIIJ_TIME_LINE T"       // 定時計測スケジュール
                    + " WHERE"
                    +   " TR.A_TEIJI_YOUKYU_ID = ?"
                    +   " AND"
                    +   " T.A_TEIJI_SCHE_ID = TR.A_TEIJI_SCHE_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasScdulIdGetDAO(String userId) {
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        FixtimeMeasScdulIdGetBO condBO = (FixtimeMeasScdulIdGetBO)bo;

        ps.setLong(1, condBO.getTeijiYoukyuId());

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
            FixtimeMeasScdulIdGetBO record = new FixtimeMeasScdulIdGetBO();
            record.setTeijiScheId(rs.getLong("A_TEIJI_SCHE_ID"));
            record.setScheStrtMdt(rs.getTimestamp("A_SCHE_STRT_MDT"));
            record.setScheExe(rs.getInt("A_SCHE_EXE"));
            list.add(record);
        }

        return list;
    }

}

/*
 * $Log: FixtimeMeasScdulIdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
