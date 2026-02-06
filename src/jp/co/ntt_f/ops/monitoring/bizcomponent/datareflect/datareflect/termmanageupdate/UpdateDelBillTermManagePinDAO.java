package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;

/**
 * <p>[概 要] 削除ビルを監視しているピンポイント端末の端末管理情報を更新します。</p>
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
public final class UpdateDelBillTermManagePinDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpdateDelBillTermManagePinDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "UPDATE_DELBILL_TERMMANAGE_PIN";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "UpdateDelBillTermManagePinDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createInsHint("INDEX(TERM E_TERM_U1)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT1
        = DBUtil.createInsHint("INDEX(PIN E_PIN_PNT_N2) INDEX(TRM E_TERM_U1) USE_NL(TRM)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT2
        = DBUtil.createInsHint("INDEX(PINP E_PIN_PNT_N2) INDEX(KOAREA E_KTERM_KOAREA_N1)"
                + " INDEX(TERM E_TERM_U1) USE_NL(KOAREA TERM)", CLASS_NAME);

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(UpdateDelBillTermManagePinDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public UpdateDelBillTermManagePinDAO(String newFunctionName, String newUserId) {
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
        sb.append("    E_TERM TERM ");
        sb.append("SET ");
        sb.append("    TERM.A_INIT_LOAD_KBN_CD = " + InitLoadKbnCdConstants.ALL + ",  ");
        sb.append("    TERM.A_KANSI_FLG = " + KansiFlagConstants.BASIC + ",  ");
        sb.append("    TERM.A_TERM_POS_CD =  ");
        sb.append("    (CASE ");
        sb.append("     WHEN ");
        sb.append("         A_TERM_POS_CD = " + TermPosCdConstants.INDIVIDUAL + "  ");
        sb.append("         OR A_TERM_POS_CD = " + TermPosCdConstants.BASIC + "  ");
        sb.append("     THEN " + TermPosCdConstants.BASIC + "  ");
        sb.append("     WHEN ");
        sb.append("         A_TERM_POS_CD = " + TermPosCdConstants.SUSPENSION + "  ");
        sb.append("     THEN " + TermPosCdConstants.SUSPENSION + " ");
        sb.append("     WHEN ");
        sb.append("         A_TERM_POS_CD = " + TermPosCdConstants.TROUBLE + "  ");
        sb.append("     THEN " + TermPosCdConstants.TROUBLE + " ");
        sb.append("     END ), ");
        sb.append("     TERM.A_REC_TIMESTAMP = SYSDATE, ");
        sb.append("     TERM.A_REC_UPDATE_ID = ? ");
        sb.append("WHERE ");
        sb.append("     TERM.A_KTERM_SBT   = " + KTermSbtConstants.PINPOINT + " AND ");
        sb.append("     TERM.A_TERM_ID     IN ( ");
        sb.append("         SELECT ");
        sb.append(HINT1);
        sb.append("             PIN.A_TERM_ID ");
        sb.append("         FROM ");
        sb.append("             E_PIN_PNT      PIN, ");
        sb.append("             E_TERM         TRM ");
        sb.append("         WHERE ");
        sb.append("             PIN.A_TERM_ID  = TRM.A_TERM_ID AND  ");
        sb.append("             (TRM.A_USERKBN_CD   = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " OR  ");
        sb.append("             TRM.A_USERKBN_CD  = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ") AND ");
        sb.append("             (TRM.A_TERM_POS_CD  =  " + TermPosCdConstants.INDIVIDUAL + " OR  ");
        sb.append("             TRM.A_TERM_POS_CD =  " + TermPosCdConstants.BASIC + ") AND  ");
        sb.append("             PIN.A_BILL_ID       = ? AND ");
        sb.append("             0 = ");
        sb.append("             (SELECT ");
        sb.append(HINT2);
        sb.append("                   COUNT(PINP.A_TERM_ID) ");
        sb.append("               FROM ");
        sb.append("                   E_PIN_PNT      PINP, ");
        sb.append("                   E_KTERM_KOAREA KOAREA, ");
        sb.append("                   E_TERM         TERM ");
        sb.append("               WHERE ");
        sb.append("                   PINP.A_TERM_ID       = TERM.A_TERM_ID AND  ");
        sb.append("                   (TERM.A_USERKBN_CD   = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " OR  ");
        sb.append("                   TERM.A_USERKBN_CD  = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ") AND ");
        sb.append("                   (TERM.A_TERM_POS_CD  =  " + TermPosCdConstants.INDIVIDUAL + " OR  ");
        sb.append("                   TERM.A_TERM_POS_CD =  " + TermPosCdConstants.BASIC + ") AND  ");
        sb.append("                    PINP.A_BILL_ID       = ? AND ");
        sb.append("                   KOAREA.A_TERM_ID     = PINP.A_TERM_ID AND ");
        sb.append("                   KOAREA.A_BILL_ID    != ?  ");
        sb.append("             ) ");
        sb.append("     ) ");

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
        ps.setString(index++, param.getBillId());
        ps.setString(index++, param.getBillId());

        return ps;
    }
}

/*
 * $Log: UpdateDelBillTermManagePinDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */