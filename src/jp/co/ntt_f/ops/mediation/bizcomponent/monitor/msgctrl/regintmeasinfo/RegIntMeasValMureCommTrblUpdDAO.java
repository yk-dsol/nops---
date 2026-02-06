package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.regintmeasinfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
// 故障管理ID:0001094 削除行
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
// 故障管理ID:0001094 削除行
//import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 定間隔計測値ＭＵＲＥ通信異常更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/13 CWK2-0298 PT 対応。</p>
 * <p>[履 歴] 2006/04/18 CWK2-0023 SP 対応。</p>
 * <p>[履 歴] 2006/07/21 CWK2-0026 PT3 対応。</p>
 * <p>[履 歴] 2010/02/17 故障管理ID:0001094 対応。</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2005/12/13 藤本 薫 CWK2-0298 PT 故障対応
 * @author 2006/04/18 野崎 啓史 CWK2-0023 SP 機能改善
 * @author 2006/07/21 野崎 啓史 CWK2-0026 PT3 故障対応
 * @author 2010/02/17 原口 雅則 故障管理ID:0001094 故障対応
 */
final class RegIntMeasValMureCommTrblUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasValMureCommTrblUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * SELECT のヒント句です。
     */
    // CWK2-0026PT3 修正開始
    // private static final String HINT_LOCK = DBUtil.createSelHint("",
    private static final String HINT_LOCK = DBUtil.createSelHint("INDEX(T E_TEIKAN_P)",
    // CWK2-0026PT3 修正終了
    "RegIntMeasValMureCommTrblUpdDAO");

    /**
     * UPDATE のヒント句です。
     */
    // CWK2-0026PT3 修正開始
    // private static final String HINT = DBUtil.createUpdHint("",
    private static final String HINT = DBUtil.createUpdHint("INDEX(T E_TEIKAN_P)",
    // CWK2-0026PT3 修正終了
    "RegIntMeasValMureCommTrblUpdDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    // 故障管理ID:0001094 削除開始
    //private static final MessageHandlingHelper MHH = MessageHandlerUtil
    //                .getMessageHandlingHelper(RegIntMeasValMureCommTrblUpdDAO.class);
    // 故障管理ID:0001094 削除終了

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定間隔計測値 MURE 通信異常更新";

    /**
     * WHERE 句です。
     */
    private static final String WHERE =
                     " WHERE"
                     // 定間隔計測値 ID が一致
                     + " T.A_TEIKAN_ID IN"
                     + " ("
                     + " SELECT"
                     // CWK2-0026PT3 修正開始
                     // + " /*+ INDEX(R E_REQUEST_N2) INDEX(T E_TEIKAN_N4) INDEX(K E_KEISOKU_N3) */"
                     + " /*+ ORDERED USE_NL(R T K) INDEX(X E_XFER_N4) INDEX(R E_REQUEST_N2)"
                     + " INDEX(T E_TEIKAN_N1) INDEX(K E_KEISOKU_N3) */"
                     // CWK2-0026PT3 修正終了
                     + " T.A_TEIKAN_ID"
                     + " FROM"
                     + " E_XFER X"                  // 情報転送装置
                     + ", E_REQUEST R"              // 要求管理
                     + ", E_TEIKAN T"               // 定間隔計測値
                     + ", E_KEISOKU K"              // 計測
                     + " WHERE"
                     + " X.A_CENTER_DIV_ID = ?"     // センタ接続装置 ID が一致
                     + " AND"
                     + " X.A_GENYOU_FLG = ?"        // 現用フラグ 「現用」
                     + " AND"
                     + " R.A_XFER_ID = X.A_XFER_ID"
                     + " AND"
                     + " R.A_YOUKYU_SBT = ?"        // 要求種別 CD 「定間隔計測」
                     + " AND"
                     + " T.A_TEIKAN_KID = R.A_TEIKAN_KID"
                     // CWK2-0026PT3 削除開始
                     // + " AND"
                     // + " T.A_KEISOKU_ERR_CD IN (?, ?)"
                     // CWK2-0026PT3 削除終了
                     + " AND"
                     + " K.A_SOTI_ID = T.A_SOTI_ID"
                     + " AND"
                     + " K.A_KEISOKU_CD = T.A_KEISOKU_CD"
                     // CWK2-0026PT3 追加開始
                     + " AND"
                     + "(T.A_KEISOKU_ERR_CD  = ?"
                     + " OR"
                     + " T.A_KEISOKU_ERR_CD  = ?)"
                     // CWK2-0026PT3 追加終了
                     + ")";


     /**
     * テーブルロック用の SQL です。
     */
    private static final String LOCK_SQL = "SELECT "
                    + HINT_LOCK
                    + " A_TEIKAN_ID"
                    + " FROM"
                    + " E_TEIKAN T"               // 定間隔計測値
                    + WHERE
                    // CWK2-0023 SP 修正行
                    // + " FOR UPDATE NOWAIT";
                    // 故障管理ID：0001094 修正行
                    //+ " FOR UPDATE";
                    + " FOR UPDATE NOWAIT";

    /**
     * SQL です。
     */
    private static final String SQL = "UPDATE "
                    + HINT
                    + " E_TEIKAN T"               // 定間隔計測値
                    + " SET"
                    + " T.A_KEISOKU_ERR_CD = ?"   // 計測値エラーコード
                    + ", T.A_REC_UPDATE_ID = ?"   // レコード更新者を設定
                    + ", T.A_REC_TIMESTAMP = SYSDATE" // レコード更新日時を設定
                    + WHERE;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public RegIntMeasValMureCommTrblUpdDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するテーブルロック用の SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行する SQL
     */
    protected String createLockSql(IBusinessObject bo) {
        return LOCK_SQL;
    }

    /**
     * <p>[概 要] テーブルロック用の SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        setConditionParameter(ps, bo, 1);

        return ps;
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        RegIntMeasValMureCommTrblUpdBO paramBO = (RegIntMeasValMureCommTrblUpdBO) bo;

        int paramNum = 1;
        ps.setInt(paramNum++, paramBO.getKeisokuErrCd());
        ps.setString(paramNum++, paramBO.getRecUpdateId());
        setConditionParameter(ps, bo, paramNum);

        return ps;
    }

    /**
     * <p>[概 要] SQL の WHERE 句のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @param paramNum パラメータのインデックス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void setConditionParameter(PreparedStatement ps, IBusinessObject bo,
                                               int paramNum) throws SQLException {

        RegIntMeasValMureCommTrblUpdBO paramBO = (RegIntMeasValMureCommTrblUpdBO)bo;

        ps.setString(paramNum++, paramBO.getCenterDivId());
        ps.setInt(paramNum++, paramBO.getGenyouFlg());
        ps.setInt(paramNum++, paramBO.getYoukyuSbt());
        ps.setInt(paramNum++, KeisokuErrCdConstants.INITIAL_VALUE);
        ps.setInt(paramNum++, KeisokuErrCdConstants.NORMAL);
    }
}

/*
 * $Log: RegIntMeasValMureCommTrblUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
