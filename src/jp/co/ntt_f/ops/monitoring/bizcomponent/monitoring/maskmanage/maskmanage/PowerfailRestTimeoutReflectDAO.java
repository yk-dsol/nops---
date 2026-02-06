package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.PowerfailWaitingJudgeFlagConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 復電マスクのタイムアウトをビル状態管理Eに反映するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class PowerfailRestTimeoutReflectDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailRestTimeoutReflectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "復電マスクタイムアウト状態反映クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "PowerfailRestTimeoutReflectDAO");

    /**
     * 更新用のSQL文です。
     */
    private static final String UPDATE_SQL =
        "UPDATE " + HINT + " E_BLPOS"
        +   " SET A_TIDENMACHI_FLG = " + PowerfailWaitingJudgeFlagConstants.EXEC   // 停電待ち判定フラグ = "あり"
        +      ", A_TIDENMSK_POS_FLG = " + TidenMskPosFlgConstants.FLAG_OFF     // 停電マスク状態フラグ = "マスクなし"
        +      ", A_HUDENMSK_DT = NULL"                                         // 復電タイマ日時
        +      ", A_REC_TIMESTAMP = SYSDATE"                                    // レコード更新日時 = システム日時
        +      ", A_REC_UPDATE_ID = '" + FunctionConstants.MSK_MANAGE_ID + "'"  // レコード更新者 = 機能ID
        + " WHERE A_BILL_ID = ?"                                                // パラメータ1: ビルID
        +   " AND A_HUDENMSK_DT <= ?";                                          // パラメータ2: 復電タイマ日時


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailRestTimeoutReflectDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public PowerfailRestTimeoutReflectDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return UPDATE_SQL;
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
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        PreparedStatementWrap wrap = new PreparedStatementWrap(ps);
        // 受け取るのはタイムアウト判定情報です。
        TimeoutJudgeInfoBO param = (TimeoutJudgeInfoBO)bo;

        wrap.setString(1, param.getBillId());            // 1 ビルID
        wrap.setTimestamp(2, param.getTimeoutSysDt());   // 2 復電タイマ日時

        return ps;
    }

}

/*
 * $Log: PowerfailRestTimeoutReflectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
