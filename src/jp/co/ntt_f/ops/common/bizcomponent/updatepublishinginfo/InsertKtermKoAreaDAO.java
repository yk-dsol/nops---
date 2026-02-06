package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;

/**
 * <p>[概 要] 監視端末用個別区域を初期化します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/04/19 CWK2-0274SI3 対応。
 *            2006/09/01 CWK2-0017PT3 対応。
 *            2010/04/16 故障管理ID:0000550 対応。</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/4/19 西田 淳 CWK2-0274SI3 性能改善
 * @author 2006/09/01 上間 祐芳 CWK2-0017PT3 性能改善
 * @author 2010/04/16 方 頴慧 故障管理ID:0000550 修正
 * @see AbstractInsertDAO
 */
public final class InsertKtermKoAreaDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertKtermKoAreaDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視端末用個別区域初期化処理";

    /**
     * プライマリスキーマ名称です。
     */
    private final String primarySchema;

    /**
     * セカンダリスキーマ名称です。
     */
    private final String secondarySchema;

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(InsertKtermKoAreaDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public InsertKtermKoAreaDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);

         DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
         primarySchema = dscProxy.getPrimarySchema();
         secondarySchema = dscProxy.getSecondarySchema();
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

        sb.append("INSERT ");
        sb.append(DBUtil.createInsHint("", "InsertKtermKoAreaDAO"));
        sb.append("INTO ");
        sb.append("E_KTERM_KOAREA ");

        sb.append("SELECT /*+ INDEX(AREA E_KANSI_AREA_U1) */ ");
        sb.append("    (A_KTERM_KOAREA_ID_SEQ.NEXTVAL), ");
        sb.append("    AREA.A_SITEN_CD, ");
        sb.append("    AREA.A_EIGYO_CD, ");
        sb.append("    AREA.A_SC_CD, ");
        sb.append("    BILL.A_BILL_ID, ");
        sb.append("    KNS_KEI_KBN.A_TERM_ID, ");
        sb.append("    SYSDATE, ");
        sb.append("    ? ");

        sb.append("FROM ");
        sb.append("    E_KANSI_AREA  AREA, ");

        sb.append("    ( ");
        sb.append("        SELECT /*+ INDEX(E_KNS_KEI_KBN E_KNS_KEI_KBN_N3) */ ");
        sb.append("           DISTINCT ");
        sb.append("           A_TERM_GID, ");
        sb.append("           A_TERM_ID ");
        sb.append("        FROM ");
        sb.append("           E_KNS_KEI_KBN ");
        sb.append("        WHERE ");
        sb.append("           A_KANSIP_CD = '" + KansipCdConstants.USINGPATTERN + "' ");
        sb.append("    ) KNS_KEI_KBN, ");

        sb.append("    ( ");
        // CWK2-0017PT3 修正開始
//// CWK2-0274SI3 修正行
////        sb.append("        SELECT /*+ USE_NL(BILL CENTER) INDEX(BILL E_KIKIBILL_N8) INDEX(CENTER E_CENTER_DIV_N5) */ ");
//        sb.append("        SELECT /*+ LEADING(CENTER) USE_NL(BILL CENTER) INDEX(BILL E_KIKIBILL_N8) INDEX(CENTER E_CENTER_DIV_N5) */ ");
//        sb.append("           BILL.A_SC_CD, ");
//        sb.append("           BILL.A_BILL_ID ");
//        sb.append("        FROM ");
//        sb.append("           " + primarySchema + ".E_KIKIBILL BILL, ");
//        sb.append("           " + primarySchema + ".E_CENTER_DIV CENTER ");
//        sb.append("        WHERE ");
//        sb.append("           BILL.A_BILL_ID = CENTER.A_BILL_ID AND ");
//        sb.append("           BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
//        sb.append("           CENTER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//
//        sb.append("        UNION ");
//
//// CWK2-0274SI3 修正行
////        sb.append("        SELECT /*+ USE_NL(BILL XFER) INDEX(BILL E_KIKIBILL_N8) INDEX(XFER E_XFER_N6) */ ");
//        sb.append("        SELECT /*+ LEADING(XFER) USE_NL(BILL XFER) INDEX(BILL E_KIKIBILL_N8) INDEX(XFER E_XFER_N6) */ ");
//        sb.append("           BILL.A_SC_CD, ");
//        sb.append("           BILL.A_BILL_ID ");
//        sb.append("        FROM ");
//        sb.append("           " + primarySchema + ".E_KIKIBILL BILL, ");
//        sb.append("           " + primarySchema + ".E_XFER XFER ");
//        sb.append("        WHERE ");
//        sb.append("           BILL.A_BILL_ID = XFER.A_BILL_ID AND ");
//        sb.append("           BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
//        sb.append("           XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//
//        sb.append("        UNION ");
//
//// CWK2-0274SI3 修正行
////        sb.append("        SELECT /*+ USE_NL(BILL UNIT) INDEX(BILL E_KIKIBILL_N8) INDEX(UNIT E_XFERUNIT_N8) */ ");
//        sb.append("        SELECT /*+ LEADING(UNIT) USE_NL(BILL UNIT) INDEX(BILL E_KIKIBILL_N8) INDEX(UNIT E_XFERUNIT_N8) */ ");
//        sb.append("           BILL.A_SC_CD, ");
//        sb.append("           BILL.A_BILL_ID ");
//        sb.append("        FROM ");
//        sb.append("           " + primarySchema + ".E_KIKIBILL BILL, ");
//        sb.append("           " + primarySchema + ".E_XFERUNIT UNIT ");
//        sb.append("        WHERE ");
//        sb.append("           BILL.A_BILL_ID = UNIT.A_BILL_ID AND ");
//        sb.append("           BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
//        sb.append("           UNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//
//        sb.append("        UNION ");
//
//// CWK2-0274SI3 修正行
////        sb.append("        SELECT /*+ USE_NL(BILL SOTI) INDEX(BILL E_KIKIBILL_N8) INDEX(SOTI E_SOTI_N18) */ ");
//        sb.append("        SELECT /*+ LEADING(SOTI) USE_NL(BILL SOTI) INDEX(BILL E_KIKIBILL_N8) INDEX(SOTI E_SOTI_N18) */ ");
//        sb.append("           BILL.A_SC_CD, ");
//        sb.append("           BILL.A_BILL_ID ");
//        sb.append("        FROM ");
//        sb.append("           " + primarySchema + ".E_KIKIBILL BILL, ");
//        sb.append("           " + primarySchema + ".E_SOTI SOTI ");
//        sb.append("        WHERE ");
//        sb.append("           BILL.A_BILL_ID = SOTI.A_BILL_ID AND ");
//        sb.append("           BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
//        sb.append("           SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//
//        sb.append("        UNION ");
//
//// CWK2-0274SI3 修正行
////        sb.append("        SELECT /*+ USE_NL(BILL KANNIRE) INDEX(BILL E_KIKIBILL_N8) INDEX(KANNIRE E_KANNIRE_N5) */ ");
//        sb.append("        SELECT /*+ LEADING(KANNIRE) USE_NL(BILL KANNIRE) INDEX(BILL E_KIKIBILL_N8) INDEX(KANNIRE E_KANNIRE_N5) */ ");
//        sb.append("           BILL.A_SC_CD, ");
//        sb.append("           BILL.A_BILL_ID ");
//        sb.append("        FROM ");
//        sb.append("           " + primarySchema + ".E_KIKIBILL BILL, ");
//        sb.append("           " + primarySchema + ".E_KANNIRE KANNIRE ");
//        sb.append("        WHERE ");
//        sb.append("           BILL.A_BILL_ID = KANNIRE.A_BILL_ID AND ");
//        sb.append("           BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
//        sb.append("           KANNIRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//
//        sb.append("        UNION ");
//
//// CWK2-0274SI3 修正行
////        sb.append("        SELECT /*+ USE_NL(BILL CENTER) INDEX(BILL E_KIKIBILL_N8) INDEX(CENTER E_CENTER_DIV_N5) */ ");
//        sb.append("        SELECT /*+ LEADING(CENTER) USE_NL(BILL CENTER) INDEX(BILL E_KIKIBILL_N8) INDEX(CENTER E_CENTER_DIV_N5) */ ");
//        sb.append("           BILL.A_SC_CD, ");
//        sb.append("           BILL.A_BILL_ID ");
//        sb.append("        FROM ");
//        sb.append("           " + secondarySchema + ".E_KIKIBILL BILL, ");
//        sb.append("           " + secondarySchema + ".E_CENTER_DIV CENTER ");
//        sb.append("        WHERE ");
//        sb.append("           BILL.A_BILL_ID = CENTER.A_BILL_ID AND ");
//        sb.append("           BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
//        sb.append("           CENTER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//
//        sb.append("        UNION ");
//
//// CWK2-0274SI3 修正行
////        sb.append("        SELECT /*+ USE_NL(BILL XFER) INDEX(BILL E_KIKIBILL_N8) INDEX(XFER E_XFER_N6) */ ");
//        sb.append("        SELECT /*+ LEADING(XFER) USE_NL(BILL XFER) INDEX(BILL E_KIKIBILL_N8) INDEX(XFER E_XFER_N6) */ ");
//        sb.append("           BILL.A_SC_CD, ");
//        sb.append("           BILL.A_BILL_ID ");
//        sb.append("        FROM ");
//        sb.append("           " + secondarySchema + ".E_KIKIBILL BILL, ");
//        sb.append("           " + secondarySchema + ".E_XFER XFER ");
//        sb.append("        WHERE ");
//        sb.append("           BILL.A_BILL_ID = XFER.A_BILL_ID AND ");
//        sb.append("           BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
//        sb.append("           XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//
//        sb.append("        UNION ");
//
//// CWK2-0274SI3 修正行
////        sb.append("        SELECT /*+ USE_NL(BILL UNIT) INDEX(BILL E_KIKIBILL_N8) INDEX(UNIT E_XFERUNIT_N8) */ ");
//        sb.append("        SELECT /*+ LEADING(UNIT) USE_NL(BILL UNIT) INDEX(BILL E_KIKIBILL_N8) INDEX(UNIT E_XFERUNIT_N8) */ ");
//        sb.append("           BILL.A_SC_CD, ");
//        sb.append("           BILL.A_BILL_ID ");
//        sb.append("        FROM ");
//        sb.append("           " + secondarySchema + ".E_KIKIBILL BILL, ");
//        sb.append("           " + secondarySchema + ".E_XFERUNIT UNIT ");
//        sb.append("        WHERE ");
//        sb.append("           BILL.A_BILL_ID = UNIT.A_BILL_ID AND ");
//        sb.append("           BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
//        sb.append("           UNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//
//        sb.append("        UNION ");
//
//// CWK2-0274SI3 修正行
////        sb.append("        SELECT /*+ USE_NL(BILL SOTI) INDEX(BILL E_KIKIBILL_N8) INDEX(SOTI E_SOTI_N18) */ ");
//        sb.append("        SELECT /*+ LEADING(SOTI) USE_NL(BILL SOTI) INDEX(BILL E_KIKIBILL_N8) INDEX(SOTI E_SOTI_N18) */ ");
//        sb.append("           BILL.A_SC_CD, ");
//        sb.append("           BILL.A_BILL_ID ");
//        sb.append("        FROM ");
//        sb.append("           " + secondarySchema + ".E_KIKIBILL BILL, ");
//        sb.append("           " + secondarySchema + ".E_SOTI SOTI ");
//        sb.append("        WHERE ");
//        sb.append("           BILL.A_BILL_ID = SOTI.A_BILL_ID AND ");
//        sb.append("           BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
//        sb.append("           SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//
//        sb.append("        UNION ");
//
// CWK2-0274SI3 修正行
//        sb.append("        SELECT /*+ USE_NL(BILL KANNIRE) INDEX(BILL E_KIKIBILL_N8) INDEX(KANNIRE E_KANNIRE_N5) */ ");
//        sb.append("        SELECT /*+ LEADING(KANNIRE) USE_NL(BILL KANNIRE) INDEX(BILL E_KIKIBILL_N8) INDEX(KANNIRE E_KANNIRE_N5) */ ");
//        sb.append("           BILL.A_SC_CD, ");
//        sb.append("           BILL.A_BILL_ID ");
//        sb.append("        FROM ");
//        sb.append("           " + secondarySchema + ".E_KIKIBILL BILL, ");
//        sb.append("           " + secondarySchema + ".E_KANNIRE KANNIRE ");
//        sb.append("        WHERE ");
//        sb.append("           BILL.A_BILL_ID = KANNIRE.A_BILL_ID AND ");
//        sb.append("           BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
//        sb.append("           KANNIRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("        SELECT /*+ INDEX(BILL E_KIKIBILL_N8) */ BILL.A_BILL_ID, BILL.A_SC_CD ");
        sb.append("          FROM " + primarySchema + ".E_KIKIBILL BILL ");
        sb.append("         WHERE BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        // 故障管理ID:0000550 削除開始
        //sb.append("           AND EXISTS (SELECT 'X' ");
        //sb.append("                         FROM (SELECT /*+ INDEX(CENTER E_CENTER_DIV_N5) */ A_BILL_ID ");
        //sb.append("                                 FROM " + primarySchema + ".E_CENTER_DIV CENTER ");
        //sb.append("                                WHERE CENTER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                                UNION ");
        //sb.append("                               SELECT /*+ INDEX(XFER E_XFER_N4) */ A_BILL_ID ");
        //sb.append("                                 FROM " + primarySchema + ".E_XFER XFER ");
        //sb.append("                                WHERE XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                                UNION ");
        //sb.append("                               SELECT /*+ INDEX(UNIT E_XFERUNIT_N4) */ A_BILL_ID ");
        //sb.append("                                 FROM " + primarySchema + ".E_XFERUNIT UNIT ");
        //sb.append("                                WHERE UNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                                UNION ");
        //sb.append("                               SELECT /*+ INDEX(SOTI E_SOTI_N15) */ A_BILL_ID ");
        //sb.append("                                 FROM " + primarySchema + ".E_SOTI SOTI ");
        //sb.append("                                WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                                UNION ");
        //sb.append("                               SELECT /*+ INDEX(KANNIRE E_KANNIRE_N3) */ A_BILL_ID ");
        //sb.append("                                 FROM " + primarySchema + ".E_KANNIRE KANNIRE ");
        //sb.append("                                WHERE KANNIRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                              ) SOTI ");
        //sb.append("                        WHERE SOTI.A_BILL_ID = BILL.A_BILL_ID ");
        //sb.append("                      ) ");
        // 故障管理ID:0000550 削除終了
        sb.append("         UNION ");
        sb.append("        SELECT /*+ INDEX(BILL E_KIKIBILL_N8) */ BILL.A_BILL_ID, BILL.A_SC_CD ");
        sb.append("          FROM " + secondarySchema + ".E_KIKIBILL BILL ");
        sb.append("         WHERE BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        // 故障管理ID:0000550 削除開始
        //sb.append("           AND EXISTS (SELECT 'X' ");
        //sb.append("                         FROM (SELECT /*+ INDEX(CENTER E_CENTER_DIV_N5) */ A_BILL_ID ");
        //sb.append("                                 FROM " + secondarySchema + ".E_CENTER_DIV CENTER ");
        //sb.append("                                WHERE CENTER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                                UNION ");
        //sb.append("                               SELECT /*+ INDEX(XFER E_XFER_N4) */ A_BILL_ID ");
        //sb.append("                                 FROM " + secondarySchema + ".E_XFER XFER ");
        //sb.append("                                WHERE XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                                UNION ");
        //sb.append("                               SELECT /*+ INDEX(UNIT E_XFERUNIT_N4) */ A_BILL_ID ");
        //sb.append("                                 FROM " + secondarySchema + ".E_XFERUNIT UNIT ");
        //sb.append("                                WHERE UNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                                UNION ");
        //sb.append("                               SELECT /*+ INDEX(SOTI E_SOTI_N15) */ A_BILL_ID ");
        //sb.append("                                 FROM " + secondarySchema + ".E_SOTI SOTI ");
        //sb.append("                                WHERE SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                                UNION ");
        //sb.append("                               SELECT /*+ INDEX(KANNIRE E_KANNIRE_N3) */ A_BILL_ID ");
        //sb.append("                                 FROM " + secondarySchema + ".E_KANNIRE KANNIRE ");
        //sb.append("                                WHERE KANNIRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                              ) SOTI ");
        //sb.append("                        WHERE SOTI.A_BILL_ID = BILL.A_BILL_ID ");
        //sb.append("                      ) ");
        // 故障管理ID:0000550 削除終了
        // CWK2-0017PT3 修正終了
        sb.append("    ) BILL ");

        sb.append("WHERE ");
        sb.append("    AREA.A_KANSIP_CD  = '" + KansipCdConstants.USINGPATTERN + "' AND ");
        sb.append("    AREA.A_SC_CD      = BILL.A_SC_CD AND ");
        sb.append("    AREA.A_TERM_GID   = KNS_KEI_KBN.A_TERM_GID ");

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

        UpdatePublishingParameterBO param = (UpdatePublishingParameterBO)ibo;

        int index = 1;
        ps.setString(index++, param.getRecUpdateId());

        return ps;
    }
}

/*
 * $Log: InsertKtermKoAreaDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */