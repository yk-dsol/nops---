package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage.PowerfailManageInfoBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 初回復旧がある場合に最新復旧をビル停電管理Enに更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/01/25 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/16 CW22-0168SIバグ修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/25 増子 涼介 初版
 * @author 2007/03/16 増子 涼介 CW22-0168SIバグ修正
 */
public final class PowerfailManageSaiFukUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailManageSaiFukUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル停電管理更新（最新復旧）処理";

    /**
     * UPDATE 文のヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("INDEX(E_BILTEIDEN_MNG E_BILTEIDEN_MNG_U1)",
            "PowerfailManageSaiFukUpdDAO");

    /**
     * 更新用のSQL文です。
     */
    private static final String UPDATE_SQL

        = "UPDATE " + HINT_UPD
        + "    E_BILTEIDEN_MNG SET "                // ビル停電管理E
        +       "A_SAI_TKEIHO_FUK_ID = ?, "         // 最新復旧警報ID
        +       "A_SAI_TKEIHO_FUK_DT = ?, "         // 最新復旧日時
        +       "A_SAI_TKEIHO_FUK_DT_SBT = ?, "     // 最新復旧日時識別
        +       "A_SAI_TKEIHO_FUK_KAKU_DT = ?, "    // 最新復旧確認日時
        //CW22-0168SI追加開始
        +       "A_TOTAL_SEC = ?, "                 // 累積経過秒
        +       "A_TOTAL_DT_SBT = ?, "              // 累積日時識別
        //CW22-0168SI追加終了
        +       "A_REC_TIMESTAMP = SYSDATE, "       // レコード更新日時
        +       "A_REC_UPDATE_ID = ?"               // レコード更新者
        + " WHERE A_BILL_ID = ?"                    // パラメータ1: ビルID
        +   " AND A_SOTI_ID = ?";                   // パラメータ2: 監視装置ID

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public PowerfailManageSaiFukUpdDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
     public PowerfailManageSaiFukUpdDAO() {
         this(null);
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

        PowerfailManageInfoBO powerfailManageInfoBO = (PowerfailManageInfoBO)bo;
        PreparedStatementWrap psw = new PreparedStatementWrap(ps);

        // 更新内容の設定です
        psw.setLong(1, powerfailManageInfoBO.getSaiTKeihoFukId());          //最新復旧警報ID
        psw.setTimestamp(2, powerfailManageInfoBO.getSaiTKeihoFukDt());     //最新復旧日時
        psw.setInt(3, powerfailManageInfoBO.getSaiTKeihoFukDtSbt());        //最新復旧日時識別
        psw.setTimestamp(4, powerfailManageInfoBO.getSaiTKeihoFukKakuDt()); //最新復旧確認日時
        //CW22-0168SI追加開始
        psw.setInt(5, powerfailManageInfoBO.getTotalSec());                 //累積経過秒
        psw.setInt(6, powerfailManageInfoBO.getTotalDtSbt());               //累積日時識別
        //CW22-0168SI追加終了
        //CW22-0168SI変更開始
//        psw.setString(5, powerfailManageInfoBO.getgetRecUpdateId());        //レコード更新者
//
//        // キー値の設定です
//        psw.setString(6, powerfailManageInfoBO.getBillId());  //ビルIDを設定します。
//        psw.setString(7, powerfailManageInfoBO.getSotiId()); //監視装置IDを設定します。
        //CW22-0168SI変更開始
        psw.setString(7, powerfailManageInfoBO.getgetRecUpdateId());        //レコード更新者

        // キー値の設定です
        psw.setString(8, powerfailManageInfoBO.getBillId());  //ビルIDを設定します。
        psw.setString(9, powerfailManageInfoBO.getSotiId()); //監視装置IDを設定します。
        //CW22-0168SI変更終了
        return ps;
    }

}

/*
 * $Log: PowerfailManageSaiFukUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.2  2007/03/22 05:12:09  r-masuko
 * SI修正(CW22-0168SI)
 *
 * Revision 1.1  2007/02/23 02:02:28  r-masuko
 * UT Complete(停電)
 *
 */
