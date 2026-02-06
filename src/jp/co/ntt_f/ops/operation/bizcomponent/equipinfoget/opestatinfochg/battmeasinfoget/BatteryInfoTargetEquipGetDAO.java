package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.battmeasinfoget;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 蓄電池計測情報収集対象監視装置取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/01 v3_1-437 新規。</p>
 * <p>[履 歴] 2008/09/03 故障管理ID:0000541 対応。</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/01 野崎 啓史 初版
 * @author 2008/09/03 原口 雅則 故障管理ID:0000541 対応
 */
final class BatteryInfoTargetEquipGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BatteryInfoTargetEquipGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "蓄電池計測情報収集対象監視装置取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(null, "BatteryInfoTargetEquipGetDAO");

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    public BatteryInfoTargetEquipGetDAO(String functionName, String userId) {
        super(functionName, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを生成します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索条件オブジェクト
     * @return 生成したSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append  (HINT);
        sb.append  (" X.A_SOTI_ID,");
        sb.append  (" X.A_IP_ADDRESS,");
        sb.append  (" X.A_EXCL_FLG,");
        sb.append  (" X.NO ");
        sb.append("FROM ");
        sb.append  ("(");
        sb.append  ("SELECT ");
        sb.append    ("/*+ LEADING(A) INDEX(A E_SOTI_N3) INDEX(B E_XFER_N7) INDEX(C E_CENTER_DIV_N1)");
        sb.append      (" INDEX(D E_CENT_TUSIN_N2) USE_NL(B C D E) */");
        sb.append    (" A.A_SOTI_ID, ");
        sb.append    (" C.A_IP_ADDRESS, ");
        sb.append    (" E.A_EXCL_FLG, ");
        sb.append    (" ROW_NUMBER() OVER (PARTITION BY C.A_IP_ADDRESS ORDER BY C.A_IP_ADDRESS) NO ");
        sb.append  ("FROM ");
        sb.append    ("E_SOTI A, ");
        sb.append    ("E_XFER B, ");
        sb.append    ("E_CENTER_DIV C, ");
        sb.append    ("E_CENT_TUSIN D, ");
        sb.append    ("E_SIKENGROUP E ");
        sb.append  ("WHERE ");
        sb.append    ("A.A_SOTIKBN_CD = ").append(SotiKbnCdConstants.BATT_MANAGE_UNIT);
        sb.append    (" AND ");
        sb.append    ("A.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON);
        sb.append    (" AND ");
        sb.append    ("A.A_XFER_ID = B.A_XFER_ID");
        sb.append    (" AND ");
        sb.append    ("B.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON);
        sb.append    (" AND ");
        sb.append    ("B.A_CENTER_DIV_ID = C.A_CENTER_DIV_ID");
        sb.append    (" AND ");
        sb.append    ("C.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON);
        sb.append    (" AND ");
        sb.append    ("C.A_CENTER_DIV_ID = D.A_CENTER_DIV_ID");
        sb.append    (" AND ");
        sb.append    ("D.A_PATH_FLG = ").append(PathFlgConstants.CONNECT);
        sb.append    (" AND ");
        sb.append    ("A.A_SIKENGRP_CD = E.A_SIKENGRP_CD");
        sb.append    (" AND ");
        sb.append    ("NOT EXISTS (");
        // 故障管理ID:0000541 削除開始
        //sb.append      ("SELECT ");
        //sb.append        ("/*+ INDEX(D E_KEIHO_N2) */");
        //sb.append        (" 'x' ");
        //sb.append      ("FROM");
        //sb.append        (" E_KEIHO D ");
        //sb.append      ("WHERE ");
        //sb.append        ("A.A_SOTI_ID = D.A_SOTI_ID");
        //sb.append        (" AND ");
        //sb.append        ("D.A_TIKITANSISBT_CD = ").append(TikiTansiSbtCdConstants.VOLT_STOP);
        //sb.append      (" UNION ");
        // 故障管理ID:0000541 削除終了
        sb.append      ("SELECT ");
        sb.append        ("/*+ INDEX(E E_KEIHOR_N1) */");
        sb.append        (" 'x' ");
        sb.append      ("FROM ");
        sb.append        ("E_KEIHOR E ");
        sb.append      ("WHERE ");
        sb.append        ("A.A_SOTI_ID = E.A_SOTI_ID");
        sb.append        (" AND ");
        sb.append        ("E.A_TIKITANSISBT_CD = ").append(TikiTansiSbtCdConstants.VOLT_STOP);
        sb.append        (" AND ");
        sb.append        ("E.A_HE_HU_FLG = ").append(HeHuFlgConstants.RESTORATION);
        sb.append        (" AND ");
        sb.append        ("E.A_KHAFU_DT >= TO_DATE(?, 'YYYYMMDDHH24MI') - 2");
        sb.append        (" AND ");
        sb.append        ("E.A_KHAFU_DT <= TO_DATE(?, 'YYYYMMDDHH24MI')");
        // 故障管理ID:0000541 削除開始
        //sb.append      (" UNION ");
        //sb.append      ("SELECT ");
        //sb.append        ("/*+ INDEX(F E_BATT_INFO_N1) */");
        //sb.append        (" 'x' ");
        //sb.append      ("FROM ");
        //sb.append        ("E_BATT_INFO_IDX F ");
        //sb.append      ("WHERE ");
        //sb.append        ("TRUNC(F.A_SYU_MDT) > TRUNC(SYSDATE) - ?");
        //sb.append        (" AND ");
        //sb.append        ("A.A_SOTI_ID = F.A_SOTI_ID");
        // 故障管理ID:0000541 削除終了
        sb.append    (")");
        // 故障管理ID:0000541 追加開始
        sb.append    (" AND ");
        sb.append    ("NOT EXISTS (");
        sb.append      ("SELECT ");
        sb.append        ("/*+ INDEX(D E_KEIHO_N2) */");
        sb.append        (" 'x' ");
        sb.append      ("FROM");
        sb.append        (" E_KEIHO D ");
        sb.append      ("WHERE ");
        sb.append        ("A.A_SOTI_ID = D.A_SOTI_ID");
        sb.append        (" AND ");
        sb.append        ("D.A_TIKITANSISBT_CD = ").append(TikiTansiSbtCdConstants.VOLT_STOP);
        sb.append      (" UNION ALL ");
        sb.append      ("SELECT ");
        sb.append        ("/*+ INDEX(F E_BATT_INFO_N1) */");
        sb.append        (" 'x' ");
        sb.append      ("FROM ");
        sb.append        ("E_BATT_INFO_IDX F ");
        sb.append      ("WHERE ");
        sb.append        ("TRUNC(F.A_SYU_MDT) > TRUNC(SYSDATE) - ?");
        sb.append        (" AND ");
        sb.append        ("A.A_SOTI_ID = F.A_SOTI_ID");
        sb.append    (") ");
        // 故障管理ID:0000541 追加終了
        sb.append  ("ORDER BY ");
        sb.append    ("C.A_IP_ADDRESS");
        sb.append  (")").append(" X ");
        sb.append("ORDER BY ");
        sb.append  ("X.NO, X.A_IP_ADDRESS");
        return sb.toString();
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
        List list = new ArrayList();
        while (rs.next()) {
            BatteryInfoTargetEquipGetBO row = new BatteryInfoTargetEquipGetBO();
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setIpAddress(rs.getString("A_IP_ADDRESS"));
            row.setExclFlg(rs.getInt("A_EXCL_FLG"));
            row.setNo(rs.getInt("NO"));
            list.add(row);
        }
        return list;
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
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {

        BatteryInfoTargetEquipGetBO reqBO = (BatteryInfoTargetEquipGetBO)bo;
        int index = 0;
        ps.setString(++index, reqBO.getStartTime());
        ps.setString(++index, reqBO.getStartTime());
        ps.setInt(++index, reqBO.getIntervalDays());
        return ps;
    }
}

/*
 * $Log: BatteryInfoTargetEquipGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
