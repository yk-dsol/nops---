package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

import javax.swing.JMenuItem;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFilterPopupMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;

/**
 * <p>[概 要] アラーム通知画面ポップアップメニューです。</p>
 * <p>[詳 細] 汎用フィルタポップアップメニューにセパレータを追加できるよう
 *            拡張したクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/16 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/16 方 頴慧 初版
 */
final class NoticeInfoPopupMenu extends BaseFilterPopupMenu {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoPopupMenu.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    NoticeInfoPopupMenu() {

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
                // アイテムが存在すれば追加
                super.add(item);
            }
        }
    }
}

/*
 * $Log: NoticeInfoPopupMenu.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
