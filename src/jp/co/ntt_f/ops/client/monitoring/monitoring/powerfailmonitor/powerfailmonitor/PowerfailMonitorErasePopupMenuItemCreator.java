package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JMenuItem;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;

/**
 * <p>[概 要] 消去ポップアップメニュー作成クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 */
public class PowerfailMonitorErasePopupMenuItemCreator implements IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorErasePopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 対象オブジェクトです。
     */
    private IPowerfailMonitorEraseFilterMenuTarget target;

    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {

        if (newTarget instanceof IPowerfailMonitorEraseFilterMenuTarget) {

            this.target = (IPowerfailMonitorEraseFilterMenuTarget) newTarget;

            BaseMenuItem item = null;
            if (target.canVisiblePowerfailMonitorErase()) {
                item = new BaseMenuItem("消去");
                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        // パラメータ取得
                        IPowerfailMonitorEraseCP cp = target.getPowerfailMonitorEraseCP();
                        // 停電消去処理を非同期で行うスレッド開始
                        PowerfailMonitorEraseThread thread = new PowerfailMonitorEraseThread(
                                (AbstractAsyncFrame) cp.getParentFrame(), cp.getAlarmInfo());
                        thread.start();
                    }
                });
                return item;
            }
        }

        return null;
    }
}

/*
 * $Log: PowerfailMonitorErasePopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
