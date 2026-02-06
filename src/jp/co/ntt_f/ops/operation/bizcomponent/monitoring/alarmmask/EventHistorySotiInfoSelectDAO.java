package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 操作履歴監視装置情報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/09/06 CWK2-0141 MA 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/09/06 鈴木 加奈 初版
 */
final class EventHistorySotiInfoSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistorySotiInfoSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "操作履歴監視装置情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "EventHistorySotiInfoSelectDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        +  " SOTI.A_KSOUCHI_RID AS A_KSOUCHI_RID,"
        +  " SOTI.A_SOTI_ID AS A_SOTI_ID,"
        +  " SOTI.A_SITEN_CD AS A_SITEN_CD,"
        +  " SOTI.A_EIGYO_CD AS A_EIGYO_CD,"
        +  " SOTI.A_SC_CD AS A_SC_CD,"
        +  " SOTI.A_BILL_ID AS A_BILL_ID,"
        +  " SOTI.A_FLOOR_CD AS A_FLOOR_CD,"
        +  " SOTI.A_SISNKAI_CD AS SOTI_SISNKAI_CD,"
        +  " SOTI.A_SISNJGSH_CD AS SOTI_SISNJGSH_CD,"
        +  " BILL.A_BILL_NM AS A_BILL_NM,"
        +  " BILL.A_SISNKAI_CD AS BILL_SISNKAI_CD,"
        +  " KAI.A_SISNKAI_NM AS SOTI_SISNKAI_NM,"
        +  " FLR.A_FLOOR_NM AS A_FLOOR_NM"
        + " FROM E_SOTI SOTI,"
        +  " E_KIKIBILL BILL,"
        +  " E_SISNKAI KAI,"
        +  " E_STFOOR FLR"
        + " WHERE SOTI.A_SOTI_ID = ?"
        + " AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + " AND BILL.A_BILL_ID = SOTI.A_BILL_ID"
        + " AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + " AND KAI.A_SISNKAI_CD = SOTI.A_SISNKAI_CD"
        + " AND KAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + " AND FLR.A_FLOOR_CD = SOTI.A_FLOOR_CD";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public EventHistorySotiInfoSelectDAO(String newUserId) {

        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        //BOの作成
        EventHistorySotiInfoBO selBo = (EventHistorySotiInfoBO)bo;

        int index = 0;
        ps.setString(++index, selBo.getSotiId());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs)
        throws SQLException {
        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        EventHistorySotiInfoBO row = null;
        while (rsW.next()) {
            row = new EventHistorySotiInfoBO();
            row.setKsouchiRid(rsW.getLong("A_KSOUCHI_RID"));
            row.setSotiId(rsW.getString("A_SOTI_ID"));
            row.setSitenCd(rsW.getIntNull("A_SITEN_CD"));
            row.setEigyoCd(rsW.getIntNull("A_EIGYO_CD"));
            row.setScCd(rsW.getIntNull("A_SC_CD"));
            row.setFloorCd(rsW.getIntNull("A_FLOOR_CD"));
            row.setBillId(rsW.getString("A_BILL_ID"));
            row.setSisnkaiSotiCd(rsW.getInt("SOTI_SISNKAI_CD"));
            row.setSisnjgshCd(rsW.getInt("SOTI_SISNJGSH_CD"));
            row.setBillNm(rsW.getString("A_BILL_NM"));
            row.setSisnkaiBillCd(rsW.getIntNull("BILL_SISNKAI_CD"));
            row.setSisnkaiNm(rsW.getString("SOTI_SISNKAI_NM"));
            row.setFloorNm(rsW.getString("A_FLOOR_NM"));
            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: EventHistorySotiInfoSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
