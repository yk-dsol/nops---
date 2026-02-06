package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.alarmreevaluation.AlarmReevaluationBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage.PowerfailManageInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル停電管理Enを検索し情報を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/02/02 v2_2-18 新規
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/02/02　増子 涼介 初版
 */
public final class PowerfailManageSrchJdgDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailManageSrchJdgDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル停電管理情報検索（ロック）処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(AlarmReevaluationBC.class);

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("INDEX(TRBL_TEIDEN E_BILTEIDEN_MNG_U1)", "PowerfailManageSrchJdgDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL

        = "SELECT " + HINT
        +       " TRBL_TEIDEN.A_SYO_TKEIHO_HAT_ID,"       // 初回発生警報ID
        +       " TRBL_TEIDEN.A_SYO_TKEIHO_HAT_DT,"       // 初回発生日時
        +       " TRBL_TEIDEN.A_SYO_TKEIHO_HAT_DT_SBT,"   // 初回発生確認識別
        +       " TRBL_TEIDEN.A_SYO_TKEIHO_HAT_KAKU_DT,"  // 初回発生確認日時
        +       " TRBL_TEIDEN.A_SYO_TKEIHO_FUK_ID,"       // 初回復旧警報ID
        +       " TRBL_TEIDEN.A_SYO_TKEIHO_FUK_KAKU_DT,"  // 初回復旧確認日時
        +       " TRBL_TEIDEN.A_TIDEN_NUM,"               // 停電回数
        +       " TRBL_TEIDEN.A_SAI_TKEIHO_HAT_ID,"       // 最新発生警報ID
        +       " TRBL_TEIDEN.A_SAI_TKEIHO_HAT_DT,"       // 最新発生日時
        +       " TRBL_TEIDEN.A_SAI_TKEIHO_HAT_DT_SBT,"   // 最新発生日時識別
        +       " TRBL_TEIDEN.A_SAI_TKEIHO_HAT_KAKU_DT,"  // 最新発生確認日時
        +       " TRBL_TEIDEN.A_SAI_TKEIHO_FUK_ID,"       // 最新復旧警報ID
        +       " TRBL_TEIDEN.A_SAI_TKEIHO_FUK_DT,"       // 最新復旧日時
        +       " TRBL_TEIDEN.A_SAI_TKEIHO_FUK_DT_SBT,"   // 最新復旧日時識別
        +       " TRBL_TEIDEN.A_SAI_TKEIHO_FUK_KAKU_DT,"  // 最新復旧確認日時
        +       " TRBL_TEIDEN.A_TOTAL_SEC,"               // 累積経過秒
        +       " TRBL_TEIDEN.A_TOTAL_DT_SBT"             // 累積日時識別
        +  " FROM E_BILTEIDEN_MNG    TRBL_TEIDEN"         // ビル停電管理E
        + " WHERE TRBL_TEIDEN.A_BILL_ID = ?"              // パラメータ1: ビルID
        +   " AND TRBL_TEIDEN.A_SOTI_ID = ?"              // パラメータ2: 監視装置ID
        + "   FOR UPDATE ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailManageSrchJdgDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public PowerfailManageSrchJdgDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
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
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        PowerfailManageInfoBO powerfailManageInfoBO = (PowerfailManageInfoBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setString(1, powerfailManageInfoBO.getBillId());
        psWrap.setString(2, powerfailManageInfoBO.getSotiId());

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

        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        List ret = new ArrayList();

        while (rsWrap.next()) {

            PowerfailManageInfoBO powerfailManageInfoBO = new PowerfailManageInfoBO();

            // 初回発生警報ID
            powerfailManageInfoBO.setSyoTKeihoHatId(rsWrap.getLong("A_SAI_TKEIHO_HAT_ID"));
            // 初回発生日時
            powerfailManageInfoBO.setSyoTKeihoHatDt(rsWrap.getTimestamp("A_SAI_TKEIHO_HAT_DT"));
            // 初回発生確認識別
            powerfailManageInfoBO.setSyoTKeihoHatDtSbt(rsWrap.getInt("A_SAI_TKEIHO_HAT_DT_SBT"));
            // 初回発生確認日時
            powerfailManageInfoBO.setSyoTKeihoHatKakuDt(rsWrap.getTimestamp("A_SAI_TKEIHO_HAT_KAKU_DT"));
            // 初回復旧警報ID
            powerfailManageInfoBO.setSyoTKeihoFukId(rsWrap.getLongNull("A_SYO_TKEIHO_FUK_ID"));
            // 初回復旧確認日時
            powerfailManageInfoBO.setSyoTKeihoFukKakuDt(rsWrap.getTimestamp("A_SYO_TKEIHO_FUK_KAKU_DT"));
            // 停電回数
            powerfailManageInfoBO.setTidenNum(rsWrap.getInt("A_TIDEN_NUM"));
            // 最新発生警報ID
            powerfailManageInfoBO.setSaiTKeihoHatId(rsWrap.getLong("A_SAI_TKEIHO_HAT_ID"));
            // 最新発生日時
            powerfailManageInfoBO.setSaiTKeihoHatDt(rsWrap.getTimestamp("A_SAI_TKEIHO_HAT_DT"));
            // 最新発生日時識別
            powerfailManageInfoBO.setSaiTKeihoHatDTSbt(rsWrap.getInt("A_SAI_TKEIHO_HAT_DT_SBT"));
            // 最新発生確認日時
            powerfailManageInfoBO.setSaiTKeihoHatKakuDt(rsWrap.getTimestamp("A_SAI_TKEIHO_HAT_KAKU_DT"));
            // 最新復旧警報ID
            powerfailManageInfoBO.setSaiTKeihoFukId(rsWrap.getLong("A_SAI_TKEIHO_FUK_ID"));
            // 最新復旧日時
            powerfailManageInfoBO.setSaiTKeihoFukDt(rsWrap.getTimestamp("A_SAI_TKEIHO_FUK_DT"));
            // 最新復旧日時識別
            powerfailManageInfoBO.setSaiTKeihoFukDtSbt(rsWrap.getInt("A_SAI_TKEIHO_FUK_DT_SBT"));
            // 最新復旧確認日時
            powerfailManageInfoBO.setSaiTKeihoFukKakuDt(rsWrap.getTimestamp("A_SAI_TKEIHO_FUK_KAKU_DT"));
            // 累積経過秒
            powerfailManageInfoBO.setTotalSec(rsWrap.getInt("A_TOTAL_SEC"));
            // 累積日時識別
            powerfailManageInfoBO.setTotalDtSbt(rsWrap.getInt("A_TOTAL_DT_SBT"));

            ret.add(powerfailManageInfoBO);
        }
        return ret;
    }

}

/*
 * $Log: PowerfailManageSrchJdgDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.2  2007/03/05 02:30:19  r-masuko
 * SI性能改善修正(SQL-V2R2-NE-069)
 *
 * Revision 1.1  2007/02/23 02:02:42  r-masuko
 * UT Complete(停電)
 *
 */
