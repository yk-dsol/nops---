package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupnewequipmonitor;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
// III-V1-5-1 削除行
////CWK2-0280SI3 修正開始
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
////CWK2-0280SI3 修正終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
//CWK2-0171MA 削除開始
////CWK2-0280SI3 修正開始
//import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
////CWK2-0280SI3 修正終了
//CWK2-0171MA 削除終了
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorBO;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 新設中設備監視設定検索一覧情報取得DAOクラスです。</p>
 * <p>[詳 細] 監視状況表示（監視端末）画面から遷移した場合に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/05/15 CWK2-0280IS3 対応。
 *            2006/09/19 CWK2-0171MA 対応。</p>
 * <p>[履 歴] 2007/01/18 v2_2-20 変更 <br>
 *            2017/06/08 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 後藤 正樹
 * @author 2006/05/15 上間 祐芳 CWK2-0280IS3 性能改善
 * @author 2006/09/19 広瀬 直之 CWK2-0171MA
 * @author 2007/01/18 小西仁志 v2_2-20変更
 * @author 2017/06/08 陳 ろ III-V1-5-1 変更
 */
public final class SelectSetupNewEquipMonitorSrchInfoSttnDAO extends
        AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupNewEquipMonitorSrchInfoSttnDAO.java,v 1.3 2017/06/23 05:19:27 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_NEW_EQUIP_MONITOR_SRCH_INFO_STTN_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("USE_NL(VST VKB EMC ESI EEG ESC ESF ESN ESJ) INDEX(VKB E_KIKIBILL_N5) "
                           + "INDEX(EMC E_MULTIPURP_CODE_P) INDEX(ESI E_SITEN_N1) INDEX(EEG E_EIGYO_N1) "
                           + "INDEX(ESC E_SC_N2) INDEX(ESF E_STFOOR_P) INDEX(ESN E_SISNKAI_N1) "
                           + "INDEX(ESJ E_SISNJGSH_N1) INDEX(VST E_SOTI_N17) ",
                             "SelectSetupNewEquipMonitorSrchInfoSttnDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupNewEquipMonitorSrchInfoSttnDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectSetupNewEquipMonitorSrchInfoSttnDAO(String userId) {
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
        ////CWK2-0280SI3 修正開始
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //String primarySchemeName = dscProxy.getPrimarySchema() + ".";
        ////CWK2-0280SI3 修正終了
        // III-V1-5-1 削除終了

        sb.append("SELECT ");
        sb.append(HINT); //ヒント句
        //取得項目
        sb.append(" RTRIM(VST.A_SOTI_ID) AS A_SOTI_ID ");
        sb.append(", VST.A_SITEN_CD AS A_SITEN_CD ");
        sb.append(", NVL(RTRIM(ESI.A_SITEN_NM), '？？？？？') AS A_SITEN_NM ");
        sb.append(", VST.A_EIGYO_CD AS A_EIGYO_CD ");
        sb.append(", NVL(RTRIM(EEG.A_EIGYO_NM), '？？？？？') AS A_EIGYO_NM ");
        sb.append(", VST.A_SC_CD AS A_SC_CD ");
        sb.append(", NVL(RTRIM(ESC.A_SC_NM), '？？？？？？？？？？') AS A_SC_NM ");
        sb.append(", RTRIM(VST.A_BILL_ID) AS A_BILL_ID ");
        sb.append(", NVL(RTRIM(VKB.A_BILL_NM), '？？？？？？？？？？？？') AS A_BILL_NM ");
        //v2_2-20追加行
        sb.append(", NVL(RTRIM(VKB.A_BILL_KNM), '-') AS A_BILL_KNM ");
        sb.append(", VST.A_FLOOR_CD AS A_FLOOR_CD ");
        sb.append(", NVL(RTRIM(ESF.A_FLOOR_NM), '？？？？？') AS A_FLOOR_NM ");
        sb.append(", NVL(RTRIM(VST.A_SOT_NM1), '？？？？？？？？？？？？？？？') AS A_SOT_NM1 ");
        sb.append(", NVL(RTRIM(VST.A_SOT_NM2), '-') AS A_SOT_NM2 ");
        sb.append(", RTRIM(LPAD(VST.A_GOKI, 4, '0')) AS A_GOKI ");
        sb.append(", NVL(RTRIM(ESN.A_SISNKAI_NM), '？？？？？？？？？？？？？？？') AS A_SISNKAI_NM ");
        sb.append(", NVL(RTRIM(ESJ.A_SISNJGSH_NM), '？？？？？？？？？？？？？？？') AS A_SISNJGSH_NM ");
        sb.append(", NVL(RTRIM(EMC.A_CODE_PROP_NM), '？') AS A_BLRANK_NM ");
        sb.append(", VST.A_KIKI_CD AS A_KIKI_CD ");
        //結合エンティティ
        //CWK2-0280SI3 修正開始
        // III-V1-5-1 変更開始
        //sb.append("FROM " + primarySchemeName + "E_SOTI VST ");
        //sb.append("INNER JOIN " + primarySchemeName + "E_KIKIBILL VKB ");
        sb.append("FROM E_SOTI VST ");
        sb.append("INNER JOIN E_KIKIBILL VKB ");
        // III-V1-5-1 変更終了
        ////通常運用中の場合
        //if (!PublishingUtil.isSvreOpretion()) {
        //    sb.append("FROM E_SOTI VST ");
        //
        //    sb.append("INNER JOIN E_KIKIBILL VKB ");
        //} else {
        //    sb.append("FROM V_SOTI VST ");
        //
        //    sb.append("INNER JOIN V_KIKIBILL VKB ");
        //}
        //CWK2-0280SI3 修正終了

        sb.append("  LEFT JOIN E_MULTIPURP_CODE EMC ");
        sb.append("  ON EMC.A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' ");
        sb.append("  AND VKB.A_BLRANK_CD = EMC.A_CODE_PROP  ");

        sb.append("ON VST.A_SITEN_CD = VKB.A_SITEN_CD ");
        sb.append("AND VST.A_EIGYO_CD = VKB.A_EIGYO_CD ");
        sb.append("AND VST.A_SC_CD = VKB.A_SC_CD ");
        sb.append("AND VST.A_BILL_ID = VKB.A_BILL_ID ");
        sb.append("AND VKB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("INNER JOIN E_SITEN ESI ");
        sb.append("ON VST.A_SITEN_CD = ESI.A_SITEN_CD ");
        sb.append("AND ESI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        // CWK2-0171MA 削除開始
        ////CWK2-0280SI3 修正開始
        //sb.append("AND ESI.A_OPSSBT_CD = ? ");
        //////通常運用中の場合
        ////if (!PublishingUtil.isSvreOpretion()) {
        ////    sb.append("AND ESI.A_OPSSBT_CD = ? ");
        ////}
        ////CWK2-0280SI3 修正終了
        // CWK2-0171MA 削除終了
        sb.append("INNER JOIN E_EIGYO EEG ");
        sb.append("ON VST.A_SITEN_CD = EEG.A_SITEN_CD ");
        sb.append("AND VST.A_EIGYO_CD = EEG.A_EIGYO_CD ");
        sb.append("AND EEG.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("INNER JOIN E_SC ESC ");
        sb.append("ON VST.A_SITEN_CD = ESC.A_SITEN_CD  ");
        sb.append("AND VST.A_EIGYO_CD = ESC.A_EIGYO_CD ");
        sb.append("AND VST.A_SC_CD = ESC.A_SC_CD ");
        sb.append("AND ESC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("INNER JOIN E_STFOOR ESF ");
        sb.append("ON VST.A_FLOOR_CD = ESF.A_FLOOR_CD ");

        sb.append("INNER JOIN E_SISNKAI ESN ");
        sb.append("ON VST.A_SISNKAI_CD = ESN.A_SISNKAI_CD ");
        sb.append("AND ESN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("INNER JOIN E_SISNJGSH ESJ ");
        sb.append("ON VST.A_SISNKAI_CD = ESJ.A_SISNKAI_CD ");
        sb.append("AND VST.A_SISNJGSH_CD = ESJ.A_SISNJGSH_CD ");
        sb.append("AND ESJ.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //抽出条件
        sb.append("WHERE  ");
        sb.append("VST.A_SITEN_CD = ? ");
        sb.append("AND VST.A_EIGYO_CD = ? ");
        sb.append("AND VST.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("AND VST.A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_ON + " ");

        // III-V1-5-1 削除開始
        ////CWK2-0280SI3 修正開始
        ////激甚運用中の場合
        //if (PublishingUtil.isSvreOpretion()) {
            //String secondarySchemeName = dscProxy.getSecondarySchema() + ".";
            //sb.append("UNION ALL ");

            //sb.append("SELECT ");
            //sb.append(HINT); //ヒント句
            ////取得項目
            //sb.append(" RTRIM(VST.A_SOTI_ID) AS A_SOTI_ID ");
            //sb.append(", VST.A_SITEN_CD AS A_SITEN_CD ");
            //sb.append(", NVL(RTRIM(ESI.A_SITEN_NM), '？？？？？') AS A_SITEN_NM ");
            //sb.append(", VST.A_EIGYO_CD AS A_EIGYO_CD ");
            //sb.append(", NVL(RTRIM(EEG.A_EIGYO_NM), '？？？？？') AS A_EIGYO_NM ");
            //sb.append(", VST.A_SC_CD AS A_SC_CD ");
            //sb.append(", NVL(RTRIM(ESC.A_SC_NM), '？？？？？？？？？？') AS A_SC_NM ");
            //sb.append(", RTRIM(VST.A_BILL_ID) AS A_BILL_ID ");
            //sb.append(", NVL(RTRIM(VKB.A_BILL_NM), '？？？？？？？？？？？？') AS A_BILL_NM ");
            ////v2_2-20追加行
            //sb.append(", NVL(RTRIM(VKB.A_BILL_KNM), '-') AS A_BILL_KNM ");
            //sb.append(", VST.A_FLOOR_CD AS A_FLOOR_CD ");
            //sb.append(", NVL(RTRIM(ESF.A_FLOOR_NM), '？？？？？') AS A_FLOOR_NM ");
            //sb.append(", NVL(RTRIM(VST.A_SOT_NM1), '？？？？？？？？？？？？？？？') AS A_SOT_NM1 ");
            //sb.append(", NVL(RTRIM(VST.A_SOT_NM2), '-') AS A_SOT_NM2 ");
            //sb.append(", RTRIM(LPAD(VST.A_GOKI, 4, '0')) AS A_GOKI ");
            //sb.append(", NVL(RTRIM(ESN.A_SISNKAI_NM), '？？？？？？？？？？？？？？？') AS A_SISNKAI_NM ");
            //sb.append(", NVL(RTRIM(ESJ.A_SISNJGSH_NM), '？？？？？？？？？？？？？？？') AS A_SISNJGSH_NM ");
            //sb.append(", NVL(RTRIM(EMC.A_CODE_PROP_NM), '？') AS A_BLRANK_NM ");
            //sb.append(", VST.A_KIKI_CD AS A_KIKI_CD ");
            ////結合エンティティ
            //sb.append("FROM " + secondarySchemeName + "E_SOTI VST ");
            //sb.append("INNER JOIN " + secondarySchemeName + "E_KIKIBILL VKB ");
            //sb.append("  LEFT JOIN E_MULTIPURP_CODE EMC ");
            //sb.append("  ON EMC.A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' ");
            //sb.append("  AND VKB.A_BLRANK_CD = EMC.A_CODE_PROP  ");

            //sb.append("ON VST.A_SITEN_CD = VKB.A_SITEN_CD ");
            //sb.append("AND VST.A_EIGYO_CD = VKB.A_EIGYO_CD ");
            //sb.append("AND VST.A_SC_CD = VKB.A_SC_CD ");
            //sb.append("AND VST.A_BILL_ID = VKB.A_BILL_ID ");
            //sb.append("AND VKB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            //sb.append("INNER JOIN E_SITEN ESI ");
            //sb.append("ON VST.A_SITEN_CD = ESI.A_SITEN_CD ");
            //sb.append("AND ESI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            //// CWK2-0171MA 削除開始
            ////sb.append("AND ESI.A_OPSSBT_CD = ? ");
            //// CWK2-0171MA 削除終了

            //sb.append("INNER JOIN E_EIGYO EEG ");
            //sb.append("ON VST.A_SITEN_CD = EEG.A_SITEN_CD ");
            //sb.append("AND VST.A_EIGYO_CD = EEG.A_EIGYO_CD ");
            //sb.append("AND EEG.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            //sb.append("INNER JOIN E_SC ESC ");
            //sb.append("ON VST.A_SITEN_CD = ESC.A_SITEN_CD  ");
            //sb.append("AND VST.A_EIGYO_CD = ESC.A_EIGYO_CD ");
            //sb.append("AND VST.A_SC_CD = ESC.A_SC_CD ");
            //sb.append("AND ESC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            //sb.append("INNER JOIN E_STFOOR ESF ");
            //sb.append("ON VST.A_FLOOR_CD = ESF.A_FLOOR_CD ");

            //sb.append("INNER JOIN E_SISNKAI ESN ");
            //sb.append("ON VST.A_SISNKAI_CD = ESN.A_SISNKAI_CD ");
            //sb.append("AND ESN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            //sb.append("INNER JOIN E_SISNJGSH ESJ ");
            //sb.append("ON VST.A_SISNKAI_CD = ESJ.A_SISNKAI_CD ");
            //sb.append("AND VST.A_SISNJGSH_CD = ESJ.A_SISNJGSH_CD ");
            //sb.append("AND ESJ.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            ////抽出条件
            //sb.append("WHERE  ");
            //sb.append("VST.A_SITEN_CD = ? ");
            //sb.append("AND VST.A_EIGYO_CD = ? ");
            //sb.append("AND VST.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            //sb.append("AND VST.A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_ON + " ");
        //}
        ////CWK2-0280SI3 修正終了
        // III-V1-5-1 削除終了

        sb.append("ORDER BY  ");
        sb.append("A_SITEN_CD ");
        sb.append(", A_EIGYO_CD ");
        sb.append(", A_SC_CD ");
        sb.append(", A_BILL_ID ");
        sb.append(", A_FLOOR_CD ");
        sb.append(", A_KIKI_CD ");
        sb.append(", A_GOKI ");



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
            SetupNewEquipMonitorBO row = new SetupNewEquipMonitorBO();
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setBlockCd(rs.getInt("A_SITEN_CD"));
            row.setBlockName(rs.getString("A_SITEN_NM"));
            row.setPrefCd(rs.getInt("A_EIGYO_CD"));
            row.setPrefName(rs.getString("A_EIGYO_NM"));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setScName(rs.getString("A_SC_NM"));
            row.setBillId(rs.getString("A_BILL_ID"));
            row.setBillName(rs.getString("A_BILL_NM"));
            //v2_2-20追加行
            row.setBillKnm(rs.getString("A_BILL_KNM"));
            row.setFloorCd(rs.getInt("A_FLOOR_CD"));
            row.setFloorName(rs.getString("A_FLOOR_NM"));
            row.setSotiName1(rs.getString("A_SOT_NM1"));
            row.setSotiName2(rs.getString("A_SOT_NM2"));
            row.setGoki(rs.getInt("A_GOKI"));
            row.setSisnKanName(rs.getString("A_SISNKAI_NM"));
            row.setSisnJgshName(rs.getString("A_SISNJGSH_NM"));
            row.setBillRankName(rs.getString("A_BLRANK_NM"));
            row.setKikiCd(rs.getLong("A_KIKI_CD"));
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
        SetupNewEquipMonitorBO param = (SetupNewEquipMonitorBO)ibo;

        //埋め込み文字設定
        //CWK2-0280SI3 修正開始
        // CWK2-0171MA 削除開始
        //ps.setInt(index++, param.getOpcSbtCd());
        // CWK2-0171MA 削除終了
        ////東西の激甚フラグが共に0(通常時)の場合
        //if (!PublishingUtil.isSvreOpretion()) {
        //    ps.setInt(index++, param.getOpcSbtCd());
        //}
        ps.setInt(index++, param.getSelectedBlockCd());
        ps.setInt(index++, param.getSelectedPreCd());

        // III-V1-5-1 削除開始
        ////激甚運用中の場合
        //if (PublishingUtil.isSvreOpretion()) {
            //// CWK2-0171MA 削除開始
            //////セカンダリスキーマの東西OPC識別
            ////if (param.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
            ////    ps.setInt(index++, OpsSbtCdConstants.WEST);
            ////} else {
            ////    ps.setInt(index++, OpsSbtCdConstants.EAST);
            ////}
            //// CWK2-0171MA 削除終了
            //ps.setInt(index++, param.getSelectedBlockCd());
            //ps.setInt(index++, param.getSelectedPreCd());
        //}
        // III-V1-5-1 削除終了
        //CWK2-0280SI3 修正終了

        return ps;
    }
}

/*
 * $Log: SelectSetupNewEquipMonitorSrchInfoSttnDAO.java,v $
 * Revision 1.3  2017/06/23 05:19:27  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
