package jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;

/**
 * <p>[概 要] メニューアイテム「設備監視システム 収容情報詳細画面」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する <code>#canVisibleA050100()</code> メソッドが
 * 返す boolean 値によって<code>AccomInfoDetailFilterPopupMenuItemCreator</code>
 * から作成されるアイテムが変化します。
 * <p />
 * canVisibleA050100() が true のとき
 * <pre>
 * ┌──────────┐
 * │hoge 1              │
 * ├──────────┤
 * │hoge 2              │
 * ├──────────┤
 * │収容情報詳細        │
 * ├──────────┤
 * │hoge 3              │
 * ├──────────┤
 * │hoge 4              │
 * </pre>
 * と表示され収容情報詳細が選択時に
 * 収容情報詳細アイテムが選択時 <code>#getAccomInfoDetailReqCP()</code>
 * のメソッドを呼び出し
 * <pre>
 * AccomInfoDetailCL frame = new AccomInfoDetailCL();
 * frame.setVisible(true);
 * frame.receiveParentParameter(target.getAccomInfoDetailReqCP());
 * frame.displayAccomInfoDetail();
 * </pre>
 * 収容情報詳細画面の表示（上記コード）を行います。
 * <p />
 * canVisibleA050100() が false のとき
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
 * と表示され「収容情報詳細」アイテムは表示されません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 */
public interface IAccomInfoDetailFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IAccomInfoDetailFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] メニューアイテム「収容情報詳細」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「収容情報詳細」の表示可能フラグ
     */
    boolean canVisibleA050100();

    /**
     * <p>[概 要] 収容情報詳細画面受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容情報詳細画面受取パラメータ
     */
    IAccomInfoDetailCP getAccomInfoDetailReqCP();

}

/*
 * $Log: IAccomInfoDetailFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */