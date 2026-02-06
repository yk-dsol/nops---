package jp.co.ntt_f.ops.client.common.gui.menu;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;


/**
 * <p>[概 要] メニューアイテム「設備情報」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する <code>#canVisibleEquipInfo()</code> メソッドが
 * 返す boolean 値によって<code>EquipInfoFilterPopupMenuItemCreator</code>
 * から作成されるアイテムが変化します。
 * <p />
 * canVisibleEquipInfo() が true のとき
 * <pre>
 * ┌─────┐
 * │定間隔計測│
 * ├─────┤
 * │運転状態  │
 * ├─────┤
 * │設備情報  │
 * ├─────┤
 * │hoge 1    │
 * ├─────┤
 * │hoge 2    │
 * </pre>
 * と表示されます。
 * <p />
 * canVisibleEquipInfo() が false のとき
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
 * と表示され「設備情報」アイテムは表示されません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @see EquipInfoFilterPopupMenuItemCreator
 */
public interface IEquipInfoFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IEquipInfoFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] メニューアイテム「設備情報」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「設備情報」の表示可能フラグ
     */
    boolean canVisibleEquipInfo();


    /**
     * <p>[概 要] 保守支援WebB・設備情報受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守支援WebB・設備情報受取パラメータ
     */
    IEquipInfoCP getEquipInfoCP();
}

/*
 * $Log: IEquipInfoFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */