package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 削除ビルを監視しているピンポイント端末を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2010/04/20 故障管理ID:0000550 新規</p>
 * <p>Copyright(c) 2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2010/04/20 方 頴慧 初版
 * @see AbstractSelectDAO
 */
public final class SelectDelBillPinpointTermDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectDelBillPinpointTermDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUCTION_NAME = "SELECT_DELBILL_PINTERM";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SelectDelBillPinpointTermDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("LEADING(PIN) INDEX(PIN E_PIN_PNT_N2) INDEX(TERM E_TERM_U1) USE_NL(TERM)", CLASS_NAME);

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectDelBillPinpointTermDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
    public SelectDelBillPinpointTermDAO(String newFunctionName, String newUserId) {
        super(FUCTION_NAME, null);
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

        sb.append("SELECT ");
        sb.append(HINT);
        sb.append("    PIN.A_TERM_ID ");
        sb.append("FROM ");
        sb.append("    E_PIN_PNT PIN, ");
        sb.append("    E_TERM TERM ");
        sb.append("WHERE  ");
        sb.append("    PIN.A_BILL_ID = ?  ");
        sb.append("AND   ");
        sb.append("    PIN.A_TERM_ID = TERM.A_TERM_ID  ");
        sb.append("AND ");
        sb.append("   (TERM.A_USERKBN_CD = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " ");
        sb.append("    OR TERM.A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ")  ");
        sb.append("AND ");
        sb.append("    (TERM.A_TERM_POS_CD = " + TermPosCdConstants.INDIVIDUAL + " ");
        sb.append("    OR TERM.A_TERM_POS_CD = " + TermPosCdConstants.BASIC + " ) ");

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

        AddDelBillBO bo = (AddDelBillBO)ibo;

        int index = 1;

        ps.setString(index++, bo.getBillId());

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
            list.add(rs.getString("A_TERM_ID"));

            if (MHH.isDebug()) {
                MHH.debug("A_TERM_ID=" + rs.getString("A_TERM_ID"));
            }
        }
        return list;
    }
}

/*
 * $Log: SelectDelBillPinpointTermDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */