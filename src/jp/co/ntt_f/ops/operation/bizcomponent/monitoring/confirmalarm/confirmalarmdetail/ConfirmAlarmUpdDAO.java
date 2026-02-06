package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.confirmalarm.confirmalarmdetail;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmEntryOrUpdInfoGetBO;

/**
 * <p>[概 要] 警報確認更新処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
final class ConfirmAlarmUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報確認更新処理";

    /**
     * 更新用ヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("", "ConfirmAlarmUpdDAO");

    /**
     * ロック用ヒント句です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("", "ConfirmAlarmUpdDAO");

    /**
     * ロック用の SQL 文です。
     */
    private static final String LOCK_SQL =
        "SELECT "
        + HINT_LOCK
        + " A_KAKUNIN_ID "           // 警報確認ＩＤ
        + " FROM "
        + " E_KIKAKU"                // 警報確認En
        + " WHERE A_KAKUNIN_ID = ? " // 警報確認ＩＤ
        + " FOR UPDATE NOWAIT";

    /**
     * 更新用の SQL 文です。
     */
    private static final String UPDATE_SQL =
        "UPDATE "
        + HINT_UPD
        + " E_KIKAKU" // 警報確認En
        + " SET A_KAKUNIN_MDT   = TO_DATE(?,'YYYY/MM/DD HH24:MI:SS')" // 警報確認日時
        + " , A_KAKU_COMP_NM  = ?"                                    // 確認者所属会社名称
        + " , A_KAKU_BUMN_NM  = ?"                                    // 確認者所属部署名称
        + " , A_KAKUNIN_NM    = ?"                                    // 警報確認者名
        + " , A_KEIHOUSBT_NM  = ?"                                    // 警報別名称
        + " , A_TERM_ID       = ?"                                    // 端末ID
        + " , A_USERKBN_CD    = ?"                                    // ユーザ区分
        + " , A_IP_ADDRESS    = ?"                                    // IPアドレス
        + " , A_REC_TIMESTAMP = SYSDATE"                              // レコード更新日時
        + " , A_REC_UPDATE_ID = ?"                                    // レコード更新者
        + " WHERE A_KAKUNIN_ID = ? ";                                 // 警報確認ＩＤ

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public ConfirmAlarmUpdDAO(String newUserId) {

        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するテーブルロック用のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createLockSql(IBusinessObject bo) {
        return LOCK_SQL;
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return UPDATE_SQL;
    }

    /**
     * <p>[概 要] テーブルロック用のSQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        ConfirmAlarmEntryOrUpdInfoGetBO lockBO = (ConfirmAlarmEntryOrUpdInfoGetBO) bo;
        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        psW.setLong(1, lockBO.getConfirmAlarmId()); // 警報確認ID

        return null;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        ConfirmAlarmEntryOrUpdInfoGetBO updateBO = (ConfirmAlarmEntryOrUpdInfoGetBO) bo;
        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        // 更新する情報
        psW.setString  (1, updateBO.getRecTimeStamp());       // レコード更新日時
        psW.setString  (2, updateBO.getCompanyNm());          // 確認者所属会社名称
        psW.setString  (3, updateBO.getBusyoNm());            // 確認者所属部署名称
        psW.setString  (4, updateBO.getPersonalUserName());   // 警報確認者名
        psW.setString  (5, updateBO.getAlarmKindName());      // 警報種別名称
        psW.setString  (6, updateBO.getTermId());             // 端末管理ID
        psW.setInt     (7, updateBO.getUserKbnCd());          // ユーザ区分CD
        psW.setString  (8, updateBO.getIpAddress());          // IPアドレス
        psW.setString  (9, updateBO.getUserId());             // レコード更新者
        psW.setLong    (10, updateBO.getConfirmAlarmId());    // 警報確認ID

        return ps;
    }
}

/*
 * $Log: ConfirmAlarmUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
