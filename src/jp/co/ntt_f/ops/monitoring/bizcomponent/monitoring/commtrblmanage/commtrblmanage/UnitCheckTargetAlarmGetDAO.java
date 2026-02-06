package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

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
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 診断情報対象警報取得（ユニット）クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class UnitCheckTargetAlarmGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UnitCheckTargetAlarmGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "診断情報対象警報取得（ユニット）";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "UnitCheckTargetAlarmGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT " + HINT
        + "       E_SOTI.A_SOTI_ID,"
        + "       E_KEIHO.A_KEIHOUSBT_CD,"
        + "       MIN(E_KEIHO.A_KHATU_DT) AS A_KHATU_DT"
        + "  FROM E_SOTI,"
        + "       E_KEIHO"
        + " WHERE E_SOTI.A_XFERUNIT_ID = ?"
        + "   AND E_SOTI.A_SOTI_ID = E_KEIHO.A_SOTI_ID"
        + "   AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "   AND A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.DI
        + " GROUP BY E_SOTI.A_SOTI_ID,"
        + "          E_KEIHO.A_KEIHOUSBT_CD";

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
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public UnitCheckTargetAlarmGetDAO(String newUserId) {

        super (FUNCTION_NAME, newUserId);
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
    protected PreparedStatement setParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        //BOの作成
        AbstractAlarmInfoGroup alarmInfoGroup = (AbstractAlarmInfoGroup)bo;

        ps.setString(1, alarmInfoGroup.getSotiId().getValue());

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
    protected List getResult(ResultSet rs)
        throws SQLException {

        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        CheckInfoItemDataBO checkInfoItemDataBO = new CheckInfoItemDataBO();
        while (rsW.next()) {
            checkInfoItemDataBO.setSotiId(new SotiId(rsW.getString("A_SOTI_ID")));
            checkInfoItemDataBO.setKeihouSbtCd(new KeihouSbtCd(rsW.getShort("A_KEIHOUSBT_CD")));
            checkInfoItemDataBO.setClockInfo(rsW.getTimestamp("A_KHATU_DT"));

            lst.add(checkInfoItemDataBO);
        }

        return lst;
    }
}

/*
 * $Log: UnitCheckTargetAlarmGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

