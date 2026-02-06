package jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinforeq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易ＲＥ対象装置の検索クラスです。</p>
 * <p>[詳 細] 検索キー(ＩＰアドレス:ipAddress)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/27 CWK2-0306 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class BackupRETargetEquipSrchDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BackupRETargetEquipSrchDAO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易ＲＥ対象装置検索";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
            "USE_NL(E_SERVER,E_BLINE_MED,E_KANNIRE) INDEX(E_KANNIRE E_KANNIRE_N1)"
            + " INDEX(E_BLINE_MED E_BLINE_MED_N1)", "BackupRETargetEquipSrchDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        " SELECT " + HINT
        + "     E_BLINE_MED.A_KANNIRE_ID,"
        + "     E_KANNIRE.A_IP_ADDRESS"
        + " FROM"
        + "     E_SERVER"
        + "     INNER JOIN E_BLINE_MED ON"
        + "         (E_BLINE_MED.A_SERVERM_ID = E_SERVER.A_SERVERM_ID )"
        + "     INNER JOIN E_KANNIRE ON"
        + "         (E_KANNIRE.A_KANNIRE_ID = E_BLINE_MED.A_KANNIRE_ID AND"
        + "         E_KANNIRE.A_GENYOU_FLG =" + GenyouFlgConstants.FLAG_ON + ")"
        + " WHERE E_SERVER.A_IP_ADDRESS = ?"
        + " ORDER BY"
        + "     A_IP_ADDRESS";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public BackupRETargetEquipSrchDAO(String newUserId) {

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

        BackupRETargetEquipSrchBO selectBO = (BackupRETargetEquipSrchBO)bo;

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
            BackupRETargetEquipSrchBO row = new BackupRETargetEquipSrchBO();

            row.setKannireId(rsW.getString("A_KANNIRE_ID"));
            row.setIpAddress(rsW.getString("A_IP_ADDRESS"));

            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: BackupRETargetEquipSrchDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
