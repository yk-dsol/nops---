package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測スケジュールID取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/29 CWK2-0211PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
final class FixtimeMeasScdulIdGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasScdulIdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("USE_NL(SO) INDEX(XF E_XFER_N1)"
        + " INDEX(SO E_SOTI_N14) INDEX(TTLS E_TEIIJ_TIME_LINE_S_N2) INDEX(TTL E_TEIIJ_TIME_LINE_N3)",
        "FixtimeMeasScdulIdGetDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "定時計測スケジュールＩＤ取得";

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT
        + " DISTINCT"
        + " TTL.A_TEIJI_SCHE_ID"
        + ", TTL.A_SCHE_STRT_MDT"
        + ", TTL.A_SCHE_EXE"
        + " FROM E_TEIIJ_TIME_LINE_S TTLS"
        + ", E_XFER XF"
        + ", E_SOTI SO"
        + ", E_TEIIJ_TIME_LINE TTL"
        + " WHERE XF.A_CENTER_DIV_ID = ?"
        + " AND XF.A_GENYOU_FLG = ?"
        + " AND SO.A_XFER_ID = XF.A_XFER_ID"
        + " AND SO.A_GENYOU_FLG = ?"
        + " AND TTLS.A_SOTI_ID = SO.A_SOTI_ID"
        + " AND TTLS.A_YOKYU_POS_FLG = ?"
        + " AND TTL.A_TEIJI_SCHE_ID = TTLS.A_TEIJI_SCHE_ID"
        + " AND TTL.A_SCHE_END_MDT > SYSDATE"
        + " AND TTL.A_STATUS = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasScdulIdGetDAO(String userId) {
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

        FixtimeMeasScdulIdGetBO paramBO = (FixtimeMeasScdulIdGetBO) bo;

        int index = 0;
        ps.setString(++index, paramBO.getCenterDivId()); // センタ接続装置ID
        ps.setInt(++index, paramBO.getGenyouFlg()); // 現用フラグ
        ps.setInt(++index, paramBO.getGenyouFlg()); // 現用フラグ
        ps.setInt(++index, paramBO.getYokyuPosFlg()); // 要求状態フラグ
        ps.setInt(++index, StatusFlgConstants.MID); // 状態フラグ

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

        if (rs != null) {
            while (rs.next()) {

                FixtimeMeasScdulIdGetBO rec = new FixtimeMeasScdulIdGetBO();

                rec.setTeijiScheId(rs.getLong("A_TEIJI_SCHE_ID")); // 定時計測スケジュールID
                rec.setScheStrtMdt(rs.getTimestamp("A_SCHE_STRT_MDT")); // スケジュール開始日時
                rec.setScheExe(rs.getInt("A_SCHE_EXE")); // スケジュール実行間隔

                list.add(rec);
            }
        }
        return list;
    }
}

/*
 * $Log: FixtimeMeasScdulIdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */