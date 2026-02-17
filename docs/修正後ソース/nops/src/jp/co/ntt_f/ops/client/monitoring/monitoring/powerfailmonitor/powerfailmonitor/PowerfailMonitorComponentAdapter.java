package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.awt.event.ComponentEvent;

import jp.co.ntt_f.ops.client.base.gui.adapter.ContentPaneComponentAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseJTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;

/**
 * <p>[概 要] 停電監視画面のコンポーネントアダプターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/12 CW22-0167 SI 修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 2007/01/16 原口 雅則 初版
 * @author 2007/03/12 浅野 智博 CW22-0167SI バグ修正
 */
final class PowerfailMonitorComponentAdapter extends ContentPaneComponentAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 停電監視画面です。
     */
    private PowerfailMonitorCL frame;

    /**
     * テーブルの幅のマージンです。
     */
    private static final int WIDTH_MARGIN = 19;

    /**
     * スクロールバーの幅です。
     */
    private static final int WIDTH_SCROLL_BAR = 19;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newframe 運転状態情報表示画面
     */
    PowerfailMonitorComponentAdapter(PowerfailMonitorCL newframe) {
        super();
        this.frame = newframe;
    }

    /**
     * <p>[概 要] コンポーネントのサイズが変わると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
    * @param e コンポーネントイベント
     */
    public void componentResized(ComponentEvent e) {

        super.componentResized(e);

        // JTable対応で修正開始
//        BaseTable table = frame.getTablePowerfailMonitor();
//        BaseTable bufferTable = frame.getBufferTablePowerfailMonitor();
        BaseJTable table = frame.getTablePowerfailMonitor();
        BaseJTable bufferTable = frame.getBufferTablePowerfailMonitor();
        // 修正終了

        // CW22-0167SI 修正開始
        //int width = frame.getWidth();
        //if (width > frame.getTableMaximumWidth()) {
        //    width = frame.getTableMaximumWidth() + WIDTH_SCROLL_BAR;
        //} else {
        //    width = width - WIDTH_MARGIN;
        //}
        int width = frame.getWidth() - WIDTH_MARGIN;
        int maxWidth = frame.getTableMaximumWidth() + WIDTH_SCROLL_BAR;
        if (width > maxWidth) {
            width = maxWidth;
        }
        // CW22-0167SI 修正終了
        int height = table.getHeight();

        table.setSize(width, height);
        bufferTable.setSize(width, height);
    }
}

/*
 * $Log$
 */
