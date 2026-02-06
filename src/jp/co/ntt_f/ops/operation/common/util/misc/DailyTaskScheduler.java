package jp.co.ntt_f.ops.operation.common.util.misc;

import java.util.GregorianCalendar;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.ITimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SpecificTimeScheduleIterator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 毎日起動するタスクスケジューラのユーティリティメソッドコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/11 CWK2-0032 MA 対応。</p>
 * <p>[履 歴] 2007/11/15 v3_1-437 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/08/11 広瀬 直之 CWK2-0032 MA 故障対応
 * @author 2007/11/15 野崎 啓史 v3_1-437 変更
 */
public final class DailyTaskScheduler {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DailyTaskScheduler.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(DailyTaskScheduler.class);

    /**
     * スケジューラの実行間隔です。
     */
    private static final ITimeSpan DAY_SPAN = new SimpleTimeSpan(1, 0, 0, 0);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private DailyTaskScheduler() {
    }

    /**
     * <p>[概 要] 毎日一回起動するタスク実行時間の反復子を生成します。</p>
     * <p>[詳 細] 秒は0秒として扱います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param hour 時
     * @param minutes 分
     * @return タスク実行時間の反復子
     */
    public static IScheduleIterator createScheduleIterator(int hour, int minutes) {
        // 現在日時を取得
        GregorianCalendar current = new GregorianCalendar();
        // 開始日時の設定
        GregorianCalendar startTime = (GregorianCalendar) current.clone();
        startTime.set(GregorianCalendar.HOUR_OF_DAY, hour);
        startTime.set(GregorianCalendar.MINUTE, minutes);
        startTime.set(java.util.GregorianCalendar.SECOND, 0);
        IScheduleIterator iterator = new SpecificTimeScheduleIterator(
                        startTime.getTime(), DAY_SPAN);
        return iterator;
    }

    /**
     * <p>[概 要] 毎日一回起動するタスク実行時間の反復子を生成します。</p>
     * <p>[詳 細] 秒は0秒として扱います。</p>
     * <p>[備 考] タスク実行時間を補正しません。使用する際は注意してください。</p>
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
        // CWK2-0032MA 追加開始
        iterator.setAdjustabilityOfCurrentTime(false);
        // CWK2-0032MA 追加終了
        return iterator;
    }

    /**
     * <p>[概 要] 毎日一回起動するタスク実行時間の反復子を生成します。</p>
     * <p>[詳 細] 秒、ミリ秒を0とし、加算日数後の指定時分に起動する反復子を生成します。</p>
     * <p>[備 考] タスク実行時間を補正します。</p>
     * <p>[履 歴] 2007/11/15 v3_1-437 追加。</p>
     * @param time 時分
     * @param addDay 加算日数
     * @return タスク実行時間の反復子
     */
    public static IScheduleIterator createZeroScheduleIterator(int time, int addDay) {

        int hour = time / 100;
        int minutes = time % 100;
        // 現在日時を取得
        GregorianCalendar current = new GregorianCalendar();
        // 開始日時の設定
        GregorianCalendar startTime = (GregorianCalendar) current.clone();
        startTime.add(GregorianCalendar.DATE, addDay);
        startTime.set(GregorianCalendar.HOUR_OF_DAY, hour);
        startTime.set(GregorianCalendar.MINUTE, minutes);
        startTime.set(GregorianCalendar.SECOND, 0);
        startTime.set(GregorianCalendar.MILLISECOND, 0);
        // 1日一回のスケジュールを入れる
        IScheduleIterator iterator = new SpecificTimeScheduleIterator(
                        startTime.getTime(), DAY_SPAN);
        // 実行時間補正要
        iterator.setAdjustabilityOfCurrentTime(true);
        return iterator;
    }
}
/*
 * $Log: DailyTaskScheduler.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
