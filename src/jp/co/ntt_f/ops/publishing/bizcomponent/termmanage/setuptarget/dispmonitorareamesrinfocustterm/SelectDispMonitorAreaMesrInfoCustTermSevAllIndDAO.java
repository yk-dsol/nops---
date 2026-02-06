package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.dispmonitorareamesrinfocustterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
//CWK2-0166SI3 修正開始
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
//CWK2-0166SI3 修正終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.dispmonitorareamesrinfocustterm.DispMonitorAreaMesrInfoCustTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視区域表示(災対・情報表示・お客様監視)画面の情報取得DAOクラスです。</p>
 * <p>[詳 細] 激甚時の全設定の個別監視区域を取得します。</p>
 * <p>[備 考] OR句を使用するためSimpleSQLExecuterクラスを使用できないため、DAOで情報を取得します。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/03/10 CWK2-0166SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 八木橋 学
 * @author 2006/03/10 瀧宮 善正 CWK2-0166SI3 性能改善
 */
public final class SelectDispMonitorAreaMesrInfoCustTermSevAllIndDAO extends
        AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectDispMonitorAreaMesrInfoCustTermSevAllIndDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_DISP_MONITOR_AREA_MESR_INFO_CUST_TERM_SEV_ALL_IND_DAO";

    /**
     * ヒント句です。
     */
    //CWK2-0166SI3 修正開始
//    private static final String HINT =
//                    DBUtil.createSelHint("", "SelectDispMonitorAreaMesrInfoCustTermSevAllIndDAO");
    private static final String HINT =
                      DBUtil.createSelHint("LEADING(TKA) INDEX(EB E_KIKIBILL_N1) INDEX(TKA E_TS_KOAREA_N1) "
                     + "INDEX(ESK E_SISNKAI_N1) INDEX(EE E_EIGYO_N1) INDEX(ES E_SITEN_N1) INDEX(EC E_SC_N1) "
                     + "USE_NL(TKA ESK EE EC ES EB)", "SelectDispMonitorAreaMesrInfoCustTermSevAllIndDAO");
    //CWK2-0166SI3 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectDispMonitorAreaMesrInfoCustTermSevAllIndDAO.class);

    /**
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectDispMonitorAreaMesrInfoCustTermSevAllIndDAO(String userId) {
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

        //CWK2-0166SI3 修正開始
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        String primarySchemeName = dscProxy.getPrimarySchema() + ".";
        String secondarySchemeName = dscProxy.getSecondarySchema() + ".";
        //CWK2-0166SI3 修正終了

        StringBuffer sb = new StringBuffer();

        sb.append(" SELECT ");
        sb.append(HINT); //ヒント句
        sb.append("   TKA.A_SITEN_CD ");
        sb.append("  , NVL(ES.A_SITEN_NM, '？？？？？') A_SITEN_NM ");
        sb.append("  ,TKA.A_EIGYO_CD ");
        sb.append("  , NVL(EE.A_EIGYO_NM, '？？？？？') A_EIGYO_NM ");
        sb.append("  ,TKA.A_SC_CD ");
        sb.append("  , NVL(EC.A_SC_NM, '？？？？？？？？？？') A_SC_NM ");
        sb.append("  ,EB.A_GYOUKAKU_FLG ");
        sb.append("  ,TKA.A_BILL_ID ");
        sb.append("  , NVL(EB.A_BILL_NM, '？？？？？？？？？？？？') A_BILL_NM ");
        sb.append("  ,EB.A_SISNKAI_CD ");
        sb.append("  ,NVL(ESK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') A_SISNKAI_NM ");
        //CWK2-0166SI3 修正開始
//        sb.append(" FROM ");
//        sb.append("   ( ");
//        sb.append("      SELECT ");
//        sb.append("        KOAREA.A_SITEN_CD ");
//        sb.append("       ,KOAREA.A_EIGYO_CD ");
//        sb.append("       ,KOAREA.A_SC_CD ");
//        sb.append("       ,KOAREA.A_BILL_ID ");
//        sb.append("      FROM ");
//        sb.append("        E_TS_KOAREA KOAREA ");
//        sb.append("      WHERE ");
//        sb.append("        KOAREA.A_TERM_ID = ? AND ");
//        sb.append("        KOAREA.A_USERKBN_CD = ? ");
//        sb.append("   ) TKA ");
//        sb.append(" LEFT JOIN ");
//        sb.append("   ( ");
//        sb.append("      SELECT ");
//        sb.append("        SITEN.A_SITEN_CD ");
//        sb.append("       ,SITEN.A_SITEN_NM ");
//        sb.append("      FROM ");
//        sb.append("        E_SITEN SITEN ");
//        sb.append("      WHERE ");
//        sb.append("        SITEN.A_GENYOU_FLG = ? ");
//        sb.append("   ) ES ON TKA.A_SITEN_CD = ES.A_SITEN_CD ");
//        sb.append(" LEFT JOIN ");
//        sb.append("   ( ");
//        sb.append("      SELECT ");
//        sb.append("        EIGYO.A_EIGYO_CD ");
//        sb.append("       ,EIGYO.A_EIGYO_NM ");
//        sb.append("      FROM ");
//        sb.append("        E_EIGYO EIGYO ");
//        sb.append("      WHERE ");
//        sb.append("        EIGYO.A_GENYOU_FLG = ? ");
//        sb.append("   ) EE ON TKA.A_EIGYO_CD = EE.A_EIGYO_CD ");
//        sb.append(" LEFT JOIN ");
//        sb.append("   ( ");
//        sb.append("      SELECT ");
//        sb.append("        SC.A_SC_CD ");
//        sb.append("       ,SC.A_SC_NM ");
//        sb.append("      FROM ");
//        sb.append("        E_SC SC ");
//        sb.append("      WHERE ");
//        sb.append("        SC.A_GENYOU_FLG = ? ");
//        sb.append("   ) EC ON TKA.A_SC_CD = EC.A_SC_CD ");
//        sb.append(" LEFT JOIN ");
//        sb.append("   ( ");
//        sb.append("      SELECT ");
//        sb.append("        BILL.A_BILL_ID ");
//        sb.append("       ,BILL.A_BILL_NM ");
//        sb.append("       ,BILL.A_SISNKAI_CD ");
//        sb.append("       ,BILL.A_GYOUKAKU_FLG");
//        sb.append("      FROM ");
//        sb.append("        V_KIKIBILL BILL ");
//        sb.append("      WHERE ");
//        sb.append("        BILL.A_GENYOU_FLG = ? ");
//        sb.append("   ) EB ON TKA.A_BILL_ID = EB.A_BILL_ID ");
//        sb.append(" LEFT JOIN ");
//        sb.append("   ( ");
//        sb.append("      SELECT ");
//        sb.append("        SISN.A_SISNKAI_CD ");
//        sb.append("       ,SISN.A_SISNKAI_NM ");
//        sb.append("      FROM ");
//        sb.append("        E_SISNKAI SISN ");
//        sb.append("      WHERE ");
//        sb.append("        SISN.A_GENYOU_FLG = ? ");
//        sb.append("   ) ESK ON ESK.A_SISNKAI_CD = EB.A_SISNKAI_CD ");

        sb.append(" FROM ");
        sb.append("     E_TS_KOAREA TKA, ");
        sb.append("     E_SITEN ES, ");
        sb.append("     E_EIGYO EE, ");
        sb.append("     E_SC EC, ");
        sb.append("     E_SISNKAI ESK, ");
        sb.append("     ( ");
        sb.append("     SELECT * ");
        sb.append("     FROM " + primarySchemeName + "E_KIKIBILL ");
        sb.append("     WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("     )  EB ");
        sb.append(" WHERE TKA.A_SITEN_CD = ES.A_SITEN_CD ");
        sb.append(" AND ES.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append(" AND TKA.A_BILL_ID = EB.A_BILL_ID ");
        sb.append(" AND TKA.A_EIGYO_CD = EE.A_EIGYO_CD ");
        sb.append(" AND EE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append(" AND TKA.A_SC_CD = EC.A_SC_CD ");
        sb.append(" AND EC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append(" AND ESK.A_SISNKAI_CD = EB.A_SISNKAI_CD ");
        sb.append(" AND ESK.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append(" AND TKA.A_TERM_ID = ? ");
        sb.append(" AND TKA.A_USERKBN_CD = ? ");

        sb.append(" UNION ALL ");

        sb.append(" SELECT ");
        sb.append(HINT); //ヒント句
        sb.append("   TKA.A_SITEN_CD ");
        sb.append("  , NVL(ES.A_SITEN_NM, '？？？？？') A_SITEN_NM ");
        sb.append("  ,TKA.A_EIGYO_CD ");
        sb.append("  , NVL(EE.A_EIGYO_NM, '？？？？？') A_EIGYO_NM ");
        sb.append("  ,TKA.A_SC_CD ");
        sb.append("  , NVL(EC.A_SC_NM, '？？？？？？？？？？') A_SC_NM ");
        sb.append("  ,EB.A_GYOUKAKU_FLG ");
        sb.append("  ,TKA.A_BILL_ID ");
        sb.append("  , NVL(EB.A_BILL_NM, '？？？？？？？？？？？？') A_BILL_NM ");
        sb.append("  ,EB.A_SISNKAI_CD ");
        sb.append("  ,NVL(ESK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') A_SISNKAI_NM ");
        sb.append(" FROM ");
        sb.append("     E_TS_KOAREA TKA, ");
        sb.append("     E_SITEN ES, ");
        sb.append("     E_EIGYO EE, ");
        sb.append("     E_SC EC, ");
        sb.append("     E_SISNKAI ESK, ");
        sb.append("     ( ");
        sb.append("     SELECT * ");
        sb.append("     FROM " + secondarySchemeName + "E_KIKIBILL ");
        sb.append("     WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("     )  EB ");
        sb.append(" WHERE TKA.A_SITEN_CD = ES.A_SITEN_CD ");
        sb.append(" AND ES.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append(" AND TKA.A_BILL_ID = EB.A_BILL_ID ");
        sb.append(" AND TKA.A_EIGYO_CD = EE.A_EIGYO_CD ");
        sb.append(" AND EE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append(" AND TKA.A_SC_CD = EC.A_SC_CD ");
        sb.append(" AND EC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append(" AND ESK.A_SISNKAI_CD = EB.A_SISNKAI_CD ");
        sb.append(" AND ESK.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append(" AND TKA.A_TERM_ID = ? ");
        sb.append(" AND TKA.A_USERKBN_CD = ? ");
        //CWK2-0166SI3 修正終了
        sb.append(" ORDER BY ");
        sb.append("     A_SITEN_CD, ");
        sb.append("     A_EIGYO_CD, ");
        sb.append("     A_SC_CD ");
        sb.append("    ,A_BILL_ID ");

        return sb.toString();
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

        List result = new ArrayList();

        while (rs.next()) {
            DispMonitorAreaMesrInfoCustTermBO row = new DispMonitorAreaMesrInfoCustTermBO();
            row.setBlockCd(rs.getInt("A_SITEN_CD"));
            row.setBlockName(rs.getString("A_SITEN_NM"));
            row.setPrefCd(rs.getInt("A_EIGYO_CD"));
            row.setPrefName(rs.getString("A_EIGYO_NM"));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setScName(rs.getString("A_SC_NM"));
            row.setGykknsFlg(rs.getInt("A_GYOUKAKU_FLG"));
            row.setBillId(rs.getString("A_BILL_ID"));
            row.setBillName(rs.getString("A_BILL_NM"));
            row.setSisnkaiName(rs.getString("A_SISNKAI_NM"));
            result.add(row);
        }
        return result;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo)
        throws SQLException {

        int index = 1;
        DispMonitorAreaMesrInfoCustTermBO param = (DispMonitorAreaMesrInfoCustTermBO)ibo;

        //埋め込み文字設定
        //CWK2-0166SI3 修正開始
//        ps.setString(index++, param.getTermId());
//        ps.setInt(index++, param.getUserKbnCd());
//        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
//        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
//        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
//        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
//        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);

        ps.setString(index++, param.getTermId());
        ps.setInt(index++, param.getUserKbnCd());
        ps.setString(index++, param.getTermId());
        ps.setInt(index++, param.getUserKbnCd());
        //CWK2-0166SI3 修正終了
        return ps;
    }
}

/*
 * $Log: SelectDispMonitorAreaMesrInfoCustTermSevAllIndDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */