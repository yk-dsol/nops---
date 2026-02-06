package jp.co.ntt_f.ops.client.base.gui.adapter;

import java.awt.Rectangle;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;

/**
 * <p>[概 要] フレームのコンポーネントイベントを受け取るためのアダプターです。</p>
 * <p>[詳 細] フレームの位置、サイズの変更に対して一定の制限を設けます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/25 v2_2-52 追加</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/25 重井 真 v2_2-52 追加
 */
public class HorizResizableFrameComponentAdapter extends ComponentAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HorizResizableFrameComponentAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 画面の最小幅です。
     */
    private final int minWidth;

    /**
     * 画面の最小高さです。
     */
    private final int minHeight;

    /**
     * 画面の最大幅です。
     */
    private final int maxWidth;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMinWidth 画面幅の最小値
     * @param newMinHeight 画面高さの最小値
     * @param newMaxWidth 画面幅の最大値
     */
    public HorizResizableFrameComponentAdapter(
        int newMinWidth,
        int newMinHeight,
        int newMaxWidth
    ) {
        minWidth = newMinWidth;
        minHeight = newMinHeight;
        maxWidth = newMaxWidth;
    }

    /**
     * <p>[概 要] フレームの位置が変わると呼び出されます。</p>
     * <p>[詳 細] Y 座標がメニュー・インジケータに被さらないよう調整します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e コンポーネントイベント
     */
    public void componentMoved(ComponentEvent e) {

        AbstractFrame frame = (AbstractFrame)e.getComponent();
        int x = frame.getX();
        int y = frame.getY();

        MenuIndicatorCL menu = MenuIndicatorCL.getInstance();
        int height = menu.getDefaultHeight();

        // 最大化された境界を再計算する
        Rectangle r = GraphicsUtil.getScreenRectangle(frame.getGraphicsConfiguration());
        r.x = x;
        r.y = height;
        if (maxWidth != Integer.MAX_VALUE) {
            r.width = maxWidth;
        }

        // 最大化された境界を再設定する
        frame.setMaximizedBounds(r);

        // 移動したフレームの位置がメニュー・インジケータの領域に重なっている場合
        if (y < height) {
            // フレームをメニュー・インジケータの領域外に移動する
            frame.setLocation(x, height);
        }

    }

    /**
     * <p>[概 要] フレームのサイズが変わると呼び出されます。</p>
     * <p>[詳 細] 画面のサイズが想定内のサイズに収まるよう調整します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e コンポーネントイベント
     */
    public void componentResized(ComponentEvent e) {

        AbstractFrame frame = (AbstractFrame)e.getComponent();
        int width = frame.getWidth();
        int height = frame.getHeight();
        boolean adjusted = false;

        int upperWidth = maxWidth;

        // 最大幅が指定されていない場合はリサイズの上限をデスクトップ描画領域から
        // タスクバー描画領域の幅を差し引いた幅とする
        if (upperWidth == Integer.MAX_VALUE) {
            Rectangle r = GraphicsUtil.getScreenRectangle(frame.getGraphicsConfiguration());
            upperWidth = r.width;
        }

        // 画面幅を調整する
        if (width < minWidth) {
            width = minWidth;
            adjusted = true;
        } else if (width > upperWidth) {
            width = upperWidth;
            adjusted = true;
        }

        // 画面高さを調整する
        if (height < minHeight) {
            height = minHeight;
            adjusted = true;
        }

        if (adjusted) {
            frame.setSize(width, height);
        }

    }

}

/*
 * $Log: HorizResizableFrameComponentAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
