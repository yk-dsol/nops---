package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.wattmeterextr.wattmeterextr;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 電力量情報記録更新クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西野 淳子
 */
public class WattmeterInfoRecUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WattmeterInfoRecUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 電力量情報記録更新処理の実行処理名です。
     */
    private static final String FUNCTION_NAME = "電力量情報記録更新処理";

    /**
     * ヒント句（検索）です。
     */
    private static final String SEL_HINT = DBUtil.createSelHint("", "WattmeterInfoRecUpdDAO");

    /**
     * ヒント句（更新）です。
     */
    private static final String UPD_HINT = DBUtil.createUpdHint("", "WattmeterInfoRecUpdDAO");

    /**
     * WHERE句です。
     */
    private static final String WHERE = " WHERE"
                    + " A_DENRYOKUKI_ID ="
                    + " ("
                    + "  SELECT"
                    + "   A_DENRYOKUKI_ID"
                    + "  FROM E_DERYOKU"
                    + "  WHERE"
                    + "   A_DENRYOKU_SAKUIN_ID ="
                    + "   ("
                    + "    SELECT"
                    + "     A_DENRYOKU_SAKUIN_ID"
                    + "    FROM E_DEN_IDX"
                    + "    WHERE"
                    + "    ("
                    + "     A_SOTI_ID"
                    + "     ,A_SENSOR_CH_NO"
                    + "     ,A_REC_TIMESTAMP"
                    + "    ) = ("
                    + "     SELECT"
                    + "      A_SOTI_ID"
                    + "      ,A_SENSOR_CH_NO"
                    + "      ,MAX(A_REC_TIMESTAMP)"
                    + "     FROM E_DEN_IDX"
                    + "     WHERE A_SOTI_ID = ?"
                    + "     AND A_SENSOR_CH_NO = ?"
                    + "     GROUP BY A_SOTI_ID"
                    + "      ,A_SENSOR_CH_NO"
                    + "     ) )"
                    + "    AND TO_CHAR(A_DEN_KEI_MDT,'YYYYMMDDHH24MISS')"
                    + "    = CONCAT(TO_CHAR(SYSDATE,'YYYYMMDD'), ?)"
                    + " )";

    /**
     * LOCK用の SQL 文です。
     */
    private static final String LOCK_SQL = "SELECT "
                    + SEL_HINT
                    + " A_DENRYOKUKI_ID"        // 電力量情報記録ID
                    + " FROM"
                    + " E_DERYOKU"
                    + WHERE
                    + " FOR UPDATE NOWAIT";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public WattmeterInfoRecUpdDAO(String newUserId) {
        super(WattmeterExtrConstants.FUNCTION_NAME_REPLY, newUserId);
    }

    /**
     * <p>[概 要] 電力量情報記録情報テーブルロック用のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createLockSql(IBusinessObject bo) {

        return LOCK_SQL;
    }

    /**
     * <p>[概 要] 電力量情報記録情報を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索条件オブジェクト
     * @return 検索結果
     */
    public String createSql(IBusinessObject bo) {

        WattmeterInfoRecUpdBO wattmeterInfoBo = (WattmeterInfoRecUpdBO) bo;
        StringBuffer sql = new StringBuffer();

        sql.append("UPDATE ");
        sql.append(UPD_HINT);
        sql.append(" E_DERYOKU");
        sql.append(" SET");
        sql.append(" A_KEISOKU_ERR_CD = ?");
        sql.append(" ,A_REC_TIMESTAMP = SYSDATE");
        sql.append(" ,A_REC_UPDATE_ID = ?");

        if (wattmeterInfoBo.getKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
            // 計測値エラーコードが「正常」の場合
            sql.append(" ,A_DENRYKU = ?");
            sql.append(" ,A_SEKISAN = ? ");
            sql.append(" * ( SELECT ");
            sql.append(" A_BAIRITU ");
            sql.append(" FROM E_DEN_IDX  ");
            sql.append(" WHERE");
            sql.append(" (A_SOTI_ID");
            sql.append(" ,A_SENSOR_CH_NO");
            sql.append(" ,A_REC_TIMESTAMP");
            sql.append(" ) = (");
            sql.append(" SELECT");
            sql.append(" A_SOTI_ID");
            sql.append(" ,A_SENSOR_CH_NO");
            sql.append(" ,MAX(A_REC_TIMESTAMP)");
            sql.append(" FROM E_DEN_IDX");
            sql.append(" WHERE");
            sql.append(" A_SOTI_ID = ?");
            sql.append(" AND A_SENSOR_CH_NO = ?");
            sql.append(" GROUP BY A_SOTI_ID");
            sql.append(" ,A_SENSOR_CH_NO");
            sql.append(" ))");
        }
        sql.append(WHERE);
        return sql.toString();
    }

    /**
     * <p>[概 要] テーブルロック用のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter(PreparedStatement ps, IBusinessObject bo)
                                                            throws SQLException {

        WattmeterInfoRecUpdBO wattmeterInfoBo = (WattmeterInfoRecUpdBO) bo;
        int index = 0;
        ps.setString(++index, wattmeterInfoBo.getSotiId());      // 監視装置ID
        ps.setInt(++index, wattmeterInfoBo.getSensorChNo());     // センサーチャネル番号
        ps.setString(++index, wattmeterInfoBo.getDenKeiMdt());   // 計測日時
        return ps;
    }

    /**
     * <p>[概 要] 更新のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                                                            throws SQLException {

        WattmeterInfoRecUpdBO wattmeterInfoBo = (WattmeterInfoRecUpdBO) bo;
        int index = 0;
        ps.setInt(++index, wattmeterInfoBo.getKeisokuErrCd());   // 計測値エラーコード
        ps.setString(++index, wattmeterInfoBo.getRecUpdateId()); // レコード更新者

        if (wattmeterInfoBo.getKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
            // 計測値エラーコードが「正常」の場合
            ps.setLong(++index, wattmeterInfoBo.getDenryku());   // 電力計測値
            ps.setLong(++index, wattmeterInfoBo.getSekisan().longValue());
                                                                   // 積算電力量（前日差分）
            ps.setString(++index, wattmeterInfoBo.getSotiId());  // 監視装置ID
            ps.setInt(++index, wattmeterInfoBo.getSensorChNo()); // センサーチャネル番号
        }
        ps.setString(++index, wattmeterInfoBo.getSotiId());      // 監視装置ID
        ps.setInt(++index, wattmeterInfoBo.getSensorChNo());     // センサーチャネル番号
        ps.setString(++index, wattmeterInfoBo.getDenKeiMdt());   // 計測日時

        return ps;
    }

}

/*
 * $Log: WattmeterInfoRecUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

