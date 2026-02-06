package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.dispmonitorareaspareterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
// III-V1-5-1 削除行
////CWK2-0170SI3 修正開始
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
////CWK2-0170SI3 修正終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GykknsFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorareaspareterm.DispMonitorAreaSpareTermBO;
//III-V1-5-1 削除行
//import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視区域表示(予備端末)画面 通常時個別監視区域表示情報取得DAOクラスです。</p>
 * <p>[詳 細] 通常時に個別監視区域表示のツリー表示情報取得クラスです。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/03/13 CWK2-0170SI3 対応。 <br>
 *            2017/06/08 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 八木橋 学
 * @author 2006/03/13 上間 祐芳 CWK2-0170SI3 性能改善
 * @author 2017/06/08 陳 ろ III-V1-5-1 変更
 * @see AbstractSelectDAO
 */
public final class SelectDispMonitorAreaSpareTermInfoNomalIndividualDAO extends
        AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectDispMonitorAreaSpareTermInfoNomalIndividualDAO.java,v 1.3 2017/06/23 05:14:14 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_DISP_MONITOR_AREA_SPARE_TERM_INFO_NOMAL_INDIVIDUAL_DAO";

    /**
     * ヒント句です。
     */
    //CWK2-0170SI3 修正開始
    //private static final String HINT =
    //                DBUtil.createSelHint("", "SelectDispMonitorAreaSpareTermInfoNomalIndividualDAO");
    private static final String HINT = DBUtil
            .createSelHint(
                    "LEADING(EK) INDEX(VB E_KIKIBILL_N1) INDEX(EK E_KTERM_KOAREA_N1) INDEX(ESK E_SISNKAI_N1) "
                  + "INDEX(EE E_EIGYO_N1) INDEX(ES E_SITEN_N1) INDEX(EC E_SC_N1) USE_NL(EK ESK EE EC ES VB)",
                    "SelectDispMonitorAreaSpareTermInfoNomalIndividualDAO");
    //CWK2-0170SI3 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectDispMonitorAreaSpareTermInfoNomalIndividualDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectDispMonitorAreaSpareTermInfoNomalIndividualDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/08 III-V1-5-1 変更。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();
        // III-V1-5-1 削除開始
        ////CWK2-0170SI3 修正開始
        //String primaryschema = DataSourceControllerProxy.getInstance().getPrimarySchema();
        //String secondaryschema = DataSourceControllerProxy.getInstance().getSecondarySchema();
        ////CWK2-0170SI3 修正終了
        // III-V1-5-1 削除終了

        //CWK2-0170SI3 修正開始
        //sb.append(" SELECT ");
        //sb.append(HINT); //ヒント句
        //sb.append("     ES.A_SITEN_CD A_SITEN_CD , ");
        //sb.append("     NVL(ES.A_SITEN_NM, '？？？？？') A_SITEN_NM , ");
        //sb.append("     EE.A_EIGYO_CD A_EIGYO_CD , ");
        //sb.append("     NVL(EE.A_EIGYO_NM, '？？？？？') A_EIGYO_NM , ");
        //sb.append("     EC.A_SC_CD A_SC_CD , ");
        //sb.append("     NVL(EC.A_SC_NM, '？？？？？？？？？？') A_SC_NM , ");
        //sb.append("     VB.A_GYOUKAKU_FLG A_GYOUKAKU_FLG , ");
        //sb.append("     VB.A_BILL_ID A_BILL_ID , ");
        //sb.append("     NVL(VB.A_BILL_NM, '？？？？？？？？？？？？') A_BILL_NM , ");
        //sb.append("     NVL(ESK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') A_SISNKAI_NM ");
        //sb.append(" FROM  ");
        //sb.append("         (SELECT  ");
        //sb.append("              E_KTERM_KOAREA.A_SITEN_CD ");
        //sb.append("             ,E_KTERM_KOAREA.A_EIGYO_CD ");
        //sb.append("             ,E_KTERM_KOAREA.A_SC_CD ");
        //sb.append("             ,E_KTERM_KOAREA.A_BILL_ID ");
        //sb.append("             ,E_KTERM_KOAREA.A_TERM_ID ");
        //sb.append("          FROM ");
        //sb.append("             E_KTERM_KOAREA) EK  ");
        //sb.append("     LEFT JOIN ");
        //sb.append("         (SELECT  ");
        //sb.append("              E_SITEN.A_SITEN_CD ");
        //sb.append("             ,E_SITEN.A_SITEN_NM ");
        //sb.append("             ,E_SITEN.A_OPSSBT_CD ");
        //sb.append("          FROM  ");
        //sb.append("              E_SITEN ");
        //sb.append("          WHERE ");
        //sb.append("              E_SITEN.A_GENYOU_FLG = ? ");
        //sb.append("         ) ES ON EK.A_SITEN_CD = ES.A_SITEN_CD ");
        //sb.append("     LEFT JOIN ");
        //sb.append("         (SELECT ");
        //sb.append("              E_EIGYO.A_EIGYO_CD ");
        //sb.append("             ,E_EIGYO.A_EIGYO_NM ");
        //sb.append("          FROM  ");
        //sb.append("              E_EIGYO ");
        //sb.append("          WHERE ");
        //sb.append("              E_EIGYO.A_GENYOU_FLG = ? ");
        //sb.append("         ) EE ON EK.A_EIGYO_CD = EE.A_EIGYO_CD ");
        //sb.append("     LEFT JOIN ");
        //sb.append("         (SELECT  ");
        //sb.append("              E_SC.A_SC_CD ");
        //sb.append("             ,E_SC.A_SC_NM ");
        //sb.append("             ,E_SC.A_GYKKNS_FLG ");
        //sb.append("          FROM  ");
        //sb.append("              E_SC ");
        //sb.append("          WHERE ");
        //sb.append("              E_SC.A_GENYOU_FLG = ? ");
        //sb.append("         ) EC ON EK.A_SC_CD = EC.A_SC_CD ");
        //sb.append("     LEFT JOIN ");
        //sb.append("         (SELECT  ");
        //sb.append("              V_KIKIBILL.A_BILL_ID ");
        //sb.append("             ,V_KIKIBILL.A_BILL_NM ");
        //sb.append("             ,V_KIKIBILL.A_SISNKAI_CD ");
        //sb.append("             ,V_KIKIBILL.A_GYOUKAKU_FLG ");
        //sb.append("          FROM ");
        //sb.append("              V_KIKIBILL ");
        //sb.append("          WHERE ");
        //sb.append("              V_KIKIBILL.A_GENYOU_FLG = ? ");
        //sb.append("         ) VB ON EK.A_BILL_ID = VB.A_BILL_ID ");
        //sb.append("     LEFT JOIN ");
        //sb.append("         (SELECT ");
        //sb.append("              SISN.A_SISNKAI_CD ");
        //sb.append("             ,SISN.A_SISNKAI_NM ");
        //sb.append("          FROM ");
        //sb.append("              E_SISNKAI SISN ");
        //sb.append("          WHERE ");
        //sb.append("              SISN.A_GENYOU_FLG = ? ");
        //sb.append("         ) ESK ON VB.A_SISNKAI_CD = ESK.A_SISNKAI_CD ");
        //sb.append(" WHERE ");
        //sb.append("      EK.A_TERM_ID = ? ");
        //sb.append("  AND EC.A_GYKKNS_FLG = ? ");
        //通常運用の場合
        //if (!PublishingUtil.isSvreOpretion()) {
        //    sb.append("   AND ES.A_OPSSBT_CD = ?"); //通常時は東西OPC識別CDで絞り込む
        //}
        sb.append(" SELECT ");
        sb.append(HINT); //ヒント句
        sb.append("        EK.A_SITEN_CD A_SITEN_CD, ");
        sb.append("        NVL(ES.A_SITEN_NM, '？？？？？') A_SITEN_NM, ");
        sb.append("        EK.A_EIGYO_CD A_EIGYO_CD,  ");
        sb.append("        NVL(EE.A_EIGYO_NM, '？？？？？') A_EIGYO_NM, ");
        sb.append("        EK.A_SC_CD A_SC_CD,  ");
        sb.append("        NVL(EC.A_SC_NM, '？？？？？？？？？？') A_SC_NM, ");
        sb.append("        VB.A_GYOUKAKU_FLG A_GYOUKAKU_FLG, ");
        sb.append("        EK.A_BILL_ID A_BILL_ID,  ");
        sb.append("        NVL(VB.A_BILL_NM, '？？？？？？？？？？？？') A_BILL_NM, ");
        sb.append("        NVL(ESK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') A_SISNKAI_NM ");
        sb.append("   FROM E_KTERM_KOAREA EK, ");
        sb.append("        E_SITEN ES, ");
        sb.append("        E_EIGYO EE, ");
        sb.append("        E_SC EC, ");
        sb.append("        E_SISNKAI ESK, ");
        // III-V1-5-1 変更行
        //sb.append("        " + primaryschema + ".E_KIKIBILL VB");
        sb.append("        E_KIKIBILL VB");
        sb.append("  WHERE EK.A_SITEN_CD = ES.A_SITEN_CD ");
        sb.append("    AND ES.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("    AND EK.A_BILL_ID = VB.A_BILL_ID ");
        sb.append("    AND VB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("    AND EK.A_EIGYO_CD = EE.A_EIGYO_CD ");
        sb.append("    AND EE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("    AND EK.A_SC_CD = EC.A_SC_CD ");
        sb.append("    AND EC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("    AND ESK.A_SISNKAI_CD = VB.A_SISNKAI_CD ");
        sb.append("    AND ESK.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("    AND EK.A_TERM_ID = ? ");
        sb.append("    AND EC.A_GYKKNS_FLG = " + GykknsFlgConstants.FLAG_OFF + " ");

        // III-V1-5-1 変更開始
        //if (!PublishingUtil.isSvreOpretion()) {
            ////通常運用の場合
            //sb.append("   AND ES.A_OPSSBT_CD = ?"); //通常時は東西OPC識別CDで絞り込む
        //} else {
            ////激甚運用中はセカンダリとUNION結合
            //sb.append("  UNION ALL ");
            //sb.append(" SELECT ");
            //sb.append(HINT); //ヒント句
            //sb.append("        EK.A_SITEN_CD A_SITEN_CD, ");
            //sb.append("        NVL(ES.A_SITEN_NM, '？？？？？') A_SITEN_NM, ");
            //sb.append("        EK.A_EIGYO_CD A_EIGYO_CD,  ");
            //sb.append("        NVL(EE.A_EIGYO_NM, '？？？？？') A_EIGYO_NM, ");
            //sb.append("        EK.A_SC_CD A_SC_CD,  ");
            //sb.append("        NVL(EC.A_SC_NM, '？？？？？？？？？？') A_SC_NM, ");
            //sb.append("        VB.A_GYOUKAKU_FLG A_GYOUKAKU_FLG, ");
            //sb.append("        EK.A_BILL_ID A_BILL_ID,  ");
            //sb.append("        NVL(VB.A_BILL_NM, '？？？？？？？？？？？？') A_BILL_NM, ");
            //sb.append("        NVL(ESK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') A_SISNKAI_NM ");
            //sb.append("   FROM E_KTERM_KOAREA EK, ");
            //sb.append("        E_SITEN ES, ");
            //sb.append("        E_EIGYO EE, ");
            //sb.append("        E_SC EC, ");
            //sb.append("        E_SISNKAI ESK, ");
            //sb.append("        " + secondaryschema + ".E_KIKIBILL VB");
            //sb.append("  WHERE EK.A_SITEN_CD = ES.A_SITEN_CD ");
            //sb.append("    AND ES.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            //sb.append("    AND EK.A_BILL_ID = VB.A_BILL_ID ");
            //sb.append("    AND VB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            //sb.append("    AND EK.A_EIGYO_CD = EE.A_EIGYO_CD ");
            //sb.append("    AND EE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            //sb.append("    AND EK.A_SC_CD = EC.A_SC_CD ");
            //sb.append("    AND EC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            //sb.append("    AND ESK.A_SISNKAI_CD = VB.A_SISNKAI_CD ");
            //sb.append("    AND ESK.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            //sb.append("    AND EK.A_TERM_ID = ? ");
            //sb.append("    AND EC.A_GYKKNS_FLG = " + GykknsFlgConstants.FLAG_OFF + " ");
        //}
        sb.append("   AND ES.A_OPSSBT_CD = ?"); //通常時は東西OPC識別CDで絞り込む
        // III-V1-5-1 変更終了
        //CWK2-0170SI3 修正終了

        sb.append(" ORDER BY ");
        sb.append("      A_SITEN_CD ");
        sb.append("     ,A_EIGYO_CD ");
        sb.append("     ,A_SC_CD ");
        sb.append("     ,A_BILL_ID ");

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
            DispMonitorAreaSpareTermBO row = new DispMonitorAreaSpareTermBO();
            row.setBlockCd(rs.getInt("A_SITEN_CD"));
            row.setBlockName(rs.getString("A_SITEN_NM"));
            row.setPrefCd(rs.getInt("A_EIGYO_CD"));
            row.setPrefName(rs.getString("A_EIGYO_NM"));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setScName(rs.getString("A_SC_NM"));
            row.setBillId(rs.getString("A_BILL_ID"));
            row.setBillName(rs.getString("A_BILL_NM"));
            row.setSisnkaiName(rs.getString("A_SISNKAI_NM"));
            row.setGyokakuFlg(rs.getInt("A_GYOUKAKU_FLG"));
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
        DispMonitorAreaSpareTermBO param = (DispMonitorAreaSpareTermBO)ibo;

        //CWK2-0170SI3 修正開始
        //ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        //ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        //ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        //ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        //ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        //ps.setString(index++, param.getSelectedTermId());
        //ps.setInt(index++, GykknsFlgConstants.FLAG_OFF);
        //通常運用時にはパラメータを設定
        //if (!PublishingUtil.isSvreOpretion()) {
        //    ps.setInt(index++, param.getOpcSbtCd());
        //}
        ps.setString(index++, param.getSelectedTermId());
        // III-V1-5-1 変更開始
        //if (!PublishingUtil.isSvreOpretion()) {
            ////通常時は東西OPC識別CDで絞り込む
            //ps.setInt(index++, param.getOpcSbtCd());
        //} else {
            //ps.setString(index++, param.getSelectedTermId());
        //}
        //通常時は東西OPC識別CDで絞り込む
        ps.setInt(index++, param.getOpcSbtCd());
        // III-V1-5-1 変更終了
        //CWK2-0170SI3 修正終了

        return ps;
    }
}

/*
 * $Log: SelectDispMonitorAreaSpareTermInfoNomalIndividualDAO.java,v $
 * Revision 1.3  2017/06/23 05:14:14  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */