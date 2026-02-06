package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.wattmetermeas;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 電力量情報記録通信異常更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/28 CWK2-0239 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西野 淳子
 * @author 2006/3/28 梅崎 聡 CWK2-0239 SI3 SQL改善
 */
public class WattmeterInfoRecTrblUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WattmeterInfoRecTrblUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "電力量情報記録通信異常更新";

    /**
     * ヒント句（検索）です。
     */
    // CWK2-0239 SI3 修正開始
//  private static final String SEL_HINT = DBUtil.createSelHint("",
//                  "WattmeterInfoRecTrblUpdDAO");
    private static final String SEL_HINT = DBUtil.createSelHint(
                    "INDEX(E_DERYOKU E_DERYOKU_N1)",
                    "WattmeterInfoRecTrblUpdDAO");
    // CWK2-0239 SI3 修正終了

    /**
     * ヒント句（更新）です。
     */
    private static final String UPD_HINT = DBUtil.createUpdHint("",
                    "WattmeterInfoRecTrblUpdDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(WattmeterInfoRecTrblUpdDAO.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * WHERE句です。
     */
    private static final String WHERE = " WHERE"
                    // CWK2-0239 SI3 修正開始
//                  + " TO_CHAR(A_DEN_KEI_MDT,'YYYYMMDDHH24MISS')"
//                  + " = CONCAT(TO_CHAR(SYSDATE,'YYYYMMDD'), ?) "
                    + " A_DEN_KEI_MDT"
                    + " = TO_DATE(CONCAT(TO_CHAR(SYSDATE,'YYYYMMDD'), ?),'YYYYMMDDHH24MISS')"
                    // CWK2-0239 SI3 修正終了
                    + " AND A_DENRYOKU_SAKUIN_ID"
                    + " IN ("
                    + " SELECT"
                    // CWK2-0239 SI3 修正開始
                    + " /*+ INDEX(E_DEN_IDX E_DEN_IDX_N1)  */"
                    // CWK2-0239 SI3 修正終了
                    + " A_DENRYOKU_SAKUIN_ID"
                    + " FROM E_DEN_IDX "
                    + " WHERE"
                    + "("
                    + "A_SOTI_ID "
                    + ",A_SENSOR_CH_NO "
                    + ",A_REC_TIMESTAMP "
                    + ") IN ("
                    + " SELECT "
                    // CWK2-0239 SI3 修正開始
                    + " /*+ INDEX(E_DEN_IDX E_DEN_IDX_N1) */"
                    // CWK2-0239 SI3 修正終了
                    + " A_SOTI_ID "
                    + " ,A_SENSOR_CH_NO "
                    + " ,MAX(A_REC_TIMESTAMP)"
                    + " FROM E_DEN_IDX "
                    + " WHERE A_SOTI_ID = ?"
                    + " GROUP BY A_SOTI_ID, A_SENSOR_CH_NO"
                    + ") )";

    /**
     * LOCK用の SQL 文です。
     */
    private static final String LOCK_SQL = "SELECT "
                    + SEL_HINT
                    + " A_DENRYOKUKI_ID"
                    + " FROM"
                    + " E_DERYOKU "
                    + WHERE
                    + " FOR UPDATE NOWAIT";

    /**
     * 更新用の SQL 文です。
     */
    private static final String UPDATE_SQL = "UPDATE "
                    + UPD_HINT
                    + " E_DERYOKU "
                    + " SET "
                    + " A_KEISOKU_ERR_CD = ?, "
                    + " A_REC_TIMESTAMP = SYSDATE, "
                    + " A_REC_UPDATE_ID = ? "
                    + WHERE;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public WattmeterInfoRecTrblUpdDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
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
     * <p>[概 要] 電力量情報記録情報（異常）を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索条件オブジェクト
     * @return 検索結果
     */
    public String createSql(IBusinessObject bo) {
        return UPDATE_SQL;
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
        WattmeterInfoRecUpdBO trblInfoBo = (WattmeterInfoRecUpdBO) bo;
        int index = 0;
        ps.setString(++index, trblInfoBo.getDenKeiMdt());
        ps.setString(++index, trblInfoBo.getSotiId());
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
        WattmeterInfoRecUpdBO trblInfoBo = (WattmeterInfoRecUpdBO) bo;
        int index = 0;
        ps.setInt(++index, trblInfoBo.getKeisokuErrCd());
        ps.setString(++index, trblInfoBo.getRecUpdateId());
        ps.setString(++index, trblInfoBo.getDenKeiMdt());
        ps.setString(++index, trblInfoBo.getSotiId());
        return ps;
    }
}
/*
 * $Log: WattmeterInfoRecTrblUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
