package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 複合フラグ判定結果を警報履歴Eに反映するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class MultiFlagHistoryReflectDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MultiFlagHistoryReflectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "複合フラグ判定結果警報履歴反映クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createUpdHint("", "MultiFlagHistoryReflectDAO");

    /**
     * 更新用のSQL文です。
     */
    private StringBuffer updateSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MultiFlagHistoryReflectDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public MultiFlagHistoryReflectDAO(String newFunctionName, String newUserId) {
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

        // パラメータBOから判定に使用する項目を取り出します。
        MultiFlagJudgeInfoGroupBO param = (MultiFlagJudgeInfoGroupBO)bo;
        int beforeHoudenFlg = param.getBeforeHoudenFlg();        // 判定前放電マスク中フラグ
        int beforeTidenMskcFlg = param.getBeforeTidenMskcFlg();  // 判定前停電マスク中フラグ
        int mikakuFlg = param.getMikakuFlg();                    // 配信対象区分


        updateSQL = new StringBuffer();
        updateSQL.append("UPDATE ").append(HINT).append(" E_KEIHOR");
        updateSQL.append(  " SET");
        // 判定前放電マスク中フラグ = "判断前"の場合:
        if (beforeHoudenFlg == HoudenFlgConstants.BEFORE_JUDGE) {
            updateSQL.append(  " A_HOUDEN_FLG     = ?,");        // 放電マスク中フラグ
        }
        // 判定前停電マスク中フラグ = "判断前"の場合:
        if (beforeTidenMskcFlg == TidenMskcFlgConstants.BEFORE_JUDGE) {
            updateSQL.append(  " A_TIDENMSKC_FLG  = ?,");        // 停電マスク中フラグ
        }
        // 配信対象区分 = "確認済"の場合:
        if (mikakuFlg == MikakuFlgConstants.CONFIRMED) {
            updateSQL.append(  " A_MIKAKU_FLG     = ?,");        // 配信対象区分
        }
        updateSQL.append(      " A_YOKUKAISBT_CD  = ?,");        // 抑止解除種別CD
        updateSQL.append(      " A_YOKUKAI_MDT    = ?,");        // 認決定日時
        updateSQL.append(      " A_REC_TIMESTAMP  = SYSDATE,");  // レコード更新日時
        updateSQL.append(      " A_REC_UPDATE_ID  = '").append(kinouId).append("'");  // レコード更新者
        updateSQL.append(" WHERE A_KEIHO_ID = ?");   // 警報ID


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

        // 受け取るのは複合フラグ判定情報ワークグループです。
        MultiFlagJudgeInfoGroupBO param = (MultiFlagJudgeInfoGroupBO)bo;
        int beforeHoudenFlg = param.getBeforeHoudenFlg();        // 判定前放電マスク中フラグ
        int beforeTidenMskcFlg = param.getBeforeTidenMskcFlg();  // 判定前停電マスク中フラグ
        int mikakuFlg = param.getMikakuFlg();                    // 配信対象区分

        PreparedStatementWrap wrap = new PreparedStatementWrap(ps);
        int paramIndex = 1;

        // 放電マスク中フラグを更新する場合
        if (beforeHoudenFlg == HoudenFlgConstants.BEFORE_JUDGE) {
            wrap.setIntNull(paramIndex, param.getHoudenFlg());
            paramIndex++;
        }
        // 停電マスク中フラグを更新する場合
        if (beforeTidenMskcFlg == TidenMskcFlgConstants.BEFORE_JUDGE) {
            wrap.setIntNull(paramIndex, param.getTidenMskcFlg());
            paramIndex++;
        }
        // 配信対象区分を更新する場合
        if (mikakuFlg == MikakuFlgConstants.CONFIRMED) {
            wrap.setIntNull(paramIndex, mikakuFlg);
            paramIndex++;
        }
        // その他(つねに更新対象)
        wrap.setIntNull(paramIndex, param.getYokukaiSbtCd());   // 抑止解除種別CD
        paramIndex++;
        wrap.setTimestamp(paramIndex, param.getYokukaiMdt());   // 確認決定日時
        paramIndex++;
        wrap.setLongNull(paramIndex, param.getKeihoId());       // 警報ID


        return ps;
    }

}

/*
 * $Log: MultiFlagHistoryReflectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
