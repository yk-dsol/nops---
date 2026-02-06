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
 * <p>[概 要] 電力積算ユニット情報取得永続化クラスです。</p>
 * <p>[詳 細] 電力積算ユニット情報から検索するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/26 CWK2-0395PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西野 淳子
 */
public class AdtionUnitInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AdtionUnitInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 電力積算ユニット情報取得処理の実行処理名です。
     */
    private static final String FUNCTION_NAME = "電力積算ユニット情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint
        ("INDEX(A E_SOTI_N13) INDEX(B E_SITEN_N1) INDEX(C E_KIKIBILL_N8) INDEX(D E_EIGYO_N1) INDEX(E E_SC_N1)"
        + " INDEX(F E_SISNKAI_N1) INDEX(G E_SISNJGSH_N1) INDEX(H E_XFER_N7) INDEX(I E_STFOOR_P) INDEX(J E_SENSOR_N1)",
        "AdtionUnitInfoGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT " + HINT
                    + " A.A_SOTI_ID"        // 監視装置ID
                    + " ,A.A_KSOUCHI_RID"   // 監視装置履歴ID
                    + " ,A.A_SC_CD"         // サービスセンタCD
                    + " ,A.A_EIGYO_CD"      // 県域支店CD
                    + " ,A.A_SITEN_CD"      // ブロック支店CD
                    + " ,A.A_BILL_ID"       // ビルID
                    + " ,A.A_FLOOR_CD"      // 設置フロアCDD
                    + " ,A.A_SISNKAI_CD"    // 資産管理会社CD
                    + " ,A.A_SISNJGSH_CD"   // 資産管理事業所CD
                    + " ,A.A_SERIAL_CH_NO"  // シリアルチャネル番号
                    + " ,B.A_SITEN_RID"     // ブロック支店履歴ID
                    + " ,C.A_BILL_RID"      // ビル履歴ID
                    + " ,D.A_EIGYO_RID"     // 県域支店履歴ID
                    + " ,E.A_SC_RID"        // サービスセンタ履歴ID
                    + " ,F.A_SISNKAI_RID"   // 資産管理会社履歴ID
                    + " ,G.A_SISNJGSH_RID"  // 資産管理事業所履歴ID
                    + " ,H.A_XFER_ID"       // 情報転送装置ID
                    + " ,H.A_XFERUA_NO"     // 情報転送装置UA
                    + " ,H.A_CENTER_DIV_ID" // センタ接続ID
                    + " ,I.A_FLOOR_NM"      // 設置フロア名称

                    + " ,J.A_SENSOR_CH_NO"  // センサーチャネル番号
                    + " ,J.A_POINT_NM"      // 計測ポイント名称
                    + " ,J.A_KEISOKU_BUNRUI" // 計測分類
                    + " ,J.A_BAIRITU"       // 倍率
                    + " ,J.A_KEISOKUTANI_CD" // 計測単位CD

                    + " FROM E_SOTI A"
                    + " ,E_SITEN B"
                    + " ,E_KIKIBILL C"
                    + " ,E_EIGYO D"
                    + " ,E_SC E "
                    + " ,E_SISNKAI F"
                    + " ,E_SISNJGSH G"
                    + " ,E_XFER H"
                    + " ,E_STFOOR I"
                    + " ,E_SENSOR J"

                    + " WHERE A.A_SOTIKBN_CD = ?"
                    + " AND A.A_GENYOU_FLG = ?"
                    + " AND H.A_XFER_ID = A.A_XFER_ID"
                    + " AND J.A_SOTI_ID = A.A_SOTI_ID"
                    + " AND H.A_GENYOU_FLG = ?"
                    + " AND B.A_SITEN_CD (+) = A.A_SITEN_CD"
                    + " AND B.A_GENYOU_FLG (+) = ?"
                    + " AND C.A_BILL_ID (+) = A.A_BILL_ID "
                    + " AND C.A_GENYOU_FLG (+) = ?"
                    + " AND D.A_EIGYO_CD (+) = A.A_EIGYO_CD"
                    + " AND D.A_GENYOU_FLG (+) = ?"
                    + " AND E.A_SC_CD (+) = A.A_SC_CD"
                    + " AND E.A_GENYOU_FLG (+) = ?"
                    + " AND F.A_SISNKAI_CD (+) = A.A_SISNKAI_CD"
                    + " AND F.A_GENYOU_FLG (+) = ?"
                    + " AND G.A_SISNJGSH_CD (+) = A.A_SISNJGSH_CD"
                    + " AND G.A_GENYOU_FLG (+) = ?"
                    + " AND I.A_FLOOR_CD (+) = A.A_FLOOR_CD"
                    + " ORDER BY H.A_XFER_ID, A.A_SOTI_ID";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public AdtionUnitInfoGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);
    }


    /**
     * <p>[概 要] 電力積算ユニット情報を取得します。</p>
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

        AdtionUnitInfoGetBO adBo = (AdtionUnitInfoGetBO) bo;
        int index = 0;
        ps.setInt(++index, adBo.getSotikbnCd());
        ps.setInt(++index, adBo.getGenyoFlg());
        ps.setInt(++index, adBo.getGenyoFlg());
        ps.setInt(++index, adBo.getGenyoFlg());
        ps.setInt(++index, adBo.getGenyoFlg());
        ps.setInt(++index, adBo.getGenyoFlg());
        ps.setInt(++index, adBo.getGenyoFlg());
        ps.setInt(++index, adBo.getGenyoFlg());
        ps.setInt(++index, adBo.getGenyoFlg());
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
        if (rs != null) {
            while (rs.next()) {
                int columnIndex = 0;
                AdtionUnitInfoGetBO row = new AdtionUnitInfoGetBO();
                row.setSotiId(rs.getString(++columnIndex));
                row.setKsouchiRid(SimpleSQLExecuterUtil.getLongNull(rs.getObject(++columnIndex)));
                row.setScCd(SimpleSQLExecuterUtil.getIntNull(rs.getObject(++columnIndex)));
                row.setEigyoCd(SimpleSQLExecuterUtil.getIntNull(rs.getObject(++columnIndex)));
                row.setSitenCd(SimpleSQLExecuterUtil.getIntNull(rs.getObject(++columnIndex)));
                row.setBillId(rs.getString(++columnIndex));
                row.setFloorCd(SimpleSQLExecuterUtil.getIntNull(rs.getObject(++columnIndex)));
                row.setSisnkaiCd(SimpleSQLExecuterUtil.getIntNull(rs.getObject(++columnIndex)));
                row.setSisnjgshCd(SimpleSQLExecuterUtil.getIntNull(rs.getObject(++columnIndex)));
                row.setSerialchNo(SimpleSQLExecuterUtil.getIntNull(rs.getObject(++columnIndex)));
                row.setSitenRid(SimpleSQLExecuterUtil.getLongNull(rs.getObject(++columnIndex)));
                row.setBillRid(SimpleSQLExecuterUtil.getLongNull(rs.getObject(++columnIndex)));
                row.setEigyoRid(SimpleSQLExecuterUtil.getLongNull(rs.getObject(++columnIndex)));
                row.setScRid(SimpleSQLExecuterUtil.getLongNull(rs.getObject(++columnIndex)));
                row.setSisnkaiRid(SimpleSQLExecuterUtil.getLongNull(rs.getObject(++columnIndex)));
                row.setSisnjgshRid(SimpleSQLExecuterUtil.getLongNull(rs.getObject(++columnIndex)));
                row.setXfeRid(rs.getString(++columnIndex));
                row.setXferuaNo(SimpleSQLExecuterUtil.getIntNull(rs.getObject(++columnIndex)));
                row.setCenterdivId(rs.getString(++columnIndex));
                row.setFloorNm(rs.getString(++columnIndex));
                row.setSensorChNo(rs.getInt(++columnIndex));
                row.setPointNm(rs.getString(++columnIndex));
                row.setKeisokuBunrui(rs.getString(++columnIndex));
                row.setBairitu(rs.getBigDecimal(++columnIndex));
                row.setKeisokutaniCd(SimpleSQLExecuterUtil.getIntNull(rs.getObject(++columnIndex)));

                list.add(row);
            }
        }
        return list;
    }
}
/*
 * $Log: AdtionUnitInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
