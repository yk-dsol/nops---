package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.dayreptinfoextr;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 日報情報記録検索処理クラスです。</p>
 * <p>[詳 細] 日報情報記録を検索するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6 1.6.0, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/14 CWK2-0081PT 対応。
 *            2006/04/10 CWK2-0118 SI4 対応。
 *            2011/11/08  故障管理ID：0001400  対応。
 *            2012/07/24 CWII-1473SI修正。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 * @author 2006/04/10 梅崎 聡 CWK2-0118 SI4 バグ修正
 * @author 2011/11/08 方 頴慧 故障管理ID：0001400 対応
 * @author 2012/07/24 水野 陽一 CWII-1473SIバグ修正
 */
final class DayReptInfoRecGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: DayReptInfoRecGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(DayReptInfoRecGetDAO.class);

    /**
     * 日報情報記録検索処理クラスの実行処理名です。
     */
    private static final String FUNCTION_NAME = "日報情報記録検索処理";

    /**
     * ヒント句です。
     */
    // 故障管理ID：0001400 修正開始
    //private static final String HINT = DBUtil.createSelHint("", "DayReptInfoRecGetDAO");
    private static final String HINT = DBUtil.createSelHint("INDEX(E_NIPPO E_NIPPO_N1)", "DayReptInfoRecGetDAO");
    // 故障管理ID：0001400 修正終了
    /**
     * SQL文です。
     */
    private static final String SQL = "SELECT "
                        + HINT
                        + " A_NIPPO_KIROKU_ID,"
                        // CWK2-0118 SI4 修正開始
                        + " A_MIN_YUKO_FLG,"
                        // CWK2-0118 SI4 修正終了
                        + " A_MIN,"
                        + " A_MIN_HM,"
                        // CWK2-0118 SI4 修正開始
                        + " A_MAX_YUKO_FLG,"
                        // CWK2-0118 SI4 修正終了
                        + " A_MAX,"
                        + " A_MAX_HM,"
                        + " A_KEISOKU_SUM,"
                        + " A_KEISOKU_KEI,"
                        + " A_KEISOKU_SUM_TU,"
                        + " A_KEISOKU_KEI_TU"
                        + " FROM"
                        + " E_NIPPO"
                        + " WHERE"
                        + " A_NIPPO_SAKUIN_ID = ?"
                        //  故障管理ID：0001400 修正開始
                        //+ " AND TO_CHAR(A_KEISOKU_DT, 'YYYYMMDD') = ?"
                        + " AND A_KEISOKU_DT = TO_DATE(? ,'YYYYMMDD')"
                        //  故障管理ID：0001400 修正終了
                        + " FOR UPDATE";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public DayReptInfoRecGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);
    }


    /**
     * <p>[概 要] 日報情報記録を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索条件オブジェクト
     * @return 検索結果
     */
    public String createSql(IBusinessObject bo) {

        return SQL;
    }

    /**
     * <p>[概 要] 検索のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                                                            throws SQLException {

        DayReptInfoRecUpdBO recUpdBO = (DayReptInfoRecUpdBO) bo;
        int index = 0;

        ps.setLong(++index, recUpdBO.getNippoSakuinId());   // 日報・月報記録索引ID
        ps.setString(++index, recUpdBO.getClockInfoDate()); // 計測日

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/07/24 CWII-1473SIバグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        if (rs != null) {
            int columnIndex;
            DayReptInfoRecUpdBO rec;
            if (rs.next()) {
                columnIndex = 0;
                rec = new DayReptInfoRecUpdBO();

                // CWII-1473 SI 修正行
                // rec.setNippoKirokuId(rs.getInt(++columnIndex));
                rec.setNippoKirokuId(rs.getLong(++columnIndex));
                // CWK2-0118 SI4 修正開始
                rec.setMinYukoFlg(rs.getInt(++columnIndex));
                // CWK2-0118 SI4 修正終了
                rec.setMin(rs.getBigDecimal(++columnIndex));
                rec.setMinHm(rs.getString(++columnIndex));
                // CWK2-0118 SI4 修正開始
                rec.setMaxYukoFlg(rs.getInt(++columnIndex));
                // CWK2-0118 SI4 修正終了
                rec.setMax(rs.getBigDecimal(++columnIndex));
                rec.setMaxHm(rs.getString(++columnIndex));
                rec.setKeisokuSum(rs.getBigDecimal(++columnIndex));
                rec.setKeisokuKei(rs.getInt(++columnIndex));
                rec.setKeisokuSumTu(rs.getBigDecimal(++columnIndex));
                rec.setKeisokuKeiTu(rs.getInt(++columnIndex));

                list.add(rec);
            }
        }
        return list;
    }
}
/*
 * $Log: DayReptInfoRecGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */