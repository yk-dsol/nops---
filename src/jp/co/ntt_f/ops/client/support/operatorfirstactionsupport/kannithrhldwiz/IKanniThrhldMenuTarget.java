package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz;



import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;

/**
 * <p>[概 要] メニューアイテム「簡易しきい値設定」表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] このインターフェースが実装する <code>#canVisibleKanniThrhld()</code> メソッドが
 * 返す boolean 値によって<code>KanniThrhldPopupMenuItemCreator</code>
 * から作成されるアイテムが変化します。
 * <p />
 * canVisibleKanniThrhld() が true のとき
 * <pre>
 * ┌────────┐
 * │簡易しきい値設定│
 * ├────────┤
 * │hoge 2      　　│
 * ├────────┤
 * │hoge 3      　　│
 * ├────────┤
 * │hoge 4     　　 │
 * ├────────┤
 * │hoge 5      　　│
 * </pre>
 * と表示され簡易しきい値設定が選択時に
 * 簡易しきい値設定アイテムが選択時 <code>#getKanniThrhldWizReqCP()</code>
 * のメソッドを呼び出し
 * <pre>
 * KanniThrhldWizCL frame = new KanniThrhldWizCL();
 * frame.receiveParentParameter(target.getKanniThrhldWizReqCP());
 * frame.show();
 * </pre>
 * 簡易しきい値設定表示画面の表示（上記コード）を行います。
 * <p />
 * canVisibleKanniThrhld() が false のとき
 * <pre>
 * ┌────────┐
 * │hoge 1      　　│
 * ├────────┤
 * │hoge 2      　　│
 * ├────────┤
 * │hoge 3      　　│
 * ├────────┤
 * │hoge 4      　　│
 * </pre>
 * と表示され「簡易しきい値設定」アイテムは表示されません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2007/12/04 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/04 ユン 初版
 * @see KanniThrhldPopupMenuItemCreator
 */
public interface IKanniThrhldMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IKanniThrhldMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] メニューアイテム「簡易しきい値設定」の表示可能フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 「簡易しきい値設定」の表示可能フラグ
     */
    boolean canVisibleKanniThrhld();


    /**
     * <p>[概 要] 簡易しきい値設定表示画面受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値設定表示画面受取パラメータ
     */
    IKanniThrhldWizCP getKanniThrhldWizReqCP();
}
