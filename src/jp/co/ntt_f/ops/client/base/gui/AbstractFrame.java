package jp.co.ntt_f.ops.client.base.gui;

import java.awt.Component;
import java.awt.Cursor;
import java.awt.DefaultFocusTraversalPolicy;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.Toolkit;
// CWK2-0195SI4,CWK2-0200SI4 追加行
import java.awt.event.KeyAdapter;
import java.awt.event.MouseAdapter;
import java.awt.event.WindowEvent;
// CWK2-0195SI4,CWK2-0200SI4 追加行
import java.awt.event.WindowFocusListener;
// CWK2-0006SP 追加行
import java.lang.reflect.Field;
// CWK2-0024S後 追加開始
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
// CWK2-0024S後 追加終了
import javax.swing.JFrame;
// CWK2-0006SP 追加行
import javax.swing.ActionMap;
// CWK2-0006SP 追加行
import javax.swing.JComponent;
import javax.swing.MenuSelectionManager;
import javax.swing.SwingUtilities;
// CWK2-0006SP 追加行
import javax.swing.UIManager;
// CWK2-0006SP 追加行
import javax.swing.event.ChangeListener;
// CWK2-0006SP 追加行
import javax.swing.event.EventListenerList;
import jp.co.ntt_f.ops.client.base.gui.adapter.FrameComponentAdapter;
import jp.co.ntt_f.ops.client.base.gui.adapter.FrameKeyAdapter;
import jp.co.ntt_f.ops.client.base.gui.adapter.FrameWindowAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
// CWK2-0195SI4,CWK2-0200SI4 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
//v2_2-52 追加開始
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.base.gui.adapter.HorizResizableFrameComponentAdapter;
//v2_2-52 追加終了

/**
 * <p>[概 要] 全業務で使用する画面の骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/10 CWK2-0006SP 対応。</p>
 * <p>[履 歴] 2006/04/25 CWK2-0195SI4,CWK2-0200SI4 対応。</p>
 * <p>[履 歴] 2006/11/17 CWK2-0024S後 対応。</p>
 * <p>[履 歴] 2006/12/25 v2_2-52 変更</p>
 * <p>[履 歴] 2008/01/10 v3_2-35 変更</p>
 * <p>[履 歴] 2017/06/01 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 西村 正英
 * @author 2006/04/10 西村 正英 CWK2-0006SP 対応
 * @author 2006/04/25 西村 正英 CWK2-0195SI4,CWK2-0200SI4 対応
 * @author 2006/11/17 重井 真   CWK2-0024S後 対応
 * @author 2006/12/25 重井 真   v2_2-52 変更
 * @author 2008/01/10 田中 壮一 v3_2-35 変更
 * @author 2017/06/01 土屋 裕児  III-V1-5-1 変更
 */
public abstract class AbstractFrame extends JFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractFrame.java,v 1.2 2017/06/05 06:54:50 y-tuchiya Exp $";

    /**
     * 機能 ID です。
     */
    private String functionId;

    /**
     * 最小化フラグです。
     */
    private boolean iconifiedFlag;

    /**
     * 最大化フラグです。
     */
    private boolean maximizedFlag;

    /**
     * リサイズ時の幅です。
     */
    private int resizeWidth;

    /**
     * イベントスレッドを管理するためのプライベートロックです。
     */
    private final Object eventThreadLock = new Object();

    /**
     * イベントスレッドを実行している数です。
     */
    private int runningCount = 0;

    // CWK2-0195SI4,CWK2-0200SI4 追加開始
    /**
     * ポップアップメニューです。
     */
    private BasePopupMenu popupMenu;
    // CWK2-0195SI4,CWK2-0200SI4 追加終了
    
    // v3_2-35 追加開始
    /**
     * 画面ロック用の透明パネルです。
     */
    private LockGlassPane glassPane = new LockGlassPane();
    
    /**
     * 画面ロック時にフォーカスのあったコンポーネントです。
     */
    private Component focusOwner = null;
    // v3_2-35 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] リサイズ時の幅は画面のデフォルトの幅です。</p>
     * <p>[備 考] 特にありません</p>
     * @param newIconifiedFlag 最小化フラグ
     * @param newMaximizedFlag 最大化フラグ
     * @param newResizeWidth   リサイズ時の幅
     */
    protected AbstractFrame(boolean newIconifiedFlag, boolean newMaximizedFlag, int newResizeWidth) {

        // コンテントペインを設定
        this.setContentPane(new BasePanel());
        // 最小化フラグを設定
        this.iconifiedFlag = newIconifiedFlag;
        // 最大化フラグを設定
        this.maximizedFlag = newMaximizedFlag;
        // サイズ変更を設定
        this.setResizable(newMaximizedFlag);
        // コンポーネントリスナーを登録
        this.addComponentListener(new FrameComponentAdapter());
        // キーリスナーを登録
        this.addKeyListener(new FrameKeyAdapter());
        // ウィンドウリスナーを登録
        this.addWindowListener(new FrameWindowAdapter());
        // CWK2-0195SI4,CWK2-0200SI4 追加開始
        // ウィンドウフォーカスリスナーを登録
        this.addWindowFocusListener(new FrameWindowFocusListener());
        // CWK2-0195SI4,CWK2-0200SI4 追加終了

        // 最大化フラグを判定
        if (this.maximizedFlag) {

            // リサイズ時の幅を設定
            this.resizeWidth = newResizeWidth;
            // 最大化された境界を設定
            setMaximizedBounds(0);
        }
        
    }

    /**
     * <p>[概 要] 横リサイズ可能画面専用のコンストラクタです。</p>
     * <p>[詳 細] 以下の引数にて this(int) へ処理を委譲します。</p>
     * <ol type="1">
     * <li>画面の最大幅 - デスクトップ描画領域の幅からタスクバーの描画領域の幅を差し引いた値</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/12/25 v2_2-52 追加</p>
     */
    protected AbstractFrame() {
        this(Integer.MAX_VALUE);
    }

    /**
     * <p>[概 要] 横リサイズ可能画面専用のコンストラクタです。</p>
     * <p>[詳 細] 以下の引数にて this(int, int, int) へ処理を委譲します。</p>
     * <ol type="1">
     * <li>画面の最大幅 - このコンストラクタの引数で指定された画面の最大幅</li>
     * <li>画面の最小幅 - デフォルト値</li>
     * <li>画面の最小高さ - デフォルト値</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/12/25 v2_2-52 追加</p>
     * @param newMaxWidth 画面の最大幅
     */
    protected AbstractFrame(int newMaxWidth) {
        this(GraphicsUtil.MIN_FRAME_WIDTH, GraphicsUtil.MIN_FRAME_HEIGHT, newMaxWidth);
    }

    /**
     * <p>[概 要] 横リサイズ可能画面専用のコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このコンストラクタで生成された画面はデフォルトで
     *            最小化、最大化、サイズ変更が可能となります。</p>
     * <p>[履 歴] 2006/12/25 v2_2-52 追加</p>
     * @param newMinWidth 画面の最小幅
     * @param newMinHeight 画面の最小高さ
     * @param newMaxWidth 画面の最大幅
     */
    protected AbstractFrame(int newMinWidth, int newMinHeight, int newMaxWidth) {

        // コンテントペインを設定
        this.setContentPane(new BasePanel());
        // 最小化フラグを設定
        this.iconifiedFlag = true;
        // 最大化フラグを設定
        this.maximizedFlag = true;
        // サイズ変更を設定
        this.setResizable(true);
        // コンポーネントリスナーを登録
        this.addComponentListener(
            new HorizResizableFrameComponentAdapter(newMinWidth, newMinHeight, newMaxWidth));
        // キーリスナーを登録
        this.addKeyListener(new FrameKeyAdapter());
        // ウィンドウリスナーを登録
        this.addWindowListener(new FrameWindowAdapter());
        // ウィンドウフォーカスリスナーを登録
        this.addWindowFocusListener(new FrameWindowFocusListener());

    }

    /**
     * <p>[概 要] フレームの最大化された境界を設定します。</p>
     * <p>[詳 細] メニューインジケータの高さを考慮して境界を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newX x 座標
     */
    public void setMaximizedBounds(int newX) {

        // スクリーンサイズを設定
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

        // スクリーンの(タスクバー等による描画領域を踏まえた)画面描画の境界を取得
        Insets screenInsets = Toolkit.getDefaultToolkit().getScreenInsets(this.getGraphicsConfiguration());

        // メニューインジケータのインスタンスを取得
        MenuIndicatorCL cl = MenuIndicatorCL.getInstance();

        // 画面の高さを計算
        int heightTmp = screenSize.height - (screenInsets.top + screenInsets.bottom + cl.getHeight());

        // 最大化された境界を設定
        this.setMaximizedBounds(new Rectangle(newX, cl.getHeight(), this.resizeWidth, heightTmp));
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
     * <p>[概 要] 最小化フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最小化可能なら true、そうでなければ false
     */
    public boolean isIconifiedFlag() {

        return iconifiedFlag;
    }

    /**
     * <p>[概 要] 最大化フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最大化可能なら true、そうでなければ false
     */
    public boolean isMaximizedFlag() {

        return maximizedFlag;
    }

    /**
     * <p>[概 要] リサイズ時の幅を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リサイズ時の幅
     */
    public int getResizeWidth() {

        return resizeWidth;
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
     * <p>[概 要] ポップアップメニューを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0195SI4,CWK2-0200SI4 対応により追加。</p>
     * @param newPopupMenu ポップアップメニュー
     */
    public void setPopupMenu(BasePopupMenu newPopupMenu) {

        popupMenu = newPopupMenu;
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public abstract void receiveDialogAnswer(int answer);

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] サブクラスでは、画面生成時に登録した CS 間メッセージのリスナーを
     *            削除して下さい。その後に画面終了を実装して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public abstract void closeActionPerformed();
    
    // III-V1-5-1 追加開始
    /**
     * <p>[概 要] サイト切替り戻画面終了時に呼ばれます。</p>
     * <p>[詳 細] 実装は任意のため、サイト切替切戻画面以外実装しません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III－V1－5－1 追加</p>
     */
    public void switchSiteCloseActionPerformed() {
    };
    // III-V1-5-1 追加開始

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

        //CWK2-0024S後 修正開始
//        ActionMap actionMap = (ActionMap) UIManager.getLookAndFeelDefaults().get("PopupMenu.actionMap");
//        while (actionMap != null) {
//
//            Object[] keys = {"press", "release"};
//            boolean anyFound = false;
//            for (int i = 0; i < keys.length; i++) {
//
//                Object key = keys[i];
//                Object value = actionMap.get(key);
//                anyFound = anyFound || value != null;
//                actionMap.remove(key);
//            }
//
//            if (!anyFound) {
//
//                break;
//            }
//            actionMap = actionMap.getParent();
//        }
        clearActionMap();
        //CWK2-0024S後 修正終了

        setReflectedFieldToNull("javax.swing.plaf.basic.BasicPopupMenuUI", "menuKeyboardHelper");

        Object listener = getReflectedField("com.sun.java.swing.plaf.windows.WindowsPopupMenuUI", "mnemonicListener");
        if (null != listener) {

            setReflectedFieldToNull(listener.getClass(), "repaintRoot", listener);
        }

        super.dispose();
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
     * <p>[概 要] ポップアップメニューの ActionMap をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0024S後 対応により追加。</p>
     */
    private static void clearActionMap() {

        ActionMap actionMap = (ActionMap)UIManager.getLookAndFeelDefaults().get("PopupMenu.actionMap");

        Set actionMaps = new HashSet();
        boolean occursCircularReference = false;

        // PopupMenu.actionMap に登録されている全ての ActionMap を取得する。
        // ただし、ActionMap の親子関係で循環参照を発見した場合はその時点で
        // ActionMap の取得を打ち切る
        while ((actionMap != null) && !occursCircularReference) {
            if (actionMaps.contains(actionMap)) {
                occursCircularReference = true;
            } else {
                actionMaps.add(actionMap);
                actionMap = actionMap.getParent();
            }
        }

        Iterator it = actionMaps.iterator();

        // 前段の処理で取得した全ての ActionMap についてクリアを行う
        while (it.hasNext()) {
            actionMap = (ActionMap)it.next();
            actionMap.remove("press");
            actionMap.remove("release");
        }

    }

    /**
     * <p>[概 要] 画面操作をロックしアイコンを砂時計にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/01/10 v3_2-35 追加</p>
     */
    public void lockFrame(){
        this.setGlassPane(glassPane);
        this.getGlassPane().setVisible(true);

        focusOwner = this.getFocusOwner();
        this.getGlassPane().requestFocus();
        this.setFocusable(false);
    
    }

    /**
     * <p>[概 要] 画面操作をロックを解除しアイコンをデフォルトにします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/01/10 v3_2-35 追加</p>
     */
    public void unLockFrame(){
        this.getGlassPane().setVisible(false);
        this.setFocusable(true);
        if (focusOwner!=null){
            focusOwner.requestFocus();
        }
    }

    /**
     * <p>[概 要] フレームをロックするための透明パネルです</p>
     * <p>[詳 細] カーソルは砂時計になります。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] 2008/01/10 v3_2-35追加。</p>
     * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.2 $</p>
     * @author 2008/01/10 田中 壮一 初版
     */
    class LockGlassPane extends JComponent {
        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません</p>
         * <p>[備 考] 特にありません</p>
         */
        public LockGlassPane(){
            setOpaque(false);
            // フォーカスの無効化
            setFocusTraversalPolicy(new DefaultFocusTraversalPolicy(){
                public boolean accept(Component c) { return false;}
            });
            // キー入力の無効化
            addKeyListener(new KeyAdapter() {});
            // マウス入力の無効化
            addMouseListener(new MouseAdapter() {});
            requestFocusInWindow();
            setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            
        }
    }
    
    /**
     * <p>[概 要] フレームのフォーカスウインドウイベントを受け取るためのリスナーです。</p>
     * <p>[詳 細] フレームのフォーカスが失われた際にポップアップメニューが表示されている場合は、
     *            ポップアップメニューを非表示にします。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] 2006/04/25 CWK2-0195SI4,CWK2-0200SI4 対応により追加。</p>
     * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.2 $</p>
     * @author 2006/04/25 西村 正英 初版
     */
    private final class FrameWindowFocusListener implements WindowFocusListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: AbstractFrame.java,v 1.2 2017/06/05 06:54:50 y-tuchiya Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private FrameWindowFocusListener() {
        }

        /**
         * <p>[概 要] Window がフォーカスされた Window に設定されたときに呼び出されます。</p>
         * <p>[詳 細] 何も行いません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param e ウィンドイベント
         */
        public void windowGainedFocus(WindowEvent e) {
        }

        /**
         * <p>[概 要] Window がフォーカスされた Window ではなくなったときに呼び出されます。</p>
         * <p>[詳 細] ポップアップメニューが表示されている場合は、ポップアップメニューを非表示にします。</p>
         * <p>[備 考] 特にありません。</p>
         * @param e ウィンドイベント
         */
        public void windowLostFocus(WindowEvent e) {

            // ポップアップメニューが表示されている場合
            if (popupMenu != null && popupMenu.isShowing()) {

                // ポップアップメニューを非表示に設定
                popupMenu.setVisible(false);
            }
        }
    }
}

/*
 * $Log: AbstractFrame.java,v $
 * Revision 1.2  2017/06/05 06:54:50  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コーディング完了(ログ、ダイアログは除く)
 *
 */