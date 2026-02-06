package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupothercoassteng;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
// III-V1-5-1 削除行
////CWK2-0137MA 追加行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupothercoassteng.SetupOtherCoAsstEngBO;
import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.MoktkiKbnCdConstants;
// CWK2-0137MA 削除行
//import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
// CWIII-0657 行修正
//import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;

/**
 * <p>[概 要] エンジン検索処理DAOクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/08/14 CWK2-0040MA 対応。<br>
 *            2006/09/19 CWK2-0137MA 対応。<br>
 *            2017/06/23 III-V1-5-1 変更。<br>
 *            2017/01/23 CWIII-0657 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 平田 幸士
 * @author 2006/08/14 瀧宮 善正 CWK2-0040MA 故障対応
 * @author 2006/09/19 広瀬 直之 CWK2-0137MA
 * @author 2017/06/23 陳 ろ III-V1-5-1 変更
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 */
public final class SelectSetupOtherCoAsstEngSrchDAO extends AbstractDblinkSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_OTHER_CO_ASST_ENG_SRCH_DAO";

    //CWK2-0040MA 修正開始
//    /**
//     * ヒント句(SELECT)です。
//     */
//    private static final String HINT = DBUtil.createSelHint("", "SelectSetupOtherCoAsstEngSrchDAO");

    /**
     * ヒント句(SELECT)です。
     */
    private static final String HINT_SRCH =
        DBUtil.createSelHint("USE_NL(SOTI UNTEN SITEN EIGYO SC BILL MCODE SISN STFOOR) INDEX(SOTI E_SOTI_N17)"
               + " INDEX(UNTEN E_UNTEN_TM_P)  INDEX(SITEN E_SITEN_N1) INDEX(EIGYO E_EIGYO_N1) INDEX(SC E_SC_N1)"
               + " INDEX(BILL E_KIKIBILL_N1)  INDEX(MCODE E_MULTIPURP_CODE_N1) INDEX(SISN E_SISNKAI_N1)"
               + " INDEX(STFOOR E_STFOOR_P)", "SelectSetupOtherCoAsstEngSrchDAO");

    /**
     * ヒント句(SELECT)です。
     */
    private static final String HINT_SRCH2 =
        DBUtil.createSelHint("INDEX(BILLTREE E_BILL_TREE_N1)", "SelectSetupOtherCoAsstEngSrchDAO");

    /**
     * ヒント句(SELECT)です。
     */
    private static final String HINT_SRCH3 =
        DBUtil.createSelHint("INDEX(KOAREA E_OK_KOAREA_N1)", "SelectSetupOtherCoAsstEngSrchDAO");

    /**
     * ヒント句(SELECT)です。
     */
    private static final String HINT_SRCH4 =
        DBUtil.createSelHint("INDEX(BILLTREE E_BILL_TREE_N2) INDEX(KOAREA E_OK_KOAREA_N1) USE_NL(BILLTREE)",
                "SelectSetupOtherCoAsstEngSrchDAO");
    //CWK2-0040MA 修正終了

    /**
     * 監視解除状態フラグ(通常状態)です。
     */
    private static final int MONITOR_CANCL_STS_OFF = 0;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupOtherCoAsstEngSrchDAO.class);

   /**
    * <p>[概 要] コンストラクタです。 </p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param userId ユーザＩＤ
    */
    public SelectSetupOtherCoAsstEngSrchDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/23 III-V1-5-1 変更。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {

        //BOを取得
        SetupOtherCoAsstEngBO bo = (SetupOtherCoAsstEngBO)ibo;
        StringBuffer sb = new StringBuffer();

        // III-V1-5-1 削除開始
        //// CWK2-0137MA 修正開始
        //// データソースコントローラの取得
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //int primaryOpcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        // III-V1-5-1 削除終了

        // III-V1-5-1 変更行
        //boolean sitenOpcPriFlg = (bo.getCheckOpcSbt() == primaryOpcSbtCd);
        boolean sitenOpcPriFlg = (bo.getCheckOpcSbt() == bo.getOpcSbtCd());
        // CWK2-0137MA 修正終了

        //CWK2-0040MA 修正開始
//        sb.append("SELECT ");
//        sb.append(HINT);
//        sb.append("  ALLSOTI.A_SITEN_CD ");
//        sb.append(" ,ALLSOTI.A_SITEN_NM ");
//        sb.append(" ,ALLSOTI.A_EIGYO_CD ");
//        sb.append(" ,ALLSOTI.A_EIGYO_NM ");
//        sb.append(" ,ALLSOTI.A_SC_CD ");
//        sb.append(" ,ALLSOTI.A_SC_NM ");
//        sb.append(" ,ALLSOTI.A_BILL_ID ");
//        sb.append(" ,ALLSOTI.A_BILL_NM ");
//        sb.append(" ,ALLSOTI.A_CODE_PROP_NM ");
//        sb.append(" ,ALLSOTI.A_SOTI_ID ");
//        sb.append(" ,ALLSOTI.A_FLOOR_CD ");
//        sb.append(" ,ALLSOTI.A_FLOOR_NM ");
//        sb.append(" ,ALLSOTI.A_SOT_NM1 ");
//        sb.append(" ,NVL(RTRIM(ALLSOTI.A_SOT_NM2),'-')    A_SOT_NM2");
//        sb.append(" ,ALLSOTI.A_GOKI ");
//        sb.append(" ,ALLSOTI.A_SISNKAI_NM ");
//        sb.append(" ,ALLSOTI.KYOYU_FLG ");
//        sb.append(" ,ALLSOTI.A_KIKI_CD ");
//        sb.append("FROM ( ");
//
//        if (bo.getCheckOpcSbt() == bo.getOpcSbtCd()
//                || bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) {
//
//            sb.append(" SELECT ");
//            sb.append("    SOTI.A_SITEN_CD ");
//            sb.append("   ,SITEN.A_SITEN_NM ");
//            sb.append("   ,SOTI.A_EIGYO_CD ");
//            sb.append("   ,EIGYO.A_EIGYO_NM ");
//            sb.append("   ,SOTI.A_SC_CD ");
//            sb.append("   ,SC.A_SC_NM ");
//            sb.append("   ,SOTI.A_BILL_ID ");
//            sb.append("   ,BILL.A_BILL_NM ");
//            sb.append("   ,MCODE.A_CODE_PROP_NM ");
//            sb.append("   ,SOTI.A_SOTI_ID ");
//            sb.append("   ,SOTI.A_FLOOR_CD ");
//            sb.append("   ,FLOR.A_FLOOR_NM ");
//            sb.append("   ,SOTI.A_SOT_NM1 ");
//            sb.append("   ,SOTI.A_SOT_NM2 ");
//            sb.append("   ,SOTI.A_GOKI ");
//            sb.append("   ,SISN.A_SISNKAI_NM ");
//            sb.append("   ,CASE ");
//            sb.append("       WHEN TREE.A_BILL_OYA_ID IS NULL THEN " + KyoyuFlgConstants.NONE + " ");
//            sb.append("       ELSE " + KyoyuFlgConstants.EXIST + " ");
//            sb.append("   END KYOYU_FLG "); //共有フラグ
//            sb.append("   ,SOTI.A_KIKI_CD ");
//            sb.append("  FROM ");
//                           //監視装置En;
//            sb.append("    E_SOTI SOTI ");
//
//                           //設備運転状態En
//            sb.append("    INNER JOIN E_UNTEN_TM UNTEN ");
//            sb.append("    ON SOTI.A_BILL_ID = UNTEN.A_BILL_ID ");
//            sb.append("    AND  SOTI.A_SOTI_ID = UNTEN.A_SOTI_ID ");
//            sb.append("    AND UNTEN.A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.ENGINE + "' ");
//            sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            sb.append("    AND SOTI.A_SISNKAI_CD = ? ");
//            sb.append("    INNER JOIN ( ");
//            sb.append("        SELECT");
//            sb.append("          KOAREA.A_SITEN_CD ");
//            sb.append("          ,KOAREA.A_EIGYO_CD ");
//            sb.append("          ,KOAREA.A_SC_CD ");
//            sb.append("          ,KOAREA.A_BILL_ID ");
//                               //お客様用個別区域En
//            sb.append("        FROM E_OK_KOAREA KOAREA ");
//            sb.append("        WHERE KOAREA.A_TERM_ID = ? ");
//            sb.append("        UNION ");
//            sb.append("        SELECT ");
//            sb.append("          BILLTREE.A_SITEN_KO_CD ");
//            sb.append("          ,BILLTREE.A_EIGYO_KO_CD ");
//            sb.append("          ,BILLTREE.A_SC_KO_CD ");
//            sb.append("          ,BILLTREE.A_BILL_OYA_ID ");
//                               // ビル階層En
//            sb.append("        FROM E_BILL_TREE BILLTREE ");
//            sb.append("        INNER JOIN E_OK_KOAREA KOAREA ");
//            sb.append("        ON KOAREA.A_TERM_ID = ? ");
//            sb.append("        AND BILLTREE.A_SITEN_KO_CD = KOAREA.A_SITEN_CD ");
//            sb.append("        AND BILLTREE.A_EIGYO_KO_CD = KOAREA.A_EIGYO_CD ");
//            sb.append("        AND BILLTREE.A_SC_KO_CD = KOAREA.A_SC_CD ");
//            sb.append("        AND BILLTREE.A_BILL_KO_ID = KOAREA.A_BILL_ID ");
//            sb.append("        AND BILLTREE.A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " ");
//            sb.append("        AND BILLTREE.A_BILL_OYA_ID <> KOAREA.A_BILL_ID ) ALLBILL ");
//                               // 個別区域外の他社エンジン
//            sb.append("        LEFT JOIN ( ");
//            sb.append("            SELECT DISTINCT");
//            sb.append("               A_BILL_OYA_ID");
//            sb.append("            FROM E_BILL_TREE TREE ");
//            sb.append("            WHERE A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + ") TREE ");
//            sb.append("        ON ALLBILL.A_BILL_ID = TREE.A_BILL_OYA_ID ");
//            sb.append("    ON SOTI.A_SITEN_CD = ALLBILL.A_SITEN_CD ");
//            sb.append("    AND SOTI.A_EIGYO_CD = ALLBILL.A_EIGYO_CD ");
//            sb.append("    AND SOTI.A_SC_CD = ALLBILL.A_SC_CD ");
//            sb.append("    AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//                           // ブロック支店En
//            sb.append("    INNER JOIN E_SITEN SITEN ");
//            sb.append("    ON SITEN.A_SITEN_CD = SOTI.A_SITEN_CD ");
//            sb.append("    AND SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            sb.append("    AND SITEN.A_OPSSBT_CD = ? ");
//                           // 県域支店En
//            sb.append("    INNER JOIN E_EIGYO EIGYO ");
//            sb.append("    ON EIGYO.A_EIGYO_CD = SOTI.A_EIGYO_CD ");
//            sb.append("    AND EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//                           // サービスセンタEn
//            sb.append("    INNER JOIN E_SC SC ");
//            sb.append("    ON SC.A_SC_CD = SOTI.A_SC_CD ");
//            sb.append("    AND SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//                           // ビルEn
//            sb.append("    INNER JOIN E_KIKIBILL BILL ");
//            sb.append("        LEFT JOIN E_MULTIPURP_CODE MCODE ");
//            sb.append("        ON MCODE.A_CODE_PROP = BILL.A_BLRANK_CD ");
//            sb.append("        AND MCODE.A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' ");
//            sb.append("    ON BILL.A_BILL_ID = SOTI.A_BILL_ID ");
//            sb.append("    AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//                           // 設置フロアEn
//            sb.append("    INNER JOIN E_STFOOR FLOR ");
//            sb.append("    ON FLOR.A_FLOOR_CD = SOTI.A_FLOOR_CD ");
//                           // 資産管理会社En
//            sb.append("    INNER JOIN E_SISNKAI SISN ");
//            sb.append("    ON SISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//            sb.append("    AND SISN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//
//            //ブロック支店選択時
//            if (bo.getCmbFlg() == SetteiCdConstants.BLOC) {
//                sb.append("  AND SOTI.A_SITEN_CD = ? ");
//            //県域支店選択時
//            } else if (bo.getCmbFlg() == SetteiCdConstants.REGION) {
//                sb.append("  AND SOTI.A_EIGYO_CD = ? ");
//            //サービスセンタ選択時
//            } else if (bo.getCmbFlg() == SetteiCdConstants.SC) {
//                sb.append("  AND SOTI.A_SC_CD = ? ");
//            //ビル選択時
//            } else if (bo.getCmbFlg() == SetteiCdConstants.BUILDING) {
//                sb.append("  AND SOTI.A_BILL_ID = ? ");
//            }
//        }
//
//        if (bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) {
//            sb.append("  UNION ");
//        }
//
//        if (bo.getCheckOpcSbt()
//                == (bo.getOpcSbtCd() == OpsSbtCdConstants.EAST
//                 ? OpsSbtCdConstants.WEST
//                 : OpsSbtCdConstants.EAST)
//                || bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) {
//            sb.append(" SELECT ");
//            sb.append("    SOTI.A_SITEN_CD ");
//            sb.append("   ,SITEN.A_SITEN_NM ");
//            sb.append("   ,SOTI.A_EIGYO_CD ");
//            sb.append("   ,EIGYO.A_EIGYO_NM ");
//            sb.append("   ,SOTI.A_SC_CD ");
//            sb.append("   ,SC.A_SC_NM ");
//            sb.append("   ,SOTI.A_BILL_ID ");
//            sb.append("   ,BILL.A_BILL_NM ");
//            sb.append("   ,MCODE.A_CODE_PROP_NM ");
//            sb.append("   ,SOTI.A_SOTI_ID ");
//            sb.append("   ,SOTI.A_FLOOR_CD ");
//            sb.append("   ,FLOR.A_FLOOR_NM ");
//            sb.append("   ,SOTI.A_SOT_NM1 ");
//            sb.append("   ,SOTI.A_SOT_NM2 ");
//            sb.append("   ,SOTI.A_GOKI ");
//            sb.append("   ,SISN.A_SISNKAI_NM ");
//            sb.append("   ,CASE ");
//            sb.append("       WHEN TREE.A_BILL_OYA_ID IS NULL THEN " + KyoyuFlgConstants.NONE + " ");
//            sb.append("       ELSE " + KyoyuFlgConstants.EXIST + " ");
//            sb.append("   END KYOYU_FLG "); //共有フラグ
//            sb.append("   ,SOTI.A_KIKI_CD ");
//            sb.append("  FROM ");
//                           //監視装置En;
//            sb.append("    E_SOTI" + getDblinkName() + " SOTI ");
//
//                           //設備運転状態En
//            sb.append("    INNER JOIN E_UNTEN_TM" + getDblinkName() + " UNTEN ");
//            sb.append("    ON SOTI.A_BILL_ID = UNTEN.A_BILL_ID ");
//            sb.append("    AND  SOTI.A_SOTI_ID = UNTEN.A_SOTI_ID ");
//            sb.append("    AND UNTEN.A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.ENGINE + "' ");
//            sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            sb.append("    AND SOTI.A_SISNKAI_CD = ? ");
//            sb.append("    INNER JOIN ( ");
//            sb.append("        SELECT");
//            sb.append("          KOAREA.A_SITEN_CD ");
//            sb.append("          ,KOAREA.A_EIGYO_CD ");
//            sb.append("          ,KOAREA.A_SC_CD ");
//            sb.append("          ,KOAREA.A_BILL_ID ");
//                               //お客様用個別区域En
//            sb.append("        FROM E_OK_KOAREA KOAREA ");
//            sb.append("        WHERE KOAREA.A_TERM_ID = ? ");
//            sb.append("        UNION ");
//            sb.append("        SELECT ");
//            sb.append("          BILLTREE.A_SITEN_KO_CD ");
//            sb.append("          ,BILLTREE.A_EIGYO_KO_CD ");
//            sb.append("          ,BILLTREE.A_SC_KO_CD ");
//            sb.append("          ,BILLTREE.A_BILL_OYA_ID ");
//                               // ビル階層En
//            sb.append("        FROM E_BILL_TREE" + getDblinkName() + " BILLTREE ");
//            sb.append("        INNER JOIN E_OK_KOAREA KOAREA ");
//            sb.append("        ON KOAREA.A_TERM_ID = ? ");
//            sb.append("        AND BILLTREE.A_SITEN_KO_CD = KOAREA.A_SITEN_CD ");
//            sb.append("        AND BILLTREE.A_EIGYO_KO_CD = KOAREA.A_EIGYO_CD ");
//            sb.append("        AND BILLTREE.A_SC_KO_CD = KOAREA.A_SC_CD ");
//            sb.append("        AND BILLTREE.A_BILL_KO_ID = KOAREA.A_BILL_ID ");
//            sb.append("        AND BILLTREE.A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " ");
//            sb.append("        AND BILLTREE.A_BILL_OYA_ID <> KOAREA.A_BILL_ID ) ALLBILL ");
//                               // 個別区域外の他社エンジン
//            sb.append("        LEFT JOIN ( ");
//            sb.append("            SELECT DISTINCT");
//            sb.append("               A_BILL_OYA_ID");
//            sb.append("            FROM E_BILL_TREE" + getDblinkName() + " TREE ");
//            sb.append("            WHERE A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + ") TREE ");
//            sb.append("        ON ALLBILL.A_BILL_ID = TREE.A_BILL_OYA_ID ");
//            sb.append("    ON SOTI.A_SITEN_CD = ALLBILL.A_SITEN_CD ");
//            sb.append("    AND SOTI.A_EIGYO_CD = ALLBILL.A_EIGYO_CD ");
//            sb.append("    AND SOTI.A_SC_CD = ALLBILL.A_SC_CD ");
//            sb.append("    AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//                           // ブロック支店En
//            sb.append("    INNER JOIN E_SITEN SITEN ");
//            sb.append("    ON SITEN.A_SITEN_CD = SOTI.A_SITEN_CD ");
//            sb.append("    AND SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            sb.append("    AND SITEN.A_OPSSBT_CD = ? ");
//                           // 県域支店En
//            sb.append("    INNER JOIN E_EIGYO EIGYO ");
//            sb.append("    ON EIGYO.A_EIGYO_CD = SOTI.A_EIGYO_CD ");
//            sb.append("    AND EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//                           // サービスセンタEn
//            sb.append("    INNER JOIN E_SC SC ");
//            sb.append("    ON SC.A_SC_CD = SOTI.A_SC_CD ");
//            sb.append("    AND SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//                           // ビルEn
//            sb.append("    INNER JOIN E_KIKIBILL" + getDblinkName() + " BILL ");
//            sb.append("        LEFT JOIN E_MULTIPURP_CODE MCODE ");
//            sb.append("        ON MCODE.A_CODE_PROP = BILL.A_BLRANK_CD ");
//            sb.append("        AND MCODE.A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' ");
//            sb.append("    ON BILL.A_BILL_ID = SOTI.A_BILL_ID ");
//            sb.append("    AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//                           // 設置フロアEn
//            sb.append("    INNER JOIN E_STFOOR FLOR ");
//            sb.append("    ON FLOR.A_FLOOR_CD = SOTI.A_FLOOR_CD ");
//                           // 資産管理会社En
//            sb.append("    INNER JOIN E_SISNKAI SISN ");
//            sb.append("    ON SISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
//            sb.append("    AND SISN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//
//            //ブロック支店選択時
//            if (bo.getCmbFlg() == SetteiCdConstants.BLOC) {
//                sb.append("  AND SOTI.A_SITEN_CD = ? ");
//            //県域支店選択時
//            } else if (bo.getCmbFlg() == SetteiCdConstants.REGION) {
//                sb.append("  AND SOTI.A_EIGYO_CD = ? ");
//            //サービスセンタ選択時
//            } else if (bo.getCmbFlg() == SetteiCdConstants.SC) {
//                sb.append("  AND SOTI.A_SC_CD = ? ");
//            //ビル選択時
//            } else if (bo.getCmbFlg() == SetteiCdConstants.BUILDING) {
//                sb.append("  AND SOTI.A_BILL_ID = ? ");
//            }
//        }
//        sb.append(" )ALLSOTI ");
//
//        sb.append("ORDER BY ");
//        sb.append(" ALLSOTI.A_SITEN_CD ASC, ");   //ブロック支店CD    昇順
//        sb.append(" ALLSOTI.A_EIGYO_CD ASC, ");   //県域支店CD        昇順
//        sb.append(" ALLSOTI.A_SC_CD ASC, ");      //サービスセンタCD  昇順
//        sb.append(" ALLSOTI.A_BILL_ID ASC, ");    //ビルID            昇順
//        sb.append(" ALLSOTI.A_FLOOR_CD ASC, ");   //設置フロアCD      昇順
//        sb.append(" ALLSOTI.A_KIKI_CD ASC, ");    //機器品名CD        昇順
//        sb.append(" ALLSOTI.A_GOKI ASC, ");       //号器              昇順
//        sb.append(" ALLSOTI.KYOYU_FLG DESC");     //共有フラグ        降順

        sb.append("SELECT ");
        // CWK2-0137MA 修正開始
        //sb.append(HINT_SRCH);
        sb.append(HINT_SRCH + " ");
        // CWK2-0137MA 修正終了
        sb.append("SOTI.A_SITEN_CD, ");
        sb.append("SITEN.A_SITEN_NM, ");
        sb.append("SOTI.A_EIGYO_CD, ");
        sb.append("EIGYO.A_EIGYO_NM, ");
        sb.append("SOTI.A_SC_CD, ");
        sb.append("SC.A_SC_NM, ");
        sb.append("SOTI.A_BILL_ID, ");
        sb.append("BILL.A_BILL_NM, ");
        sb.append("MCODE.A_CODE_PROP_NM, ");
        sb.append("SOTI.A_SOTI_ID, ");
        sb.append("SOTI.A_FLOOR_CD, ");
        sb.append("FLOR.A_FLOOR_NM, ");
        sb.append("SOTI.A_SOT_NM1, ");
        sb.append("NVL(RTRIM(SOTI.A_SOT_NM2), '-') A_SOT_NM2, ");
        sb.append("SOTI.A_GOKI, ");
        sb.append("SISN.A_SISNKAI_NM, ");
        sb.append("CASE ");
        sb.append("WHEN TREE.A_BILL_OYA_ID IS NULL THEN " + KyoyuFlgConstants.NONE + " ");
        sb.append("ELSE " + KyoyuFlgConstants.EXIST + " END KYOYU_FLG, ");
        sb.append("SOTI.A_KIKI_CD ");
        sb.append("FROM ");
        // CWK2-0137MA 修正開始
        //if (bo.getCheckOpcSbt() == bo.getOpcSbtCd()
        //        || bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) {
        if (sitenOpcPriFlg) {
        // CWK2-0137MA 修正終了
            sb.append("E_SOTI SOTI ");
            sb.append("INNER JOIN E_UNTEN_TM UNTEN ");
            sb.append("ON SOTI.A_BILL_ID = UNTEN.A_BILL_ID AND ");
            sb.append("SOTI.A_SOTI_ID = UNTEN.A_SOTI_ID AND ");
            sb.append("UNTEN.A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.ENGINE + "' ");
            sb.append("INNER JOIN E_SITEN SITEN ");
            sb.append("ON SITEN.A_SITEN_CD = SOTI.A_SITEN_CD AND ");
            // CWK2-0137MA 修正開始
            //sb.append("SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
            sb.append("SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            //sb.append("SITEN.A_OPSSBT_CD = ? ");
            // CWK2-0137MA 修正終了
            sb.append("INNER JOIN E_EIGYO EIGYO ");
            sb.append("ON EIGYO.A_EIGYO_CD = SOTI.A_EIGYO_CD AND ");
            sb.append("EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("INNER JOIN E_SC SC ");
            sb.append("ON SC.A_SC_CD = SOTI.A_SC_CD AND ");
            sb.append("SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("INNER JOIN E_KIKIBILL BILL ");
            sb.append("LEFT JOIN E_MULTIPURP_CODE MCODE ");
            sb.append("ON MCODE.A_CODE_PROP = BILL.A_BLRANK_CD AND ");
            sb.append("MCODE.A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' ");
            sb.append("ON BILL.A_BILL_ID = SOTI.A_BILL_ID AND ");
            sb.append("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("INNER JOIN E_SISNKAI SISN ");
            sb.append("ON SISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD AND ");
            sb.append("SISN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("INNER JOIN E_STFOOR FLOR ");
            sb.append("ON FLOR.A_FLOOR_CD = SOTI.A_FLOOR_CD ");
            sb.append("LEFT JOIN ( ");
            sb.append("SELECT DISTINCT ");
            // CWK2-0137MA 修正開始
            //sb.append(HINT_SRCH2);
            sb.append(HINT_SRCH2 + " ");
            // CWK2-0137MA 修正終了
            sb.append("A_BILL_OYA_ID ");
            sb.append("FROM ");
            sb.append("E_BILL_TREE BILLTREE ");
            sb.append("WHERE ");
            sb.append("A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " ");
            sb.append(") TREE ");
            sb.append("ON TREE.A_BILL_OYA_ID = SOTI.A_BILL_ID ");
            sb.append("WHERE ");
            sb.append("EXISTS ( ");
            sb.append("SELECT ");
            sb.append("'X' ");
            sb.append("FROM ( ");
            sb.append("SELECT ");
            // CWK2-0137MA 修正開始
            //sb.append(HINT_SRCH3);
            sb.append(HINT_SRCH3 + " ");
            // CWK2-0137MA 修正終了
            sb.append("KOAREA.A_SITEN_CD A_SITEN_CD, ");
            sb.append("KOAREA.A_EIGYO_CD A_EIGYO_CD, ");
            sb.append("KOAREA.A_SC_CD A_SC_CD, ");
            sb.append("KOAREA.A_BILL_ID A_BILL_ID ");
            sb.append("FROM ");
            sb.append("E_OK_KOAREA KOAREA ");
            sb.append("WHERE ");
            sb.append("KOAREA.A_TERM_ID = ? ");
            sb.append("UNION ");
            sb.append("SELECT ");
            // CWK2-0137MA 修正開始
            //sb.append(HINT_SRCH4);
            sb.append(HINT_SRCH4 + " ");
            // CWK2-0137MA 修正終了
            sb.append("BILLTREE.A_SITEN_KO_CD A_SITEN_CD, ");
            sb.append("BILLTREE.A_EIGYO_KO_CD A_EIGYO_CD, ");
            sb.append("BILLTREE.A_SC_KO_CD A_SC_CD, ");
            sb.append("BILLTREE.A_BILL_OYA_ID A_BILL_ID ");
            sb.append("FROM ");
            sb.append("E_BILL_TREE BILLTREE, ");
            sb.append("E_OK_KOAREA KOAREA ");
        } else {
            sb.append("E_SOTI" + getDblinkName() + " SOTI ");
            sb.append("INNER JOIN E_UNTEN_TM" + getDblinkName() + " UNTEN ");
            sb.append("ON SOTI.A_BILL_ID = UNTEN.A_BILL_ID AND ");
            sb.append("SOTI.A_SOTI_ID = UNTEN.A_SOTI_ID AND ");
            sb.append("UNTEN.A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.ENGINE + "' ");
            sb.append("INNER JOIN E_SITEN" + getDblinkName() + " SITEN ");
            sb.append("ON SITEN.A_SITEN_CD = SOTI.A_SITEN_CD AND ");
            // CWK2-0137MA 修正開始
            //sb.append("SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
            sb.append("SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            //sb.append("SITEN.A_OPSSBT_CD = ? ");
            // CWK2-0137MA 修正終了
            sb.append("INNER JOIN E_EIGYO" + getDblinkName() + " EIGYO ");
            sb.append("ON EIGYO.A_EIGYO_CD = SOTI.A_EIGYO_CD AND ");
            sb.append("EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("INNER JOIN E_SC" + getDblinkName() + " SC ");
            sb.append("ON SC.A_SC_CD = SOTI.A_SC_CD AND ");
            sb.append("SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("INNER JOIN E_KIKIBILL" + getDblinkName() + " BILL ");
            sb.append("LEFT JOIN E_MULTIPURP_CODE" + getDblinkName() + " MCODE ");
            sb.append("ON MCODE.A_CODE_PROP = BILL.A_BLRANK_CD AND ");
            sb.append("MCODE.A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' ");
            sb.append("ON BILL.A_BILL_ID = SOTI.A_BILL_ID AND ");
            sb.append("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("INNER JOIN E_SISNKAI" + getDblinkName() + " SISN ");
            sb.append("ON SISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD AND ");
            sb.append("SISN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("INNER JOIN E_STFOOR" + getDblinkName() + " FLOR ");
            sb.append("ON FLOR.A_FLOOR_CD = SOTI.A_FLOOR_CD ");
            sb.append("LEFT JOIN ( ");
            sb.append("SELECT DISTINCT ");
            // CWK2-0137MA 修正開始
            //sb.append(HINT_SRCH2);
            sb.append(HINT_SRCH2 + " ");
            // CWK2-0137MA 修正終了
            sb.append("A_BILL_OYA_ID ");
            sb.append("FROM ");
            sb.append("E_BILL_TREE" + getDblinkName() + " BILLTREE ");
            sb.append("WHERE ");
            sb.append("A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " ");
            sb.append(") TREE ");
            sb.append("ON TREE.A_BILL_OYA_ID = SOTI.A_BILL_ID ");
            sb.append("WHERE ");
            sb.append("EXISTS ( ");
            sb.append("SELECT ");
            sb.append("'X' ");
            sb.append("FROM ( ");
            sb.append("SELECT ");
            // CWK2-0137MA 修正開始
            //sb.append(HINT_SRCH3);
            sb.append(HINT_SRCH3 + " ");
            // CWK2-0137MA 修正終了
            sb.append("KOAREA.A_SITEN_CD A_SITEN_CD, ");
            sb.append("KOAREA.A_EIGYO_CD A_EIGYO_CD, ");
            sb.append("KOAREA.A_SC_CD A_SC_CD, ");
            sb.append("KOAREA.A_BILL_ID A_BILL_ID ");
            sb.append("FROM ");
            sb.append("E_OK_KOAREA" + getDblinkName() + " KOAREA ");
            sb.append("WHERE ");
            sb.append("KOAREA.A_TERM_ID = ? ");
            sb.append("UNION ");
            sb.append("SELECT ");
            // CWK2-0137MA 修正開始
            //sb.append(HINT_SRCH4);
            sb.append(HINT_SRCH4 + " ");
            // CWK2-0137MA 修正終了
            sb.append("BILLTREE.A_SITEN_KO_CD A_SITEN_CD, ");
            sb.append("BILLTREE.A_EIGYO_KO_CD A_EIGYO_CD, ");
            sb.append("BILLTREE.A_SC_KO_CD A_SC_CD, ");
            sb.append("BILLTREE.A_BILL_OYA_ID A_BILL_ID ");
            sb.append("FROM ");
            sb.append("E_BILL_TREE" + getDblinkName() + " BILLTREE, ");
            sb.append("E_OK_KOAREA" + getDblinkName() + " KOAREA ");
        }
        sb.append("WHERE ");
        sb.append("KOAREA.A_TERM_ID = ? AND ");
        // CWK2-0137MA 追加開始
        sb.append("BILLTREE.A_SITEN_KO_CD = KOAREA.A_SITEN_CD AND ");
        // CWK2-0137MA 追加終了
        sb.append("BILLTREE.A_EIGYO_KO_CD = KOAREA.A_EIGYO_CD AND ");
        sb.append("BILLTREE.A_SC_KO_CD = KOAREA.A_SC_CD AND ");
        sb.append("BILLTREE.A_BILL_KO_ID = KOAREA.A_BILL_ID AND ");
        sb.append("BILLTREE.A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " AND ");
        sb.append("BILLTREE.A_BILL_OYA_ID <> KOAREA.A_BILL_ID ");
        sb.append(") KOAREA ");
        sb.append("WHERE ");
        sb.append("SOTI.A_SITEN_CD = KOAREA.A_SITEN_CD AND ");
        sb.append("SOTI.A_EIGYO_CD = KOAREA.A_EIGYO_CD AND ");
        sb.append("SOTI.A_SC_CD = KOAREA.A_SC_CD AND ");
        sb.append("SOTI.A_BILL_ID = KOAREA.A_BILL_ID ) AND ");
        sb.append("SOTI.A_SISNKAI_CD = ? AND ");
        sb.append("SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //ブロック支店選択時
        if (bo.getCmbFlg() == SetteiCdConstants.BLOC) {
            sb.append("  AND SOTI.A_SITEN_CD = ? ");
        //県域支店選択時
        } else if (bo.getCmbFlg() == SetteiCdConstants.REGION) {
            sb.append("  AND SOTI.A_EIGYO_CD = ? ");
        //サービスセンタ選択時
        } else if (bo.getCmbFlg() == SetteiCdConstants.SC) {
            sb.append("  AND SOTI.A_SC_CD = ? ");
        //ビル選択時
        } else if (bo.getCmbFlg() == SetteiCdConstants.BUILDING) {
            sb.append("  AND SOTI.A_BILL_ID = ? ");
        }
        sb.append("ORDER BY ");
        sb.append("A_SITEN_CD ASC, ");
        sb.append("A_EIGYO_CD ASC, ");
        sb.append("A_SC_CD ASC, ");
        sb.append("A_BILL_ID ASC, ");
        sb.append("A_FLOOR_CD ASC, ");
        sb.append("A_KIKI_CD ASC, ");
        sb.append("A_GOKI ASC, ");
        sb.append("KYOYU_FLG DESC ");
        //CWK2-^0040MA 修正終了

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

        //BOを取得
        SetupOtherCoAsstEngBO bo = (SetupOtherCoAsstEngBO)ibo;
        int index = 1;

        //CWK2-0040MA 修正開始
//        if (bo.getCheckOpcSbt() == bo.getOpcSbtCd()
//                || bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) {
//            // 自センタ・両センタ
//            ps.setInt   (index++, bo.getSisnkaiCd());
//            ps.setString(index++, bo.getSelectedTermId());
//            ps.setString(index++, bo.getSelectedTermId());
//            ps.setInt   (index++, bo.getOpcSbtCd());
//            //ブロック支店選択時
//            if (bo.getCmbFlg() == SetteiCdConstants.BLOC) {
//                ps.setInt(index++, bo.getSitenCd());
//            //県域支店選択時
//            } else if (bo.getCmbFlg() == SetteiCdConstants.REGION) {
//                ps.setInt(index++, bo.getPrefCd());
//            //サービスセンタ選択時
//            } else if (bo.getCmbFlg() == SetteiCdConstants.SC) {
//                ps.setInt(index++, bo.getScCd());
//            //ビル選択時
//            } else if (bo.getCmbFlg() == SetteiCdConstants.BUILDING) {
//                ps.setString(index++, bo.getBillId());
//            }
//        }
//
//        if (bo.getCheckOpcSbt()
//                   == (bo.getOpcSbtCd() == OpsSbtCdConstants.EAST
//                    ? OpsSbtCdConstants.WEST
//                    : OpsSbtCdConstants.EAST)
//                   || bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) {
//            // 対向センタ・両センタ
//            ps.setInt   (index++, bo.getSisnkaiCd());
//            ps.setString(index++, bo.getSelectedTermId());
//            ps.setString(index++, bo.getSelectedTermId());
//            ps.setInt   (index++, (bo.getOpcSbtCd() == OpsSbtCdConstants.EAST
//                                    ? OpsSbtCdConstants.WEST : OpsSbtCdConstants.EAST));
//            //ブロック支店選択時
//            if (bo.getCmbFlg() == SetteiCdConstants.BLOC) {
//                ps.setInt(index++, bo.getSitenCd());
//            //県域支店選択時
//            } else if (bo.getCmbFlg() == SetteiCdConstants.REGION) {
//                ps.setInt(index++, bo.getPrefCd());
//            //サービスセンタ選択時
//            } else if (bo.getCmbFlg() == SetteiCdConstants.SC) {
//                ps.setInt(index++, bo.getScCd());
//            //ビル選択時
//            } else if (bo.getCmbFlg() == SetteiCdConstants.BUILDING) {
//                ps.setString(index++, bo.getBillId());
//            }
//        }

        // CWK2-0137MA 削除開始
        //ps.setInt(index++, (bo.getOpcSbtCd() == OpsSbtCdConstants.EAST
        //                    ? OpsSbtCdConstants.WEST : OpsSbtCdConstants.EAST));
        // CWK2-0137MA 削除終了
        ps.setString(index++, bo.getSelectedTermId());
        ps.setString(index++, bo.getSelectedTermId());
        ps.setInt(index++, bo.getSisnkaiCd());
        //ブロック支店選択時
        if (bo.getCmbFlg() == SetteiCdConstants.BLOC) {
            ps.setInt(index++, bo.getSitenCd());
        //県域支店選択時
        } else if (bo.getCmbFlg() == SetteiCdConstants.REGION) {
            ps.setInt(index++, bo.getPrefCd());
        //サービスセンタ選択時
        } else if (bo.getCmbFlg() == SetteiCdConstants.SC) {
            ps.setInt(index++, bo.getScCd());
        //ビル選択時
        } else if (bo.getCmbFlg() == SetteiCdConstants.BUILDING) {
            ps.setString(index++, bo.getBillId());
        }
        //CWK2-0040MA 修正終了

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
        String beforeSotiId = "";

        while (rs.next()) {

            SetupOtherCoAsstEngBO row = new SetupOtherCoAsstEngBO();

            if (rs.getString("A_SOTI_ID").equals(beforeSotiId)) {
                // 同一装置IDが存在したら１行飛ばす
                continue;
            }

            beforeSotiId = rs.getString("A_SOTI_ID");

            row.setSotiId(getDispFormat(beforeSotiId, 0));
            row.setSitenCd(rs.getInt("A_SITEN_CD"));
            row.setSitenNm(getDispFormat(rs.getString("A_SITEN_NM"), 5));
            row.setPrefCd(rs.getInt("A_EIGYO_CD"));
            row.setPrefName(getDispFormat(rs.getString("A_EIGYO_NM"), 5));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setScNm(getDispFormat(rs.getString("A_SC_NM"), 10));
            row.setBillId(getDispFormat(rs.getString("A_BILL_ID"), 0));
            row.setBillRank(rs.getString("A_CODE_PROP_NM"));
            row.setBillNm(getDispFormat(rs.getString("A_BILL_NM"), 12));
            row.setKyoyuFlg(rs.getInt("KYOYU_FLG"));
            row.setFloorCd(rs.getInt("A_FLOOR_CD"));
            row.setFloorNm(getDispFormat(rs.getString("A_FLOOR_NM"), 5));
            row.setSotiNameOwnership(getDispFormat(rs.getString("A_SOT_NM1"), 15));
            row.setSotiNameIndividual(rs.getString("A_SOT_NM2"));
            row.setGoki(rs.getInt("A_GOKI"));
            row.setSisnkaiNm(getDispFormat(rs.getString("A_SISNKAI_NM"), 20));
            row.setMonitorCanclSts(MONITOR_CANCL_STS_OFF);
            list.add(row);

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