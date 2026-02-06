package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.monthrepttotal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 日報情報記録再取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 */
public class DayReptInfoRecAgainGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptInfoRecAgainGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）
     */
    private static final String FUNCTION_NAME = "日報情報記録再取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("INDEX(E_NIPPO E_NIPPO_N1)",
                    "DayReptInfoRecAgainGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(DayReptInfoRecAgainGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " A_NIPPO_SAKUIN_ID"      // 日報・月報記録索引ＩＤ
                    + ",A_KEISOKU_DT"           // 計測日
                    + ",A_00_KEISOKU"           // 計測値-０
                    + ",A_KEISOKU_ERR0_CD"      // 計測値エラーコード-０
                    + ",A_SINSETU_0_FLG"        // 新設中試験モードフラグ-０
                    + ",A_01_KEISOKU"           // 計測値-１
                    + ",A_KEISOKU_ERR1_CD"      // 計測値エラーコード-１
                    + ",A_SINSETU_1_FLG"        // 新設中試験モードフラグ-１
                    + ",A_02_KEISOKU"           // 計測値-２
                    + ",A_KEISOKU_ERR2_CD"      // 計測値エラーコード-２
                    + ",A_SINSETU_2_FLG"        // 新設中試験モードフラグ-２
                    + ",A_03_KEISOKU"           // 計測値-３
                    + ",A_KEISOKU_ERR3_CD"      // 計測値エラーコード-３
                    + ",A_SINSETU_3_FLG"        // 新設中試験モードフラグ-３
                    + ",A_04_KEISOKU"           // 計測値-４
                    + ",A_KEISOKU_ERR4_CD"      // 計測値エラーコード-４
                    + ",A_SINSETU_4_FLG"        // 新設中試験モードフラグ-４
                    + ",A_05_KEISOKU"           // 計測値-５
                    + ",A_KEISOKU_ERR5_CD"      // 計測値エラーコード-５
                    + ",A_SINSETU_5_FLG"        // 新設中試験モードフラグ-５
                    + ",A_06_KEISOKU"           // 計測値-６
                    + ",A_KEISOKU_ERR6_CD"      // 計測値エラーコード-６
                    + ",A_SINSETU_6_FLG"        // 新設中試験モードフラグ-６
                    + ",A_07_KEISOKU"           // 計測値-７
                    + ",A_KEISOKU_ERR7_CD"      // 計測値エラーコード-７
                    + ",A_SINSETU_7_FLG"        // 新設中試験モードフラグ-７
                    + ",A_08_KEISOKU"           // 計測値-８
                    + ",A_KEISOKU_ERR8_CD"      // 計測値エラーコード-８
                    + ",A_SINSETU_8_FLG"        // 新設中試験モードフラグ-８
                    + ",A_09_KEISOKU"           // 計測値-９
                    + ",A_KEISOKU_ERR9_CD"      // 計測値エラーコード-９
                    + ",A_SINSETU_9_FLG"        // 新設中試験モードフラグ-９
                    + ",A_10_KEISOKU"           // 計測値-１０
                    + ",A_KEISOKU_ERR10_CD"     // 計測値エラーコード-１０
                    + ",A_SINSETU_10_FLG"       // 新設中試験モードフラグ-１０
                    + ",A_11_KEISOKU"           // 計測値-１１
                    + ",A_KEISOKU_ERR11_CD"     // 計測値エラーコード-１１
                    + ",A_SINSETU_11_FLG"       // 新設中試験モードフラグ-１１
                    + ",A_12_KEISOKU"           // 計測値-１２
                    + ",A_KEISOKU_ERR12_CD"     // 計測値エラーコード-１２
                    + ",A_SINSETU_12_FLG"       // 新設中試験モードフラグ-１２
                    + ",A_13_KEISOKU"           // 計測値-１３
                    + ",A_KEISOKU_ERR13_CD"     // 計測値エラーコード-１３
                    + ",A_SINSETU_13_FLG"       // 新設中試験モードフラグ-１３
                    + ",A_14_KEISOKU"           // 計測値-１４
                    + ",A_KEISOKU_ERR14_CD"     // 計測値エラーコード-１４
                    + ",A_SINSETU_14_FLG"       // 新設中試験モードフラグ-１４
                    + ",A_15_KEISOKU"           // 計測値-１５
                    + ",A_KEISOKU_ERR15_CD"     // 計測値エラーコード-１５
                    + ",A_SINSETU_15_FLG"       // 新設中試験モードフラグ-１５
                    + ",A_16_KEISOKU"           // 計測値-１６
                    + ",A_KEISOKU_ERR16_CD"     // 計測値エラーコード-１６
                    + ",A_SINSETU_16_FLG"       // 新設中試験モードフラグ-１６
                    + ",A_17_KEISOKU"           // 計測値-１７
                    + ",A_KEISOKU_ERR17_CD"     // 計測値エラーコード-１７
                    + ",A_SINSETU_17_FLG"       // 新設中試験モードフラグ-１７
                    + ",A_18_KEISOKU"           // 計測値-１８
                    + ",A_KEISOKU_ERR18_CD"     // 計測値エラーコード-１８
                    + ",A_SINSETU_18_FLG"       // 新設中試験モードフラグ-１８
                    + ",A_19_KEISOKU"           // 計測値-１９
                    + ",A_KEISOKU_ERR19_CD"     // 計測値エラーコード-１９
                    + ",A_SINSETU_19_FLG"       // 新設中試験モードフラグ-１９
                    + ",A_20_KEISOKU"           // 計測値-２０
                    + ",A_KEISOKU_ERR20_CD"     // 計測値エラーコード-２０
                    + ",A_SINSETU_20_FLG"       // 新設中試験モードフラグ-２０
                    + ",A_21_KEISOKU"           // 計測値-２１
                    + ",A_KEISOKU_ERR21_CD"     // 計測値エラーコード-２１
                    + ",A_SINSETU_21_FLG"       // 新設中試験モードフラグ-２１
                    + ",A_22_KEISOKU"           // 計測値-２２
                    + ",A_KEISOKU_ERR22_CD"     // 計測値エラーコード-２２
                    + ",A_SINSETU_22_FLG"       // 新設中試験モードフラグ-２２
                    + ",A_23_KEISOKU"           // 計測値-２３
                    + ",A_KEISOKU_ERR23_CD"     // 計測値エラーコード-２３
                    + ",A_SINSETU_23_FLG"       // 新設中試験モードフラグ-２３
                    + ",A_MIN_YUKO_FLG"         // 最小値状態ＣＤ
                    + ",A_MIN"                  // 最小値
                    + ",A_MIN_HM"               // 最小値時分
                    + ",A_MAX_YUKO_FLG"         // 最大値状態ＣＤ
                    + ",A_MAX"                  // 最大値
                    + ",A_MAX_HM"               // 最大値時分
                    + " FROM"
                    + " E_NIPPO"
                    + " WHERE"
                    + "  A_KEISOKU_DT >= ?"     // 計測日(FROM)
                    + " AND"
                    + "  A_KEISOKU_DT < ?"      // 計測日(TO)
                    + " AND"
                    + "  A_NIPPO_SAKUIN_ID = ?" // 日報・月報記録索引ＩＤ
                    + " ORDER BY "
                    + " A_NIPPO_SAKUIN_ID"      // 日報・月報記録索引ＩＤ
                    + ",A_KEISOKU_DT";          // 計測日

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public DayReptInfoRecAgainGetDAO(String userId) {

        super(FUNCTION_NAME, userId);

    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        return SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

        DayReptInfoRecGetBO paramBO = (DayReptInfoRecGetBO) bo;
        int index = 0;
        ps.setTimestamp(++index, paramBO.getKeisokuDtFrom());
        ps.setTimestamp(++index, paramBO.getKeisokuDtTo());
        ps.setLong(++index, paramBO.getNippoSakuinId());
        return ps;
    }


    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList lst = new ArrayList();
        // 検索結果全件取得
        while (rs.next()) {
            DayReptInfoRecGetBO record = new DayReptInfoRecGetBO();
            record.setNippoSakuinId(rs.getLong("A_NIPPO_SAKUIN_ID"));   // 日報・月報記録索引ＩＤ
            record.setKeisokuDt(rs.getTimestamp("A_KEISOKU_DT"));       // 計測日
            record.setKeisoku00(rs.getBigDecimal("A_00_KEISOKU"));      // 計測値-０
            record.setKeisokuErrCd00(rs.getInt("A_KEISOKU_ERR0_CD"));   // 計測値エラーコード-０
            record.setSinsetuFlg00(rs.getInt("A_SINSETU_0_FLG"));       // 新設中試験モードフラグ-０
            record.setKeisoku01(rs.getBigDecimal("A_01_KEISOKU"));      // 計測値-１
            record.setKeisokuErrCd01(rs.getInt("A_KEISOKU_ERR1_CD"));   // 計測値エラーコード-１
            record.setSinsetuFlg01(rs.getInt("A_SINSETU_1_FLG"));       // 新設中試験モードフラグ-１
            record.setKeisoku02(rs.getBigDecimal("A_02_KEISOKU"));      // 計測値-２
            record.setKeisokuErr2Cd02(rs.getInt("A_KEISOKU_ERR2_CD"));  // 計測値エラーコード-２
            record.setSinsetuFlg02(rs.getInt("A_SINSETU_2_FLG"));       // 新設中試験モードフラグ-２
            record.setKeisoku03(rs.getBigDecimal("A_03_KEISOKU"));      // 計測値-３
            record.setKeisokuErrCd03(rs.getInt("A_KEISOKU_ERR3_CD"));   // 計測値エラーコード-３
            record.setSinsetuFlg03(rs.getInt("A_SINSETU_3_FLG"));       // 新設中試験モードフラグ-３
            record.setKeisoku04(rs.getBigDecimal("A_04_KEISOKU"));      // 計測値-４
            record.setKeisokuErrCd04(rs.getInt("A_KEISOKU_ERR4_CD"));   // 計測値エラーコード-４
            record.setSinsetuFlg04(rs.getInt("A_SINSETU_4_FLG"));       // 新設中試験モードフラグ-４
            record.setKeisoku05(rs.getBigDecimal("A_05_KEISOKU"));      // 計測値-５
            record.setKeisokuErrCd05(rs.getInt("A_KEISOKU_ERR5_CD"));   // 計測値エラーコード-５
            record.setSinsetuFlg05(rs.getInt("A_SINSETU_5_FLG"));       // 新設中試験モードフラグ-５
            record.setKeisoku06(rs.getBigDecimal("A_06_KEISOKU"));      // 計測値-６
            record.setKeisokuErrCd06(rs.getInt("A_KEISOKU_ERR6_CD"));   // 計測値エラーコード-６
            record.setSinsetuFlg06(rs.getInt("A_SINSETU_6_FLG"));       // 新設中試験モードフラグ-６
            record.setKeisoku07(rs.getBigDecimal("A_07_KEISOKU"));      // 計測値-７
            record.setKeisokuErrCd07(rs.getInt("A_KEISOKU_ERR7_CD"));   // 計測値エラーコード-７
            record.setSinsetuFlg07(rs.getInt("A_SINSETU_7_FLG"));       // 新設中試験モードフラグ-７
            record.setKeisoku08(rs.getBigDecimal("A_08_KEISOKU"));      // 計測値-８
            record.setKeisokuErrCd08(rs.getInt("A_KEISOKU_ERR8_CD"));   // 計測値エラーコード-８
            record.setSinsetuFlg08(rs.getInt("A_SINSETU_8_FLG"));       // 新設中試験モードフラグ-８
            record.setKeisoku09(rs.getBigDecimal("A_09_KEISOKU"));      // 計測値-９
            record.setKeisokuErrCd09(rs.getInt("A_KEISOKU_ERR9_CD"));   // 計測値エラーコード-９
            record.setSinsetuFlg09(rs.getInt("A_SINSETU_9_FLG"));       // 新設中試験モードフラグ-９
            record.setKeisoku10(rs.getBigDecimal("A_10_KEISOKU"));      // 計測値-１０
            record.setKeisokuErrCd10(rs.getInt("A_KEISOKU_ERR10_CD"));  // 計測値エラーコード-１０
            record.setSinsetuFlg10(rs.getInt("A_SINSETU_10_FLG"));      // 新設中試験モードフラグ-１０
            record.setKeisoku11(rs.getBigDecimal("A_11_KEISOKU"));      // 計測値-１１
            record.setKeisokuErrCd11(rs.getInt("A_KEISOKU_ERR11_CD"));  // 計測値エラーコード-１１
            record.setSinsetuFlg11(rs.getInt("A_SINSETU_11_FLG"));      // 新設中試験モードフラグ-１１
            record.setKeisoku12(rs.getBigDecimal("A_12_KEISOKU"));      // 計測値-１２
            record.setKeisokuErrCd12(rs.getInt("A_KEISOKU_ERR12_CD"));  // 計測値エラーコード-１２
            record.setSinsetuFlg12(rs.getInt("A_SINSETU_12_FLG"));      // 新設中試験モードフラグ-１２
            record.setKeisoku13(rs.getBigDecimal("A_13_KEISOKU"));      // 計測値-１３
            record.setKeisokuErrCd13(rs.getInt("A_KEISOKU_ERR13_CD"));  // 計測値エラーコード-１３
            record.setSinsetuFlg13(rs.getInt("A_SINSETU_13_FLG"));      // 新設中試験モードフラグ-１３
            record.setKeisoku14(rs.getBigDecimal("A_14_KEISOKU"));      // 計測値-１４
            record.setKeisokuErrCd14(rs.getInt("A_KEISOKU_ERR14_CD"));  // 計測値エラーコード-１４
            record.setSinsetuFlg14(rs.getInt("A_SINSETU_14_FLG"));      // 新設中試験モードフラグ-１４
            record.setKeisoku15(rs.getBigDecimal("A_15_KEISOKU"));      // 計測値-１５
            record.setKeisokuErrCd15(rs.getInt("A_KEISOKU_ERR15_CD"));  // 計測値エラーコード-１５
            record.setSinsetuFlg15(rs.getInt("A_SINSETU_15_FLG"));      // 新設中試験モードフラグ-１５
            record.setKeisoku16(rs.getBigDecimal("A_16_KEISOKU"));      // 計測値-１６
            record.setKeisokuErrCd16(rs.getInt("A_KEISOKU_ERR16_CD"));  // 計測値エラーコード-１６
            record.setSinsetuFlg16(rs.getInt("A_SINSETU_16_FLG"));      // 新設中試験モードフラグ-１６
            record.setKeisoku17(rs.getBigDecimal("A_17_KEISOKU"));      // 計測値-１７
            record.setKeisokuErrCd17(rs.getInt("A_KEISOKU_ERR17_CD"));  // 計測値エラーコード-１７
            record.setSinsetuFlg17(rs.getInt("A_SINSETU_17_FLG"));      // 新設中試験モードフラグ-１７
            record.setKeisoku18(rs.getBigDecimal("A_18_KEISOKU"));      // 計測値-１８
            record.setKeisokuErrCd18(rs.getInt("A_KEISOKU_ERR18_CD"));  // 計測値エラーコード-１８
            record.setSinsetuFlg18(rs.getInt("A_SINSETU_18_FLG"));      // 新設中試験モードフラグ-１８
            record.setKeisoku19(rs.getBigDecimal("A_19_KEISOKU"));      // 計測値-１９
            record.setKeisokuErrCd19(rs.getInt("A_KEISOKU_ERR19_CD"));  // 計測値エラーコード-１９
            record.setSinsetuFlg19(rs.getInt("A_SINSETU_19_FLG"));      // 新設中試験モードフラグ-１９
            record.setKeisoku20(rs.getBigDecimal("A_20_KEISOKU"));      // 計測値-２０
            record.setKeisokuErrCd20(rs.getInt("A_KEISOKU_ERR20_CD"));  // 計測値エラーコード-２０
            record.setSinsetuFlg20(rs.getInt("A_SINSETU_20_FLG"));      // 新設中試験モードフラグ-２０
            record.setKeisoku21(rs.getBigDecimal("A_21_KEISOKU"));      // 計測値-２１
            record.setKeisokuErrCd21(rs.getInt("A_KEISOKU_ERR21_CD"));  // 計測値エラーコード-２１
            record.setSinsetuFlg21(rs.getInt("A_SINSETU_21_FLG"));      // 新設中試験モードフラグ-２１
            record.setKeisoku22(rs.getBigDecimal("A_22_KEISOKU"));      // 計測値-２２
            record.setKeisokuErrCd22(rs.getInt("A_KEISOKU_ERR22_CD"));  // 計測値エラーコード-２２
            record.setSinsetuFlg22(rs.getInt("A_SINSETU_22_FLG"));      // 新設中試験モードフラグ-２２
            record.setKeisoku23(rs.getBigDecimal("A_23_KEISOKU"));      // 計測値-２３
            record.setKeisokuErrCd23(rs.getInt("A_KEISOKU_ERR23_CD"));  // 計測値エラーコード-２３
            record.setSinsetuFlg23(rs.getInt("A_SINSETU_23_FLG"));      // 新設中試験モードフラグ-２３
            record.setMinYukoFlg(rs.getInt("A_MIN_YUKO_FLG"));          // 最小値状態ＣＤ
            record.setMin(rs.getBigDecimal("A_MIN"));                   // 最小値
            record.setMinHm(rs.getString("A_MIN_HM"));                  // 最小値時分
            record.setMaxYukoFlg(rs.getInt("A_MAX_YUKO_FLG"));          // 最大値状態ＣＤ
            record.setMax(rs.getBigDecimal("A_MAX"));                   // 最大値
            record.setMaxHm(rs.getString("A_MAX_HM"));                  // 最大値時分
            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: DayReptInfoRecAgainGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */