package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.EditInfoAlarmBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル情報取得DAOです。</p>
 * <p>[詳 細] 警報の発生しているビルの情報を取得する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/28 v3_2-35 新規
 *            2008/04/15 CW32-0473SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/28 井堀 亮佑 初版
 * @author 2008/04/15 井堀 亮佑 CW32-0473SI 修正
 */
public final class SelectNoticeInfoBillInfoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectNoticeInfoBillInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル情報取得DAO";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectNoticeInfoBillInfoDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectNoticeInfoBillInfoDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * ヒント句１です。
     */
    private static final String HINT1 =
        DBUtil.createSelHint("LEADING(BILL)  "
                + "INDEX(BILL E_KIKIBILL_N1) INDEX(EIGYO E_EIGYO_N1) "
                + "INDEX(SC E_SC_N1) INDEX(SINSNKAI E_SISNKAI_N1) "
                + "INDEX(MCODE E_MULTIPURP_CODE_N1) USE_NL(SC EIGYO MCODE) ",
                "SelectNoticeInfoBillInfoDAO");

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {
        String selectSql =
        "SELECT "
        + HINT1 + " "
            + "BILL.A_BILL_NM,"
            + "BILL.A_BILL_KNM,"
            + "EIGYO.A_EIGYO_CD,"
            + "EIGYO.A_EIGYO_NM,"
            + "SC.A_SC_CD,"
            + "SC.A_SC_NM,"
            + "SINSNKAI.A_SISNKAI_NM,"
            + "MCODE.A_CODE_PROP_NM "
        + "FROM "
            + "E_KIKIBILL BILL, "
            + "E_EIGYO EIGYO, "
            + "E_SC SC, "
            + "E_MULTIPURP_CODE MCODE,"
            + "E_SISNKAI SINSNKAI "
        + "WHERE "
            + "BILL.A_BILL_ID  = ? AND "
            + "BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND "
            + "EIGYO.A_EIGYO_CD = BILL.A_EIGYO_CD AND "
            + "EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND "
            + "SC.A_SC_CD =  BILL.A_SC_CD AND "
            + "SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND "
            + "MCODE.A_MULTCODE_ID = '002013' AND "
            + "BILL.A_BLRANK_CD = MCODE.A_CODE_PROP(+) AND "
            + "SINSNKAI.A_SISNKAI_CD = BILL.A_SISNKAI_CD AND "
            + "SINSNKAI.A_GENYOU_FLG =" + GenyouFlgConstants.FLAG_ON;
        return selectSql;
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

        EditInfoAlarmBO alarmBo = (EditInfoAlarmBO)ibo;
        ps.setString(1, alarmBo.getBillId());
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
        ResultSetWrap wrap = new ResultSetWrap(rs);

        while (wrap.next()) {
            BillInfoGetBO row = new BillInfoGetBO();
            row.setBillNm(rs.getString("A_BILL_NM"));
            // CW32-0473SI 修正開始
            // row.setBillKnm(rs.getString("A_BILL_KNM"));
            // ビル読み仮名称がnullの場合は空文字を設定する。
            if (rs.getString("A_BILL_KNM") == null) {
                row.setBillKnm("");
            } else {
                row.setBillKnm(rs.getString("A_BILL_KNM"));
            }
            // CW32-0473SI 修正終了
            row.setEigyoCd(rs.getInt("A_EIGYO_CD"));
            row.setEigyoNm(rs.getString("A_EIGYO_NM"));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setScNm(rs.getString("A_SC_NM"));
            row.setSisanNm(rs.getString("A_SISNKAI_NM"));
            row.setBillRank(rs.getString("A_CODE_PROP_NM"));
            list.add(row);
        }
        return list;
    }
}
