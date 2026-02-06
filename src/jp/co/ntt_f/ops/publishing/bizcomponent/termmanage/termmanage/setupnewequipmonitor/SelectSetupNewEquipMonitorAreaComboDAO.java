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
// CWIII-0657 行修正
//import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;
//v2_2-20削除行
//import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 新設中設備監視設定画面（通常）のエリアコンボボックスの情報取得DAOクラスです。</p>
 * <p>[詳 細] 監視区域表示（災対・情報表示・お客様監視）画面から遷移した場合のみです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2007/02/09 v2_2-20 変更 <br>
 *            2017/01/23 CWIII-0657 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 後藤 正樹
 * @author 2007/02/09 小西仁志 v2_2-20変更
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 */
public final class SelectSetupNewEquipMonitorAreaComboDAO extends AbstractDblinkSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_NEW_EQUIP_MONITOR_AREA_COMBO_DAO";

    /**
     * ヒント句です。
     */
    //v2_2-20変更開始
    //private static final String HINT =
    //                DBUtil.createSelHint("", "SelectSetupNewEquipMonitorAreaComboDAO");
    private static final String HINT =
        DBUtil.createSelHint("LEADING(ETK) INDEX(ETK E_TS_KOAREA_N1) INDEX(ESI E_SITEN_N1) " +
                "INDEX(ETS E_TS_KAN_SET_SISN_N1) INDEX(SOTI E_SOTI_N17) USE_NL(ESI ETS SOTI)",
                "SelectSetupNewEquipMonitorAreaComboDAO");
    //v2_2-20変更終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupNewEquipMonitorAreaComboDAO.class);

    /**
     * OPC取得範囲です。
     */
    private int opcRange = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param newOpcRange OPC取得範囲
     */
    public SelectSetupNewEquipMonitorAreaComboDAO(String userId, int newOpcRange) {
        super(FUNCTION_NAME, userId);
        opcRange = newOpcRange;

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
        SetupNewEquipMonitorBO resMessage = (SetupNewEquipMonitorBO)bo;

        // 自ＯＰＣの場合、または、東西の場合
        if (opcRange == resMessage.getOpcSbtCd()
                || opcRange == (OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST)) {

            sb.append("SELECT ");
            sb.append(HINT);
            sb.append(" DISTINCT  ESI.A_SITEN_CD AS A_SITEN_CD ");
            //v2_2-20変更行
            //sb.append(",RTRIM(ESI.A_SITEN_NM) AS A_SITEN_NM ");
            sb.append(",ESI.A_SITEN_NM AS A_SITEN_NM ");

            sb.append("FROM  ");
            sb.append("E_TS_KOAREA ETK ");

            sb.append("INNER JOIN E_SOTI SOTI ");
            // 対象設定用監視設備資産管理会社を結合する
            sb.append("  INNER JOIN E_TS_KAN_SET_SISN ETS ");
            sb.append("      ON ETS.A_TERM_ID = ? ");
            sb.append("      AND ETS.A_USERKBN_CD = ? ");
            sb.append("      AND ETS.A_SISNKAI_CD = ( ");
            // 個別設定の場合のみ結合される
            sb.append("      CASE ETS.A_SETTEI_CD ");
            sb.append("          WHEN " + SetteiCdConstants.INDIVIDUAL + " THEN SOTI.A_SISNKAI_CD ");
            sb.append("          ELSE " + SetteiCdAllValConstants.ALL_VAL + " ");
            sb.append("      END) ");

            sb.append("ON ETK.A_SITEN_CD = SOTI.A_SITEN_CD ");
            sb.append("AND ETK.A_EIGYO_CD = SOTI.A_EIGYO_CD ");
            sb.append("AND ETK.A_SC_CD = SOTI.A_SC_CD ");
            sb.append("AND ETK.A_BILL_ID = SOTI.A_BILL_ID ");
            sb.append("AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            //v2_2-20削除行
            //sb.append("AND SOTI.A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_ON + " ");

            sb.append("INNER JOIN E_SITEN ESI ");
            sb.append("ON ETK.A_SITEN_CD = ESI.A_SITEN_CD ");
            sb.append("AND ESI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("WHERE  ");
            sb.append("ETK.A_TERM_ID = ? ");
            sb.append("AND ETK.A_USERKBN_CD = ? ");

        }

        // 東西の場合
        if (opcRange == (OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST)) {
            sb.append(" UNION ");
        }

        // 自ＯＰＣ以外も含まれる場合
        if (opcRange != resMessage.getOpcSbtCd()) {

            sb.append("SELECT ");
            sb.append(HINT);
            sb.append(" DISTINCT  ESI.A_SITEN_CD AS A_SITEN_CD ");
            //v2_2-20変更行
            //sb.append(",RTRIM(ESI.A_SITEN_NM) AS A_SITEN_NM ");
            sb.append(",ESI.A_SITEN_NM AS A_SITEN_NM ");

            sb.append("FROM  ");
            sb.append("E_TS_KOAREA ETK ");

            sb.append("INNER JOIN E_SOTI" + getDblinkName() + " SOTI ");
            // 対象設定用監視設備資産管理会社を結合する
            sb.append("  INNER JOIN E_TS_KAN_SET_SISN ETS ");
            sb.append("      ON ETS.A_TERM_ID = ? ");
            sb.append("      AND ETS.A_USERKBN_CD = ? ");
            sb.append("      AND ETS.A_SISNKAI_CD = ( ");
            // 個別設定の場合のみ結合される
            sb.append("      CASE ETS.A_SETTEI_CD ");
            sb.append("          WHEN " + SetteiCdConstants.INDIVIDUAL + " THEN SOTI.A_SISNKAI_CD ");
            sb.append("          ELSE " + SetteiCdAllValConstants.ALL_VAL + " ");
            sb.append("      END) ");

            sb.append("ON ETK.A_SITEN_CD = SOTI.A_SITEN_CD ");
            sb.append("AND ETK.A_EIGYO_CD = SOTI.A_EIGYO_CD ");
            sb.append("AND ETK.A_SC_CD = SOTI.A_SC_CD ");
            sb.append("AND ETK.A_BILL_ID = SOTI.A_BILL_ID ");
            sb.append("AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            //v2_2-20削除行
            //sb.append("AND SOTI.A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_ON + " ");

            sb.append("INNER JOIN E_SITEN ESI ");
            sb.append("ON ETK.A_SITEN_CD = ESI.A_SITEN_CD ");
            sb.append("AND ESI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            sb.append("WHERE  ");
            sb.append("ETK.A_TERM_ID = ? ");
            sb.append("AND ETK.A_USERKBN_CD = ? ");

        }
        //v2_2-20削除開始
        //sb.append("ORDER BY ");
        //sb.append("  A_SITEN_CD ");
        //v2_2-20削除終了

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

        List comboDetail   = new ArrayList();

        while (rs.next()) {
            SetupNewEquipMonitorBO row = new SetupNewEquipMonitorBO();
            row.setBlockCdCombo(rs.getInt("A_SITEN_CD"));
            row.setBlockNameCombo(rs.getString("A_SITEN_NM"));
            comboDetail.add(row);
        }

        return comboDetail;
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

        // 自ＯＰＣの場合、または、東西の場合
        if (opcRange == param.getOpcSbtCd()
                || opcRange == (OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST)) {
            //埋め込み文字設定
            ps.setString(index++, param.getTermId());
            ps.setInt(index++, param.getUserKbnCd());
            ps.setString(index++, param.getTermId());
            ps.setInt(index++, param.getUserKbnCd());

        }

        // 自ＯＰＣ以外も含まれる場合
        if (opcRange != param.getOpcSbtCd()) {
            //埋め込み文字設定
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