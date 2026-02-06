package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdAllValConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.SisnkaiSbtConstants;
//CWK2-0312PT2 修正開始
//import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheInsertDAO;
//CWK2-0312PT2 修正終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 全国で通常運用時の対象設定用個別区域を登録する処理を行います。</p>
 * <p>[詳 細] 東西センタより情報を取得して登録処理を行います。<br>
 *            参照テーブル用のＤＢリンク名称が未設定の場合は、自サイトのみ参照します。
 * </p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/02/20 CWK2-0060SI3 対応。
 *            2006/06/06 CWK2-0193SI3 対応。
 *            2006/7/13 CWK2-0312PT2 対応。
 *            2006/9/19 CWK2-0169MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 木下 章子
 * @author 2006/02/20 榎本 只広 CWK2-0060SI3 性能改善
 * @author 2006/06/06 上間 祐芳 CWK2-0193SI3 性能改善
 * @author 2006/7/13 戸谷 孝太郎 CWK2-0312PT2 バグ修正
 * @author 2006/9/19 西田 淳 CWK2-0169MA バグ修正
 * @see AbstractDisableStatementCacheInsertDAO
 */
//CWK2-0312PT2 修正開始
//public final class InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO extends AbstractInsertDAO {
public final class InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO extends AbstractDisableStatementCacheInsertDAO {
//CWK2-0312PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO.java,v 1.5 2017/06/26 09:13:24 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "INSERT_SETUP_MONITOR_AREA_MESR_INFO_CUST_TERM_BIL_NML_DAO";

    //CWK2-0193SI3 削除開始
//    /**
//     * 参照テーブル数（監視装置、情報転送装置、センタ接続装置、情報転送装置ユニット装置、簡易ＲＥ装置）を表す
//     */
//    private static final int SOTI_TABLE_NUM = 5;
    //CWK2-0193SI3 削除終了

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        MesrTerminalBO param = (MesrTerminalBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append("INSERT ");
        sb.append(DBUtil.createInsHint("", "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));

        sb.append("INTO ");
        sb.append("E_TS_KOAREA" + param.getDbLinkNmInsert() + " ");  //対象設定用個別区域

        sb.append("SELECT ");
        sb.append(" (A_TS_KOAREA_ID_SEQ.NEXTVAL" + param.getDbLinkNmInsert() + ") ");
        sb.append(",ALLBILL.A_SITEN_CD ");
        sb.append(",ALLBILL.A_EIGYO_CD ");
        sb.append(",ALLBILL.A_SC_CD ");
        sb.append(",ALLBILL.A_BILL_ID ");
        sb.append(",? ");
        sb.append(",? ");
        sb.append(",SYSDATE ");
        sb.append(",? ");
        sb.append("FROM ");
        // ↓ ビル、エリア情報（自センタ、対向センタ含む）
        sb.append("( ");
        // ↓ 対象設定用監視設定 -----------------------------------------------
        sb.append("  SELECT ");
        sb.append("  AREABILL.A_SITEN_CD ");
        sb.append("  ,AREABILL.A_EIGYO_CD ");
        sb.append("  ,AREABILL.A_SC_CD ");
        sb.append("  ,AREABILL.A_BILL_ID ");
        sb.append("  FROM ");
        sb.append("  ( ");
        sb.append("    SELECT ");
        //CWK2-0193SI3 修正開始
//        //CWK2-0060SI3 修正開始
//        sb.append(" /*+ INDEX(TSAREA E_TS_KAN_AREA_N1) */ ");
//        //CWK2-0060SI3 修正終了
        //CWK2-0193SI3 修正終了
        sb.append("    BILL.A_SITEN_CD ");
        sb.append("    ,BILL.A_EIGYO_CD ");
        sb.append("    ,BILL.A_SC_CD ");
        sb.append("    ,BILL.A_BILL_ID ");
        sb.append("    FROM  ");

        //CWK2-0193SI3 追加開始
        if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
            // ▼資産管理会社識別がビル資産の場合
            sb.append("    ( ");
            sb.append("      SELECT ");
            sb.append(DBUtil.createSelHint("INDEX(BILSISN E_TS_KAN_SISN_U2)",
                    "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
            sb.append("      BILL.A_SITEN_CD ");
            sb.append("      ,BILL.A_EIGYO_CD ");
            sb.append("      ,BILL.A_SC_CD ");
            sb.append("      ,BILL.A_BILL_ID ");
            sb.append("      FROM  ");
        }

        sb.append("      ( ");
        sb.append("        SELECT ");
        sb.append("        BILL.A_SITEN_CD ");
        sb.append("        ,BILL.A_EIGYO_CD ");
        sb.append("        ,BILL.A_SC_CD ");
        sb.append("        ,BILL.A_BILL_ID ");
        sb.append("        ,BILL.A_SISNKAI_CD ");
        sb.append("        FROM ");
        sb.append("        ( ");
        sb.append("          SELECT ");
        sb.append(DBUtil.createSelHint("PUSH_SUBQ INDEX(BILL E_KIKIBILL_N8)",
                "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
        sb.append("          BILL.A_SITEN_CD ");
        sb.append("          ,BILL.A_EIGYO_CD ");
        sb.append("          ,BILL.A_SC_CD ");
        sb.append("          ,BILL.A_BILL_ID ");
        sb.append("          ,BILL.A_SISNKAI_CD ");
        sb.append("          FROM E_KIKIBILL BILL ");
        sb.append("          WHERE BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        if (param.getSetteiCd() == SetteiCdConstants.EXBIZ_EQUIP_ON) {
            // ▼設定状況ＣＤが業拡有の場合
            sb.append("            AND BILL.A_GYOUKAKU_FLG = " + GyoukakuFlgConstants.FLAG_ON + " ");
        }
        sb.append("        ) BILL ");
        sb.append("        WHERE ");
        sb.append("        EXISTS (");
        sb.append("          SELECT ");
        //▼資産管理会社識別が設備資産の場合
        if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
            sb.append(DBUtil.createSelHint("INDEX(BILSISN E_TS_KAN_SISN_U2) INDEX(SETSISN E_TS_KAN_SET_SISN_U2)",
                    "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
        } else {
            sb.append(DBUtil.createSelHint("INDEX(SETSISN E_TS_KAN_SET_SISN_U2)",
                    "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
        }
        sb.append("          'X' ");
        sb.append("          FROM ");
        sb.append("          ( ");
        sb.append("          SELECT ");
        sb.append(DBUtil.createSelHint("INDEX(SOTI E_SOTI_N15)", "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
        sb.append("          A_BILL_ID, A_SISNKAI_CD ");
        sb.append("          FROM E_SOTI SOTI ");
        sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("          UNION ");
        sb.append("          SELECT ");
        sb.append(DBUtil.createSelHint("INDEX(SOTI E_XFER_N4)", "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
        sb.append("          A_BILL_ID, A_SISNKAI_CD ");
        sb.append("          FROM E_XFER SOTI ");
        sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("          UNION ");
        sb.append("          SELECT ");
        sb.append(DBUtil.createSelHint("INDEX(SOTI E_CENTER_DIV_N5)",
                "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
        sb.append("          A_BILL_ID, A_SISNKAI_CD ");
        sb.append("          FROM E_CENTER_DIV SOTI ");
        sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("          UNION ");
        sb.append("          SELECT ");
        sb.append(DBUtil.createSelHint("INDEX(SOTI E_XFERUNIT_N4)", "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
        sb.append("          A_BILL_ID, A_SISNKAI_CD ");
        sb.append("          FROM E_XFERUNIT SOTI ");
        sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("          UNION ");
        sb.append("          SELECT ");
        sb.append(DBUtil.createSelHint("INDEX(SOTI E_KANNIRE_N3)", "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
        sb.append("          A_BILL_ID, A_SISNKAI_CD ");
        sb.append("          FROM E_KANNIRE SOTI ");
        sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("          ) ASOTI ");
        if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
            //▼資産管理会社識別が設備資産の場合
            sb.append("          , E_TS_KAN_SISN BILSISN ");
        }
        sb.append("          , E_TS_KAN_SET_SISN SETSISN ");
        sb.append("          WHERE ");
        sb.append("          BILL.A_BILL_ID = ASOTI.A_BILL_ID ");
        if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
            //▼資産管理会社識別が設備資産の場合
            sb.append("          AND ASOTI.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
            sb.append("          AND BILSISN.A_TERM_ID = ? ");
            sb.append("          AND BILSISN.A_USERKBN_CD = ? ");
        }
        sb.append("          AND (   SETSISN.A_SISNKAI_CD = ASOTI.A_SISNKAI_CD ");
        sb.append("               OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + " ) ");
        sb.append("          AND SETSISN.A_TERM_ID = ? ");
        sb.append("          AND SETSISN.A_USERKBN_CD = ? ");
        sb.append("          ) ");

        // ＤＢリンク名が存在した場合、対向サイトの情報を参照する。
// CWK2-0169MA 修正行
//        if (param.getDbLinkNm() != null && param.getDbLinkNm() != "") {
        if (param.getDbLinkNm() != null && !param.getDbLinkNm().equals("")) {
            sb.append("        UNION ");
            sb.append("        SELECT ");
            sb.append("        BILL.A_SITEN_CD ");
            sb.append("        ,BILL.A_EIGYO_CD ");
            sb.append("        ,BILL.A_SC_CD ");
            sb.append("        ,BILL.A_BILL_ID ");
            sb.append("        ,BILL.A_SISNKAI_CD ");
            sb.append("        FROM ");
            sb.append("        ( ");
            sb.append("          SELECT ");
            sb.append(DBUtil.createSelHint("PUSH_SUBQ INDEX(BILL E_KIKIBILL_N8)",
                    "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
            sb.append("          BILL.A_SITEN_CD ");
            sb.append("          ,BILL.A_EIGYO_CD ");
            sb.append("          ,BILL.A_SC_CD ");
            sb.append("          ,BILL.A_BILL_ID ");
            sb.append("          ,BILL.A_SISNKAI_CD ");
            sb.append("          FROM E_KIKIBILL" + param.getDbLinkNm() + " BILL ");
            sb.append("          WHERE BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            if (param.getSetteiCd() == SetteiCdConstants.EXBIZ_EQUIP_ON) {
                // ▼設定状況ＣＤが業拡有の場合
                sb.append("            AND BILL.A_GYOUKAKU_FLG = " + GyoukakuFlgConstants.FLAG_ON + " ");
            }
            sb.append("        ) BILL ");
            sb.append("        WHERE ");
            sb.append("        EXISTS (");
            sb.append("          SELECT ");
            //▼資産管理会社識別が設備資産の場合
            if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
                sb.append(DBUtil.createSelHint("INDEX(E_TS_KAN_SISN E_TS_KAN_SISN_U2)"
                        + " INDEX(E_TS_KAN_SET_SISN E_TS_KAN_SET_SISN_U2)",
                        "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
            } else {
                sb.append(DBUtil.createSelHint("INDEX(E_TS_KAN_SET_SISN E_TS_KAN_SET_SISN_U2)",
                        "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
            }
            sb.append("          'X' ");
            sb.append("          FROM ");
            sb.append("          ( ");
            sb.append("          SELECT ");
            sb.append(DBUtil.createSelHint("INDEX(SOTI E_SOTI_N15)",
                    "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
            sb.append("          A_BILL_ID, A_SISNKAI_CD ");
            sb.append("          FROM E_SOTI" + param.getDbLinkNm() + " SOTI ");
            sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("          UNION ");
            sb.append("          SELECT ");
            sb.append(DBUtil.createSelHint("INDEX(SOTI E_XFER_N4)", "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
            sb.append("          A_BILL_ID, A_SISNKAI_CD ");
            sb.append("          FROM E_XFER" + param.getDbLinkNm() + " SOTI ");
            sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("          UNION ");
            sb.append("          SELECT ");
            sb.append(DBUtil.createSelHint("INDEX(SOTI E_CENTER_DIV_N5)",
                    "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
            sb.append("          A_BILL_ID, A_SISNKAI_CD ");
            sb.append("          FROM E_CENTER_DIV" + param.getDbLinkNm() + " SOTI ");
            sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("          UNION ");
            sb.append("          SELECT ");
            sb.append(DBUtil.createSelHint("INDEX(SOTI E_XFERUNIT_N4)",
                    "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
            sb.append("          A_BILL_ID, A_SISNKAI_CD ");
            sb.append("          FROM E_XFERUNIT" + param.getDbLinkNm() + " SOTI ");
            sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("          UNION ");
            sb.append("          SELECT ");
            sb.append(DBUtil.createSelHint("INDEX(SOTI E_KANNIRE_N3)",
                    "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
            sb.append("          A_BILL_ID, A_SISNKAI_CD ");
            sb.append("          FROM E_KANNIRE" + param.getDbLinkNm() + " SOTI ");
            sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("          ) ASOTI ");
            if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
                //▼資産管理会社識別が設備資産の場合
                sb.append("          , E_TS_KAN_SISN" + param.getDbLinkNm() + " ");
            }
            sb.append("          , E_TS_KAN_SET_SISN" + param.getDbLinkNm() + " ");
            sb.append("          WHERE ");
            sb.append("          BILL.A_BILL_ID = ASOTI.A_BILL_ID ");
            if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
                //▼資産管理会社識別が設備資産の場合
                sb.append("          AND ASOTI.A_SISNKAI_CD = E_TS_KAN_SISN.A_SISNKAI_CD ");
                sb.append("          AND E_TS_KAN_SISN.A_TERM_ID = ? ");
                sb.append("          AND E_TS_KAN_SISN.A_USERKBN_CD = ? ");
            }
            sb.append("          AND (   E_TS_KAN_SET_SISN.A_SISNKAI_CD = ASOTI.A_SISNKAI_CD ");
            sb.append("               OR E_TS_KAN_SET_SISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + " ) ");
            sb.append("          AND E_TS_KAN_SET_SISN.A_TERM_ID = ? ");
            sb.append("          AND E_TS_KAN_SET_SISN.A_USERKBN_CD = ? ");
            sb.append("          ) ");
        }

        if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
            // ▼資産管理会社識別がビル資産の場合
            sb.append("      ) BILL ");
            sb.append("      , E_TS_KAN_SISN BILSISN ");
            sb.append("      WHERE ");
            sb.append("      BILSISN.A_TERM_ID = ? ");
            sb.append("      AND BILSISN.A_USERKBN_CD = ? ");
            sb.append("      AND BILL.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
        }

        sb.append("    ) BILL ");
        sb.append("    , E_TS_KAN_AREA TSAREA ");
        sb.append("    WHERE ");
        sb.append("    TSAREA.A_TERM_ID = ? ");
        sb.append("    AND TSAREA.A_USERKBN_CD = ? ");
        sb.append("    AND TSAREA.A_SITEN_CD = BILL.A_SITEN_CD ");
        sb.append("    AND ( ");
        sb.append("         ( TSAREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
        sb.append("           AND TSAREA.A_SC_CD = BILL.A_SC_CD ");
        sb.append("           AND TSAREA.A_SETTEI_CD = 3 ");
        sb.append("         ) ");
        sb.append("         OR ( TSAREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
        sb.append("              AND TSAREA.A_SC_CD = 0 ");
        sb.append("              AND TSAREA.A_SETTEI_CD = 2 ) ");
        sb.append("         OR ( TSAREA.A_EIGYO_CD = 0 ");
        sb.append("              AND TSAREA.A_SC_CD = 0 ");
        sb.append("              AND TSAREA.A_SETTEI_CD = 1 ) ");
        sb.append("        ) ");
        sb.append("  ) AREABILL");

        sb.append("  UNION");

        // 対象設定用監視設備資産管理会社(ビル個別)
        sb.append("  SELECT ");
        sb.append(DBUtil.createSelHint("INDEX(KANBILL E_TS_KAN_BILL_N1)",
                "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
        sb.append("  KANBILL.A_SITEN_CD ");
        sb.append("  ,KANBILL.A_EIGYO_CD ");
        sb.append("  ,KANBILL.A_SC_CD ");
        sb.append("  ,KANBILL.A_BILL_ID ");
        sb.append("  FROM ");

        sb.append("  ( ");
        sb.append("    SELECT ");
        sb.append("    BILL.A_SITEN_CD ");
        sb.append("    ,BILL.A_EIGYO_CD ");
        sb.append("    ,BILL.A_SC_CD ");
        sb.append("    ,BILL.A_BILL_ID ");
        sb.append("    ,BILL.A_SISNKAI_CD ");
        sb.append("    FROM ");
        sb.append("    ( ");
        sb.append("      SELECT ");
        sb.append(DBUtil.createSelHint("PUSH_SUBQ INDEX(BILL E_KIKIBILL_N8)",
                "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
        sb.append("      BILL.A_SITEN_CD ");
        sb.append("      ,BILL.A_EIGYO_CD ");
        sb.append("      ,BILL.A_SC_CD ");
        sb.append("      ,BILL.A_BILL_ID ");
        sb.append("      ,BILL.A_SISNKAI_CD ");
        sb.append("      FROM E_KIKIBILL BILL ");
        sb.append("      WHERE BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("    ) BILL ");
        sb.append("    WHERE ");
        sb.append("    EXISTS (");
        sb.append("      SELECT ");
        sb.append(DBUtil.createSelHint("INDEX(SETSISN E_TS_KAN_SET_SISN_U2)",
                "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
        sb.append("      'X' ");
        sb.append("      FROM ");
        sb.append("      ( ");
        sb.append("      SELECT ");
        sb.append(DBUtil.createSelHint("INDEX(SOTI E_SOTI_N15)", "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
        sb.append("      A_BILL_ID, A_SISNKAI_CD ");
        sb.append("      FROM E_SOTI SOTI ");
        sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("      UNION ");
        sb.append("      SELECT ");
        sb.append(DBUtil.createSelHint("INDEX(SOTI E_XFER_N4)", "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
        sb.append("      A_BILL_ID, A_SISNKAI_CD ");
        sb.append("      FROM E_XFER SOTI ");
        sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("      UNION ");
        sb.append("      SELECT ");
        sb.append(DBUtil.createSelHint("INDEX(SOTI E_CENTER_DIV_N5)",
                "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
        sb.append("      A_BILL_ID, A_SISNKAI_CD ");
        sb.append("      FROM E_CENTER_DIV SOTI ");
        sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("      UNION ");
        sb.append("      SELECT ");
        sb.append(DBUtil.createSelHint("INDEX(SOTI E_XFERUNIT_N4)", "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
        sb.append("      A_BILL_ID, A_SISNKAI_CD ");
        sb.append("      FROM E_XFERUNIT SOTI ");
        sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("      UNION ");
        sb.append("      SELECT ");
        sb.append(DBUtil.createSelHint("INDEX(SOTI E_KANNIRE_N3)", "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
        sb.append("      A_BILL_ID, A_SISNKAI_CD ");
        sb.append("      FROM E_KANNIRE SOTI ");
        sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("      ) ASOTI ");
        sb.append("      , E_TS_KAN_SET_SISN SETSISN ");
        sb.append("      WHERE ");
        sb.append("      BILL.A_BILL_ID = ASOTI.A_BILL_ID ");
        sb.append("      AND (   SETSISN.A_SISNKAI_CD = ASOTI.A_SISNKAI_CD ");
        sb.append("           OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + " ) ");
        sb.append("      AND SETSISN.A_TERM_ID = ? ");
        sb.append("      AND SETSISN.A_USERKBN_CD = ? ");
        sb.append("      ) ");

        // ＤＢリンク名が存在した場合、対向サイトの情報を参照する。
// CWK2-0169MA修正行
//        if (param.getDbLinkNm() != null && param.getDbLinkNm() != "")) {
        if (param.getDbLinkNm() != null && !param.getDbLinkNm().equals("")) {
            sb.append("    UNION ");
            sb.append("    SELECT ");
            sb.append("    BILL.A_SITEN_CD ");
            sb.append("    ,BILL.A_EIGYO_CD ");
            sb.append("    ,BILL.A_SC_CD ");
            sb.append("    ,BILL.A_BILL_ID ");
            sb.append("    ,BILL.A_SISNKAI_CD ");
            sb.append("    FROM ");
            sb.append("    ( ");
            sb.append("      SELECT ");
            sb.append(DBUtil.createSelHint("PUSH_SUBQ INDEX(BILL E_KIKIBILL_N8)",
                    "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
            sb.append("      BILL.A_SITEN_CD ");
            sb.append("      ,BILL.A_EIGYO_CD ");
            sb.append("      ,BILL.A_SC_CD ");
            sb.append("      ,BILL.A_BILL_ID ");
            sb.append("      ,BILL.A_SISNKAI_CD ");
            sb.append("      FROM E_KIKIBILL" + param.getDbLinkNm() + " BILL ");
            sb.append("      WHERE BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("    ) BILL ");
            sb.append("    WHERE ");
            sb.append("    EXISTS (");
            sb.append("      SELECT ");
            sb.append(DBUtil.createSelHint("INDEX(E_TS_KAN_SET_SISN E_TS_KAN_SET_SISN_U2)",
                    "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
            sb.append("      'X' ");
            sb.append("      FROM ");
            sb.append("      ( ");
            sb.append("      SELECT ");
            sb.append(DBUtil.createSelHint("INDEX(SOTI E_SOTI_N15)",
                    "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
            sb.append("      A_BILL_ID, A_SISNKAI_CD ");
            sb.append("      FROM E_SOTI" + param.getDbLinkNm() + " SOTI ");
            sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("      UNION ");
            sb.append("      SELECT ");
            sb.append(DBUtil.createSelHint("INDEX(SOTI E_XFER_N4)", "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
            sb.append("      A_BILL_ID, A_SISNKAI_CD ");
            sb.append("      FROM E_XFER" + param.getDbLinkNm() + " SOTI ");
            sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("      UNION ");
            sb.append("      SELECT ");
            sb.append(DBUtil.createSelHint("INDEX(SOTI E_CENTER_DIV_N5)",
                    "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
            sb.append("      A_BILL_ID, A_SISNKAI_CD ");
            sb.append("      FROM E_CENTER_DIV" + param.getDbLinkNm() + " SOTI ");
            sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("      UNION ");
            sb.append("      SELECT ");
            sb.append(DBUtil.createSelHint("INDEX(SOTI E_XFERUNIT_N4)",
                    "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
            sb.append("      A_BILL_ID, A_SISNKAI_CD ");
            sb.append("      FROM E_XFERUNIT" + param.getDbLinkNm() + " SOTI ");
            sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("      UNION ");
            sb.append("      SELECT ");
            sb.append(DBUtil.createSelHint("INDEX(SOTI E_KANNIRE_N3)",
                    "InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO"));
            sb.append("      A_BILL_ID, A_SISNKAI_CD ");
            sb.append("      FROM E_KANNIRE" + param.getDbLinkNm() + " SOTI ");
            sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("      ) ASOTI ");
            sb.append("      , E_TS_KAN_SET_SISN" + param.getDbLinkNm() + " ");
            sb.append("      WHERE ");
            sb.append("      BILL.A_BILL_ID = ASOTI.A_BILL_ID ");
            sb.append("      AND (   E_TS_KAN_SET_SISN.A_SISNKAI_CD = ASOTI.A_SISNKAI_CD ");
            sb.append("           OR E_TS_KAN_SET_SISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + " ) ");
            sb.append("      AND E_TS_KAN_SET_SISN.A_TERM_ID = ? ");
            sb.append("      AND E_TS_KAN_SET_SISN.A_USERKBN_CD = ? ");
            sb.append("      ) ");
        }
        sb.append("  ) BILL ");
        sb.append("  , E_TS_KAN_BILL KANBILL ");

        sb.append("  WHERE ");
        sb.append("  BILL.A_SITEN_CD = KANBILL.A_SITEN_CD ");
        sb.append("  AND BILL.A_EIGYO_CD = KANBILL.A_EIGYO_CD ");
        sb.append("  AND BILL.A_SC_CD = KANBILL.A_SC_CD ");
        sb.append("  AND BILL.A_BILL_ID  = KANBILL.A_BILL_ID ");
        sb.append("  AND KANBILL.A_TERM_ID =  ? ");
        sb.append("  AND KANBILL.A_USERKBN_CD = ? ");
        sb.append(") ALLBILL ");
        //CWK2-0193SI3 追加終了

        //CWK2-0193SI3 削除開始
//        sb.append("    ( ");
//        sb.append("      SELECT ");
//        //CWK2-0060SI3 修正開始
//        // ▼資産管理会社識別がビル資産の場合
//        if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
//            sb.append(" /*+ INDEX(BILSISN E_TS_KAN_SISN_U2) */ ");
//        }
//        //CWK2-0060SI3 修正終了
//        sb.append("      BILL.A_SITEN_CD ");
//        sb.append("      ,BILL.A_EIGYO_CD ");
//        sb.append("      ,BILL.A_SC_CD ");
//        sb.append("      ,BILL.A_BILL_ID ");
//        sb.append("      FROM ");
//        sb.append("      E_KIKIBILL BILL ");
//        // ▼資産管理会社識別がビル資産の場合
//        if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
//            sb.append("      ,E_TS_KAN_SISN BILSISN ");
//        }
//        sb.append("      WHERE ");
//        sb.append("      BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//        // ▼資産管理会社識別がビル資産の場合
//        if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
//            sb.append("      AND BILSISN.A_TERM_ID =  ? ");
//            sb.append("      AND BILSISN.A_USERKBN_CD = ? ");
//            sb.append("      AND BILL.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
//        // ▼設定状況ＣＤが業拡有の場合
//        } else if (param.getSetteiCd() == SetteiCdConstants.EXBIZ_EQUIP_ON) {
//            sb.append("      AND BILL.A_GYOUKAKU_FLG = " + GyoukakuFlgConstants.FLAG_ON + " ");
//        }
//
//        // ＤＢリンク名が存在した場合、対向サイトの情報を参照する。
//        if (param.getDbLinkNm() != null && param.getDbLinkNm() != "") {
//
//            sb.append("      UNION ALL");
//            sb.append("      SELECT ");
//            //CWK2-0060SI3 修正開始
//            // ▼資産管理会社識別がビル資産の場合
//            if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
//                sb.append(" /*+ INDEX(BILSISN E_TS_KAN_SISN_U2) */ ");
//            }
//            //CWK2-0060SI3 修正終了
//            sb.append("      BILL.A_SITEN_CD ");
//            sb.append("      ,BILL.A_EIGYO_CD ");
//            sb.append("      ,BILL.A_SC_CD ");
//            sb.append("      ,BILL.A_BILL_ID ");
//            sb.append("      FROM ");
//            sb.append("      E_KIKIBILL" + param.getDbLinkNm() + " BILL ");
//            // ▼資産管理会社識別がビル資産の場合
//            if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
//                sb.append("      ,E_TS_KAN_SISN BILSISN ");
//            }
//            sb.append("      WHERE ");
//            sb.append("      BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            // ▼資産管理会社識別がビル資産の場合
//            if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
//                sb.append("      AND BILSISN.A_TERM_ID =  ? ");
//                sb.append("      AND BILSISN.A_USERKBN_CD = ? ");
//                sb.append("      AND BILL.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
//            // ▼設定状況ＣＤが業拡有の場合
//            } else if (param.getSetteiCd() == SetteiCdConstants.EXBIZ_EQUIP_ON) {
//                sb.append("    AND BILL.A_GYOUKAKU_FLG = " + GyoukakuFlgConstants.FLAG_ON + " ");
//            }
//        }
//
//        sb.append("    ) BILL ");
//        sb.append("    , E_TS_KAN_AREA TSAREA ");
//        sb.append("    WHERE ");
//        sb.append("    ( ");
//        sb.append("      TSAREA.A_TERM_ID = ? ");
//        sb.append("      AND TSAREA.A_USERKBN_CD = ? ");
//        sb.append("      AND TSAREA.A_SITEN_CD = BILL.A_SITEN_CD ");
//        sb.append("      AND TSAREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
//        sb.append("      AND TSAREA.A_SC_CD = BILL.A_SC_CD ");
//        sb.append("      AND TSAREA.A_SETTEI_CD = " + SetteiCdConstants.SC + " ");
//        sb.append("    ) OR ( ");
//        sb.append("      TSAREA.A_TERM_ID = ? ");
//        sb.append("      AND TSAREA.A_USERKBN_CD = ? ");
//        sb.append("      AND TSAREA.A_SITEN_CD = BILL.A_SITEN_CD ");
//        sb.append("      AND TSAREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
//        sb.append("      AND TSAREA.A_SC_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
//        sb.append("      AND TSAREA.A_SETTEI_CD = " + SetteiCdConstants.REGION + " ");
//        sb.append("    ) OR ( ");
//        sb.append("      TSAREA.A_TERM_ID = ? ");
//        sb.append("      AND TSAREA.A_USERKBN_CD = ? ");
//        sb.append("      AND TSAREA.A_SITEN_CD = BILL.A_SITEN_CD ");
//        sb.append("      AND TSAREA.A_EIGYO_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
//        sb.append("      AND TSAREA.A_SC_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
//        sb.append("      AND TSAREA.A_SETTEI_CD = " + SetteiCdConstants.BLOC + " ");
//        sb.append("    )  ");
//        sb.append("  ) AREABILL ");
//        //▼資産管理会社識別が設備資産の場合
//        if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
//            sb.append("  WHERE ");
//            // 監視装置
//            sb.append("  EXISTS ( ");
//            sb.append("    SELECT ");
//            //CWK2-0060SI3 修正開始
//            sb.append(" /*+ INDEX(BILSISN E_TS_KAN_SISN_U2) */ ");
//            //CWK2-0060SI3 修正終了
//            sb.append("    SOTI.A_BILL_ID ");
//            sb.append("    FROM ");
//            sb.append("    E_SOTI SOTI ");
//            sb.append("    ,E_TS_KAN_SISN BILSISN ");
//            sb.append("    WHERE ");
//            sb.append("    SOTI.A_BILL_ID = AREABILL.A_BILL_ID ");
//            sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            sb.append("    AND BILSISN.A_TERM_ID =  ? ");
//            sb.append("    AND BILSISN.A_USERKBN_CD = ? ");
//            sb.append("    AND SOTI.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
//            // 情報転送装置
//            sb.append("  ) OR EXISTS ( ");
//            sb.append("    SELECT ");
//            //CWK2-0060SI3 修正開始
//            sb.append(" /*+ INDEX(BILSISN E_TS_KAN_SISN_U2) */ ");
//            //CWK2-0060SI3 修正終了
//            sb.append("    SOTI.A_BILL_ID ");
//            sb.append("    FROM ");
//            sb.append("    E_XFER SOTI ");
//            sb.append("    ,E_TS_KAN_SISN BILSISN ");
//            sb.append("    WHERE ");
//            sb.append("    SOTI.A_BILL_ID = AREABILL.A_BILL_ID ");
//            sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            sb.append("    AND BILSISN.A_TERM_ID =  ? ");
//            sb.append("    AND BILSISN.A_USERKBN_CD = ? ");
//            sb.append("    AND SOTI.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
//            // センタ接続装置
//            sb.append("  ) OR EXISTS ( ");
//            sb.append("    SELECT ");
//            //CWK2-0060SI3 修正開始
//            sb.append(" /*+ INDEX(BILSISN E_TS_KAN_SISN_U2) */ ");
//            //CWK2-0060SI3 修正終了
//            sb.append("    SOTI.A_BILL_ID ");
//            sb.append("    FROM ");
//            sb.append("    E_CENTER_DIV SOTI ");
//            sb.append("    ,E_TS_KAN_SISN BILSISN ");
//            sb.append("    WHERE ");
//            sb.append("    SOTI.A_BILL_ID = AREABILL.A_BILL_ID ");
//            sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            sb.append("    AND BILSISN.A_TERM_ID =  ? ");
//            sb.append("    AND BILSISN.A_USERKBN_CD = ? ");
//            sb.append("    AND SOTI.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
//            // 情報転送装置ユニット
//            sb.append("  ) OR EXISTS ( ");
//            sb.append("    SELECT ");
//            //CWK2-0060SI3 修正開始
//            sb.append(" /*+ INDEX(BILSISN E_TS_KAN_SISN_U2) */ ");
//            //CWK2-0060SI3 修正終了
//            sb.append("    SOTI.A_BILL_ID ");
//            sb.append("    FROM ");
//            sb.append("    E_XFERUNIT SOTI ");
//            sb.append("    ,E_TS_KAN_SISN BILSISN ");
//            sb.append("    WHERE ");
//            sb.append("    SOTI.A_BILL_ID = AREABILL.A_BILL_ID ");
//            sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            sb.append("    AND BILSISN.A_TERM_ID =  ? ");
//            sb.append("    AND BILSISN.A_USERKBN_CD = ? ");
//            sb.append("    AND SOTI.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
//            // 簡易ＲＥ
//            sb.append("  ) OR EXISTS ( ");
//            sb.append("    SELECT ");
//            //CWK2-0060SI3 修正開始
//            sb.append(" /*+ INDEX(BILSISN E_TS_KAN_SISN_U2) */ ");
//            //CWK2-0060SI3 修正終了
//            sb.append("    SOTI.A_BILL_ID ");
//            sb.append("    FROM ");
//            sb.append("    E_KANNIRE SOTI ");
//            sb.append("    ,E_TS_KAN_SISN BILSISN ");
//            sb.append("    WHERE ");
//            sb.append("    SOTI.A_BILL_ID = AREABILL.A_BILL_ID ");
//            sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            sb.append("    AND BILSISN.A_TERM_ID =  ? ");
//            sb.append("    AND BILSISN.A_USERKBN_CD = ? ");
//            sb.append("    AND SOTI.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
//
//            // ＤＢリンク名が存在した場合、対向サイトの情報を参照する。
//            if (param.getDbLinkNm() != null && param.getDbLinkNm() != "") {
//
//                // 監視装置（対向サイト）
//                sb.append("  ) OR EXISTS ( ");
//                sb.append("    SELECT ");
//                //CWK2-0060SI3 修正開始
//                sb.append(" /*+ INDEX(BILSISN E_TS_KAN_SISN_U2) */ ");
//                //CWK2-0060SI3 修正終了
//                sb.append("    SOTI.A_BILL_ID ");
//                sb.append("    FROM ");
//                sb.append("    E_SOTI" + param.getDbLinkNm() + " SOTI ");
//                sb.append("    ,E_TS_KAN_SISN BILSISN ");
//                sb.append("    WHERE ");
//                sb.append("    SOTI.A_BILL_ID = AREABILL.A_BILL_ID ");
//                sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//                sb.append("    AND BILSISN.A_TERM_ID =  ? ");
//                sb.append("    AND BILSISN.A_USERKBN_CD = ? ");
//                sb.append("    AND SOTI.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
//                // 情報転送装置（対向サイト）
//                sb.append("  ) OR EXISTS ( ");
//                sb.append("    SELECT ");
//                //CWK2-0060SI3 修正開始
//                sb.append(" /*+ INDEX(BILSISN E_TS_KAN_SISN_U2) */ ");
//                //CWK2-0060SI3 修正終了
//                sb.append("    SOTI.A_BILL_ID ");
//                sb.append("    FROM ");
//                sb.append("    E_XFER" + param.getDbLinkNm() + " SOTI ");
//                sb.append("    ,E_TS_KAN_SISN BILSISN ");
//                sb.append("    WHERE ");
//                sb.append("    SOTI.A_BILL_ID = AREABILL.A_BILL_ID ");
//                sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//                sb.append("    AND BILSISN.A_TERM_ID =  ? ");
//                sb.append("    AND BILSISN.A_USERKBN_CD = ? ");
//                sb.append("    AND SOTI.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
//                // センタ接続装置（対向サイト）
//                sb.append("  ) OR EXISTS ( ");
//                sb.append("    SELECT ");
//                //CWK2-0060SI3 修正開始
//                sb.append(" /*+ INDEX(BILSISN E_TS_KAN_SISN_U2) */ ");
//                //CWK2-0060SI3 修正終了
//                sb.append("    SOTI.A_BILL_ID ");
//                sb.append("    FROM ");
//                sb.append("    E_CENTER_DIV" + param.getDbLinkNm() + " SOTI ");
//                sb.append("    ,E_TS_KAN_SISN BILSISN ");
//                sb.append("    WHERE ");
//                sb.append("    SOTI.A_BILL_ID = AREABILL.A_BILL_ID ");
//                sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//                sb.append("    AND BILSISN.A_TERM_ID =  ? ");
//                sb.append("    AND BILSISN.A_USERKBN_CD = ? ");
//                sb.append("    AND SOTI.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
//                // 情報転送装置ユニット（対向サイト）
//                sb.append("  ) OR EXISTS ( ");
//                sb.append("    SELECT ");
//                //CWK2-0060SI3 修正開始
//                sb.append(" /*+ INDEX(BILSISN E_TS_KAN_SISN_U2) */ ");
//                //CWK2-0060SI3 修正終了
//                sb.append("    SOTI.A_BILL_ID ");
//                sb.append("    FROM ");
//                sb.append("    E_XFERUNIT" + param.getDbLinkNm() + " SOTI ");
//                sb.append("    ,E_TS_KAN_SISN BILSISN ");
//                sb.append("    WHERE ");
//                sb.append("    SOTI.A_BILL_ID = AREABILL.A_BILL_ID ");
//                sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//                sb.append("    AND BILSISN.A_TERM_ID =  ? ");
//                sb.append("    AND BILSISN.A_USERKBN_CD = ? ");
//                sb.append("    AND SOTI.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
//                // 簡易ＲＥ（対向サイト）
//                sb.append("  ) OR EXISTS ( ");
//                sb.append("    SELECT ");
//                //CWK2-0060SI3 修正開始
//                sb.append(" /*+ INDEX(BILSISN E_TS_KAN_SISN_U2) */ ");
//                //CWK2-0060SI3 修正終了
//                sb.append("    SOTI.A_BILL_ID ");
//                sb.append("    FROM ");
//                sb.append("    E_KANNIRE" + param.getDbLinkNm() + " SOTI ");
//                sb.append("    ,E_TS_KAN_SISN BILSISN ");
//                sb.append("    WHERE ");
//                sb.append("    SOTI.A_BILL_ID = AREABILL.A_BILL_ID ");
//                sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//                sb.append("    AND BILSISN.A_TERM_ID =  ? ");
//                sb.append("    AND BILSISN.A_USERKBN_CD = ? ");
//                sb.append("    AND SOTI.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
//            }
//
//            sb.append("  ) ");
//        }
//        // ↑ 対象設定用監視設定 -----------------------------------------------
//        sb.append("  UNION ");
//        // ↓ 対象設定用ビル設定 -----------------------------------------------
//        sb.append("  SELECT ");
//        sb.append("  KANBILL.A_SITEN_CD ");
//        sb.append("  ,KANBILL.A_EIGYO_CD ");
//        sb.append("  ,KANBILL.A_SC_CD ");
//        sb.append("  ,KANBILL.A_BILL_ID ");
//        sb.append("  FROM  ");
//        sb.append("  ( ");
//        sb.append("    SELECT ");
//        //CWK2-0060SI3 修正開始
//        sb.append(" /*+ INDEX(KANBILL E_TS_KAN_BILL_N1) */ ");
//        //CWK2-0060SI3 修正終了
//        sb.append("    KANBILL.A_SITEN_CD ");
//        sb.append("    ,KANBILL.A_EIGYO_CD ");
//        sb.append("    ,KANBILL.A_SC_CD ");
//        sb.append("    ,KANBILL.A_BILL_ID ");
//        sb.append("    FROM ");
//        sb.append("    E_TS_KAN_BILL KANBILL ");
//        sb.append("    WHERE ");
//        sb.append("    KANBILL.A_TERM_ID =  ? ");
//        sb.append("    AND KANBILL.A_USERKBN_CD = ? ");
//        sb.append("  ) KANBILL ");
//        sb.append("  WHERE ");
//        // ビル
//        sb.append("  EXISTS ( ");
//        sb.append("    SELECT ");
//        sb.append("    BILL.A_SITEN_CD ");
//        sb.append("    FROM  ");
//        sb.append("    E_KIKIBILL BILL ");
//        sb.append("    WHERE ");
//        sb.append("    BILL.A_SITEN_CD = KANBILL.A_SITEN_CD ");
//        sb.append("    AND BILL.A_EIGYO_CD = KANBILL.A_EIGYO_CD ");
//        sb.append("    AND BILL.A_SC_CD = KANBILL.A_SC_CD ");
//        sb.append("    AND BILL.A_BILL_ID = KANBILL.A_BILL_ID ");
//        sb.append("    AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//
//        // ＤＢリンク名が存在した場合、対向サイトの情報を参照する。
//        if (param.getDbLinkNm() != null && param.getDbLinkNm() != "") {
//
//            // ビル（対向センタ）
//            sb.append("  ) OR EXISTS ( ");
//            sb.append("    SELECT ");
//            sb.append("    BILL.A_SITEN_CD ");
//            sb.append("    FROM  ");
//            sb.append("    E_KIKIBILL" + param.getDbLinkNm() + " BILL ");
//            sb.append("    WHERE ");
//            sb.append("    BILL.A_SITEN_CD = KANBILL.A_SITEN_CD ");
//            sb.append("    AND BILL.A_EIGYO_CD = KANBILL.A_EIGYO_CD ");
//            sb.append("    AND BILL.A_SC_CD = KANBILL.A_SC_CD ");
//            sb.append("    AND BILL.A_BILL_ID = KANBILL.A_BILL_ID ");
//            sb.append("    AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//        }
//
//        sb.append("  ) ");
//        // ↑ 対象設定用ビル設定 -----------------------------------------------
//        sb.append(") ALLBILL ");
//        // ↑ ビル、エリア情報（自センタ、対向センタ含む）
//        // ↓ 設備資産管理会社判定
//        sb.append("WHERE ");
//        // 監視装置
//        sb.append("EXISTS ( ");
//        sb.append("  SELECT ");
//        //CWK2-0060SI3 修正開始
//        sb.append(" /*+ INDEX(SETSISN E_TS_KAN_SET_SISN_U2) */ ");
//        //CWK2-0060SI3 修正終了
//        sb.append("  A_BILL_ID ");
//        sb.append("  FROM ");
//        sb.append("  E_TS_KAN_SET_SISN SETSISN ");
//        sb.append("  ,E_SOTI SOTI ");
//        sb.append("  WHERE ");
//        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//        sb.append("  AND SETSISN.A_TERM_ID = ? ");
//        sb.append("  AND SETSISN.A_USERKBN_CD = ? ");
//        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//        // 情報転送装置
//        sb.append(") OR EXISTS ( ");
//        sb.append("  SELECT ");
//        //CWK2-0060SI3 修正開始
//        sb.append(" /*+ INDEX(SETSISN E_TS_KAN_SET_SISN_U2) */ ");
//        //CWK2-0060SI3 修正終了
//        sb.append("  A_BILL_ID ");
//        sb.append("  FROM ");
//        sb.append("  E_TS_KAN_SET_SISN SETSISN ");
//        sb.append("  ,E_XFER SOTI ");
//        sb.append("  WHERE ");
//        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//        sb.append("  AND SETSISN.A_TERM_ID = ? ");
//        sb.append("  AND SETSISN.A_USERKBN_CD = ? ");
//        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//        // センタ接続装置
//        sb.append(") OR EXISTS ( ");
//        sb.append("  SELECT ");
//        //CWK2-0060SI3 修正開始
//        sb.append(" /*+ INDEX(SETSISN E_TS_KAN_SET_SISN_U2) */ ");
//        //CWK2-0060SI3 修正終了
//        sb.append("  A_BILL_ID ");
//        sb.append("  FROM ");
//        sb.append("  E_TS_KAN_SET_SISN SETSISN ");
//        sb.append("  ,E_CENTER_DIV SOTI ");
//        sb.append("  WHERE ");
//        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//        sb.append("  AND SETSISN.A_TERM_ID = ? ");
//        sb.append("  AND SETSISN.A_USERKBN_CD = ? ");
//        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//        // 情報転送装置ユニット
//        sb.append(") OR EXISTS ( ");
//        sb.append("  SELECT ");
//        //CWK2-0060SI3 修正開始
//        sb.append(" /*+ INDEX(SETSISN E_TS_KAN_SET_SISN_U2) */ ");
//        //CWK2-0060SI3 修正終了
//        sb.append("  A_BILL_ID ");
//        sb.append("  FROM ");
//        sb.append("  E_TS_KAN_SET_SISN SETSISN ");
//        sb.append("  ,E_XFERUNIT SOTI ");
//        sb.append("  WHERE ");
//        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//        sb.append("  AND SETSISN.A_TERM_ID = ? ");
//        sb.append("  AND SETSISN.A_USERKBN_CD = ? ");
//        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//        // 簡易ＲＥ
//        sb.append(") OR EXISTS ( ");
//        sb.append("  SELECT ");
//        //CWK2-0060SI3 修正開始
//        sb.append(" /*+ INDEX(SETSISN E_TS_KAN_SET_SISN_U2) */ ");
//        //CWK2-0060SI3 修正終了
//        sb.append("  A_BILL_ID ");
//        sb.append("  FROM ");
//        sb.append("  E_TS_KAN_SET_SISN SETSISN ");
//        sb.append("  ,E_KANNIRE SOTI ");
//        sb.append("  WHERE ");
//        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//        sb.append("  AND SETSISN.A_TERM_ID = ? ");
//        sb.append("  AND SETSISN.A_USERKBN_CD = ? ");
//        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//
//        // ＤＢリンク名が存在した場合、対向サイトの情報を参照する。
//        if (param.getDbLinkNm() != null && param.getDbLinkNm() != "") {
//
//            // 監視装置（対向センタ）
//            sb.append(") OR EXISTS ( ");
//            sb.append("  SELECT ");
//            //CWK2-0060SI3 修正開始
//            sb.append(" /*+ INDEX(SETSISN E_TS_KAN_SET_SISN_U2) */ ");
//            //CWK2-0060SI3 修正終了
//            sb.append("  A_BILL_ID ");
//            sb.append("  FROM ");
//            sb.append("  E_TS_KAN_SET_SISN SETSISN ");
//            sb.append("  ,E_SOTI" + param.getDbLinkNm() + " SOTI ");
//            sb.append("  WHERE ");
//            sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//            sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//            sb.append("  AND SETSISN.A_TERM_ID = ? ");
//            sb.append("  AND SETSISN.A_USERKBN_CD = ? ");
//            sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//            sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            // 情報転送装置（対向センタ）
//            sb.append(") OR EXISTS ( ");
//            sb.append("  SELECT ");
//            //CWK2-0060SI3 修正開始
//            sb.append(" /*+ INDEX(SETSISN E_TS_KAN_SET_SISN_U2) */ ");
//            //CWK2-0060SI3 修正終了
//            sb.append("  A_BILL_ID ");
//            sb.append("  FROM ");
//            sb.append("  E_TS_KAN_SET_SISN SETSISN ");
//            sb.append("  ,E_XFER" + param.getDbLinkNm() + " SOTI ");
//            sb.append("  WHERE ");
//            sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//            sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//            sb.append("  AND SETSISN.A_TERM_ID = ? ");
//            sb.append("  AND SETSISN.A_USERKBN_CD = ? ");
//            sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//            sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            // センタ接続装置（対向センタ）
//            sb.append(") OR EXISTS ( ");
//            sb.append("  SELECT ");
//            //CWK2-0060SI3 修正開始
//            sb.append(" /*+ INDEX(SETSISN E_TS_KAN_SET_SISN_U2) */ ");
//            //CWK2-0060SI3 修正終了
//            sb.append("  A_BILL_ID ");
//            sb.append("  FROM ");
//            sb.append("  E_TS_KAN_SET_SISN SETSISN ");
//            sb.append("  ,E_CENTER_DIV" + param.getDbLinkNm() + " SOTI ");
//            sb.append("  WHERE ");
//            sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//            sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//            sb.append("  AND SETSISN.A_TERM_ID = ? ");
//            sb.append("  AND SETSISN.A_USERKBN_CD = ? ");
//            sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//            sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            // 情報転送装置ユニット（対向センタ）
//            sb.append(") OR EXISTS ( ");
//            sb.append("  SELECT ");
//            //CWK2-0060SI3 修正開始
//            sb.append(" /*+ INDEX(SETSISN E_TS_KAN_SET_SISN_U2) */ ");
//            //CWK2-0060SI3 修正終了
//            sb.append("  A_BILL_ID ");
//            sb.append("  FROM ");
//            sb.append("  E_TS_KAN_SET_SISN SETSISN ");
//            sb.append("  ,E_XFERUNIT" + param.getDbLinkNm() + " SOTI ");
//            sb.append("  WHERE ");
//            sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//            sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//            sb.append("  AND SETSISN.A_TERM_ID = ? ");
//            sb.append("  AND SETSISN.A_USERKBN_CD = ? ");
//            sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//            sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            // 簡易ＲＥ（対向センタ）
//            sb.append(") OR EXISTS ( ");
//            sb.append("  SELECT ");
//            //CWK2-0060SI3 修正開始
//            sb.append(" /*+ INDEX(SETSISN E_TS_KAN_SET_SISN_U2) */ ");
//            //CWK2-0060SI3 修正終了
//            sb.append("  A_BILL_ID ");
//            sb.append("  FROM ");
//            sb.append("  E_TS_KAN_SET_SISN SETSISN ");
//            sb.append("  ,E_KANNIRE" + param.getDbLinkNm() + " SOTI ");
//            sb.append("  WHERE ");
//            sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//            sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//            sb.append("  AND SETSISN.A_TERM_ID = ? ");
//            sb.append("  AND SETSISN.A_USERKBN_CD = ? ");
//            sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//            sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//        }
//
//        sb.append(") ");
//        // ↑ 設備資産管理会社判定
        //CWK2-0193SI3 削除終了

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


        MesrTerminalBO param = (MesrTerminalBO)ibo;

        int index = 1;
        // 対象個別区域への登録情報
        ps.setString(index++, param.getTermId());              //端末管理ID
        ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
        ps.setString(index++, param.getRecUpdateId());         //レコード更新者

        //CWK2-0193SI3 追加開始
        if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
            //▼資産管理会社識別が設備資産の場合
            // 対象設定用監視資産管理会社へのパラメータ
            ps.setString(index++, param.getTermId());              //端末管理ID
            ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
        }

        // 対象設定用監視設備資産管理会社へのパラメータ
        ps.setString(index++, param.getTermId());              //端末管理ID
        ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD

        // ＤＢリンク名が存在した場合、対向サイトの情報を参照する。
// CWK2-0169MA 修正行
//        if (param.getDbLinkNm() != null && param.getDbLinkNm() != "") {
        if (param.getDbLinkNm() != null && !param.getDbLinkNm().equals("")) {
            if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
                //▼資産管理会社識別が設備資産の場合
                // 対象設定用監視資産管理会社へのパラメータ
                ps.setString(index++, param.getTermId());              //端末管理ID
                ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
            }
            // 対象設定用監視設備資産管理会社へのパラメータ
            ps.setString(index++, param.getTermId());              //端末管理ID
            ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
        }

        if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
            // ▼資産管理会社識別がビル資産の場合
            // 対象設定用監視資産管理会社へのパラメータ
            ps.setString(index++, param.getTermId());              //端末管理ID
            ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
        }

        // 対象設定用監視区域設定へのパラメータ
        ps.setString(index++, param.getTermId());              //端末管理ID
        ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD

        // 対象設定用監視設備資産管理会社へのパラメータ(ビル個別)
        ps.setString(index++, param.getTermId());              //端末管理ID
        ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
        // ＤＢリンク名が存在した場合、対向サイトの情報を参照する。
// CWK2-0169MA 修正行
//        if (param.getDbLinkNm() != null && param.getDbLinkNm() != "") {
        if (param.getDbLinkNm() != null && !param.getDbLinkNm().equals("")) {
            ps.setString(index++, param.getTermId());              //端末管理ID
            ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
        }

        // 対象設定用監視ビル設定へのパラメータ(ビル個別)
        ps.setString(index++, param.getTermId());              //端末管理ID
        ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
        //CWK2-0193SI3 追加終了

        //CWK2-0193SI3 削除開始
//        // 対象設定用監視設定
//        // ▼資産管理会社識別がビル資産の場合
//        if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
//            // 自センタ 対象設定用監視資産管理会社 へのパラメータ
//            ps.setString(index++, param.getTermId());              //端末管理ID
//            ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
//
//            // ＤＢリンク名が存在した場合、対向サイトの情報を参照する。
//            if (param.getDbLinkNm() != null && param.getDbLinkNm() != "") {
//                // 対向センタ 対象設定用監視資産管理会社 へのパラメータ
//                ps.setString(index++, param.getTermId());              //端末管理ID
//                ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
//            }
//        }
//
//        // 対象設定用監視設定 端末管理ＩＤ、ユーザ区分ＣＤ
//        ps.setString(index++, param.getTermId());              //端末管理ID
//        ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
//        ps.setString(index++, param.getTermId());              //端末管理ID
//        ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
//        ps.setString(index++, param.getTermId());              //端末管理ID
//        ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
//
//        //▼資産管理会社識別が設備資産の場合
//        if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
//
//            // 自センタ 対象設定用監視資産管理会社 へのパラメータ
//            for (int i = 0; i < SOTI_TABLE_NUM; i++) {
//                ps.setString(index++, param.getTermId());              //端末管理ID
//                ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
//            }
//            // ＤＢリンク名が存在した場合、対向サイトの情報を参照する。
//            if (param.getDbLinkNm() != null && param.getDbLinkNm() != "") {
//                // 対向センタ 対象設定用監視資産管理会社 へのパラメータ
//                for (int i = 0; i < SOTI_TABLE_NUM; i++) {
//                    ps.setString(index++, param.getTermId());              //端末管理ID
//                    ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
//                }
//            }
//        }
//
//        // 対象設定用ビル設定  端末管理ＩＤ、ユーザ区分ＣＤ
//        ps.setString(index++, param.getTermId());              //端末管理ID
//        ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
//
//
//        // 自センタ 対象設定用監視設備資産管理会社 へのパラメータ
//        for (int i = 0; i < SOTI_TABLE_NUM; i++) {
//            ps.setString(index++, param.getTermId());              //端末管理ID
//            ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
//        }
//
//        // ＤＢリンク名が存在した場合、対向サイトの情報を参照する。
//        if (param.getDbLinkNm() != null && param.getDbLinkNm() != "") {
//            // 対向センタ 対象設定用監視設備資産管理会社 へのパラメータ
//            for (int i = 0; i < SOTI_TABLE_NUM; i++) {
//                ps.setString(index++, param.getTermId());              //端末管理ID
//                ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
//            }
//        }
        //CWK2-0193SI3 削除終了

        return ps;
    }
}

/*
 * $Log: InsertSetupMonitorAreaMesrInfoCustTermBilNmlDAO.java,v $
 * Revision 1.5  2017/06/26 09:13:24  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */