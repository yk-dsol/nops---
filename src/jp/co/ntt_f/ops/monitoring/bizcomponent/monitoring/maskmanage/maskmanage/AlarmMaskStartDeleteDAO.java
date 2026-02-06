package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiKbnCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報マスクを開始した警報マスク管理Eのレコードを削除するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class AlarmMaskStartDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskStartDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク開始済情報削除クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "AlarmMaskStartDeleteDAO");

    /**
     * 削除用のSQL文です。
     */
    private static final String DELETE_SQL =
        "DELETE " + HINT + " FROM E_KEIHO_MASK_MNG"    // 警報マスク管理E
        + " WHERE A_JYOTAI_KBN_CD = " + JyotaiKbnCdConstants.SETUP        // 状態区分CD = "設定日時"
          + " AND A_SET_KAI_DT   <= ?"                                    // パラメータ1: 設定/解除日時
          + " AND A_SOTI_ID IN ( SELECT A_SOTI_ID FROM E_SOTI"    // 監視装置E
                              + " WHERE E_SOTI.A_BILL_ID = ?"                       // パラメータ2: ビルID
                                + " AND E_SOTI.A_GENYOU_FLG"
                                      + " = " + GenyouFlgConstants.FLAG_ON + " )";  // "現用データ"


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmMaskStartDeleteDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID(null)
     */
    public AlarmMaskStartDeleteDAO(String newFunctionName, String newUserId) {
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
        return DELETE_SQL;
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

        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);
        // 受け取るのはタイムアウト判定情報です。
        TimeoutJudgeInfoBO param = (TimeoutJudgeInfoBO)bo;

        psWrap.setTimestamp(1, param.getTimeoutSysDt());   // 1 設定/解除日時
        psWrap.setString(2, param.getBillId());            // 2 ビルID

        return ps;
    }

}

/*
 * $Log: AlarmMaskStartDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
