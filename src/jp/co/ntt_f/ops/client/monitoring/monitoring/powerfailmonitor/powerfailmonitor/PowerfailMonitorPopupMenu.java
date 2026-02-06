package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import javax.swing.JMenuItem;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFilterPopupMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;

/**
 * <p>[概 要] 停電監視フィルタポップアップメニューです。</p>
 * <p>[詳 細] 汎用フィルタポップアップメニューにセパレータを追加できるよう
 *            拡張したクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/25 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/25 浅野 智博 初版
 */
final class PowerfailMonitorPopupMenu extends BaseFilterPopupMenu {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorPopupMenu.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    PowerfailMonitorPopupMenu() {

        super();
    }

    /**
     * <p>[概 要] メニューアイテムにフィルタをかけます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target メニュー表示対象
     */
    protected void filter(IFilterMenuTarget target) {

        // 現在のアイテムをすべて削除
        super.removeAll();

        int size = items.size();

        for (int i = 0; i < size; i++) {
            // 登録されているメニューアイテムクリエイターを取得
            IFilterMenuItemCreation filterPopupMenuItemCreator =
                (IFilterMenuItemCreation) items.get(i);

            // メニューアイテムクリエイターからアイテムを取得
            JMenuItem item = filterPopupMenuItemCreator.createMenuItem(target);
            if (item != null) {
                // メニューアイテムクリエイターが消去の場合
                if (filterPopupMenuItemCreator instanceof PowerfailMonitorErasePopupMenuItemCreator) {
                    // 区切り線を追加する
                    super.addSeparator();
                }
                // アイテムが存在すれば追加
                super.add(item);
            }
        }
    }
}

/*
 * $Log: PowerfailMonitorPopupMenu.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
