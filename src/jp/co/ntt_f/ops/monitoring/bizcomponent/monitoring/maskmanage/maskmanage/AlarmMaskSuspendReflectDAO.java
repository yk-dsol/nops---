package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeihoMskPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報マスクの中断を監視装置状態管理Eに反映するクラスです。</p>
 * <p>[詳 細] 指定されたビルの"マスク中"レコードを"中断"に更新します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class AlarmMaskSuspendReflectDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskSuspendReflectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク中断状態反映クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createUpdHint("", "AlarmMaskSuspendReflectDAO");

    /**
     * 更新用のSQL文です。
     */
    private StringBuffer updateSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmMaskSuspendReflectDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID(null)
     */
    public AlarmMaskSuspendReflectDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // 機能IDの定数です。
        final String kinouId = FunctionConstants.MSK_MANAGE_ID;
        // 警報マスク状態フラグの定数です。
        final int suspend = KeihoMskPosFlgConstants.FLG_SUSPEND;   // "中断"
        final int mask = KeihoMskPosFlgConstants.FLG_MSK;          // "マスク中"

        // BOから処理対象となるビルIDの件数を取得します。
        int billIdNum = ((SrchKeyListBO)bo).getKeyList().size();


        updateSQL = new StringBuffer();
        updateSQL.append("UPDATE ").append(HINT).append(" E_SOTI_POS_MNG");
        updateSQL.append(  " SET A_KEIHO_MASK_POS_FLG = ").append(suspend);  // 警報マスク状態フラグ = "中断"
        updateSQL.append(     ", A_REC_TIMESTAMP = SYSDATE");                // レコード更新日時
        updateSQL.append(     ", A_REC_UPDATE_ID = '").append(kinouId).append("'");  // レコード更新者
        updateSQL.append(" WHERE A_SOTI_ID IN");
        updateSQL.append(        " (SELECT A_SOTI_ID FROM E_SOTI_POS_MNG");
        updateSQL.append(          " WHERE A_KEIHO_MASK_POS_FLG = ").append(mask);   // "マスク中"
        updateSQL.append(            " AND (");

        for (int i = 0; i < billIdNum; i++) {
            if (i == 0) {
                updateSQL.append(          "A_BILL_ID = ?");      // 1件目
            } else {
                updateSQL.append(          " OR A_BILL_ID = ?");  // 2件目以降
            }
        }
        updateSQL.append(                 ")");
        updateSQL.append(         ")");


        return updateSQL.toString();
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

        // 受け取るのはキーリスト情報です。
        ArrayList paramList = ((SrchKeyListBO)bo).getKeyList();
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        // ビルIDを取得する際のインデックスです。
        int paramIndex = 0;

        while (paramIndex < paramList.size()) {
            // リストからビルIDを取得してセットしていきます。
            psWrap.setString(paramIndex + 1, (String)paramList.get(paramIndex));
            paramIndex++;
        }

        return ps;
    }

}

/*
 * $Log: AlarmMaskSuspendReflectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
