package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//v3_2-365 追加行
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
//v3_2-365 追加行
import jp.co.ntt_f.ops.common.constants.TokuiFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;

/**
 * <p>[概 要] 自OPC内の警報履歴から通信異常の未確認復旧警報を取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。
 *            2006/07/06 CWK2-0313PT2 対応。
 *            2006/07/27 CWK2-0014MA 対応。
 *            2007/12/19 v3_2-365 変更。
 *            2008/03/31 CW32-0398 SIバグ修正。
 *            2008/08/01 故障番号ID：0000528 対応
 *            2009/11/20 故障番号ID：0000767 対応</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @author 2006/07/06 上間 祐芳 CWK2-0313PT2 バグ修正
 * @author 2006/07/27 瀧宮 善正 CWK2-0014MA バグ修正
 * @author 2007/12/19 山田 直樹 v3_2-365 変更
 * @author 2008/03/31 山田 直樹 CW32-0398 SIバグ修正
 * @author 2008/08/01 井堀 亮佑 故障番号ID：0000528 対応
 * @author 2009/11/20 山田 直樹 故障番号ID：0000767 対応
 * @see AbstractSelectDAO
 */
public final class SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    // 故障管理ID:0000767 変更開始
    ///**
    // * ヒント句です。
    // */
    //private static final String HINT =
    //    // v3_2-365 変更開始
    //    //DBUtil.createSelHint("INDEX(KEIHOR E_KEIHOR_N5)", "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");
    //    // 故障管理ID:0000528 変更開始
    //    // DBUtil.createSelHint("LEADING(KEIHOR) INDEX(KEIHOR E_KEIHOR_N5) INDEX(KAI E_SISNKAI_P)"
    //    //         + "INDEX(JGSH E_SISNJGSH_P) INDEX(SOTI E_SOTI_P) USE_NL(SOTI JGSH KAI SOTITOK KEHOTOK)"
    //    //         , "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");
    //    DBUtil.createSelHint("LEADING(KEIHOR) INDEX(KEIHOR E_KEIHOR_N5) INDEX(KAI E_SISNKAI_P) "
    //        + "INDEX(ST E_TOKUI_N5) INDEX(KT E_TOKUI_N4) "
    //        + "INDEX(JGSH E_SISNJGSH_P) INDEX(SOTI E_SOTI_P) USE_NL(SOTI JGSH KAI ST KT)"
    //        , "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");
    //    // 故障管理ID:0000528 変更終了
    //    // v3_2-365 変更終了
    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("LEADING(KEIHOR) INDEX(KEIHOR E_KEIHOR_N5) INDEX(KAI E_SISNKAI_P) "
                + "INDEX(JGSH E_SISNJGSH_P) INDEX(SOTI E_SOTI_P) USE_NL(SOTI JGSH KAI  ) "
                , "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");

    // 故障管理ID:0000767 変更終了

    /**
     * ヒント句です。（オプション無し）
     */
    private static final String NO_OPTION_HINT =
        DBUtil.createSelHint("", "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");

    // 故障管理ID:0000767 変更開始
    //// v3_2-365 追加開始
    ///**
    // * センタ接続装置検索部のヒント句です。
    // */
    //private static final String CENTER_HINT =
    //    // 故障管理ID:0000528 変更開始
    //    // DBUtil.createSelHint("LEADING(KEIHOR) INDEX(KEIHOR E_KEIHOR_N5) INDEX(KAI E_SISNKAI_P) INDEX(JGSH E_SISNJGSH_P) "
    //    //         + "INDEX(CENTER E_CENTER_DIV_P) USE_NL(CENTER JGSH KAI)", "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");
    //    DBUtil.createSelHint("LEADING(KEIHOR) INDEX(KEIHOR E_KEIHOR_N5) INDEX(KAI E_SISNKAI_P) INDEX(JGSH E_SISNJGSH_P) "
    //        + "INDEX(ST E_TOKUI_N5) INDEX(KT E_TOKUI_N4) " 
    //        + "INDEX(CENTER E_CENTER_DIV_P) USE_NL(CENTER JGSH KAI ST KT)", "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");
    //    // 故障管理ID:0000528 変更終了

    ///**
    // * 転送装置検索部のヒント句です。
    // */
    //private static final String XFER_HINT =
    //    // 故障管理ID:0000528 変更開始
    //    // DBUtil.createSelHint("LEADING(KEIHOR) INDEX(KEIHOR E_KEIHOR_N5) INDEX(KAI E_SISNKAI_P) INDEX(JGSH E_SISNJGSH_P) "
    //    //         + "INDEX(XFER E_XFER_P) USE_NL(XFER JGSH KAI)", "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");
    //    DBUtil.createSelHint("LEADING(KEIHOR) INDEX(KEIHOR E_KEIHOR_N5) INDEX(KAI E_SISNKAI_P) INDEX(JGSH E_SISNJGSH_P) "
    //        + "INDEX(ST E_TOKUI_N5) INDEX(KT E_TOKUI_N4) " 
    //        + "INDEX(XFER E_XFER_P) USE_NL(XFER JGSH KAI ST KT)", "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");
    //    // 故障管理ID:0000528 変更終了

    ///**
    // * 転送装置ユニット検索部のヒント句です。
    // */
    //private static final String XFERUNIT_HINT =
    //    // 故障管理ID:0000528 変更開始
    //    // DBUtil.createSelHint("LEADING(KEIHOR) INDEX(KEIHOR E_KEIHOR_N5) INDEX(KAI E_SISNKAI_P) INDEX(JGSH E_SISNJGSH_P) "
    //    //         + "INDEX(XFERUNIT E_XFERUNIT_P) USE_NL(XFERUNIT JGSH KAI)", "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");
    //    DBUtil.createSelHint("LEADING(KEIHOR) INDEX(KEIHOR E_KEIHOR_N5) INDEX(KAI E_SISNKAI_P) INDEX(JGSH E_SISNJGSH_P) "
    //        + "INDEX(ST E_TOKUI_N5) INDEX(KT E_TOKUI_N4) " 
    //        + "INDEX(XFERUNIT E_XFERUNIT_P) USE_NL(XFERUNIT JGSH KAI ST KT)", "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");
    //    // 故障管理ID:0000528 変更終了

    ///**
    // * 簡易ＲＥ検索部のヒント句です。
    // */
    //private static final String KANNIRE_HINT =
    //    // 故障管理ID:0000528 変更開始
    //    // DBUtil.createSelHint("LEADING(KEIHOR) INDEX(KEIHOR E_KEIHOR_N5) INDEX(KAI E_SISNKAI_P) INDEX(JGSH E_SISNJGSH_P) "
    //    //         + "INDEX(KANNIRE E_KANNIRE_P) USE_NL(KANNIRE JGSH KAI)", "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");
    //    DBUtil.createSelHint("LEADING(KEIHOR) INDEX(KEIHOR E_KEIHOR_N5) INDEX(KAI E_SISNKAI_P) INDEX(JGSH E_SISNJGSH_P) "
    //        + "INDEX(ST E_TOKUI_N5) INDEX(KT E_TOKUI_N4) " 
    //        + "INDEX(KANNIRE E_KANNIRE_P) USE_NL(KANNIRE JGSH KAI ST KT)", "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");
    //    // 故障管理ID:0000528 変更終了

    ///**
    // * 特異情報登録有無情報のビル検索部のヒント句１です。
    // */
    //private static final String TOKUI_BILL_HINT1 =
    //    DBUtil.createSelHint("LEADING(BILL) INDEX(BILL E_KIKIBILL_N5) INDEX(BT E_TOKUI_N3) USE_NL(BT) "
    //            , "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");

    ///**
    // * 特異情報登録有無情報のビル検索部のヒント句２です。
    // */
    //private static final String TOKUI_BILL_HINT2 =
    //    DBUtil.createSelHint("LEADING(BILL) INDEX(BILL E_KIKIBILL_N5) INDEX(BT E_TOKUI_N2) USE_NL(BT) "
    //            , "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");

    ///**
    // * 特異情報登録有無情報のビル検索部のヒント句３です。
    // */
    //private static final String TOKUI_BILL_HINT3 =
    //    DBUtil.createSelHint("INDEX(BT E_TOKUI_N1)", "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");
    //// v3_2-365 追加終了

    /**
     * センタ接続装置検索部のヒント句です。
     */
    private static final String CENTER_HINT =
        DBUtil.createSelHint("LEADING(KEIHOR) INDEX(KEIHOR E_KEIHOR_N5) INDEX(KAI E_SISNKAI_P)"
                + " INDEX(JGSH E_SISNJGSH_P)  INDEX(CENTER E_CENTER_DIV_P) USE_NL(CENTER JGSH KAI ) "
                , "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");

    /**
     * 転送装置検索部のヒント句です。
     */
    private static final String XFER_HINT =
        DBUtil.createSelHint("LEADING(KEIHOR) INDEX(KEIHOR E_KEIHOR_N5) INDEX(KAI E_SISNKAI_P)"
                + " INDEX(JGSH E_SISNJGSH_P)  INDEX(XFER E_XFER_P) USE_NL(XFER JGSH KAI )"
                , "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");

    /**
     * 転送装置ユニット検索部のヒント句です。
     */
    private static final String XFERUNIT_HINT =
        DBUtil.createSelHint("LEADING(KEIHOR) INDEX(KEIHOR E_KEIHOR_N5) INDEX(KAI E_SISNKAI_P)"
                + " INDEX(JGSH E_SISNJGSH_P)  INDEX(XFERUNIT E_XFERUNIT_P) USE_NL(XFERUNIT JGSH KAI )"
                , "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");

    /**
     * 簡易ＲＥ検索部のヒント句です。
     */
    private static final String KANNIRE_HINT =
        DBUtil.createSelHint("LEADING(KEIHOR) INDEX(KEIHOR E_KEIHOR_N5) INDEX(KAI E_SISNKAI_P)"
                + " INDEX(JGSH E_SISNJGSH_P)  INDEX(KANNIRE E_KANNIRE_P) USE_NL(KANNIRE JGSH KAI )"
                , "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");

    /**
     * 特異情報登録有無情報のビル検索部のヒント句１です。
     */
    private static final String TOKUI_BILL_HINT1 =
        DBUtil.createSelHint("LEADING(BILL) INDEX(BILL E_KIKIBILL_N5) INDEX(BT E_TOKUI_N3) USE_NL(BT) "
                , "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");

    /**
     * 特異情報登録有無情報のビル検索部のヒント句２です。
     */
    private static final String TOKUI_BILL_HINT2 =
        DBUtil.createSelHint("LEADING(BILL) INDEX(BILL E_KIKIBILL_N5) INDEX(BT E_TOKUI_N2) USE_NL(BT) "
                , "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");

    /**
     * 特異情報登録有無情報のビル検索部のヒント句３です。
     */
    private static final String TOKUI_BILL_HINT3 =
        DBUtil.createSelHint("INDEX(BT E_TOKUI_N1)", "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");

   /**
    * 装置特異情報のヒント句です。
    */
   private static final String TOKUI_SOTI_HINT =
       DBUtil.createSelHint("INDEX(ST E_TOKUI_N5)", "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");

   /**
    * 警報特異情報のヒント句です。
    */
   private static final String TOKUI_KEIHO_HINT =
       DBUtil.createSelHint("INDEX(KT E_TOKUI_N4)", "SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO");
    // 故障管理ID:0000767 変更開始

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "自OPC内未確認復旧警報検索(通信異常)処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO(String newUserId) {
        super(FUNCTION_NAME, null);
    }

    // v3_2-365 追加開始
    /**
     * 件数が０件であることを示す定数です。
     */
    public static final int COUNT_0 = 0;
    // v3_2-365 追加終了

    /**
     * <p>[概 要] 警報と装置それぞれに紐付く特異情報有無を設定するために特異情報を取得するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 故障番号ID：0000767 追加 </p>
     * @return 実行するSQL
     */
    protected String createTokuiSql(IBusinessObject ibo) {

        PublisherParameterBO bo = (PublisherParameterBO)ibo;

        StringBuffer sb = new StringBuffer();

        sb.append("(SELECT ");
        sb.append(TOKUI_SOTI_HINT + " ");
        sb.append("DECODE(COUNT(ST.A_SOTI_ID)," + COUNT_0 + "," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") ");
        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_TOKUI ST ");
        sb.append("WHERE ");
        sb.append("KEIHOR.A_SOTI_ID = ST.A_SOTI_ID ");
        sb.append("AND " + TokuiFlgConstants.TOKUI_LINK_SOTI + " = ST.A_LINK_FLG ");
        sb.append("  ) AS S_TOK ");
        sb.append(", ");
        sb.append("(SELECT ");
        sb.append(TOKUI_KEIHO_HINT + " ");
        sb.append("DECODE(COUNT(KT.A_KEIHO_SIBT_CD)," + COUNT_0 + "," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") ");
        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_TOKUI KT ");
        sb.append("WHERE ");
        sb.append("KEIHOR.A_SOTI_ID = KT.A_SOTI_ID ");
        sb.append("AND KEIHOR.A_KEIHO_SIBT_CD = KT.A_KEIHO_SIBT_CD ");
        sb.append("AND KEIHOR.A_KEIHO_SIST_CD = KT.A_KEIHO_SIST_CD ");
        sb.append("AND KEIHOR.A_KEIHOUSBT_CD = KT.A_KEIHOUSBT_CD ");
        sb.append("AND KEIHOR.A_KEIHOU_CD = KT.A_KEIHOU_CD ");
        sb.append("AND " + TokuiFlgConstants.TOKUI_LINK_KEIHO + " = KT.A_LINK_FLG ");
        sb.append("  ) AS K_TOK ");
        sb.append(", ");

        return sb.toString();
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {

        PublisherParameterBO bo = (PublisherParameterBO)ibo;

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(NO_OPTION_HINT + " ");
        // v3_2-365 追加開始
        sb.append("B_TOK, ");
        sb.append("S_TOK, ");
        sb.append("K_TOK, ");
        // v3_2-365 追加終了
        sb.append("A_KEIHO_ID, ");
        sb.append("A_GEN_ID, ");
        sb.append("A_RECV_ID, ");
        sb.append("A_KHAFU_DT, ");
        sb.append("A_HE_HU_FLG, ");
        sb.append("A_MB_FLG, ");
        sb.append("A_SITEN_CD, ");
        sb.append("A_SITEN_RID, ");
        sb.append("A_EIGYO_CD, ");
        sb.append("A_EIGYO_RID, ");
        sb.append("A_SC_CD, ");
        sb.append("A_SC_RID, ");
        sb.append("A_BILL_ID, ");
        sb.append("A_BILL_RID, ");
        sb.append("A_SOTI_ID, ");
        sb.append("A_KSOUCHI_RID, ");
        sb.append("A_SOT_NM1, ");
        sb.append("A_SOT_NM2, ");
        sb.append("A_SISNKAI_BK_RID, ");
        sb.append("A_SISNKAI_SO_CD, ");
        sb.append("A_SISNKAI_SO_RID, ");
        sb.append("A_SISNKAI_NM, ");
        sb.append("A_SISNJGSH_CD, ");
        sb.append("A_SISNJGSH_RID, ");
        sb.append("A_SISNJGSH_NM, ");
        sb.append("A_KIKI_CD, ");
        sb.append("A_RESIKEN_FLG, ");
        sb.append("A_FLOOR_CD, ");
        sb.append("A_FLOOR_NM, ");
        sb.append("A_SOTI_IF_CD, ");
        sb.append("A_GOKI, ");
        sb.append("A_UNIT_SU, ");
        sb.append("A_KEIHODT_SBT, ");
        sb.append("A_KEIHO_SIBT_CD, ");
        sb.append("A_KEIHO_SIST_CD, ");
        sb.append("A_KEIHOUSBT_CD, ");
        sb.append("A_KEIHOUSBT_NM, ");
        sb.append("A_KYOYU_FLG, ");
        sb.append("A_KEIHOU_CD, ");
        sb.append("A_KEIHOU_NM, ");
        sb.append("A_TAIOUBUNRUI_CD, ");
        sb.append("A_TAIOUBUNRUI_NM, ");
        sb.append("A_TAIOCYU_FLG, ");
        sb.append("A_SIKEN_FLG, ");
        sb.append("A_SINSETU_FLG, ");
        sb.append("A_KEIHO_MSKC_FLG, ");
        sb.append("A_TIDENMSKC_FLG, ");
        sb.append("A_ENSIKEN_FLG, ");
        sb.append("A_TUSHINC_FLG, ");
        sb.append("A_HOUDEN_FLG, ");
        //CWK2-0014MA 追加開始
        sb.append("A_BKEI_FLG, ");
        //CWK2-0014MA 追加終了
        sb.append("A_GYK_FLG, ");
        sb.append("A_TIKITANSISBT_CD, ");
        sb.append("A_KEISOKU_GID, ");
        sb.append("A_MIKAKU_FLG, ");
        sb.append("A_SHINDAN_G, ");
        sb.append("A_YOKUKAISBT_CD ");

        sb.append("FROM (");
        // v3_2-365 追加開始
        sb.append("SELECT ");
        sb.append("DECODE(COUNT(CNT)," + COUNT_0 + "," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") B_TOK ");
        sb.append("FROM ");
        sb.append("(SELECT ");
        sb.append(TOKUI_BILL_HINT1 + " ");
        sb.append("'X' CNT ");
        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KIKIBILL BILL, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_TOKUI BT ");
        sb.append("WHERE ");
        sb.append("BILL.A_BILL_ID = ? AND ");
        sb.append("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("BT.A_LINK_FLG  = " + TokuiFlgConstants.TOKUI_LINK_EIGYO + " AND ");
        sb.append("BT.A_EIGYO_CD  = BILL.A_EIGYO_CD ");

        sb.append("UNION ALL ");

        sb.append("SELECT ");
        sb.append(TOKUI_BILL_HINT2 + " ");
        sb.append("'X' CNT ");
        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KIKIBILL BILL, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_TOKUI BT ");
        sb.append("WHERE ");
        sb.append("BILL.A_BILL_ID = ? AND ");
        sb.append("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("BT.A_LINK_FLG  = " + TokuiFlgConstants.TOKUI_LINK_SC + " AND ");
        sb.append("BT.A_SC_CD = BILL.A_SC_CD ");

        sb.append("UNION ALL ");

        sb.append("SELECT ");
        sb.append(TOKUI_BILL_HINT3 + " ");
        sb.append("'X' CNT ");
        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_TOKUI BT ");
        sb.append("WHERE ");
        sb.append("BT.A_LINK_FLG  = " + TokuiFlgConstants.TOKUI_LINK_BILL + " AND ");
        sb.append("BT.A_BILL_ID = ? ");
        sb.append(")) BILLTOK, ");
        sb.append("(");
        // v3_2-365 追加終了

        sb.append("SELECT ");
        sb.append(HINT + " ");
        // 故障管理ID:0000767 変更開始
        //// 故障管理ID:0000528 変更開始
        //// // v3_2-365 追加開始
        //// sb.append("SOTITOK.S_TOK, ");
        //// sb.append("KEHOTOK.K_TOK, ");
        //// // v3_2-365 追加終了
        //sb.append("DECODE(ST.A_SOTI_ID,NULL," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") S_TOK, ");
        //sb.append("DECODE(KT.A_KEIHO_SIBT_CD,NULL," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") K_TOK, ");
        //// 故障管理ID:0000528 変更終了
        sb.append(createTokuiSql(ibo) + " ");
        // 故障管理ID:0000767 変更終了

        sb.append("KEIHOR.A_KEIHO_ID, ");
        sb.append("KEIHOR.A_GEN_ID, ");
        sb.append("KEIHOR.A_RECV_ID, ");
        sb.append("KEIHOR.A_KHAFU_DT, ");
        sb.append("KEIHOR.A_HE_HU_FLG, ");
        sb.append("KEIHOR.A_MB_FLG, ");
        sb.append("KEIHOR.A_SITEN_CD, ");
        sb.append("KEIHOR.A_SITEN_RID, ");
        sb.append("KEIHOR.A_EIGYO_CD, ");
        sb.append("KEIHOR.A_EIGYO_RID, ");
        sb.append("KEIHOR.A_SC_CD, ");
        sb.append("KEIHOR.A_SC_RID, ");
        sb.append("KEIHOR.A_BILL_ID, ");
        sb.append("KEIHOR.A_BILL_RID, ");
        sb.append("KEIHOR.A_SOTI_ID, ");
        sb.append("KEIHOR.A_KSOUCHI_RID, ");
        sb.append("SOTI.A_SOT_NM1 A_SOT_NM1, ");
        sb.append("SOTI.A_SOT_NM2 A_SOT_NM2, ");
        sb.append("KEIHOR.A_SISNKAI_BK_RID, ");
        sb.append("KEIHOR.A_SISNKAI_SO_CD, ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("KEIHOR.A_SISNJGSH_CD, ");
        sb.append("KEIHOR.A_SISNJGSH_RID, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("SOTI.A_KIKI_CD, ");
        sb.append("KEIHOR.A_RESIKEN_FLG, ");
        sb.append("KEIHOR.A_FLOOR_CD, ");
        sb.append("KEIHOR.A_FLOOR_NM, ");
        sb.append("SOTI.A_SOTI_IF_CD, ");
        sb.append("SOTI.A_GOKI, ");
        sb.append("KEIHOR.A_UNIT_SU, ");
        sb.append("KEIHOR.A_KEIHODT_SBT, ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_NM, ");
        sb.append("KEIHOR.A_KYOYU_FLG, ");
        sb.append("KEIHOR.A_KEIHOU_CD, ");
        sb.append("KEIHOR.A_KEIHOU_NM, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_NM, ");
        sb.append("KEIHOR.A_TAIOCYU_FLG, ");
        sb.append("KEIHOR.A_SIKEN_FLG, ");
        sb.append("KEIHOR.A_SINSETU_FLG, ");
        sb.append("KEIHOR.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHOR.A_TIDENMSKC_FLG, ");
        sb.append("KEIHOR.A_ENSIKEN_FLG, ");
        sb.append("KEIHOR.A_TUSHINC_FLG, ");
        sb.append("KEIHOR.A_HOUDEN_FLG, ");
        //CWK2-0014MA 追加開始
        sb.append("KEIHOR.A_BKEI_FLG, ");
        //CWK2-0014MA 追加終了
        sb.append("KAI.A_GYK_FLG, ");
        sb.append("KEIHOR.A_TIKITANSISBT_CD, ");
        sb.append("KEIHOR.A_KEISOKU_GID, ");
        sb.append("KEIHOR.A_MIKAKU_FLG, ");
        sb.append("KEIHOR.A_SHINDAN_G, ");
        sb.append("KEIHOR.A_YOKUKAISBT_CD ");

        sb.append("FROM ");
        // 故障管理ID:0000528 変更開始
        // // v3_2-365 追加開始
        // sb.append("(SELECT ");
        // sb.append(TOKUI_SOTI_HINT + " ");
        // sb.append("SK.A_KEIHO_ID,DECODE(ST.A_SOTI_ID,NULL," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") S_TOK ");
        // sb.append("FROM ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_KEIHOR SK, ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_TOKUI  ST ");
        // sb.append("WHERE ");
        // sb.append("SK.A_BILL_ID = ? AND ");
        // sb.append("SK.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        // sb.append("SK.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        // sb.append("((SK.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND + " AND ");
        // sb.append("(SK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MLU_COMM_ERROR + " OR ");
        // sb.append("SK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SOTI_COMM_ERROR + ")) OR ");
        // sb.append("(SK.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        // sb.append("SK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SNMP_COMM_ERROR + ")) AND ");
        // sb.append("SK.A_SOTI_ID = ST.A_SOTI_ID(+) AND ");
        // sb.append(TokuiFlgConstants.TOKUI_LINK_SOTI + "= ST.A_LINK_FLG(+)) SOTITOK, ");

        // sb.append("(SELECT ");
        // sb.append(TOKUI_KEIHO_HINT + " ");
        // sb.append("KK.A_KEIHO_ID,DECODE(COUNT(KT.A_KEIHO_SIBT_CD)," + COUNT_0 + "," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") K_TOK ");
        // sb.append("FROM ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_KEIHOR KK, ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_TOKUI  KT ");
        // sb.append("WHERE ");
        // sb.append("KK.A_BILL_ID = ? AND ");
        // sb.append("KK.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        // sb.append("KK.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        // sb.append("((KK.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND + " AND ");
        // sb.append("(KK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MLU_COMM_ERROR + " OR ");
        // sb.append("KK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SOTI_COMM_ERROR + ")) OR ");
        // sb.append("(KK.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        // sb.append("KK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SNMP_COMM_ERROR + ")) AND ");
        // // CW32-0398 SI追加行
        // sb.append("KK.A_SOTI_ID = KT.A_SOTI_ID(+) AND ");
        // sb.append("KK.A_KEIHO_SIBT_CD = KT.A_KEIHO_SIBT_CD(+) AND ");
        // sb.append("KK.A_KEIHO_SIST_CD = KT.A_KEIHO_SIST_CD(+) AND ");
        // sb.append("KK.A_KEIHOUSBT_CD  = KT.A_KEIHOUSBT_CD(+)  AND ");
        // sb.append("KK.A_KEIHOU_CD     = KT.A_KEIHOU_CD(+)     AND ");
        // sb.append(TokuiFlgConstants.TOKUI_LINK_KEIHO + "= KT.A_LINK_FLG(+) ");
        // sb.append("GROUP BY KK.A_KEIHO_ID) KEHOTOK, ");
        // // v3_2-365 追加終了
        // 故障管理ID:0000767 削除開始
        //sb.append(bo.getUseSchemaName());
        //sb.append("E_TOKUI ST, ");
        //sb.append(bo.getUseSchemaName());
        //sb.append("E_TOKUI KT, ");
        // 故障管理ID:0000528 変更終了
        // 故障管理ID:0000767 削除終了

        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHOR KEIHOR, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_SOTI SOTI, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("KEIHOR.A_BILL_ID = ? AND ");
        sb.append("KEIHOR.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        sb.append("KEIHOR.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        sb.append("((KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND + " AND ");
        sb.append("(KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MLU_COMM_ERROR + " OR ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SOTI_COMM_ERROR + ")) OR ");
        sb.append("(KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SNMP_COMM_ERROR + ")) AND ");
        sb.append("KEIHOR.A_GEN_ID IS NOT NULL AND ");
        sb.append("KEIHOR.A_KSOUCHI_RID = SOTI.A_KSOUCHI_RID AND ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID = KAI.A_SISNKAI_RID AND ");
        // 故障管理ID:0000767 変更開始
        //// v3_2-365 変更開始
        ////sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");
        //sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID AND ");
        //// 故障管理ID:0000528 削除開始
        //// sb.append("KEIHOR.A_KEIHO_ID = SOTITOK.A_KEIHO_ID AND ");
        //// sb.append("KEIHOR.A_KEIHO_ID = KEHOTOK.A_KEIHO_ID ");
        //// 故障管理ID:0000528 削除終了
        //// v3_2-365 変更終了

        //// 故障管理ID:0000528 追加開始
        //sb.append("KEIHOR.A_SOTI_ID = ST.A_SOTI_ID(+) AND ");
        //sb.append(TokuiFlgConstants.TOKUI_LINK_SOTI +  " = ST.A_LINK_FLG(+) AND ");
        //sb.append("KEIHOR.A_SOTI_ID = KT.A_SOTI_ID(+) AND ");
        //sb.append("KEIHOR.A_KEIHO_SIBT_CD = KT.A_KEIHO_SIBT_CD(+) AND ");
        //sb.append("KEIHOR.A_KEIHO_SIST_CD = KT.A_KEIHO_SIST_CD(+) AND ");
        //sb.append("KEIHOR.A_KEIHOUSBT_CD  = KT.A_KEIHOUSBT_CD(+) AND ");
        //sb.append("KEIHOR.A_KEIHOU_CD     = KT.A_KEIHOU_CD(+) AND ");
        //sb.append(TokuiFlgConstants.TOKUI_LINK_KEIHO + " = KT.A_LINK_FLG(+) ");
        //// 故障管理ID:0000528 追加終了
        sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");
        // 故障管理ID:0000767 変更終了

        // v3_2-365 変更開始
        //sb.append("UNION ");
        sb.append("UNION ALL ");
        // v3_2-365 変更終了

        sb.append("SELECT ");
        // 故障管理ID:0000767 変更開始
        //// v3_2-365 変更開始
        ////sb.append(HINT + " ");
        //sb.append(CENTER_HINT + " ");
        //// 故障管理ID:0000528 変更開始
        //// sb.append("SOTITOK.S_TOK, ");
        //// sb.append("KEHOTOK.K_TOK, ");
        //sb.append("DECODE(ST.A_SOTI_ID,NULL," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") S_TOK, ");
        //sb.append("DECODE(KT.A_KEIHO_SIBT_CD,NULL," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") K_TOK, ");
        //// 故障管理ID:0000528 変更終了
        //// v3_2-365 変更終了
        sb.append(CENTER_HINT + " ");
        sb.append(createTokuiSql(ibo) + " ");
        // 故障管理ID:0000767 変更終了

        sb.append("KEIHOR.A_KEIHO_ID, ");
        sb.append("KEIHOR.A_GEN_ID, ");
        sb.append("KEIHOR.A_RECV_ID, ");
        sb.append("KEIHOR.A_KHAFU_DT, ");
        sb.append("KEIHOR.A_HE_HU_FLG, ");
        sb.append("KEIHOR.A_MB_FLG, ");
        sb.append("KEIHOR.A_SITEN_CD, ");
        sb.append("KEIHOR.A_SITEN_RID, ");
        sb.append("KEIHOR.A_EIGYO_CD, ");
        sb.append("KEIHOR.A_EIGYO_RID, ");
        sb.append("KEIHOR.A_SC_CD, ");
        sb.append("KEIHOR.A_SC_RID, ");
        sb.append("KEIHOR.A_BILL_ID, ");
        sb.append("KEIHOR.A_BILL_RID, ");
        sb.append("KEIHOR.A_SOTI_ID, ");
        sb.append("KEIHOR.A_KSOUCHI_RID, ");
        sb.append("CENTER.A_CENTER_DIV_C_NM A_SOT_NM1, ");
        sb.append("CENTER.A_CENTER_DIV_K_NM A_SOT_NM2, ");
        sb.append("KEIHOR.A_SISNKAI_BK_RID, ");
        sb.append("KEIHOR.A_SISNKAI_SO_CD, ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("KEIHOR.A_SISNJGSH_CD, ");
        sb.append("KEIHOR.A_SISNJGSH_RID, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("CENTER.A_KIKI_CD, ");
        sb.append("KEIHOR.A_RESIKEN_FLG, ");
        sb.append("KEIHOR.A_FLOOR_CD, ");
        sb.append("KEIHOR.A_FLOOR_NM, ");
        sb.append(SotiIfCdConstants.METALLIC + " A_SOTI_IF_CD, ");
        sb.append("CENTER.A_GOKI, ");
        sb.append("KEIHOR.A_UNIT_SU, ");
        sb.append("KEIHOR.A_KEIHODT_SBT, ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_NM, ");
        sb.append("KEIHOR.A_KYOYU_FLG, ");
        sb.append("KEIHOR.A_KEIHOU_CD, ");
        sb.append("KEIHOR.A_KEIHOU_NM, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_NM, ");
        sb.append("KEIHOR.A_TAIOCYU_FLG, ");
        sb.append("KEIHOR.A_SIKEN_FLG, ");
        sb.append("KEIHOR.A_SINSETU_FLG, ");
        sb.append("KEIHOR.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHOR.A_TIDENMSKC_FLG, ");
        sb.append("KEIHOR.A_ENSIKEN_FLG, ");
        sb.append("KEIHOR.A_TUSHINC_FLG, ");
        sb.append("KEIHOR.A_HOUDEN_FLG, ");
        //CWK2-0014MA 追加開始
        sb.append("KEIHOR.A_BKEI_FLG, ");
        //CWK2-0014MA 追加終了
        sb.append("KAI.A_GYK_FLG, ");
        sb.append("KEIHOR.A_TIKITANSISBT_CD, ");
        sb.append("KEIHOR.A_KEISOKU_GID, ");
        sb.append("KEIHOR.A_MIKAKU_FLG, ");
        sb.append("KEIHOR.A_SHINDAN_G, ");
        sb.append("KEIHOR.A_YOKUKAISBT_CD ");

        sb.append("FROM ");
        // 故障管理ID:0000528 変更開始
        // // v3_2-365 追加開始
        // sb.append("(SELECT ");
        // sb.append(TOKUI_SOTI_HINT + " ");
        // sb.append("SK.A_KEIHO_ID,DECODE(ST.A_SOTI_ID,NULL," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") S_TOK ");
        // sb.append("FROM ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_KEIHOR SK, ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_TOKUI  ST ");
        // sb.append("WHERE ");
        // sb.append("SK.A_BILL_ID = ? AND ");
        // sb.append("SK.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        // sb.append("SK.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        // sb.append("SK.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        // sb.append("(SK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BASE_ERROR + " OR ");
        // sb.append("SK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MURE_COMM_ERROR + " ) AND ");
        // sb.append("SK.A_SOTI_ID = ST.A_SOTI_ID(+) AND ");
        // sb.append(TokuiFlgConstants.TOKUI_LINK_SOTI + "= ST.A_LINK_FLG(+)) SOTITOK, ");

        // sb.append("(SELECT ");
        // sb.append(TOKUI_KEIHO_HINT + " ");
        // sb.append("KK.A_KEIHO_ID,DECODE(COUNT(KT.A_KEIHO_SIBT_CD)," + COUNT_0 + "," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") K_TOK ");
        // sb.append("FROM ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_KEIHOR KK, ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_TOKUI  KT ");
        // sb.append("WHERE ");
        // sb.append("KK.A_BILL_ID = ? AND ");
        // sb.append("KK.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        // sb.append("KK.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        // sb.append("KK.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        // sb.append("(KK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BASE_ERROR + " OR ");
        // sb.append("KK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MURE_COMM_ERROR + " ) AND ");
        // // CW32-0398 SI追加行
        // sb.append("KK.A_SOTI_ID = KT.A_SOTI_ID(+) AND ");
        // sb.append("KK.A_KEIHO_SIBT_CD = KT.A_KEIHO_SIBT_CD(+) AND ");
        // sb.append("KK.A_KEIHO_SIST_CD = KT.A_KEIHO_SIST_CD(+) AND ");
        // sb.append("KK.A_KEIHOUSBT_CD  = KT.A_KEIHOUSBT_CD(+)  AND ");
        // sb.append("KK.A_KEIHOU_CD     = KT.A_KEIHOU_CD(+)     AND ");
        // sb.append(TokuiFlgConstants.TOKUI_LINK_KEIHO + "= KT.A_LINK_FLG(+) ");
        // sb.append("GROUP BY KK.A_KEIHO_ID) KEHOTOK, ");
        // // v3_2-365 追加終了
        // 故障管理ID:0000767 削除開始
        //sb.append(bo.getUseSchemaName());
        //sb.append("E_TOKUI ST, ");
        //sb.append(bo.getUseSchemaName());
        //sb.append("E_TOKUI KT, ");
        // 故障管理ID:0000528 変更終了
        // 故障管理ID:0000767 削除終了

        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHOR KEIHOR, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_CENTER_DIV CENTER, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("KEIHOR.A_BILL_ID = ? AND ");
        sb.append("KEIHOR.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        sb.append("KEIHOR.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("(KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BASE_ERROR + " OR ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MURE_COMM_ERROR + " ) AND ");
        sb.append("KEIHOR.A_GEN_ID IS NOT NULL AND ");
        sb.append("KEIHOR.A_KSOUCHI_RID = CENTER.A_CENTER_DIV_RID AND ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID = KAI.A_SISNKAI_RID AND ");
        // 故障管理ID:0000767 変更開始
        //// v3_2-365 変更開始
        ////sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");
        //sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID AND ");
        //// 故障管理ID:0000528 削除開始
        //// sb.append("KEIHOR.A_KEIHO_ID = SOTITOK.A_KEIHO_ID AND ");
        //// sb.append("KEIHOR.A_KEIHO_ID = KEHOTOK.A_KEIHO_ID ");
        //// 故障管理ID:0000528 削除終了
        //// v3_2-365 変更終了

        //// 故障管理ID:0000528 追加開始
        //sb.append("KEIHOR.A_SOTI_ID = ST.A_SOTI_ID(+) AND ");
        //sb.append(TokuiFlgConstants.TOKUI_LINK_SOTI +  " = ST.A_LINK_FLG(+) AND ");
        //sb.append("KEIHOR.A_SOTI_ID = KT.A_SOTI_ID(+) AND ");
        //sb.append("KEIHOR.A_KEIHO_SIBT_CD = KT.A_KEIHO_SIBT_CD(+) AND ");
        //sb.append("KEIHOR.A_KEIHO_SIST_CD = KT.A_KEIHO_SIST_CD(+) AND ");
        //sb.append("KEIHOR.A_KEIHOUSBT_CD  = KT.A_KEIHOUSBT_CD(+) AND ");
        //sb.append("KEIHOR.A_KEIHOU_CD     = KT.A_KEIHOU_CD(+) AND ");
        //sb.append(TokuiFlgConstants.TOKUI_LINK_KEIHO + " = KT.A_LINK_FLG(+) ");
        //// 故障管理ID:0000528 追加終了
        sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");
        // 故障管理ID:0000767 変更終了

        // v3_2-365 変更開始
        //sb.append("UNION ");
        sb.append("UNION ALL ");
        // v3_2-365 変更終了

        sb.append("SELECT ");
        // 故障管理ID:0000767 変更開始
        //// v3_2-365 変更開始
        ////sb.append(HINT + " ");
        //sb.append(XFER_HINT + " ");
        //// 故障管理ID:0000528 変更開始
        //// sb.append("SOTITOK.S_TOK, ");
        //// sb.append("KEHOTOK.K_TOK, ");
        //sb.append("DECODE(ST.A_SOTI_ID,NULL," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") S_TOK, ");
        //sb.append("DECODE(KT.A_KEIHO_SIBT_CD,NULL," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") K_TOK, ");
        //// 故障管理ID:0000528 変更終了
        //// v3_2-365 変更終了
        sb.append(XFER_HINT + " ");
        sb.append(createTokuiSql(ibo) + " ");
        // 故障管理ID:0000767 変更終了

        sb.append("KEIHOR.A_KEIHO_ID, ");
        sb.append("KEIHOR.A_GEN_ID, ");
        sb.append("KEIHOR.A_RECV_ID, ");
        sb.append("KEIHOR.A_KHAFU_DT, ");
        sb.append("KEIHOR.A_HE_HU_FLG, ");
        sb.append("KEIHOR.A_MB_FLG, ");
        sb.append("KEIHOR.A_SITEN_CD, ");
        sb.append("KEIHOR.A_SITEN_RID, ");
        sb.append("KEIHOR.A_EIGYO_CD, ");
        sb.append("KEIHOR.A_EIGYO_RID, ");
        sb.append("KEIHOR.A_SC_CD, ");
        sb.append("KEIHOR.A_SC_RID, ");
        sb.append("KEIHOR.A_BILL_ID, ");
        sb.append("KEIHOR.A_BILL_RID, ");
        sb.append("KEIHOR.A_SOTI_ID, ");
        sb.append("KEIHOR.A_KSOUCHI_RID, ");
        sb.append("XFER.A_XFER_CNM A_SOT_NM1, ");
        sb.append("XFER.A_XFER_KNM A_SOT_NM2, ");
        sb.append("KEIHOR.A_SISNKAI_BK_RID, ");
        sb.append("KEIHOR.A_SISNKAI_SO_CD, ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("KEIHOR.A_SISNJGSH_CD, ");
        sb.append("KEIHOR.A_SISNJGSH_RID, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("XFER.A_KIKI_CD, ");
        sb.append("KEIHOR.A_RESIKEN_FLG, ");
        sb.append("KEIHOR.A_FLOOR_CD, ");
        sb.append("KEIHOR.A_FLOOR_NM, ");
        sb.append(SotiIfCdConstants.METALLIC + " A_SOTI_IF_CD, ");
        sb.append("XFER.A_GOKI, ");
        sb.append("KEIHOR.A_UNIT_SU, ");
        sb.append("KEIHOR.A_KEIHODT_SBT, ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_NM, ");
        sb.append("KEIHOR.A_KYOYU_FLG, ");
        sb.append("KEIHOR.A_KEIHOU_CD, ");
        sb.append("KEIHOR.A_KEIHOU_NM, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_NM, ");
        sb.append("KEIHOR.A_TAIOCYU_FLG, ");
        sb.append("KEIHOR.A_SIKEN_FLG, ");
        sb.append("KEIHOR.A_SINSETU_FLG, ");
        sb.append("KEIHOR.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHOR.A_TIDENMSKC_FLG, ");
        sb.append("KEIHOR.A_ENSIKEN_FLG, ");
        sb.append("KEIHOR.A_TUSHINC_FLG, ");
        sb.append("KEIHOR.A_HOUDEN_FLG, ");
        //CWK2-0014MA 追加開始
        sb.append("KEIHOR.A_BKEI_FLG, ");
        //CWK2-0014MA 追加終了
        sb.append("KAI.A_GYK_FLG, ");
        sb.append("KEIHOR.A_TIKITANSISBT_CD, ");
        sb.append("KEIHOR.A_KEISOKU_GID, ");
        sb.append("KEIHOR.A_MIKAKU_FLG, ");
        sb.append("KEIHOR.A_SHINDAN_G, ");
        sb.append("KEIHOR.A_YOKUKAISBT_CD ");

        sb.append("FROM ");
        // 故障管理ID:0000528 変更開始
        // // v3_2-365 追加開始
        // sb.append("(SELECT ");
        // sb.append(TOKUI_SOTI_HINT + " ");
        // sb.append("SK.A_KEIHO_ID,DECODE(ST.A_SOTI_ID,NULL," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") S_TOK ");
        // sb.append("FROM ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_KEIHOR SK, ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_TOKUI  ST ");
        // sb.append("WHERE ");
        // sb.append("SK.A_BILL_ID = ? AND ");
        // sb.append("SK.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        // sb.append("SK.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        // sb.append("SK.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        // sb.append("(SK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.RE_COMM_ERROR + " OR ");
        // sb.append("SK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT + " ) AND ");
        // sb.append("SK.A_SOTI_ID = ST.A_SOTI_ID(+) AND ");
        // sb.append(TokuiFlgConstants.TOKUI_LINK_SOTI + "= ST.A_LINK_FLG(+)) SOTITOK, ");

        // sb.append("(SELECT ");
        // sb.append(TOKUI_KEIHO_HINT + " ");
        // sb.append("KK.A_KEIHO_ID,DECODE(COUNT(KT.A_KEIHO_SIBT_CD)," + COUNT_0 + "," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") K_TOK ");
        // sb.append("FROM ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_KEIHOR KK, ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_TOKUI  KT ");
        // sb.append("WHERE ");
        // sb.append("KK.A_BILL_ID = ? AND ");
        // sb.append("KK.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        // sb.append("KK.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        // sb.append("KK.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        // sb.append("(KK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.RE_COMM_ERROR + " OR ");
        // sb.append("KK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT + " ) AND ");
        // // CW32-0398 SI追加行
        // sb.append("KK.A_SOTI_ID = KT.A_SOTI_ID(+) AND ");
        // sb.append("KK.A_KEIHO_SIBT_CD = KT.A_KEIHO_SIBT_CD(+) AND ");
        // sb.append("KK.A_KEIHO_SIST_CD = KT.A_KEIHO_SIST_CD(+) AND ");
        // sb.append("KK.A_KEIHOUSBT_CD  = KT.A_KEIHOUSBT_CD(+)  AND ");
        // sb.append("KK.A_KEIHOU_CD     = KT.A_KEIHOU_CD(+)     AND ");
        // sb.append(TokuiFlgConstants.TOKUI_LINK_KEIHO + "= KT.A_LINK_FLG(+) ");
        // sb.append("GROUP BY KK.A_KEIHO_ID) KEHOTOK, ");
        // 故障管理ID:0000767 削除開始
        //sb.append(bo.getUseSchemaName());
        //sb.append("E_TOKUI ST, ");
        //sb.append(bo.getUseSchemaName());
        //sb.append("E_TOKUI KT, ");
        // 故障管理ID:0000528 変更終了
        // 故障管理ID:0000767 削除終了
        // v3_2-365 追加終了
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHOR KEIHOR, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_XFER XFER, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("KEIHOR.A_BILL_ID = ? AND ");
        sb.append("KEIHOR.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        sb.append("KEIHOR.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("(KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.RE_COMM_ERROR + " OR ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT + " ) AND ");
        sb.append("KEIHOR.A_GEN_ID IS NOT NULL AND ");
        sb.append("KEIHOR.A_KSOUCHI_RID = XFER.A_XFER_RID AND ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID = KAI.A_SISNKAI_RID AND ");
        // 故障管理ID:0000767 変更開始
        //// v3_2-365 変更開始
        ////sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");
        //sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID AND ");
        //// 故障管理ID:0000528 削除開始
        //// sb.append("KEIHOR.A_KEIHO_ID = SOTITOK.A_KEIHO_ID AND ");
        //// sb.append("KEIHOR.A_KEIHO_ID = KEHOTOK.A_KEIHO_ID ");
        //// 故障管理ID:0000528 削除終了
        //// v3_2-365 変更終了

        //// 故障管理ID:0000528 追加開始
        //sb.append("KEIHOR.A_SOTI_ID = ST.A_SOTI_ID(+) AND ");
        //sb.append(TokuiFlgConstants.TOKUI_LINK_SOTI +  " = ST.A_LINK_FLG(+) AND ");
        //sb.append("KEIHOR.A_SOTI_ID = KT.A_SOTI_ID(+) AND ");
        //sb.append("KEIHOR.A_KEIHO_SIBT_CD = KT.A_KEIHO_SIBT_CD(+) AND ");
        //sb.append("KEIHOR.A_KEIHO_SIST_CD = KT.A_KEIHO_SIST_CD(+) AND ");
        //sb.append("KEIHOR.A_KEIHOUSBT_CD  = KT.A_KEIHOUSBT_CD(+) AND ");
        //sb.append("KEIHOR.A_KEIHOU_CD     = KT.A_KEIHOU_CD(+) AND ");
        //sb.append(TokuiFlgConstants.TOKUI_LINK_KEIHO + " = KT.A_LINK_FLG(+) ");
        //// 故障管理ID:0000528 追加終了
        sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");
        // 故障管理ID:0000767 変更終了


        // v3_2-365 変更開始
        //sb.append("UNION ");
        sb.append("UNION ALL ");
        // v3_2-365 変更終了

        sb.append("SELECT ");
        // 故障管理ID:0000767 変更開始
        //// v3_2-365 変更開始
        ////sb.append(HINT + " ");
        //sb.append(XFERUNIT_HINT + " ");
        //// 故障管理ID:0000528 変更開始
        //// sb.append("SOTITOK.S_TOK, ");
        //// sb.append("KEHOTOK.K_TOK, ");
        //sb.append("DECODE(ST.A_SOTI_ID,NULL," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") S_TOK, ");
        //sb.append("DECODE(KT.A_KEIHO_SIBT_CD,NULL," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") K_TOK, ");
        //// 故障管理ID:0000528 変更終了
        //// v3_2-365 変更終了
        sb.append(XFERUNIT_HINT + " ");
        sb.append(createTokuiSql(ibo) + " ");
        // 故障管理ID:0000767 変更終了
        sb.append("KEIHOR.A_KEIHO_ID, ");
        sb.append("KEIHOR.A_GEN_ID, ");
        sb.append("KEIHOR.A_RECV_ID, ");
        sb.append("KEIHOR.A_KHAFU_DT, ");
        sb.append("KEIHOR.A_HE_HU_FLG, ");
        sb.append("KEIHOR.A_MB_FLG, ");
        sb.append("KEIHOR.A_SITEN_CD, ");
        sb.append("KEIHOR.A_SITEN_RID, ");
        sb.append("KEIHOR.A_EIGYO_CD, ");
        sb.append("KEIHOR.A_EIGYO_RID, ");
        sb.append("KEIHOR.A_SC_CD, ");
        sb.append("KEIHOR.A_SC_RID, ");
        sb.append("KEIHOR.A_BILL_ID, ");
        sb.append("KEIHOR.A_BILL_RID, ");
        sb.append("KEIHOR.A_SOTI_ID, ");
        sb.append("KEIHOR.A_KSOUCHI_RID, ");
        sb.append("XFERUNIT.A_XFERUNIT_CNM A_SOT_NM1, ");
        sb.append("XFERUNIT.A_XFERUNIT_KNM A_SOT_NM2, ");
        sb.append("KEIHOR.A_SISNKAI_BK_RID, ");
        sb.append("KEIHOR.A_SISNKAI_SO_CD, ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("KEIHOR.A_SISNJGSH_CD, ");
        sb.append("KEIHOR.A_SISNJGSH_RID, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("XFERUNIT.A_KIKI_CD, ");
        sb.append("KEIHOR.A_RESIKEN_FLG, ");
        sb.append("KEIHOR.A_FLOOR_CD, ");
        sb.append("KEIHOR.A_FLOOR_NM, ");
        sb.append(SotiIfCdConstants.METALLIC + " A_SOTI_IF_CD, ");
        sb.append("XFERUNIT.A_GOKI, ");
        sb.append("KEIHOR.A_UNIT_SU, ");
        sb.append("KEIHOR.A_KEIHODT_SBT, ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_NM, ");
        sb.append("KEIHOR.A_KYOYU_FLG, ");
        sb.append("KEIHOR.A_KEIHOU_CD, ");
        sb.append("KEIHOR.A_KEIHOU_NM, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_NM, ");
        sb.append("KEIHOR.A_TAIOCYU_FLG, ");
        sb.append("KEIHOR.A_SIKEN_FLG, ");
        sb.append("KEIHOR.A_SINSETU_FLG, ");
        sb.append("KEIHOR.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHOR.A_TIDENMSKC_FLG, ");
        sb.append("KEIHOR.A_ENSIKEN_FLG, ");
        sb.append("KEIHOR.A_TUSHINC_FLG, ");
        sb.append("KEIHOR.A_HOUDEN_FLG, ");
        //CWK2-0014MA 追加開始
        sb.append("KEIHOR.A_BKEI_FLG, ");
        //CWK2-0014MA 追加終了
        sb.append("KAI.A_GYK_FLG, ");
        sb.append("KEIHOR.A_TIKITANSISBT_CD, ");
        sb.append("KEIHOR.A_KEISOKU_GID, ");
        sb.append("KEIHOR.A_MIKAKU_FLG, ");
        sb.append("KEIHOR.A_SHINDAN_G, ");
        sb.append("KEIHOR.A_YOKUKAISBT_CD ");

        sb.append("FROM ");
        // 故障管理ID:0000528 変更開始
        // // v3_2-365 追加開始
        // sb.append("(SELECT ");
        // sb.append(TOKUI_SOTI_HINT + " ");
        // sb.append("SK.A_KEIHO_ID,DECODE(ST.A_SOTI_ID,NULL," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") S_TOK ");
        // sb.append("FROM ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_KEIHOR SK, ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_TOKUI  ST ");
        // sb.append("WHERE ");
        // sb.append("SK.A_BILL_ID = ? AND ");
        // sb.append("SK.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        // sb.append("SK.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        // sb.append("SK.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        // sb.append("(SK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SLU_COMM_ERROR + " OR ");
        // sb.append("SK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MLU_COMM_ERROR + " OR ");
        // sb.append("SK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.FU_COMM_ERROR + " ) AND ");
        // sb.append("SK.A_SOTI_ID = ST.A_SOTI_ID(+) AND ");
        // sb.append(TokuiFlgConstants.TOKUI_LINK_SOTI + "= ST.A_LINK_FLG(+)) SOTITOK, "); 

        // sb.append("(SELECT ");
        // sb.append(TOKUI_KEIHO_HINT + " ");
        // sb.append("KK.A_KEIHO_ID,DECODE(COUNT(KT.A_KEIHO_SIBT_CD)," + COUNT_0 + "," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") K_TOK ");
        // sb.append("FROM ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_KEIHOR KK, ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_TOKUI  KT ");
        // sb.append("WHERE ");
        // sb.append("KK.A_BILL_ID = ? AND ");
        // sb.append("KK.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        // sb.append("KK.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        // sb.append("KK.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        // sb.append("(KK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SLU_COMM_ERROR + " OR ");
        // sb.append("KK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MLU_COMM_ERROR + " OR ");
        // sb.append("KK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.FU_COMM_ERROR + " ) AND ");
        // // CW32-0398 SI追加行
        // sb.append("KK.A_SOTI_ID = KT.A_SOTI_ID(+) AND ");
        // sb.append("KK.A_KEIHO_SIBT_CD = KT.A_KEIHO_SIBT_CD(+) AND ");
        // sb.append("KK.A_KEIHO_SIST_CD = KT.A_KEIHO_SIST_CD(+) AND ");
        // sb.append("KK.A_KEIHOUSBT_CD  = KT.A_KEIHOUSBT_CD(+)  AND ");
        // sb.append("KK.A_KEIHOU_CD     = KT.A_KEIHOU_CD(+)     AND ");
        // sb.append(TokuiFlgConstants.TOKUI_LINK_KEIHO + "= KT.A_LINK_FLG(+) ");
        // sb.append("GROUP BY KK.A_KEIHO_ID) KEHOTOK, ");
        // // v3_2-365 追加終了
        // 故障管理ID:0000767 削除開始
        //sb.append(bo.getUseSchemaName());
        //sb.append("E_TOKUI ST, ");
        //sb.append(bo.getUseSchemaName());
        //sb.append("E_TOKUI KT, ");
        // 故障管理ID:0000528 変更終了
        // 故障管理ID:0000767 削除終了
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHOR KEIHOR, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_XFERUNIT XFERUNIT, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("KEIHOR.A_BILL_ID = ? AND ");
        sb.append("KEIHOR.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        sb.append("KEIHOR.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("(KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SLU_COMM_ERROR + " OR ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MLU_COMM_ERROR + " OR ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.FU_COMM_ERROR + " ) AND ");
        sb.append("KEIHOR.A_GEN_ID IS NOT NULL AND ");
        sb.append("KEIHOR.A_KSOUCHI_RID = XFERUNIT.A_XFERUNIT_RID AND ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID = KAI.A_SISNKAI_RID AND ");
        // 故障管理ID:0000767 変更開始
        //// v3_2-365 変更開始
        ////sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");
        //sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID AND ");
        //// 故障管理ID:0000528 削除開始
        //// sb.append("KEIHOR.A_KEIHO_ID = SOTITOK.A_KEIHO_ID AND ");
        //// sb.append("KEIHOR.A_KEIHO_ID = KEHOTOK.A_KEIHO_ID ");
        //// 故障管理ID:0000528 削除完了
        //// v3_2-365 変更終了

        //// 故障管理ID:0000528 追加開始
        //sb.append("KEIHOR.A_SOTI_ID = ST.A_SOTI_ID(+) AND ");
        //sb.append(TokuiFlgConstants.TOKUI_LINK_SOTI +  " = ST.A_LINK_FLG(+) AND ");
        //sb.append("KEIHOR.A_SOTI_ID = KT.A_SOTI_ID(+) AND ");
        //sb.append("KEIHOR.A_KEIHO_SIBT_CD = KT.A_KEIHO_SIBT_CD(+) AND ");
        //sb.append("KEIHOR.A_KEIHO_SIST_CD = KT.A_KEIHO_SIST_CD(+) AND ");
        //sb.append("KEIHOR.A_KEIHOUSBT_CD  = KT.A_KEIHOUSBT_CD(+) AND ");
        //sb.append("KEIHOR.A_KEIHOU_CD     = KT.A_KEIHOU_CD(+) AND ");
        //sb.append(TokuiFlgConstants.TOKUI_LINK_KEIHO + " = KT.A_LINK_FLG(+) ");
        //// 故障管理ID:0000528 追加終了
        sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");
        // 故障管理ID:0000767 変更終了

        // v3_2-365 変更開始
        //sb.append("UNION ");
        sb.append("UNION ALL ");
        // v3_2-365 変更終了

        sb.append("SELECT ");
        // 故障管理ID:0000767 変更開始
        //// v3_2-365 変更開始
        ////sb.append(HINT + " ");
        //sb.append(KANNIRE_HINT + " ");
        //// 故障管理ID:0000528 変更開始
        //// sb.append("SOTITOK.S_TOK, ");
        //// sb.append("KEHOTOK.K_TOK, ");
        //sb.append("DECODE(ST.A_SOTI_ID,NULL," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") S_TOK, ");
        //sb.append("DECODE(KT.A_KEIHO_SIBT_CD,NULL," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") K_TOK, ");
        //// 故障管理ID:0000528 変更終了
        //// v3_2-365 変更終了
        sb.append(KANNIRE_HINT + " ");
        sb.append(createTokuiSql(ibo) + " ");
        // 故障管理ID:0000767 変更終了
        sb.append("KEIHOR.A_KEIHO_ID, ");
        sb.append("KEIHOR.A_GEN_ID, ");
        sb.append("KEIHOR.A_RECV_ID, ");
        sb.append("KEIHOR.A_KHAFU_DT, ");
        sb.append("KEIHOR.A_HE_HU_FLG, ");
        sb.append("KEIHOR.A_MB_FLG, ");
        sb.append("KEIHOR.A_SITEN_CD, ");
        sb.append("KEIHOR.A_SITEN_RID, ");
        sb.append("KEIHOR.A_EIGYO_CD, ");
        sb.append("KEIHOR.A_EIGYO_RID, ");
        sb.append("KEIHOR.A_SC_CD, ");
        sb.append("KEIHOR.A_SC_RID, ");
        sb.append("KEIHOR.A_BILL_ID, ");
        sb.append("KEIHOR.A_BILL_RID, ");
        sb.append("KEIHOR.A_SOTI_ID, ");
        sb.append("KEIHOR.A_KSOUCHI_RID, ");
        sb.append("KANNIRE.A_KANNIRE_CNM A_SOT_NM1, ");
        sb.append("KANNIRE.A_KANNIRE_KNM A_SOT_NM2, ");
        sb.append("KEIHOR.A_SISNKAI_BK_RID, ");
        sb.append("KEIHOR.A_SISNKAI_SO_CD, ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("KEIHOR.A_SISNJGSH_CD, ");
        sb.append("KEIHOR.A_SISNJGSH_RID, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("KANNIRE.A_KIKI_CD, ");
        sb.append("KEIHOR.A_RESIKEN_FLG, ");
        sb.append("KEIHOR.A_FLOOR_CD, ");
        sb.append("KEIHOR.A_FLOOR_NM, ");
        sb.append(SotiIfCdConstants.METALLIC + " A_SOTI_IF_CD, ");
        sb.append("KANNIRE.A_GOKI, ");
        sb.append("KEIHOR.A_UNIT_SU, ");
        sb.append("KEIHOR.A_KEIHODT_SBT, ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_NM, ");
        sb.append("KEIHOR.A_KYOYU_FLG, ");
        sb.append("KEIHOR.A_KEIHOU_CD, ");
        sb.append("KEIHOR.A_KEIHOU_NM, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_NM, ");
        sb.append("KEIHOR.A_TAIOCYU_FLG, ");
        sb.append("KEIHOR.A_SIKEN_FLG, ");
        sb.append("KEIHOR.A_SINSETU_FLG, ");
        sb.append("KEIHOR.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHOR.A_TIDENMSKC_FLG, ");
        sb.append("KEIHOR.A_ENSIKEN_FLG, ");
        sb.append("KEIHOR.A_TUSHINC_FLG, ");
        sb.append("KEIHOR.A_HOUDEN_FLG, ");
        //CWK2-0014MA 追加開始
        sb.append("KEIHOR.A_BKEI_FLG, ");
        //CWK2-0014MA 追加終了
        sb.append("KAI.A_GYK_FLG, ");
        sb.append("KEIHOR.A_TIKITANSISBT_CD, ");
        sb.append("KEIHOR.A_KEISOKU_GID, ");
        sb.append("KEIHOR.A_MIKAKU_FLG, ");
        sb.append("KEIHOR.A_SHINDAN_G, ");
        sb.append("KEIHOR.A_YOKUKAISBT_CD ");

        sb.append("FROM ");
        // 故障管理ID:0000528 変更開始
        // // v3_2-365 追加開始
        // sb.append("(SELECT ");
        // sb.append(TOKUI_SOTI_HINT + " ");
        // sb.append("SK.A_KEIHO_ID,DECODE(ST.A_SOTI_ID,NULL," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") S_TOK ");
        // sb.append("FROM ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_KEIHOR SK, ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_TOKUI  ST ");
        // sb.append("WHERE ");
        // sb.append("SK.A_BILL_ID = ? AND ");
        // sb.append("SK.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        // sb.append("SK.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        // sb.append("SK.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        // sb.append("SK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BKUPRE_COMM_ERROR + " AND ");
        // sb.append("SK.A_SOTI_ID = ST.A_SOTI_ID(+) AND ");
        // sb.append(TokuiFlgConstants.TOKUI_LINK_SOTI + "= ST.A_LINK_FLG(+)) SOTITOK, ");

        // sb.append("(SELECT ");
        // sb.append(TOKUI_KEIHO_HINT + " ");
        // sb.append("KK.A_KEIHO_ID,DECODE(COUNT(KT.A_KEIHO_SIBT_CD)," + COUNT_0 + "," + TokuiFlgConstants.FLG_OFF + "," + TokuiFlgConstants.FLG_ON + ") K_TOK ");
        // sb.append("FROM ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_KEIHOR KK, ");
        // sb.append(bo.getUseSchemaName());
        // sb.append("E_TOKUI  KT ");
        // sb.append("WHERE ");
        // sb.append("KK.A_BILL_ID = ? AND ");
        // sb.append("KK.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        // sb.append("KK.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        // sb.append("KK.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        // sb.append("KK.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BKUPRE_COMM_ERROR + " AND ");
        // // CW32-0398 SI追加行
        // sb.append("KK.A_SOTI_ID = KT.A_SOTI_ID(+) AND ");
        // sb.append("KK.A_KEIHO_SIBT_CD = KT.A_KEIHO_SIBT_CD(+) AND ");
        // sb.append("KK.A_KEIHO_SIST_CD = KT.A_KEIHO_SIST_CD(+) AND ");
        // sb.append("KK.A_KEIHOUSBT_CD  = KT.A_KEIHOUSBT_CD(+)  AND ");
        // sb.append("KK.A_KEIHOU_CD     = KT.A_KEIHOU_CD(+)     AND ");
        // sb.append(TokuiFlgConstants.TOKUI_LINK_KEIHO + "= KT.A_LINK_FLG(+) ");
        // sb.append("GROUP BY KK.A_KEIHO_ID) KEHOTOK, ");
        // // v3_2-365 追加終了
        // 故障管理ID:0000767 削除開始
        //sb.append(bo.getUseSchemaName());
        //sb.append("E_TOKUI ST, ");
        //sb.append(bo.getUseSchemaName());
        //sb.append("E_TOKUI KT, ");
        // 故障管理ID:0000528 変更終了
        // 故障管理ID:0000767 削除終了
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHOR KEIHOR, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KANNIRE KANNIRE, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("KEIHOR.A_BILL_ID = ? AND ");
        sb.append("KEIHOR.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        sb.append("KEIHOR.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BKUPRE_COMM_ERROR + " AND ");
        sb.append("KEIHOR.A_GEN_ID IS NOT NULL AND ");
        sb.append("KEIHOR.A_KSOUCHI_RID = KANNIRE.A_KANNIRE_RID AND ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID = KAI.A_SISNKAI_RID AND ");
        // 故障管理ID:0000767 変更開始
        //// v3_2-365 変更開始
        ////sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");
        //sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID AND ");
        //// 故障管理ID:0000528 削除開始
        //// sb.append("KEIHOR.A_KEIHO_ID = SOTITOK.A_KEIHO_ID AND ");
        //// sb.append("KEIHOR.A_KEIHO_ID = KEHOTOK.A_KEIHO_ID ");
        //// 故障管理ID:0000528 削除終了
        //// v3_2-365 変更終了

        //// 故障管理ID:0000528 追加開始
        //sb.append("KEIHOR.A_SOTI_ID = ST.A_SOTI_ID(+) AND ");
        //sb.append(TokuiFlgConstants.TOKUI_LINK_SOTI +  " = ST.A_LINK_FLG(+) AND ");
        //sb.append("KEIHOR.A_SOTI_ID = KT.A_SOTI_ID(+) AND ");
        //sb.append("KEIHOR.A_KEIHO_SIBT_CD = KT.A_KEIHO_SIBT_CD(+) AND ");
        //sb.append("KEIHOR.A_KEIHO_SIST_CD = KT.A_KEIHO_SIST_CD(+) AND ");
        //sb.append("KEIHOR.A_KEIHOUSBT_CD  = KT.A_KEIHOUSBT_CD(+) AND ");
        //sb.append("KEIHOR.A_KEIHOU_CD     = KT.A_KEIHOU_CD(+) AND ");
        //sb.append(TokuiFlgConstants.TOKUI_LINK_KEIHO + " = KT.A_LINK_FLG(+) ");
        //// 故障管理ID:0000528 追加終了
        sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");
        // 故障管理ID:0000767 変更終了

        sb.append(") ");

        sb.append("ORDER BY A_KEIHO_ID");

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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {

        PublisherParameterBO bo = (PublisherParameterBO)ibo;

        int index = 1;
        ps.setString(index++, bo.getBillId());
        ps.setString(index++, bo.getBillId());
        ps.setString(index++, bo.getBillId());
        ps.setString(index++, bo.getBillId());
        ps.setString(index++, bo.getBillId());
        // v3_2-365 追加開始
        ps.setString(index++, bo.getBillId());
        ps.setString(index++, bo.getBillId());
        ps.setString(index++, bo.getBillId());
        // 故障管理ID:0000528 削除開始
        // ps.setString(index++, bo.getBillId());
        // ps.setString(index++, bo.getBillId());
        // ps.setString(index++, bo.getBillId());
        // ps.setString(index++, bo.getBillId());
        // ps.setString(index++, bo.getBillId());
        // ps.setString(index++, bo.getBillId());
        // ps.setString(index++, bo.getBillId());
        // ps.setString(index++, bo.getBillId());
        // ps.setString(index++, bo.getBillId());
        // ps.setString(index++, bo.getBillId());
        // 故障管理ID:0000528 削除終了
        // v3_2-365 追加終了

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
        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        while (rs.next()) {

            AlarmHistoryBO row = new AlarmHistoryBO();

            // v3_2-365 追加開始
            row.setBilTokuiInfoUmuFlg(rs.getInt("B_TOK"));
            row.setSotiTokuiInfoUmuFlg(rs.getInt("S_TOK"));
            row.setKeihoTokuiInfoUmuFlg(rs.getInt("K_TOK"));
            // v3_2-365 追加終了
            row.setKeihoId(rs.getLong("A_KEIHO_ID"));
            row.setGenId(rs.getLong("A_GEN_ID"));
            row.setRecvId(rs.getLong("A_RECV_ID"));
            row.setKhafuDt(rs.getTimestamp("A_KHAFU_DT"));
            row.setHeHuFlg(rs.getInt("A_HE_HU_FLG"));
            row.setMbFlg(rs.getInt("A_MB_FLG"));
            row.setSitenCd(rs.getInt("A_SITEN_CD"));
            row.setSitenHistoryId(rs.getLong("A_SITEN_RID"));
            row.setEigyoCd(rs.getInt("A_EIGYO_CD"));
            row.setEigyoHistoryId(rs.getLong("A_EIGYO_RID"));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setScHistoryId(rs.getLong("A_SC_RID"));
            row.setBillId(rs.getString("A_BILL_ID"));
            row.setBillHistoryId(rs.getLong("A_BILL_RID"));
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setSotiHistoryId(rs.getLong("A_KSOUCHI_RID"));
            row.setSotNm1(rs.getString("A_SOT_NM1"));
            row.setSotNm2(rs.getString("A_SOT_NM2"));
            row.setKSisnkaiHistoryId(rs.getLong("A_SISNKAI_BK_RID"));
            row.setSSisnkaiCd(rs.getInt("A_SISNKAI_SO_CD"));
            row.setSSisnkaiHistoryId(rs.getLong("A_SISNKAI_SO_RID"));
            row.setSSisnkaiNm(rs.getString("A_SISNKAI_NM"));
            row.setSisnjgshCd(rs.getInt("A_SISNJGSH_CD"));
            row.setSisnjgshHistoryId(rs.getLong("A_SISNJGSH_RID"));
            row.setSisnjgshNm(rs.getString("A_SISNJGSH_NM"));
            row.setKikiCd(rs.getLong("A_KIKI_CD"));
            row.setResikenFlg(rs.getInt("A_RESIKEN_FLG"));
            row.setFloorCd(rs.getInt("A_FLOOR_CD"));
            row.setFloorNm(rs.getString("A_FLOOR_NM"));
            row.setSotiIfCd(rs.getInt("A_SOTI_IF_CD"));
            row.setGoki(rs.getInt("A_GOKI"));
            row.setUnitSu(rsWrap.getIntNull("A_UNIT_SU"));
            row.setKeihodtSbt(rs.getInt("A_KEIHODT_SBT"));
            row.setKeihoSibtCd(rs.getInt("A_KEIHO_SIBT_CD"));
            row.setKeihoSistCd(rs.getInt("A_KEIHO_SIST_CD"));
            row.setKeihousbtCd(rs.getInt("A_KEIHOUSBT_CD"));
            row.setKeihousbtNm(rs.getString("A_KEIHOUSBT_NM"));
            row.setKyoyuFlg(rs.getInt("A_KYOYU_FLG"));
            row.setKeihouCd(rs.getInt("A_KEIHOU_CD"));
            row.setKeihouNm(rs.getString("A_KEIHOU_NM"));
            //CWK2-0313PT2 修正開始
//          row.setTaioubunruiCd(rs.getInt("A_TAIOUBUNRUI_CD"));
            row.setTaioubunruiCd(rsWrap.getIntNull("A_TAIOUBUNRUI_CD"));
            //CWK2-0313PT2 修正終了
            row.setTaioubunruiNm(rs.getString("A_TAIOUBUNRUI_NM"));
            row.setTaiocyuFlg(rs.getInt("A_TAIOCYU_FLG"));
            row.setSikenFlg(rs.getInt("A_SIKEN_FLG"));
            row.setSinsetuFlg(rs.getInt("A_SINSETU_FLG"));
            row.setKeihoMskcFlg(rs.getInt("A_KEIHO_MSKC_FLG"));
            row.setTidenmskcFlg(rs.getInt("A_TIDENMSKC_FLG"));
            row.setEnsikenFlg(rs.getInt("A_ENSIKEN_FLG"));
            row.setTushincFlg(rs.getInt("A_TUSHINC_FLG"));
            row.setHoudenFlg(rs.getInt("A_HOUDEN_FLG"));
            //CWK2-0014MA 追加開始
            row.setBkeiFlg(rs.getInt("A_BKEI_FLG"));
            //CWK2-0014MA 追加終了
            row.setGykFlg(rs.getInt("A_GYK_FLG"));
            row.setTikitansisbtCd(rs.getInt("A_TIKITANSISBT_CD"));
            row.setKeisokuGid(rs.getLong("A_KEISOKU_GID"));
            row.setMikakuFlg(rs.getInt("A_MIKAKU_FLG"));
            row.setShindanG(rs.getString("A_SHINDAN_G"));
            row.setYokukaisbtCd(rs.getInt("A_YOKUKAISBT_CD"));

            if (MHH.isDebug()) {
                MHH.debug(row.toString());
            }

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: SelectKeihorPrimeOpcCommTrblNoConfirmRestDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */