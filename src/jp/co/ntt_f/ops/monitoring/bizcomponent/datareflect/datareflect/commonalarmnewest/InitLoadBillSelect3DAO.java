package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.commonalarmnewest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
// CWK2-0057PT2 追加行
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 初期ロード対象ビル情報取得処理です。</p>
 * <p>[詳 細] B系共有警報の削除処理で実行されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梅崎 聡
 * @author 2006/06/26 広瀬 直之 CWK2-0057PT2
 */

public class InitLoadBillSelect3DAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitLoadBillSelect3DAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "初期ロード対象ビル情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "InitLoadBillSelect3DAO");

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
        +     "A_MB_FLG = " + MbFlgConstants.BKUPRE + " "
        +     "AND "
        +     "A_BILL_ID IN ";
    // CWK2-0057PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public InitLoadBillSelect3DAO(String newUserId) {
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
        StringBuffer sb = new StringBuffer();
        // CWK2-0057PT2 修正開始
        //sb.append ("SELECT ").append(HINT)
        sb.append ("SELECT ")
        // CWK2-0057PT2 修正終了
          .append     ("A_BILL_ID ")
          .append ("FROM ")
          .append     ("E_KEIHO_KANREN ")
          .append ("WHERE ")
          .append     ("A_SOTI_ID = ?")
          .append (" MINUS ")
          .append     ("(")
          .append     ("SELECT ")   // SNMP収容ビル
          .append         ("SOTI.A_BILL_ID A_BILL_ID ")
          .append     ("FROM ")
          .append         ("E_KANNI_SYUU KANNI, ")
          .append         ("E_SOTI SOTI ")
          .append     ("WHERE ")
          .append         ("KANNI.A_BILL_ID = ? AND ")
          .append         ("KANNI.A_KANNIRE_ID = ? AND ")
          .append         ("KANNI.A_SNMP_SOTI_ID = SOTI.A_SOTI_ID AND ")
          .append         ("SOTI.A_BILL_ID != ? AND ")
          .append         ("SOTI.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON)
          .append     (" UNION ")
          .append     ("SELECT ")   // RE収容ビル
          .append         ("XFER.A_BILL_ID A_BILL_ID ")
          .append     ("FROM ")
          .append         ("E_KANNI_SYUU KANNI, ")
          .append         ("E_XFER XFER ")
          .append     ("WHERE ")
          .append         ("KANNI.A_BILL_ID = ? AND ")
          .append         ("KANNI.A_KANNIRE_ID = ? AND ")
          .append         ("XFER.A_XFER_ID = KANNI.A_XFER_ID AND ")
          .append         ("XFER.A_BILL_ID != ? AND ")
          .append         ("XFER.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON)
          .append     (" UNION ")
          .append     ("SELECT ")   // ユニット収容ビル
          .append         ("UNIT.A_BILL_ID A_BILL_ID ")
          .append     ("FROM ")
          .append         ("E_KANNI_SYUU KANNI, ")
          .append         ("E_XFERUNIT UNIT ")
          .append     ("WHERE ")
          .append         ("KANNI.A_BILL_ID = ? AND ")
          .append         ("KANNI.A_KANNIRE_ID = ? AND ")
          .append         ("UNIT.A_XFER_ID = KANNI.A_XFER_ID AND ")
          .append         ("UNIT.A_BILL_ID != ? AND ")
          .append         ("UNIT.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON)
          .append     (" UNION ")
          .append     ("SELECT ")   // 監視装置収容ビル（RE配下）
          .append         ("SOTI.A_BILL_ID A_BILL_ID ")
          .append     ("FROM ")
          .append         ("E_KANNI_SYUU KANNI, ")
          .append         ("E_SOTI SOTI ")
          .append     ("WHERE ")
          .append         ("KANNI.A_BILL_ID = ? AND ")
          .append         ("KANNI.A_KANNIRE_ID = ? AND ")
          .append         ("SOTI.A_XFER_ID = KANNI.A_XFER_ID AND ")
          .append         ("SOTI.A_BILL_ID != ? AND ")
          .append         ("SOTI.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON)
          .append     (")");

        // CWK2-0057PT2 修正開始
        //return sb.toString();
        return M_SQL + "(" + sb.toString() + ")";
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

        int index = 0;
        // CWK2-0057PT2 追加開始
        ps.setString(++index, reqBo.getKannireId());    // 簡易REID
        // CWK2-0057PT2 追加終了
        ps.setString(++index, reqBo.getKannireId());    // 簡易REID
        ps.setString(++index, reqBo.getBillId());       // ビルID
        ps.setString(++index, reqBo.getKannireId());    // 簡易REID
        ps.setString(++index, reqBo.getBillId());       // ビルID
        ps.setString(++index, reqBo.getBillId());       // ビルID
        ps.setString(++index, reqBo.getKannireId());    // 簡易REID
        ps.setString(++index, reqBo.getBillId());       // ビルID
        ps.setString(++index, reqBo.getBillId());       // ビルID
        ps.setString(++index, reqBo.getKannireId());    // 簡易REID
        ps.setString(++index, reqBo.getBillId());       // ビルID
        ps.setString(++index, reqBo.getBillId());       // ビルID
        ps.setString(++index, reqBo.getKannireId());    // 簡易REID
        ps.setString(++index, reqBo.getBillId());       // ビルID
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
            bo.setBillId(rsw.getString("A_BILL_ID"));
            bo.setKeihoId(rsw.getLong("A_KEIHO_ID"));

            lst.add(bo);
            // CWK2-0057PT2 修正終了
        }

        return lst;
    }

}

/*
 * $Log: InitLoadBillSelect3DAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
