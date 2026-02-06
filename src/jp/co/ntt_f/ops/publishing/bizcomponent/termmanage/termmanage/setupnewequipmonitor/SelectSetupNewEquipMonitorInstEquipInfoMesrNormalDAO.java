package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupnewequipmonitor;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdAllValConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
// CWIII-0657 行修正
//import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 新設中設備監視設定設備一覧情報取得(通常運用)DAOクラスです。</p>
 * <p>[詳 細] 監視区域表示（災対・情報表示・お客様監視）画面から遷移した場合に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2007/01/18 v2_2-20 変更 <br>
 *            2017/01/23 CWIII-0657 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 後藤 正樹
 * @author 2007/01/18 小西仁志 v2_2-20変更
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 */
public final class SelectSetupNewEquipMonitorInstEquipInfoMesrNormalDAO extends
        AbstractDblinkSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_NEW_EQUIP_MONITOR_INST_EQUIP_INFO_MESR_NORMAL_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "SelectSetupNewEquipMonitorInstEquipInfoMesrNormalDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupNewEquipMonitorInstEquipInfoMesrNormalDAO.class);

    /**
     * OPC取得範囲です。
     */
    private int opcFlg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param opcRange OPC取得範囲
     */
    public SelectSetupNewEquipMonitorInstEquipInfoMesrNormalDAO(String userId, int opcRange) {
        super(FUNCTION_NAME, userId);
        opcFlg = opcRange;
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {
        StringBuffer sb = new StringBuffer();
        SetupNewEquipMonitorBO bo = (SetupNewEquipMonitorBO)ibo;

        if (opcFlg == bo.getOpcSbtCd() || opcFlg == (OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST)) {
            sb.append("SELECT ");
            sb.append(HINT); //ヒント句
            //取得項目
            sb.append("RTRIM(ESK.A_SOTI_ID) AS A_SOTI_ID ");
            sb.append(", ESK.A_SITEN_CD AS A_SITEN_CD ");
            sb.append(", NVL(RTRIM(ESI.A_SITEN_NM), '？？？？？') AS A_SITEN_NM ");
            sb.append(", ESK.A_EIGYO_CD AS A_EIGYO_CD ");
            sb.append(", NVL(RTRIM(EEG.A_EIGYO_NM), '？？？？？') AS A_EIGYO_NM ");
            sb.append(", ESK.A_SC_CD AS A_SC_CD ");
            sb.append(", NVL(RTRIM(ESC.A_SC_NM), '？？？？？？？？？？') AS A_SC_NM ");
            sb.append(", RTRIM(ESK.A_BILL_ID) AS A_BILL_ID ");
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
            //v2_2-20変更行
            //sb.append("FROM E_TS_SIN_SET_KAN ESK ");
            sb.append("FROM E_TS_SIN_SET_KANS22 ESK ");

            sb.append("INNER JOIN E_SOTI VST ");

            sb.append("  INNER JOIN E_KIKIBILL VKB ");

            sb.append("    LEFT JOIN E_MULTIPURP_CODE EMC ");
            sb.append("    ON EMC.A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' ");
            sb.append("    AND VKB.A_BLRANK_CD = EMC.A_CODE_PROP ");

            sb.append("  ON VST.A_BILL_ID = VKB.A_BILL_ID ");
            sb.append("  AND VKB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  INNER JOIN E_SITEN ESI ");
            sb.append("  ON VST.A_SITEN_CD = ESI.A_SITEN_CD ");
            sb.append("  AND ESI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  INNER JOIN E_EIGYO EEG ");
            sb.append("  ON VST.A_EIGYO_CD = EEG.A_EIGYO_CD ");
            sb.append("  AND EEG.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  INNER JOIN E_SC ESC ");
            sb.append("  ON VST.A_SC_CD = ESC.A_SC_CD ");
            sb.append("  AND ESC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  INNER JOIN E_STFOOR ESF ");
            sb.append("  ON VST.A_FLOOR_CD = ESF.A_FLOOR_CD ");

            sb.append("  INNER JOIN E_SISNKAI ESN ");
            // 対象設定用監視設備資産管理会社を結合する
            sb.append("    INNER JOIN E_TS_KAN_SET_SISN ETS ");
            sb.append("      ON ETS.A_TERM_ID = ? ");
            sb.append("      AND ETS.A_USERKBN_CD = ? ");
            sb.append("      AND ETS.A_SISNKAI_CD = ( ");
            // 個別設定の場合のみ結合される
            sb.append("      CASE ETS.A_SETTEI_CD ");
            sb.append("        WHEN " + SetteiCdConstants.INDIVIDUAL + " THEN ESN.A_SISNKAI_CD ");
            sb.append("        ELSE " + SetteiCdAllValConstants.ALL_VAL + " ");
            sb.append("      END) ");

            sb.append("  ON VST.A_SISNKAI_CD = ESN.A_SISNKAI_CD ");
            sb.append("  AND ESN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  INNER JOIN E_SISNJGSH ESJ ");
            sb.append("  ON VST.A_SISNKAI_CD = ESJ.A_SISNKAI_CD ");
            sb.append("  AND VST.A_SISNJGSH_CD = ESJ.A_SISNJGSH_CD ");
            sb.append("  AND ESJ.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("ON ESK.A_SITEN_CD = VST.A_SITEN_CD ");
            sb.append("AND ESK.A_EIGYO_CD = VST.A_EIGYO_CD ");
            sb.append("AND ESK.A_SC_CD = VST.A_SC_CD ");
            sb.append("AND ESK.A_BILL_ID = VST.A_BILL_ID ");
            sb.append("AND ESK.A_SOTI_ID = VST.A_SOTI_ID ");
            sb.append("AND ESK.A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + " ");
            sb.append("AND VST.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("AND VST.A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_ON + " ");

            //抽出条件
            sb.append("WHERE ");
            sb.append("ESK.A_TERM_ID = ? ");
            sb.append("AND ESK.A_USERKBN_CD = ? ");
        }

        if (opcFlg == (OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST)) {
            sb.append(" UNION ");
        }

        if (opcFlg == (bo.getOpcSbtCd() == OpsSbtCdConstants.EAST ? OpsSbtCdConstants.WEST : OpsSbtCdConstants.EAST)
              || opcFlg == (OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST)) {
            sb.append("SELECT ");
            sb.append(HINT); //ヒント句
            //取得項目
            sb.append("RTRIM(ESK.A_SOTI_ID) AS A_SOTI_ID ");
            sb.append(", ESK.A_SITEN_CD AS A_SITEN_CD ");
            sb.append(", NVL(RTRIM(ESI.A_SITEN_NM), '？？？？？') AS A_SITEN_NM ");
            sb.append(", ESK.A_EIGYO_CD AS A_EIGYO_CD ");
            sb.append(", NVL(RTRIM(EEG.A_EIGYO_NM), '？？？？？') AS A_EIGYO_NM ");
            sb.append(", ESK.A_SC_CD AS A_SC_CD ");
            sb.append(", NVL(RTRIM(ESC.A_SC_NM), '？？？？？？？？？？') AS A_SC_NM ");
            sb.append(", RTRIM(ESK.A_BILL_ID) AS A_BILL_ID ");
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
            //v2_2-20変更行
            //sb.append("FROM E_TS_SIN_SET_KAN ESK ");
            sb.append("FROM E_TS_SIN_SET_KANS22 ESK ");

            sb.append("INNER JOIN E_SOTI" + getDblinkName() + " VST ");

            sb.append("  INNER JOIN E_KIKIBILL" + getDblinkName() + " VKB ");

            sb.append("    LEFT JOIN E_MULTIPURP_CODE EMC ");
            sb.append("    ON EMC.A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' ");
            sb.append("    AND VKB.A_BLRANK_CD = EMC.A_CODE_PROP ");

            sb.append("  ON VST.A_BILL_ID = VKB.A_BILL_ID ");
            sb.append("  AND VKB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  INNER JOIN E_SITEN ESI ");
            sb.append("  ON VST.A_SITEN_CD = ESI.A_SITEN_CD ");
            sb.append("  AND ESI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  INNER JOIN E_EIGYO EEG ");
            sb.append("  ON VST.A_EIGYO_CD = EEG.A_EIGYO_CD ");
            sb.append("  AND EEG.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  INNER JOIN E_SC ESC ");
            sb.append("  ON VST.A_SC_CD = ESC.A_SC_CD ");
            sb.append("  AND ESC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  INNER JOIN E_STFOOR ESF ");
            sb.append("  ON VST.A_FLOOR_CD = ESF.A_FLOOR_CD ");

            sb.append("  INNER JOIN E_SISNKAI ESN ");
            // 対象設定用監視設備資産管理会社を結合する
            sb.append("    INNER JOIN E_TS_KAN_SET_SISN ETS ");
            sb.append("      ON ETS.A_TERM_ID = ? ");
            sb.append("      AND ETS.A_USERKBN_CD = ? ");
            sb.append("      AND ETS.A_SISNKAI_CD = ( ");
            // 個別設定の場合のみ結合される
            sb.append("      CASE ETS.A_SETTEI_CD ");
            sb.append("        WHEN " + SetteiCdConstants.INDIVIDUAL + " THEN ESN.A_SISNKAI_CD ");
            sb.append("        ELSE " + SetteiCdAllValConstants.ALL_VAL + " ");
            sb.append("      END) ");

            sb.append("  ON VST.A_SISNKAI_CD = ESN.A_SISNKAI_CD ");
            sb.append("  AND ESN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("  INNER JOIN E_SISNJGSH ESJ ");
            sb.append("  ON VST.A_SISNKAI_CD = ESJ.A_SISNKAI_CD ");
            sb.append("  AND VST.A_SISNJGSH_CD = ESJ.A_SISNJGSH_CD ");
            sb.append("  AND ESJ.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("ON ESK.A_SITEN_CD = VST.A_SITEN_CD ");
            sb.append("AND ESK.A_EIGYO_CD = VST.A_EIGYO_CD ");
            sb.append("AND ESK.A_SC_CD = VST.A_SC_CD ");
            sb.append("AND ESK.A_BILL_ID = VST.A_BILL_ID ");
            sb.append("AND ESK.A_SOTI_ID = VST.A_SOTI_ID ");
            sb.append("AND ESK.A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + " ");
            sb.append("AND VST.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("AND VST.A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_ON + " ");

            //抽出条件
            sb.append("WHERE ");
            sb.append("ESK.A_TERM_ID = ? ");
            sb.append("AND ESK.A_USERKBN_CD = ? ");
        }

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

        if (opcFlg == param.getOpcSbtCd()
                || opcFlg == (OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST)) {

            ps.setString(index++, param.getTermId());
            ps.setInt(index++, param.getUserKbnCd());
            ps.setString(index++, param.getTermId());
            ps.setInt(index++, param.getUserKbnCd());
        }

        if (opcFlg == (param.getOpcSbtCd() == OpsSbtCdConstants.EAST ? OpsSbtCdConstants.WEST : OpsSbtCdConstants.EAST)
               || opcFlg == (OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST)) {

            ps.setString(index++, param.getTermId());
            ps.setInt(index++, param.getUserKbnCd());
            ps.setString(index++, param.getTermId());
            ps.setInt(index++, param.getUserKbnCd());
        }
        return ps;
    }
}

/*
 * $Log$
 */