package jp.co.ntt_f.ops.operation.bizcomponent.test.test.remotetestcollect;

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
 * <p>[概 要] センタ接続装置情報取得永続化クラスです。</p>
 * <p>[詳 細] センタ接続装置情報取を取得するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 井澤 基紹
 */
final class CenterConnectEquipInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CenterConnectEquipInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CenterConnectEquipInfoGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "CenterConnectEquipInfoGetDAO");

    /**
     * SQLです。
     */
    private static final String SQL =
                    "SELECT "
                    + HINT
                    +   " SO.A_SERIAL_CH_NO"   // シリアルチャネル番号
                    +   ", XF.A_XFER_ID"       // 情報転送装置ID
                    +   ", XF.A_XFERUA_NO"     // 情報転送装置UA
                    +   ", CE.A_CENTER_DIV_ID" // センタ接続装置ID
                    + " FROM"
                    +   "  E_SOTI SO"          // 監視装置
                    +   ", E_XFER XF"          // 情報転送装置
                    +   ", E_CENTER_DIV CE"    // センタ接続情報
                    + " WHERE"
                    +   " SO.A_SOTI_ID = ?"
                    +   " AND"
                    +   " SO.A_GENYOU_FLG = ?"
                    +   " AND"
                    +   " XF.A_XFER_ID = SO.A_XFER_ID"
                    +   " AND"
                    +   " XF.A_GENYOU_FLG = ?"
                    +   " AND"
                    +   " CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID"
                    +   " AND"
                    +   " CE.A_GENYOU_FLG = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CenterConnectEquipInfoGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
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

        // 格納オブジェクトを取得
        RemoteTestMonitorEquipInfoGetBO remoteTestMonitorEquGetBO
                                        = (RemoteTestMonitorEquipInfoGetBO)bo;

        int i = 1;
        ps.setString(i++, remoteTestMonitorEquGetBO.getSotiId()); // 監視装置ID
        ps.setInt(i++, remoteTestMonitorEquGetBO.getGenyouFlg()); // 現用フラグ(監視装置)
        ps.setInt(i++, remoteTestMonitorEquGetBO.getGenyouFlg()); // 現用フラグ(情報転送装置）
        ps.setInt(i++, remoteTestMonitorEquGetBO.getGenyouFlg()); // 現用フラグ(センタ接続装置）

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();
        ResultSetWrap wrap = new ResultSetWrap(rs);

        while (rs.next()) {
            RemoteTestMonitorEquipInfoGetBO row = new RemoteTestMonitorEquipInfoGetBO();
            row.setSerialChNo(wrap.getIntNull("A_SERIAL_CH_NO"));  // シリアルチャネル番号
            row.setXferId(rs.getString("A_XFER_ID"));              // 情報転送装置ID
            row.setXferuaNo(rs.getInt("A_XFERUA_NO"));             // 情報転送装置UA
            row.setCenterDivId(rs.getString("A_CENTER_DIV_ID"));   // センタ接続装置ID
            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: CenterConnectEquipInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
