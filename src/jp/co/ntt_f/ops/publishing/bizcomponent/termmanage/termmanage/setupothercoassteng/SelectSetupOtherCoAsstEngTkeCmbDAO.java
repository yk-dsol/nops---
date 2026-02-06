package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupothercoassteng;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.MoktkiKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
// CWIII-0657 行修正
//import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupothercoassteng.SetupOtherCoAsstEngBO;

/**
 * <p>[概 要] 通常運用時のエンジン検索用コンボボックス取得DAOクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/08/14 CWK2-0040MA 対応。<br>
 *            2006/09/28 CWK2-0137MA 対応。<br>
 *            2017/01/23 CWIII-0657 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 上田 直樹
 * @author 2006/08/14 瀧宮 善正 CWK2-0040MA 故障対応
 * @author 2006/09/19 上間 祐芳 CWK2-0137MA 故障対応 
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 */
public final class SelectSetupOtherCoAsstEngTkeCmbDAO extends AbstractDblinkSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_OTHER_CO_ASST_ENG_TKE_CMB_DAO";

    /**
     * ヒント句(SELECT)です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SelectSetupOtherCoAsstEngTkeCmbDAO");

    //CWK2-0040MA 追加開始
    /**
     * ヒント句(SELECT)です。
     */
    private static final String HINT_CMB =
        DBUtil.createSelHint("USE_NL(SOTI UNTEN SITEN EIGYO SC BILL) USE_CONCAT INDEX(SOTI E_SOTI_N19)"
               + " INDEX(UNTEN E_UNTEN_TM_P) INDEX(SITEN E_SITEN_N1) INDEX(EIGYO E_EIGYO_N1) INDEX(SC E_SC_N1)"
               + " INDEX(BILL E_KIKIBILL_N1)", "SelectSetupOtherCoAsstEngTkeCmbDAO");

    /**
     * ヒント句(SELECT)です。
     */
    private static final String HINT_CMB2 =
        DBUtil.createSelHint("INDEX(KOAREA E_OK_KOAREA_N1)", "SelectSetupOtherCoAsstEngTkeCmbDAO");

    /**
     * ヒント句(SELECT)です。
     */
    private static final String HINT_CMB3 =
        DBUtil.createSelHint("INDEX(BILLTREE E_BILL_TREE_N2) INDEX(KOAREA E_OK_KOAREA_N1) USE_NL(BILLTREE)",
                "SelectSetupOtherCoAsstEngTkeCmbDAO");
    //CWK2-0040MA 追加終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupOtherCoAsstEngTkeCmbDAO.class);

    /**
     * 画面で選択されたコンボを示すフラグです。
     */
    private int cmbFlg = NullValueConstants.INT_NULL;

   /**
    * <p>[概 要] コンストラクタです。 </p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param userId ユーザＩＤ
    */
    public SelectSetupOtherCoAsstEngTkeCmbDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {

        //BOを取得
        SetupOtherCoAsstEngBO bo = (SetupOtherCoAsstEngBO)ibo;
        StringBuffer sb = new StringBuffer();
        //コンボフラグを設定
        cmbFlg = bo.getCmbFlg();

//        sb.append("SELECT DISTINCT ");
//        sb.append(HINT);
//        if (cmbFlg == SetteiCdConstants.BLOC) {
//            // ブロック支店コンボ情報の取得
//            sb.append("  ALLSOTI.A_SITEN_CD ");
//            sb.append(" ,ALLSOTI.A_SITEN_NM ");
//        } else if (cmbFlg == SetteiCdConstants.REGION) {
//            // 県域支店コンボ情報の取得
//            sb.append("  ALLSOTI.A_EIGYO_CD ");
//            sb.append(" ,ALLSOTI.A_EIGYO_NM ");
//        } else if (cmbFlg == SetteiCdConstants.SC) {
//            // サービスセンタコンボ情報の取得
//            sb.append("  ALLSOTI.A_SC_CD ");
//            sb.append(" ,ALLSOTI.A_SC_NM ");
//        } else if (cmbFlg == SetteiCdConstants.BUILDING) {
//            // ビルコンボ情報の取得
//            sb.append("  ALLSOTI.A_BILL_ID ");
//            sb.append(" ,ALLSOTI.A_BILL_NM ");
//        }
//        sb.append("FROM(");
//
//        if (bo.getCheckOpcSbt() == bo.getOpcSbtCd()
//                || bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) {
//            sb.append("    SELECT ");
//            sb.append("     SOTI.A_SITEN_CD ");
//            sb.append("    ,SITEN.A_SITEN_NM ");
//            sb.append("    ,SOTI.A_EIGYO_CD ");
//            sb.append("    ,EIGYO.A_EIGYO_NM ");
//            sb.append("    ,SOTI.A_SC_CD ");
//            sb.append("    ,SC.A_SC_NM ");
//            sb.append("    ,SOTI.A_BILL_ID ");
//            sb.append("    ,BILL.A_BILL_NM ");
//            sb.append("    FROM ");
//            sb.append("    E_SOTI SOTI ");
//            sb.append("    INNER JOIN E_UNTEN_TM UNTEN ");
//            sb.append("    ON SOTI.A_BILL_ID = UNTEN.A_BILL_ID ");
//            sb.append("    AND SOTI.A_SOTI_ID = UNTEN.A_SOTI_ID ");
//            sb.append("    AND UNTEN.A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.ENGINE + "' ");
//            sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            sb.append("    AND SOTI.A_SISNKAI_CD = ? ");
//
//            sb.append("    INNER JOIN ( ");
//            sb.append("        SELECT ");
//            sb.append("         KOAREA.A_SITEN_CD ");
//            sb.append("         ,KOAREA.A_EIGYO_CD ");
//            sb.append("         ,KOAREA.A_SC_CD ");
//            sb.append("         ,KOAREA.A_BILL_ID ");
//            sb.append("        FROM E_OK_KOAREA KOAREA ");
//            sb.append("        WHERE ");
//            sb.append("        KOAREA.A_TERM_ID = ? ");
//            sb.append("        UNION ");
//            sb.append("        SELECT ");
//            sb.append("         BILLTREE.A_SITEN_KO_CD ");
//            sb.append("         ,BILLTREE.A_EIGYO_KO_CD ");
//            sb.append("         ,BILLTREE.A_SC_KO_CD ");
//            sb.append("         ,BILLTREE.A_BILL_OYA_ID ");
//            sb.append("        FROM E_BILL_TREE BILLTREE ");
//            sb.append("        INNER JOIN E_OK_KOAREA KOAREA ");
//            sb.append("        ON KOAREA.A_TERM_ID = ? ");
//            sb.append("        AND BILLTREE.A_SITEN_KO_CD = KOAREA.A_SITEN_CD ");
//            sb.append("        AND BILLTREE.A_EIGYO_KO_CD = KOAREA.A_EIGYO_CD ");
//            sb.append("        AND BILLTREE.A_SC_KO_CD = KOAREA.A_SC_CD ");
//            sb.append("        AND BILLTREE.A_BILL_KO_ID = KOAREA.A_BILL_ID ");
//            sb.append("        AND BILLTREE.A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " ");
//            sb.append("        AND BILLTREE.A_BILL_OYA_ID <> KOAREA.A_BILL_ID ) ALLBILL ");
//            sb.append("    ON SOTI.A_SITEN_CD = ALLBILL.A_SITEN_CD ");
//            sb.append("    AND SOTI.A_EIGYO_CD = ALLBILL.A_EIGYO_CD ");
//            sb.append("    AND SOTI.A_SC_CD = ALLBILL.A_SC_CD ");
//            sb.append("    AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//
//            sb.append("    INNER JOIN E_SITEN SITEN ");
//            sb.append("    ON SITEN.A_SITEN_CD = SOTI.A_SITEN_CD ");
//            sb.append("    AND SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            // ブロック支店を絞り込む
//            if (cmbFlg == SetteiCdConstants.REGION
//                    || cmbFlg == SetteiCdConstants.SC || cmbFlg == SetteiCdConstants.BUILDING) {
//                sb.append("    AND SITEN.A_SITEN_CD = ? ");
//            }
//            sb.append("    AND SITEN.A_OPSSBT_CD = ? ");
//
//            sb.append("    INNER JOIN E_EIGYO EIGYO ");
//            sb.append("    ON EIGYO.A_EIGYO_CD = SOTI.A_EIGYO_CD ");
//            sb.append("    AND EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            // 県域支店を絞り込む
//            if (cmbFlg == SetteiCdConstants.SC || cmbFlg == SetteiCdConstants.BUILDING) {
//                sb.append("    AND EIGYO.A_EIGYO_CD = ? ");
//            }
//
//            sb.append("    INNER JOIN E_SC SC ");
//            sb.append("    ON SC.A_SC_CD = SOTI.A_SC_CD ");
//            sb.append("    AND SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            // サービスセンタを絞り込む
//            if (cmbFlg == SetteiCdConstants.BUILDING) {
//                sb.append("    AND SC.A_SC_CD = ? ");
//            }
//
//            sb.append("    INNER JOIN E_KIKIBILL BILL ");
//            sb.append("    ON BILL.A_BILL_ID = SOTI.A_BILL_ID ");
//            sb.append("    AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//        }
//
//        if (bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) {
//            sb.append("    UNION ");
//        }
//
//        if (bo.getCheckOpcSbt()
//                == (bo.getOpcSbtCd() == OpsSbtCdConstants.EAST
//                 ? OpsSbtCdConstants.WEST
//                 : OpsSbtCdConstants.EAST)
//                || bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) {
//            sb.append("    SELECT ");
//            sb.append("     SOTI.A_SITEN_CD ");
//            sb.append("    ,SITEN.A_SITEN_NM ");
//            sb.append("    ,SOTI.A_EIGYO_CD ");
//            sb.append("    ,EIGYO.A_EIGYO_NM ");
//            sb.append("    ,SOTI.A_SC_CD ");
//            sb.append("    ,SC.A_SC_NM ");
//            sb.append("    ,SOTI.A_BILL_ID ");
//            sb.append("    ,BILL.A_BILL_NM ");
//            sb.append("    FROM ");
//            sb.append("    E_SOTI" + getDblinkName() + " SOTI ");
//            sb.append("    INNER JOIN E_UNTEN_TM" + getDblinkName() + " UNTEN ");
//            sb.append("    ON SOTI.A_BILL_ID = UNTEN.A_BILL_ID ");
//            sb.append("    AND SOTI.A_SOTI_ID = UNTEN.A_SOTI_ID ");
//            sb.append("    AND UNTEN.A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.ENGINE + "' ");
//            sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            sb.append("    AND SOTI.A_SISNKAI_CD = ? ");
//
//            sb.append("    INNER JOIN ( ");
//            sb.append("        SELECT ");
//            sb.append("         KOAREA.A_SITEN_CD ");
//            sb.append("         ,KOAREA.A_EIGYO_CD ");
//            sb.append("         ,KOAREA.A_SC_CD ");
//            sb.append("         ,KOAREA.A_BILL_ID ");
//            sb.append("        FROM E_OK_KOAREA KOAREA ");
//            sb.append("        WHERE ");
//            sb.append("        KOAREA.A_TERM_ID = ? ");
//            sb.append("        UNION ");
//            sb.append("        SELECT ");
//            sb.append("         BILLTREE.A_SITEN_KO_CD ");
//            sb.append("         ,BILLTREE.A_EIGYO_KO_CD ");
//            sb.append("         ,BILLTREE.A_SC_KO_CD ");
//            sb.append("         ,BILLTREE.A_BILL_OYA_ID ");
//            sb.append("        FROM E_BILL_TREE" + getDblinkName() + " BILLTREE ");
//            sb.append("        INNER JOIN E_OK_KOAREA KOAREA ");
//            sb.append("        ON KOAREA.A_TERM_ID = ? ");
//            sb.append("        AND BILLTREE.A_SITEN_KO_CD = KOAREA.A_SITEN_CD ");
//            sb.append("        AND BILLTREE.A_EIGYO_KO_CD = KOAREA.A_EIGYO_CD ");
//            sb.append("        AND BILLTREE.A_SC_KO_CD = KOAREA.A_SC_CD ");
//            sb.append("        AND BILLTREE.A_BILL_KO_ID = KOAREA.A_BILL_ID ");
//            sb.append("        AND BILLTREE.A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " ");
//            sb.append("        AND BILLTREE.A_BILL_OYA_ID <> KOAREA.A_BILL_ID ) ALLBILL ");
//            sb.append("    ON SOTI.A_SITEN_CD = ALLBILL.A_SITEN_CD ");
//            sb.append("    AND SOTI.A_EIGYO_CD = ALLBILL.A_EIGYO_CD ");
//            sb.append("    AND SOTI.A_SC_CD = ALLBILL.A_SC_CD ");
//            sb.append("    AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
//
//            sb.append("    INNER JOIN E_SITEN SITEN ");
//            sb.append("    ON SITEN.A_SITEN_CD = SOTI.A_SITEN_CD ");
//            sb.append("    AND SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            // ブロック支店を絞り込む
//            if (cmbFlg == SetteiCdConstants.REGION
//                    || cmbFlg == SetteiCdConstants.SC || cmbFlg == SetteiCdConstants.BUILDING) {
//                sb.append("    AND SITEN.A_SITEN_CD = ? ");
//            }
//            sb.append("    AND SITEN.A_OPSSBT_CD = ? ");
//
//            sb.append("    INNER JOIN E_EIGYO EIGYO ");
//            sb.append("    ON EIGYO.A_EIGYO_CD = SOTI.A_EIGYO_CD ");
//            sb.append("    AND EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            // 県域支店を絞り込む
//            if (cmbFlg == SetteiCdConstants.SC || cmbFlg == SetteiCdConstants.BUILDING) {
//                sb.append("    AND EIGYO.A_EIGYO_CD = ? ");
//            }
//
//            sb.append("    INNER JOIN E_SC SC ");
//            sb.append("    ON SC.A_SC_CD = SOTI.A_SC_CD ");
//            sb.append("    AND SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//            // サービスセンタを絞り込む
//            if (cmbFlg == SetteiCdConstants.BUILDING) {
//                sb.append("    AND SC.A_SC_CD = ? ");
//            }
//
//            sb.append("    INNER JOIN E_KIKIBILL" + getDblinkName() + " BILL ");
//            sb.append("    ON BILL.A_BILL_ID = SOTI.A_BILL_ID ");
//            sb.append("    AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
//        }
//
//        sb.append(") ALLSOTI ");
//        sb.append("ORDER BY ");
//        if (cmbFlg == SetteiCdConstants.BLOC) {
//            // ブロック支店CDでソート
//            sb.append("  ALLSOTI.A_SITEN_CD ASC ");
//        } else if (cmbFlg == SetteiCdConstants.REGION) {
//            // 県域支店CDでソート
//            sb.append("  ALLSOTI.A_EIGYO_CD ASC ");
//        } else if (cmbFlg == SetteiCdConstants.SC) {
//            // サービスセンタCDでソート
//            sb.append("  ALLSOTI.A_SC_CD ASC ");
//        } else if (cmbFlg == SetteiCdConstants.BUILDING) {
//            // ビルIDでソート
//            sb.append("  ALLSOTI.A_BILL_ID ASC ");
//        }

        sb.append("SELECT DISTINCT ");
        sb.append(HINT);
        if (cmbFlg == SetteiCdConstants.BLOC) {
            // ブロック支店コンボ情報の取得
            sb.append("ST.A_SITEN_CD, ");
            sb.append("ST.A_SITEN_NM ");
        } else if (cmbFlg == SetteiCdConstants.REGION) {
            // 県域支店コンボ情報の取得
            sb.append("ST.A_EIGYO_CD, ");
            sb.append("ST.A_EIGYO_NM ");
        } else if (cmbFlg == SetteiCdConstants.SC) {
            // サービスセンタコンボ情報の取得
            sb.append("ST.A_SC_CD, ");
            sb.append("ST.A_SC_NM ");
        } else if (cmbFlg == SetteiCdConstants.BUILDING) {
            // ビルコンボ情報の取得
            sb.append("ST.A_BILL_ID, ");
            sb.append("ST.A_BILL_NM ");
        }
        sb.append("FROM ( ");
        if (bo.getCheckOpcSbt() == bo.getOpcSbtCd()
                || bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) {

            sb.append("SELECT ");
            sb.append(HINT_CMB);
            sb.append("SOTI.A_SITEN_CD, ");
            sb.append("SITEN.A_SITEN_NM, ");
            sb.append("SOTI.A_EIGYO_CD, ");
            sb.append("EIGYO.A_EIGYO_NM, ");
            sb.append("SOTI.A_SC_CD, ");
            sb.append("SC.A_SC_NM, ");
            sb.append("SOTI.A_BILL_ID, ");
            sb.append("BILL.A_BILL_NM ");
            sb.append("FROM ");
            sb.append("E_SOTI SOTI,  ");
            sb.append("E_UNTEN_TM UNTEN, ");
            sb.append("E_KIKIBILL BILL, ");
            sb.append("E_SITEN SITEN, ");
            sb.append("E_EIGYO EIGYO, ");
            sb.append("E_SC SC ");

            sb.append("WHERE ");
            sb.append("SOTI.A_SISNKAI_CD = ? AND ");
            sb.append("SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
            sb.append("SOTI.A_BILL_ID = UNTEN.A_BILL_ID AND ");
            sb.append("SOTI.A_SOTI_ID = UNTEN.A_SOTI_ID AND ");
            sb.append("UNTEN.A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.ENGINE + "' AND ");
            sb.append("SITEN.A_SITEN_CD = BILL.A_SITEN_CD AND ");
            sb.append("SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
            sb.append("SITEN.A_OPSSBT_CD = ? AND ");
            // ブロック支店を絞り込む
            if (cmbFlg == SetteiCdConstants.REGION
                    || cmbFlg == SetteiCdConstants.SC || cmbFlg == SetteiCdConstants.BUILDING) {
                sb.append("SITEN.A_SITEN_CD = ? AND ");
            }
            sb.append("EIGYO.A_EIGYO_CD = BILL.A_EIGYO_CD AND ");
            sb.append("EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
            // 県域支店を絞り込む
            if (cmbFlg == SetteiCdConstants.SC || cmbFlg == SetteiCdConstants.BUILDING) {
                sb.append("EIGYO.A_EIGYO_CD = ? AND ");
            }
            sb.append("SC.A_SC_CD = BILL.A_SC_CD AND  ");
            sb.append("SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
            // サービスセンタを絞り込む
            if (cmbFlg == SetteiCdConstants.BUILDING) {
                sb.append("SC.A_SC_CD = ? AND ");
            }
            sb.append("BILL.A_BILL_ID = SOTI.A_BILL_ID AND ");
            sb.append("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");

            sb.append("EXISTS ( ");
            sb.append("SELECT 'X' ");
            sb.append("FROM ( ");

            sb.append("SELECT ");
            sb.append(HINT_CMB2);
            sb.append("KOAREA.A_SITEN_CD, ");
            sb.append("KOAREA.A_EIGYO_CD, ");
            sb.append("KOAREA.A_SC_CD, ");
            sb.append("KOAREA.A_BILL_ID ");
            sb.append("FROM ");
            sb.append("E_OK_KOAREA KOAREA ");
            sb.append("WHERE ");
            sb.append("KOAREA.A_TERM_ID = ? ");

            sb.append("UNION ALL ");

            sb.append("SELECT ");
            sb.append(HINT_CMB3);
            sb.append("BILLTREE.A_SITEN_KO_CD, ");
            sb.append("BILLTREE.A_EIGYO_KO_CD, ");
            sb.append("BILLTREE.A_SC_KO_CD, ");
            sb.append("BILLTREE.A_BILL_OYA_ID  ");
            sb.append("FROM ");
            sb.append("E_BILL_TREE BILLTREE, ");
            sb.append("E_OK_KOAREA KOAREA ");

            sb.append("WHERE ");
            sb.append("KOAREA.A_TERM_ID = ? AND ");
            sb.append("BILLTREE.A_SITEN_KO_CD = KOAREA.A_SITEN_CD AND ");
            sb.append("BILLTREE.A_EIGYO_KO_CD = KOAREA.A_EIGYO_CD AND ");
            sb.append("BILLTREE.A_SC_KO_CD = KOAREA.A_SC_CD AND ");
            sb.append("BILLTREE.A_BILL_KO_ID = KOAREA.A_BILL_ID AND ");
            sb.append("BILLTREE.A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " AND ");
            sb.append("BILLTREE.A_BILL_OYA_ID <> KOAREA.A_BILL_ID ");
            sb.append(") AREABILL ");

            sb.append("WHERE ");
            sb.append("SOTI.A_SITEN_CD = AREABILL.A_SITEN_CD AND ");
            sb.append("SOTI.A_EIGYO_CD = AREABILL.A_EIGYO_CD AND ");
            sb.append("SOTI.A_SC_CD = AREABILL.A_SC_CD AND ");
            // CWK2-0137MA 削除行
//            sb.append("SOTI.A_SC_CD = AREABILL.A_SC_CD AND ");
            sb.append("SOTI.A_BILL_ID = AREABILL.A_BILL_ID ");
            sb.append(") ");
        }

        if (bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) {
            sb.append("UNION ALL ");
        }

        if (bo.getCheckOpcSbt() == (bo.getOpcSbtCd() == OpsSbtCdConstants.EAST
             ? OpsSbtCdConstants.WEST
             : OpsSbtCdConstants.EAST)
             || bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) {

            sb.append("SELECT ");
            sb.append(HINT_CMB);
            sb.append("SOTI.A_SITEN_CD, ");
            sb.append("SITEN.A_SITEN_NM, ");
            sb.append("SOTI.A_EIGYO_CD, ");
            sb.append("EIGYO.A_EIGYO_NM, ");
            sb.append("SOTI.A_SC_CD, ");
            sb.append("SC.A_SC_NM, ");
            sb.append("SOTI.A_BILL_ID, ");
            sb.append("BILL.A_BILL_NM ");
            sb.append("FROM ");
            sb.append("E_SOTI" + getDblinkName() + " SOTI,  ");
            sb.append("E_UNTEN_TM" + getDblinkName() + " UNTEN, ");
            sb.append("E_KIKIBILL" + getDblinkName() + " BILL, ");
            sb.append("E_SITEN" + getDblinkName() + " SITEN, ");
            sb.append("E_EIGYO" + getDblinkName() + " EIGYO, ");
            sb.append("E_SC" + getDblinkName() + " SC ");

            sb.append("WHERE ");
            sb.append("SOTI.A_SISNKAI_CD = ? AND ");
            sb.append("SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
            sb.append("SOTI.A_BILL_ID = UNTEN.A_BILL_ID AND ");
            sb.append("SOTI.A_SOTI_ID = UNTEN.A_SOTI_ID AND ");
            sb.append("UNTEN.A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.ENGINE + "' AND ");
            sb.append("SITEN.A_SITEN_CD = BILL.A_SITEN_CD AND ");
            sb.append("SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
            sb.append("SITEN.A_OPSSBT_CD = ? AND ");
            // ブロック支店を絞り込む
            if (cmbFlg == SetteiCdConstants.REGION
                    || cmbFlg == SetteiCdConstants.SC || cmbFlg == SetteiCdConstants.BUILDING) {
                sb.append("SITEN.A_SITEN_CD = ? AND ");
            }
            sb.append("EIGYO.A_EIGYO_CD = BILL.A_EIGYO_CD AND ");
            sb.append("EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
            // 県域支店を絞り込む
            if (cmbFlg == SetteiCdConstants.SC || cmbFlg == SetteiCdConstants.BUILDING) {
                sb.append("EIGYO.A_EIGYO_CD = ? AND ");
            }
            sb.append("SC.A_SC_CD = BILL.A_SC_CD AND  ");
            sb.append("SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
            // サービスセンタを絞り込む
            if (cmbFlg == SetteiCdConstants.BUILDING) {
                sb.append("SC.A_SC_CD = ? AND ");
            }
            sb.append("BILL.A_BILL_ID = SOTI.A_BILL_ID AND ");
            sb.append("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");

            sb.append("EXISTS ( ");
            sb.append("SELECT 'X' ");
            sb.append("FROM ( ");

            sb.append("SELECT ");
            sb.append(HINT_CMB2);
            sb.append("KOAREA.A_SITEN_CD, ");
            sb.append("KOAREA.A_EIGYO_CD, ");
            sb.append("KOAREA.A_SC_CD, ");
            sb.append("KOAREA.A_BILL_ID ");
            sb.append("FROM ");
            sb.append("E_OK_KOAREA" + getDblinkName() + " KOAREA ");
            sb.append("WHERE ");
            sb.append("KOAREA.A_TERM_ID = ? ");

            sb.append("UNION ALL ");

            sb.append("SELECT ");
            sb.append(HINT_CMB3);
            sb.append("BILLTREE.A_SITEN_KO_CD, ");
            sb.append("BILLTREE.A_EIGYO_KO_CD, ");
            sb.append("BILLTREE.A_SC_KO_CD, ");
            sb.append("BILLTREE.A_BILL_OYA_ID  ");
            sb.append("FROM ");
            sb.append("E_BILL_TREE" + getDblinkName() + " BILLTREE, ");
            sb.append("E_OK_KOAREA" + getDblinkName() + " KOAREA ");
            sb.append("WHERE ");
            sb.append("KOAREA.A_TERM_ID = ? AND ");
            sb.append("BILLTREE.A_SITEN_KO_CD = KOAREA.A_SITEN_CD AND ");
            sb.append("BILLTREE.A_EIGYO_KO_CD = KOAREA.A_EIGYO_CD AND ");
            sb.append("BILLTREE.A_SC_KO_CD = KOAREA.A_SC_CD AND ");
            sb.append("BILLTREE.A_BILL_KO_ID = KOAREA.A_BILL_ID AND ");
            sb.append("BILLTREE.A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " AND ");
            sb.append("BILLTREE.A_BILL_OYA_ID <> KOAREA.A_BILL_ID ");
            sb.append(") AREABILL ");

            sb.append("WHERE ");
            sb.append("SOTI.A_SITEN_CD = AREABILL.A_SITEN_CD AND ");
            sb.append("SOTI.A_EIGYO_CD = AREABILL.A_EIGYO_CD AND ");
            sb.append("SOTI.A_SC_CD = AREABILL.A_SC_CD AND ");
            // CWK2-0137MA 削除行
//            sb.append("SOTI.A_SC_CD = AREABILL.A_SC_CD AND ");
            sb.append("SOTI.A_BILL_ID = AREABILL.A_BILL_ID ");
            sb.append(") ");
        }
        sb.append(") ST ");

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

        if (bo.getCheckOpcSbt() == bo.getOpcSbtCd()
                || bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) {
            //CWK2-0040MA 修正開始
//            // 自センタ・両センタ
//            ps.setInt   (index++, bo.getSisnkaiCd());
//            ps.setString(index++, bo.getSelectedTermId());
//            ps.setString(index++, bo.getSelectedTermId());
//            // ブロック支店を絞り込む
//            if (cmbFlg == SetteiCdConstants.REGION
//                    || cmbFlg == SetteiCdConstants.SC || cmbFlg == SetteiCdConstants.BUILDING) {
//                ps.setInt   (index++, bo.getSitenCd());
//            }
//            ps.setInt   (index++, bo.getOpcSbtCd());
//
//            // 県域支店を絞り込む
//            if (cmbFlg == SetteiCdConstants.SC || cmbFlg == SetteiCdConstants.BUILDING) {
//                ps.setInt   (index++, bo.getPrefCd());
//            }
//
//            // サービスセンタを絞り込む
//            if (cmbFlg == SetteiCdConstants.BUILDING) {
//                ps.setInt   (index++, bo.getScCd());
//            }
            ps.setInt(index++, bo.getSisnkaiCd());
            ps.setInt(index++, bo.getOpcSbtCd());
            // ブロック支店を絞り込む
            if (cmbFlg == SetteiCdConstants.REGION
                    || cmbFlg == SetteiCdConstants.SC || cmbFlg == SetteiCdConstants.BUILDING) {
                ps.setInt(index++, bo.getSitenCd());
            }
            // 県域支店を絞り込む
            if (cmbFlg == SetteiCdConstants.SC || cmbFlg == SetteiCdConstants.BUILDING) {
                ps.setInt(index++, bo.getPrefCd());
            }
            // サービスセンタを絞り込む
            if (cmbFlg == SetteiCdConstants.BUILDING) {
                ps.setInt(index++, bo.getScCd());
            }
            ps.setString(index++, bo.getSelectedTermId());
            ps.setString(index++, bo.getSelectedTermId());
            //CWK2-0040MA 修正終了
        }

        if (bo.getCheckOpcSbt()
                   == (bo.getOpcSbtCd() == OpsSbtCdConstants.EAST
                    ? OpsSbtCdConstants.WEST
                    : OpsSbtCdConstants.EAST)
                   || bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) {
            //CWK2-0040MA 修正開始
            // 対向センタ・両センタ
//            ps.setInt   (index++, bo.getSisnkaiCd());
//            ps.setString(index++, bo.getSelectedTermId());
//            ps.setString(index++, bo.getSelectedTermId());
//            // ブロック支店を絞り込む
//            if (cmbFlg == SetteiCdConstants.REGION
//                    || cmbFlg == SetteiCdConstants.SC || cmbFlg == SetteiCdConstants.BUILDING) {
//                ps.setInt   (index++, bo.getSitenCd());
//            }
//            ps.setInt   (index++, (bo.getOpcSbtCd() == OpsSbtCdConstants.EAST
//                                    ? OpsSbtCdConstants.WEST : OpsSbtCdConstants.EAST));
//
//            // 県域支店を絞り込む
//            if (cmbFlg == SetteiCdConstants.SC || cmbFlg == SetteiCdConstants.BUILDING) {
//                ps.setInt   (index++, bo.getPrefCd());
//            }
//
//            // サービスセンタを絞り込む
//            if (cmbFlg == SetteiCdConstants.BUILDING) {
//                ps.setInt   (index++, bo.getScCd());
//            }
            ps.setInt(index++, bo.getSisnkaiCd());
            ps.setInt(index++, (bo.getOpcSbtCd() == OpsSbtCdConstants.EAST
                                ? OpsSbtCdConstants.WEST : OpsSbtCdConstants.EAST));
            // ブロック支店を絞り込む
            if (cmbFlg == SetteiCdConstants.REGION
                    || cmbFlg == SetteiCdConstants.SC || cmbFlg == SetteiCdConstants.BUILDING) {
                ps.setInt(index++, bo.getSitenCd());
            }
            // 県域支店を絞り込む
            if (cmbFlg == SetteiCdConstants.SC || cmbFlg == SetteiCdConstants.BUILDING) {
                ps.setInt(index++, bo.getPrefCd());
            }
            // サービスセンタを絞り込む
            if (cmbFlg == SetteiCdConstants.BUILDING) {
                ps.setInt(index++, bo.getScCd());
            }
            ps.setString(index++, bo.getSelectedTermId());
            ps.setString(index++, bo.getSelectedTermId());
            //CWK2-0040MA 修正終了
        }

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

        if (cmbFlg == SetteiCdConstants.BLOC) {
            // ブロック支店コンボ情報の取得
            while (rs.next()) {
                SetupOtherCoAsstEngBO row = new SetupOtherCoAsstEngBO();
                row.setSitenCd(rs.getInt("A_SITEN_CD"));
                row.setSitenNm(getDispFormat(rs.getString("A_SITEN_NM"), 5));
                list.add(row);
            }
        } else if (cmbFlg == SetteiCdConstants.REGION) {
            // 県域支店コンボ情報の取得
            while (rs.next()) {
                SetupOtherCoAsstEngBO row = new SetupOtherCoAsstEngBO();
                row.setPrefCd(rs.getInt("A_EIGYO_CD"));
                row.setPrefName(getDispFormat(rs.getString("A_EIGYO_NM"), 5));
                list.add(row);
            }
        } else if (cmbFlg == SetteiCdConstants.SC) {
            // サービスセンタコンボ情報の取得
            while (rs.next()) {
                SetupOtherCoAsstEngBO row = new SetupOtherCoAsstEngBO();
                row.setScCd(rs.getInt("A_SC_CD"));
                row.setScNm(getDispFormat(rs.getString("A_SC_NM"), 10));
                list.add(row);
            }
        } else if (cmbFlg == SetteiCdConstants.BUILDING) {
            // ビルコンボ情報の取得
            while (rs.next()) {
                SetupOtherCoAsstEngBO row = new SetupOtherCoAsstEngBO();
                row.setBillId(getDispFormat(rs.getString("A_BILL_ID"), 0));
                row.setBillNm(getDispFormat(rs.getString("A_BILL_NM"), 12));
                list.add(row);
            }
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