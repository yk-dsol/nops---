package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.search;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 対応分類・アラーム・有効性判定パターン2検索DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/01 CW32-0421SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/28 平山　剛士 初版
 * @author 2008/04/01 平山  剛士 CW32-0421SI修正
 */

public class OpeFstActSptListSrchYukoChkPtn2DAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListSrchYukoChkPtn2DAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応分類・有効性判定パターン2検索DAO";

    /**
     * プログラム名です。
     */
    private static final String PROGRAM_NAME = "OpeFstActSptListSrchYukoChkPtn2DAO";

    /**
     * ヒント句（地気（計測種別）En用）です。
     */
    private static final String HINT_TMP_CHIKI_KEISOKU =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_SOTI E_SOTI_N2)"
        + " INDEX(E_CHIKI E_CHIKI_N2)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_SOTI E_CHIKI E_SISNKAI)";

    /**
     * ヒント句（計測（上限）En用）です。
     */
    private static final String HINT_TMP_KEISOKU_UP =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_SOTI E_SOTI_N2)"
        + " INDEX(E_KEISOKU E_KEISOKU_N3)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_SOTI E_KEISOKU E_SISNKAI)";

    /**
     * ヒント句（計測（下限）En用）です。
     */
    private static final String HINT_TMP_KEISOKU_DN =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_SOTI E_SOTI_N2)"
        + " INDEX(E_KEISOKU E_KEISOKU_N3)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_SOTI E_KEISOKU E_SISNKAI)";

    /**
     * ヒント句（地気（時間しきい値1）En用）です。
     */
    private static final String HINT_TMP_CHIKI_TIME1 =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_SOTI E_SOTI_N2)"
        + " INDEX(E_CHIKI E_CHIKI_N2)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_SOTI E_CHIKI E_SISNKAI)";

    /**
     * ヒント句（地気（時間しきい値2）En用）です。
     */
    private static final String HINT_TMP_CHIKI_TIME2 =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_SOTI E_SOTI_N2)"
        + " INDEX(E_CHIKI E_CHIKI_N2)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_SOTI E_CHIKI E_SISNKAI)";

    /**
     * ヒント句（マクロEn用）です。
     */
    private static final String HINT_TMP_MACRO =
        "LEADING(E_KIKIBILL)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_SOTI E_SOTI_N2)"
        + " INDEX(E_MACRO_KEIHO E_MACRO_KEIHO_N1)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)"
        + " USE_NL(E_SOTI E_MACRO_KEIHO E_SISNKAI)";

    /**
     * ヒント句（地気（計測種別）En用）の作成です。
     */
    private static final String HINT_CHIKI_KEISOKU =
        DBUtil.createSelHint(HINT_TMP_CHIKI_KEISOKU, PROGRAM_NAME);

    /**
     * ヒント句（計測（上限）En用）の作成です。
     */
    private static final String HINT_KEISOKU_UP =
        DBUtil.createSelHint(HINT_TMP_KEISOKU_UP, PROGRAM_NAME);

    /**
     * ヒント句（計測（下限）En用）の作成です。
     */
    private static final String HINT_KEISOKU_DN =
        DBUtil.createSelHint(HINT_TMP_KEISOKU_DN, PROGRAM_NAME);

    /**
     * ヒント句（地気（時間しきい値1）En用）の作成です。
     */
    private static final String HINT_CHIKI_TIME1 =
        DBUtil.createSelHint(HINT_TMP_CHIKI_TIME1, PROGRAM_NAME);
    /**
     * ヒント句（地気（時間しきい値2）En用）の作成です。
     */
    private static final String HINT_CHIKI_TIME2 =
        DBUtil.createSelHint(HINT_TMP_CHIKI_TIME2, PROGRAM_NAME);
    /**
     * ヒント句（マクロEn用）の作成です。
     */
    private static final String HINT_MACRO =
        DBUtil.createSelHint(HINT_TMP_MACRO, PROGRAM_NAME);

    // CW32-0421 SI修正開始
    /**
     * ヒント句の作成です。
     */
    private static final String HINT_PGNAME =
        DBUtil.createSelHint("", PROGRAM_NAME);
    // CW32-0421 SI修正終了

    /**
     * 地気（計測種別）En用のSQL文です。
     */
    private static final String SELECT_SQL_CHIKI_KEISOKU =
        " SELECT "
        + HINT_CHIKI_KEISOKU
        // CW32-0421 SI修正開始
        // + " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
        + " E_KIKIBILL.A_BILL_ID"
        // CW32-0421 SI修正終了
        + " FROM"
        + " E_SOTI,"
        + " E_KIKIBILL,"
        + " E_CHIKI,"
        + " E_SISNKAI"
        + " WHERE"
        + " E_KIKIBILL.A_BILL_ID = ?"
        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
        + " AND E_SOTI.A_GENYOU_FLG = 1"
        + " AND E_CHIKI.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        + " AND E_CHIKI.A_KEIHOUSBT_CD = ?";

    /**
     * 計測（上限）En用のSQL文です。
     */
    private static final String SELECT_SQL_KEISOKU_UP =
        " SELECT "
        + HINT_KEISOKU_UP
        // CW32-0421 SI修正開始
        // + " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
        + " E_KIKIBILL.A_BILL_ID"
        // CW32-0421 SI修正終了
        + " FROM"
        + " E_SOTI,"
        + " E_KIKIBILL,"
        + " E_KEISOKU,"
        + " E_SISNKAI"
        + " WHERE"
        + " E_KIKIBILL.A_BILL_ID = ?"
        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
        + " AND E_SOTI.A_GENYOU_FLG = 1"
        + " AND E_KEISOKU.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        + " AND (E_KEISOKU.A_KN_UP_FLG = 1 AND E_KEISOKU.A_KN_UP_KHSBT_CD = ?)";

    /**
     * 計測（下限）En用のSQL文です。
     */
    private static final String SELECT_SQL_KEISOKU_DN =
        " SELECT "
        + HINT_KEISOKU_DN
        // CW32-0421 SI修正開始
        // + " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
        + " E_KIKIBILL.A_BILL_ID"
        // CW32-0421 SI修正終了
        + " FROM"
        + " E_SOTI,"
        + " E_KIKIBILL,"
        + " E_KEISOKU,"
        + " E_SISNKAI"
        + " WHERE"
        + " E_KIKIBILL.A_BILL_ID = ?"
        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
        + " AND E_SOTI.A_GENYOU_FLG = 1"
        + " AND E_KEISOKU.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        + " AND (E_KEISOKU.A_KN_DN_FLG = 1 AND E_KEISOKU.A_KN_DN_KHSBT_CD = ?)";

    /**
     * 地気（時間しきい値1）En用のSQL文です。
     */
    private static final String SELECT_SQL_CHIKI_TIME1 =
        " SELECT "
        + HINT_CHIKI_TIME1
        // CW32-0421 SI修正開始
        // + " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
        + " E_KIKIBILL.A_BILL_ID"
        // CW32-0421 SI修正終了
        + " FROM"
        + " E_SOTI,"
        + " E_KIKIBILL,"
        + " E_CHIKI,"
        + " E_SISNKAI"
        + " WHERE"
        + " E_KIKIBILL.A_BILL_ID = ?"
        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
        + " AND E_SOTI.A_GENYOU_FLG = 1"
        + " AND E_CHIKI.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        + " AND (E_CHIKI.A_TM1_FLG = 1 AND E_CHIKI.A_TM1_KHSBT_CD = ?)";

    /**
     * 地気（時間しきい値2）En用のSQL文です。
     */
    private static final String SELECT_SQL_CHIKI_TIME2 =
        " SELECT "
        + HINT_CHIKI_TIME2
        // CW32-0421 SI修正開始
        // + " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
        + " E_KIKIBILL.A_BILL_ID"
        // CW32-0421 SI修正終了
        + " FROM"
        + " E_SOTI,"
        + " E_KIKIBILL,"
        + " E_CHIKI,"
        + " E_SISNKAI"
        + " WHERE"
        + " E_KIKIBILL.A_BILL_ID = ?"
        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
        + " AND E_SOTI.A_GENYOU_FLG = 1"
        + " AND E_CHIKI.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        + " AND (E_CHIKI.A_TM2_FLG = 1 AND E_CHIKI.A_TM2_KHSBT_CD = ?)";

    /**
     * マクロEn用のSQL文です。
     */
    private static final String SELECT_SQL_MACRO =
        " SELECT "
        + HINT_MACRO
        // CW32-0421 SI修正開始
        // + " COUNT(E_KIKIBILL.A_BILL_ID) AS COUNT"
        + " E_KIKIBILL.A_BILL_ID"
        // CW32-0421 SI修正終了
        + " FROM"
        + " E_SOTI,"
        + " E_KIKIBILL,"
        + " E_MACRO_KEIHO,"
        + " E_SISNKAI"
        + " WHERE"
        + " E_KIKIBILL.A_BILL_ID = ?"
        + " AND E_KIKIBILL.A_GENYOU_FLG = 1"
        + " AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID"
        + " AND E_SOTI.A_GENYOU_FLG = 1"
        + " AND E_MACRO_KEIHO.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        + " AND E_MACRO_KEIHO.A_KEIHOUSBT_CD = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public OpeFstActSptListSrchYukoChkPtn2DAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        // 有効性判定チェック要求BO
        OpeFstActSptListSrchYukoChkReqBO paramBO = (OpeFstActSptListSrchYukoChkReqBO) bo;
        // 初期重複部分をバッファに格納する
        StringBuffer sbChikiKeisoku = new StringBuffer(SELECT_SQL_CHIKI_KEISOKU); // 地気（計測種別）用
        StringBuffer sbKeisokuUp    = new StringBuffer(SELECT_SQL_KEISOKU_UP);    // 計測（上限）用
        StringBuffer sbKeisokuDn    = new StringBuffer(SELECT_SQL_KEISOKU_DN);    // 計測（下限）用
        StringBuffer sbChikiTime1   = new StringBuffer(SELECT_SQL_CHIKI_TIME1);   // 地気（時間しきい値1）用
        StringBuffer sbChikiTime2   = new StringBuffer(SELECT_SQL_CHIKI_TIME2);   // 地気（時間しきい値2）用
        StringBuffer sbMacro        = new StringBuffer(SELECT_SQL_MACRO);         // マクロ用
        StringBuffer sbAll          = new StringBuffer();                         // 全てをUNIONするSQL編集用

        // ================================
        // 地気（計測種別）のSQL組立て
        // ================================
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            sbChikiKeisoku.append(" AND E_SOTI.A_SOTI_ID = ?");
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sbChikiKeisoku.append(" AND E_SOTI.A_SOTIGN_CD = ?");
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sbChikiKeisoku.append(" AND E_SOTI.A_SOTISBT_CD = ?");
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sbChikiKeisoku.append(" AND E_SOTI.A_SISNKAI_CD = ?");
        }
        sbChikiKeisoku.append(" AND E_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD");
        sbChikiKeisoku.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
        sbChikiKeisoku.append(" AND E_SISNKAI.A_GYK_FLG = 0");

        // ================================
        // 計測（上限）のSQL組立て
        // ================================
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            sbKeisokuUp.append(" AND E_SOTI.A_SOTI_ID = ?");
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sbKeisokuUp.append(" AND E_SOTI.A_SOTIGN_CD = ?");
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sbKeisokuUp.append(" AND E_SOTI.A_SOTISBT_CD = ?");
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sbKeisokuUp.append(" AND E_SOTI.A_SISNKAI_CD = ?");
        }
        sbKeisokuUp.append(" AND E_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD");
        sbKeisokuUp.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
        sbKeisokuUp.append(" AND E_SISNKAI.A_GYK_FLG = 0");
        // ================================
        // 計測（下限）のSQL組立て
        // ================================
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            sbKeisokuDn.append(" AND E_SOTI.A_SOTI_ID = ?");
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sbKeisokuDn.append(" AND E_SOTI.A_SOTIGN_CD = ?");
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sbKeisokuDn.append(" AND E_SOTI.A_SOTISBT_CD = ?");
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sbKeisokuDn.append(" AND E_SOTI.A_SISNKAI_CD = ?");
        }
        sbKeisokuDn.append(" AND E_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD");
        sbKeisokuDn.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
        sbKeisokuDn.append(" AND E_SISNKAI.A_GYK_FLG = 0");
        // ================================
        // 地気（時間しきい値1）のSQL組立て
        // ================================
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            sbChikiTime1.append(" AND E_SOTI.A_SOTI_ID = ?");
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sbChikiTime1.append(" AND E_SOTI.A_SOTIGN_CD = ?");
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sbChikiTime1.append(" AND E_SOTI.A_SOTISBT_CD = ?");
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sbChikiTime1.append(" AND E_SOTI.A_SISNKAI_CD = ?");
        }
        sbChikiTime1.append(" AND E_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD");
        sbChikiTime1.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
        sbChikiTime1.append(" AND E_SISNKAI.A_GYK_FLG = 0");
        // ================================
        // 地気（時間しきい値2）のSQL組立て
        // ================================
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            sbChikiTime2.append(" AND E_SOTI.A_SOTI_ID = ?");
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sbChikiTime2.append(" AND E_SOTI.A_SOTIGN_CD = ?");
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sbChikiTime2.append(" AND E_SOTI.A_SOTISBT_CD = ?");
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sbChikiTime2.append(" AND E_SOTI.A_SISNKAI_CD = ?");
        }
        sbChikiTime2.append(" AND E_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD");
        sbChikiTime2.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
        sbChikiTime2.append(" AND E_SISNKAI.A_GYK_FLG = 0");
        // ================================
        // マクロのSQL組立て
        // ================================
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            sbMacro.append(" AND E_SOTI.A_SOTI_ID = ?");
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sbMacro.append(" AND E_SOTI.A_SOTIGN_CD = ?");
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sbMacro.append(" AND E_SOTI.A_SOTISBT_CD = ?");
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sbMacro.append(" AND E_SOTI.A_SISNKAI_CD = ?");
        }
        sbMacro.append(" AND E_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD");
        sbMacro.append(" AND E_SISNKAI.A_GENYOU_FLG = 1");
        sbMacro.append(" AND E_SISNKAI.A_GYK_FLG = 0");
        // ================================
        // 全体のSQL組立て
        // ================================
        // CW32-0421 SI修正開始
        sbAll.append(" SELECT ");
        sbAll.append(HINT_PGNAME);
        sbAll.append(" COUNT(A_BILL_ID) AS COUNT");
        sbAll.append(" FROM");
        sbAll.append(" ( ");
        // CW32-0421 SI修正終了
        sbAll.append(sbChikiKeisoku);
        sbAll.append(" UNION ALL ");
        sbAll.append(sbKeisokuUp);
        sbAll.append(" UNION ALL ");
        sbAll.append(sbKeisokuDn);
        sbAll.append(" UNION ALL ");
        sbAll.append(sbChikiTime1);
        sbAll.append(" UNION ALL ");
        sbAll.append(sbChikiTime2);
        sbAll.append(" UNION ALL ");
        sbAll.append(sbMacro);
        // CW32-0421 SI修正開始
        sbAll.append(" ) ");
        // CW32-0421 SI修正終了

        return sbAll.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
        throws SQLException {

        // 有効性判定チェック要求BO
        OpeFstActSptListSrchYukoChkReqBO paramBO = (OpeFstActSptListSrchYukoChkReqBO) bo;
        // バインドパラメータのカウント用
        int paramIndex = 1;
        // ================================
        // 地気（計測種別）
        // ================================
        ps.setString(paramIndex++, paramBO.getBillIdw());           // ビルID
        ps.setInt(paramIndex++, paramBO.getKeihousbtCd());          // 警報種別CD
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            ps.setString(paramIndex++, paramBO.getSotiIdw());       // 監視装置ID
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotignCdw());        // 装置群CD
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotisbtCdw());       // 装置種別群CD
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            ps.setInt(paramIndex++, paramBO.getSisnkaiSotCdw());    // 装置資産管理会社CD
        }
        // ================================
        // 計測（上限）
        // ================================
        ps.setString(paramIndex++, paramBO.getBillIdw());           // ビルID
        ps.setInt(paramIndex++, paramBO.getKeihousbtCd());          // 警報種別CD
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            ps.setString(paramIndex++, paramBO.getSotiIdw());       // 監視装置ID
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotignCdw());        // 装置群CD
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotisbtCdw());       // 装置種別群CD
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            ps.setInt(paramIndex++, paramBO.getSisnkaiSotCdw());    // 装置資産管理会社CD
        }
        // ================================
        // 計測（下限）
        // ================================
        ps.setString(paramIndex++, paramBO.getBillIdw());           // ビルID
        ps.setInt(paramIndex++, paramBO.getKeihousbtCd());          // 警報種別CD
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            ps.setString(paramIndex++, paramBO.getSotiIdw());       // 監視装置ID
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotignCdw());        // 装置群CD
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotisbtCdw());       // 装置種別群CD
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            ps.setInt(paramIndex++, paramBO.getSisnkaiSotCdw());    // 装置資産管理会社CD
        }
        // ================================
        // 地気（時間しきい値1）
        // ================================
        ps.setString(paramIndex++, paramBO.getBillIdw());           // ビルID
        ps.setInt(paramIndex++, paramBO.getKeihousbtCd());          // 警報種別CD
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            ps.setString(paramIndex++, paramBO.getSotiIdw());       // 監視装置ID
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotignCdw());        // 装置群CD
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotisbtCdw());       // 装置種別群CD
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            ps.setInt(paramIndex++, paramBO.getSisnkaiSotCdw());    // 装置資産管理会社CD
        }
        // ================================
        // 地気（時間しきい値2）
        // ================================
        ps.setString(paramIndex++, paramBO.getBillIdw());           // ビルID
        ps.setInt(paramIndex++, paramBO.getKeihousbtCd());          // 警報種別CD
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            ps.setString(paramIndex++, paramBO.getSotiIdw());       // 監視装置ID
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotignCdw());        // 装置群CD
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotisbtCdw());       // 装置種別群CD
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            ps.setInt(paramIndex++, paramBO.getSisnkaiSotCdw());    // 装置資産管理会社CD
        }
        // ================================
        // マクロ
        // ================================
        ps.setString(paramIndex++, paramBO.getBillIdw());           // ビルID
        ps.setInt(paramIndex++, paramBO.getKeihousbtCd());          // 警報種別CD
        // 監視装置IDが指定されている場合
        if (!paramBO.getSotiIdw().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW)) {
            ps.setString(paramIndex++, paramBO.getSotiIdw());       // 監視装置ID
        }
        // 装置群が指定されている場合
        if (paramBO.getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotignCdw());        // 装置群CD
        }
        // 装置種別群が指定されている場合
        if (paramBO.getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            ps.setInt(paramIndex++, paramBO.getSotisbtCdw());       // 装置種別群CD
        }
        // 装置資産管理会社が指定されている場合
        if (paramBO.getSisnkaiSotCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            ps.setInt(paramIndex++, paramBO.getSisnkaiSotCdw());    // 装置資産管理会社CD
        }
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();

        if (rs.next()) {
            list.add(rs.getBigDecimal("COUNT"));
        }
        return list;
    }
}

/*
 * $Log: OpeFstActSptListSrchYukoChkPtn2DAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
