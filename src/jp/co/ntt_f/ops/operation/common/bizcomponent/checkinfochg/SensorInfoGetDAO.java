package jp.co.ntt_f.ops.operation.common.bizcomponent.checkinfochg;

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
 * <p>[概 要] センサー情報取得永続化クラスです。</p>
 * <p>[詳 細] センサー情報を取得するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/31 CWK2-0063 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/3/31 藤本 薫 CWK2-0063 SI4 バグ修正
 */
final class SensorInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SensorInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    // CWK2-0063 SI4 修正行
    // private static final String FUNCTION_NAME = "センサー情報・監視装置情報取得";
    private static final String FUNCTION_NAME = "センサー情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SensorInfoGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SensorInfoGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL =
                    // CWK2-0063 SI4 修正開始
                    // "SELECT "
                    // + HINT
                    // +   " SE.A_POINT_NM"       // 計測ポイント名称
                    // +   ", SO.A_SOT_NM1"       // 監視装置名称(共有）
                    // +   ", SO.A_SOT_NM2"       // 監視装置名称(個別）
                    // +   ", SO.A_GOKI"          // 号器
                    // + " FROM"
                    // +   " E_SENSOR SE"         // センサー情報
                    // +   ", E_SOTI SO"          // 監視装置
                    // + " WHERE"
                    // +   " SE.A_SOTI_ID = ?"
                    // +   " AND"
                    // +   " SE.A_SENSOR_CH_NO = ?"
                    // +   " AND"
                    // +   " SE.A_SOTI_ID = SO.A_SOTI_ID";
                    "SELECT "
                    + HINT
                    +   " A_POINT_NM"       // 計測ポイント名称
                    + " FROM"
                    +   " E_SENSOR"         // センサー情報
                    + " WHERE"
                    +   " A_SOTI_ID = ?"
                    +   " AND"
                    +   " A_SENSOR_CH_NO = ?";
                    // CWK2-0063 SI4 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public SensorInfoGetDAO(String userId) {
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

        // センサー情報・監視装置情報取得格納オブジェクトを取得
        SensorInfoGetBO sensorInfoBO = (SensorInfoGetBO)bo;

        int i = 1;
        ps.setString(i++, sensorInfoBO.getSotiId());
        ps.setInt(i++, sensorInfoBO.getSensorChNo());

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

        while (rs.next()) {
            SensorInfoGetBO record = new SensorInfoGetBO();
            record.setPointNm(rs.getString("A_POINT_NM"));
            // CWK2-0063 SI4 削除開始
            // record.setSotNm1(rs.getString("A_SOT_NM1"));
            // record.setSotNm2(rs.getString("A_SOT_NM2"));
            // record.setGoki(rs.getInt("A_GOKI"));
            // CWK2-0063 SI4 削除終了
            list.add(record);
        }

        return list;
    }

}

/*
 * $Log: SensorInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
