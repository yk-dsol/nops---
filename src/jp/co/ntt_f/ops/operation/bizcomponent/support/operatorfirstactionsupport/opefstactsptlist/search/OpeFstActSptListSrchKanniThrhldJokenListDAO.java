package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.search;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KanniKubunConstants;
import jp.co.ntt_f.ops.common.constants.KyokuseiConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListKanniThrhldJokenListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListSrchReqBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 簡易しきい値条件詳細一覧検索DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/14 CW32-0465SIバグ修正</p>
 * <p>[履 歴] 2008/04/16 CW32-0471SIバグ修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 富永　賢士 初版
 * @author 2008/04/14 富永　賢士 CW32-0465SI修正
 * @author 2008/04/16 富永　賢士 CW32-0471SI修正
 */

public class OpeFstActSptListSrchKanniThrhldJokenListDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListSrchKanniThrhldJokenListDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易しきい値条件詳細一覧検索DAO";

    /**
     * プログラム名です。
     */
    private static final String PROGRAM_NAME = "OpeFstActSptListSrchKanniThrhldJokenListDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP =
        "LEADING(E_KANNI_THRHLD)"
        + "INDEX(E_KANNI_THRHLD E_KANNI_THRHLD_P)"
        + "INDEX(E_EIGYO E_EIGYO_N1 )"
        + "INDEX(E_KIKIBILL E_KIKIBILL_N1 )"
        + "INDEX(E_SOTI E_SOTI_N1 )"
        + "INDEX(E_KEISOKU E_KEISOKU_N1 )"
        + "INDEX(E_SC E_SC_N1)"
        + "INDEX(E_STFOOR E_STFOOR_P)"
        + "INDEX(E_KEISOKUNAIYO E_KEISOKUNAIYO_P)"
        + "INDEX(E_KEISOKU_TANI E_KEISOKU_TANI_P)"
        // CW32-0471 SI修正開始
        //+ "USE_NL(E_EIGYO E_KIKIBILL E_SC E_SOTI E_STFOOR E_KEISOKUNAIYO E_KEISOKU E_KEISOKU_TANI M_CODE)";
        + "INDEX(E_SISNKAI E_SISNKAI_N1)"
        + "USE_NL(E_EIGYO E_KIKIBILL E_SC E_SOTI E_STFOOR E_KEISOKUNAIYO E_KEISOKU E_KEISOKU_TANI M_CODE E_SISNKAI)";
        // CW32-0471 SI修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP2 =
        " INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_N1) ";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT =
        DBUtil.createSelHint(HINT_TMP, PROGRAM_NAME);

    /**
     * ヒント句の作成です。
     */
    private static final String HINT2 =
        DBUtil.createSelHint(HINT_TMP2, PROGRAM_NAME);

    /**
     * 簡易しきい値条件詳細一覧検索用のSQL文です。
     */
    private static final String SELECT_SQL =
        " SELECT "
        + HINT
        + " NVL(E_EIGYO.A_EIGYO_NM, '？？？？？') AS A_EIGYO_NM,"
        + " NVL(E_SC.A_SC_NM, '？？？？？？？？？？') AS A_SC_NM,"
        + " NVL(M_CODE.A_CODE_PROP_NM, '？') AS A_CODE_PROP_NM,"
        + " NVL(E_KIKIBILL.A_BILL_NM, '？？？？？？？？？？？？') AS A_BILL_NM,"
        + " NVL(E_STFOOR.A_FLOOR_NM, '？？？？？') AS A_FLOOR_NM,"
        + " NVL(E_SOTI.A_SOT_NM1, '？？？？？？？？？？？？？？？') AS A_SOT_NM1,"
        // CW32-0465 SI修正開始
        // + " NVL(E_SOTI.A_SOT_NM2, '？？？？？？？？？？？？？？？') AS A_SOT_NM2,"
        + " E_SOTI.A_SOT_NM2 AS A_SOT_NM2,"
        // CW32-0465 SI修正終了
        + " E_SOTI.A_GOKI,"
        + " NVL(E_KEISOKUNAIYO.A_KEISOKU_NM, '？？？？？？？？') AS A_KEISOKU_NM,"
        + " E_KEISOKU_TANI.A_KYOKUSEI,"
        + " E_KANNI_THRHLD.A_KANNI_UP_VALUE,"
        + " NVL(E_KEISOKU_TANI.A_KEISOKUTANI_NM, '　') AS A_KEISOKUTANI_NM,"
        + " E_KANNI_THRHLD.A_KANNIN_UP_KEIZOKU,"
        + " E_KANNI_THRHLD.A_KANNI_DOWN_VALUE,"
        + " E_KANNI_THRHLD.A_KANNI_SHIKII_ID,"
        + " E_KANNI_THRHLD.A_KANNI_SHIKII_NM,"
        + " E_KANNI_THRHLD.A_KANNIN_DOWN_KEIZOKU,"
        + " E_KANNI_THRHLD.A_RENRAKU_NM,"
        + " E_KANNI_THRHLD.A_TUCHI_NM,"
        + " E_KANNI_THRHLD.A_END_YTI_TIME,"
        + " E_KANNI_THRHLD.A_KANNI_KUBUN,"
        + " E_KIKIBILL.A_BILL_ID,"
        + " E_SOTI.A_SOTI_ID,"
        + " E_KEISOKUNAIYO.A_KEISOKU_CD,"
        // CW32-0471 SI追加開始
        // + " E_KEISOKU_TANI.A_KEISOKUTANI_CD"
        + " E_KEISOKU_TANI.A_KEISOKUTANI_CD,"
        + " E_SISNKAI.A_GYK_FLG"
        // CW32-0471 SI追加終了
        + " FROM"
        + " E_EIGYO,"
        + " E_KIKIBILL,"
        + " E_SC,"
        + " E_SOTI,"
        + " E_STFOOR,"
        + " E_KANNI_THRHLD,"
        + " E_KEISOKUNAIYO,"
        + " E_KEISOKU,"
        + " E_KEISOKU_TANI,"
        + " ( SELECT "
        +     HINT2
        + "   A_CODE_PROP,"
        + "   A_CODE_PROP_NM"
        + "   FROM"
        + "   E_MULTIPURP_CODE"
        + "   WHERE"
        // CW32-0471 SI修正開始
        //+ "   A_MULTCODE_ID = '002013') M_CODE"
        + "   A_MULTCODE_ID = '002013') M_CODE, E_SISNKAI"
        // CW32-0471 SI修正終了
        + " WHERE"
        + " E_KANNI_THRHLD.A_KANNI_SHIKII_ID = ? AND"
        + " E_KANNI_THRHLD.A_BILL_ID         = E_KIKIBILL.A_BILL_ID(+) AND"
        + " E_KIKIBILL.A_GENYOU_FLG(+)       = 1 AND"
        + " E_KANNI_THRHLD.A_SOTI_ID         = E_SOTI.A_SOTI_ID(+) AND"
        + " E_SOTI.A_GENYOU_FLG(+)           = 1 AND"
        + " E_KANNI_THRHLD.A_KEISOKU_CD      = E_KEISOKUNAIYO.A_KEISOKU_CD(+) AND"
        + " E_KANNI_THRHLD.A_SOTI_ID         = E_KEISOKU.A_SOTI_ID(+) AND"
        + " E_KANNI_THRHLD.A_KEISOKU_CD      = E_KEISOKU.A_KEISOKU_CD(+) AND"
        + " E_SOTI.A_FLOOR_CD                = E_STFOOR.A_FLOOR_CD(+) AND"
        + " E_KIKIBILL.A_EIGYO_CD            = E_EIGYO.A_EIGYO_CD(+) AND"
        + " E_KIKIBILL.A_SC_CD               = E_SC.A_SC_CD(+) AND"
        + " E_EIGYO.A_GENYOU_FLG(+)          = 1 AND"
        + " E_SC.A_GENYOU_FLG(+)             = 1 AND"
        + " TO_CHAR(E_KIKIBILL.A_BLRANK_CD)  = M_CODE.A_CODE_PROP(+) AND"
        // CW32-0471 SI追加開始
        // + " E_KEISOKU.A_KEISOKUTANI_CD       = E_KEISOKU_TANI.A_KEISOKUTANI_CD(+)"
        + " E_KEISOKU.A_KEISOKUTANI_CD       = E_KEISOKU_TANI.A_KEISOKUTANI_CD(+) AND"
        + " E_SOTI.A_SISNKAI_CD              = E_SISNKAI.A_SISNKAI_CD(+) AND"
        + " E_SISNKAI.A_GENYOU_FLG(+)        = 1"
        // CW32-0471 SI追加終了
        + " ORDER BY E_KANNI_THRHLD.A_KANNI_SHIKII_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public OpeFstActSptListSrchKanniThrhldJokenListDAO(String userId) {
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

        return SELECT_SQL;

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

        // 電文中の簡易しきい値管理ID
         ps.setLong(1, paramBO.getSrchId());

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
                // 簡易しきい値条件詳細リストBO
                OpeFstActSptListKanniThrhldJokenListBO row = new OpeFstActSptListKanniThrhldJokenListBO();

                // SQL取得結果設定
                row.setKanniShikiiId(rsWrap.getLongNull("A_KANNI_SHIKII_ID"));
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

                // 連絡先の設定
                row.setRenrakuNm("連絡先：" + rsWrap.getString("A_RENRAKU_NM"));
                // 通知内容の設定
                row.setTuchiNm("通知内容：" + rsWrap.getString("A_TUCHI_NM"));
                // 終了予定日の設定(YYYY/MM/DD HH:MM 9999/Z9/Z9 Z9:99)
                StringBuffer endYtiTimeSB = new StringBuffer();
                Timestamp endYtiTime = rsWrap.getTimestamp("A_END_YTI_TIME");
                Calendar cale = new GregorianCalendar();
                cale.setTime(endYtiTime);
                endYtiTimeSB.append(String.valueOf(cale.get(Calendar.YEAR)));
                endYtiTimeSB.append("/");
                endYtiTimeSB.append(getFormartNum(cale.get(Calendar.MONTH) + 1));
                endYtiTimeSB.append("/");
                endYtiTimeSB.append(getFormartNum(cale.get(Calendar.DAY_OF_MONTH)));
                endYtiTimeSB.append(" ");
                endYtiTimeSB.append(getFormartNum(cale.get(Calendar.HOUR_OF_DAY)));
                endYtiTimeSB.append(":");
                NumberFormat formatter = new DecimalFormat("00");
                endYtiTimeSB.append(formatter.format(cale.get(Calendar.MINUTE)));
                row.setEndYtiTimeDisp("終了予定：" + endYtiTimeSB.toString());

                // 有効判定
                // ビルID、装置ID、計測内容CD、計測単位CDが取得できない(NULL)の場合
                // CW32-0471 SI修正開始
                // （上記条件+）業拡フラグが0以外の場合(値がnullの可能性もある為、getIntNullを使用)
//                if (rsWrap.getString("A_BILL_ID") == null || rsWrap.getString("A_SOTI_ID") == null
//                    || rsWrap.getString("A_KEISOKU_CD") == null || rsWrap.getString("A_KEISOKUTANI_CD") == null) {
                if (rsWrap.getString("A_BILL_ID") == null
                        || rsWrap.getString("A_SOTI_ID") == null
                        || rsWrap.getString("A_KEISOKU_CD") == null
                        || rsWrap.getString("A_KEISOKUTANI_CD") == null
                        || rsWrap.getIntNull("A_GYK_FLG") != 0) {
                    // CW32-0471 SI修正終了
                    // 無効(false)を設定
                    row.setSetJoYukoFlg(false);
                } else {
                     // 有効(true)を設定
                    row.setSetJoYukoFlg(true);
                }

                // リストにSQL取得結果を追加する
                list.add(row);
            }
        }
        return list;
    }
    /**
     * <p>[概 要] スペース自動追加。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 追加前に内容
     * @return　追加後に内容
     */
    private String getFormartNum(int value) {
        if (value < 10) {
            return " " + String.valueOf(value);
        }
        return String.valueOf(value);
    }
}

/*
 * $Log: OpeFstActSptListSrchKanniThrhldJokenListDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
