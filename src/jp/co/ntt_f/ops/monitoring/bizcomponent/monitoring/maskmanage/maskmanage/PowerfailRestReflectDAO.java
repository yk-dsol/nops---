package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.PowerfailWaitingJudgeFlagConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 停電の復旧をビル状態管理Eに反映するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/03/06 CW22-0075SI 修正 </p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2007/03/06 小西仁志 CW22-0075SI修正
 */
final class PowerfailRestReflectDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailRestReflectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電復旧状態反映クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "PowerfailRestReflectDAO");

    /**
     * 更新用のSQL文です。
     */
    private static final String UPDATE_SQL =
        "UPDATE " + HINT + " E_BLPOS"
        //CW22-0075SI変更行
        //+   " SET A_TIDENMACHI_FLG   = ?"          //  停電待ち判定フラグ
        +   " SET A_TIDENMACHI_FLG   = " + PowerfailWaitingJudgeFlagConstants.NOT_EXEC // 1 停電待ち判定フラグ
        +      ", A_TIDENMSK_POS_FLG = ?"          // 1 停電マスク状態フラグ
        +      ", A_TIDENTM_DT       = NULL"       //   停電タイマ日時 = NULL
        +      ", A_HUDENMSK_DT      = ?"          // 2 復電タイマ日時
        +      ", A_REC_TIMESTAMP    = SYSDATE"    //   レコード更新日時 = システム日時
        +      ", A_REC_UPDATE_ID    = '" + FunctionConstants.MSK_MANAGE_ID + "'"  // レコード更新者 = 機能ID
        + " WHERE A_BILL_ID = ?"                   // 3 ビルID
        +   " AND NOT EXISTS (SELECT ROWID FROM E_KEIHO_KANREN"
        +                    " WHERE E_KEIHO_KANREN.A_BILL_ID = E_BLPOS.A_BILL_ID"
        +                      " AND E_KEIHO_KANREN.A_KEIHOUSBT_CD = "
        +                            KeihouSbtCdConstants.POWER_FAILURE + ")";  // 警報種別CD = "停電"


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailRestReflectDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public PowerfailRestReflectDAO(String newFunctionName, String newUserId) {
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

        // 受け取るのは停電状態更新情報です。
        PowerfailStatBO param = (PowerfailStatBO)bo;
        PreparedStatementWrap wrap = new PreparedStatementWrap(ps);

        //CW22-0075SI変更開始
        //wrap.setIntNull(1, param.getTidenmachiFlg());   // 1 停電待ち判定フラグ
        //wrap.setIntNull(2, param.getTidenmskPosFlg());  // 2 停電マスク状態フラグ
        //wrap.setTimestamp(3, param.getTimerDt());       // 3 復電タイマ日時
        //wrap.setString(4, param.getBillId());           // 4 ビルID
        wrap.setIntNull(1, param.getTidenmskPosFlg());  // 1 停電マスク状態フラグ
        wrap.setTimestamp(2, param.getTimerDt());       // 2 復電タイマ日時
        wrap.setString(3, param.getBillId());           // 3 ビルID
        //CW22-0075SI変更終了

        return ps;
    }

}

/*
 * $Log: PowerfailRestReflectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
