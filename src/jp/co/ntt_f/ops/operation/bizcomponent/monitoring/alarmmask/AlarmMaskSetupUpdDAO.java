
package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.DeleteFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.operation.soap.monitoring.AlarmMaskSetupReqBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報マスク設定テーブル更新クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class AlarmMaskSetupUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskSetupUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク設定変更処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createUpdHint("", "AlarmMaskSetupUpdDAO");

    /**
     * 更新用の SQL 文です。
     */
    private static final String UPDATE_SQL =
        " UPDATE "
        + HINT
        + "       E_KEIHO_MASK "
        + "   SET A_SGU_JISI_S_YMD = TO_DATE(?,'yyyy/mm/dd hh24:mi:ss'), "
        + "       A_SGU_JISI_E_YMD = TO_DATE(?,'yyyy/mm/dd hh24:mi:ss'), "
        + "       A_REC_TIMESTAMP = SYSDATE, "
        + "       A_REC_UPDATE_ID = ? "
        + " WHERE A_KEIHO_MSK_ID = ?"
        + "   AND A_DELETE_FLG = " + DeleteFlgConstants.FLAG_OFF
        + "   AND A_SOTI_ID = (SELECT DISTINCT(A_SOTI_ID)"
        + "                      FROM E_SOTI"
        + "                     WHERE A_SOTI_ID = (SELECT A_SOTI_ID"
        + "                                          FROM E_KEIHO_MASK"
        + "                                         WHERE A_KEIHO_MSK_ID = ?"
        + "                                           AND A_DELETE_FLG = " + DeleteFlgConstants.FLAG_OFF + ")"
        + "                       AND A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")";

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return UPDATE_SQL;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public AlarmMaskSetupUpdDAO(String newUserId) {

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

        AlarmMaskSetupReqBO alarmMaskSetupReqBO = (AlarmMaskSetupReqBO)bo;
        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        String[] keihoMskId = alarmMaskSetupReqBO.getKeihoMskId();
        psW.setString(1, alarmMaskSetupReqBO.getSguJisiSYMD());
        psW.setString(2, alarmMaskSetupReqBO.getSguJisiEYMD());
        psW.setString(3, alarmMaskSetupReqBO.getUserId());
        psW.setString(4, keihoMskId[0]);
        psW.setString(5, keihoMskId[0]);

        return ps;
    }
}

/*
 * $Log: AlarmMaskSetupUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
