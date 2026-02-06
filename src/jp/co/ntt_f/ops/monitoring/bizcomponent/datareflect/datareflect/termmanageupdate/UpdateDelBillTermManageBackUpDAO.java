package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;

/**
 * <p>[概 要] 削除ビルを監視している予備端末の端末管理情報を更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2010/04/20 故障管理ID:0000550 新規</p>
 * <p>Copyright(c) 2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2010/04/20 方 頴慧 初版
 * @see AbstractUpdateDAO
 */
public final class UpdateDelBillTermManageBackUpDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpdateDelBillTermManageBackUpDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "UPDATE_DELBILL_TERMMANAGE_BACKUP";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "UpdateDelBillTermManageBackUpDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createUpdHint("INDEX(TERM E_TERM_U1)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT1
        = DBUtil.createUpdHint("INDEX(TERM1 E_TERM_U1) INDEX(YOBI E_TERM_U1)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT2
        = DBUtil.createUpdHint("LEADING(KOAREA) INDEX(KOAREA E_KTERM_KOAREA_N3) "
        		+ "INDEX(AREA1 E_KANSI_AREA_U1) INDEX(KKBN E_KNS_KEI_KBN_N3) USE_NL(AREA1 KKBN) ", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT3
        = DBUtil.createUpdHint("LEADING(KKB1) INDEX(AREA0 E_KANSI_AREA_U1) INDEX(BILL E_KIKIBILL_N6)"
                + " INDEX(KKB1 E_KNS_KEI_KBN_N2) USE_NL(AREA0 KKB1 BILL)  ", CLASS_NAME);
    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(UpdateDelBillTermManageBackUpDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public UpdateDelBillTermManageBackUpDAO(String newFunctionName, String newUserId) {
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

        sb.append("UPDATE ");
        sb.append(HINT);
        sb.append(" E_TERM TERM ");
        sb.append("SET  ");
        sb.append("TERM.A_YOBI_TERM_ID = NULL, ");
        sb.append("TERM.A_REC_TIMESTAMP = SYSDATE, ");
        sb.append("TERM.A_REC_UPDATE_ID = ? ");
        sb.append("WHERE  ");
        sb.append("    (TERM.A_USERKBN_CD = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " ");
        sb.append("    OR TERM.A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ") ");
        sb.append("AND TERM.A_TERM_ID IN ( ");
        sb.append("    SELECT ");
        sb.append(HINT1);
        sb.append("        TERM1.A_TERM_ID ");
        sb.append("    FROM E_TERM TERM1, ");
        sb.append("         E_TERM YOBI, ");
        sb.append("         ( ");
        sb.append("             SELECT ");
        sb.append(HINT2);
        sb.append("             DISTINCT KKBN.A_TERM_ID ");
        sb.append("             FROM E_KTERM_KOAREA KOAREA, ");
        sb.append("                  E_KANSI_AREA AREA1, ");
        sb.append("                  E_KNS_KEI_KBN KKBN ");
        sb.append("             WHERE  ");
        sb.append("                 KOAREA.A_BILL_ID = ? ");
        sb.append("             AND AREA1.A_SC_CD = KOAREA.A_SC_CD ");
        sb.append("             AND AREA1.A_KANSIP_CD = '" + KansipCdConstants.USINGPATTERN + "' ");
        sb.append("             AND AREA1.A_TERM_GID = KKBN.A_TERM_GID ");
        sb.append("             AND KKBN.A_KANSIP_CD = '" + KansipCdConstants.USINGPATTERN + "' ) TERM2 ");
        sb.append("    WHERE  ");
        sb.append("        TERM1.A_KTERM_SBT = " + KTermSbtConstants.MONITORING + " AND ");
        sb.append("        TERM1.A_TERM_ID = TERM2.A_TERM_ID ");
        sb.append("    AND 0 = ( ");
        sb.append("        SELECT ");
        sb.append(HINT3);
        sb.append("        COUNT(BILL.A_BILL_ID) ");
        sb.append("        FROM E_KIKIBILL BILL, ");
        sb.append("             E_KANSI_AREA AREA0, ");
        sb.append("             E_KNS_KEI_KBN KKB1 ");
        sb.append("        WHERE KKB1.A_TERM_ID = TERM2.A_TERM_ID ");
        sb.append("        AND KKB1.A_KANSIP_CD = '" + KansipCdConstants.USINGPATTERN + "' ");
        sb.append("        AND AREA0.A_TERM_GID = KKB1.A_TERM_GID ");
        sb.append("        AND AREA0.A_KANSIP_CD = '" + KansipCdConstants.USINGPATTERN + "' ");
        sb.append("        AND BILL.A_SC_CD = AREA0.A_SC_CD ");
        sb.append("        AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ) ");
        sb.append("    AND TERM1.A_YOBI_TERM_ID = YOBI.A_TERM_ID ");
        sb.append("    AND YOBI.A_KTERM_SBT = " + KTermSbtConstants.SPARE);
        sb.append("   ) ");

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

        ps.setString(index++, param.getRecUpdateId());
        ps.setString(index++, param.getBillId());

        return ps;
    }
}

/*
 * $Log: UpdateDelBillTermManageBackUpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */