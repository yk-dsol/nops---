package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測スケジュール回復更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/15 CWK2-0313PT 対応。
 *            2006/01/11 CWK2-0415PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 廣瀬 直之
 */
final class FixtimeMeasScdulRecovMureUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasScdulRecovMureUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * UPDATE文のヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint
            ("INDEX(E_TEIIJ_TIME_LINE E_TEIIJ_TIME_LINE_P)", "FixtimeMeasScdulRecovMureUpdDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "定時計測スケジュール回復更新(MURE)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasScdulRecovMureUpdDAO(String userId) {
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

        StringBuffer sql = new StringBuffer();
        sql.append("UPDATE ");
        sql.append(HINT_UPD);
        sql.append(" E_TEIIJ_TIME_LINE");
        sql.append(" SET");
        sql.append(" A_STATUS = ?");
        sql.append(", A_REC_TIMESTAMP = SYSDATE");
        sql.append(", A_REC_UPDATE_ID = ?");
        sql.append(" WHERE A_TEIJI_SCHE_ID IN");
        sql.append(" (SELECT /*+ ORDERED USE_NL(XF SO TTLS TTL) */");
        sql.append(" DISTINCT");
        sql.append(" TTL.A_TEIJI_SCHE_ID");
        sql.append(" FROM");
        sql.append(" E_XFER XF");
        sql.append(", E_SOTI SO");
        sql.append(", E_TEIIJ_TIME_LINE_S TTLS");
        sql.append(", E_TEIIJ_TIME_LINE TTL");
        sql.append(" WHERE");
        sql.append(" XF.A_CENTER_DIV_ID = ?");
        sql.append(" AND XF.A_GENYOU_FLG = ?");
        sql.append(" AND SO.A_XFER_ID = XF.A_XFER_ID");
        sql.append(" AND SO.A_GENYOU_FLG = ?");
        sql.append(" AND TTLS.A_SOTI_ID = SO.A_SOTI_ID");
        sql.append(" AND TTLS.A_YOKYU_POS_FLG = ?");
        sql.append(" AND TTL.A_TEIJI_SCHE_ID = TTLS.A_TEIJI_SCHE_ID");
        sql.append(" AND TTL.A_SCHE_END_MDT <= SYSDATE");
        sql.append(" AND TTL.A_STATUS = ?");
        sql.append(")");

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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        FixtimeMeasScdulRecovMureUpdBO paramBO = (FixtimeMeasScdulRecovMureUpdBO) bo;

        int index = 0;
        ps.setInt(++index, paramBO.getStatus()); // 状態フラグ
        ps.setString(++index, paramBO.getRecUpdateId()); // レコード更新者

        ps.setString(++index, paramBO.getCenterDivId()); // センタ接続装置ID
        ps.setInt(++index, paramBO.getGenyouFlg()); // 現用フラグ
        ps.setInt(++index, paramBO.getGenyouFlg()); // 現用フラグ
        ps.setInt(++index, paramBO.getYokyuPosFlg()); //要求状態フラグ
        ps.setInt(++index, StatusFlgConstants.MID); // 状態フラグ

        return ps;
    }

}

/*
 * $Log: FixtimeMeasScdulRecovMureUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
