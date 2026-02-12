package jp.co.ntt_f.ops.client.common.gui.menu;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
/**
 * <p>[概 要] メニューアイテム「対応情報検索」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する <code>#canVisibleSupportInfoSearchCondSetup()</code> メソッドが
 * 返す boolean 値によって<code>SupportInfoSearchCondSetupFilterPopupMenuItemCreator</code>
 * から作成されるアイテムが変化します。
 * * <p />
 * canVisibleSupportInfoSearchCondSetup() が true のとき
 * <pre>
 * ┌─────┐
 * │定間隔計測│
 * ├─────┤
 * │運転状態  │
 * ├─────┤
 * │対応情報検索  │
 * ├─────┤
 * │hoge 1    │
 * ├─────┤
 * │hoge 2    │
 * </pre>
 * と表示されます。
 * <p />
 * canVisibleSupportInfoSearchCondSetup() が false のとき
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
 * と表示され「対応情報検索」アイテムは表示されません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE21</p>
 * <p>Copyright(c) 2026 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 金 スヒョン
 * @see SupportInfoSearchCondSetupFilterPopupMenuItemCreator
 */
public interface ISupportInfoSearchCondSetupFilterMenuTarget extends IFilterMenuTarget {
    
    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id$";
    
    /**
     * <p>[概 要] メニューアイテム「対応情報検索」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「対応情報検索」の表示可能フラグ
     */
    boolean canVisibleSupportInfoSearchCondSetup();
    
    /**
     * <p>[概 要] 保守支援Web・対応情報条件設定機能受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守支援Web・対応情報条件設定機能受取パラメータ
     */
    ISupportInfoSearchCondSetupCP getSupportInfoSearchCondSetupCP();
}

/*
 * $Log$
 */