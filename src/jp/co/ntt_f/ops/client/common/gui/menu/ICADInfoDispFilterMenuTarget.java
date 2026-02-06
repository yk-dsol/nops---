package jp.co.ntt_f.ops.client.common.gui.menu;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;


/**
 * <p>[概 要] メニューアイテム「Ｐ－ＣＡＤ」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する <code>#canVisibleCADInfoDisp()</code> メソッドが
 * 返す boolean 値によって<code>CADInfoDispFilterPopupMenuItemCreator</code>
 * から作成されるアイテムが変化します。
 * <p />
 * canVisibleCADInfoDisp() が true のとき
 * <pre>
 * ┌──────┐
 * │定間隔計測  │
 * ├──────┤
 * │運転状態    │
 * ├──────┤
 * │Ｐ－ＣＡＤ  │
 * ├──────┤
 * │hoge 1      │
 * ├──────┤
 * │hoge 2      │
 * </pre>
 * と表示されます。
 * <p />
 * canVisibleCADInfoDisp() が false のとき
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
 * と表示され「Ｐ－ＣＡＤ」アイテムは表示されません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @see CADInfoDispFilterPopupMenuItemCreator
 */
public interface ICADInfoDispFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ICADInfoDispFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] メニューアイテム「Ｐ－ＣＡＤ」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「Ｐ－ＣＡＤ」の表示可能フラグ
     */
    boolean canVisibleCADInfoDisp();


    /**
     * <p>[概 要] 保守支援WebB・周知・規制情報受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守支援WebB・周知・規制情報受取パラメータ
     */
    ICADInfoDispCP getCADInfoDispCP();
}

/*
 * $Log: ICADInfoDispFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */