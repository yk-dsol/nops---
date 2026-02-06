package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.dispmonitorequip;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
//CWIII-0657 行修正
//import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorequip.DispMonitorEquipBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視設備表示 初期表示情報取得(通常運用)DAOクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 前画面が監視区域表示（災対端末・情報表示端末・お客様監視端末）だった場合に呼ばれます。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2007/02/15 v2_2-20 変更 <br>
 *            2017/01/23 CWIII-0657 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 上田 直樹
 * @author 2007/02/15 小西仁志 v2_2-20変更
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 */
public final class SelectDispMonitorMesrEquipDAO extends AbstractDblinkSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_DISP_MONITOR_MESR_EQUIP_DAO";

    /**
     * ヒント句です。
     */
    //v2_2-20変更行
    //private static final String HINT = DBUtil.createSelHint("", "SelectDispMonitorMesrEquipDAO");
    private static final String HINT = DBUtil.createSelHint(
            "INDEX(FOOR E_STFOOR_P) INDEX(SISN E_SISNKAI_N2) USE_NL(FOOR SISN)",
            "SelectDispMonitorMesrEquipDAO");

    //v2_2-20追加開始
    /**
     * ヒント句（INDEX:E_SOTI）です。
     */
    private static final String HINT_INDEX1 = "/*+ INDEX(SOTI E_SOTI_N2) */";

    /**
     * ヒント句（INDEX:E_TERM）です。
     */
    private static final String HINT_INDEX2 = "/*+ INDEX(E_TERM E_TERM_U1) */";

    /**
     * ヒント句（INDEX:E_TS_KAN_SET_SISN）です。
     */
    private static final String HINT_INDEX3 = "/*+ INDEX(E_TS_KAN_SET_SISN E_TS_KAN_SET_SISN_U2) */";

    /**
     * ヒント句（INDEX:E_SOTI）です。
     */
    private static final String HINT_INDEX4 = "/*+ INDEX(KSISN E_TS_KAN_SET_SISN_U2) "
        + "INDEX(KSINST E_TS_SIN_SET_KANS22_N1) INDEX(SOTI E_SOTI_N2) USE_NL(KSINST SOTI) */";

    /**
     * ヒント句（INDEX:E_CENTER_DIV）です。
     */
    private static final String HINT_INDEX5 = "/*+ INDEX(SOTI E_CENTER_DIV_N2) */";

    /**
     * ヒント句（INDEX:E_TS_KAN_SET_SISN）です。
     */
    private static final String HINT_INDEX6 = "/*+ INDEX(E_TS_KAN_SET_SISN E_TS_KAN_SET_SISN_U2) */";

    /**
     * ヒント句（INDEX:E_TERM）です。
     */
    private static final String HINT_INDEX7 = "/*+ INDEX(E_TERM E_TERM_U1) */";

    /**
     * ヒント句（INDEX:E_XFER）です。
     */
    private static final String HINT_INDEX8 = "/*+ INDEX(SOTI E_XFER_N3) */";

    /**
     * ヒント句（INDEX:E_TS_KAN_SET_SISN）です。
     */
    private static final String HINT_INDEX9 = "/*+ INDEX(E_TS_KAN_SET_SISN E_TS_KAN_SET_SISN_U2) */";

    /**
     * ヒント句（INDEX:E_TERM）です。
     */
    private static final String HINT_INDEX10 = "/*+ INDEX(E_TERM E_TERM_U1) */";

    /**
     * ヒント句（INDEX:E_XFERUNIT）です。
     */
    private static final String HINT_INDEX11 = "/*+ INDEX(SOTI E_XFERUNIT_N2) */";

    /**
     * ヒント句（INDEX:E_TS_KAN_SET_SISN）です。
     */
    private static final String HINT_INDEX12 = "/*+ INDEX(E_TS_KAN_SET_SISN E_TS_KAN_SET_SISN_U2) */";

    /**
     * ヒント句（INDEX:E_TERM）です。
     */
    private static final String HINT_INDEX13 = "/*+ INDEX(E_TERM E_TERM_U1) */";

    /**
     * ヒント句（INDEX:E_KANNIRE）です。
     */
    private static final String HINT_INDEX14 = "/*+ INDEX(SOTI E_KANNIRE_N2) */";

    /**
     * ヒント句（INDEX:E_TS_KAN_SET_SISN）です。
     */
    private static final String HINT_INDEX15 = "/*+ INDEX(E_TS_KAN_SET_SISN E_TS_KAN_SET_SISN_U2) */";

    /**
     * ヒント句（INDEX:E_TERM）です。
     */
    private static final String HINT_INDEX16 = "/*+ INDEX(E_TERM E_TERM_U1) */";
    //v2_2-20追加終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectDispMonitorMesrEquipDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザＩＤ
     */
    public SelectDispMonitorMesrEquipDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject newBo) {

        DispMonitorEquipBO equipBo = (DispMonitorEquipBO)newBo;
        StringBuffer sb = new StringBuffer();

        String dbLinkNm = "";

        // DBLINK名称の取得
        if (equipBo.getBillOpsKbn() != equipBo.getOpcSbtCd()) {
            dbLinkNm = getDblinkName();
        }

        sb.append("SELECT ");
        sb.append(HINT);
        sb.append("  SOTI.A_FLOOR_CD                    A_FLOOR_CD ");
        sb.append(" ,SOTI.A_GOKI                        A_GOKI ");
        sb.append(" ,SOTI.A_SOT_NM1                     A_SOT_NM1 ");
        sb.append(" ,NVL(RTRIM(SOTI.A_SOT_NM2),'-')     A_SOT_NM2 ");
        sb.append(" ,FOOR.A_FLOOR_NM                    A_FLOOR_NM ");
        sb.append(" ,SOTI.A_SOTI_ID                     A_SOTI_ID ");
        sb.append(" ,SISN.A_SISNKAI_NM                  A_SISNKAI_NM ");
        sb.append(" ,SOTI.A_KIKI_CD                     A_KIKI_CD ");
        sb.append("FROM ");

        // 監視装置(稼動中)
        sb.append(" (SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX1);
        sb.append("    SOTI.A_FLOOR_CD   A_FLOOR_CD ");
        sb.append("   ,SOTI.A_GOKI       A_GOKI ");
        sb.append("   ,SOTI.A_SOT_NM1    A_SOT_NM1 ");
        sb.append("   ,SOTI.A_SOT_NM2    A_SOT_NM2 ");
        sb.append("   ,SOTI.A_SOTI_ID    A_SOTI_ID ");
        sb.append("   ,SOTI.A_KIKI_CD    A_KIKI_CD ");
        sb.append("   ,SOTI.A_SISNKAI_CD A_SISNKAI_CD ");
        sb.append("  FROM       E_SOTI" + dbLinkNm + " SOTI ");
        sb.append("  INNER JOIN ( ");
        sb.append("    SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX2);
        sb.append("      NVL(KSISN.A_SETTEI_CD, ?) A_SETTEI_CD ");
        sb.append("     ,KSISN.A_SISNKAI_CD ");
        sb.append("    FROM ( ");
        sb.append("      SELECT ");
        sb.append("        A_TERM_ID ");
        sb.append("       ,A_USERKBN_CD ");
        sb.append("      FROM E_TERM ");
        sb.append("      WHERE A_TERM_ID = ? ");
        sb.append("      AND   A_USERKBN_CD = ? ) WTERM ");
        sb.append("    LEFT JOIN ( ");
        sb.append("      SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX3);
        sb.append("        A_SETTEI_CD ");
        sb.append("       ,A_SISNKAI_CD ");
        sb.append("       ,A_TERM_ID ");
        sb.append("       ,A_USERKBN_CD ");
        sb.append("      FROM E_TS_KAN_SET_SISN ");
        sb.append("      WHERE A_TERM_ID = ? ");
        sb.append("      AND   A_USERKBN_CD = ? ) KSISN ");
        sb.append("    ON  KSISN.A_TERM_ID = WTERM.A_TERM_ID ");
        sb.append("    AND KSISN.A_USERKBN_CD = WTERM.A_USERKBN_CD ) TERMSISN ");
        sb.append("  ON  TERMSISN.A_SETTEI_CD = ? ");
        sb.append("  OR  TERMSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("  AND TERMSISN.A_SETTEI_CD = ? ");
        sb.append("  OR  TERMSISN.A_SETTEI_CD = ? ");
        sb.append("  WHERE SOTI.A_GENYOU_FLG = ? ");
        sb.append("  AND   SOTI.A_SINSETU_FLG = ? ");
        sb.append("  AND   SOTI.A_BILL_ID = ? ");

        sb.append("  UNION ");

        // 監視装置(新設中)
        sb.append("  SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX4);
        sb.append("    SOTI.A_FLOOR_CD   A_FLOOR_CD ");
        sb.append("   ,SOTI.A_GOKI       A_GOKI ");
        sb.append("   ,SOTI.A_SOT_NM1    A_SOT_NM1 ");
        sb.append("   ,SOTI.A_SOT_NM2    A_SOT_NM2 ");
        sb.append("   ,SOTI.A_SOTI_ID    A_SOTI_ID ");
        sb.append("   ,SOTI.A_KIKI_CD    A_KIKI_CD ");
        sb.append("   ,SOTI.A_SISNKAI_CD A_SISNKAI_CD ");
        sb.append("  FROM       E_SOTI" + dbLinkNm + " SOTI ");
        sb.append("  INNER JOIN E_TS_KAN_SET_SISN KSISN ");
        sb.append("  ON  KSISN.A_TERM_ID = ? ");
        sb.append("  AND KSISN.A_USERKBN_CD = ?");
        sb.append("  AND KSISN.A_SETTEI_CD = ? ");
        sb.append("  OR  KSISN.A_TERM_ID = ? ");
        sb.append("  AND KSISN.A_USERKBN_CD = ?");
        sb.append("  AND KSISN.A_SETTEI_CD = ? ");
        sb.append("  AND KSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        //v2_2-20変更行
        //sb.append("  INNER JOIN E_TS_SIN_SET_KAN KSINST ");
        sb.append("  LEFT JOIN E_TS_SIN_SET_KANS22 KSINST ");
        //v2_2-20削除開始
        //sb.append("  ON  KSINST.A_TERM_ID = ? ");
        //sb.append("  AND KSINST.A_USERKBN_CD = ? ");
        //sb.append("  AND KSINST.A_SETTEI_CD = ? ");
        //sb.append("  AND SOTI.A_GENYOU_FLG = ? ");
        //sb.append("  AND SOTI.A_SINSETU_FLG = ? ");
        //sb.append("  AND SOTI.A_BILL_ID = ? ");
        //v2_2-20削除終了
        //v2_2-20変更行
        //sb.append("  OR  KSINST.A_TERM_ID = ? ");
        sb.append("  ON  KSINST.A_TERM_ID = ? ");
        sb.append("  AND KSINST.A_USERKBN_CD = ? ");
        sb.append("  AND KSINST.A_SETTEI_CD = ? ");
        sb.append("  AND KSINST.A_SOTI_ID = SOTI.A_SOTI_ID ");
        //v2_2-20変更行
        //sb.append("  AND SOTI.A_GENYOU_FLG = ? ");
        sb.append("  WHERE SOTI.A_GENYOU_FLG = ? ");
        sb.append("  AND SOTI.A_BILL_ID = ? ");
        //v2_2-20追加開始
        sb.append("  AND SOTI.A_SINSETU_FLG = ? ");
        sb.append("  AND KSINST.A_SOTI_ID IS NULL");
        //v2_2-20追加終了

        sb.append("  UNION ");

        // センタ接続装置
        sb.append("  SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX5);
        sb.append("    SOTI.A_FLOOR_CD        A_FLOOR_CD ");
        sb.append("   ,SOTI.A_GOKI            A_GOKI ");
        sb.append("   ,SOTI.A_CENTER_DIV_C_NM A_SOT_NM1 ");
        sb.append("   ,SOTI.A_CENTER_DIV_K_NM A_SOT_NM2 ");
        sb.append("   ,SOTI.A_CENTER_DIV_ID   A_SOTI_ID ");
        sb.append("   ,SOTI.A_KIKI_CD         A_KIKI_CD ");
        sb.append("   ,SOTI.A_SISNKAI_CD      A_SISNKAI_CD ");
        sb.append("  FROM       E_CENTER_DIV" + dbLinkNm + " SOTI ");
        sb.append("  INNER JOIN ( ");
        sb.append("    SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX6);
        sb.append("      NVL(KSISN.A_SETTEI_CD, ?) A_SETTEI_CD ");
        sb.append("     ,KSISN.A_SISNKAI_CD ");
        sb.append("    FROM ( ");
        sb.append("      SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX7);
        sb.append("        A_TERM_ID ");
        sb.append("       ,A_USERKBN_CD ");
        sb.append("      FROM E_TERM ");
        sb.append("      WHERE A_TERM_ID = ? ");
        sb.append("      AND   A_USERKBN_CD = ? ) WTERM ");
        sb.append("    LEFT JOIN ( ");
        sb.append("      SELECT ");
        sb.append("        A_SETTEI_CD ");
        sb.append("       ,A_SISNKAI_CD ");
        sb.append("       ,A_TERM_ID ");
        sb.append("       ,A_USERKBN_CD ");
        sb.append("      FROM E_TS_KAN_SET_SISN ");
        sb.append("      WHERE A_TERM_ID = ? ");
        sb.append("      AND   A_USERKBN_CD = ? ) KSISN ");
        sb.append("    ON  KSISN.A_TERM_ID = WTERM.A_TERM_ID ");
        sb.append("    AND KSISN.A_USERKBN_CD = WTERM.A_USERKBN_CD ) TERMSISN ");
        sb.append("  ON  TERMSISN.A_SETTEI_CD = ? ");
        sb.append("  OR  TERMSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("  AND TERMSISN.A_SETTEI_CD = ? ");
        sb.append("  OR  TERMSISN.A_SETTEI_CD = ? ");
        sb.append("  WHERE SOTI.A_GENYOU_FLG = ? ");
        sb.append("  AND   SOTI.A_BILL_ID = ? ");

        sb.append("  UNION ");

        // 情報転送装置
        sb.append("  SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX8);
        sb.append("    SOTI.A_FLOOR_CD   A_FLOOR_CD ");
        sb.append("   ,SOTI.A_GOKI       A_GOKI ");
        sb.append("   ,SOTI.A_XFER_CNM   A_SOT_NM1 ");
        sb.append("   ,SOTI.A_XFER_KNM   A_SOT_NM2 ");
        sb.append("   ,SOTI.A_XFER_ID    A_SOTI_ID ");
        sb.append("   ,SOTI.A_KIKI_CD    A_KIKI_CD ");
        sb.append("   ,SOTI.A_SISNKAI_CD A_SISNKAI_CD ");
        sb.append("  FROM       E_XFER" + dbLinkNm + " SOTI ");
        sb.append("  INNER JOIN ( ");
        sb.append("    SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX9);
        sb.append("      NVL(KSISN.A_SETTEI_CD, ?) A_SETTEI_CD ");
        sb.append("     ,KSISN.A_SISNKAI_CD ");
        sb.append("    FROM ( ");
        sb.append("      SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX10);
        sb.append("        A_TERM_ID ");
        sb.append("       ,A_USERKBN_CD ");
        sb.append("      FROM E_TERM ");
        sb.append("      WHERE A_TERM_ID = ? ");
        sb.append("      AND   A_USERKBN_CD = ? ) WTERM ");
        sb.append("    LEFT JOIN ( ");
        sb.append("      SELECT ");
        sb.append("        A_SETTEI_CD ");
        sb.append("       ,A_SISNKAI_CD ");
        sb.append("       ,A_TERM_ID ");
        sb.append("       ,A_USERKBN_CD ");
        sb.append("      FROM E_TS_KAN_SET_SISN ");
        sb.append("      WHERE A_TERM_ID = ? ");
        sb.append("      AND   A_USERKBN_CD = ? ) KSISN ");
        sb.append("    ON  KSISN.A_TERM_ID = WTERM.A_TERM_ID ");
        sb.append("    AND KSISN.A_USERKBN_CD = WTERM.A_USERKBN_CD ) TERMSISN ");
        sb.append("  ON  TERMSISN.A_SETTEI_CD = ? ");
        sb.append("  OR  TERMSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("  AND TERMSISN.A_SETTEI_CD = ? ");
        sb.append("  OR  TERMSISN.A_SETTEI_CD = ? ");
        sb.append("  WHERE SOTI.A_GENYOU_FLG = ? ");
        sb.append("  AND   SOTI.A_BILL_ID = ? ");

        sb.append("  UNION ");

        // 情報転送装置ユニット
        sb.append("  SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX11);
        sb.append("    SOTI.A_FLOOR_CD     A_FLOOR_CD ");
        sb.append("   ,SOTI.A_GOKI         A_GOKI ");
        sb.append("   ,SOTI.A_XFERUNIT_CNM A_SOT_NM1 ");
        sb.append("   ,SOTI.A_XFERUNIT_KNM A_SOT_NM2 ");
        sb.append("   ,SOTI.A_XFERUNIT_ID  A_SOTI_ID ");
        sb.append("   ,SOTI.A_KIKI_CD      A_KIKI_CD ");
        sb.append("   ,SOTI.A_SISNKAI_CD   A_SISNKAI_CD ");
        sb.append("  FROM       E_XFERUNIT" + dbLinkNm + " SOTI ");
        sb.append("  INNER JOIN ( ");
        sb.append("    SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX12);
        sb.append("      NVL(KSISN.A_SETTEI_CD, ?) A_SETTEI_CD ");
        sb.append("     ,KSISN.A_SISNKAI_CD ");
        sb.append("    FROM ( ");
        sb.append("      SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX13);
        sb.append("        A_TERM_ID ");
        sb.append("       ,A_USERKBN_CD ");
        sb.append("      FROM E_TERM ");
        sb.append("      WHERE A_TERM_ID = ? ");
        sb.append("      AND   A_USERKBN_CD = ? ) WTERM ");
        sb.append("    LEFT JOIN ( ");
        sb.append("      SELECT ");
        sb.append("        A_SETTEI_CD ");
        sb.append("       ,A_SISNKAI_CD ");
        sb.append("       ,A_TERM_ID ");
        sb.append("       ,A_USERKBN_CD ");
        sb.append("      FROM E_TS_KAN_SET_SISN ");
        sb.append("      WHERE A_TERM_ID = ? ");
        sb.append("      AND   A_USERKBN_CD = ? ) KSISN ");
        sb.append("    ON  KSISN.A_TERM_ID = WTERM.A_TERM_ID ");
        sb.append("    AND KSISN.A_USERKBN_CD = WTERM.A_USERKBN_CD ) TERMSISN ");
        sb.append("  ON  TERMSISN.A_SETTEI_CD = ? ");
        sb.append("  OR  TERMSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("  AND TERMSISN.A_SETTEI_CD = ? ");
        sb.append("  OR  TERMSISN.A_SETTEI_CD = ? ");
        sb.append("  WHERE SOTI.A_GENYOU_FLG = ? ");
        sb.append("  AND   SOTI.A_BILL_ID = ? ");

        sb.append("  UNION ");

        // 簡易ＲＥ
        sb.append("  SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX14);
        sb.append("    SOTI.A_FLOOR_CD    A_FLOOR_CD ");
        sb.append("   ,SOTI.A_GOKI        A_GOKI ");
        sb.append("   ,SOTI.A_KANNIRE_CNM A_SOT_NM1 ");
        sb.append("   ,SOTI.A_KANNIRE_KNM A_SOT_NM2 ");
        sb.append("   ,SOTI.A_KANNIRE_ID  A_SOTI_ID ");
        sb.append("   ,SOTI.A_KIKI_CD     A_KIKI_CD ");
        sb.append("   ,SOTI.A_SISNKAI_CD  A_SISNKAI_CD ");
        sb.append("  FROM       E_KANNIRE" + dbLinkNm + " SOTI ");
        sb.append("  INNER JOIN ( ");
        sb.append("    SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX15);
        sb.append("      NVL(KSISN.A_SETTEI_CD, ?) A_SETTEI_CD ");
        sb.append("     ,KSISN.A_SISNKAI_CD ");
        sb.append("    FROM ( ");
        sb.append("      SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX16);
        sb.append("        A_TERM_ID ");
        sb.append("       ,A_USERKBN_CD ");
        sb.append("      FROM E_TERM ");
        sb.append("      WHERE A_TERM_ID = ? ");
        sb.append("      AND   A_USERKBN_CD = ? ) WTERM ");
        sb.append("    LEFT JOIN ( ");
        sb.append("      SELECT ");
        sb.append("        A_SETTEI_CD ");
        sb.append("       ,A_SISNKAI_CD ");
        sb.append("       ,A_TERM_ID ");
        sb.append("       ,A_USERKBN_CD ");
        sb.append("      FROM E_TS_KAN_SET_SISN ");
        sb.append("      WHERE A_TERM_ID = ? ");
        sb.append("      AND   A_USERKBN_CD = ? ) KSISN ");
        sb.append("    ON  KSISN.A_TERM_ID = WTERM.A_TERM_ID ");
        sb.append("    AND KSISN.A_USERKBN_CD = WTERM.A_USERKBN_CD ) TERMSISN ");
        sb.append("  ON  TERMSISN.A_SETTEI_CD = ? ");
        sb.append("  OR  TERMSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("  AND TERMSISN.A_SETTEI_CD = ? ");
        sb.append("  OR  TERMSISN.A_SETTEI_CD = ? ");
        sb.append("  WHERE SOTI.A_GENYOU_FLG = ? ");
        sb.append("  AND   SOTI.A_BILL_ID = ?) SOTI ");

        // 資産管理会社
        sb.append("LEFT JOIN E_SISNKAI SISN ");
        sb.append("ON  SISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("AND SISN.A_GENYOU_FLG = ? ");
        // 設置フロア
        sb.append("INNER JOIN E_STFOOR FOOR ");
        sb.append("ON FOOR.A_FLOOR_CD = SOTI.A_FLOOR_CD ");

        sb.append("ORDER BY ");
        sb.append("  A_FLOOR_CD ");
        sb.append(" ,A_KIKI_CD ");
        sb.append(" ,A_GOKI ");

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
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        DispMonitorEquipBO bo = (DispMonitorEquipBO)ibo;
        int index = 1;

        // 監視装置(稼動中)
        ps.setInt   (index++, NullValueConstants.INT_NULL);
        ps.setString(index++, bo.getTermId());
        ps.setInt   (index++, bo.getUserKbnCd());
        ps.setString(index++, bo.getTermId());
        ps.setInt   (index++, bo.getUserKbnCd());
        ps.setInt   (index++, SetteiCdConstants.ALL);
        ps.setInt   (index++, SetteiCdConstants.INDIVIDUAL);
        ps.setInt   (index++, NullValueConstants.INT_NULL);
        ps.setInt   (index++, GenyouFlgConstants.FLAG_ON);
        ps.setInt   (index++, SinsetuFlgConstants.FLAG_OFF);
        ps.setString(index++, bo.getBillId());

        // 監視装置(新設中)
        ps.setString(index++, bo.getTermId());
        ps.setInt   (index++, bo.getUserKbnCd());
        ps.setInt   (index++, SetteiCdConstants.ALL);
        ps.setString(index++, bo.getTermId());
        ps.setInt   (index++, bo.getUserKbnCd());
        ps.setInt   (index++, SetteiCdConstants.INDIVIDUAL);
        //v2_2-20削除開始
        //ps.setString(index++, bo.getTermId());
        //ps.setInt   (index++, bo.getUserKbnCd());
        //ps.setInt   (index++, SetteiCdConstants.ALL);
        //ps.setInt   (index++, GenyouFlgConstants.FLAG_ON);
        //ps.setInt   (index++, SinsetuFlgConstants.FLAG_ON);
        //ps.setString(index++, bo.getBillId());
        //v2_2-20削除終了
        ps.setString(index++, bo.getTermId());
        ps.setInt   (index++, bo.getUserKbnCd());
        ps.setInt   (index++, SetteiCdConstants.INDIVIDUAL);
        //v2_2-20削除行
        //ps.setInt   (index++, SinsetuFlgConstants.FLAG_ON);
        //v2_2-20追加行
        ps.setInt   (index++, GenyouFlgConstants.FLAG_ON);
        ps.setString(index++, bo.getBillId());
        //v2_2-20追加行
        ps.setInt   (index++, SinsetuFlgConstants.FLAG_ON);

        // センタ接続装置
        ps.setInt   (index++, NullValueConstants.INT_NULL);
        ps.setString(index++, bo.getTermId());
        ps.setInt   (index++, bo.getUserKbnCd());
        ps.setString(index++, bo.getTermId());
        ps.setInt   (index++, bo.getUserKbnCd());
        ps.setInt   (index++, SetteiCdConstants.ALL);
        ps.setInt   (index++, SetteiCdConstants.INDIVIDUAL);
        ps.setInt   (index++, NullValueConstants.INT_NULL);
        ps.setInt   (index++, GenyouFlgConstants.FLAG_ON);
        ps.setString(index++, bo.getBillId());

        // 情報転送装置
        ps.setInt   (index++, NullValueConstants.INT_NULL);
        ps.setString(index++, bo.getTermId());
        ps.setInt   (index++, bo.getUserKbnCd());
        ps.setString(index++, bo.getTermId());
        ps.setInt   (index++, bo.getUserKbnCd());
        ps.setInt   (index++, SetteiCdConstants.ALL);
        ps.setInt   (index++, SetteiCdConstants.INDIVIDUAL);
        ps.setInt   (index++, NullValueConstants.INT_NULL);
        ps.setInt   (index++, GenyouFlgConstants.FLAG_ON);
        ps.setString(index++, bo.getBillId());

        // 情報転送装置ユニット
        ps.setInt   (index++, NullValueConstants.INT_NULL);
        ps.setString(index++, bo.getTermId());
        ps.setInt   (index++, bo.getUserKbnCd());
        ps.setString(index++, bo.getTermId());
        ps.setInt   (index++, bo.getUserKbnCd());
        ps.setInt   (index++, SetteiCdConstants.ALL);
        ps.setInt   (index++, SetteiCdConstants.INDIVIDUAL);
        ps.setInt   (index++, NullValueConstants.INT_NULL);
        ps.setInt   (index++, GenyouFlgConstants.FLAG_ON);
        ps.setString(index++, bo.getBillId());

        // 簡易ＲＥ
        ps.setInt   (index++, NullValueConstants.INT_NULL);
        ps.setString(index++, bo.getTermId());
        ps.setInt   (index++, bo.getUserKbnCd());
        ps.setString(index++, bo.getTermId());
        ps.setInt   (index++, bo.getUserKbnCd());
        ps.setInt   (index++, SetteiCdConstants.ALL);
        ps.setInt   (index++, SetteiCdConstants.INDIVIDUAL);
        ps.setInt   (index++, NullValueConstants.INT_NULL);
        ps.setInt   (index++, GenyouFlgConstants.FLAG_ON);
        ps.setString(index++, bo.getBillId());

        // 資産管理会社
        ps.setInt   (index++, GenyouFlgConstants.FLAG_ON);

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

            DispMonitorEquipBO rowBo = new DispMonitorEquipBO();

            // 設置フロア名称の設定
            rowBo.setFloorName(getDispFormat(rs.getString("A_FLOOR_NM"), 5));
            // 監視設備名称（共有）の設定
            rowBo.setSotiNameOwnership(getDispFormat(rs.getString("A_SOT_NM1"), 0));
            // 監視設備名称（個別）の設定
            rowBo.setSotiNameIndividual(rs.getString("A_SOT_NM2"));
            // 号機の設定
            rowBo.setGokiNum(new Integer(rs.getInt("A_GOKI")));
            // 資産管理会社名称の設定
            rowBo.setSisnkaiName(getDispFormat(rs.getString("A_SISNKAI_NM"), 20));
            list.add(rowBo);
        }
        return list;
    }

    /**
     * <p>[概 要] 文字列の取得結果を画面表示用に整形します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  str 整形対象文字列
     * @param  num "？"表示数
     * @return 整形後の文字列
     */
    private String getDispFormat(String str, int num) {
        if (str == null) {
            //null値の場合
            StringBuffer form = new StringBuffer("");
            for (int cntloop = 0; cntloop < num; cntloop++) {
                form.append("？");
            }
            str = form.toString();
        }
        // トリムして返却
        return str.trim();
    }
}

/*
 * $Log$
 */