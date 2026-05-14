package jp.co.ntt_f.ops.client.common.gui.menu;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup.SupportInfoSearchCondSetupCP;
/**
 * <p>[概 要] メニューアイテム「対応情報検索」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する <code>#canVisibleSupportInfoSearchCondSetup()</code> メソッドが
 * 返す boolean 値によって<code>SupportInfoSearchCondSetupFilterPopupMenuItemCreator</code>
 * から作成されるアイテムが変化します。</p>
 * <p>canVisibleSupportInfoSearchCondSetup() が true のとき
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
 * と表示されます。</p>
 * <p>canVisibleSupportInfoSearchCondSetup() が false のとき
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
 * <p>[環 境] JDK 21.0.8</p>
 * <p>[履 歴] 2026/02/09 IV-V1-2-3 新規</p>
 * <p>Copyright(c) 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * @author 2026/02/09 金 スヒョン IV-V1-2-3 初版
 * @see SupportInfoSearchCondSetupFilterPopupMenuItemCreator
 */
public interface ISupportInfoSearchCondSetupFilterMenuTarget extends IFilterMenuTarget {
    
    /**
     * <p>[概 要] メニューアイテム「対応情報検索」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「対応情報検索」の表示可能フラグ
     */
    boolean canVisibleSupportInfoSearchCondSetupFilter();
    
    /**
     * <p>[概 要] 対応情報条件設定機能受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応情報条件設定機能受取パラメータ
     */
    SupportInfoSearchCondSetupCP getSupportInfoSearchCondSetupFilterCP();
}