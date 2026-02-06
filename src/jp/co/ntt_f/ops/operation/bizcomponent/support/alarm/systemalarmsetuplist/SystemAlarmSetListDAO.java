package jp.co.ntt_f.ops.operation.bizcomponent.support.alarm.systemalarmsetuplist;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//CWK2-0041PT3 追加
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.AlmKidoFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.support.alarm.systemalarmsetuplist.SystemAlarmSetupListBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] システムアラーム設定一覧のデータアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/11 CWK2-0123PT 対応。
 *            2006/07/13 CWK2-0041PT3 対応。
 *            2006/07/19 CWK2-0149FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連 初版
 * @author 2006/07/13 内海 淳 CWK2-0041PT3 対応
 * @author 2006/07/19 内海 淳 CWK2-0149FC 対応
 */
public class SystemAlarmSetListDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmSetListDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
       = MessageHandlerUtil.getMessageHandlingHelper(SystemAlarmSetListDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "システムアラーム設定一覧DAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句1です。
     */
    //CWK2-0149FC 修正開始
    //private static final String HINT1 = DBUtil.createSelHint("INDEX(bil)", "SystemAlarmSetListDAO");
    private static final String HINT1 =
            DBUtil.createSelHint("INDEX(stn E_SITEN_N1) "
                + "INDEX(ken E_EIGYO_N1) "
                + "INDEX(sbn E_SC_N2) "
                + "INDEX(bil E_KIKIBILL_N8) "
                + "INDEX(sis E_SISNKAI_N2) "
                + "INDEX(sog E_SOTIGN_P) "
                + "INDEX(sob E_SOTISBT_P) "
                + "INDEX(kei E_KEIHOU_NAIYO_P) "
                + "INDEX(keisoku E_KEISOKUNAIYO_P) "
                + "INDEX(keis E_KEIHOUSBT_P) "
                + "USE_NL(stn ken sbn bil sis sog sob kei keisoku keis sts sen glv1 glv2 glv3 almkido almkaijyo blrank) "
                + "USE_MERGE(soti)", "SystemAlarmSetListDAO");
    //CWK2-0149FC 修正終了

    //CWK2-0149FC 削除開始
    ///**
    // * ヒント句2です。
    // */
    //private static final String HINT2 = DBUtil.createSelHint("INDEX(A)", "SystemAlarmSetListDAO");
    //CWK2-0149FC 削除終了

    //CWK2-0149FC 追加開始
    /**
     * ヒント句(E_SINCYOKU)です。
     */
    private static final String HINT_SINCYOKU =
            DBUtil.createSelHint("INDEX(E_SINCYOKU E_SINCYOKU_P)", "SystemAlarmSetListDAO");
    //CWK2-0149FC 追加終了

    //CWK2-0149FC 追加開始
    /**
     * ヒント句(E_MULTIPURP_CODE)です。
     */
    private static final String HINT_MULTIPURP_CODE =
            DBUtil.createSelHint("INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_N1)", "SystemAlarmSetListDAO");
    //CWK2-0149FC 追加終了

    //CWK2-0149FC 追加開始
    /**
     * ヒント句(E_SOTI)です。
     */
    private static final String HINT_SOTI =
            DBUtil.createSelHint("INDEX(A E_SOTI_N18 ) INDEX(B E_STFOOR_P) USE_NL(B)", "SystemAlarmSetListDAO");
    //CWK2-0149FC 追加終了

    //CWK2-0149FC 追加開始
    /**
     * ヒント句(E_XFER)です。
     */
    private static final String HINT_XFER =
            DBUtil.createSelHint("INDEX(A E_XFER_N6 ) INDEX(B E_STFOOR_P) USE_NL(B)", "SystemAlarmSetListDAO");
    //CWK2-0149FC 追加終了

    //CWK2-0149FC 追加開始
    /**
     * ヒント句(E_XFERUNIT)です。
     */
    private static final String HINT_XFERUNIT =
            DBUtil.createSelHint(" INDEX(A E_XFERUNIT_N8 ) INDEX(B E_STFOOR_P) USE_NL(B)", "SystemAlarmSetListDAO");
    //CWK2-0149FC 追加終了

    //CWK2-0149FC 追加開始
    /**
     * ヒント句(E_CENTER_DIV)です。
     */
    private static final String HINT_CENTER_DIV =
            DBUtil.createSelHint("INDEX(A E_CENTER_DIV_N5 ) INDEX(B E_STFOOR_P) USE_NL(B)", "SystemAlarmSetListDAO");
    //CWK2-0149FC 追加終了

    //CWK2-0149FC 追加開始
    /**
     * ヒント句(E_KANNIRE)です。
     */
    private static final String HINT_KANNIRE =
            DBUtil.createSelHint("INDEX(A E_KANNIRE_N5 ) INDEX(B E_STFOOR_P) USE_NL(B)", "SystemAlarmSetListDAO");
    //CWK2-0149FC 追加終了

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT" + HINT1
        +    "alm.A_SYS_ALM_RID, "
        +    "alm.A_ALM_NM, "
        +    "alm.A_ALM_KIDO_FLG, "
        +    "almkido.A_ALM_KIDO_FLG A_ALM_KIDO_FLG_EX, "
        +    "almkido.A_ALM_KIDO_NM, "
        +    "almkaijyo.A_ALM_KAIJYO_FLG A_ALM_KAIJYO_FLG_EX, "
        +    "almkaijyo.A_ALM_KAIJYO_NM, "
        +    "alm.A_SINCYOKU_S_CD, "
        +    "sts.A_ST_SINCYOKU_CD A_ST_SINCYOKU_CD_EX, "
        +    "sts.A_ST_SINCYOKU_NM, "
        +    "alm.A_ST_ED_S_FLG, "
        +    "alm.A_SINCYOKU_E_CD, "
        +    "sen.A_EN_SINCYOKU_CD A_EN_SINCYOKU_CD_EX, "
        +    "sen.A_EN_SINCYOKU_NM, "
        +    "alm.A_ST_ED_E_FLG, "
        +    "alm.A_TUCHI_INTVAL, "
        +    "alm.A_ORIKAE_FLG, "
        +    "alm.A_TERM_TUCHI, "
        +    "glv1.A_TSUCHI_CD A_TSUCHI_CD_EX, "
        +    "glv1.A_TSUCHI_NM, "
        +    "alm.A_TUCHI_NM, "
        +    "alm.A_SITEN_CD, "
        +    "stn.A_SITEN_CD A_SITEN_CD_EX, "
        +    "stn.A_SITEN_NM, "
        +    "alm.A_EIGYO_CD, "
        +    "ken.A_EIGYO_CD A_EIGYO_CD_EX, "
        +    "ken.A_EIGYO_NM, "
        +    "alm.A_SC_CD, "
        +    "sbn.A_SC_CD A_SC_CD_EX, "
        +    "sbn.A_SC_NM, "
        +    "alm.A_BILL_ID, "
        +    "bil.A_BILL_ID A_BILL_ID_EX, "
        +    "bil.A_BILL_NM, "
        //CWK2-0041PT3 追加開始
        +    "blrank.A_BLRANK_NM, "
        //CWK2-0041PT3 追加終了
        +    "alm.A_SOTI_ID, "
        +    "soti.A_SOT_NM1, "
        +    "soti.A_SOT_NM2, "
        +    "soti.A_FLOOR_NM, "
        +    "soti.A_FLOOR_CD, "
        +    "soti.A_FLOOR_CD_EX, "
        +    "soti.A_GOKI, "
        +    "alm.A_SOTIGN_CD, "
        +    "sog.A_SOTIGN_CD A_SOTIGN_CD_EX, "
        +    "sog.A_SOTIGN_NM, "
        +    "alm.A_SOTISBT_CD, "
        +    "sob.A_SOTISBT_CD A_SOTISBT_CD_EX, "
        +    "sob.A_SOTISBT_NM, "
        +    "alm.A_SISNKAI_CD, "
        +    "sis.A_SISNKAI_CD A_SISNKAI_CD_EX, "
        +    "sis.A_SISNKAI_NM, "
        +    "alm.A_KEIHOU_CD, "
        +    "kei.A_KEIHOU_CD A_KEIHOU_CD_EX, "
        +    "kei.A_KEIHOU_NM, "
        +    "keisoku.A_KEISOKU_NM, "
        +    "alm.A_KEIHOUSBT_CD, "
        +    "keis.A_KEIHOUSBT_CD A_KEIHOUSBT_CD_EX, "
        +    "keis.A_KEIHOUSBT_NM, "
        +    "alm.A_KEIHO_SIBT_CD, "
        +    "glv2.A_KEIHO_SHIKIBETSU_CD A_KEIHO_SHIKIBETSU_CD_EX, "
        +    "glv2.A_KEIHO_SHIKIBETSU_NM, "
        +    "alm.A_KEIHO_SIST_CD, "
        +    "glv3.A_KEIHO_SHIKIBETSU_SHOSAI_CD, "
        +    "glv3.A_KEIHO_SHIKIBETSU_SHOSAI_NM, "
        +    "alm.A_MUKO_FLG, "
        +    "alm.A_YUKO_FROM_MDT, "
        +    "alm.A_YUKO_END_MDT "
        +  "FROM "
        +    "E_SYSALM alm, "
        +    "E_SITEN stn, "
        +    "E_EIGYO ken, "
        +    "E_SC sbn, "
        +    "E_KIKIBILL bil, "
        +    "E_SISNKAI sis, "
        +    "E_SOTIGN sog, "
        +    "E_SOTISBT sob, "
        +    "E_KEIHOU_NAIYO kei, "
        +    "E_KEISOKUNAIYO keisoku, "
        +    "E_KEIHOUSBT keis, "

        // ２インラインビュー（進捗）開始、終了
        //CWK2-0149FC 修正開始
        //+  "(SELECT "
        +  "(SELECT " + HINT_SINCYOKU
        //CWK2-0149FC 修正終了
        +    "E_SINCYOKU.A_SINCYOKU_CD  A_ST_SINCYOKU_CD, "
        +    "E_SINCYOKU.A_SINCYOKU_NM  A_ST_SINCYOKU_NM "
        +  "FROM "
        +    "E_SINCYOKU "
        +    ") sts, "
        //CWK2-0149FC 修正開始
        //+  "(SELECT "
        +  "(SELECT " + HINT_SINCYOKU
        //CWK2-0149FC 修正終了
        +    "E_SINCYOKU.A_SINCYOKU_CD  A_EN_SINCYOKU_CD, "
        +    "E_SINCYOKU.A_SINCYOKU_NM  A_EN_SINCYOKU_NM "
        +  "FROM "
        +    "E_SINCYOKU "
        +    ") sen, "

        // ５インラインビュー（汎用コードマスタ）glv1-3, almkido, almkaijyo
        //CWK2-0149FC 修正開始
        //+  "(SELECT "
        +  "(SELECT " + HINT_MULTIPURP_CODE
        //CWK2-0149FC 修正終了
        +    "E_MULTIPURP_CODE.A_CODE_PROP A_TSUCHI_CD, "
        +    "E_MULTIPURP_CODE.A_CODE_PROP_NM A_TSUCHI_NM "
        +  "FROM "
        +    "E_MULTIPURP_CODE "
        +  "WHERE "
        +    "E_MULTIPURP_CODE.A_MULTCODE_ID = '" + MultipurpCodeManager.NOTICE_TERMINAL + "') glv1, "
        //CWK2-0149FC 修正開始
        //+  "(SELECT "
        +  "(SELECT " + HINT_MULTIPURP_CODE
        //CWK2-0149FC 修正終了
        +    "E_MULTIPURP_CODE.A_CODE_PROP A_KEIHO_SHIKIBETSU_CD, "
        +    "E_MULTIPURP_CODE.A_CODE_PROP_NM A_KEIHO_SHIKIBETSU_NM "
        +  "FROM "
        +    "E_MULTIPURP_CODE "
        +  "WHERE "
        +    "E_MULTIPURP_CODE.A_MULTCODE_ID = '" + MultipurpCodeManager.ALARM_SBT + "') glv2, "
        //CWK2-0149FC 修正開始
        //+  "(SELECT "
        +  "(SELECT " + HINT_MULTIPURP_CODE
        //CWK2-0149FC 修正終了
        +    "E_MULTIPURP_CODE.A_CODE_PROP A_KEIHO_SHIKIBETSU_SHOSAI_CD, "
        +    "E_MULTIPURP_CODE.A_CODE_PROP_NM A_KEIHO_SHIKIBETSU_SHOSAI_NM "
        +  "FROM "
        +    "E_MULTIPURP_CODE "
        +  "WHERE "
        +    "E_MULTIPURP_CODE.A_MULTCODE_ID = '" + MultipurpCodeManager.ALARM_SBT_DETAIL + "') glv3, "
        //CWK2-0149FC 修正開始
        //+  "(SELECT "
        +  "(SELECT " + HINT_MULTIPURP_CODE
        //CWK2-0149FC 修正終了
        +    "E_MULTIPURP_CODE.A_CODE_PROP A_ALM_KIDO_FLG, "
        +    "E_MULTIPURP_CODE.A_CODE_PROP_NM A_ALM_KIDO_NM "
        +  "FROM "
        +    "E_MULTIPURP_CODE "
        +  "WHERE "
        +    "E_MULTIPURP_CODE.A_MULTCODE_ID = '" + MultipurpCodeManager.SETUP_SBT + "') almkido, "
        //CWK2-0149FC 修正開始
        //+  "(SELECT "
        +  "(SELECT " + HINT_MULTIPURP_CODE
        //CWK2-0149FC 修正終了
        +    "E_MULTIPURP_CODE.A_CODE_PROP A_ALM_KAIJYO_FLG, "
        +    "E_MULTIPURP_CODE.A_CODE_PROP_NM A_ALM_KAIJYO_NM "
        +  "FROM "
        +    "E_MULTIPURP_CODE "
        +  "WHERE "
        +    "E_MULTIPURP_CODE.A_MULTCODE_ID = '" + MultipurpCodeManager.SETUP_SBT + "') almkaijyo, "

        //CWK2-0041PT3 追加開始
        //CWK2-0149FC 修正開始
        //+  "(SELECT "
        +  "(SELECT " + HINT_MULTIPURP_CODE
        //CWK2-0149FC 修正終了
        +    "E_MULTIPURP_CODE.A_CODE_PROP A_BLRANK_CD, "
        +    "E_MULTIPURP_CODE.A_CODE_PROP_NM A_BLRANK_NM "
        +  "FROM "
        +    "E_MULTIPURP_CODE "
        +  "WHERE "
        +    "E_MULTIPURP_CODE.A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "') blrank, "
        //CWK2-0041PT3 追加終了

        //CWK2-0149FC 修正開始
        //+ " (SELECT " + HINT2
        + " (SELECT " + HINT_SOTI
        //CWK2-0149FC 修正終了
        + " A.A_SOTI_ID AS A_SOTI_ID, "
        + " A.A_SOT_NM1 AS A_SOT_NM1, "
        + " A.A_SOT_NM2 AS A_SOT_NM2, "
        + " A.A_GOKI AS A_GOKI, "
        + " A.A_FLOOR_CD AS A_FLOOR_CD, "
        + " B.A_FLOOR_NM AS A_FLOOR_NM, "
        + " B.A_FLOOR_CD AS A_FLOOR_CD_EX "
        + " FROM E_SOTI A, E_STFOOR B "            // 監視装置
        + " WHERE A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        + " AND B.A_FLOOR_CD(+) = A.A_FLOOR_CD "
        + " UNION "
        //CWK2-0149FC 修正開始
        //+ " SELECT " + HINT2
        + " SELECT " + HINT_XFER
        //CWK2-0149FC 修正終了
        + " A.A_XFER_ID AS A_SOTI_ID, "
        + " A.A_XFER_CNM AS A_SOT_NM1, "
        + " A.A_XFER_KNM AS A_SOT_NM2, "
        + " A.A_GOKI AS A_GOKI, "
        + " A.A_FLOOR_CD AS A_FLOOR_CD, "
        + " B.A_FLOOR_NM AS A_FLOOR_NM, "
        + " B.A_FLOOR_CD AS A_FLOOR_CD_EX "
        + " FROM E_XFER A, E_STFOOR B "            // 情報転送装置
        + " WHERE A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        + " AND B.A_FLOOR_CD(+) = A.A_FLOOR_CD "
        + " UNION "
        //CWK2-0149FC 修正開始
        //+ " SELECT " + HINT2
        + " SELECT " + HINT_XFERUNIT
        //CWK2-0149FC 修正終了
        + " A.A_XFERUNIT_ID AS A_SOTI_ID, "
        + " A.A_XFERUNIT_CNM AS A_SOT_NM1, "
        + " A.A_XFERUNIT_KNM AS A_SOT_NM2, "
        + " A.A_GOKI AS A_GOKI, "
        + " A.A_FLOOR_CD AS A_FLOOR_CD, "
        + " B.A_FLOOR_NM AS A_FLOOR_NM, "
        + " B.A_FLOOR_CD AS A_FLOOR_CD_EX "
        + " FROM E_XFERUNIT A, E_STFOOR B "        // 情報転送装置ユニット
        + " WHERE A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        + " AND B.A_FLOOR_CD(+) = A.A_FLOOR_CD "
        + " UNION "
        //CWK2-0149FC 修正開始
        //+ " SELECT " + HINT2
        + " SELECT " + HINT_CENTER_DIV
        //CWK2-0149FC 修正終了
        + " A.A_CENTER_DIV_ID AS A_SOTI_ID, "
        + " A.A_CENTER_DIV_C_NM AS A_SOT_NM1, "
        + " A.A_CENTER_DIV_K_NM AS A_SOT_NM2, "
        + " A.A_GOKI AS A_GOKI, "
        + " A.A_FLOOR_CD AS A_FLOOR_CD, "
        + " B.A_FLOOR_NM AS A_FLOOR_NM, "
        + " B.A_FLOOR_CD AS A_FLOOR_CD_EX "
        + " FROM E_CENTER_DIV A, E_STFOOR B "      // センタ接続装置
        + " WHERE A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        + " AND B.A_FLOOR_CD(+) = A.A_FLOOR_CD "
        + " UNION "
        //CWK2-0149FC 修正開始
        //+ " SELECT " + HINT2
        + " SELECT " + HINT_KANNIRE
        //CWK2-0149FC 修正終了
        + " A.A_KANNIRE_ID AS A_SOTI_ID, "
        + " A.A_KANNIRE_CNM AS A_SOT_NM1, "
        + " A.A_KANNIRE_KNM AS A_SOT_NM2, "
        + " A.A_GOKI AS A_GOKI, "
        + " A.A_FLOOR_CD AS A_FLOOR_CD, "
        + " B.A_FLOOR_NM AS A_FLOOR_NM, "
        + " B.A_FLOOR_CD AS A_FLOOR_CD_EX "
        + " FROM E_KANNIRE A, E_STFOOR B "         // 簡易RE
        + " WHERE A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        + " AND B.A_FLOOR_CD(+) = A.A_FLOOR_CD) soti " // 5インラインビューをUNIONして、soti

        + "WHERE "
        +    "alm.A_TERM_TUCHI = glv1.A_TSUCHI_CD(+) and "
        +    "alm.A_SITEN_CD = stn.A_SITEN_CD(+) and "
        +    "stn.A_GENYOU_FLG(+)  = " + GenyouFlgConstants.FLAG_ON + " and "
        +    "alm.A_EIGYO_CD = ken.A_EIGYO_CD(+) and "
        +    "ken.A_GENYOU_FLG(+)  = " + GenyouFlgConstants.FLAG_ON + " and "
        +    "alm.A_SC_CD = sbn.A_SC_CD(+) and "
        +    "sbn.A_GENYOU_FLG(+)  = " + GenyouFlgConstants.FLAG_ON + " and "
        +    "alm.A_BILL_ID = bil.A_BILL_ID(+) and "
        +    "bil.A_GENYOU_FLG(+)  = " + GenyouFlgConstants.FLAG_ON + " and "
        //CWK2-0041PT3 追加開始
        +    "bil.A_BLRANK_CD = blrank.A_BLRANK_CD(+) and "
        //CWK2-0041PT3 追加終了
        +    "alm.A_SOTI_ID = soti.A_SOTI_ID(+) and "
        +    "alm.A_SOTIGN_CD = sog.A_SOTIGN_CD(+) and "
        +    "alm.A_SOTISBT_CD = sob.A_SOTISBT_CD(+) and "
        +    "alm.A_SISNKAI_CD = sis.A_SISNKAI_CD(+) and "
        +    "sis.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON + " and "
        +    "alm.A_KEIHO_SIBT_CD = glv2.A_KEIHO_SHIKIBETSU_CD(+) and "
        +    "alm.A_KEIHO_SIST_CD = glv3.A_KEIHO_SHIKIBETSU_SHOSAI_CD(+) and "
        +    "alm.A_SINCYOKU_S_CD = sts.A_ST_SINCYOKU_CD(+) and "
        +    "alm.A_SINCYOKU_E_CD = sen.A_EN_SINCYOKU_CD(+) and "
        +    "alm.A_KEIHOU_CD = kei.A_KEIHOU_CD(+) and "
        +    "alm.A_KEIHOU_CD = keisoku.A_KEISOKU_CD(+) and "
        +    "alm.A_KEIHOUSBT_CD = keis.A_KEIHOUSBT_CD(+) and "
        +    "almkido.A_ALM_KIDO_FLG(+) = alm.A_ALM_KIDO_FLG and "
        +    "almkaijyo.A_ALM_KAIJYO_FLG(+) = '" + AlmKidoFlgConstants.FLG_TAIYO + "' "
        +    "ORDER BY alm.A_MUKO_FLG desc, alm.A_SYS_ALM_RID";

    /**
     * <p>[概 要] 検索処理を行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
        throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList list = new ArrayList();
        HashMap record  = null;

        // リクエストを取得
        SystemAlarmSetupListBO req = (SystemAlarmSetupListBO)bo;

        try {
             pstmt = conn.prepareStatement(SELECT_SQL);

            // 検索を実行
            rs = pstmt.executeQuery();

            // 検索結果をBOに格納
            while (rs.next()) {
                record = new HashMap();
                record.put(SystemAlarmSetupListBO.SETLIST_SYS_ALM_ID, rs.getString("A_SYS_ALM_RID"));
                record.put(SystemAlarmSetupListBO.SETLIST_ALM_NM, rs.getString("A_ALM_NM"));
                record.put(SystemAlarmSetupListBO.SETLIST_ALM_KIDO_FLG, rs.getBigDecimal("A_ALM_KIDO_FLG"));

                // A_ALM_KIDO_NM 起動契機
                String aAlmKidoNm = rs.getString("A_ALM_KIDO_NM");
                String aAlmKidoFlgEx = rs.getString("A_ALM_KIDO_FLG_EX");
                String aAlmKidoFlg = rs.getString("A_ALM_KIDO_FLG");
                record.put(SystemAlarmSetupListBO.SETLIST_ALM_KIDO_NM,
                        this.getFullEscapedString(aAlmKidoNm, aAlmKidoFlgEx, aAlmKidoFlg, 1)); // エスケープ値を設定

                // A_ALM_KAIJYO_NM 解除契機（対応進捗）
                String aAlmKaijyoNm = rs.getString("A_ALM_KAIJYO_NM");
                String aAlmKaijyoFlgEx = rs.getString("A_ALM_KAIJYO_FLG_EX");
                String aAlmKaijyoFlg = "" + AlmKidoFlgConstants.FLG_TAIYO;
                record.put(SystemAlarmSetupListBO.SETLIST_ALM_KAIJYO_NM,
                        this.getFullEscapedString(aAlmKaijyoNm, aAlmKaijyoFlgEx, aAlmKaijyoFlg, 1)); // エスケープ値を設定

                record.put(SystemAlarmSetupListBO.SETLIST_SINCYOKU_S_CD, rs.getString("A_SINCYOKU_S_CD"));

                // A_ST_SINCYOKU_NM 起動契機 (対応進捗区分)
                String aStSincyokuNm = rs.getString("A_ST_SINCYOKU_NM");
                String aStSincyokuCdEx = rs.getString("A_ST_SINCYOKU_CD_EX");
                String aStSincyokuCd = rs.getString("A_SINCYOKU_S_CD");
                record.put(SystemAlarmSetupListBO.SETLIST_ST_SINCYOKU_NM,
                        this.getFullEscapedString(aStSincyokuNm, aStSincyokuCdEx, aStSincyokuCd, 1)); // エスケープ値を設定

                record.put(SystemAlarmSetupListBO.SETLIST_ST_ED_S_FLG, rs.getString("A_ST_ED_S_FLG"));
                record.put(SystemAlarmSetupListBO.SETLIST_SINCYOKU_E_CD, rs.getString("A_SINCYOKU_E_CD"));

                // A_EN_SINCYOKU_NM 解除契機 (進捗状況区分終了)
                String aEnSincyokuNm = rs.getString("A_EN_SINCYOKU_NM");
                String aEnSincyokuCdEx = rs.getString("A_EN_SINCYOKU_CD_EX");
                String aEnSincyokuCd = rs.getString("A_SINCYOKU_E_CD");
                record.put(SystemAlarmSetupListBO.SETLIST_EN_SINCYOKU_NM,
                        this.getFullEscapedString(aEnSincyokuNm, aEnSincyokuCdEx, aEnSincyokuCd, 1)); // エスケープ値を設定

                record.put(SystemAlarmSetupListBO.SETLIST_ST_ED_E_FLG, rs.getString("A_ST_ED_E_FLG"));
                record.put(SystemAlarmSetupListBO.SETLIST_TUCHI_INTVAL, rs.getString("A_TUCHI_INTVAL"));
                record.put(SystemAlarmSetupListBO.SETLIST_ORIKAE_FLG, rs.getString("A_ORIKAE_FLG"));
                record.put(SystemAlarmSetupListBO.SETLIST_TERM_TUCHI, rs.getString("A_TERM_TUCHI"));

                // A_TSUCHI_NM 通知端末
                String aTsuchiNm = rs.getString("A_TSUCHI_NM");
                String aTsuchiCdEx = rs.getString("A_TSUCHI_CD_EX");
                String aTsuchiCd = rs.getString("A_TERM_TUCHI");
                record.put(SystemAlarmSetupListBO.SETLIST_TSUCHI_NM,
                        this.getFullEscapedString(aTsuchiNm, aTsuchiCdEx, aTsuchiCd, 1)); // エスケープ値を設定

                record.put(SystemAlarmSetupListBO.SETLIST_TUCHI_NM, rs.getString("A_TUCHI_NM"));
                record.put(SystemAlarmSetupListBO.SETLIST_SITEN_CD, rs.getString("A_SITEN_CD"));
                // エリア
                String aSitenNm = rs.getString("A_SITEN_NM");
                String aSitenCdEx = rs.getString("A_SITEN_CD_EX");
                String aSitenCd = rs.getString("A_SITEN_CD");
                record.put(SystemAlarmSetupListBO.SETLIST_SITEN_NM,
                        this.getFullEscapedString(aSitenNm, aSitenCdEx, aSitenCd, 5)); // エスケープ値を設定
                record.put(SystemAlarmSetupListBO.SETLIST_EIGYO_CD, rs.getString("A_EIGYO_CD"));
                // 県域
                String aEigyoNm = rs.getString("A_EIGYO_NM");
                String aEigyoCdEx = rs.getString("A_EIGYO_CD_EX");
                String aEigyoCd = rs.getString("A_EIGYO_CD");
                record.put(SystemAlarmSetupListBO.SETLIST_EIGYO_NM,
                        this.getFullEscapedString(aEigyoNm, aEigyoCdEx, aEigyoCd, 5)); // エスケープ値を設定

                record.put(SystemAlarmSetupListBO.SETLIST_SC_CD, rs.getString("A_SC_CD"));
                // サービスセンタ
                String aScNm = rs.getString("A_SC_NM");
                String aScCdEx = rs.getString("A_SC_CD_EX");
                String aScCd = rs.getString("A_SC_CD");
                record.put(SystemAlarmSetupListBO.SETLIST_SC_NM,
                        this.getFullEscapedString(aScNm, aScCdEx, aScCd, 10)); // エスケープ値を設定

                record.put(SystemAlarmSetupListBO.SETLIST_BILL_ID, rs.getString("A_BILL_ID"));
                // ビル
                //CWK2-0041PT3 修正開始
                //String aBillNm = rs.getString("A_BILL_NM");
                String aBlRankNm = StringUtil.ltrim(rs.getString("A_BLRANK_NM"));
                String aBillNm = rs.getString("A_BILL_NM");
                if (aBlRankNm != null) {
                    aBillNm = aBlRankNm.concat(aBillNm);
                }
                //CWK2-0041PT3 修正終了
                String aBillCdEx = rs.getString("A_BILL_ID_EX");
                String aBillCd = rs.getString("A_BILL_ID");
                record.put(SystemAlarmSetupListBO.SETLIST_BILL_NM,
                        this.getFullEscapedString(aBillNm, aBillCdEx, aBillCd, 12)); // エスケープ値を設定

                record.put(SystemAlarmSetupListBO.SETLIST_SOTI_ID, rs.getString("A_SOTI_ID"));
                // A_SOT_NM1
                String aSotNm1 = rs.getString("A_SOT_NM1");
                String aFloorCdEx = rs.getString("A_FLOOR_CD_EX");
                String aFloorCd = rs.getString("A_FLOOR_CD");
                record.put(SystemAlarmSetupListBO.SETLIST_SOT_NM1,
                        this.getFullEscapedString(aSotNm1, aFloorCdEx, aFloorCd, 1)); // エスケープ値を設定
                // A_SOT_NM2
                String aSotNm2 = rs.getString("A_SOT_NM2");
                record.put(SystemAlarmSetupListBO.SETLIST_SOT_NM2,
                        this.getFullEscapedString(aSotNm2, aFloorCdEx, aFloorCd, 1)); // エスケープ値を設定
                // A_GOKI
                String aGoki = rs.getString("A_GOKI");
                record.put(SystemAlarmSetupListBO.SETLIST_GOKI,
                        this.getFullEscapedString(aGoki, aFloorCdEx, aFloorCd, 1)); // エスケープ値を設定

                record.put(SystemAlarmSetupListBO.SETLIST_FLOOR_CD, rs.getString("A_FLOOR_CD"));

                // A_FLOOR_NM
                String aFloorNm = rs.getString("A_FLOOR_NM");
                record.put(SystemAlarmSetupListBO.SETLIST_FLOOR_NM,
                        this.getFullEscapedString(aFloorNm, aFloorCdEx, aFloorCd, 1)); // エスケープ値を設定

                record.put(SystemAlarmSetupListBO.SETLIST_SOTIGN_CD, rs.getString("A_SOTIGN_CD"));
                // A_SOTIGN_NM
                String aSotignNm = rs.getString("A_SOTIGN_NM");
                String aSotignCdEx = rs.getString("A_SOTIGN_CD_EX");
                String aSotignCd = rs.getString("A_SOTIGN_CD");
                record.put(SystemAlarmSetupListBO.SETLIST_SOTIGN_NM,
                        this.getFullEscapedString(aSotignNm, aSotignCdEx, aSotignCd, 1)); // エスケープ値を設定

                record.put(SystemAlarmSetupListBO.SETLIST_SOTISBT_CD, rs.getString("A_SOTISBT_CD"));
                // A_SOTISBT_NM
                String aSotisbtNm = rs.getString("A_SOTISBT_NM");
                String aSotisbtCdEx = rs.getString("A_SOTISBT_CD_EX");
                String aSotisbtCd = rs.getString("A_SOTISBT_CD");
                record.put(SystemAlarmSetupListBO.SETLIST_SOTISBT_NM,
                        this.getFullEscapedString(aSotisbtNm, aSotisbtCdEx, aSotisbtCd, 1)); // エスケープ値を設定

                record.put(SystemAlarmSetupListBO.SETLIST_SISNKAI_CD, rs.getString("A_SISNKAI_CD"));
                // A_SISNKAI_NM
                String aSisnkaiNm = rs.getString("A_SISNKAI_NM");
                String aSisnkaiCdEx = rs.getString("A_SISNKAI_CD_EX");
                String aSisnkaiCd = rs.getString("A_SISNKAI_CD");
                record.put(SystemAlarmSetupListBO.SETLIST_SISNKAI_NM,
                        this.getFullEscapedString(aSisnkaiNm, aSisnkaiCdEx, aSisnkaiCd, 1)); // エスケープ値を設定

                record.put(SystemAlarmSetupListBO.SETLIST_KEIHOU_CD, rs.getString("A_KEIHOU_CD"));
                // A_KEIHOU_NM
                String aKeihouNm = rs.getString("A_KEIHOU_NM");
                String aKeihouCdEx = rs.getString("A_KEIHOU_CD_EX");
                String aKeihouCd = rs.getString("A_KEIHOU_CD");
                record.put(SystemAlarmSetupListBO.SETLIST_KEIHOU_NM,
                        this.getFullEscapedString(aKeihouNm, aKeihouCdEx, aKeihouCd, 1)); // エスケープ値を設定

                record.put(SystemAlarmSetupListBO.SETLIST_A_KEISOKU_NM, rs.getString("A_KEISOKU_NM"));
                record.put(SystemAlarmSetupListBO.SETLIST_KEIHOUSBT_CD, rs.getString("A_KEIHOUSBT_CD"));

                // A_KEIHOUSBT_NM
                String aKeihousbtNm = rs.getString("A_KEIHOUSBT_NM");
                String aKeihousbtCdEx = rs.getString("A_KEIHOUSBT_CD_EX");
                String aKeihousbt = rs.getString("A_KEIHOUSBT_CD");
                record.put(SystemAlarmSetupListBO.SETLIST_KEIHOUSBT_NM,
                        this.getFullEscapedString(aKeihousbtNm, aKeihousbtCdEx, aKeihousbt, 1)); // エスケープ値を設定

                record.put(SystemAlarmSetupListBO.SETLIST_KEIHO_SIBT_CD, rs.getString("A_KEIHO_SIBT_CD"));

                // A_KEIHO_SHIKIBETSU_NM 警報識別
                String aKeihoShikibetsuNm = rs.getString("A_KEIHO_SHIKIBETSU_NM");
                String aKeihoShikibetsuCdEx = rs.getString("A_KEIHO_SHIKIBETSU_CD_EX");
                String aKeihoShikibetsuCd = rs.getString("A_KEIHO_SIBT_CD");
                record.put(SystemAlarmSetupListBO.SETLIST_KEIHO_SHIKIBETSU_NM,
                        this.getFullEscapedString(aKeihoShikibetsuNm, aKeihoShikibetsuCdEx, aKeihoShikibetsuCd, 1)); // エスケープ値を設定

                record.put(SystemAlarmSetupListBO.SETLIST_KEIHO_SIST_CD, rs.getString("A_KEIHO_SIST_CD"));

                // SETLIST_KEIHO_SHIKIBETSU_SHOSAI_NM 警報識別詳細
                String aKeihoShikibetsuShosaiNm = rs.getString("A_KEIHO_SHIKIBETSU_SHOSAI_NM");
                String aKeihoShikibetsuShosaiCdEx = rs.getString("A_KEIHO_SHIKIBETSU_SHOSAI_CD");
                String aKeihoShikibetsuShosaiCd = rs.getString("A_KEIHO_SIST_CD");
                record.put(SystemAlarmSetupListBO.SETLIST_KEIHO_SHIKIBETSU_SHOSAI_NM,
                        this.getFullEscapedString(aKeihoShikibetsuShosaiNm, aKeihoShikibetsuShosaiCdEx, aKeihoShikibetsuShosaiCd, 1)); // エスケープ値を設定

                record.put(SystemAlarmSetupListBO.SETLIST_MUKO_FLG, rs.getString("A_MUKO_FLG"));
                record.put(SystemAlarmSetupListBO.SETLIST_YUKO_FROM_MDT, rs.getString("A_YUKO_FROM_MDT"));
                record.put(SystemAlarmSetupListBO.SETLIST_YUKO_END_MDT, rs.getString("A_YUKO_END_MDT"));
                // 東西OPC区分を追加します。
                record.put(SystemAlarmSetupListBO.SETLIST_OPSSBT_CD, Integer.toString(req.getOpcSbtCd()));

                // リストに検索結果を1件追加します。
                list.add(record);
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
        }
        return list;
    }

    /**
     * <p>[概 要] ヌル文字をハテナまたは全角ハイフンに変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param nm 名称
     * @param flgEx アウターテーブルのコード
     * @param flg コード(アウタージョインキー)
     * @param len 複製回数
     * @return String ハテナまたは全角ハイフン
     */
    private String getFullEscapedString(String nm, String flgEx, String flg, int len) {

        if (nm == null) {
            if (flg != null && flgEx == null) {
                nm = this.generateString("？", len); // 外部結合で取得してNULL
            } else {
                nm = "－"; // 結合で取得したがNULLであった
            }
        }
        return nm;
    }

    /**
     * <p>[概 要] 指定した回数文字を複製します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param moji 文字
     * @param len 複製回数
     * @return String mojiをlenの回数繰り返した文字列
     */
    private String generateString(String moji, int len) {
        StringBuffer buf = new StringBuffer();
        for (int i = 0; i < len; i++) {
            buf.append(moji);
        }
        return buf.toString();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(String userId, Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log: SystemAlarmSetListDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
