package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.confirmalarm.confirmalarmdetail;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmEntryOrUpdInfoGetBO;

/**
 * <p>[概 要] 警報確認登録処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
final class ConfirmAlarmEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報確認登録処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "ConfirmAlarmEntryDAO");

    /**
     * 登録用の SQL 文です。
     */
    private static final String INSERT_SQL =
        "INSERT "
        + HINT
        + " INTO E_KIKAKU"            // 警報確認En
        + " ("
            + " A_KAKUNIN_ID"         // 警報確認ID
            + " ,A_KEIHO_ID"          // 警報ID
            + " ,A_KAKUNIN_FLG"       // 確認フラグ
            + " ,A_KAKUNIN_MDT"       // 警報確認日時
            + " ,A_KAKU_COMP_NM"      // 確認者所属会社名称
            + " ,A_KAKU_BUMN_NM"      // 確認者所属部署名称
            + " ,A_KAKUNIN_NM"        // 警報確認者名
            + " ,A_KEIHOUSBT_NM"      // 警報種別名称
            + " ,A_TERM_ID"           // 端末管理ID
            + " ,A_USERKBN_CD"        // ユーザ区分
            + " ,A_IP_ADDRESS"        // IPアドレス
            + " ,A_REC_TIMESTAMP"     // レコード更新日時
            + " ,A_REC_UPDATE_ID)"    // レコード更新者
        + " VALUES"
        + " ("
            + "  ?"
            + " ,?"
            + " ,1"
            + " ,TO_DATE(?,'YYYY/MM/DD HH24:MI:SS')"
            + " ,?"
            + " ,?"
            + " ,?"
            + " ,?"
            + " ,?"
            + " ,?"
            + " ,?"
            + " ,SYSDATE"
            + " ,?)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public ConfirmAlarmEntryDAO(String newUserId) {

        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return INSERT_SQL;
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

        // 登録する情報
        ConfirmAlarmEntryOrUpdInfoGetBO entryBO = (ConfirmAlarmEntryOrUpdInfoGetBO) bo;

        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        psW.setLong    (1, entryBO.getConfirmAlarmId());         // 警報確認ID
        psW.setLong    (2, entryBO.getAlarmId());                // 警報ID
        psW.setString  (3, entryBO.getRecTimeStamp());           // 警報確認日時
        psW.setString  (4, entryBO.getCompanyNm());              // 確認者所属会社名称
        psW.setString  (5, entryBO.getBusyoNm());                // 確認者所属部署名称
        psW.setString  (6, entryBO.getPersonalUserName());       // 警報確認者名称
        psW.setString  (7, entryBO.getAlarmKindName());          // 警報種別名称
        psW.setString  (8, entryBO.getTermId());                 // 端末管理ID
        psW.setInt     (9, entryBO.getUserKbnCd());              // ユーザ区分CD
        psW.setString  (10, entryBO.getIpAddress());             // IPアドレス
        psW.setString  (11, entryBO.getUserId());                // レコード更新者

        return ps;
    }

}

/*
 * $Log: ConfirmAlarmEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
