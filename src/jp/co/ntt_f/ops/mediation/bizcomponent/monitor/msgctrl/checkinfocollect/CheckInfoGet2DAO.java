package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
// CWK2-0306SI4 削除開始
//import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
//import jp.co.ntt_f.ops.common.constants.SikibetuFlgConstants;
// CWK2-0306SI4 削除終了
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 診断情報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2005/11/29 CWK2-0210PT 対応。
 *            2005/12/16 CWK2-0303PT 対応。
 *            2005/12/16 CWK2-0307PT 対応。
 *            2006/5/29 CWK2-0306SI4 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/05/29 野崎 啓史 CWK2-0306 SI4 バグ修正
 */
final class CheckInfoGet2DAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoGet2DAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    // CWK2-0306SI4 修正開始
//    private static final String FUNCTION_NAME = "診断情報取得";
    private static final String FUNCTION_NAME = "対象監視装置取得";
    // CWK2-0306SI4 修正終了

    /**
     * ヒント句です。
     */
    // CWK2-0306SI4 修正開始
//    private static final String HINT = DBUtil.createSelHint("INDEX(S1 E_SINDAN_P)", "CheckInfoGet2DAO");
    private static final String HINT = DBUtil.createSelHint("", "CheckInfoGet2DAO");
    // CWK2-0306SI4 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
             = MessageHandlerUtil.getMessageHandlingHelper(CheckInfoGet2DAO.class);

// CWK2-0306SI4 削除開始
//    /**
//     * FROM句のインラインビュー(センタ接続装置IDによる条件)です。
//     */
//    private static final String VIEW_CENTER_DIV_ID =
//                    "SELECT"
//                    + " /*+ ORDERED USE_NL(SO SI) INDEX(SO E_SOTI_N14) INDEX(XF E_XFER_N1) INDEX(SO E_SINDAN_N3) */"
//                    + " SO.A_SOTI_ID"
//                    + ", MAX(SI.A_SINDAN_ID) A_SINDAN_ID"
//                    + ", MAX(SI.A_SINDAN_SYU_MDT) A_SINDAN_SYU_MDT"
//                    + " FROM"
//                    + " E_XFER XF"
//                    + ", E_SOTI SO"
//                    + ", E_SINDAN SI"
//                    + " WHERE"
//                    + " XF.A_CENTER_DIV_ID = ?"
//                    + " AND XF.A_GENYOU_FLG = ?"
//                    + " AND XF.A_XFER_ID = SO.A_XFER_ID"
//                    + " AND SO.A_GENYOU_FLG = ?"
//                    + " AND SO.A_SOTI_ID = SI.A_SOTI_ID"
//                    + " AND SO.A_SERIAL_CH_NO = SI.A_SERIAL_CH_NO"
//                    + " AND SI.A_SIKIBETU_FLG <> ?"
//                    + " GROUP BY SO.A_SOTI_ID";

//    /**
//     * FROM句のインラインビュー(情報転送装置IDによる条件)です。
//     */
//    private static final String VIEW_XFER_ID =
//                    "SELECT"
//                    + " /*+ INDEX(SO E_SOTI_N14) INDEX(XF E_XFER_N1) INDEX(SI E_SINDAN_N3) */"
//                    + " SO.A_SOTI_ID"
//                    + ", MAX(SI.A_SINDAN_ID) A_SINDAN_ID"
//                    + ", MAX(SI.A_SINDAN_SYU_MDT) A_SINDAN_SYU_MDT"
//                    + " FROM"
//                    + " E_XFER XF"
//                    + ", E_SOTI SO"
//                    + ", E_SINDAN SI"
//                    + " WHERE"
//                    + " XF.A_XFER_ID = ?"
//                    + " AND XF.A_GENYOU_FLG = ?"
//                    + " AND XF.A_XFER_ID = SO.A_XFER_ID"
//                    + " AND SO.A_GENYOU_FLG = ?"
//                    + " AND SO.A_SOTI_ID = SI.A_SOTI_ID"
//                    + " AND SO.A_SERIAL_CH_NO = SI.A_SERIAL_CH_NO"
//                    + " AND SI.A_SIKIBETU_FLG <> ?"
//                    + " GROUP BY SO.A_SOTI_ID";

//    /**
//     * FROM句のインラインビュー(情報転送装置ユニットIDによる条件)です。
//     */
//    private static final String VIEW_XFERUNIT_ID =
//                    "SELECT"
//                    + " /*+ INDEX(SO E_SOTI_N14) INDEX(SI E_SINDAN_N3) */"
//                    + " SO.A_SOTI_ID"
//                    + ", MAX(SI.A_SINDAN_ID) A_SINDAN_ID"
//                    + ", MAX(SI.A_SINDAN_SYU_MDT) A_SINDAN_SYU_MDT"
//                    + " FROM"
//                    + " E_SOTI SO"
//                    + ", E_SINDAN SI"
//                    + " WHERE"
//                    + " SO.A_XFERUNIT_ID = ?"
//                    + " AND SO.A_GENYOU_FLG = ?"
//                    + " AND SO.A_SOTI_ID = SI.A_SOTI_ID"
//                    + " AND SO.A_SERIAL_CH_NO = SI.A_SERIAL_CH_NO "
//                    + " AND SI.A_SIKIBETU_FLG <> ?"
//                    + " GROUP BY SO.A_SOTI_ID";

//    /**
//     * FROM句のインラインビュー(監視装置IDによる条件)です。
//     */
//    private static final String VIEW_SOTI_ID =
//                    "SELECT"
//                    + " /*+ INDEX(SO E_SOTI_N1) INDEX(SI E_SINDAN_N1) */"
//                    + " SO.A_SOTI_ID"
//                    + ", MAX(SI.A_SINDAN_ID) A_SINDAN_ID"
//                    + ", MAX(SI.A_SINDAN_SYU_MDT) A_SINDAN_SYU_MDT"
//                    + " FROM"
//                    + " E_SOTI SO"
//                    + ", E_SINDAN SI"
//                    + " WHERE"
//                    + " SO.A_SOTI_ID = ?"
//                    + " AND SO.A_GENYOU_FLG = ?"
//                    + " AND SO.A_SOTI_ID = SI.A_SOTI_ID"
//                    + " AND SO.A_SERIAL_CH_NO = SI.A_SERIAL_CH_NO"
//                    + " AND SI.A_SIKIBETU_FLG <> ?"
//                    + " GROUP BY SO.A_SOTI_ID";
// CWK2-0306SI4 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CheckInfoGet2DAO(String userId) {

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

        CheckInfoGetBO condBO = (CheckInfoGetBO) bo;

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        // CWK2-0306SI4 修正開始
//        sql.append(" S1.A_SOTI_ID");
//        sql.append(", S1.A_ENSKN_ID");
//        sql.append(", S1.A_TIME");
//        sql.append(", S1.A_SIKIBETU_FLG");
//        sql.append(", S1.A_SHINDAN_G");
//        sql.append(" FROM");
//        sql.append(" E_SINDAN S1");
//        sql.append(", (");
        sql.append(" SR.A_SOTI_ID,");
        sql.append(" SR.A_DT_DI_FLG");
        sql.append(" FROM");
        sql.append(" E_SINDAN_REQ SR");
        sql.append(", E_SOTI SO");
        if (condBO.getCenterDivId() != null) {
            // センタ接続装置IDによる条件の場合
//            sql.append(VIEW_CENTER_DIV_ID);
            sql.append(", E_XFER XF");
            sql.append(" WHERE");
            sql.append(" XF.A_CENTER_DIV_ID = ?");
            sql.append(" AND");
            sql.append(" XF.A_GENYOU_FLG = ?");
            sql.append(" AND");
            sql.append(" SO.A_XFER_ID = XF.A_XFER_ID");
        } else if (condBO.getXferId() != null) {
            // 情報転送装置IDによる条件の場合
//            sql.append(VIEW_XFER_ID);
            sql.append(", E_XFER XF");
            sql.append(" WHERE");
            sql.append(" XF.A_XFER_ID = ?");
            sql.append(" AND");
            sql.append(" XF.A_GENYOU_FLG = ?");
            sql.append(" AND");
            sql.append(" SO.A_XFER_ID = XF.A_XFER_ID");
        } else if (condBO.getXferunitId() != null) {
            // 情報転送装置ユニットIDによる条件の場合
//            sql.append(VIEW_XFERUNIT_ID);
            sql.append(" WHERE");
            sql.append(" SO.A_XFERUNIT_ID = ?");
        } else if (condBO.getSotiId() != null) {
            // 監視装置IDによる条件の場合
//            sql.append(VIEW_SOTI_ID);
            sql.append(" WHERE");
            sql.append(" SO.A_SOTI_ID = ?");
        }
//        sql.append(") S2");
//        sql.append(" WHERE");
//        sql.append(" S1.A_SINDAN_ID = S2.A_SINDAN_ID");
//        sql.append(" AND S1.A_KIZOKU_FLG = ?");
        sql.append(" AND");
        sql.append(" SO.A_GENYOU_FLG = ?");
        sql.append(" AND");
        sql.append(" SR.A_SOTI_ID = SO.A_SOTI_ID");
        // CWK2-0306SI4 修正終了
        return sql.toString();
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

        CheckInfoGetBO condBO = (CheckInfoGetBO) bo;

        int i = 1;
        if (condBO.getCenterDivId() != null) {
            // センタ接続装置IDによる条件の場合
            ps.setString(i++, condBO.getCenterDivId());
            ps.setInt(i++, GenyouFlgConstants.FLAG_ON);

        } else if (condBO.getXferId() != null) {
            // 情報転送装置IDによる条件の場合
            ps.setString(i++, condBO.getXferId());
            ps.setInt(i++, GenyouFlgConstants.FLAG_ON);

        } else if (condBO.getXferunitId() != null) {
            // 情報転送装置ユニットIDによる条件の場合
            ps.setString(i++, condBO.getXferunitId());

        } else if (condBO.getSotiId() != null) {
            // 監視装置IDによる条件の場合
            ps.setString(i++, condBO.getSotiId());

        }
        ps.setInt(i++, GenyouFlgConstants.FLAG_ON);
        // CWK2-0306SI4 削除開始
//        ps.setInt(i++, SikibetuFlgConstants.AUTO_REMOTE_TEST_CHECK);
//        ps.setInt(i++, KizokuFlgConstants.FLAG_ON);
        // CWK2-0306SI4 削除終了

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

        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        ArrayList lst = new ArrayList();
        while (rs.next()) {
            CheckInfoGetBO record = new CheckInfoGetBO();
            record.setSotiId(rs.getString("A_SOTI_ID"));
            // CWK2-0306SI4 修正開始
//            record.setEnsknId(rsWrap.getLongNull("A_ENSKN_ID"));
//            record.setTime(rs.getTimestamp("A_TIME"));
//            record.setSikibetuFlg(rs.getInt("A_SIKIBETU_FLG"));
//            record.setShindanG(rs.getString("A_SHINDAN_G"));
            record.setDtDiFlg(rsWrap.getIntNull("A_DT_DI_FLG"));
            // CWK2-0306SI4 修正終了
            lst.add(record);
        }

        return lst;
    }

}

/*
 * $Log: CheckInfoGet2DAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */