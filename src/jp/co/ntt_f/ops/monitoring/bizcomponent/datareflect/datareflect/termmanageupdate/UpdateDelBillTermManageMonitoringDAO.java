package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;

/**
 * <p>[概 要] 削除ビルを監視している監視端末の端末管理情報を更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2010/04/19 故障管理ID:0000550 新規</p>
 * <p>Copyright(c) 2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2010/04/19 方 頴慧 初版
 * @see AbstractUpdateDAO
 */
public final class UpdateDelBillTermManageMonitoringDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpdateDelBillTermManageMonitoringDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "UPDATE_DELBILL_TERMMANAGE_MONITOR";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "UpdateDelBillTermManageMonitoringDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createUpdHint("INDEX(TERM E_TERM_U1)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT1
        = DBUtil.createUpdHint("LEADING(KOAREA2) INDEX(KOAREA1 E_KTERM_KOAREA_N1) "
                + "INDEX(KOAREA2 E_KTERM_KOAREA_N3) USE_NL(KOAREA1)", CLASS_NAME);

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(UpdateDelBillTermManageMonitoringDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public UpdateDelBillTermManageMonitoringDAO(String newFunctionName, String newUserId) {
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

        sb.append(" UPDATE ");
        sb.append(HINT);
        sb.append("     E_TERM TERM ");
        sb.append(" SET  ");
        sb.append("     TERM.A_INIT_LOAD_KBN_CD = " + InitLoadKbnCdConstants.ALL + ", ");
        sb.append("     TERM.A_KANSI_FLG = " + KansiFlagConstants.BASIC + ",  ");
        sb.append("     TERM.A_TERM_POS_CD = ( ");
        sb.append("     CASE ");
        sb.append("     WHEN A_TERM_POS_CD = " + TermPosCdConstants.INDIVIDUAL + " ");
        sb.append("     OR A_TERM_POS_CD = " + TermPosCdConstants.BASIC + " ");
        sb.append("     THEN " + TermPosCdConstants.BASIC + " ");
        sb.append("     WHEN A_TERM_POS_CD = " + TermPosCdConstants.SUSPENSION + "  ");
        sb.append("     THEN " + TermPosCdConstants.SUSPENSION + " ");
        sb.append("     WHEN A_TERM_POS_CD = " + TermPosCdConstants.TROUBLE + " ");
        sb.append("     THEN " + TermPosCdConstants.TROUBLE + "  ");
        sb.append("     END ), ");
        sb.append("     TERM.A_REC_TIMESTAMP = SYSDATE ,");
        sb.append("     TERM.A_REC_UPDATE_ID = ? ");
        sb.append(" WHERE (TERM.A_USERKBN_CD = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " ");
        sb.append(" OR TERM.A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ") ");
        sb.append(" AND 1 = ( ");
        sb.append("     SELECT ");
        sb.append(HINT1);
        sb.append("         COUNT(KOAREA1.A_BILL_ID) ");
        sb.append("     FROM E_KTERM_KOAREA KOAREA1, ");
        sb.append("         E_KTERM_KOAREA KOAREA2 ");
        sb.append("     WHERE KOAREA2.A_BILL_ID = ? ");
        sb.append("     AND KOAREA2.A_TERM_ID = KOAREA1.A_TERM_ID ");
        sb.append("     AND TERM.A_TERM_ID = KOAREA1.A_TERM_ID ) ");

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
        ps.setString(index++, param.getBillId()); // ビルＩＤ

        return ps;
    }
}

/*
 * $Log: UpdateDelBillTermManageMonitoringDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */