package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokyuPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] SNMP定時計測端子排他取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/6/6 CWK2-0295SI4 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

final class FixtimeMeasTermLockSNMPDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasTermLockSNMPDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "FixtimeMeasTermLockSNMPDAO");

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SNMP定時計測端子排他取得クラス";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public FixtimeMeasTermLockSNMPDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);

    }

    /**
     * <p>[概 要] 実行するSQLを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 作成されたSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ").append(HINT);
        sb.append    (" TANSI.A_TEIJI_KEISOKU_TERM_ID");
        sb.append(" FROM");
        sb.append    (" E_TEIIJ_TIME_LINE TIME,");
        sb.append    (" E_TEIIJ_TIME_LINE_S TIMES,");
        sb.append    (" E_TEIJI_TANSI TANSI");
        sb.append(" WHERE");
        sb.append    (" TIMES.A_SOTI_ID = ?");
        sb.append    (" AND");
        sb.append    (" TIMES.A_YOKYU_POS_FLG = ").append(YokyuPosFlgConstants.ADD);
        sb.append    (" AND");
        sb.append    (" TIME.A_TEIJI_SCHE_ID = TIMES.A_TEIJI_SCHE_ID");
        sb.append    (" AND");
        sb.append    (" TIME.A_STATUS = ").append(StatusFlgConstants.MID);
        sb.append    (" AND");
        sb.append    (" TANSI.A_TEIJI_SCHE_ID = TIMES.A_TEIJI_SCHE_ID");
        sb.append    (" AND");
        sb.append    (" TANSI.A_SOTI_ID = TIMES.A_SOTI_ID");
        sb.append(" FOR UPDATE");

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLにパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps 値を設定するプリペアドステートメント
     * @param bo 値を格納しているビジネスオブジェクト
     * @return 値が設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {

        FixtimeMeasTermLockBO parBo = (FixtimeMeasTermLockBO)bo;

        ps.setString(1, (String)parBo.getSotiIdList().get(0));
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 取得結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        List list = new ArrayList();

        while (rs.next()) {
            list.add(new Long(rs.getLong("A_TEIJI_KEISOKU_TERM_ID")));
        }

        return list;
    }

}
/*
 * $Log: FixtimeMeasTermLockSNMPDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
