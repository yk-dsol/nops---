package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdAllValConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
//CWK2-0312PT2 修正開始
//import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheInsertDAO;
//CWK2-0312PT2 修正終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 通常運用時のお客様用個別区域を登録する処理を行います。</p>
 * <p>[詳 細] 東西センタより情報を取得して登録処理を行います。<br>
 *            参照テーブル用のＤＢリンク名称が未設定の場合は、自サイトのみ参照します。
 * </p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/04/27 CWK2-0181SI3 対応。
 *            2006/06/06 CWK2-0177SI4 対応。
 *            2006/7/13 CWK2-0312PT2 対応。
 *            2006/09/01 CWK2-0017PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 上田 直樹
 * @author 2006/04/27 瀧宮 善正 CWK2-0181SI3 性能改善
 * @author 2006/06/06 上間 祐芳 CWK2-0177SI4 性能改善
 * @author 2006/7/13 戸谷 孝太郎 CWK2-0312PT2 バグ修正
 * @author 2006/09/01 上間 祐芳 CWK2-0017PT3 性能改善
 * @see AbstractDisableStatementCacheInsertDAO
 */
//CWK2-0312PT2 修正開始
//public final class InsertSetupMonitorAreaCustTermOkkoNmlDAO extends AbstractInsertDAO {
public final class InsertSetupMonitorAreaCustTermOkkoNmlDAO extends AbstractDisableStatementCacheInsertDAO {
//CWK2-0312PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertSetupMonitorAreaCustTermOkkoNmlDAO.java,v 1.3 2017/06/26 09:34:34 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "INSERT_SETUP_MONITOR_AREA_CUST_TERM_OKKO_NML_DAO";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(InsertSetupMonitorAreaCustTermOkkoNmlDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "InsertSetupMonitorAreaCustTermOkkoNmlDAO");

    // CWK2-0177SI4 追加開始
//    /**
//     * 参照テーブル数（監視装置、情報転送装置、センタ接続装置、情報転送装置ユニット装置、簡易ＲＥ装置）を表す
//     */
//    private static final int SOTI_TABLE_NUM = 5;
    // CWK2-0177SI4 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
    public InsertSetupMonitorAreaCustTermOkkoNmlDAO(String newFunctionName, String newUserId) {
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

        CustTerminalBO param = (CustTerminalBO)bo;
        StringBuffer sb = new StringBuffer();

        sb.append("INSERT ");
        sb.append(HINT);
        sb.append("INTO ");
        sb.append("E_OK_KOAREA" + param.getDbLinkNmInsert() + " ");  // お客様用個別区域

        sb.append("SELECT ");
        sb.append(" (A_OK_KOAREA_ID_SEQ.NEXTVAL" + param.getDbLinkNmInsert() + ") ");
        sb.append(" ,ALLBILL.A_SITEN_CD ");
        sb.append(" ,ALLBILL.A_EIGYO_CD ");
        sb.append(" ,ALLBILL.A_SC_CD ");
        sb.append(" ,ALLBILL.A_BILL_ID ");
        sb.append(" ,? ");        //端末管理ID
        sb.append(" ,SYSDATE ");  //レコード更新日時
        sb.append(" ,? ");        //レコード更新者
        sb.append("FROM ");
        // ↓ ビル、エリア情報（自センタ、対向センタ含む）
        sb.append("( ");
        // ↓ お客様用監視設定 -----------------------------------------------
        sb.append("  SELECT ");
        // CWK2-0017PT3 修正開始
//        // CWK2-0177SI4 修正開始
////        // CWK2-0181SI3 追加開始
////        sb.append(DBUtil.createSelHint("INDEX(E_OK_BILL_SISN E_OK_BILL_SISN_N1) "
////                + "INDEX(AREA E_OK_KAN_AREA_N1)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
////        // CWK2-0181SI3 追加終了
//        sb.append(DBUtil.createSelHint("USE_CONCAT INDEX(AREA E_OK_KAN_AREA_N1)",
//                "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
//        // CWK2-0177SI4 修正終了
        if (param.getDbLinkNm() == null || param.getDbLinkNm().equals("")) {
            sb.append("    DISTINCT ");
        }
        sb.append(DBUtil.createSelHint("INDEX(AREA E_OK_KAN_AREA_N1)",
                "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
        // CWK2-0017PT3 修正終了
        sb.append("  BILL.A_SITEN_CD ");
        sb.append("  ,BILL.A_EIGYO_CD ");
        sb.append("  ,BILL.A_SC_CD ");
        sb.append("  ,BILL.A_BILL_ID ");
        sb.append("  FROM  ");
        sb.append("  ( ");
        sb.append("    SELECT ");
        // CWK2-0017PT3 修正開始
//        // CWK2-0177SI4 修正開始
////        // CWK2-0181SI3 追加開始
////        sb.append(DBUtil.createSelHint("INDEX(E_OK_BILL_SISN E_OK_BILL_SISN_N1)",
////                "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
////        // CWK2-0181SI3 追加終了
//        sb.append(DBUtil.createSelHint("USE_CONCAT INDEX(BILSISN E_OK_BILL_SISN_N1)",
//                "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
//        // CWK2-0177SI4 修正終了
        sb.append(DBUtil.createSelHint("INDEX(BILSISN E_OK_BILL_SISN_N1)",
                "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
        // CWK2-0017PT3 修正終了
        sb.append("    BILL.A_SITEN_CD ");
        sb.append("    ,BILL.A_EIGYO_CD ");
        sb.append("    ,BILL.A_SC_CD ");
        sb.append("    ,BILL.A_BILL_ID ");
        sb.append("    FROM ");
        sb.append("    ( ");

        // CWK2-0177SI4 修正開始
//        sb.append("      SELECT ");
//        // CWK2-0181SI3 追加開始
//        sb.append(DBUtil.createSelHint("INDEX(BILL E_KIKIBILL_N8)",
//                "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
//        // CWK2-0181SI3 追加終了
//        sb.append("      BILL.A_SITEN_CD ");
//        sb.append("      ,BILL.A_EIGYO_CD ");
//        sb.append("      ,BILL.A_SC_CD ");
//        sb.append("      ,BILL.A_BILL_ID ");
//        sb.append("      ,BILL.A_SISNKAI_CD ");
//        sb.append("      ,BILL.A_GYOUKAKU_FLG ");
//        sb.append("      FROM ");
//        sb.append("      E_KIKIBILL BILL ");
//        sb.append("      WHERE ");
//        sb.append("      BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//
//         ＤＢリンク名が存在した場合、対向サイトの情報を参照する。
//        if (param.getDbLinkNm() != null && param.getDbLinkNm() != "") {
//
//            sb.append("      UNION ALL ");
//            sb.append("      SELECT ");
//            sb.append("      BILL.A_SITEN_CD ");
//            sb.append("      ,BILL.A_EIGYO_CD ");
//            sb.append("      ,BILL.A_SC_CD ");
//            sb.append("      ,BILL.A_BILL_ID ");
//            sb.append("      ,BILL.A_SISNKAI_CD ");
//            sb.append("      ,BILL.A_GYOUKAKU_FLG ");
//            sb.append("      FROM ");
//            sb.append("      E_KIKIBILL" + param.getDbLinkNm() + " BILL ");
//            sb.append("      WHERE ");
//            sb.append("      BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//        }
        sb.append("      SELECT ");
        sb.append("      BILL.A_SITEN_CD ");
        sb.append("      ,BILL.A_EIGYO_CD ");
        sb.append("      ,BILL.A_SC_CD ");
        sb.append("      ,BILL.A_BILL_ID ");
        sb.append("      ,BILL.A_SISNKAI_CD ");
        sb.append("      ,BILL.A_GYOUKAKU_FLG ");
        sb.append("      FROM ");
        sb.append("      ( ");

        sb.append("        SELECT ");
        // CWK2-0017PT3 修正開始
//        sb.append(DBUtil.createSelHint("INDEX(BILL)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
        sb.append(DBUtil.createSelHint("INDEX(BILL E_KIKIBILL_N8)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
        // CWK2-0017PT3 修正終了
        sb.append("        BILL.A_SITEN_CD ");
        sb.append("        ,BILL.A_EIGYO_CD ");
        sb.append("        ,BILL.A_SC_CD ");
        sb.append("        ,BILL.A_BILL_ID ");
        sb.append("        ,BILL.A_SISNKAI_CD ");
        sb.append("        ,BILL.A_GYOUKAKU_FLG ");
        sb.append("        FROM ");
        sb.append("        E_KIKIBILL BILL ");
        sb.append("        WHERE ");
        sb.append("        BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("      )  BILL");
        // ↓ 設備資産管理会社判定
        sb.append("      WHERE EXISTS (SELECT  ");
        sb.append(DBUtil.createSelHint("INDEX(SETSISN E_OK_KAN_SET_SISN_N1)",
                "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
        sb.append("                    'X' ");
        sb.append("                    FROM ");
        sb.append("                    ( ");
        // 監視装置
        sb.append("                      SELECT ");
        // CWK2-0017PT3 修正開始
//        sb.append(DBUtil.createSelHint("INDEX(SOTI)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
        sb.append(DBUtil.createSelHint("INDEX(SOTI E_SOTI_N15)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
        // CWK2-0017PT3 修正終了
        sb.append("                      A_BILL_ID ");
        sb.append("                      ,A_SISNKAI_CD ");
        sb.append("                      FROM ");
        sb.append("                      E_SOTI SOTI ");
        sb.append("                      WHERE ");
        sb.append("                      SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("                      UNION ");
        // 情報転送装置
        sb.append("                      SELECT ");
        // CWK2-0017PT3 修正開始
//        sb.append(DBUtil.createSelHint("INDEX(SOTI)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
        sb.append(DBUtil.createSelHint("INDEX(SOTI E_XFER_N4)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
        // CWK2-0017PT3 修正終了
        sb.append("                      A_BILL_ID ");
        sb.append("                      ,A_SISNKAI_CD ");
        sb.append("                      FROM ");
        sb.append("                      E_XFER SOTI ");
        sb.append("                      WHERE ");
        sb.append("                      SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("                      UNION ");
        // センタ接続装置
        sb.append("                      SELECT ");
        // CWK2-0017PT3 修正開始
//        sb.append(DBUtil.createSelHint("INDEX(SOTI)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
        sb.append(DBUtil.createSelHint("INDEX(SOTI E_CENTER_DIV_N5)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
        // CWK2-0017PT3 修正終了
        sb.append("                      A_BILL_ID ");
        sb.append("                      ,A_SISNKAI_CD ");
        sb.append("                      FROM ");
        sb.append("                      E_CENTER_DIV SOTI ");
        sb.append("                      WHERE ");
        sb.append("                      SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("                      UNION ");
        // 情報転送装置ユニット
        sb.append("                      SELECT ");
        // CWK2-0017PT3 修正開始
//        sb.append(DBUtil.createSelHint("INDEX(SOTI)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
        sb.append(DBUtil.createSelHint("INDEX(SOTI E_XFERUNIT_N4)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
        // CWK2-0017PT3 修正終了
        sb.append("                      A_BILL_ID ");
        sb.append("                      ,A_SISNKAI_CD ");
        sb.append("                      FROM ");
        sb.append("                      E_XFERUNIT SOTI ");
        sb.append("                      WHERE ");
        sb.append("                      SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        // CWK2-0017PT3 削除開始
//        sb.append("                      UNION ");
//        // 簡易ＲＥ
//        sb.append("                      SELECT ");
//        sb.append(DBUtil.createSelHint("INDEX(SOTI)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
//        sb.append("                      A_BILL_ID ");
//        sb.append("                      ,A_SISNKAI_CD ");
//        sb.append("                      FROM ");
//        sb.append("                      E_KANNIRE SOTI ");
//        sb.append("                      WHERE ");
//        sb.append("                      SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        // CWK2-0017PT3 削除終了
        sb.append("                    ) ASOTI");
        sb.append("                      ,E_OK_KAN_SET_SISN SETSISN");
        // ↑ 設備資産管理会社判定
        sb.append("                    WHERE ");
        sb.append("                    BILL.A_BILL_ID = ASOTI.A_BILL_ID ");
        sb.append("                    AND (SETSISN.A_SISNKAI_CD = ASOTI.A_SISNKAI_CD ");
        sb.append("                         OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
        sb.append("                    AND SETSISN.A_TERM_ID = ? ");
        sb.append("                   ) ");

        // ＤＢリンク名が存在した場合、対向サイトの情報を参照する。
        // CWK2-0017PT3 修正開始
//        if (param.getDbLinkNm() != null && param.getDbLinkNm() != "") {
        if (param.getDbLinkNm() != null && !param.getDbLinkNm().equals("")) {
        // CWK2-0017PT3 修正終了
            sb.append("      UNION ");
            sb.append("      SELECT ");
            sb.append("      BILL.A_SITEN_CD ");
            sb.append("      ,BILL.A_EIGYO_CD ");
            sb.append("      ,BILL.A_SC_CD ");
            sb.append("      ,BILL.A_BILL_ID ");
            sb.append("      ,BILL.A_SISNKAI_CD ");
            sb.append("      ,BILL.A_GYOUKAKU_FLG ");
            sb.append("      FROM ");
            sb.append("      ( ");

            sb.append("        SELECT ");
            // CWK2-0017PT3 修正開始
//            sb.append(DBUtil.createSelHint("INDEX(BILL)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
            sb.append(DBUtil.createSelHint("INDEX(BILL E_KIKIBILL_N8)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
            // CWK2-0017PT3 修正終了
            sb.append("        BILL.A_SITEN_CD ");
            sb.append("        ,BILL.A_EIGYO_CD ");
            sb.append("        ,BILL.A_SC_CD ");
            sb.append("        ,BILL.A_BILL_ID ");
            sb.append("        ,BILL.A_SISNKAI_CD ");
            sb.append("        ,BILL.A_GYOUKAKU_FLG ");
            sb.append("        FROM ");
            sb.append("        E_KIKIBILL" + param.getDbLinkNm() + " BILL ");
            sb.append("        WHERE ");
            sb.append("        BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("      )  BILL");
            // ↓ 設備資産管理会社判定
            sb.append("      WHERE EXISTS (SELECT  ");
            // CWK2-0017PT3 修正開始
//            sb.append(DBUtil.createSelHint("INDEX(SETSISN E_OK_KAN_SET_SISN_N1)",
//                    "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
            sb.append(DBUtil.createSelHint("INDEX(E_OK_KAN_SET_SISN E_OK_KAN_SET_SISN_N1)",
                    "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
            // CWK2-0017PT3 修正終了
            sb.append("                    'X' ");
            sb.append("                    FROM ");
            sb.append("                    ( ");
            // 監視装置（対向サイト）
            sb.append("                      SELECT ");
            // CWK2-0017PT3 修正開始
//            sb.append(DBUtil.createSelHint("INDEX(SOTI)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
            sb.append(DBUtil.createSelHint("INDEX(SOTI E_SOTI_N15)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
            // CWK2-0017PT3 修正終了
            sb.append("                      A_BILL_ID ");
            sb.append("                      ,A_SISNKAI_CD ");
            sb.append("                      FROM ");
            sb.append("                      E_SOTI" + param.getDbLinkNm() + " SOTI ");
            sb.append("                      WHERE ");
            sb.append("                      SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("                      UNION ");
            // 情報転送装置（対向サイト）
            sb.append("                      SELECT ");
            // CWK2-0017PT3 修正開始
//            sb.append(DBUtil.createSelHint("INDEX(SOTI)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
            sb.append(DBUtil.createSelHint("INDEX(SOTI E_XFER_N4)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
            // CWK2-0017PT3 修正終了
            sb.append("                      A_BILL_ID ");
            sb.append("                      ,A_SISNKAI_CD ");
            sb.append("                      FROM ");
            sb.append("                      E_XFER" + param.getDbLinkNm() + " SOTI ");
            sb.append("                      WHERE ");
            sb.append("                      SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("                      UNION ");
            // センタ接続装置（対向サイト）
            sb.append("                      SELECT ");
            // CWK2-0017PT3 修正開始
//            sb.append(DBUtil.createSelHint("INDEX(SOTI)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
            sb.append(DBUtil.createSelHint("INDEX(SOTI E_CENTER_DIV_N5)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
            // CWK2-0017PT3 修正終了
            sb.append("                      A_BILL_ID ");
            sb.append("                      ,A_SISNKAI_CD ");
            sb.append("                      FROM ");
            sb.append("                      E_CENTER_DIV" + param.getDbLinkNm() + " SOTI ");
            sb.append("                      WHERE ");
            sb.append("                      SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("                      UNION ");
            // 情報転送装置ユニット（対向サイト）
            sb.append("                      SELECT ");
            // CWK2-0017PT3 修正開始
//            sb.append(DBUtil.createSelHint("INDEX(SOTI)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
            sb.append(DBUtil.createSelHint("INDEX(SOTI E_XFERUNIT_N4)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
            // CWK2-0017PT3 修正終了
            sb.append("                      A_BILL_ID ");
            sb.append("                      ,A_SISNKAI_CD ");
            sb.append("                      FROM ");
            sb.append("                      E_XFERUNIT" + param.getDbLinkNm() + " SOTI ");
            sb.append("                      WHERE ");
            sb.append("                      SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            // CWK2-0017PT3 削除開始
//            sb.append("                      UNION ");
//            // 簡易ＲＥ（対向サイト）
//            sb.append("                      SELECT ");
//            sb.append(DBUtil.createSelHint("INDEX(SOTI)", "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
//            sb.append("                      A_BILL_ID ");
//            sb.append("                      ,A_SISNKAI_CD ");
//            sb.append("                      FROM ");
//            sb.append("                      E_KANNIRE" + param.getDbLinkNm() + " SOTI ");
//            sb.append("                      WHERE ");
//            sb.append("                      SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            // CWK2-0017PT3 削除終了
            sb.append("                    ) ASOTI");
            // CWK2-0017PT3 修正開始
//            sb.append("                      ,E_OK_KAN_SET_SISN" + param.getDbLinkNm() + " SETSISN");
//            // ↑ 設備資産管理会社判定
//            sb.append("                    WHERE ");
//            sb.append("                    BILL.A_BILL_ID = ASOTI.A_BILL_ID ");
//            sb.append("                    AND (SETSISN.A_SISNKAI_CD = ASOTI.A_SISNKAI_CD ");
//            sb.append("                         OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//            sb.append("                    AND SETSISN.A_TERM_ID = ? ");
//            sb.append("                   ) ");
            sb.append("                      ,E_OK_KAN_SET_SISN" + param.getDbLinkNm());
            // ↑ 設備資産管理会社判定
            sb.append("                    WHERE ");
            sb.append("                    BILL.A_BILL_ID = ASOTI.A_BILL_ID ");
            sb.append("                    AND (E_OK_KAN_SET_SISN.A_SISNKAI_CD = ASOTI.A_SISNKAI_CD ");
            sb.append("                         OR E_OK_KAN_SET_SISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
            sb.append("                    AND E_OK_KAN_SET_SISN.A_TERM_ID = ? ");
            sb.append("                   ) ");
            // CWK2-0017PT3 修正終了
        }
        // CWK2-0177SI4 修正終了

        sb.append("    ) BILL ");
        sb.append("    ,E_OK_BILL_SISN BILSISN ");
        sb.append("    WHERE ");
        // CWK2-0017PT3 修正開始
//        sb.append("    ( ");
//        sb.append("      BILSISN.A_TERM_ID =  ? ");
//        sb.append("      AND BILSISN.A_SETTEI_CD = " + SetteiCdConstants.ALL + " ");
//        sb.append("      AND BILSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
//        sb.append("    ) OR ( ");
//        sb.append("      BILSISN.A_TERM_ID =  ? ");
//        sb.append("      AND BILSISN.A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + " ");
//        sb.append("      AND BILSISN.A_SISNKAI_CD = BILL.A_SISNKAI_CD ");
//        sb.append("    ) OR ( ");
//        sb.append("      BILSISN.A_TERM_ID =  ? ");
//        sb.append("      AND BILSISN.A_SETTEI_CD = " + SetteiCdConstants.EXBIZ_EQUIP_ON + " ");
//        sb.append("      AND BILSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
//        sb.append("      AND BILL.A_GYOUKAKU_FLG = " + GyoukakuFlgConstants.FLAG_ON + " ");
//        sb.append("    ) ");
//        sb.append("  ) BILL ");
//        sb.append("  , E_OK_KAN_AREA AREA ");
//        sb.append("  WHERE ");
//        sb.append("  ( ");
//        sb.append("    AREA.A_TERM_ID = ? ");
//        sb.append("    AND AREA.A_SITEN_CD = BILL.A_SITEN_CD ");
//        sb.append("    AND AREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
//        sb.append("    AND AREA.A_SC_CD = BILL.A_SC_CD ");
//        sb.append("    AND AREA.A_BILL_ID = BILL.A_BILL_ID ");
//        sb.append("    AND AREA.A_SETTEI_CD = " + SetteiCdConstants.BUILDING + " ");
//        sb.append("  ) OR ( ");
//        sb.append("    AREA.A_TERM_ID = ? ");
//        sb.append("    AND AREA.A_SITEN_CD = BILL.A_SITEN_CD ");
//        sb.append("    AND AREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
//        sb.append("    AND AREA.A_SC_CD = BILL.A_SC_CD ");
//        sb.append("    AND AREA.A_BILL_ID = '" + SetteiCdAllValConstants.ALL_VAL + "' ");
//        sb.append("    AND AREA.A_SETTEI_CD = " + SetteiCdConstants.SC + " ");
//        sb.append("  ) OR ( ");
//        sb.append("    AREA.A_TERM_ID = ? ");
//        sb.append("    AND AREA.A_SITEN_CD = BILL.A_SITEN_CD ");
//        sb.append("    AND AREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
//        sb.append("    AND AREA.A_SC_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
//        sb.append("    AND AREA.A_BILL_ID = '" + SetteiCdAllValConstants.ALL_VAL + "' ");
//        sb.append("    AND AREA.A_SETTEI_CD = " + SetteiCdConstants.REGION + " ");
//        sb.append("  ) OR ( ");
//        sb.append("    AREA.A_TERM_ID = ? ");
//        sb.append("    AND AREA.A_SITEN_CD = BILL.A_SITEN_CD ");
//        sb.append("    AND AREA.A_EIGYO_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
//        sb.append("    AND AREA.A_SC_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
//        sb.append("    AND AREA.A_BILL_ID = '" + SetteiCdAllValConstants.ALL_VAL + "' ");
//        sb.append("    AND AREA.A_SETTEI_CD = " + SetteiCdConstants.BLOC + " ");
//        sb.append("  )  ");
        sb.append("    BILSISN.A_TERM_ID =  ? ");
        sb.append("    AND (");
        sb.append("      ( ");
        sb.append("        BILSISN.A_SETTEI_CD = " + SetteiCdConstants.ALL + " ");
        sb.append("        AND BILSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
        sb.append("      ) OR ( ");
        sb.append("        BILSISN.A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + " ");
        sb.append("        AND BILSISN.A_SISNKAI_CD = BILL.A_SISNKAI_CD ");
        sb.append("      ) OR ( ");
        sb.append("        BILSISN.A_SETTEI_CD = " + SetteiCdConstants.EXBIZ_EQUIP_ON + " ");
        sb.append("        AND BILSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
        sb.append("        AND BILL.A_GYOUKAKU_FLG = " + GyoukakuFlgConstants.FLAG_ON + " ");
        sb.append("      ) ");
        sb.append("    ) ");
        sb.append("  ) BILL ");
        sb.append("  , E_OK_KAN_AREA AREA ");
        sb.append("  WHERE ");
        sb.append("  AREA.A_TERM_ID = ? ");
        sb.append("  AND AREA.A_SITEN_CD = BILL.A_SITEN_CD ");
        sb.append("  AND (");
        sb.append("    ( ");
        sb.append("      AREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
        sb.append("      AND AREA.A_SC_CD = BILL.A_SC_CD ");
        sb.append("      AND AREA.A_BILL_ID = BILL.A_BILL_ID ");
        sb.append("      AND AREA.A_SETTEI_CD = " + SetteiCdConstants.BUILDING + " ");
        sb.append("    ) OR ( ");
        sb.append("      AREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
        sb.append("      AND AREA.A_SC_CD = BILL.A_SC_CD ");
        sb.append("      AND AREA.A_BILL_ID = '" + SetteiCdAllValConstants.ALL_VAL + "' ");
        sb.append("      AND AREA.A_SETTEI_CD = " + SetteiCdConstants.SC + " ");
        sb.append("    ) OR ( ");
        sb.append("      AREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
        sb.append("      AND AREA.A_SC_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
        sb.append("      AND AREA.A_BILL_ID = '" + SetteiCdAllValConstants.ALL_VAL + "' ");
        sb.append("      AND AREA.A_SETTEI_CD = " + SetteiCdConstants.REGION + " ");
        sb.append("    ) OR ( ");
        sb.append("      AREA.A_EIGYO_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
        sb.append("      AND AREA.A_SC_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
        sb.append("      AND AREA.A_BILL_ID = '" + SetteiCdAllValConstants.ALL_VAL + "' ");
        sb.append("      AND AREA.A_SETTEI_CD = " + SetteiCdConstants.BLOC + " ");
        sb.append("    )  ");
        sb.append("  )  ");
        // CWK2-0017PT3 修正終了
        // ↑ お客様用監視設定 -----------------------------------------------
        sb.append(")ALLBILL ");
        // ↑ ビル、エリア情報（自センタ、対向センタ含む）

        // CWK2-0177SI4 削除開始
//        // ↓ 設備資産管理会社判定
//        sb.append("WHERE ");
//        // 監視装置
//        sb.append("EXISTS ( ");
//        sb.append("  SELECT ");
//        // CWK2-0181SI3 追加開始
//        sb.append(DBUtil.createInsHint("INDEX(SOTI E_SOTI_N2) INDEX(SETSISN E_OK_KAN_SET_SISN_N1)",
//                "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
//        // CWK2-0181SI3 追加終了
//        sb.append("  A_BILL_ID ");
//        sb.append("  FROM ");
//        sb.append("  E_OK_KAN_SET_SISN SETSISN ");
//        sb.append("  ,E_SOTI SOTI ");
//        sb.append("  WHERE ");
//        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//        sb.append("  AND SETSISN.A_TERM_ID = ? ");
//        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//        // 情報転送装置
//        sb.append(") OR EXISTS ( ");
//        sb.append("  SELECT ");
//        // CWK2-0181SI3 追加開始
//        sb.append(DBUtil.createInsHint("INDEX(SOTI E_XFER_N3) INDEX(SETSISN E_OK_KAN_SET_SISN_N1)",
//                "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
//        // CWK2-0181SI3 追加終了
//        sb.append("   A_BILL_ID ");
//        sb.append("  FROM ");
//        sb.append("  E_OK_KAN_SET_SISN SETSISN ");
//        sb.append("  ,E_XFER SOTI ");
//        sb.append("  WHERE ");
//        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//        sb.append("  AND SETSISN.A_TERM_ID = ? ");
//        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//        // センタ接続装置
//        sb.append(") OR EXISTS ( ");
//        sb.append("  SELECT ");
//        // CWK2-0181SI3 追加開始
//        sb.append(DBUtil.createInsHint("INDEX(SOTI E_CENTER_DIV_N2) INDEX(SETSISN E_OK_KAN_SET_SISN_N1)",
//                "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
//        // CWK2-0181SI3 追加終了
//        sb.append("   A_BILL_ID ");
//        sb.append("  FROM ");
//        sb.append("  E_OK_KAN_SET_SISN SETSISN ");
//        sb.append("  ,E_CENTER_DIV SOTI ");
//        sb.append("  WHERE ");
//        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//        sb.append("  AND SETSISN.A_TERM_ID = ? ");
//        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//        // 情報転送装置ユニット
//        sb.append(") OR EXISTS ( ");
//        sb.append("  SELECT ");
//        // CWK2-0181SI3 追加開始
//        sb.append(DBUtil.createInsHint("INDEX(SOTI E_XFERUNIT_N2) INDEX(SETSISN E_OK_KAN_SET_SISN_N1)",
//                "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
//        // CWK2-0181SI3 追加終了
//        sb.append("   A_BILL_ID ");
//        sb.append("  FROM ");
//        sb.append("  E_OK_KAN_SET_SISN SETSISN ");
//        sb.append("  ,E_XFERUNIT SOTI ");
//        sb.append("  WHERE ");
//        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//        sb.append("  AND SETSISN.A_TERM_ID = ? ");
//        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//        // 簡易ＲＥ
//        sb.append(") OR EXISTS ( ");
//        sb.append("  SELECT ");
//        // CWK2-0181SI3 追加開始
//        sb.append(DBUtil.createInsHint("INDEX(SOTI E_KANNIRE_N2) INDEX(SETSISN E_OK_KAN_SET_SISN_N1)",
//                "InsertSetupMonitorAreaCustTermOkkoNmlDAO"));
//        // CWK2-0181SI3 追加終了
//        sb.append("   A_BILL_ID ");
//        sb.append("  FROM ");
//        sb.append("  E_OK_KAN_SET_SISN SETSISN ");
//        sb.append("  ,E_KANNIRE SOTI ");
//        sb.append("  WHERE ");
//        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//        sb.append("  AND SETSISN.A_TERM_ID = ? ");
//        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//
//        // ＤＢリンク名が存在した場合、対向サイトの情報を参照する。
//        if (param.getDbLinkNm() != null && param.getDbLinkNm() != "") {
//
//            // 監視装置（対向サイト）
//            sb.append(") OR EXISTS ( ");
//            sb.append("  SELECT ");
//            sb.append("   A_BILL_ID ");
//            sb.append("  FROM ");
//            sb.append("  E_OK_KAN_SET_SISN SETSISN ");
//            sb.append("  ,E_SOTI" + param.getDbLinkNm() + " SOTI ");
//            sb.append("  WHERE ");
//            sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//            sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//            sb.append("  AND SETSISN.A_TERM_ID = ? ");
//            sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//            sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            // 情報転送装置（対向サイト）
//            sb.append(") OR EXISTS ( ");
//            sb.append("  SELECT ");
//            sb.append("   A_BILL_ID ");
//            sb.append("  FROM ");
//            sb.append("  E_OK_KAN_SET_SISN SETSISN ");
//            sb.append("  ,E_XFER" + param.getDbLinkNm() + " SOTI ");
//            sb.append("  WHERE ");
//            sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//            sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//            sb.append("  AND SETSISN.A_TERM_ID = ? ");
//            sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//            sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            // センタ接続装置（対向サイト）
//            sb.append(") OR EXISTS ( ");
//            sb.append("  SELECT ");
//            sb.append("   A_BILL_ID ");
//            sb.append("  FROM ");
//            sb.append("  E_OK_KAN_SET_SISN SETSISN ");
//            sb.append("  ,E_CENTER_DIV" + param.getDbLinkNm() + " SOTI ");
//            sb.append("  WHERE ");
//            sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//            sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//            sb.append("  AND SETSISN.A_TERM_ID = ? ");
//            sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//            sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            // 情報転送装置ユニット（対向サイト）
//            sb.append(") OR EXISTS ( ");
//            sb.append("  SELECT ");
//            sb.append("   A_BILL_ID ");
//            sb.append("  FROM ");
//            sb.append("  E_OK_KAN_SET_SISN SETSISN ");
//            sb.append("  ,E_XFERUNIT" + param.getDbLinkNm() + " SOTI ");
//            sb.append("  WHERE ");
//            sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//            sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//            sb.append("  AND SETSISN.A_TERM_ID = ? ");
//            sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//            sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            // 簡易ＲＥ（対向サイト）
//            sb.append(") OR EXISTS ( ");
//            sb.append("  SELECT ");
//            sb.append("   A_BILL_ID ");
//            sb.append("  FROM ");
//            sb.append("  E_OK_KAN_SET_SISN SETSISN ");
//            sb.append("  ,E_KANNIRE" + param.getDbLinkNm() + " SOTI ");
//            sb.append("  WHERE ");
//            sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//            sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
//            sb.append("  AND SETSISN.A_TERM_ID = ? ");
//            sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//            sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//        }
//
//        sb.append(") ");
//        // ↑ 設備資産管理会社判定
        // CWK2-0177SI4 削除終了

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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo)
    throws SQLException {

        CustTerminalBO param = (CustTerminalBO)ibo;
        int index = 1;

        // お客様個別区域への登録情報
        ps.setString(index++, param.getTermId());
        ps.setString(index++, param.getRecUpdateId());

        // CWK2-0177SI4 追加開始
        // 自センタ
        ps.setString(index++, param.getTermId());

        // ＤＢリンク名が存在した場合、対向サイトの情報を参照する。
        // CWK2-0017PT3 修正開始
//        if (param.getDbLinkNm() != null && param.getDbLinkNm() != "") {
        if (param.getDbLinkNm() != null && !param.getDbLinkNm().equals("")) {
        // CWK2-0017PT3 修正終了
            // 対向センタ
            ps.setString(index++, param.getTermId());
        }
        // CWK2-0177SI4 追加終了

        // お客様用ビル資産管理会社
        ps.setString(index++, param.getTermId());
        // CWK2-0017PT3 修正開始
//        ps.setString(index++, param.getTermId());
//        ps.setString(index++, param.getTermId());
        // CWK2-0017PT3 修正終了
        // お客様用監視区域設定
        ps.setString(index++, param.getTermId());
        // CWK2-0017PT3 修正開始
//        ps.setString(index++, param.getTermId());
//        ps.setString(index++, param.getTermId());
//        ps.setString(index++, param.getTermId());
        // CWK2-0017PT3 修正終了
        // CWK2-0177SI4 削除開始
//        // 自センタ
//        for (int i = 0; i < SOTI_TABLE_NUM; i++) {
//            ps.setString(index++, param.getTermId());
//        }
//
//        // ＤＢリンク名が存在した場合、対向サイトの情報を参照する。
//        if (param.getDbLinkNm() != null && param.getDbLinkNm() != "") {
//            // 対向センタ
//            for (int i = 0; i < SOTI_TABLE_NUM; i++) {
//                ps.setString(index++, param.getTermId());
//            }
//        }
        // CWK2-0177SI4 削除終了
        return ps;
    }

}

/*
 * $Log: InsertSetupMonitorAreaCustTermOkkoNmlDAO.java,v $
 * Revision 1.3  2017/06/26 09:34:34  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */
