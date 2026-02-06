package jp.co.ntt_f.ops.client.base.gui.widgets;

import javax.swing.JMenuItem;

/**
 * <p>[概 要] メニューアイテムクリエイターを
 *            表現するインターフェースです。</p>
 * <p>[詳 細] 汎用フィルタポップアップメニューのメニューアイテムのインスタンスを作成します。
 *            そのときに表示させないときは null が返されます。
 *            またメニューアイテムには BaseMenu, BaseMenuItem を返すようにしてください。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @see BaseFilterPopupMenu
 * @see IFilterMenuTarget
 * @see BaseMenu
 * @see BaseMenuItem
 */
public interface IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IFilterMenuItemCreation.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。
     *            またメニューアイテムには BaseMenu, BaseMenuItem を返すようにしてください。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    JMenuItem createMenuItem(IFilterMenuTarget target);
}

/*
 * $Log: IFilterMenuItemCreation.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */