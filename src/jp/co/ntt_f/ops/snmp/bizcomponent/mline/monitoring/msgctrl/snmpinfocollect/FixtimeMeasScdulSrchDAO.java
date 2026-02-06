package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
/**
 * <p>[概 要] 定時計測スケジュール検索クラスです。</p>
 * <p>[詳 細] 検索キー(監視装置ＩＤ:sotiId)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/17 CWK2-0276 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class FixtimeMeasScdulSrchDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasScdulSrchDAO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定時計測スケジュール検索";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
            "USE_NL(E_TEIIJ_TIME_LINE_S E_TEIIJ_TIME_LINE)"
            + " INDEX(E_TEIIJ_TIME_LINE_S E_TEIIJ_TIME_LINE_S_N2)"
            + " INDEX(E_TEIIJ_TIME_LINE E_TEIIJ_TIME_LINE_P)",
            "FixtimeMeasScdulSrchDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
    " SELECT " + HINT
    + "     A_SCHE_STRT_MDT,"
    + "     A_SCHE_EXE"
    + " FROM"
    + "     E_TEIIJ_TIME_LINE_S      "
    + "     INNER JOIN E_TEIIJ_TIME_LINE ON"
    + "         (E_TEIIJ_TIME_LINE.A_TEIJI_SCHE_ID = E_TEIIJ_TIME_LINE_S.A_TEIJI_SCHE_ID"
    + "          and E_TEIIJ_TIME_LINE.A_STATUS = " + StatusFlgConstants.MID
    + "          and E_TEIIJ_TIME_LINE.A_SCHE_END_MDT >= SYSDATE)"
    + " WHERE"
    + "     E_TEIIJ_TIME_LINE_S.A_SOTI_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public FixtimeMeasScdulSrchDAO(String newUserId) {

        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        FixtimeMeasScdulSrchBO selectBO = (FixtimeMeasScdulSrchBO)bo;

        ps.setString(1, selectBO.getSotiId().toString());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {
            FixtimeMeasScdulSrchBO row = new FixtimeMeasScdulSrchBO();

            row.setScheStrtMdt(rsW.getTimestamp("A_SCHE_STRT_MDT")); // スケジュール開始日時
            row.setScheExe(rsW.getShort("A_SCHE_EXE")); // スケジュール実行間隔
            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: FixtimeMeasScdulSrchDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
