package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.autoremotetest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
// CWK2-0113MA 追加行
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;

/**
 * <p>[概 要] 自動遠隔試験スケジュール取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2005/12/22 CWK2-0393PT 対応。
 *            2006/05/18 CWK2-0042 FC 対応。
 *            2006/09/04 CWK2-0113 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/05/18 野崎 啓史 CWK2-0042 FC 故障対応
 * @author 2006/09/04 野崎 啓史 CWK2-0113 MA 故障対応
 */
final class AutoRemoteTestScdulGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestScdulGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "自動遠隔試験スケジュール取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint
            ("INDEX(A E_AUTO_REMSIKEN_P) INDEX(R E_REQUEST_N1)", "AutoRemoteTestScdulGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AutoRemoteTestScdulGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL =
        "SELECT "
        + HINT
        + " A.A_SKNJIS_CD"
        + ", A.A_ERROR_CD"
        + ", A.A_SOTI_ID"
        // CWK2-0113MA 修正開始
        //// CWK2-0042FC 追加開始
        //+ ", A.A_REC_TIMESTAMP"
        //// CWK2-0042FC 追加終了
        + ", R.A_JYOTAISBT_FLG"
        // CWK2-0113MA 修正終了
        + " FROM"
        + " E_AUTO_REMSIKEN A"
        + ", E_REQUEST R"
        + " WHERE"
        + " R.A_YOUKYU_SBT = ?"
        + " AND"
        + " R.A_AUTO_REM_ID = ?"
        + " AND"
        + " R.A_AUTO_REM_ID = A.A_AUTO_REM_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public AutoRemoteTestScdulGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        AutoRemoteTestScdulBO condBO = (AutoRemoteTestScdulBO) bo;

        int i = 1;
        ps.setInt(i++, condBO.getYoukyuSbt());
        ps.setString(i++, condBO.getAutoRemId());
        return ps;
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

        // CWK2-0113MA 追加行
        ResultSetWrap rsw = new ResultSetWrap(rs);

        while (rs.next()) {
            AutoRemoteTestScdulBO record = new AutoRemoteTestScdulBO();
            record.setSknjisCd(rs.getInt("A_SKNJIS_CD"));
            record.setErrorCd(rs.getString("A_ERROR_CD"));
            record.setSotiId(rs.getString("A_SOTI_ID"));
            // CWK2-0113MA 修正開始
            //// CWK2-0042FC 追加開始
            //record.setRecTimestamp(rs.getTimestamp("A_REC_TIMESTAMP"));
            //// CWK2-0042FC 追加終了
            record.setJyotaiSbt(rsw.getIntNull("A_JYOTAISBT_FLG"));
            // CWK2-0113MA 修正終了
            list.add(record);
        }
        return list;
    }
}

/*
 * $Log: AutoRemoteTestScdulGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
