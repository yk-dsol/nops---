package jp.co.ntt_f.ops.client.support.common;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.io.Serializable;
import javax.swing.SwingConstants;


/**
 * <p>[概 要] コンポネントを水平位置、垂直位置を指定して配置するレイアウトクラスです。</p>
 * <p>[詳 細] このレイアウトで扱えるコンポネントは１つのみです。（セルのパネルコンポネントを描画させるときを想定しています）</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 馬場 宝伯
 */
public class TableCellLayout implements LayoutManager, Serializable, SwingConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TableCellLayout.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 水平方向のコンポネントを表示させる位置です。
     */
    protected int horizontalAlignment;

    /**
     * 垂直方向のコンポネントを表示させる位置です。
     */
    protected int verticalAlignment;


    /**
     * <p>[概 要] レイアウトマネージャがコンポーネントごとの文字列を使用する場合、
     * レイアウトにコンポーネントの comp を追加し、name によって指定された文字列に関連付けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param name レイアウトにコンポーネント
     * @param comp 指定された文字列
     */
    public void addLayoutComponent(String name, Component comp) {

    }


    /**
     * <p>[概 要] 水平方向のコンポネントを表示させる位置を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 水平方向のコンポネントを表示させる位置
     */
    public int getHorizontalAlignment() {

        return horizontalAlignment;
    }


    /**
     * <p>[概 要] 垂直方向のコンポネントを表示させる位置を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 垂直方向のコンポネントを表示させる位置
     */
    public int getVerticalAlignment() {

        return verticalAlignment;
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

                int x = 0;
                int y = 0;
                // 水平位置
                switch (horizontalAlignment) {
                case SwingConstants.LEFT:

                    break;
                case SwingConstants.CENTER:
                    x = (maxwidth - d.width) / 2;
                    break;
                case SwingConstants.RIGHT:
                    x = (maxwidth - d.width);
                    break;
                default:
                    break;
                }
                // 垂直位置
                switch (verticalAlignment) {
                case SwingConstants.TOP:

                    break;
                case SwingConstants.CENTER:
                    y = (maxheight - d.height) / 2;
                    break;
                case SwingConstants.BOTTOM:
                    y = (maxheight - d.height);
                    break;
                default:
                    break;

                }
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
     * <p>[概 要] 指定されたコンポーネントをレイアウトから削除します。</p>
     * <p>[詳 細] 常に子コンポネントを1つしか管理しないので削除はしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comp コンポーネント
     */
    public void removeLayoutComponent(Component comp) {

    }


    /**
     * <p>[概 要] 水平方向のコンポネントを表示させる位置を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHorizontalAlignment 水平方向のコンポネントを表示させる位置
     */
    public void setHorizontalAlignment(int newHorizontalAlignment) {

        this.horizontalAlignment = newHorizontalAlignment;
    }


    /**
     * <p>[概 要] 垂直方向のコンポネントを表示させる位置を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newVerticalAlignment 垂直方向のコンポネントを表示させる位置
     */
    public void setVerticalAlignment(int newVerticalAlignment) {

        this.verticalAlignment = newVerticalAlignment;
    }

}


/*
 * $Log: TableCellLayout.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */