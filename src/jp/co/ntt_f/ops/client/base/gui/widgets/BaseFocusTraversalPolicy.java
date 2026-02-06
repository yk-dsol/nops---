package jp.co.ntt_f.ops.client.base.gui.widgets;

import java.awt.Component;
import java.awt.Container;
import java.awt.FocusTraversalPolicy;
import java.awt.Window;
import java.util.ArrayList;
import java.util.List;


/**
 * <p>[概 要] 汎用フォーカストラヴァーサルポリシーです。</p>
 * <p>[詳 細] Tabキーを押下されたときに #addOrderComponent(Component) で追加した順に
 *            フォーカスを渡らせます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class BaseFocusTraversalPolicy extends FocusTraversalPolicy {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseFocusTraversalPolicy.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * コンポネント間のフォーカスの渡る順のリストです。
     * （FocusManagerより Tab キーなどによってのフォーカスの移動）
     */
    private List order = new ArrayList();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public BaseFocusTraversalPolicy() {
    }


    /**
     * <p>[概 要] コンポーネントを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comp 追加するコンポーネント
     */
    public void addOrderComponent(Component comp) {
        order.add(comp);
    }


    /**
     * <p>[概 要] オーダーの最初のコンポーネントを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param focusCycleRoot フォーカスサイクルルート
     * @return オーダーの最初のコンポーネント
     */
    public Component getFirstComponent(Container focusCycleRoot) {
        // インデックスが最初のコンポーネント
        return (Component) order.get(0);
    }


    /**
     * <p>[概 要] オーダーの最後のコンポーネントを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param focusCycleRoot フォーカスサイクルルート
     * @return オーダーの最後のコンポーネント
     */
    public Component getLastComponent(Container focusCycleRoot) {
        // インデックスが最後のコンポーネント
        return (Component) order.get(order.size() - 1);
    }


    /**
     * <p>[概 要] 対象のコンポーネントから次のフォーカスへ渡るコンポーネントを返します</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param focusCycleRoot フォーカスサイクルルート
     * @param cmp 対象のコンポーネント
     * @return 次のフォーカスへ渡るコンポーネント
     */
    public Component getComponentAfter(Container focusCycleRoot, Component cmp) {
        // 対象のコンポーネントの次のインデックスを取得
        int index = order.indexOf(cmp) + 1;
        // フォーカスオーダーのサイズ
        int maxSize = order.size();

        for (int i = index; i < maxSize; i++) {
            Component comp = (Component) order.get(i);
            if (comp.isEnabled() && comp.isVisible() && comp.isShowing()
                            && comp.isFocusable()) {

                return comp;
            }
        }

        for (int i = 0; i < index; i++) {
            Component comp = (Component) order.get(i);
            if (comp.isEnabled() && comp.isVisible() && comp.isShowing()
                            && comp.isFocusable()) {

                return comp;
            }
        }

        // 最後の場合は最初のコンポーネントを返す
        return this.getDefaultComponent(null);
    }


    /**
     * <p>[概 要] 対象のコンポーネントから前のフォーカスへ渡るコンポーネントを返します</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] shift + tab キーが押されたときです。</p>
     * @param focusCycleRoot フォーカスサイクルルート
     * @param cmp 対象のコンポーネント
     * @return 次のフォーカスへ渡るコンポーネント
     */
    public Component getComponentBefore(Container focusCycleRoot, Component cmp) {
        // 対象のコンポーネントの前のインデックスを取得
        int index = order.indexOf(cmp) - 1;
        // フォーカスオーダーのサイズ
        int maxSize = order.size();

        for (int i = index; 0 <= i; i--) {
            Component comp = (Component) order.get(i);
            if (comp.isEnabled() && comp.isShowing() && comp.isFocusable()) {
                return comp;
            }
        }

        for (int i = maxSize - 1; index < i; i--) {
            Component comp = (Component) order.get(i);
            if (comp.isEnabled() && comp.isShowing() && comp.isFocusable()) {
                return comp;
            }
        }

        // 最初の場合は最後のコンポーネントを返す
        return this.getLastComponent(null);
    }


    /**
     * <p>[概 要] デフォルトのコンポーネントを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param focusCycleRoot フォーカスサイクルルート
     * @return デフォルトのコンポーネント
     */
    public Component getDefaultComponent(Container focusCycleRoot) {
        // デフォルトのコンポーネントを返す
        return getFirstComponent(null);
    }


    /**
     * <p>[概 要] 初期時のフォーカスを当てるコンポーネントを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param window ウインド
     * @return 初期時のフォーカスを当てるコンポーネント
     */
    public Component getInitialComponent(Window window) {
        return getDefaultComponent(window);
    }

}


/*
 * $Log: BaseFocusTraversalPolicy.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */