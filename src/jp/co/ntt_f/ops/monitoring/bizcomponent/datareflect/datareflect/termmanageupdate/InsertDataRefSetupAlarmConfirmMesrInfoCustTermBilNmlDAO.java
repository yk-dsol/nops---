package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.MesrTerminalBO;
// II-V1-5(mantis530,1099) 削除開始
//import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
//import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
//import jp.co.ntt_f.ops.common.constants.SetteiCdAllValConstants;
//import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
//import jp.co.ntt_f.ops.common.constants.SisnkaiSbtConstants;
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
 * <p>[概 要] データ反映にて、対象設定用個別確認区域を登録する処理を行います。</p>
 * <p>[詳 細] 東西センタより情報を取得して登録処理を行います。<br>
 *            自サイトのみ参照します。</p>
 * <p>[備 考] 文キャッシュを有効とします。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2009/10/05 故障管理ID:0000634 新規</p>
 * <p>[履 歴] 2012/03/21 II-V1-5(mantis530,1099) 変更<br>
 *            2017/06/14 III-V1-5-1 変更。<br>
 *            2018/05/17 CWIII-0904 変更。</p>
 * <p>Copyright(c) 2009,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 2009/10/05 阿部 雄太 初版
 * @author 2012/03/21 京谷 和浩 II-V1-5(mantis530,1099) 変更
 * @author 2017/06/14 陳 ろ III-V1-5-1 変更
 * @author 2018/05/17 飯島 健一 CWIII-0904 変更
 * @see AbstractWKInsertDAO
 */
// III-V1-5-1 変更行
//public final class InsertDataRefSetupAlarmConfirmMesrInfoCustTermBilNmlDAO
    //extends AbstractInsertDAO {
public final class InsertDataRefSetupAlarmConfirmMesrInfoCustTermBilNmlDAO
        extends AbstractWKInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "INSERT__DATAREF_SETUP_ALARM_CONFIRM_MESR_INFO_CUST_TERM_BIL_NML_DAO";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(InsertDataRefSetupAlarmConfirmMesrInfoCustTermBilNmlDAO.class);

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "InsertDataRefSetupAlarmConfirmMesrInfoCustTermBilNmlDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createInsHint("", CLASS_NAME);

    // II-V1-5(mantis530,1099) 変更開始
    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_TSAREA1 =
    //    DBUtil.createInsHint("LEADING(TSAREA) USE_NL(BILL) INDEX(BILL E_KIKIBILL_N5) INDEX(TSAREA E_TS_KAKU_AREA_N1)"
    //            , CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_TSAREA2 =
    //    DBUtil.createInsHint("INDEX(TSAREA E_TS_KAKU_AREA_N1)", CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_PUSH_SUBQ1 =
    //    DBUtil.createInsHint("PUSH_SUBQ INDEX(BILL E_KIKIBILL_N5)", CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_PUSH_SUBQ2 =
    //    DBUtil.createInsHint("PUSH_SUBQ INDEX(BILL E_KIKIBILL_N6)", CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_PUSH_SUBQ3 =
    //    DBUtil.createInsHint("PUSH_SUBQ LEADING(BILL) INDEX(BILL E_KIKIBILL_N6)", CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_PUSH_SUBQ4 =
    //    DBUtil.createInsHint("PUSH_SUBQ LEADING(KANBILL) INDEX(BILL E_KIKIBILL_N5))", CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_SETSISN1 =
    //    DBUtil.createInsHint("INDEX(SETSISN E_TS_KAKU_SET_SISN_U2)", CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_SETSISN2 =
    //    DBUtil.createInsHint("INDEX(SETSISN E_TS_KAKU_SET_SISN_U2) INDEX(BILSISN E_TS_KAKU_SISN_U2)", CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_BILL1 =
    //    DBUtil.createInsHint("LEADING(BILL) INDEX(SOTI E_SOTI_N2) INDEX(BILL E_KIKIBILL_N6) USE_NL(SOTI)", CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_BILL2 =
    //    DBUtil.createInsHint("LEADING(BILL) INDEX(SOTI E_XFER_N3) INDEX(BILL E_KIKIBILL_N6) USE_NL(SOTI)", CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_BILL3 =
    //    DBUtil.createInsHint("LEADING(BILL) INDEX(SOTI E_CENTER_DIV_N2) INDEX(BILL E_KIKIBILL_N6) USE_NL(SOTI)"
    //            , CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_BILL4 =
    //    DBUtil.createInsHint("LEADING(BILL) INDEX(SOTI E_XFERUNIT_N2) INDEX(BILL E_KIKIBILL_N6) USE_NL(SOTI)"
    //            , CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_BILL5 =
    //    DBUtil.createInsHint("LEADING(BILL) INDEX(SOTI E_KANNIRE_N2) INDEX(BILL E_KIKIBILL_N6) USE_NL(SOTI)"
    //            , CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_BILL6 =
    //    DBUtil.createInsHint("LEADING(BILL) INDEX(SOTI E_SOTI_N2)  INDEX(BILL E_KIKIBILL_N6) USE_NL(SOTI)"
    //            , CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_KANBILL1 =
    //    DBUtil.createInsHint("LEADING(KANBILL) USE_NL(BILL) INDEX(BILL E_KIKIBILL_N5) INDEX(KANBILL E_TS_KAKU_BILL_N1)"
    //            , CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_KANBILL2 =
    //    DBUtil.createInsHint("INDEX(KANBILL E_TS_KAKU_BILL_N1)", CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_KOAREA =
    //    DBUtil.createInsHint("INDEX(KOAREA E_TS_KOAREA_U2)", CLASS_NAME);

    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_BILSISN =
    //    DBUtil.createInsHint("INDEX(BILSISN E_TS_KAKU_SISN_U2)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_BILL_TSAREA =
            // CWIII-0904 修正開始
            //DBUtil.createInsHint("LEADING(TSAREA) USE_NL(BILL)"
            //        + " INDEX(TSAREA E_TS_KAKU_AREA_N1)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);
            // CWIII-0904 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT_BILL_TEMP =
            // CWIII-0904 修正開始
            //DBUtil.createInsHint("LEADING(TEMP) INDEX(TEMP TEMP_E_TS_KAAREA_TERM_LIST_P)"
            //        + " USE_NL(BILL)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);
            // CWIII-0904 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT_BILL =
            // CWIII-0904 修正行
            //DBUtil.createInsHint("INDEX(BILL E_KIKIBILL_N6)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_ASOTI_SETSISN =
            // CWIII-0904 修正開始
            //DBUtil.createInsHint("LEADING(SETSISN) USE_NL(ASOTI)"
            //        + " INDEX(SETSISN E_TS_KAKU_SET_SISN_U2)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);
            // CWIII-0904 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT_SOTI_BILL =
            // CWIII-0904 修正開始
            //DBUtil.createInsHint("LEADING(BILL) INDEX(SOTI E_SOTI_N2) INDEX(BILL E_KIKIBILL_N6)"
            //        + " USE_NL(SOTI)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);
            // CWIII-0904 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT_XFER_BILL =
            // CWIII-0904 修正開始
            //DBUtil.createInsHint("LEADING(BILL) INDEX(SOTI E_XFER_N3) INDEX(BILL E_KIKIBILL_N6)"
            //        + " USE_NL(SOTI)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);
            // CWIII-0904 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT_CENTER_DIV_BILL =
            // CWIII-0904 修正開始
            //DBUtil.createInsHint("LEADING(BILL) INDEX(SOTI E_CENTER_DIV_N2) INDEX(BILL E_KIKIBILL_N6)"
            //        + " USE_NL(SOTI)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);
            // CWIII-0904 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT_XFERUNIT_BILL =
            // CWIII-0904 修正開始
            //DBUtil.createInsHint("LEADING(BILL) INDEX(SOTI E_XFERUNIT_N2) INDEX(BILL E_KIKIBILL_N6)"
            //        + " USE_NL(SOTI)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);
            // CWIII-0904 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT_KANNIRE_BILL =
            // CWIII-0904 修正開始
            //DBUtil.createInsHint("LEADING(BILL) INDEX(SOTI E_KANNIRE_N2) INDEX(BILL E_KIKIBILL_N6)"
            //        + " USE_NL(SOTI)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);
            // CWIII-0904 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT_BILLSISN =
            // CWIII-0904 修正行
            //DBUtil.createInsHint("INDEX(BILLSISN E_TS_KAKU_SISN_N1)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_BILLSISN2 =
            // CWIII-0904 修正開始
            //DBUtil.createInsHint("INDEX(BILLSISN E_TS_KAKU_SISN_U2)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_BILL_KANBILL =
            // CWIII-0904 修正開始
            //DBUtil.createInsHint("LEADING(KANBILL) USE_NL(BILL)"
            //        + " INDEX(KANBILL E_TS_KAKU_BILL_N1)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);
            // CWIII-0904 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT_BILL_TEMP2 =
            // CWIII-0904 修正開始
            //DBUtil.createInsHint("LEADING(TEMP) INDEX(TEMP TEMP_E_TS_KAAREA_TERM_LIST_P)"
            //        + " USE_NL(BILL)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);
            // CWIII-0904 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT_BILL2 =
            // CWIII-0904 修正行
            //DBUtil.createInsHint("PUSH_SUBQ INDEX(BILL E_KIKIBILL_N6)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_ASOTI_SETSISN2 =
            // CWIII-0904 修正開始
            //DBUtil.createInsHint("LEADING(SETSISN) USE_NL(ASOTI)"
            //        + " INDEX(SETSISN E_TS_KAKU_SET_SISN_U2)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);
            // CWIII-0904 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT_SOTI_BILL2 =
            // CWIII-0904 修正開始
            //DBUtil.createInsHint("LEADING(BILL) USE_NL(SOTI) INDEX(SOTI E_SOTI_N2)"
            //        + " INDEX(BILL E_KIKIBILL_N6)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);
            // CWIII-0904 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT_XFER_BILL2 =
            // CWIII-0904 修正開始
            //DBUtil.createInsHint("LEADING(BILL) USE_NL(SOTI) INDEX(SOTI E_XFER_N3)"
            //        + " INDEX(BILL E_KIKIBILL_N6)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);
            // CWIII-0904 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT_CENTER_DIV_BILL2 =
            // CWIII-0904 修正開始
            //DBUtil.createInsHint("LEADING(BILL) USE_NL(SOTI) INDEX(SOTI E_CENTER_DIV_N2)"
            //        + " INDEX(BILL E_KIKIBILL_N6)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);
            // CWIII-0904 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT_XFERUNIT_BILL2 =
            // CWIII-0904 修正開始
            //DBUtil.createInsHint("LEADING(BILL) USE_NL(SOTI) INDEX(SOTI E_XFERUNIT_N2)"
            //        + " INDEX(BILL E_KIKIBILL_N6)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);
            // CWIII-0904 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT_KANNIRE_BILL2 =
            // CWIII-0904 修正開始
            //DBUtil.createInsHint("LEADING(BILL) USE_NL(SOTI) INDEX(SOTI E_KANNIRE_N2)"
            //        + " INDEX(BILL E_KIKIBILL_N6)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);
            // CWIII-0904 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT_KOAREA =
            // CWIII-0904 修正行
            //DBUtil.createInsHint("INDEX(KOAREA E_TS_KOAREA_U2)", CLASS_NAME);
            DBUtil.createInsHint("", CLASS_NAME);

    // II-V1-5(mantis530,1099) 変更終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public InsertDataRefSetupAlarmConfirmMesrInfoCustTermBilNmlDAO(String newFunctionName, String newUserId) {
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
        //sb.append(HINT);

        //sb.append("INTO ");
        //sb.append("E_TS_KAAREA ");  // 対象設定用個別確認区域

        //sb.append("SELECT ");
        //sb.append(" (A_TS_KAAREA_ID_SEQ.NEXTVAL) ");
        //sb.append(",ALLBILL.A_SITEN_CD ");
        //sb.append(",ALLBILL.A_EIGYO_CD ");
        //sb.append(",ALLBILL.A_SC_CD ");
        //sb.append(",ALLBILL.A_BILL_ID ");
        //sb.append(",? ");
        //sb.append(",? ");
        //sb.append(",SYSDATE ");
        //sb.append(",? ");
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
        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
        //    // ▼資産管理会社識別がビル資産の場合（パターン２）
        //    sb.append(HINT_TSAREA2);
        //} else {
        //    // パターン１、パターン３、パターン４
        //    sb.append(HINT_TSAREA1);
        //}
        //sb.append("    BILL.A_SITEN_CD ");
        //sb.append("    ,BILL.A_EIGYO_CD ");
        //sb.append("    ,BILL.A_SC_CD ");
        //sb.append("    ,BILL.A_BILL_ID ");
        //sb.append("    FROM  ");

        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
        //    // ▼資産管理会社識別がビル資産の場合（パターン２）
        //    sb.append("    ( ");
        //    sb.append("      SELECT ");
        //    sb.append(HINT_BILSISN);
        //    sb.append("      BILL.A_SITEN_CD ");
        //    sb.append("      ,BILL.A_EIGYO_CD ");
        //    sb.append("      ,BILL.A_SC_CD ");
        //    sb.append("      ,BILL.A_BILL_ID ");
        //   sb.append("      FROM  ");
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

        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
        //    // ▼資産管理会社識別がビル資産の場合（パターン２）
        //    sb.append(HINT_PUSH_SUBQ3);
        //} else if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
        //    // ▼資産管理会社識別が設備資産の場合（パターン３）
        //    sb.append(HINT_PUSH_SUBQ2);
        //} else {
        //    // パターン１、パターン４
        //    sb.append(HINT_PUSH_SUBQ1);
        //}
        //sb.append("          BILL.A_SITEN_CD ");
        //sb.append("          ,BILL.A_EIGYO_CD ");
        //sb.append("          ,BILL.A_SC_CD ");
        //sb.append("          ,BILL.A_BILL_ID ");
        //sb.append("          ,BILL.A_SISNKAI_CD ");
        //sb.append("          FROM E_KIKIBILL BILL ");
        //sb.append("          WHERE BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //if (param.getSetteiCd() == SetteiCdConstants.EXBIZ_EQUIP_ON) {
        //    // ▼設定状況ＣＤが業拡有の場合（パターン４）
        //    sb.append("        AND BILL.A_GYOUKAKU_FLG = " + GyoukakuFlgConstants.FLAG_ON + " ");
        //}
        //sb.append("            AND BILL.A_SC_CD = ? ");
        //sb.append("        ) BILL ");
        //sb.append("        WHERE ");
        //sb.append("        EXISTS (");
        //sb.append("          SELECT ");
        //// ▼資産管理会社識別が設備資産の場合（パターン３）
        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
        //    sb.append(HINT_SETSISN2);
        //} else {
        //    // パターン１、パターン２、パターン４
        //    sb.append(HINT_SETSISN1);
        //}
        //sb.append("          'X' ");
        //sb.append("          FROM ");
        //sb.append("          ( ");
        //sb.append("          SELECT ");
        //sb.append(HINT_BILL1);
        //sb.append("          SOTI.A_BILL_ID, SOTI.A_SISNKAI_CD ");
        //sb.append("          FROM E_SOTI SOTI ");
        //sb.append("          ,E_KIKIBILL BILL");
        //sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND SOTI.A_BILL_ID = BILL.A_BILL_ID ");
        //sb.append("          AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND BILL.A_SC_CD = ? ");
        //sb.append("          UNION ");
        //sb.append("          SELECT ");
        //sb.append(HINT_BILL2);
        //sb.append("          SOTI.A_BILL_ID, SOTI.A_SISNKAI_CD ");
        //sb.append("          FROM E_XFER SOTI ");
        //sb.append("          ,E_KIKIBILL BILL ");
        //sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        //sb.append("          AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND BILL.A_SC_CD = ? ");
        //sb.append("          UNION ");
        //sb.append("          SELECT ");
        //sb.append(HINT_BILL3);
        //sb.append("          SOTI.A_BILL_ID, SOTI.A_SISNKAI_CD ");
        //sb.append("          FROM E_CENTER_DIV SOTI ");
        //sb.append("          ,E_KIKIBILL BILL ");
        //sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND SOTI.A_BILL_ID = BILL.A_BILL_ID ");
        //sb.append("          AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND BILL.A_SC_CD = ? ");
        //sb.append("          UNION ");
        //sb.append("          SELECT ");
        //sb.append(HINT_BILL4);
        //sb.append("          SOTI.A_BILL_ID, SOTI.A_SISNKAI_CD ");
        //sb.append("          FROM E_XFERUNIT SOTI ");
        //sb.append("          ,E_KIKIBILL BILL ");
        //sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND SOTI.A_BILL_ID = BILL.A_BILL_ID ");
        //sb.append("          AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND BILL.A_SC_CD = ? ");
        //sb.append("          UNION ");
        //sb.append("          SELECT ");
        //sb.append(HINT_BILL5);
        //sb.append("          SOTI.A_BILL_ID, SOTI.A_SISNKAI_CD ");
        //sb.append("          FROM E_KANNIRE SOTI ");
        //sb.append("          ,E_KIKIBILL BILL ");
        //sb.append("          WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND SOTI.A_BILL_ID = BILL.A_BILL_ID ");
        //sb.append("          AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND BILL.A_SC_CD = ? ");
        //sb.append("          ) ASOTI ");
        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
        //    // ▼資産管理会社識別が設備資産の場合（パターン３）
        //    sb.append("          , E_TS_KAKU_SISN BILSISN ");
        //}
        //sb.append("          , E_TS_KAKU_SET_SISN SETSISN ");
        //sb.append("          WHERE ");
        //sb.append("          BILL.A_BILL_ID = ASOTI.A_BILL_ID ");
        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
        //    // ▼資産管理会社識別が設備資産の場合（パターン３）
        //    sb.append("          AND ASOTI.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
        //    sb.append("          AND BILSISN.A_TERM_ID = ? ");
        //    sb.append("          AND BILSISN.A_USERKBN_CD = ? ");
        //}
        //sb.append("          AND ( SETSISN.A_SISNKAI_CD = ASOTI.A_SISNKAI_CD ");
        //sb.append("               OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + " ) ");
        //sb.append("          AND SETSISN.A_TERM_ID = ? ");
        //sb.append("          AND SETSISN.A_USERKBN_CD = ? ");
        //sb.append("          ) ");
        //
        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
        //    // ▼資産管理会社識別がビル資産の場合（パターン２）
        //    sb.append("      ) BILL ");
        //    sb.append("      , E_TS_KAKU_SISN BILSISN ");
        //    sb.append("      WHERE ");
        //    sb.append("      BILSISN.A_TERM_ID = ? ");
        //    sb.append("      AND BILSISN.A_USERKBN_CD = ? ");
        //    sb.append("      AND BILL.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
        //}

        //sb.append("    ) BILL ");
        //sb.append("    , E_TS_KAKU_AREA TSAREA ");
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
        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
        //    // ▼資産管理会社識別がビル資産の場合（パターン２）
        //    sb.append(HINT_KANBILL2);
        //} else {
        //    // パターン１、パターン３、パターン４
        //    sb.append(HINT_KANBILL1);
        //}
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
        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
        //    // ▼資産管理会社識別がビル資産の場合（パターン２）
        //    sb.append(HINT_PUSH_SUBQ4);
        //} else {
        //    // パターン１、パターン３、パターン４
        //    sb.append(HINT_PUSH_SUBQ2);
        //}
        //sb.append("      BILL.A_SITEN_CD ");
        //sb.append("      ,BILL.A_EIGYO_CD ");
        //sb.append("      ,BILL.A_SC_CD ");
        //sb.append("      ,BILL.A_BILL_ID ");
        //sb.append("      ,BILL.A_SISNKAI_CD ");
        //sb.append("      FROM E_KIKIBILL BILL ");
        //sb.append("      WHERE BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("      AND BILL.A_SC_CD = ? ");
        //sb.append("    ) BILL ");
        //sb.append("    WHERE ");
        //sb.append("    EXISTS (");
        //sb.append("      SELECT ");
        //sb.append(HINT_SETSISN1);
        //sb.append("      'X' ");
        //sb.append("      FROM ");
        //sb.append("      ( ");
        //sb.append("      SELECT ");
        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
        //    // ▼資産管理会社識別がビル資産の場合（パターン２）
        //    sb.append(HINT_BILL6);
        //} else {
        //    // パターン１、パターン３、パターン４
        //    sb.append(HINT_BILL1);
        //}
        //sb.append("      SOTI.A_BILL_ID, SOTI.A_SISNKAI_CD ");
        //sb.append("      FROM E_SOTI SOTI ");
        //sb.append("      ,E_KIKIBILL BILL ");
        //sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND SOTI.A_BILL_ID = BILL.A_BILL_ID ");
        //sb.append("          AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND BILL.A_SC_CD = ? ");
        //sb.append("      UNION ");
        //sb.append("      SELECT ");
        //sb.append(HINT_BILL2);
        //sb.append("      SOTI.A_BILL_ID, SOTI.A_SISNKAI_CD ");
        //sb.append("      FROM E_XFER SOTI ");
        //sb.append("      ,E_KIKIBILL BILL ");
        //sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND SOTI.A_BILL_ID = BILL.A_BILL_ID ");
        //sb.append("          AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND BILL.A_SC_CD = ? ");
        //sb.append("      UNION ");
        //sb.append("      SELECT ");
        //sb.append(HINT_BILL3);
        //sb.append("      SOTI.A_BILL_ID, SOTI.A_SISNKAI_CD ");
        //sb.append("      FROM E_CENTER_DIV SOTI ");
        //sb.append("      ,E_KIKIBILL BILL ");
        //sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND SOTI.A_BILL_ID = BILL.A_BILL_ID ");
        //sb.append("          AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND BILL.A_SC_CD = ? ");
        //sb.append("      UNION ");
        //sb.append("      SELECT ");
        //sb.append(HINT_BILL4);
        //sb.append("      SOTI.A_BILL_ID, SOTI.A_SISNKAI_CD ");
        //sb.append("      FROM E_XFERUNIT SOTI ");
        //sb.append("      ,E_KIKIBILL BILL ");
        //sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND SOTI.A_BILL_ID = BILL.A_BILL_ID ");
        //sb.append("          AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND BILL.A_SC_CD = ? ");
        //sb.append("      UNION ");
        //sb.append("      SELECT ");
        //sb.append(HINT_BILL5);
        //sb.append("      SOTI.A_BILL_ID, SOTI.A_SISNKAI_CD ");
        //sb.append("      FROM E_KANNIRE SOTI ");
        //sb.append("      ,E_KIKIBILL BILL ");
        //sb.append("      WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND SOTI.A_BILL_ID = BILL.A_BILL_ID ");
        //sb.append("          AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("          AND BILL.A_SC_CD = ? ");
        //sb.append("      ) ASOTI ");
        //sb.append("      , E_TS_KAKU_SET_SISN SETSISN ");
        //sb.append("      WHERE ");
        //sb.append("      BILL.A_BILL_ID = ASOTI.A_BILL_ID ");
        //sb.append("      AND ( SETSISN.A_SISNKAI_CD = ASOTI.A_SISNKAI_CD ");
        //sb.append("           OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + " ) ");
        //sb.append("      AND SETSISN.A_TERM_ID = ? ");
        //sb.append("      AND SETSISN.A_USERKBN_CD = ? ");
        //sb.append("      ) ");

        //sb.append("  ) BILL ");
        //sb.append("  , E_TS_KAKU_BILL KANBILL ");

        //sb.append("  WHERE ");
        //sb.append("  BILL.A_SITEN_CD = KANBILL.A_SITEN_CD ");
        //sb.append("  AND BILL.A_EIGYO_CD = KANBILL.A_EIGYO_CD ");
        //sb.append("  AND BILL.A_SC_CD = KANBILL.A_SC_CD ");
        //sb.append("  AND BILL.A_BILL_ID  = KANBILL.A_BILL_ID ");
        //sb.append("  AND KANBILL.A_TERM_ID =  ? ");
        //sb.append("  AND KANBILL.A_USERKBN_CD = ? ");
        //sb.append(") ALLBILL ");

        //sb.append("WHERE ");
        //sb.append("EXISTS (");
        //sb.append(" SELECT ");
        //sb.append(HINT_KOAREA);
        //sb.append(" 'X' ");
        //sb.append(" FROM ");
        //sb.append(" E_TS_KOAREA KOAREA  ");
        //sb.append(" WHERE ");
        //sb.append(" KOAREA.A_TERM_ID = ? ");
        //sb.append(" AND KOAREA.A_USERKBN_CD = ? ");
        //sb.append(" AND KOAREA.A_BILL_ID = ALLBILL.A_BILL_ID ");
        //sb.append(")");

        sb.append("INSERT");
        sb.append("  " + HINT);
        sb.append("  INTO");
        sb.append("    E_TS_KAAREA");
        sb.append("      SELECT");
        sb.append("          (A_TS_KAAREA_ID_SEQ.NEXTVAL)");
        sb.append("          ,ALLBILL.A_SITEN_CD");
        sb.append("          ,ALLBILL.A_EIGYO_CD");
        sb.append("          ,ALLBILL.A_SC_CD");
        sb.append("          ,ALLBILL.A_BILL_ID");
        sb.append("          ,ALLBILL.A_TERM_ID");
        sb.append("          ,ALLBILL.A_USERKBN_CD");
        sb.append("          ,SYSDATE");
        sb.append("          ,?");  // レコード更新者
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
        sb.append("                      " + HINT_BILL_TSAREA);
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
        sb.append("                            " + HINT_BILL_TEMP);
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
        sb.append("                                  " + HINT_BILL);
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
        sb.append("                                  AND BILL.A_SC_CD = ?");  // サービスセンタCD
        sb.append("                            ) BILL");
        // III-V1-5-1 変更行
        //sb.append("                             ," + DataCreateConstants.WK_SCHEMA_NM
                                               //+ ".TEMP_E_TS_KAAREA_TERM_LIST TEMP");
        sb.append("                             ," + wkSchemaNm
                + ".TEMP_E_TS_KAAREA_TERM_LIST TEMP");
        sb.append("                          WHERE");
        sb.append("                            EXISTS (");
        sb.append("                              SELECT");
        sb.append("                                  " + HINT_ASOTI_SETSISN);
        sb.append("                                  'X'");
        sb.append("                                FROM");
        sb.append("                                  (");
        // 監視装置Enからサービスセンタ内の全ての現用装置を取得する
        sb.append("                                    SELECT");
        sb.append("                                        " + HINT_SOTI_BILL);
        sb.append("                                        SOTI.A_BILL_ID");
        sb.append("                                        ,SOTI.A_SISNKAI_CD");
        sb.append("                                      FROM");
        sb.append("                                        E_SOTI SOTI");
        sb.append("                                        ,E_KIKIBILL BILL");
        sb.append("                                      WHERE");
        sb.append("                                        SOTI.A_GENYOU_FLG = 1");
        sb.append("                                        AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                        AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                        AND BILL.A_SC_CD = ?");  // サービスセンタCD
        sb.append("                                    UNION");
        // 情報転送装置Enからサービスセンタ内の全ての現用装置を取得する
        sb.append("                                    SELECT");
        sb.append("                                        " + HINT_XFER_BILL);
        sb.append("                                        SOTI.A_BILL_ID");
        sb.append("                                        ,SOTI.A_SISNKAI_CD");
        sb.append("                                      FROM");
        sb.append("                                        E_XFER SOTI");
        sb.append("                                        ,E_KIKIBILL BILL");
        sb.append("                                      WHERE");
        sb.append("                                        SOTI.A_GENYOU_FLG = 1");
        sb.append("                                        AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                        AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                        AND BILL.A_SC_CD = ?");  // サービスセンタCD
        sb.append("                                    UNION");
        // センタ接続装置Enからサービスセンタ内の全ての現用装置を取得する
        sb.append("                                    SELECT");
        sb.append("                                        " + HINT_CENTER_DIV_BILL);
        sb.append("                                        SOTI.A_BILL_ID");
        sb.append("                                        ,SOTI.A_SISNKAI_CD");
        sb.append("                                      FROM");
        sb.append("                                        E_CENTER_DIV SOTI");
        sb.append("                                        ,E_KIKIBILL BILL");
        sb.append("                                      WHERE");
        sb.append("                                        SOTI.A_GENYOU_FLG = 1");
        sb.append("                                        AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                        AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                        AND BILL.A_SC_CD = ?");  // サービスセンタCD
        sb.append("                                    UNION");
        // 情報転送装置ユニットEnからサービスセンタ内の全ての現用装置を取得する
        sb.append("                                    SELECT");
        sb.append("                                        " + HINT_XFERUNIT_BILL);
        sb.append("                                        SOTI.A_BILL_ID");
        sb.append("                                        ,SOTI.A_SISNKAI_CD");
        sb.append("                                      FROM");
        sb.append("                                        E_XFERUNIT SOTI");
        sb.append("                                        ,E_KIKIBILL BILL");
        sb.append("                                      WHERE");
        sb.append("                                        SOTI.A_GENYOU_FLG = 1");
        sb.append("                                        AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                        AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                        AND BILL.A_SC_CD = ?");  // サービスセンタCD
        sb.append("                                    UNION");
        // 簡易ＲＥ地気Enからサービスセンタ内の全ての現用装置を取得する
        sb.append("                                    SELECT");
        sb.append("                                        " + HINT_KANNIRE_BILL);
        sb.append("                                        SOTI.A_BILL_ID");
        sb.append("                                        ,SOTI.A_SISNKAI_CD");
        sb.append("                                      FROM");
        sb.append("                                        E_KANNIRE SOTI");
        sb.append("                                        ,E_KIKIBILL BILL");
        sb.append("                                      WHERE");
        sb.append("                                        SOTI.A_GENYOU_FLG = 1");
        sb.append("                                        AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                        AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                        AND BILL.A_SC_CD = ?");  // サービスセンタCD
        sb.append("                                  ) ASOTI");
        sb.append("                                  ,E_TS_KAKU_SET_SISN SETSISN");
        sb.append("                                WHERE");
        sb.append("                                  BILL.A_BILL_ID = ASOTI.A_BILL_ID");
        sb.append("                                  AND (");
        sb.append("                                    SETSISN.A_SISNKAI_CD = ASOTI.A_SISNKAI_CD");
        sb.append("                                    OR SETSISN.A_SISNKAI_CD = 0");
        sb.append("                                  )");
        sb.append("                                  AND SETSISN.A_TERM_ID = TEMP.A_TERM_ID");
        sb.append("                                  AND SETSISN.A_USERKBN_CD = TEMP.A_USERKBN_CD");
        sb.append("                                  AND EXISTS (");
        // 資産管理会社識別が装置の場合
        sb.append("                                      SELECT");
        sb.append("                                          " + HINT_BILLSISN);
        sb.append("                                          A_SISNKAI_CD");
        sb.append("                                        FROM");
        sb.append("                                          E_TS_KAKU_SISN BILLSISN");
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
        sb.append("                      ,E_TS_KAKU_AREA TSAREA");
        sb.append("                    WHERE");
        sb.append("                      TSAREA.A_TERM_ID = BILL.A_TERM_ID");
        sb.append("                      AND TSAREA.A_USERKBN_CD = BILL.A_USERKBN_CD");
        sb.append("                      AND TSAREA.A_SITEN_CD = BILL.A_SITEN_CD");
        sb.append("                      AND (");
        sb.append("                        (");
        sb.append("                          TSAREA.A_EIGYO_CD = BILL.A_EIGYO_CD");
        sb.append("                          AND TSAREA.A_SC_CD = BILL.A_SC_CD");
        sb.append("                          AND TSAREA.A_SETTEI_CD = 3");
        sb.append("                        )");
        sb.append("                        OR (");
        sb.append("                          TSAREA.A_EIGYO_CD = BILL.A_EIGYO_CD");
        sb.append("                          AND TSAREA.A_SC_CD = 0");
        sb.append("                          AND TSAREA.A_SETTEI_CD = 2");
        sb.append("                        )");
        sb.append("                        OR (");
        sb.append("                          TSAREA.A_EIGYO_CD = 0");
        sb.append("                          AND TSAREA.A_SC_CD = 0");
        sb.append("                          AND TSAREA.A_SETTEI_CD = 1");
        sb.append("                        )");
        sb.append("                      )");
        // 設定状態CDによる条件
        sb.append("                      AND BILL.A_GYOUKAKU_FLG IN (1, DECODE(BILL.A_SETTEI_CD, 8, 1, 0))");
        sb.append("                      AND EXISTS (");
        // 資産管理会社識別がビルの場合
        sb.append("                          SELECT");
        sb.append("                              " + HINT_BILLSISN);
        sb.append("                              A_SISNKAI_CD");
        sb.append("                            FROM");
        sb.append("                              E_TS_KAKU_SISN BILLSISN");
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
        sb.append("                " + HINT_BILL_KANBILL);
        sb.append("                KANBILL.A_SITEN_CD");
        sb.append("                ,KANBILL.A_EIGYO_CD");
        sb.append("                ,KANBILL.A_SC_CD");
        sb.append("                ,KANBILL.A_BILL_ID");
        sb.append("                ,BILL.A_TERM_ID");
        sb.append("                ,BILL.A_USERKBN_CD");
        sb.append("              FROM");
        sb.append("                (");
        sb.append("                  SELECT");
        sb.append("                      " + HINT_BILL_TEMP);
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
        sb.append("                            " + HINT_BILL);
        sb.append("                            BILL.A_SITEN_CD");
        sb.append("                            ,BILL.A_EIGYO_CD");
        sb.append("                            ,BILL.A_SC_CD");
        sb.append("                            ,BILL.A_BILL_ID");
        sb.append("                            ,BILL.A_SISNKAI_CD");
        sb.append("                          FROM");
        sb.append("                            E_KIKIBILL BILL");
        sb.append("                          WHERE");
        sb.append("                            BILL.A_GENYOU_FLG = 1");
        sb.append("                            AND BILL.A_SC_CD = ?");  // サービスセンタCD
        sb.append("                      ) BILL");
        // III-V1-5-1 変更行
        //sb.append("                       ," + DataCreateConstants.WK_SCHEMA_NM
                                         //+ ".TEMP_E_TS_KAAREA_TERM_LIST TEMP");
        sb.append("                       ," + wkSchemaNm
                + ".TEMP_E_TS_KAAREA_TERM_LIST TEMP");
        sb.append("                    WHERE");
        sb.append("                      EXISTS (");
        sb.append("                        SELECT");
        sb.append("                            " + HINT_ASOTI_SETSISN);
        sb.append("                            'X'");
        sb.append("                          FROM");
        sb.append("                            (");
        // 監視装置Enからサービスセンタ内の全ての現用装置を取得する
        sb.append("                              SELECT");
        sb.append("                                  " + HINT_SOTI_BILL);
        sb.append("                                  SOTI.A_BILL_ID");
        sb.append("                                  ,SOTI.A_SISNKAI_CD");
        sb.append("                                FROM");
        sb.append("                                  E_SOTI SOTI");
        sb.append("                                  ,E_KIKIBILL BILL");
        sb.append("                                WHERE");
        sb.append("                                  SOTI.A_GENYOU_FLG = 1");
        sb.append("                                  AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                  AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                  AND BILL.A_SC_CD = ?");  // サービスセンタCD
        sb.append("                              UNION");
        // 情報転送装置Enからサービスセンタ内の全ての現用装置を取得する
        sb.append("                              SELECT");
        sb.append("                                  " + HINT_XFER_BILL);
        sb.append("                                  SOTI.A_BILL_ID");
        sb.append("                                  ,SOTI.A_SISNKAI_CD");
        sb.append("                                FROM");
        sb.append("                                  E_XFER SOTI");
        sb.append("                                  ,E_KIKIBILL BILL");
        sb.append("                                WHERE");
        sb.append("                                  SOTI.A_GENYOU_FLG = 1");
        sb.append("                                  AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                  AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                  AND BILL.A_SC_CD = ?");  // サービスセンタCD
        sb.append("                              UNION");
        // センタ接続装置Enからサービスセンタ内の全ての現用装置を取得する
        sb.append("                              SELECT");
        sb.append("                                  " + HINT_CENTER_DIV_BILL);
        sb.append("                                  SOTI.A_BILL_ID");
        sb.append("                                  ,SOTI.A_SISNKAI_CD");
        sb.append("                                FROM");
        sb.append("                                  E_CENTER_DIV SOTI");
        sb.append("                                  ,E_KIKIBILL BILL");
        sb.append("                                WHERE");
        sb.append("                                  SOTI.A_GENYOU_FLG = 1");
        sb.append("                                  AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                  AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                  AND BILL.A_SC_CD = ?");  // サービスセンタCD
        sb.append("                              UNION");
        // 情報転送装置ユニットEnからサービスセンタ内の全ての現用装置を取得する
        sb.append("                              SELECT");
        sb.append("                                  " + HINT_XFERUNIT_BILL);
        sb.append("                                  SOTI.A_BILL_ID");
        sb.append("                                  ,SOTI.A_SISNKAI_CD");
        sb.append("                                FROM");
        sb.append("                                  E_XFERUNIT SOTI");
        sb.append("                                  ,E_KIKIBILL BILL");
        sb.append("                                WHERE");
        sb.append("                                  SOTI.A_GENYOU_FLG = 1");
        sb.append("                                  AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                  AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                  AND BILL.A_SC_CD = ?");  // サービスセンタCD
        sb.append("                              UNION");
        // 簡易ＲＥ地気Enからサービスセンタ内の全ての現用装置を取得する
        sb.append("                              SELECT");
        sb.append("                                  " + HINT_KANNIRE_BILL);
        sb.append("                                  SOTI.A_BILL_ID");
        sb.append("                                  ,SOTI.A_SISNKAI_CD");
        sb.append("                                FROM");
        sb.append("                                  E_KANNIRE SOTI");
        sb.append("                                  ,E_KIKIBILL BILL");
        sb.append("                                WHERE");
        sb.append("                                  SOTI.A_GENYOU_FLG = 1");
        sb.append("                                  AND SOTI.A_BILL_ID = BILL.A_BILL_ID");
        sb.append("                                  AND BILL.A_GENYOU_FLG = 1");
        sb.append("                                  AND BILL.A_SC_CD = ?");  // サービスセンタCD
        sb.append("                            ) ASOTI");
        sb.append("                            ,E_TS_KAKU_SET_SISN SETSISN");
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
        sb.append("                ,E_TS_KAKU_BILL KANBILL");
        sb.append("              WHERE");
        sb.append("                BILL.A_SITEN_CD = KANBILL.A_SITEN_CD");
        sb.append("                AND BILL.A_EIGYO_CD = KANBILL.A_EIGYO_CD");
        sb.append("                AND BILL.A_SC_CD = KANBILL.A_SC_CD");
        sb.append("                AND BILL.A_BILL_ID = KANBILL.A_BILL_ID");
        sb.append("                AND KANBILL.A_TERM_ID = BILL.A_TERM_ID");
        sb.append("                AND KANBILL.A_USERKBN_CD = BILL.A_USERKBN_CD");
        sb.append("          ) ALLBILL");
        sb.append("        WHERE");
        sb.append("          EXISTS (");
        sb.append("            SELECT");
        sb.append("                " + HINT_KOAREA);
        sb.append("                'X'");
        sb.append("              FROM");
        sb.append("                E_TS_KOAREA KOAREA");
        sb.append("              WHERE");
        sb.append("                KOAREA.A_TERM_ID = ALLBILL.A_TERM_ID");
        sb.append("                AND KOAREA.A_USERKBN_CD = ALLBILL.A_USERKBN_CD");
        sb.append("                AND KOAREA.A_BILL_ID = ALLBILL.A_BILL_ID");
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
        // 対象個別確認区域への登録情報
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
        //    //▼資産管理会社識別が設備資産の場合（パターン３）
        //    // 対象設定用確認資産管理会社へのパラメータ
        //    ps.setString(index++, param.getTermId());          //端末管理ID
        //    ps.setInt(index++, param.getUserKbnCd());          //ユーザ区分CD
        //}

        // 対象設定用確認設備資産管理会社へのパラメータ
        //ps.setString(index++, param.getTermId());              //端末管理ID
        //ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD

        //if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
        //    // ▼資産管理会社識別がビル資産の場合（パターン２）
        //    // 対象設定用確認資産管理会社へのパラメータ
        //    ps.setString(index++, param.getTermId());          //端末管理ID
        //    ps.setInt(index++, param.getUserKbnCd());          //ユーザ区分CD
        //}

        // 対象設定用確認区域設定へのパラメータ
        //ps.setString(index++, param.getTermId());              //端末管理ID
        //ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD

        //ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        //ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        //ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        //ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        //ps.setInt(index++, param.getScCd());                   //サービスセンタCD
        //ps.setInt(index++, param.getScCd());                   //サービスセンタCD

        // 対象設定用確認設備資産管理会社へのパラメータ(ビル個別)
        //ps.setString(index++, param.getTermId());              //端末管理ID
        //ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD

        // 対象設定用確認ビル設定へのパラメータ(ビル個別)
        //ps.setString(index++, param.getTermId());              //端末管理ID
        //ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD

        // 個別ユーザへのパラメータ
        //ps.setString(index++, param.getTermId());              //端末管理ID
        //ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD

        ps.setString(index++, param.getRecUpdateId());  // レコード更新者
        ps.setInt(index++, param.getScCd());            // サービスセンタCD
        ps.setInt(index++, param.getScCd());            // サービスセンタCD
        ps.setInt(index++, param.getScCd());            // サービスセンタCD
        ps.setInt(index++, param.getScCd());            // サービスセンタCD
        ps.setInt(index++, param.getScCd());            // サービスセンタCD
        ps.setInt(index++, param.getScCd());            // サービスセンタCD
        ps.setInt(index++, param.getScCd());            // サービスセンタCD
        ps.setInt(index++, param.getScCd());            // サービスセンタCD
        ps.setInt(index++, param.getScCd());            // サービスセンタCD
        ps.setInt(index++, param.getScCd());            // サービスセンタCD
        ps.setInt(index++, param.getScCd());            // サービスセンタCD
        ps.setInt(index++, param.getScCd());            // サービスセンタCD
        // II-V1-5(mantis530,1099) 変更終了

        return ps;
    }
}
/*
 * $Log$
 */