package jp.co.ntt_f.ops.client.common.gui.menu;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;


/**
 * <p>[概 要] メニューアイテム「ビル情報」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する <code>#canVisibleBilInfo()</code> メソッドが
 * 返す boolean 値によって<code>BilInfoFilterPopupMenuItemCreator</code>
 * から作成されるアイテムが変化します。
 * <p />
 * canVisibleBilInfo() が true のとき
 * <pre>
 * ┌─────┐
 * │定間隔計測│
 * ├─────┤
 * │運転状態  │
 * ├─────┤
 * │ビル情報  │
 * ├─────┤
 * │hoge 1    │
 * ├─────┤
 * │hoge 2    │
 * </pre>
 * と表示されます。
 * <p />
 * canVisibleBilInfo() が false のとき
 * <pre>
 * ┌─────┐
 * │定間隔計測│
 * ├─────┤
 * │運転状態  │
 * ├─────┤
 * │hoge 1    │
 * ├─────┤
 * │hoge 2    │
 * </pre>
 * と表示され「ビル情報」アイテムは表示されません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @see BilInfoFilterPopupMenuItemCreator
 */
public interface IBilInfoFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IBilInfoFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] メニューアイテム「ビル情報」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「ビル情報」の表示可能フラグ
     */
    boolean canVisibleBilInfo();


    /**
     * <p>[概 要] 保守支援WebB・ビル情報受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守支援WebB・ビル情報受取パラメータ
     */
    IBilInfoCP getBilInfoCP();
}

/*
 * $Log: IBilInfoFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */