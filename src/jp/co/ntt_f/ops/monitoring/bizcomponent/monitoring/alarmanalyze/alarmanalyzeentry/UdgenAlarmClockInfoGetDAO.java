package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 発生中警報発生発生日時取得処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
public final class UdgenAlarmClockInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UdgenAlarmClockInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中警報発生日時取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "UdgenAlarmClockInfoGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        "SELECT" + HINT
        + "       A_KHATU_DT"                 // 警報発生日時
        + "  FROM E_KEIHO"                    // 発生中警報Ｅ
        + " WHERE A_SOTI_ID = ?"              // 監視装置ＩＤ
        + "   AND A_KEIHOU_CD = ?"            // 警報内容ＣＤ
        + "   AND A_KEIHOUSBT_CD = ?"         // 警報種別ＣＤ
        + "   AND A_KEIHO_SIBT_CD = ?"        // 警報識別ＣＤ
        + "   AND A_KEIHO_SIST_CD = ?";       // 警報識別詳細ＣＤ

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public UdgenAlarmClockInfoGetDAO(String newUserId) {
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
    protected PreparedStatement setParameter(
                PreparedStatement ps, IBusinessObject bo) throws SQLException {

        PreparedStatementWrap psw = new PreparedStatementWrap(ps);

        AbstractAlarmInfoGroup alarmInfoGroup = (AbstractAlarmInfoGroup)bo;

        psw.setString(1, alarmInfoGroup.getSotiId().getValue());
        psw.setIntNull(2, alarmInfoGroup.getKeihouCd().getValue());
        psw.setShortNull(3, alarmInfoGroup.getKeihouSbtCd().getValue());
        psw.setByteNull(4, alarmInfoGroup.getKeihoSibtCd().getValue());
        psw.setByteNull(5, alarmInfoGroup.getKeihoSistCd().getValue());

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

        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {
            AlarmGenDtBO row = new AlarmGenDtBO();

            row.setKHatuDt(rsW.getTimestamp("A_KHATU_DT"));

            lst.add(row);
        }

        return lst;
    }

}

/*
 * $Log: UdgenAlarmClockInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
