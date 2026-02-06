package jp.co.ntt_f.ops.client.common.gui.menu;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;

/**
 * <p>[概 要] メニューアイテム「災対情報」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する <code>#canVisibleEmergencyMachineList()</code> メソッドが
 * 返す boolean 値によって<code>EmergencyMachineListFilterPopupMenuItemCreator</code>
 * から作成されるアイテムが変化します。
 * <p />
 * canVisibleEmergencyMachineList() が true のとき
 * <pre>
 * ┌──────┐
 * │定間隔計測  │
 * ├──────┤
 * │運転状態    │
 * ├──────┤
 * │災対情報    │
 * ├──────┤
 * │hoge 1      │
 * ├──────┤
 * │hoge 2      │
 * </pre>
 * と表示されます。
 * <p />
 * canVisibleEmergencyMachineList() が false のとき
 * <pre>
 * ┌──────┐
 * │定間隔計測  │
 * ├──────┤
 * │運転状態    │
 * ├──────┤
 * │hoge 1      │
 * ├──────┤
 * │hoge 2      │
 * </pre>
 * と表示され「災対情報」アイテムは表示されません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 * @see EmergencyMachineListFilterPopupMenuItemCreator
 */
public interface IEmergencyMachineListFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IEmergencyMachineListFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] メニューアイテム「災対情報」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「災対情報」の表示可能フラグ
     */
    boolean canVisibleEmergencyMachineList();

    /**
     * <p>[概 要] 保守支援WebA・災対機器情報受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守支援WebA・災対機器情報受取パラメータ
     */
    IEmergencyMachineListCP getEmergencyMachineListCP();
}

/*
 * $Log: IEmergencyMachineListFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
