package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＢＬＳＣビルの件数を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0102PT2 対応により追加。
 *            2010/04/12 故障管理ID:0000550 対応。</p>
 * <p>Copyright(c) 2006,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/9/11 西田 淳 初版
 * @author 2010/04/12 方 頴慧 故障管理ID:0000550 修正
 * @see AbstractSelectDAO
 */
public final class SelectBlScBillDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectBlScBillDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＢＬＳＣビル件数取得処理";

    // 故障管理ID:0000550 修正開始
    /**
     * ヒント句です。
     */
    //private static final String HINT = DBUtil.createSelHint("", "SelectBlScBillDAO");
    private static final String HINT = DBUtil.createSelHint("INDEX(A E_SC_N1)", "SelectBlScBillDAO");
    /**
     * ヒント句です。
     */
    private static final String HINT1 = DBUtil.createSelHint("INDEX(E_KIKIBILL E_KIKIBILL_N1)", "SelectBlScBillDAO");
    // 故障管理ID:0000550 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectBlScBillDAO(String newUserId) {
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
        UpdateBillInfoBO param = (UpdateBillInfoBO)bo;
        StringBuffer sb = new StringBuffer();
        // 故障管理ID:0000550 修正開始
        //sb.append(" SELECT " + HINT);
        //sb.append(" COUNT(A.A_BILL_ID) BL_COUNT");
        //sb.append(" FROM E_KIKIBILL A, E_SC B ");
        //sb.append(" WHERE A.A_SC_CD = B.A_SC_CD ");
        //List updateBillList = param.getUpdateBillInfoList();
        //if (updateBillList.size() > 0) {
        //    sb.append(" AND A.A_BILL_ID IN (");
        //    for (int i = 0; i < updateBillList.size(); i++) {
        //        if (i == 0) {
        //            sb.append("?");
        //        } else {
        //            sb.append(", ?");
        //        }
        //    }
        //    sb.append(") ");
        //}
        //sb.append(" AND A.A_BILL_ID = ?");
        //sb.append(" AND A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        //sb.append(" AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        //sb.append(" AND B.A_GYKKNS_FLG = " + GyoukakuFlgConstants.FLAG_OFF);
        sb.append(" SELECT ");
        sb.append(HINT);
        sb.append(" COUNT(A.A_SC_CD) BL_COUNT ");
        sb.append(" FROM E_SC A,");
        sb.append(" (SELECT ");
        sb.append(HINT1);
        sb.append("   DISTINCT  A_SC_CD ");
        sb.append("  FROM E_KIKIBILL ");
        sb.append("  WHERE ");
        sb.append("   A_BILL_ID= ?  AND ");
        sb.append("   A_REC_TIMESTAMP =  ( ");
        sb.append("   SELECT ");
        sb.append(HINT1);
        sb.append("   MAX(A_REC_TIMESTAMP) ");
        sb.append("   FROM E_KIKIBILL ");
        sb.append("   WHERE ");
        sb.append("   A_BILL_ID= ? )) B");
        sb.append(" WHERE ");
        sb.append("  A.A_GENYOU_FLG =  " + GenyouFlgConstants.FLAG_ON);
        sb.append("  AND A.A_GYKKNS_FLG = " + GyoukakuFlgConstants.FLAG_OFF);
        sb.append("  AND B.A_SC_CD = A.A_SC_CD");
        // 故障管理ID:0000550 修正終了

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
        UpdateBillInfoBO param = (UpdateBillInfoBO)ibo;
        // 故障管理ID:0000550 修正開始
        int index = 1;
        //List updateBillList = param.getUpdateBillInfoList();
        //for (int i = 0; i < updateBillList.size(); i++) {
        //    UpdateBillDetailBO detail = (UpdateBillDetailBO)updateBillList.get(0);
        //        ps.setString(index++, detail.getUpdateBillId());
        //}
        ps.setString(index++, param.getAddDelBillBO().getBillId());
        ps.setString(index++, param.getAddDelBillBO().getBillId());

        // 故障管理ID:0000550 修正終了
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
        ResultSetWrap rsw = new ResultSetWrap(rs);
        List ret = new ArrayList();
        while (rs.next()) {
            Integer count = rsw.getIntegerClass("BL_COUNT");
            ret.add(count);
        }
        return ret;
    }
}

/*
 * $Log: SelectBlScBillDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */