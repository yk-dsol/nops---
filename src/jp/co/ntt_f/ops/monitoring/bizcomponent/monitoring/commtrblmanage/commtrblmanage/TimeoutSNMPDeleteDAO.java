package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.message.TimeoutInfoBO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;

/**
 * <p>[概 要] 復旧のタイムアウト時に、装置Ｅｎより削除されている
 * <p>        ＳＮＭＰ装置の通信異常管理Ｅｎ情報を削除するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/05/10 CW22-7023SI 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/05/10 大久保彰 初版
 */
final class TimeoutSNMPDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimeoutSNMPDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "タイムアウトSNMP装置情報削除処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createDelHint("INDEX(TUSHIN E_TUSHIN_MNG_N2)"
                    + "USE_NL(TUSHIN)", "TimeoutSNMPDeleteDAO");

    /**
     * 削除用の SQL 文です。
     */
    private static final String DELETE_SQL =
        "DELETE "
        + HINT
        + "  FROM E_TUSHIN_MNG   TUSHIN"
        + " WHERE TUSHIN.A_BILL_ID = ? "
        + "   AND TUSHIN.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION
        + "   AND EXISTS "
        + "     ( SELECT "
        + "       /*+ INDEX(SOTI E_SOTI_N2) */"
        + "          SOTI.A_SOTI_ID "
        + "         FROM "
        + "          E_SOTI     SOTI "
        + "         WHERE "
        + "          SOTI.A_BILL_ID = TUSHIN.A_BILL_ID "
        + "          AND SOTI.A_SOTI_ID = TUSHIN.A_SOTI_ID "
        + "          AND SOTI.A_SOTI_IF_CD = " + SotiIfCdConstants.SNMP
        + "          AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_OFF
        + "       MINUS "
        + "       SELECT "
        + "       /*+ INDEX(GSOTI E_SOTI_N2) */"
        + "          GSOTI.A_SOTI_ID "
        + "         FROM "
        + "          E_SOTI     GSOTI "
        + "         WHERE "
        + "          GSOTI.A_BILL_ID = TUSHIN.A_BILL_ID "
        + "          AND GSOTI.A_SOTI_ID = TUSHIN.A_SOTI_ID "
        + "          AND GSOTI.A_SOTI_IF_CD = " + SotiIfCdConstants.SNMP
        + "          AND GSOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + ") ";

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return DELETE_SQL;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public TimeoutSNMPDeleteDAO(String newUserId) {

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
        TimeoutInfoBO timeoutInfoBO = (TimeoutInfoBO)bo;
        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        // SQLのパラメータ
        psW.setString(1, timeoutInfoBO.getBillId());

        return ps;
    }

}

/*
 * $Log: TimeoutSNMPDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

