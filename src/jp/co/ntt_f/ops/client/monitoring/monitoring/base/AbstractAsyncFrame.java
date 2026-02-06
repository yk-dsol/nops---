package jp.co.ntt_f.ops.client.monitoring.monitoring.base;

import java.util.LinkedList;
import java.util.List;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;

/**
 * <p>[概 要] 監視業務で使用する非同期処理のある画面の骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2007/01/16 原口 雅則 v2_2-18 対応。
 */
public abstract class AbstractAsyncFrame extends AbstractFrame implements
    IMonitoringEventListener, IMonitoringDialogAnswerListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractAsyncFrame.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ダイアログのリストです。
     */
    private final List dialogs;

    /**
     * 監視イベントフックです。
     */
    private final MonitoringEventHook monitoringEventHook;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param iconifiedFlag 最小化フラグ
     */
    protected AbstractAsyncFrame(boolean iconifiedFlag) {

        this(iconifiedFlag, false, 0);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param iconifiedFlag 最小化フラグ
     * @param maximizedFlag 最大化フラグ
     * @param resizeWidth   リサイズ時の幅
     */
    protected AbstractAsyncFrame(boolean iconifiedFlag, boolean maximizedFlag,
        int resizeWidth) {

        super(iconifiedFlag, maximizedFlag, resizeWidth);
        monitoringEventHook = new MonitoringEventHook(this);
        dialogs = new LinkedList();
    }

    /**
     * <p>[概 要] 横リサイズ可能画面専用のコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このコンストラクタで生成された画面はデフォルトで
     *            最小化、最大化、サイズ変更が可能となります。</p>
     * <p>[履 歴] v2_2-18 により追加</p>
     * @param newMinWidth 画面の最小幅
     * @param newMinHeight 画面の最小高さ
     * @param newMaxWidth 画面の最大幅
     */
    protected AbstractAsyncFrame(int newMinWidth, int newMinHeight,
            int newMaxWidth) {

        super(newMinWidth, newMinHeight, newMaxWidth);
        monitoringEventHook = new MonitoringEventHook(this);
        dialogs = new LinkedList();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resizeWidth リサイズ時の幅
     */
    protected AbstractAsyncFrame(int resizeWidth) {

        this(true, true, resizeWidth);
    }

    /**
     * <p>[概 要] 画面を破棄します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void dispose() {

        super.dispose();
        this.monitoringEventHook.dispose();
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
}

/*
 * $Log: AbstractAsyncFrame.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */