package jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;


/**
 * <p>[概 要] メニューアイテム「運転状態」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する <code>#canVisibleOpeStatInfo()</code> メソッドが
 * 返す boolean 値によって<code>OpeStatInfoFilterPopupMenuItemCreator</code>
 * から作成されるアイテムが変化します。
 * <p />
 * canVisibleOpeStatInfo() が true のとき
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
 * と表示され運転状態を選択時に <code>#getOpeStatInfoCP()</code>
 * のメソッドを呼び出し、
 * 運転状態情報設定画面、または運転状態情報表示画面の表示を行います。
 * <p />
 * canVisibleOpeStatInfo() が false のとき
 * <pre>
 * ┌─────┐
 * │定間隔計測│
 * ├─────┤
 * │hoge 1    │
 * ├─────┤
 * │hoge 2    │
 * </pre>
 * と表示され「運転状態」アイテムは表示されません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @see OpeStatInfoFilterPopupMenuItemCreator
 */
public interface IOpeStatInfoFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IOpeStatInfoFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] メニューアイテム「運転状態」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「運転状態」の表示可能フラグ
     */
    boolean canVisibleOpeStatInfo();


    /**
     * <p>[概 要] 運転状態情報画面受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報画面受取パラメータ
     */
    OpeStatInfoCP getOpeStatInfoCP();
}

/*
 * $Log: IOpeStatInfoFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */