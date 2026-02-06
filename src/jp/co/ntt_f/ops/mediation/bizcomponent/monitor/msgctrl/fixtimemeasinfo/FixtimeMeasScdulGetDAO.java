package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測スケジュール取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/22 CWK2-0394PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
final class FixtimeMeasScdulGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasScdulGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint
        ("INDEX(XF E_XFER_N1) INDEX(TT E_TEIIJ_TIME_LINE_P) INDEX(ST E_SOTI_N14)"
        + " INDEX(TTS E_TEIIJ_TIME_LINE_S_N2) INDEX(TR E_TEIIJ_REQ_N1)", "FixtimeMeasScdulGetDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "定時計測スケジュール取得";

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " COUNT(XF.A_XFER_RID) AS COUNT"
                    + " FROM E_XFER XF"
                    + ", E_SOTI ST"
                    + ", E_TEIIJ_TIME_LINE_S TTS"
                    + ", E_TEIIJ_TIME_LINE TT"
                    + ", E_TEIIJ_REQ TR"
                    + " WHERE XF.A_CENTER_DIV_ID = ?"
                    + " AND XF.A_XFERUA_NO = ?"
                    + " AND XF.A_GENYOU_FLG = ?"
                    + " AND ST.A_XFER_ID = XF.A_XFER_ID"
                    + " AND ST.A_GENYOU_FLG = ?"
                    + " AND TTS.A_SOTI_ID = ST.A_SOTI_ID"
                    + " AND TT.A_TEIJI_SCHE_ID = TTS.A_TEIJI_SCHE_ID"
                    + " AND TT.A_STATUS = ?"
                    + " AND TR.A_TEIJI_SCHE_ID = TT.A_TEIJI_SCHE_ID"
                    + " AND TR.A_JYOTAISBT_FLG = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasScdulGetDAO(String userId) {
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

        FixtimeMeasScdulGetBO paramBO = (FixtimeMeasScdulGetBO) bo;

        int index = 0;
        ps.setString(++index, paramBO.getCenterDivId()); // センタ接続装置ID
        ps.setInt(++index, paramBO.getXferuaNo()); // 情報転送装置UA
        ps.setInt(++index, paramBO.getGenyouFlg()); // 現用フラグ
        ps.setInt(++index, paramBO.getGenyouFlg()); // 現用フラグ
        ps.setInt(++index, paramBO.getStatus()); // 状態フラグ
        ps.setInt(++index, paramBO.getJyotaisbtFlg()); // 状態種別フラグ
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

                FixtimeMeasScdulGetBO rec = new FixtimeMeasScdulGetBO();

                rec.setCount(rs.getInt("COUNT")); // 件数

                list.add(rec);
            }
        }
        return list;
    }
}

/*
 * $Log: FixtimeMeasScdulGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */