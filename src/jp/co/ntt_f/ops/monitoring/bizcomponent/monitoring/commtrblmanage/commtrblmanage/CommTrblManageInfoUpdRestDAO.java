package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 通信異常管理情報更新処理（復旧）クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class CommTrblManageInfoUpdRestDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblManageInfoUpdRestDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通信異常管理情報更新処理（復旧）";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createUpdHint("", "CommTrblManageInfoUpdRestDAO");

    /**
     * 更新用の SQL 文です。
     */
    private static final String UPDATE_SQL =
        "UPDATE "
        + HINT
        + "       E_TUSHIN_MNG"
        + "   SET A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + ","
        + "       A_KEIHOR_RECV_ID = ?,"
        + "       A_MSK_END_DT = ?,"
        + "       A_REC_TIMESTAMP = SYSDATE,"
        + "       A_REC_UPDATE_ID = '" + FunctionConstants.COMM_TRBL_MANAGE_ID + "'"
        + " WHERE A_KEIHO_ID = ?";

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
    public CommTrblManageInfoUpdRestDAO(String newUserId) {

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

        CommTrblManageInfoUpdBO commTrblManageInfoUpdBO = (CommTrblManageInfoUpdBO)bo;
        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        psW.setLong(1, commTrblManageInfoUpdBO.getKeihoId());
        psW.setTimestamp(2, commTrblManageInfoUpdBO.getMskEndDt());
        psW.setLong(3, commTrblManageInfoUpdBO.getHAKeihoId());

        return ps;
    }
}

/*
 * $Log: CommTrblManageInfoUpdRestDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
