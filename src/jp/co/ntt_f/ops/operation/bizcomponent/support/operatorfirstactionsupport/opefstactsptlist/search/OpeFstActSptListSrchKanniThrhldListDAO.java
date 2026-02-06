package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.search;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KanniKubunConstants;
import jp.co.ntt_f.ops.common.constants.KanninStsCdConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.KyokuseiConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
// CW32-0378 SI追加開始
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetResBO;
// CW32-0378 SI追加終了
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListSrchReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListKanniThrhldListBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 簡易しきい値一覧検索DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/01 CW32-0378SI 修正</p>
 * <p>[履 歴] 2008/04/11 CW32-0460SI 修正</p>
 * <p>[履 歴] 2008/04/14 CW32-0465SI 修正</p>
 * <p>[履 歴] 2008/04/23 CW32-0489SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 富永　賢士 初版
 * @author 2008/04/01 平山  剛士 CW32-0378SI修正
 * @author 2008/04/11 平山  剛士 CW32-0460SI修正
 * @author 2008/04/14 富永　賢士 CW32-0465SI修正
 * @author 2008/04/23 富永　賢士 CW32-0489SI修正
 */

public class OpeFstActSptListSrchKanniThrhldListDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListSrchKanniThrhldListDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易しきい値一覧検索DAO";

    /**
     * プログラム名です。
     */
    private static final String PROGRAM_NAME = "OpeFstActSptListSrchKanniThrhldListDAO";

    /**
     * ヒント句（個別監視）です。
     */
    private static final String HINT_TMP_INDIVIDUAL =
        " LEADING(E_KTERM_KOAREA)"
        + " INDEX(E_KTERM_KOAREA E_KTERM_KOAREA_N1)"
        + " INDEX(E_KANNI_THRHLD E_KANNI_THRHLD_U1)"
        + " INDEX(E_EIGYO E_EIGYO_N1 )"
        + " INDEX(E_SC E_SC_N1)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1 )"
        + " INDEX(E_STFOOR E_STFOOR_P)"
        + " INDEX(E_SOTI E_SOTI_N1 )"
        + " INDEX(E_KEISOKU E_KEISOKU_N1 )"
        + " INDEX(E_KEISOKUNAIYO E_KEISOKUNAIYO_P)"
        + " INDEX(E_KEISOKU_TANI E_KEISOKU_TANI_P)"
        + " USE_NL(E_EIGYO E_KIKIBILL E_SC E_SOTI E_STFOOR"
        + " E_KEISOKUNAIYO E_KEISOKU E_KEISOKU_TANI M_CODE E_KANNI_THRHLD)";

    /**
     * ヒント句（基本監視）です。
     */
    private static final String HINT_TMP_BASIC =
        " LEADING(E_KANNI_THRHLD)"
        + " INDEX(E_KANNI_THRHLD E_KANNI_THRHLD_U1)"
        + " INDEX(E_EIGYO E_EIGYO_N1 )"
        + " INDEX(E_SC E_SC_N1)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1 )"
        + " INDEX(E_STFOOR E_STFOOR_P)"
        + " INDEX(E_SOTI E_SOTI_N1 )"
        + " INDEX(E_KEISOKU E_KEISOKU_N1 )"
        + " INDEX(E_KEISOKUNAIYO E_KEISOKUNAIYO_P)"
        + " INDEX(E_KEISOKU_TANI E_KEISOKU_TANI_P)"
        + " USE_NL(E_EIGYO E_KIKIBILL E_SC E_SOTI E_STFOOR"
        + " E_KEISOKUNAIYO E_KEISOKU E_KEISOKU_TANI M_CODE)";

    // CW32-0378 SI修正開始
    /**
     * ヒント句（ピンポイント）です。
     */
    private static final String HINT_TMP_PINPOINT =
        " LEADING(E_PIN_PNT)"
        + " INDEX(E_PIN_PNT E_PIN_PNT_N1)"
        + " INDEX(E_KANNI_THRHLD E_KANNI_THRHLD_U1)"
        + " INDEX(E_EIGYO E_EIGYO_N1 )"
        + " INDEX(E_SC E_SC_N1)"
        + " INDEX(E_STFOOR E_STFOOR_P)"
        + " INDEX(E_KEISOKUNAIYO E_KEISOKUNAIYO_P)"
        + " INDEX(E_KEISOKU_TANI E_KEISOKU_TANI_P)"
        + " INDEX(E_KIKIBILL E_KIKIBILL_N1 )"
        + " INDEX(E_SOTI E_SOTI_N1 )"
        + " INDEX(E_KEISOKU E_KEISOKU_N1 )"
        + " USE_NL(E_EIGYO E_KIKIBILL E_SC E_SOTI E_STFOOR"
        + " E_KEISOKUNAIYO E_KEISOKU E_KEISOKU_TANI M_CODE E_KANNI_THRHLD)";
    // CW32-0378 SI修正終了

    /**
     * ヒント句（ビルランク取得）です。
     */
    private static final String HINT_TMP_SUB =
        " INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_N1)";

    /**
     * ヒント句（個別監視）の作成です。
     */
    private static final String HINT_INDIVIDUAL =
        DBUtil.createSelHint(HINT_TMP_INDIVIDUAL, PROGRAM_NAME);

    /**
     * ヒント句（基本監視）の作成です。
     */
    private static final String HINT_BASIC =
        DBUtil.createSelHint(HINT_TMP_BASIC, PROGRAM_NAME);

    // CW32-0378 SI修正開始
    /**
     * ヒント句（ピンポイント）の作成です。
     */
    private static final String HINT_PINPOINT =
        DBUtil.createSelHint(HINT_TMP_PINPOINT, PROGRAM_NAME);
    // CW32-0378 SI修正終了

    /**
     * ヒント句（ビル取得）の作成です。
     */
    private static final String HINT_SUB =
        DBUtil.createSelHint(HINT_TMP_SUB, PROGRAM_NAME);

    /**
     * 簡易しきい値一覧検索用のSQL文です。（SELECT句）
     */
    private static final String SELECT_SQL =
         " E_KANNI_THRHLD.A_KANNI_SHIKII_ID,"
        + " E_KANNI_THRHLD.A_KANNI_SHIKII_NM,"
        + " NVL(E_EIGYO.A_EIGYO_NM, '？？？？？') AS A_EIGYO_NM,"
        + " NVL(E_SC.A_SC_NM, '？？？？？？？？？？') AS A_SC_NM,"
        + " NVL(M_CODE.A_CODE_PROP_NM, '？') AS A_CODE_PROP_NM,"
        + " NVL(E_KIKIBILL.A_BILL_NM, '？？？？？？？？？？？？') AS A_BILL_NM,"
        + " NVL(E_STFOOR.A_FLOOR_NM, '？？？？？') AS A_FLOOR_NM,"
        + " NVL(E_SOTI.A_SOT_NM1, '？？？？？？？？？？？？？？？') AS A_SOT_NM1,"
        // CW32-0465 SI修正開始
        // + " NVL(E_SOTI.A_SOT_NM2, '？？？？？？？？？？？？？？？') AS A_SOT_NM2,"
        + "E_SOTI.A_SOT_NM2 AS A_SOT_NM2,"
        // CW32-0465 SI修正終了
        + " E_SOTI.A_GOKI,"
        + " NVL(E_KEISOKUNAIYO.A_KEISOKU_NM, '？？？？？？？？') AS A_KEISOKU_NM,"
        + " E_KEISOKU_TANI.A_KYOKUSEI,"
        + " NVL(E_KEISOKU_TANI.A_KEISOKUTANI_NM, '　') AS A_KEISOKUTANI_NM,"
        + " E_KANNI_THRHLD.A_KANNI_UP_VALUE,"
        + " E_KANNI_THRHLD.A_KANNIN_UP_KEIZOKU,"
        + " E_KANNI_THRHLD.A_KANNI_DOWN_VALUE,"
        + " E_KANNI_THRHLD.A_KANNIN_DOWN_KEIZOKU,"
        + " E_KANNI_THRHLD.A_KANNIN_STS_CD,"
        + " E_KANNI_THRHLD.A_KANNI_KUBUN";

    /**
     * 簡易しきい値一覧検索用のSQL文です。（FROM句）
     */
    private static final String SELECT_FROM =
        " E_EIGYO,"
        + " E_KIKIBILL,"
        + " E_SC ,"
        + " E_SOTI,"
        + " E_STFOOR,"
        + " E_KANNI_THRHLD,"
        + " E_KEISOKUNAIYO,"
        + " E_KEISOKU,"
        + " E_KEISOKU_TANI,"
        + " ( SELECT "
        + HINT_SUB
        + "     A_CODE_PROP,"
        + "     A_CODE_PROP_NM"
        + "   FROM"
        + "     E_MULTIPURP_CODE"
        + "   WHERE"
        + "     A_MULTCODE_ID = '002013') M_CODE";

    /**
     * 簡易しきい値一覧検索用のSQL文です。（WHERE句）
     */
    private static final String SELECT_SQL_WHERE =
        "E_KANNI_THRHLD.A_BILL_ID        = E_KIKIBILL.A_BILL_ID(+) AND"
        + " E_KIKIBILL.A_GENYOU_FLG(+)      = 1 AND"
        + " E_KANNI_THRHLD.A_SOTI_ID        = E_SOTI.A_SOTI_ID(+) AND"
        + " E_SOTI.A_GENYOU_FLG(+)          = 1 AND"
        + " E_KANNI_THRHLD.A_KEISOKU_CD     = E_KEISOKUNAIYO.A_KEISOKU_CD(+) AND"
        + " E_KANNI_THRHLD.A_SOTI_ID        = E_KEISOKU.A_SOTI_ID(+) AND"
        + " E_KANNI_THRHLD.A_KEISOKU_CD     = E_KEISOKU.A_KEISOKU_CD(+) AND"
        + " E_SOTI.A_FLOOR_CD               = E_STFOOR.A_FLOOR_CD(+) AND"
        + " E_KIKIBILL.A_EIGYO_CD           = E_EIGYO.A_EIGYO_CD(+) AND"
        + " E_EIGYO.A_GENYOU_FLG(+)         = 1 AND"
        + " E_KIKIBILL.A_SC_CD              = E_SC.A_SC_CD(+) AND"
        + " E_SC.A_GENYOU_FLG(+)            = 1 AND"
        + " TO_CHAR(E_KIKIBILL.A_BLRANK_CD) = M_CODE.A_CODE_PROP(+) AND"
        + " E_KEISOKU.A_KEISOKUTANI_CD      = E_KEISOKU_TANI.A_KEISOKUTANI_CD(+)"
        + " ORDER BY E_KANNI_THRHLD.A_KANNI_SHIKII_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public OpeFstActSptListSrchKanniThrhldListDAO(String userId) {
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

        // オペレータ初動サポート一覧要求BO
        OpeFstActSptListSrchReqBO paramBO = (OpeFstActSptListSrchReqBO) bo;

        StringBuffer sb = new StringBuffer(" SELECT ");

        // 個別監視の場合
        if (paramBO.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
            sb.append(HINT_INDIVIDUAL);
        // CW32-0378 SI修正開始
        // ピンポイントの場合
        } else if (paramBO.getKansiFlg() == OpeFstActSptComComboListGetResBO.KANSI_FLG_PINPOINT) {
            sb.append(HINT_PINPOINT);
        // CW32-0378 SI修正終了
        } else {
            sb.append(HINT_BASIC);
        }
        sb.append(SELECT_SQL);
        sb.append(" FROM ");
        // 個別監視の場合
        if (paramBO.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
            sb.append(" E_KTERM_KOAREA,");
        // CW32-0378 SI修正開始
        // ピンポイントの場合
        } else if (paramBO.getKansiFlg() == OpeFstActSptComComboListGetResBO.KANSI_FLG_PINPOINT) {
            sb.append(" E_PIN_PNT,");
        // CW32-0378 SI修正終了
        }
        sb.append(SELECT_FROM);
        sb.append(" WHERE ");
        // 個別監視の場合
        if (paramBO.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
            sb.append(" E_KTERM_KOAREA.A_TERM_ID = ? AND ");
            sb.append(" E_KIKIBILL.A_BILL_ID = E_KTERM_KOAREA.A_BILL_ID AND ");
        // CW32-0378 SI修正開始
        // ピンポイントの場合
        } else if (paramBO.getKansiFlg() == OpeFstActSptComComboListGetResBO.KANSI_FLG_PINPOINT) {
            sb.append(" E_PIN_PNT.A_TERM_ID = ? AND ");
            sb.append(" E_KIKIBILL.A_BILL_ID = E_PIN_PNT.A_BILL_ID AND ");
        // CW32-0378 SI修正終了
        }
        sb.append(SELECT_SQL_WHERE);

        return sb.toString();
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

        // オペレータ初動サポート一覧要求BO
        OpeFstActSptListSrchReqBO paramBO = (OpeFstActSptListSrchReqBO) bo;

        // CW32-0378 SI修正開始
        // 個別監視の場合
        // if (paramBO.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
        // 個別監視、ピンポイントの場合
        if (paramBO.getKansiFlg() == KansiFlagConstants.INDIVIDUAL
                || paramBO.getKansiFlg() == OpeFstActSptComComboListGetResBO.KANSI_FLG_PINPOINT) {
            // 電文中の端末管理ID
            ps.setString(1, paramBO.getTermId());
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

        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);
            while (rsWrap.next()) {
                // 簡易しきい値一覧リストBO
                OpeFstActSptListKanniThrhldListBO row = new OpeFstActSptListKanniThrhldListBO();

                // SQL取得結果設定
                row.setKanniShikiiId(rsWrap.getLong("A_KANNI_SHIKII_ID"));
                row.setKanniShikiiNm(rsWrap.getString("A_KANNI_SHIKII_NM"));
                row.setKanniKubun(rsWrap.getInt("A_KANNI_KUBUN"));

                // ビルの編集
                String blrank = rsWrap.getString("A_CODE_PROP_NM");
                      // ビルランク一般（全角スペース）の場合、左詰め""する
                if (PaddingCharConstants.DOUBLE_PADDING_CHAR.equals(blrank)) {
                    blrank = "";
                }
                row.setBillNmDisp(rsWrap.getString("A_EIGYO_NM") + PaddingCharConstants.DOUBLE_SLASH_CHAR
                    + rsWrap.getString("A_SC_NM") + PaddingCharConstants.DOUBLE_SLASH_CHAR
                    + blrank
                    + rsWrap.getString("A_BILL_NM"));

                // 装置の編集
                // 号器の編集
                String goki = rsWrap.getString("A_GOKI");
                if (goki == null) {
                    goki = "????";
                }
                // CW32-0465 SI修正開始
                // if (!rsWrap.getString("A_SOT_NM2").equals("？？？？？？？？？？？？？？？")) {
                if (rsWrap.getString("A_SOT_NM2") != null && rsWrap.getString("A_SOT_NM2").length() > 0) {
                // CW32-0465 SI修正終了
                    row.setSotNmDisp(rsWrap.getString("A_FLOOR_NM") + PaddingCharConstants.DOUBLE_SLASH_CHAR
                            + rsWrap.getString("A_SOT_NM1") + PaddingCharConstants.PADDING_CHAR
                            + rsWrap.getString("A_SOT_NM2") + PaddingCharConstants.PADDING_CHAR
                            + goki);
                } else {
                    row.setSotNmDisp(rsWrap.getString("A_FLOOR_NM") + PaddingCharConstants.DOUBLE_SLASH_CHAR
                            + rsWrap.getString("A_SOT_NM1") + PaddingCharConstants.PADDING_CHAR
                            + goki);
                }

                // 上限・下限の編集
                int kanniKubun = row.getKanniKubun();
                String kyokusei = rsWrap.getString("A_KYOKUSEI");
                // 極性がnullの場合、半角?を設定
                if (kyokusei == null) {
                    kyokusei = PaddingCharConstants.SINGLE_QUEST;
                // 極性が0:+の場合、半角スペースを設定
                } else if (KyokuseiConstants.PLUS.equals(kyokusei)) {
                    kyokusei = PaddingCharConstants.PADDING_CHAR;
                // 極性が1:-の場合、"-"を設定
                } else if (KyokuseiConstants.MINUS.equals(kyokusei)) {
                    kyokusei = PaddingCharConstants.SINGLE_HYPHEN;
                }
                // 簡易しきい値指定区分が1:上限値のみ、3:両方有効の場合
                if (kanniKubun == KanniKubunConstants.MAX_THRHLD || kanniKubun == KanniKubunConstants.MAX_MIN_THRHLD) {
                    int upKeizoku = rsWrap.getInt("A_KANNIN_UP_KEIZOKU");
                    String upKeizokuDisp = null;
                    // 継続時間の設定
                    if (upKeizoku == 0) {
                        upKeizokuDisp = "即時通知";
                    } else {
                        upKeizokuDisp = rsWrap.getInt("A_KANNIN_UP_KEIZOKU") + "分継続";
                    }
                    row.setKeisokuUpDisp(rsWrap.getString("A_KEISOKU_NM")
                        + "（上限）" + PaddingCharConstants.DOUBLE_KUTOUTEN_CHAR + kyokusei
                        + rsWrap.getBigDecimal("A_KANNI_UP_VALUE")
                        + rsWrap.getString("A_KEISOKUTANI_NM") + PaddingCharConstants.DOUBLE_KUTOUTEN_CHAR
                        + upKeizokuDisp);
                }
                // 簡易しきい値指定区分が2:下限値のみ、3:両方有効の場合
                if (kanniKubun == KanniKubunConstants.MIN_THRHLD || kanniKubun == KanniKubunConstants.MAX_MIN_THRHLD) {
                    // 継続時間の設定
                    int downKeizoku = rsWrap.getInt("A_KANNIN_DOWN_KEIZOKU");
                    String downKeizokuDisp = null;
                    if (downKeizoku == 0) {
                        downKeizokuDisp = "即時通知";
                    } else {
                        downKeizokuDisp = rsWrap.getInt("A_KANNIN_DOWN_KEIZOKU") + "分継続";
                    }
                    row.setKeisokuDownDisp(rsWrap.getString("A_KEISOKU_NM")
                        + "（下限）" + PaddingCharConstants.DOUBLE_KUTOUTEN_CHAR + kyokusei
                        + rsWrap.getBigDecimal("A_KANNI_DOWN_VALUE")
                        + rsWrap.getString("A_KEISOKUTANI_NM") + PaddingCharConstants.DOUBLE_KUTOUTEN_CHAR
                        + downKeizokuDisp);
                }

                // 簡易しきい値ステータスの編集
                row.setKanniStsCd(rsWrap.getInt("A_KANNIN_STS_CD"));
                switch (row.getKanniStsCd()) {
                // CW32-0460 SI追加開始
                case KanninStsCdConstants.DEVIATED_NOTICE_ALARM_CONFIRM:
                // breakはしない
                // CW32-0460 SI追加終了
                case KanninStsCdConstants.END_NOTICE_ALARM_CONFIRM:
                    // 2or4:終了通知済（アラーム確認待ち）
                    row.setKanniStsCdDisp("アラーム確認待ち");
                    break;
                case KanninStsCdConstants.TIMEOUT_NO_TARGET_EQUIP:
                // CW32-0489 SI追加開始
                case KanninStsCdConstants.END_NO_TARGET_EQUIP:
                case KanninStsCdConstants.END_CONFIRM_NO_TARGET_EQUIP:
                    // breakはしない
                    // 5:タイムアウト時対象装置なし
                    // 6:終了済(対象装置なし)
                    // 7:終了通知済み（対象装置なし）
                // CW32-0489 SI追加終了
                    row.setKanniStsCdDisp("");
                    break;
                case KanninStsCdConstants.REGINT_MEAS_ERR_SYSTEM_TRBL:
                    // 8:定間隔計測開始時エラー（システム異常）
                    row.setKanniStsCdDisp("しきい値監視失敗\n（システム異常）");
                    break;
                case KanninStsCdConstants.REGINT_MEAS_ERR_NO_TARGET_EQUIP:
                    // 9:定間隔計測開始時エラー（対象装置なし）
                    row.setKanniStsCdDisp("しきい値監視失敗\n（対象ＲＥなし）");
                    break;
                case KanninStsCdConstants.REGINT_MEAS_ERR_REQ_NUM_ERR:
                    // 11:定間隔計測開始時エラー（要求数制限エラー）
                    row.setKanniStsCdDisp("しきい値監視失敗\n（要求数オーバー）");
                    break;
                default:
                    row.setKanniStsCdDisp("");
                     break;
                }

                // リストにSQL取得結果を追加する
                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: OpeFstActSptListSrchKanniThrhldListDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
