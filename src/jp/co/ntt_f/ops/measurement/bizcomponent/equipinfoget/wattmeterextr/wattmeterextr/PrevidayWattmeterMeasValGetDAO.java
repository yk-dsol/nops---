package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.wattmeterextr.wattmeterextr;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 前日電力計測値取得永続化です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西野 淳子
 */
public class PrevidayWattmeterMeasValGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: PrevidayWattmeterMeasValGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 前日電力計測値取得処理の実行処理名です。
     */
    private static final String FUNCTION_NAME = "前日電力計測値取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "PrevidayWattmeterMeasValGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT " + HINT
                    + " A_DENRYKU"

                    + " FROM E_DERYOKU DER "

                    + " WHERE "
                    + " A_DENRYOKU_SAKUIN_ID = "        // 電力量情報索引ID
                    + " ( "
                    + "SELECT "
                    + " A_DENRYOKU_SAKUIN_ID"           // 電力量情報索引ID
                    + " FROM E_DEN_IDX"
                    + " WHERE "
                    + " ( "
                    + " A_SOTI_ID"                      // 監視装置ID
                    + " ,A_SENSOR_CH_NO"                // センサーチャネル番号
                    + " ,A_REC_TIMESTAMP"               // レコード更新日時
                    + " ) = ("
                    +   "SELECT "
                    +   " A_SOTI_ID"                    // 監視装置ID
                    +   " ,A_SENSOR_CH_NO"              // センサーチャネル番号
                    +   " ,MAX(A_REC_TIMESTAMP)"        // レコード更新日時
                    +   " FROM E_DEN_IDX "
                    +   " WHERE A_SOTI_ID = ?"          // 監視装置ID
                    +   " AND A_SENSOR_CH_NO = ?"       // センサーチャネル番号
                    +   " AND TO_CHAR(A_REC_TIMESTAMP,'YYYYMMDDHH24MISS')"
                    +   " <= CONCAT(TO_CHAR(SYSDATE - 1, 'YYYYMMDD'), ?) "
                    +   " GROUP BY A_SOTI_ID, A_SENSOR_CH_NO"
                    + " ) )"
                    + " AND A_KEISOKU_ERR_CD = ?"       // 計測値エラーコード
                    + " AND TO_CHAR(A_DEN_KEI_MDT,'YYYYMMDDHH24MISS')"
                    + " <= CONCAT(TO_CHAR(SYSDATE - 1, 'YYYYMMDD'), ?) "
                                                        // 計測日時
                    + " ORDER BY A_DEN_KEI_MDT DESC";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public PrevidayWattmeterMeasValGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);

    }


    /**
     * <p>[概 要] 電力量情報索引情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索条件オブジェクト
     * @return 検索結果
     */
    public String createSql(IBusinessObject bo) {

        return SELECT_SQL;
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

        PrevidayWattmeterMeasValGetBO wattinfoBo
                                      = (PrevidayWattmeterMeasValGetBO) bo;
        int index = 0;
        ps.setString(++index, wattinfoBo.getSotiId());      // 監視装置IDを設定
        ps.setInt(++index, wattinfoBo.getSensorChNo());     // センサーチャネル番号を設定
        ps.setString(++index, wattinfoBo.getDenKeiMdt());   // 計測日時（前日）を設定
        ps.setInt(++index, KeisokuErrCdConstants.NORMAL);   // 計測値エラーコード（正常）を設定
        ps.setString(++index, wattinfoBo.getDenKeiMdt());   // 計測日時（前日）を設定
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

        List list = new ArrayList();
        // 1件目のみ取得
        if (rs.next()) {
            int columnIndex;
            PrevidayWattmeterMeasValGetBO rec;
            columnIndex = 0;
            rec = new PrevidayWattmeterMeasValGetBO();
            rec.setDenryku(rs.getLong(++columnIndex));
            list.add(rec);  // リスト追加
        }

        return list;
    }

}
/*
 * $Log: PrevidayWattmeterMeasValGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */