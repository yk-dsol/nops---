package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinforeq;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.DelayScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.ITimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect.ClockInfoResetupBT;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] タイマ登録処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public final class TimerSchedulingBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimerSchedulingBC.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "タイマ登録処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TimerSchedulingBC.class);

    /**
     * スケジュール情報 C の遅延時間です。
     */
    private static final ITimeSpan ITERATOR_C_DELAY = new SimpleTimeSpan(0, 0, 0, 0);

    /**
     * スケジュール情報 C のタスク実行回数です。
     */
    private static final long ITERATOR_C_COUNT = 0L;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public TimerSchedulingBC(BusinessComponentContext context) {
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
     * <p>[概 要] タイマ登録処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 個々の業務処理でのタイマ登録処理はメソッド分割するようにして下さい。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }
        String taskId = null;
        // 時計設定通知時間
        Date setupDate = new Date();

        try {
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            ITimeSpan iteratorPeriod = new SimpleTimeSpan(0, 0, 0, MultipurpCodeManager.getTimerProperty(
                    conn, MultipurpCodeManager.SNMP_POLLING_INTERVAL, "01", MultipurpCodeManager.CODE_PROP1, 15));


            // 東西ＯＰＣ識別取得
            Integer opcSbtCd = (Integer)context.get(IBusinessComponent.OPC_SBT_CD_KEY);


            /*
             * スケジュール情報を編集します。
             */
            IScheduleIterator iteratorC = new DelayScheduleIterator(
              ITERATOR_C_DELAY, iteratorPeriod, ITERATOR_C_COUNT);

            SNMPInfoReqTimeoutBO message = new SNMPInfoReqTimeoutBO();
            message.setOpcSbtCd(opcSbtCd.intValue());

            /*
             * ビジネスコンポーネント起動タスクを作成します。
             */
            AbstractSchedulerTask schedulerTask
                = new BusinessComponentRunner(new SNMPinfoReqProcessBT(), message);


            if (MHH.isDebug()) {
                SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
                MHH.debug("タスク登録ＡＰＩパラメータ  "
                        + "実行時間 = [" + formatter.format(setupDate) + "]"
                        + "実行間隔 = [" + iteratorPeriod + "]"
                        + "実行回数 = [" + ITERATOR_C_COUNT + "]"
                        + "タスク = " + new ClockInfoResetupBT().getClass().getName()
                );
            }
            if (MHH.isDebug()) {
                MHH.debug("タイムアウト電文  " + message.toString());
            }

            /*
             * タイマ管理機能へタスクを登録します。
             */
            TimerService timer = TimerService.getInstance();

            taskId = timer.schedule(opcSbtCd.intValue(), schedulerTask, iteratorC, conn);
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
 * $Log: TimerSchedulingBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
