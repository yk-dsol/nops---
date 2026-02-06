package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.dayreptinfoextr;

import java.math.BigDecimal;


/**
 * <p>[概 要] 日報情報採取機能の定数クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/14 CWK2-0081PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 */
final class DayReptInfoExtrConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptInfoExtrConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    protected static final String FUNCTION_ID = "C0101";

    /**
     * 処理対象情報判定結果です。
     */

    /**
     * 処理対象情報判定結果（索引・日報記録（新規）（有効）（日報・月報記録索引ＩＤ新規））です。
     */
    protected static final int INDEX_DAYREPTREC_ENTRY_VALID = 1;

    /**
     * 処理対象情報判定結果（索引・日報記録（新規）（無効））です。
     */
    protected static final int INDEX_DAYREPTREC_ENTRY_INVALID = 2;

    /**
     * 処理対象情報判定結果（索引（新規））です。
     */
    protected static final int INDEX_ENTRY = 3;

    /**
     * 処理対象情報判定結果（日報記録（新規））です。
     */
    protected static final int DAYREPTREC_ENTRY = 4;

    /**
     * 処理対象情報判定結果（日報記録（更新））です。
     */
    protected static final int DAYREPTREC_UPD = 5;

    /**
     * 処理対象情報判定結果（索引・日報記録（新規）（有効）（日報記録ＩＤ継続使用））です。
     */
    protected static final int INDEX_DAYREPT_ENTRY_SAKUIN_USE = 6;

    /**
     * 計測値（未設定値）
     */
    protected static final BigDecimal KEISOKU_NON_SETUP = new BigDecimal(0);

    /**
     * 計測端子番号（未設定値）
     */
    protected static final int KEISOKU_NO_NON_SETUP = 0;

    /**
     * 計測値取得回数合計（初期値）
     */
    protected static final int KEISOKU_SUM_INITIAL_VALUE = 0;

    /**
     * 計測値取得回数合計（加算値）
     */
    protected static final int KEISOKU_SUM_ADD_VALUE = 1;

    /**
     * 日報情報記録テーブル項目配列です。
     */
    protected static final String[][] NIPPO_TERM_ARRAY = {
                    {"A_00_KEISOKU", "A_KEISOKU_ERR0_CD", "A_SINSETU_0_FLG"},
                    {"A_01_KEISOKU", "A_KEISOKU_ERR1_CD", "A_SINSETU_1_FLG"},
                    {"A_02_KEISOKU", "A_KEISOKU_ERR2_CD", "A_SINSETU_2_FLG"},
                    {"A_03_KEISOKU", "A_KEISOKU_ERR3_CD", "A_SINSETU_3_FLG"},
                    {"A_04_KEISOKU", "A_KEISOKU_ERR4_CD", "A_SINSETU_4_FLG"},
                    {"A_05_KEISOKU", "A_KEISOKU_ERR5_CD", "A_SINSETU_5_FLG"},
                    {"A_06_KEISOKU", "A_KEISOKU_ERR6_CD", "A_SINSETU_6_FLG"},
                    {"A_07_KEISOKU", "A_KEISOKU_ERR7_CD", "A_SINSETU_7_FLG"},
                    {"A_08_KEISOKU", "A_KEISOKU_ERR8_CD", "A_SINSETU_8_FLG"},
                    {"A_09_KEISOKU", "A_KEISOKU_ERR9_CD", "A_SINSETU_9_FLG"},
                    {"A_10_KEISOKU", "A_KEISOKU_ERR10_CD", "A_SINSETU_10_FLG"},
                    {"A_11_KEISOKU", "A_KEISOKU_ERR11_CD", "A_SINSETU_11_FLG"},
                    {"A_12_KEISOKU", "A_KEISOKU_ERR12_CD", "A_SINSETU_12_FLG"},
                    {"A_13_KEISOKU", "A_KEISOKU_ERR13_CD", "A_SINSETU_13_FLG"},
                    {"A_14_KEISOKU", "A_KEISOKU_ERR14_CD", "A_SINSETU_14_FLG"},
                    {"A_15_KEISOKU", "A_KEISOKU_ERR15_CD", "A_SINSETU_15_FLG"},
                    {"A_16_KEISOKU", "A_KEISOKU_ERR16_CD", "A_SINSETU_16_FLG"},
                    {"A_17_KEISOKU", "A_KEISOKU_ERR17_CD", "A_SINSETU_17_FLG"},
                    {"A_18_KEISOKU", "A_KEISOKU_ERR18_CD", "A_SINSETU_18_FLG"},
                    {"A_19_KEISOKU", "A_KEISOKU_ERR19_CD", "A_SINSETU_19_FLG"},
                    {"A_20_KEISOKU", "A_KEISOKU_ERR20_CD", "A_SINSETU_20_FLG"},
                    {"A_21_KEISOKU", "A_KEISOKU_ERR21_CD", "A_SINSETU_21_FLG"},
                    {"A_22_KEISOKU", "A_KEISOKU_ERR22_CD", "A_SINSETU_22_FLG"},
                    {"A_23_KEISOKU", "A_KEISOKU_ERR23_CD", "A_SINSETU_23_FLG"}};

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private DayReptInfoExtrConstants() {
    }

}
/*
 * $Log: DayReptInfoExtrConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */