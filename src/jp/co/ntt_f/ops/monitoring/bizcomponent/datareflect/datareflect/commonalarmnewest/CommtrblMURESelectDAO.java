package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.commonalarmnewest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
// CWK2-0057PT2 追加開始
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
//CWK2-0057PT2 追加終了

/**
 * <p>[概 要] 削除対象装置の収容ビルに同一ＭＵＲＥ配下装置を検索するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野藤 香織
 * @author 2006/06/28 広瀬 直之 CWK2-0057PT2
 */
public class CommtrblMURESelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommtrblMURESelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "削除対象装置検索（ＭＵＲＥレベル）";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "CommtrblMURESelectDAO");

    // CWK2-0057PT2 追加開始
    /**
     * SQL文です。
     */
    private static final String M_SQL =
        "SELECT "
        + HINT + " "
        +     "A_KEIHO_ID, "
        +     "A_BILL_ID "
        + "FROM "
        +     "E_KEIHO_KANREN "
        + "WHERE "
        +     "A_SOTI_ID = ?"
        +     "AND "
        +     "A_MB_FLG = " + MbFlgConstants.M + " "
        +     "AND "
        +     "A_BILL_ID IN ";
    // CWK2-0057PT2 追加終了

    /**
     * SQLです。
     */
    private static final String SQL =
        "SELECT "
        // CWK2-0057PT2 削除開始
        //+ HINT
        // CWK2-0057PT2 削除終了
        +     "KEIHO_KANREN.A_BILL_ID A_BILL_ID "
        + "FROM "
        +     "E_KEIHO KEIHO, "
        +     "E_KEIHO_KANREN KEIHO_KANREN "
        + "WHERE "
        +     "KEIHO.A_SOTI_ID = ? "
        + "AND "
        +     "KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE + " "
        + "AND "
        +     "KEIHO_KANREN.A_KEIHO_ID = KEIHO.A_KEIHO_ID "
        + "MINUS "
        + "( "
        + "SELECT "
        +     "XFER.A_BILL_ID A_BILL_ID "
        + "FROM "
        +     "E_XFER XFER, "
        +     "E_CENTER_DIV CENTER "
        + "WHERE "
        +     "CENTER.A_CENTER_DIV_ID = ? "
        + "AND "
        +     "XFER.A_CENTER_DIV_ID = CENTER.A_CENTER_DIV_ID "
        + "AND "
        +     "XFER.A_BILL_ID != CENTER.A_BILL_ID "
        + "AND "
        +     "CENTER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        + "AND "
        +     "XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        + "UNION "
        + "SELECT "
        +     "XFERUNIT.A_BILL_ID A_BILL_ID "
        + "FROM  "
        +     "E_CENTER_DIV CENTER, "
        +     "E_XFERUNIT XFERUNIT "
        + "WHERE "
        +     "CENTER.A_CENTER_DIV_ID = ? "
        + "AND "
        +     "XFERUNIT.A_CENTER_DIV_ID = CENTER.A_CENTER_DIV_ID "
        + "AND "
        +     "XFERUNIT.A_BILL_ID != CENTER.A_BILL_ID "
        + "AND "
        +     "CENTER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        + "AND "
        +     "XFERUNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        + "UNION "
        + "SELECT "
        +     "SOTI.A_BILL_ID A_BILL_ID "
        + "FROM  "
        +     "E_CENTER_DIV CENTER, "
        +     "E_XFER XFER, "
        +     "E_SOTI SOTI "
        + "WHERE "
        +     "CENTER.A_CENTER_DIV_ID = ? "
        + "AND "
        +     "XFER.A_CENTER_DIV_ID = CENTER.A_CENTER_DIV_ID "
        + "AND "
        +     "SOTI.A_XFER_ID = XFER.A_XFER_ID "
        + "AND "
        +     "SOTI.A_BILL_ID != CENTER.A_BILL_ID "
        + "AND "
        +     "CENTER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        + "AND "
        +     "XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        + "AND "
        +     "SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        + ") ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CommtrblMURESelectDAO(String userId) {
        super(FUNCTION_NAME, userId);

    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
        // CWK2-0057PT2 修正開始
        //return SQL;
        return M_SQL + "(" + SQL + ")";
        // CWK2-0057PT2 修正終了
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        //BOの作成
        DataReflectUpdateEventBO dataReflectUpdateEventBO = (DataReflectUpdateEventBO)bo;

        int i = 1;
        // CWK2-0057PT2 追加開始
        ps.setString(i++, dataReflectUpdateEventBO.getCenterDivId());    // センタ接続装置ＩＤ
        // CWK2-0057PT2 追加終了
        ps.setString(i++, dataReflectUpdateEventBO.getCenterDivId());    // センタ接続装置ＩＤ
        ps.setString(i++, dataReflectUpdateEventBO.getCenterDivId());    // センタ接続装置ＩＤ
        ps.setString(i++, dataReflectUpdateEventBO.getCenterDivId());    // センタ接続装置ＩＤ
        ps.setString(i++, dataReflectUpdateEventBO.getCenterDivId());    // センタ接続装置ＩＤ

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
    protected List getResult(ResultSet rs) throws SQLException {
        List lst = new ArrayList();

        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {
            // CWK2-0057PT2 修正開始
            //lst.add(rsW.getString("A_BILL_ID"));

            KeihoKanrenBO bo = new KeihoKanrenBO();
            bo.setKeihoId(rsW.getLongNull("A_KEIHO_ID"));
            bo.setBillId(rsW.getString("A_BILL_ID"));

            lst.add(bo);
            // CWK2-0057PT2 修正終了
        }
        return lst;
    }
}

/*
 * $Log: CommtrblMURESelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */