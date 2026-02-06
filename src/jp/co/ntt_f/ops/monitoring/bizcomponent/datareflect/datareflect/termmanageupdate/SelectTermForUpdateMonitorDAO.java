package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheSelectDAO;
// CWIII-0657 行修正
//import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;

/**
 * <p>[概 要] 監視・統制端末にレコードロックを行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] CWK2-0102PT2 対応により追加。<br>
 *            2006/11/17 CWK2-0019S後 対応。<br>
 *            2010/04/12 故障管理ID:0000550 対応。<br>
 *            2017/06/27 III-V1-5-1 変更。<br>
 *            2017/01/23 CWIII-0657 変更</p>
 * <p>Copyright(c) 2006,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 2006/9/25 西田 淳 初版
 * @author 2006/11/17 鈴木 加奈 CWK2-0019S後 故障対応
 * @author 2010/04/12 方 頴慧 故障管理ID:0000550 修正
 * @author 2017/06/27 田頭 翼 III-V1-5-1 変更
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 * @see AbstractDblinkSelectDAO
 */
// III-V1-5-1 修正行
//public final class SelectTermForUpdateMonitorDAO extends AbstractDisableStatementCacheSelectDAO {
public final class SelectTermForUpdateMonitorDAO extends AbstractDblinkSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視・統制端末レコードロック処理";
    // 故障管理ID:0000550 修正開始
    /**
     * ヒント句です。
     */
    //private static final String HINT = DBUtil.createSelHint("", "SelectTermForUpdateMonitorDAO");
    private static final String HINT = DBUtil.createSelHint("INDEX(A E_TERM_U1)", "SelectTermForUpdateMonitorDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT1 = DBUtil.createSelHint("INDEX(C E_SC_N1)", "SelectTermForUpdateMonitorDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT2 = DBUtil.createSelHint("INDEX(E_KIKIBILL E_KIKIBILL_N1)", "SelectTermForUpdateMonitorDAO");
    // 故障管理ID:0000550 修正終了
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectTermForUpdateMonitorDAO(String newUserId) {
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
        SelectTermForUpdateBO param = (SelectTermForUpdateBO)bo;
        StringBuffer sb = new StringBuffer();
        sb.append(" SELECT " + HINT);
        sb.append(" A.A_TERM_SBT_ID ");
        sb.append(" FROM ");
        sb.append(" E_TERM");
        if (param.getDbLinkUseFlg()) {
            // III-V1-5-1 修正開始
            //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
            //sb.append("@" + dscProxy.getEastAndWestDbLinkName());
            sb.append(getDblinkName());
            // III-V1-5-1 修正終了
        }
        sb.append(" A ");
        sb.append(" WHERE (A.A_USERKBN_CD = " + UserDivCdConstants.MONITORING_TERMINAL_USER);
        sb.append(" OR A.A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER);
        sb.append(") AND (");
        // 故障管理ID:0000550 修正開始
        //sb.append(" SELECT COUNT(B.A_BILL_ID) ");
        //sb.append(" FROM E_KIKIBILL B, E_SC C ");
        //sb.append(" WHERE B.A_SC_CD = C.A_SC_CD ");
        //List updateBillList = param.getUpdateBillInfoBO().getUpdateBillInfoList();
        //  if (updateBillList.size() > 0) {
        //      sb.append(" AND B.A_BILL_ID IN (");
        //      for (int i = 0; i < updateBillList.size(); i++) {
        //          if (i == 0) {
        //              sb.append("?");
        //          } else {
        //              sb.append(", ?");
        //          }
        //      }
        //      sb.append(") ");
        //  }
        //sb.append(" AND B.A_BILL_ID = ?");
        //sb.append(" AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        //sb.append(" AND C.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        //sb.append(" AND C.A_GYKKNS_FLG = " + GyoukakuFlgConstants.FLAG_OFF);
        sb.append("     SELECT " + HINT1);
        sb.append("      COUNT(C.A_SC_CD) ");
        sb.append("     FROM E_SC C, ");
        sb.append("      (SELECT " + HINT2);
        sb.append("           DISTINCT A_SC_CD ");
        sb.append("       FROM E_KIKIBILL ");
        sb.append("       WHERE ");
        sb.append("        A_BILL_ID = ?  AND ");
        sb.append("        A_REC_TIMESTAMP = ( ");
        sb.append("        SELECT " + HINT2);
        sb.append("            MAX(A_REC_TIMESTAMP) ");
        sb.append("        FROM E_KIKIBILL  ");
        sb.append("        WHERE ");
        sb.append("        A_BILL_ID = ? )) B ");
        sb.append("     WHERE ");
        sb.append("      C.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sb.append("      AND C.A_GYKKNS_FLG = " + GyoukakuFlgConstants.FLAG_OFF);
        sb.append("      AND B.A_SC_CD = C.A_SC_CD ");
        // 故障管理ID:0000550 修正終了
        sb.append(") > 0 ");
        sb.append(" FOR UPDATE ");
        sb.append(" ORDER BY ");
        sb.append(" A.A_TERM_SBT_ID ");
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
        SelectTermForUpdateBO param = (SelectTermForUpdateBO)ibo;
        // 故障管理ID:0000550 修正開始

        int index = 1;
        //List updateBillList = param.getUpdateBillInfoBO().getUpdateBillInfoList();
        //for (int i = 0; i < updateBillList.size(); i++) {
        //    // CWK2-0019S後 修正行
        //    //UpdateBillDetailBO detail = (UpdateBillDetailBO)updateBillList.get(0);
        //    UpdateBillDetailBO detail = (UpdateBillDetailBO)updateBillList.get(i);
        //        ps.setString(index++, detail.getUpdateBillId());
        //}
        // ビル追加・削除ビルＩＤ
        String billId = param.getUpdateBillInfoBO().getAddDelBillBO().getBillId();
        ps.setString(index++, billId);
        ps.setString(index++, billId);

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
        return null;
    }
}

/*
 * $Log$
 */