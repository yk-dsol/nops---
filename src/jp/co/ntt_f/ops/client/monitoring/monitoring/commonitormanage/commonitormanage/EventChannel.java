package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.ArrayList;
import java.util.List;


/**
 * <p>[概 要] 画面通知するイベント処理オブジェクトとワーカースレッドの中継を行います。</p>
 * <p>[詳 細] ワーカースレッドは1つとしておく必要があります。
 *            画面側の排他制御、処理はイベントを通知するスレッドが1つと言う前提で処理されており
 *            通知した1つのスレッドが、そのまま画面側の処理を行う実装になっている為です。
 *            通知するスレッドを複数にする場合は、画面側の排他制御、処理の仕方を変更する必要があります。</p>
 * <p>[備 考] Worker Threadパターンのチャネル役です。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public class EventChannel {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventChannel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * イベントキューの最大許容量です。
     */
    private static final int MAX_CAPACITY = 1500;

    /**
     * イベントキューです。
     */
    private final List eventQueue = new ArrayList(MAX_CAPACITY);

    /**
     * ワーカースレッドです。
     */
    private final MonitorInfoManageWorker worker;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EventChannel() {
        worker = new MonitorInfoManageWorker(this);
        worker.setDaemon(true);
        worker.start();
    }

    /**
     * <p>[概 要] 実行させる処理を格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param task 実行させる処理オブジェクト
     */
    synchronized void putTask(IEventTask task) {
        eventQueue.add(task);
        notifyAll();
    }

    /**
     * <p>[概 要] 実行する処理を取り出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行する処理オブジェクト
     * @throws InterruptedException スレッドが割り込まれた場合
     */
    synchronized IEventTask takeTask() throws InterruptedException {
        while (eventQueue.isEmpty()) {
            wait();
        }
        IEventTask event = (IEventTask) eventQueue.get(0);
        eventQueue.remove(0);
        return event;
    }
}

/*
 * $Log: EventChannel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */