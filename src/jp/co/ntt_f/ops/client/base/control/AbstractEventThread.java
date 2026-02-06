package jp.co.ntt_f.ops.client.base.control;

import java.lang.reflect.InvocationTargetException;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント処理を非同期で行う為のスレッドの骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 処理中ダイアログを使用する際に必要です。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/12 CWK2-0076SP 対応。
 *            2006/05/11 CWK2-0255SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 * @author 2006/04/12 西村 正英 CWK2-0076SP 対応
 * @author 2006/05/11 西村 正英 CWK2-0255SI4 対応
 */
public abstract class AbstractEventThread extends Thread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(AbstractEventThread.class);

    /**
     * 処理中ダイアログの親フレームです。
     */
    private AbstractFrame parentFrame;

    /**
     * 処理中ダイアログです。
     */
    private BaseDialog dialog;

    /**
     * 処理中ダイアログを表示するかどうかのフラグです。
     */
    private boolean dialogVisibleFlag = false;

    /**
     * AbstractEventThread#start() が呼び出されたかどうかのフラグです。
     */
    private boolean startedFlag = false;

    // CWK2-0076SP 追加開始
    /**
     * スレッド処理を実行するかどうかのフラグです。
     */
    private boolean isRunnable = true;
    // CWK2-0076SP 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] イベント処理中に処理中ダイアログを表示します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 処理中ダイアログの親フレーム
     */
    protected AbstractEventThread(AbstractFrame newParentFrame) {

        this(newParentFrame, true);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame       処理中ダイアログの親フレーム
     * @param newDialogVisibleFlag 処理中ダイアログを表示するかどうかのフラグ
     */
    protected AbstractEventThread(AbstractFrame newParentFrame, boolean newDialogVisibleFlag) {

        super();
        this.parentFrame = newParentFrame;
        this.dialogVisibleFlag = newDialogVisibleFlag;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 処理中ダイアログを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initialize() {

        // 処理中ダイアログを表示する場合
        if (dialogVisibleFlag) {

            // 処理中ダイアログを生成
            dialog = BaseDialog.createDialog(parentFrame,
                                             parentFrame.getTitle(),
                                             null,
                                             DialogConstants.BUTTON_KIND_NOTHING,
                                             DialogConstants.MESSAGE_KIND_PROCESS,
                                             "CZ00107");
        }
    }

    /**
     * <p>[概 要] イベント前処理を実行します。</p>
     * <p>[詳 細] 処理中ダイアログを表示します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preAction() {

        // 処理中ダイアログを表示する場合
        if (dialogVisibleFlag) {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        // 処理中ダイアログを表示
                        dialog.showDialog();
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        } else {

            // 親フレームを使用不可能に設定
            parentFrame.setEnabled(false);
        }
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected abstract void action();

    /**
     * <p>[概 要] 終了前処理を実行します。</p>
     * <p>[詳 細] 処理中ダイアログを消去します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preTerminate() {

        // 処理中ダイアログを表示する場合
        if (dialogVisibleFlag) {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        // 処理中ダイアログを終了
                        dialog.closeDialog();
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        } else {

            // 親フレームを使用可能に設定
            parentFrame.setEnabled(true);
        }
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 必要な場合のみ使用します。</p>
     * <p>[備 考] 処理中ダイアログを消去後の処理です。</p>
     */
    protected void terminate() {
    }

    /**
     * <p>[概 要] 処理中ダイアログの親フレームを返します。</p>
     * <p>[詳 細] 必要な場合のみ使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理中ダイアログの親フレーム
     */
    protected AbstractFrame getParentFrame() {

        return parentFrame;
    }

    /**
     * <p>[概 要] スレッド処理を実行します。</p>
     * <p>[詳 細] 他のクラスからこのメソッドを直接呼ばないで下さい。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void run() {

        // CWK2-0076SP 追加開始
        if (!isRunnable) {
            return;
        }
        // CWK2-0076SP 追加終了

        try {

            initialize();
            preAction();
            action();
            preTerminate();
            terminate();
        } finally {
            fin();
        }
    }

    /**
     * <p>[概 要] このスレッドの実行を開始します。</p>
     * <p>[詳 細] 親フレームが存在する場合は親フレームの AbstractEventThread#start()
     *            が実行可能かどうか判定し
     *            実行可能であければ Thread#start() を行います。
     *            実行可能で無ければ Thread#start() を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void start() {

        // CWK2-0076SP 修正開始
//        // 親フレームを判定
//        if (parentFrame == null || parentFrame.isRunnable()) {
//
//            startedFlag = true;
//            super.start();
//        } else {
//
//            // デバック出力の場合
//            if (MHH.isDebug()) {
//
//                MHH.debug("AbstractEventThread が既に開始されています。");
//            }
//        }
        // 親フレームを判定
        if (parentFrame == null || parentFrame.isRunnable()) {

            startedFlag = true;
        } else {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("AbstractEventThread が既に開始されています。");
            }
            isRunnable = false;
        }
        super.start();
        // CWK2-0076SP 修正終了
    }

    /**
     * <p>[概 要] run() メソッドの最終処理を行います。</p>
     * <p>[詳 細] 親フレームが存在する場合で start() を実行した場合(スレッド分岐を行った場合)
     *            AbstractFrame#endRun() を行います。
     *            親フレームが null の場合又は run() をそのまま呼び出された場合は
     *            何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private final void fin() {

        // 親フレームを判定
        if (parentFrame != null && startedFlag) {

            parentFrame.endRun();
            // CWK2-0255SI4 追加開始
            parentFrame.repaint();
            // CWK2-0255SI4 追加終了
        }
    }
}

/*
 * $Log: AbstractEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */