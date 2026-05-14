package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.awt.event.ComponentEvent;

import jp.co.ntt_f.ops.client.base.gui.adapter.ContentPaneComponentAdapter;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;

/**
 * <p>[概 要] 停電監視画面のコンポーネントアダプターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/12 CW22-0167 SI 修正</p>
 * <p>[履 歴] 2026/02/25 IV-V1-2-1 変更 </p>
 * <p>Copyright(c) 2007,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 * @author 2007/03/12 浅野 智博 CW22-0167SI バグ修正
 * @author 2026/02/25 石井 大樹 IV-V1-2-1 変更
 */
final class PowerfailMonitorComponentAdapter extends ContentPaneComponentAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorComponentAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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

        BaseTable table = frame.getTablePowerfailMonitor();
        BaseTable bufferTable = frame.getBufferTablePowerfailMonitor();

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
 * $Log: PowerfailMonitorComponentAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
