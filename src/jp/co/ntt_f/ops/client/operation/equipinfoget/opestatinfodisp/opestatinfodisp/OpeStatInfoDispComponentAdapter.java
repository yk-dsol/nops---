package jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp;

import java.awt.event.ComponentEvent;

import jp.co.ntt_f.ops.client.base.gui.adapter.ContentPaneComponentAdapter;

/**
 * <p>[概 要] 運転状態情報表示画面のコンポーネントアダプターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2006/09/08 CWK2-0132 MA 対応。
 *            2006/09/22 CWK2-0172 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/09/08 野崎 啓史 CWK2-0132 MA 故障対応
 * @author 2006/09/22 野崎 啓史 CWK2-0172 MA 故障対応
 */
public final class OpeStatInfoDispComponentAdapter extends ContentPaneComponentAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoDispComponentAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 運転状態情報パネルと運転状態情報スクロールペインの差分です。
     */
    private static final int PANEL_SCROLLPANE_DIFF = 2;

    /**
     * ボタンの高さです。
     */
    private static final int BUTTON_HEIGHT = 25;

    /**
     * 画面の最大の高さです。
     */
    private static final int MAX_HEIGHT = 640;

    /**
     * 運転状態情報表示画面です。
     */
    private OpeStatInfoDispCL frameCL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newframeCL 運転状態情報表示画面
     */
    public OpeStatInfoDispComponentAdapter(OpeStatInfoDispCL newframeCL) {
        super();
        this.frameCL = newframeCL;
    }


    /**
     * <p>[概 要] コンポーネントのサイズが変わると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
    * @param e コンポーネントイベント
     */
    public void componentResized(ComponentEvent e) {

        super.componentResized(e);

        int panelOpeStatInfoHeight = frameCL.getPanelOpeStatInfo().getHeight();
        frameCL.getScrollPaneOpeStatInfo()
                        // CWK2-0132MA 修正行
                        //.setSize(515, panelOpeStatInfoHeight - PANEL_SCROLLPANE_DIFF);
                        // CWK2-0172MA 修正行
                        //.setSize(600, panelOpeStatInfoHeight - PANEL_SCROLLPANE_DIFF);
                        .setSize(604, panelOpeStatInfoHeight - PANEL_SCROLLPANE_DIFF);
        int buttonCloseY = panelOpeStatInfoHeight - BUTTON_HEIGHT;
        frameCL.getButtonClose().setLocation(615, buttonCloseY);

    }

}

/*
 * $Log: OpeStatInfoDispComponentAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */