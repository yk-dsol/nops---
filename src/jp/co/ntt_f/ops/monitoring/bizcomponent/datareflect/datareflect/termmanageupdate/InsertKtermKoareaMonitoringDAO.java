package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 追加ビルを監視端末用個別区域に登録する処理を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2010/04/16 故障管理ID:0000550 新規</p>
 * <p>Copyright(c) 2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2010/04/16 方 頴慧 初版
 * @see AbstractInsertDAO
 */
public final class InsertKtermKoareaMonitoringDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertKtermKoareaMonitoringDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "INSERT_KTERM_KOAREA_MONITORING";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "InsertKtermKoareaMonitoringDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createInsHint("INDEX(AREA E_KANSI_AREA_U1) INDEX(BILL E_KIKIBILL_N1) "
              + "INDEX(KKBN E_KNS_KEI_KBN_N3) USE_NL(AREA KKBN)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT1
        = DBUtil.createInsHint(" INDEX(KKB2 E_KNS_KEI_KBN_N2) ", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT2
        = DBUtil.createInsHint(" INDEX(AREA E_KANSI_AREA_U1) INDEX(BILL E_KIKIBILL_N1) "
              + "INDEX(KKBN E_KNS_KEI_KBN_N3) INDEX(TERM E_TERM_U1) USE_NL(AREA KKBN TERM)" , CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT3
        = DBUtil.createInsHint(" INDEX(AREA E_KANSI_AREA_U1) INDEX(BILL E_KIKIBILL_N1) INDEX(KKBN E_KNS_KEI_KBN_N3)"
              + " INDEX(TERM E_TERM_U1) INDEX(YOBI E_TERM_U1) USE_NL(AREA KKBN TERM YOBI)" , CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT4
        = DBUtil.createInsHint("INDEX(TERM INDEX(TERM E_TERM_U1)" , CLASS_NAME);

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(InsertKtermKoareaMonitoringDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public InsertKtermKoareaMonitoringDAO(String newFunctionName, String newUserId) {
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

        StringBuffer sb = new StringBuffer();

        sb.append("INSERT ");
        sb.append("INTO  ");
        sb.append("E_KTERM_KOAREA  ");
        sb.append("SELECT ");
        sb.append("    (A_KTERM_KOAREA_ID_SEQ.NEXTVAL), ");
        sb.append("    SITEN, ");
        sb.append("    EIGYO, ");
        sb.append("    SC, ");
        sb.append("    BILL, ");
        sb.append("    TERM, ");
        sb.append("    SYSDATE, ");
        sb.append("    ? ");
        sb.append(" FROM(     ");

        sb.append("(SELECT");
        sb.append(HINT);
        sb.append("    DISTINCT ");
        sb.append("    AREA.A_SITEN_CD SITEN, ");
        sb.append("    AREA.A_EIGYO_CD EIGYO, ");
        sb.append("    AREA.A_SC_CD    SC, ");
        sb.append("    BILL.A_BILL_ID  BILL, ");
        sb.append("    KKBN.A_TERM_ID  TERM ");
        sb.append(" FROM  ");
        sb.append("    E_KANSI_AREA  AREA, ");
        sb.append("    E_KIKIBILL    BILL, ");
        sb.append("    E_KNS_KEI_KBN KKBN  ");
        sb.append(" WHERE ");
        sb.append("    BILL.A_BILL_ID    = ? AND ");
        sb.append("    BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND");
        sb.append("    AREA.A_SC_CD      = BILL.A_SC_CD AND");
        sb.append("    AREA.A_KANSIP_CD  = '" + KansipCdConstants.USINGPATTERN + "' AND");
        sb.append("    AREA.A_TERM_GID   = KKBN.A_TERM_GID AND");
        sb.append("    KKBN.A_KANSIP_CD  = '" + KansipCdConstants.USINGPATTERN + "' AND");
        sb.append("    KKBN.A_KEIHO_KAKUNIN_FLG  = " + KeihoKakuninFlgConstants.FLAG_OFF + " AND");
        sb.append("    NOT EXISTS(");
        sb.append("SELECT ");
        sb.append(HINT1);
        sb.append("  'X' ");
        sb.append("  FROM ");
        sb.append("    E_KNS_KEI_KBN KKB2 ");
        sb.append("  WHERE ");
        sb.append("    KKBN.A_TERM_ID    = KKB2.A_TERM_ID AND");
        sb.append("    KKB2.A_KANSIP_CD  = '" + KansipCdConstants.USINGPATTERN + "' AND");
        sb.append("    KKB2.A_KEIHO_KAKUNIN_FLG  = " + KeihoKakuninFlgConstants.FLAG_ON + " ");
        sb.append("))");
        sb.append("UNION ");

        sb.append("(SELECT ");
        sb.append(HINT);
        sb.append("    DISTINCT ");
        sb.append("    AREA.A_SITEN_CD SITEN, ");
        sb.append("    AREA.A_EIGYO_CD EIGYO, ");
        sb.append("    AREA.A_SC_CD    SC, ");
        sb.append("    BILL.A_BILL_ID  BILL, ");
        sb.append("    KKBN.A_TERM_ID  TERM");
        sb.append("  FROM ");
        sb.append("    E_KANSI_AREA  AREA, ");
        sb.append("    E_KIKIBILL    BILL, ");
        sb.append("    E_KNS_KEI_KBN KKBN");
        sb.append("  WHERE ");
        sb.append("    BILL.A_BILL_ID    = ? AND");
        sb.append("    BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND");
        sb.append("    AREA.A_SC_CD      = BILL.A_SC_CD AND");
        sb.append("    AREA.A_KANSIP_CD  = '" + KansipCdConstants.USINGPATTERN + "' AND");
        sb.append("    AREA.A_TERM_GID   = KKBN.A_TERM_GID AND");
        sb.append("    KKBN.A_KANSIP_CD  = '" + KansipCdConstants.USINGPATTERN + "' AND");
        sb.append("    KKBN.A_KEIHO_KAKUNIN_FLG  = " + KeihoKakuninFlgConstants.FLAG_ON + " AND");
        sb.append("    NOT EXISTS( ");
        sb.append("SELECT ");
        sb.append(HINT4);
        sb.append("  'X' ");
        sb.append("  FROM ");
        sb.append("  E_TERM TERM ");
        sb.append("  WHERE ");
        sb.append("  TERM.A_KTERM_SBT = " + KTermSbtConstants.SPARE + " ");
        sb.append(" )) ");
        sb.append("  UNION ");

        sb.append("(SELECT ");
        sb.append(HINT2);
        sb.append("    DISTINCT");
        sb.append("    AREA.A_SITEN_CD SITEN, ");
        sb.append("    AREA.A_EIGYO_CD EIGYO, ");
        sb.append("    AREA.A_SC_CD    SC, ");
        sb.append("    BILL.A_BILL_ID  BILL, ");
        sb.append("    KKBN.A_TERM_ID  TERM");
        sb.append("  FROM");
        sb.append("    E_KANSI_AREA  AREA, ");
        sb.append("    E_KIKIBILL    BILL, ");
        sb.append("    E_KNS_KEI_KBN KKBN, ");
        sb.append("    E_TERM        TERM ");
        sb.append("  WHERE");
        sb.append("    BILL.A_BILL_ID    = ? AND");
        sb.append("    BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND");
        sb.append("    AREA.A_SC_CD      = BILL.A_SC_CD AND");
        sb.append("    AREA.A_KANSIP_CD  = '" + KansipCdConstants.USINGPATTERN + "' AND");
        sb.append("    AREA.A_TERM_GID   = KKBN.A_TERM_GID AND");
        sb.append("    KKBN.A_KANSIP_CD  = '" + KansipCdConstants.USINGPATTERN + "' AND");
        sb.append("    KKBN.A_KEIHO_KAKUNIN_FLG  = " + KeihoKakuninFlgConstants.FLAG_ON + " AND");
        sb.append("    KKBN.A_TERM_ID    = TERM.A_TERM_ID AND");
        sb.append("    TERM.A_KTERM_SBT  = " + KTermSbtConstants.MONITORING + " AND");
        sb.append("    TERM.A_YOBI_TERM_ID IS NULL AND");
        sb.append("   (TERM.A_TERM_POS_CD = " + TermPosCdConstants.INDIVIDUAL + " OR ");
        sb.append("    TERM.A_TERM_POS_CD = " + TermPosCdConstants.BASIC + ") AND ");
        sb.append("  EXISTS(");
        sb.append("SELECT ");
        sb.append(HINT4);
        sb.append("  'X' ");
        sb.append("  FROM");
        sb.append("  E_TERM TERM");
        sb.append("  WHERE ");
        sb.append("  TERM.A_KTERM_SBT = " + KTermSbtConstants.SPARE + " ");
        sb.append(" )) ");
        sb.append("  UNION");

        sb.append("(SELECT ");
        sb.append(HINT3);
        sb.append("    DISTINCT");
        sb.append("    AREA.A_SITEN_CD SITEN, ");
        sb.append("    AREA.A_EIGYO_CD EIGYO, ");
        sb.append("    AREA.A_SC_CD    SC, ");
        sb.append("    BILL.A_BILL_ID  BILL, ");
        sb.append("    YOBI.A_TERM_ID  TERM");
        sb.append("  FROM ");
        sb.append("    E_KANSI_AREA  AREA, ");
        sb.append("    E_KIKIBILL    BILL, ");
        sb.append("    E_KNS_KEI_KBN KKBN, ");
        sb.append("    E_TERM        TERM, ");
        sb.append("    E_TERM        YOBI");
        sb.append("  WHERE ");
        sb.append("    BILL.A_BILL_ID    = ? AND");
        sb.append("    BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND");
        sb.append("    AREA.A_SC_CD      = BILL.A_SC_CD AND");
        sb.append("    AREA.A_KANSIP_CD  = '" + KansipCdConstants.USINGPATTERN + "' AND");
        sb.append("    AREA.A_TERM_GID   = KKBN.A_TERM_GID AND");
        sb.append("    KKBN.A_KANSIP_CD  = '" + KansipCdConstants.USINGPATTERN + "' AND");
        sb.append("    KKBN.A_KEIHO_KAKUNIN_FLG  = " + KeihoKakuninFlgConstants.FLAG_ON + " AND");
        sb.append("    KKBN.A_TERM_ID    = TERM.A_TERM_ID AND");
        sb.append("    TERM.A_KTERM_SBT  = " + KTermSbtConstants.MONITORING + " AND");
        sb.append("    TERM.A_YOBI_TERM_ID = YOBI.A_TERM_ID AND");
        sb.append("    YOBI.A_KTERM_SBT  = " + KTermSbtConstants.SPARE + "");
        sb.append(" )");
        sb.append("  UNION ");

        sb.append("(SELECT ");
        sb.append(HINT3);
        sb.append("    DISTINCT");
        sb.append("    AREA.A_SITEN_CD SITEN, ");
        sb.append("    AREA.A_EIGYO_CD EIGYO, ");
        sb.append("    AREA.A_SC_CD    SC, ");
        sb.append("    BILL.A_BILL_ID  BILL, ");
        sb.append("    YOBI.A_TERM_ID  TERM ");
        sb.append("  FROM ");
        sb.append("    E_KANSI_AREA  AREA, ");
        sb.append("    E_KIKIBILL    BILL, ");
        sb.append("    E_KNS_KEI_KBN KKBN, ");
        sb.append("    E_TERM        TERM, ");
        sb.append("    E_TERM        YOBI");
        sb.append("  WHERE");
        sb.append("    BILL.A_BILL_ID    = ? AND");
        sb.append("    BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND");
        sb.append("    AREA.A_SC_CD      = BILL.A_SC_CD AND");
        sb.append("    AREA.A_KANSIP_CD  = '" + KansipCdConstants.USINGPATTERN + "' AND");
        sb.append("    AREA.A_TERM_GID   = KKBN.A_TERM_GID AND");
        sb.append("    KKBN.A_KANSIP_CD  = '" + KansipCdConstants.USINGPATTERN + "' AND");
        sb.append("    KKBN.A_KEIHO_KAKUNIN_FLG  = " + KeihoKakuninFlgConstants.FLAG_ON + " AND");
        sb.append("    KKBN.A_TERM_ID    = TERM.A_TERM_ID AND");
        sb.append("    TERM.A_KTERM_SBT  = " + KTermSbtConstants.MONITORING + " AND");
        sb.append("    TERM.A_YOBI_TERM_ID IS NULL AND");
        sb.append("    (TERM.A_TERM_POS_CD = " + TermPosCdConstants.SUSPENSION + " OR ");
        sb.append("    TERM.A_TERM_POS_CD = " + TermPosCdConstants.TROUBLE + ") AND");
        sb.append("    YOBI.A_KTERM_SBT  = " + KTermSbtConstants.SPARE + " AND");
        sb.append("  EXISTS(");
        sb.append("SELECT ");
        sb.append(HINT4);
        sb.append("  'X' ");
        sb.append("  FROM ");
        sb.append("  E_TERM TERM ");
        sb.append("  WHERE ");
        sb.append("  TERM.A_KTERM_SBT = " + KTermSbtConstants.SPARE + " ");
        sb.append(" ))");
        sb.append(" )");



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

        AddDelBillBO param = (AddDelBillBO)ibo;

        int index = 1;

        ps.setString(index++, param.getRecUpdateId()); // 更新者ＩＤ
        ps.setString(index++, param.getBillId());      //ビルＩＤ
        ps.setString(index++, param.getBillId());      //ビルＩＤ
        ps.setString(index++, param.getBillId());      //ビルＩＤ
        ps.setString(index++, param.getBillId());      //ビルＩＤ
        ps.setString(index++, param.getBillId());      //ビルＩＤ

        return ps;
    }
}

/*
 * $Log: InsertKtermKoareaMonitoringDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */