package jp.co.ntt_f.ops.client.monitoring.monitoring.bkupequipinfo.bkupequipinfo;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;

/**
 * <p>[概 要] メニューアイテム「Ｂ系装置情報」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する <code>#canVisibleBkupEquipInfo()</code> メソッドが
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
 * │Ｂ系装置情報        │
 * ├──────────┤
 * │hoge 3              │
 * ├──────────┤
 * │hoge 4              │
 * </pre>
 * と表示されＢ系装置情報が選択時に
 * Ｂ系装置情報表示アイテムが選択時 <code>#getBkupEquipInfoReqCP()</code>
 * のメソッドを呼び出し
 * <pre>
 * BkupEquipInfoCL frame = new BkupEquipInfoCL();
 * frame.setVisible(true);
 * frame.receiveParentParameter(target.getBkupEquipInfoReqCP());
 * frame.displayBkupEquipInfo();
 * </pre>
 * Ｂ系装置情報表示画面の表示（上記コード）を行います。
 * <p />
 * canVisibleBkupEquipInfo() が false のとき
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
 * と表示され「Ｂ系装置情報」アイテムは表示されません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @see BkupEquipInfoFilterPopupMenuItemCreator
 */
public interface IBkupEquipInfoFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IBkupEquipInfoFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] メニューアイテム「Ｂ系装置情報表示」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「Ｂ系装置情報」の表示可能フラグ
     */
    public boolean canVisibleA020900();

    /**
     * <p>[概 要] Ｂ系装置情報表示画面受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系装置情報表示画面受取パラメータ
     */
    public IBkupEquipInfoCP getBkupEquipInfoReqCP();

}

/*
 * $Log: IBkupEquipInfoFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */