package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorareacustterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdAllValConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermBO;

/**
 * <p>[概 要] お客様用監視区域設定Enより情報を取得するDAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SelectSetupMonitorAreaCustTermOkanDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupMonitorAreaCustTermOkanDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_MONITOR_AREA_CUST_TERM_OKAN_DAO";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectSetupMonitorAreaCustTermOkanDAO(String userId) {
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

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", "SelectSetupMonitorAreaCustTermOkanDAO"));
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

        //現用フラグのが１である状態かつ親子関係の整合性が正しいのエリア～ビルを抽出
        sb.append("INNER JOIN (SELECT * FROM V_KIKIBILL WHERE A_GENYOU_FLG = "
                + GenyouFlgConstants.FLAG_ON + ")  BILL ");

        sb.append("  INNER JOIN E_SITEN STEN "); //ブロック支店
        sb.append("  ON BILL.A_SITEN_CD    = STEN.A_SITEN_CD ");
        sb.append("  AND STEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("  INNER JOIN E_EIGYO EGYO  "); //県域支店
        sb.append("  ON  BILL.A_EIGYO_CD   = EGYO.A_EIGYO_CD ");
        sb.append("  AND EGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("  INNER JOIN E_SC SC  "); //サービスセンタ
        sb.append("  ON  BILL.A_SC_CD      = SC.A_SC_CD ");
        sb.append("  AND SC.A_GENYOU_FLG   = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("  LEFT JOIN E_MULTIPURP_CODE MULT "); //汎用コードマスタ
        sb.append("  ON MULT.A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' ");
        sb.append("  AND MULT.A_CODE_PROP  = TO_CHAR(BILL.A_BLRANK_CD) ");

        sb.append("ON ");
        sb.append("  ( ");
        sb.append("    (OKAN.A_SITEN_CD     = BILL.A_SITEN_CD ");
        sb.append("    AND OKAN.A_EIGYO_CD  = BILL.A_EIGYO_CD ");
        sb.append("    AND OKAN.A_SC_CD     = BILL.A_SC_CD ");
        sb.append("    AND OKAN.A_BILL_ID   = BILL.A_BILL_ID ");
        sb.append("    AND OKAN.A_SETTEI_CD = "  + SetteiCdConstants.BUILDING + ") ");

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
        sb.append("    AND OKAN.A_SC_CD     = "     + SetteiCdAllValConstants.ALL_VAL + " ");
        sb.append("    AND OKAN.A_BILL_ID   = '" + SetteiCdAllValConstants.ALL_VAL + "' ");
        sb.append("    AND OKAN.A_SETTEI_CD = "  + SetteiCdConstants.BLOC + ") ");
        sb.append("  ) ");

        sb.append("WHERE ");
        sb.append("OKAN.A_TERM_ID = ? ");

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

        SetupMonitorAreaCustTermBO bo = (SetupMonitorAreaCustTermBO)ibo;
        ps.setString(1, bo.getTermManageId());       //端末管理ID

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
            row.setBlRank(rs.getString("A_CODE_PROP_NM")); //ビルランク
            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectSetupMonitorAreaCustTermOkanDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
