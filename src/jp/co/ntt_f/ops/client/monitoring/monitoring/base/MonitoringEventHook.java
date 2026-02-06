package jp.co.ntt_f.ops.client.monitoring.monitoring.base;

import java.util.ArrayList;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.common.ErrorFrame;

/**
 * <p>[概 要] 監視業務で発生したイベントをフックするためのクラスです。</p>
 * <p>[詳 細] 監視イベントのディスパッチを中断することができるのは必ず1スレッドのみの
 *            イベントディスパッチスレッドではないスレッドです。
 *            複数のスレッドが監視イベントのディスパッチの中断を行った場合は
 *            監視スレッドの中断を獲得したスレッドがスレッドの再開を行うまで待機し続けます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/2/17 CWK2-0089 SI3 対応。
 *            2006/08/24 CWK2-0087 FC2 対応。</p>
 * <p>[履 歴] 2006/12/20 v2_2-02 変更。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/2/17 梶村 健太 CWK2-0089 SI3 対応
 * @author 2006/08/24 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2006/12/19 方 頴慧 v2_2-02 変更
 * @see IMonitoringEventListener
 */
public final class MonitoringEventHook implements IMonitoringEventListener,
    IFilterParentFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringEventHook.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * Queue の収容量です。
     */
    private static final int DEFAULT_CAPACITY = 1000;

    // CWK2-0087 FC2 追加開始
    /**
     * ログ用のシステム異常の場合のメッセージIDです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";
    // CWK2-0087 FC2 追加終了

    /**
     * 監視イベントをキューイングするための Queue です。
     */
    private ArrayList eventQueue;

    /**
     * プライベートロックのためのオブジェクトです。
     */
    private final Object lock;

    /**
     * イベント通知停止状態フラグです。
     * true: 停止中 false:通知中
     */
    private boolean suspended;

    /**
     * イベント通知停止状態を獲得しているスレッドです。
     * 排他検証のための変数です。
     */
    private Thread lockOwner;

    /**
     * このフックの所有者となる画面です。
     */
    private final AbstractAsyncFrame ownerFrame;
    //v2_2-02 追加開始
    /**
     * このフックの所有者となる画面です。
     */
    private final AbstractAsyncDialog ownerDialog;
    //v2_2-02 追加終了   

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOwnerFrame このフックの所有者となる画面
     * @throws NullPointerException newOwnerFrame が null の場合
     */
    MonitoringEventHook(AbstractAsyncFrame newOwnerFrame) {
        if (newOwnerFrame == null) {
            throw new NullPointerException();
        }
        //v2_2-02 追加開始        
        ownerDialog = null;
        //v2_2-02 追加終了        
        ownerFrame = newOwnerFrame;
        eventQueue = new ArrayList(DEFAULT_CAPACITY);
        suspended = false;
        lock = new Object();
        MonitoringEventDispatchThread.getInstance().registerMonitoringEventHook(this);
    }
    //v2_2-02 追加開始
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOwnerDialog このフックの所有者となる画面
     * @throws NullPointerException newOwnerDialog が null の場合
     */
    MonitoringEventHook(AbstractAsyncDialog newOwnerDialog) {
        if (newOwnerDialog == null) {
            throw new NullPointerException();
        }       
        ownerDialog = newOwnerDialog;
        ownerFrame = null;
        eventQueue = new ArrayList(DEFAULT_CAPACITY);
        suspended = false;
        lock = new Object();
        MonitoringEventDispatchThread.getInstance().registerMonitoringEventHook(this);
    }

    //v2_2-02 追加終了    

    /**
     * <p>[概 要] 監視イベントのディスパッチを中断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws SynchronizationException 同期を取るためにスレッドが待機状態になり interrupt がよびだされた場合、または同期の獲得に失敗した場合
     */
    public void suspendDispatching() throws SynchronizationException {

        boolean isEventDispatchThread = SwingUtilities.isEventDispatchThread();
        if (isEventDispatchThread) {
            // イベントディスパッチスレッドが進行し既に他のスレッドが排他を獲得している場合に
            // デッドロックが発生する可能性があるのでこの場合は処理を行えない
            throw new SynchronizationException(
                "event dispatch thread can not wait to locking.");
        }
        synchronized (lock) {
            if (lockOwner == Thread.currentThread()) {
                throw new SynchronizationException("is locking already.");
            }

            // CWK2-0089 SI3 修正開始
            //while (suspended) {
            //
            //    try {
            //        lock.wait();
            //    } catch (InterruptedException e) {
            //        throw new SynchronizationException("", e);
            //    }
            //}
            try {
                while (suspended) {
                    lock.wait();
                }
            } catch (InterruptedException e) {
                throw new SynchronizationException("", e);
            }
            // CWK2-0089 SI3 修正終了

            suspended = true;
            lockOwner = Thread.currentThread();
        }
    }

    /**
     * <p>[概 要] 監視イベントのディスパッチを再開します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws SynchronizationException 同期の開放に失敗した場合
     */
    public void resumeDispatching() throws SynchronizationException {

        if (lockOwner != Thread.currentThread()) {
            throw new SynchronizationException("is not locking.");
        }
        synchronized (lock) {
            suspended = false;
            lockOwner = null;
            lock.notifyAll();
        }
    }

    /**
     * <p>[概 要] 発生した監視イベントの通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 監視イベント
     */
    public void monitoringEventDispatched(MonitoringEvent event) {

        if (event == null) {
            return;
        }
        synchronized (lock) {
            eventQueue.add(event);
        }
        MonitoringEventDispatchThread.getInstance().awake();
    }

    /**
     * <p>[概 要] 監視イベントをディスパッチします。</p>
     * <p>[詳 細] このメソッドは <code>MonitoringEventDispatchThread</code> からのみ実施することができます。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws SynchronizationException このメソッドを呼び出したスレッドが MonitoringEventDispatchThread 以外の場合
     */
    void dispatchMonitoringEvent() throws SynchronizationException {
    

        if (!(Thread.currentThread() instanceof MonitoringEventDispatchThread)) {
            throw new SynchronizationException("current thread is not MonitoringEventDispatchThread.");
        }

        ArrayList flushEventQueue = null;
        int size;
        synchronized (lock) {
            size = eventQueue.size();
            if (0 < size) {
                flushEventQueue = eventQueue;
                eventQueue = new ArrayList(DEFAULT_CAPACITY);
            } else {
                return;
            }
        }
        try {
            //v2_2-02 変更開始
            //ownerFrame
            //.monitoringEventDispatched((MonitoringEvent[]) flushEventQueue
            //.toArray(new MonitoringEvent[size]));
            if (ownerFrame != null) {
	            ownerFrame
	                .monitoringEventDispatched((MonitoringEvent[]) flushEventQueue
	                    .toArray(new MonitoringEvent[size]));
            } else {
                ownerDialog
	            .monitoringEventDispatched((MonitoringEvent[]) flushEventQueue
                .toArray(new MonitoringEvent[size]));
            }
           
           
            //v2_2-02 変更終了            
        } catch (Exception e) {
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            //v2_2-02 変更開始          
            //logHelper.setExecutorName(ownerFrame.getTitle());
            //logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
            // CWK2-0087 FC2 修正行
            //logHelper.setMessageId("CZ00102");
            //logHelper.setMessageId(SYSTEM_ERROR_LOG);
            //logHelper.setException(e);
            //logHelper.writeLog();
            // ダイアログ表示
            //ErrorFrame.showFrame(ownerFrame.getTitle(), "CZ00102");
            if (ownerFrame != null) {
                logHelper.setExecutorName(ownerFrame.getTitle());
                logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
                logHelper.setMessageId(SYSTEM_ERROR_LOG);
                logHelper.setException(e);
                logHelper.writeLog();
                // ダイアログ表示
                ErrorFrame.showFrame(ownerFrame.getTitle(), "CZ00102");
            } else {
                logHelper.setExecutorName(ownerDialog.getTitle());
                logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
                logHelper.setMessageId(SYSTEM_ERROR_LOG);
                logHelper.setException(e);
                logHelper.writeLog();
                // ダイアログ表示
                ErrorFrame.showFrame(ownerDialog.getTitle(), "CZ00102");
             }
            //v2_2-02 変更終了 
                       
        }
    }

    /**
     * <p>[概 要] フィルタボタンを活性化または非活性化にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void doEnabledFilterButton() {

        // この通知は画面のテーブルへアクセスしないのでキューイングする必要が無いと思います
        // どれか１つの画面でもテーブルへアクセスする可能性がある場合はキューイングする必要があります
        if (ownerFrame instanceof IFilterParentFrame) {
            ((IFilterParentFrame) ownerFrame).doEnabledFilterButton();
        }
    }

    /**
     * <p>[概 要] 監視イベントディスパッチスレッドからこの監視イベントフックを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    final void dispose() {

        MonitoringEventDispatchThread.getInstance().unregisterMonitoringEventHook(this);
    }

    /**
     * <p>[概 要] 所有画面を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 所有画面
     */
    AbstractAsyncFrame getOwnerFrame() {
        	
        return ownerFrame;
    }
    //v2_2-02 追加開始    
    /**
     * <p>[概 要] 所有画面を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 所有画面
     */
    AbstractAsyncDialog getOwnerDialog() {
        	
        return ownerDialog;
    }
    //v2_2-02 追加終了
}

/*
 * $Log: MonitoringEventHook.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */