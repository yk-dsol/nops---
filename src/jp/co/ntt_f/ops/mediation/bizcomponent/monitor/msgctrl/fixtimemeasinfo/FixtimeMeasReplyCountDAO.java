package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
// CWK2-0031MA 追加開始
import java.text.SimpleDateFormat;
// CWK2-0031MA 追加終了
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測応答カウントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/30 CWK2-0130 PT 対応。
 *            2005/12/15 CWK2-0324 PT 対応。
 *            2006/08/17 CWK2-0031 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/08/17 野崎 啓史 CWK2-0031 MA 故障対応
 */
final class FixtimeMeasReplyCountDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasReplyCountDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint
        ("USE_NL(TT,S,TV) INDEX(TT E_TEIJI_TANSI_N1) INDEX(TV E_TEIJI_VAL_N1) INDEX(S E_SOTI_N1)",
         "FixtimeMeasReplyCountDAO");

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "定時計測応答カウント";

    /**
     * SQLです。
     */
    private static final String SQL =
                    "SELECT "
                    + HINT
                    + " COUNT(TT.A_TEIJI_KEISOKU_TERM_ID) CNT"
                    + " FROM"
                    + " E_TEIJI_TANSI TT"
                    + ", E_TEIJI_VAL TV"
                    + ", E_SOTI S"
                    + " WHERE"
                    + " TT.A_TEIJI_SCHE_ID = ?"
                    + " AND"
                    + " TV.A_TEIJI_KEISOKU_TERM_ID = TT.A_TEIJI_KEISOKU_TERM_ID"
                    + " AND"
                    // CWK2-0031MA 修正開始
                    //+ " TV.A_REC_TIMESTAMP BETWEEN ? AND SYSDATE"
                    + " TV.A_REC_TIMESTAMP BETWEEN TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS') AND SYSDATE"
                    // CWK2-0031MA 修正終了
                    + " AND"
                    + " S.A_SOTI_ID = TT.A_SOTI_ID"
                    + " AND"
                    + " S.A_GENYOU_FLG = ?"
                    + " AND"
                    + " S.A_SOTI_IF_CD <> ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasReplyCountDAO(String userId) {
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

        FixtimeMeasReplyCountBO paramBO = (FixtimeMeasReplyCountBO)bo;

        int i = 1;
        ps.setLong(i++, paramBO.getTeijiScheId());
        // CWK2-0031MA 修正開始
        //ps.setTimestamp(i++, paramBO.getTimerReqTime());
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        ps.setString(i++,  dateFormat.format(paramBO.getTimerReqTime()));
        // CWK2-0031MA 修正終了
        ps.setInt(i++, paramBO.getGenyouFlg());
        ps.setInt(i++, paramBO.getSotiIfCd());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        rs.next();
        list.add(rs.getBigDecimal("CNT"));
        return list;
    }

}

/*
 * $Log: FixtimeMeasReplyCountDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
