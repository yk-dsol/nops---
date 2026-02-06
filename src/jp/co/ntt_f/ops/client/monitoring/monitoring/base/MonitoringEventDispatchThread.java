package jp.co.ntt_f.ops.client.monitoring.monitoring.base;

import java.util.ArrayList;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.common.ErrorFrame;

/**
 * <p>[概 要] 監視イベントディスパッチスレッドです。</p>
 * <p>[詳 細] イベントフックにキューイングされている監視イベントをディスパッチするスレッドです。<br/>
 *            このクラスのスレッド同期として外部から使用される 2 つのスレッドと自身のスレッドの同期を考慮しています。
 * <ol type="1">
 * <li>フックの登録と削除 <code>#registerMonitoringEventHook(MonitoringEventHook)</code>
 * <code>#unregisterMonitoringEventHook(MonitoringEventHook)</code><br/>
 * このメソッドの使用は外部からの使用によるものなので同期のためのスレッドロック時間は
 * 短時間でなくてはいけません。</li>
 * <li><code>run()</code> の再開 <code>#awake()</code><br/>
 * このメソッドの使用は外部からの使用によるものなので同期のためのスレッドロック時間は
 * 短時間でなくてはいけません。</li>
 * <li>フックへの <code>MonitoringEventHook#dispatchMonitoringEvent()</code><br/>
 * このスレッドの <code>run()</code> からのみ呼び出すので同期のためのスレッドロック時間の長さは考慮しません。
 * またこのスレッドの <code>run()</code> が長時間に及んだ場合に他の画面描画、ユーザ入力、等によりスローダウンが発生する
 * 可能性を考慮し <code>Priority</code> を <code>Thread.NORM_PRIORITY</code> 以下 ( <code>4</code> ) の値に設定しています。</li>
 * </ol>
 *            このクラスはシングルトンです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/24 CWK2-0087 FC2 対応。</p>
 * <p>[履 歴] 2006/12/26 v2_2-02 変更。</p> 
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/08/24 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2006/12/26 方頴慧 v2_2-02 変更
 */
public final class MonitoringEventDispatchThread extends Thread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringEventDispatchThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static MonitoringEventDispatchThread instance = new MonitoringEventDispatchThread();

    // CWK2-0087 FC2 追加開始
    /**
     * ログ用のシステム異常の場合のメッセージIDです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";
    // CWK2-0087 FC2 追加終了

    /**
     * 登録されている監視イベントフックのリストです。
     */
    private ArrayList monitoringEventHookList = new ArrayList();

    /**
     * プライベートロックのためのオブジェクトです。
     */
    private final Object lock;

    /**
     * この Thread#run() の永久に続行する while ブロックの動作を示すフラグです。
     * true : monitoringEventHookList のすべての MonitoringEventHook#dispatchMonitoringEvent() を呼び出し
     *        waking を false に設定します。
     * false: <code>lock#wait()</code> を行います。
     */
    private boolean waking;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MonitoringEventDispatchThread() {

        super("MonitoringEventDispatchThread");
        super.setDaemon(true);
        super.setPriority(Thread.NORM_PRIORITY - 1);
        lock = new Object();
        super.start();
    }

    /**
     * <p>[概 要] 監視イベントフックを登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitoringEventHook 監視イベントフック
     */
    public void registerMonitoringEventHook(MonitoringEventHook newMonitoringEventHook) {

        synchronized (monitoringEventHookList) {
            if (!monitoringEventHookList.contains(newMonitoringEventHook)) {
                monitoringEventHookList.add(newMonitoringEventHook);
            }
        }
        // monitoringEventHookList の同期は厳密には、ずれているので再開( #awake() )を呼び出す。

        awake();

        // #run() の while ブロックで以下のようなロジックにすると
        // monitoringEventHookList の排他が長時間に及ぶためである。

        // synchronized (monitoringEventHookList) {
        //     int size = monitoringEventHookList.size();
        //     for (int i = 0; i < size; i++) {
        //         MonitoringEventHook monitoringEventHook = (MonitoringEventHook)monitoringEventHookList.get(i);
        //         try {
        //             monitoringEventHook.suspendDispatching();
        //             // ここの dispatchMonitoringEvent() が長時間に及ぶ可能性があるため
        //             monitoringEventHook.dispatchMonitoringEvent();
        //         } catch (Exception e) {
        //         } finally {
        //             try {
        //                 monitoringEventHook.resumeDispatching();
        //             } catch (SynchronizationException e) {
        //             }
        //         }
        //     }
        // }
    }

    /**
     * <p>[概 要] 監視イベントフックを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitoringEventHook 監視イベントフック
     */
    void unregisterMonitoringEventHook(
        MonitoringEventHook newMonitoringEventHook) {

        synchronized (monitoringEventHookList) {
            monitoringEventHookList.remove(newMonitoringEventHook);
        }
    }

    /**
     * <p>[概 要] <code>lock#notify()</code> を行いスレッドを再開させます。</p>
     * <p>[詳 細] スレッドが待機中の場合は再開させ、既にスレッドが生存している場合は
     * <code>waking = true;</code> となり、<code>#run()</code> の
     * <code>while</code> ブロックを再度実施します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void awake() {

        synchronized (lock) {
            waking = true;
            lock.notify();
        }
    }

    /**
     * <p>[概 要] 監視イベントを画面へディスパッチし続けます。</p>
     * <p>[詳 細] このスレッドの <code>while</code> ブロックが終了することはありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void run() {

        MonitoringEventHook[] monitoringEventHook;
        int size;
        while (true) {

            /*
             *  ① while ブロックで lock#wait() をするかしないかの判定を行う。
             * waking = true
             *                list の すべての hook へ #dispatchMonitoringEvent() を呼び出し
             *                waking を false に設定。
             * waking = false
             *                lock#wait()
             */
            synchronized (lock) {
                // lock の synchronized ブロックは短時間の必要がある。
                if (!waking) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                    }
                } else {
                    waking = false;
                }
            }

            // ②登録されているフックを取得
            synchronized (monitoringEventHookList) {
                // monitoringEventHookList の synchronized ブロックは短時間の必要がある。
                size = monitoringEventHookList.size();
                monitoringEventHook = (MonitoringEventHook[]) monitoringEventHookList
                    .toArray(new MonitoringEventHook[size]);
            }

            /*
             * 以下の処理を順に行う。
             * MonitoringEventHook#suspendDispatching();
             * MonitoringEventHook#dispatchMonitoringEvent();
             * MonitoringEventHook#resumeDispatching();
             * この処理は長時間に及ぶ場合が想定されるので lock と monitoringEventHookList
             * の同期と切り分ける必要がある。
             * なぜなら、registerMonitoringEventHook が長時間ロックすると Frame のコンストラクタがなかなか終了せず
             * EventDispachThread を長時間占有するため画面描画が待機し続けるためである。
             */
            for (int i = 0; i < size; i++) {

                try {
                    monitoringEventHook[i].suspendDispatching();
                    monitoringEventHook[i].dispatchMonitoringEvent();
                } catch (Exception e) {
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    //v2_2-02 変更開始
                    //logHelper.setExecutorName(monitoringEventHook[i]
                    //        .getOwnerFrame().getTitle());
                    //logHelper.setUserId((ClientCommonInfo.getInstance())
                    //       .getUserId());
                    // CWK2-0087 FC2 修正行
                    //logHelper.setMessageId("CZ00102");
                    //logHelper.setMessageId(SYSTEM_ERROR_LOG);
                    //logHelper.setException(e);
                    //logHelper.writeLog();

                    // ダイアログ表示
                    ErrorFrame.showFrame(monitoringEventHook[i].getOwnerFrame()
                            .getTitle(), "CZ00102");
                    if (monitoringEventHook[i].getOwnerFrame() != null) {
                        logHelper.setExecutorName(monitoringEventHook[i]
                                .getOwnerFrame().getTitle());
                        logHelper.setUserId((ClientCommonInfo.getInstance())
                                .getUserId());
                        // CWK2-0087 FC2 修正行
                        //logHelper.setMessageId("CZ00102");
                        logHelper.setMessageId(SYSTEM_ERROR_LOG);
                        logHelper.setException(e);
                        logHelper.writeLog();

                        // ダイアログ表示
                        ErrorFrame.showFrame(monitoringEventHook[i]
                                .getOwnerFrame().getTitle(), "CZ00102");
                    } else {
                        logHelper.setExecutorName(monitoringEventHook[i]
                                .getOwnerDialog().getTitle());
                        logHelper.setUserId((ClientCommonInfo.getInstance())
                                .getUserId());
                        // CWK2-0087 FC2 修正行
                        //logHelper.setMessageId("CZ00102");
                        logHelper.setMessageId(SYSTEM_ERROR_LOG);
                        logHelper.setException(e);
                        logHelper.writeLog();

                        // ダイアログ表示
                        ErrorFrame.showFrame(monitoringEventHook[i]
                                .getOwnerDialog().getTitle(), "CZ00102");

                    }
                    //v2_2-02 変更終了
                } finally {
                    try {
                        monitoringEventHook[i].resumeDispatching();
                    } catch (SynchronizationException e) {
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] このクラスの唯一のインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MonitoringEventDispatchThread インスタンス
     */
    public static MonitoringEventDispatchThread getInstance() {

        return instance;
    }

}

/*
 * $Log: MonitoringEventDispatchThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */