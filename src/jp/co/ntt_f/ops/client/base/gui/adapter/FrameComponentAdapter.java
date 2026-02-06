package jp.co.ntt_f.ops.client.base.gui.adapter;

import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;


/**
 * <p>[概 要] フレームのコンポーネントイベントを受け取るためのアダプターです。</p>
 * <p>[詳 細] コンポーネントの位置及びサイズを変更時に対応しています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/13 CWK2-0016SI4 対応。
 *            2006/04/13 CWK2-0017SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 * @author 2006/04/13 西村 正英 CWK2-0016SI4 対応
 * @author 2006/04/13 西村 正英 CWK2-0017SI4 対応
 */
public class FrameComponentAdapter extends ComponentAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FrameComponentAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FrameComponentAdapter() {
    }


    /**
     * <p>[概 要] コンポーネントの位置が変わると呼び出されます。</p>
     * <p>[詳 細] コンポーネントを移動時に、最大化用の横座標値を保持します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e コンポーネントイベント
     */
    public void componentMoved(ComponentEvent e) {

        // 取得したコンポーネントをフレームに設定
        AbstractFrame frame = (AbstractFrame)e.getComponent();
        // メニューインジケータのインスタンスを取得
        MenuIndicatorCL cl = MenuIndicatorCL.getInstance();

        // 最大化フラグを判定
        if (frame.isMaximizedFlag()) {
            // 最大化された境界を設定
            frame.setMaximizedBounds(frame.getX());
        }

        // CWK2-0016SI4 修正開始
        // CWK2-0017SI4 修正開始
//        // フレームのy軸がメニューインジケータの高さより小さい場合
//        if (frame.getY() < cl.getDefaultHeight()) {
//            frame.setLocation(frame.getX(), cl.getDefaultHeight());
//        }
        // フレームのインスタンスがメニューインジケータの場合
        if (frame instanceof MenuIndicatorCL) {
            // フレームをメニューインジケータの初期位置に移動
            frame.setLocation(cl.getDefaultX(), cl.getDefaultY());
        } else {
            // 移動したフレームの位置がメニューインジケータの領域に重なっている場合
            if (frame.getY() < cl.getDefaultHeight()) {
                // フレームをメニューインジケータの領域外に移動
                frame.setLocation(frame.getX(), cl.getDefaultHeight());
            }
        }
        // CWK2-0016SI4 修正終了
        // CWK2-0017SI4 修正終了
    }


    /**
     * <p>[概 要] コンポーネントのサイズが変わると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] フレームの幅をリサイズ幅に設定します。</p>
     * @param e コンポーネントイベント
     */
    public void componentResized(ComponentEvent e) {

        // 取得したコンポーネントをフレームに設定
        AbstractFrame frame = (AbstractFrame)e.getComponent();

        // 最大化フラグを判定
        if (frame.isMaximizedFlag()) {
            // フレームのサイズを設定
            frame.setSize(frame.getResizeWidth(), frame.getHeight());
        }
    }

}


/*
 * $Log: FrameComponentAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */