package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測値通信異常登録格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/21 CWK2-0026 PT3 対応。
 *            2006/10/06 CWK2-0036 PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 廣瀬 直之
 * @author 2006/07/21 野崎 啓史 CWK2-0026 PT3 故障対応
 * @author 2006/10/06 野崎 啓史 CWK2-0036 PT3 故障対応
 */
final class FixtimeMeasValCommTrblEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasValCommTrblEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    // CWK2-0026PT3 修正開始
    // private static final String HINT_SEL = DBUtil.createSelHint("", "FixtimeMeasValCommTrblEntryDAO");
    private static final String HINT_SEL = DBUtil.createSelHint("INDEX(TANSI E_TEIJI_TANSI_N1)",
            "FixtimeMeasValCommTrblEntryDAO");
    // CWK2-0026PT3 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT_INS = DBUtil.createInsHint("", "FixtimeMeasValCommTrblEntryDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "定時計測値通信異常登録";

// CWK2-0036PT3 修正開始
//    /**
//     * SQL(STEP2)です。
//     */
//    private static final String SQL_STEP2 = "INSERT "
//                    + HINT_INS
//                    + " INTO E_TEIJI_VAL"
//                    + " ("
//                    + "A_TEIJI_KEISOKU_VAL_ID"
//                    + ", A_TEIJI_KEISOKU_TERM_ID"
//                    + ", A_TIME"
//                    + ", A_KEISOKU"
//                    + ", A_KEISOKU_ERR_CD"
//                    + ", A_REC_TIMESTAMP"
//                    + ", A_REC_UPDATE_ID"
//                    + ")"
//                    + " SELECT "
//                    + HINT_SEL
//                    + " A_TEIJI_KEISOKU_VAL_ID_SEQ.NEXTVAL"
//                    + ", TANSI.A_TEIJI_KEISOKU_TERM_ID"
//                    + ", SYSDATE"
//                    + ", ?"
//                    + ", ?"
//                    + ", SYSDATE"
//                    + ", ?"
//                    + " FROM"
//                    + " E_TEIJI_TANSI TANSI"
//                    // CWK2-0026PT3 追加開始
//                    + ", E_KEISOKU KSK"
//                    // CWK2-0026PT3 追加終了
//                    + " WHERE"
//                    // CWK2-0026PT3 修正開始
//                    // + " TANSI.A_TEIJI_SCHE_ID = ?";
//                    + " TANSI.A_SOTI_ID = KSK.A_SOTI_ID"
//                    + " AND"
//                    + " TANSI.A_KEISOKU_CD = KSK.A_KEISOKU_CD"
//                    + " AND"
//                    + " ("
//                    + "TANSI.A_TEIJI_SCHE_ID"
//                    + ", TANSI.A_SOTI_ID"
//                    + ", TANSI.A_KEISOKU_CD"
//                    + ", TANSI.A_REC_TIMESTAMP"
//                    + ")"
//                    + " IN"
//                    + " ("
//                    + " SELECT"
//                    + " A_TEIJI_SCHE_ID"
//                    + ", A_SOTI_ID"
//                    + ", A_KEISOKU_CD"
//                    + ", MAX(A_REC_TIMESTAMP)"
//                    + " FROM"
//                    + " E_TEIJI_TANSI"
//                    + " WHERE"
//                    + " A_TEIJI_SCHE_ID = ?"
//                    + " GROUP BY"
//                    + " A_TEIJI_SCHE_ID"
//                    + ", A_SOTI_ID"
//                    + ", A_KEISOKU_CD"
//                    + " )";
//                    // CWK2-0026PT3 修正終了

    /**
     * SQL(STEP2)共通部1です。
     */
    private static final String SQL_STEP2_COMMON1 = "INSERT "
                    + HINT_INS
                    + " INTO E_TEIJI_VAL"
                    + " ("
                    + "A_TEIJI_KEISOKU_VAL_ID"
                    + ", A_TEIJI_KEISOKU_TERM_ID"
                    + ", A_TIME"
                    + ", A_KEISOKU"
                    + ", A_KEISOKU_ERR_CD"
                    + ", A_REC_TIMESTAMP"
                    + ", A_REC_UPDATE_ID"
                    + ")"
                    + " SELECT "
                    + HINT_SEL
                    + " A_TEIJI_KEISOKU_VAL_ID_SEQ.NEXTVAL"
                    + ", TANSI.A_TEIJI_KEISOKU_TERM_ID"
                    + ", SYSDATE"
                    + ", ?"
                    + ", ?"
                    + ", SYSDATE"
                    + ", ?"
                    + " FROM"
                    + " E_TEIJI_TANSI TANSI"
                    + ", E_KEISOKU KSK";

    /**
     * SQL(STEP2)共通部2です。
     */
    private static final String SQL_STEP2_COMMON2 = " TANSI.A_SOTI_ID = KSK.A_SOTI_ID"
                    + " AND"
                    + " TANSI.A_KEISOKU_CD = KSK.A_KEISOKU_CD"
                    + " AND"
                    + " ("
                    + "TANSI.A_TEIJI_SCHE_ID"
                    + ", TANSI.A_SOTI_ID"
                    + ", TANSI.A_KEISOKU_CD"
                    + ", TANSI.A_REC_TIMESTAMP"
                    + ")"
                    + " IN"
                    + " ("
                    + " SELECT"
                    + " A_TEIJI_SCHE_ID"
                    + ", A_SOTI_ID"
                    + ", A_KEISOKU_CD"
                    + ", MAX(A_REC_TIMESTAMP)"
                    + " FROM"
                    + " E_TEIJI_TANSI"
                    + " WHERE"
                    + " A_TEIJI_SCHE_ID = ?"
                    + " GROUP BY"
                    + " A_TEIJI_SCHE_ID"
                    + ", A_SOTI_ID"
                    + ", A_KEISOKU_CD"
                    + " )";

    /**
     * MURE通信異常通知の場合のSQL(STEP2)WHERE句です。
     */
    private static final String SQL_STEP2_MURE = " XFR.A_CENTER_DIV_ID = ?"
        + " AND"
        + " XFR.A_GENYOU_FLG = ?"
        + " AND"
        + " ST.A_XFER_ID = XFR.A_XFER_ID"
        + " AND"
        + " ST.A_GENYOU_FLG = ?"
        + " AND"
        + " TANSI.A_SOTI_ID = ST.A_SOTI_ID"
        + " AND";
// CWK2-0036PT3 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasValCommTrblEntryDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // CWK2-0036PT3 修正開始
        //return SQL_STEP2;
        FixtimeMeasValCommTrblEntryBO paramBo = (FixtimeMeasValCommTrblEntryBO) bo;
        if (paramBo.getCenterDivId() != null) {
            // MURE通信異常通知の場合
            return SQL_STEP2_COMMON1 + ", E_XFER XFR, E_SOTI ST" + " WHERE" + SQL_STEP2_MURE + SQL_STEP2_COMMON2;
        } else {
            // SNMP通信異常通知の場合
            return SQL_STEP2_COMMON1 + " WHERE" + SQL_STEP2_COMMON2;
        }
        // CWK2-0036PT3 修正終了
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
        FixtimeMeasValCommTrblEntryBO paramBo = (FixtimeMeasValCommTrblEntryBO) bo;

        int index = 0;
        // 登録内容
        ps.setInt(++index, 0);
        ps.setInt(++index, KeisokuErrCdConstants.COMMUNICATION_TROUBLE);
        ps.setString(++index, paramBo.getRecUpdateId());
        // CWK2-0036PT3 追加行
        // 検索キー(MURE通信異常通知の場合)
        if (paramBo.getCenterDivId() != null) {
            ps.setString(++index, paramBo.getCenterDivId());
            ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
            ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        }
        // CWK2-0036PT3 追加終了
        // 検索キー
        ps.setLong(++index, paramBo.getTeijiScheId());

        return ps;
    }
}

/*
 * $Log: FixtimeMeasValCommTrblEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
