package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 停電復旧時にビル停電管理En情報を更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/1/18 v2_2-18 新規
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/1/18　大久保彰  初版
 */
public final class PowerfailManageRestUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailManageRestUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル停電管理更新（停電復旧）処理";

    /**
     * UPDATE 文のヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("INDEX(E_BILTEIDEN_MNG E_BILTEIDEN_MNG_U1)", "PowerfailManageRestUpdDAO");

    /**
     * 更新用のSQL文です。
     */
    private static final String UPDATE_SQL

        = "UPDATE " + HINT_UPD
        + " E_BILTEIDEN_MNG  set  "             // ビル停電管理E
        +       "A_SYO_TKEIHO_FUK_ID = ?,"      // 初回復旧警報ID
        +       "A_SYO_TKEIHO_FUK_KAKU_DT = ?," // 初回復旧確認日時
        +       "A_SAI_TKEIHO_FUK_ID = ?,"      // 最新復旧警報ID
        +       "A_SAI_TKEIHO_FUK_DT = ?,"      // 最新復旧日時
        +       "A_SAI_TKEIHO_FUK_DT_SBT = ?,"  // 最新復旧日時識別
        +       "A_SAI_TKEIHO_FUK_KAKU_DT = ?," // 最新復旧確認日時
        +       "A_TOTAL_SEC = ?,"              // 累積経過秒
        +       "A_TOTAL_DT_SBT = ?,"           // 累積日時識別
        +       "A_REC_TIMESTAMP = SYSDATE,"    // レコード更新日時
        +       "A_REC_UPDATE_ID = ?"           // レコード更新者
        + " WHERE A_BILL_ID = ?"                // パラメータ1: ビルID
        +   " AND A_SOTI_ID = ?";               // パラメータ2: 監視装置ID


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public PowerfailManageRestUpdDAO(String newUserId) {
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
        return UPDATE_SQL;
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

        PowerfailManageInfoBO bilPowerfailManageInfoBO = (PowerfailManageInfoBO)bo;
        PreparedStatementWrap psw = new PreparedStatementWrap(ps);

        // 更新内容の設定です
        psw.setLong(1, bilPowerfailManageInfoBO.getSyoTKeihoFukId());          //初回復旧警報ID
        psw.setTimestamp(2, bilPowerfailManageInfoBO.getSyoTKeihoFukKakuDt()); //初回復旧確認日時
        psw.setLong(3, bilPowerfailManageInfoBO.getSaiTKeihoFukId());          //最新復旧警報ID
        psw.setTimestamp(4, bilPowerfailManageInfoBO.getSaiTKeihoFukDt());     //最新復旧日時
        psw.setInt(5, bilPowerfailManageInfoBO.getSaiTKeihoFukDtSbt());        //最新復旧日時識別
        psw.setTimestamp(6, bilPowerfailManageInfoBO.getSaiTKeihoFukKakuDt()); //最新復旧確認日時
        psw.setInt(7, bilPowerfailManageInfoBO.getTotalSec());                 //累積経過秒
        psw.setInt(8, bilPowerfailManageInfoBO.getTotalDtSbt());               //累積日時識別
        psw.setString(9, bilPowerfailManageInfoBO.getgetRecUpdateId());        //レコード更新者
        // キー値の設定です
        psw.setString(10, bilPowerfailManageInfoBO.getBillId());  //ビルIDを設定します。
        psw.setString(11, bilPowerfailManageInfoBO.getSotiId()); //監視装置IDを設定します。
        return ps;
    }

}

/*
 * $Log: PowerfailManageRestUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.2  2007/03/06 08:48:28  a-ookubo
 * UT Complete(SQL修正)
 *
 * Revision 1.1  2007/02/24 08:01:47  a-ookubo
 * UT　Complete(停電)
 *
 */
