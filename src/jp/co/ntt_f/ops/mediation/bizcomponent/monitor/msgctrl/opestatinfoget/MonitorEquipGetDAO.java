package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.opestatinfoget;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 監視装置取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
final class MonitorEquipGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorEquipGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "監視装置取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "MonitorEquipGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MonitorEquipGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " DISTINCT XFER.A_XFERUA_NO,"
                    + " UNTN.A_SHORI_NO, UNTN.A_SOTI_ID, UNTN.A_UNTNG_ID,"
                    + " SOTI.A_SERIAL_CH_NO";

    /**
     * センタ接続装置IDに設定がある場合のWHERE句です。
     */
    private static final String SQL_CENTER =
        " FROM E_XFER XFER, E_SOTI SOTI, E_UNTENGROUP UNTN "
        + "WHERE"
        + " XFER.A_CENTER_DIV_ID = ?"
        + " AND XFER.A_GENYOU_FLG = ?"
        + " AND SOTI.A_XFER_ID = XFER.A_XFER_ID"
        + " AND SOTI.A_GENYOU_FLG = ?"
        + " AND UNTN.A_SOTI_ID = SOTI.A_SOTI_ID"
        + " AND UNTN.A_SAISYU_MDT ="
        + " (SELECT MIN(UNTN.A_SAISYU_MDT)"
        + " FROM E_XFER XFER, E_SOTI SOTI, E_UNTENGROUP UNTN"
        + " WHERE XFER.A_CENTER_DIV_ID = ?"
        + " AND XFER.A_GENYOU_FLG = ?"
        + " AND SOTI.A_XFER_ID = XFER.A_XFER_ID"
        + " AND SOTI.A_GENYOU_FLG = ?"
        + " AND UNTN.A_SOTI_ID = SOTI.A_SOTI_ID)";

    /**
     * 情報転送装置IDに設定がある場合のWHERE句です。
     */
    private static final String SQL_XFER =
        " FROM E_XFER XFER, E_SOTI SOTI, E_UNTENGROUP UNTN "
        + "WHERE"
        + " XFER.A_XFER_ID = ?"
        + " AND XFER.A_GENYOU_FLG = ?"
        + " AND SOTI.A_XFER_ID = XFER.A_XFER_ID"
        + " AND SOTI.A_GENYOU_FLG = ?"
        + " AND UNTN.A_SOTI_ID = SOTI.A_SOTI_ID"
        + " AND UNTN.A_SAISYU_MDT ="
        + " (SELECT MIN(UNTN.A_SAISYU_MDT)"
        + " FROM E_XFER XFER, E_SOTI SOTI, E_UNTENGROUP UNTN"
        + " WHERE XFER.A_XFER_ID = ?"
        + " AND XFER.A_GENYOU_FLG = ?"
        + " AND SOTI.A_XFER_ID = XFER.A_XFER_ID"
        + " AND SOTI.A_GENYOU_FLG = ?"
        + " AND UNTN.A_SOTI_ID = SOTI.A_SOTI_ID)";

    /**
     * 情報転送装置ユニットIDに設定がある場合のWHERE句です。
     */
    private static final String SQL_UNIT =
        " FROM E_XFER XFER, E_SOTI SOTI, E_UNTENGROUP UNTN "
        + "WHERE"
        + " SOTI.A_XFERUNIT_ID = ?"
        + " AND SOTI.A_GENYOU_FLG = ?"
        + " AND UNTN.A_SOTI_ID = SOTI.A_SOTI_ID"
        + " AND UNTN.A_SAISYU_MDT ="
        + " (SELECT MIN(UNTN.A_SAISYU_MDT)"
        + " FROM E_XFER XFER, E_SOTI SOTI, E_UNTENGROUP UNTN"
        + " WHERE SOTI.A_XFERUNIT_ID = ?"
        + " AND SOTI.A_GENYOU_FLG = ?"
        + " AND UNTN.A_SOTI_ID = SOTI.A_SOTI_ID)";

    /**
     * 監視装置IDに設定がある場合のWHERE句です。
     */
    private static final String SQL_SOTI =
        " FROM E_XFER XFER, E_SOTI SOTI, E_UNTENGROUP UNTN "
        + "WHERE"
        + " SOTI.A_SOTI_ID = ?"
        + " AND SOTI.A_GENYOU_FLG = ?"
        + " AND UNTN.A_SOTI_ID = SOTI.A_SOTI_ID"
        + " AND UNTN.A_SAISYU_MDT ="
        + " (SELECT MIN(UNTN.A_SAISYU_MDT)"
        + " FROM E_XFER XFER, E_SOTI SOTI, E_UNTENGROUP UNTN"
        + " WHERE SOTI.A_SOTI_ID = ?"
        + " AND SOTI.A_GENYOU_FLG = ?"
        + " AND UNTN.A_SOTI_ID = SOTI.A_SOTI_ID)";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public MonitorEquipGetDAO(String userId) {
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
        MonitorEquipGetBO paramBo = (MonitorEquipGetBO) bo;
        String sql = null;

        // センタ接続装置IDが設定されている場合
        if (paramBo.getCenterDivId() != null) {
            sql = SQL + SQL_CENTER;

        // 情報転送装置IDが設定されている場合
        } else if (paramBo.getXferId() != null) {
            sql = SQL + SQL_XFER;

        // 情報転送装置ユニットIDが設定されている場合
        } else if (paramBo.getXferunitId() != null) {
            sql = SQL + SQL_UNIT;

        // 監視装置IDが設定されている場合
        } else if (paramBo.getSotiId() != null) {
            sql = SQL + SQL_SOTI;
        }

        return sql;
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
        MonitorEquipGetBO paramBo = (MonitorEquipGetBO) bo;
        int index = 0;

        // センタ接続装置IDが設定されている場合
        if (paramBo.getCenterDivId() != null) {

            ps.setString(++index, paramBo.getCenterDivId()); // センタ接続装置ID
            ps.setInt(++index, paramBo.getGenyouFlg()); // 現用フラグ
            ps.setInt(++index, paramBo.getGenyouFlg()); // 現用フラグ
            ps.setString(++index, paramBo.getCenterDivId()); // センタ接続装置ID
            ps.setInt(++index, paramBo.getGenyouFlg()); // 現用フラグ
            ps.setInt(++index, paramBo.getGenyouFlg()); // 現用フラグ

        // 情報転送装置IDが設定されている場合
        } else if (paramBo.getXferId() != null) {
            ps.setString(++index, paramBo.getXferId()); // 情報転送装置ID
            ps.setInt(++index, paramBo.getGenyouFlg()); // 現用フラグ
            ps.setInt(++index, paramBo.getGenyouFlg()); // 現用フラグ
            ps.setString(++index, paramBo.getXferId()); // 情報転送装置ID
            ps.setInt(++index, paramBo.getGenyouFlg()); // 現用フラグ
            ps.setInt(++index, paramBo.getGenyouFlg()); // 現用フラグ

        // 情報転送装置ユニットIDが設定されている場合
        } else if (paramBo.getXferunitId() != null) {
            ps.setString(++index, paramBo.getXferunitId()); // 情報転送装置ユニットID
            ps.setInt(++index, paramBo.getGenyouFlg()); // 現用フラグ
            ps.setString(++index, paramBo.getXferunitId()); // 情報転送装置ユニットID
            ps.setInt(++index, paramBo.getGenyouFlg()); // 現用フラグ

        // 監視装置IDが設定されている場合
        } else if (paramBo.getSotiId() != null) {
            ps.setString(++index, paramBo.getSotiId()); // 監視装置ID
            ps.setInt(++index, paramBo.getGenyouFlg()); // 現用フラグ
            ps.setString(++index, paramBo.getSotiId()); // 監視装置ID
            ps.setInt(++index, paramBo.getGenyouFlg()); // 現用フラグ
        }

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
                MonitorEquipGetBO row = new MonitorEquipGetBO();
                ResultSetWrap wrap = new ResultSetWrap(rs);
                row.setShoriNo(rs.getString("A_SHORI_NO"));
                row.setSotiId(rs.getString("A_SOTI_ID"));
                row.setUntngId(rs.getLong("A_UNTNG_ID"));
                row.setXferuaNo(rs.getInt("A_XFERUA_NO"));
                row.setSerialChNo(wrap.getIntNull("A_SERIAL_CH_NO"));
                list.add(row);
            }
        }
        return list;
    }
}
/*
 * $Log: MonitorEquipGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */