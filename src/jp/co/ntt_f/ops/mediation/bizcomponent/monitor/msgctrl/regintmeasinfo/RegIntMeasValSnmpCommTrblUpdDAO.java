package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.regintmeasinfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 定間隔計測値ＳＮＭＰ通信異常更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/29 CWK2-0161 SI3 対応。
 *            2006/3/29 CWK2-0162 SI3 対応。
 *            2006/4/18 CWK2-0023 SP 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/3/29 野崎 啓史 CWK2-0161 SI3 SQL改善
 * @author 2006/3/29 野崎 啓史 CWK2-0162 SI3 SQL改善
 * @author 2006/4/18 野崎 啓史 CWK2-0023 SP 機能改善
 */
final class RegIntMeasValSnmpCommTrblUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasValSnmpCommTrblUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * SELECT のヒント句です。
     */
    // CWK2-0162 SI3 修正開始
//    private static final String HINT_LOCK = DBUtil.createSelHint("",
//    "RegIntMeasValSnmpCommTrblUpdDAO");
    private static final String HINT_LOCK = DBUtil.createSelHint("INDEX(T E_TEIKAN_P)",
    "RegIntMeasValSnmpCommTrblUpdDAO");
    //  CWK2-0162 SI3 修正終了

    /**
     * UPDATE のヒント句です。
     */
    // CWK2-0161 SI3 修正開始
//    private static final String HINT = DBUtil.createUpdHint("",
//                    "RegIntMeasValSnmpCommTrblUpdDAO");
    private static final String HINT = DBUtil.createUpdHint("INDEX(T E_TEIKAN_P)",
    "RegIntMeasValSnmpCommTrblUpdDAO");
    // CWK2-0161 SI3 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasValSnmpCommTrblUpdDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定間隔計測値 SNMP 通信異常更新";

    /**
     * WHERE句です。
     */
    private static final String WHERE =
                     " WHERE"
                     // 定間隔計測値 ID が一致
                     + " T.A_TEIKAN_ID IN"
                     + " ("
                     + " SELECT"
                     // CWK2-0161,0162 SI3 修正開始
                     + " /*+ USE_NL(R T K) INDEX(R E_REQUEST_N6) INDEX(T E_TEIKAN_N1) INDEX(K E_KEISOKU_N3) */"
                     // CWK2-0161,0162 SI3 修正終了
                     + " T.A_TEIKAN_ID"
                     + " FROM"
                     + " E_REQUEST R"              // 要求管理
                     + ", E_TEIKAN T"              // 定間隔計測値
                     + ", E_KEISOKU K"             // 計測
                     + " WHERE"
                     + " R.A_SOTI_ID = ?"          // 監視装置 ID が一致
                     + " AND"
                     + " R.A_YOUKYU_SBT = ?"       // 要求種別 CD 「定間隔計測」
                     + " AND"
                     + " T.A_TEIKAN_KID = R.A_TEIKAN_KID"
                     + " AND"
                     + " T.A_KEISOKU_ERR_CD IN (?, ?)"
                     + " AND"
                     + " K.A_SOTI_ID = T.A_SOTI_ID"
                     + " AND"
                     + " K.A_KEISOKU_CD = T.A_KEISOKU_CD"
                     + " )";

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
                    + " FOR UPDATE";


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
    public RegIntMeasValSnmpCommTrblUpdDAO(String userId) {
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

        RegIntMeasValSnmpCommTrblUpdBO paramBO = (RegIntMeasValSnmpCommTrblUpdBO) bo;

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

        RegIntMeasValSnmpCommTrblUpdBO paramBO = (RegIntMeasValSnmpCommTrblUpdBO)bo;

        ps.setString(paramNum++, paramBO.getSotiId());
        ps.setInt(paramNum++, paramBO.getYoukyuSbt());
        ps.setInt(paramNum++, KeisokuErrCdConstants.INITIAL_VALUE);
        ps.setInt(paramNum++, KeisokuErrCdConstants.NORMAL);
    }
}

/*
 * $Log: RegIntMeasValSnmpCommTrblUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
