package jp.co.ntt_f.ops.client.common.gui.menu;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;


/**
 * <p>[概 要] メニューアイテム「故障対応サポート」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する <code>#canVisibleBilInfo()</code> メソッドが
 * 返す boolean 値によって<code>BilInfoFilterPopupMenuItemCreator</code>
 * から作成されるアイテムが変化します。
 * <p />
 * canVisibleBilInfo() が true のとき
 * <pre>
 * ┌────────┐
 * │定時計測　　　　│
 * ├────────┤
 * │Ｐ－ＣＡＤ  　　│
 * ├────────┤
 * │故障対応サポート│
 * ├────────┤
 * </pre>
 * と表示されます。
 * <p />
 * canVisibleBilInfo() が false のとき
 * <pre>
 * ┌────────┐
 * │定時計測　　　　│
 * ├────────┤
 * │Ｐ－ＣＡＤ  　　│
 * ├────────┤
 * </pre>
 * と表示され「故障対応サポート」アイテムは表示されません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2009/08/19 v4-3-2 新規</p>
 * <p>Copyright(c) 2009 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2009/08/19 阿部 雄太 初版
 * @see TrblSupportFilterPopupMenuItemCreator
 */
public interface ITrblSupportFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ITrblSupportFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] メニューアイテム「故障対応サポート」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「故障対応サポート」の表示可能フラグ
     */
    boolean canVisibleTrblSupport();


    /**
     * <p>[概 要] 保守支援Web・故障対応サポート受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守支援Web・ビル情報受取パラメータ
     */
    ITrblSupportCP getTrblSupportCP();
}

/*
 * $Log: ITrblSupportFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */