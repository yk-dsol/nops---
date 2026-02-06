package jp.co.ntt_f.ops.client.base.gui.adapter;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
// CWK2-0097FC 追加行
import jp.co.ntt_f.ops.client.base.gui.IParentFrameIconifiedControl;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
// CWK2-0260PT 追加行
import jp.co.ntt_f.ops.client.common.gui.StartUpErrorFrame;
// CWK2-0260PT 追加行
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;

/**
 * <p>[概 要] フレームのウインドウイベントを受け取るためのアダプターです。</p>
 * <p>[詳 細] ウインドウのクローズ及びアイコン化及び可視処理に対応しています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/02/14 CWK2-0260PT 対応。
 *            2006/05/20 CWK2-0097FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 * @author 2006/02/14 西村 正英 CWK2-0260PT 対応
 * @author 2006/05/20 西村 正英 CWK2-0097FC 対応
 */
public class FrameWindowAdapter extends WindowAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FrameWindowAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 最大化された状態のビットマスク値です。
     */
    private static final int MAX_STATE = 7;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FrameWindowAdapter() {
    }

    /**
     * <p>[概 要] ウィンドウがクローズ処理中である時に呼び出されます。</p>
     * <p>[詳 細] ウィンドウクローズ時に、クローズ処理を中断します。</p>
     * <p>[備 考] Rectangle を格納します。</p>
     * @param e ウインドウイベント
     */
    public void windowClosing(WindowEvent e) {

        // 取得したコンポーネントをフレームに設定
        AbstractFrame frame = (AbstractFrame) e.getComponent();
        // コンポーネントのインスタンスを判定
        if (!(frame instanceof StartUpErrorFrame)) {

            // Rectangleを格納
            ClientUtil.setKeepRectangle(frame.getFunctionId(), frame.getBounds());
        }
        // 画面終了処理
        frame.closeActionPerformed();
    }

    /**
     * <p>[概 要] ウィンドウがアイコン化されると呼び出されます。</p>
     * <p>[詳 細] 最小化フラグを判定し、最小化時に元の状態に戻します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e ウインドウイベント
     */
    public void windowIconified(WindowEvent e) {

        // コンポーネントのインスタンスを判定
        if (e.getComponent() instanceof AbstractFrame) {

            // 取得したコンポーネントをフレームに設定
            AbstractFrame frame = (AbstractFrame)e.getComponent();
            // 最小化フラグを判定
            if (!frame.isIconifiedFlag()) {

                try {

                    // OSが『Winキー ＋ D』または『デスクトップの表示』の処理中に
                    // ウインドウイベントを受け付けない為、一定時間のディレイを設けています。
                    Thread.sleep(300);
                } catch (InterruptedException exception) {

                    // 対応する必要はありません
                }

                // フレームの状態を判定
                if (frame.getExtendedState() == MAX_STATE) {

                    // フレームの状態を最大化に設定
                    frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
                } else {

                    // フレームの状態を通常に設定
                    frame.setExtendedState(JFrame.NORMAL);
                }
                frame.repaint();
            }
        }

        // コンポーネントのインスタンスを判定
        if (e.getComponent() instanceof IParentFrameIconifiedControl) {

            IParentFrameIconifiedControl frame = (IParentFrameIconifiedControl)e.getComponent();

            if (frame.getParentFrame() != null && !(frame.getParentFrame() instanceof MenuIndicatorCL)) {

                // 親画面の状態を最小化に設定
                frame.getParentFrame().setExtendedState(JFrame.ICONIFIED);
            }
        }
    }

    /**
     * <p>[概 要] ウィンドウが非アイコン化されると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0097FC 対応により追加。</p>
     * @param e ウインドウイベント
     */
    public void windowDeiconified(WindowEvent e) {

        // コンポーネントのインスタンスを判定
        if (e.getComponent() instanceof IParentFrameIconifiedControl) {

            IParentFrameIconifiedControl frame = (IParentFrameIconifiedControl)e.getComponent();

            if (frame.getParentFrame() != null && !(frame.getParentFrame() instanceof MenuIndicatorCL)) {

                // 親画面の状態を判定
                if (frame.getParentFrame().getExtendedState() == MAX_STATE) {
                    // 親画面の状態を最大化に設定
                    frame.getParentFrame().setExtendedState(JFrame.MAXIMIZED_BOTH);
                } else {
                    // 親画面の状態を通常に設定
                    frame.getParentFrame().setExtendedState(JFrame.NORMAL);
                }
                ((AbstractFrame)frame).toFront();
            }
        }
    }
}

/*
 * $Log: FrameWindowAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */