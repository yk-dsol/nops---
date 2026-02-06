package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.PowerfailWaitingJudgeFlagConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 復電マスクの解除をビル状態管理Eに反映するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/12/26 v2_2-01 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/19 小分校光浩 初版
 */
final class PowerfailMaskCancelReflectDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMaskCancelReflectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "復電マスク解除状態反映クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "PowerfailMaskCancelReflectDAO");

    /**
     * 更新用のSQL文です。
     * 停電マスク状態フラグの更新は不要ですが、設計書(EB)ビル状態・停電マスク解除更新に
     * 従い、更新処理を入れています。
     */
    private static final String UPDATE_SQL =
        "UPDATE " + HINT + " E_BLPOS"
        +   " SET A_TIDENMACHI_FLG = " + PowerfailWaitingJudgeFlagConstants.NOT_EXEC   // 停電待ち判定フラグ = "なし"
        +      ", A_TIDENMSK_POS_FLG = " + TidenMskPosFlgConstants.FLAG_OFF     // 停電マスク状態フラグ = "マスクなし"
        +      ", A_TIDENTM_DT = NULL"                                          // 停電タイマ日時
        +      ", A_REC_TIMESTAMP = SYSDATE"                                    // レコード更新日時 = システム日時
        +      ", A_REC_UPDATE_ID = '" + FunctionConstants.MSK_MANAGE_ID + "'"  // レコード更新者 = 機能ID
        + " WHERE A_BILL_ID = ?"                                                // パラメータ1: ビルID
        +   " AND A_TIDENMSK_POS_FLG = " + TidenMskPosFlgConstants.FLAG_OFF;    // 停電マスク状態フラグ = "マスクなし"


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailMaskCancelReflectDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public PowerfailMaskCancelReflectDAO(String newFunctionName, String newUserId) {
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

        PreparedStatementWrap wrap = new PreparedStatementWrap(ps);
        // 受け取るのはタイムアウト判定情報です。
        PowerfailStatBO param = (PowerfailStatBO)bo;

        wrap.setString(1, param.getBillId());            // 1 ビルID

        return ps;
    }

}

/*
 * $Log: PowerfailMaskCancelReflectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
