package jp.co.ntt_f.ops.client.monitoring.monitoring.base.control;

import java.lang.reflect.InvocationTargetException;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractMonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.SynchronizationException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント処理を非同期で行う為のスレッドの骨格実装です。</p>
 * <p>[詳 細] このスレッドの run() メソッドより以下の順にメソッドが実行されます。
 * <pre>
 * initialize();
 * preAction();
 * action();
 * preTerminate();
 * terminate();
 * </pre>
 * また、コンストラクタのパラメータ suspendEventDispatch が true の場合は非同期処理画面へ監視イベントの通知を中断し
 * 処理を行います。
 * <pre>
 * // 監視イベントの通知を行える状態。
 * initialize();
 * // 監視イベントの通知を中断している状態。
 * preAction();
 * // 監視イベントの通知を中断している状態。
 * action();
 * // 監視イベントの通知を中断している状態。
 * preTerminate();
 * // 監視イベントの通知を行える状態。
 * terminate();
 * </pre>
 * コンストラクタのパラメータ suspendEventDispatch が false の場合は非同期処理画面へ監視イベントの通知を
 * 行える状態で処理を行います。
 * <pre>
 * // 監視イベントの通知を行える状態。
 * initialize();
 * // 監視イベントの通知を行える状態。
 * preAction();
 * // 監視イベントの通知を行える状態。
 * action();
 * // 監視イベントの通知を行える状態。
 * preTerminate();
 * // 監視イベントの通知を行える状態。
 * terminate();
 * </pre>
 * 非同期処理画面へ監視イベントの実施によるデータの破損を防ぐ必要の有る場合は必ず suspendEventDispatch を
 * true でこのインスタンスの生成を行ってください。
 * 通信処理で応答、要求でスレッドが待機し非同期処理画面のインスタンスへスレッドがアクセスしない場合のように
 * 同期を取る必要がない場合に限り suspendEventDispatch を true このインスタンスの生成を行う必要があります。
 * </p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/12 CWK2-0076SP 対応。
 *            2006/05/01 CWK2-0027FC,CWK2-0039FC 対応
 *            2006/05/11 CWK2-0255SI4 対応。
 *            2006/08/24 CWK2-0087FC2 対応。</p>
 * <p>[履 歴] 2006/12/20 v2_2-02 変更。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/04/12 西村 正英 CWK2-0076SP 対応
 * @author 2006/05/01 西村 正英 CWK2-0027FC,CWK2-0039FC 対応
 * @author 2006/05/11 西村 正英 CWK2-0255SI4 対応
 * @author 2006/08/24 鈴木 加奈 CWK2-0087FC2 メッセージ変更
 * @author 2006/12/19 方頴慧 v2_2-02 変更
 */
public abstract class AbstractMonitoringEventThread extends Thread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMonitoringEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(AbstractMonitoringEventThread.class);

    // CWK2-0087 FC2 追加開始
    /**
     * ログ用のシステム異常の場合のメッセージIDです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";
    // CWK2-0087 FC2 追加終了

    /**
     * スレッド同期を獲得するための非同期処理画面です。
     */
    protected final AbstractAsyncFrame parentFrame;
    //v2_2-02 追加開始
    /**
     * スレッド同期を獲得するための非同期処理画面です。
     */
    protected final AbstractAsyncDialog parentDialog;
    //v2_2-02 追加終了

    /**
     * ダイアログです。
     */
    // CWK2-0027FC,CWK2-0039FC 修正開始
//    private AbstractMonitoringDialog runningDialog;
    protected AbstractMonitoringDialog runningDialog;
    // CWK2-0027FC,CWK2-0039FC 修正終了

    /**
     * AbstractMonitoringEventThread#start() が呼び出されたかどうかのフラグです。
     */
    private boolean started = false;

    /**
     * 監視イベント通知の中断フラグです。
     * true の場合は非同期処理画面へ監視イベントの通知を中断し
     * 処理を行います。
     * false の場合は非同期処理画面へ監視イベントの通知を
     * 行える状態で処理を行います。
     */
    private final boolean suspendEventDispatch;

    // CWK2-0076SP 追加開始
    /**
     * スレッド処理を実行するかどうかのフラグです。
     */
    private boolean isRunnable = true;
    // CWK2-0076SP 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 非同期処理画面へ監視イベントの実施によるデータの破損を防ぐ必要の有る場合は必ず suspendEvent を
     *            true でこのインスタンスの生成を行ってください。
     *            通信処理で応答、要求でスレッドが待機し非同期処理画面のインスタンスへスレッドがアクセスしない場合のように
     *            同期を取る必要がない場合に限り suspendEvent を true このインスタンスの生成を行う必要があります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param newSuspendEventDispatch イベントの通知を中断し処理を行うかどうかのフラグ
     */
    protected AbstractMonitoringEventThread(AbstractAsyncFrame parentFrame,
        boolean newSuspendEventDispatch) {

        if (parentFrame == null) {
            throw new NullPointerException("parentFrame is null.");
        }
        //v2_2-02 追加開始
        parentDialog = null;
        //v2_2-02 追加終了
        super.setPriority(4);
        this.parentFrame = parentFrame;
        this.suspendEventDispatch = newSuspendEventDispatch;
    }
    //v2_2-02 追加開始    
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 非同期処理画面へ監視イベントの実施によるデータの破損を防ぐ必要の有る場合は必ず suspendEvent を
     *            true でこのインスタンスの生成を行ってください。
     *            通信処理で応答、要求でスレッドが待機し非同期処理画面のインスタンスへスレッドがアクセスしない場合のように
     *            同期を取る必要がない場合に限り suspendEvent を true このインスタンスの生成を行う必要があります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentDialog 親ダイアログ
     * @param newSuspendEventDispatch イベントの通知を中断し処理を行うかどうかのフラグ
     */
    protected AbstractMonitoringEventThread(AbstractAsyncDialog parentDialog,
        boolean newSuspendEventDispatch) {

        if (parentDialog == null) {
            throw new NullPointerException("parentDialog is null.");
        }
        parentFrame = null;
        super.setPriority(4);
        this.parentDialog = parentDialog;
        this.suspendEventDispatch = newSuspendEventDispatch;
    }
    //v2_2-02 追加終了    
    /**
     * <p>[概 要] イベントを実行します。</p>
     * <p>[詳 細]
     * suspendEventDispatch が true の場合は非同期処理画面へ監視イベントの通知を中断し
     * 処理を行います。
     * <pre>
     * // 監視イベントの通知を行える状態。
     * initialize();
     * // 監視イベントの通知を中断している状態。
     * preAction();
     * // 監視イベントの通知を中断している状態。
     * action();
     * // 監視イベントの通知を中断している状態。
     * preTerminate();
     * // 監視イベントの通知を行える状態。
     * terminate();
     * </pre>
     * suspendEventDispatch が false の場合は非同期処理画面へ監視イベントの通知を
     * 行える状態で処理を行います。
     * <pre>
     * // 監視イベントの通知を行える状態。
     * initialize();
     * // 監視イベントの通知を行える状態。
     * preAction();
     * // 監視イベントの通知を行える状態。
     * action();
     * // 監視イベントの通知を行える状態。
     * preTerminate();
     * // 監視イベントの通知を行える状態。
     * terminate();
     * </pre></p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void run() {

        // CWK2-0076SP 追加開始
        if (!isRunnable) {
            return;
        }
        // CWK2-0076SP 追加終了

        try {
            try {
                initialize();
                try {
                    if (suspendEventDispatch) {
                        //v2_2-02 変更開始                       
                        //parentFrame.getMonitoringEventHook()
                        // .suspendDispatching();
                        
                        if (parentFrame != null) {
                            parentFrame.getMonitoringEventHook()
                            .suspendDispatching();
                            } else {
                                parentDialog.getMonitoringEventHook()
                                .suspendDispatching();
                                }
                        //v2_2-02 変更終了                        
                        
                    }
                    preAction();
                    action();
                    preTerminate();
                } finally {
                    if (suspendEventDispatch) {
                        try {
                            //v2_2-02 変更開始                            
							//parentFrame.getMonitoringEventHook()
							//.resumeDispatching();
                            if (parentFrame != null) {
                                parentFrame.getMonitoringEventHook()
                                .resumeDispatching();
                                } else {
                                 parentDialog.getMonitoringEventHook()
                                 .resumeDispatching();
                                 }
                            //v2_2-02 変更終了                            
                            
                        } catch (SynchronizationException e1) {
                        }
                    }
                    terminate();
                }
            } catch (Exception e) {
                handleException(e);
            }
        } finally {
            fin();
        }
    }

    /**
     * <p>[概 要] run() メソッドから最初に呼び出されます。preAction() の前の処理です。</p>
     * <p>[詳 細] createRunningDialog() で作成したダイアログを runningDialog へ設定し
     *            そのダイアログが null でない場合はそのダイアログを表示します。</p>
     * <p>[備 考] このメソッドでは suspendEventDispatch が true の場合は
     *            非同期処理画面へ監視イベントの通知を中断していません。</p>
     */
    protected void initialize() {

        runningDialog = createRunningDialog();
        if (runningDialog != null) {
            try {

                SwingUtilities.invokeAndWait(new Runnable() {

                    public void run() {

                        runningDialog.showDialog();
                       
                    }
                });
            } catch (InterruptedException e) {
            } catch (InvocationTargetException e) {
            }
        }
         
    }

    /**
     * <p>[概 要] initialize() の後の action() 前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドでは suspendEventDispatch が true の場合は
     *            非同期処理画面へ監視イベントの通知を中断しています。</p>
     */
    protected void preAction() {
    }

    /**
     * <p>[概 要] イベント処理を行います。
     *            preAction() の後の preTerminate() 前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドでは suspendEventDispatch が true の場合は
     *            非同期処理画面へ監視イベントの通知を中断しています。</p>
     */
    protected abstract void action();

    /**
     * <p>[概 要] action() の後の terminate() 前の処理です。</p>
     * <p>[詳 細] runningDialog が null で無い場合は runningDialog のダイアログを破棄します。</p>
     * <p>[備 考] このメソッドでは suspendEventDispatch が true の場合は
     *            非同期処理画面へ監視イベントの通知を中断しています。</p>
     */
    protected void preTerminate() {

        if (runningDialog != null) {
            try {
                SwingUtilities.invokeAndWait(new Runnable() {

                    public void run() {

                        runningDialog.closeDialog();
                        runningDialog = null;
                      
                    }
                });
            } catch (InterruptedException e) {
            } catch (InvocationTargetException e) {
            }
        }
    }

    /**
     * <p>[概 要] preTerminate() の後の処理です。run() メソッドから最後に呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドでは suspendEventDispatch が true の場合は
     *            非同期処理画面へ監視イベントの通知を中断していません。</p>
     */
    protected void terminate() {
    }

    /**
     * <p>[概 要] 処理中ダイアログの親フレームを返します。</p>
     * <p>[詳 細] 必要な場合のみ使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理中ダイアログの親フレーム
     */
    protected AbstractAsyncFrame getParentFrame() {

        return parentFrame;
    }
    //v2_2-02 追加開始
    /**
     * <p>[概 要] 処理中ダイアログの親フレームを返します。</p>
     * <p>[詳 細] 必要な場合のみ使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理中ダイアログの親フレーム
     */
    protected AbstractAsyncDialog getParentDialog() {

        return parentDialog;
    }
    //v2_2-02 追加終了   

    /**
     * <p>[概 要] initialize(), preAction(), action(), preTerminate(), terminate() の
     *            各メソッドの実行により throw された例外が通知されます。</p>
     * <p>[詳 細] 特殊な場合を除き、通常この処理に入る処理はシステム異常のダイアログを
     *            表示します。
     *            実装する処理で想定される RuntimeException が発生しその処理後の
     *            処理が必要な場合にのみメソッドをオーバーライドし、
     *            処理を変更する必要があります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e throw された例外
     */
    protected void handleException(Exception e) {

        if (runningDialog != null) {
            try {
                SwingUtilities.invokeAndWait(new Runnable() {

                    public void run() {

                        runningDialog.closeDialog();
                        runningDialog = null;
                       
                    }
                });
            } catch (InterruptedException e1) {
            } catch (InvocationTargetException e1) {
            }
        }

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        //v2_2-02 変更開始        
        //logHelper.setExecutorName(parentFrame.getTitle());
        if(parentFrame != null){
            logHelper.setExecutorName(parentFrame.getTitle());
        }else{
            logHelper.setExecutorName(parentDialog.getTitle());
        }
        //v2_2-02 変更終了
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        // CWK2-0087 FC2 修正行
        //logHelper.setMessageId("CZ00102");
        logHelper.setMessageId(SYSTEM_ERROR_LOG);
        logHelper.setException(e);
        logHelper.writeLog();

        final AbstractMonitoringDialog errorDialog = createErrorDialog();
        if (errorDialog != null) {
            try {
                SwingUtilities.invokeAndWait(new Runnable() {

                    public void run() {

                        errorDialog.showDialog();
                        
                    }
                });
            } catch (InterruptedException e1) {
            } catch (InvocationTargetException e1) {
            }
        }
      
    }

    /**
     * <p>[概 要] handleException(Exception) メソッドへ Exception が通知された場合に
     *            表示するダイアログを作成しそのダイアログを返します。</p>
     * <p>[詳 細] ダイアログを変更、または表示させる必要の無い場合は
     *            このメソッドをオーバーライドし処理を変更する必要があります。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ダイアログ または null
     */
    protected AbstractMonitoringDialog createErrorDialog() {
        //v2_2-02 変更開始
        
        //return MonitoringDialog.createDialog(parentFrame, parentFrame
        //.getTitle(), (String) null, DialogConstants.BUTTON_KIND_OK,
        //DialogConstants.MESSAGE_KIND_ERROR, "CZ00102");
        
        if(parentFrame != null){
            return MonitoringDialog.createDialog(parentFrame, parentFrame
                    .getTitle(), (String) null, DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, "CZ00102");            
        }else{
            return MonitoringDialog.createDialog(parentDialog, parentDialog
                    .getTitle(), (String) null, DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, "CZ00102");
        }
              
        //v2_2-02 変更終了        
        
    }

    /**
     * <p>[概 要] run() メソッドが実行され initialize() ～ preTerminate() の間に
     *            表示するダイアログを作成しそのダイアログを返します。</p>
     * <p>[詳 細] ダイアログを変更、または表示させる必要の無い場合はメソッドを
     *            このオーバーライドし処理を変更する必要があります。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ダイアログ または null
     */
    protected AbstractMonitoringDialog createRunningDialog() {
        
        //v2_2-02 変更開始
        
        //return MonitoringDialog.createDialog(parentFrame, parentFrame
        //.getTitle(), null, DialogConstants.BUTTON_KIND_NOTHING,
        //DialogConstants.MESSAGE_KIND_PROCESS, "CZ00107");]
        
        if (parentFrame != null) {
            
            return MonitoringDialog.createDialog(parentFrame, parentFrame
                    .getTitle(), null, DialogConstants.BUTTON_KIND_NOTHING,
                    DialogConstants.MESSAGE_KIND_PROCESS, "CZ00107");
        } else {
            return MonitoringDialog.createDialog(parentDialog, parentDialog
                    .getTitle(), null, DialogConstants.BUTTON_KIND_NOTHING,
                    DialogConstants.MESSAGE_KIND_PROCESS, "CZ00107");
        }

        
        //v2_2-02 変更終了        
    }

    /**
     * <p>[概 要] このスレッドの実行を開始します。</p>
     * <p>[詳 細] 非同期処理画面の AbstractEventThread#start() が実行可能かどうか判定し
     *            実行可能であければ Thread#start() を行います。
     *            実行可能で無ければ Thread#start() を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void start() {

        // CWK2-0076SP 修正開始
//        // 親フレームを判定
//        if (parentFrame == null || parentFrame.isRunnable()) {
//            started = true;
//            super.start();
//        } else {
//
//            // デバック出力の場合
//            if (MHH.isDebug()) {
//
//                MHH.debug("AbstractMonitoringEventThread が既に開始されています。");
//            }
//        }
        // 親フレームを判定
        //if (parentFrame == null || parentFrame.isRunnable()) {

        //started = true;
        //} else {

        // デバック出力の場合
        //if (MHH.isDebug()) {

        // MHH.debug("AbstractMonitoringEventThread が既に開始されています。");
        // }
        //isRunnable = false;
        //}
        //v2_2-02 変更開始
        //親フレームを判定
        if (parentFrame != null) {
            
            if (parentFrame.isRunnable()) {
                
                started = true;
            } else {
                //デバック出力の場合
                if (MHH.isDebug()) {

                    MHH.debug("AbstractMonitoringEventThread が既に開始されています。");
                }
                isRunnable = false;
            }
        //親ダイアログを判定
        } else if (parentDialog != null) {
            
            if (parentDialog.isRunnable()) {
                
                started = true;
                
            } else {
                
                //デバック出力の場合
                if (MHH.isDebug()) {

                    MHH.debug("AbstractMonitoringEventThread が既に開始されています。");
                }
                isRunnable = false;
            }
            
        } else {
            
            started = true;
        }
        //v2_2-02 変更終了                 
        super.start();
        // CWK2-0076SP 修正終了
    }

    /**
     * <p>[概 要] run() メソッドの最終処理を行います。</p>
     * <p>[詳 細] 親フレームが存在する場合はの AbstractFrame#endRun() を行います。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private final void fin() {

        // 親フレームを判定
        if (parentFrame != null && started) {
            parentFrame.endRun();
            // CWK2-0255SI4 追加開始
            parentFrame.repaint();
            // CWK2-0255SI4 追加終了
        }
        
        //v2_2-02 追加開始
        // 親ダイアログを判定
        if (parentDialog != null && started) {
            parentDialog.endRun();    
            parentDialog.repaint();      
        }
        //v2_2-02 追加終了       
    }
}

/*
 * $Log: AbstractMonitoringEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */