package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;

import java.math.BigDecimal;
import java.text.DecimalFormat;

import jp.co.ntt_f.ops.common.constants.KeisokuTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KyokuseiConstants;
import jp.co.ntt_f.ops.message.eis.node.items.Keisoku;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuErrCd;
import jp.co.ntt_f.ops.message.eis.node.items.Kyokusei;

/**
 * <p>[概 要] 計測値の計算、チェックするクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/30 CWK2-0020 SI4 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 * @author 2006/03/30 伴 宏瑛 CWK2-0020 SI4 バグ修正
 */
public final class CalcMeasValJudge {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CalcMeasValJudge.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 計測値です。
     */
    private String keisoku;

    /**
     * 計測値２（時．分形式）です。
     */
    private String keisoku2;

    /**
     * 計測値エラーコードです。
     */
    private KeisokuErrCd keisokuErrCd = KeisokuErrCd.NULL;

    /**
     * 極性です。
     */
    private Kyokusei kyokuseiVal = Kyokusei.PLUS;

    /**
     * "."文字列です。
     */
    private static final String STR_POINT = ".";

    /**
     * "-"文字列です。
     */
    private static final String STR_MINUS = "-";

    /**
     * 一般計測 整数部の桁数です。
     */
    private static final short INTEGER_MAX = (short)8;

    // CWK2-0020 SI4 削除開始
    ///**
    // * 一般計測 小数部の桁数です。
    // */
    //private static final short DECIMAL_MAX = (short)6;

    ///**
    // * 時間計測 小数部の桁数です。
    // */
    //private static final short HOUR_MAX = (short)5;
    // CWK2-0020 SI4 削除終了

    // CWK2-0020 SI4 追加開始
    /**
     * 時間計測値における時の最大値です。
     */
    private static final BigDecimal HOUR_MAX = BigDecimal.valueOf(99999);

    /**
     * １時間の分数（６０分）です。
     */
    private static final BigDecimal ONEHOUR_MIN = BigDecimal.valueOf(60);
    // CWK2-0020 SI4 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private CalcMeasValJudge() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 計測情報より計算を行い、計測値、計測値エラーコードを設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku           計測値
     * @param newBairitu           倍率
     * @param newKyokusei          極性
     * @param newKeisokutansisbtCd 計測端子種別ＣＤ
     */
    public CalcMeasValJudge(
                String newKeisoku,
                String newKyokusei,
                BigDecimal newBairitu,
                byte newKeisokutansisbtCd) {

        /*
         * 初期設定処理です。
         */
        // 計測エラーコードに初期値「1：正常」を設定します。
        this.keisokuErrCd = KeisokuErrCd.NORMAL;
        // 計測値を初期化します。
        this.keisoku = "";

        // 極性がマイナスか判定
        boolean isMinusKyokusei = newKyokusei.equals(KyokuseiConstants.MINUS);

        // CWK2-0020 SI4 修正開始
        //int kyokusei;
        //if (isMinusKyokusei) {
        //    // 極性がマイナスの場合 極性値に'-1'・極性に"-"を設定します。
        //    kyokusei = -1;
        //    this.kyokuseiVal = Kyokusei.MINUS;
        //} else {
        //    // 極性がプラスの場合 極性値に'1'・極性に"+"を設定します。
        //    kyokusei = 1;
        //    this.kyokuseiVal = Kyokusei.PLUS;
        //}
        if (isMinusKyokusei) {
            // 極性がマイナスの場合 極性に"-"を設定します。
            this.kyokuseiVal = Kyokusei.MINUS;
        } else {
            // 極性がプラスの場合 極性に"+"を設定します。
            this.kyokuseiVal = Kyokusei.PLUS;
        }
        // CWK2-0020 SI4 修正終了

        // 数値チェックを行います。
        if (!newKeisoku.matches("^\\-?[0-9]+(\\.[0-9]*)?$")) {
            // 電文・計測値が数値として扱えない場合、

            // 計測エラーコードに「3：計測不能」を設定します。
            this.keisokuErrCd = KeisokuErrCd.MEAS_VAL_TRBL;
            // 計測値に計測不能時の設定値を設定します。
            // CWK2-0020 SI4 修正開始
            //this.keisoku = Keisoku.MEAS_IMPOSSIBLE_VAL.toString();
            this.keisoku = Keisoku.MEAS_IMPOSSIBLE_VAL.getValue();
            // CWK2-0020 SI4 修正終了
            this.keisoku2 = this.keisoku;

            return;
        }

        // CWK2-0020 SI4 修正開始
        //// 文字列の計測値を'double'型に変換して格納します。
        //double oidVal = Double.parseDouble(newKeisoku);
        // 文字列の計測値をBigDecimalに変換して格納します。
        BigDecimal bigdecimalOidVal = new BigDecimal(newKeisoku);
        // CWK2-0020 SI4 修正終了

        if (newKeisokutansisbtCd == KeisokuTansiSbtCdConstants.GENERAL) {
            // 一般計測値の場合の処理です。

            // CWK2-0020 SI4 修正開始
            //if (oidVal == 0) {
            if (bigdecimalOidVal.signum() == 0) {
            // CWK2-0020 SI4 修正終了
                // 電文・計測値が'0'の場合 計測値に"0"を設定して処理を終了します。
                this.keisoku = "0";
                this.keisoku2 = this.keisoku;

                return;
            }

            /*
             * 編集一般計測値「(電文・計測値 * 倍率) * 極性値」を求めます
             */
            // CWK2-0020 SI4 修正開始
            //BigDecimal bigdecimalOidVal = new BigDecimal(newKeisoku);
            //BigDecimal bigdecimalKyokusei = new BigDecimal(kyokusei);
            //String strKeisoku = bigdecimalOidVal.multiply(newBairitu).multiply(bigdecimalKyokusei).toString();
            String strKeisoku = bigdecimalOidVal.multiply(newBairitu).toString();
            // CWK2-0020 SI4 修正終了

            // CWK2-0020 SI4 修正開始
            //if ((isMinusKyokusei) && (oidVal < 0)) {
            //    this.keisokuErrCd = KeisokuErrCd.MEAS_VAL_TRBL;
            //    this.keisoku = editEndZero(bigdecimalOidVal.multiply(newBairitu).toString());
            //} else {
            //    this.keisokuErrCd = keisokuChkEdit(isMinusKyokusei, strKeisoku, newBairitu);
            //}
            if ((isMinusKyokusei) && (bigdecimalOidVal.signum() == -1)) {
                keisokuChkEdit(false, strKeisoku);
                this.keisokuErrCd = KeisokuErrCd.MEAS_VAL_TRBL;
            } else {
                this.keisokuErrCd = keisokuChkEdit(isMinusKyokusei, strKeisoku);
            }
            // CWK2-0020 SI4 修正終了

            this.keisoku2 = this.keisoku;

        } else if (newKeisokutansisbtCd == KeisokuTansiSbtCdConstants.TIME) {
            // 時間計測値の場合の処理です。

            // CWK2-0020 SI4 修正開始
            //if (oidVal == 0) {
            if (bigdecimalOidVal.signum() == 0) {
            // CWK2-0020 SI4 修正終了
                // 電文・計測値が'0'の場合 計測値に"0"を時分に"00.00"設定して処理を終了します。
                this.keisoku = "0";
                this.keisoku2 = "00.00";

                return;
            }

            // CWK2-0020 SI4 削除開始
            //BigDecimal bigdecimalOidVal = new BigDecimal(String.valueOf(oidVal));
            //BigDecimal bigdecimalKyokusei = new BigDecimal(kyokusei);
            // CWK2-0020 SI4 削除終了
            String strKeisoku = bigdecimalOidVal.multiply(newBairitu).setScale(0, BigDecimal.ROUND_DOWN).toString();

            // CWK2-0020 SI4 修正開始
            //String keisokuHH = String.valueOf((int)((oidVal * newBairitu.doubleValue()) / 60));

            //if (keisokuHH.length() > HOUR_MAX || oidVal < 0) {
            BigDecimal bigdecimalKeisokuHH = bigdecimalOidVal.multiply(newBairitu).divide(ONEHOUR_MIN, 0, BigDecimal.ROUND_DOWN);

            if (bigdecimalKeisokuHH.compareTo(HOUR_MAX) > 0 || bigdecimalOidVal.signum() == -1) {
            // CWK2-0020 SI4 修正終了
                // 時間の最大桁数より大きい又は電文・計測値がマイナスの場合 計測値不能としての処理を行います

                // CWK2-0020 SI4 修正開始
                //if (oidVal < 0) {
                if (bigdecimalOidVal.signum() == -1) {
                // CWK2-0020 SI4 修正終了
                    // 電文・計測値がマイナスの場合、マイナス極性判定を真(true)に設定
                    isMinusKyokusei = true;
                } else {
                    // 電文・計測値がマイナスの場合、マイナス極性判定を偽(false)に設定
                    isMinusKyokusei = false;
                }

                // 電文・計測値のチェックと計測値の編集処理を行います
                // CWK2-0020 SI4 修正開始
                //KeisokuErrCd retKeisokuErrCd = keisokuChkEdit(isMinusKyokusei, strKeisoku, newBairitu);
                keisokuChkEdit(isMinusKyokusei, strKeisoku);
                // CWK2-0020 SI4 修正終了

                // 計測エラーコードに「3：計測不能」を設定します。
                this.keisokuErrCd = KeisokuErrCd.MEAS_VAL_TRBL;

                // CWK2-0020 SI4 修正開始
                //if (this.keisoku.equals(Keisoku.MEAS_IMPOSSIBLE_VAL.toString())) {
                if (this.keisoku.equals(Keisoku.MEAS_IMPOSSIBLE_VAL.getValue())) {
                // CWK2-0020 SI4 修正終了
                    // 計測値が計測不能設定値の場合、時分にも計測不能設定値を設定して処理を終了します。
                    this.keisoku2 = this.keisoku;
                    return;
                }
            } else {
                this.keisoku = strKeisoku;
            }

            // 計測値２(時.分形式)への編集を行います。
            long hour = Long.valueOf(strKeisoku).longValue() / 60;
            long minute = Math.abs(Long.valueOf(strKeisoku).longValue() % 60);

            DecimalFormat suffixFormatter = new DecimalFormat("00");

            // CWK2-0020 SI4 修正開始
            //if (hour == 0) {
            //    this.keisoku2 = "0" + STR_POINT + suffixFormatter.format(minute).toString();
            //} else {
            //    this.keisoku2 = String.valueOf(hour) + STR_POINT + suffixFormatter.format(minute).toString();
            //}
            this.keisoku2 = String.valueOf(hour) + STR_POINT + suffixFormatter.format(minute).toString();
            // CWK2-0020 SI4 修正終了

        }
    }

    // CWK2-0020 SI4 追加開始
    /**
     * <p>[概 要] 計測値を求め、計測エラーコードを返します。</p>
     * <p>[詳 細] 電文・計測値の桁数チェックと計測値を編集を行い計測エラーコードを返します</p>
     * <p>[備 考] 特にありません。</p>
     * @param isMinusKyokusei       マイナス極性判定
     * @param strKeisoku            電文・計測値
     * @return 計測エラーコード
     */
    private KeisokuErrCd keisokuChkEdit(boolean isMinusKyokusei, String strKeisoku) {

        // 全体の桁数を格納します。
        int maxStrLen = strKeisoku.length();
        // 小数点の位置を確認します。
        int decimalPot = strKeisoku.indexOf(STR_POINT);

        int max;

        // 計測値の最大桁数を判定します。
        if (isMinusKyokusei) {
            // マイナス極性の場合は最大桁数を -1 する。（先頭の"-"文字。）
            max = INTEGER_MAX - 1;
        } else {
            // プラス極性の場合は最大桁数そのままとする。
            max = INTEGER_MAX;
        }

        // 全体の桁数が整数部の最大桁数以下の場合。
        if (maxStrLen <= max) {
            // 求めた計測値をそのまま設定します。
            this.keisoku = strKeisoku;
        } else {
            // 小数点が存在しない、または整数部が整数部の最大桁数より大きい場合。
            if (decimalPot == -1 || decimalPot > max) {
                // 計測値に計測不能時の設定値を設定します。
                this.keisoku = Keisoku.MEAS_IMPOSSIBLE_VAL.getValue();
                // 計測エラーコードに「3：計測不能」を設定します。
                return KeisokuErrCd.MEAS_VAL_TRBL;
            }

            // 最大桁数までの計測値を編集します。
            this.keisoku = strKeisoku.substring(0, max);
        }

        // 小数点が存在している場合、末尾処理を行う。
        if (decimalPot > 0) {
            // 現時点の計測値の桁数を保存します。
            int startlen = this.keisoku.length() - 1;
            int len = startlen;

            // 末尾の'0'文字分を桁数からマイナスする。
            while (this.keisoku.charAt(len) == '0') {
                len--;
            }

            // 末尾の文字が'.'の場合、その文字分を桁数からマイナスする。
            if (this.keisoku.charAt(len) == '.') {
                len--;
            }

            // 末尾処理の前後で桁数に変化がある場合、計測値を指定桁数に編集します。
            if (startlen != len) {
                this.keisoku = this.keisoku.substring(0, len + 1);
            }
        }

        return KeisokuErrCd.NORMAL;
    }
    // CWK2-0020 SI4 追加終了

    // CWK2-0020 SI4 削除開始
    ///**
    // * <p>[概 要] 計測値を求め、計測エラーコードを返します。</p>
    // * <p>[詳 細] 電文・計測値の桁数チェックと計測値を編集を行い計測エラーコードを返します</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param isMinusKyokusei       マイナス極性判定
    // * @param strKeisoku            電文・計測値
    // * @param newBairitu            倍率
    // * @return 計測エラーコード
    // */
    //private KeisokuErrCd keisokuChkEdit(boolean isMinusKyokusei,
    //                                     String strKeisoku,
    //                                     BigDecimal newBairitu) {
    //    KeisokuErrCd retKeisokuErrCd = KeisokuErrCd.NORMAL;
    //
    //    /*
    //     * 整数部("-"を除外)と小数部の桁数を求めます。
    //     */
    //    int integerLen;  // 整数部の桁数格納変数です。
    //    int decimalLen;  // 小数部の桁数格納変数です。
    //    int maxStrLen = strKeisoku.length();            // 全体の桁数を格納します。
    //    int decimalPot = strKeisoku.indexOf(STR_POINT); // 小数点の位置を格納します。
    //
    //    if (decimalPot < 0) {
    //        // 小数点が存在しない場合の処理です。
    //        integerLen = maxStrLen; // 全体の桁数を整数部の桁数とします。
    //        decimalLen = 0;         // 小数部の桁数は'0'となります。
    //    } else {
    //        // 小数点が存在する場合の処理です。
    //        integerLen = decimalPot;  // 整数部の桁数を小数点位置とします。
    //        decimalLen = (strKeisoku.length() - (decimalPot + 1)); // 小数部の桁数を「全体桁数 - (小数点位置 + 1)」で求めます。
    //    }
    //
    //    /*
    //     * 計測値のチェックと編集処理です。
    //     */
    //    if (maxStrLen <= INTEGER_MAX) {
    //        // 全体の桁数が整数部の最大桁数以下の場合、求めた計測値をそのまま設定します。
    //        this.keisoku = editEndZero(strKeisoku);
    //    } else {
    //        if (integerLen > INTEGER_MAX) {
    //            // 整数部が整数部の最大桁数より大きい場合、計測値に計測不能時の設定値を設定します。
    //            this.keisoku = Keisoku.MEAS_IMPOSSIBLE_VAL.toString();
    //            // 計測エラーコードに「3：計測不能」を設定します。
    //            retKeisokuErrCd = KeisokuErrCd.MEAS_VAL_TRBL;
    //        } else {
    //            if (isMinusKyokusei && Double.parseDouble(strKeisoku) > 0) {
    //                this.keisoku = editEndZero(this.keisoku + STR_MINUS + strKeisoku.substring(1, integerLen));
    //            } else {
    //                // 計測値に整数部を設定します。
    //                this.keisoku = editEndZero(this.keisoku + strKeisoku.substring(0, integerLen));
    //            }
    //
    //            if ((integerLen + 1) < INTEGER_MAX) {
    //                this.keisoku = editEndZero(this.keisoku + STR_POINT
    //                                            + strKeisoku.substring((integerLen + 1), INTEGER_MAX));
    //            }
    //        }
    //    }
    //
    //    return retKeisokuErrCd;
    //}
    //
    ///**
    // * <p>[概 要] 計測値の末尾ゼロを編集します。</p>
    // * <p>[詳 細] 計測値の小数点いかで末尾のゼロを削除します。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param strKeisoku            計測値
    // * @return 末尾ゼロ編集済み計測値
    // */
    //private String editEndZero(String strKeisoku) {
    //    String getKeisoku = strKeisoku;
    //    int decimalPot = getKeisoku.indexOf(STR_POINT);
    //
    //    if (decimalPot > 0) {
    //        for (int i = getKeisoku.length(); i > 0; i--) {
    //            if (getKeisoku.endsWith("0")) {
    //                getKeisoku = getKeisoku.substring(0, getKeisoku.length() - 1);
    //            } else {
    //                break;
    //            }
    //        }
    //
    //        if (getKeisoku.endsWith(STR_POINT)) {
    //            getKeisoku = getKeisoku.substring(0, getKeisoku.length() - 1);
    //        }
    //    }
    //
    //    return getKeisoku;
    //}
    // CWK2-0020 SI4 削除終了

    /**
     * <p>[概 要] 計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値
     */
    public String getKeisoku() {
        return keisoku;
    }

    /**
     * <p>[概 要] 計測値２（時．分形式）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値２
     */
    public String getKeisoku2() {
        return keisoku2;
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
     * <p>[概 要] 極性を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 極性
     */
    public Kyokusei getKyokuseiVal() {
        return kyokuseiVal;
    }
}

/*
 * $Log: CalcMeasValJudge.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
