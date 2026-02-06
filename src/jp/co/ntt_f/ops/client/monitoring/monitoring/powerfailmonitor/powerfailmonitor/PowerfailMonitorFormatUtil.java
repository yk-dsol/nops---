package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.MainDuringTrblFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 画面表示形式の文字列作成ユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/25 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/05 CW22-0110 SI 修正。</p>
 * <p>[履 歴] 2007/03/24 CW22-0221 SI 修正。</p>
 * <p>[履 歴] 2007/03/26 CW22-0227 SI 修正。</p>
 *            2007/09/20 v3_1-99 変更。
 *            2007/12/04 v3_2-365 変更。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/25 浅野 智博 初版
 * @author 2007/03/05 浅野 智博 CW22-0110 SI バグ修正
 * @author 2007/03/24 浅野 智博 CW22-0221 SI バグ修正
 * @author 2007/03/26 浅野 智博 CW22-0227 SI バグ修正
 * @author 2007/09/18 方 頴慧  v3_1-99 変更
 * @author 2007/12/04 方 頴慧  v3_2-365 変更
 */
final class PowerfailMonitorFormatUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorFormatUtil.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 時間計算エラーテキストです。
     */
    //v3_1-99 変更行
    //private static final String TEXT_CALC_ERR = "算出不能";
    private static final String TEXT_CALC_ERR = "未設定";

    /**
     * 分表示の文字列長です。
     */
    private static final int LEN_MINUTE_DISP = 2;

    /**
     * 運転時間が0分以下のテキストです。
     */
    private static final String TEXT_OPE_ZERO = "0:00";

    /**
     * 経過時間の上限値です。
     */
    private static final int KEIKA_MAX = 9999;

    /**
     * 経過時間が上限以上のテキストです。
     */
    private static final String TEXT_KEIKA_MAX = "9999:59";

    /**
     * 運転可能残時間の上限値です。
     */
    private static final int ZAN_HOUR_MAX = 999;

    /**
     * 運転可能残時間が上限以上のテキストです。
     */
    private static final String TEXT_ZAN_HOUR_MAX = "999:59";

    /**
     * 日時文字列の前後に付加するキャラクタ
     */
    private static final char[] DATE_ADD_CHARS = {'(', ')', ' ', ' '};

    /**
     * ツールチップに表示させる改行コードです。
     */
    private static final String BR = "<br>";

    /**
     * ツールチップに表示させる項目（対応分類）です。
     */
    private static final String TAIOUBUNRUI_NM = "対応分類：";

    /**
     * ツールチップに表示させるメッセージです。
     */
    private static final String MESSAGE = "通信異常により、停電情報は情報更新できません。";
    //v3_2-365 追加開始
    /**
     * ツールチップに表示させる項目（特異情報有り）です。
     */
    private static final String TOUKUI_INFO = "特異情報有り";
    //v3_2-365 追加終了
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private PowerfailMonitorFormatUtil() {
    }

    /**
     * <p>[概 要] 日時識別を判断し、指定された日時文字列の前後に文字を付加して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] value:"1:02:03", dateSbt:「初期情報」, length:10 の場合、"(   1:02:03)"を返します。</p>
     * @param value 編集対象文字列
     * @param dateSbt 日時識別
     * @param length 編集後の文字列長
     * @return 編集した文字列
     */
    public static String modifyDaytime(String value, int dateSbt, int length) {

        if ((value == null) || ("".equals(value))) {
            return "";
        }

        // 日時識別によって前後に付加するキャラクタを決める
        int idx = 0;
        if (dateSbt == KeihoDtSbtFlgConstants.CHG_INFO) {
            // 日時識別が変化情報の場合は半角スペース
            idx = 2;
        }

        // 日時識別が初期情報の場合は時刻の前後に中括弧を付加する
        StringBuffer sb = new StringBuffer();
        sb.append(DATE_ADD_CHARS[idx++]);
        for (int i = 0; i < (length - value.length()); i++) {
            // lengthに足らない桁数分、半角スペースを付加
            sb.append(" ");
        }
        sb.append(value);
        sb.append(DATE_ADD_CHARS[idx]);

        return sb.toString();
    }

    /**
     * <p>[概 要] 指定された Date を "MM/dd" パターンに編集した文字列から
     *            "Z9/Z9"形式に変換した文字列を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 年、月とも、先頭の桁がゼロの場合は、半角スペースに置換します。</p>
     * @param date 日時
     * @return Z9/Z9 に編集した文字列
     */
    public static String formatDate(Date date) {

        if (date == null) {
            return "";
        }

        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd");
        String stringDate = dateFormat.format(date);

        // それぞれ月・日の1桁目がゼロの場合は
        // ゼロを半角スペースに置換("01/02"→" 1/ 2")
        char[] charArray = stringDate.toCharArray();
        if (charArray[0] == '0') {
            charArray[0] = ' ';
        }
        if (charArray[3] == '0') {
            charArray[3] = ' ';
        }
        return new String(charArray);
    }

    /**
     * <p>[概 要] 指定された Date を "HH:mm:ss" パターンに編集した文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 時については、先頭の桁がゼロの場合は、半角スペースに置換します。</p>
     * @param date 日時
     * @return Z9:99:99 に編集した文字列
     */
    public static String formatTime(Date date) {

        if (date == null) {
            return "";
        }

        SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
        String stringDate = dateFormat.format(date);

        // 時の頭がゼロの場合はゼロを半角スペースに置換("01:02:03"→" 1:02:03")
        char[] charArray = stringDate.toCharArray();
        if (charArray[0] == '0') {
            charArray[0] = ' ';
        }
        return new String(charArray);
    }

    /**
     * <p>[概 要] 指定された Date を "MM/dd HH:mm:ss" パターンに編集した文字列から
     *            "Z9/Z9 Z9:99:99"形式に変換した文字列を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 年、月、および時については、先頭の桁がゼロの場合は、半角スペースに置換します。</p>
     * @param date 日時
     * @return Z9/Z9 に編集した文字列
     */
    public static String formatDayTime(Date date) {

        if (date == null) {
            return "";
        }

        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd HH:mm:ss");
        String stringDate = dateFormat.format(date);

        // それぞれ月・日・時の1桁目がゼロの場合は
        // ゼロを半角スペースに置換("01/02 01:02:03"→" 1/ 2  1:02:03")
        char[] charArray = stringDate.toCharArray();
        if (charArray[0] == '0') {
            charArray[0] = ' ';
        }
        if (charArray[3] == '0') {
            charArray[3] = ' ';
        }
        if (charArray[6] == '0') {
            charArray[6] = ' ';
        }
        return new String(charArray);
    }

    /**
     * <p>[概 要] 停電発生回数を "ZZZ,ZZ9" 形式に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param count 停電発生回数
     * @return "ZZZ,ZZ9" 形式に変換された回数
     */
    public static String formatNumber(int count) {

        NumberFormat formatter = NumberFormat.getNumberInstance();
        return formatter.format(count);
    }

    /**
     * <p>[概 要] 取得した時間（分）を「HH:mm」の型へ変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/07 v3_1-99 削除
     * @param initialTm 運転可能残時間(分)
     * @param nowTime 現在日時
     * @param genDt 警報発生日時
     * @param keihoDtSbt 警報日時識別
     * @return HH:mm 型の運転可能残時間
     */
    //public static String chgHhMmTime (int initialTm, long nowTime, Date genDt, int keihoDtSbt) {
    //
    //    // (運転/放電)残時間が論理的null値の場合、または、
    //    // (エンジン/蓄電池)の警報日時識別が変化情報以外の場合
    //    if ((initialTm == NullValueConstants.INT_NULL)
    //            || (keihoDtSbt != KeihoDtSbtFlgConstants.CHG_INFO)) {
    //        // 「算出不能」テキストを返す
    //        return TEXT_CALC_ERR;
    //
    //    // 警報発生日時が null の場合
    //    } else if (genDt == null) {
    //        // 「算出不能」テキストを返す
    //        return TEXT_CALC_ERR;
    //
    //    // 運転可能時間が0分以下の場合
    //    } else if (initialTm <= 0) {
    //        // 「 0:00」テキストを返す
    //        return TEXT_OPE_ZERO;
    //    }
    //
    //    // 経過時間(分)を算出
    //    long longKeikaSec = nowTime - genDt.getTime();
    //    if (longKeikaSec < 0) {
    //        // 負数になる場合はゼロとする
    //        longKeikaSec = 0;
    //    }
    //    int intKeikaMin = Math.round(longKeikaSec / (60 * 1000));
    //
    //    // 残時間(分)を算出
    //    int intRestMinute = initialTm - intKeikaMin;
    //
    //    // 残時間を「HH:mm」型へ変換
    //    int intHour = intRestMinute / 60;
    //    int intMinute = intRestMinute % 60;
    //
    //    // 最大表示桁数をオーバーする場合は表示できる最大値に補正
    //    if (ZAN_HOUR_MAX < intHour) {
    //        return TEXT_ZAN_HOUR_MAX;
    //    }
    //
    //    if ((intHour <= 0) && (intMinute <= 0)) {
    //        return TEXT_OPE_ZERO;
    //    }
    //
    //    // 「HH:mm」の型を初期化
    //    StringBuffer hhmm = new StringBuffer();
    //    // 文字変換
    //    hhmm.append(String.valueOf(intHour));
    //    hhmm.append(":");
    //    hhmm.append(StringUtil.leftPadding(String.valueOf(intMinute), "0", LEN_MINUTE_DISP));
    //
    //    return hhmm.toString();
    //}
    
    /**
     * <p>[概 要] 取得した時間（分）を「hh:mm H」の型へ変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-99 新規</p>
     * @param untenImTm 運転可能残時間
     * @return hh:mm H型の運転可能残時間
     */
    public static  String chgHhMmTime (int untenImTm) {

        // 運転可能時間がnullの場合
        if (untenImTm == NullValueConstants.INT_NULL) {

            // 「未設定」テキストを返す
            return TEXT_CALC_ERR;
        // 運転可能時間が0分以下の場合
        } else if (untenImTm <= 0) {

            // 「0:00」テキストを返す
            return TEXT_OPE_ZERO;
        }
        try {

            // 分を時間で割る
            int intHour = untenImTm / 60;
            int intMinute = untenImTm % 60;

            // 「hh:mm H」の型を初期化
            StringBuffer hhmmH = new StringBuffer();
            // 文字変換
            hhmmH.append(intHour);
            hhmmH.append(":");
            hhmmH.append(StringUtil.leftPadding(String.valueOf(intMinute), "0", LEN_MINUTE_DISP));

            return hhmmH.toString();
        } catch (Exception e) {

            // 「未設定」テキストを返す
            return TEXT_CALC_ERR;
        }
    }


    /**
     * <p>[概 要] ENG・蓄電池の運転可能残時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/07 v3_1_99 削除。</p>
     * @param alarmGenDt 警報発生日時
     * @param keihoDtSbt 警報日時識別
     * @param nowDateGetTime 現在日時(ミリ秒)
     * @param untenImTm 運転可能初期時間(分)
     * @return ENG・蓄電池の運転可能残時間(分)
     */
    // CW22-0227SI 修正開始
    //public static int getEngBatOpeImTm(Date alarmGenDt,
    //                             long nowDateGetTime,
    //                             int untenImTm) {
    //public static int getEngBatOpeImTm(Date alarmGenDt,
    //                             int keihoDtSbt,
    //                             long nowDateGetTime,
    //                             int untenImTm) {
    // CW22-0227SI 修正終了
    //
    //    // 運転可能初期時間が論理的NULL値の場合
    //    if (untenImTm == NullValueConstants.INT_NULL) {
    //        // 論理的NULL値を返す
    //        return NullValueConstants.INT_NULL;
    //    }
    //
    //    // 警報発生日時がnullの場合
    //    if (alarmGenDt == null) {
    //        // 論理的NULL値を返す
    //        return NullValueConstants.INT_NULL;
    //    }
    //
    //    // CW22-0227SI 追加開始
    //    // 警報日時識別が変化情報でない場合
    //    if (keihoDtSbt != KeihoDtSbtFlgConstants.CHG_INFO) {
    //        // 論理的NULL値を返す
    //        return NullValueConstants.INT_NULL;
    //    }
    //    // CW22-0227SI 追加終了
    //
    //    // 経過時間(単位:秒)を算出(= 現在日時(秒) - 警報発生日時(秒))
    //    // (ミリ秒)から(秒)に変換した値で算出
    //    long longEngOpeHour = (nowDateGetTime / 1000) - (alarmGenDt.getTime() / 1000);
    //
    //    // 警報発生日時が未来の場合、経過時間はゼロとして扱う
    //    if (longEngOpeHour < 0) {
    //        longEngOpeHour = 0;
    //    }
    //    // 運転可能残時間(単位:秒)を算出(= 運転可能初期時間(秒) - 経過時間(秒))
    //    long untenSecond = untenImTm * 60 - longEngOpeHour;
    //    // 運転可能残時間(単位:分)に変換(余った秒は切り捨て)
    //    int answer = (int) (untenSecond / 60);
    //
    //    // ゼロ以下となる場合はゼロを返す
    //    if (answer < 0) {
    //        answer = 0;
    //    }
    //    return answer;
    //}

    /**
     * <p>[概 要] 運転(放電)可能残時間(分)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/24 CW22-0221 SI 対応により追加。
     *            2007/12/07 v3_1-99 削除</p>
     * @param opeCnt 警報件数
     * @param untenImTm 運転(放電)可能初期時間
     * @param alarmGenDt 警報発生日時
     * @param untenKeihoDtSbt 警報日時識別
     * @param presentMilliSecond 現在日時
     * @return 運転(放電)可能残時間(分)
     */
    //public static int getIntEngBatOpeTm(int opeCnt,
    //        int untenImTm,
    //        Date alarmGenDt,
    //        int untenKeihoDtSbt,
    //        long presentMilliSecond) {
    //
    //    int answer = Integer.MAX_VALUE;
    //
    //    // 警報が存在しない場合は最大値を返す
    //    if (opeCnt <= 0) {
    //        return answer;
    //    }
    //
    //    // 運転(放電)可能初期時間が論理的NULL値、または警報日時識別が変化情報でない場合
    //    if ((untenImTm == NullValueConstants.INT_NULL)
    //        || (untenKeihoDtSbt != KeihoDtSbtFlgConstants.CHG_INFO)) {
    //        // 論理的NULL値を返す
    //        return NullValueConstants.INT_NULL;
    //    }
    //
    //    // 警報発生日時がnullの場合
    //    if (alarmGenDt == null) {
    //        // 論理的NULL値を返す
    //        return NullValueConstants.INT_NULL;
    //    }
    //
    //    // 現在日時が論理的null値の場合
    //    if (presentMilliSecond == NullValueConstants.LONG_NULL) {
    //        // 論理的null値を返す
    //        return NullValueConstants.INT_NULL;
    //    }
    //
    //    // 経過時間(単位:秒)を算出(= 現在日時(秒) - 警報発生日時(秒))
    //    // (ミリ秒)から(秒)に変換した値で算出
    //    long longEngOpeHour =
    //        (presentMilliSecond / 1000) - (alarmGenDt.getTime() / 1000);
    //
    //    // 警報発生日時が未来の場合、経過時間はゼロとして扱う
    //    if (longEngOpeHour < 0) {
    //        longEngOpeHour = 0;
    //    }
    //    // 運転(放電)可能残時間(単位:秒)を算出(= 運転(放電)可能初期時間(秒) - 経過時間(秒))
    //    long untenSecond = untenImTm * 60 - longEngOpeHour;
    //    // 運転(放電)可能残時間(単位:分)に変換(余った秒は切り捨て)
    //    answer = (int) (untenSecond / 60);
    //
    //    // ゼロ以下となる場合はゼロを返す
    //    if (answer < 0) {
    //        answer = 0;
    //    }
    //    return answer;
    //}
    /**
     * <p>[概 要] 運転(放電)可能残時間(分)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/09/18 v3_1-99 新規。</p>
     * @param untenImTm 運転(放電)可能初期時間
     * @return 運転(放電)可能時間(分)
     */
    public static int getIntEngBatOpeTm(int untenImTm) {

        int answer = Integer.MAX_VALUE;

        // 運転(放電)可能初期時間が論理的NULL値場合
        if ((untenImTm == NullValueConstants.INT_NULL)) {
            // 論理的NULL値を返す
            return NullValueConstants.INT_NULL;
        }

        // 運転(放電)可能時間(単位:分)
        answer = untenImTm;

        // ゼロ以下となる場合はゼロを返す
        if (answer < 0) {
            answer = 0;
        }
        return answer;
    }


    /**
     * <p>[概 要] 経過時間を算出し、「HH:mm」の型へ変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmGenDt 最新発生日時
     * @param alarmRestDt 最新復旧日時
     * @param nowDateGetTime 現在時刻(ミリ秒)
     * @return 停電の経過時間
     */
    public static String getKeitaTime(
            Date alarmGenDt, Date alarmRestDt, long nowDateGetTime) {

        // 最新発生日時がnullの場合
        if (alarmGenDt == null) {
            // 空文字を返す
            return "";
        }

        // 経過時間(単位:秒)を算出
        long hhmmss = 0;
        // 発生中の場合(警報復旧日時がnull)
        if (alarmRestDt == null) {
            // 現在時刻(秒) - 最新発生日時(秒)
            // (ミリ秒)から(秒)に変換した値で算出
            hhmmss = (nowDateGetTime / 1000) - (alarmGenDt.getTime() / 1000);

        // 復旧している場合(警報復旧日時がnullではない)
        } else {
            // 最新復旧日時(秒) - 最新発生日時(秒)
            // (ミリ秒)から(秒)に変換した値で算出
            hhmmss = (alarmRestDt.getTime() / 1000) - (alarmGenDt.getTime() / 1000);
        }

        // 経過時間がマイナスの場合、ゼロとして扱う
        if (hhmmss < 0) {
            hhmmss = 0;
        }

        // 経過時間(単位:秒)から時(Hour)部分を抽出
        long hh = hhmmss / (60 * 60);
        // 余った秒数(単位:秒)を抽出
        hhmmss = hhmmss - (hh * 60 * 60);
        // 余った秒数(単位:秒)を分に変換(単位:分)(切捨て)
        long mm = (long) Math.floor(hhmmss / 60);
        // 時(Hour)部分が最大表示桁数をオーバーする場合は表示できる最大値に補正
        if (KEIKA_MAX < hh) {
            return TEXT_KEIKA_MAX;
        }

        // 算出した経過時間を文字列に表示書式に変換
        StringBuffer powerFailMnTm = new StringBuffer();
        powerFailMnTm.append(String.valueOf(hh));
        powerFailMnTm.append(":");
        powerFailMnTm.append(StringUtil.leftPadding(String.valueOf(mm), "0", LEN_MINUTE_DISP));

        return powerFailMnTm.toString();
    }

    /**
     * <p>[概 要] 累積経過時間(秒)を算出して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/02 CW22-0110 SI 対応により追加。</p>
     * @param totalSec 累積経過秒(秒)
     * @param alarmGenDt 最新発生日時
     * @param alarmRestDt 最新復旧日時
     * @param nowDateGetTime 現在時刻(ミリ秒)
     * @return 停電の累積経過時間(秒)
     */
    public static int getIntTotalSec(
            int totalSec, Date alarmGenDt, Date alarmRestDt, long nowDateGetTime) {

        // 累積経過秒(秒)がマイナス値の場合、ゼロとして扱う
        if (totalSec < 0) {
            totalSec = 0;
        }

        // 経過時間(単位:秒)を算出
        int hhmmss = 0;
        // 発生中(最新復旧日時がnull)で、最新発生日時がnullではない場合
        // (復旧しているか、または最新発生日時がnullの場合、累積経過秒がそのまま累積経過時間となる)
        if ((alarmRestDt == null) && (alarmGenDt != null)) {
            // 経過時間(単位:ミリ秒)を秒に変換
            // (ミリ秒)から(秒)に変換した値で算出
            hhmmss = (int) ((nowDateGetTime / 1000) - (alarmGenDt.getTime() / 1000));

            // 経過時間がマイナスの場合、ゼロとして扱う
            if (hhmmss < 0) {
                hhmmss = 0;
            }
        }

        // 累積経過時間(秒)を算出(= 前回までの累積経過秒 + 今回の経過時間(秒))
        hhmmss = totalSec + hhmmss;

        return hhmmss;
    }

    /**
     * <p>[概 要] 累積経過時間を算出し、「HH:mm」の型へ変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param totalSec 累積経過秒(秒)
     * @param alarmGenDt 最新発生日時
     * @param alarmRestDt 最新復旧日時
     * @param nowDateGetTime 現在時刻(ミリ秒)
     * @return 停電の累積経過時間
     */
    public static String getTotalSec(
            int totalSec, Date alarmGenDt, Date alarmRestDt, long nowDateGetTime) {

        // CW22-0110SI 追加開始
        int hhmmss = getIntTotalSec(totalSec, alarmGenDt, alarmRestDt, nowDateGetTime);
        // CW22-0110SI 追加終了

        // CW22-0110SI 削除開始
        //// 累積経過秒(秒)がマイナス値の場合、ゼロとして扱う
        //if (totalSec < 0) {
        //    totalSec = 0;
        //}

        //// 経過時間(単位:秒)を算出
        //long hhmmss = 0;
        //// 発生中(最新復旧日時がnull)で、最新発生日時がnullではない場合
        //// (復旧しているか、または最新発生日時がnullの場合、累積経過秒がそのまま累積経過時間となる)
        //if ((alarmRestDt == null) && (alarmGenDt != null)) {
        //    // 経過時間(単位:ミリ秒)を秒に変換
        //    // (ミリ秒)から(秒)に変換した値で算出
        //    hhmmss = (nowDateGetTime / 1000) - (alarmGenDt.getTime() / 1000);

        //    // 経過時間がマイナスの場合、ゼロとして扱う
        //    if (hhmmss < 0) {
        //        hhmmss = 0;
        //    }
        //}

        //// 累積経過時間(秒)を算出(= 前回までの累積経過秒 + 今回の経過時間(秒))
        //hhmmss = totalSec + hhmmss;
        // CW22-0110SI 削除終了

        // 経過時間(単位:秒)から時(Hour)部分を抽出
        // CW22-0110SI 修正開始
        //long hh = hhmmss / (60 * 60);
        int hh = hhmmss / (60 * 60);
        // CW22-0110SI 修正終了

        // 余った秒数(単位:秒)を抽出
        hhmmss = hhmmss - (hh * 60 * 60);

        // 余った秒数(単位:秒)を分に変換(単位:分)(切捨て)
        // CW22-0110SI 修正開始
        //long mm = (long) Math.floor(hhmmss / 60);
        int mm = (int) Math.floor(hhmmss / 60);
        // CW22-0110SI 修正終了

        // 時(Hour)部分が最大表示桁数をオーバーする場合は表示できる最大値に補正
        if (KEIKA_MAX < hh) {
            return TEXT_KEIKA_MAX;
        }

        // 算出した経過時間を文字列に表示書式に変換
        StringBuffer powerFailMnTm = new StringBuffer();
        powerFailMnTm.append(String.valueOf(hh));
        powerFailMnTm.append(":");
        powerFailMnTm.append(StringUtil.leftPadding(String.valueOf(mm), "0", LEN_MINUTE_DISP));

        return powerFailMnTm.toString();
    }

    /**
     * <p>[概 要] ビルセルに表示させるツールチップテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billNm ビル名称
     * @param billKnm ビル読み仮名
     * @param sisnkaiNm 資産管理会社名
     * @param taioubunruiNm 対応分類名称
     * @param mTroubleFlg Ｍ系異常フラグ
     * @return ビルセルに表示させるツールチップテキスト
     */
    public static String createBillToolTip(String billNm, String billKnm, String sisnkaiNm,
            String taioubunruiNm, int mTroubleFlg) {

        StringBuffer toolTipText = new StringBuffer();

        toolTipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);

        toolTipText.append(billNm);
        toolTipText.append(" (");
        toolTipText.append(billKnm);
        toolTipText.append(") ");
        toolTipText.append(sisnkaiNm);

        if (taioubunruiNm != null) {
            toolTipText.append(BR);
            toolTipText.append(TAIOUBUNRUI_NM);
            toolTipText.append(taioubunruiNm);
        }

        if (mTroubleFlg == MainDuringTrblFlagConstants.TROUBLE) {
            toolTipText.append(BR);
            toolTipText.append(MESSAGE);
        }
        toolTipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return toolTipText.toString();
    }

    /**
     * <p>[概 要] 特異情報セルに表示させるツールチップテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_2-365 新規。</p>
     * @param tokuiInfoFlg 特異情報有無フラグ
     * @return ビルセルに表示させるツールチップテキスト
     */
    public static String createTokuiToolTip(int  tokuiInfoFlg) {

        StringBuffer toolTipText = new StringBuffer();

        //特異情報有場合「特異情報有り」テキストを設定
        toolTipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);
        toolTipText.append(TOUKUI_INFO);
        toolTipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return toolTipText.toString();
    }
}

/*
 * $Log: PowerfailMonitorFormatUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
