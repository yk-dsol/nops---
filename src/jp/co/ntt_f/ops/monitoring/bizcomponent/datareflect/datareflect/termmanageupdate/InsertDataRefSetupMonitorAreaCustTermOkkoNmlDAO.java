package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.CustTerminalBO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdAllValConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
// III-V1-5-1 変更行
//import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractWKInsertDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
// III-V1-5-1 削除行
//// II-V1-5(mantis530,1099) 追加行
//import jp.co.ntt_f.ops.common.constants.DataCreateConstants;

/**
 * <p>[概 要] データ反映にて、通常運用時のお客様用個別区域を登録する処理を行います。</p>
 * <p>[詳 細] 自センタより情報を取得して登録処理を行います。</p>
 * <p>[備 考] 文キャッシュを有効とします。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2009/10/05 故障管理ID:0000634 新規</p>
 * <p>[履 歴] 2012/03/21 II-V1-5(mantis530,1099) 変更<br>
 *            2017/06/14 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2009,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 2009/10/05 山田 直樹 初版
 * @author 2012/03/21 京谷 和浩 II-V1-5(mantis530,1099) 変更
 * @author 2017/06/14 陳 ろ III-V1-5-1 変更
 * @see AbstractWKInsertDAO
 */
// III-V1-5-1 変更行
//public final class InsertDataRefSetupMonitorAreaCustTermOkkoNmlDAO extends AbstractInsertDAO {
public final class InsertDataRefSetupMonitorAreaCustTermOkkoNmlDAO extends AbstractWKInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertDataRefSetupMonitorAreaCustTermOkkoNmlDAO.java,v 1.4 2017/06/23 06:07:06 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "INSERT_DATAREF_SETUP_MONITOR_AREA_CUST_TERM_OKKO_NML_DAO";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "InsertDataRefSetupMonitorAreaCustTermOkkoNmlDAO";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(InsertDataRefSetupMonitorAreaCustTermOkkoNmlDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "InsertDataRefSetupMonitorAreaCustTermOkkoNmlDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT_AREA =
        // II-V1-5(mantis530,1099) 変更開始
        //DBUtil.createInsHint("INDEX(AREA E_OK_KAN_AREA_N1)", CLASS_NAME);
        DBUtil.createInsHint("LEADING(BILSISN) USE_NL(BILL)"
                             + " INDEX(BILSISN E_OK_BILL_SISN_N1)", CLASS_NAME);
        // II-V1-5(mantis530,1099) 変更終了

    /**
     * ヒント句です。
     */
    private static final String HINT_BILSISN =
        // II-V1-5(mantis530,1099) 変更開始
        //DBUtil.createInsHint("INDEX(BILSISN E_OK_BILL_SISN_N1)", CLASS_NAME);
        DBUtil.createInsHint("LEADING(BILSISN) USE_NL(BILL)"
                             + " INDEX(BILSISN E_OK_BILL_SISN_N1)", CLASS_NAME);
        // II-V1-5(mantis530,1099) 変更終了

    // II-V1-5(mantis530,1099) 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT_BILL_TEMP =
        DBUtil.createInsHint("LEADING(TEMP) USE_NL(BILL)"
                             + " INDEX(TEMP TEMP_E_OK_KOAREA_TERM_LIST_P)", CLASS_NAME);
    // II-V1-5(mantis530,1099) 追加終了

    /**
     * ヒント句です。
     */
    private static final String HINT_BIL =
        DBUtil.createInsHint("INDEX(BILL E_KIKIBILL_N6)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_SETSISN =
        // II-V1-5(mantis530,1099) 変更開始
        //DBUtil.createInsHint("INDEX(SETSISN E_OK_KAN_SET_SISN_N1)", CLASS_NAME);
        DBUtil.createInsHint("LEADING(SETSISN) USE_NL(ASOTI)"
                             + " INDEX(SETSISN E_OK_KAN_SET_SISN_N1)", CLASS_NAME);
        // II-V1-5(mantis530,1099) 変更終了

    /**
     * ヒント句です。
     */
    private static final String HINT_SOTI =
        DBUtil.createInsHint("LEADING(BILL) INDEX(SOTI E_SOTI_N2) INDEX(BILL E_KIKIBILL_N6) USE_NL(SOTI)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_XFER =
        DBUtil.createInsHint("LEADING(BILL) INDEX(SOTI E_XFER_N3) INDEX(BILL E_KIKIBILL_N6) "
                + "USE_NL(SOTI)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_CENTER =
        DBUtil.createInsHint("LEADING(BILL) INDEX(SOTI E_CENTER_DIV_N2) INDEX(BILL E_KIKIBILL_N6)"
                + " USE_NL(SOTI)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_XFERUNIT =
        DBUtil.createInsHint("LEADING(BILL) INDEX(SOTI E_XFERUNIT_N2) INDEX(BILL E_KIKIBILL_N6) "
                + "USE_NL(SOTI)", CLASS_NAME);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
    public InsertDataRefSetupMonitorAreaCustTermOkkoNmlDAO(String newFunctionName, String newUserId) {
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

        StringBuffer sb = new StringBuffer();

        sb.append("INSERT ");
        sb.append(HINT);
        sb.append(" INTO ");
        sb.append("E_OK_KOAREA ");  // お客様用個別区域

        sb.append("SELECT ");
        sb.append(" (A_OK_KOAREA_ID_SEQ.NEXTVAL) ");
        sb.append(" ,ALLBILL.A_SITEN_CD ");
        sb.append(" ,ALLBILL.A_EIGYO_CD ");
        sb.append(" ,ALLBILL.A_SC_CD ");
        sb.append(" ,ALLBILL.A_BILL_ID ");
        // II-V1-5(mantis530,1099) 変更開始
        //sb.append(" ,? ");        //端末管理ID
        sb.append(" ,ALLBILL.A_TERM_ID ");        //端末管理ID
        // II-V1-5(mantis530,1099) 変更終了
        sb.append(" ,SYSDATE ");  //レコード更新日時
        sb.append(" ,? ");        //レコード更新者
        sb.append("FROM ");
        // ↓ ビル、エリア情報の取得
        sb.append("( ");
        // ↓ お客様用監視設定 -----------------------------------------------
        sb.append("  SELECT ");
        // II-V1-5(mantis530,1099) 追加開始
        sb.append("    " + HINT_AREA);        //端末管理ID
        // II-V1-5(mantis530,1099) 追加終了
        sb.append("    DISTINCT ");
        // II-V1-5(mantis530,1099) 削除開始
        //sb.append(HINT_AREA);
        // II-V1-5(mantis530,1099) 削除終了
        sb.append("  BILL.A_SITEN_CD ");
        sb.append("  ,BILL.A_EIGYO_CD ");
        sb.append("  ,BILL.A_SC_CD ");
        sb.append("  ,BILL.A_BILL_ID ");
        // II-V1-5(mantis530,1099) 追加開始
        sb.append(" ,BILL.A_TERM_ID ");        //端末管理ID
        // II-V1-5(mantis530,1099) 追加終了
        sb.append("  FROM  ");
        sb.append("  ( ");
        sb.append("    SELECT ");
        sb.append(HINT_BILSISN);
        sb.append("    BILL.A_SITEN_CD ");
        sb.append("    ,BILL.A_EIGYO_CD ");
        sb.append("    ,BILL.A_SC_CD ");
        sb.append("    ,BILL.A_BILL_ID ");
        // II-V1-5(mantis530,1099) 追加開始
        sb.append("    ,BILL.A_TERM_ID ");        //端末管理ID
        // II-V1-5(mantis530,1099) 追加終了
        sb.append("    FROM ");
        sb.append("    ( ");
        sb.append("      SELECT ");
        // II-V1-5(mantis530,1099) 追加開始
        sb.append("            " + HINT_BILL_TEMP);
        // II-V1-5(mantis530,1099) 追加終了
        sb.append("      BILL.A_SITEN_CD ");
        sb.append("      ,BILL.A_EIGYO_CD ");
        sb.append("      ,BILL.A_SC_CD ");
        sb.append("      ,BILL.A_BILL_ID ");
        sb.append("      ,BILL.A_SISNKAI_CD ");
        sb.append("      ,BILL.A_GYOUKAKU_FLG ");
        // II-V1-5(mantis530,1099) 追加開始
        sb.append("      ,TEMP.A_TERM_ID ");        //端末管理ID
        // II-V1-5(mantis530,1099) 追加終了
        sb.append("      FROM ");
        sb.append("      ( ");
        sb.append("        SELECT ");
        sb.append(HINT_BIL);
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
        sb.append("        AND BILL.A_SC_CD =  ? ");
        sb.append("      )  BILL");
        // II-V1-5(mantis530,1099) 追加開始
        // III-V1-5-1 変更行
        //sb.append("       ," + DataCreateConstants.WK_SCHEMA_NM
                         //+ ".TEMP_E_OK_KOAREA_TERM_LIST TEMP ");
        sb.append("       ," + wkSchemaNm + ".TEMP_E_OK_KOAREA_TERM_LIST TEMP ");
        // II-V1-5(mantis530,1099) 追加終了
        // ↓ 設備資産管理会社判定
        sb.append("      WHERE EXISTS (SELECT  ");
        sb.append(HINT_SETSISN);
        sb.append("                    'X' ");
        sb.append("                    FROM ");
        sb.append("                    ( ");
        // 監視装置
        sb.append("                      SELECT ");
        sb.append(HINT_SOTI);
        sb.append("                      SOTI.A_BILL_ID ");
        sb.append("                      ,SOTI.A_SISNKAI_CD ");
        sb.append("                      FROM ");
        sb.append("                      E_SOTI SOTI ");
        sb.append("                      ,E_KIKIBILL BILL ");
        sb.append("                      WHERE ");
        sb.append("                      SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("                      AND SOTI.A_BILL_ID = BILL.A_BILL_ID ");
        sb.append("                      AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("                      AND BILL.A_SC_CD = ? ");
        sb.append("                      UNION ");
        // 情報転送装置
        sb.append("                      SELECT ");
        sb.append(HINT_XFER);
        sb.append("                      SOTI.A_BILL_ID ");
        sb.append("                      ,SOTI.A_SISNKAI_CD ");
        sb.append("                      FROM ");
        sb.append("                      E_XFER SOTI ");
        sb.append("                      ,E_KIKIBILL BILL ");
        sb.append("                      WHERE ");
        sb.append("                      SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("                      AND SOTI.A_BILL_ID = BILL.A_BILL_ID ");
        sb.append("                      AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("                      AND BILL.A_SC_CD = ? ");
        sb.append("                      UNION ");
        // センタ接続装置
        sb.append("                      SELECT ");
        sb.append(HINT_CENTER);
        sb.append("                      SOTI.A_BILL_ID ");
        sb.append("                      ,SOTI.A_SISNKAI_CD ");
        sb.append("                      FROM ");
        sb.append("                      E_CENTER_DIV SOTI ");
        sb.append("                      ,E_KIKIBILL BILL ");
        sb.append("                      WHERE ");
        sb.append("                      SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("                      AND SOTI.A_BILL_ID = BILL.A_BILL_ID ");
        sb.append("                      AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("                      AND BILL.A_SC_CD = ? ");
        sb.append("                      UNION ");
        // 情報転送装置ユニット
        sb.append("                      SELECT ");
        sb.append(HINT_XFERUNIT);
        sb.append("                      SOTI.A_BILL_ID ");
        sb.append("                      ,SOTI.A_SISNKAI_CD ");
        sb.append("                      FROM ");
        sb.append("                      E_XFERUNIT SOTI ");
        sb.append("                      ,E_KIKIBILL BILL ");
        sb.append("                      WHERE ");
        sb.append("                      SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("                      AND SOTI.A_BILL_ID = BILL.A_BILL_ID ");
        sb.append("                      AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("                      AND BILL.A_SC_CD = ? ");
        sb.append("                    ) ASOTI");
        sb.append("                      ,E_OK_KAN_SET_SISN SETSISN");
        // ↑ 設備資産管理会社判定
        sb.append("                    WHERE ");
        sb.append("                    BILL.A_BILL_ID = ASOTI.A_BILL_ID ");
        sb.append("                    AND (SETSISN.A_SISNKAI_CD = ASOTI.A_SISNKAI_CD ");
        sb.append("                         OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
        // II-V1-5(mantis530,1099) 変更開始
        //sb.append("                    AND SETSISN.A_TERM_ID = ? ");
        sb.append("                    AND SETSISN.A_TERM_ID = TEMP.A_TERM_ID ");
        // II-V1-5(mantis530,1099) 変更終了
        sb.append("                   ) ");
        sb.append("    ) BILL ");
        sb.append("    ,E_OK_BILL_SISN BILSISN ");
        sb.append("    WHERE ");
        // II-V1-5(mantis530,1099) 変更開始
        //sb.append("    BILSISN.A_TERM_ID =  ? ");
        sb.append("    BILSISN.A_TERM_ID = BILL.A_TERM_ID ");
        // II-V1-5(mantis530,1099) 変更終了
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
        // II-V1-5(mantis530,1099) 変更開始
        //sb.append("  AREA.A_TERM_ID = ? ");
        sb.append("  AREA.A_TERM_ID =  BILL.A_TERM_ID ");
        // II-V1-5(mantis530,1099) 変更終了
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
        // ↑ お客様用監視設定 -----------------------------------------------
        sb.append(")ALLBILL ");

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

        // II-V1-5(mantis530,1099) 削除開始
        // ps.setString(index++, param.getTermId());
        // II-V1-5(mantis530,1099) 削除終了
        ps.setString(index++, param.getRecUpdateId());
        ps.setInt(index++, param.getScCd());
        ps.setInt(index++, param.getScCd());
        ps.setInt(index++, param.getScCd());
        ps.setInt(index++, param.getScCd());
        ps.setInt(index++, param.getScCd());
        // II-V1-5(mantis530,1099) 削除開始
        //ps.setString(index++, param.getTermId());
        //ps.setString(index++, param.getTermId());
        //ps.setString(index++, param.getTermId());
        // II-V1-5(mantis530,1099) 削除終了
        return ps;
    }

}

/*
 * $Log: InsertDataRefSetupMonitorAreaCustTermOkkoNmlDAO.java,v $
 * Revision 1.4  2017/06/23 06:07:06  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */
