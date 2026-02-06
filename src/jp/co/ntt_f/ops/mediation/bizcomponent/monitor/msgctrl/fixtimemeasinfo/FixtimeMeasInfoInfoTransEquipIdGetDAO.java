package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測情報情報転送装置ＩＤ取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
final class FixtimeMeasInfoInfoTransEquipIdGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasInfoInfoTransEquipIdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "FixtimeMeasInfoInfoTransEquipIdGetDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "定時計測情報情報転送装置ＩＤ取得";

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT
        + " A_XFER_ID"
        + ", A_BILL_ID"
        + " FROM E_XFER"
        + " WHERE A_CENTER_DIV_ID = ?"
        + " AND A_XFERUA_NO = ?"
        + " AND A_GENYOU_FLG = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasInfoInfoTransEquipIdGetDAO(String userId) {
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

        FixtimeMeasInfoInfoTransEquipIdGetBO paramBO = (FixtimeMeasInfoInfoTransEquipIdGetBO) bo;

        int index = 0;
        ps.setString(++index, paramBO.getCenterDivId()); // センタ接続装置ID
        ps.setInt(++index, paramBO.getXferuaNo()); // 情報転送装置UA
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON); // 現用フラグ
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

                FixtimeMeasInfoInfoTransEquipIdGetBO rec = new FixtimeMeasInfoInfoTransEquipIdGetBO();

                rec.setXferId(rs.getString("A_XFER_ID")); // 情報転送装置ID
                rec.setBillId(rs.getString("A_BILL_ID")); // ビルID

                list.add(rec);
            }
        }
        return list;
    }
}

/*
 * $Log: FixtimeMeasInfoInfoTransEquipIdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */