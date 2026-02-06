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

/**
 * <p>[概 要] 自動遠隔試験スケジュール取得(リトライ時)クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class AutoRemoteTestScdulRetryGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestScdulRetryGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "自動遠隔試験スケジュール取得(リトライ時)";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "AutoRemoteTestScdulRetryGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AutoRemoteTestScdulRetryGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL =
                "SELECT "
                + HINT
                + " A.A_AUTO_REM_ID"
                + ", A.A_ERROR_CD"
                + ", A.A_SKNJIS_CD"
                + " FROM"
                + " E_XFER X"
                + ", E_SOTI S"
                + ", E_REQUEST R"
                + ", E_AUTO_REMSIKEN A"
                + " WHERE"
                + " X.A_XFER_ID = ?"
                + " AND"
                + " X.A_GENYOU_FLG = ?"
                + " AND"
                + " X.A_XFER_ID = S.A_XFER_ID"
                + " AND"
                + " S.A_SERIAL_CH_NO = ?"
                + " AND"
                + " S.A_GENYOU_FLG = ?"
                + " AND"
                + " S.A_SOTI_ID = R.A_SOTI_ID"
                + " AND"
                + " R.A_YOUKYU_SBT = ?"
                + " AND"
                + " R.A_AUTO_REM_ID = A.A_AUTO_REM_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public AutoRemoteTestScdulRetryGetDAO(String userId) {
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
        ps.setString(i++, condBO.getXferId());
        ps.setInt(i++, condBO.getGenyouFlg());
        ps.setInt(i++, condBO.getSerialChNo());
        ps.setInt(i++, condBO.getGenyouFlg());
        ps.setInt(i++, condBO.getYoukyuSbt());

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

        while (rs.next()) {
            AutoRemoteTestScdulBO record = new AutoRemoteTestScdulBO();
            record.setAutoRemId(rs.getString("A_AUTO_REM_ID"));
            record.setErrorCd(rs.getString("A_ERROR_CD"));
            record.setSknjisCd(rs.getInt("A_SKNJIS_CD"));
            list.add(record);
        }
        return list;
    }
}

/*
 * $Log: AutoRemoteTestScdulRetryGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
