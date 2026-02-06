package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.MesrTerminalBO;
// II-V1-5(mantis530,1099) 削除開始
// import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
// import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
// import jp.co.ntt_f.ops.common.constants.SetteiCdAllValConstants;
// import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
// import jp.co.ntt_f.ops.common.constants.SisnkaiSbtConstants;
// II-V1-5(mantis530,1099) 削除終了
// III-V1-5-1 変更行
//import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractWKInsertDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
// III-V1-5-1 削除行
//// II-V1-5(mantis530,1099) 追加行
//import jp.co.ntt_f.ops.common.constants.DataCreateConstants;

/**
 * <p>[概 要] データ反映にて、全国で通常運用時の対象設定用個別区域を登録する処理を行います。</p>
 * <p>[詳 細] 東西センタより情報を取得して登録処理を行います。</p>
 * <p>[備 考] 文キャッシュを有効とします。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2009/10/05 故障管理ID:0000634 新規</p>
 * <p>[履 歴] 2012/03/21 II-V1-5(mantis530,1099) 変更</p>
 * <p>[履 歴] 2012/09/21 CWII-1600 SIバグ修正<br>
 *            2017/06/14 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2009,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 2009/10/05 阿部 雄太 初版
 * @author 2012/03/21 京谷 和浩 II-V1-5(mantis530,1099) 変更
 * @author 2012/09/21 尹 喜眞 CWII-1600 SIバグ修正
 * @author 2017/06/14 陳 ろ III-V1-5-1 変更
 * @see AbstractWKInsertDAO
 */
// III-V1-5-1 変更行
//public final class InsertDataRefSetupMonitorAreaMesrInfoCustTermBilNmlDAO
    //extends AbstractInsertDAO {
public final class InsertDataRefSetupMonitorAreaMesrInfoCustTermBilNmlDAO
        extends AbstractWKInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertDataRefSetupMonitorAreaMesrInfoCustTermBilNmlDAO.java,v 1.4 2017/06/23 06:14:01 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "INSERT_DATAREF_SETUP_MONITOR_AREA_MESR_INFO_CUST_TERM_BIL_NML_DAO";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "InsertDataRefSetupMonitorAreaMesrInfoCustTermBilNmlDAO";

    // II-V1-5(mantis530,1099) 変更開始
    ///**
    //* ヒント句です。
    //*/
    //private static final String HINT = DBUtil.createInsHint("", CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_BIL_SISN
    //    = DBUtil.createInsHint("INDEX(BILSISN E_TS_KAN_SISN_U2)"
    //                            , CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_BIL1
    //    = DBUtil.createInsHint("PUSH_SUBQ INDEX(BILL E_KIKIBILL_N6)"
    //                           , CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_BIL2
    //    = DBUtil.createInsHint("INDEX(BILL E_KIKIBILL_N5)"
    //                           , CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_BILSISN
    //    = DBUtil.createInsHint("INDEX(BILSISN E_TS_KAN_SISN_U2) "
    //                          + "INDEX(SETSISN E_TS_KAN_SET_SISN_U2)"
    //                           , CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_SETSISN
    //    = DBUtil.createInsHint("INDEX(SETSISN E_TS_KAN_SET_SISN_U2)"
    //                           , CLASS_NAME);

    ///**
    // * ヒント句です。(E_SOTI参照時)
    // */
    //private static final String HINT_SOTI
    //    = DBUtil.createInsHint(" LEADING(BILL)"
    //                          + " INDEX(SOTI E_SOTI_N2) "
    //                          + " INDEX(BILL E_KIKIBILL_N6) "
    //                          + " USE_NL(SOTI) "
    //                           , CLASS_NAME);

    ///**
    // * ヒント句です。(E_XFER参照時)
    // */
    //private static final String HINT_XFER
    //    = DBUtil.createInsHint(" LEADING(BILL)"
    //                          + " INDEX(SOTI E_XFER_N3) "
    //                          + " INDEX(BILL E_KIKIBILL_N6) "
    //                          + " USE_NL(SOTI) "
    //                           , CLASS_NAME);

    ///**
    // * ヒント句です。(E_CENTER_DIV参照時)
    // */
    //private static final String HINT_CENTER_DIV
    //    = DBUtil.createInsHint(" LEADING(BILL)"
    //                          + " INDEX(SOTI E_CENTER_DIV_N2) "
    //                          + " INDEX(BILL E_KIKIBILL_N6) "
    //                          + " USE_NL(SOTI) "
    //                           , CLASS_NAME);

    ///**
    // * ヒント句です。(E_XFER_UNIT参照時)
    // */
    //private static final String HINT_XFERUNIT
    //    = DBUtil.createInsHint(" LEADING(BILL)"
    //                          + " INDEX(SOTI E_XFERUNIT_N2) "
    //                          + " INDEX(BILL E_KIKIBILL_N6) "
    //                          + " USE_NL(SOTI) "
    //                           , CLASS_NAME);

    ///**
    // * ヒント句です。(E_KANNIRE参照時)
    // */
    //private static final String HINT_KANNIRE
    //    = DBUtil.createInsHint(" LEADING(BILL)"
    //                          + " INDEX(SOTI E_KANNIRE_N2) "
    //                          + " INDEX(BILL E_KIKIBILL_N6) "
    //                          + " USE_NL(SOTI) "
    //                           , CLASS_NAME);

    ///**
    //  * ヒント句です。
    //  */
    //private static final String HINT_E_TS_KAN_BILL_N1
    //    = DBUtil.createInsHint("INDEX(KANBILL E_TS_KAN_BILL_N1)"
    //                           , CLASS_NAME);

    /**
      * ヒント句です。
      */
    private static final String HINT_HEAD
        = DBUtil.createInsHint("", CLASS_NAME);

    // CWII-1600 SI 削除開始
    ///**
    //  * ヒント句です。
    //  */
    //private static final String HINT_BILL_TSAREA
    //    = DBUtil.createInsHint("LEADING(BILL) USE_NL(TSAREA)"
    //                           + " INDEX(TSAREA E_TS_KAN_AREA_N1)", CLASS_NAME);

    ///**
    //  * ヒント句です。
    //  */
    //private static final String HINT_BILL_TEMP
    //    = DBUtil.createInsHint("LEADING(TEMP) USE_NL(BILL)"
    //                           + " INDEX(TEMP TEMP_E_TS_KOAREA_TERM_LIST_P)", CLASS_NAME);

    ///**
    //  * ヒント句です。
    //  */
    //private static final String HINT_BILL
    //    = DBUtil.createInsHint("INDEX(BILL E_KIKIBILL_N6)", CLASS_NAME);

    ///**
    //  * ヒント句です。
    //  */
    //private static final String HINT_ASOTI_SETSISN
    //    = DBUtil.createInsHint("LEADING(SETSISN) USE_NL(ASOTI)"
    //                           + " INDEX(SETSISN E_TS_KAN_SET_SISN_U2)", CLASS_NAME);

    ///**
    //  * ヒント句です。
    //  */
    //private static final String HINT_SOTI_BILL
    //    = DBUtil.createInsHint("LEADING(BILL) USE_NL(SOTI)"
    //                           + " INDEX(BILL E_KIKIBILL_N6) INDEX(SOTI E_SOTI_N2)", CLASS_NAME);

    ///**
    //  * ヒント句です。
    //  */
    //private static final String HINT_XFER_BILL
    //    = DBUtil.createInsHint("LEADING(BILL) USE_NL(SOTI) INDEX(BILL E_KIKIBILL_N6)"
    //                           + " INDEX(SOTI E_XFER_N3)", CLASS_NAME);

    ///**
    //  * ヒント句です。
    //  */
    //private static final String HINT_CENTER_DIV_BILL
    //    = DBUtil.createInsHint("LEADING(BILL) USE_NL(SOTI) INDEX(BILL E_KIKIBILL_N6)"
    //                           + " INDEX(SOTI E_CENTER_DIV_N2)", CLASS_NAME);

    ///**
    //  * ヒント句です。
    //  */
    //private static final String HINT_XFERUNIT_BILL
    //    = DBUtil.createInsHint("LEADING(BILL) USE_NL(SOTI) INDEX(BILL E_KIKIBILL_N6)"
    //                           + " INDEX(SOTI E_XFERUNIT_N2)", CLASS_NAME);

    ///**
    //  * ヒント句です。
    //  */
    //private static final String HINT_KANNIRE_BILL
    //   = DBUtil.createInsHint("LEADING(BILL) USE_NL(SOTI) INDEX(BILL E_KIKIBILL_N6)"
    //                           + " INDEX(SOTI E_KANNIRE_N2)", CLASS_NAME);

    ///**
    //  * ヒント句です。
    //  */
    //private static final String HINT_BILLSISN
    //   = DBUtil.createInsHint("INDEX(BILLSISN E_TS_KAN_SISN_U2)", CLASS_NAME);

    ///**
    //  * ヒント句です。
    //  */
    //private static final String HINT_BILL_KANBILL
    //   = DBUtil.createInsHint("LEADING(BILL) USE_NL(KANBILL)"
    //                           + " INDEX(KANBILL E_TS_KAN_BILL_N1)", CLASS_NAME);

    ///**
    //  * ヒント句です。
    //  */
    //private static final String HINT_USER
    //    = DBUtil.createInsHint("INDEX(U E_USER_N1)", CLASS_NAME);

    // II-V1-5(mantis530,1099) 変更終了
    // CWII-1600 SI 削除終了

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(InsertDataRefSetupMonitorAreaMesrInfoCustTermBilNmlDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public InsertDataRefSetupMonitorAreaMesrInfoCustTermBilNmlDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/14 III-V1-5-1 変更。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
     protected String createSql(IBusinessObject bo) {

        MesrTerminalBO param = (MesrTerminalBO)bo;

        StringBuffer sb = new StringBuffer();

        // II-V1-5(mantis530,1099) 変更開始
        //sb.append("INSERT ");
        //sb.append(HINT + " ");

        //sb.append("INTO ");
        //sb.append("E_TS_KOAREA ");  //対象設定用個別区域

        //sb.append("SELECT ");
        //sb.append(" (A_TS_KOAREA_ID_SEQ.NEXTVAL) ");
        //sb.append(",ALLBILL.A_SITEN_CD ");
        //sb.append(",ALLBILL.A_EIGYO_CD ");
        //sb.append(",ALLBILL.A_SC_CD ");
        //sb.append(",ALLBILL.A_BILL_ID ");
        //sb.append(",? ");                        //端末管理ID（TERM_ID）
        //sb.append(",? ");                        //ユーザ区分CD（USERKBN_CD）
        //sb.append(",SYSDATE ");
        //sb.append(",? ");                        //レコード更新者(RecUpdateId)
        //sb.append("FROM ");
        // ↓ ビル、エリア情報（自センタ、対向センタ含む）
        //sb.append("( ");
        // ↓ 対象設定用監視設定 -----------------------------------------------
        //sb.append("  SELECT ");
        //sb.append("  AREABILL.A_SITEN_CD ");
        //sb.append("  ,AREABILL.A_EIGYO_CD ");
        //sb.append("  ,AREABILL.A_SC_CD ");
        //sb.append("  ,AREABILL.A_BILL_ID ");
        //sb.append("  FROM ");
        //sb.append("  ( ");
        //sb.append("    SELECT ");
        //sb.append("    BILL.A_SITEN_CD ");
        //sb.append("    ,BILL.A_EIGYO_CD ");
        //sb.append("    ,BILL.A_SC_CD ");
        //sb.append("    ,BILL.A_BILL_ID ");
        //sb.append("    FROM  ");
        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
            // ▼資産管理会社識別がビル資産の場合
        //    sb.append("    ( ");
        //    sb.append("      SELECT ");
        //    sb.append(HINT_BIL_SISN);
        //    sb.append("      BILL.A_SITEN_CD ");
        //    sb.append("      ,BILL.A_EIGYO_CD ");
        //    sb.append("      ,BILL.A_SC_CD ");
        //    sb.append("      ,BILL.A_BILL_ID ");
        //    sb.append("      FROM  ");
        //}

        //sb.append("      ( ");
        //sb.append("        SELECT ");
        //sb.append("        BILL.A_SITEN_CD ");
        //sb.append("        ,BILL.A_EIGYO_CD ");
        //sb.append("        ,BILL.A_SC_CD ");
        //sb.append("        ,BILL.A_BILL_ID ");
        //sb.append("        ,BILL.A_SISNKAI_CD ");
        //sb.append("        FROM ");
        //sb.append("        ( ");
        //sb.append("          SELECT ");
        //▼資産管理会社識別が設備資産の場合
        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
        //    sb.append(HINT_BIL2);
        //} else {
        //    sb.append(HINT_BIL1);
        //}
        //sb.append("          BILL.A_SITEN_CD ");
        //sb.append("          ,BILL.A_EIGYO_CD ");
        //sb.append("          ,BILL.A_SC_CD ");
        //sb.append("          ,BILL.A_BILL_ID ");
        //sb.append("          ,BILL.A_SISNKAI_CD ");
        //sb.append("          FROM E_KIKIBILL BILL ");
        //sb.append("          WHERE BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //if (param.getSetteiCd() == SetteiCdConstants.EXBIZ_EQUIP_ON) {
            // ▼設定状況ＣＤが業拡有の場合
        //    sb.append("            AND BILL.A_GYOUKAKU_FLG = " + GyoukakuFlgConstants.FLAG_ON + " ");
        //}
        //sb.append("                AND BILL.A_SC_CD = ?");
        //sb.append("        ) BILL ");
        //sb.append("        WHERE ");
        //sb.append("        EXISTS (");
        //sb.append("          SELECT ");
        //▼資産管理会社識別が設備資産の場合
        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
        //    sb.append(HINT_BILSISN);
        //} else {
        //    sb.append(HINT_SETSISN);
        //}
        //sb.append("          'X' ");
        //sb.append("          FROM ");
        //sb.append("          ( ");
        //sb.append("          SELECT " + HINT_SOTI);
        //sb.append("          SOTI.A_BILL_ID, ");
        //sb.append("          SOTI.A_SISNKAI_CD");
        //sb.append("          FROM E_SOTI SOTI ");
        //sb.append("             , E_KIKIBILL BILL");
        //sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                AND BILL.A_SC_CD = ? ");
        //sb.append("                AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                AND BILL.A_BILL_ID = SOTI.A_BILL_ID");
        //sb.append("          UNION ");
        //sb.append("          SELECT " + HINT_XFER);
        //sb.append("          SOTI.A_BILL_ID, ");
        //sb.append("          SOTI.A_SISNKAI_CD ");
        //sb.append("          FROM E_XFER SOTI ");
        //sb.append("             , E_KIKIBILL BILL");
        //sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        //sb.append("                AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                AND BILL.A_SC_CD = ? ");
        //sb.append("          UNION ");
        //sb.append("          SELECT " + HINT_CENTER_DIV);
        //sb.append("          SOTI.A_BILL_ID, ");
        //sb.append("          SOTI.A_SISNKAI_CD ");
        //sb.append("          FROM E_CENTER_DIV SOTI ");
        //sb.append("             , E_KIKIBILL BILL");
        //sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        //sb.append("                AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                AND BILL.A_SC_CD = ? ");
        //sb.append("          UNION ");
        //sb.append("          SELECT " + HINT_XFERUNIT);
        //sb.append("          SOTI.A_BILL_ID, ");
        //sb.append("          SOTI.A_SISNKAI_CD ");
        //sb.append("          FROM E_XFERUNIT SOTI ");
        //sb.append("             , E_KIKIBILL BILL");
        //sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        //sb.append("                AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                AND BILL.A_SC_CD = ? ");
        //sb.append("          UNION ");
        //sb.append("          SELECT " + HINT_KANNIRE);
        //sb.append("          SOTI.A_BILL_ID, ");
        //sb.append("          SOTI.A_SISNKAI_CD ");
        //sb.append("          FROM E_KANNIRE SOTI ");
        //sb.append("             , E_KIKIBILL BILL");
        //sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        //sb.append("                AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                AND BILL.A_SC_CD = ? ");
        //sb.append("          ) ASOTI ");
        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
            //▼資産管理会社識別が設備資産の場合
        //    sb.append("          , E_TS_KAN_SISN BILSISN ");
        //}
        //sb.append("          , E_TS_KAN_SET_SISN SETSISN ");
        //sb.append("          WHERE ");
        //sb.append("          BILL.A_BILL_ID = ASOTI.A_BILL_ID ");
        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
            //▼資産管理会社識別が設備資産の場合
        //    sb.append("          AND ASOTI.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
        //    sb.append("          AND BILSISN.A_TERM_ID = ? ");
        //    sb.append("          AND BILSISN.A_USERKBN_CD = ? ");
        //}
        //sb.append("          AND (   SETSISN.A_SISNKAI_CD = ASOTI.A_SISNKAI_CD ");
        //sb.append("               OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + " ) ");
        //sb.append("          AND SETSISN.A_TERM_ID = ? ");
        //sb.append("          AND SETSISN.A_USERKBN_CD = ? ");
        //sb.append("          ) ");

        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
            // ▼資産管理会社識別がビル資産の場合
        //    sb.append("      ) BILL ");
        //    sb.append("      , E_TS_KAN_SISN BILSISN ");
        //    sb.append("      WHERE ");
        //    sb.append("      BILSISN.A_TERM_ID = ? ");
        //    sb.append("      AND BILSISN.A_USERKBN_CD = ? ");
        //    sb.append("      AND BILL.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
        //}

        //sb.append("    ) BILL ");
        //sb.append("    , E_TS_KAN_AREA TSAREA ");
        //sb.append("    WHERE ");
        //sb.append("    TSAREA.A_TERM_ID = ? ");
        //sb.append("    AND TSAREA.A_USERKBN_CD = ? ");
        //sb.append("    AND TSAREA.A_SITEN_CD = BILL.A_SITEN_CD ");
        //sb.append("    AND ( ");
        //sb.append("         ( TSAREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
        //sb.append("           AND TSAREA.A_SC_CD = BILL.A_SC_CD ");
        //sb.append("           AND TSAREA.A_SETTEI_CD = 3 ");
        //sb.append("         ) ");
        //sb.append("         OR ( TSAREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
        //sb.append("              AND TSAREA.A_SC_CD = 0 ");
        //sb.append("              AND TSAREA.A_SETTEI_CD = 2 ) ");
        //sb.append("         OR ( TSAREA.A_EIGYO_CD = 0 ");
        //sb.append("              AND TSAREA.A_SC_CD = 0 ");
        //sb.append("              AND TSAREA.A_SETTEI_CD = 1 ) ");
        //sb.append("        ) ");
        //sb.append("  ) AREABILL");

        //sb.append("  UNION");

        // 対象設定用監視設備資産管理会社(ビル個別)
        //sb.append("  SELECT ");
        //sb.append(HINT_E_TS_KAN_BILL_N1);
        //sb.append("  KANBILL.A_SITEN_CD ");
        //sb.append("  ,KANBILL.A_EIGYO_CD ");
        //sb.append("  ,KANBILL.A_SC_CD ");
        //sb.append("  ,KANBILL.A_BILL_ID ");
        //sb.append("  FROM ");

        //sb.append("  ( ");
        //sb.append("    SELECT ");
        //sb.append("    BILL.A_SITEN_CD ");
        //sb.append("    ,BILL.A_EIGYO_CD ");
        //sb.append("    ,BILL.A_SC_CD ");
        //sb.append("    ,BILL.A_BILL_ID ");
        //sb.append("    ,BILL.A_SISNKAI_CD ");
        //sb.append("    FROM ");
        //sb.append("    ( ");
        //sb.append("      SELECT ");
        //▼資産管理会社識別が設備資産の場合
        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
        //    sb.append(HINT_BIL2);
        //} else {
        //    sb.append(HINT_BIL1);
        //}
        //sb.append("      BILL.A_SITEN_CD ");
        //sb.append("      ,BILL.A_EIGYO_CD ");
        //sb.append("      ,BILL.A_SC_CD ");
        //sb.append("      ,BILL.A_BILL_ID ");
        //sb.append("      ,BILL.A_SISNKAI_CD ");
        //sb.append("      FROM E_KIKIBILL BILL ");
        //sb.append("      WHERE BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("            AND BILL.A_SC_CD = ?");
        //sb.append("    ) BILL ");
        //sb.append("    WHERE ");
        //sb.append("    EXISTS (");
        //sb.append("      SELECT ");
        //sb.append(HINT_SETSISN);
        //sb.append("      'X' ");
        //sb.append("      FROM ");
        //sb.append("      ( ");
        //sb.append("      SELECT " + HINT_SOTI);
        //sb.append("          SOTI.A_BILL_ID, ");
        //sb.append("          SOTI.A_SISNKAI_CD");
        //sb.append("      FROM E_SOTI SOTI ");
        //sb.append("             , E_KIKIBILL BILL");
        //sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("        AND BILL.A_SC_CD = ? ");
        //sb.append("        AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("        AND BILL.A_BILL_ID = SOTI.A_BILL_ID");
        //sb.append("      UNION ");
        //sb.append("      SELECT " + HINT_XFER);
        //sb.append("          SOTI.A_BILL_ID, ");
        //sb.append("          SOTI.A_SISNKAI_CD ");
        //sb.append("      FROM E_XFER SOTI ");
        //sb.append("         , E_KIKIBILL BILL");
        //sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("        AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        //sb.append("        AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("        AND BILL.A_SC_CD = ? ");
        //sb.append("      UNION ");
        //sb.append("      SELECT " + HINT_CENTER_DIV);
        //sb.append("          SOTI.A_BILL_ID, ");
        //sb.append("          SOTI.A_SISNKAI_CD ");
        //sb.append("      FROM E_CENTER_DIV SOTI ");
        //sb.append("         , E_KIKIBILL BILL");
        //sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("        AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        //sb.append("        AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("        AND BILL.A_SC_CD = ? ");
        //sb.append("      UNION ");
        //sb.append("      SELECT " + HINT_XFERUNIT);
        //sb.append("          SOTI.A_BILL_ID, ");
        //sb.append("          SOTI.A_SISNKAI_CD ");
        //sb.append("      FROM E_XFERUNIT SOTI ");
        //sb.append("         , E_KIKIBILL BILL");
        //sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("        AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        //sb.append("        AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("        AND BILL.A_SC_CD = ? ");
        //sb.append("      UNION ");
        //sb.append("      SELECT " + HINT_KANNIRE);
        //sb.append("          SOTI.A_BILL_ID, ");
        //sb.append("          SOTI.A_SISNKAI_CD ");
        //sb.append("      FROM E_KANNIRE SOTI ");
        //sb.append("         , E_KIKIBILL BILL");
        //sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("        AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        //sb.append("        AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("        AND BILL.A_SC_CD = ? ");
        //sb.append("      ) ASOTI ");
        //sb.append("      , E_TS_KAN_SET_SISN SETSISN ");
        //sb.append("      WHERE ");
        //sb.append("      BILL.A_BILL_ID = ASOTI.A_BILL_ID ");
        //sb.append("      AND (   SETSISN.A_SISNKAI_CD = ASOTI.A_SISNKAI_CD ");
        //sb.append("           OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + " ) ");
        //sb.append("      AND SETSISN.A_TERM_ID = ? ");
        //sb.append("      AND SETSISN.A_USERKBN_CD = ? ");
        //sb.append("      ) ");


        //sb.append("  ) BILL ");
        //sb.append("  , E_TS_KAN_BILL KANBILL ");

        //sb.append("  WHERE ");
        //sb.append("  BILL.A_SITEN_CD = KANBILL.A_SITEN_CD ");
        //sb.append("  AND BILL.A_EIGYO_CD = KANBILL.A_EIGYO_CD ");
        //sb.append("  AND BILL.A_SC_CD = KANBILL.A_SC_CD ");
        //sb.append("  AND BILL.A_BILL_ID  = KANBILL.A_BILL_ID ");
        //sb.append("  AND KANBILL.A_TERM_ID =  ? ");
        //sb.append("  AND KANBILL.A_USERKBN_CD = ? ");
        //sb.append(") ALLBILL ");

        sb.append("INSERT");
        sb.append("  " + HINT_HEAD);
        sb.append("  INTO");
        sb.append("    E_TS_KOAREA");
        sb.append("      SELECT");
        sb.append("          (A_TS_KOAREA_ID_SEQ.NEXTVAL)");
        sb.append("          ,ALLBILL.A_SITEN_CD");
        sb.append("          ,ALLBILL.A_EIGYO_CD");
        sb.append("          ,ALLBILL.A_SC_CD");
        sb.append("          ,ALLBILL.A_BILL_ID");
        sb.append("          ,ALLBILL.A_TERM_ID");
        sb.append("          ,ALLBILL.A_USERKBN_CD");
        sb.append("          ,SYSDATE");
        sb.append("          ,?");    // レコード更新者
        sb.append("        FROM");
        sb.append("          (");
        sb.append("            SELECT");
        sb.append("                AREABILL.A_SITEN_CD");
        sb.append("                ,AREABILL.A_EIGYO_CD");
        sb.append("                ,AREABILL.A_SC_CD");
        sb.append("                ,AREABILL.A_BILL_ID");
        sb.append("                ,AREABILL.A_TERM_ID");
        sb.append("                ,AREABILL.A_USERKBN_CD");
        sb.append("              FROM");
        sb.append("                (");
        sb.append("                  SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                      " + HINT_BILL_TSAREA);
        sb.append("                      BILL.A_SITEN_CD");
        sb.append("                      ,BILL.A_EIGYO_CD");
        sb.append("                      ,BILL.A_SC_CD");
        sb.append("                      ,BILL.A_BILL_ID");
        sb.append("                      ,BILL.A_GYOUKAKU_FLG");
        sb.append("                      ,BILL.A_TERM_ID");
        sb.append("                      ,BILL.A_USERKBN_CD");
        sb.append("                    FROM");
        sb.append("                      (");
        sb.append("                        SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                            " + HINT_BILL_TEMP);
        sb.append("                            BILL.A_SITEN_CD");
        sb.append("                            ,BILL.A_EIGYO_CD");
        sb.append("                            ,BILL.A_SC_CD");
        sb.append("                            ,BILL.A_BILL_ID");
        sb.append("                            ,BILL.A_SISNKAI_CD");
        sb.append("                            ,BILL.A_GYOUKAKU_FLG");
        sb.append("                            ,TEMP.A_TERM_ID");
        sb.append("                            ,TEMP.A_USERKBN_CD");
        sb.append("                            ,TEMP.A_SISNKAI_SBT");
        sb.append("                            ,TEMP.A_SETTEI_CD");
        sb.append("                          FROM");
        sb.append("                            (");
        sb.append("                              SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                                  " + HINT_BILL);
        sb.append("                                  BILL.A_SITEN_CD");
        sb.append("                                  ,BILL.A_EIGYO_CD");
        sb.append("                                  ,BILL.A_SC_CD");
        sb.append("                                  ,BILL.A_BILL_ID");
        sb.append("                                  ,BILL.A_SISNKAI_CD");
        sb.append("                                  ,BILL.A_GYOUKAKU_FLG");
        sb.append("                                FROM");
        sb.append("                                  E_KIKIBILL BILL");
        sb.append("                                WHERE");
        sb.append("                                  BILL.A_GENYOU_FLG = 1");
        sb.append("                                  AND BILL.A_SC_CD = ?");    // サービスセンタCD
        sb.append("                            ) BILL");
        // III-V1-5-1 変更行
        //sb.append("                             ," + DataCreateConstants.WK_SCHEMA_NM
                                               //+ ".TEMP_E_TS_KOAREA_TERM_LIST TEMP ");
        sb.append("                             ," + wkSchemaNm
                + ".TEMP_E_TS_KOAREA_TERM_LIST TEMP ");
        sb.append("                         WHERE");
        sb.append("                            EXISTS (");
        sb.append("                              SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                                  " + HINT_ASOTI_SETSISN);
        sb.append("                                  'X'");
        sb.append("                                FROM");
        sb.append("                                  (");
        // 監視装置Enからサービスセンタ内の全ての現用装置を取得する
        sb.append("                                    SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                                        " + HINT_SOTI_BILL);
        sb.append("                                        SOTI.A_BILL_ID");
        sb.append("                                        ,SOTI.A_SISNKAI_CD");
        sb.append("                                      FROM");
        sb.append("                                        E_SOTI SOTI");
        sb.append("                                        ,E_KIKIBILL BILL");
        sb.append("                                      WHERE");
        sb.append("                                        SOTI.A_GENYOU_FLG = 1");
        sb.append("                                        AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                        AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                        AND BILL.A_SC_CD = ?");    // サービスセンタCD
        sb.append("                                    UNION");
        // 情報転送装置Enからサービスセンタ内の全ての現用装置を取得する
        sb.append("                                    SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                                        " + HINT_XFER_BILL);
        sb.append("                                        SOTI.A_BILL_ID");
        sb.append("                                        ,SOTI.A_SISNKAI_CD");
        sb.append("                                      FROM");
        sb.append("                                        E_XFER SOTI");
        sb.append("                                        ,E_KIKIBILL BILL");
        sb.append("                                      WHERE");
        sb.append("                                        SOTI.A_GENYOU_FLG = 1");
        sb.append("                                        AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                        AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                        AND BILL.A_SC_CD = ?");    // サービスセンタCD
        sb.append("                                    UNION");
        // センタ接続装置Enからサービスセンタ内の全ての現用装置を取得する
        sb.append("                                    SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                                        " + HINT_CENTER_DIV_BILL);
        sb.append("                                        SOTI.A_BILL_ID");
        sb.append("                                        ,SOTI.A_SISNKAI_CD");
        sb.append("                                      FROM");
        sb.append("                                        E_CENTER_DIV SOTI");
        sb.append("                                        ,E_KIKIBILL BILL");
        sb.append("                                      WHERE");
        sb.append("                                        SOTI.A_GENYOU_FLG = 1");
        sb.append("                                        AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                        AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                        AND BILL.A_SC_CD = ?");    // サービスセンタCD
        sb.append("                                    UNION");
        // 情報転送装置ユニットEnからサービスセンタ内の全ての現用装置を取得する
        sb.append("                                    SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                                        " + HINT_XFERUNIT_BILL);
        sb.append("                                        SOTI.A_BILL_ID");
        sb.append("                                        ,SOTI.A_SISNKAI_CD");
        sb.append("                                      FROM");
        sb.append("                                        E_XFERUNIT SOTI");
        sb.append("                                        ,E_KIKIBILL BILL");
        sb.append("                                      WHERE");
        sb.append("                                        SOTI.A_GENYOU_FLG = 1");
        sb.append("                                        AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                        AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                        AND BILL.A_SC_CD = ?");    // サービスセンタCD
        sb.append("                                    UNION");
        // 簡易ＲＥ地気Enからサービスセンタ内の全ての現用装置を取得する
        sb.append("                                    SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                                        " + HINT_KANNIRE_BILL);
        sb.append("                                        SOTI.A_BILL_ID");
        sb.append("                                        ,SOTI.A_SISNKAI_CD");
        sb.append("                                      FROM");
        sb.append("                                        E_KANNIRE SOTI");
        sb.append("                                        ,E_KIKIBILL BILL");
        sb.append("                                      WHERE");
        sb.append("                                        SOTI.A_GENYOU_FLG = 1");
        sb.append("                                        AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                        AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                        AND BILL.A_SC_CD = ?");    // サービスセンタCD
        sb.append("                                  ) ASOTI");
        sb.append("                                  ,E_TS_KAN_SET_SISN SETSISN");
        sb.append("                                WHERE");
        sb.append("                                  SETSISN.A_TERM_ID = TEMP.A_TERM_ID");
        sb.append("                                  AND SETSISN.A_USERKBN_CD = TEMP.A_USERKBN_CD");
        sb.append("                                  AND BILL.A_BILL_ID = ASOTI.A_BILL_ID");
        sb.append("                                  AND (");
        sb.append("                                    SETSISN.A_SISNKAI_CD = ASOTI.A_SISNKAI_CD");
        sb.append("                                    OR SETSISN.A_SISNKAI_CD = 0");
        sb.append("                                  )");
        sb.append("                                  AND EXISTS (");
        // 資産管理会社識別が装置の場合
        sb.append("                                      SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                                          " + HINT_BILLSISN);
        sb.append("                                          A_SISNKAI_CD");
        sb.append("                                        FROM");
        sb.append("                                          E_TS_KAN_SISN BILLSISN");
        sb.append("                                        WHERE");
        sb.append("                                          BILLSISN.A_TERM_ID = SETSISN.A_TERM_ID");
        sb.append("                                          AND BILLSISN.A_USERKBN_CD = SETSISN.A_USERKBN_CD");
        sb.append("                                          AND (");
        sb.append("                                            1 = DECODE(TEMP.A_SISNKAI_SBT, 2, 0, 1)");
        sb.append("                                            OR ASOTI.A_SISNKAI_CD = BILLSISN.A_SISNKAI_CD");
        sb.append("                                          )");
        sb.append("                                  )");
        sb.append("                            )");
        sb.append("                      ) BILL");
        sb.append("                      ,E_TS_KAN_AREA TSAREA");
        sb.append("                    WHERE");
        sb.append("                      TSAREA.A_TERM_ID = BILL.A_TERM_ID");
        sb.append("                      AND TSAREA.A_USERKBN_CD = BILL.A_USERKBN_CD");
        sb.append("                      AND TSAREA.A_SITEN_CD = BILL.A_SITEN_CD");
        sb.append("                      AND (");
        sb.append("                        (");
        // 監視エリア設定をサービスセンタまで指定した場合
        sb.append("                          TSAREA.A_EIGYO_CD = BILL.A_EIGYO_CD");
        sb.append("                          AND TSAREA.A_SC_CD = BILL.A_SC_CD");
        sb.append("                          AND TSAREA.A_SETTEI_CD = 3");
        sb.append("                        )");
        sb.append("                        OR (");
        // 監視エリア設定を県域支店まで指定した場合
        sb.append("                          TSAREA.A_EIGYO_CD = BILL.A_EIGYO_CD");
        sb.append("                          AND TSAREA.A_SC_CD = 0");
        sb.append("                          AND TSAREA.A_SETTEI_CD = 2");
        sb.append("                        )");
        sb.append("                        OR (");
        // 監視エリア設定をブロック支店まで指定した場合
        sb.append("                          TSAREA.A_EIGYO_CD = 0");
        sb.append("                          AND TSAREA.A_SC_CD = 0");
        sb.append("                          AND TSAREA.A_SETTEI_CD = 1");
        sb.append("                        )");
        sb.append("                      )");
        // 設定状態CDによる条件
        sb.append("                      AND BILL.A_GYOUKAKU_FLG IN (1, DECODE(BILL.A_SETTEI_CD, 8, 1, 0))");
        // 資産管理会社識別がビルの場合
        sb.append("                      AND EXISTS (");
        sb.append("                          SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                              " + HINT_BILLSISN);
        sb.append("                              A_SISNKAI_CD");
        sb.append("                            FROM");
        sb.append("                              E_TS_KAN_SISN BILLSISN");
        sb.append("                            WHERE");
        sb.append("                              TSAREA.A_TERM_ID = BILLSISN.A_TERM_ID");
        sb.append("                              AND TSAREA.A_USERKBN_CD = BILLSISN.A_USERKBN_CD");
        sb.append("                              AND (");
        sb.append("                                1 = DECODE(BILL.A_SISNKAI_SBT, 1, 0, 1)");
        sb.append("                                OR BILL.A_SISNKAI_CD = BILLSISN.A_SISNKAI_CD");
        sb.append("                              )");
        sb.append("                      )");
        sb.append("                ) AREABILL");
        sb.append("            UNION");
        sb.append("            SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                " + HINT_BILL_KANBILL);
        sb.append("                KANBILL.A_SITEN_CD");
        sb.append("                ,KANBILL.A_EIGYO_CD");
        sb.append("                ,KANBILL.A_SC_CD");
        sb.append("                ,KANBILL.A_BILL_ID");
        sb.append("                ,BILL.A_TERM_ID");
        sb.append("                ,BILL.A_USERKBN_CD");
        sb.append("              FROM");
        sb.append("                (");
        sb.append("                  SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                      " + HINT_BILL_TEMP);
        sb.append("                      BILL.A_SITEN_CD");
        sb.append("                      ,BILL.A_EIGYO_CD");
        sb.append("                      ,BILL.A_SC_CD");
        sb.append("                      ,BILL.A_BILL_ID");
        sb.append("                      ,BILL.A_SISNKAI_CD");
        sb.append("                      ,TEMP.A_TERM_ID");
        sb.append("                      ,TEMP.A_USERKBN_CD");
        sb.append("                    FROM");
        sb.append("                      (");
        sb.append("                        SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                            " + HINT_BILL);
        sb.append("                            BILL.A_SITEN_CD");
        sb.append("                            ,BILL.A_EIGYO_CD");
        sb.append("                            ,BILL.A_SC_CD");
        sb.append("                            ,BILL.A_BILL_ID");
        sb.append("                            ,BILL.A_SISNKAI_CD");
        sb.append("                          FROM");
        sb.append("                            E_KIKIBILL BILL");
        sb.append("                          WHERE");
        sb.append("                            BILL.A_GENYOU_FLG = 1");
        sb.append("                            AND BILL.A_SC_CD = ?");    // サービスセンタCD
        sb.append("                      ) BILL");
        // III-V1-5-1 変更行
        //sb.append("                       ," + DataCreateConstants.WK_SCHEMA_NM
                                         //+ ".TEMP_E_TS_KOAREA_TERM_LIST TEMP ");
        sb.append("                       ," + wkSchemaNm
                + ".TEMP_E_TS_KOAREA_TERM_LIST TEMP ");
        sb.append("                   WHERE");
        sb.append("                      EXISTS (");
        sb.append("                        SELECT ");
        // CWII-1600 SI 削除行
        // sb.append("                            " + HINT_ASOTI_SETSISN);
        sb.append("                            'X'");
        sb.append("                          FROM");
        sb.append("                            (");
        // 監視装置Enからサービスセンタ内の全ての現用装置を取得する
        sb.append("                              SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                                  " + HINT_SOTI_BILL);
        sb.append("                                  SOTI.A_BILL_ID");
        sb.append("                                  ,SOTI.A_SISNKAI_CD");
        sb.append("                                FROM");
        sb.append("                                  E_SOTI SOTI");
        sb.append("                                  ,E_KIKIBILL BILL");
        sb.append("                                WHERE");
        sb.append("                                  SOTI.A_GENYOU_FLG = 1");
        sb.append("                                  AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                  AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                  AND BILL.A_SC_CD = ?");    // サービスセンタCD
        sb.append("                              UNION");
        // 情報転送装置状態管理Enからサービスセンタ内の全ての現用装置を取得する
        sb.append("                              SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                                  " + HINT_XFER_BILL);
        sb.append("                                  SOTI.A_BILL_ID");
        sb.append("                                  ,SOTI.A_SISNKAI_CD");
        sb.append("                                FROM");
        sb.append("                                  E_XFER SOTI");
        sb.append("                                  ,E_KIKIBILL BILL");
        sb.append("                                WHERE");
        sb.append("                                  SOTI.A_GENYOU_FLG = 1");
        sb.append("                                  AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                  AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                  AND BILL.A_SC_CD = ?");    // サービスセンタCD
        sb.append("                              UNION");
        // センタ接続装置Enからサービスセンタ内の全ての現用装置を取得する
        sb.append("                              SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                                  " + HINT_CENTER_DIV_BILL);
        sb.append("                                  SOTI.A_BILL_ID");
        sb.append("                                  ,SOTI.A_SISNKAI_CD");
        sb.append("                                FROM");
        sb.append("                                  E_CENTER_DIV SOTI");
        sb.append("                                  ,E_KIKIBILL BILL");
        sb.append("                                WHERE");
        sb.append("                                  SOTI.A_GENYOU_FLG = 1");
        sb.append("                                  AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                  AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                  AND BILL.A_SC_CD = ?");    // サービスセンタCD
        sb.append("                              UNION");
        // 監視装置Enからサービスセンタ内の全ての現用装置を取得する
        sb.append("                              SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                                  " + HINT_XFERUNIT_BILL);
        sb.append("                                  SOTI.A_BILL_ID");
        sb.append("                                  ,SOTI.A_SISNKAI_CD");
        sb.append("                                FROM");
        sb.append("                                  E_XFERUNIT SOTI");
        sb.append("                                  ,E_KIKIBILL BILL");
        sb.append("                                WHERE");
        sb.append("                                  SOTI.A_GENYOU_FLG = 1");
        sb.append("                                  AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                  AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                  AND BILL.A_SC_CD = ?");    // サービスセンタCD
        sb.append("                              UNION");
        // 情報転送装置ユニットEnからサービスセンタ内の全ての現用装置を取得する
        sb.append("                              SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                                  " + HINT_KANNIRE_BILL);
        sb.append("                                  SOTI.A_BILL_ID");
        sb.append("                                  ,SOTI.A_SISNKAI_CD");
        sb.append("                                FROM");
        sb.append("                                  E_KANNIRE SOTI");
        sb.append("                                  ,E_KIKIBILL BILL");
        sb.append("                                WHERE");
        sb.append("                                  SOTI.A_GENYOU_FLG = 1");
        sb.append("                                  AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                  AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                  AND BILL.A_SC_CD = ?");    // サービスセンタCD
        sb.append("                            ) ASOTI");
        sb.append("                            ,E_TS_KAN_SET_SISN SETSISN");
        sb.append("                          WHERE");
        sb.append("                            BILL.A_BILL_ID = ASOTI.A_BILL_ID");
        sb.append("                            AND (");
        sb.append("                              SETSISN.A_SISNKAI_CD = ASOTI.A_SISNKAI_CD");
        sb.append("                              OR SETSISN.A_SISNKAI_CD = 0");
        sb.append("                            )");
        sb.append("                            AND SETSISN.A_TERM_ID = TEMP.A_TERM_ID");
        sb.append("                            AND SETSISN.A_USERKBN_CD = TEMP.A_USERKBN_CD");
        sb.append("                      )");
        sb.append("                ) BILL");
        sb.append("                ,E_TS_KAN_BILL KANBILL");
        sb.append("              WHERE");
        sb.append("                BILL.A_SITEN_CD = KANBILL.A_SITEN_CD");
        sb.append("                AND BILL.A_EIGYO_CD = KANBILL.A_EIGYO_CD");
        sb.append("                AND BILL.A_SC_CD = KANBILL.A_SC_CD");
        sb.append("                AND BILL.A_BILL_ID = KANBILL.A_BILL_ID");
        sb.append("                AND KANBILL.A_TERM_ID = BILL.A_TERM_ID");
        sb.append("                AND KANBILL.A_USERKBN_CD = BILL.A_USERKBN_CD");
        sb.append("          ) ALLBILL");
        sb.append("        WHERE");
        // 全国端末以外の場合の条件
        sb.append("          EXISTS (");
        sb.append("            SELECT");
        // CWII-1600 SI 削除行
        // sb.append("                " + HINT_USER);
        sb.append("                'X'");
        sb.append("              FROM");
        sb.append("                E_USER U");
        sb.append("              WHERE");
        sb.append("                U.A_TERM_ID = ALLBILL.A_TERM_ID");
        sb.append("                AND U.A_USERKBN_CD = ALLBILL.A_USERKBN_CD");
        sb.append("                AND (");
        sb.append("                  (");
        sb.append("                    U.A_SITEN_CD = ALLBILL.A_SITEN_CD");
        sb.append("                    AND U.A_EIGYO_CD = ALLBILL.A_EIGYO_CD");
        sb.append("                    AND U.A_SC_CD = ALLBILL.A_SC_CD");
        sb.append("                  )");
        sb.append("                  OR (");
        sb.append("                    U.A_SITEN_CD = ALLBILL.A_SITEN_CD");
        sb.append("                    AND U.A_EIGYO_CD = ALLBILL.A_EIGYO_CD");
        sb.append("                    AND U.A_SC_CD = 0");
        sb.append("                  )");
        sb.append("                  OR (");
        sb.append("                    U.A_SITEN_CD = ALLBILL.A_SITEN_CD");
        sb.append("                    AND U.A_EIGYO_CD = 0");
        sb.append("                    AND U.A_SC_CD = 0");
        sb.append("                  )");
        sb.append("                  OR (");
        sb.append("                    U.A_SITEN_CD = 0");
        sb.append("                  )");
        sb.append("                )");
        sb.append("          )");
        // II-V1-5(mantis530,1099) 変更終了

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

        // II-V1-5(mantis530,1099) 変更開始
        // 対象個別区域への登録情報
        //ps.setString(index++, param.getTermId());              //端末管理ID
        //ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
        //ps.setString(index++, param.getRecUpdateId());         //レコード更新者

        //ps.setInt(index++, param.getScCd());                   //サービスセンタCD

        //ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        //ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        //ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        //ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        //ps.setInt(index++, param.getScCd());                   //サービスセンタCD

        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
        //    //▼資産管理会社識別が設備資産の場合
        //    // 対象設定用監視資産管理会社へのパラメータ
        //    ps.setString(index++, param.getTermId());          //端末管理ID
        //    ps.setInt(index++, param.getUserKbnCd());          //ユーザ区分CD
        //}

        // 対象設定用監視設備資産管理会社へのパラメータ
        //ps.setString(index++, param.getTermId());              //端末管理ID
        //ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD


        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
        //    // ▼資産管理会社識別がビル資産の場合
        //    // 対象設定用監視資産管理会社へのパラメータ
        //    ps.setString(index++, param.getTermId());          //端末管理ID
        //    ps.setInt(index++, param.getUserKbnCd());          //ユーザ区分CD
        //}

        // 対象設定用監視区域設定へのパラメータ
        //ps.setString(index++, param.getTermId());              //端末管理ID
        //ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD

        // 対象設定用監視設備資産管理会社へのパラメータ(ビル個別)
        //ps.setInt(index++, param.getScCd());                   //サービスセンタCD

        //ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        //ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        //ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        //ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        //ps.setInt(index++, param.getScCd());                   //サービスセンタCD

        //ps.setString(index++, param.getTermId());              //端末管理ID
        //ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD

        // 対象設定用監視ビル設定へのパラメータ(ビル個別)
        //ps.setString(index++, param.getTermId());              //端末管理ID
        //ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD

        ps.setString(index++, param.getRecUpdateId());         //レコード更新者
        ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        // II-V1-5(mantis530,1099) 変更終了

        return ps;
    }
}

/*
 * $Log: InsertDataRefSetupMonitorAreaMesrInfoCustTermBilNmlDAO.java,v $
 * Revision 1.4  2017/06/23 06:14:01  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */