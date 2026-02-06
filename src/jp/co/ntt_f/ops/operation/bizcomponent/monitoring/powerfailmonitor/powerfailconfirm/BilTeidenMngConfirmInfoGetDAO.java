package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.powerfailmonitor.powerfailconfirm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル停電管理確認情報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/18 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/18 松宮 亜希 初版
 */
public class BilTeidenMngConfirmInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilTeidenMngConfirmInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "ビル停電管理確認情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
            "INDEX(E_BILTEIDEN_MNG E_BILTEIDEN_MNG_U1)",
            "BilTeidenMngConfirmInfoGetDAO");

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT
        + " A_SYO_TKEIHO_HAT_ID"    // 初回発生警報ＩＤ
        + ", A_SYO_TKEIHO_FUK_ID"   // 初回復旧警報ＩＤ
        + ", A_SAI_TKEIHO_HAT_ID"   // 最新発生警報ＩＤ
        + ", A_SAI_TKEIHO_FUK_ID"   // 最新復旧警報ＩＤ
        + " FROM"
        + " E_BILTEIDEN_MNG"        // ビル停電管理Ｅｎ
        + " WHERE"
        + " A_BILL_ID = ?"          // ビルＩＤ
        + " AND"
        + " A_SOTI_ID = ?"          // 監視装置ＩＤ
        + " FOR UPDATE NOWAIT";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public BilTeidenMngConfirmInfoGetDAO(String userId) {

        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        return SQL;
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
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        BilTeidenMngConfirmBO paramBO = (BilTeidenMngConfirmBO) bo;
        int index = 0;

        // ビルＩＤ
        ps.setString(++index, paramBO.getBillId());
        // 監視装置ＩＤ
        ps.setString(++index, paramBO.getSotiId());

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

        ArrayList lst = new ArrayList();
        if (rs.next()) {

            ResultSetWrap wrap = new ResultSetWrap(rs);
            BilTeidenMngConfirmBO record = new BilTeidenMngConfirmBO();

            // 初回発生警報ＩＤ
            record.setSyoTkeihoHatId(wrap.getLongNull("A_SYO_TKEIHO_HAT_ID"));
            // 初回復旧警報ＩＤ
            record.setSyoTkeihoFukId(wrap.getLongNull("A_SYO_TKEIHO_FUK_ID"));
            // 最新発生警報ＩＤ
            record.setSaiTkeihoHatId(wrap.getLongNull("A_SAI_TKEIHO_HAT_ID"));
            // 最新復旧警報ＩＤ
            record.setSaiTkeihoFukId(wrap.getLongNull("A_SAI_TKEIHO_FUK_ID"));

            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: BilTeidenMngConfirmInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
