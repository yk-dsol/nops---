package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.TokuiFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル特異情報有無取得DAOです。</p>
 * <p>[詳 細] 警報の発生しているビルの情報を取得する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/28 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/28 井堀 亮佑 初版
 */
public final class SelectBillTokuiInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectBillTokuiInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル特異情報有無取得DAO";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectBillTokuiInfoGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectBillTokuiInfoGetDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }
    /**
     * ヒント句１です。
     */
    private static final String HINT1 =
        DBUtil.createSelHint("",
                "SelectBillTokuiInfoGetDAO");

    /**
     * ヒント句１です。
     */
    private static final String HINT2 =
        DBUtil.createSelHint("INDEX(BT E_TOKUI_N3)",
                "SelectBillTokuiinfoGetDAO");

    /**
     * ヒント句２です。
     */
    private static final String HINT3 =
        DBUtil.createSelHint("INDEX(BT E_TOKUI_N2)",
                "SelectBillTokuiinfoGetDAO");

    /**
     * ヒント句３です。
     */
    private static final String HINT4 =
        DBUtil.createSelHint("INDEX(BT E_TOKUI_N1)",
                "SelectBillTokuiinfoGetDAO");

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
                + "COUNT(CNT) AS CNT "
            + "FROM "
                + "(SELECT "
                + HINT2 + " "
                    + "'X' CNT "
                + "FROM "
                    + "E_TOKUI BT "
                + "WHERE "
                    + "BT.A_LINK_FLG = " + TokuiFlgConstants.TOKUI_LINK_EIGYO + " AND "
                    + "BT.A_EIGYO_CD = ? "
                + "UNION "
                + "SELECT "
                + HINT3 + ""
                    + "'X' CNT "
                + "FROM "
                    + "E_TOKUI BT "
                + "WHERE "
                    + "BT.A_LINK_FLG = " + TokuiFlgConstants.TOKUI_LINK_SC + " AND "
                    + "BT.A_SC_CD = ? "
                + "UNION "
                + "SELECT "
                + HINT4 + ""
                    + "'X' CNT "
                + "FROM "
                    + "E_TOKUI BT "
                + "WHERE "
                    + "BT.A_LINK_FLG = " + TokuiFlgConstants.TOKUI_LINK_BILL + " AND "
                    + "BT.A_BILL_ID = ? )";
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

        TokuiInfoUmuInputBO alarmBo = (TokuiInfoUmuInputBO)ibo;
        ps.setInt(1, alarmBo.getEigyoCd());
        ps.setInt(2, alarmBo.getScCd());
        ps.setString(3, alarmBo.getBillId());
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
        rsWrap.next();
        // 件数
        list.add(rsWrap.getIntegerClass("CNT"));
        return list;
    }
}
