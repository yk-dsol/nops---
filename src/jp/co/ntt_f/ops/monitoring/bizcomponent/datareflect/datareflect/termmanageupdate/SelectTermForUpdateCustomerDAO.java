package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
//III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdAllValConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
//III-V1-5-1 修正行行
//import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheSelectDAO;
// CWIII-0657 行修正
//import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] お客様端末レコードロック処理にレコードロックを行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] CWK2-0102PT2 対応により追加。<br>
 *            2006/11/17 CWK2-0019S後 対応。<br>
 *            2017/06/27 III-V1-5-1 変更。<br>
 *            2017/01/23 CWIII-0657 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 2006/9/25 西田 淳 初版
 * @author 2006/11/17 鈴木 加奈 CWK2-0019S後 故障対応
 * @author 2017/06/27 田頭 翼 III-V1-5-1 変更
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 * @see AbstractDblinkSelectDAO
 */
// III-V1-5-1 修正行
//public final class SelectTermForUpdateCustomerDAO extends AbstractDisableStatementCacheSelectDAO {
public final class SelectTermForUpdateCustomerDAO extends AbstractDblinkSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "お客様端末レコードロック処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SelectTermForUpdateCustomerDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectTermForUpdateCustomerDAO(String newUserId) {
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
        String dbLinkNm = "";
        if (param.getDbLinkUseFlg()) {
            // III-V1-5-1 修正開始
            //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
            //dbLinkNm = "@" + dscProxy.getEastAndWestDbLinkName();
            dbLinkNm = getDblinkName();
            // III-V1-5-1 修正終了
        }
        StringBuffer inClause = new StringBuffer();
        List updateBillList = param.getUpdateBillInfoBO().getUpdateBillInfoList();
        boolean needBillList = updateBillList.size() > 0;
        if (needBillList) {
            inClause.append(" IN (");
            for (int i = 0; i < updateBillList.size(); i++) {
                if (i == 0) {
                    inClause.append("?");
                } else {
                    inClause.append(", ?");
                }
            }
            inClause.append(") ");
        }

        StringBuffer sb = new StringBuffer();

        sb.append(" SELECT " + HINT + " T.A_TERM_SBT_ID ");
        sb.append(" FROM E_TERM" + dbLinkNm + " T ");
        sb.append(" WHERE (T.A_TERM_ID, T.A_USERKBN_CD) IN ( ");
        sb.append("         SELECT AREA.A_TERM_ID, ");
        sb.append(                 UserDivCdConstants.CUSTOMER_USER);
        sb.append("         FROM E_OK_KAN_AREA AREA, ");
        sb.append("              E_KIKIBILL BILL  ");
        sb.append("         WHERE (  ");
        sb.append("                 (       AREA.A_SITEN_CD = BILL.A_SITEN_CD ");
        sb.append("                     AND AREA.A_EIGYO_CD = " + SetteiCdAllValConstants.ALL_VAL);
        sb.append("                     AND AREA.A_SC_CD = " + SetteiCdAllValConstants.ALL_VAL);
        sb.append("                     AND AREA.A_SETTEI_CD = " + SetteiCdConstants.BLOC);
        sb.append("                 ) OR (  AREA.A_SITEN_CD = BILL.A_SITEN_CD ");
        sb.append("                     AND  AREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
        sb.append("                     AND  AREA.A_SC_CD = " + SetteiCdAllValConstants.ALL_VAL);
        sb.append("                     AND  AREA.A_SETTEI_CD = " + SetteiCdConstants.REGION);
        sb.append("                 ) OR (  AREA.A_SITEN_CD = BILL.A_SITEN_CD ");
        sb.append("                     AND AREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
        sb.append("                     AND AREA.A_SC_CD = BILL.A_SC_CD ");
        sb.append("                     AND AREA.A_SETTEI_CD = " + SetteiCdConstants.SC);
        sb.append("                 ) OR (  AREA.A_SITEN_CD = BILL.A_SITEN_CD ");
        sb.append("                     AND AREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
        sb.append("                     AND AREA.A_SC_CD = BILL.A_SC_CD ");
        sb.append("                     AND AREA.A_BILL_ID = BILL.A_BILL_ID ");
        sb.append("                     AND AREA.A_SETTEI_CD = " + SetteiCdConstants.BUILDING);
        sb.append("                 ) ");
        sb.append("         )  ");
        if (needBillList) {
            sb.append("         AND BILL.A_BILL_ID ");
            sb.append(inClause);
        }
        sb.append("         AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sb.append(" ) ");
        sb.append(" FOR UPDATE ");
        sb.append(" ORDER BY ");
        sb.append(" T.A_TERM_SBT_ID ");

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
        int index = 1;
        List updateBillList = param.getUpdateBillInfoBO().getUpdateBillInfoList();
        for (int i = 0; i < updateBillList.size(); i++) {
            // CWK2-0019S後 修正行
            //UpdateBillDetailBO detail = (UpdateBillDetailBO)updateBillList.get(0);
            UpdateBillDetailBO detail = (UpdateBillDetailBO)updateBillList.get(i);
                ps.setString(index++, detail.getUpdateBillId());
        }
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