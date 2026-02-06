package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.wattmeterextr.wattmeterextr;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 電力量情報索引取得クラスです。</p>
 * <p>[詳 細] 電力量情報索引を取得するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2012/09/27 CWII-1629 SIバグ修正。</p>
 * <p>Copyright(c) 2005, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西野 淳子
 * @author 2012/09/27 林 範そく CWII-1629 SIバグ修正
 */
public class WattmeterInfoIndexGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: WattmeterInfoIndexGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     *  電力量情報索引取得処理の実行処理名です。
     */
    private static final String FUNCTION_NAME = " 電力量情報索引取得処理";


    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "WattmeterInfoIndexGetDAO");

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                + HINT
                + " A_SITEN_CD"             // ブロック支店CD
                + " ,A_SITEN_RID"           // ブロック支店履歴ID
                + " ,A_EIGYO_CD"            // 県域支店CD
                + " ,A_EIGYO_RID"           // 県域支店履歴ID
                + " ,A_SC_CD"               // サービスセンタCD
                + " ,A_SC_RID"              // サービスセンタ履歴ID
                + " ,A_BILL_ID"             // ビルID
                + " ,A_BILL_RID"            // ビル履歴ID
                + " ,A_FLOOR_CD"            // 設置フロアCD
                + " ,A_FLOOR_NM"            // 設置フロア名称
                + " ,A_SOTI_ID"             // 監視装置ID
                + " ,A_KSOUCHI_RID"         // 監視装置履歴ID
                + " ,A_SISNKAI_CD"          // 資産管理会社CD
                + " ,A_SISNKAI_RID"         // 資産管理会社履歴ID
                + " ,A_SISNJGSH_CD"         // 資産管理事業所CD
                + " ,A_SISNJGSH_RID"        // 資産管理事業所履歴ID
                + " ,A_DENRYOKU_SAKUIN_ID"  // 電力量情報索引ID
                + " ,A_SENSOR_CH_NO"        // センサーチャネル番号
                + " ,A_POINT_NM"            // 計測ポイント名称
                + " ,A_KEISOKU_BUNRUI"      // 計測分類
                + " ,A_KEISOKUTANI_CD"      // 計測単位CD
                + " ,A_BAIRITU"             // 倍率
                + " FROM E_DEN_IDX"
                + " WHERE "
                + " ( "
                +  " A_SOTI_ID"             // 監視装置ID
                +  " ,A_SENSOR_CH_NO"       // センサーチャネル番号
                +  " ,A_REC_TIMESTAMP"      // レコード更新日時
                + " ) = ( "
                +  " SELECT "
                +  " A_SOTI_ID"             // 監視装置ID
                +  " ,A_SENSOR_CH_NO"       // センサーチャネル番号
                +  " ,MAX(A_REC_TIMESTAMP)" // レコード更新日時
                +  " FROM E_DEN_IDX"
                +  " WHERE "
                +  " A_SOTI_ID = ?"          // 監視装置ID
                +  " AND A_SENSOR_CH_NO = ?" // センサーチャネル番号
                +  " GROUP BY A_SOTI_ID ,A_SENSOR_CH_NO"
                + " ) ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public WattmeterInfoIndexGetDAO(String newUserId) {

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

        WattmeterInfoIndexGetBO wattinfoBo = (WattmeterInfoIndexGetBO) bo;
        int index = 0;
        ps.setString(++index, wattinfoBo.getSotiId());
        ps.setInt(++index, wattinfoBo.getSensorChNo());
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

        ArrayList list = new ArrayList();
        if (rs != null) {
            int columnIndex;
            WattmeterInfoIndexGetBO rec;
            if (rs.next()) {
                columnIndex = 0;
                rec = new WattmeterInfoIndexGetBO();

                // （電力量情報索引）ブロック支店CDを設定
                rec.setSitenCd(rs.getInt(++columnIndex));
                // （電力量情報索引）ブロック履歴IDを設定
                rec.setSitenRid(rs.getLong(++columnIndex));
                // （電力量情報索引）県域支店CDを設定
                rec.setEigyoCd(rs.getInt(++columnIndex));
                // （電力量情報索引）県域支店履歴IDを設定
                rec.setEigyoRid(rs.getLong(++columnIndex));
                // （電力量情報索引）サービスセンタCDを設定
                rec.setScCd(rs.getInt(++columnIndex));
                // （電力量情報索引）サービスセンタ履歴IDを設定
                rec.setScRid(rs.getLong(++columnIndex));
                // （電力量情報索引）ビルIDを設定
                rec.setBillId(rs.getString(++columnIndex));
                // （電力量情報索引）ビル履歴IDを設定
                rec.setBillRid(rs.getLong(++columnIndex));
                // （電力量情報索引）設置フロアCDを設定
                rec.setFloorCd(rs.getInt(++columnIndex));
                // （電力量情報索引）設置フロア名称を設定
                rec.setFloorNm(rs.getString(++columnIndex));
                // （電力量情報索引）監視装置IDを設定
                rec.setSotiId(rs.getString(++columnIndex));
                // （電力量情報索引）監視装置履歴IDを設定
                rec.setKsouchiRid(rs.getLong(++columnIndex));
                // （電力量情報索引）資産管理会社CDを設定
                rec.setSisnkaiCd(rs.getInt(++columnIndex));
                // （電力量情報索引）資産管理会社履歴IDを設定
                rec.setSisnkaiRid(rs.getLong(++columnIndex));
                // （電力量情報索引）資産管理事務所CDを設定
                rec.setSisnjgshCd(rs.getInt(++columnIndex));
                // （電力量情報索引）資産管理事務所履歴IDを設定
                rec.setSisnjgshRid(rs.getLong(++columnIndex));
                // （電力量情報索引）電力量情報索引IDを設定
                // CWII-1629 SI 修正行
                //rec.setDenryokuSakuinId(rs.getInt(++columnIndex));
                rec.setDenryokuSakuinId(rs.getLong(++columnIndex));
                // （電力量情報索引）センサーチャネル番号を設定
                rec.setSensorChNo(rs.getInt(++columnIndex));
                // （電力量情報索引）計測ポイント名称を設定
                rec.setPointNm(rs.getString(++columnIndex));
                // （電力量情報索引）計測分類を設定
                rec.setKeisokuBunrui(rs.getString(++columnIndex));
                // （電力量情報索引）計測単位CDを設定
                rec.setKeisokutaniCd(SimpleSQLExecuterUtil.getIntNull(rs.getObject(++columnIndex)));
                // （電力量情報索引）倍率を設定
                rec.setBairitu(rs.getBigDecimal(++columnIndex));

                list.add(rec);
            }
        }
        return list;
    }

}
/*
 * $Log: WattmeterInfoIndexGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */