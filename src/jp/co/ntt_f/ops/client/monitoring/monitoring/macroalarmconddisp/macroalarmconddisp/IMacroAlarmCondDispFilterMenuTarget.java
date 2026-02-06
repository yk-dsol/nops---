package jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;

/**
 * <p>[概 要] メニューアイテム「マクロ警報情報」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する <code>#canVisibleA070100()</code> メソッドが
 * 返す boolean 値によって<code>BkupEquipInfoFilterPopupMenuItemCreator</code>
 * から作成されるアイテムが変化します。
 * <p />
 * canVisibleBkupEquipInfo() が true のとき
 * <pre>
 * ┌──────────┐
 * │hoge 1              │
 * ├──────────┤
 * │hoge 2              │
 * ├──────────┤
 * │マクロ警報情報      │
 * ├──────────┤
 * │hoge 3              │
 * ├──────────┤
 * │hoge 4              │
 * </pre>
 * と表示されマクロ警報条件表示が選択時に
 * マクロ警報情報アイテムが選択時 <code>#getMacroAlarmCondDispReqCP()</code>
 * のメソッドを呼び出します。
 * <pre>
 * MacroAlarmCondDispCL frame = new MacroAlarmCondDispCL();
 * frame.receiveParentParameter(target.getMacroAlarmCondDispReqCP());
 * frame.show();
 * frame.toFront();
 * frame.displayMacroAlarmCondDispInfo();
 * </pre>
 * マクロ警報条件表示画面の表示（上記コード）を行います。
 * <p />
 * canVisibleA070100() が false のとき
 * <pre>
 * ┌──────────┐
 * │hoge 1              │
 * ├──────────┤
 * │hoge 2              │
 * ├──────────┤
 * │hoge 3              │
 * ├──────────┤
 * │hoge 4              │
 * </pre>
 * と表示され「マクロ警報情報」アイテムは表示されません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @see MacroAlarmCondDispFilterPopupMenuItemCreator
 */
public interface IMacroAlarmCondDispFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IMacroAlarmCondDispFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] メニューアイテム「マクロ警報情報」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「マクロ警報情報」の表示可能フラグ
     */
    public boolean canVisibleA070100();


    /**
     * <p>[概 要] マクロ警報条件表示画面受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロ警報条件表示画面受取パラメータ
     */
    public IMacroAlarmCondDispCP[] getMacroAlarmCondDispReqCP();

}

/*
 * $Log: IMacroAlarmCondDispFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */