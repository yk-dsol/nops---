package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 複合フラグ判定結果を発生中警報Ｅに反映するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class MultiFlagUdgenAlarmReflectDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MultiFlagUdgenAlarmReflectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "複合フラグ判定結果発生中警報反映クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createUpdHint("", "MultiFlagUdgenAlarmReflectDAO");

    /**
     * 更新用のSQL文です。
     */
    private static final String UPDATE_SQL =
        "UPDATE " + HINT + " E_KEIHO"
        +   " SET A_ENSIKEN_FLG    = ?"         // 1 遠隔試験中フラグ
        +      ", A_HOUDEN_FLG     = ?"         // 2 放電マスク中フラグ
        +      ", A_TIDENMSKC_FLG  = ?"         // 3 停電マスク中フラグ
        +      ", A_KEIHO_MSKC_FLG = ?"         // 4 警報マスク中フラグ
        +      ", A_REC_UPDATE_ID  = '" + FunctionConstants.MSK_MANAGE_ID + "'"  // レコード更新者 = 機能ID
        +      ", A_REC_TIMESTAMP  = SYSDATE"   //   レコード更新日時
        + " WHERE A_KEIHO_ID = ?";   // 5 警報ID


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MultiFlagUdgenAlarmReflectDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public MultiFlagUdgenAlarmReflectDAO(String newFunctionName, String newUserId) {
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
            throws SQLException {

        // 受け取るのは複合フラグ判定情報ワークグループです。
        MultiFlagJudgeInfoGroupBO param = (MultiFlagJudgeInfoGroupBO)bo;
        PreparedStatementWrap wrap = new PreparedStatementWrap(ps);

        wrap.setIntNull(1, param.getEnsikenFlg());       // 1 遠隔試験中フラグ
        wrap.setIntNull(2, param.getHoudenFlg());        // 2 放電マスク中フラグ
        wrap.setIntNull(3, param.getTidenMskcFlg());     // 3 停電マスク中フラグ
        wrap.setIntNull(4, param.getKeihoMskcFlg());     // 4 警報マスク中フラグ
        wrap.setLongNull(5, param.getKeihoId());         // 5 警報ID

        return ps;
    }

}

/*
 * $Log: MultiFlagUdgenAlarmReflectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
