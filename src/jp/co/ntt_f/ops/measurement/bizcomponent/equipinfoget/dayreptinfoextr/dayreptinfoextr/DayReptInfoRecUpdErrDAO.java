package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.dayreptinfoextr;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 日報情報記録エラー更新永続化クラスです。</p>
 * <p>[詳 細] 日報情報記録をエラー更新するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/14 CWK2-0081PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 */
final class DayReptInfoRecUpdErrDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: DayReptInfoRecUpdErrDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(DayReptInfoRecUpdErrDAO.class);

    /**
     * 日報情報記録エラー更新永続化クラスの実行処理名です。
     */
    private static final String FUNCTION_NAME = "日報情報記録エラー更新処理";

    /**
     * ヒント句（LOCK）です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("", "DayReptInfoRecUpdErrDAO");

    /**
     * ヒント句（更新）です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("", "DayReptInfoRecUpdErrDAO");

    /**
     * WHERE句です。
     */
    private static final String WHERE = " WHERE"
                        + " A_NIPPO_SAKUIN_ID IN"
                        + " ("
                        + "  SELECT"
                        + "  A_NIPPO_SAKUIN_ID "
                        + "  FROM E_NIP_GEP_IDX"
                        + "  WHERE"
                        + "  ("
                        + "   A_SOTI_ID"
                        + "   , A_KEISOKU_NO"
                        + "   , A_REC_TIMESTAMP"
                        + "  ) IN ("
                        + "   SELECT"
                        + "    A_SOTI_ID"
                        + "    , A_KEISOKU_NO"
                        + "    , MAX(A_REC_TIMESTAMP)"
                        + "   FROM E_NIP_GEP_IDX"
                        + "   WHERE"
                        + "    A_SOTI_ID = ? "
                        + "   AND A_KEISOKU_NO = ?"
                        + "   GROUP BY A_SOTI_ID"
                        + "    , A_KEISOKU_NO"
                        + "  )"
                        + " )"
                        + " AND TO_CHAR(A_KEISOKU_DT, 'YYYYMMDD') = ?";

    /**
     * LOCK用のSQL文です。
     */
    private static final String LOCK_SQL = "SELECT"
                        + HINT_LOCK
                        + " A_NIPPO_KIROKU_ID"
                        + " FROM"
                        + " E_NIPPO"
                        + WHERE
                        + " FOR UPDATE";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public DayReptInfoRecUpdErrDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);
    }


    /**
     * <p>[概 要] 日報情報記録情報テーブルロック用のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createLockSql(IBusinessObject bo) {

        return LOCK_SQL;
    }

    /**
     * <p>[概 要] 日報情報記録情報をエラー更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索条件オブジェクト
     * @return 検索結果
     */
    public String createSql(IBusinessObject bo) {

        int hour = ((DayReptInfoRecErrUpdBO) bo).getClockInfoHour();

        StringBuffer sql = new StringBuffer();

        sql.append("UPDATE");
        sql.append(HINT_UPD);
        sql.append(" E_NIPPO");
        sql.append(" SET ");
        sql.append(DayReptInfoExtrConstants.NIPPO_TERM_ARRAY[hour][1]);
        sql.append(" = ?");
        sql.append(", A_REC_TIMESTAMP = SYSDATE");
        sql.append(", A_REC_UPDATE_ID = ?");
        sql.append(WHERE);

        return sql.toString();
    }


    /**
     * <p>[概 要] テーブルロック用のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter(PreparedStatement ps, IBusinessObject bo)
                                                            throws SQLException {

        DayReptInfoRecErrUpdBO errUpdBo = (DayReptInfoRecErrUpdBO) bo;
        int index = 0;
        ps.setString(++index, errUpdBo.getSotiId());            // 監視装置ID
        ps.setInt(++index, errUpdBo.getKeisokuNo());            // 計測端子番号
        ps.setString(++index, errUpdBo.getClockInfoDate());     // 計測日

        return ps;
    }

    /**
     * <p>[概 要] 更新のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                                                            throws SQLException {

        DayReptInfoRecErrUpdBO errUpdBo = (DayReptInfoRecErrUpdBO) bo;
        int index = 0;
        ps.setInt(++index, errUpdBo.getKeisokuErrCd());     // 計測値エラーコード
        ps.setString(++index, errUpdBo.getRecUpdateId());   // レコード更新者
        ps.setString(++index, errUpdBo.getSotiId());        // 監視装置ID
        ps.setInt(++index, errUpdBo.getKeisokuNo());        // 計測端子番号
        ps.setString(++index, errUpdBo.getClockInfoDate()); // 計測日

        return ps;
    }
}
/*
 * $Log: DayReptInfoRecUpdErrDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
