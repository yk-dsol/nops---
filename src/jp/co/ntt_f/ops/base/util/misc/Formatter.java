package jp.co.ntt_f.ops.base.util.misc;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.StringTokenizer;
import java.util.Calendar;
import java.util.Date;
import java.text.SimpleDateFormat;

/**
 * <p>[概 要] 文字列フォーマットクラスです。</p>
 * <p>[詳 細] 文字列フォーマットに関するユーティリティメソッドを提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中山 俊彦
 */
public final class Formatter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: Formatter.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private Formatter() {}

    /**
     * <p>[概 要] 数値の書式編集を行います。(カンマ編集)</p>
     * <p>[詳 細] 編集対象がnullまたは空文字列の場合、編集せずにそのまま返します。
     *            編集対象が数値として認められない場合、IllegalArgument例外が発生します。
     *            編集結果が最大桁数を超える場合、IllegalArgument例外が発生します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rawNumber 編集対象となる数値文字列
     * @param maxLength 最大桁数
     * @param scale 小数点以下桁数
     * @return 編集後の文字列
     */
    public static String formatNumber(
        String rawNumber,
        int maxLength,
        int scale
    ) {
        // 負号
        final String MINUS = "-";

        if(rawNumber == null || rawNumber.equals("")) {
            // 編集対象がnullまたは空文字列の場合
            return rawNumber;
        }

        // 空白とカンマを全て取り除く
        String removed = StringUtil.removeChar(rawNumber, ',');
        removed = StringUtil.removeChar(removed, ' ');

        // 負号付きか？
        boolean isMinus;
        if(removed.startsWith(MINUS)) {
            // 負号を切り取る。
            removed = removed.substring(1);
            isMinus = true;
        }
        else {
            isMinus = false;
        }

        if(removed.equals("")) {
            // 空文字列になってしまった場合、例外をスロー
            throw new IllegalArgumentException("不正な編集対象：[" + rawNumber + "]");
        }

        // 整数パートと小数パートに分ける
        StringTokenizer st = new StringTokenizer(removed, ".");
        String integerPart = st.nextToken();
        String decimalPart = "";
        if(st.hasMoreTokens()) {
            decimalPart = st.nextToken();
        }

        // 半角数字のみかチェック
        if (!InputChecker.numericCheck(integerPart) || !InputChecker.numericCheck(decimalPart)) {
            // 編集対象が不正なので例外をスロー
            throw new IllegalArgumentException("不正な編集対象：[" + rawNumber + "]");
        }

        // 整数パートの３桁ごとにカンマを挿入する
        // 文字列を反転させてから編集し、編集後に元に戻している
        StringBuffer reversed = new StringBuffer(integerPart).reverse();
        StringBuffer inserted = new StringBuffer();
        for(int i = 0, len = reversed.length(); i < len; i++) {
            if(i >= 3 && i % 3 == 0) {
                inserted.append(',');
            }
            inserted.append(reversed.charAt(i));
        }
        integerPart = inserted.reverse().toString();

        if(scale > 0) {
            // 小数パートを編集
            StringBuffer decimalBuff = new StringBuffer(decimalPart);
            for(int i = decimalBuff.length(); i < scale; i++) {
                decimalBuff.append('0');
            }
            decimalPart = "." + decimalBuff.toString();
        }

        // 整数パートと小数パートを連結
        String formatted = integerPart + decimalPart;

        if(isMinus) {
            // 負号を再現
            formatted = MINUS + formatted;
        }

        if(formatted.length() > maxLength) {
            // 編集結果の桁数が最大桁数を超えた場合は例外をスロー
            throw new IllegalArgumentException("編集結果が最大桁数をオーバー：[" + formatted + "]");
        }
        else if(formatted.length() < maxLength) {
            // 編集結果の桁数が最大桁数に満たない場合は左に空白を詰める
            StringBuffer padingBuff = new StringBuffer();
            for(int i = 0, len = maxLength - formatted.length(); i < len; i++) {                padingBuff.append(' ');
            }
            formatted = padingBuff.append(formatted).toString();
        }

        return formatted;
    }

    /**
     * <p>[概 要] 日付の書式編集を行います。(スラッシュ編集)</p>
     * <p>[詳 細] 編集対象がnullまたは空文字列の場合、編集せずにそのまま返します。
     *            編集対象が半角数字のみでない場合、IllegalArgument例外が発生します。
     *            編集対象が6桁でも8桁でもない場合、IllegalArgument例外が発生します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rawDate 編集対象となる日付
     * @return 編集後の文字列
     */
    public static String formatDate(String rawDate) {
        if(rawDate == null || rawDate.equals("")) {
            // 編集対象がnullまたは空文字列の場合
            return rawDate;
        }

        // 半角数字のみかチェック
        if (!InputChecker.numericCheck(rawDate)) {
            // 編集対象が不正なので例外をスロー
            throw new IllegalArgumentException("不正な編集対象：[" + rawDate + "]");
        }

        if(rawDate != null && rawDate.length() == 8) {
            // yyyyMMdd形式であると仮定
            StringBuffer yyyymmdd = new StringBuffer(rawDate);
            yyyymmdd.insert(4, '/');
            yyyymmdd.insert(7, '/');

            // yyyy/MM/dd形式として返す
            return yyyymmdd.toString();
        }
        else if(rawDate != null && rawDate.length() == 6) {
            // yyyyMM形式であると仮定
            StringBuffer yyyymm = new StringBuffer(rawDate);
            yyyymm.insert(4, '/');

            // yyyy/MM形式として返す
            return yyyymm.toString();
        }
        else {
            // 編集対象が不正なので例外をスロー
            throw new IllegalArgumentException("不正な編集対象：[" + rawDate + "]");
        }
    }

    /**
     * <p>[概 要] 数値の書式編集を解除します。</p>
     * <p>[詳 細] 左側の空白、ゼロと全てのカンマを取り除いた結果を返します。
     * <p>[備 考] 特にありません。</p>
     * @param formattedNumber 書式編集された数値文字列
     * @return 書式編集を解除した結果
     */
    public static String resetNumberFormat(String formattedNumber) {
        String result = StringUtil.removeChar(
                            StringUtil.ltrim(formattedNumber), ',');

        if ((result.length() > 0) && !result.equals("0")) {
            try {
                BigDecimal value = new BigDecimal(result);
                DecimalFormat formatter = new DecimalFormat("0");
                result = formatter.format(value);
            } catch (NumberFormatException e) {
                // 数値変換に失敗してもエラーにしない
            }
        }

        return result;
    }

    /**
     * <p>[概 要] 日付の書式編集を解除します。</p>
     * <p>[詳 細] 全てのスラッシュを取り除いた結果を返します。
     * <p>[備 考] 特にありません。</p>
     * @param formattedDate 書式編集された日付文字列
     * @return 書式編集を解除した結果
     */
    public static String resetDateFormat(String formattedDate) {
        return StringUtil.removeChar(formattedDate, '/');
    }

    /**
     * <p>[概 要] 日付をフォーマットyyyy年mm月dd日に変換します。</p>
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。</p>
     * @param date 8桁文字列
     * @return 日付 yyyy年mm月dd日
     * @throws Exception 例外
     */
    public static String getFormat(String date) throws Exception{
        try{
            //"99999999"を引数として指定した場合直接"9999年99月99日を戻す。
            if(date.equals("99999999")){
                return "9999年99月99日";
            } else {
                //SimpleDateFormatクラスのオブジェクトを生成
                SimpleDateFormat sdf    = new SimpleDateFormat("yyyymmdd");
                SimpleDateFormat wareki = new SimpleDateFormat("yyyy年mm月dd日");

                //Dateクラスに変換
                Date getDate = sdf.parse(date);

                //カレンダークラスのオブジェクトを生成
                Calendar cal = Calendar.getInstance();
                cal.setTime(getDate);

            //フォーマットyyyy年mm月dd日を返す
                return wareki.format(cal.getTime());
            }
        } catch (Exception e) {
            return date;
        }

    }
}

/*
 * $Log: Formatter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
