package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;

/**
 * <p>[概 要] 一般設備遠隔制御画面のマウスモーションアダプタです。</p>
 * <p>[詳 細] 一般設備遠隔制御画面の特異情報有りマークにマウスが移動した場合、
 *            マウスカーソルの形状を変更します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/01 v3_2-365 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/01 原口 雅則 初版
 */
final class GeneralEquipRemoteCtrlMouseMotionAdapter extends MouseMotionAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlMouseMotionAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    GeneralEquipRemoteCtrlMouseMotionAdapter() {
    }

    /**
     * <p>[概 要] コンポーネント上でマウスが移動すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event マウスイベント
     */
    public void mouseMoved(MouseEvent event) {

        // マウスカーソル位置のコンポーネントを取得
        Component c = SwingUtilities.getDeepestComponentAt(event.getComponent(), event.getX(), event.getY());

        // コンポーネントがコンテナの場合
        if (c instanceof Container) {

            Container cont = (Container) c;

            // 配下のコンポーネント全てチェック
            for (int i = 0; i < cont.getComponentCount(); i++) {

                Component child = cont.getComponent(i);

                // コンポーネントが BaseLabel の場合
                if (child instanceof BaseLabel) {

                    // デフォルトのカーソルタイプを設定
                    int cursorType = Cursor.getDefaultCursor().getType();

                    // ラベル上のアイコンを取得
                    Object o = ((BaseLabel) child).getIcon();

                    // アイコンが取得できた場合
                    if (o != null) {

                        cursorType = Cursor.HAND_CURSOR;
                    }

                    // マウスカーソルを設定
                    child.setCursor(Cursor.getPredefinedCursor(cursorType));
                }
            }
        }
    }
}

/*
 * $Log: GeneralEquipRemoteCtrlMouseMotionAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
