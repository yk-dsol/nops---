package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.wattmeterextr.wattmeterextr;

import java.util.GregorianCalendar;

import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.ITimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SpecificTimeScheduleIterator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 日時編集ユーティリティです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/15 CWK2-0110 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西野 淳子
 * @author 2006/08/15 野崎 啓史 CWK2-0110 MA 故障対応
 */
final class TimeSetUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimeSetUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(TimeSetUtil.class);

    /**
     * スケジューラの実行間隔です。
     */
    private static final ITimeSpan DAY_SPAN = new SimpleTimeSpan(1, 0, 0, 0);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TimeSetUtil() {
    }

    /**
     * <p>[概 要] 編集した時間を返します。</p>
     * <p>[詳 細] int型の起動開始時刻をString型のHHMM形式に変換し、返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param startTime 起動開始時刻
     * @return 編集した日付
     */
    static final String editTimeIntToString(int startTime) {

        return StringUtil.leftPadding((new Integer(startTime)).toString(), "0", 4);
    }

    /**
     * <p>[概 要] 毎日一回起動するタスク実行時間の反復子を生成します。</p>
     * <p>[詳 細] 秒は0秒として扱います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param time 時分
     * @return タスク実行時間の反復子
     */
    public static IScheduleIterator createScheduleIterator(int time) {

        int hour = time / 100;    // 時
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
        // CWK2-0110MA追加開始
        iterator.setAdjustabilityOfCurrentTime(false);
        // CWK2-0110MA追加終了
        return iterator;
    }
}
/*
 * $Log: TimeSetUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
