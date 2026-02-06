package jp.co.ntt_f.ops.publishing.common.services.db;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
//CWK2-0136SI3 修正開始
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
//CWK2-0136SI3 修正終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
//CWK2-0055PT3 削除開始
//import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
//import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
//import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
//import jp.co.ntt_f.ops.common.constants.KeihouKbnConstants;
//CWK2-0055PT3 削除終了
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
//CWK2-0055PT3 削除行
//import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
//CWK2-0055PT3 追加開始
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
//CWK2-0055PT3 追加終了
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 自配信に接続されている端末の中で、初期ロードの優先度が最優先の端末を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/11/30 CWK2-0136PT 対応。
 *            2006/02/15 CWK2-0056SI3 対応。
 *            2006/02/27 CWK2-0136SI3 対応。
 *            2006/08/14 CWK2-0055PT3 対応。
 *            2006/12/21 v2_2-20 変更
 *            2007/02/08 CW22-7009 SIバグ修正
 *            2007/04/25 CW22-0340 SIバグ修正
 *            2012/07/31 CWII-1503 SIバグ修正
 *            2017/12/26 CWIII-0561SI 修正</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2006/2/15 大藪 有理 CWK2-0056SI3 性能改善
 * @author 2006/2/27 大藪 有理 CWK2-0136SI3 バグ修正
 * @author 2006/8/14 瀧宮 善正 CWK2-0055PT3 バグ修正
 * @author 2006/12/21 山田 直樹 v2_2-20変更
 * @author 2007/2/8  山田 直樹 CW22-7009 SIバグ修正
 * @author 2007/4/25 山田 直樹 CW22-0340 SIバグ修正
 * @author 2012/7/31 林 範そく CWII-1503 SIバグ修正
 * @author 2017/12/26 田頭 翼 CWIII-0561SI 修正
 * @see AbstractSelectDAO
 */
public final class SelectFirstLoadTerminalDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectFirstLoadTerminalDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期ロード最優先端末検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectFirstLoadTerminalDAO.class);

    /**
     * ヒント句です。
     */
    //CWK2-0056SI3 修正開始
    //private final String hint =
    //    DBUtil.createDelHint("INDEX(KEIHO E_KEIHO_N6) INDEX(KOAREA E_KTERM_KOAREA_N3) INDEX(KBN E_KNS_KEI_KBN_N2)",
    //        "SelectFirstLoadTerminalDAO");
    private static final String HINT = DBUtil.createSelHint("", "SelectFirstLoadTerminalDAO");

    //CWK2-0055PT3 削除開始
//    /**
//     * 監視端末用ヒント句です。
//     */
//    private static final String MONITOR_HINT =
//        DBUtil.createSelHint("USE_NL(KEIHO KOAREA DELY SERVER TERM KBN) INDEX(KEIHO E_KEIHO_N5) "
//            + "INDEX(KBN E_KNS_KEI_KBN_N2) INDEX(TERM E_KTERM_KOAREA_N1) INDEX(SERVER E_SERVER_U1) "
//            + "INDEX(DELY E_DELY_TERM_N2) INDEX(KOAREA E_KTERM_KOAREA_N1)", "SelectFirstLoadTerminalDAO");
//
//    /**
//     * ピンポイント端末用ヒント句です。
//     */
//    private static final String PINPOINT_HINT =
//        DBUtil.createSelHint("INDEX(KEIHO E_KEIHO_N6) INDEX(KOAREA E_KTERM_KOAREA_N3) INDEX(DELY E_DELY_TERM_N2) "
//            + "INDEX(SERVER E_SERVER_U1) INDEX(TERM E_TERM_U1) USE_NL(KEIHO KOAREA DELY SERVER TERM)"
//            , "SelectFirstLoadTerminalDAO");
//
//    /**
//     * 予備端末用ヒント句です。
//     */
//    private static final String SPARE_HINT =
//        DBUtil.createSelHint("INDEX(KEIHO E_KEIHO_N6) INDEX(KOAREA E_KTERM_KOAREA_N3) INDEX(DELY E_DELY_TERM_N2) "
//            + "INDEX(SERVER E_SERVER_U1) INDEX(TERM E_TERM_U1) INDEX(TROUBLE E_TERM_U1) INDEX(KBN E_KNS_KEI_KBN_N2) "
//            + "USE_NL(KEIHO KOAREA DELY SERVER TERM TROUBLE KBN)", "SelectFirstLoadTerminalDAO");
    //CWK2-0055PT3 削除終了
    //CWK2-0056SI3 修正終了

    //CWK2-0055PT3 追加開始
    //v2_2-20削除開始
    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_ALL =
    //    DBUtil.createSelHint("ORDERED INDEX(SERVER E_SERVER_U1) INDEX(DELY E_DELY_TERM_N2)"
    //   + " INDEX(KOAREA E_KTERM_KOAREA_N1) INDEX(TERM E_TERM_U1) INDEX(KEIHO  E_KEIHO_N5)"
    //   + " INDEX(SOTI E_SOTI_N1) INDEX(SISN E_SISNKAI_N2) INDEX(SKANSI E_SINSETU_KANSI_N2) "
    //   + "USE_NL(SERVER DELY KOAREA TERM KEIHO SOTI SISNKAI)", "SelectFirstLoadTerminalDAO");

    /**
     * ヒント句です。
     */
    //CW22-7009 SI変更開始
    //private static final String HINT_INDIVIDUAL =
    //    DBUtil.createSelHint("ORDERED INDEX(SERVER E_SERVER_U1) INDEX(DELY E_DELY_TERM_N2)"
    //           + " INDEX(KOAREA E_KTERM_KOAREA_N1) INDEX(KEIHO E_KEIHO_N5) INDEX(SOTI E_SOTI_N1)"
    //           //v2_2-20変更行
    //           //+ " INDEX(TERM E_TERM_U1) INDEX(SKANSI E_SINSETU_KANSI_N2) INDEX(SISN E_SISNKAI_N2)"
    //           + " INDEX(TERM E_TERM_U1) INDEX(SKANSI E_SINSETU_KANSIS22_N2) INDEX(SISN E_SISNKAI_N2)"
    //           //v2_2-20変更行
    //           //+ " USE_NL(SERVER DELY KOAREA KEIHO SOTI TERM SISNKAI SKANSI)", "SelectFirstLoadTerminalDAO");
    //           + " USE_NL(SERVER DELY KOAREA KEIHO SOTI TERM SISN SKANSI)", "SelectFirstLoadTerminalDAO");

    // CWII-1503 SI 修正開始
    //private static final String HINT_INDIVIDUAL =
    //    DBUtil.createSelHint("LEADING(SERVER) INDEX(SERVER E_SERVER_U1) INDEX(DELY E_DELY_TERM_N2)"
    //           + " INDEX(KOAREA E_KTERM_KOAREA_N3) INDEX(SOTI E_SOTI_N1)"
    //           + " INDEX(TERM E_TERM_U1) INDEX(SISN E_SISNKAI_N1)"
    //           + " USE_NL(SERVER DELY KOAREA KEIHO SOTI TERM SISN )", "SelectFirstLoadTerminalDAO");
    private static final String HINT_INDIVIDUAL =
        DBUtil.createSelHint("", "SelectFirstLoadTerminalDAO");
    // CWII-1503 SI 修正終了
    //CW22-7009 SI変更終了


    /**
     * ヒント句です。
     */
    //CW22-7009 SI変更開始
    //private static final String HINT_SOTI =
    //    DBUtil.createSelHint("ORDERED INDEX(SERVER E_SERVER_U1) INDEX(DELY E_DELY_TERM_N2)"
    //           + " INDEX(KOAREA E_KTERM_KOAREA_N1) INDEX(KEIHO E_KEIHO_N5) INDEX(SOTI E_SOTI_N1) INDEX(TERM E_TERM_U1)"
    //           //v2_2-20変更行
    //           //+ " INDEX(SKANSI E_SINSETU_KANSI_N2) INDEX(SISN E_SISNKAI_N2)"
    //           + " INDEX(SKANSI E_SINSETU_KANSIS22_N2) INDEX(SISN E_SISNKAI_N2)"
    //           //v2_2-20変更行
    //           //+ " USE_NL(SERVER DELY KOAREA KEIHO SOTI TERM SISNKAI SKANSI)", "SelectFirstLoadTerminalDAO");
    //           + " USE_NL(SERVER DELY KOAREA KEIHO SOTI TERM SISN SKANSI)", "SelectFirstLoadTerminalDAO");
    ////CWK2-0055PT3 追加終了

    // CWII-1503 SI 修正開始
    //private static final String HINT_SOTI =
    //    DBUtil.createSelHint("LEADING(SERVER) INDEX(SERVER E_SERVER_U1) INDEX(KEIHO E_KEIHO_N6)"
    //           + " INDEX(DELY E_DELY_TERM_N2) INDEX(KOAREA E_KTERM_KOAREA_N3)  INDEX(SOTI E_SOTI_N1) INDEX(TERM E_TERM_U1)"
    //           + " INDEX(SISN E_SISNKAI_N1)"
    //           + " USE_NL(DELY KOAREA KEIHO SOTI TERM SISN)", "SelectFirstLoadTerminalDAO");
    private static final String HINT_SOTI =
        DBUtil.createSelHint("", "SelectFirstLoadTerminalDAO");
    // CWII-1503 SI 修正終了
    //CW22-7009 SI変更終了

    //CW22-7009 SI追加開始
    /**
     * ヒント句です。
     */
    // CWII-1503 SI 修正開始
    //private static final String HINT_KEIHO =
    //    DBUtil.createSelHint("INDEX(KEIHO E_KEIHO_N6) USE_NL(SKANSI ) ", "SelectFirstLoadTerminalDAO");
    private static final String HINT_KEIHO =
        DBUtil.createSelHint("", "SelectFirstLoadTerminalDAO");
    // CWII-1503 SI 修正終了

    /**
     * ヒント句です。
     */
    // CWII-1503 SI 修正開始
    //private static final String HINT_SINSETU =
    //    DBUtil.createSelHint("INDEX(SKANSI E_SINSETU_KANSIS22_N2)", "SelectFirstLoadTerminalDAO");
    private static final String HINT_SINSETU =
        DBUtil.createSelHint("", "SelectFirstLoadTerminalDAO");
    // CWII-1503 SI 修正終了
    //CW22-7009 SI追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
    public SelectFirstLoadTerminalDAO(String newFunctionName, String newUserId) {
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

        //CWK2-0136SI3 修正開始
        TerminalBO termBO = (TerminalBO)bo;
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        String useSchemaName;

        if (termBO.getReverseOpcAccessFlg()) {
            useSchemaName = dscProxy.getSecondarySchema() + ".";
        } else {
            useSchemaName = dscProxy.getPrimarySchema() + ".";
        }
        //CWK2-0136SI3 修正終了

        StringBuffer sb = new StringBuffer();

        //CWK2-0055PT3 修正開始
//        sb.append("SELECT ");
//        //CWK2-0056SI3 修正開始
//        //sb.append(hint + " ");
//        sb.append(HINT + " ");
//        //CWK2-0056SI3 修正終了
//        sb.append("A_KEIHO_ID, ");
//        sb.append("A_TERM_ID ");
//        sb.append("FROM ");
//        sb.append("( ");
//
//        // SMJを確認している監視端末を検索する
//        sb.append("SELECT ");
//        //CWK2-0056SI3 修正開始
//        sb.append(MONITOR_HINT + " ");
//        //CWK2-0056SI3 修正終了
//
//        sb.append("KEIHO.A_KEIHO_ID, ");
//        sb.append("KOAREA.A_TERM_ID ");
//
//        sb.append("FROM ");
//        //CWK2-0136SI3 修正開始
//        sb.append(useSchemaName);
//        //CWK2-0136SI3 修正終了
//        sb.append("E_KEIHO KEIHO, ");
//        sb.append("E_KTERM_KOAREA KOAREA, ");
//        sb.append("E_DELY_TERM DELY, ");
//        sb.append("E_SERVER SERVER, ");
//        sb.append("E_TERM TERM, ");
//        sb.append("E_KNS_KEI_KBN KBN ");
//
//        sb.append("WHERE ");
//        sb.append("KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.SMJ + " AND ");
//        sb.append("KEIHO.A_BILL_ID = KOAREA.A_BILL_ID AND ");
//        sb.append("KOAREA.A_TERM_ID = DELY.A_TERM_ID AND ");
//        sb.append("DELY.A_SERVERM_ID = SERVER.A_SERVERM_ID AND ");
//        sb.append("SERVER.A_IP_ADDRESS = ? AND ");
//        sb.append("SERVER.A_SERVER_SBT = '" + ServerSbtConstants.PUBLISHING + "' AND ");
//        sb.append("DELY.A_TERM_ID = TERM.A_TERM_ID AND ");
//        sb.append("TERM.A_KTERM_SBT = " + KTermSbtConstants.MONITORING + " AND ");
//        sb.append("TERM.A_TERM_POS_CD = " + TermPosCdConstants.INDIVIDUAL + " AND ");
//        sb.append("TERM.A_TERM_ID = KBN.A_TERM_ID AND ");
//        sb.append("KBN.A_KANSIP_CD = '" + KansipCdConstants.USINGPATTERN + "' AND ");
//        sb.append("KBN.A_KEIHOU_KBN = " + KeihouKbnConstants.TROUBLE + " AND ");
//        sb.append("KBN.A_KEIHO_KAKUNIN_FLG = " + KeihoKakuninFlgConstants.FLAG_ON + " ");
//
//        sb.append("UNION ");
//
//        // SMJを確認しているピンポイント端末を検索する
//        sb.append("SELECT ");
//        //CWK2-0056SI3 修正開始
//        //sb.append(hint + " ");
//        sb.append(PINPOINT_HINT + " ");
//        //CWK2-0056SI3 修正終了
//        sb.append("KEIHO.A_KEIHO_ID, ");
//        sb.append("KOAREA.A_TERM_ID ");
//
//        sb.append("FROM ");
//        //CWK2-0136SI3 修正開始
//        sb.append(useSchemaName);
//        //CWK2-0136SI3 修正終了
//        sb.append("E_KEIHO KEIHO, ");
//        sb.append("E_KTERM_KOAREA KOAREA, ");
//        sb.append("E_DELY_TERM DELY, ");
//        sb.append("E_SERVER SERVER, ");
//        sb.append("E_TERM TERM ");
//
//        sb.append("WHERE ");
//        sb.append("KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.SMJ + " AND ");
//        sb.append("KEIHO.A_BILL_ID = KOAREA.A_BILL_ID AND ");
//        sb.append("KOAREA.A_TERM_ID = DELY.A_TERM_ID AND ");
//        sb.append("DELY.A_SERVERM_ID = SERVER.A_SERVERM_ID AND ");
//        sb.append("SERVER.A_IP_ADDRESS = ? AND ");
//        sb.append("SERVER.A_SERVER_SBT = '" + ServerSbtConstants.PUBLISHING + "' AND ");
//        sb.append("DELY.A_TERM_ID = TERM.A_TERM_ID AND ");
//        sb.append("TERM.A_KTERM_SBT = " + KTermSbtConstants.PINPOINT + " AND ");
//        sb.append("TERM.A_TERM_POS_CD = " + TermPosCdConstants.INDIVIDUAL + " ");
//
//        sb.append("UNION ");
//
//        // SMJを確認している予備端末を検索する
//        sb.append("SELECT ");
//        //CWK2-0056SI3 修正開始
//        //sb.append(hint + " ");
//        sb.append(SPARE_HINT + " ");
//        //CWK2-0056SI3 修正終了
//        sb.append("KEIHO.A_KEIHO_ID, ");
//        sb.append("KOAREA.A_TERM_ID ");
//
//        sb.append("FROM ");
//        //CWK2-0136SI3 修正開始
//        sb.append(useSchemaName);
//        //CWK2-0136SI3 修正終了
//        sb.append("E_KEIHO KEIHO, ");
//        sb.append("E_KTERM_KOAREA KOAREA, ");
//        sb.append("E_DELY_TERM DELY, ");
//        sb.append("E_SERVER SERVER, ");
//        sb.append("E_TERM TERM, ");
//        sb.append("E_TERM TROUBLE, ");
//        sb.append("E_KNS_KEI_KBN KBN ");
//
//        sb.append("WHERE ");
//        sb.append("KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.SMJ + " AND ");
//        sb.append("KEIHO.A_BILL_ID = KOAREA.A_BILL_ID AND ");
//        sb.append("KOAREA.A_TERM_ID = DELY.A_TERM_ID AND ");
//        sb.append("DELY.A_SERVERM_ID = SERVER.A_SERVERM_ID AND ");
//        sb.append("SERVER.A_IP_ADDRESS = ? AND ");
//        sb.append("SERVER.A_SERVER_SBT = '" + ServerSbtConstants.PUBLISHING + "' AND ");
//        sb.append("DELY.A_TERM_ID = TERM.A_TERM_ID AND ");
//        sb.append("TERM.A_KTERM_SBT = " + KTermSbtConstants.SPARE + " AND ");
//        sb.append("TERM.A_TERM_POS_CD = " + TermPosCdConstants.INDIVIDUAL + " AND ");
//        sb.append("TERM.A_TERM_ID = TROUBLE.A_YOBI_TERM_ID AND ");
//        sb.append("TROUBLE.A_TERM_ID = KBN.A_TERM_ID AND ");
//        sb.append("KBN.A_KANSIP_CD = '" + KansipCdConstants.USINGPATTERN + "' AND ");
//        sb.append("KBN.A_KEIHOU_KBN = " + KeihouKbnConstants.TROUBLE + " AND ");
//        sb.append("KBN.A_KEIHO_KAKUNIN_FLG = " + KeihoKakuninFlgConstants.FLAG_ON + " ");
//
//        sb.append(") ");
//        sb.append("ORDER BY A_KEIHO_ID ");

        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append("A_KEIHO_ID, ");
        sb.append("A_TERM_ID ");
        sb.append("FROM ");
        sb.append("( ");

        // SMJを確認している端末を検索する
        //v2_2-20削除開始
        //sb.append("SELECT ");
        //sb.append(HINT_ALL + " ");
        //
        //sb.append("KEIHO.A_KEIHO_ID, ");
        //sb.append("KOAREA.A_TERM_ID ");
        //
        //sb.append("FROM ");
        //sb.append("E_SERVER SERVER, ");
        //sb.append("E_DELY_TERM DELY, ");
        //sb.append("E_KTERM_KOAREA KOAREA, ");
        //sb.append("E_TERM TERM, ");
        //sb.append(useSchemaName);
        //sb.append("E_KEIHO KEIHO, ");
        //sb.append("E_SOTI SOTI, ");
        //sb.append("E_SISNKAI SISN, ");
        //sb.append("E_SINSETU_KANSI SKANSI ");
        //
        //sb.append("WHERE ");
        //sb.append("KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.SMJ + " AND ");
        //sb.append("KEIHO.A_BILL_ID = KOAREA.A_BILL_ID AND ");
        //sb.append("KEIHO.A_SOTI_ID = SOTI.A_SOTI_ID AND ");
        //sb.append("KOAREA.A_BILL_ID = SOTI.A_BILL_ID AND ");
        //sb.append("KOAREA.A_TERM_ID = DELY.A_TERM_ID AND ");
        //sb.append("DELY.A_SERVERM_ID = SERVER.A_SERVERM_ID AND ");
        //sb.append("SERVER.A_IP_ADDRESS = ? AND ");
        //sb.append("SERVER.A_SERVER_SBT = '" + ServerSbtConstants.PUBLISHING + "' AND ");
        //sb.append("DELY.A_TERM_ID = TERM.A_TERM_ID AND ");
        //sb.append("SKANSI.A_SETTEI_CD = " + SetteiCdConstants.ALL + " AND ");
        //sb.append("SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        //sb.append("SOTI.A_SISNKAI_CD = SISN.A_SISNKAI_CD AND ");
        //sb.append("SISN.A_GYK_FLG = " + GyoukakuFlgConstants.FLAG_OFF + " AND ");
        //sb.append("SISN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //
        //sb.append("UNION ");
        //v2_2-20削除終了

        //CW22-7009 SI 変更開始
        //sb.append("SELECT ");
        //sb.append(HINT_INDIVIDUAL + " ");
        //
        //sb.append("KEIHO.A_KEIHO_ID, ");
        //sb.append("KOAREA.A_TERM_ID ");
        //
        //sb.append("FROM ");
        ////v2_2-20追加開始
        //sb.append("(");
        //sb.append(useSchemaName);
        //sb.append("E_KEIHO LEFT JOIN E_SINSETU_KANSIS22 ");
        //sb.append("ON E_SINSETU_KANSIS22.A_SOTI_ID = ");
        //sb.append(useSchemaName);
        //sb.append("E_KEIHO.A_SOTI_ID), ");
        ////v2_2-20追加終了
        //sb.append("E_SERVER SERVER, ");
        //sb.append("E_DELY_TERM DELY, ");
        //sb.append("E_KTERM_KOAREA KOAREA, ");
        //sb.append(useSchemaName);
        //sb.append("E_KEIHO KEIHO, ");
        //sb.append("E_SOTI SOTI, ");
        //sb.append("E_TERM TERM, ");
        ////v2_2-20変更行
        ////sb.append("E_SINSETU_KANSI SKANSI, ");
        //sb.append("E_SINSETU_KANSIS22 SKANSI, ");
        //sb.append("E_SISNKAI SISN ");
        //
        //sb.append("WHERE ");
        //sb.append("KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.SMJ + " AND ");
        //sb.append("KEIHO.A_BILL_ID = KOAREA.A_BILL_ID AND ");
        //sb.append("KEIHO.A_SOTI_ID = SOTI.A_SOTI_ID AND ");
        //sb.append("KOAREA.A_BILL_ID = SOTI.A_BILL_ID AND ");
        //sb.append("KOAREA.A_TERM_ID = DELY.A_TERM_ID AND ");
        //sb.append("DELY.A_SERVERM_ID = SERVER.A_SERVERM_ID AND ");
        //sb.append("SERVER.A_IP_ADDRESS = ? AND ");
        //sb.append("SERVER.A_SERVER_SBT = '" + ServerSbtConstants.PUBLISHING + "' AND ");
        //sb.append("DELY.A_TERM_ID = TERM.A_TERM_ID AND ");
        //sb.append("SKANSI.A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + " AND ");
        //sb.append("SKANSI.A_BILL_ID = KOAREA.A_BILL_ID AND ");
        //sb.append("SKANSI.A_SOTI_ID = SOTI.A_SOTI_ID AND ");
        //sb.append("SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        //sb.append("SOTI.A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_ON + " AND ");
        //sb.append("SOTI.A_SISNKAI_CD = SISN.A_SISNKAI_CD AND ");
        //sb.append("SISN.A_GYK_FLG = " + GyoukakuFlgConstants.FLAG_OFF + " AND ");
        ////v2_2-20変更行
        ////sb.append("SISN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //sb.append("SISN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        ////v2_2-20追加開始
        //sb.append("SKANSI.A_BILL_ID IS NULL ");
        ////v2_2-20追加終了
        //
        //sb.append("UNION ");
        //
        //sb.append("SELECT ");
        //sb.append(HINT_SOTI + " ");
        //
        //sb.append("KEIHO.A_KEIHO_ID, ");
        //sb.append("KOAREA.A_TERM_ID ");
        //
        //sb.append("FROM ");
        //sb.append("E_SERVER SERVER, ");
        //sb.append("E_DELY_TERM DELY, ");
        //sb.append("E_KTERM_KOAREA KOAREA, ");
        //sb.append(useSchemaName);
        //sb.append("E_KEIHO KEIHO, ");
        //sb.append("E_SOTI SOTI, ");
        //sb.append("E_TERM TERM, ");
        //sb.append("E_SISNKAI SISN ");
        //
        //
        //sb.append("WHERE ");
        //sb.append("KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.SMJ + " AND ");
        //sb.append("KEIHO.A_BILL_ID = KOAREA.A_BILL_ID AND ");
        //sb.append("KEIHO.A_SOTI_ID = SOTI.A_SOTI_ID AND ");
        //sb.append("KOAREA.A_BILL_ID = SOTI.A_BILL_ID AND ");
        //sb.append("KOAREA.A_TERM_ID = DELY.A_TERM_ID AND ");
        //sb.append("DELY.A_SERVERM_ID = SERVER.A_SERVERM_ID AND ");
        //sb.append("SERVER.A_IP_ADDRESS = ? AND ");
        //sb.append("SERVER.A_SERVER_SBT = '" + ServerSbtConstants.PUBLISHING + "' AND ");
        //sb.append("DELY.A_TERM_ID = TERM.A_TERM_ID AND ");
        //sb.append("SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        //sb.append("SOTI.A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_OFF + " AND ");
        //sb.append("SOTI.A_SISNKAI_CD = SISN.A_SISNKAI_CD AND ");
        //sb.append("SISN.A_GYK_FLG = " + GyoukakuFlgConstants.FLAG_OFF + " AND ");
        //sb.append("SISN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //
        //sb.append(") ");
        //sb.append("ORDER BY A_KEIHO_ID ");

        sb.append("SELECT ");
        sb.append(HINT_INDIVIDUAL + " ");

        sb.append("KEIHO.A_KEIHO_ID, ");
        sb.append("KOAREA.A_TERM_ID ");

        sb.append("FROM ");
        sb.append("E_SERVER SERVER, ");
        // CWIII-0561SI 追加行
        sb.append(useSchemaName);
        sb.append("E_DELY_TERM DELY, ");
        // CWIII-0561SI 追加行
        sb.append(useSchemaName);
        sb.append("E_TERM TERM, ");
        sb.append("E_SISNKAI SISN, ");
        // CWIII-0561SI 追加行
        sb.append(useSchemaName);
        sb.append("E_KTERM_KOAREA KOAREA, ");
        sb.append(useSchemaName);
        sb.append("E_SOTI SOTI, ");
        sb.append("( SELECT ");
        sb.append(HINT_KEIHO + " ");
        sb.append("KEIHO.A_KEIHO_ID,");
        sb.append("KEIHO.A_BILL_ID,");
        sb.append("KEIHO.A_SOTI_ID ");
        sb.append("FROM ");
        //CW22-0340追加行
        sb.append(useSchemaName);
        sb.append("E_KEIHO KEIHO ");
        sb.append("WHERE ");
        sb.append("KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.SMJ + " AND ");
        sb.append("NOT EXISTS ");
        sb.append("( SELECT ");
        sb.append(HINT_SINSETU + " ");
        sb.append("'X' ");
        sb.append("FROM ");
        // CWIII-0561SI 追加行
        sb.append(useSchemaName);
        sb.append("E_SINSETU_KANSIS22 SKANSI ");
        sb.append("WHERE ");
        sb.append("SKANSI.A_SOTI_ID = KEIHO.A_SOTI_ID AND ");
        sb.append("SKANSI.A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + " )");
        sb.append(" ) KEIHO ");

        sb.append("WHERE ");
        sb.append("KEIHO.A_BILL_ID = SOTI.A_BILL_ID AND ");
        sb.append("KEIHO.A_SOTI_ID = SOTI.A_SOTI_ID AND ");
        sb.append("KOAREA.A_BILL_ID = SOTI.A_BILL_ID AND ");
        sb.append("KOAREA.A_TERM_ID = DELY.A_TERM_ID AND ");
        sb.append("DELY.A_SERVERM_ID = SERVER.A_SERVERM_ID AND ");
        sb.append("SERVER.A_IP_ADDRESS = ? AND ");
        sb.append("SERVER.A_SERVER_SBT = '" + ServerSbtConstants.PUBLISHING + "' AND ");
        sb.append("DELY.A_TERM_ID = TERM.A_TERM_ID AND ");
        sb.append("SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("SOTI.A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_ON + " AND ");
        sb.append("SOTI.A_SISNKAI_CD = SISN.A_SISNKAI_CD AND ");
        sb.append("SISN.A_GYK_FLG = " + GyoukakuFlgConstants.FLAG_OFF + " AND ");
        sb.append("SISN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("UNION ");

        sb.append("SELECT ");
        sb.append(HINT_SOTI + " ");

        sb.append("KEIHO.A_KEIHO_ID, ");
        sb.append("KOAREA.A_TERM_ID ");

        sb.append("FROM ");
        sb.append("E_SERVER SERVER, ");
        // CWIII-0561SI 追加行
        sb.append(useSchemaName);
        sb.append("E_DELY_TERM DELY, ");
        // CWIII-0561SI 追加行
        sb.append(useSchemaName);
        sb.append("E_KTERM_KOAREA KOAREA, ");
        sb.append(useSchemaName);
        sb.append("E_KEIHO KEIHO, ");
        //CW22-0340追加行
        sb.append(useSchemaName);
        sb.append("E_SOTI SOTI, ");
        // CWIII-0561SI 追加行
        sb.append(useSchemaName);
        sb.append("E_TERM TERM, ");
        sb.append("E_SISNKAI SISN ");

        sb.append("WHERE ");
        sb.append("KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.SMJ + " AND ");
        sb.append("KEIHO.A_BILL_ID = KOAREA.A_BILL_ID AND ");
        sb.append("KEIHO.A_SOTI_ID = SOTI.A_SOTI_ID AND ");
        sb.append("KOAREA.A_BILL_ID = SOTI.A_BILL_ID AND ");
        sb.append("KOAREA.A_TERM_ID = DELY.A_TERM_ID AND ");
        sb.append("DELY.A_SERVERM_ID = SERVER.A_SERVERM_ID AND ");
        sb.append("SERVER.A_IP_ADDRESS = ? AND ");
        sb.append("SERVER.A_SERVER_SBT = '" + ServerSbtConstants.PUBLISHING + "' AND ");
        sb.append("DELY.A_TERM_ID = TERM.A_TERM_ID AND ");
        sb.append("SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("SOTI.A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_OFF + " AND ");
        sb.append("SOTI.A_SISNKAI_CD = SISN.A_SISNKAI_CD AND ");
        sb.append("SISN.A_GYK_FLG = " + GyoukakuFlgConstants.FLAG_OFF + " AND ");
        sb.append("SISN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append(") ");
        sb.append("ORDER BY A_KEIHO_ID ");
        //CW22-7009 SI変更終了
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

        int index = 1;
        ps.setString(index++, AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
        ps.setString(index++, AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
        //v2_2-20削除開始
        //ps.setString(index++, AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
        //v2_2-20削除終了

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
            TerminalBO bo = new TerminalBO();
            bo.setTermId(rs.getString("A_TERM_ID"));
            list.add(bo);

            if (MHH.isDebug()) {
                MHH.debug("自配信内最優先度端末＝" + bo.getTermId());
                //v2_2-20追加行
                MHH.debug("警報ID＝" + rs.getString("A_KEIHO_ID"));
            }
        }
        return list;
    }

}

/*
 * $Log: SelectFirstLoadTerminalDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */