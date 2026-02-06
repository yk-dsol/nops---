package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.combolistget;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeihouNaiyoListBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 条件展開警報件数取得DAOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2007/12/25 v3_2-35 新規</p>
 * <p>[履 歴] 2008/03/25 CW32-0400SI 修正</p>
 * <p>[履 歴] 2012/08/27 CWII-1547 SIバグ修正</p>
 * <p>Copyright(c) 2007,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/25 鄭 宰奉 初版
 * @author 2008/03/25 平山  剛士 CW32-0400SI修正
 * @author 2012/08/27 尹 喜眞 CWII-1547 SIバグ修正
 */

public class TaiouNoticeInfoWizListGetJokenTenkaiCountDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizListGetJokenTenkaiCountDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "条件展開警報件数取得DAO";

    // ===============================================================================
    /**
     * ヒント句（共通部）の作成です。
     */
    private static final String HINT_HEAD
    = DBUtil.createSelHint("", "TaiouNoticeInfoWizListGetJokenTenkaiCountDAO");
    // ===============================================================================
    /**
     * ヒント句（共通部）です。
     */
    // CWII-1547 SI 修正開始
    // private static final String HINT_TMP =
    //    " LEADING(E_SC) USE_NL(E_EIGYO E_SITEN)"
    //    + " INDEX(E_SC E_SC_N2)"
    //    + " INDEX(E_EIGYO E_EIGYO_N1)"
    //    + " INDEX(E_SITEN E_SITEN_N1)";
    private static final String HINT_TMP = "";
    // CWII-1547 SI 修正終了

    /**
     * ヒント句（共通部）の作成です。
     */
    private static final String HINT
    = DBUtil.createSelHint(HINT_TMP, "TaiouNoticeInfoWizListGetJokenTenkaiCountDAO");
    // ===============================================================================
    /**
     * ヒント句（地気変化通知）です。
     */
    // CWII-1547 SI 修正開始
    // private static final String HINT_TMP_CHIKI =
    //    " LEADING(E_CHIKI)"
    //    + " USE_NL(E_SOTI E_KIKIBILL E_SISNKAI)"
    //    + " INDEX(E_CHIKI E_CHIKI_N6)"
    //    + " INDEX(E_SOTI E_SOTI_N1)"
    //    + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
    //    + " INDEX(E_SISNKAI E_SISNKAI_N1)";
    private static final String HINT_TMP_CHIKI = "";
    // CWII-1547 SI 修正終了

    /**
     * ヒント句（地気変化通知）の作成です。
     */
    private static final String HINT_CHIKI
    = DBUtil.createSelHint(HINT_TMP_CHIKI, "TaiouNoticeInfoWizListGetJokenTenkaiCountDAO");
    // ===============================================================================
    /**
     * ヒント句（地気変化通知（連結用））です。
     */
    private static final String HINT_TMP_CHIKI_UNION =
        " LEADING(E_CHIKI)"
        + " USE_HASH(E_SOTI E_KIKIBILL E_SISNKAI)"
        + " INDEX(E_CHIKI E_CHIKI_N3)"
        + " INDEX(E_SOTI E_SOTI_N1)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
        + " INDEX(E_SISNKAI E_SISNKAI_N1)";
    /**
     * ヒント句（地気変化通知）の作成です。
     */
    private static final String HINT_CHIKI_UNION
    = DBUtil.createSelHint(HINT_TMP_CHIKI_UNION, "TaiouNoticeInfoWizListGetJokenTenkaiCountDAO");
    // ===============================================================================
    /**
     * ヒント句（マクロ警報）です。
     */
    // CWII-1547 SI 修正開始
    //  private static final String HINT_TMP_MACRO =
    //    " INDEX(E_SOTI E_SOTI_N13)"
    //    + " INDEX(E_KIKIBILL E_KIKIBILL_N8)"
    //    + " INDEX(E_MACRO_KEIHO E_MACRO_KEIHO_P)"
    //    + " INDEX(E_SISNKAI E_SISNKAI_N2)";
    private static final String HINT_TMP_MACRO = "";
    // CWII-1547 SI 修正終了

    /**
     * ヒント句（マクロ警報）の作成です。
     */
    private static final String HINT_MACRO
    = DBUtil.createSelHint(HINT_TMP_MACRO, "TaiouNoticeInfoWizListGetJokenTenkaiCountDAO");
    // ===============================================================================
    /**
     * ヒント句（時間しきい値1）です。
     */
    // CWII-1547 SI 修正開始
    // private static final String HINT_TMP_TIME1 =
    //    " LEADING(E_CHIKI)"
    //    + " USE_NL(E_SOTI E_KIKIBILL E_SISNKAI)"
    //    + " INDEX(E_CHIKI E_CHIKI_N4)"
    //    + " INDEX(E_SOTI E_SOTI_N1)"
    //    + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
    //    + " INDEX(E_SISNKAI E_SISNKAI_N1)";
    private static final String HINT_TMP_TIME1 = "";
    // CWII-1547 SI 修正終了
    /**
     * ヒント句（時間しきい値1）の作成です。
     */
    private static final String HINT_TIME1
    = DBUtil.createSelHint(HINT_TMP_TIME1, "TaiouNoticeInfoWizListGetJokenTenkaiCountDAO");
    // ===============================================================================
    /**
     * ヒント句（時間しきい値2）です。
     */
    // CWII-1547 SI 修正開始
    // private static final String HINT_TMP_TIME2 =
    //    " LEADING(E_CHIKI)"
    //    + " USE_NL(E_SOTI E_KIKIBILL E_SISNKAI)"
    //    + " INDEX(E_CHIKI E_CHIKI_N5)"
    //    + " INDEX(E_SOTI E_SOTI_N1)"
    //    + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
    //    + " INDEX(E_SISNKAI E_SISNKAI_N1)";
    private static final String HINT_TMP_TIME2 = "";
    // CWII-1547 SI 修正終了

    /**
     * ヒント句（時間しきい値2）の作成です。
     */
    private static final String HINT_TIME2
    = DBUtil.createSelHint(HINT_TMP_TIME2, "TaiouNoticeInfoWizListGetJokenTenkaiCountDAO");
    // ===============================================================================
    /**
     * ヒント句（監視上限）です。
     */
    // CWII-1547 SI 修正開始
    // private static final String HINT_TMP_KANSHI_UP =
    //    " LEADING(E_KEISOKU)"
    //    + " USE_NL(E_SOTI E_KIKIBILL E_SISNKAI)"
    //    + " INDEX(E_KEISOKU E_KEISOKU_N4)"
    //    + " INDEX(E_SOTI E_SOTI_N1)"
    //    + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
    //    + " INDEX(E_SISNKAI E_SISNKAI_N1)";
    private static final String HINT_TMP_KANSHI_UP = "";
    // CWII-1547 SI 修正終了
    /**
     * ヒント句（監視上限）の作成です。
     */
    private static final String HINT_KANSHI_UP
    = DBUtil.createSelHint(HINT_TMP_KANSHI_UP, "TaiouNoticeInfoWizListGetJokenTenkaiCountDAO");
    // ===============================================================================
    /**
     * ヒント句（監視下限）です。
     */
    // CWII-1547 SI 修正開始
    // private static final String HINT_TMP_KANSHI_DOWN =
    //    " LEADING(E_KEISOKU)"
    //    + " USE_NL(E_SOTI E_KIKIBILL E_SISNKAI)"
    //    + " INDEX(E_KEISOKU E_KEISOKU_N5)"
    //    + " INDEX(E_SOTI E_SOTI_N1)"
    //    + " INDEX(E_KIKIBILL E_KIKIBILL_N1)"
    //    + " INDEX(E_SISNKAI E_SISNKAI_N1)";
    private static final String HINT_TMP_KANSHI_DOWN = "";
    // CWII-1547 SI 修正終了
    /**
     * ヒント句（監視下限）の作成です。
     */
    private static final String HINT_KANSHI_DOWN
    = DBUtil.createSelHint(HINT_TMP_KANSHI_DOWN, "TaiouNoticeInfoWizListGetJokenTenkaiCountDAO");
    // ===============================================================================
    /**
     * ヒント句（情報転送装置）1です。
     */
    private static final String HINT_TMP_XFER1 =
        " LEADING(A) USE_NL(E_KIKIBILL E_XFER E_SISNKAI)"
        + " INDEX(E_XFER E_XFER_N3)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N6)"
        + " INDEX(E_SISNKAI E_SISNKAI_N2)";
    /**
     * ヒント句（情報転送装置）2です。
     */
    private static final String HINT_TMP_XFER2 =
        " LEADING(E_SC) USE_NL(E_EIGYO E_SITEN)"
        + " INDEX(E_SC E_SC_N2)"
        + " INDEX(E_EIGYO E_EIGYO_N1)"
        + " INDEX(E_SITEN E_SITEN_N1)";
    /**
     * ヒント句（情報転送装置）1の作成です。
     */
    private static final String HINT_XFER1
    = DBUtil.createSelHint(HINT_TMP_XFER1, "TaiouNoticeInfoWizListGetJokenTenkaiCountDAO");
    /**
     * ヒント句（情報転送装置）2の作成です。
     */
    private static final String HINT_XFER2
    = DBUtil.createSelHint(HINT_TMP_XFER2, "TaiouNoticeInfoWizListGetJokenTenkaiCountDAO");
    // ===============================================================================
    /**
     * ヒント句（情報転送装置ユニット）1です。
     */
    private static final String HINT_TMP_XFERUNIT1 =
        " LEADING(A) USE_NL(E_KIKIBILL E_XFERUNIT E_SISNKAI)"
        + " INDEX(E_XFERUNIT E_XFERUNIT_N2)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N6)"
        + " INDEX(E_SISNKAI E_SISNKAI_N2)";
    /**
     * ヒント句（情報転送装置ユニット）2です。
     */
    private static final String HINT_TMP_XFERUNIT2 =
        " LEADING(E_SC) USE_NL(E_EIGYO E_SITEN)"
        + " INDEX(E_SC E_SC_N2)"
        + " INDEX(E_EIGYO E_EIGYO_N1)"
        + " INDEX(E_SITEN E_SITEN_N1)";
    /**
     * ヒント句（情報転送装置ユニット）1の作成です。
     */
    private static final String HINT_XFERUNIT1
    = DBUtil.createSelHint(HINT_TMP_XFERUNIT1, "TaiouNoticeInfoWizListGetJokenTenkaiCountDAO");
    /**
     * ヒント句（情報転送装置ユニット）2の作成です。
     */
    private static final String HINT_XFERUNIT2
    = DBUtil.createSelHint(HINT_TMP_XFERUNIT2, "TaiouNoticeInfoWizListGetJokenTenkaiCountDAO");
    // ===============================================================================
    /**
     * ヒント句（SNMP）1です。
     */
    private static final String HINT_TMP_SNMP1 =
        " LEADING(A) USE_NL(E_KIKIBILL E_SOTI E_SISNKAI)"
        + " INDEX(E_SOTI E_SOTI_N2)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N6)"
        + " INDEX(E_SISNKAI E_SISNKAI_N2)";
    /**
     * ヒント句（SNMP）2です。
     */
    private static final String HINT_TMP_SNMP2 =
        " LEADING(E_SC) USE_NL(E_EIGYO E_SITEN)"
        + " INDEX(E_SC E_SC_N2)"
        + " INDEX(E_EIGYO E_EIGYO_N1)"
        + " INDEX(E_SITEN E_SITEN_N1)";
    /**
     * ヒント句（SNMP）1の作成です。
     */
    private static final String HINT_SNMP1
    = DBUtil.createSelHint(HINT_TMP_SNMP1, "TaiouNoticeInfoWizListGetJokenTenkaiCountDAO");
    /**
     * ヒント句（SNMP）2の作成です。
     */
    private static final String HINT_SNMP2
    = DBUtil.createSelHint(HINT_TMP_SNMP2, "TaiouNoticeInfoWizListGetJokenTenkaiCountDAO");
    // ===============================================================================
    // ===============================================================================
    /**
     * 副問い合わせ用SQL文です。（各処理共通部）
     */
    private static final String SELECT_SQL_SC =
     "(SELECT "
     + HINT
     + " E_SC.A_EIGYO_CD AS EIGYO_CD,"
     + " E_SC.A_SC_CD AS SC_CD,"
     + " E_SC.A_SC_NM AS SC_NM,"
     + " E_EIGYO.A_EIGYO_NM AS EIGYO_NM"
     + " FROM"
     + " E_SC,"
     + " E_EIGYO,"
     + " E_SITEN"
     + " WHERE"
     + " E_SC.A_GYKKNS_FLG = 0"
     + " AND E_SC.A_GENYOU_FLG = 1"
     + " AND E_SC.A_SITEN_CD = E_SITEN.A_SITEN_CD"
     + " AND E_SITEN.A_GENYOU_FLG = 1"
     + " AND E_SITEN.A_OPSSBT_CD = ?"
     + " AND E_SC.A_EIGYO_CD = E_EIGYO.A_EIGYO_CD"
     + " AND E_EIGYO.A_GENYOU_FLG = 1"
     + " ORDER BY E_SC.A_EIGYO_CD,E_SC.A_SC_CD) A";
    /**
     * 副問い合わせ用SQL文です。（警報種別通信異常の場合）
     */
    private static final String SELECT_SQL_SC1 =
     "(SELECT "
     + HINT
     + " E_SC.A_EIGYO_CD AS EIGYO_CD,"
     + " E_SC.A_SC_CD AS SC_CD"
     + " FROM"
     + " E_SC,"
     + " E_EIGYO,"
     + " E_SITEN"
     + " WHERE"
     + " E_SC.A_GYKKNS_FLG = 0"
     + " AND E_SC.A_GENYOU_FLG = 1"
     + " AND E_SC.A_SITEN_CD = E_SITEN.A_SITEN_CD"
     + " AND E_SITEN.A_GENYOU_FLG = 1"
     + " AND E_SITEN.A_OPSSBT_CD = ?"
     + " AND E_SC.A_EIGYO_CD = E_EIGYO.A_EIGYO_CD"
     + " AND E_EIGYO.A_GENYOU_FLG = 1"
     + " ORDER BY E_SC.A_EIGYO_CD,E_SC.A_SC_CD) A";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TaiouNoticeInfoWizListGetJokenTenkaiCountDAO(String userId) {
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

        // リクエストBOを使用
        OpeFstActSptComComboListGetReqBO paramBO = (OpeFstActSptComComboListGetReqBO) bo;

        // 警報内容リストの取得（判定用に先頭レコードを取得
        OpeFstActSptComKeihouNaiyoListBO keihouListBO
            = (OpeFstActSptComKeihouNaiyoListBO)paramBO.getKeihouNaiyoList().get(0);

        StringBuffer sb = null;
        StringBuffer sbTemp = null;
        sb    = new StringBuffer();
        sbTemp = new StringBuffer();

        if (keihouListBO.getKeihouCd()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            // 警報識別CD/警報識別詳細CDごとに処理を振り分ける
            switch (keihouListBO.getKeihouSibtCd()) {
            // =====================================
            // 警報識別CDが1（地気変化通知）の場合
            // =====================================
            case KeihoSibtCdConstants.CHANGE_GROUND:
                // 地気変化通知のメソッド呼出し
                sb = new StringBuffer(sqlChiki(paramBO));
                break;
            // =====================================
            // 警報識別CDが4（マクロ警報）の場合
            // =====================================
            case KeihoSibtCdConstants.MACRO:
                // マクロ警報のメソッド呼出し
                sb = new StringBuffer(sqlMacro(paramBO));
                break;
            // 警報識別CDが3（時間しきい値警報）の場合
            case KeihoSibtCdConstants.TIME_THRESHOLD:
                // =========================================
                // 警報識別詳細CDが5（時間しきい値1）の場合
                // =========================================
                if (keihouListBO.getKeihouSistCd()
                        == KeihoSistCdConstants.TIME_THRHID1) {
                    // 時間しきい値1のメソッド呼出し
                    sb = new StringBuffer(sqlTime1(paramBO));
                    break;
                // =========================================
                // 警報識別詳細CDが6（時間しきい値2）の場合
                // =========================================
                } else {
                    // 時間しきい値2のメソッド呼出し
                    sb = new StringBuffer(sqlTime2(paramBO));
                    break;
                }
            // 警報識別CDが2（計測しきい値警報）
            case KeihoSibtCdConstants.MEAS_THRESHOLD:
                // =====================================
                // 警報識別詳細CDが1（監視上限）の場合
                // =====================================
                if (keihouListBO.getKeihouSistCd()
                        == KeihoSistCdConstants.MONITOR_MAX) {
                    // 監視上限のメソッド呼出し
                    sb = new StringBuffer(sqlKanshiUp(paramBO));
                    break;
                // =====================================
                // 警報識別詳細CDが2（監視下限）の場合
                // =====================================
                } else {
                    // 監視下限のメソッド呼出し
                    sb = new StringBuffer(sqlKanshiDown(paramBO));
                    break;
                }
            default:
                break;
            }
        } else {
        // 警報識別CDが設定されていない場合
            switch (keihouListBO.getKeihousbtCd()) {
            // =====================================
            // 警報種別通信異常の場合
            // =====================================
            case 3:
                sb.append("SELECT ");
                sb.append(HINT_HEAD);
                sb.append(" 999999 AS KEIHOU_CD,");
                sb.append(" KEIHOUSBT_CD,");
                sb.append(" SC_CD,");
                sb.append(" SUM(KEIHO_NUM) AS KEIHO_NUM");
                sb.append(" FROM(");
                // 監視装置の通信異常を求めるメソッド呼出し
                sbTemp = new StringBuffer(sqlError1(paramBO));
                sb.append(sbTemp);
                sb.append(" UNION ALL ");
                // 情報転送装置の通信異常を求めるメソッド呼出し
                sbTemp = new StringBuffer(sqlError2(paramBO));
                sb.append(sbTemp);
                sb.append(" UNION ALL ");
                // 情報転送装置ユニットの通信異常を求めるメソッド呼出し
                sbTemp = new StringBuffer(sqlError3(paramBO));
                sb.append(sbTemp);
                sb.append(" UNION ALL ");
                // SNMPの通信異常を求めるメソッド呼出し
                sbTemp = new StringBuffer(sqlError4(paramBO));
                sb.append(sbTemp);
                sb.append(")GROUP BY  KEIHOUSBT_CD, SC_CD");
                break;
            // =====================================
            // 警報種別通信異常以外の場合
            // =====================================
            default:
                sb.append("SELECT ");
                sb.append(HINT_HEAD);
                sb.append(" KEIHOU_CD,");
                sb.append(" KEIHOUSBT_CD,");
                sb.append(" SC_CD,");
                sb.append(" SUM(KEIHO_NUM) AS KEIHO_NUM");
                sb.append(" FROM(");
                sbTemp = new StringBuffer(sqlChiki(paramBO));
                sb.append(sbTemp);
                sb.append(" UNION ALL ");
                sbTemp = new StringBuffer(sqlMacro(paramBO));
                sb.append(sbTemp);
                sb.append(" UNION ALL ");
                sbTemp = new StringBuffer(sqlTime1(paramBO));
                sb.append(sbTemp);
                sb.append(" UNION ALL ");
                sbTemp = new StringBuffer(sqlTime2(paramBO));
                sb.append(sbTemp);
                sb.append(" UNION ALL ");
                sbTemp = new StringBuffer(sqlKanshiUp(paramBO));
                sb.append(sbTemp);
                sb.append(" UNION ALL ");
                sbTemp = new StringBuffer(sqlKanshiDown(paramBO));
                sb.append(sbTemp);
                sb.append(")GROUP BY  KEIHOU_CD ,KEIHOUSBT_CD, SC_CD");
                break;
            }
        }
        return sb.toString();
    }

    /**
     * <p>[概 要] 監視装置の通信異常を求めるSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String sqlError1(IBusinessObject bo) {

        // リクエストBOを使用
        OpeFstActSptComComboListGetReqBO paramBO = (OpeFstActSptComComboListGetReqBO) bo;
        StringBuffer sql = null;
        sql = new StringBuffer();

        sql.append("SELECT");
        sql.append(" KEIHOUSBT_CD AS KEIHOUSBT_CD,");
        sql.append(" SC_CD AS SC_CD,");
        sql.append(" COUNT(CHIKI_ID) AS KEIHO_NUM");
        sql.append(" FROM");
        sql.append(" (SELECT");
        sql.append(HINT_CHIKI_UNION);
        sql.append(" E_SOTI.A_SC_CD AS SC_CD,");
        sql.append(" E_CHIKI.A_KEIHOUSBT_CD AS KEIHOUSBT_CD,");
        sql.append(" E_CHIKI.A_CHIKI_ID AS CHIKI_ID");
        sql.append(" FROM");
        sql.append(" E_SOTI,");
        sql.append(" E_KIKIBILL,");
        sql.append(" E_CHIKI,");
        sql.append(" E_SISNKAI,");
        sql.append(SELECT_SQL_SC1);
        sql.append(" WHERE");
        sql.append(" E_SOTI.A_GENYOU_FLG = 1");
        sql.append(" AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID");
        sql.append(" AND E_KIKIBILL.A_GENYOU_FLG = 1");
        sql.append(" AND E_SOTI.A_SOTI_ID = E_CHIKI.A_SOTI_ID");
        sql.append(" AND E_CHIKI.A_KEIHOUSBT_CD = 3");
        sql.append(" AND E_CHIKI.A_TIKITANSISBT_CD <> 7");
        sql.append(" AND E_SOTI.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
        sql.append(" AND E_SISNKAI.A_GENYOU_FLG =1");
        sql.append(" AND E_SISNKAI.A_GYK_FLG = 0");
        // 装置群CDが指定有の場合
        if (paramBO.getKeyEnData().getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sql.append(" AND E_SOTI.A_SOTIGN_CD = ?");
        }
        // 装置種別群CDが指定有の場合
        if (paramBO.getKeyEnData().getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sql.append(" AND E_SOTI.A_SOTISBT_CD = ?");
        }
        // 装置資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiSotCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sql.append(" AND E_SOTI.A_SISNKAI_CD = ?");
        }
        // ビル資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiBillCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW) {
            sql.append(" AND E_KIKIBILL.A_SISNKAI_CD = ?");
        }
        sql.append(" AND A.SC_CD = E_KIKIBILL.A_SC_CD)");
        sql.append(" GROUP BY KEIHOUSBT_CD, SC_CD");
        return sql.toString();
    }
    /**
     * <p>[概 要] 情報転送装置の通信異常を求めるSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String sqlError2(IBusinessObject bo) {

        // リクエストBOを使用
        OpeFstActSptComComboListGetReqBO paramBO = (OpeFstActSptComComboListGetReqBO) bo;
        StringBuffer sql = null;
        sql = new StringBuffer();

        sql.append(" SELECT");
        sql.append(" TO_NUMBER(3) AS KEIHOUSBT_CD ,");
        sql.append(" SC_CD AS SC_CD,");
        sql.append(" COUNT(SOTI_ID) AS KEIHO_NUM");
        sql.append(" FROM");
        sql.append(" (SELECT");
        sql.append(HINT_XFER1);
        sql.append(" E_KIKIBILL.A_SC_CD AS SC_CD,");
        sql.append(" E_XFER.A_XFER_ID AS SOTI_ID");
        sql.append(" FROM");
        sql.append(" E_XFER,");
        sql.append(" E_KIKIBILL,");
        sql.append(" E_SISNKAI,");
        sql.append(" (SELECT");
        sql.append(HINT_XFER2);
        sql.append(" E_SC.A_EIGYO_CD AS EIGYO_CD,");
        sql.append(" E_SC.A_SC_CD AS SC_CD");
        sql.append(" FROM E_SC,E_EIGYO,E_SITEN");
        sql.append(" WHERE");
        sql.append(" E_SC.A_GYKKNS_FLG = 0");
        sql.append(" AND E_SC.A_GENYOU_FLG = 1");
        sql.append(" AND E_SC.A_SITEN_CD = E_SITEN.A_SITEN_CD");
        sql.append(" AND E_SITEN.A_GENYOU_FLG = 1");
        sql.append(" AND E_SITEN.A_OPSSBT_CD = 1");
        sql.append(" AND E_SC.A_EIGYO_CD = E_EIGYO.A_EIGYO_CD");
        sql.append(" AND E_EIGYO.A_GENYOU_FLG = 1");
        sql.append(" ORDER BY E_SC.A_EIGYO_CD,E_SC.A_SC_CD) A");
        sql.append(" WHERE");
        sql.append(" E_XFER.A_GENYOU_FLG = 1");
        sql.append(" AND E_XFER.A_RESBT_CD <> 18");
        // 装置群CDが指定有の場合
        if (paramBO.getKeyEnData().getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sql.append(" AND TRUNC(E_XFER.A_KIKI_CD/100000000) = ?");
        }
        // 装置種別群CDが指定有の場合
        if (paramBO.getKeyEnData().getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sql.append(" AND TRUNC(MOD(E_XFER.A_KIKI_CD,100000000)/100000) = ?");
        }
        // 装置資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiSotCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sql.append(" AND E_XFER.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_XFER.A_BILL_ID = E_KIKIBILL.A_BILL_ID");
        sql.append(" AND E_KIKIBILL.A_GENYOU_FLG = 1");
        // ビル資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiBillCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW) {
            sql.append(" AND E_KIKIBILL.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_XFER.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
        sql.append(" AND E_SISNKAI.A_GENYOU_FLG =1");
        sql.append(" AND E_SISNKAI.A_GYK_FLG = 0");
        sql.append(" AND A.SC_CD = E_KIKIBILL.A_SC_CD )");
        sql.append(" GROUP BY SC_CD");
        return sql.toString();
    }
    /**
     * <p>[概 要] 情報転送装置ユニットの通信異常を求めるSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String sqlError3(IBusinessObject bo) {

        // リクエストBOを使用
        OpeFstActSptComComboListGetReqBO paramBO = (OpeFstActSptComComboListGetReqBO) bo;
        StringBuffer sql = null;
        sql = new StringBuffer();

        sql.append(" SELECT");
        sql.append(" TO_NUMBER(3) AS KEIHOUSBT_CD,");
        sql.append(" SC_CD AS SC_CD,");
        sql.append(" COUNT(SOTI_ID) AS KEIHO_NUM");
        sql.append(" FROM");
        sql.append(" (SELECT");
        sql.append(HINT_XFERUNIT1);
        sql.append(" E_KIKIBILL.A_SC_CD AS SC_CD,");
        sql.append(" E_XFERUNIT.A_XFERUNIT_ID AS SOTI_ID");
        sql.append(" FROM");
        sql.append(" E_XFERUNIT,");
        sql.append(" E_KIKIBILL,");
        sql.append(" E_SISNKAI,");
        sql.append(" (SELECT");
        sql.append(HINT_XFERUNIT2);
        sql.append(" E_SC.A_EIGYO_CD AS EIGYO_CD,");
        sql.append(" E_SC.A_SC_CD AS SC_CD");
        sql.append(" FROM E_SC,E_EIGYO,E_SITEN");
        sql.append(" WHERE");
        sql.append(" E_SC.A_GYKKNS_FLG = 0");
        sql.append(" AND E_SC.A_GENYOU_FLG = 1");
        sql.append(" AND E_SC.A_SITEN_CD = E_SITEN.A_SITEN_CD");
        sql.append(" AND E_SITEN.A_GENYOU_FLG = 1");
        sql.append(" AND E_SITEN.A_OPSSBT_CD = 1");
        sql.append(" AND E_SC.A_EIGYO_CD = E_EIGYO.A_EIGYO_CD");
        sql.append(" AND E_EIGYO.A_GENYOU_FLG = 1");
        sql.append(" ORDER BY E_SC.A_EIGYO_CD,E_SC.A_SC_CD) A");
        sql.append(" WHERE");
        sql.append(" E_XFERUNIT.A_GENYOU_FLG = 1");
        if (paramBO.getKeyEnData().getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sql.append(" AND TRUNC(E_XFERUNIT.A_KIKI_CD/100000000) = ?");
        }
        // 装置種別群CDが指定有の場合
        if (paramBO.getKeyEnData().getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sql.append(" AND TRUNC(MOD(E_XFERUNIT.A_KIKI_CD,100000000)/100000) = ?");
        }
        // 装置資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiSotCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sql.append(" AND E_XFERUNIT.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_XFERUNIT.A_BILL_ID = E_KIKIBILL.A_BILL_ID");
        sql.append(" AND E_KIKIBILL.A_GENYOU_FLG = 1");
        // ビル資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiBillCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW) {
            sql.append(" AND E_KIKIBILL.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_XFERUNIT.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
        sql.append(" AND E_SISNKAI.A_GENYOU_FLG =1");
        sql.append(" AND E_SISNKAI.A_GYK_FLG = 0");
        sql.append(" AND A.SC_CD = E_KIKIBILL.A_SC_CD)");
        sql.append(" GROUP BY SC_CD");
        return sql.toString();
    }
    /**
     * <p>[概 要] SNMPの通信異常を求めるSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String sqlError4(IBusinessObject bo) {

        // リクエストBOを使用
        OpeFstActSptComComboListGetReqBO paramBO = (OpeFstActSptComComboListGetReqBO) bo;
        StringBuffer sql = null;
        sql = new StringBuffer();

        sql.append("SELECT");
        sql.append(" TO_NUMBER(3) AS KEIHOUSBT_CD,");
        sql.append(" SC_CD AS SC_CD,");
        sql.append(" COUNT(SOTI_ID) AS KEIHO_NUM");
        sql.append(" FROM");
        sql.append(" (SELECT");
        sql.append(HINT_SNMP1);
        sql.append(" E_KIKIBILL.A_SC_CD AS SC_CD,");
        sql.append(" E_SOTI.A_SOTI_ID AS SOTI_ID");
        sql.append(" FROM");
        sql.append(" E_SOTI,");
        sql.append(" E_KIKIBILL,");
        sql.append(" E_SISNKAI,");
        sql.append(" (SELECT");
        sql.append(HINT_SNMP2);
        sql.append(" E_SC.A_EIGYO_CD AS EIGYO_CD,");
        sql.append(" E_SC.A_SC_CD AS SC_CD");
        sql.append(" FROM E_SC,E_EIGYO,E_SITEN");
        sql.append(" WHERE");
        sql.append(" E_SC.A_GYKKNS_FLG = 0");
        sql.append(" AND E_SC.A_GENYOU_FLG = 1");
        sql.append(" AND E_SC.A_SITEN_CD = E_SITEN.A_SITEN_CD");
        sql.append(" AND E_SITEN.A_GENYOU_FLG = 1");
        sql.append(" AND E_SITEN.A_OPSSBT_CD = 1");
        sql.append(" AND E_SC.A_EIGYO_CD = E_EIGYO.A_EIGYO_CD");
        sql.append(" AND E_EIGYO.A_GENYOU_FLG = 1");
        sql.append(" ORDER BY E_SC.A_EIGYO_CD,E_SC.A_SC_CD) A");
        sql.append(" WHERE");
        sql.append(" E_SOTI.A_GENYOU_FLG = 1");
        sql.append(" AND E_SOTI.A_SOTI_IF_CD = 4");
        if (paramBO.getKeyEnData().getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sql.append(" AND E_SOTI.A_SOTIGN_CD = ?");
        }
        // 装置種別群CDが指定有の場合
        if (paramBO.getKeyEnData().getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sql.append(" AND E_SOTI.A_SOTISBT_CD = ?");
        }
        // 装置資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiSotCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sql.append(" AND E_SOTI.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID");
        sql.append(" AND E_KIKIBILL.A_GENYOU_FLG = 1");
        // ビル資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiBillCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW) {
            sql.append(" AND E_KIKIBILL.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_SOTI.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
        sql.append(" AND E_SISNKAI.A_GENYOU_FLG =1");
        sql.append(" AND E_SISNKAI.A_GYK_FLG = 0");
        sql.append(" AND A.SC_CD = E_KIKIBILL.A_SC_CD)");
        sql.append(" GROUP BY SC_CD");
        return sql.toString();
    }

    /**
     * <p>[概 要] 地気変化通知のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String sqlChiki(IBusinessObject bo) {

        // リクエストBOを使用
        OpeFstActSptComComboListGetReqBO paramBO = (OpeFstActSptComComboListGetReqBO) bo;
        // 警報内容リストの取得（判定用に先頭レコードを取得
        OpeFstActSptComKeihouNaiyoListBO keihouListBO
            = (OpeFstActSptComKeihouNaiyoListBO)paramBO.getKeihouNaiyoList().get(0);
        StringBuffer sql = null;
        sql = new StringBuffer();

        sql.append("SELECT");
        sql.append(" S.KEIHOU_CD AS KEIHOU_CD,");
        sql.append(" S.KEIHOUSBT_CD AS KEIHOUSBT_CD,");
        sql.append(" A.SC_CD AS SC_CD,");
        sql.append(" COUNT(S.CHIKI_ID) AS KEIHO_NUM");
        sql.append(" FROM");
        sql.append(" (SELECT");
        sql.append(HINT_CHIKI);
        sql.append(" E_SOTI.A_SC_CD AS SC_CD,");
        sql.append(" E_CHIKI.A_KEIHOUSBT_CD AS KEIHOUSBT_CD,");
        // 警報内容CDが指定有の場合
        if (keihouListBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            sql.append(" E_CHIKI.A_KEIHOU_CD AS KEIHOU_CD,");
        // 警報内容CDが指定無の場合
        } else {
            sql.append(" 999999 AS KEIHOU_CD,");
        }
        sql.append(" E_CHIKI.A_CHIKI_ID AS CHIKI_ID");
        sql.append(" FROM");
        sql.append(" E_SOTI,");
        sql.append(" E_KIKIBILL,");
        sql.append(" E_CHIKI,");
        sql.append(" E_SISNKAI");
        sql.append(" WHERE");
        sql.append(" E_SOTI.A_GENYOU_FLG = 1");
        // 装置群CDが指定有の場合
        if (paramBO.getKeyEnData().getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sql.append(" AND E_SOTI.A_SOTIGN_CD = ?");
        }
        // 装置種別群CDが指定有の場合
        if (paramBO.getKeyEnData().getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sql.append(" AND E_SOTI.A_SOTISBT_CD = ?");
        }
        // 装置資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiSotCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sql.append(" AND E_SOTI.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID");
        sql.append(" AND E_KIKIBILL.A_GENYOU_FLG = 1");
        // ビル資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiBillCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW) {
            sql.append(" AND E_KIKIBILL.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_SOTI.A_SOTI_ID = E_CHIKI.A_SOTI_ID");
        // 警報内容CDが指定有の場合
        if (keihouListBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            sql.append(" AND E_CHIKI.A_KEIHOU_CD IN (");
            for (int i = 0; i < paramBO.getKeihouNaiyoList().size(); i++) {
                // 初回は？を付けない
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append    (")");
            sql.append(" AND E_CHIKI.A_KEIHOUSBT_CD <= 6");
        // 警報内容CDが指定無の場合
        } else {
            sql.append(" AND E_CHIKI.A_KEIHOUSBT_CD IN (");
            for (int i = 0; i < paramBO.getKeihouNaiyoList().size(); i++) {
                // 初回は？を付けない
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append    (")");
        }
        sql.append(" AND E_SOTI.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
        sql.append(" AND E_SISNKAI.A_GENYOU_FLG =1");
        sql.append(" AND E_SISNKAI.A_GYK_FLG = 0) S,");
        sql.append(SELECT_SQL_SC);
        sql.append(" WHERE A.SC_CD = S.SC_CD");
        sql.append(" GROUP BY S.KEIHOU_CD, S.KEIHOUSBT_CD, A.SC_CD");
        return sql.toString();
    }

    /**
     * <p>[概 要] マクロ警報のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String sqlMacro(IBusinessObject bo) {

        // リクエストBOを使用
        OpeFstActSptComComboListGetReqBO paramBO = (OpeFstActSptComComboListGetReqBO) bo;
        // 警報内容リストの取得（判定用に先頭レコードを取得
        OpeFstActSptComKeihouNaiyoListBO keihouListBO
            = (OpeFstActSptComKeihouNaiyoListBO)paramBO.getKeihouNaiyoList().get(0);
        StringBuffer sql = null;
        sql = new StringBuffer();

        sql.append("SELECT");
        sql.append(" S.KEIHOU_CD AS KEIHOU_CD,");
        sql.append(" S.KEIHOUSBT_CD AS KEIHOUSBT_CD,");
        sql.append(" A.SC_CD AS SC_CD,");
        sql.append(" COUNT(S.MACRO_ID) AS KEIHO_NUM");
        sql.append(" FROM");
        sql.append(" (SELECT");
        sql.append(HINT_MACRO);
        sql.append(" E_SOTI.A_SC_CD AS SC_CD,");
        sql.append(" E_MACRO_KEIHO.A_KEIHOUSBT_CD AS KEIHOUSBT_CD,");
        // 警報内容CDが指定有の場合
        if (keihouListBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            sql.append(" E_MACRO_KEIHO.A_KEIHOU_CD AS KEIHOU_CD,");
        // 警報内容CDが指定無の場合
        } else {
            sql.append(" 999999 AS KEIHOU_CD,");
        }
        sql.append(" E_MACRO_KEIHO.A_MACRO_KEIHO_ID AS MACRO_ID");
        sql.append(" FROM");
        sql.append(" E_SOTI,");
        sql.append(" E_KIKIBILL,");
        sql.append(" E_MACRO_KEIHO,");
        sql.append(" E_SISNKAI");
        sql.append(" WHERE");
        sql.append(" E_SOTI.A_GENYOU_FLG = 1");
        // 装置群CDが指定有の場合
        if (paramBO.getKeyEnData().getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sql.append(" AND E_SOTI.A_SOTIGN_CD = ?");
        }
        // 装置種別群CDが指定有の場合
        if (paramBO.getKeyEnData().getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sql.append(" AND E_SOTI.A_SOTISBT_CD = ?");
        }
        // 装置資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiSotCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sql.append(" AND E_SOTI.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_MACRO_KEIHO.A_BILL_ID = E_KIKIBILL.A_BILL_ID");
        sql.append(" AND E_KIKIBILL.A_GENYOU_FLG = 1");
        // ビル資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiBillCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW) {
            sql.append(" AND E_KIKIBILL.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_SOTI.A_SOTI_ID = E_MACRO_KEIHO.A_SOTI_ID");
        // 警報内容CDが指定有の場合
        if (keihouListBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            sql.append(" AND E_MACRO_KEIHO.A_KEIHOU_CD IN (");
            for (int i = 0; i < paramBO.getKeihouNaiyoList().size(); i++) {
                // 初回は？を付けない
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append    (")");
            sql.append(" AND E_MACRO_KEIHO.A_KEIHOUSBT_CD <= 6");
        // 警報内容CDが指定無の場合
        } else {
            sql.append(" AND E_MACRO_KEIHO.A_KEIHOUSBT_CD IN (");
            for (int i = 0; i < paramBO.getKeihouNaiyoList().size(); i++) {
                // 初回は？を付けない
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append    (")");
        }
        sql.append(" AND E_SOTI.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
        sql.append(" AND E_SISNKAI.A_GENYOU_FLG =1");
        sql.append(" AND E_SISNKAI.A_GYK_FLG = 0) S,");
        sql.append(SELECT_SQL_SC);
        sql.append(" WHERE A.SC_CD = S.SC_CD");
        sql.append(" GROUP BY S.KEIHOU_CD, S.KEIHOUSBT_CD, A.SC_CD");
        return sql.toString();
    }

    /**
     * <p>[概 要] 時間しきい値1のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String sqlTime1(IBusinessObject bo) {

        // リクエストBOを使用
        OpeFstActSptComComboListGetReqBO paramBO = (OpeFstActSptComComboListGetReqBO) bo;
        // 警報内容リストの取得（判定用に先頭レコードを取得
        OpeFstActSptComKeihouNaiyoListBO keihouListBO
            = (OpeFstActSptComKeihouNaiyoListBO)paramBO.getKeihouNaiyoList().get(0);
        StringBuffer sql = null;
        sql = new StringBuffer();

        sql.append("SELECT");
        sql.append(" S.KEIHOU_CD AS KEIHOU_CD,");
        sql.append(" S.KEIHOUSBT_CD AS KEIHOUSBT_CD,");
        sql.append(" A.SC_CD AS SC_CD,");
        sql.append(" COUNT(S.CHIKI_ID) AS KEIHO_NUM");
        sql.append(" FROM");
        sql.append(" (SELECT");
        sql.append(HINT_TIME1);
        sql.append(" E_SOTI.A_SC_CD AS SC_CD,");
        sql.append(" E_CHIKI.A_TM1_KHSBT_CD AS KEIHOUSBT_CD,");
        // 警報内容CDが指定有の場合
        if (keihouListBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            sql.append(" E_CHIKI.A_KEIHOU_CD AS KEIHOU_CD,");
        // 警報内容CDが指定無の場合
        } else {
            sql.append(" 999999 AS KEIHOU_CD,");
        }
        sql.append(" E_CHIKI.A_CHIKI_ID AS CHIKI_ID");
        sql.append(" FROM");
        sql.append(" E_SOTI,");
        sql.append(" E_KIKIBILL,");
        sql.append(" E_CHIKI,");
        sql.append(" E_SISNKAI");
        sql.append(" WHERE");
        sql.append(" E_SOTI.A_GENYOU_FLG = 1");
        // 装置群CDが指定有の場合
        if (paramBO.getKeyEnData().getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sql.append(" AND E_SOTI.A_SOTIGN_CD = ?");
        }
        // 装置種別群CDが指定有の場合
        if (paramBO.getKeyEnData().getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sql.append(" AND E_SOTI.A_SOTISBT_CD = ?");
        }
        // 装置資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiSotCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sql.append(" AND E_SOTI.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID");
        sql.append(" AND E_KIKIBILL.A_GENYOU_FLG = 1");
        // ビル資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiBillCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW) {
            sql.append(" AND E_KIKIBILL.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_SOTI.A_SOTI_ID = E_CHIKI.A_SOTI_ID");
        sql.append(" AND E_CHIKI.A_TM1_FLG = 1");
        // 警報内容CDが指定有の場合
        if (keihouListBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            sql.append(" AND E_CHIKI.A_KEIHOU_CD IN (");
            for (int i = 0; i < paramBO.getKeihouNaiyoList().size(); i++) {
                // 初回は？を付けない
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append    (")");
            sql.append(" AND E_CHIKI.A_TM1_KHSBT_CD <= 6");
        // 警報内容CDが指定無の場合
        } else {
            sql.append(" AND E_CHIKI.A_TM1_KHSBT_CD IN (");
            for (int i = 0; i < paramBO.getKeihouNaiyoList().size(); i++) {
                // 初回は？を付けない
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append    (")");
        }
        sql.append(" AND E_SOTI.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
        sql.append(" AND E_SISNKAI.A_GENYOU_FLG =1");
        sql.append(" AND E_SISNKAI.A_GYK_FLG = 0) S,");
        sql.append(SELECT_SQL_SC);
        sql.append(" WHERE A.SC_CD = S.SC_CD");
        sql.append(" GROUP BY S.KEIHOU_CD, S.KEIHOUSBT_CD, A.SC_CD");
        return sql.toString();
    }

    /**
     * <p>[概 要] 時間しきい値2のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String sqlTime2(IBusinessObject bo) {

        // リクエストBOを使用
        OpeFstActSptComComboListGetReqBO paramBO = (OpeFstActSptComComboListGetReqBO) bo;
        // 警報内容リストの取得（判定用に先頭レコードを取得
        OpeFstActSptComKeihouNaiyoListBO keihouListBO
            = (OpeFstActSptComKeihouNaiyoListBO)paramBO.getKeihouNaiyoList().get(0);
        StringBuffer sql = null;
        sql = new StringBuffer();

        sql.append("SELECT");
        sql.append(" S.KEIHOU_CD AS KEIHOU_CD,");
        sql.append(" S.KEIHOUSBT_CD AS KEIHOUSBT_CD,");
        sql.append(" A.SC_CD AS SC_CD,");
        sql.append(" COUNT(S.CHIKI_ID) AS KEIHO_NUM");
        sql.append(" FROM");
        sql.append(" (SELECT");
        sql.append(HINT_TIME2);
        sql.append(" E_SOTI.A_SC_CD AS SC_CD,");
        sql.append(" E_CHIKI.A_TM2_KHSBT_CD AS KEIHOUSBT_CD,");
        // 警報内容CDが指定有の場合
        if (keihouListBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            sql.append(" E_CHIKI.A_KEIHOU_CD AS KEIHOU_CD,");
        // 警報内容CDが指定無の場合
        } else {
            sql.append(" 999999 AS KEIHOU_CD,");
        }
        sql.append(" E_CHIKI.A_CHIKI_ID AS CHIKI_ID");
        sql.append(" FROM");
        sql.append(" E_SOTI,");
        sql.append(" E_KIKIBILL,");
        sql.append(" E_CHIKI,");
        sql.append(" E_SISNKAI");
        sql.append(" WHERE");
        sql.append(" E_SOTI.A_GENYOU_FLG = 1");
        // 装置群CDが指定有の場合
        if (paramBO.getKeyEnData().getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sql.append(" AND E_SOTI.A_SOTIGN_CD = ?");
        }
        // 装置種別群CDが指定有の場合
        if (paramBO.getKeyEnData().getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sql.append(" AND E_SOTI.A_SOTISBT_CD = ?");
        }
        // 装置資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiSotCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sql.append(" AND E_SOTI.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID");
        sql.append(" AND E_KIKIBILL.A_GENYOU_FLG = 1");
        // ビル資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiBillCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW) {
            sql.append(" AND E_KIKIBILL.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_SOTI.A_SOTI_ID = E_CHIKI.A_SOTI_ID");
        sql.append(" AND E_CHIKI.A_TM2_FLG = 1");
        // 警報内容CDが指定有の場合
        if (keihouListBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            sql.append(" AND E_CHIKI.A_KEIHOU_CD IN (");
            for (int i = 0; i < paramBO.getKeihouNaiyoList().size(); i++) {
                // 初回は？を付けない
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append    (")");
            sql.append(" AND E_CHIKI.A_TM2_KHSBT_CD <= 6");
        // 警報内容CDが指定無の場合
        } else {
            sql.append(" AND E_CHIKI.A_TM1_KHSBT_CD IN (");
            for (int i = 0; i < paramBO.getKeihouNaiyoList().size(); i++) {
                // 初回は？を付けない
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append    (")");
        }
        sql.append(" AND E_SOTI.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
        sql.append(" AND E_SISNKAI.A_GENYOU_FLG =1");
        sql.append(" AND E_SISNKAI.A_GYK_FLG = 0) S,");
        sql.append(SELECT_SQL_SC);
        sql.append(" WHERE A.SC_CD = S.SC_CD");
        sql.append(" GROUP BY S.KEIHOU_CD, S.KEIHOUSBT_CD, A.SC_CD");
        return sql.toString();
    }

    /**
     * <p>[概 要] 監視上限のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String sqlKanshiUp(IBusinessObject bo) {

        // リクエストBOを使用
        OpeFstActSptComComboListGetReqBO paramBO = (OpeFstActSptComComboListGetReqBO) bo;
        // 警報内容リストの取得（判定用に先頭レコードを取得
        OpeFstActSptComKeihouNaiyoListBO keihouListBO
            = (OpeFstActSptComKeihouNaiyoListBO)paramBO.getKeihouNaiyoList().get(0);
        StringBuffer sql = null;
        sql = new StringBuffer();

        sql.append("SELECT");
        sql.append(" S.KEIHOU_CD AS KEIHOU_CD,");
        sql.append(" S.KEIHOUSBT_CD AS KEIHOUSBT_CD,");
        sql.append(" A.SC_CD AS SC_CD,");
        sql.append(" COUNT(S.KEISOKU_ID) AS KEIHO_NUM");
        sql.append(" FROM");
        sql.append(" (SELECT");
        sql.append(HINT_KANSHI_UP);
        sql.append(" E_SOTI.A_SC_CD AS SC_CD,");
        sql.append(" E_KEISOKU.A_KN_UP_KHSBT_CD AS KEIHOUSBT_CD,");
        // 警報内容CDが指定有の場合
        if (keihouListBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            sql.append(" E_KEISOKU.A_KEISOKU_CD AS KEIHOU_CD,");
        // 警報内容CDが指定無の場合
        } else {
            sql.append(" 999999 AS KEIHOU_CD,");
        }
        sql.append(" E_KEISOKU.A_KEISOKU_ID AS KEISOKU_ID");
        sql.append(" FROM");
        sql.append(" E_SOTI,");
        sql.append(" E_KIKIBILL,");
        sql.append(" E_KEISOKU,");
        sql.append(" E_SISNKAI");
        sql.append(" WHERE");
        sql.append(" E_SOTI.A_GENYOU_FLG = 1");
        // 装置群CDが指定有の場合
        if (paramBO.getKeyEnData().getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sql.append(" AND E_SOTI.A_SOTIGN_CD = ?");
        }
        // 装置種別群CDが指定有の場合
        if (paramBO.getKeyEnData().getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sql.append(" AND E_SOTI.A_SOTISBT_CD = ?");
        }
        // 装置資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiSotCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sql.append(" AND E_SOTI.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID");
        sql.append(" AND E_KIKIBILL.A_GENYOU_FLG = 1");
        // ビル資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiBillCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW) {
            sql.append(" AND E_KIKIBILL.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_SOTI.A_SOTI_ID = E_KEISOKU.A_SOTI_ID");
        sql.append(" AND E_KEISOKU.A_KN_UP_FLG = 1");
        // 警報内容CDが指定有の場合
        if (keihouListBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            sql.append(" AND E_KEISOKU.A_KEISOKU_CD IN (");
            for (int i = 0; i < paramBO.getKeihouNaiyoList().size(); i++) {
                // 初回は？を付けない
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append    (")");
            sql.append(" AND E_KEISOKU.A_KN_UP_KHSBT_CD <= 6");
        // 警報内容CDが指定無の場合
        } else {
            sql.append(" AND E_KEISOKU.A_KN_UP_KHSBT_CD IN (");
            for (int i = 0; i < paramBO.getKeihouNaiyoList().size(); i++) {
                // 初回は？を付けない
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append    (")");
        }
        sql.append(" AND E_SOTI.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
        sql.append(" AND E_SISNKAI.A_GENYOU_FLG =1");
        sql.append(" AND E_SISNKAI.A_GYK_FLG = 0) S,");
        sql.append(SELECT_SQL_SC);
        sql.append(" WHERE A.SC_CD = S.SC_CD");
        sql.append(" GROUP BY S.KEIHOU_CD, S.KEIHOUSBT_CD, A.SC_CD");
        return sql.toString();
    }

    /**
     * <p>[概 要] 監視下限のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String sqlKanshiDown(IBusinessObject bo) {

        // リクエストBOを使用
        OpeFstActSptComComboListGetReqBO paramBO = (OpeFstActSptComComboListGetReqBO) bo;
        // 警報内容リストの取得（判定用に先頭レコードを取得
        OpeFstActSptComKeihouNaiyoListBO keihouListBO
            = (OpeFstActSptComKeihouNaiyoListBO)paramBO.getKeihouNaiyoList().get(0);
        StringBuffer sql = null;
        sql = new StringBuffer();

        sql.append("SELECT");
        sql.append(" S.KEIHOU_CD AS KEIHOU_CD,");
        sql.append(" S.KEIHOUSBT_CD AS KEIHOUSBT_CD,");
        sql.append(" A.SC_CD AS SC_CD,");
        sql.append(" COUNT(S.KEISOKU_ID) AS KEIHO_NUM");
        sql.append(" FROM");
        sql.append(" (SELECT");
        sql.append(HINT_KANSHI_DOWN);
        sql.append(" E_SOTI.A_SC_CD AS SC_CD,");
        sql.append(" E_KEISOKU.A_KN_DN_KHSBT_CD AS KEIHOUSBT_CD,");
        // 警報内容CDが指定有の場合
        if (keihouListBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            sql.append(" E_KEISOKU.A_KEISOKU_CD AS KEIHOU_CD,");
        // 警報内容CDが指定無の場合
        } else {
            sql.append(" 999999 AS KEIHOU_CD,");
        }
        sql.append(" E_KEISOKU.A_KEISOKU_ID AS KEISOKU_ID");
        sql.append(" FROM");
        sql.append(" E_SOTI,");
        sql.append(" E_KIKIBILL,");
        sql.append(" E_KEISOKU,");
        sql.append(" E_SISNKAI");
        sql.append(" WHERE");
        sql.append(" E_SOTI.A_GENYOU_FLG = 1");
        // 装置群CDが指定有の場合
        if (paramBO.getKeyEnData().getSotignCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
            sql.append(" AND E_SOTI.A_SOTIGN_CD = ?");
        }
        // 装置種別群CDが指定有の場合
        if (paramBO.getKeyEnData().getSotisbtCdw() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
            sql.append(" AND E_SOTI.A_SOTISBT_CD = ?");
        }
        // 装置資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiSotCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
            sql.append(" AND E_SOTI.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID");
        sql.append(" AND E_KIKIBILL.A_GENYOU_FLG = 1");
        // ビル資産管理会社CD
        if (paramBO.getKeyEnData().getSisnkaiBillCdw()
                != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW) {
            sql.append(" AND E_KIKIBILL.A_SISNKAI_CD = ?");
        }
        sql.append(" AND E_SOTI.A_SOTI_ID = E_KEISOKU.A_SOTI_ID");
        sql.append(" AND E_KEISOKU.A_KN_DN_FLG = 1");
        // 警報内容CDが指定有の場合
        if (keihouListBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            sql.append(" AND E_KEISOKU.A_KEISOKU_CD IN (");
            for (int i = 0; i < paramBO.getKeihouNaiyoList().size(); i++) {
                // 初回は？を付けない
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append    (")");
            sql.append(" AND E_KEISOKU.A_KN_DN_KHSBT_CD <= 6");
        // 警報内容CDが指定無の場合
        } else {
            sql.append(" AND E_KEISOKU.A_KN_DN_KHSBT_CD IN (");
            for (int i = 0; i < paramBO.getKeihouNaiyoList().size(); i++) {
                // 初回は？を付けない
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append    (")");
        }
        sql.append(" AND E_SOTI.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");
        sql.append(" AND E_SISNKAI.A_GENYOU_FLG =1");
        sql.append(" AND E_SISNKAI.A_GYK_FLG = 0) S,");
        sql.append(SELECT_SQL_SC);
        sql.append(" WHERE A.SC_CD = S.SC_CD");
        sql.append(" GROUP BY S.KEIHOU_CD, S.KEIHOUSBT_CD, A.SC_CD");
        return sql.toString();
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
        // コンボ・一覧リスト取得要求BOを使用
        OpeFstActSptComComboListGetReqBO paramBO = (OpeFstActSptComComboListGetReqBO) bo;
        // 警報内容リストの取得（判定用に先頭レコードを取得）
        OpeFstActSptComKeihouNaiyoListBO keihouListBO
            = (OpeFstActSptComKeihouNaiyoListBO)paramBO.getKeihouNaiyoList().get(0);

        // バインドパラメータのカウント用
        int paramIndex = 1;
        // CW32-0400 SI修正開始
//        // 警報種別通信異常の場合
//        // AND 警報内容CDが未設定 の場合
//        // AND (警報識別CDが1（地気変化通知）の場合
//        // OR 警報識別CDが4（マクロ警報）の場合
//        // OR (警報識別CDが3（時間しきい値警報）の場合 AND 警報識別詳細CDが5（時間しきい値1）の場合)
//        // OR (警報識別CDが3（時間しきい値警報）の場合 AND 警報識別詳細CDが6（時間しきい値2）の場合)
//        // OR (警報識別CDが2（計測しきい値警報）の場合 AND 警報識別詳細CDが1（監視上限）の場合)
//        // OR (警報識別CDが2（計測しきい値警報）の場合 AND 警報識別詳細CDが2（監視下限）の場合))
//        if (keihouListBO.getKeihousbtCd() != 3
//                && keihouListBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW
//                && (keihouListBO.getKeihouSibtCd() == KeihoSibtCdConstants.CHANGE_GROUND
//                || keihouListBO.getKeihouSibtCd() == KeihoSibtCdConstants.MACRO
//                || (keihouListBO.getKeihouSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD
//                && keihouListBO.getKeihouSistCd() == KeihoSistCdConstants.TIME_THRHID1)
//                || (keihouListBO.getKeihouSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD
//                && keihouListBO.getKeihouSistCd() == KeihoSistCdConstants.TIME_THRHID2)
//                || (keihouListBO.getKeihouSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
//                && keihouListBO.getKeihouSistCd() == KeihoSistCdConstants.MONITOR_MAX)
//                || (keihouListBO.getKeihouSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
//                && keihouListBO.getKeihouSistCd() == KeihoSistCdConstants.MONITOR_MIN))) {

        // 警報内容CDが指定有の場合
      if (keihouListBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
      //CW32-0400 SI修正終了

            // 装置群CDが指定有の場合
            if (paramBO.getKeyEnData().getSotignCdw()
                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
                ps.setInt(paramIndex, paramBO.getKeyEnData().getSotignCdw());
                paramIndex++;
            }
            // 装置種別群CDが指定有の場合
            if (paramBO.getKeyEnData().getSotisbtCdw()
                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
                ps.setInt(paramIndex, paramBO.getKeyEnData().getSotisbtCdw());
                paramIndex++;
            }
            // 装置資産管理会社CDが指定有の場合
            if (paramBO.getKeyEnData().getSisnkaiSotCdw()
                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
                ps.setInt(paramIndex, paramBO.getKeyEnData().getSisnkaiSotCdw());
                paramIndex++;
            }
            // ビル資産管理会社CDが指定有の場合
            if (paramBO.getKeyEnData().getSisnkaiBillCdw()
                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW) {
                ps.setInt(paramIndex, paramBO.getKeyEnData().getSisnkaiBillCdw());
                paramIndex++;
            }
            // 警報内容CDが指定有の場合
            if (keihouListBO.getKeihouCd()
                    != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
                // 警報内容CD
                for (int i = 0; paramBO.getKeihouNaiyoList().size() > i; i++) {
                    // 警報内容リストを順番にセットしていく
                    keihouListBO = new OpeFstActSptComKeihouNaiyoListBO();
                    keihouListBO = (OpeFstActSptComKeihouNaiyoListBO)paramBO.getKeihouNaiyoList().get(i);
                    ps.setInt(paramIndex, keihouListBO.getKeihouCd());
                    paramIndex++;
                }
            }
            ps.setInt(paramIndex, paramBO.getOpcSbtCd());
        } else {
            // 警報種別通信異常の場合
            if (keihouListBO.getKeihousbtCd() == 3) {
                ps.setInt(paramIndex, paramBO.getOpcSbtCd());
                paramIndex++;
                for (int i = 0; i < 4; i++) {
                    // 装置群CDが指定有の場合
                    if (paramBO.getKeyEnData().getSotignCdw()
                            != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
                        ps.setInt(paramIndex, paramBO.getKeyEnData().getSotignCdw());
                        paramIndex++;
                    }
                    // 装置種別群CDが指定有の場合
                    if (paramBO.getKeyEnData().getSotisbtCdw()
                            != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
                        ps.setInt(paramIndex, paramBO.getKeyEnData().getSotisbtCdw());
                        paramIndex++;
                    }
                    // 装置資産管理会社CDが指定有の場合
                    if (paramBO.getKeyEnData().getSisnkaiSotCdw()
                            != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
                        ps.setInt(paramIndex, paramBO.getKeyEnData().getSisnkaiSotCdw());
                        paramIndex++;
                    }
                    // ビル資産管理会社CDが指定有の場合
                    if (paramBO.getKeyEnData().getSisnkaiBillCdw()
                            != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW) {
                        ps.setInt(paramIndex, paramBO.getKeyEnData().getSisnkaiBillCdw());
                        paramIndex++;
                    }
                }
            // 警報種別通信異常以外の場合
            } else {
                for (int i = 0; i < 6; i++) {
                    // 装置群CDが指定有の場合
                    if (paramBO.getKeyEnData().getSotignCdw()
                            != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT) {
                        ps.setInt(paramIndex, paramBO.getKeyEnData().getSotignCdw());
                        paramIndex++;
                    }
                    // 装置種別群CDが指定有の場合
                    if (paramBO.getKeyEnData().getSotisbtCdw()
                            != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT) {
                        ps.setInt(paramIndex, paramBO.getKeyEnData().getSotisbtCdw());
                        paramIndex++;
                    }
                    // 装置資産管理会社CDが指定有の場合
                    if (paramBO.getKeyEnData().getSisnkaiSotCdw()
                            != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW) {
                        ps.setInt(paramIndex, paramBO.getKeyEnData().getSisnkaiSotCdw());
                        paramIndex++;
                    }
                    // ビル資産管理会社CDが指定有の場合
                    if (paramBO.getKeyEnData().getSisnkaiBillCdw()
                            != TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW) {
                        ps.setInt(paramIndex, paramBO.getKeyEnData().getSisnkaiBillCdw());
                        paramIndex++;
                    }
                    // 警報内容CDが指定無の場合
                    if (keihouListBO.getKeihouCd()
                            == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
                        // 警報種別CD
                        for (int j = 0; paramBO.getKeihouNaiyoList().size() > j; j++) {
                            // 警報内容リストを順番にセットしていく
                            keihouListBO = new OpeFstActSptComKeihouNaiyoListBO();
                            keihouListBO = (OpeFstActSptComKeihouNaiyoListBO)paramBO.getKeihouNaiyoList().get(j);
                            ps.setInt(paramIndex, keihouListBO.getKeihousbtCd());
                            paramIndex++;
                        }
                    }
                    ps.setInt(paramIndex, paramBO.getOpcSbtCd());
                    paramIndex++;
                }
            }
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

        // 返却用リスト
        List list = new ArrayList();

        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);
          // 取得数分、ループする
          while (rsWrap.next()) {
              // サービスセンタコンボリストBO
              TaiouNoticeInfoWizJokenTenkaiScCntListBO row = new TaiouNoticeInfoWizJokenTenkaiScCntListBO();
              // 警報内容CD
              row.setKeihouCd(rsWrap.getInt("KEIHOU_CD"));
              // 警報種別CD
              row.setKeihouSbtCd(rsWrap.getInt("KEIHOUSBT_CD"));
              // サービスセンタCD
              row.setScCd(rsWrap.getInt("SC_CD"));
              // サービスセンタごとの地気の数
              row.setCount(rsWrap.getInt("KEIHO_NUM"));

              // リストにSQL取得結果を結合する
              list.add(row);
          }
        }
        return list;
    }
}