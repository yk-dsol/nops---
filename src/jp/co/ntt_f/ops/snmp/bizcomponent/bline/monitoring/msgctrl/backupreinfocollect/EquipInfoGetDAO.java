package jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect;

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
 * <p>[概 要] 装置情報取得クラスです。</p>
 * <p>[詳 細] 検索キー(監視装置ＩＤ:sotiId)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/27 CWK2-0294 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class EquipInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
            "USE_NL(E_KANNIRE,E_SISNKAI,E_STFOOR,E_SISNJGSH,E_SC,E_SITEN,E_EIGYO,E_KIKIBILL)"
            + " INDEX(E_KANNIRE E_KANNIRE_N1) INDEX(E_SISNKAI E_SISNKAI_N2) INDEX(E_STFOOR E_STFOOR_P)"
            + " INDEX(E_SISNJGSH E_SISNJGSH_N1) INDEX(E_SC E_SC_N1) INDEX(E_SITEN E_SITEN_N1)"
            + " INDEX(E_EIGYO E_EIGYO_N1) INDEX(E_KIKIBILL E_KIKIBILL_N1)", "EquipInfoGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

    " SELECT " + HINT
    + "     E_KANNIRE.A_KANNIRE_ID,"
    + "     E_KANNIRE.A_KANNIRE_RID,"
    + "     E_KANNIRE.A_BILL_ID,"
    + "     E_KANNIRE.A_FLOOR_CD,"
    + "     E_KANNIRE.A_SISNKAI_CD,"
    + "     E_KANNIRE.A_SISNJGHB_CD,"
    + "     E_KANNIRE.A_SISNJGBU_CD,"
    + "     E_KANNIRE.A_SISNJGSH_CD,"
    + "     E_KIKIBILL.A_BILL_RID,"
    + "     E_KIKIBILL.A_BLRANK_CD,"
    + "     E_KIKIBILL.A_SITEN_CD,"
    + "     E_KIKIBILL.A_EIGYO_CD,"
    + "     E_KIKIBILL.A_SC_CD,"
    + "     E_SITEN.A_SITEN_RID,"
    + "     E_EIGYO.A_EIGYO_RID,"
    + "     E_SC.A_SC_RID,"
    + "     E_SISNKAI_A.A_SISNKAI_RID as A_SISNKAI_A_RID,"
    + "     E_SISNKAI_B.A_SISNKAI_RID as A_SISNKAI_B_RID,"
    + "     E_STFOOR.A_FLOOR_NM,"
    + "     E_SISNJGSH.A_SISNJGSH_RID"
    + " FROM"
    + "     E_KANNIRE"
    + "         INNER JOIN E_STFOOR ON"
    + "             (E_STFOOR.A_FLOOR_CD = E_KANNIRE.A_FLOOR_CD)"
    + "         INNER JOIN E_SISNKAI E_SISNKAI_A ON"
    + "             (E_SISNKAI_A.A_SISNKAI_CD = E_KANNIRE.A_SISNKAI_CD and"
    + "                 E_SISNKAI_A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
    + "         INNER JOIN E_SISNJGSH ON"
    + "             (E_SISNJGSH.A_SISNJGSH_CD = E_KANNIRE.A_SISNJGSH_CD and"
    + "                 E_SISNJGSH.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
    + "         LEFT JOIN E_KIKIBILL ON"
    + "             (E_KIKIBILL.A_BILL_ID = E_KANNIRE.A_BILL_ID and"
    + "                 E_KIKIBILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
    + "         LEFT JOIN E_EIGYO ON"
    + "             (E_EIGYO.A_EIGYO_CD = E_KIKIBILL.A_EIGYO_CD and"
    + "                 E_EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
    + "         LEFT JOIN E_SC ON"
    + "             (E_SC.A_SC_CD = E_KIKIBILL.A_SC_CD and"
    + "                 E_SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
    + "         LEFT JOIN E_SITEN ON"
    + "             (E_SITEN.A_SITEN_CD = E_KIKIBILL.A_SITEN_CD and"
    + "                 E_SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
    + "         LEFT JOIN E_SISNKAI E_SISNKAI_B ON"
    + "             (E_SISNKAI_B.A_SISNKAI_CD = E_KIKIBILL.A_SISNKAI_CD and"
    + "                 E_SISNKAI_B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
    + " WHERE"
    + "     E_KANNIRE.A_KANNIRE_ID = ? and"
    + "     E_KANNIRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public EquipInfoGetDAO(String newUserId) {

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

        EquipInfoGetBO selectBO = (EquipInfoGetBO)bo;

        ps.setString(1, selectBO.getKannireId());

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
            EquipInfoGetBO row = new EquipInfoGetBO();
            row.setKannireId(rsW.getString("A_KANNIRE_ID")); // 簡易REID
            row.setKannireRid(rsW.getLong("A_KANNIRE_RID")); // 簡易RE履歴ID
            row.setBillId(rsW.getString("A_BILL_ID")); // ビルID
            row.setFloorCd(rsW.getShort("A_FLOOR_CD")); // 設置フロアCD
            row.setSisnkaiCd(rsW.getShort("A_SISNKAI_CD")); // 資産管理会社CD
            row.setSisnjghbCd(rsW.getShort("A_SISNJGHB_CD")); // 資産管理事業本部CD
            row.setSisnjgbuCd(rsW.getShort("A_SISNJGBU_CD")); // 資産管理事業部CD
            row.setSisnjgshCd(rsW.getInt("A_SISNJGSH_CD")); // 資産管理事業所CD
            row.setBillRid(rsW.getLong("A_BILL_RID")); // ビル履歴ID
            row.setBlrankCd(rsW.getByte("A_BLRANK_CD")); // ビルランクCD
            row.setSitenCd(rsW.getShort("A_SITEN_CD")); // ブロック支店CD
            row.setEigyoCd(rsW.getShort("A_EIGYO_CD")); // 県域支店CD
            row.setScCd(rsW.getShort("A_SC_CD")); // サービスセンタCD
            row.setSitenRid(rsW.getLong("A_SITEN_RID")); // ブロック支店履歴ID
            row.setEigyoRid(rsW.getLong("A_EIGYO_RID")); // 県域支店履歴ID
            row.setScRid(rsW.getLong("A_SC_RID")); // サービスセンタ履歴ID
            row.setSisnkaiARid(rsW.getLong("A_SISNKAI_A_RID")); // 資産管理会社履歴ID
            row.setSisnkaiBRid(rsW.getLong("A_SISNKAI_B_RID")); // 資産管理会社履歴ID
            row.setFloorNm(rsW.getString("A_FLOOR_NM")); // 設置フロア名称
            row.setSisnjgshRid(rsW.getLong("A_SISNJGSH_RID")); // 資産管理事業所履歴ID
            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: EquipInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
