package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.alarmreevaluation;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;

/**
 * <p>[概 要] 発生中警報、地気取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/13 CWK2-0034MA 対応のため追加</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 */
public class UdgenAlarmChikiGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UdgenAlarmChikiGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中警報、地気取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "UdgenAlarmChikiGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
          "SELECT " + HINT + " "
        +     "KHO.A_BILL_ID, "     // 発生中警報・ビルID
        +     "KHO.A_KHATU_DT, "    // 発生中警報・警報発生日時
        +     "CHI.A_CHIKI_ID, "    // 地気・地気ID
        +     "CHI.A_TM1_VALUE, "   // 地気・時間しきい値１設定値
        +     "CHI.A_TM2_VALUE "    // 地気・時間しきい値２設定値
        + "FROM "
        +     "E_KEIHO KHO, "
        +     "E_CHIKI CHI "
        + "WHERE "
        +     "KHO.A_XFER_ID       = CHI.A_XFER_ID "
        + "AND KHO.A_SOTI_ID       = CHI.A_SOTI_ID "
        + "AND KHO.A_KEIHOU_CD     = CHI.A_KEIHOU_CD "
        + "AND CHI.A_XFER_ID       = ? "
        + "AND CHI.A_SOTI_ID       = ? "
        + "AND CHI.A_KEIHOU_CD     = ? "
        + "AND KHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UdgenAlarmChikiGetDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public UdgenAlarmChikiGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * SQL文を作成します。
     * @param bo 検索条件オブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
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
        UdgenAlarmChikiGetBO reqBo = (UdgenAlarmChikiGetBO)bo;

        int index = 0;
        ps.setString(++index, reqBo.getXferId());
        ps.setString(++index, reqBo.getSotiId());
        ps.setInt   (++index, reqBo.getKeihouCd());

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
        ResultSetWrap rsw = new ResultSetWrap(rs);

        List list = new ArrayList();
        while (rsw.next()) {
            // 検索結果を取得しリストに追加
            TimeThrhldAlarmAddBO tmp = new TimeThrhldAlarmAddBO();
            tmp.setBillId(rsw.getString("A_BILL_ID"));
            tmp.setChikiId(rsw.getString("A_CHIKI_ID"));
            tmp.setKhaDt(rsw.getTimestamp("A_KHATU_DT"));
            tmp.setTm1Value(rsw.getIntNull("A_TM1_VALUE"));
            tmp.setTm2Value(rsw.getIntNull("A_TM2_VALUE"));

            list.add(tmp);
        }
        return list;
    }
}

/*
 * $Log: UdgenAlarmChikiGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
