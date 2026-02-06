package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorareacustterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdAllValConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
//CWK2-0312PT2 修正開始
//import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheSelectDAO;
//CWK2-0312PT2 修正終了
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermBO;

/**
 * <p>[概 要] お客様用監視区域設定Enより情報を取得するDAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/04/27 CWK2-0267SI3 対応。
 *            2006/7/13 CWK2-0312PT2 対応。
 *            2017/12/26 CWIII-0561SI 修正</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 木下 章子
 * @author 2006/04/27 瀧宮 善正 CWK2-0267SI3 性能改善
 * @author 2006/7/13 戸谷 孝太郎 CWK2-0312PT2 バグ修正
 * @author 2017/12/26 鈴木 蒼也 CWIII-0561SI 修正
 * @see AbstractDisableStatementCacheSelectDAO
 */
//CWK2-0312PT2 修正開始
//public final class SelectSetupMonitorAreaCustTermOkanNmlDAO extends AbstractSelectDAO {
public final class SelectSetupMonitorAreaCustTermOkanNmlDAO extends AbstractDisableStatementCacheSelectDAO {
//CWK2-0312PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupMonitorAreaCustTermOkanNmlDAO.java,v 1.3 2017/06/26 09:31:08 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_MONITOR_AREA_CUST_TERM_OKAN_NML_DAO";

    // CWK2-0267SI3 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("ORDERED INDEX(MULT E_MULTIPURP_CODE_P) "
           + "INDEX(SC E_SC_N1) INDEX(EGYO E_EIGYO_N1) INDEX(STEN E_SITEN_N1) INDEX(BILL E_KIKIBILL_N7) "
           + "INDEX(OKAN E_OK_KAN_AREA_N1) USE_NL(OKAN BILL STEN EGYO SC MULT)",
           "SelectSetupMonitorAreaCustTermOkanNmlDAO");
    // CWK2-0267SI3 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectSetupMonitorAreaCustTermOkanNmlDAO(String userId) {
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

        SetupMonitorAreaCustTermBO sqlBo = (SetupMonitorAreaCustTermBO)bo;

        StringBuffer sb = new StringBuffer();

        if (sqlBo.getReferEastWestFlag() == 0 || sqlBo.getReferEastWestFlag() == 1) {
            //東西両センタ、または自センタよりデータを取得する場合
            sb.append("SELECT ");
            sb.append(HINT);
            sb.append("DISTINCT OKAN.A_SITEN_CD A_SITEN_CD "); //ブロック支店CD
            sb.append(",OKAN.A_EIGYO_CD A_EIGYO_CD "); //県域支店CD
            sb.append(",OKAN.A_SC_CD A_SC_CD "); //サービスセンタCD
            sb.append(",RTRIM(OKAN.A_BILL_ID) A_BILL_ID "); //ビルID
            sb.append(",NVL(STEN.A_SITEN_NM, '？？？？？') A_SITEN_NM "); //ブロック支店名称
            sb.append(",DECODE(OKAN.A_EIGYO_CD, " + SetteiCdAllValConstants.ALL_VAL
                    + ", NULL " + " , NVL(EGYO.A_EIGYO_NM, '？？？？？')) A_EIGYO_NM "); //県域支店名称
            sb.append(",DECODE(OKAN.A_SC_CD, " + SetteiCdAllValConstants.ALL_VAL
                    + ", NULL " + " , NVL(SC.A_SC_NM, '？？？？？？？？？？')) A_SC_NM "); //サービスセンタ名称
            sb.append(",DECODE(RTRIM(OKAN.A_BILL_ID), '" + SetteiCdAllValConstants.ALL_VAL + "', '' "
                    + " , NVL(BILL.A_BILL_NM,'？？？？？？？？？？？？')) A_BILL_NM "); //ビル名称
            sb.append(",DECODE(RTRIM(OKAN.A_BILL_ID), '" + SetteiCdAllValConstants.ALL_VAL + "', '　' "
                    + " , NVL(MULT.A_CODE_PROP_NM,'　')) A_CODE_PROP_NM "); //ビルランク
            sb.append("FROM E_OK_KAN_AREA OKAN "); //お客様用監視区域設定

            //CWK2-0267SI3 修正開始
            //現用フラグのが１である状態かつ親子関係の整合性が正しいのエリア～ビルを抽出
//            sb.append("INNER JOIN (SELECT * FROM E_KIKIBILL WHERE A_GENYOU_FLG = "
//                    + GenyouFlgConstants.FLAG_ON + ")  BILL ");
            sb.append("INNER JOIN E_KIKIBILL BILL ");
            //CWK2-0267SI3 修正終了
            sb.append("  INNER JOIN E_SITEN STEN ");
            sb.append("  ON BILL.A_SITEN_CD    = STEN.A_SITEN_CD ");
            sb.append("  AND STEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("  AND STEN.A_OPSSBT_CD  = ? ");

            sb.append("  INNER JOIN E_EIGYO EGYO  ");
            sb.append("  ON  BILL.A_EIGYO_CD   = EGYO.A_EIGYO_CD ");
            sb.append("  AND EGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  INNER JOIN E_SC SC  ");
            sb.append("  ON  BILL.A_SC_CD      = SC.A_SC_CD ");
            sb.append("  AND SC.A_GENYOU_FLG   = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  LEFT JOIN E_MULTIPURP_CODE MULT ");
            sb.append("  ON MULT.A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' ");
            sb.append("  AND MULT.A_CODE_PROP  = TO_CHAR(BILL.A_BLRANK_CD) ");

            sb.append("ON ");
            sb.append("  ( ");
            sb.append("    (OKAN.A_SITEN_CD     = BILL.A_SITEN_CD ");
            sb.append("    AND OKAN.A_EIGYO_CD  = BILL.A_EIGYO_CD ");
            sb.append("    AND OKAN.A_SC_CD     = BILL.A_SC_CD ");
            sb.append("    AND OKAN.A_BILL_ID   = BILL.A_BILL_ID ");
            sb.append("    AND OKAN.A_SETTEI_CD = " + SetteiCdConstants.BUILDING + ") ");

            sb.append("    OR (OKAN.A_SITEN_CD  = BILL.A_SITEN_CD ");
            sb.append("    AND OKAN.A_EIGYO_CD  = BILL.A_EIGYO_CD ");
            sb.append("    AND OKAN.A_SC_CD     = BILL.A_SC_CD ");
            sb.append("    AND OKAN.A_BILL_ID   = '" + SetteiCdAllValConstants.ALL_VAL + "' ");
            sb.append("    AND OKAN.A_SETTEI_CD = "  + SetteiCdConstants.SC + ") ");

            sb.append("    OR (OKAN.A_SITEN_CD  = BILL.A_SITEN_CD ");
            sb.append("    AND OKAN.A_EIGYO_CD  = BILL.A_EIGYO_CD ");
            sb.append("    AND OKAN.A_SC_CD     = "  + SetteiCdAllValConstants.ALL_VAL + " ");
            sb.append("    AND OKAN.A_BILL_ID   = '" + SetteiCdAllValConstants.ALL_VAL + "' ");
            sb.append("    AND OKAN.A_SETTEI_CD = "  + SetteiCdConstants.REGION + ") ");

            sb.append("    OR (OKAN.A_SITEN_CD  = BILL.A_SITEN_CD ");
            sb.append("    AND OKAN.A_EIGYO_CD  = "  + SetteiCdAllValConstants.ALL_VAL + " ");
            sb.append("    AND OKAN.A_SC_CD     = "  + SetteiCdAllValConstants.ALL_VAL + " ");
            sb.append("    AND OKAN.A_BILL_ID   = '" + SetteiCdAllValConstants.ALL_VAL + "' ");
            sb.append("    AND OKAN.A_SETTEI_CD = "  + SetteiCdConstants.BLOC + ") ");
            sb.append("  ) ");

            sb.append("WHERE ");
            sb.append("OKAN.A_TERM_ID = ? ");
            //CWK2-0267SI3 追加開始
            sb.append("AND ");
            sb.append("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            //CWK2-0267SI3 追加終了
        }

        if (sqlBo.getReferEastWestFlag() == 0) {
            //東西両センタから取得する場合
            sb.append("UNION  ");
        }

        if (sqlBo.getReferEastWestFlag() == 0 || sqlBo.getReferEastWestFlag() == 2) {
            //東西両センタ、または対向センタよりデータを取得する場合
            sb.append("SELECT ");
            sb.append(HINT);

            sb.append("DISTINCT OKAN.A_SITEN_CD A_SITEN_CD "); //ブロック支店CD
            sb.append(",OKAN.A_EIGYO_CD A_EIGYO_CD "); //県域支店CD
            sb.append(",OKAN.A_SC_CD A_SC_CD "); //サービスセンタCD
            sb.append(",RTRIM(OKAN.A_BILL_ID) A_BILL_ID "); //ビルID
            sb.append(",NVL(STEN.A_SITEN_NM, '？？？？？') A_SITEN_NM "); //ブロック支店名称
            sb.append(",DECODE(OKAN.A_EIGYO_CD, " + SetteiCdAllValConstants.ALL_VAL
                    + ", NULL " + " , NVL(EGYO.A_EIGYO_NM, '？？？？？')) A_EIGYO_NM "); //県域支店名称
            sb.append(",DECODE(OKAN.A_SC_CD, " + SetteiCdAllValConstants.ALL_VAL
                    + ", NULL " + " , NVL(SC.A_SC_NM, '？？？？？？？？？？')) A_SC_NM "); //サービスセンタ名称
            sb.append(",DECODE(RTRIM(OKAN.A_BILL_ID), '" + SetteiCdAllValConstants.ALL_VAL + "', '' "
                    + " , NVL(BILL.A_BILL_NM,'？？？？？？？？？？？？')) A_BILL_NM "); //ビル名称
            sb.append(",DECODE(RTRIM(OKAN.A_BILL_ID), '" + SetteiCdAllValConstants.ALL_VAL + "', '　' "
                    + " , NVL(MULT.A_CODE_PROP_NM,'　')) A_CODE_PROP_NM "); //ビルランク
            // CWIII-0561SI 修正行
            //sb.append("FROM E_OK_KAN_AREA OKAN "); //お客様用監視区域設定
            sb.append("FROM E_OK_KAN_AREA@" + sqlBo.getDbLinkNm() + " OKAN "); //お客様用監視区域設定

            //CWK2-0267SI3 修正開始
            //現用フラグのが１である状態かつ親子関係の整合性が正しいのエリア～ビルを抽出
//            sb.append("INNER JOIN (SELECT * FROM E_KIKIBILL@" + sqlBo.getDbLinkNm() + " WHERE A_GENYOU_FLG = "
//                    + GenyouFlgConstants.FLAG_ON + ")  BILL ");
            sb.append("INNER JOIN E_KIKIBILL@" + sqlBo.getDbLinkNm() + " BILL ");
            //CWK2-0267SI3 修正終了
            sb.append("  INNER JOIN E_SITEN STEN ");
            sb.append("  ON BILL.A_SITEN_CD    = STEN.A_SITEN_CD ");
            sb.append("  AND STEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("  AND STEN.A_OPSSBT_CD  = ? ");

            sb.append("  INNER JOIN E_EIGYO EGYO  ");
            sb.append("  ON  BILL.A_EIGYO_CD   = EGYO.A_EIGYO_CD ");
            sb.append("  AND EGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  INNER JOIN E_SC SC  ");
            sb.append("  ON  BILL.A_SC_CD      = SC.A_SC_CD ");
            sb.append("  AND SC.A_GENYOU_FLG   = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  LEFT JOIN E_MULTIPURP_CODE MULT ");
            sb.append("  ON MULT.A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' ");
            sb.append("  AND MULT.A_CODE_PROP  = TO_CHAR(BILL.A_BLRANK_CD) ");

            sb.append("ON ");
            sb.append("  ( ");
            sb.append("    (OKAN.A_SITEN_CD     = BILL.A_SITEN_CD ");
            sb.append("    AND OKAN.A_EIGYO_CD  = BILL.A_EIGYO_CD ");
            sb.append("    AND OKAN.A_SC_CD     = BILL.A_SC_CD ");
            sb.append("    AND OKAN.A_BILL_ID   = BILL.A_BILL_ID ");
            sb.append("    AND OKAN.A_SETTEI_CD = " + SetteiCdConstants.BUILDING + ") ");

            sb.append("    OR (OKAN.A_SITEN_CD  = BILL.A_SITEN_CD ");
            sb.append("    AND OKAN.A_EIGYO_CD  = BILL.A_EIGYO_CD ");
            sb.append("    AND OKAN.A_SC_CD     =  BILL.A_SC_CD ");
            sb.append("    AND OKAN.A_BILL_ID   = '" + SetteiCdAllValConstants.ALL_VAL + "' ");
            sb.append("    AND OKAN.A_SETTEI_CD = "  + SetteiCdConstants.SC + ") ");

            sb.append("    OR (OKAN.A_SITEN_CD  = BILL.A_SITEN_CD ");
            sb.append("    AND OKAN.A_EIGYO_CD  = BILL.A_EIGYO_CD ");
            sb.append("    AND OKAN.A_SC_CD     = "  + SetteiCdAllValConstants.ALL_VAL + " ");
            sb.append("    AND OKAN.A_BILL_ID   = '" + SetteiCdAllValConstants.ALL_VAL + "' ");
            sb.append("    AND OKAN.A_SETTEI_CD = "  + SetteiCdConstants.REGION + ") ");

            sb.append("    OR (OKAN.A_SITEN_CD  = BILL.A_SITEN_CD ");
            sb.append("    AND OKAN.A_EIGYO_CD  = "  + SetteiCdAllValConstants.ALL_VAL + " ");
            sb.append("    AND OKAN.A_SC_CD     = "  + SetteiCdAllValConstants.ALL_VAL + " ");
            sb.append("    AND OKAN.A_BILL_ID   = '" + SetteiCdAllValConstants.ALL_VAL + "' ");
            sb.append("    AND OKAN.A_SETTEI_CD = "  + SetteiCdConstants.BLOC + ") ");
            sb.append("  ) ");

            sb.append("WHERE ");
            sb.append("OKAN.A_TERM_ID = ? ");
            //CWK2-0267SI3 追加開始
            sb.append("AND ");
            sb.append("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            //CWk2-0267SI3 追加終了
        }
        sb.append("ORDER BY  A_SITEN_CD, A_EIGYO_CD, A_SC_CD, A_BILL_ID ");
        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {

        int i = 1;
        SetupMonitorAreaCustTermBO bo = (SetupMonitorAreaCustTermBO)ibo;

        if (bo.getReferEastWestFlag() == 0 || bo.getReferEastWestFlag() == 1) {
            ps.setInt(i++, bo.getOpcSbtCd());              //東西OPC識別
            ps.setString(i++, bo.getTermManageId());       //端末管理ID
        }

        if (bo.getReferEastWestFlag() == 0 || bo.getReferEastWestFlag() == 2) {
            //対向センタの東西OPC識別をセットする
            if (bo.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
                ps.setInt(i++, OpsSbtCdConstants.WEST);    //東西OPC識別
            } else {
                ps.setInt(i++, OpsSbtCdConstants.EAST);    //東西OPC識別
            }
            ps.setString(i++, bo.getTermManageId());       //端末管理ID
        }
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        List list = new ArrayList();

        while (rs.next()) {
            SetupMonitorAreaCustTermBO row = new SetupMonitorAreaCustTermBO();
            row.setSitenCd(rs.getInt("A_SITEN_CD"));       //ブロック支店CD
            row.setEigyoCd(rs.getInt("A_EIGYO_CD"));       //県域支店CD
            row.setScCd(rs.getInt("A_SC_CD"));             //サービスセンタCD
            row.setBillId(rs.getString("A_BILL_ID"));      //ビルID
            row.setSitenNm(rs.getString("A_SITEN_NM"));    //ブロック支店名称
            row.setEigyoNm(rs.getString("A_EIGYO_NM"));    //県域支店名称
            row.setScNm(rs.getString("A_SC_NM"));          //サービスセンタ名称
            row.setBillNm(rs.getString("A_BILL_NM"));      //ビル名称
            row.setBlRank(rs.getString("A_CODE_PROP_NM")); //ビルランク名称
            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectSetupMonitorAreaCustTermOkanNmlDAO.java,v $
 * Revision 1.3  2017/06/26 09:31:08  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */
