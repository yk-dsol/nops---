package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzenotice;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応基本の該当レコード数を求めるクラスです。</p>
 * <p>[詳 細] 検索条件が一致するレコードの件数を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/03/05 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/03/05 方 頴慧 初版
 */
public final class TaiocyuTaiouCheckCountDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiocyuTaiouCheckCountDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応基本チェック処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("INDEX(E_TAIOU E_TAIOU_N2)", "TaiocyuTaiouCheckCountDAO");

    /**
     * 検索用SQL文です。
     */
    private static final String SQL =
        "SELECT "
        + HINT + " "
        +     "COUNT(A_TAIOU_ID) CNT "
        + "FROM "
        +     "E_TAIOU "
        + "WHERE "
        +     "A_SOTI_ID = ? "
        + "AND "
        + "( "
        +     "A_TAIOU_JYOUTAI = " + TaiouJyoutaiCdConstants.YET
        + " OR "
        +     "A_TAIOU_JYOUTAI = " + TaiouJyoutaiCdConstants.EXECUTING
        + ") "
        + "AND "
        + "( "
        +     "A_KEIHOUSBT_CD <>  " + KeihouSbtCdConstants.POWER_FAILURE
        + " OR "
        +     "A_KEIHOUSBT_CD IS NULL "
        + ") "
        + "AND "
        + "( "
        +     "A_TAIOU_YUSEN_CD = " + TaiouYusenCdConstants.IMPORTANT
        + " OR "
        +     "A_TAIOU_YUSEN_CD = " + TaiouYusenCdConstants.GENERAL
        + ") "
        + "AND "
        + "( "
        +     "A_JOHOKBN_CD = " + JohoKbnCdConstants.BL_MONITOR_ON
        + " OR "
        +     "A_JOHOKBN_CD = " + JohoKbnCdConstants.EXBIZ_MONITOR_ON
        + ") ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TaiocyuTaiouCheckCountDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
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

        ArrayList list = new ArrayList();

        if (rs.next()) {

            list.add(rs.getBigDecimal("CNT"));
        }

        return list;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
        IBusinessObject bo) throws SQLException {

        TaiocyuSelectBO paramBo = (TaiocyuSelectBO) bo;
        int index = 0;
        ps.setString(++index, paramBo.getSotiId());

        return ps;
    }
}

