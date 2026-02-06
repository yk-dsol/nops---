package jp.co.ntt_f.ops.client.base.gui.widgets.tablecell;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.io.Serializable;

/**
 * <p>[概 要] セルレイアウトです。</p>
 * <p>[詳 細] 子コンポネント 1 つを中央に配置させます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public final class BaseCellLayout implements LayoutManager, Serializable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseCellLayout.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseCellLayout() {

    }

    /**
     * <p>[概 要] レイアウトマネージャがコンポーネントごとの文字列を使用する場合、
     * レイアウトにコンポーネントの comp を追加し、name によって指定された文字列に関連付けます。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param name レイアウトにコンポーネント
     * @param comp 指定された文字列
     */
    public void addLayoutComponent(String name, Component comp) {

    }

    /**
     * <p>[概 要] 指定されたコンテナを配置します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target ターゲット
     */
    public void layoutContainer(Container target) {

        synchronized (target.getTreeLock()) {
            Insets insets = target.getInsets();

            Dimension dimension = target.getSize();
            // Insetsを除いた幅
            int maxwidth = dimension.width - (insets.left + insets.right);
            // Insetsを除いた高さ
            int maxheight = dimension.height - (insets.top + insets.bottom);

            if (0 < target.getComponentCount()) {
                Component m = target.getComponent(0);
                Dimension d = m.getSize();

                int x = x = (maxwidth - d.width) / 2;
                int y = (maxheight - d.height) / 2;
                m.setLocation(x, y);
            }
        }
    }

    /**
     * <p>[概 要] 指定されたコンテナの最小サイズの寸法を計算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target 指定されたコンテナ
     * @return 最小サイズの寸法
     */
    public Dimension minimumLayoutSize(Container target) {

        return new Dimension(0, 0);

    }

    /**
     * <p>[概 要] 指定されたコンテナの推奨サイズの寸法を計算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target 指定されたコンテナ
     * @return 推奨サイズの寸法
     */
    public Dimension preferredLayoutSize(Container target) {

        synchronized (target.getTreeLock()) {
            Dimension dim = new Dimension(0, 0);

            if (0 < target.getComponentCount()) {
                Component m = target.getComponent(0);
                Dimension d = m.getPreferredSize();
                dim.height = Math.max(dim.height, d.height);
                dim.width += d.width;
            }
            Insets insets = target.getInsets();
            dim.width += insets.left + insets.right;
            dim.height += insets.top + insets.bottom;
            return dim;
        }
    }

    /**
     * <p>[概 要] 指定されたコンポーネントをレイアウトから削除します
     * 常に子コンポネントを1つしか管理しないので削除はしません。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comp コンポーネント
     */
    public void removeLayoutComponent(Component comp) {

    }
}

/*
 * $Log: BaseCellLayout.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */