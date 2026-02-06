package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setuptermcompose;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouKbnConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setuptermcompose.SetupTermComposeBO;

/**
 * <p>[概 要] 現在の端末構成設定を取得するための DAO です。</p>
 * <p>[詳 細] 監視警報区分テーブルから現在の登録内容を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0155MA 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/09/12 重井 真 初版
 */
public final class SelectSetupTermComposeSnapGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupTermComposeSnapGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_TERM_COMPOSE_SNAP_GET_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "SelectSetupTermComposeSnapGetDAO");

    /**
     * この DAO で実行する SQL 文です。
     */
    private static final String SQL
        = "SELECT "
        + HINT + " "
        + "A_TERM_ID, "
        + "MAX("
            + "CASE "
            + "WHEN A_KEIHOU_KBN = " + KeihouKbnConstants.TROUBLE + " "
            + "AND A_KEIHO_KAKUNIN_FLG = " + KeihoKakuninFlgConstants.FLAG_ON + " "
            + "THEN " + KeihoKakuninFlgConstants.FLAG_ON + " "
            + "ELSE " + KeihoKakuninFlgConstants.FLAG_OFF + " "
            + "END"
        + ") TROUBLE, "
        + "MAX("
            + "CASE "
            + "WHEN A_KEIHOU_KBN = " + KeihouKbnConstants.POWER_FAILURE + " "
            + "AND A_KEIHO_KAKUNIN_FLG = " + KeihoKakuninFlgConstants.FLAG_ON + " "
            + "THEN " + KeihoKakuninFlgConstants.FLAG_ON + " "
            + "ELSE " + KeihoKakuninFlgConstants.FLAG_OFF + " "
            + "END"
        + ") POWER_FAILURE, "
        + "MAX("
            + "CASE "
            + "WHEN A_KEIHOU_KBN = " + KeihouKbnConstants.COMM_TROUBLE + " "
            + "AND A_KEIHO_KAKUNIN_FLG = " + KeihoKakuninFlgConstants.FLAG_ON + " "
            + "THEN " + KeihoKakuninFlgConstants.FLAG_ON + " "
            + "ELSE " + KeihoKakuninFlgConstants.FLAG_OFF + " "
            + "END"
        + ") COMM_TROUBLE "
        + "FROM "
        + "E_KNS_KEI_KBN "
        + "WHERE "
        + "A_KANSIP_CD = ? "
        + "AND "
        + "A_TERM_GID = ? "
        + "GROUP BY "
        + "A_TERM_ID "
        + "ORDER BY "
        + "A_TERM_ID ASC";

    /**
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectSetupTermComposeSnapGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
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
    protected PreparedStatement setParameter(
        PreparedStatement ps,
        IBusinessObject bo
    )   throws SQLException
    {

        SetupTermComposeBO param = (SetupTermComposeBO)bo;
        int index = 1;

        ps.setString(index++, param.getMonitorPatternCd());
        ps.setLong(index++, param.getTermGroupId());

        return ps;

    }

    /**
     * <p>[概 要] SQL 実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List result = new ArrayList();

        while (rs.next()) {
            SetupTermComposeBO row = new SetupTermComposeBO();
            row.setTermManageId(rs.getString("A_TERM_ID"));
            row.setAlarmKindCdTrbl(rs.getInt("TROUBLE"));
            row.setAlarmKindCdPowerfail(rs.getInt("POWER_FAILURE"));
            row.setAlarmKindCdCommTrbl(rs.getInt("COMM_TROUBLE"));
            result.add(row);
        }

        return result;

    }

}

/*
 * $Log: SelectSetupTermComposeSnapGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
