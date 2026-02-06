package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.monthrepttotal;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;

import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.ITimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SpecificTimeScheduleIterator;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//CWK2-0117FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;

/**
 * <p>[概 要] 月報集計機能のユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/09/20 CWK2-0117 FC2 対応。<br>
 *            2017/10/03 CWIII-0068 SIバグ修正。</p></p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 * @author 2006/09/20 野崎 啓史 CWK2-0117 FC2 故障対応
 * @author 2017/10/03 陳 ろ CWIII-0068 SIバグ修正
 */
final class MonthReptTotalUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonthReptTotalUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MonthReptTotalUtil.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    public static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    public static final String INFO_END = "LZ00107";

    /**
     * 該当データ無しのメッセージ ID です。
     */
    public static final String ERR_NODATA = "LZ00108";

    // CWIII-0068 SI 削除開始
    ///**
     //* デートフォーマット（Timestamp型）です。
     //*/
    //private static final SimpleDateFormat DF_TIMESTAMP = new SimpleDateFormat(
                    //"yyyy-MM-dd HH:mm:ss.SSSSSSSS");

    ///**
     //* デートフォーマット（YYYYMMDDHHMM）です。
     //*/
    //private static final SimpleDateFormat DF_YYYYMMDDHHMM = new SimpleDateFormat("yyyyMMddHHmm");

    ///**
     //* デートフォーマット（YYYYMMDDHHMM）です。
     //*/
    //private static final SimpleDateFormat DF_YYYYMMDDHHMMSS = new SimpleDateFormat("yyyyMMddHHmmss");

    ///**
     //* デートフォーマット（YYYYMMDD）です。
     //*/
    //private static final SimpleDateFormat DF_YYYYMMDD = new SimpleDateFormat("yyyyMMdd");

    ///**
     //* デートフォーマット（YYYYMM）です。
     //*/
    //private static final SimpleDateFormat DF_YYYYMM = new SimpleDateFormat("yyyyMM");

    ///**
     //* デートフォーマット（DD）です。
     //*/
    //private static final SimpleDateFormat DF_DD = new SimpleDateFormat("dd");
    // CWIII-0068 SI 削除終了

    /**
     * 月初日です。
     */
    private static final String FIRSTDAY = "01";

    /**
     * 計測日の初期値です。
     */
    private static final String INITDAY = "19000101000000";

    /**
     * １ミリ秒です。
     */
    private static final long ONEMILI = 1L;

    /**
     * スケジューラの実行間隔です。
     */
    private static final ITimeSpan DAY_SPAN = new SimpleTimeSpan(1, 0, 0, 0);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MonthReptTotalUtil() {
    }

    /**
     * <p>[概 要] 計測年月日時分を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/10/03 CWIII-0068 SIバグ修正。</p>
     * @param newKeisokuDt 計測日
     * @param newHM 計測時間
     * @return 計測年月日時分秒
     * @throws ParseException ParseException
     */
    public static Timestamp convertKeisokuDateTime(Timestamp newKeisokuDt, String newHM)
                    throws ParseException {
        // CWIII-0068 SI 修正開始
        //return new Timestamp(DF_YYYYMMDDHHMM.parse(
                        //DF_YYYYMMDD.format(DF_TIMESTAMP.parse(newKeisokuDt.toString())) + newHM)
                        //.getTime());
        return new Timestamp(
                new SimpleDateFormat("yyyyMMddHHmm")
                        .parse(new SimpleDateFormat("yyyyMMdd").format(
                                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSSSSS")
                                        .parse(newKeisokuDt.toString()))
                                + newHM)
                        .getTime());
        // CWIII-0068 SI 修正終了
    }

    /**
     * <p>[概 要] 計測年月を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/10/03 CWIII-0068 SIバグ修正。</p>
     * @param newKeisokuDt 計測日
     * @return 計測年月
     * @throws ParseException ParseException
     */
    public static String convertKeisokuDtToMonth(Timestamp newKeisokuDt) throws ParseException {
        // CWIII-0068 SI 修正行
        //return DF_YYYYMM.format(DF_TIMESTAMP.parse(newKeisokuDt.toString()));
        return new SimpleDateFormat("yyyyMM")
                .format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSSSSS")
                        .parse(newKeisokuDt.toString()));
    }

    /**
     * <p>[概 要] 計測年月日時分（月初日マイナス1ミリ秒）を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/10/03 CWIII-0068 SIバグ修正。</p>
     * @param newKeisokuYm 計測年月
     * @return 計測年月日時分秒（月初日マイナス1ミリ秒）
     * @throws ParseException ParseException
     */
    public static Timestamp convertKeisokuDateFirst(String newKeisokuYm) throws ParseException {
        // CWIII-0068 SI 修正行
        //return new Timestamp(DF_YYYYMMDD.parse(newKeisokuYm + FIRSTDAY).getTime() - ONEMILI);
        return new Timestamp(
                new SimpleDateFormat("yyyyMMdd").parse(newKeisokuYm + FIRSTDAY).getTime()
                        - ONEMILI);
    }

    /**
     * <p>[概 要] 計測年月日時分（日報情報記録の検索用）を編集します。</p>
     * <p>[詳 細] 計測年月日時分の時分秒には０を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/10/03 CWIII-0068 SIバグ修正。</p>
     * @param newKeisokuDt 計測日
     * @return 計測年月日時分秒
     * @throws ParseException ParseException
     */
    public static Timestamp convertKeisokuDtForSel(Timestamp newKeisokuDt) throws ParseException {
        // CWIII-0068 SI 修正開始
        //return new Timestamp(DF_YYYYMMDDHHMM.parse(
                        //DF_YYYYMMDD.format(DF_TIMESTAMP.parse(newKeisokuDt.toString()))
                                        //+ DayReptInfoHourRecBO.HOUR00).getTime());
        return new Timestamp(new SimpleDateFormat("yyyyMMddHHmm")
                .parse(new SimpleDateFormat("yyyyMMdd")
                        .format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSSSSS")
                                .parse(newKeisokuDt.toString()))
                        + DayReptInfoHourRecBO.HOUR00)
                .getTime());
        // CWIII-0068 SI 修正終了
    }

    /**
     * <p>[概 要] 計測年月日時分（日報情報記録の検索用（月初日指定)）を編集します。</p>
     * <p>[詳 細] 計測年月日に月初日（１）を設定し、時分の時分秒には０を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/10/03 CWIII-0068 SIバグ修正。</p>
     * @param newKeisokuDt 計測日
     * @return 計測年月日時分秒
     * @throws ParseException ParseException
     */
    public static Timestamp convertKeisokuDtForSelFirstDay(Timestamp newKeisokuDt) throws ParseException {
        // CWIII-0068 SI 修正開始
        //return new Timestamp(DF_YYYYMMDDHHMM.parse(
                        //DF_YYYYMM.format(DF_TIMESTAMP.parse(newKeisokuDt.toString()))
                                        //+ FIRSTDAY
                                        //+ DayReptInfoHourRecBO.HOUR00).getTime());
        return new Timestamp(
                new SimpleDateFormat("yyyyMMddHHmm").parse(new SimpleDateFormat("yyyyMM")
                        .format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSSSSS")
                                .parse(newKeisokuDt.toString()))
                        + FIRSTDAY + DayReptInfoHourRecBO.HOUR00).getTime());
        // CWIII-0068 SI 修正終了
    }

    /**
     * <p>[概 要] 計測日を判定します。</p>
     * <p>[詳 細] 計測日が月初日かどうかを判定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/10/03 CWIII-0068 SIバグ修正。</p>
     * @param newKeisokuDt 計測日
     * @return 計測日（日）
     * @throws ParseException ParseException
     */
    public static boolean judgeKeisokuDt(Timestamp newKeisokuDt) throws ParseException {
        // CWIII-0068 SI 修正行
        //return FIRSTDAY.equals(DF_DD.format(DF_TIMESTAMP.parse(newKeisokuDt.toString())));
        return FIRSTDAY.equals(new SimpleDateFormat("dd")
                .format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSSSSS")
                        .parse(newKeisokuDt.toString())));
    }

    /**
     * <p>[概 要] 計測年月日時分（日報情報記録の検索用）を編集します。</p>
     * <p>[詳 細] 計測年月日時分の時分秒には０を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/10/03 CWIII-0068 SIバグ修正。</p>
     * @return 計測年月日初期値
     * @throws ParseException ParseException
     */
    public static Timestamp getInitKeisokuDt() throws ParseException {
        // CWIII-0068 SI 修正行
        //return new Timestamp(DF_YYYYMMDDHHMMSS.parse(INITDAY).getTime());
        return new Timestamp(
                new SimpleDateFormat("yyyyMMddHHmmss").parse(INITDAY).getTime());
    }

    /**
     * <p>[概 要] 汎用コードマスタ検索時のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param table テーブル名
     * @param key 検索キー
     */
    public static void writeErrorLogMsg(String functionName, String userId, String table, String key) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_NODATA);
        logHelper.setMessageValues(new Object[] {table, key});
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 日報月報情報索引検索時のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param table テーブル名
     * @param key 検索キー
     */
    public static void writeWarningLogMsg(String functionName, String userId, String table, String key) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_NODATA);
        logHelper.setMessageValues(new Object[] {table, key});
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 毎日一回起動するタスク実行時間の反復子を生成します。</p>
     * <p>[詳 細] 秒は0秒として扱います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param time 時分
     * @return タスク実行時間の反復子
     */
    public static IScheduleIterator createScheduleIterator(int time) {
        int hour = time / 100; // 時
        int minutes = time % 100; // 分
        // 現在日時を取得
        GregorianCalendar current = new GregorianCalendar();
        // 開始日時の設定
        GregorianCalendar startTime = (GregorianCalendar) current.clone();
        startTime.set(GregorianCalendar.HOUR_OF_DAY, hour);
        startTime.set(GregorianCalendar.MINUTE, minutes);
        startTime.set(GregorianCalendar.SECOND, 0);
        // 1日一回のスケジュールを入れる
        IScheduleIterator iterator = new SpecificTimeScheduleIterator(
                        startTime.getTime(), DAY_SPAN);
        return iterator;
    }
}

/*
 * $Log: MonthReptTotalUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
