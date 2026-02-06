package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.bkuprealarmanalyze;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報履歴Ｅを更新するクラスです。</p>
 * <p>[詳 細] 検索キーは <li>警報ＩＤ</li><br>
 *            更新項目は <li>復旧警報ＩＤ</li> です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class AlarmHistoryUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmHistoryUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報履歴Ｅ更新クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "AlarmHistoryUpdateDAO");

    /**
     * 警報履歴Ｅ更新ＳＱＬ文です。
     */
    private static final String UPDATE_SQL =
        "UPDATE" + HINT
        + " E_KEIHOR"
        + " SET"
        + " A_RECV_ID = ?,"
        + " A_REC_TIMESTAMP = SYSDATE,"
        + " A_REC_UPDATE_ID = '" + FunctionConstants.BKUP_RE_ALARM_ANALYZE_ID + "'"
        + " WHERE"
        + " A_KEIHO_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmHistoryUpdateDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public AlarmHistoryUpdateDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] 警報履歴Ｅを更新するＳＱＬ文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo 警報登録ビジネスオブジェクト
     * @return 警報履歴Ｅ更新ＳＱＬ文
     */
    protected String createSql(IBusinessObject newBo) {
        return UPDATE_SQL;
    }

    /**
     * <p>[概 要] ＳＱＬ文にパラメタを設定します。</p>
     * <p>[詳 細] 更新キーは 警報ＩＤ です。
     *            更新項目は 復旧警報ＩＤ です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメタを設定するプリペアドステートメント
     * @param newBo パラメタ設定用ビジネスオブジェクト
     * @return パラメタ設定済みのプリペアドステートメント
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected PreparedStatement setParameter(PreparedStatement newPs, IBusinessObject newBo)
        throws SQLException {

        final int paramRecvId = 1;
        final int paramKeihoId = 2;

        PreparedStatementWrap wrap = new PreparedStatementWrap(newPs);

        AlarmEntryBO entryBO = (AlarmEntryBO) newBo;
        wrap.setLongNull(paramRecvId, entryBO.getRecvId());
        wrap.setLongNull(paramKeihoId, entryBO.getKeihoId());

        return newPs;
    }

}

/*
 * $Log: AlarmHistoryUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */