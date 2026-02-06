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
// CWK2-0057PT2 追加終了

/**
 * <p>[概 要] 情報転送装置ユニット配下装置取得処理です。</p>
 * <p>[詳 細] 削除対象装置の収容ビルに存在する同一情報転送装置ユニット配下装置を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 * @author 2006/06/28 広瀬 直之 CWK2-0057PT2
 */

public class CommtrblUnitSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommtrblUnitSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "情報転送装置ユニット配下装置取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "CommtrblUnitSelectDAO");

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
        +     "SOTI.A_BILL_ID A_BILL_ID "
        + "FROM "
        +     "E_XFERUNIT XFERUNIT, "
        +     "E_SOTI SOTI "
        + "WHERE "
        +     "XFERUNIT.A_XFERUNIT_ID = ? "
        + "AND "
        +     "SOTI.A_XFERUNIT_ID = XFERUNIT.A_XFERUNIT_ID "
        + "AND "
        +     "SOTI.A_BILL_ID != XFERUNIT.A_BILL_ID "
        + "AND "
        +     "XFERUNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        + "AND "
        +     "SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        + ") ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public CommtrblUnitSelectDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);

    }

    /**
     * <p>[概 要] 実行するSQLを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        // CWK2-0057PT2 修正開始
        //return SQL;
        return M_SQL + "(" + SQL + ")";
        // CWK2-0057PT2 修正終了
    }

    /**
     * <p>[概 要] SQLにパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps 設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return 設定されたプリペアドステートメント
     * @throws SQLException DBアクセスエラー
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {
        DataReflectUpdateEventBO reqBo = (DataReflectUpdateEventBO)bo;

        // CWK2-0057PT2 修正開始
        //ps.setString(1, reqBo.getXferunitId());     // 情報転送装置ユニットID
        //ps.setString(2, reqBo.getXferunitId());     // 情報転送装置ユニットID
        int i = 1;
        ps.setString(i++, reqBo.getXferunitId());       // 情報転送装置ユニットID
        ps.setString(i++, reqBo.getXferunitId());       // 情報転送装置ユニットID
        ps.setString(i++, reqBo.getXferunitId());       // 情報転送装置ユニットID
        // CWK2-0057PT2 修正終了
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException DBアクセスエラー
     */
    protected List getResult(ResultSet rs) throws SQLException {
        ResultSetWrap rsw = new ResultSetWrap(rs);

        List lst = new ArrayList();
        while (rsw.next()) {
            // CWK2-0057PT2 修正開始
            //lst.add(rsw.getString("A_BILL_ID"));

            KeihoKanrenBO bo = new KeihoKanrenBO();
            bo.setKeihoId(rsw.getLongNull("A_KEIHO_ID"));
            bo.setBillId(rsw.getString("A_BILL_ID"));

            lst.add(bo);
            // CWK2-0057PT2 修正終了
        }

        return lst;
    }

}

/*
 * $Log: CommtrblUnitSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
