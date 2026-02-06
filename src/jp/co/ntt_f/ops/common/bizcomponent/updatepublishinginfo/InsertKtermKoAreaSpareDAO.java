package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;

/**
 * <p>[概 要] 監視端末用個別区域に予備端末の監視設定を登録します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2010/04/19 故障管理ID:0000550 対応。</p>
 * <p>Copyright(c) 2005, 2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2010/04/19 方 頴慧 故障管理ID:0000550 修正
 * @see AbstractInsertDAO
 */
public final class InsertKtermKoAreaSpareDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertKtermKoAreaSpareDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "予備端末個別区域登録処理";

    /**
     * プライマリスキーマ名称です。
     */
    private final String primarySchema;

    /**
     * セカンダリスキーマ名称です。
     */
    private final String secondarySchema;

    // 故障管理ID:0000550 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createInsHint("INDEX_FFS(BILL E_KIKIBILL_N5) USE_HUSH(BILL) ", "InsertKtermKoAreaSpareDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT1 =
        DBUtil.createInsHint("LEADING(TERM) INDEX(KEI E_KNS_KEI_KBN_N2) "
                + "INDEX(AREA E_KANSI_AREA_U1) FULL(TERM) USE_NL(KEI AREA) ", "InsertKtermKoAreaSpareDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT2 =
        DBUtil.createInsHint("LEADING(PIN) INDEX(PIN E_PIN_PNT_N2) INDEX(PIN_TERM E_TERM_N1) USE_NL(PIN_TERM) ", "InsertKtermKoAreaSpareDAO");

    // 故障管理ID:0000550 追加終了


    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(InsertKtermKoAreaSpareDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public InsertKtermKoAreaSpareDAO(String newFunctionName, String newUserId) {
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
        sb.append(DBUtil.createInsHint("", "InsertKtermKoAreaSpareDAO"));
        sb.append("INTO ");
        sb.append("E_KTERM_KOAREA ");

        sb.append("SELECT ");
        sb.append("    (A_KTERM_KOAREA_ID_SEQ.NEXTVAL), ");
        sb.append("    ALL_SPARE.A_SITEN_CD, ");
        sb.append("    ALL_SPARE.A_EIGYO_CD, ");
        sb.append("    ALL_SPARE.A_SC_CD, ");
        sb.append("    ALL_SPARE.A_BILL_ID, ");
        sb.append("    ?, ");
        sb.append("    SYSDATE, ");
        sb.append("    ? ");

        sb.append("FROM ");
        sb.append("    ( ");
        sb.append("        SELECT ");
        // 故障管理ID:0000550 追加開始
        sb.append(HINT);
        // 故障管理ID:0000550 追加終了
        sb.append("            SPARE_MONITOR_AREA.A_SITEN_CD, ");
        sb.append("            SPARE_MONITOR_AREA.A_EIGYO_CD, ");
        sb.append("            SPARE_MONITOR_AREA.A_SC_CD, ");
        sb.append("            BILL.A_BILL_ID ");
        sb.append("        FROM ");
        sb.append("            ( ");
        sb.append("                SELECT ");
        // 故障管理ID:0000550 追加開始
        sb.append(HINT1);
        // 故障管理ID:0000550 追加終了
        sb.append("                    DISTINCT ");
        sb.append("                    AREA.A_SITEN_CD, ");
        sb.append("                    AREA.A_EIGYO_CD, ");
        sb.append("                    AREA.A_SC_CD ");
        sb.append("                FROM E_TERM TERM, ");
        sb.append("                    E_KANSI_AREA AREA, ");
        sb.append("                    E_KNS_KEI_KBN KEI ");
        sb.append("                WHERE ");
        sb.append("                    TERM.A_YOBI_TERM_ID = ? AND "); // 予備端末管理ＩＤ
        sb.append("                    TERM.A_TERM_ID = KEI.A_TERM_ID AND ");
        sb.append("                    KEI.A_KANSIP_CD = '" + KansipCdConstants.USINGPATTERN + "' AND ");
        sb.append("                    KEI.A_KEIHO_KAKUNIN_FLG = " + KeihoKakuninFlgConstants.FLAG_ON + " AND ");
        sb.append("                    AREA.A_KANSIP_CD = '" + KansipCdConstants.USINGPATTERN + "' AND ");
        sb.append("                    KEI.A_TERM_GID = AREA.A_TERM_GID ");
        sb.append("            ) SPARE_MONITOR_AREA, ");
        sb.append("            " + primarySchema + ".E_KIKIBILL BILL ");
        sb.append("        WHERE ");
        sb.append("            SPARE_MONITOR_AREA.A_SC_CD = BILL.A_SC_CD AND ");
        // 故障管理ID:0000550 修正開始
        //sb.append("            BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("            BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("            ( ");
        //sb.append("                ( ");
        //sb.append("                    0 <> ");
        //sb.append("                    ( ");
        //sb.append("                        SELECT ");
        //sb.append("                            COUNT(BILL.A_BILL_ID) ");
        //sb.append("                        FROM ");
        //sb.append("                            " + primarySchema + ".E_CENTER_DIV CENTER ");
        //sb.append("                        WHERE ");
        //sb.append("                            BILL.A_BILL_ID = CENTER.A_BILL_ID AND ");
        //sb.append("                            CENTER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                    ) ");
        //sb.append("                ) OR ( ");
        //sb.append("                    0 <> ");
        //sb.append("                    ( ");
        //sb.append("                        SELECT ");
        //sb.append("                            COUNT(BILL.A_BILL_ID) ");
        //sb.append("                        FROM ");
        //sb.append("                            " + primarySchema + ".E_XFER XFER ");
        //sb.append("                        WHERE ");
        //sb.append("                            BILL.A_BILL_ID = XFER.A_BILL_ID AND ");
        //sb.append("                            XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                    ) ");
        //sb.append("                ) OR ( ");
        //sb.append("                    0 <> ");
        //sb.append("                    ( ");
        //sb.append("                        SELECT ");
        //sb.append("                            COUNT(BILL.A_BILL_ID) ");
        //sb.append("                        FROM ");
        //sb.append("                            " + primarySchema + ".E_XFERUNIT UNIT ");
        //sb.append("                        WHERE ");
        //sb.append("                            BILL.A_BILL_ID = UNIT.A_BILL_ID AND ");
        //sb.append("                            UNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                    ) ");
        //sb.append("                ) OR ( ");
        //sb.append("                    0 <> ");
        //sb.append("                    ( ");
        //sb.append("                        SELECT ");
        //sb.append("                            COUNT(BILL.A_BILL_ID) ");
        //sb.append("                        FROM ");
        //sb.append("                            " + primarySchema + ".E_SOTI SOTI ");
        //sb.append("                        WHERE ");
        //sb.append("                            BILL.A_BILL_ID = SOTI.A_BILL_ID AND ");
        //sb.append("                            SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                    ) ");
        //sb.append("                ) OR ( ");
        //sb.append("                    0 <> ");
        //sb.append("                    ( ");
        //sb.append("                        SELECT ");
        //sb.append("                            COUNT(BILL.A_BILL_ID) ");
        //sb.append("                        FROM ");
        //sb.append("                            " + primarySchema + ".E_KANNIRE KANNIRE ");
        //sb.append("                        WHERE ");
        //sb.append("                            BILL.A_BILL_ID = KANNIRE.A_BILL_ID AND ");
        //sb.append("                            KANNIRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                    ) ");
        //sb.append("                ) ");
        //sb.append("            ) ");
        // 故障管理ID:0000550 修正終了
        sb.append("        UNION ALL ");

        sb.append("        SELECT ");
        // 故障管理ID:0000550 追加開始
        sb.append(HINT);
        // 故障管理ID:0000550 追加終了
        sb.append("            SPARE_MONITOR_AREA.A_SITEN_CD, ");
        sb.append("            SPARE_MONITOR_AREA.A_EIGYO_CD, ");
        sb.append("            SPARE_MONITOR_AREA.A_SC_CD, ");
        sb.append("            BILL.A_BILL_ID ");
        sb.append("        FROM ");
        sb.append("            ( ");
        sb.append("                SELECT ");
        // 故障管理ID:0000550 追加開始
        sb.append(HINT1);
        // 故障管理ID:0000550 追加終了
        sb.append("                    DISTINCT ");
        sb.append("                    AREA.A_SITEN_CD, ");
        sb.append("                    AREA.A_EIGYO_CD, ");
        sb.append("                    AREA.A_SC_CD ");
        sb.append("                FROM E_TERM TERM, ");
        sb.append("                    E_KANSI_AREA AREA, ");
        sb.append("                    E_KNS_KEI_KBN KEI ");
        sb.append("                WHERE ");
        sb.append("                    TERM.A_YOBI_TERM_ID = ? AND "); // 予備端末管理ＩＤ
        sb.append("                    TERM.A_TERM_ID = KEI.A_TERM_ID AND ");
        sb.append("                    KEI.A_KANSIP_CD = '" + KansipCdConstants.USINGPATTERN + "' AND ");
        sb.append("                    KEI.A_KEIHO_KAKUNIN_FLG = " + KeihoKakuninFlgConstants.FLAG_ON + " AND ");
        sb.append("                    AREA.A_KANSIP_CD = '" + KansipCdConstants.USINGPATTERN + "' AND ");
        sb.append("                    KEI.A_TERM_GID = AREA.A_TERM_GID ");
        sb.append("            ) SPARE_MONITOR_AREA, ");
        sb.append("            " + secondarySchema + ".E_KIKIBILL BILL ");
        sb.append("        WHERE ");
        sb.append("            SPARE_MONITOR_AREA.A_SC_CD = BILL.A_SC_CD AND ");
        // 故障管理ID:0000550 修正開始
        //sb.append("            BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("            BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("            ( ");
        //sb.append("                ( ");
        //sb.append("                    0 <> ");
        //sb.append("                    ( ");
        //sb.append("                        SELECT ");
        //sb.append("                            COUNT(BILL.A_BILL_ID) ");
        //sb.append("                        FROM ");
        //sb.append("                            " + secondarySchema + ".E_CENTER_DIV CENTER ");
        //sb.append("                        WHERE ");
        //sb.append("                            BILL.A_BILL_ID = CENTER.A_BILL_ID AND ");
        //sb.append("                            CENTER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                    ) ");
        //sb.append("                ) OR ( ");
        //sb.append("                    0 <> ");
        //sb.append("                    ( ");
        //sb.append("                        SELECT ");
        //sb.append("                            COUNT(BILL.A_BILL_ID) ");
        //sb.append("                        FROM ");
        //sb.append("                            " + secondarySchema + ".E_XFER XFER ");
        //sb.append("                        WHERE ");
        //sb.append("                            BILL.A_BILL_ID = XFER.A_BILL_ID AND ");
        //sb.append("                            XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                    ) ");
        //sb.append("                ) OR ( ");
        //sb.append("                    0 <> ");
        //sb.append("                    ( ");
        //sb.append("                        SELECT ");
        //sb.append("                            COUNT(BILL.A_BILL_ID) ");
        //sb.append("                        FROM ");
        //sb.append("                            " + secondarySchema + ".E_XFERUNIT UNIT ");
        //sb.append("                        WHERE ");
        //sb.append("                            BILL.A_BILL_ID = UNIT.A_BILL_ID AND ");
        //sb.append("                            UNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                    ) ");
        //sb.append("                ) OR ( ");
        //sb.append("                    0 <> ");
        //sb.append("                    ( ");
        //sb.append("                        SELECT ");
        //sb.append("                            COUNT(BILL.A_BILL_ID) ");
        //sb.append("                        FROM ");
        //sb.append("                            " + secondarySchema + ".E_SOTI SOTI ");
        //sb.append("                        WHERE ");
        //sb.append("                            BILL.A_BILL_ID = SOTI.A_BILL_ID AND ");
        //sb.append("                            SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                    ) ");
        //sb.append("                ) OR ( ");
        //sb.append("                    0 <> ");
        //sb.append("                    ( ");
        //sb.append("                        SELECT ");
        //sb.append("                            COUNT(BILL.A_BILL_ID) ");
        //sb.append("                        FROM ");
        //sb.append("                            " + secondarySchema + ".E_KANNIRE KANNIRE ");
        //sb.append("                        WHERE ");
        //sb.append("                            BILL.A_BILL_ID = KANNIRE.A_BILL_ID AND ");
        //sb.append("                            KANNIRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("                    ) ");
        //sb.append("                ) ");
        //sb.append("            ) ");
        // 故障管理ID:0000550 修正終了
        sb.append("    ) ALL_SPARE ");

        sb.append("    WHERE ");
        sb.append("        0 = ( ");
        sb.append("            SELECT ");
        // 故障管理ID:0000550 追加開始
        sb.append(HINT2);
        // 故障管理ID:0000550 追加終了
        sb.append("                COUNT(ALL_SPARE.A_BILL_ID) ");
        sb.append("            FROM ");
        sb.append("                E_PIN_PNT PIN, ");
        sb.append("                E_TERM PIN_TERM ");
        sb.append("            WHERE ");
        sb.append("                PIN_TERM.A_KTERM_SBT = " + KTermSbtConstants.PINPOINT + " AND ");
        sb.append("                ( ");
        sb.append("                    PIN_TERM.A_TERM_POS_CD = " + TermPosCdConstants.INDIVIDUAL + " OR ");
        sb.append("                    PIN_TERM.A_TERM_POS_CD = " + TermPosCdConstants.BASIC + " ");
        sb.append("                ) AND ");
        sb.append("                PIN_TERM.A_TERM_ID = PIN.A_TERM_ID AND ");
        sb.append("                PIN.A_BILL_ID = ALL_SPARE.A_BILL_ID ");
        sb.append("        ) ");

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

        TerminalBO param = (TerminalBO)ibo;

        int index = 1;

        ps.setString(index++, param.getTermId());
        ps.setString(index++, param.getRecUpdateId());
        ps.setString(index++, param.getTermId());
        ps.setString(index++, param.getTermId());

        return ps;
    }
}

/*
 * $Log: InsertKtermKoAreaSpareDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */