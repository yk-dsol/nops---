package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.DelayScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.ITimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定間隔計測要求機能のユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class RegIntMeasReqCommonUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasReqCommonUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasReqCommonUtil.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private RegIntMeasReqCommonUtil() {
    }

    /**
     * <p>[概 要] タイマ管理機能へタスクとスケジュール情報を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param bc 起動するビジネスコンポーネント(ビジネストランザクション)
     * @param message タイムアウト電文
     * @param span 時間間隔
     * @param isEndless タスクが無限に繰り返し実行されるかどうか
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static void schedule(DBConnection conn, IBusinessComponent bc, ITimeoutMessage message,
                                   ITimeSpan span, boolean isEndless) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("登録するタイムアウト電文：" + message);
        }

        // タスク生成
        AbstractSchedulerTask task = new BusinessComponentRunner(bc, message);

        // 永続化可能として設定
        task.setPersistable(true);

        IScheduleIterator iterator;

        if (isEndless) {
            // 現在の時間から一定の間隔だけ遅延した時間から一定の間隔で無限に繰り返し実行
            iterator = new DelayScheduleIterator(span, span);
        } else {
            // 現在の時間から一定の間隔だけ遅延した時間に一度だけ実行
            iterator = new DelayScheduleIterator(span);
        }

        TimerService timer = TimerService.getInstance();

        // タイマ管理機能にタスクを登録
        timer.schedule(message.getOpcSbtCd(), task, iterator, conn);

    }

    /**
     * <p>[概 要] タイマ管理機能へ定間隔計測タイムアウト通知を登録します。</p>
     * <p>[詳 細] 要求タイムアウト時間は汎用コードマスタから取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param timeoutBO 定間隔計測タイムアウト通知電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static void scheduleTimeoutNotice(DBConnection conn, RegIntMeasTimeoutNoticeBO timeoutBO)
                                                                                throws SQLException {

        // タスク実行間隔(秒)
        int seconds;

        if (timeoutBO.getTimeout() != NullValueConstants.INT_NULL) {
            // タイムアウト時間からタスク実行間隔を設定
            seconds = timeoutBO.getTimeout();

        } else {
            // 汎用コードマスタから定間隔計測タイマ設定値：要求タイムアウト時間を取得
            seconds = MultipurpCodeManager.getTimerProperty
                                (conn, MultipurpCodeManager.REGINTMEAS_TIMER_VALUE,
                                 RegIntMeasReqConstants.CODE_REQ_TIMEOUT, MultipurpCodeManager.CODE_PROP1,
                                 RegIntMeasReqConstants.DEFAULT_REQ_TIMEOUT);

            timeoutBO.setTimeout(seconds);
        }

        // タイマ管理機能へ設定
        schedule(conn, new RegIntMeasTimeoutBT(), timeoutBO, new SimpleTimeSpan(0, 0, 0, seconds), false);

    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 指定された個人ユーザIDがnullの場合は機能IDを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param personalUserId 個人ユーザID
     * @return レコード更新者
     */
    public static String getRecUpdateId(String personalUserId) {

        return (personalUserId == null ? RegIntMeasReqConstants.FUNCTION_ID : personalUserId);
    }

}

/*
 * $Log: RegIntMeasReqCommonUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
