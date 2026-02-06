package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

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
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 自動劣化判定運転状態登録項目取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/10 v2_2-51 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/10 野崎 啓史 初版
 */
final class AutoLostJudgeOpeStatGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: AutoLostJudgeOpeStatGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AutoLostJudgeOpeStatGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "自動劣化判定運転状態登録項目取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
            "LEADING(SOTI) USE_NL(SITEN EIGYO SC BILL FOOR) INDEX(SOTI E_SOTI_N13) INDEX(SITEN E_SITEN_N1)"
            + " INDEX(EIGYO E_EIGYO_N1) INDEX(SC E_SC_N2) INDEX(BILL E_KIKIBILL_N8) INDEX(FOOR E_STFOOR_P)"
            , "AutoLostJudgeOpeStatGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT "
        + HINT
        + " SOTI.A_SITEN_CD"
        + ", SITEN.A_SITEN_RID"
        + ", SOTI.A_EIGYO_CD"
        + ", EIGYO.A_EIGYO_RID"
        + ", SOTI.A_SC_CD"
        + ", SC.A_SC_RID"
        + ", SOTI.A_BILL_ID"
        + ", BILL.A_BILL_RID"
        + ", SOTI.A_FLOOR_CD"
        + ", FOOR.A_FLOOR_NM"
        + ", SOTI.A_SOTI_ID"
        + ", SOTI.A_KSOUCHI_RID"
        + " FROM"
        + " E_SOTI SOTI, E_SITEN SITEN, E_EIGYO EIGYO, E_SC SC, E_KIKIBILL BILL, E_STFOOR FOOR"
        + " WHERE"
        + " SOTI.A_SOTI_ID = ?"
        + " AND SOTI.A_GENYOU_FLG = ?"
        + " AND SITEN.A_SITEN_CD (+) = SOTI.A_SITEN_CD"
        + " AND SITEN.A_GENYOU_FLG (+) = ?"
        + " AND EIGYO.A_EIGYO_CD (+) = SOTI.A_EIGYO_CD"
        + " AND EIGYO.A_GENYOU_FLG (+) = ?"
        + " AND SC.A_SC_CD (+) = SOTI.A_SC_CD"
        + " AND SC.A_GENYOU_FLG (+) = ?"
        + " AND BILL.A_BILL_ID (+) = SOTI.A_BILL_ID"
        + " AND BILL.A_GENYOU_FLG (+) = ?"
        + " AND FOOR.A_FLOOR_CD (+) = SOTI.A_FLOOR_CD";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public AutoLostJudgeOpeStatGetDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    public String createSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

        AutoLostJudgeOpeStatEntryBO paramBo = (AutoLostJudgeOpeStatEntryBO) bo;
        int index = 0;
        ps.setString(++index, paramBo.getSotiId());
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        ResultSetWrap rsw = new ResultSetWrap(rs);
        List list = new ArrayList();
        while (rs.next()) {
            AutoLostJudgeOpeStatEntryBO res = new AutoLostJudgeOpeStatEntryBO();
            res.setSitenCd(rsw.getShortNull("A_SITEN_CD"));
            res.setSitenRid(rs.getLong("A_SITEN_RID"));
            res.setEigyoCd(rsw.getShortNull("A_EIGYO_CD"));
            res.setEigyoRid(rs.getLong("A_EIGYO_RID"));
            res.setScCd(rsw.getShortNull("A_SC_CD"));
            res.setScRid(rs.getLong("A_SC_RID"));
            res.setBillId(rs.getString("A_BILL_ID"));
            res.setBillRid(rs.getLong("A_BILL_RID"));
            res.setFloorCd(rs.getShort("A_FLOOR_CD"));
            res.setFloorNm(rs.getString("A_FLOOR_NM"));
            res.setSotiId(rs.getString("A_SOTI_ID"));
            res.setKsouchiRid(rs.getLong("A_KSOUCHI_RID"));

            list.add(res);
        }
        return list;
    }
}
/*
 * $Log: AutoLostJudgeOpeStatGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
