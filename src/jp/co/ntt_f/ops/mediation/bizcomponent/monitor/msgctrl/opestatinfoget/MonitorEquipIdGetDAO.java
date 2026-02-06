package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.opestatinfoget;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 監視装置ID取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
final class MonitorEquipIdGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorEquipIdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "監視装置ID取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "MonitorEquipIdGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MonitorEquipIdGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " S.A_SOTI_ID"
                    + " FROM E_XFER X, E_SOTI S"
                    + " WHERE X.A_CENTER_DIV_ID = ?"
                    + " AND X.A_XFERUA_NO = ?"
                    + " AND X.A_GENYOU_FLG = ?"
                    + " AND S.A_XFER_ID = X.A_XFER_ID"
                    + " AND S.A_SERIAL_CH_NO = ?"
                    + " AND S.A_GENYOU_FLG = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public MonitorEquipIdGetDAO(String userId) {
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {
        MonitorEquipIdGetBO paramBo = (MonitorEquipIdGetBO) bo;
        int index = 0;
        ps.setString(++index, paramBo.getCenterDivId()); // センタ接続装置ID
        ps.setInt(++index, paramBo.getXferuaNo()); // 情報転送装置UA
        ps.setInt(++index, paramBo.getGenyouFlg()); // 現用フラグ
        ps.setInt(++index, paramBo.getSerialChNo()); // シリアルチャネル番号
        ps.setInt(++index, paramBo.getGenyouFlg()); // 現用フラグ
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
                MonitorEquipIdGetBO row = new MonitorEquipIdGetBO();
                row.setSotiId(rs.getString("A_SOTI_ID")); // 監視装置ID
                list.add(row);
            }
        }
        return list;
    }
}
/*
 * $Log: MonitorEquipIdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */