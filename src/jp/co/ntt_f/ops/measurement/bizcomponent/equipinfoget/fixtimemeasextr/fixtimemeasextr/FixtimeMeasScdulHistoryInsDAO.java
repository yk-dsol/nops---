package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測スケジュール変更履歴登録クラスです。</p>
 * <p>[詳 細] 定時計測スケジュール変更履歴テーブルに登録するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class FixtimeMeasScdulHistoryInsDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasScdulHistoryInsDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
       = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasScdulHistoryInsDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定時計測スケジュール変更履歴登録";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "FixtimeMeasScdulHistoryInsDAO");

    /**
     * SQLです。
     */
    private static final String SQL =
                    "INSERT "
                    + HINT
                    + " INTO"
                    +   " E_TEIIJ_TIME_LINE_R"      // 定時計測スケジュール変更履歴
                    +   "("
                    +     "A_TEIJI_SCHE_RID"
                    +     ", A_TEIJI_SCHE_ID"
                    +     ", A_SCHE_STRT_MDT"
                    +     ", A_SCHE_END_MDT"
                    +     ", A_SCHE_STOP_MDT"
                    +     ", A_SCHE_EXE"
                    +     ", A_SCHE_CHNG_MDT"
                    +     ", A_SCHE_SET_ID"
                    +     ", A_SCHE_SET_MDT"
                    +     ", A_REC_TIMESTAMP"
                    +     ", A_REC_UPDATE_ID"
                    +   ")"
                    +   " SELECT "
                    +     "A_TEIJI_SCHE_RID_SEQ.NEXTVAL"
                    +     ", A_TEIJI_SCHE_ID"
                    +     ", A_SCHE_STRT_MDT"
                    +     ", A_SCHE_END_MDT"
                    +     ", NULL"
                    +     ", A_SCHE_EXE"
                    +     ", SYSDATE"
                    +     ", A_SCHE_SET_ID"
                    +     ", A_SCHE_SET_MDT"
                    +     ", SYSDATE"
                    +     ", ?"
                    + " FROM"
                    +   " E_TEIIJ_TIME_LINE"        // 定時計測スケジュール
                    + " WHERE"
                    +   " A_TEIJI_SCHE_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasScdulHistoryInsDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        // 定時計測スケジュール情報格納オブジェクトを取得
        FixtimeMeasScdulBO condBO = (FixtimeMeasScdulBO)bo;

        int index = 1;
        ps.setString(index++, condBO.getUserId());
        ps.setLong(index++, condBO.getTeijiScheId());

        return ps;
    }

}

/*
 * $Log: FixtimeMeasScdulHistoryInsDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
