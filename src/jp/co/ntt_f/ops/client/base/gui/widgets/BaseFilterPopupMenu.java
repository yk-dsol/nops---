package jp.co.ntt_f.ops.client.base.gui.widgets;

import java.awt.Component;
import java.util.ArrayList;
import javax.swing.JMenuItem;


/**
 * <p>[概 要] 汎用フィルタポップアップメニューです。</p>
 * <p>[詳 細] 汎用ポップアップメニューにフィルタ機能を拡張したクラスです。
 *            フィルタ機能を使う際は IFilterPopupMenuItemCreator を実装した
 *            クラスを #addFilterPopupMenuItemCreator() で追加してください。
 *            表示させるときは #show(IFilterMenuTarget, Component, int, int)
 *            メソッドから表示させてください。
 *            また #add(JMenuItem) を使用しメニューアイテムを追加することは
 *            フィルタ機能を持たない BasePopupMenu を使用することを推奨します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @see IFilterMenuItemCreation
 * @see IFilterMenuTarget
 */
public class BaseFilterPopupMenu extends BasePopupMenu {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseFilterPopupMenu.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メニューアイテムクリエイターのリストです。
     */
    protected ArrayList items = new ArrayList();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseFilterPopupMenu() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newText テキスト
     */
    public BaseFilterPopupMenu(String newText) {

        super(newText);
    }

    /**
     * <p>[概 要] メニューアイテムクリエイターを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param filterPopupMenuItemCreator メニューアイテムクリエイター
     */
    public void addFilterPopupMenuItemCreator(
                    IFilterMenuItemCreation filterPopupMenuItemCreator) {

        items.add(filterPopupMenuItemCreator);
    }


    /**
     * <p>[概 要] 呼び出しコンポーネント内の x、y 座標で指定された位置に、
     *            ポップアップメニューを表示します。</p>
     * <p>[詳 細] #addFilterPopupMenuItemCreator() より追加された
     *            IFilterMenuItemCreator から作成された JMenuItem を
     *            ポップアップのアイテムとして表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target メニュー表示対象
     * @param invoker ポップアップメニューが表示されるコンポーネント
     * @param x ポップアップメニューを表示する呼び出しコンポーネントの x 座標
     * @param y ポップアップメニューを表示する呼び出しコンポーネントの y 座標
     */
    public void show(IFilterMenuTarget target, Component invoker, int x,
                    int y) {

        this.filter(target);
        if (0 < this.getComponentCount()) {
            super.show(invoker, x, y);
        }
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
                (IFilterMenuItemCreation) items
                            .get(i);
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
 * $Log: BaseFilterPopupMenu.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */