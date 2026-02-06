package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AlarmConfirmedEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報確認イベントを非同期で通知する為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/20 CWK2-0021 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/03/20 原口 雅則 CWK2-0021 SP バグ修正
 */
//CWK2-0021 SP 修正行
//public final class AlarmConfirmNoticeEventThread extends Thread {
public final class AlarmConfirmNoticeEventThread implements Runnable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmConfirmNoticeEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(AlarmConfirmNoticeEventThread.class);

    /**
     * 親スレッドです。
     */
    private final Thread parentThread;

    /**
     * 警報確認要求電文です。
     */
    private final ConfirmAlarmBO requestMessage;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newThread 親スレッド
     * @param newRequestMessage 警報確認要求電文
     */
    public AlarmConfirmNoticeEventThread(Thread newThread, ConfirmAlarmBO newRequestMessage) {
        this.parentThread = newThread;
        this.requestMessage = newRequestMessage;
    }

    /**
     * <p>[概 要] スレッド処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void run() {

        if (MHH.isDebug()) {
            MHH.debug("AlarmConfirmNoticeEventThread::action start");
        }

        try {
            // 親スレッドの終了まで待つ
            parentThread.join();
        } catch (InterruptedException e) {
            // 特に何もしない
        }

        // イベントパラメータ生成処理
        AlarmConfirmedEventParameters params = new AlarmConfirmedEventParameters();
        // ビルID設定
        params.setBillId(requestMessage.getBuildID());
        // イベントオブジェクト構築
        MonitoringEvent event = new MonitoringEvent(
                this, MonitoringEvent.ALARM_CONFIRMED, params);
        // 警報確認イベント通知
        MonitoringScreenManager.getInstance().fireBillAlarmEvent(event);

        if (MHH.isDebug()) {
            MHH.debug("AlarmConfirmNoticeEventThread::action end");
        }
    }
}

/*
 * $Log: AlarmConfirmNoticeEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
