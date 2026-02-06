package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokyuPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測値通信異常定時スケジュールID取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/01 CWK2-0223PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 廣瀬 直之
 */
final class FixtimeMeasValCommTrblGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasValCommTrblGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHint
        ("INDEX(E_TEIIJ_TIME_LINE E_TEIIJ_TIME_LINE_P) USE_NL(E_TEIIJ_TIME_LINE)", "FixtimeMeasValCommTrblGetDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "定時計測値通信異常定時スケジュールID取得";

    /**
     * SQL(STEP1：センタ接続装置IDより定時計測スケジュールIDを特定)です。
     */
    private static final String SQL_STEP1_CENTER =
                    "SELECT "
                    + HINT_SEL
                    + " A_TEIJI_SCHE_ID"
                    + " FROM E_TEIIJ_TIME_LINE"
                    + " WHERE A_STATUS = ?"
                    + " AND A_TEIJI_SCHE_ID IN"
                    +   " (SELECT /*+ ORDERED INDEX(E_TEIIJ_TIME_LINE_S E_TEIIJ_TIME_LINE_S_N2)"
                    +   " USE_NL(E_TEIIJ_TIME_LINE_S) xNO_UNNEST */"
                    +   " A_TEIJI_SCHE_ID"
                    +   " FROM E_TEIIJ_TIME_LINE_S"
                    +   " WHERE (A_SOTI_ID, A_YOKYU_POS_FLG) IN"
                    +     " (SELECT /*+ INDEX(E_SOTI E_SOTI_N14) */"
                    +     " A_SOTI_ID, ?"
                    +     " FROM E_SOTI"
                    +     " WHERE (A_GENYOU_FLG, A_XFER_ID) IN"
                    +       " (SELECT /*+ INDEX(E_XFER E_XFER_N4) */"
                    +       " ?, A_XFER_ID"
                    +       " FROM E_XFER"
                    +       " WHERE A_GENYOU_FLG = ?"
                    +       " AND A_CENTER_DIV_ID = ?"
                    +       " GROUP BY A_XFER_ID"
                    +       ")"
                    +     " GROUP BY A_SOTI_ID"
                    +     ")"
                    +   " GROUP BY A_TEIJI_SCHE_ID"
                    +   ")"
                    + " GROUP BY A_TEIJI_SCHE_ID";

    /**
     * SQL(STEP1：監視装置IDより定時計測スケジュールIDを特定)です。
     */
    private static final String SQL_STEP1_SOTI =
                    "SELECT "
                    + HINT_SEL
                    + " DISTINCT TEIJI_S.A_TEIJI_SCHE_ID"
                    + " FROM E_TEIIJ_TIME_LINE_S TEIJI_S, E_TEIIJ_TIME_LINE TEIJI"
                    + " WHERE TEIJI_S.A_SOTI_ID = ?"
                    + " AND TEIJI_S.A_YOKYU_POS_FLG = ?"
                    + " AND TEIJI.A_TEIJI_SCHE_ID = TEIJI_S.A_TEIJI_SCHE_ID"
                    + " AND TEIJI.A_STATUS = ?";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasValCommTrblGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        FixtimeMeasValCommTrblEntryBO paramBo = (FixtimeMeasValCommTrblEntryBO) bo;
        String sql;
        if (paramBo.getCenterDivId() != null) {
            sql = SQL_STEP1_CENTER;
        } else {
            sql = SQL_STEP1_SOTI;
        }
        return sql;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {
        FixtimeMeasValCommTrblEntryBO paramBo = (FixtimeMeasValCommTrblEntryBO) bo;

        int index = 0;
        // WHERE文
        if (paramBo.getCenterDivId() != null) {
            // センタ接続装置IDからスケジュールIDを特定
            ps.setInt(++index, StatusFlgConstants.MID);
            ps.setInt(++index, YokyuPosFlgConstants.ADD);
            ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
            ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
            ps.setString(++index, paramBo.getCenterDivId());
        } else {
            // 監視装置IDからスケジュールIDを特定
            ps.setString(++index, paramBo.getSotiId());
            ps.setInt(++index, YokyuPosFlgConstants.ADD);
            ps.setInt(++index, StatusFlgConstants.MID);
        }

        return ps;
    }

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

                FixtimeMeasValCommTrblEntryBO rec = new FixtimeMeasValCommTrblEntryBO();

                rec.setTeijiScheId(rs.getLong("A_TEIJI_SCHE_ID")); //定時計測スケジュールID

                list.add(rec);
            }
        }
        return list;
    }
}

/*
 * $Log: FixtimeMeasValCommTrblGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */