package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル停電管理Enを検索し情報を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/1/18 v2_2-18 新規
 * <p>[履 歴] 2007/2/27 CW22-0052SI 修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/1/18　大久保彰  初版
 * @author 2007/2/27 大久保彰 CW22-0052SI 修正
 */
public final class PowerfailManageSrchDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailManageSrchDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル停電管理情報検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("INDEX(E_BILTEIDEN_MNG E_BILTEIDEN_MNG_U1)", "PowerfailManageSrchDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL

        = "SELECT " + HINT
        +       " E_BILTEIDEN_MNG.A_SYO_TKEIHO_HAT_ID,"       // 初回発生警報ID
        +       " E_BILTEIDEN_MNG.A_SYO_TKEIHO_HAT_DT,"       // 初回発生日時
        +       " E_BILTEIDEN_MNG.A_SYO_TKEIHO_HAT_DT_SBT,"   // 初回発生確認識別
        +       " E_BILTEIDEN_MNG.A_SYO_TKEIHO_HAT_KAKU_DT,"  // 初回発生確認日時
        +       " E_BILTEIDEN_MNG.A_SYO_TKEIHO_FUK_ID,"       // 初回復旧警報ID
        +       " E_BILTEIDEN_MNG.A_SYO_TKEIHO_FUK_KAKU_DT,"  // 初回復旧確認日時
        +       " E_BILTEIDEN_MNG.A_TIDEN_NUM,"               // 停電回数
        +       " E_BILTEIDEN_MNG.A_SAI_TKEIHO_HAT_ID,"       // 最新発生警報ID
        +       " E_BILTEIDEN_MNG.A_SAI_TKEIHO_HAT_DT,"       // 最新発生日時
        +       " E_BILTEIDEN_MNG.A_SAI_TKEIHO_HAT_DT_SBT,"   // 最新発生日時識別
        +       " E_BILTEIDEN_MNG.A_SAI_TKEIHO_HAT_KAKU_DT,"  // 最新発生確認日時
        +       " E_BILTEIDEN_MNG.A_SAI_TKEIHO_FUK_ID,"       // 最新復旧警報ID
        +       " E_BILTEIDEN_MNG.A_SAI_TKEIHO_FUK_DT,"       // 最新復旧日時
        +       " E_BILTEIDEN_MNG.A_SAI_TKEIHO_FUK_DT_SBT,"   // 最新復旧日時識別
        +       " E_BILTEIDEN_MNG.A_SAI_TKEIHO_FUK_KAKU_DT,"  // 最新復旧確認日時
        +       " E_BILTEIDEN_MNG.A_TOTAL_SEC,"               // 累積経過秒
        +       " E_BILTEIDEN_MNG.A_TOTAL_DT_SBT"             // 累積日時識別
        +  " FROM E_BILTEIDEN_MNG "                           // ビル停電管理E
        + " WHERE E_BILTEIDEN_MNG.A_BILL_ID = ?"              // パラメータ1: ビルID
        +   " AND E_BILTEIDEN_MNG.A_SOTI_ID = ?";             // パラメータ2: 監視装置ID

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailManageSrchDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public PowerfailManageSrchDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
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

        PowerfailManageSrchBO bilPowerfailManageSrchBO = (PowerfailManageSrchBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setString(1, bilPowerfailManageSrchBO.getBillId());
        psWrap.setString(2, bilPowerfailManageSrchBO.getSotiId());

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

            PowerfailManageInfoBO bilPowerfailManageInfoBO = new PowerfailManageInfoBO();

            // CW22-0052SI 変更 開始
            // 初回発生警報ID
            //bilPowerfailManageInfoBO.setSyoTKeihoHatId(rsWrap.getLong("A_SAI_TKEIHO_HAT_ID"));
            // 初回発生日時
            //bilPowerfailManageInfoBO.setSyoTKeihoHatDt(rsWrap.getTimestamp("A_SAI_TKEIHO_HAT_DT"));
            // 初回発生確認識別
            //bilPowerfailManageInfoBO.setSyoTKeihoHatDtSbt(rsWrap.getInt("A_SAI_TKEIHO_HAT_DT_SBT"));
            // 初回発生確認日時
            //bilPowerfailManageInfoBO.setSyoTKeihoHatKakuDt(rsWrap.getTimestamp("A_SAI_TKEIHO_HAT_KAKU_DT"));
            // 初回発生警報ID
            bilPowerfailManageInfoBO.setSyoTKeihoHatId(rsWrap.getLong("A_SYO_TKEIHO_HAT_ID"));
            // 初回発生日時
            bilPowerfailManageInfoBO.setSyoTKeihoHatDt(rsWrap.getTimestamp("A_SYO_TKEIHO_HAT_DT"));
            // 初回発生確認識別
            bilPowerfailManageInfoBO.setSyoTKeihoHatDtSbt(rsWrap.getInt("A_SYO_TKEIHO_HAT_DT_SBT"));
            // 初回発生確認日時
            bilPowerfailManageInfoBO.setSyoTKeihoHatKakuDt(rsWrap.getTimestamp("A_SYO_TKEIHO_HAT_KAKU_DT"));
            // CW22-0052SI 変更 終了
            // 初回復旧警報ID
            bilPowerfailManageInfoBO.setSyoTKeihoFukId(rsWrap.getLong("A_SYO_TKEIHO_FUK_ID"));
            // 初回復旧確認日時
            bilPowerfailManageInfoBO.setSyoTKeihoFukKakuDt(rsWrap.getTimestamp("A_SYO_TKEIHO_FUK_KAKU_DT"));
            // 停電回数
            bilPowerfailManageInfoBO.setTidenNum(rsWrap.getInt("A_TIDEN_NUM"));
            // 最新発生警報ID
            bilPowerfailManageInfoBO.setSaiTKeihoHatId(rsWrap.getLong("A_SAI_TKEIHO_HAT_ID"));
            // 最新発生日時
            bilPowerfailManageInfoBO.setSaiTKeihoHatDt(rsWrap.getTimestamp("A_SAI_TKEIHO_HAT_DT"));
            // 最新発生日時識別
            bilPowerfailManageInfoBO.setSaiTKeihoHatDTSbt(rsWrap.getInt("A_SAI_TKEIHO_HAT_DT_SBT"));
            // 最新発生確認日時
            bilPowerfailManageInfoBO.setSaiTKeihoHatKakuDt(rsWrap.getTimestamp("A_SAI_TKEIHO_HAT_KAKU_DT"));
            // 最新復旧警報ID
            bilPowerfailManageInfoBO.setSaiTKeihoFukId(rsWrap.getLong("A_SAI_TKEIHO_FUK_ID"));
            // 最新復旧日時
            bilPowerfailManageInfoBO.setSaiTKeihoFukDt(rsWrap.getTimestamp("A_SAI_TKEIHO_FUK_DT"));
            // 最新復旧日時識別
            bilPowerfailManageInfoBO.setSaiTKeihoFukDtSbt(rsWrap.getInt("A_SAI_TKEIHO_FUK_DT_SBT"));
            // 最新復旧確認日時
            bilPowerfailManageInfoBO.setSaiTKeihoFukKakuDt(rsWrap.getTimestamp("A_SAI_TKEIHO_FUK_KAKU_DT"));
            // 累積経過秒
            bilPowerfailManageInfoBO.setTotalSec(rsWrap.getInt("A_TOTAL_SEC"));
            // 累積日時識別
            bilPowerfailManageInfoBO.setTotalDtSbt(rsWrap.getInt("A_TOTAL_DT_SBT"));

            ret.add(bilPowerfailManageInfoBO);
        }

        return ret;
    }

}

/*
 * $Log: PowerfailManageSrchDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.3  2007/03/06 08:48:47  a-ookubo
 * UT Complete(SQL修正)
 *
 * Revision 1.1  2007/02/24 08:01:47  a-ookubo
 * UT　Complete(停電)
 *
 */
