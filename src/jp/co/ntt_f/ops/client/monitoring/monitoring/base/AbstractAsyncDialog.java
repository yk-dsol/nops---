package jp.co.ntt_f.ops.client.monitoring.monitoring.base;

import java.lang.reflect.Field;
import java.util.LinkedList;
import java.util.List;

import javax.swing.ActionMap;
import javax.swing.MenuSelectionManager;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.event.ChangeListener;
import javax.swing.event.EventListenerList;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.AbstractDialog;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視業務で使用する非同期処理のある画面の骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/26 v2_2-02 新規。</p>
 * <p>[履 歴] 2011/02/21 CW42-1273 PT 対応。</p>
 * <p>Copyright(c) 2006,2011 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/18 方 頴慧　初版
 * @author 2011/02/21 宋 正訓 CW42-1273 PT 対応
 */
public abstract class AbstractAsyncDialog extends AbstractDialog implements
    IMonitoringEventListener, IMonitoringDialogAnswerListener {


    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractAsyncDialog.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    //CW42-1273PT 追加開始
    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(AbstractAsyncDialog.class);
    //CW42-1273PT 追加終了

    /**
     * ダイアログのリストです。
     */
    private final List dialogs;

    /**
     * 監視イベントフックです。
     */
    private final MonitoringEventHook monitoringEventHook;

    /**
     * 機能 ID です。
     */
    private String functionId = null;
    /**
     * イベントスレッドを管理するためのプライベートロックです。
     */
    private final Object eventThreadLock = new Object();

    /**
     * イベントスレッドを実行している数です。
     */
    private int runningCount = 0;

    //CW42-1273PT 追加開始
    /**
     * dispose時に監視イベントフック削除有無フラグです。デフォルトは削除(true)です。
     */
    private boolean unregisterMonitoringEventHookFlg = true;

    /**
     * <p>[概 要] 監視イベントフック削除有無フラグを設定します。</p>
     * <p>[詳 細] true：削除する。(デフォルト)、false：削除しない</p>
     * <p>[備 考] 特にありません。</p>
     * @param unregMonitoringEventHookFlg 監視イベントフック削除有無
     */
    protected void setUnregisterMonitoringEventHookFlg(
            boolean unregMonitoringEventHookFlg) {
        this.unregisterMonitoringEventHookFlg = unregMonitoringEventHookFlg;
    }
    //CW42-1273PT 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません</p>
     * 
     */
    protected AbstractAsyncDialog() {

        super();
        monitoringEventHook = new MonitoringEventHook(this);
        dialogs = new LinkedList();
             
    }

    /**
     * <p>[概 要] 監視イベントフックを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視イベントフック
     */
    public final MonitoringEventHook getMonitoringEventHook() {

        return monitoringEventHook;
    }

    /**
     * <p>[概 要] 発生した監視イベント配列の通知を受けます。</p>
     * <p>[詳 細] 監視イベント配列で null または length = 0 を通知することはありません。
     *            必ず 0 < length となります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 監視イベント
     */
    protected void monitoringEventDispatched(MonitoringEvent[] event) {

        int length = event.length;
        for (int i = 0; i < length; i++) {
            this.monitoringEventDispatched(event[i]);
        }
    }

    /**
     * <p>[概 要] この画面に表示するダイアログを登録し
     *            この画面へ #setEnabled(false) を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dialog この画面に表示されていたダイアログ
     */
    void addDialog(AbstractMonitoringDialog dialog) {

        synchronized (dialogs) {
            if (!dialogs.contains(dialog)) {
                dialogs.add(dialog);
                if (super.isEnabled() && 0 < dialogs.size()) {
                    super.setEnabled(false);
                }
            }
        }
    }

    /**
     * <p>[概 要] この画面に登録されていたダイアログを削除しダイアログ登録数が 0 の場合は
     *            この画面へ #setEnabled(true) を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dialog この画面に表示されていたダイアログ
     */
    void removeDialog(AbstractMonitoringDialog dialog) {

        synchronized (dialogs) {
            dialogs.remove(dialog);
            if (!super.isEnabled() && 0 == dialogs.size()) {
                super.setEnabled(true);
            }
        }
    }

    /**
     * <p>[概 要] 機能 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionId 機能 ID
     */
    public void setFunctionId(String newFunctionId) {

        functionId = newFunctionId;
    }
    
    /**
     * <p>[概 要] 機能 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能 ID
     */
    public String getFunctionId() {

        return functionId;
    }

    /**
     * <p>[概 要] 画面を破棄します。</p>
     * <p>[詳 細] Alt キー押下時またはポップアップメニュー表示時に発生するメモリリークの改善対応を行い、
     *            最後に画面を破棄します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0006SP 対応により追加。</p>
     */
    public void dispose() {

        // Alt キー押下時に発生するメモリリークの改善対応
        setReflectedFieldToNull("com.sun.java.swing.plaf.windows.WindowsRootPaneUI$AltProcessor", "root");
        setReflectedFieldToNull("com.sun.java.swing.plaf.windows.WindowsRootPaneUI$AltProcessor", "winAncestor");

        // ポップアップメニュー表示時に発生するメモリリークの改善対応
        MenuSelectionManager defaultManager = MenuSelectionManager.defaultManager();
        Object listenerList = getReflectedField("javax.swing.MenuSelectionManager", "listenerList", defaultManager);
        if (null != listenerList) {

            EventListenerList eventListenerList = (EventListenerList) listenerList;
            Object[] listeners = eventListenerList.getListenerList();

            Class menuKeyboardHelper = null;
            try {

                menuKeyboardHelper = Class.forName("javax.swing.plaf.basic.BasicPopupMenuUI$MenuKeyboardHelper");
            } catch (Exception e) {

                // 対応する必要はありません
            }

            for (int i = listeners.length - 1; i >= 0; i -= 2) {

                if (menuKeyboardHelper.isInstance(listeners[i])) {

                    defaultManager.removeChangeListener((ChangeListener) listeners[i]);
                }
            }
        }

        ActionMap actionMap = (ActionMap) UIManager.getLookAndFeelDefaults().get("PopupMenu.actionMap");
        while (actionMap != null) {

            Object[] keys = {"press", "release"};
            boolean anyFound = false;
            for (int i = 0; i < keys.length; i++) {

                Object key = keys[i];
                Object value = actionMap.get(key);
                anyFound = anyFound || value != null;
                actionMap.remove(key);
            }

            if (!anyFound) {

                break;
            }
            actionMap = actionMap.getParent();
        }

        setReflectedFieldToNull("javax.swing.plaf.basic.BasicPopupMenuUI", "menuKeyboardHelper");

        Object listener = getReflectedField("com.sun.java.swing.plaf.windows.WindowsPopupMenuUI", "mnemonicListener");
        if (null != listener) {

            setReflectedFieldToNull(listener.getClass(), "repaintRoot", listener);
        }

        super.dispose();

        //CW42-1273PT 修正開始
        //this.monitoringEventHook.dispose();

        if (unregisterMonitoringEventHookFlg) {

            if (MHH.isDebug()) {
                MHH.debug("監視イベントフックの削除処理を実行します。");
            }

            this.monitoringEventHook.dispose();
        }
        //CW42-1273PT 修正終了

    }
    /**
     * <p>[概 要] 指定されたフィールドをリフレクトする Field オブジェクト値に null を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0006SP 対応により追加。</p>
     * @param aClassName クラス名
     * @param aFieldName フィールド名
     */
    private static void setReflectedFieldToNull(String aClassName, String aFieldName) {

        try {

            Class aClass = Class.forName(aClassName);
            setReflectedFieldToNull(aClass, aFieldName, null);
        } catch (Exception e) {

            // 対応する必要はありません
        }
    }

    /**
     * <p>[概 要] 指定されたフィールドをリフレクトする Field オブジェクト値に null を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0006SP 対応により追加。</p>
     * @param aClass     クラス
     * @param aFieldName フィールド名
     * @param anObject   フィールドを変更するオブジェクト
     */
    private static void setReflectedFieldToNull(Class aClass, String aFieldName, Object anObject) {

        try {

            Field aField = aClass.getDeclaredField(aFieldName);
            aField.setAccessible(true);
            aField.set(anObject, null);
        } catch (Exception e) {

            // 対応する必要はありません
        }
    }
    /**
     * <p>[概 要] 指定されたフィールドをリフレクトする Field オブジェクト値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0006SP 対応により追加。</p>
     * @param aClassName クラス名
     * @param aFieldName フィールド名
     * @return 指定されたフィールドの Field オブジェクト値
     */
    private static Object getReflectedField(String aClassName, String aFieldName) {

        return getReflectedField(aClassName, aFieldName, null);
    }

    /**
     * <p>[概 要] 指定されたフィールドをリフレクトする Field オブジェクト値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0006SP 対応により追加。</p>
     * @param aClassName クラス名
     * @param aFieldName フィールド名
     * @param anObject   表現されるフィールド値の抽出元オブジェクト
     * @return 指定されたフィールドの Field オブジェクト値
     */
    private static Object getReflectedField(String aClassName, String aFieldName, Object anObject) {

        try {

            Class aClass = Class.forName(aClassName);
            Field aField = aClass.getDeclaredField(aFieldName);
            aField.setAccessible(true);
            return aField.get(anObject);
        } catch (Exception e) {

            return null;
        }
    }
    
    /**
     * <p>[概 要] イベントスレッドの開始処理が実行可能かどうかを返します。</p>
     * <p>[詳 細] AbstractEventThread#start() から呼び出されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベントスレッドの開始処理が実行可能なら true、そうでなければ false
     */
    public final boolean isRunnable() {

        // イベントスレッドをプライベートロック
        synchronized (eventThreadLock) {

            // 現在のスレッドがイベントディスパッチスレッド及び他にイベントスレッドが実行されている場合
            if (0 < runningCount && SwingUtilities.isEventDispatchThread()) {

                return false;
            }
            runningCount++;
            return true;
        }
    }

    /**
     * <p>[概 要] イベントスレッドが終了した際に通知されます。</p>
     * <p>[詳 細] AbstractEventThread#fin() から呼び出されます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void endRun() {

        // イベントスレッドをプライベートロック
        synchronized (eventThreadLock) {

            runningCount--;
        }
    }
    
}

/*
 * $Log: AbstractAsyncDialog.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 * Revision 1.2  2007/01/31 04:24:59  k-hou
 * JTEST Complete
 *
 * Revision 1.1  2007/01/16 10:50:06  k-hou
 * CD Complete
 *
 */