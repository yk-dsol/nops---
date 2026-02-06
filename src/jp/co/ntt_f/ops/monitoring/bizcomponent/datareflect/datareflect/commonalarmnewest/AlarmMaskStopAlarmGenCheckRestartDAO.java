package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.commonalarmnewest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeihoMskFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報マスク中断警報が発生している警報IDを検索するクラスです(警報マスク再開処理時)。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/08/31 CWK2-0114 PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 */
public class AlarmMaskStopAlarmGenCheckRestartDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskStopAlarmGenCheckRestartDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク中断警報発生チェック(警報マスク再開処理時)";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "AlarmMaskStopAlarmGenCheckRestartDAO");

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT + " "
        +     "A_KEIHO_ID "
        + "FROM "
        +     "E_KEIHO "
        + "WHERE "
        +     "A_BILL_ID = ? "    // 1 ビルID
        +   "AND "
        +     "A_KEIHO_MSK_FLG = " + KeihoMskFlgConstants.SUSPEND + " "      // 警報マスクフラグ(中断)
        + "UNION "
        + "SELECT "
        + HINT + " "
        +     "A_KEIHO_ID "
        + "FROM "
        +     "E_KEIHO_KANREN "
        + "WHERE "
        +     "A_BILL_ID = ? "    // 2 ビルID
        +   "AND "
        +     "A_KEIHO_MSK_FLG = " + KeihoMskFlgConstants.SUSPEND;           // 警報マスクフラグ(中断)

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmMaskStopAlarmGenCheckRestartDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public AlarmMaskStopAlarmGenCheckRestartDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQL実行結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        if (rs != null) {
            while (rs.next()) {
                list.add(rs.getString("A_KEIHO_ID")); // 警報ID
            }
        }
        return list;
    }

    /**
     * <p>[概 要] SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        // 受け取るのは通信経路共有ビル情報です。
        MaskStatNewstBO param = (MaskStatNewstBO)bo;
        PreparedStatementWrap wrap = new PreparedStatementWrap(ps);

        wrap.setString(1, param.getBillId());           // 1 ビルID
        wrap.setString(2, param.getBillId());           // 2 ビルID

        return ps;
    }
}

/*
 * $Log: AlarmMaskStopAlarmGenCheckRestartDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
