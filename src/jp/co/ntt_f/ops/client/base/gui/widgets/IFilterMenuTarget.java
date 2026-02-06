package jp.co.ntt_f.ops.client.base.gui.widgets;


/**
 * <p>[概 要] メニュー表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] この対象はメニュークリエイターからメニューアイテムを作成するときに使用されます。
 *            これによりメニューアイテムの表示条件やアイテムのアクション実行時に
 *            必要なメソッドを実装する必要となります。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @see BaseFilterPopupMenu
 * @see IFilterMenuItemCreation
 */
public interface IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
}


/*
 * $Log: IFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */