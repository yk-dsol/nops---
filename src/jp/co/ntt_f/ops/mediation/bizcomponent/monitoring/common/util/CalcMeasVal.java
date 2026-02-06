package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.common.constants.KyokuseiConstants;
import jp.co.ntt_f.ops.message.eis.common.items.MeasInfo;
import jp.co.ntt_f.ops.message.eis.node.items.Keisoku;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuErrCd;

/**
 * <p>[概 要] 計測値の計算、チェックするクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class CalcMeasVal {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CalcMeasVal.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * トランジューサ定格値です。
     */
    private static final BigDecimal BD_TORANFIX = new BigDecimal("65");

    /**
     * 固定値＝１０です。
     */
    private static final BigDecimal BD_10 = new BigDecimal("10");

    /**
     * 固定値＝１０２３です。
     */
    private static final BigDecimal BD_1023 = new BigDecimal("1023");

    /**
     * ６０分です。
     */
    private static final BigDecimal BD_1H_MINUTES = new BigDecimal("60");

    /**
     * 時間の場合の分を最大値です。（６０＊１０００）
     */
    private static final BigDecimal BD_MAX_MINUTES = new BigDecimal("60000");

    /**
     * 時間の場合の分を最小値です。（－６０＊１０００）
     */
    private static final BigDecimal BD_MIN_MINUTES = new BigDecimal("-60000");

    /**
     * 一般です。
     */
    private static final short GENERAL_KIND = (short)1;

    /**
     * 時間です。
     */
    private static final short TIME_KIND = (short)2;

    /**
     *  一般計測値の小数点以下の桁数です。
     */
    private static final short GENERAL_SCALE = (short)3;

    /**
     * 時間計測値の小数点以下の桁数です。
     */
    private static final short TIME_SCALE = (short)0;

    /**
     * 一般計測値の整数部の桁数です。
     */
    private static final short GENERAL_MAX = (short)4;

    /**
     * "."文字列です。
     */
    private static final String STR_POINT = ".";

    /**
     * "-"文字列です。
     */
    private static final String STR_MINUS = "-";

    /**
     * 計測値です。
     */
    private Keisoku keisoku = Keisoku.NULL;

    /**
     * 計測値エラーコードです。
     */
    private KeisokuErrCd keisokuErrCd = KeisokuErrCd.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private CalcMeasVal() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 計測情報より計算を行い、計測値、計測値エラーコードを設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasInfo          計測情報
     * @param newKeisokutansisbtCd 計測端子種別ＣＤ
     * @param newBairitu           倍率
     * @param newHosei             補正値
     * @param newKyokusei          極性
     */
    public CalcMeasVal(
            MeasInfo newMeasInfo,
            byte newKeisokutansisbtCd,
            String newBairitu,
            String newHosei,
            String newKyokusei
            ) {

        // 計測不能の場合
        if (newMeasInfo.isUnmeasurable()) {
            this.keisoku = Keisoku.MEAS_IMPOSSIBLE_VAL;         // 計測値
            this.keisokuErrCd = KeisokuErrCd.MEAS_IMPOSSIBLE;   // 計測値エラーコード(計測不能)
        // 正常の場合
        } else {
            short measInfoValue = 0;
            if (!newMeasInfo.isNull()) {
                measInfoValue = newMeasInfo.getValue();
            }
            String keisokuValue;
            // 計測値の計算と判定を行う
            keisokuValue = getMeasVal(newKeisokutansisbtCd,
                                    newBairitu,
                                    newHosei,
                                    measInfoValue
                                    );
            this.keisoku = new Keisoku(keisokuValue);             // 計測値
            // 計測値のチェックを行う
            if (checkMeasVal(newKeisokutansisbtCd,
                                     newKyokusei,
                                     keisokuValue)
                                     ) {
                this.keisokuErrCd = KeisokuErrCd.NORMAL;          // 計測値エラーコード(正常)
            } else {
                this.keisokuErrCd = KeisokuErrCd.MEAS_VAL_TRBL;   // 計測値エラーコード(計測異常)
            }
        }
    }

    /**
     * <p>[概 要] 計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値
     */
    public Keisoku getKeisoku() {
        return keisoku;
    }
    /**
     * <p>[概 要] 計測値エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード
     */
    public KeisokuErrCd getKeisokuErrCd() {
        return keisokuErrCd;
    }

    /**
     * <p>[概 要] 計測値の計算をします。</p>
     * <p>[詳 細] 計測端子種別を元に一般か時間かを判定し、計算後、計算結果を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keisokutansisbtCd 計測端子種別ＣＤ
     * @param bairitu           倍率
     * @param hosei             補正値
     * @param measData          計測データ
     * @return 計算結果
     */
    private String getMeasVal(
            byte keisokutansisbtCd,
            String bairitu,
            String hosei,
            short measData
            ) {

        BigDecimal bdValue = new BigDecimal("99999999.999999");
        BigDecimal bdBairitu = new BigDecimal(bairitu);
        BigDecimal bdMeasData = new BigDecimal(measData);
        BigDecimal bdHosei = new BigDecimal(hosei);

        int scale = bdValue.scale();

        // 一般の計測値の場合
        if (keisokutansisbtCd == GENERAL_KIND) {
            // (トランジューサ定格 / 10 * 倍率 * 計測データ / 1023) + 補正値 ⇒
            // (トランジューサ定格 * 倍率 * 計測データ / 10 / 1023) + 補正値
            bdValue = BD_TORANFIX.multiply(bdBairitu);      // トランジューサ定格 * 倍率
            bdValue = bdValue.multiply(bdMeasData);         // * 計測データ
            bdValue = bdValue.divide(BD_10, scale, BigDecimal.ROUND_UNNECESSARY); //  / 10
            bdValue = bdValue.divide(BD_1023, scale, BigDecimal.ROUND_DOWN);      //  / 1023
            bdValue = bdValue.add(bdHosei);                                       //  + 補正値
            bdValue = bdValue.setScale(GENERAL_SCALE, BigDecimal.ROUND_DOWN);

        // 時間の計測値の場合
        } else if (keisokutansisbtCd == TIME_KIND) {
            // 倍率 * 計測データ + 補正値
            bdValue = bdBairitu.multiply(bdMeasData);
            bdValue = bdValue.add(bdHosei);                                       //  + 補正値
            bdValue = bdValue.setScale(TIME_SCALE, BigDecimal.ROUND_DOWN);
        }

        return bdValue.toString();
    }

    /**
     * <p>[概 要] 計測値をチェックして、正常か異常かを判定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keisokutansisbtCd 計測端子種別ＣＤ
     * @param kyokusei          極性
     * @param keisokuValue           計測値
     * @return 計算結果         正常=true,異常=false
     */
    private boolean checkMeasVal(
            byte keisokutansisbtCd,
            String kyokusei,
            String keisokuValue
            ) {

        // 計測値がマイナスか判定
        boolean isMinusVal = keisokuValue.substring(0, 1).equals(STR_MINUS);

        // 極性がマイナスか判定
        boolean isMinusKyokusei = kyokusei.equals(KyokuseiConstants.MINUS);

        // 一般の計測値の場合
        if (keisokutansisbtCd == GENERAL_KIND) {

            // 極性（-）かつ 計測値（-****）のチェック
            if (isMinusKyokusei && isMinusVal) {
                return false;
            }

            int targetLen = 0;

            // 検査対象桁数取得（"-"を除外した桁数）
            targetLen = keisokuValue.indexOf(STR_POINT);

            if (targetLen < 0) {
                targetLen = keisokuValue.length();
            }

            // マイナスの場合は、"-"分引く
            if (isMinusVal) {
                targetLen = targetLen - 1;
            }

            // 桁数のチェック
            if (targetLen > GENERAL_MAX) {
                return false;
            }

        // 時間の計測値の場合
        } else if (keisokutansisbtCd == TIME_KIND) {

            // 極性（-）かつ 計測値（-****）のチェック
            if (isMinusKyokusei && isMinusVal) {
                return false;
            }

            BigDecimal bdValue = new BigDecimal(keisokuValue);

            // マイナスの場合
            if (isMinusVal) {

                if (bdValue.compareTo(BD_MIN_MINUTES) <= 0) {
                    return false;
                }

            // プラスの場合
            } else {

                if (bdValue.compareTo(BD_MAX_MINUTES) >= 0) {
                    return false;
                }
            }

        // 計測端子種別ＣＤが一般、時間以外が設定されていた場合も計測値異常とする
        } else {
            return false;
        }

        return true;
    }

}

/*
 * $Log: CalcMeasVal.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
