package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測値更新クラスです。</p>
 * <p>[詳 細] 定時計測値テーブルを更新するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/28 CWK2-0325PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class FixtimeMeasValUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasValUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasValUpdDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定時計測値更新";

    /**
     * UPDATE文のヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint
            ("INDEX(E_TEIJI_VAL E_TEIJI_VAL_P)", "FixtimeMeasValUpdDAO");

    /**
     * SQLです。
     */
    private static final String SQL =
                    "UPDATE "
                    + HINT_UPD
                    +   " E_TEIJI_VAL"
                    + " SET"
                    +   " A_KEISOKU_ERR_CD = ?"
                    +   ", A_REC_TIMESTAMP = SYSDATE"
                    +   ", A_REC_UPDATE_ID = ?"
                    + " WHERE"
                    +   " A_TEIJI_KEISOKU_VAL_ID IN"
                    +     " (SELECT /*+ USE_NL(TV AA) INDEX(TV E_TEIJI_VAL_N1) */"
                    +       " A_TEIJI_KEISOKU_VAL_ID"
                    +     " FROM"
                    +       " E_TEIJI_VAL TV"
                    +       ", (SELECT /*+ LEADING(S) USE_NL(S TS TT) INDEX(TT E_TEIJI_TANSI_N2)"
                    +       " INDEX(S E_SOTI_N2) INDEX(TS E_TEIIJ_TIME_LINE_S_N2) */"
                    +         " DISTINCT TT.A_TEIJI_KEISOKU_TERM_ID"
                    +       " FROM"
                    +       " E_SOTI S"
                    +       ", E_TEIIJ_TIME_LINE_S TS"
                    +       ", E_TEIJI_TANSI TT"
                    +       " WHERE"
                    +         " S.A_BILL_ID = ?"
                    +         " AND S.A_GENYOU_FLG = ?"
                    +         " AND S.A_XFER_ID = ?"
                    +         " AND TS.A_SOTI_ID = S.A_SOTI_ID"
                    +         " AND TS.A_YOKYU_POS_FLG = ?"
                    +         " AND TT.A_SOTI_ID = TS.A_SOTI_ID"
                    +       ") AA"
                    +     " WHERE"
                    +       " TV.A_TEIJI_KEISOKU_TERM_ID = AA.A_TEIJI_KEISOKU_TERM_ID"
                    +     ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasValUpdDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 定時計測値テーブル更新SQLを作成します。</p>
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                                                            throws SQLException {

        // 定時計測値更新情報
        FixtimeMeasValUpdBO paramBO = (FixtimeMeasValUpdBO)bo;

        int index = 1;
        // パラメータを設定
        ps.setInt(index++, paramBO.getKeisokuErrCd());
        ps.setString(index++, paramBO.getRecUpdateId());
        ps.setString(index++, paramBO.getBillId());
        ps.setInt(index++, paramBO.getGenyouFlg());
        ps.setString(index++, paramBO.getXferId());
        ps.setInt(index++, paramBO.getYokyuPosFlg());

        return ps;
    }
}

/*
 * $Log: FixtimeMeasValUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
