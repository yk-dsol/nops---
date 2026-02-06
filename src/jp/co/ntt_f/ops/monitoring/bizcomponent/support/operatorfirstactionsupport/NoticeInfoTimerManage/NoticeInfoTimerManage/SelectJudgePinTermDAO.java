package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;

/**
 * <p>[概 要] ビルを監視している端末がピンポイント端末であるかを取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/04/04 CW32-0440SI 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/04/04 井堀 亮佑 CW32-0440SI 初版
 */
public final class SelectJudgePinTermDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectJudgePinTermDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ピンポイント端末取得処理";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SelectJudgePinTermDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("LEADING(TAISYO) INDEX(TAISYO E_ALM_TAISYO_MGT_N1) "
                + " INDEX(TERM1 E_KTERM_KOAREA_N3) INDEX(KEIHO E_KEIHO_P) "
                + " INDEX(KNS E_KNS_KEI_KBN_N2) USE_NL(TERM1 KEIHO KNS) ", CLASS_NAME);

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectJudgePinTermDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public SelectJudgePinTermDAO(String newUserId) {
         super(FUNCTION_NAME, newUserId);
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
        sb.append(HINT + " ");
        sb.append(" COUNT(PIN.A_PIN_PNT_ID) AS CNT ");

        sb.append("FROM ");
        sb.append(" E_PIN_PNT PIN, ");
        sb.append(" E_TERM TERM ");

        sb.append("WHERE ");
        sb.append(" PIN.A_BILL_ID = ? AND ");
        sb.append(" PIN.A_TERM_ID = TERM.A_TERM_ID AND ");
        sb.append(" TERM.A_USERKBN_CD = "
                + UserDivCdConstants.MONITORING_TERMINAL_USER + " AND ");
        sb.append(" TERM.A_KTERM_SBT = "  + KTermSbtConstants.PINPOINT  + " AND ");
        sb.append(" TERM.A_TERM_POS_CD = " + TermPosCdConstants.INDIVIDUAL);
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

        InputNoticeInfoBO param = (InputNoticeInfoBO)ibo;

        int index = 1;
        ps.setString(index++, param.getBillId());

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
        ArrayList list = new ArrayList();

        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        rsWrap.next();
        // 件数
        list.add(rsWrap.getIntegerClass("CNT"));
        return list;
    }
}

/*
 * $Log: SelectJudgePinTermDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */