package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 復旧警報に対する発生警報の配信対象区分を"確認済"に更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class GenMikakuFlgConfirmDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenMikakuFlgConfirmDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生側警報配信対象区分確認済設定クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createUpdHint("", "GenMikakuFlgConfirmDAO");

    /**
     * 更新用のSQL文です。
     */
    private StringBuffer updateSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GenMikakuFlgConfirmDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public GenMikakuFlgConfirmDAO(String newFunctionName, String newUserId) {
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

        // 機能IDの定数定義です。
        final String kinouId = FunctionConstants.MSK_MANAGE_ID;   // "マスク管理機能"
        // 配信対象区分の定数定義です。
        final int confirmed = MikakuFlgConstants.CONFIRMED;       // "確認済"

        // BOから処理対象となる警報の件数を取得します。
        int alarmNum = ((SrchKeyListBO)bo).getKeyList().size();


        updateSQL = new StringBuffer();
        updateSQL.append("UPDATE ").append(HINT).append(" E_KEIHOR");
        updateSQL.append(  " SET A_MIKAKU_FLG    = ").append(confirmed);  // 配信対象区分
        updateSQL.append(     ", A_REC_TIMESTAMP = SYSDATE");             // レコード更新日時
        updateSQL.append(     ", A_REC_UPDATE_ID = '").append(kinouId).append("'");  // レコード更新者
        updateSQL.append(" WHERE (");
        for (int i = 0; i < alarmNum; i++) {
            if (i == 0) {
                updateSQL.append("A_KEIHO_ID = ?");        // 1件目
            } else {
                updateSQL.append(" OR A_KEIHO_ID = ?");    // 2件目以降
            }
        }
        updateSQL.append(       ")");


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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
            throws SQLException {


        // BOから警報IDのリストを取得します。
        ArrayList paramList = ((SrchKeyListBO)bo).getKeyList();
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);


        // パラメータをセットする際のインデックスです。
        int paramIndex = 0;

        while (paramIndex < paramList.size()) {
            // リストから警報ID(=発生中警報ID)を取得してセットします。
            psWrap.setLongClass(paramIndex + 1, (Long)paramList.get(paramIndex));
            paramIndex++;
        }


        return ps;
    }

}

/*
 * $Log: GenMikakuFlgConfirmDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
