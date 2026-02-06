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
//CWK2-0312PT2 修正開始
//import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheSelectDAO;
//CWK2-0312PT2 修正終了
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermBO;

/**
 * <p>[概 要] お客様用ビル資産管理会社Enより情報を取得するDAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/7/13 CWK2-0312PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 木下 章子
 * @author 2006/7/13 戸谷 孝太郎 CWK2-0312PT2 バグ修正
 * @see AbstractDisableStatementCacheSelectDAO
 */
//CWK2-0312PT2 修正開始
//public final class SelectSetupMonitorAreaCustTermBilCmbNmlDAO extends AbstractSelectDAO {
public final class SelectSetupMonitorAreaCustTermBilCmbNmlDAO extends AbstractDisableStatementCacheSelectDAO {
//CWK2-0312PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupMonitorAreaCustTermBilCmbNmlDAO.java,v 1.3 2017/06/26 09:31:56 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_MONITOR_AREA_CUST_TERM_BIL_CMB_NML_DAO";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectSetupMonitorAreaCustTermBilCmbNmlDAO(String userId) {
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
        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", "SelectSetupMonitorAreaCustTermBilCmbNmlDAO"));
        sb.append("        RTRIM(A_BILL_ID)                                    A_BILL_ID      "); //ビルID
        sb.append("       ,NVL(RTRIM(A_BILL_NM),'？？？？？？？？？？？？')    A_BILL_NM      "); //ビル名称
        sb.append("       ,NVL(MULT.A_CODE_PROP_NM,'　')                       A_CODE_PROP_NM "); //ビルランク
        sb.append("FROM    E_KIKIBILL                                      "); //ビル
        sb.append(sqlBo.getDbLinkNm() + " BILL ");
        sb.append("       ,E_SITEN                    STEN                 "); //支店
        sb.append("       ,E_MULTIPURP_CODE           MULT                 "); //汎用コードマスタ
        sb.append("WHERE BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "); //現用フラグ：１
        sb.append("  AND STEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "); //現用フラグ：１
        sb.append("  AND BILL.A_SC_CD       = ?                            "); //サービスセンタCD
        sb.append("  AND MULT.A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' "); //ビルランク
        sb.append("  AND MULT.A_CODE_PROP   = TO_CHAR(BILL.A_BLRANK_CD)    "); //ビルランクCD
        sb.append("  AND STEN.A_SITEN_CD    = BILL.A_SITEN_CD              "); //支店CD
        sb.append("  AND STEN.A_OPSSBT_CD   = ?                            "); //東西OPC識別
        sb.append("ORDER BY A_BILL_ID ");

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

        ps.setInt(i++, bo.getScCd());                  //サービスセンタCD
        if (bo.getDbLinkNm().equals("")) {
            //設定情報が自センタの場合、自センタの東西ＯＰＣ識別ＣＤを設定
            ps.setInt(i++, bo.getOpcSbtCd());  // 東西OPC識別CD
        } else {
            if (bo.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
                ps.setInt(i++, OpsSbtCdConstants.WEST);    //東西OPC識別
            } else {
                ps.setInt(i++, OpsSbtCdConstants.EAST);    //東西OPC識別
            }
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
            row.setBillId(rs.getString("A_BILL_ID"));       //ビルID
            row.setBillNm(rs.getString("A_BILL_NM"));       //ビル名称
            row.setBlRank(rs.getString("A_CODE_PROP_NM"));  //ビルランク
            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectSetupMonitorAreaCustTermBilCmbNmlDAO.java,v $
 * Revision 1.3  2017/06/26 09:31:56  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */
