package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;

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
 * <p>[履 歴] 2005/11/17 CWK2-0264 対応。
 *            2008/01/11 v3_2-35 変更。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 * @author 2008/01/11 李 哲換 v3_2-35 変更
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
    //v3_2-35 修正開始
    //private static final String HINT = DBUtil.createSelHint(
    //        "USE_NL(E_SOTI,E_KIKIBILL,E_SITEN,E_EIGYO,E_SC,E_SISNKAI_A,E_SISNKAI_B,E_STFOOR,E_SISNJGSH)"
    //        + " INDEX(E_SOTI E_SOTI_N13) INDEX(E_STFOOR E_STFOOR_P) INDEX(E_SISNKAI_A E_SISNKAI_N2)"
    //        + " INDEX(E_SISNKAI_B E_SISNKAI_N2) INDEX(E_KIKIBILL E_KIKIBILL_N1)"
    //        + " INDEX(E_SITEN E_SITEN_N1) INDEX(E_EIGYO E_EIGYO_N1) INDEX(E_SC E_SC_N1)"
    //        + " INDEX(E_SISNJGSH E_SISNJGSH_N1)", "EquipInfoGetDAO");
    private static final String HINT = DBUtil.createSelHint(
            "LEADING(E_SOTI) "
            + "INDEX(E_SOTI E_SOTI_N13) "
            + "INDEX(E_STFOOR E_STFOOR_P) "
            + "INDEX(E_SISNKAI_A E_SISNKAI_N2) "
            + "INDEX(E_SISNKAI_B E_SISNKAI_N2) "
            + "INDEX(E_KIKIBILL E_KIKIBILL_N1) "
            + "INDEX(E_SITEN E_SITEN_N1) "
            + "INDEX(E_EIGYO E_EIGYO_N1) "
            + "INDEX(E_SC E_SC_N1) "
            + "INDEX(E_SISNJGSH E_SISNJGSH_N1) "
            + "USE_NL(E_KIKIBILL,E_SITEN,E_EIGYO,E_SC,E_SISNKAI_A,E_SISNKAI_B,E_STFOOR,E_SISNJGSH)", "EquipInfoGetDAO");
    //v3_2-35 修正終了
    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

    " SELECT " + HINT
    + "     E_SOTI.A_SOTI_ID,"
    + "     E_SOTI.A_KSOUCHI_RID,"
    + "     E_SOTI.A_SITEN_CD,"
    + "     E_SOTI.A_EIGYO_CD,"
    + "     E_SOTI.A_SC_CD,"
    + "     E_SOTI.A_BILL_ID,"
    + "     E_SOTI.A_FLOOR_CD,"
    + "     E_SOTI.A_SISNKAI_CD,"
    + "     E_SOTI.A_SISNJGHB_CD,"
    + "     E_SOTI.A_SISNJGBU_CD,"
    + "     E_SOTI.A_SISNJGSH_CD,"
    + "     E_SOTI.A_SINSETU_FLG,"

    // ユニット数取得日時＝ＮＵＬＬの場合、ユニット数＝ＮＵＬＬ
    // ユニット数取得日時≠ＮＵＬＬの場合、監視装置のユニット数
    + "     DECODE(E_SOTI.A_UNIT_SYU_MDT, NULL, NULL, E_SOTI.A_UNIT_SU) A_UNIT_SU,"    // ユニット数

    + "     E_KIKIBILL.A_BILL_RID,"
    + "     E_KIKIBILL.A_BLRANK_CD,"
    //v3_2-35 追加行
    + "     E_KIKIBILL.A_SISNKAI_CD AS BILL_SISNKAI_CD,"    // 資産管理会社ＣＤ（ビル）
    + "     E_SITEN.A_SITEN_RID,"
    + "     E_EIGYO.A_EIGYO_RID,"
    + "     E_SC.A_SC_RID,"
    + "     E_SISNKAI_A.A_SISNKAI_RID as A_SISNKAI_RID_A,"
    + "     E_SISNKAI_B.A_SISNKAI_RID as A_SISNKAI_RID_B,"
    + "     E_STFOOR.A_FLOOR_NM,"
    + "     E_SISNJGSH.A_SISNJGSH_RID"
    + " FROM"
    + "     E_SOTI"
    + "     LEFT JOIN E_KIKIBILL ON"
    + "         (E_KIKIBILL.A_BILL_ID = E_SOTI.A_BILL_ID and "
    + "         E_KIKIBILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
    + "     LEFT JOIN E_EIGYO ON"
    + "         (E_EIGYO.A_EIGYO_CD = E_SOTI.A_EIGYO_CD and "
    + "         E_EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
    + "     LEFT JOIN E_SC ON"
    + "         (E_SC.A_SC_CD = E_SOTI.A_SC_CD and "
    + "         E_SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
    + "     LEFT JOIN E_SITEN ON"
    + "         (E_SITEN.A_SITEN_CD = E_SOTI.A_SITEN_CD and "
    + "         E_SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
    + "     INNER JOIN E_STFOOR ON"
    + "         (E_STFOOR.A_FLOOR_CD = E_SOTI.A_FLOOR_CD)"
    + "     INNER JOIN E_SISNKAI E_SISNKAI_A ON"
    + "         (E_SISNKAI_A.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD and "
    + "         E_SISNKAI_A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
    + "     INNER JOIN E_SISNJGSH ON"
    + "         (E_SISNJGSH.A_SISNJGSH_CD = E_SOTI.A_SISNJGSH_CD and "
    + "         E_SISNJGSH.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
    + "     LEFT JOIN E_SISNKAI E_SISNKAI_B ON"
    + "         (E_SISNKAI_B.A_SISNKAI_CD = E_KIKIBILL.A_SISNKAI_CD and "
    + "         E_SISNKAI_B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
    + " WHERE"
    + "     E_SOTI.A_SOTI_ID = ? and "
    + "     E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;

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
            EquipInfoGetBO row = new EquipInfoGetBO();

            row.setSotiId(rsW.getString("A_SOTI_ID")); // 監視装置ID
            row.setKsouchiRid(rsW.getLongNull("A_KSOUCHI_RID")); // 監視装置履歴ID
            row.setSitenCd(rsW.getShortNull("A_SITEN_CD")); // ブロック支店CD
            row.setEigyoCd(rsW.getShortNull("A_EIGYO_CD")); // 県域支店CD
            row.setScCd(rsW.getShortNull("A_SC_CD")); // サービスセンタCD
            row.setBillId(rsW.getString("A_BILL_ID")); // ビルID
            row.setFloorCd(rsW.getShortNull("A_FLOOR_CD")); // 設置フロアCD
            row.setSisnkaiCd(rsW.getShortNull("A_SISNKAI_CD")); // 資産管理会社CD
            row.setSisnjghbCd(rsW.getShortNull("A_SISNJGHB_CD")); // 資産管理事業本部CD
            row.setSisnjgbuCd(rsW.getShortNull("A_SISNJGBU_CD")); // 資産管理事業部CD
            row.setSisnjgshCd(rsW.getIntNull("A_SISNJGSH_CD")); // 資産管理事業所CD
            row.setSinsetuFlg(rsW.getByteNull("A_SINSETU_FLG")); // 新設中試験モードフラグ
            row.setUnitSu(rsW.getShortNull("A_UNIT_SU")); // ユニット数
            row.setBillRid(rsW.getLongNull("A_BILL_RID")); // ビル履歴ID
            row.setBlrankCd(rsW.getByteNull("A_BLRANK_CD")); // ビルランクCD
            row.setSitenRid(rsW.getLongNull("A_SITEN_RID")); // ブロック支店履歴ID
            row.setEigyoRid(rsW.getLongNull("A_EIGYO_RID")); // 県域支店履歴ID
            row.setScRid(rsW.getLongNull("A_SC_RID")); // サービスセンタ履歴ID
            row.setSisnkaiRidA(rsW.getLongNull("A_SISNKAI_RID_A")); // 資産管理会社履歴ID
            row.setSisnkaiRidB(rsW.getLongNull("A_SISNKAI_RID_B")); // 資産管理会社履歴ID
            row.setFloorNm(rsW.getString("A_FLOOR_NM")); // 設置フロア名称
            row.setSisnjgshRid(rsW.getLongNull("A_SISNJGSH_RID")); // 資産管理事業所履歴ID
            //v3_2-35 追加行
            row.setSisnkaiBillCd(rsW.getShortNull("BILL_SISNKAI_CD")); // 資産管理会社ＣＤ（ビル）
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
