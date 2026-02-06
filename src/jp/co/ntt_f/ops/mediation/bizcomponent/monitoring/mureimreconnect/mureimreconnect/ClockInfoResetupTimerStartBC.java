package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.ITimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SpecificTimeScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 時計情報再設定タイマ起動処理クラスです。</p>
 * <p>[詳 細] 特通信サーバ起動時に呼び出され、ＭＵＲＥの時計の
 *            再設定を行うためのタイマを登録します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class ClockInfoResetupTimerStartBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ClockInfoResetupTimerStartBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "時計情報再設定タイマ起動処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ClockInfoResetupTimerStartBC.class);

    /**
     * スケジュール情報 B のタスク実行間隔です。
     */
    private static final ITimeSpan ITERATOR_B_PERIOD = new SimpleTimeSpan(1, 0, 0, 0);

    /**
     * スケジュール情報 B のタスク実行回数です。
     */
    private static final long ITERATOR_B_COUNT = 0L;

    /**
     * 時計設定通知タイムアウト時です。
     */
    private static final int CLOCK_INFO_RESETUP_HOUR = 2;

    /**
     * 時計設定通知タイムアウト分です。
     */
    private static final int CLOCK_INFO_RESETUP_MINUTE = 30;

    /**
     * 時計設定通知タイムアウト分です。
     */
    private static final int CLOCK_INFO_RESETUP_SECOND = 0;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public ClockInfoResetupTimerStartBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        /*
         * スケジュール情報を編集します。
         */
        // 時計設定通知時間
        Date setupDate = new Date();

        Calendar nowCalendar = Calendar.getInstance();
        Calendar setupCalendar = Calendar.getInstance();

        setupCalendar.set(Calendar.HOUR_OF_DAY, CLOCK_INFO_RESETUP_HOUR);
        setupCalendar.set(Calendar.MINUTE, CLOCK_INFO_RESETUP_MINUTE);
        setupCalendar.set(Calendar.SECOND, CLOCK_INFO_RESETUP_SECOND);
        // 現在日時と比較
        if (nowCalendar.before(setupCalendar)) {
            // 本日の設定時間
            setupDate = setupCalendar.getTime();
        } else {
            setupCalendar.add(Calendar.DATE, 1);
            // 翌日の設定時間
            setupDate = setupCalendar.getTime();
        }

        IScheduleIterator iteratorB = new SpecificTimeScheduleIterator(
                setupDate, ITERATOR_B_PERIOD, ITERATOR_B_COUNT);

        if (MHH.isDebug()) {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
            MHH.debug("タスク登録ＡＰＩパラメータ  "
                    + "実行時間 = [" + formatter.format(setupDate) + "]"
                    + "実行間隔 = [" + ITERATOR_B_PERIOD + "]"
                    + "実行回数 = [" + ITERATOR_B_COUNT + "]"
                    + "タスク = " + new ClockInfoResetupBT().getClass().getName()
            );
        }
        /*
         * タイムアウト電文を作成します。
         */
        ClockInfoResetupTimeoutBO message = new ClockInfoResetupTimeoutBO();
        message.setOpcSbtCd(((Integer)context.get(IBusinessComponent.OPC_SBT_CD_KEY)).intValue());

        if (MHH.isDebug()) {
            MHH.debug("タイムアウト電文  " + message.toString());
        }
        /*
         * ビジネスコンポーネント起動タスクを作成します。
         */
        AbstractSchedulerTask schedulerTask
            = new BusinessComponentRunner(new ClockInfoResetupBT(), message);

        /*
         * 業務処理の仕様上、タスクを永続化する場合は、以下のようにタスクの
         * 永続性フラグを true に設定して下さい。
         * 永続性フラグのデフォルトは false なのでタスクを永続化しない場合は
         * 以下の処理は必要ありません。
         */
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        /*
         * タイマ管理機能へタスクを登録します。
         */
        TimerService timer = TimerService.getInstance();
        String taskId = null;

        try {
            taskId = timer.schedule(message.getOpcSbtCd(), schedulerTask, iteratorB, conn);


        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (MHH.isDebug()) {
            MHH.debug("Scheduled Task ID ==> " + taskId);
            MHH.debug("End   " + this.getClass().getName());
        }

    }

}

/*
 * $Log: ClockInfoResetupTimerStartBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
