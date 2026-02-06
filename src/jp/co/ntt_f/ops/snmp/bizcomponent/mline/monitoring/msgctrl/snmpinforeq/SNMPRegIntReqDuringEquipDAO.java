package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinforeq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＳＮＭＰ管理対象装置(定期取得要求中装置のみ)の検索クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/07/12 CWK2-0038 PT2 対応により追加。
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 */
public class SNMPRegIntReqDuringEquipDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPRegIntReqDuringEquipDAO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ管理対象装置(定期取得要求中装置のみ)検索";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
            "USE_NL(E_SNMP_MED,E_SOTI) INDEX(E_SERVER E_SERVER_U1)"
            + " INDEX(E_SNMP_MED E_SNMP_MED_U2)", "SNMPRegIntReqDuringEquipDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        " SELECT " + HINT
        + "  E_SNMP_MED.A_SOTI_ID, "
        + "  E_SOTI.A_IP_ADDRESS "
        + " FROM "
        + "   E_SERVER "
        + "     INNER JOIN E_SNMP_MED ON"
        + "        (E_SNMP_MED.A_SERVERM_ID = E_SERVER.A_SERVERM_ID )"
        + "     INNER JOIN E_SOTI ON"
        + "        (E_SOTI.A_SOTI_ID IN "
        + "                (SELECT E_TEIIJ_TIME_LINE_S.A_SOTI_ID FROM "
        + "                 E_TEIIJ_TIME_LINE "
        + "                 INNER JOIN E_TEIIJ_TIME_LINE_S ON"
        + "                 (E_TEIIJ_TIME_LINE.A_TEIJI_SCHE_ID = E_TEIIJ_TIME_LINE_S.A_TEIJI_SCHE_ID )"
        + "                 WHERE E_TEIIJ_TIME_LINE.A_STATUS = " + StatusFlgConstants.MID
        + "                 AND E_TEIIJ_TIME_LINE.A_SCHE_EXE = 30"
        + "                 AND E_TEIIJ_TIME_LINE.A_SCHE_END_MDT >= SYSDATE)"
        + "         AND"
        + "         E_SOTI.A_SOTI_ID = E_SNMP_MED.A_SOTI_ID"
        + "         AND"
        + "         E_SOTI.A_GENYOU_FLG =" + GenyouFlgConstants.FLAG_ON + ")"
        + " WHERE E_SERVER.A_IP_ADDRESS = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SNMPRegIntReqDuringEquipDAO() {
        super (FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SNMPRegIntReqDuringEquipDAO(String newUserId) {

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
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {
        SNMPManageTargetEquipSrchBO selectBO = (SNMPManageTargetEquipSrchBO)bo;

        ps.setString(1, selectBO.getIpAddress());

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
            SNMPManageTargetEquipSrchBO row = new SNMPManageTargetEquipSrchBO();

            row.setSotiId(rsW.getString("A_SOTI_ID"));
            row.setIpAddress(rsW.getString("A_IP_ADDRESS"));

            lst.add(row);
        }

        return lst;
    }

}
