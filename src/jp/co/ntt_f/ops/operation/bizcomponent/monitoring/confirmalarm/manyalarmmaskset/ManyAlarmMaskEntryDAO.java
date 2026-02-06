package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.confirmalarm.manyalarmmaskset;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ManyAlarmMaskBO;

/**
 * <p>[概 要] 多発警報設定登録処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
final class ManyAlarmMaskEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "多発警報設定登録処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "ManyAlarmMaskInsDAO");

    /**
     * 登録用の SQL 文です。
     */
    private static final String INSERT_SQL =
        "INSERT "
        + HINT
        + " INTO E_CHATTERING"        // 多発警報設定
        + " ("
            + " A_CHATTERING_ID"      // 多発警報ＩＤ
            + " ,A_CHATT_SET_MDT"     // 設定日時
            + " ,A_KEIHOU_CD"         // 警報内容ＣＤ
            + " ,A_KEIHOU_NM"         // 警報内容名称
            + " ,A_KEIHOUSBT_CD"      // 警報種別ＣＤ
            + " ,A_KEIHO_SIBT_CD"     // 警報識別ＣＤ
            + " ,A_KEIHO_SIST_CD"     // 警報識別詳細ＣＤ
            + " ,A_SOTI_ID"           // 監視装置ＩＤ
            + " ,A_TERM_ID"           // 端末管理ＩＤ
            + " ,A_GEN_ID"            // 発生警報ＩＤ
            + " ,A_SETTEI_COMP_NM"    // 設定者会社名称
            + " ,A_SETTEI_BUMN_NM"    // 設定者部署名称
            + " ,A_SETTEI_NM"         // 設定者名称
            + " ,A_REC_TIMESTAMP"     // レコード更新日時
            + " ,A_REC_UPDATE_ID)"    // レコード更新者
        + " VALUES"
        + " ("
            + "  ?"
            + " ,TO_DATE(?,'YYYY/MM/DD HH24:MI:SS')"
            + " ,?"
            + " ,?"
            + " ,?"
            + " ,?"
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
    public ManyAlarmMaskEntryDAO(String newUserId) {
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

        // 登録する情報です。
        ManyAlarmMaskBO entryBO = (ManyAlarmMaskBO) bo;

        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        psW.setLong    (1, entryBO.getChatteringID());           // 多発警報設定ＩＤ
        psW.setString  (2, entryBO.getSysDate());                // 設定日時
        psW.setInt     (3, entryBO.getAlarmContentCD());         // 警報内容ＣＤ
        psW.setString  (4, entryBO.getAlarmContentNM());         // 警報内容名称
        psW.setInt     (5, entryBO.getAlarmKindCD());            // 警報種別ＣＤ
        psW.setInt     (6, entryBO.getAlarmJudgeCD());           // 警報識別ＣＤ
        psW.setInt     (7, entryBO.getAlarmJudgeDetailCD());     // 警報識別詳細ＣＤ
        psW.setString  (8, entryBO.getMonitorEquipID());         // 監視装置ＩＤ
        psW.setString  (9, entryBO.getTermId());                 // 端末管理ＩＤ
        psW.setLong    (10, entryBO.getGenID());                 // 発生警報ＩＤ
        psW.setString  (11, entryBO.getCompanyNm());             // 設定者会社名称
        psW.setString  (12, entryBO.getBusyoNm());               // 設定者部署名称
        psW.setString  (13, entryBO.getPersonalUserName());      // 設定者名称
        psW.setString  (14, entryBO.getUserId());                // レコード更新者

        return ps;
    }

}

/*
 * $Log: ManyAlarmMaskEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
