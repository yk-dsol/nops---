package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.YokusiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 待ちタイマ中警報管理Eに停電待ち情報を登録するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class PowerfailWaitingEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailWaitingEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電待ちタイマ中情報登録クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "PowerfailWaitingEntryDAO");

    /**
     * 登録用のSQL文です。
     */
    private static final String INSERT_SQL =
        "INSERT " + HINT + " INTO E_MATI_TIMER ("
        +     " A_GEN_ID,"
        +     " A_RECV_ID,"
        +     " A_YOKUSISBT_CD,"
        +     " A_BILL_ID,"
        +     " A_MATI_TIMEOUT_DT,"
        +     " A_REC_TIMESTAMP,"
        +     " A_REC_UPDATE_ID"
        + " ) VALUES ( "
        +     "?, "                                           // 1 発生警報ID
        +     "NULL, "                                        // 2 復旧警報ID
        +     YokusiSbtCdConstants.TIDEN_MATI + ", "          // 3 待ち種別CD = "停電待ち警報"
        +     "?, "                                           // 4 ビルID
        +     "?, "                                           // 5 待ちタイムアウト日時
        +     "SYSDATE, "                                     // 6 レコード更新日時
        +     "'" + FunctionConstants.MSK_MANAGE_ID + "' )";  // 7 レコード更新者


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailWaitingEntryDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public PowerfailWaitingEntryDAO(String newFunctionName, String newUserId) {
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
        return INSERT_SQL;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
        throws SQLException {

        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);
        WaitingTimerInfoBO param = (WaitingTimerInfoBO)bo;

        psWrap.setLongNull(1, param.getGenId());           // 1 発生警報ID
        psWrap.setString(2, param.getBillId());            // 4 ビルID
        psWrap.setTimestamp(3, param.getMatiTimeoutDt());  // 5 待ちタイムアウト日時

        return ps;
    }

}

/*
 * $Log: PowerfailWaitingEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
